# AgileBoard UI

AgileBoard 前端工程（Vue + Element UI）。

## 本地开发

```bash
# 安装依赖
npm install

# 启动开发服务（默认代理至网关 http://127.0.0.1:6880）
# Windows PowerShell（Node 18+）:
$env:NODE_OPTIONS="--openssl-legacy-provider"
npx vue-cli-service serve
```

## 打包构建

```bash
# 测试环境
npm run build:stage

# 生产环境
npm run build:prod
```
