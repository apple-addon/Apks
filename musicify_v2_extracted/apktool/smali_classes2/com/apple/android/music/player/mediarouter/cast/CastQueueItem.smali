.class public Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private containerId:Ljava/lang/String;

.field private id:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    instance-of v2, p1, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;

    .line 10
    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    return v1

    .line 14
    :cond_2
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->id:Ljava/lang/String;

    .line 15
    .line 16
    if-nez v2, :cond_3

    .line 17
    .line 18
    move-object v3, p1

    .line 19
    check-cast v3, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;

    .line 20
    .line 21
    iget-object v3, v3, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->id:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v3, :cond_3

    .line 24
    .line 25
    return v1

    .line 26
    :cond_3
    if-eqz v2, :cond_4

    .line 27
    .line 28
    move-object v3, p1

    .line 29
    check-cast v3, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;

    .line 30
    .line 31
    iget-object v3, v3, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->id:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_4

    .line 38
    .line 39
    return v1

    .line 40
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->containerId:Ljava/lang/String;

    .line 41
    .line 42
    if-nez p0, :cond_5

    .line 43
    .line 44
    move-object v2, p1

    .line 45
    check-cast v2, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;

    .line 46
    .line 47
    iget-object v2, v2, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->containerId:Ljava/lang/String;

    .line 48
    .line 49
    if-eqz v2, :cond_5

    .line 50
    .line 51
    return v1

    .line 52
    :cond_5
    if-eqz p0, :cond_6

    .line 53
    .line 54
    check-cast p1, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;

    .line 55
    .line 56
    iget-object p1, p1, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->containerId:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-nez p0, :cond_6

    .line 63
    .line 64
    return v1

    .line 65
    :cond_6
    return v0
.end method

.method public getContainerId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit16 v0, v0, 0x20f

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/16 v0, 0x11

    .line 13
    .line 14
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastQueueItem;->containerId:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    mul-int/lit8 v0, v0, 0x1f

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    add-int/2addr p0, v0

    .line 25
    return p0

    .line 26
    :cond_1
    return v0
.end method
