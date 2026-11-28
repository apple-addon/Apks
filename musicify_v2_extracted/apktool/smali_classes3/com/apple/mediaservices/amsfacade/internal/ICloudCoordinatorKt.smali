.class public final Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinatorKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "",
        "exception",
        "LFj/i;",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "amsErrorsSequence",
        "(Ljava/lang/Throwable;)LFj/i;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "app_fuseRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AmsICloudCoordinator"


# direct methods
.method public static final synthetic access$amsErrorsSequence(Ljava/lang/Throwable;)LFj/i;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinatorKt;->amsErrorsSequence(Ljava/lang/Throwable;)LFj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final amsErrorsSequence(Ljava/lang/Throwable;)LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            ")",
            "LFj/i<",
            "Lcom/apple/mediaservices/amskit/AMSException;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinatorKt$amsErrorsSequence$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinatorKt$amsErrorsSequence$1;-><init>(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LFj/l;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LFj/l;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method
