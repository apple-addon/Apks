.class public interface abstract Lcom/apple/mediaservices/amskit/bindings/Expected;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;,
        Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;,
        Lcom/apple/mediaservices/amskit/bindings/Expected$Success;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008v\u0018\u0000 \u000e*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u0003\u000c\r\u000eJ\r\u0010\u0003\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00018\u0000H\'\u00a2\u0006\u0002\u0010\u0004J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\'R\u0012\u0010\u0008\u001a\u00020\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\nR\u0012\u0010\u000b\u001a\u00020\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\n\u0082\u0001\u0002\u000f\u0010\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0011\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "T",
        "",
        "getOrThrow",
        "()Ljava/lang/Object;",
        "getOrNull",
        "exceptionOrNull",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "isFailure",
        "",
        "()Z",
        "isSuccess",
        "Failure",
        "Success",
        "Companion",
        "Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;",
        "Lcom/apple/mediaservices/amskit/bindings/Expected$Success;",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->$$INSTANCE:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract exceptionOrNull()Lcom/apple/mediaservices/amskit/AMSException;
.end method

.method public abstract getOrNull()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public abstract getOrThrow()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amskit/AMSException;
        }
    .end annotation
.end method

.method public abstract isFailure()Z
.end method

.method public abstract isSuccess()Z
.end method
