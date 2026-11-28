.class public LR4/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR4/i$d;,
        LR4/i$e;,
        LR4/i$c;
    }
.end annotation


# static fields
.field public static final k:Lorg/apache/log4j/Logger;

.field public static final l:Ljava/lang/String; = "com.auraudio.music.play.mode"

.field public static final m:Ljava/lang/String; = "com.auraudio.music.timing.stop"

.field public static final n:Ljava/lang/String; = "com.auraudio.music.my.fav"

.field public static final o:Ljava/lang/String; = "MediaSessionHolder"


# instance fields
.field public a:Landroid/media/session/MediaSession;

.field public b:LR4/i$e;

.field public c:Landroid/app/PendingIntent;

.field public d:Landroid/media/session/MediaController;

.field public e:LR4/i$d;

.field public f:Landroid/media/MediaMetadata;

.field public g:Landroid/media/session/PlaybackState$Builder;

.field public h:I

.field public i:[I

.field public j:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LR4/i;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LR4/i;->k:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LR4/i;->h:I

    .line 6
    .line 7
    const/16 v0, 0x9

    .line 8
    .line 9
    new-array v1, v0, [I

    .line 10
    .line 11
    fill-array-data v1, :array_0

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, LR4/i;->i:[I

    .line 15
    .line 16
    new-array v0, v0, [I

    .line 17
    .line 18
    fill-array-data v0, :array_1

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LR4/i;->j:[I

    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :array_0
    .array-data 4
        0x7f08035b
        0x7f08034f
        0x7f080351
        0x7f080353
        0x7f080355
        0x7f080357
        0x7f080359
        0x7f08034b
        0x7f08034d
    .end array-data

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    :array_1
    .array-data 4
        0x7f08035c
        0x7f080350
        0x7f080352
        0x7f080354
        0x7f080356
        0x7f080358
        0x7f08035a
        0x7f08034c
        0x7f08034e
    .end array-data
.end method

.method public static synthetic a(LR4/i;)LR4/i$d;
    .locals 0

    .line 1
    iget-object p0, p0, LR4/i;->e:LR4/i$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, LR4/i;->k:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic c(LR4/i;)Landroid/media/session/MediaSession;
    .locals 0

    .line 1
    iget-object p0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LR4/i;Landroid/content/Context;)Landroid/media/session/MediaSession;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LR4/i;->G(Landroid/content/Context;)Landroid/media/session/MediaSession;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e()LR4/i;
    .locals 1

    .line 1
    invoke-static {}, LR4/i$c;->a()LR4/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static j()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130444

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, LR4/i$b;->a:[I

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    aget v2, v3, v2

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    if-eq v2, v3, :cond_3

    .line 34
    .line 35
    const/4 v1, 0x2

    .line 36
    if-eq v2, v1, :cond_2

    .line 37
    .line 38
    const/4 v1, 0x3

    .line 39
    if-eq v2, v1, :cond_1

    .line 40
    .line 41
    const/4 v1, 0x4

    .line 42
    if-eq v2, v1, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const v1, 0x7f130443

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const v1, 0x7f130445

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const v1, 0x7f130440

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    goto :goto_0

    .line 105
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v0, v2}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    :goto_0
    return-object v0
.end method

.method public static n()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130444

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    sget-object v3, LR4/i$b;->a:[I

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    aget v2, v3, v2

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    if-eq v2, v3, :cond_3

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    if-eq v2, v1, :cond_2

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    if-eq v2, v1, :cond_1

    .line 36
    .line 37
    const/4 v1, 0x4

    .line 38
    if-eq v2, v1, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const v1, 0x7f130443

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const v1, 0x7f130445

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const v1, 0x7f130440

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    goto :goto_0

    .line 101
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v0, v2}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    :goto_0
    return-object v0
.end method


# virtual methods
.method public A(Landroid/media/session/PlaybackState;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, LR4/i;->G(Landroid/content/Context;)Landroid/media/session/MediaSession;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public B(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/media/session/MediaSession$QueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LR4/i;->l()Landroid/media/session/MediaSession;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/media/session/MediaSession;->setQueue(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public C(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LR4/i;->l()Landroid/media/session/MediaSession;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/media/session/MediaSession;->setQueueTitle(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public D(Ljava/lang/String;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LR4/i;->o()Landroid/media/session/PlaybackState$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object v7

    .line 5
    invoke-virtual {v7, p1}, Landroid/media/session/PlaybackState$Builder;->setErrorMessage(Ljava/lang/CharSequence;)Landroid/media/session/PlaybackState$Builder;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LR4/i;->h()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    int-to-long v2, p1

    .line 13
    const/high16 v4, 0x3f800000    # 1.0f

    .line 14
    .line 15
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 16
    .line 17
    .line 18
    move-result-wide v5

    .line 19
    const/4 v1, 0x7

    .line 20
    move-object v0, v7

    .line 21
    invoke-virtual/range {v0 .. v6}, Landroid/media/session/PlaybackState$Builder;->setState(IJFJ)Landroid/media/session/PlaybackState$Builder;

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 25
    .line 26
    invoke-virtual {v7}, Landroid/media/session/PlaybackState$Builder;->build()Landroid/media/session/PlaybackState;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1, v0}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public E()V
    .locals 5

    .line 1
    invoke-virtual {p0}, LR4/i;->h()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    invoke-virtual {p0}, LR4/i;->g()Landroid/media/session/PlaybackState;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/media/session/PlaybackState;->getPosition()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    sub-long/2addr v0, v2

    .line 17
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    const-wide/16 v2, 0x12c

    .line 22
    .line 23
    cmp-long v4, v0, v2

    .line 24
    .line 25
    if-lez v4, :cond_1

    .line 26
    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0, v0}, LR4/i;->p(Z)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-virtual {p0, v0}, LR4/i;->q(I)Landroid/media/session/PlaybackState;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, LR4/i;->A(Landroid/media/session/PlaybackState;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public F(J)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LR4/i;->o()Landroid/media/session/PlaybackState$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object v7

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0, v0}, LR4/i;->p(Z)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/high16 v4, 0x3f800000    # 1.0f

    .line 18
    .line 19
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 20
    .line 21
    .line 22
    move-result-wide v5

    .line 23
    move-object v0, v7

    .line 24
    move-wide v2, p1

    .line 25
    invoke-virtual/range {v0 .. v6}, Landroid/media/session/PlaybackState$Builder;->setState(IJFJ)Landroid/media/session/PlaybackState$Builder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v7}, Landroid/media/session/PlaybackState$Builder;->build()Landroid/media/session/PlaybackState;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p1}, LR4/i;->A(Landroid/media/session/PlaybackState;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final G(Landroid/content/Context;)Landroid/media/session/MediaSession;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    new-instance v0, Landroid/media/session/MediaSession;

    .line 12
    .line 13
    const-string v1, "CayinMusicSession"

    .line 14
    .line 15
    invoke-direct {v0, p1, v1}, Landroid/media/session/MediaSession;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    new-instance v0, Landroid/media/session/MediaSession;

    .line 22
    .line 23
    const-string v1, "HiByMusicSession"

    .line 24
    .line 25
    invoke-direct {v0, p1, v1}, Landroid/media/session/MediaSession;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 29
    .line 30
    :goto_0
    iget-object v0, p0, LR4/i;->b:LR4/i$e;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    new-instance v0, LR4/i$e;

    .line 35
    .line 36
    invoke-direct {v0, p0}, LR4/i$e;-><init>(LR4/i;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, LR4/i;->b:LR4/i$e;

    .line 40
    .line 41
    :cond_2
    new-instance v0, Landroid/content/ComponentName;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-class v2, Lcom/auraudio/music/broadcast/LineCtrl;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Landroid/content/Intent;

    .line 57
    .line 58
    const-string v2, "android.intent.action.MEDIA_BUTTON"

    .line 59
    .line 60
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    const/high16 v2, 0xa000000

    .line 68
    .line 69
    invoke-static {p1, v0, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, LR4/i;->c:Landroid/app/PendingIntent;

    .line 74
    .line 75
    iget-object p1, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 76
    .line 77
    const/4 v0, 0x3

    .line 78
    invoke-virtual {p1, v0}, Landroid/media/session/MediaSession;->setFlags(I)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 82
    .line 83
    iget-object v0, p0, LR4/i;->b:LR4/i$e;

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Landroid/media/session/MediaSession;->setCallback(Landroid/media/session/MediaSession$Callback;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 89
    .line 90
    iget-object v0, p0, LR4/i;->c:Landroid/app/PendingIntent;

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Landroid/media/session/MediaSession;->setMediaButtonReceiver(Landroid/app/PendingIntent;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    invoke-virtual {p0, v0}, LR4/i;->p(Z)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    invoke-virtual {p0, v0}, LR4/i;->q(I)Landroid/media/session/PlaybackState;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {p1, v0}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 117
    .line 118
    const/4 v0, 0x1

    .line 119
    invoke-virtual {p1, v0}, Landroid/media/session/MediaSession;->setActive(Z)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 123
    .line 124
    return-object p1
.end method

.method public H(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LR4/i;->l()Landroid/media/session/MediaSession;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LR4/i;->p(Z)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0, p1}, LR4/i;->q(I)Landroid/media/session/PlaybackState;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final f(Z)J
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-wide/16 v0, 0xf32

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-wide/16 v0, 0xf34

    .line 7
    .line 8
    :goto_0
    return-wide v0
.end method

.method public g()Landroid/media/session/PlaybackState;
    .locals 3

    .line 1
    iget-object v0, p0, LR4/i;->d:Landroid/media/session/MediaController;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/media/session/MediaController;

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/media/session/MediaSession;->getSessionToken()Landroid/media/session/MediaSession$Token;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v0, v1, v2}, Landroid/media/session/MediaController;-><init>(Landroid/content/Context;Landroid/media/session/MediaSession$Token;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LR4/i;->d:Landroid/media/session/MediaController;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/media/session/MediaController;->getPlaybackState()Landroid/media/session/PlaybackState;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    return-object v0
.end method

.method public final h()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public final i()I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LR4/i;->h:I

    .line 3
    .line 4
    invoke-static {}, LE5/r;->j()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    rem-int/lit8 v1, v0, 0xf

    .line 9
    .line 10
    div-int/lit8 v0, v0, 0xf

    .line 11
    .line 12
    if-lez v1, :cond_0

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    :cond_0
    iput v0, p0, LR4/i;->h:I

    .line 17
    .line 18
    return v0
.end method

.method public k()Landroid/media/MediaMetadata;
    .locals 1

    .line 1
    iget-object v0, p0, LR4/i;->f:Landroid/media/MediaMetadata;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Landroid/media/session/MediaSession;
    .locals 1

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, LR4/i;->G(Landroid/content/Context;)Landroid/media/session/MediaSession;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method

.method public final m()I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/OsBuildTool;->isXiaomiHyperOs()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sget-object v2, LR4/i$b;->a:[I

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    aget v0, v2, v0

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    const v3, 0x7f0803a9

    .line 23
    .line 24
    .line 25
    if-eq v0, v2, :cond_6

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    if-eq v0, v2, :cond_4

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    if-eq v0, v2, :cond_2

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    if-eq v0, v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    if-eqz v1, :cond_1

    .line 38
    .line 39
    const v0, 0x7f0803a8

    .line 40
    .line 41
    .line 42
    const v3, 0x7f0803a8

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const v0, 0x7f0803a7

    .line 47
    .line 48
    .line 49
    const v3, 0x7f0803a7

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    if-eqz v1, :cond_3

    .line 54
    .line 55
    const v0, 0x7f0803ac

    .line 56
    .line 57
    .line 58
    const v3, 0x7f0803ac

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    const v0, 0x7f0803ab

    .line 63
    .line 64
    .line 65
    const v3, 0x7f0803ab

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    if-eqz v1, :cond_5

    .line 70
    .line 71
    const v0, 0x7f0803a6

    .line 72
    .line 73
    .line 74
    const v3, 0x7f0803a6

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_5
    const v0, 0x7f0803a5

    .line 79
    .line 80
    .line 81
    const v3, 0x7f0803a5

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_6
    if-eqz v1, :cond_7

    .line 86
    .line 87
    const v3, 0x7f0803aa

    .line 88
    .line 89
    .line 90
    :cond_7
    :goto_0
    return v3
.end method

.method public final o()Landroid/media/session/PlaybackState$Builder;
    .locals 4

    .line 1
    iget-object v0, p0, LR4/i;->g:Landroid/media/session/PlaybackState$Builder;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Landroid/media/session/PlaybackState$Builder;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/media/session/PlaybackState$Builder;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LR4/i;->g:Landroid/media/session/PlaybackState$Builder;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p0, v1}, LR4/i;->f(Z)J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/media/session/PlaybackState$Builder;->setActions(J)Landroid/media/session/PlaybackState$Builder;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LR4/i;->g:Landroid/media/session/PlaybackState$Builder;

    .line 28
    .line 29
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p0}, LR4/i;->m()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const-string v3, "com.auraudio.music.play.mode"

    .line 38
    .line 39
    invoke-virtual {v0, v3, v1, v2}, Landroid/media/session/PlaybackState$Builder;->addCustomAction(Ljava/lang/String;Ljava/lang/String;I)Landroid/media/session/PlaybackState$Builder;

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/tools/OsBuildTool;->isXiaomiHyperOs()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-object v1, p0, LR4/i;->g:Landroid/media/session/PlaybackState$Builder;

    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const v3, 0x7f1306d8

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    iget-object v0, p0, LR4/i;->j:[I

    .line 62
    .line 63
    invoke-virtual {p0}, LR4/i;->i()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    aget v0, v0, v3

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object v0, p0, LR4/i;->i:[I

    .line 71
    .line 72
    invoke-virtual {p0}, LR4/i;->i()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    aget v0, v0, v3

    .line 77
    .line 78
    :goto_0
    const-string v3, "com.auraudio.music.timing.stop"

    .line 79
    .line 80
    invoke-virtual {v1, v3, v2, v0}, Landroid/media/session/PlaybackState$Builder;->addCustomAction(Ljava/lang/String;Ljava/lang/String;I)Landroid/media/session/PlaybackState$Builder;

    .line 81
    .line 82
    .line 83
    :cond_1
    iget-object v0, p0, LR4/i;->g:Landroid/media/session/PlaybackState$Builder;

    .line 84
    .line 85
    return-object v0
.end method

.method public final p(Z)I
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x2

    .line 6
    :goto_0
    return p1
.end method

.method public final q(I)Landroid/media/session/PlaybackState;
    .locals 8

    .line 1
    invoke-virtual {p0}, LR4/i;->o()Landroid/media/session/PlaybackState$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object v7

    .line 5
    invoke-virtual {p0}, LR4/i;->h()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-long v2, v0

    .line 10
    const/high16 v4, 0x3f800000    # 1.0f

    .line 11
    .line 12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 13
    .line 14
    .line 15
    move-result-wide v5

    .line 16
    move-object v0, v7

    .line 17
    move v1, p1

    .line 18
    invoke-virtual/range {v0 .. v6}, Landroid/media/session/PlaybackState$Builder;->setState(IJFJ)Landroid/media/session/PlaybackState$Builder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v7}, Landroid/media/session/PlaybackState$Builder;->build()Landroid/media/session/PlaybackState;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public r()Landroid/media/session/MediaSession$Token;
    .locals 1

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, LR4/i;->G(Landroid/content/Context;)Landroid/media/session/MediaSession;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/media/session/MediaSession;->getSessionToken()Landroid/media/session/MediaSession$Token;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    invoke-virtual {v0}, Landroid/media/session/MediaSession;->getSessionToken()Landroid/media/session/MediaSession$Token;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public s(I)Z
    .locals 3

    .line 1
    const/16 v0, 0x69

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-le p1, v0, :cond_0

    .line 5
    .line 6
    iget v0, p0, LR4/i;->h:I

    .line 7
    .line 8
    const/16 v2, 0x8

    .line 9
    .line 10
    if-eq v0, v2, :cond_9

    .line 11
    .line 12
    :cond_0
    const/16 v0, 0x5a

    .line 13
    .line 14
    if-le p1, v0, :cond_1

    .line 15
    .line 16
    iget v0, p0, LR4/i;->h:I

    .line 17
    .line 18
    const/4 v2, 0x7

    .line 19
    if-eq v0, v2, :cond_9

    .line 20
    .line 21
    :cond_1
    const/16 v0, 0x4b

    .line 22
    .line 23
    if-le p1, v0, :cond_2

    .line 24
    .line 25
    iget v0, p0, LR4/i;->h:I

    .line 26
    .line 27
    const/4 v2, 0x6

    .line 28
    if-eq v0, v2, :cond_9

    .line 29
    .line 30
    :cond_2
    const/16 v0, 0x3c

    .line 31
    .line 32
    if-le p1, v0, :cond_3

    .line 33
    .line 34
    iget v0, p0, LR4/i;->h:I

    .line 35
    .line 36
    const/4 v2, 0x5

    .line 37
    if-eq v0, v2, :cond_9

    .line 38
    .line 39
    :cond_3
    const/16 v0, 0x2d

    .line 40
    .line 41
    if-le p1, v0, :cond_4

    .line 42
    .line 43
    iget v0, p0, LR4/i;->h:I

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    if-eq v0, v2, :cond_9

    .line 47
    .line 48
    :cond_4
    const/16 v0, 0x1e

    .line 49
    .line 50
    if-le p1, v0, :cond_5

    .line 51
    .line 52
    iget v0, p0, LR4/i;->h:I

    .line 53
    .line 54
    const/4 v2, 0x3

    .line 55
    if-eq v0, v2, :cond_9

    .line 56
    .line 57
    :cond_5
    const/16 v0, 0xf

    .line 58
    .line 59
    if-le p1, v0, :cond_6

    .line 60
    .line 61
    iget v0, p0, LR4/i;->h:I

    .line 62
    .line 63
    const/4 v2, 0x2

    .line 64
    if-eq v0, v2, :cond_9

    .line 65
    .line 66
    :cond_6
    if-lez p1, :cond_7

    .line 67
    .line 68
    iget v0, p0, LR4/i;->h:I

    .line 69
    .line 70
    if-eq v0, v1, :cond_9

    .line 71
    .line 72
    :cond_7
    if-nez p1, :cond_8

    .line 73
    .line 74
    iget p1, p0, LR4/i;->h:I

    .line 75
    .line 76
    if-nez p1, :cond_8

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_8
    const/4 v1, 0x0

    .line 80
    :cond_9
    :goto_0
    return v1
.end method

.method public t()V
    .locals 2

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, v1}, LR4/i;->p(Z)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0, v1}, LR4/i;->q(I)Landroid/media/session/PlaybackState;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public u()V
    .locals 4

    .line 1
    new-instance v0, Landroid/media/session/PlaybackState$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/media/session/PlaybackState$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LR4/i;->g:Landroid/media/session/PlaybackState$Builder;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0, v1}, LR4/i;->f(Z)J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/media/session/PlaybackState$Builder;->setActions(J)Landroid/media/session/PlaybackState$Builder;

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LR4/i;->g:Landroid/media/session/PlaybackState$Builder;

    .line 24
    .line 25
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p0}, LR4/i;->m()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    const-string v3, "com.auraudio.music.play.mode"

    .line 34
    .line 35
    invoke-virtual {v0, v3, v1, v2}, Landroid/media/session/PlaybackState$Builder;->addCustomAction(Ljava/lang/String;Ljava/lang/String;I)Landroid/media/session/PlaybackState$Builder;

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/OsBuildTool;->isXiaomiHyperOs()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iget-object v1, p0, LR4/i;->g:Landroid/media/session/PlaybackState$Builder;

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const v3, 0x7f1306d8

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    iget-object v0, p0, LR4/i;->j:[I

    .line 58
    .line 59
    invoke-virtual {p0}, LR4/i;->i()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    aget v0, v0, v3

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v0, p0, LR4/i;->i:[I

    .line 67
    .line 68
    invoke-virtual {p0}, LR4/i;->i()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    aget v0, v0, v3

    .line 73
    .line 74
    :goto_0
    const-string v3, "com.auraudio.music.timing.stop"

    .line 75
    .line 76
    invoke-virtual {v1, v3, v2, v0}, Landroid/media/session/PlaybackState$Builder;->addCustomAction(Ljava/lang/String;Ljava/lang/String;I)Landroid/media/session/PlaybackState$Builder;

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 80
    .line 81
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    invoke-virtual {p0, v1}, LR4/i;->p(Z)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-virtual {p0, v1}, LR4/i;->q(I)Landroid/media/session/PlaybackState;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 98
    .line 99
    .line 100
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    new-instance v1, LJ4/r;

    .line 105
    .line 106
    sget v2, LJ4/r;->d:I

    .line 107
    .line 108
    invoke-direct {v1, v2}, LJ4/r;-><init>(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public v()V
    .locals 2

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setActive(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/media/session/MediaSession;->release()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setCallback(Landroid/media/session/MediaSession$Callback;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 21
    .line 22
    iput-object v1, p0, LR4/i;->g:Landroid/media/session/PlaybackState$Builder;

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public w()V
    .locals 2

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setActive(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public x(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LR4/i$a;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, LR4/i$a;-><init>(LR4/i;Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public y(LR4/i$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR4/i;->e:LR4/i$d;

    .line 2
    .line 3
    return-void
.end method

.method public z(Landroid/media/MediaMetadata;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LR4/i;->l()Landroid/media/session/MediaSession;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/media/session/MediaSession;->setMetadata(Landroid/media/MediaMetadata;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LR4/i;->a:Landroid/media/session/MediaSession;

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {p0, v1}, LR4/i;->p(Z)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p0, v1}, LR4/i;->q(I)Landroid/media/session/PlaybackState;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LR4/i;->f:Landroid/media/MediaMetadata;

    .line 38
    .line 39
    return-void
.end method
