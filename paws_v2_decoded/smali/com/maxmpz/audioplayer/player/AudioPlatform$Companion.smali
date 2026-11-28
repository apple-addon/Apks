.class public final Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/maxmpz/audioplayer/player/AudioPlatform;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method private final native native_get_init_flags()J
.end method


# virtual methods
.method public final B()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->В()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x100000000000L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    and-long/2addr v0, v2

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final В()J
    .locals 5

    .line 1
    sget-wide v0, Lcom/maxmpz/audioplayer/player/AudioPlatform;->А:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lׅ/yn1;->С()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->native_get_init_flags()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    sput-wide v0, Lcom/maxmpz/audioplayer/player/AudioPlatform;->А:J

    .line 20
    .line 21
    :cond_0
    sget-wide v0, Lcom/maxmpz/audioplayer/player/AudioPlatform;->А:J

    .line 22
    .line 23
    return-wide v0
.end method
