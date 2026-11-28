.class public final Landroidx/media3/exoplayer/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/b$b;,
        Landroidx/media3/exoplayer/b$a;
    }
.end annotation


# static fields
.field public static final r:LUf/l0;


# instance fields
.field public final a:Lz3/M$d;

.field public final b:Lz3/M$b;

.field public final c:LV3/e;

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:J

.field public final h:J

.field public final i:J

.field public final j:J

.field public final k:J

.field public final l:I

.field public final m:Z

.field public final n:J

.field public final o:LUf/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/G<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final p:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "LJ3/R0;",
            "Landroidx/media3/exoplayer/b$b;",
            ">;"
        }
    .end annotation
.end field

.field public q:J


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    const-string v5, "rawresource"

    .line 4
    .line 5
    const-string v6, "asset"

    .line 6
    .line 7
    const-string v1, "file"

    .line 8
    .line 9
    const-string v2, "content"

    .line 10
    .line 11
    const-string v3, "data"

    .line 12
    .line 13
    const-string v4, "android.resource"

    .line 14
    .line 15
    filled-new-array/range {v1 .. v6}, [Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x6

    .line 20
    invoke-static {v1, v0}, Lcom/apple/android/music/library3/librarypin/q;->g(I[Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v1, v0}, LUf/E;->s(I[Ljava/lang/Object;)LUf/l0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Landroidx/media3/exoplayer/b;->r:LUf/l0;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>()V
    .locals 12

    .line 1
    new-instance v0, LV3/e;

    .line 2
    .line 3
    invoke-direct {v0}, LV3/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LUf/m0;->g:LUf/m0;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x3e8

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const-string v4, "bufferForPlaybackMs"

    .line 15
    .line 16
    const-string v5, "0"

    .line 17
    .line 18
    invoke-static {v2, v3, v4, v5}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v6, "bufferForPlaybackForLocalPlaybackMs"

    .line 22
    .line 23
    invoke-static {v2, v3, v6, v5}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/16 v7, 0x7d0

    .line 27
    .line 28
    const-string v8, "bufferForPlaybackAfterRebufferMs"

    .line 29
    .line 30
    invoke-static {v7, v3, v8, v5}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v9, "bufferForPlaybackAfterRebufferForLocalPlaybackMs"

    .line 34
    .line 35
    invoke-static {v2, v3, v9, v5}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const v10, 0xc350

    .line 39
    .line 40
    .line 41
    const-string v11, "minBufferMs"

    .line 42
    .line 43
    invoke-static {v10, v2, v11, v4}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v4, "minBufferForLocalPlaybackMs"

    .line 47
    .line 48
    invoke-static {v2, v2, v4, v6}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v10, v7, v11, v8}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v2, v2, v4, v9}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v6, "maxBufferMs"

    .line 58
    .line 59
    invoke-static {v10, v10, v6, v11}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string v6, "maxBufferForLocalPlaybackMs"

    .line 63
    .line 64
    invoke-static {v10, v2, v6, v4}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v4, "backBufferDurationMs"

    .line 68
    .line 69
    invoke-static {v3, v3, v4, v5}, Landroidx/media3/exoplayer/b;->i(IILjava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance v4, Lz3/M$d;

    .line 73
    .line 74
    invoke-direct {v4}, Lz3/M$d;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object v4, p0, Landroidx/media3/exoplayer/b;->a:Lz3/M$d;

    .line 78
    .line 79
    new-instance v4, Lz3/M$b;

    .line 80
    .line 81
    invoke-direct {v4}, Lz3/M$b;-><init>()V

    .line 82
    .line 83
    .line 84
    iput-object v4, p0, Landroidx/media3/exoplayer/b;->b:Lz3/M$b;

    .line 85
    .line 86
    iput-object v0, p0, Landroidx/media3/exoplayer/b;->c:LV3/e;

    .line 87
    .line 88
    int-to-long v4, v10

    .line 89
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 90
    .line 91
    .line 92
    move-result-wide v8

    .line 93
    iput-wide v8, p0, Landroidx/media3/exoplayer/b;->d:J

    .line 94
    .line 95
    int-to-long v8, v2

    .line 96
    invoke-static {v8, v9}, LC3/d0;->N(J)J

    .line 97
    .line 98
    .line 99
    move-result-wide v10

    .line 100
    iput-wide v10, p0, Landroidx/media3/exoplayer/b;->e:J

    .line 101
    .line 102
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 103
    .line 104
    .line 105
    move-result-wide v10

    .line 106
    iput-wide v10, p0, Landroidx/media3/exoplayer/b;->f:J

    .line 107
    .line 108
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 109
    .line 110
    .line 111
    move-result-wide v4

    .line 112
    iput-wide v4, p0, Landroidx/media3/exoplayer/b;->g:J

    .line 113
    .line 114
    invoke-static {v8, v9}, LC3/d0;->N(J)J

    .line 115
    .line 116
    .line 117
    move-result-wide v4

    .line 118
    iput-wide v4, p0, Landroidx/media3/exoplayer/b;->h:J

    .line 119
    .line 120
    invoke-static {v8, v9}, LC3/d0;->N(J)J

    .line 121
    .line 122
    .line 123
    move-result-wide v4

    .line 124
    iput-wide v4, p0, Landroidx/media3/exoplayer/b;->i:J

    .line 125
    .line 126
    int-to-long v4, v7

    .line 127
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 128
    .line 129
    .line 130
    move-result-wide v4

    .line 131
    iput-wide v4, p0, Landroidx/media3/exoplayer/b;->j:J

    .line 132
    .line 133
    invoke-static {v8, v9}, LC3/d0;->N(J)J

    .line 134
    .line 135
    .line 136
    move-result-wide v4

    .line 137
    iput-wide v4, p0, Landroidx/media3/exoplayer/b;->k:J

    .line 138
    .line 139
    const/4 v0, -0x1

    .line 140
    iput v0, p0, Landroidx/media3/exoplayer/b;->l:I

    .line 141
    .line 142
    const/4 v0, 0x1

    .line 143
    iput-boolean v0, p0, Landroidx/media3/exoplayer/b;->m:Z

    .line 144
    .line 145
    int-to-long v2, v3

    .line 146
    invoke-static {v2, v3}, LC3/d0;->N(J)J

    .line 147
    .line 148
    .line 149
    move-result-wide v2

    .line 150
    iput-wide v2, p0, Landroidx/media3/exoplayer/b;->n:J

    .line 151
    .line 152
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 153
    .line 154
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    iput-object v0, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 158
    .line 159
    invoke-static {v1}, LUf/G;->b(Ljava/util/Map;)LUf/G;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    iput-object v0, p0, Landroidx/media3/exoplayer/b;->o:LUf/G;

    .line 164
    .line 165
    const-wide/16 v0, -0x1

    .line 166
    .line 167
    iput-wide v0, p0, Landroidx/media3/exoplayer/b;->q:J

    .line 168
    .line 169
    return-void
.end method

.method public static i(IILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-lt p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    const-string p1, "%s cannot be less than %s"

    .line 7
    .line 8
    invoke-static {p0, p1, p2, p3}, LF3/m;->r(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/e$a;)Z
    .locals 9

    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/b;->j(Landroidx/media3/exoplayer/e$a;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-wide v1, p1, Landroidx/media3/exoplayer/e$a;->d:J

    .line 6
    .line 7
    iget v3, p1, Landroidx/media3/exoplayer/e$a;->e:F

    .line 8
    .line 9
    invoke-static {v1, v2, v3}, LC3/d0;->B(JF)J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    iget-boolean v3, p1, Landroidx/media3/exoplayer/e$a;->f:Z

    .line 14
    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-wide v3, p0, Landroidx/media3/exoplayer/b;->k:J

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-wide v3, p0, Landroidx/media3/exoplayer/b;->j:J

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    if-eqz v0, :cond_2

    .line 26
    .line 27
    iget-wide v3, p0, Landroidx/media3/exoplayer/b;->i:J

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-wide v3, p0, Landroidx/media3/exoplayer/b;->h:J

    .line 31
    .line 32
    :goto_0
    iget-wide v5, p1, Landroidx/media3/exoplayer/e$a;->g:J

    .line 33
    .line 34
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    cmp-long v7, v5, v7

    .line 40
    .line 41
    if-eqz v7, :cond_3

    .line 42
    .line 43
    const-wide/16 v7, 0x2

    .line 44
    .line 45
    div-long/2addr v5, v7

    .line 46
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 47
    .line 48
    .line 49
    move-result-wide v3

    .line 50
    :cond_3
    const-wide/16 v5, 0x0

    .line 51
    .line 52
    cmp-long v5, v3, v5

    .line 53
    .line 54
    if-lez v5, :cond_6

    .line 55
    .line 56
    cmp-long v1, v1, v3

    .line 57
    .line 58
    if-gez v1, :cond_6

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    iget-boolean v0, p0, Landroidx/media3/exoplayer/b;->m:Z

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_4
    move v0, v1

    .line 67
    :goto_1
    if-nez v0, :cond_5

    .line 68
    .line 69
    iget-object p1, p1, Landroidx/media3/exoplayer/e$a;->a:LJ3/R0;

    .line 70
    .line 71
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 72
    .line 73
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroidx/media3/exoplayer/b$b;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    monitor-enter v0

    .line 83
    :try_start_0
    iget v2, v0, Landroidx/media3/exoplayer/b$b;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    .line 85
    monitor-exit v0

    .line 86
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->c:LV3/e;

    .line 87
    .line 88
    iget v0, v0, LV3/e;->b:I

    .line 89
    .line 90
    mul-int/2addr v2, v0

    .line 91
    iget-object p0, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 92
    .line 93
    invoke-virtual {p0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Landroidx/media3/exoplayer/b$b;

    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    iget p0, p0, Landroidx/media3/exoplayer/b$b;->c:I

    .line 103
    .line 104
    if-lt v2, p0, :cond_5

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :catchall_0
    move-exception p0

    .line 108
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    throw p0

    .line 110
    :cond_5
    return v1

    .line 111
    :cond_6
    :goto_2
    const/4 p0, 0x1

    .line 112
    return p0
.end method

.method public final b(LJ3/R0;)V
    .locals 7

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, Landroidx/media3/exoplayer/b;->q:J

    .line 10
    .line 11
    const-wide/16 v4, -0x1

    .line 12
    .line 13
    cmp-long v4, v2, v4

    .line 14
    .line 15
    const/4 v5, 0x1

    .line 16
    const/4 v6, 0x0

    .line 17
    if-eqz v4, :cond_1

    .line 18
    .line 19
    cmp-long v2, v2, v0

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v2, v6

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    move v2, v5

    .line 27
    :goto_1
    const-string v3, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper)."

    .line 28
    .line 29
    invoke-static {v3, v2}, LF3/m;->x(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    iput-wide v0, p0, Landroidx/media3/exoplayer/b;->q:J

    .line 33
    .line 34
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroidx/media3/exoplayer/b$b;

    .line 41
    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    new-instance v1, Landroidx/media3/exoplayer/b$b;

    .line 45
    .line 46
    invoke-direct {v1}, Landroidx/media3/exoplayer/b$b;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p1, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    iget v2, v1, Landroidx/media3/exoplayer/b$b;->a:I

    .line 54
    .line 55
    add-int/2addr v2, v5

    .line 56
    iput v2, v1, Landroidx/media3/exoplayer/b$b;->a:I

    .line 57
    .line 58
    :goto_2
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroidx/media3/exoplayer/b$b;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget-object v1, p0, Landroidx/media3/exoplayer/b;->o:LUf/G;

    .line 68
    .line 69
    iget-object p1, p1, LJ3/R0;->a:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v1, p1}, LUf/G;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Ljava/lang/Integer;

    .line 76
    .line 77
    const/4 v1, -0x1

    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eq v2, v1, :cond_3

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    iget p0, p0, Landroidx/media3/exoplayer/b;->l:I

    .line 92
    .line 93
    :goto_3
    if-eq p0, v1, :cond_4

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_4
    const/high16 p0, 0xc80000

    .line 97
    .line 98
    :goto_4
    iput p0, v0, Landroidx/media3/exoplayer/b$b;->c:I

    .line 99
    .line 100
    iput-boolean v6, v0, Landroidx/media3/exoplayer/b$b;->b:Z

    .line 101
    .line 102
    return-void
.end method

.method public final c(LJ3/R0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Landroidx/media3/exoplayer/b$b;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget v2, v1, Landroidx/media3/exoplayer/b$b;->a:I

    .line 12
    .line 13
    add-int/lit8 v2, v2, -0x1

    .line 14
    .line 15
    iput v2, v1, Landroidx/media3/exoplayer/b$b;->a:I

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->k()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final d(LJ3/R0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Landroidx/media3/exoplayer/b$b;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget v2, v1, Landroidx/media3/exoplayer/b$b;->a:I

    .line 12
    .line 13
    add-int/lit8 v2, v2, -0x1

    .line 14
    .line 15
    iput v2, v1, Landroidx/media3/exoplayer/b$b;->a:I

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->k()V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    const-wide/16 v0, -0x1

    .line 32
    .line 33
    iput-wide v0, p0, Landroidx/media3/exoplayer/b;->q:J

    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public final e(Landroidx/media3/exoplayer/e$a;)Z
    .locals 14

    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/e$a;->a:LJ3/R0;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroidx/media3/exoplayer/b$b;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Landroidx/media3/exoplayer/b$b;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    monitor-enter v2

    .line 26
    :try_start_0
    iget v3, v2, Landroidx/media3/exoplayer/b$b;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    monitor-exit v2

    .line 29
    iget-object v2, p0, Landroidx/media3/exoplayer/b;->c:LV3/e;

    .line 30
    .line 31
    iget v2, v2, LV3/e;->b:I

    .line 32
    .line 33
    mul-int/2addr v3, v2

    .line 34
    iget-object v2, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    .line 36
    invoke-virtual {v2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Landroidx/media3/exoplayer/b$b;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    iget v2, v2, Landroidx/media3/exoplayer/b$b;->c:I

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    const/4 v5, 0x1

    .line 49
    if-lt v3, v2, :cond_0

    .line 50
    .line 51
    move v2, v5

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move v2, v4

    .line 54
    :goto_0
    sget-object v3, LJ3/R0;->d:LJ3/R0;

    .line 55
    .line 56
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    xor-int/lit8 p0, v2, 0x1

    .line 63
    .line 64
    return p0

    .line 65
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/b;->j(Landroidx/media3/exoplayer/e$a;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    iget-wide v6, p0, Landroidx/media3/exoplayer/b;->e:J

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    iget-wide v6, p0, Landroidx/media3/exoplayer/b;->d:J

    .line 75
    .line 76
    :goto_1
    if-eqz v0, :cond_3

    .line 77
    .line 78
    iget-wide v8, p0, Landroidx/media3/exoplayer/b;->g:J

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    iget-wide v8, p0, Landroidx/media3/exoplayer/b;->f:J

    .line 82
    .line 83
    :goto_2
    iget v3, p1, Landroidx/media3/exoplayer/e$a;->e:F

    .line 84
    .line 85
    const/high16 v10, 0x3f800000    # 1.0f

    .line 86
    .line 87
    cmpl-float v10, v3, v10

    .line 88
    .line 89
    if-lez v10, :cond_4

    .line 90
    .line 91
    invoke-static {v6, v7, v3}, LC3/d0;->y(JF)J

    .line 92
    .line 93
    .line 94
    move-result-wide v6

    .line 95
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 96
    .line 97
    .line 98
    move-result-wide v6

    .line 99
    :cond_4
    const-wide/32 v10, 0x7a120

    .line 100
    .line 101
    .line 102
    invoke-static {v6, v7, v10, v11}, Ljava/lang/Math;->max(JJ)J

    .line 103
    .line 104
    .line 105
    move-result-wide v6

    .line 106
    iget-wide v12, p1, Landroidx/media3/exoplayer/e$a;->d:J

    .line 107
    .line 108
    cmp-long p1, v12, v6

    .line 109
    .line 110
    if-gez p1, :cond_8

    .line 111
    .line 112
    if-eqz v0, :cond_5

    .line 113
    .line 114
    iget-boolean p0, p0, Landroidx/media3/exoplayer/b;->m:Z

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_5
    move p0, v4

    .line 118
    :goto_3
    if-nez p0, :cond_6

    .line 119
    .line 120
    if-nez v2, :cond_7

    .line 121
    .line 122
    :cond_6
    move v4, v5

    .line 123
    :cond_7
    iput-boolean v4, v1, Landroidx/media3/exoplayer/b$b;->b:Z

    .line 124
    .line 125
    if-nez v4, :cond_a

    .line 126
    .line 127
    cmp-long p0, v12, v10

    .line 128
    .line 129
    if-gez p0, :cond_a

    .line 130
    .line 131
    const-string p0, "Target buffer size reached with less than 500ms of buffered media data."

    .line 132
    .line 133
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_8
    cmp-long p0, v12, v8

    .line 138
    .line 139
    if-gez p0, :cond_9

    .line 140
    .line 141
    if-eqz v2, :cond_a

    .line 142
    .line 143
    :cond_9
    iput-boolean v4, v1, Landroidx/media3/exoplayer/b$b;->b:Z

    .line 144
    .line 145
    :cond_a
    :goto_4
    iget-boolean p0, v1, Landroidx/media3/exoplayer/b$b;->b:Z

    .line 146
    .line 147
    return p0

    .line 148
    :catchall_0
    move-exception p0

    .line 149
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 150
    throw p0
.end method

.method public final f(LJ3/R0;)Landroidx/media3/exoplayer/b$a;
    .locals 1

    .line 1
    new-instance v0, Landroidx/media3/exoplayer/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/b$a;-><init>(Landroidx/media3/exoplayer/b;LJ3/R0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final g()Z
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/media3/exoplayer/b$b;

    .line 22
    .line 23
    iget-boolean v0, v0, Landroidx/media3/exoplayer/b$b;->b:Z

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    return p0

    .line 29
    :cond_1
    const/4 p0, 0x1

    .line 30
    return p0
.end method

.method public final getBackBufferDurationUs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/b;->n:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final h(Landroidx/media3/exoplayer/e$a;[LU3/q;)V
    .locals 8

    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/e$a;->a:LJ3/R0;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/b;->o:LUf/G;

    .line 4
    .line 5
    iget-object v2, v0, LJ3/R0;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, LUf/G;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/Integer;

    .line 12
    .line 13
    const/4 v2, -0x1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eq v3, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget v1, p0, Landroidx/media3/exoplayer/b;->l:I

    .line 28
    .line 29
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 30
    .line 31
    invoke-virtual {v3, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/media3/exoplayer/b$b;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    if-ne v1, v2, :cond_4

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/b;->j(Landroidx/media3/exoplayer/e$a;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    array-length v1, p2

    .line 47
    const/4 v2, 0x0

    .line 48
    move v3, v2

    .line 49
    move v4, v3

    .line 50
    :goto_1
    const/high16 v5, 0xc80000

    .line 51
    .line 52
    if-ge v3, v1, :cond_3

    .line 53
    .line 54
    aget-object v6, p2, v3

    .line 55
    .line 56
    if-eqz v6, :cond_2

    .line 57
    .line 58
    invoke-interface {v6}, LU3/u;->getTrackGroup()Lz3/N;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    iget v6, v6, Lz3/N;->c:I

    .line 63
    .line 64
    const/high16 v7, 0x20000

    .line 65
    .line 66
    packed-switch v6, :pswitch_data_0

    .line 67
    .line 68
    .line 69
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 70
    .line 71
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 72
    .line 73
    .line 74
    throw p0

    .line 75
    :pswitch_0
    move v5, v7

    .line 76
    goto :goto_2

    .line 77
    :pswitch_1
    const/high16 v5, 0x1900000

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :pswitch_2
    if-eqz p1, :cond_1

    .line 81
    .line 82
    const/high16 v5, 0x12c0000

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_1
    const/high16 v5, 0x7d00000

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :pswitch_3
    const/high16 v5, 0x89a0000

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :pswitch_4
    move v5, v2

    .line 92
    :goto_2
    :pswitch_5
    add-int/2addr v4, v5

    .line 93
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    const/high16 p1, 0xc880000

    .line 97
    .line 98
    invoke-static {v4, v5, p1}, LC3/d0;->j(III)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    :cond_4
    iput v1, v0, Landroidx/media3/exoplayer/b$b;->c:I

    .line 103
    .line 104
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->k()V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch -0x2
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_5
        :pswitch_2
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Landroidx/media3/exoplayer/e$a;)Z
    .locals 3

    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/e$a;->c:LR3/v$b;

    .line 2
    .line 3
    iget-object v0, v0, LR3/v$b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/b;->b:Lz3/M$b;

    .line 6
    .line 7
    iget-object p1, p1, Landroidx/media3/exoplayer/e$a;->b:Lz3/M;

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Lz3/M$b;->c:I

    .line 14
    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    iget-object p0, p0, Landroidx/media3/exoplayer/b;->a:Lz3/M$d;

    .line 18
    .line 19
    invoke-virtual {p1, v0, p0, v1, v2}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget-object p0, p0, Lz3/M$d;->c:Lz3/w;

    .line 24
    .line 25
    iget-object p0, p0, Lz3/w;->b:Lz3/w$g;

    .line 26
    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p0, p0, Lz3/w$g;->a:Landroid/net/Uri;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_2

    .line 41
    .line 42
    sget-object p1, Landroidx/media3/exoplayer/b;->r:LUf/l0;

    .line 43
    .line 44
    invoke-virtual {p1, p0}, LUf/E;->contains(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 52
    return p0

    .line 53
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 54
    return p0
.end method

.method public final k()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->c:LV3/e;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    iget-boolean p0, v0, LV3/e;->a:Z

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LV3/e;->c(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    monitor-exit v0

    .line 24
    return-void

    .line 25
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p0

    .line 27
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->c:LV3/e;

    .line 28
    .line 29
    iget-object p0, p0, Landroidx/media3/exoplayer/b;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Landroidx/media3/exoplayer/b$b;

    .line 50
    .line 51
    iget v2, v2, Landroidx/media3/exoplayer/b$b;->c:I

    .line 52
    .line 53
    add-int/2addr v1, v2

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-virtual {v0, v1}, LV3/e;->c(I)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final retainBackBufferFromKeyframe()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
