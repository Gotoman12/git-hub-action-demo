# Calculator (Spring Boot) for DevOps practice

## Prerequisites
- JDK 21 (`java -version`)
- Maven 3.9+ (`mvn -version`)
- Optional: Git, Docker Desktop, minikube + kubectl, Jenkins

Run all commands from the folder that contains `pom.xml`.

## 1. Run locally
    mvn clean test
    mvn spring-boot:run
Open http://localhost:8080 (stop with Ctrl+C).

## 2. Build and run the JAR
    mvn clean package
    java -jar target/calculator.jar

## 3. Test the API
    curl "http://localhost:8080/api/add?a=10&b=5"
    curl "http://localhost:8080/api/subtract?a=10&b=5"
    curl "http://localhost:8080/api/multiply?a=10&b=5"
    curl "http://localhost:8080/api/divide?a=10&b=0"    # returns HTTP 400
    curl http://localhost:8080/actuator/health
In Windows PowerShell use `curl.exe` instead of `curl`.

## 4. Docker
    docker build -t calculator:1.0.0 .
    docker run -d -p 8080:8080 --name calc calculator:1.0.0
    docker logs -f calc
    docker rm -f calc
Or with Compose: `docker compose up -d --build`, then `docker compose down`.

## 5. Kubernetes (minikube)
    minikube start
    minikube image build -t calculator:1.0.0 .
    kubectl apply -f k8s/calculator.yaml
    kubectl rollout status deployment/calculator
    kubectl port-forward service/calculator 8080:80
Clean up: `kubectl delete -f k8s/calculator.yaml`

## 6. GitHub Actions
    git init -b main
    git add .
    git commit -m "Initial commit"
    git remote add origin https://github.com/<your-user>/calculator-app.git
    git push -u origin main
Check the Actions tab of the repository.

## 7. Jenkins
Create a Pipeline job, choose "Pipeline script from SCM", select Git, enter your
repository URL and branch `main`, keep script path `Jenkinsfile`, then Build Now.
The agent needs JDK 21, Maven and permission to use Docker.

## Troubleshooting
- Port 8080 in use: `java -jar target/calculator.jar --server.port=9090`
  (Jenkins also defaults to 8080, so change one of them.)
- `release version 21 not supported`: point JAVA_HOME to JDK 21.
