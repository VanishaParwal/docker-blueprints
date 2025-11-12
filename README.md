# My 2025 Docker Blueprints

This repository contains my tested, production-ready `Dockerfile` blueprints for three common backend stacks. This is the companion repo for my "2025 Docker Roadmap" post on LinkedIn.

Each blueprint follows modern, secure practices:

* **Multi-Stage Builds:** To create small, clean production images.
* **Non-Root Users:** To enhance security by following the principle of least privilege.
* **Minimal Base Images:** (`alpine`, `-slim`) to reduce attack surfaces.

---

## Projects

* `python/`: A "Hello, World" Flask app served with Gunicorn.
* `java/`: A "Hello, World" Spring Boot app.
* `node/`: A "Hello, World" Express.js app.

---

## 🐍 1. Python (Flask/Gunicorn)

* **Files:** `Dockerfile`, `app.py`, `requirements.txt`

### How to Run:

```bash
# 1. Go to the python directory
cd python

# 2. Build the image
docker build -t my-python-app .

# 3. Run the container
docker run -d -p 5000:5000 --name python-test my-python-app
```
**Verify at:** `http://localhost:5000`

---

## ☕ 2. Java (Spring Boot)

* **Files:** `Dockerfile`, `pom.xml`, `src/`...

### How to Run:

```bash
# 1. Go to the java directory
cd java

# 2. Build the image
docker build -t my-java-app .

# 3. Run the container
docker run -d -p 8080:8080 --name java-test my-java-app
```
**Verify at:** `http://localhost:8080/hello`

---

## 🖥️ 3. Node.js (Express)

* **Files:** `Dockerfile`, `index.js`, `package.json`

### How to Run:

```bash
# 1. Go to the node directory
cd node

# 2. Build the image
docker build -t my-node-app .

# 3. Run the container
docker run -d -p 3000:3000 --name node-test my-node-app
```
**Verify at:** `http://localhost:3000`

---

## 🌳 Cleanup (How to Stop & Remove Containers)

After you're done, here's how to clean up your running containers.

### To stop and remove a single container:
```bash
# Stop the container
docker stop python-test

# Remove the container
docker rm python-test
```

### To stop and remove ALL three:
```bash
docker stop python-test java-test node-test
docker rm python-test java-test node-test
```

### Pro-Tip (The "Lazy & Smart" Way):
This command removes *all* containers on your system that are currently stopped.
```bash
docker container prune -f
```