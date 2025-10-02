# CLAUDE.md

このファイルは、Claude Code (claude.ai/code) がこのリポジトリで作業する際のガイダンスを提供します。

## プロジェクト概要

SkinItemTagManagerは、プレイヤーのスキン所有データと選択状態を管理するMinecraft Paperプラグイン（API version 1.20）です。このプラグインは2つのプラグインからなるシステムの一部です：
- **SkinItemTagManager** - スキン所有情報の追跡とプレイヤーの選択状態管理
- **BattleInventoryプラグイン**（別プロジェクト） - 防具への実際のスキン適用

プラグインは日本語GUIロッカーシステムを提供し、プレイヤーが所有するスキンを閲覧し、使用するスキンを選択できます。

## ビルドと開発コマンド

### プロジェクトのビルド
```bash
mvn clean package
```
Paperサーバーへのデプロイに適したシェードされたJARファイルを`target/`ディレクトリに作成します。

### 開発ビルド
```bash
mvn compile
```
パッケージ化せずにJavaソースをコンパイルします。

### クリーンビルド
```bash
mvn clean
```
すべてのビルド成果物を削除します。

## アーキテクチャ

### コアコンポーネント

- **メインプラグインクラス**: `SkinItemTagManagerMain` - 空のenable/disableフックを持つ標準的なPaperプラグインエントリーポイント
- **ロッカーシステム**: `jp.houlab.mochidsuki.skinItemTagManager.locker`パッケージに配置
  - `HomeLocker` - 異なる防具スキンカテゴリを表示するメインインベントリインターフェース
  - `HelmetSkinLocker` - ヘルメットスキン専用インベントリ（実装未完了）
- **設定**: `Config`クラスがYAML設定の読み込みとリロードを処理

### パッケージ構造
```
jp.houlab.mochidsuki.skinItemTagManager/
├── SkinItemTagManagerMain.java    # プラグインメインクラス
├── Config.java                    # 設定管理
└── locker/
    ├── HomeLocker.java           # メインロッカーGUI
    └── HelmetSkinLocker.java     # ヘルメット専用ロッカー
```

### 主要な依存関係
- Paper API 1.20.4-R0.1-SNAPSHOT (provided scope)
- Adventure Text API（日本語テキストコンポーネント用）
- Java 17ターゲット

### 設定ファイル
- `plugin.yml` - 標準Paperプラグインマニフェスト
- `config.yml` - 防具タイプセクション（Head、ChestPlate、Leggings、Boots、JetPack）を持つプラグイン設定

## 技術的注意事項

- 日本語表示にAdventure Componentを使用
- カスタムGUIインベントリにInventoryHolderパターンを実装
- Maven Shadeプラグインで依存関係を含むfat JARを作成
- 現在コマンドや権限は定義されていない
- データ管理のみに焦点を当て、アイテムへのスキン適用は行わない
- 完全なスキンシステムのためにBattleInventoryプラグインと連携
- プラグインは現在最小限の機能 - スキン所有/選択追跡のためのスケルトンコードが大部分