# ----- STAGE 1: The "Builder" -----
# Use a 'builder' image that has all our tools
FROM node:18-alpine AS builder

WORKDIR /app
# 1. THE "FAST BUILD" TRICK
# Copy package.json first. This layer is only
# rebuilt if our dependencies change, not our code.
COPY package*.json ./
RUN npm install

# Copy the rest of our app code
COPY . .

# ----- STAGE 2: The "Production" Apartment -----
# We start fresh with a new, clean image
FROM node:18-alpine
WORKDIR /app

# 2. THE "MULTI-STAGE" TRICK
# Copy *only* the necessary files from the "Builder"
COPY --from=builder /app/package*.json ./
COPY --from=builder /app/index.js ./

# Install *only* production dependencies
RUN npm install --production

# 3. THE "SECURITY" TRICK
# Create a new, unprivileged user. Never run as root!
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

# Run the app
CMD ["node", "index.js"]