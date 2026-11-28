.class public final LC3/O$e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC3/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# instance fields
.field public final a:I

.field public b:I

.field public c:Z

.field public d:J

.field public final synthetic e:LC3/O;


# direct methods
.method public constructor <init>(LC3/O;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC3/O$e;->e:LC3/O;

    .line 5
    .line 6
    iput p2, p0, LC3/O$e;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 9

    .line 1
    iget-object v0, p0, LC3/O$e;->e:LC3/O;

    .line 2
    .line 3
    iget-object v1, v0, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/media3/exoplayer/c;->getPlaybackSuppressionReason()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, v0, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getPlayWhenReady()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    iget-object v4, v0, LC3/O;->f:LC3/t;

    .line 16
    .line 17
    const/4 v5, 0x4

    .line 18
    if-eqz v3, :cond_3

    .line 19
    .line 20
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getPlaybackState()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v6, 0x1

    .line 25
    if-eq v3, v6, :cond_3

    .line 26
    .line 27
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getPlaybackState()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eq v2, v5, :cond_3

    .line 32
    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    if-ne v1, v6, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v2, v0, LC3/O;->d:LC3/Q;

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    iget-boolean v7, p0, LC3/O$e;->c:Z

    .line 48
    .line 49
    iget v8, p0, LC3/O$e;->a:I

    .line 50
    .line 51
    if-eqz v7, :cond_2

    .line 52
    .line 53
    iget v7, p0, LC3/O$e;->b:I

    .line 54
    .line 55
    if-ne v7, v1, :cond_2

    .line 56
    .line 57
    iget-wide v6, p0, LC3/O$e;->d:J

    .line 58
    .line 59
    sub-long/2addr v2, v6

    .line 60
    int-to-long v6, v8

    .line 61
    cmp-long p0, v2, v6

    .line 62
    .line 63
    if-ltz p0, :cond_1

    .line 64
    .line 65
    new-instance p0, LC3/P;

    .line 66
    .line 67
    invoke-direct {p0, v5, v8}, LC3/P;-><init>(II)V

    .line 68
    .line 69
    .line 70
    iget-object v0, v0, LC3/O;->c:LC3/O$a;

    .line 71
    .line 72
    check-cast v0, Landroidx/media3/exoplayer/c$b;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    new-instance v1, LI3/k;

    .line 78
    .line 79
    const/4 v2, 0x2

    .line 80
    const/16 v3, 0x3eb

    .line 81
    .line 82
    invoke-direct {v1, v2, p0, v3}, LI3/k;-><init>(ILjava/lang/Exception;I)V

    .line 83
    .line 84
    .line 85
    iget-object p0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/c;->H0(LI3/k;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    return-void

    .line 91
    :cond_2
    iput-boolean v6, p0, LC3/O$e;->c:Z

    .line 92
    .line 93
    iput-wide v2, p0, LC3/O$e;->d:J

    .line 94
    .line 95
    iput v1, p0, LC3/O$e;->b:I

    .line 96
    .line 97
    invoke-interface {v4, v5}, LC3/t;->removeMessages(I)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v4, v5, v8}, LC3/t;->a(II)Z

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_3
    :goto_0
    iget-boolean v0, p0, LC3/O$e;->c:Z

    .line 105
    .line 106
    if-eqz v0, :cond_4

    .line 107
    .line 108
    invoke-interface {v4, v5}, LC3/t;->removeMessages(I)V

    .line 109
    .line 110
    .line 111
    :cond_4
    const/4 v0, 0x0

    .line 112
    iput-boolean v0, p0, LC3/O$e;->c:Z

    .line 113
    .line 114
    return-void
.end method
