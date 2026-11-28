.class public final Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;
.super Lce/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "TransferCallback"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u001f\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;",
        "Lce/m;",
        "<init>",
        "()V",
        "",
        "transferFailedReason",
        "",
        "failedString",
        "(I)Ljava/lang/String;",
        "transferType",
        "typeString",
        "",
        "onTransferFailed",
        "(II)V",
        "Lbe/q;",
        "sessionState",
        "onTransferred",
        "(ILbe/q;)V",
        "onTransferring",
        "(I)V",
        "app_fuseRelease"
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
.field public static final $stable:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lce/m;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final failedString(I)Ljava/lang/String;
    .locals 0

    .line 1
    const/16 p0, 0x64

    .line 2
    .line 3
    if-eq p1, p0, :cond_1

    .line 4
    .line 5
    const/16 p0, 0x65

    .line 6
    .line 7
    if-eq p1, p0, :cond_0

    .line 8
    .line 9
    const-string p0, "UNKNOWN"

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p0, "TIMEOUT"

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    const-string p0, "STORE_SESSION_STATE"

    .line 16
    .line 17
    return-object p0
.end method

.method private final typeString(I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    const-string p0, "REMOTE_TO_LOCAL"

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_0
    const-string p0, "UNKNOWN"

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public onTransferFailed(II)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;->typeString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;->failedString(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onTransferred(ILbe/q;)V
    .locals 1

    .line 1
    const-string v0, "sessionState"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;->typeString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onTransferring(I)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;->typeString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    return-void
.end method
