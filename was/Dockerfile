FROM eclipse-temurin:25-jdk-noble

# noble = Ubuntu 24.04 기반 ✅

# SSH + 기본 도구 설치
RUN apt-get update && apt-get install -y \
    openssh-server \
    curl \
    vim \
    && rm -rf /var/lib/apt/lists/*

# SSH 설정
RUN mkdir -p /var/run/sshd

RUN sed -i 's/#PermitRootLogin prohibit-password/PermitRootLogin yes/' \
    /etc/ssh/sshd_config && \
    sed -i 's/#PasswordAuthentication yes/PasswordAuthentication yes/' \
    /etc/ssh/sshd_config

# 접속 계정 생성
RUN useradd -m -s /bin/bash nex && \
    echo "nex:nexb0808!@" | chpasswd && \
    echo "root:nexb0808!@#$" | chpasswd


WORKDIR /app

EXPOSE 8080 22

# SSH + Spring Boot 동시 실행
CMD service ssh start && java -jar /app/app.jar
