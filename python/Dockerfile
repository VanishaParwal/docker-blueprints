# ----- STAGE 1: The "Builder" -----
# We use 'slim' for a good balance of size and tools
FROM python:3.11-slim AS builder

WORKDIR /app
# 1. Create a virtual environment
RUN python -m venv /opt/venv

# 2. Copy requirements
COPY requirements.txt .

# We force the venv pip install AND THEN list the contents
# of the bin directory. This breaks the cache and shows us proof.
RUN /opt/venv/bin/pip install --no-cache-dir -r requirements.txt && \
    echo "--- DEBUG: Listing venv/bin contents ---" && \
    ls -la /opt/venv/bin

# ----- STAGE 2: The "Production" Apartment -----
FROM python:3.11-slim
WORKDIR /app

# 1. THE "MULTI-STAGE" TRICK
# Now, this copy will *actually* contain gunicorn
COPY --from=builder /opt/venv /opt/venv
COPY . .

# 2. THE "SECURITY" TRICK
RUN addgroup --system appgroup && \
    adduser --system --ingroup appgroup --no-create-home appuser
USER appuser

# 3. Set the PATH to use our venv
ENV PATH="/opt/venv/bin:$PATH"

# This CMD will now work, because the file will finally exist
CMD ["/opt/venv/bin/gunicorn", "-b", "0.0.0.0:5000", "app:app"]