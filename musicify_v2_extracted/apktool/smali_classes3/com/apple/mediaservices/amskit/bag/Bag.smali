.class public interface abstract Lcom/apple/mediaservices/amskit/bag/Bag;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008v\u0018\u00002\u00020\u0001J\u0016\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000c\u001a\u00020\rH\'J\u0016\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u000c\u001a\u00020\rH\'J\u0016\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000c\u001a\u00020\rH\'J\u0016\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u000c\u001a\u00020\rH\'J\u0016\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\u000c\u001a\u00020\rH\'J\u0016\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u000c\u001a\u00020\rH\'J\u0016\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00170\n2\u0006\u0010\u000c\u001a\u00020\rH\'J\u0008\u0010\u0018\u001a\u00020\u0010H\'R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0008\u0082\u0001\u0002\u0019\u001a\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u001b\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "",
        "expiry",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "getExpiry",
        "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "isExpired",
        "",
        "()Z",
        "arrayForKey",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;",
        "key",
        "",
        "boolForKey",
        "dictionaryForKey",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "doubleForKey",
        "",
        "intForKey",
        "",
        "stringForKey",
        "urlForKey",
        "Ljava/net/URL;",
        "getUnderlyingMap",
        "Lcom/apple/mediaservices/amskit/bag/BagImpl;",
        "Lcom/apple/mediaservices/amskit/bag/BagStub;",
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
.method public abstract arrayForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;",
            ">;"
        }
    .end annotation
.end method

.method public abstract boolForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end method

.method public abstract dictionaryForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;"
        }
    .end annotation
.end method

.method public abstract doubleForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getExpiry()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
.end method

.method public abstract getUnderlyingMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
.end method

.method public abstract intForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end method

.method public abstract isExpired()Z
.end method

.method public abstract stringForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract urlForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/net/URL;",
            ">;"
        }
    .end annotation
.end method
