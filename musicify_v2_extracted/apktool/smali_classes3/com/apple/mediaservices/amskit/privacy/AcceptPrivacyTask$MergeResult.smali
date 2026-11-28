.class public final Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MergeResult"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\tR\u0011\u0010\u000c\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\t\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;",
        "",
        "intValue",
        "",
        "<init>",
        "(I)V",
        "hasLocalMissing",
        "",
        "getHasLocalMissing",
        "()Z",
        "hasRemoteMissing",
        "getHasRemoteMissing",
        "isSame",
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


# instance fields
.field private final intValue:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;->intValue:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getHasLocalMissing()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;->intValue:I

    .line 2
    .line 3
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->localMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 4
    .line 5
    iget v0, v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

    .line 6
    .line 7
    and-int/2addr p0, v0

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final getHasRemoteMissing()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;->intValue:I

    .line 2
    .line 3
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->remoteMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 4
    .line 5
    iget v0, v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

    .line 6
    .line 7
    and-int/2addr p0, v0

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final isSame()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;->intValue:I

    .line 2
    .line 3
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->same:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 4
    .line 5
    iget v0, v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method
