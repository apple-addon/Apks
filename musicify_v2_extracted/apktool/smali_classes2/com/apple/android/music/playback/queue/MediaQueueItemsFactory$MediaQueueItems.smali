.class public final Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MediaQueueItems"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0011\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0010\u0008\u0087\u0008\u0018\u00002\u00020\u0001BC\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u00c2\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJL\u0010\u001c\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000bH\u00c6\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u00d6\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007H\u00d6\u0001\u00a2\u0006\u0004\u0008!\u0010\u0017J\u001a\u0010#\u001a\u00020\u000b2\u0008\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010%\u001a\u0004\u0008&\u0010\u0015R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\'R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010(\u001a\u0004\u0008)\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010*\u001a\u0004\u0008+\u0010\u0019R\u0017\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010,\u001a\u0004\u0008-\u0010\u001b\u00a8\u0006."
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;",
        "",
        "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
        "playbackQueueManager",
        "",
        "Lbe/n;",
        "items",
        "",
        "startQueueIndex",
        "",
        "startPlaybackPosition",
        "",
        "playWhenReady",
        "<init>",
        "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)V",
        "component2",
        "()Ljava/util/List;",
        "",
        "getItems",
        "()[Lbe/n;",
        "component1",
        "()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
        "component3",
        "()I",
        "component4",
        "()J",
        "component5",
        "()Z",
        "copy",
        "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
        "getPlaybackQueueManager",
        "Ljava/util/List;",
        "I",
        "getStartQueueIndex",
        "J",
        "getStartPlaybackPosition",
        "Z",
        "getPlayWhenReady",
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
.field private final items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lbe/n;",
            ">;"
        }
    .end annotation
.end field

.field private final playWhenReady:Z

.field private final playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

.field private final startPlaybackPosition:J

.field private final startQueueIndex:I


# direct methods
.method public constructor <init>()V
    .locals 9

    .line 1
    const/16 v7, 0x1f

    const/4 v8, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
            "Ljava/util/List<",
            "+",
            "Lbe/n;",
            ">;IJZ)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->items:Ljava/util/List;

    .line 5
    iput p3, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startQueueIndex:I

    .line 6
    iput-wide p4, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startPlaybackPosition:J

    .line 7
    iput-boolean p6, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playWhenReady:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p8, p7, 0x1

    const/4 v0, 0x0

    if-eqz p8, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p8, p7, 0x2

    if-eqz p8, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p8, p7, 0x4

    const/4 v0, 0x0

    if-eqz p8, :cond_2

    move p3, v0

    :cond_2
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_3

    const-wide/16 p4, 0x0

    :cond_3
    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_4

    move p6, v0

    .line 8
    :cond_4
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)V

    return-void
.end method

.method private final component2()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lbe/n;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->items:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZILjava/lang/Object;)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;
    .locals 0

    .line 1
    and-int/lit8 p8, p7, 0x1

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p8, p7, 0x2

    .line 8
    .line 9
    if-eqz p8, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->items:Ljava/util/List;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p8, p7, 0x4

    .line 14
    .line 15
    if-eqz p8, :cond_2

    .line 16
    .line 17
    iget p3, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startQueueIndex:I

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p8, p7, 0x8

    .line 20
    .line 21
    if-eqz p8, :cond_3

    .line 22
    .line 23
    iget-wide p4, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startPlaybackPosition:J

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p7, p7, 0x10

    .line 26
    .line 27
    if-eqz p7, :cond_4

    .line 28
    .line 29
    iget-boolean p6, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playWhenReady:Z

    .line 30
    .line 31
    :cond_4
    move p8, p6

    .line 32
    move-wide p6, p4

    .line 33
    move-object p4, p2

    .line 34
    move p5, p3

    .line 35
    move-object p2, p0

    .line 36
    move-object p3, p1

    .line 37
    invoke-virtual/range {p2 .. p8}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->copy(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startQueueIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public final component4()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startPlaybackPosition:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component5()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playWhenReady:Z

    .line 2
    .line 3
    return p0
.end method

.method public final copy(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
            "Ljava/util/List<",
            "+",
            "Lbe/n;",
            ">;IJZ)",
            "Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->items:Ljava/util/List;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->items:Ljava/util/List;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget v1, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startQueueIndex:I

    .line 36
    .line 37
    iget v3, p1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startQueueIndex:I

    .line 38
    .line 39
    if-eq v1, v3, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-wide v3, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startPlaybackPosition:J

    .line 43
    .line 44
    iget-wide v5, p1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startPlaybackPosition:J

    .line 45
    .line 46
    cmp-long v1, v3, v5

    .line 47
    .line 48
    if-eqz v1, :cond_5

    .line 49
    .line 50
    return v2

    .line 51
    :cond_5
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playWhenReady:Z

    .line 52
    .line 53
    iget-boolean p1, p1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playWhenReady:Z

    .line 54
    .line 55
    if-eq p0, p1, :cond_6

    .line 56
    .line 57
    return v2

    .line 58
    :cond_6
    return v0
.end method

.method public final getItems()[Lbe/n;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->items:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p0, Ljava/util/Collection;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    new-array v0, v0, [Lbe/n;

    .line 9
    .line 10
    invoke-interface {p0, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, [Lbe/n;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final getPlayWhenReady()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playWhenReady:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStartPlaybackPosition()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startPlaybackPosition:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getStartQueueIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startQueueIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    mul-int/2addr v0, v2

    .line 15
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->items:Ljava/util/List;

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    :goto_1
    add-int/2addr v0, v1

    .line 25
    mul-int/2addr v0, v2

    .line 26
    iget v1, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startQueueIndex:I

    .line 27
    .line 28
    invoke-static {v1, v0, v2}, LI/W;->a(III)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget-wide v3, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startPlaybackPosition:J

    .line 33
    .line 34
    invoke-static {v0, v2, v3, v4}, LF9/h;->b(IIJ)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playWhenReady:Z

    .line 39
    .line 40
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    add-int/2addr p0, v0

    .line 45
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->items:Ljava/util/List;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startQueueIndex:I

    .line 6
    .line 7
    iget-wide v3, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->startPlaybackPosition:J

    .line 8
    .line 9
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->playWhenReady:Z

    .line 10
    .line 11
    new-instance v5, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v6, "MediaQueueItems(playbackQueueManager="

    .line 14
    .line 15
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, ", items="

    .line 22
    .line 23
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, ", startQueueIndex="

    .line 30
    .line 31
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, ", startPlaybackPosition="

    .line 38
    .line 39
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, ", playWhenReady="

    .line 46
    .line 47
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string p0, ")"

    .line 54
    .line 55
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method
