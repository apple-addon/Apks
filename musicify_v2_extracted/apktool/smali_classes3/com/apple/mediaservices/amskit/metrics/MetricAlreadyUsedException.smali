.class final Lcom/apple/mediaservices/amskit/metrics/MetricAlreadyUsedException;
.super Lcom/apple/mediaservices/amskit/AMSException;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/metrics/MetricAlreadyUsedException;",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "<init>",
        "()V",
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


# direct methods
.method public constructor <init>()V
    .locals 11

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->inconsistentState:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 2
    .line 3
    iget v0, v0, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->value:I

    .line 4
    .line 5
    int-to-long v2, v0

    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->jni()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    const/16 v9, 0x30

    .line 13
    .line 14
    const/4 v10, 0x0

    .line 15
    const-string v4, "Metric was already used"

    .line 16
    .line 17
    const-string v6, ""

    .line 18
    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    move-object v1, p0

    .line 22
    invoke-direct/range {v1 .. v10}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
