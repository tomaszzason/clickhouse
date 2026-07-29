#!/usr/bin/env bash
REQUESTS=1000
URL="http://localhost:8080/clickhouse/test"
for i in $(seq 1 "${REQUESTS}"); do
  curl \
    --silent \
    --max-time 0.001 \
    "${URL}" \
    >/dev/null 2>&1 &
  done

  wait

  echo "Cancelled requests completed"