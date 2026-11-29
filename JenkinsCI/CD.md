What is CI/CD? (Continuous integration and continuous delivery/deployment)
---------------------------------------------------------------------------
CI/CD is a software practice that helps developers automatically build, test, code quality and deploy o PROD whenever new changes commits.


# CI/CD Pipeline Architecture

flowchart TD
    A["Developers"] -->|Push Code| B["Bitbucket Repository"]

    B -->|Webhook Trigger| C["Jenkins CI/CD Pipeline"]

PART 1
CONTINUOUS INTEGRATION (CI)
-----------------------------

1) Developers push code github → webhook trigger for CI/CD pipeline ->

2) Checkout code from Bitbucket

3) Build using Maven / Gradle

4) Unit testing using JUnit

5) Code quality analysis using SonarQube

6) Quality Gate verification

Output: Tested and validated application (JAR/WAR)

PART 2
CONTINUOUS DELIVERY (CD)
----------------------------

1) Create Docker image -> Tag Docker image

2) Push image to Docker Hub / AWS ECR

3) Deploy to staging environment

4) Run integration / acceptance tests

5) Manual approval for production release (if required)

Output: Application is ready for production release

PART 3
CONTINUOUS DEPLOYMENT
------------------------

1) Automatically deploy approved application to production

2) Deploy using Kubernetes / Ansible / SSH

3) Health checks

4) Application monitoring