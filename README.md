<p align="center">
<a href="https://developer.android.com/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/android/android-original-wordmark.svg" height="72" alt="Android"></a>
&nbsp;&nbsp;
<a href="https://www.java.com/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/java/java-original-wordmark.svg" height="72" alt="Java"></a>
&nbsp;&nbsp;
<a href="https://maven.apache.org/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/maven/maven-original-wordmark.svg" height="72" alt="Maven"></a>
&nbsp;&nbsp;
<a href="https://www.eclipse.org/" target="_blank"><img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/eclipse/eclipse-original-wordmark.svg" height="72" alt="Eclipse"></a>
</p>

<p align="center">
<a href="https://developer.android.com/tools/releases/platforms"><img src="https://img.shields.io/badge/Android_SDK-9_~_19-3DDC84?logo=android&logoColor=white" alt="Android SDK 9 ~ 19"></a>
<a href="https://developer.android.com/studio/tools/sdk/eclipse-adt"><img src="https://img.shields.io/badge/Eclipse_ADT-2C2255?logo=eclipseide&logoColor=white" alt="Eclipse ADT"></a>
<a href="https://maven.apache.org/"><img src="https://img.shields.io/badge/Maven-2-C71A36?logo=apachemaven&logoColor=white" alt="Maven 2"></a>
<a href="https://github.com/simpligility/android-maven-plugin"><img src="https://img.shields.io/badge/android--maven--plugin-3.9.0--rc.3-C71A36?logo=apachemaven&logoColor=white" alt="android-maven-plugin 3.9.0-rc.3"></a>
<a href="https://www.java.com/"><img src="https://img.shields.io/badge/Java-1.6-007396?logo=openjdk&logoColor=white" alt="Java 1.6"></a>
</p>

---

# <img src="buskuru-android-keikyu/res/drawable/icon.png" height="30" style="margin-top:-4px;vertical-align:middle;" alt="バスくる" /> バスくる for 京急

※本リポジトリは、過去にGoogle Playにて公開・運用していた個人開発Androidアプリです。<br/>
当時の開発状況は [開発ブログ](https://bobtabo.hatenadiary.org/) にて公開しています。

---

## 💡 コアコンセプト：能動的な閲覧から、端末ローカルでの定期自動通知へ
当時のバス接近情報は「ユーザーが自らWebサイトを開いて確認しに行く」スタイルが主流でした。<br/>
本アプリでは**「自分でサイトを見に行くのではなく、接近を教えてくれる」**をコンセプトに開発しました。<br/>
「バスが来るよ！」と教えてくれるから「バスくる」です。

外部通知サーバーに依存せず、`AlarmManager` と `PendingIntent` を活用してアプリ単体でバックグラウンドの定期監視ループを構築し、「あと○分で到着します」といった接近情報をToast等で自動通知する仕組みを初期の段階で実現しました。

### 展開していたプロダクトライン
* [バスくる for 東急](https://github.com/bobtabo/buskuru-android-tokyu)
* [バスくる for 国際興業](https://github.com/bobtabo/buskuru-android-kokusai)
* [バスくる for 京急](https://github.com/bobtabo/buskuru-android-keikyu)
* [バスくる for 小田急](https://github.com/bobtabo/buskuru-android-odakyu)
* [バスくる for 相鉄](https://github.com/bobtabo/buskuru-android-sotetsu)

---

## 📝 技術スタック & クローズ理由
* **技術スタック:** Java / Android SDK / SQLite / OrmLite / HtmlCleaner / Google Play Services（AdMob・Google Analytics）
* **開発環境・ビルド:** Eclipse + ADT / Maven 2（android-maven-plugin）/ Ant（リリース用スクリプト）
* **クローズ理由:** 当時のスマホ普及に伴うAndroid OSの目まぐるしいアップデートや、Google Play / AdMobの度重なる規約変更に加え、対象バス会社サイトの仕様変更・解析難易度上昇に伴うメンテナンス負担を考慮し、開発・公開を終了しました。
