# CI/CD Demo — Spring Boot + GitHub Actions + Docker + Kubernetes

A Spring Boot app built to practice a real, gated CI/CD pipeline — not just
"build and deploy," but the checks that stand between broken/insecure code
and production.

## What's here

```
cicd-demo/
├── src/                        # Spring Boot app + service layer + tests
├── checkstyle.xml              # Custom lint ruleset
├── Dockerfile                  # Multi-stage build → small runtime image
├── .github/workflows/ci-cd.yml # The 6-stage pipeline
└── k8s/                        # Deployment manifests (target for CD)
```

## The pipeline, stage by stage

Every stage is a **gate** — if it fails, nothing downstream runs.

1. **lint** — `mvn checkstyle:check` against `checkstyle.xml`. Catches unused
   imports, missing braces, bad whitespace, overly long lines. Runs first
   because it's the fastest way to reject bad code.
2. **test** — runs all unit tests, generates a JaCoCo coverage report, then
   **enforces a 60% line coverage minimum** (`mvn jacoco:check`). Drop below
   that and the build fails, even if every test passes.
3. **build-image** — builds the Docker image, but doesn't push it yet.
4. **security-scan** — runs [Trivy](https://github.com/aquasecurity/trivy)
   against the built image. Fails the pipeline on any CRITICAL/HIGH CVE that
   has a known fix available.
5. **push-image** — only reached if the scan passes. Rebuilds and pushes to
   GitHub Container Registry (GHCR), tagged with commit SHA + `latest`.
6. **deploy** — placeholder for `kubectl apply -f k8s/`. Commented-out real
   version included; activate once you have a cluster.

## Run it locally first

```bash
mvn checkstyle:check      # lint
mvn test jacoco:report    # tests + coverage report
mvn jacoco:check           # enforce the coverage threshold
mvn spring-boot:run
```

Then open **http://localhost:8080** — there's a small UI that calls the
live API.

Coverage report (after `jacoco:report`) is viewable at:
`target/site/jacoco/index.html`

## Get the pipeline running on GitHub

1. Push this repo to GitHub.
2. Actions runs automatically — no setup needed for lint/test/scan/push,
   `GITHUB_TOKEN` already has permission to push to GHCR for your own repo.
3. Watch the **Actions** tab — you'll see all 6 jobs, each gated on the last.

## Suggested exercises, in order of how much they teach you

1. **Break lint on purpose** — add an unused import, push, watch it fail
   at stage 1 before tests even run.
2. **Break coverage on purpose** — add a new method to `GreetingService`
   with no test for it, push, watch `jacoco:check` fail once overall
   coverage drops below 60%.
3. **Check the Trivy scan output** — even if it passes, open the job logs
   and read what it actually checked. This is what "supply chain security"
   means in practice.
4. **Change the coverage threshold** — in `pom.xml`, bump `<minimum>` from
   `0.60` to `0.80`, push without adding new tests, watch it fail.
5. **Add branch protection** on `main` requiring all 6 checks to pass before
   merging — this is the real-world reason any of this exists.
