#!/bin/sh

# 复制项目的文件到对应docker路径，便于一键生成镜像。
usage() {
	echo "Usage: sh copy.sh"
	exit 1
}


# copy sql
echo "begin copy sql "
#cp ../sql/agileboard_20240305.sql ./mysql/db
#cp ../sql/agileboard_nacos_20240423.sql ./mysql/db

# copy html
echo "begin copy html "
#cp -r ../agileboard-ui/dist/** ./nginx/html/dist


# copy jar
echo "begin copy agileboard-gateway "
cp ../agileboard-gateway/target/agileboard-gateway.jar ./agileboard/gateway/jar

echo "begin copy agileboard-auth "
cp ../agileboard-auth/target/agileboard-auth.jar ./agileboard/auth/jar

echo "begin copy agileboard-monitor "
cp ../agileboard-monitor/target/agileboard-monitor.jar  ./agileboard/monitor/jar

echo "begin copy agileboard-system "
cp ../agileboard-modules/agileboard-system/target/agileboard-system.jar ./agileboard/modules/system/jar

echo "begin copy agileboard-job "
cp ../agileboard-modules/agileboard-job/target/agileboard-job.jar ./agileboard/modules/job/jar

echo "begin copy agileboard-gen "
cp ../agileboard-modules/agileboard-gen/target/agileboard-gen.jar ./agileboard/modules/gen/jar

echo "begin copy agileboard-project "
cp ../agileboard-modules/agileboard-project/target/agileboard-project.jar ./agileboard/modules/project/jar

echo "begin copy agileboard-workflow "
cp ../agileboard-modules/agileboard-workflow/target/agileboard-workflow.jar ./agileboard/modules/workflow/jar

