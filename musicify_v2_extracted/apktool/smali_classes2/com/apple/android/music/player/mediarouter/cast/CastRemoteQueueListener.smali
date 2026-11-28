.class public final Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;
.super Lde/d$a;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0015\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u000f\u0010\n\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;",
        "Lde/d$a;",
        "Lde/d;",
        "mediaQueue",
        "<init>",
        "(Lde/d;)V",
        "",
        "mediaQueueWillChange",
        "()V",
        "mediaQueueChanged",
        "itemsReloaded",
        "",
        "insertIndex",
        "insertCount",
        "itemsInsertedInRange",
        "(II)V",
        "",
        "indexes",
        "itemsUpdatedAtIndexes",
        "([I)V",
        "itemsRemovedAtIndexes",
        "Lde/d;",
        "getMediaQueue",
        "()Lde/d;",
        "",
        "TAG",
        "Ljava/lang/String;",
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
.field public static final $stable:I = 0x8


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final mediaQueue:Lde/d;


# direct methods
.method public constructor <init>(Lde/d;)V
    .locals 1

    .line 1
    const-string v0, "mediaQueue"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lde/d$a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;->mediaQueue:Lde/d;

    .line 10
    .line 11
    const-string p1, "CastQueueListener"

    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;->TAG:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final getMediaQueue()Lde/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;->mediaQueue:Lde/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public itemsInsertedInRange(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public itemsReloaded()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;->mediaQueue:Lde/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lde/d;->b()I

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;->mediaQueue:Lde/d;

    .line 7
    .line 8
    invoke-virtual {p0}, Lde/d;->c()[I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public itemsRemovedAtIndexes([I)V
    .locals 2

    .line 1
    const-string p0, "indexes"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length p0, p1

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-ge v0, p0, :cond_0

    .line 9
    .line 10
    aget v1, p1, v0

    .line 11
    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public itemsUpdatedAtIndexes([I)V
    .locals 4

    .line 1
    const-string v0, "indexes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lde/d$a;->itemsUpdatedAtIndexes([I)V

    .line 7
    .line 8
    .line 9
    array-length v0, p1

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    aget v2, p1, v1

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;->mediaQueue:Lde/d;

    .line 16
    .line 17
    invoke-virtual {v3, v2}, Lde/d;->d(I)I

    .line 18
    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public mediaQueueChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;->mediaQueue:Lde/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lde/d;->b()I

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;->mediaQueue:Lde/d;

    .line 7
    .line 8
    invoke-virtual {p0}, Lde/d;->c()[I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public mediaQueueWillChange()V
    .locals 0

    .line 1
    return-void
.end method
