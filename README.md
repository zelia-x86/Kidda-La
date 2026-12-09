# Kidda-La

Kidda-Laは、グループ制作の一環として開発したWebベースの注文管理システムです。

顧客情報や注文情報を管理し、Webブラウザから操作できるシステムを目指して開発しました。

## 使用技術

- **Java 17** – アプリケーション開発
- **Jakarta Servlet / JSP** – Webアプリケーション
- **MySQL** – データベース
- **JSTL** – JSPタグライブラリ
- **Apache Maven** – ビルド・依存関係管理
- **Apache Tomcat 11** – Webアプリケーションサーバー

## 動作環境

以下の環境が必要です。

- JDK 17 以上
- MySQL Server
- Apache Maven（任意・Maven Wrapper付属）
- Apache Tomcat 11（外部サーバーで実行する場合）

## セットアップ

### 1. リポジトリのクローン

```bash
git clone https://github.com/zelia-x86/Kidda-La.git
cd Kidda-La
```

### 2. データベースの設定

MySQLでデータベースを作成し、アプリケーションのデータベース接続設定を行ってください。

アプリケーションの起動前に、MySQL Serverが起動していることを確認してください。

### 3. ビルド

Maven Wrapperを使用してビルドします。

**Windows**

```bat
mvnw.cmd clean package
```

**Linux / macOS**

```bash
./mvnw clean package
```

ビルドが成功すると、以下の場所にWARファイルが生成されます。

```text
target/KiddaLa.war
```

### 4. アプリケーションの起動

生成された `KiddaLa.war` をApache Tomcat 11にデプロイしてください。

または、Mavenから起動することもできます。

```bash
./mvnw cargo:run
```

起動後、以下のURLにアクセスしてください。

```text
http://localhost:8080/KiddaLa/
```

## ディレクトリ構成

```text
Kidda-La/
├── docs/               # ドキュメント
├── src/                # ソースコード
├── .mvn/               # Maven Wrapper設定
├── mvnw                # Maven Wrapper (Linux/macOS)
├── mvnw.cmd            # Maven Wrapper (Windows)
├── pom.xml             # Maven設定ファイル
└── README.md
```

## 開発者向けコマンド

プロジェクトのクリーンアップとビルド：

```bash
./mvnw clean verify
```

WARファイルの生成：

```bash
./mvnw package
```
