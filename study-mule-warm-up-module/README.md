# My-warmup-module

Muleフローのウォームアップを行うためのモジュールです。

## 目的
Muleアプリの起動っ時にMuleフローを実行してウォームアップするためのモジュールです。
標準のSchedulerコンポーネントだと、Primary Node Onlyで2台目以降のNode(CloudHub2のpod)のウォームアップが行えないため、独自モジュールを作成しました。

## 制限事項
- ウォームアップ完了してから、通常のリクエストが来る、という順序性の保証はありません
    - ウォームアップ用のMuleフロー呼び出しが完了するのを待って、このモジュールの初期化完了させれば出来そうな気がしますが、呼び出す時点では他のMuleフローの初期化が完了している保証が無さそうなため、不採用としました。
- Pod起動時にMuleフローを呼び出す機能のみです。実際のウォームアップに必要な、payload と attributes のデータは、Muleアプリ側で作る必要があります。
- ウォームアップ用のMuleフローでエラーが発生しても、リトライしません。

## 構成

- source
    - MyWarmUpTrigger
- operation
    - setHttpReqAttr
      - ウォームアップに必要な、attributes を設定するために作りましたが、コンパイルエラーのためコメントアウト。
      - そのため attributes は、javaメソッド呼び出しで org.mule.extension.http.api.HttpRequestAttributesBuilder を使って設定してください。
- configuration
    - (なし)