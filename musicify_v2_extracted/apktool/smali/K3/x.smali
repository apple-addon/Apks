.class public final LK3/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK3/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/x$a;,
        LK3/x$c;,
        LK3/x$b;,
        LK3/x$d;
    }
.end annotation


# static fields
.field public static final q:Ljava/lang/Object;

.field public static r:Ljava/util/concurrent/ScheduledExecutorService;

.field public static s:I


# instance fields
.field public final a:Landroid/media/AudioTrack;

.field public final b:LK3/i$f;

.field public final c:F

.field public final d:LK3/x$a;

.field public e:LK3/x$b;

.field public final f:LK3/F;

.field public final g:Z

.field public final h:I

.field public final i:LK3/x$d;

.field public final j:LC3/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/w<",
            "LK3/h$a;",
            ">;"
        }
    .end annotation
.end field

.field public k:Z

.field public l:J

.field public m:J

.field public n:J

.field public o:I

.field public p:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LK3/x;->q:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/media/AudioTrack;LK3/i$f;LK3/x$a;FLC3/Q;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 5
    .line 6
    iput-object p2, p0, LK3/x;->b:LK3/i$f;

    .line 7
    .line 8
    iput p4, p0, LK3/x;->c:F

    .line 9
    .line 10
    iput-object p3, p0, LK3/x;->d:LK3/x$a;

    .line 11
    .line 12
    new-instance p4, LC3/w;

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-direct {p4, v0}, LC3/w;-><init>(Ljava/lang/Thread;)V

    .line 19
    .line 20
    .line 21
    iput-object p4, p0, LK3/x;->j:LC3/w;

    .line 22
    .line 23
    iget p4, p2, LK3/i$f;->a:I

    .line 24
    .line 25
    invoke-static {p4}, LC3/d0;->I(I)Z

    .line 26
    .line 27
    .line 28
    move-result p4

    .line 29
    iput-boolean p4, p0, LK3/x;->g:Z

    .line 30
    .line 31
    if-eqz p4, :cond_0

    .line 32
    .line 33
    iget p4, p2, LK3/i$f;->c:I

    .line 34
    .line 35
    invoke-static {p4}, Ljava/lang/Integer;->bitCount(I)I

    .line 36
    .line 37
    .line 38
    move-result p4

    .line 39
    iget v0, p2, LK3/i$f;->a:I

    .line 40
    .line 41
    invoke-static {v0}, LC3/d0;->s(I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    mul-int/2addr v0, p4

    .line 46
    iput v0, p0, LK3/x;->h:I

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p4, -0x1

    .line 50
    iput p4, p0, LK3/x;->h:I

    .line 51
    .line 52
    :goto_0
    new-instance v0, LK3/F;

    .line 53
    .line 54
    new-instance v1, LK3/x$c;

    .line 55
    .line 56
    invoke-direct {v1, p0}, LK3/x$c;-><init>(LK3/x;)V

    .line 57
    .line 58
    .line 59
    iget v5, p0, LK3/x;->h:I

    .line 60
    .line 61
    iget v6, p2, LK3/i$f;->f:I

    .line 62
    .line 63
    iget v4, p2, LK3/i$f;->a:I

    .line 64
    .line 65
    move-object v3, p1

    .line 66
    move-object v2, p5

    .line 67
    invoke-direct/range {v0 .. v6}, LK3/F;-><init>(LK3/x$c;LC3/Q;Landroid/media/AudioTrack;III)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, LK3/x;->f:LK3/F;

    .line 71
    .line 72
    if-eqz p3, :cond_1

    .line 73
    .line 74
    new-instance p1, LK3/x$b;

    .line 75
    .line 76
    invoke-direct {p1, v3, p3}, LK3/x$b;-><init>(Landroid/media/AudioTrack;LK3/x$a;)V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, LK3/x;->e:LK3/x$b;

    .line 80
    .line 81
    :cond_1
    invoke-virtual {p0}, LK3/x;->g()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_2

    .line 86
    .line 87
    new-instance p1, LK3/x$d;

    .line 88
    .line 89
    invoke-direct {p1, p0}, LK3/x$d;-><init>(LK3/x;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    const/4 p1, 0x0

    .line 94
    :goto_1
    iput-object p1, p0, LK3/x;->i:LK3/x$d;

    .line 95
    .line 96
    return-void
.end method


# virtual methods
.method public final a(Landroid/media/AudioDeviceInfo;)V
    .locals 0

    .line 1
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/media/AudioTrack;->setPreferredDevice(Landroid/media/AudioDeviceInfo;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Lz3/E;)V
    .locals 5

    .line 1
    iget-object v0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    new-instance v1, Landroid/media/PlaybackParams;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/media/PlaybackParams;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/media/PlaybackParams;->allowDefaults()Landroid/media/PlaybackParams;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget v2, p1, Lz3/E;->a:F

    .line 13
    .line 14
    const v3, 0x3dcccccd    # 0.1f

    .line 15
    .line 16
    .line 17
    iget v4, p0, LK3/x;->c:F

    .line 18
    .line 19
    invoke-static {v2, v3, v4}, LC3/d0;->i(FFF)F

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {v1, v2}, Landroid/media/PlaybackParams;->setSpeed(F)Landroid/media/PlaybackParams;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget p1, p1, Lz3/E;->b:F

    .line 28
    .line 29
    const/high16 v2, 0x41000000    # 8.0f

    .line 30
    .line 31
    invoke-static {p1, v3, v2}, LC3/d0;->i(FFF)F

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-virtual {v1, p1}, Landroid/media/PlaybackParams;->setPitch(F)Landroid/media/PlaybackParams;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/4 v1, 0x2

    .line 40
    invoke-virtual {p1, v1}, Landroid/media/PlaybackParams;->setAudioFallbackMode(I)Landroid/media/PlaybackParams;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :try_start_0
    invoke-virtual {v0, p1}, Landroid/media/AudioTrack;->setPlaybackParams(Landroid/media/PlaybackParams;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception p1

    .line 49
    const-string v1, "Failed to set playback params"

    .line 50
    .line 51
    invoke-static {v1, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlaybackParams()Landroid/media/PlaybackParams;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Landroid/media/PlaybackParams;->getSpeed()F

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    iget-object p0, p0, LK3/x;->f:LK3/F;

    .line 63
    .line 64
    iput p1, p0, LK3/F;->i:F

    .line 65
    .line 66
    iget-object p1, p0, LK3/F;->h:LK3/v;

    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    invoke-virtual {p1, v0}, LK3/v;->a(I)V

    .line 70
    .line 71
    .line 72
    const-wide/16 v1, 0x0

    .line 73
    .line 74
    iput-wide v1, p0, LK3/F;->k:J

    .line 75
    .line 76
    iput v0, p0, LK3/F;->t:I

    .line 77
    .line 78
    iput v0, p0, LK3/F;->s:I

    .line 79
    .line 80
    iput-wide v1, p0, LK3/F;->l:J

    .line 81
    .line 82
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    iput-wide v0, p0, LK3/F;->y:J

    .line 88
    .line 89
    iput-wide v0, p0, LK3/F;->z:J

    .line 90
    .line 91
    return-void
.end method

.method public final c()Z
    .locals 6

    .line 1
    invoke-virtual {p0}, LK3/x;->j()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object p0, p0, LK3/x;->f:LK3/F;

    .line 6
    .line 7
    iget-wide v2, p0, LK3/F;->v:J

    .line 8
    .line 9
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v2, v2, v4

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    cmp-long v0, v0, v2

    .line 21
    .line 22
    if-lez v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LK3/F;->b:LC3/Q;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    iget-wide v2, p0, LK3/F;->v:J

    .line 34
    .line 35
    sub-long/2addr v0, v2

    .line 36
    const-wide/16 v2, 0xc8

    .line 37
    .line 38
    cmp-long p0, v0, v2

    .line 39
    .line 40
    if-ltz p0, :cond_0

    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_0
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x3

    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroid/media/AudioTrack;->setOffloadEndOfStream()V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LK3/x;->f:LK3/F;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, LK3/F;->A:Z

    .line 18
    .line 19
    iget-object p0, p0, LK3/F;->h:LK3/v;

    .line 20
    .line 21
    iget-object p0, p0, LK3/v;->a:LK3/v$a;

    .line 22
    .line 23
    iput-boolean v0, p0, LK3/v$a;->f:Z

    .line 24
    .line 25
    return-void
.end method

.method public final e(LJ3/R0;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, LJ3/R0;->a()Landroid/media/metrics/LogSessionId;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {}, LJ3/P0;->a()Landroid/media/metrics/LogSessionId;

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, LJ3/Q0;->a(Landroid/media/metrics/LogSessionId;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 22
    .line 23
    invoke-static {p0, p1}, LJ3/B0;->a(Landroid/media/AudioTrack;Landroid/media/metrics/LogSessionId;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public final f(II)V
    .locals 0

    .line 1
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Landroid/media/AudioTrack;->setOffloadDelayPadding(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g()Z
    .locals 0

    .line 1
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/media/AudioTrack;->isOffloadedPlayback()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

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

.method public final getAudioSessionId()I
    .locals 0

    .line 1
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/media/AudioTrack;->getAudioSessionId()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getPlaybackParameters()Lz3/E;
    .locals 2

    .line 1
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/media/AudioTrack;->getPlaybackParams()Landroid/media/PlaybackParams;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Lz3/E;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/media/PlaybackParams;->getSpeed()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Landroid/media/PlaybackParams;->getPitch()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-direct {v0, v1, p0}, Lz3/E;-><init>(FF)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final getPositionUs()J
    .locals 33

    .line 1
    const/4 v0, 0x1

    .line 2
    move-object/from16 v1, p0

    .line 3
    .line 4
    iget-object v1, v1, LK3/x;->f:LK3/F;

    .line 5
    .line 6
    iget-object v2, v1, LK3/F;->d:Landroid/media/AudioTrack;

    .line 7
    .line 8
    invoke-virtual {v2}, Landroid/media/AudioTrack;->getPlayState()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    iget-object v4, v1, LK3/F;->h:LK3/v;

    .line 13
    .line 14
    const-wide/16 v5, 0x3e8

    .line 15
    .line 16
    const-wide/16 v8, 0x0

    .line 17
    .line 18
    const/4 v10, 0x0

    .line 19
    iget-object v11, v1, LK3/F;->b:LC3/Q;

    .line 20
    .line 21
    const/4 v12, 0x3

    .line 22
    if-ne v3, v12, :cond_1c

    .line 23
    .line 24
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 28
    .line 29
    .line 30
    move-result-wide v13

    .line 31
    div-long/2addr v13, v5

    .line 32
    move-wide v15, v5

    .line 33
    iget-wide v5, v1, LK3/F;->l:J

    .line 34
    .line 35
    sub-long v5, v13, v5

    .line 36
    .line 37
    const-wide/16 v17, 0x7530

    .line 38
    .line 39
    cmp-long v3, v5, v17

    .line 40
    .line 41
    if-ltz v3, :cond_2

    .line 42
    .line 43
    invoke-virtual {v1}, LK3/F;->a()J

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    iget v3, v1, LK3/F;->e:I

    .line 48
    .line 49
    invoke-static {v3, v5, v6}, LC3/d0;->T(IJ)J

    .line 50
    .line 51
    .line 52
    move-result-wide v5

    .line 53
    cmp-long v3, v5, v8

    .line 54
    .line 55
    if-nez v3, :cond_0

    .line 56
    .line 57
    move-object/from16 v24, v1

    .line 58
    .line 59
    move-object/from16 v19, v2

    .line 60
    .line 61
    move-wide/from16 v26, v8

    .line 62
    .line 63
    move v6, v10

    .line 64
    move-object/from16 v28, v11

    .line 65
    .line 66
    move-wide/from16 v17, v15

    .line 67
    .line 68
    goto/16 :goto_c

    .line 69
    .line 70
    :cond_0
    iget v3, v1, LK3/F;->s:I

    .line 71
    .line 72
    move-wide/from16 v17, v15

    .line 73
    .line 74
    iget v15, v1, LK3/F;->i:F

    .line 75
    .line 76
    invoke-static {v5, v6, v15}, LC3/d0;->B(JF)J

    .line 77
    .line 78
    .line 79
    move-result-wide v5

    .line 80
    sub-long/2addr v5, v13

    .line 81
    iget-object v15, v1, LK3/F;->c:[J

    .line 82
    .line 83
    aput-wide v5, v15, v3

    .line 84
    .line 85
    iget v3, v1, LK3/F;->s:I

    .line 86
    .line 87
    add-int/2addr v3, v0

    .line 88
    const/16 v5, 0xa

    .line 89
    .line 90
    rem-int/2addr v3, v5

    .line 91
    iput v3, v1, LK3/F;->s:I

    .line 92
    .line 93
    iget v3, v1, LK3/F;->t:I

    .line 94
    .line 95
    if-ge v3, v5, :cond_1

    .line 96
    .line 97
    add-int/2addr v3, v0

    .line 98
    iput v3, v1, LK3/F;->t:I

    .line 99
    .line 100
    :cond_1
    iput-wide v13, v1, LK3/F;->l:J

    .line 101
    .line 102
    iput-wide v8, v1, LK3/F;->k:J

    .line 103
    .line 104
    move v3, v10

    .line 105
    :goto_0
    iget v5, v1, LK3/F;->t:I

    .line 106
    .line 107
    move-wide/from16 v19, v13

    .line 108
    .line 109
    if-ge v3, v5, :cond_3

    .line 110
    .line 111
    iget-wide v12, v1, LK3/F;->k:J

    .line 112
    .line 113
    aget-wide v21, v15, v3

    .line 114
    .line 115
    int-to-long v5, v5

    .line 116
    div-long v21, v21, v5

    .line 117
    .line 118
    add-long v5, v21, v12

    .line 119
    .line 120
    iput-wide v5, v1, LK3/F;->k:J

    .line 121
    .line 122
    add-int/2addr v3, v0

    .line 123
    move-wide/from16 v13, v19

    .line 124
    .line 125
    const/4 v12, 0x3

    .line 126
    goto :goto_0

    .line 127
    :cond_2
    move-wide/from16 v17, v15

    .line 128
    .line 129
    move-wide/from16 v19, v13

    .line 130
    .line 131
    :cond_3
    iget-wide v5, v1, LK3/F;->n:J

    .line 132
    .line 133
    iget-boolean v3, v1, LK3/F;->g:Z

    .line 134
    .line 135
    const-wide/32 v12, 0x7a120

    .line 136
    .line 137
    .line 138
    if-eqz v3, :cond_5

    .line 139
    .line 140
    iget-object v3, v1, LK3/F;->m:Ljava/lang/reflect/Method;

    .line 141
    .line 142
    if-eqz v3, :cond_5

    .line 143
    .line 144
    iget-wide v14, v1, LK3/F;->o:J

    .line 145
    .line 146
    sub-long v14, v19, v14

    .line 147
    .line 148
    cmp-long v14, v14, v12

    .line 149
    .line 150
    if-ltz v14, :cond_5

    .line 151
    .line 152
    :try_start_0
    new-array v14, v10, [Ljava/lang/Object;

    .line 153
    .line 154
    invoke-virtual {v3, v2, v14}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    check-cast v3, Ljava/lang/Integer;

    .line 159
    .line 160
    sget v14, LC3/d0;->a:I

    .line 161
    .line 162
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 163
    .line 164
    .line 165
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 166
    int-to-long v14, v3

    .line 167
    mul-long v14, v14, v17

    .line 168
    .line 169
    move-wide/from16 v21, v12

    .line 170
    .line 171
    :try_start_1
    iget-wide v12, v1, LK3/F;->f:J

    .line 172
    .line 173
    sub-long/2addr v14, v12

    .line 174
    iput-wide v14, v1, LK3/F;->n:J

    .line 175
    .line 176
    invoke-static {v14, v15, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 177
    .line 178
    .line 179
    move-result-wide v12

    .line 180
    iput-wide v12, v1, LK3/F;->n:J

    .line 181
    .line 182
    const-wide/32 v14, 0x989680

    .line 183
    .line 184
    .line 185
    cmp-long v3, v12, v14

    .line 186
    .line 187
    if-lez v3, :cond_4

    .line 188
    .line 189
    new-instance v3, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    const-string v14, "Ignoring impossibly large audio latency: "

    .line 192
    .line 193
    invoke-direct {v3, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v3, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    iput-wide v8, v1, LK3/F;->n:J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 207
    .line 208
    :cond_4
    :goto_1
    move-wide/from16 v13, v19

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :catch_0
    move-wide/from16 v21, v12

    .line 212
    .line 213
    :catch_1
    const/4 v3, 0x0

    .line 214
    iput-object v3, v1, LK3/F;->m:Ljava/lang/reflect/Method;

    .line 215
    .line 216
    goto :goto_1

    .line 217
    :goto_2
    iput-wide v13, v1, LK3/F;->o:J

    .line 218
    .line 219
    :goto_3
    move-wide v15, v8

    .line 220
    goto :goto_4

    .line 221
    :cond_5
    move-wide/from16 v21, v12

    .line 222
    .line 223
    move-wide/from16 v13, v19

    .line 224
    .line 225
    goto :goto_3

    .line 226
    :goto_4
    iget-wide v8, v1, LK3/F;->n:J

    .line 227
    .line 228
    cmp-long v3, v5, v8

    .line 229
    .line 230
    if-eqz v3, :cond_6

    .line 231
    .line 232
    move v3, v0

    .line 233
    goto :goto_5

    .line 234
    :cond_6
    move v3, v10

    .line 235
    :goto_5
    iget v5, v1, LK3/F;->i:F

    .line 236
    .line 237
    invoke-virtual {v1, v13, v14}, LK3/F;->b(J)J

    .line 238
    .line 239
    .line 240
    move-result-wide v8

    .line 241
    move-object v6, v1

    .line 242
    if-nez v3, :cond_7

    .line 243
    .line 244
    iget-wide v0, v4, LK3/v;->g:J

    .line 245
    .line 246
    sub-long v0, v13, v0

    .line 247
    .line 248
    move-wide/from16 v19, v8

    .line 249
    .line 250
    iget-wide v7, v4, LK3/v;->f:J

    .line 251
    .line 252
    cmp-long v0, v0, v7

    .line 253
    .line 254
    if-gez v0, :cond_8

    .line 255
    .line 256
    move-object/from16 v19, v2

    .line 257
    .line 258
    move-object/from16 v24, v6

    .line 259
    .line 260
    move v6, v10

    .line 261
    move-object/from16 v28, v11

    .line 262
    .line 263
    move-wide/from16 v26, v15

    .line 264
    .line 265
    goto/16 :goto_c

    .line 266
    .line 267
    :cond_7
    move-wide/from16 v19, v8

    .line 268
    .line 269
    :cond_8
    iput-wide v13, v4, LK3/v;->g:J

    .line 270
    .line 271
    iget-object v0, v4, LK3/v;->a:LK3/v$a;

    .line 272
    .line 273
    iget-object v1, v0, LK3/v$a;->a:Landroid/media/AudioTrack;

    .line 274
    .line 275
    iget-object v7, v0, LK3/v$a;->b:Landroid/media/AudioTimestamp;

    .line 276
    .line 277
    invoke-virtual {v1, v7}, Landroid/media/AudioTrack;->getTimestamp(Landroid/media/AudioTimestamp;)Z

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    if-eqz v1, :cond_b

    .line 282
    .line 283
    iget-wide v8, v7, Landroid/media/AudioTimestamp;->framePosition:J

    .line 284
    .line 285
    move-wide/from16 v23, v13

    .line 286
    .line 287
    iget-wide v12, v0, LK3/v$a;->d:J

    .line 288
    .line 289
    cmp-long v25, v12, v8

    .line 290
    .line 291
    if-lez v25, :cond_a

    .line 292
    .line 293
    iget-boolean v3, v0, LK3/v$a;->f:Z

    .line 294
    .line 295
    if-eqz v3, :cond_9

    .line 296
    .line 297
    move-wide/from16 v26, v15

    .line 298
    .line 299
    iget-wide v14, v0, LK3/v$a;->g:J

    .line 300
    .line 301
    add-long/2addr v14, v12

    .line 302
    iput-wide v14, v0, LK3/v$a;->g:J

    .line 303
    .line 304
    iput-boolean v10, v0, LK3/v$a;->f:Z

    .line 305
    .line 306
    goto :goto_6

    .line 307
    :cond_9
    move-wide/from16 v26, v15

    .line 308
    .line 309
    iget-wide v12, v0, LK3/v$a;->c:J

    .line 310
    .line 311
    const-wide/16 v14, 0x1

    .line 312
    .line 313
    add-long/2addr v12, v14

    .line 314
    iput-wide v12, v0, LK3/v$a;->c:J

    .line 315
    .line 316
    goto :goto_6

    .line 317
    :cond_a
    move-wide/from16 v26, v15

    .line 318
    .line 319
    :goto_6
    iput-wide v8, v0, LK3/v$a;->d:J

    .line 320
    .line 321
    iget-wide v12, v0, LK3/v$a;->g:J

    .line 322
    .line 323
    add-long/2addr v8, v12

    .line 324
    iget-wide v12, v0, LK3/v$a;->c:J

    .line 325
    .line 326
    const/16 v14, 0x20

    .line 327
    .line 328
    shl-long/2addr v12, v14

    .line 329
    add-long/2addr v8, v12

    .line 330
    iput-wide v8, v0, LK3/v$a;->e:J

    .line 331
    .line 332
    goto :goto_7

    .line 333
    :cond_b
    move-wide/from16 v23, v13

    .line 334
    .line 335
    move-wide/from16 v26, v15

    .line 336
    .line 337
    :goto_7
    iget v8, v4, LK3/v;->b:I

    .line 338
    .line 339
    if-eqz v1, :cond_e

    .line 340
    .line 341
    iget-wide v12, v7, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 342
    .line 343
    div-long v12, v12, v17

    .line 344
    .line 345
    iget-wide v14, v0, LK3/v$a;->e:J

    .line 346
    .line 347
    iget-object v3, v0, LK3/v$a;->b:Landroid/media/AudioTimestamp;

    .line 348
    .line 349
    move-object/from16 v28, v11

    .line 350
    .line 351
    iget-wide v10, v3, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 352
    .line 353
    div-long v10, v10, v17

    .line 354
    .line 355
    invoke-static {v8, v14, v15}, LC3/d0;->T(IJ)J

    .line 356
    .line 357
    .line 358
    move-result-wide v14

    .line 359
    sub-long v10, v23, v10

    .line 360
    .line 361
    invoke-static {v10, v11, v5}, LC3/d0;->y(JF)J

    .line 362
    .line 363
    .line 364
    move-result-wide v10

    .line 365
    add-long/2addr v10, v14

    .line 366
    sub-long v14, v12, v23

    .line 367
    .line 368
    invoke-static {v14, v15}, Ljava/lang/Math;->abs(J)J

    .line 369
    .line 370
    .line 371
    move-result-wide v14

    .line 372
    const-wide/32 v29, 0x4c4b40

    .line 373
    .line 374
    .line 375
    cmp-long v3, v14, v29

    .line 376
    .line 377
    const-string v14, ", "

    .line 378
    .line 379
    iget-object v15, v4, LK3/v;->c:LK3/x$c;

    .line 380
    .line 381
    if-lez v3, :cond_c

    .line 382
    .line 383
    iget-wide v10, v0, LK3/v$a;->e:J

    .line 384
    .line 385
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 386
    .line 387
    .line 388
    new-instance v3, Ljava/lang/StringBuilder;

    .line 389
    .line 390
    const-string v9, "Spurious audio timestamp (system clock mismatch): "

    .line 391
    .line 392
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v3, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    invoke-virtual {v3, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    move-wide/from16 v9, v23

    .line 405
    .line 406
    invoke-static {v3, v14, v9, v10, v14}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 407
    .line 408
    .line 409
    move-wide/from16 v11, v19

    .line 410
    .line 411
    invoke-virtual {v3, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    iget-object v11, v15, LK3/x$c;->a:LK3/x;

    .line 418
    .line 419
    invoke-virtual {v11}, LK3/x;->j()J

    .line 420
    .line 421
    .line 422
    move-result-wide v11

    .line 423
    invoke-virtual {v3, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v3

    .line 430
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    const/4 v3, 0x4

    .line 434
    invoke-virtual {v4, v3}, LK3/v;->a(I)V

    .line 435
    .line 436
    .line 437
    move/from16 v20, v1

    .line 438
    .line 439
    move-object/from16 v19, v2

    .line 440
    .line 441
    move-object/from16 v24, v6

    .line 442
    .line 443
    move-object/from16 v23, v7

    .line 444
    .line 445
    move-wide v1, v9

    .line 446
    goto/16 :goto_8

    .line 447
    .line 448
    :cond_c
    move-wide/from16 v31, v19

    .line 449
    .line 450
    move/from16 v20, v1

    .line 451
    .line 452
    move-object/from16 v19, v2

    .line 453
    .line 454
    move-wide/from16 v1, v23

    .line 455
    .line 456
    move-wide/from16 v23, v10

    .line 457
    .line 458
    move-wide/from16 v9, v31

    .line 459
    .line 460
    sub-long v23, v23, v9

    .line 461
    .line 462
    invoke-static/range {v23 .. v24}, Ljava/lang/Math;->abs(J)J

    .line 463
    .line 464
    .line 465
    move-result-wide v23

    .line 466
    cmp-long v3, v23, v29

    .line 467
    .line 468
    if-lez v3, :cond_d

    .line 469
    .line 470
    move-object v11, v6

    .line 471
    move-object/from16 v23, v7

    .line 472
    .line 473
    iget-wide v6, v0, LK3/v$a;->e:J

    .line 474
    .line 475
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 476
    .line 477
    .line 478
    new-instance v3, Ljava/lang/StringBuilder;

    .line 479
    .line 480
    move-object/from16 v24, v11

    .line 481
    .line 482
    const-string v11, "Spurious audio timestamp (frame position mismatch): "

    .line 483
    .line 484
    invoke-direct {v3, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 488
    .line 489
    .line 490
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 491
    .line 492
    .line 493
    invoke-virtual {v3, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    .line 496
    invoke-static {v3, v14, v1, v2, v14}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v3, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    iget-object v6, v15, LK3/x$c;->a:LK3/x;

    .line 506
    .line 507
    invoke-virtual {v6}, LK3/x;->j()J

    .line 508
    .line 509
    .line 510
    move-result-wide v6

    .line 511
    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 512
    .line 513
    .line 514
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v3

    .line 518
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    const/4 v3, 0x4

    .line 522
    invoke-virtual {v4, v3}, LK3/v;->a(I)V

    .line 523
    .line 524
    .line 525
    goto :goto_8

    .line 526
    :cond_d
    move-object/from16 v24, v6

    .line 527
    .line 528
    move-object/from16 v23, v7

    .line 529
    .line 530
    const/4 v3, 0x4

    .line 531
    iget v6, v4, LK3/v;->d:I

    .line 532
    .line 533
    if-ne v6, v3, :cond_f

    .line 534
    .line 535
    const/4 v3, 0x0

    .line 536
    invoke-virtual {v4, v3}, LK3/v;->a(I)V

    .line 537
    .line 538
    .line 539
    goto :goto_8

    .line 540
    :cond_e
    move/from16 v20, v1

    .line 541
    .line 542
    move-object/from16 v19, v2

    .line 543
    .line 544
    move-object/from16 v28, v11

    .line 545
    .line 546
    move-wide/from16 v1, v23

    .line 547
    .line 548
    move-object/from16 v24, v6

    .line 549
    .line 550
    move-object/from16 v23, v7

    .line 551
    .line 552
    :cond_f
    :goto_8
    iget v6, v4, LK3/v;->d:I

    .line 553
    .line 554
    if-eqz v6, :cond_1a

    .line 555
    .line 556
    const/4 v3, 0x1

    .line 557
    if-eq v6, v3, :cond_15

    .line 558
    .line 559
    const/4 v12, 0x2

    .line 560
    if-eq v6, v12, :cond_13

    .line 561
    .line 562
    const/4 v0, 0x3

    .line 563
    if-eq v6, v0, :cond_12

    .line 564
    .line 565
    const/4 v0, 0x4

    .line 566
    if-ne v6, v0, :cond_11

    .line 567
    .line 568
    :cond_10
    :goto_9
    const/4 v6, 0x0

    .line 569
    goto/16 :goto_c

    .line 570
    .line 571
    :cond_11
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 572
    .line 573
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 574
    .line 575
    .line 576
    throw v0

    .line 577
    :cond_12
    if-eqz v20, :cond_10

    .line 578
    .line 579
    const/4 v0, 0x0

    .line 580
    invoke-virtual {v4, v0}, LK3/v;->a(I)V

    .line 581
    .line 582
    .line 583
    goto :goto_a

    .line 584
    :cond_13
    const/4 v0, 0x0

    .line 585
    if-nez v20, :cond_14

    .line 586
    .line 587
    invoke-virtual {v4, v0}, LK3/v;->a(I)V

    .line 588
    .line 589
    .line 590
    :cond_14
    :goto_a
    move v6, v0

    .line 591
    goto/16 :goto_c

    .line 592
    .line 593
    :cond_15
    if-eqz v20, :cond_19

    .line 594
    .line 595
    iget-wide v6, v0, LK3/v$a;->e:J

    .line 596
    .line 597
    iget-wide v9, v4, LK3/v;->h:J

    .line 598
    .line 599
    cmp-long v6, v6, v9

    .line 600
    .line 601
    if-gtz v6, :cond_16

    .line 602
    .line 603
    goto :goto_b

    .line 604
    :cond_16
    iget-wide v6, v4, LK3/v;->i:J

    .line 605
    .line 606
    invoke-static {v8, v9, v10}, LC3/d0;->T(IJ)J

    .line 607
    .line 608
    .line 609
    move-result-wide v9

    .line 610
    sub-long v13, v1, v6

    .line 611
    .line 612
    invoke-static {v13, v14, v5}, LC3/d0;->y(JF)J

    .line 613
    .line 614
    .line 615
    move-result-wide v6

    .line 616
    add-long/2addr v6, v9

    .line 617
    iget-wide v9, v0, LK3/v$a;->e:J

    .line 618
    .line 619
    iget-object v11, v0, LK3/v$a;->b:Landroid/media/AudioTimestamp;

    .line 620
    .line 621
    iget-wide v13, v11, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 622
    .line 623
    div-long v13, v13, v17

    .line 624
    .line 625
    invoke-static {v8, v9, v10}, LC3/d0;->T(IJ)J

    .line 626
    .line 627
    .line 628
    move-result-wide v8

    .line 629
    sub-long v13, v1, v13

    .line 630
    .line 631
    invoke-static {v13, v14, v5}, LC3/d0;->y(JF)J

    .line 632
    .line 633
    .line 634
    move-result-wide v10

    .line 635
    add-long/2addr v10, v8

    .line 636
    sub-long/2addr v10, v6

    .line 637
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(J)J

    .line 638
    .line 639
    .line 640
    move-result-wide v5

    .line 641
    cmp-long v5, v5, v17

    .line 642
    .line 643
    if-gez v5, :cond_17

    .line 644
    .line 645
    const/4 v12, 0x2

    .line 646
    invoke-virtual {v4, v12}, LK3/v;->a(I)V

    .line 647
    .line 648
    .line 649
    goto :goto_9

    .line 650
    :cond_17
    :goto_b
    iget-wide v5, v4, LK3/v;->e:J

    .line 651
    .line 652
    sub-long v13, v1, v5

    .line 653
    .line 654
    const-wide/32 v1, 0x1e8480

    .line 655
    .line 656
    .line 657
    cmp-long v1, v13, v1

    .line 658
    .line 659
    if-lez v1, :cond_18

    .line 660
    .line 661
    const/4 v1, 0x3

    .line 662
    invoke-virtual {v4, v1}, LK3/v;->a(I)V

    .line 663
    .line 664
    .line 665
    goto :goto_9

    .line 666
    :cond_18
    iget-wide v0, v0, LK3/v$a;->e:J

    .line 667
    .line 668
    iput-wide v0, v4, LK3/v;->h:J

    .line 669
    .line 670
    move-object/from16 v5, v23

    .line 671
    .line 672
    iget-wide v0, v5, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 673
    .line 674
    div-long v0, v0, v17

    .line 675
    .line 676
    iput-wide v0, v4, LK3/v;->i:J

    .line 677
    .line 678
    goto :goto_9

    .line 679
    :cond_19
    const/4 v6, 0x0

    .line 680
    invoke-virtual {v4, v6}, LK3/v;->a(I)V

    .line 681
    .line 682
    .line 683
    goto :goto_c

    .line 684
    :cond_1a
    move-object/from16 v5, v23

    .line 685
    .line 686
    const/4 v6, 0x0

    .line 687
    if-eqz v20, :cond_1b

    .line 688
    .line 689
    iget-wide v1, v5, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 690
    .line 691
    div-long v7, v1, v17

    .line 692
    .line 693
    iget-wide v9, v4, LK3/v;->e:J

    .line 694
    .line 695
    cmp-long v5, v7, v9

    .line 696
    .line 697
    if-ltz v5, :cond_1d

    .line 698
    .line 699
    iget-wide v7, v0, LK3/v$a;->e:J

    .line 700
    .line 701
    iput-wide v7, v4, LK3/v;->h:J

    .line 702
    .line 703
    div-long v1, v1, v17

    .line 704
    .line 705
    iput-wide v1, v4, LK3/v;->i:J

    .line 706
    .line 707
    const/4 v3, 0x1

    .line 708
    invoke-virtual {v4, v3}, LK3/v;->a(I)V

    .line 709
    .line 710
    .line 711
    goto :goto_c

    .line 712
    :cond_1b
    iget-wide v7, v4, LK3/v;->e:J

    .line 713
    .line 714
    sub-long v13, v1, v7

    .line 715
    .line 716
    cmp-long v0, v13, v21

    .line 717
    .line 718
    if-lez v0, :cond_1d

    .line 719
    .line 720
    const/4 v0, 0x3

    .line 721
    invoke-virtual {v4, v0}, LK3/v;->a(I)V

    .line 722
    .line 723
    .line 724
    goto :goto_c

    .line 725
    :cond_1c
    move-object/from16 v24, v1

    .line 726
    .line 727
    move-object/from16 v19, v2

    .line 728
    .line 729
    move-wide/from16 v17, v5

    .line 730
    .line 731
    move-wide/from16 v26, v8

    .line 732
    .line 733
    move v6, v10

    .line 734
    move-object/from16 v28, v11

    .line 735
    .line 736
    :cond_1d
    :goto_c
    invoke-virtual/range {v28 .. v28}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 737
    .line 738
    .line 739
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 740
    .line 741
    .line 742
    move-result-wide v0

    .line 743
    div-long v0, v0, v17

    .line 744
    .line 745
    iget v2, v4, LK3/v;->d:I

    .line 746
    .line 747
    const/4 v12, 0x2

    .line 748
    if-ne v2, v12, :cond_1e

    .line 749
    .line 750
    const/4 v10, 0x1

    .line 751
    goto :goto_d

    .line 752
    :cond_1e
    move v10, v6

    .line 753
    :goto_d
    if-eqz v10, :cond_1f

    .line 754
    .line 755
    move-object/from16 v6, v24

    .line 756
    .line 757
    iget v2, v6, LK3/F;->i:F

    .line 758
    .line 759
    iget-object v5, v4, LK3/v;->a:LK3/v$a;

    .line 760
    .line 761
    iget-wide v7, v5, LK3/v$a;->e:J

    .line 762
    .line 763
    iget-object v5, v5, LK3/v$a;->b:Landroid/media/AudioTimestamp;

    .line 764
    .line 765
    iget-wide v11, v5, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 766
    .line 767
    div-long v11, v11, v17

    .line 768
    .line 769
    iget v5, v4, LK3/v;->b:I

    .line 770
    .line 771
    invoke-static {v5, v7, v8}, LC3/d0;->T(IJ)J

    .line 772
    .line 773
    .line 774
    move-result-wide v7

    .line 775
    sub-long v11, v0, v11

    .line 776
    .line 777
    invoke-static {v11, v12, v2}, LC3/d0;->y(JF)J

    .line 778
    .line 779
    .line 780
    move-result-wide v11

    .line 781
    add-long/2addr v11, v7

    .line 782
    :goto_e
    move-wide v13, v11

    .line 783
    goto :goto_f

    .line 784
    :cond_1f
    move-object/from16 v6, v24

    .line 785
    .line 786
    invoke-virtual {v6, v0, v1}, LK3/F;->b(J)J

    .line 787
    .line 788
    .line 789
    move-result-wide v11

    .line 790
    goto :goto_e

    .line 791
    :goto_f
    invoke-virtual/range {v19 .. v19}, Landroid/media/AudioTrack;->getPlayState()I

    .line 792
    .line 793
    .line 794
    move-result v2

    .line 795
    const/4 v5, 0x3

    .line 796
    if-ne v2, v5, :cond_23

    .line 797
    .line 798
    if-nez v10, :cond_20

    .line 799
    .line 800
    iget v2, v4, LK3/v;->d:I

    .line 801
    .line 802
    if-eqz v2, :cond_21

    .line 803
    .line 804
    const/4 v3, 0x1

    .line 805
    if-ne v2, v3, :cond_20

    .line 806
    .line 807
    goto :goto_10

    .line 808
    :cond_20
    invoke-virtual {v6, v13, v14}, LK3/F;->d(J)V

    .line 809
    .line 810
    .line 811
    :cond_21
    :goto_10
    iget-wide v2, v6, LK3/F;->z:J

    .line 812
    .line 813
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    cmp-long v4, v2, v4

    .line 819
    .line 820
    if-eqz v4, :cond_22

    .line 821
    .line 822
    sub-long v2, v0, v2

    .line 823
    .line 824
    iget-wide v4, v6, LK3/F;->y:J

    .line 825
    .line 826
    sub-long v4, v13, v4

    .line 827
    .line 828
    iget v7, v6, LK3/F;->i:F

    .line 829
    .line 830
    invoke-static {v2, v3, v7}, LC3/d0;->y(JF)J

    .line 831
    .line 832
    .line 833
    move-result-wide v2

    .line 834
    iget-wide v7, v6, LK3/F;->y:J

    .line 835
    .line 836
    add-long/2addr v7, v2

    .line 837
    sub-long v9, v7, v13

    .line 838
    .line 839
    invoke-static {v9, v10}, Ljava/lang/Math;->abs(J)J

    .line 840
    .line 841
    .line 842
    move-result-wide v9

    .line 843
    cmp-long v4, v4, v26

    .line 844
    .line 845
    if-eqz v4, :cond_22

    .line 846
    .line 847
    const-wide/32 v4, 0xf4240

    .line 848
    .line 849
    .line 850
    cmp-long v4, v9, v4

    .line 851
    .line 852
    if-gez v4, :cond_22

    .line 853
    .line 854
    const-wide/16 v4, 0xa

    .line 855
    .line 856
    mul-long/2addr v2, v4

    .line 857
    const-wide/16 v4, 0x64

    .line 858
    .line 859
    div-long/2addr v2, v4

    .line 860
    sub-long v15, v7, v2

    .line 861
    .line 862
    add-long v17, v7, v2

    .line 863
    .line 864
    invoke-static/range {v13 .. v18}, LC3/d0;->k(JJJ)J

    .line 865
    .line 866
    .line 867
    move-result-wide v13

    .line 868
    :cond_22
    iput-wide v0, v6, LK3/F;->z:J

    .line 869
    .line 870
    iput-wide v13, v6, LK3/F;->y:J

    .line 871
    .line 872
    goto :goto_11

    .line 873
    :cond_23
    const/4 v3, 0x1

    .line 874
    if-ne v2, v3, :cond_24

    .line 875
    .line 876
    invoke-virtual {v6, v13, v14}, LK3/F;->d(J)V

    .line 877
    .line 878
    .line 879
    :cond_24
    :goto_11
    return-wide v13
.end method

.method public final getSampleRate()I
    .locals 0

    .line 1
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/media/AudioTrack;->getSampleRate()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final h(JILjava/nio/ByteBuffer;)Z
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/h$b;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p4

    .line 2
    .line 3
    iget-object v0, p0, LK3/x;->b:LK3/i$f;

    .line 4
    .line 5
    iget-boolean v6, p0, LK3/x;->g:Z

    .line 6
    .line 7
    if-nez v6, :cond_0

    .line 8
    .line 9
    iget v2, p0, LK3/x;->o:I

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    iget v2, v0, LK3/i$f;->a:I

    .line 14
    .line 15
    invoke-static {v2, v1}, LK3/M;->i(ILjava/nio/ByteBuffer;)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iput v2, p0, LK3/x;->o:I

    .line 20
    .line 21
    :cond_0
    iget-object v2, p0, LK3/x;->j:LC3/w;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    iget-object v4, v2, LC3/w;->b:Ljava/lang/Thread;

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v8, 0x1

    .line 34
    if-ne v3, v4, :cond_1

    .line 35
    .line 36
    move v3, v8

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move v3, v7

    .line 39
    :goto_0
    iget-object v4, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 40
    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0}, LK3/x;->j()J

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Landroid/media/AudioTrack;->getUnderrunCount()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    iget v5, p0, LK3/x;->p:I

    .line 51
    .line 52
    if-le v3, v5, :cond_2

    .line 53
    .line 54
    move v5, v8

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    move v5, v7

    .line 57
    :goto_1
    iput v3, p0, LK3/x;->p:I

    .line 58
    .line 59
    if-eqz v5, :cond_3

    .line 60
    .line 61
    new-instance v3, LHd/b;

    .line 62
    .line 63
    const/4 v5, 0x3

    .line 64
    invoke-direct {v3, v5}, LHd/b;-><init>(I)V

    .line 65
    .line 66
    .line 67
    const/4 v5, -0x1

    .line 68
    invoke-virtual {v2, v5, v3}, LC3/w;->f(ILC3/w$a;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    invoke-virtual {v1}, Ljava/nio/Buffer;->remaining()I

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    iget-boolean v0, v0, LK3/i$f;->d:Z

    .line 76
    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    const-wide/high16 v2, -0x8000000000000000L

    .line 80
    .line 81
    cmp-long v0, p1, v2

    .line 82
    .line 83
    if-nez v0, :cond_4

    .line 84
    .line 85
    iget-wide p1, p0, LK3/x;->n:J

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_4
    iput-wide p1, p0, LK3/x;->n:J

    .line 89
    .line 90
    :goto_2
    invoke-virtual {v1}, Ljava/nio/Buffer;->remaining()I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    const-wide/16 v10, 0x3e8

    .line 95
    .line 96
    mul-long/2addr p1, v10

    .line 97
    const/4 v3, 0x1

    .line 98
    move-object v0, v4

    .line 99
    move-wide v4, p1

    .line 100
    invoke-virtual/range {v0 .. v5}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;IIJ)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    goto :goto_3

    .line 105
    :cond_5
    move-object v0, v4

    .line 106
    invoke-virtual {v1}, Ljava/nio/Buffer;->remaining()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    invoke-virtual {v0, v1, p1, v8}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    :goto_3
    if-gez p1, :cond_9

    .line 115
    .line 116
    const/4 p2, -0x6

    .line 117
    if-eq p1, p2, :cond_6

    .line 118
    .line 119
    const/16 p2, -0x20

    .line 120
    .line 121
    if-ne p1, p2, :cond_7

    .line 122
    .line 123
    :cond_6
    move v7, v8

    .line 124
    :cond_7
    if-eqz v7, :cond_8

    .line 125
    .line 126
    iget-object p0, p0, LK3/x;->d:LK3/x$a;

    .line 127
    .line 128
    if-eqz p0, :cond_8

    .line 129
    .line 130
    check-cast p0, LK3/E$b;

    .line 131
    .line 132
    iget-object p0, p0, LK3/E$b;->a:LK3/E;

    .line 133
    .line 134
    iget-object p2, p0, LK3/E;->i:LK3/c;

    .line 135
    .line 136
    if-eqz p2, :cond_8

    .line 137
    .line 138
    sget-object p3, LK3/a;->f:LK3/a;

    .line 139
    .line 140
    iput-object p3, p0, LK3/E;->h:LK3/a;

    .line 141
    .line 142
    invoke-virtual {p2, p3}, LK3/c;->b(LK3/a;)V

    .line 143
    .line 144
    .line 145
    :cond_8
    new-instance p0, LK3/h$b;

    .line 146
    .line 147
    invoke-direct {p0, p1, v7}, LK3/h$b;-><init>(IZ)V

    .line 148
    .line 149
    .line 150
    throw p0

    .line 151
    :cond_9
    if-ne p1, v9, :cond_a

    .line 152
    .line 153
    move v7, v8

    .line 154
    :cond_a
    if-eqz v6, :cond_b

    .line 155
    .line 156
    iget-wide p2, p0, LK3/x;->l:J

    .line 157
    .line 158
    int-to-long v0, p1

    .line 159
    add-long/2addr p2, v0

    .line 160
    iput-wide p2, p0, LK3/x;->l:J

    .line 161
    .line 162
    return v7

    .line 163
    :cond_b
    if-eqz v7, :cond_c

    .line 164
    .line 165
    iget-wide p1, p0, LK3/x;->m:J

    .line 166
    .line 167
    iget v0, p0, LK3/x;->o:I

    .line 168
    .line 169
    int-to-long v0, v0

    .line 170
    int-to-long v2, p3

    .line 171
    mul-long/2addr v0, v2

    .line 172
    add-long/2addr v0, p1

    .line 173
    iput-wide v0, p0, LK3/x;->m:J

    .line 174
    .line 175
    :cond_c
    return v7
.end method

.method public final i()J
    .locals 2

    .line 1
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/media/AudioTrack;->getBufferSizeInFrames()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    int-to-long v0, p0

    .line 8
    return-wide v0
.end method

.method public final j()J
    .locals 6

    .line 1
    iget-boolean v0, p0, LK3/x;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide v0, p0, LK3/x;->l:J

    .line 6
    .line 7
    iget p0, p0, LK3/x;->h:I

    .line 8
    .line 9
    int-to-long v2, p0

    .line 10
    sget p0, LC3/d0;->a:I

    .line 11
    .line 12
    add-long/2addr v0, v2

    .line 13
    const-wide/16 v4, 0x1

    .line 14
    .line 15
    sub-long/2addr v0, v4

    .line 16
    div-long/2addr v0, v2

    .line 17
    return-wide v0

    .line 18
    :cond_0
    iget-wide v0, p0, LK3/x;->m:J

    .line 19
    .line 20
    return-wide v0
.end method

.method public final pause()V
    .locals 6

    .line 1
    iget-object v0, p0, LK3/x;->f:LK3/F;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    iput-wide v1, v0, LK3/F;->k:J

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iput v3, v0, LK3/F;->t:I

    .line 9
    .line 10
    iput v3, v0, LK3/F;->s:I

    .line 11
    .line 12
    iput-wide v1, v0, LK3/F;->l:J

    .line 13
    .line 14
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    iput-wide v1, v0, LK3/F;->y:J

    .line 20
    .line 21
    iput-wide v1, v0, LK3/F;->z:J

    .line 22
    .line 23
    iget-wide v4, v0, LK3/F;->u:J

    .line 24
    .line 25
    cmp-long v1, v4, v1

    .line 26
    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    iget-object v1, v0, LK3/F;->h:LK3/v;

    .line 30
    .line 31
    invoke-virtual {v1, v3}, LK3/v;->a(I)V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {v0}, LK3/F;->a()J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    iput-wide v1, v0, LK3/F;->w:J

    .line 39
    .line 40
    iget-boolean v0, p0, LK3/x;->k:Z

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, LK3/x;->g()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void

    .line 52
    :cond_2
    :goto_0
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/media/AudioTrack;->pause()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final play()V
    .locals 5

    .line 1
    iget-object v0, p0, LK3/x;->f:LK3/F;

    .line 2
    .line 3
    iget-wide v1, v0, LK3/F;->u:J

    .line 4
    .line 5
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v1, v1, v3

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, v0, LK3/F;->b:LC3/Q;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    invoke-static {v1, v2}, LC3/d0;->N(J)J

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    iput-wide v1, v0, LK3/F;->u:J

    .line 28
    .line 29
    :cond_0
    invoke-virtual {v0}, LK3/F;->a()J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    iget v3, v0, LK3/F;->e:I

    .line 34
    .line 35
    invoke-static {v3, v1, v2}, LC3/d0;->T(IJ)J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    iput-wide v1, v0, LK3/F;->j:J

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    iget-object v0, v0, LK3/F;->h:LK3/v;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, LK3/v;->a(I)V

    .line 45
    .line 46
    .line 47
    iget-boolean v0, p0, LK3/x;->k:Z

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, LK3/x;->g()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    return-void

    .line 59
    :cond_2
    :goto_0
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/media/AudioTrack;->play()V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final release()V
    .locals 6

    .line 1
    iget-object v0, p0, LK3/x;->f:LK3/F;

    .line 2
    .line 3
    iget-object v0, v0, LK3/F;->d:Landroid/media/AudioTrack;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x3

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, LK3/x;->g()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, LK3/x;->i:LK3/x$d;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object v2, v0, LK3/x$d;->c:LK3/x;

    .line 30
    .line 31
    iget-object v2, v2, LK3/x;->a:Landroid/media/AudioTrack;

    .line 32
    .line 33
    iget-object v3, v0, LK3/x$d;->b:LK3/x$d$a;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/media/AudioTrack;->unregisterStreamEventCallback(Landroid/media/AudioTrack$StreamEventCallback;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, v0, LK3/x$d;->a:Landroid/os/Handler;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, LK3/x;->e:LK3/x$b;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    iget-object v2, v0, LK3/x$b;->d:LK3/y;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    iget-object v3, v0, LK3/x$b;->a:Landroid/media/AudioTrack;

    .line 53
    .line 54
    invoke-virtual {v3, v2}, Landroid/media/AudioTrack;->removeOnRoutingChangedListener(Landroid/media/AudioRouting$OnRoutingChangedListener;)V

    .line 55
    .line 56
    .line 57
    iput-object v1, v0, LK3/x$b;->d:LK3/y;

    .line 58
    .line 59
    iput-object v1, p0, LK3/x;->e:LK3/x$b;

    .line 60
    .line 61
    :cond_2
    iget-object v0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 62
    .line 63
    iget-object p0, p0, LK3/x;->j:LC3/w;

    .line 64
    .line 65
    invoke-static {v1}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    sget-object v2, LK3/x;->q:Ljava/lang/Object;

    .line 70
    .line 71
    monitor-enter v2

    .line 72
    :try_start_0
    sget-object v3, LK3/x;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 73
    .line 74
    if-nez v3, :cond_3

    .line 75
    .line 76
    new-instance v3, LC3/a0;

    .line 77
    .line 78
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-static {v3}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    sput-object v3, LK3/x;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception p0

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    :goto_0
    sget v3, LK3/x;->s:I

    .line 91
    .line 92
    add-int/lit8 v3, v3, 0x1

    .line 93
    .line 94
    sput v3, LK3/x;->s:I

    .line 95
    .line 96
    sget-object v3, LK3/x;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 97
    .line 98
    new-instance v4, LJ6/m;

    .line 99
    .line 100
    const/4 v5, 0x1

    .line 101
    invoke-direct {v4, v0, v1, p0, v5}, LJ6/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 105
    .line 106
    const-wide/16 v0, 0x14

    .line 107
    .line 108
    invoke-interface {v3, v4, v0, v1, p0}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 109
    .line 110
    .line 111
    monitor-exit v2

    .line 112
    return-void

    .line 113
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    throw p0
.end method

.method public final setVolume(F)V
    .locals 0

    .line 1
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/media/AudioTrack;->setVolume(F)I

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final stop()V
    .locals 5

    .line 1
    iget-boolean v0, p0, LK3/x;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LK3/x;->k:Z

    .line 8
    .line 9
    invoke-virtual {p0}, LK3/x;->j()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iget-object v2, p0, LK3/x;->f:LK3/F;

    .line 14
    .line 15
    invoke-virtual {v2}, LK3/F;->a()J

    .line 16
    .line 17
    .line 18
    move-result-wide v3

    .line 19
    iput-wide v3, v2, LK3/F;->w:J

    .line 20
    .line 21
    iget-object v3, v2, LK3/F;->b:LC3/Q;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    invoke-static {v3, v4}, LC3/d0;->N(J)J

    .line 31
    .line 32
    .line 33
    move-result-wide v3

    .line 34
    iput-wide v3, v2, LK3/F;->u:J

    .line 35
    .line 36
    iput-wide v0, v2, LK3/F;->x:J

    .line 37
    .line 38
    iget-object p0, p0, LK3/x;->a:Landroid/media/AudioTrack;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/media/AudioTrack;->stop()V

    .line 41
    .line 42
    .line 43
    return-void
.end method
