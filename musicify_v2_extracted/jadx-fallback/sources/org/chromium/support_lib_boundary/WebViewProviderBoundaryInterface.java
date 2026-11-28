package org.chromium.support_lib_boundary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface WebViewProviderBoundaryInterface {
    java.lang.reflect.InvocationHandler addDocumentStartJavaScript(java.lang.String r1, java.lang.String[] r2);

    void addWebMessageListener(java.lang.String r1, java.lang.String[] r2, java.lang.reflect.InvocationHandler r3);

    java.lang.reflect.InvocationHandler[] createWebMessageChannel();

    android.webkit.WebChromeClient getWebChromeClient();

    android.webkit.WebViewClient getWebViewClient();

    java.lang.reflect.InvocationHandler getWebViewRenderer();

    java.lang.reflect.InvocationHandler getWebViewRendererClient();

    void insertVisualStateCallback(long r1, java.lang.reflect.InvocationHandler r3);

    void postMessageToMainFrame(java.lang.reflect.InvocationHandler r1, android.net.Uri r2);

    void removeWebMessageListener(java.lang.String r1);

    void setWebViewRendererClient(java.lang.reflect.InvocationHandler r1);
}
