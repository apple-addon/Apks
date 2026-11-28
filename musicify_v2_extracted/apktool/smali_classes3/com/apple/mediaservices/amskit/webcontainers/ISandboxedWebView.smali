.class public interface abstract Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IView;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0010\u0006\n\u0002\u0008\u0005\u0008f\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0004\u0010\u0005\"\u0004\u0008\u0006\u0010\u0007R\u0018\u0010\u0008\u001a\u00020\tX\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\rR\u0018\u0010\u000e\u001a\u00020\tX\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000f\u0010\u000b\"\u0004\u0008\u0010\u0010\rR\u0018\u0010\u0011\u001a\u00020\u0012X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0017\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "handler",
        "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;",
        "getHandler",
        "()Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;",
        "setHandler",
        "(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)V",
        "logKey",
        "",
        "getLogKey",
        "()Ljava/lang/String;",
        "setLogKey",
        "(Ljava/lang/String;)V",
        "scheme",
        "getScheme",
        "setScheme",
        "topInset",
        "",
        "getTopInset",
        "()D",
        "setTopInset",
        "(D)V",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract getHandler()Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;
.end method

.method public abstract getLogKey()Ljava/lang/String;
.end method

.method public abstract getScheme()Ljava/lang/String;
.end method

.method public abstract getTopInset()D
.end method

.method public abstract setHandler(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)V
.end method

.method public abstract setLogKey(Ljava/lang/String;)V
.end method

.method public abstract setScheme(Ljava/lang/String;)V
.end method

.method public abstract setTopInset(D)V
.end method
