FROM ubuntu:24.04

# Nginx + SSH 설치
RUN apt-get update && apt-get install -y \
    nginx \
    openssh-server \
    curl \
    && rm -rf /var/lib/apt/lists/*

# SSH 설정
RUN mkdir -p /var/run/sshd

# SSH 로그인 허용
RUN sed -i 's/#PermitRootLogin prohibit-password/PermitRootLogin yes/' \
    /etc/ssh/sshd_config && \
    sed -i 's/#PasswordAuthentication yes/PasswordAuthentication yes/' \
    /etc/ssh/sshd_config

# 접속 계정 생성
RUN useradd -m -s /bin/bash nex && \
    echo "nex:nexb0808!@" | chpasswd && \
    echo "root:nexb0808!@#$" | chpasswd

EXPOSE 80 22

# SSH + Nginx 동시 실행
CMD service ssh start && nginx -g "daemon off;"
