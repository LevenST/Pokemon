#!/bin/bash
NAMESPACE="${1:-codebase_b284_app}"
docker build -t "$NAMESPACE" .