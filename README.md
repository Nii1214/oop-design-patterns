## コマンド集
1. コンテナの起動
```Bash
docker compose up -d
```

2. コンテナの中に入る
```Bash
docker compose exec app sh
```

3. 実行（コンパイル不要な実行方法） コンテナの中で以下のコマンドを叩きます。
```Bash
java Main.java
```