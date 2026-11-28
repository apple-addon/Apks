.class public interface abstract Lcom/apple/mediaservices/amskit/webcontainers/IWebView;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IView;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0008\u0002\u0008f\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u0014\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u00a6@\u00a2\u0006\u0002\u0010\u0007J$\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000c\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u000c\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00a6@\u00a2\u0006\u0002\u0010\u0018J\u0008\u0010\u0019\u001a\u00020\nH&J\u001c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u00a6@\u00a2\u0006\u0002\u0010\u001eJ\u0008\u0010\u001f\u001a\u00020\nH&J\u0008\u0010 \u001a\u00020\nH&J\u0014\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00010\tH\u00a6@\u00a2\u0006\u0002\u0010\u0007J\"\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00060$H\u00a6@\u00a2\u0006\u0002\u0010%R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0002\u0010\u0004\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006&\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "isContentLoaded",
        "",
        "()Z",
        "getTint",
        "",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "awaitNextStablePresentationUpdate",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "callAsyncJavaScript",
        "function",
        "arguments",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "evaluateJavaScript",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "loadRequest",
        "request",
        "Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
        "response",
        "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "setIsContentLoaded",
        "sendJSRequest",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;",
        "jsRequest",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "setUpRefreshControl",
        "tearDownRefreshControl",
        "takeSnapshot",
        "updateUserScripts",
        "additionalScripts",
        "",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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
.method public abstract awaitNextStablePresentationUpdate(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract callAsyncJavaScript(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract evaluateJavaScript(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract getTint(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract isContentLoaded()Z
.end method

.method public abstract loadRequest(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
            "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract sendJSRequest(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract setIsContentLoaded()V
.end method

.method public abstract setUpRefreshControl()V
.end method

.method public abstract takeSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract tearDownRefreshControl()V
.end method

.method public abstract updateUserScripts(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method
