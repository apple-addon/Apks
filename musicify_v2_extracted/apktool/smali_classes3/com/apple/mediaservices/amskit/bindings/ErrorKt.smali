.class public final Lcom/apple/mediaservices/amskit/bindings/ErrorKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u00a8\u0006\u0004"
    }
    d2 = {
        "makeException",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "error",
        "Lcom/apple/mediaservices/amskit/bindings/Error;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic access$makeException(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/AMSException;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ErrorKt;->makeException(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final makeException(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/AMSException;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->cause()Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/bindings/ErrorKt;->makeException(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    move-object v5, v0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :goto_1
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->code()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->what()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->toErrorChainString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    new-instance v6, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Error;->getUserInfo()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-direct {v6, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    .line 36
    .line 37
    .line 38
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 39
    .line 40
    .line 41
    return-object v1
.end method
