.class public final Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/v$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/hls/HlsMediaSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Factory"
.end annotation


# instance fields
.field public final a:LL3/c;

.field public b:LL3/d;

.field public c:Lw4/e;

.field public d:Z

.field public e:I

.field public final f:LM3/a;

.field public final g:LF9/g;

.field public final h:Lcom/apple/android/music/library3/W;

.field public final i:Landroidx/media3/exoplayer/drm/d;

.field public final j:LV3/h;

.field public final k:Z

.field public l:Z

.field public final m:I

.field public final n:J


# direct methods
.method public constructor <init>(LF3/f$a;)V
    .locals 2

    .line 1
    new-instance v0, LL3/c;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LL3/c;-><init>(LF3/f$a;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->a:LL3/c;

    .line 10
    .line 11
    new-instance p1, Landroidx/media3/exoplayer/drm/d;

    .line 12
    .line 13
    invoke-direct {p1}, Landroidx/media3/exoplayer/drm/d;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->i:Landroidx/media3/exoplayer/drm/d;

    .line 17
    .line 18
    new-instance p1, LM3/a;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->f:LM3/a;

    .line 24
    .line 25
    sget-object p1, LM3/b;->V:LF9/g;

    .line 26
    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->g:LF9/g;

    .line 28
    .line 29
    new-instance p1, LV3/h;

    .line 30
    .line 31
    const/4 v0, -0x1

    .line 32
    invoke-direct {p1, v0}, LV3/h;-><init>(I)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->j:LV3/h;

    .line 36
    .line 37
    new-instance p1, Lcom/apple/android/music/library3/W;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->h:Lcom/apple/android/music/library3/W;

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    iput p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->m:I

    .line 46
    .line 47
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    iput-wide v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->n:J

    .line 53
    .line 54
    iput-boolean p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->k:Z

    .line 55
    .line 56
    iput-boolean p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->l:Z

    .line 57
    .line 58
    const/4 v0, 0x3

    .line 59
    iput v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->e:I

    .line 60
    .line 61
    iput-boolean p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->d:Z

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final a(Lw4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->c:Lw4/e;

    .line 2
    .line 3
    return-void
.end method

.method public final b(Lz3/w;)LR3/v;
    .locals 13

    .line 1
    iget-object v2, p1, Lz3/w;->b:Lz3/w$g;

    .line 2
    .line 3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->b:LL3/d;

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    new-instance v2, LL3/d;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v3, Lw4/e;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v3, v2, LL3/d;->a:Lw4/e;

    .line 21
    .line 22
    const/4 v3, 0x3

    .line 23
    iput v3, v2, LL3/d;->c:I

    .line 24
    .line 25
    iput-object v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->b:LL3/d;

    .line 26
    .line 27
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->c:Lw4/e;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    iget-object v3, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->b:LL3/d;

    .line 32
    .line 33
    iput-object v2, v3, LL3/d;->a:Lw4/e;

    .line 34
    .line 35
    :cond_1
    iget-object v3, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->b:LL3/d;

    .line 36
    .line 37
    iget-boolean v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->d:Z

    .line 38
    .line 39
    iput-boolean v2, v3, LL3/d;->b:Z

    .line 40
    .line 41
    iget v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->e:I

    .line 42
    .line 43
    iput v2, v3, LL3/d;->c:I

    .line 44
    .line 45
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->f:LM3/a;

    .line 46
    .line 47
    iget-object v4, p1, Lz3/w;->b:Lz3/w$g;

    .line 48
    .line 49
    iget-object v4, v4, Lz3/w$g;->e:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-nez v5, :cond_2

    .line 56
    .line 57
    new-instance v5, LM3/c;

    .line 58
    .line 59
    invoke-direct {v5, v2, v4}, LM3/c;-><init>(LM3/a;Ljava/util/List;)V

    .line 60
    .line 61
    .line 62
    move-object v2, v5

    .line 63
    :cond_2
    new-instance v4, Landroidx/media3/exoplayer/hls/HlsMediaSource;

    .line 64
    .line 65
    iget-object v5, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->i:Landroidx/media3/exoplayer/drm/d;

    .line 66
    .line 67
    invoke-interface {v5, p1}, Landroidx/media3/exoplayer/drm/l;->get(Lz3/w;)Landroidx/media3/exoplayer/drm/k;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    iget-object v6, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->j:LV3/h;

    .line 72
    .line 73
    iget-object v7, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->g:LF9/g;

    .line 74
    .line 75
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    new-instance v7, LM3/b;

    .line 79
    .line 80
    iget-object v8, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->a:LL3/c;

    .line 81
    .line 82
    invoke-direct {v7, v8, v6, v2}, LM3/b;-><init>(LL3/c;LV3/h;LM3/i;)V

    .line 83
    .line 84
    .line 85
    iget-boolean v11, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->l:Z

    .line 86
    .line 87
    move-object v2, v4

    .line 88
    iget-object v4, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->h:Lcom/apple/android/music/library3/W;

    .line 89
    .line 90
    move-object v10, v2

    .line 91
    move-object v2, v8

    .line 92
    iget-wide v8, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->n:J

    .line 93
    .line 94
    move-object v12, v10

    .line 95
    iget-boolean v10, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->k:Z

    .line 96
    .line 97
    iget v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->m:I

    .line 98
    .line 99
    move-object v1, v12

    .line 100
    move v12, v0

    .line 101
    move-object v0, v1

    .line 102
    move-object v1, p1

    .line 103
    invoke-direct/range {v0 .. v12}, Landroidx/media3/exoplayer/hls/HlsMediaSource;-><init>(Lz3/w;LL3/c;LL3/d;Lcom/apple/android/music/library3/W;Landroidx/media3/exoplayer/drm/k;LV3/h;LM3/b;JZZI)V

    .line 104
    .line 105
    .line 106
    return-object v0
.end method

.method public final c(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->d:Z

    .line 2
    .line 3
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->l:Z

    .line 3
    .line 4
    return-void
.end method

.method public final e(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->e:I

    .line 2
    .line 3
    return-void
.end method
