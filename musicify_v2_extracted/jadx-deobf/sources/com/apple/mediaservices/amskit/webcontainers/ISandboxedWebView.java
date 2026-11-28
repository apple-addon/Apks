package com.apple.mediaservices.amskit.webcontainers;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u0018\u0010\u0011\u001a\u00020\u0012X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "handler", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "getHandler", "()Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "setHandler", "(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)V", "logKey", "", "getLogKey", "()Ljava/lang/String;", "setLogKey", "(Ljava/lang/String;)V", "scheme", "getScheme", "setScheme", "topInset", "", "getTopInset", "()D", "setTopInset", "(D)V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface ISandboxedWebView extends IView {
    ISandboxedWebHandler getHandler();

    String getLogKey();

    String getScheme();

    double getTopInset();

    void setHandler(ISandboxedWebHandler iSandboxedWebHandler);

    void setLogKey(String str);

    void setScheme(String str);

    void setTopInset(double d10);
}
