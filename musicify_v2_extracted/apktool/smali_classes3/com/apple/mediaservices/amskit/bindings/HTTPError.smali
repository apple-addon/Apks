.class public final Lcom/apple/mediaservices/amskit/bindings/HTTPError;
.super Lcom/apple/mediaservices/amskit/bindings/Error;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u00020\u0001B\u0011\u0008\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0008\u0010\u0008\u001a\u00020\tH\u0016\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/HTTPError;",
        "Lcom/apple/mediaservices/amskit/bindings/Error;",
        "pointer",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "(Lorg/bytedeco/javacpp/Pointer;)V",
        "getMetrics",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;",
        "toException",
        "Lcom/apple/mediaservices/amskit/AMSException;",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::HTTPError"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/URL Handling/HTTPError.hpp"
    }
.end annotation


# direct methods
.method private constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final native getMetrics()Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public toException()Lcom/apple/mediaservices/amskit/AMSException;
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/HTTPException;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->code()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->what()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->category()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->toErrorChainString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->cause()Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/bindings/Error;->toException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v5, 0x0

    .line 31
    :goto_0
    new-instance v6, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->getUserInfo()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    invoke-direct {v6, v7}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    .line 38
    .line 39
    .line 40
    sget-object v7, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->Companion:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPError;->getMetrics()Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {v7, p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;->fromNative$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/HTTPException;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method
