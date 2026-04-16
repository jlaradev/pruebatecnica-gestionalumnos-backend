#!/bin/bash
set -e
echo "Restaurando base de datos desde backup.dump..."
pg_restore -U "$POSTGRES_USER" -d "$POSTGRES_DB" /docker-entrypoint-initdb.d/backup.dump || true
echo "Restauración completada."