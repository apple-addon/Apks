package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0001#J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u001c\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H¦@¢\u0006\u0002\u0010\u0012J$\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016H&J8\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019H&J\u0012\u0010\u001e\u001a\u00020\u000f2\b\b\u0001\u0010\u001f\u001a\u00020 H'J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020 H'\u0082\u0001\u0001$¨\u0006%"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "", "getView", "Landroid/view/View;", "context", "Landroid/content/Context;", "callAsyncJavaScriptRaw", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "js", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluateJavascriptAsync", "script", "updateUserScripts", "", "additionalScripts", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadUrlWithAMSScripts", "url", "additionalHttpHeaders", "", "loadDataWithBaseURLWithAMSScripts", "baseUrl", "Ljava/net/URL;", "data", "mimeType", "encoding", "historyUrl", "setXMLTheme", "newTheme", "", "setPadding", "topPx", "WebViewState", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IUIKitAndroidWebView {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView$WebViewState;", "", "<init>", "(Ljava/lang/String;I)V", "Loading", "Done", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum WebViewState extends java.lang.Enum<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState[] $VALUES = null;
        public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState Done = null;
        public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState Loading = null;

        private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState[] $values() {
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.Loading
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.Done
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState[] r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState
                java.lang.String r1 = "Loading"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.Loading = r0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState
                java.lang.String r1 = "Done"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.Done = r0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState[] r0 = $values()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.$ENTRIES = r0
                return
        }

        private WebViewState(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState> getEntries() {
                hi.a r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState> r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState) r1
                return r1
        }

        public static com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState[] values() {
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState[] r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState[] r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState[]) r0
                return r0
        }
    }

    java.lang.Object callAsyncJavaScriptRaw(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r2);

    java.lang.Object evaluateJavascriptAsync(java.lang.String r1, kotlin.coroutines.Continuation<? super java.lang.String> r2);

    android.view.View getView(android.content.Context r1);

    void loadDataWithBaseURLWithAMSScripts(java.net.URL r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.net.URL r5);

    void loadUrlWithAMSScripts(java.lang.String r1, java.util.Map<java.lang.String, java.lang.String> r2);

    void setPadding(int r1);

    void setXMLTheme(int r1);

    java.lang.Object updateUserScripts(java.util.List<java.lang.String> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);
}
