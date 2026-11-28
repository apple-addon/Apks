.class public final Lcom/apple/android/music/player/L0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/apple/android/music/player/L0;

.field public static final b:LAh/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/L0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 7
    .line 8
    new-instance v0, LAh/a;

    .line 9
    .line 10
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/player/L0;->b:LAh/a;

    .line 14
    .line 15
    return-void
.end method

.method public static A(Lcom/apple/android/music/model/CollectionItemView;IZLF9/a;Landroid/content/Context;Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    invoke-static {v0, p0}, Lcom/apple/android/music/player/L0;->e(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-static {p4, p0}, Lcom/apple/android/music/player/L0;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->g(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    :cond_3
    new-instance v1, Lcom/apple/android/music/player/L0$j;

    .line 31
    .line 32
    move v6, p1

    .line 33
    move v5, p2

    .line 34
    move-object v2, p3

    .line 35
    move-object v4, p4

    .line 36
    move-object v3, p5

    .line 37
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/L0$j;-><init>(LF9/a;Ljava/lang/String;Landroid/content/Context;ZI)V

    .line 38
    .line 39
    .line 40
    invoke-static {p0, v4, v1}, Lcom/apple/android/music/player/L0;->d(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lw2/a;)Z

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static B(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;LN8/f;)V
    .locals 3

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eq v0, v1, :cond_2

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq v0, v1, :cond_2

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq v0, v1, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    const/16 v1, 0x9

    .line 26
    .line 27
    if-eq v0, v1, :cond_0

    .line 28
    .line 29
    const/16 p2, 0x1e

    .line 30
    .line 31
    if-eq v0, p2, :cond_2

    .line 32
    .line 33
    const/16 p2, 0x21

    .line 34
    .line 35
    if-eq v0, p2, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/L0;->I(Ljava/lang/String;Landroid/content/Context;LN8/f;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-virtual {p0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object p2, LF9/a;->h:LF9/a;

    .line 51
    .line 52
    invoke-static {p2, p1, p0}, Lcom/apple/android/music/player/L0;->q(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    invoke-virtual {p0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const/4 p2, 0x0

    .line 61
    new-array v0, p2, [Landroid/util/Pair;

    .line 62
    .line 63
    invoke-static {p0, p1, p2, v2, v0}, Lcom/apple/android/music/player/L0;->t(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    :goto_0
    return-void
.end method

.method public static final C(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LF9/a;ILcom/apple/android/music/player/a1;)V
    .locals 9

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    if-eqz p4, :cond_0

    .line 18
    .line 19
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {p4, v0}, Lcom/apple/android/music/player/a1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    invoke-static {v0, p0}, Lcom/apple/android/music/player/L0;->e(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    if-eqz p4, :cond_1

    .line 32
    .line 33
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p4, v1}, Lcom/apple/android/music/player/a1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->O(Landroid/content/Context;)LNj/G;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    new-instance v2, Lcom/apple/android/music/player/R0;

    .line 43
    .line 44
    const/4 v8, 0x0

    .line 45
    move-object v3, p0

    .line 46
    move-object v4, p1

    .line 47
    move-object v6, p2

    .line 48
    move v5, p3

    .line 49
    move-object v7, p4

    .line 50
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/player/R0;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ILF9/a;Lcom/apple/android/music/player/a1;Lkotlin/coroutines/Continuation;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x3

    .line 54
    invoke-static {v1, v0, v0, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public static final D(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
    .locals 7

    .line 1
    const-string v0, "queueItemProvider"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 12
    .line 13
    .line 14
    invoke-interface {p3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 15
    .line 16
    .line 17
    invoke-interface {p3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 18
    .line 19
    .line 20
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/player/L0;->T(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 34
    .line 35
    invoke-direct {v2, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object p2, Lia/a;->a:Lia/a;

    .line 39
    .line 40
    new-instance v1, Lcom/apple/android/music/player/L0$k;

    .line 41
    .line 42
    move v4, p0

    .line 43
    move v5, p1

    .line 44
    move-object v3, p3

    .line 45
    move v6, p4

    .line 46
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/L0$k;-><init>(Ljava/lang/ref/WeakReference;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IIZ)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Lia/a;->c(Lia/a$a;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public static synthetic E(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
    .locals 0

    .line 1
    and-int/lit8 p1, p1, 0x8

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    :cond_0
    const/4 p1, -0x1

    .line 7
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/player/L0;->D(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static final varargs F(LN8/f;Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;[Landroid/util/Pair;)V
    .locals 9

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "targetType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "actionDetailItems"

    .line 12
    .line 13
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    if-nez p3, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/player/L0;->j()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {p3}, Lcom/apple/android/music/player/L0;->M(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-static {p3}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->h(Landroid/content/Context;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_3

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    invoke-static {p1, p3}, Lcom/apple/android/music/player/L0;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_4

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getIsMediaKindVideo()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_5

    .line 73
    .line 74
    :goto_0
    return-void

    .line 75
    :cond_5
    new-instance v1, Lcom/apple/android/music/player/T0;

    .line 76
    .line 77
    move-object v2, p0

    .line 78
    move-object v3, p1

    .line 79
    move-object v4, p2

    .line 80
    move-object v5, p3

    .line 81
    move-object v6, p4

    .line 82
    move-object v7, p5

    .line 83
    move-object v8, p6

    .line 84
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/player/T0;-><init>(LN8/f;Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;[Landroid/util/Pair;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v5, v3, v1}, Lcom/apple/android/music/player/L0;->d(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lw2/a;)Z

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public static final G(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LN8/f$a;

    .line 7
    .line 8
    invoke-direct {v0}, LN8/f$a;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-boolean p2, v0, LN8/f$a;->a:Z

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    iput-boolean p2, v0, LN8/f$a;->b:Z

    .line 15
    .line 16
    invoke-virtual {v0}, LN8/f$a;->a()LN8/f;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-static {p1, p0, p2}, Lcom/apple/android/music/player/L0;->H(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LN8/f;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static H(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LN8/f;)V
    .locals 8

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 7
    .line 8
    iget-boolean v0, p2, LN8/f;->a:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-string v0, "transient"

    .line 13
    .line 14
    :goto_0
    move-object v5, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    goto :goto_0

    .line 18
    :goto_1
    const/4 v0, 0x0

    .line 19
    new-array v7, v0, [Landroid/util/Pair;

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    move-object v4, p0

    .line 23
    move-object v2, p1

    .line 24
    move-object v1, p2

    .line 25
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/player/L0;->F(LN8/f;Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;[Landroid/util/Pair;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static final I(Ljava/lang/String;Landroid/content/Context;LN8/f;)V
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p0, :cond_3

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_3

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    new-instance v0, Lcom/apple/android/music/model/RadioStation;

    .line 39
    .line 40
    invoke-direct {v0}, Lcom/apple/android/music/model/RadioStation;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v1, "id"

    .line 44
    .line 45
    const/4 v2, 0x6

    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-static {p0, v1, v3, v3, v2}, LGj/A;->O(Ljava/lang/CharSequence;Ljava/lang/String;IZI)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    const/4 v2, -0x1

    .line 52
    if-eq v1, v2, :cond_2

    .line 53
    .line 54
    add-int/lit8 v1, v1, 0x2

    .line 55
    .line 56
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string v1, "substring(...)"

    .line 61
    .line 62
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_3

    .line 80
    .line 81
    new-instance p0, LN8/f$a;

    .line 82
    .line 83
    invoke-direct {p0}, LN8/f$a;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-boolean v3, p0, LN8/f$a;->a:Z

    .line 87
    .line 88
    const/4 v1, 0x1

    .line 89
    iput-boolean v1, p0, LN8/f$a;->b:Z

    .line 90
    .line 91
    invoke-virtual {p0}, LN8/f$a;->a()LN8/f;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    iget-object p0, p0, LN8/f;->c:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/BaseCollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    :goto_1
    if-eqz v0, :cond_4

    .line 101
    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    if-eqz p0, :cond_4

    .line 107
    .line 108
    iget-object p0, p2, LN8/f;->c:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/BaseCollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v0, p1, p2}, Lcom/apple/android/music/player/L0;->H(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LN8/f;)V

    .line 114
    .line 115
    .line 116
    :cond_4
    return-void
.end method

.method public static J(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, LN8/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN8/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, LN8/f$a;->a:Z

    .line 8
    .line 9
    iput-boolean v1, v0, LN8/f$a;->b:Z

    .line 10
    .line 11
    invoke-virtual {v0}, LN8/f$a;->a()LN8/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, p0, v0}, Lcom/apple/android/music/player/L0;->I(Ljava/lang/String;Landroid/content/Context;LN8/f;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static final K(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V
    .locals 11

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v1, -0x1

    .line 13
    const/4 v7, 0x1

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    move-object v4, p0

    .line 17
    move-object v2, p1

    .line 18
    move-object v3, p2

    .line 19
    move v10, p3

    .line 20
    move-object v6, p4

    .line 21
    invoke-static/range {v1 .. v10}, Lcom/apple/android/music/player/L0;->r(ILF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;ZZZZ)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static final L(LF9/a;Landroid/content/Context;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, -0x1

    .line 13
    const/4 v3, 0x1

    .line 14
    move-object v4, p0

    .line 15
    move-object v5, p1

    .line 16
    move-object v6, p2

    .line 17
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player/L0;->A(Lcom/apple/android/music/model/CollectionItemView;IZLF9/a;Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static M(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/16 v1, 0x9

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-eq v0, v1, :cond_4

    .line 16
    .line 17
    const/16 v1, 0xe

    .line 18
    .line 19
    if-eq v0, v1, :cond_7

    .line 20
    .line 21
    const/16 v1, 0x1b

    .line 22
    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    const/16 p0, 0x1f

    .line 26
    .line 27
    if-eq v0, p0, :cond_7

    .line 28
    .line 29
    const/16 p0, 0x2a

    .line 30
    .line 31
    if-eq v0, p0, :cond_7

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    instance-of v0, p0, Lcom/apple/android/music/model/TvEpisode;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    check-cast p0, Lcom/apple/android/music/model/TvEpisode;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    move-object p0, v1

    .line 43
    :goto_0
    if-eqz p0, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/model/TvEpisode;->getVideoSubType()Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :cond_3
    if-eqz v1, :cond_5

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/model/TvEpisode;->getVideoSubType()Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    sget-object v0, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->TRAILER:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 56
    .line 57
    if-ne p0, v0, :cond_5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    instance-of v0, p0, Lcom/apple/android/music/model/RadioStation;

    .line 61
    .line 62
    if-eqz v0, :cond_7

    .line 63
    .line 64
    check-cast p0, Lcom/apple/android/music/model/RadioStation;

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->getStreamingRadioSubType()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v1, "EPISODE"

    .line 71
    .line 72
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_6

    .line 77
    .line 78
    :cond_5
    :goto_1
    return v2

    .line 79
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    xor-int/2addr p0, v2

    .line 84
    return p0

    .line 85
    :cond_7
    :goto_2
    const/4 p0, 0x0

    .line 86
    return p0
.end method

.method public static final N(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V
    .locals 11

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v1, -0x1

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x1

    .line 15
    const/4 v9, 0x0

    .line 16
    move-object v4, p0

    .line 17
    move-object v2, p1

    .line 18
    move-object v3, p2

    .line 19
    move v10, p3

    .line 20
    move-object v6, p4

    .line 21
    invoke-static/range {v1 .. v10}, Lcom/apple/android/music/player/L0;->r(ILF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;ZZZZ)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static O(Landroid/content/Context;)LNj/G;
    .locals 1

    .line 1
    instance-of v0, p0, Le/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Landroidx/lifecycle/C;

    .line 6
    .line 7
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, LNj/Y;->b:LNj/T0;

    .line 13
    .line 14
    invoke-static {p0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final P(Landroid/content/Context;Z)V
    .locals 2

    .line 1
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 2
    .line 3
    instance-of p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p0, Landroid/os/Bundle;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {p0, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 14
    .line 15
    .line 16
    const-string v1, "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED"

    .line 17
    .line 18
    invoke-virtual {p0, v1, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    new-instance p1, LJ4/r4;

    .line 22
    .line 23
    const-string v1, "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK"

    .line 24
    .line 25
    invoke-direct {p1, v1, p0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p1, p0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public static final Q(I)V
    .locals 2

    .line 1
    const-string v0, "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION_ARG_ENABLED"

    .line 2
    .line 3
    invoke-static {p0, v0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, LJ4/r4;

    .line 8
    .line 9
    const-string v1, "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION"

    .line 10
    .line 11
    invoke-direct {v0, v1, p0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, Lia/a;->f:LJ4/x;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1, v0, p0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public static final R(Landroidx/fragment/app/t;Z)V
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    const/16 v0, 0x80

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/Window;->addFlags(I)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0, v0}, Landroid/view/Window;->clearFlags(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public static final S(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;)Lcom/apple/android/music/commerce/fragments/b;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x3

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;->getQueueItemProvider()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/Q;

    .line 12
    .line 13
    invoke-direct {v3, v2, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/Q;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    new-instance v4, Lcom/apple/android/music/common/activity/k;

    .line 17
    .line 18
    invoke-direct {v4, v2, v1}, Lcom/apple/android/music/common/activity/k;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    new-instance v5, Lcom/apple/android/music/mli/b;

    .line 22
    .line 23
    invoke-direct {v5, v2, v0}, Lcom/apple/android/music/mli/b;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    new-instance v6, Lcom/apple/android/music/player/J0;

    .line 27
    .line 28
    invoke-direct {v6, v2}, Lcom/apple/android/music/player/J0;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;->getRemainingItemCount()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eq p1, v0, :cond_2

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    if-eq p1, v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    const v8, 0x7f12003f

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v8, p1, v7}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const p1, 0x7f140b83

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const p1, 0x7f140b82

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    new-instance v2, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 81
    .line 82
    .line 83
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 84
    .line 85
    const v7, 0x7f140b81

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    invoke-direct {v1, v7, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 99
    .line 100
    const v3, 0x7f140b80

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-direct {v1, v3, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 114
    .line 115
    const v3, 0x7f140295

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-direct {v1, v3, v5}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    invoke-static {v2, v1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    iput-object p1, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 130
    .line 131
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 132
    .line 133
    sget-object p1, Lcom/apple/android/music/commerce/fragments/b$e;->VERTICAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 134
    .line 135
    if-eqz p1, :cond_3

    .line 136
    .line 137
    iput-object p1, v1, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 138
    .line 139
    :cond_3
    iput-boolean v0, v1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 140
    .line 141
    iput-object v6, v1, Lcom/apple/android/music/commerce/fragments/b$c;->e:Landroid/content/DialogInterface$OnDismissListener;

    .line 142
    .line 143
    invoke-static {v1}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    const-string v0, "b"

    .line 152
    .line 153
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    return-object p1
.end method

.method public static T(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
    .locals 8

    .line 1
    sget-object v0, Lja/c;->a:Lja/c;

    .line 2
    .line 3
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 4
    .line 5
    sget-object v0, LXj/b;->b:LXj/b;

    .line 6
    .line 7
    new-instance v1, Lja/h;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lja/c$a;

    .line 19
    .line 20
    iget-boolean v1, v0, Lja/c$a;->a:Z

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    long-to-double v4, v4

    .line 29
    iget-wide v0, v0, Lja/c$a;->b:J

    .line 30
    .line 31
    long-to-double v0, v0

    .line 32
    const-wide v6, 0x41c2064200000000L    # 6.048E8

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    add-double/2addr v0, v6

    .line 38
    cmpg-double v0, v4, v0

    .line 39
    .line 40
    if-gez v0, :cond_0

    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :cond_0
    const-string v0, "activity"

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-string v1, "null cannot be cast to non-null type android.app.ActivityManager"

    .line 51
    .line 52
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    check-cast v0, Landroid/app/ActivityManager;

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/app/ActivityManager;->isBackgroundRestricted()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    new-instance v0, Ljava/lang/Exception;

    .line 64
    .line 65
    const-string v1, "Backround Optimizations is initialized"

    .line 66
    .line 67
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 74
    .line 75
    const v1, 0x7f140264

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/P;

    .line 83
    .line 84
    const/4 v5, 0x1

    .line 85
    invoke-direct {v4, p2, v5}, Lcom/apple/android/music/collection/mediaapi/fragment/P;-><init>(Ljava/lang/Object;I)V

    .line 86
    .line 87
    .line 88
    invoke-direct {v0, v1, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 89
    .line 90
    .line 91
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 92
    .line 93
    const v4, 0x7f140263

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-direct {v1, v4, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 101
    .line 102
    .line 103
    new-instance v3, Ljava/util/ArrayList;

    .line 104
    .line 105
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 115
    .line 116
    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 117
    .line 118
    .line 119
    iput-object v3, v0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 120
    .line 121
    const v1, 0x7f140265

    .line 122
    .line 123
    .line 124
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    iput-object v1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 129
    .line 130
    invoke-static {v0}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast p2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 135
    .line 136
    invoke-virtual {p2}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    const-string v1, "didShowIsBackgroundRestricted"

    .line 141
    .line 142
    invoke-virtual {v0, p2, v1}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    sget-object p2, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 146
    .line 147
    new-instance p2, LL9/a;

    .line 148
    .line 149
    const-string v0, "BackgroundRestrictedDialog"

    .line 150
    .line 151
    const/4 v1, 0x0

    .line 152
    const-string v4, ""

    .line 153
    .line 154
    invoke-direct {p2, v0, v3, v1, v4}, LL9/a;-><init>(Ljava/lang/String;Ljava/util/ArrayList;ILjava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v0, p2}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 162
    .line 163
    .line 164
    sget-object p2, Lja/c;->a:Lja/c;

    .line 165
    .line 166
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 174
    .line 175
    sget-object v1, Lja/c;->I:LO2/e$a;

    .line 176
    .line 177
    invoke-virtual {p2, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    :cond_1
    :goto_0
    invoke-interface {p3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 181
    .line 182
    .line 183
    new-instance p2, Landroid/os/Bundle;

    .line 184
    .line 185
    invoke-direct {p2, v2}, Landroid/os/Bundle;-><init>(I)V

    .line 186
    .line 187
    .line 188
    const-string v0, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 189
    .line 190
    invoke-virtual {p2, v0, p3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 191
    .line 192
    .line 193
    const-string p3, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 194
    .line 195
    invoke-virtual {p2, p3, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 196
    .line 197
    .line 198
    const-string p0, "com.apple.android.music.playback.action.ARGUMENT_FORCE_PLAY_LOCALLY"

    .line 199
    .line 200
    invoke-virtual {p2, p0, p4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 201
    .line 202
    .line 203
    const/4 p0, -0x1

    .line 204
    if-eq p1, p0, :cond_2

    .line 205
    .line 206
    const-string p0, "com.apple.android.music.playback.action.ACTION_ARGUMENT_START_PLAYBACK_POSITION"

    .line 207
    .line 208
    invoke-virtual {p2, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 209
    .line 210
    .line 211
    :cond_2
    new-instance p0, LJ4/r4;

    .line 212
    .line 213
    const-string p1, "com.apple.android.music.playback.action.PLAY_PROVIDER"

    .line 214
    .line 215
    invoke-direct {p0, p1, p2}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 216
    .line 217
    .line 218
    sget-object p1, Lia/a;->f:LJ4/x;

    .line 219
    .line 220
    if-eqz p1, :cond_3

    .line 221
    .line 222
    invoke-virtual {p1, p0, p2}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    :cond_3
    return-void
.end method

.method public static final a(Lcom/apple/android/music/player/L0;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lia/a;->f:LJ4/x;

    .line 5
    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const-string v1, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 18
    .line 19
    .line 20
    const-string p1, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    new-instance p1, LJ4/r4;

    .line 26
    .line 27
    const-string p2, "com.apple.android.music.playback.command.ADD_QUEUE_ITEMS"

    .line 28
    .line 29
    invoke-direct {p1, p2, v0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1, v0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static final b(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 3

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    invoke-static {v0, p2}, Lcom/apple/android/music/player/L0;->e(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->O(Landroid/content/Context;)LNj/G;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Lcom/apple/android/music/player/L0$a;

    .line 31
    .line 32
    invoke-direct {v2, p2, p1, p0, v0}, Lcom/apple/android/music/player/L0$a;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LF9/a;Lkotlin/coroutines/Continuation;)V

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x3

    .line 36
    invoke-static {v1, v0, v0, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static c(Landroid/content/Context;ZZZLw2/a;)Z
    .locals 2

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    if-nez p3, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-static {}, Lja/B;->a()Z

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-nez p3, :cond_3

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-interface {p0, p0, p4}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastVideoNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    if-eqz p2, :cond_2

    .line 32
    .line 33
    invoke-interface {p0, p0, p4}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastRadioNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-interface {p0, p0, p4}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    const/4 p0, 0x0

    .line 41
    return p0

    .line 42
    :cond_3
    :goto_1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-interface {p4, p0}, Lw2/a;->accept(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return v1

    .line 48
    :cond_4
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-interface {p4, p0}, Lw2/a;->accept(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return v1
.end method

.method public static d(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lw2/a;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_7

    .line 3
    .line 4
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    move v2, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v3

    .line 15
    :goto_0
    const/16 v4, 0x1e

    .line 16
    .line 17
    if-eq v1, v4, :cond_2

    .line 18
    .line 19
    const/16 v4, 0x1f

    .line 20
    .line 21
    if-eq v1, v4, :cond_2

    .line 22
    .line 23
    const/16 v4, 0x1b

    .line 24
    .line 25
    if-eq v1, v4, :cond_2

    .line 26
    .line 27
    const/16 v4, 0xe

    .line 28
    .line 29
    if-ne v1, v4, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v1, v3

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    :goto_1
    move v1, v0

    .line 35
    :goto_2
    instance-of v4, p0, Lcom/apple/android/music/model/RadioStation;

    .line 36
    .line 37
    if-eqz v4, :cond_3

    .line 38
    .line 39
    move-object v3, p0

    .line 40
    check-cast v3, Lcom/apple/android/music/model/RadioStation;

    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-virtual {v3}, Lcom/apple/android/music/model/RadioStation;->hasWidevineEncryption()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    move v6, v4

    .line 51
    move v4, v3

    .line 52
    move v3, v6

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    move v4, v3

    .line 55
    :goto_3
    instance-of v5, p0, Lcom/apple/android/music/model/RadioShow;

    .line 56
    .line 57
    if-eqz v5, :cond_4

    .line 58
    .line 59
    move v1, v0

    .line 60
    :cond_4
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->isAppleMusicLiveRadio(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-nez p0, :cond_6

    .line 69
    .line 70
    if-eqz v3, :cond_5

    .line 71
    .line 72
    if-eqz v4, :cond_5

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_5
    invoke-static {p1, v2, v3, v1, p2}, Lcom/apple/android/music/player/L0;->c(Landroid/content/Context;ZZZLw2/a;)Z

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    return p0

    .line 80
    :cond_6
    :goto_4
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-interface {p2, p0}, Lw2/a;->accept(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return v0

    .line 86
    :cond_7
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 87
    .line 88
    invoke-interface {p2, p0}, Lw2/a;->accept(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    return v0
.end method

.method public static e(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isArtistUploadedContent()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isPlayableContent()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    new-instance v1, Lcom/apple/android/music/common/event/ShowSongRevokedDialogEvent;

    .line 22
    .line 23
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return v0

    .line 33
    :cond_1
    if-eqz p0, :cond_2

    .line 34
    .line 35
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPlayableContent()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v1, Lcom/apple/android/music/common/event/ShowSongRevokedDialogEvent;

    .line 46
    .line 47
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 58
    return p0
.end method

.method public static f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 3

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    invoke-static {}, Lja/U;->c()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_4

    .line 14
    .line 15
    instance-of v0, p1, Lcom/apple/android/music/model/Album;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    move-object v0, p1

    .line 20
    check-cast v0, Lcom/apple/android/music/model/Album;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/model/AlbumCollectionItem;->isHasCleanTracks()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :cond_0
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitAgeVerificationRequired()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getExplicitBadgeTreatment()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "korea"

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    sget-object v0, Lja/L0;->p:Lai/t;

    .line 55
    .line 56
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, LQj/x0;

    .line 61
    .line 62
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_1

    .line 73
    .line 74
    instance-of v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 75
    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    new-instance v0, Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v1, "adamId"

    .line 84
    .line 85
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-object p1, p0

    .line 93
    check-cast p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 94
    .line 95
    new-instance v1, Lcom/apple/android/music/utils/K0;

    .line 96
    .line 97
    const-string v2, "korAgeVerificationUrl"

    .line 98
    .line 99
    invoke-direct {v1, v2}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    iput-object p0, v1, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 107
    .line 108
    const-string p0, ""

    .line 109
    .line 110
    iput-object p0, v1, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 111
    .line 112
    iput-object v0, v1, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 113
    .line 114
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_1
    instance-of p1, p0, Le/i;

    .line 119
    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    check-cast p0, Le/i;

    .line 123
    .line 124
    new-instance p1, Lcom/apple/android/music/player/L0$b;

    .line 125
    .line 126
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/L0$b;-><init>(Le/i;)V

    .line 127
    .line 128
    .line 129
    sget-object p1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 130
    .line 131
    const-class v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 132
    .line 133
    invoke-virtual {p1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    new-instance v0, Lcom/apple/android/music/player/L0$c;

    .line 138
    .line 139
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/L0$c;-><init>(Le/i;)V

    .line 140
    .line 141
    .line 142
    new-instance v0, Lcom/apple/android/music/player/L0$d;

    .line 143
    .line 144
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/L0$d;-><init>(Le/i;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    const-string v2, "factory"

    .line 160
    .line 161
    invoke-static {v1, v2, v0, v1, p0}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-interface {p1}, Lvi/d;->h()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    if-eqz v0, :cond_2

    .line 170
    .line 171
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 172
    .line 173
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {p0, v0, p1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 182
    .line 183
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 184
    .line 185
    const/16 v0, 0xe

    .line 186
    .line 187
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 192
    .line 193
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 194
    .line 195
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p0

    .line 199
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 200
    return p0

    .line 201
    :cond_4
    :goto_1
    const/4 p0, 0x1

    .line 202
    return p0
.end method

.method public static g(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    instance-of p0, p0, Lcom/apple/android/music/model/MusicVideo;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public static h(Landroid/content/Context;)Z
    .locals 2

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-static {p0}, Lgc/d;->i(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    invoke-static {p0}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lja/u0;->a()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-static {p0}, Lgc/d;->k(Landroid/content/Context;)V

    .line 32
    .line 33
    .line 34
    return v1

    .line 35
    :cond_1
    const/4 p0, 0x1

    .line 36
    return p0
.end method

.method public static i(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    sget-object v0, LQb/a;->a:LQb/a;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, LQb/a;->j()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lcom/apple/android/music/common/event/UpsellEvent;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/event/UpsellEvent;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Llh/b;->f(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return v0
.end method

.method public static j()Z
    .locals 4

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->k()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/apple/android/music/player/L0;->O(Landroid/content/Context;)LNj/G;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcom/apple/android/music/player/L0$e;

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x3

    .line 37
    invoke-static {v0, v3, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    return v0

    .line 42
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 43
    return v0
.end method

.method public static final k(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Ljava/lang/CharSequence;
    .locals 5

    .line 1
    const-string v0, "songInfo"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 7
    .line 8
    const v0, 0x7f140bf2

    .line 9
    .line 10
    .line 11
    const-string v1, "getString(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLanguage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {v1, p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getSongwriters(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    const-wide/16 v3, 0x0

    .line 40
    .line 41
    cmp-long v1, v1, v3

    .line 42
    .line 43
    if-lez v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    long-to-int v1, v1

    .line 50
    const/4 v2, 0x0

    .line 51
    :goto_0
    if-ge v2, v1, :cond_1

    .line 52
    .line 53
    if-lez v2, :cond_0

    .line 54
    .line 55
    const-string v3, ", "

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_0
    const-string v3, " "

    .line 59
    .line 60
    :goto_1
    invoke-static {v0, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    int-to-long v3, v2

    .line 65
    invoke-virtual {p0, v3, v4}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-static {v0, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    invoke-static {v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    const-string v0, "fromHtml(...)"

    .line 81
    .line 82
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_2
    const-string p0, ""

    .line 87
    .line 88
    return-object p0
.end method

.method public static l(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZILF9/a;Ljava/lang/String;)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    move/from16 v3, p6

    .line 8
    .line 9
    const-string v4, "context"

    .line 10
    .line 11
    move-object/from16 v5, p0

    .line 12
    .line 13
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    if-nez p7, :cond_0

    .line 17
    .line 18
    sget-object v4, LF9/a;->h:LF9/a;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object/from16 v4, p7

    .line 22
    .line 23
    :goto_0
    const/4 v6, 0x0

    .line 24
    if-eqz v0, :cond_17

    .line 25
    .line 26
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 30
    .line 31
    .line 32
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getLibraryContainerState()I

    .line 33
    .line 34
    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    invoke-interface/range {p2 .. p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-boolean v7, v4, LF9/a;->e:Z

    .line 41
    .line 42
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    if-eqz p5, :cond_2

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    const/4 v7, -0x1

    .line 53
    :goto_1
    if-eqz p8, :cond_4

    .line 54
    .line 55
    invoke-virtual/range {p8 .. p8}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-nez v8, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move-object/from16 v5, p8

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    :goto_2
    invoke-static {v5}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    :goto_3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    const/4 v9, 0x1

    .line 74
    if-eq v8, v9, :cond_14

    .line 75
    .line 76
    const/4 v9, 0x2

    .line 77
    if-eq v8, v9, :cond_14

    .line 78
    .line 79
    const/4 v9, 0x3

    .line 80
    const-string v10, "getChildren(...)"

    .line 81
    .line 82
    iget-wide v11, v4, LF9/a;->d:J

    .line 83
    .line 84
    iget v13, v4, LF9/a;->b:I

    .line 85
    .line 86
    iget-boolean v14, v4, LF9/a;->a:Z

    .line 87
    .line 88
    if-eq v8, v9, :cond_f

    .line 89
    .line 90
    const/4 v15, 0x4

    .line 91
    if-eq v8, v15, :cond_5

    .line 92
    .line 93
    const/4 v15, 0x5

    .line 94
    if-eq v8, v15, :cond_f

    .line 95
    .line 96
    const/16 v1, 0xe

    .line 97
    .line 98
    if-eq v8, v1, :cond_14

    .line 99
    .line 100
    const/16 v1, 0x1b

    .line 101
    .line 102
    if-eq v8, v1, :cond_14

    .line 103
    .line 104
    const/16 v1, 0x1e

    .line 105
    .line 106
    if-eq v8, v1, :cond_14

    .line 107
    .line 108
    const/16 v1, 0x24

    .line 109
    .line 110
    if-eq v8, v1, :cond_14

    .line 111
    .line 112
    const/16 v1, 0x2a

    .line 113
    .line 114
    if-eq v8, v1, :cond_14

    .line 115
    .line 116
    goto/16 :goto_5

    .line 117
    .line 118
    :cond_5
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_c

    .line 123
    .line 124
    if-eqz p2, :cond_6

    .line 125
    .line 126
    invoke-interface/range {p2 .. p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 127
    .line 128
    .line 129
    move-result-wide v8

    .line 130
    const-wide/16 v15, 0x0

    .line 131
    .line 132
    cmp-long v4, v8, v15

    .line 133
    .line 134
    if-nez v4, :cond_7

    .line 135
    .line 136
    :cond_6
    if-nez p2, :cond_9

    .line 137
    .line 138
    :cond_7
    instance-of v4, v0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 139
    .line 140
    if-eqz v4, :cond_8

    .line 141
    .line 142
    move-object v4, v0

    .line 143
    check-cast v4, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 144
    .line 145
    invoke-virtual {v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getVersionHash()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    :cond_8
    new-instance v4, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 150
    .line 151
    invoke-direct {v4, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4, v1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->startItemIndex(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v4, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, v7}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 164
    .line 165
    .line 166
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v4, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v4, v6}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v4, v14}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterOfflineContent(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v13}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterByContentType(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v4, v11, v12}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterById(J)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v4, v3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 186
    .line 187
    .line 188
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    invoke-virtual {v4, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    return-object v0

    .line 200
    :cond_9
    instance-of v4, v0, Lcom/apple/android/music/model/Playlist;

    .line 201
    .line 202
    if-eqz v4, :cond_a

    .line 203
    .line 204
    move-object v4, v0

    .line 205
    check-cast v4, Lcom/apple/android/music/model/Playlist;

    .line 206
    .line 207
    invoke-virtual {v4}, Lcom/apple/android/music/model/Playlist;->getChildren()Ljava/util/Map;

    .line 208
    .line 209
    .line 210
    move-result-object v8

    .line 211
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    .line 215
    .line 216
    .line 217
    move-result v8

    .line 218
    if-nez v8, :cond_a

    .line 219
    .line 220
    new-instance v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 221
    .line 222
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0, v4}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playlist(Lcom/apple/android/music/model/Playlist;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    return-object v0

    .line 262
    :cond_a
    instance-of v4, v0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 263
    .line 264
    if-eqz v4, :cond_b

    .line 265
    .line 266
    move-object v4, v0

    .line 267
    check-cast v4, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 268
    .line 269
    invoke-virtual {v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getVersionHash()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v6

    .line 273
    :cond_b
    new-instance v4, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 274
    .line 275
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    filled-new-array {v8}, [Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v8

    .line 283
    invoke-direct {v4, v8}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;-><init>([Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v4, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->startItemIndex(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-virtual {v1, v7}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-virtual {v1, v5}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {v0, v6}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 319
    .line 320
    .line 321
    move-result v1

    .line 322
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    return-object v0

    .line 331
    :cond_c
    instance-of v4, v0, Lcom/apple/android/music/model/Playlist;

    .line 332
    .line 333
    if-eqz v4, :cond_d

    .line 334
    .line 335
    move-object v4, v0

    .line 336
    check-cast v4, Lcom/apple/android/music/model/Playlist;

    .line 337
    .line 338
    invoke-virtual {v4}, Lcom/apple/android/music/model/Playlist;->getChildren()Ljava/util/Map;

    .line 339
    .line 340
    .line 341
    move-result-object v8

    .line 342
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    .line 346
    .line 347
    .line 348
    move-result v8

    .line 349
    if-nez v8, :cond_d

    .line 350
    .line 351
    new-instance v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 352
    .line 353
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, v4}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playlist(Lcom/apple/android/music/model/Playlist;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-virtual {v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getIsPartial()Z

    .line 361
    .line 362
    .line 363
    move-result v4

    .line 364
    invoke-virtual {v0, v4}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setIsPartial(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    return-object v0

    .line 401
    :cond_d
    instance-of v4, v0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 402
    .line 403
    if-eqz v4, :cond_e

    .line 404
    .line 405
    move-object v4, v0

    .line 406
    check-cast v4, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 407
    .line 408
    invoke-virtual {v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getVersionHash()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v6

    .line 412
    :cond_e
    new-instance v4, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 413
    .line 414
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v8

    .line 418
    filled-new-array {v8}, [Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v8

    .line 422
    invoke-direct {v4, v8}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;-><init>([Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v4, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->startItemIndex(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-virtual {v1, v7}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    invoke-virtual {v1, v5}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    invoke-virtual {v0, v6}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 458
    .line 459
    .line 460
    move-result v1

    .line 461
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    return-object v0

    .line 470
    :cond_f
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getLibraryContainerState()I

    .line 471
    .line 472
    .line 473
    move-result v8

    .line 474
    if-eq v8, v9, :cond_13

    .line 475
    .line 476
    iget-boolean v4, v4, LF9/a;->e:Z

    .line 477
    .line 478
    if-eqz v4, :cond_10

    .line 479
    .line 480
    goto/16 :goto_4

    .line 481
    .line 482
    :cond_10
    instance-of v4, v0, Lcom/apple/android/music/model/Album;

    .line 483
    .line 484
    if-eqz v4, :cond_11

    .line 485
    .line 486
    move-object v4, v0

    .line 487
    check-cast v4, Lcom/apple/android/music/model/Album;

    .line 488
    .line 489
    invoke-virtual {v4}, Lcom/apple/android/music/model/Album;->getChildren()Ljava/util/Map;

    .line 490
    .line 491
    .line 492
    move-result-object v8

    .line 493
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    .line 497
    .line 498
    .line 499
    move-result v8

    .line 500
    if-nez v8, :cond_11

    .line 501
    .line 502
    new-instance v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 503
    .line 504
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v0, v4}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->album(Lcom/apple/android/music/model/Album;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 532
    .line 533
    .line 534
    move-result v1

    .line 535
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    return-object v0

    .line 544
    :cond_11
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v4

    .line 548
    if-eqz v4, :cond_12

    .line 549
    .line 550
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    const-string v8, "getId(...)"

    .line 555
    .line 556
    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 560
    .line 561
    .line 562
    move-result v4

    .line 563
    if-lez v4, :cond_12

    .line 564
    .line 565
    new-instance v4, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 566
    .line 567
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v6

    .line 571
    filled-new-array {v6}, [Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v6

    .line 575
    invoke-direct {v4, v6}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;-><init>([Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v4, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->startItemIndex(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 579
    .line 580
    .line 581
    move-result-object v1

    .line 582
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 583
    .line 584
    .line 585
    move-result-object v1

    .line 586
    invoke-virtual {v1, v7}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    invoke-virtual {v1, v5}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 591
    .line 592
    .line 593
    move-result-object v1

    .line 594
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 603
    .line 604
    .line 605
    move-result-object v0

    .line 606
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 607
    .line 608
    .line 609
    move-result v1

    .line 610
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    return-object v0

    .line 619
    :cond_12
    invoke-static {}, LC3/k;->e()V

    .line 620
    .line 621
    .line 622
    return-object v6

    .line 623
    :cond_13
    :goto_4
    new-instance v4, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 624
    .line 625
    invoke-direct {v4, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v4, v1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->startItemIndex(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 629
    .line 630
    .line 631
    invoke-virtual {v4, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 632
    .line 633
    .line 634
    invoke-virtual {v4, v7}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 635
    .line 636
    .line 637
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 638
    .line 639
    .line 640
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v0

    .line 644
    invoke-virtual {v4, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 645
    .line 646
    .line 647
    invoke-virtual {v4, v14}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterOfflineContent(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 648
    .line 649
    .line 650
    invoke-virtual {v4, v13}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterByContentType(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 651
    .line 652
    .line 653
    invoke-virtual {v4, v11, v12}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterById(J)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 654
    .line 655
    .line 656
    invoke-virtual {v4, v3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 657
    .line 658
    .line 659
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 660
    .line 661
    .line 662
    move-result v0

    .line 663
    invoke-virtual {v4, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 664
    .line 665
    .line 666
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 667
    .line 668
    .line 669
    move-result-object v0

    .line 670
    return-object v0

    .line 671
    :cond_14
    instance-of v1, v0, Lcom/apple/android/music/model/PlaybackItem;

    .line 672
    .line 673
    if-eqz v1, :cond_16

    .line 674
    .line 675
    move-object v1, v0

    .line 676
    check-cast v1, Lcom/apple/android/music/model/PlaybackItem;

    .line 677
    .line 678
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 679
    .line 680
    .line 681
    move-result v4

    .line 682
    if-eqz v4, :cond_15

    .line 683
    .line 684
    new-instance v1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 685
    .line 686
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 690
    .line 691
    .line 692
    move-result-object v0

    .line 693
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 694
    .line 695
    .line 696
    move-result-object v0

    .line 697
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 698
    .line 699
    .line 700
    move-result-object v0

    .line 701
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 706
    .line 707
    .line 708
    move-result v1

    .line 709
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 710
    .line 711
    .line 712
    move-result-object v0

    .line 713
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 714
    .line 715
    .line 716
    move-result-object v0

    .line 717
    return-object v0

    .line 718
    :cond_15
    new-instance v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 719
    .line 720
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 721
    .line 722
    .line 723
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->item(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 728
    .line 729
    .line 730
    move-result-object v0

    .line 731
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 732
    .line 733
    .line 734
    move-result-object v0

    .line 735
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 736
    .line 737
    .line 738
    move-result-object v0

    .line 739
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 740
    .line 741
    .line 742
    move-result-object v0

    .line 743
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 744
    .line 745
    .line 746
    move-result v1

    .line 747
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 748
    .line 749
    .line 750
    move-result-object v0

    .line 751
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 752
    .line 753
    .line 754
    move-result-object v0

    .line 755
    return-object v0

    .line 756
    :cond_16
    new-instance v1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 757
    .line 758
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    filled-new-array {v0}, [Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v0

    .line 766
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;-><init>([Ljava/lang/String;)V

    .line 767
    .line 768
    .line 769
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 774
    .line 775
    .line 776
    move-result-object v0

    .line 777
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 778
    .line 779
    .line 780
    move-result-object v0

    .line 781
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 782
    .line 783
    .line 784
    move-result-object v0

    .line 785
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 786
    .line 787
    .line 788
    move-result v1

    .line 789
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 790
    .line 791
    .line 792
    move-result-object v0

    .line 793
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 794
    .line 795
    .line 796
    move-result-object v0

    .line 797
    return-object v0

    .line 798
    :cond_17
    :goto_5
    return-object v6
.end method

.method public static synthetic m(Lcom/apple/android/music/player/L0;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZLF9/a;Ljava/lang/String;I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 11

    .line 1
    move/from16 v0, p9

    .line 2
    .line 3
    and-int/lit16 v1, v0, 0x80

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-object v1, LF9/a;->h:LF9/a;

    .line 8
    .line 9
    move-object v9, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object/from16 v9, p7

    .line 12
    .line 13
    :goto_0
    and-int/lit16 v0, v0, 0x100

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    move-object v10, v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move-object/from16 v10, p8

    .line 21
    .line 22
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const/4 v8, 0x2

    .line 26
    move-object v2, p1

    .line 27
    move-object v3, p2

    .line 28
    move-object v4, p3

    .line 29
    move v5, p4

    .line 30
    move/from16 v6, p5

    .line 31
    .line 32
    move/from16 v7, p6

    .line 33
    .line 34
    invoke-static/range {v2 .. v10}, Lcom/apple/android/music/player/L0;->l(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZILF9/a;Ljava/lang/String;)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public static final n(Landroid/app/Activity;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->h(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-nez v0, :cond_4

    .line 33
    .line 34
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 35
    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    move-object p1, p0

    .line 39
    check-cast p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 42
    .line 43
    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 44
    .line 45
    .line 46
    const v1, 0x7f140851

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iput-object v1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 54
    .line 55
    const v1, 0x7f140850

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    iput-object p0, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_0
    return-void

    .line 68
    :cond_4
    new-instance v0, Lcom/apple/android/music/player/L0$f;

    .line 69
    .line 70
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/player/L0$f;-><init>(Landroid/app/Activity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p1, p0, v0}, Lcom/apple/android/music/player/L0;->d(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lw2/a;)Z

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public static final o(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->W0:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "widget"

    .line 14
    .line 15
    return-object p0
.end method

.method public static p()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 6
    .line 7
    instance-of v0, v0, LY9/f;

    .line 8
    .line 9
    return v0
.end method

.method public static final q(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 11

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v1, -0x1

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v10, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    move-object v2, p0

    .line 19
    move-object v3, p1

    .line 20
    move-object v4, p2

    .line 21
    invoke-static/range {v1 .. v10}, Lcom/apple/android/music/player/L0;->r(ILF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;ZZZZ)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static r(ILF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;ZZZZ)V
    .locals 13

    .line 1
    move-object/from16 v1, p4

    .line 2
    .line 3
    if-nez v1, :cond_0

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object v0, v1

    .line 9
    :goto_0
    invoke-static {v0}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    invoke-static/range {p3 .. p4}, Lcom/apple/android/music/player/L0;->e(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_2
    invoke-static {p2, v1}, Lcom/apple/android/music/player/L0;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_3
    invoke-static/range {p2 .. p3}, Lcom/apple/android/music/player/L0;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_4

    .line 35
    .line 36
    :goto_1
    return-void

    .line 37
    :cond_4
    invoke-static {p2}, Lcom/apple/android/music/player/L0;->O(Landroid/content/Context;)LNj/G;

    .line 38
    .line 39
    .line 40
    move-result-object v12

    .line 41
    new-instance v0, Lcom/apple/android/music/player/L0$g;

    .line 42
    .line 43
    const/4 v11, 0x0

    .line 44
    move v4, p0

    .line 45
    move-object v7, p1

    .line 46
    move-object v2, p2

    .line 47
    move-object/from16 v3, p3

    .line 48
    .line 49
    move-object/from16 v8, p5

    .line 50
    .line 51
    move/from16 v5, p6

    .line 52
    .line 53
    move/from16 v6, p7

    .line 54
    .line 55
    move/from16 v10, p8

    .line 56
    .line 57
    move/from16 v9, p9

    .line 58
    .line 59
    invoke-direct/range {v0 .. v11}, Lcom/apple/android/music/player/L0$g;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;IZZLF9/a;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x3

    .line 63
    const/4 p1, 0x0

    .line 64
    invoke-static {v12, p1, p1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static final s(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 7

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {p3}, Lcom/apple/android/music/player/L0;->M(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lcom/apple/android/music/player/L0;->j()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {p3}, Lcom/apple/android/music/player/L0;->M(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-static {p3}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-static {p2, p3}, Lcom/apple/android/music/player/L0;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    :goto_0
    return-void

    .line 49
    :cond_2
    invoke-static {p2}, Lcom/apple/android/music/player/L0;->O(Landroid/content/Context;)LNj/G;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v1, Lcom/apple/android/music/player/L0$i;

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    move v4, p0

    .line 57
    move v5, p1

    .line 58
    move-object v3, p2

    .line 59
    move-object v2, p3

    .line 60
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/L0$i;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;IILkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x3

    .line 64
    const/4 p1, 0x0

    .line 65
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public static final varargs t(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/content/Context;",
            "Z",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;[",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->M(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-static {}, Lcom/apple/android/music/player/L0;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->M(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-static {p1, p0}, Lcom/apple/android/music/player/L0;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_3

    .line 45
    .line 46
    :goto_0
    return-void

    .line 47
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->O(Landroid/content/Context;)LNj/G;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v1, Lcom/apple/android/music/player/L0$h;

    .line 52
    .line 53
    const/4 v7, 0x0

    .line 54
    move-object v2, p0

    .line 55
    move-object v3, p1

    .line 56
    move v4, p2

    .line 57
    move-object v5, p3

    .line 58
    move-object v6, p4

    .line 59
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/player/L0$h;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;Lkotlin/coroutines/Continuation;)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x3

    .line 63
    const/4 p1, 0x0

    .line 64
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static final varargs u(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;[Landroid/util/Pair;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/content/Context;",
            "[",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p0, p1, v0, v1, p2}, Lcom/apple/android/music/player/L0;->t(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static final varargs v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ6/f;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;[",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "startItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    array-length v0, p5

    .line 12
    invoke-static {p5, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p5

    .line 16
    move-object v7, p5

    .line 17
    check-cast v7, [Landroid/util/Pair;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/16 v9, 0x100

    .line 23
    .line 24
    move-object v0, p0

    .line 25
    move-object v1, p1

    .line 26
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    move-object v6, p4

    .line 29
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/player/L0;->y(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;ZZLandroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;Lcom/apple/android/music/player/K0;I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public static final varargs w(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/activity/BaseActivity;[Landroid/util/Pair;)V
    .locals 7

    .line 1
    const-string v0, "startItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/16 v6, 0x18

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-object v2, p1

    .line 16
    move-object v3, p2

    .line 17
    move-object v5, p3

    .line 18
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player/L0;->x(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;[Landroid/util/Pair;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static synthetic x(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;[Landroid/util/Pair;I)V
    .locals 6

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    move-object v3, p3

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move-object v5, p4

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static y(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;ZZLandroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;Lcom/apple/android/music/player/K0;I)V
    .locals 3

    .line 1
    and-int/lit8 v0, p9, 0x20

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object p5, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p9, 0x40

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    move-object p6, v1

    .line 12
    :cond_1
    and-int/lit16 p9, p9, 0x100

    .line 13
    .line 14
    if-eqz p9, :cond_2

    .line 15
    .line 16
    new-instance p8, Lcom/apple/android/music/player/G0;

    .line 17
    .line 18
    invoke-direct {p8, p4, p1, p6, p7}, Lcom/apple/android/music/player/G0;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;[Landroid/util/Pair;)V

    .line 19
    .line 20
    .line 21
    :cond_2
    const-string p6, "startItem"

    .line 22
    .line 23
    invoke-static {p1, p6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p6, "context"

    .line 27
    .line 28
    invoke-static {p4, p6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p6, "actionDetailItems"

    .line 32
    .line 33
    invoke-static {p7, p6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object p6, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 37
    .line 38
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->M(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 42
    .line 43
    .line 44
    move-result p6

    .line 45
    if-nez p6, :cond_3

    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/music/player/L0;->j()Z

    .line 48
    .line 49
    .line 50
    move-result p6

    .line 51
    if-nez p6, :cond_3

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->M(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 55
    .line 56
    .line 57
    move-result p6

    .line 58
    if-eqz p6, :cond_4

    .line 59
    .line 60
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 61
    .line 62
    .line 63
    move-result p6

    .line 64
    if-nez p6, :cond_4

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    invoke-static {p4, p1}, Lcom/apple/android/music/player/L0;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 68
    .line 69
    .line 70
    move-result p6

    .line 71
    if-nez p6, :cond_5

    .line 72
    .line 73
    :goto_0
    return-void

    .line 74
    :cond_5
    invoke-static {p4}, Lcom/apple/android/music/player/L0;->O(Landroid/content/Context;)LNj/G;

    .line 75
    .line 76
    .line 77
    move-result-object p9

    .line 78
    move-object p6, p5

    .line 79
    move p5, p3

    .line 80
    move-object p3, p0

    .line 81
    new-instance p0, Lcom/apple/android/music/player/Q0;

    .line 82
    .line 83
    move-object p7, p8

    .line 84
    const/4 p8, 0x0

    .line 85
    move-object v2, p4

    .line 86
    move p4, p2

    .line 87
    move-object p2, v2

    .line 88
    invoke-direct/range {p0 .. p8}, Lcom/apple/android/music/player/Q0;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LZ6/f;ZZLjava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 89
    .line 90
    .line 91
    const/4 p1, 0x3

    .line 92
    invoke-static {p9, v1, v1, p0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public static final z(LF9/a;Landroid/content/Context;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, -0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    move-object v4, p0

    .line 15
    move-object v5, p1

    .line 16
    move-object v6, p2

    .line 17
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player/L0;->A(Lcom/apple/android/music/model/CollectionItemView;IZLF9/a;Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
