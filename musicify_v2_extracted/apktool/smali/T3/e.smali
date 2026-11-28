.class public final LT3/e;
.super Landroidx/media3/exoplayer/a;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final U:Lw4/a;

.field public final V:LH3/f;

.field public W:LT3/a;

.field public final X:LT3/d$a;

.field public Y:Z

.field public Z:I

.field public a0:Lw4/i;

.field public b0:Lw4/l;

.field public c0:Lw4/m;

.field public d0:Lw4/m;

.field public e0:I

.field public final f0:Landroid/os/Handler;

.field public final g0:Landroidx/media3/exoplayer/c$b;

.field public final h0:LI3/b0;

.field public i0:Z

.field public j0:Z

.field public k0:Lz3/r;

.field public l0:J

.field public m0:J


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/c$b;Landroid/os/Looper;)V
    .locals 2

    .line 1
    sget-object v0, LT3/d;->a:LT3/d$a;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/a;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LT3/e;->g0:Landroidx/media3/exoplayer/c$b;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget p1, LC3/d0;->a:I

    .line 14
    .line 15
    new-instance p1, Landroid/os/Handler;

    .line 16
    .line 17
    invoke-direct {p1, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iput-object p1, p0, LT3/e;->f0:Landroid/os/Handler;

    .line 21
    .line 22
    iput-object v0, p0, LT3/e;->X:LT3/d$a;

    .line 23
    .line 24
    new-instance p1, Lw4/a;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LT3/e;->U:Lw4/a;

    .line 30
    .line 31
    new-instance p1, LH3/f;

    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    invoke-direct {p1, p2}, LH3/f;-><init>(I)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LT3/e;->V:LH3/f;

    .line 38
    .line 39
    new-instance p1, LI3/b0;

    .line 40
    .line 41
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LT3/e;->h0:LI3/b0;

    .line 45
    .line 46
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    iput-wide p1, p0, LT3/e;->m0:J

    .line 52
    .line 53
    iput-wide p1, p0, LT3/e;->l0:J

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public final A()J
    .locals 4

    .line 1
    iget v0, p0, LT3/e;->e0:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const-wide v2, 0x7fffffffffffffffL

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    return-wide v2

    .line 12
    :cond_0
    iget-object v0, p0, LT3/e;->c0:Lw4/m;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget v0, p0, LT3/e;->e0:I

    .line 18
    .line 19
    iget-object v1, p0, LT3/e;->c0:Lw4/m;

    .line 20
    .line 21
    invoke-virtual {v1}, Lw4/m;->getEventTimeCount()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-lt v0, v1, :cond_1

    .line 26
    .line 27
    return-wide v2

    .line 28
    :cond_1
    iget-object v0, p0, LT3/e;->c0:Lw4/m;

    .line 29
    .line 30
    iget p0, p0, LT3/e;->e0:I

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Lw4/m;->getEventTime(I)J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    return-wide v0
.end method

.method public final B(J)J
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v0, p1, v0

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 14
    .line 15
    .line 16
    iget-wide v0, p0, Landroidx/media3/exoplayer/a;->l:J

    .line 17
    .line 18
    sub-long/2addr p1, v0

    .line 19
    return-wide p1
.end method

.method public final C()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LT3/e;->Y:Z

    .line 3
    .line 4
    iget-object v1, p0, LT3/e;->k0:Lz3/r;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object v2, p0, LT3/e;->X:LT3/d$a;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v3, v1, Lz3/r;->o:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v3, :cond_3

    .line 17
    .line 18
    iget v4, v1, Lz3/r;->L:I

    .line 19
    .line 20
    const/4 v5, -0x1

    .line 21
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    sparse-switch v6, :sswitch_data_0

    .line 26
    .line 27
    .line 28
    :goto_0
    move v0, v5

    .line 29
    goto :goto_1

    .line 30
    :sswitch_0
    const-string v0, "application/cea-708"

    .line 31
    .line 32
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x2

    .line 40
    goto :goto_1

    .line 41
    :sswitch_1
    const-string v6, "application/cea-608"

    .line 42
    .line 43
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-nez v6, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :sswitch_2
    const-string v0, "application/x-mp4-cea-608"

    .line 51
    .line 52
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v0, 0x0

    .line 60
    :cond_2
    :goto_1
    packed-switch v0, :pswitch_data_0

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :pswitch_0
    new-instance v0, Lx4/b;

    .line 65
    .line 66
    iget-object v1, v1, Lz3/r;->r:Ljava/util/List;

    .line 67
    .line 68
    invoke-direct {v0, v4, v1}, Lx4/b;-><init>(ILjava/util/List;)V

    .line 69
    .line 70
    .line 71
    goto :goto_3

    .line 72
    :pswitch_1
    new-instance v0, Lx4/a;

    .line 73
    .line 74
    invoke-direct {v0, v4}, Lx4/a;-><init>(I)V

    .line 75
    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_3
    :goto_2
    iget-object v0, v2, LT3/d$a;->b:Lw4/e;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Lw4/e;->a(Lz3/r;)Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_4

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Lw4/e;->c(Lz3/r;)Lw4/n;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    new-instance v1, LT3/b;

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const-string v3, "Decoder"

    .line 101
    .line 102
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    invoke-direct {v1, v0}, LT3/b;-><init>(Lw4/n;)V

    .line 106
    .line 107
    .line 108
    move-object v0, v1

    .line 109
    :goto_3
    iput-object v0, p0, LT3/e;->a0:Lw4/i;

    .line 110
    .line 111
    iget-wide v1, p0, Landroidx/media3/exoplayer/a;->x:J

    .line 112
    .line 113
    invoke-interface {v0, v1, v2}, LH3/d;->a(J)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 118
    .line 119
    const-string v0, "Attempted to create decoder for unsupported MIME type: "

    .line 120
    .line 121
    invoke-static {v0, v3}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p0

    .line 129
    :sswitch_data_0
    .sparse-switch
        0x37713300 -> :sswitch_2
        0x5d578071 -> :sswitch_1
        0x5d578432 -> :sswitch_0
    .end sparse-switch

    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final D()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LT3/e;->b0:Lw4/l;

    .line 3
    .line 4
    const/4 v1, -0x1

    .line 5
    iput v1, p0, LT3/e;->e0:I

    .line 6
    .line 7
    iget-object v1, p0, LT3/e;->c0:Lw4/m;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, LH3/g;->n()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LT3/e;->c0:Lw4/m;

    .line 15
    .line 16
    :cond_0
    iget-object v1, p0, LT3/e;->d0:Lw4/m;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v1}, LH3/g;->n()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LT3/e;->d0:Lw4/m;

    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final a(Lz3/r;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lz3/r;->o:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "application/x-media3-cues"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    iget-object p0, p0, LT3/e;->X:LT3/d$a;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LT3/d$a;->b:Lw4/e;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lw4/e;->a(Lz3/r;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_2

    .line 24
    .line 25
    iget-object p0, p1, Lz3/r;->o:Ljava/lang/String;

    .line 26
    .line 27
    const-string v0, "application/cea-608"

    .line 28
    .line 29
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    const-string v0, "application/x-mp4-cea-608"

    .line 36
    .line 37
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    const-string v0, "application/cea-708"

    .line 44
    .line 45
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-static {p0}, Lz3/A;->l(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_1

    .line 57
    .line 58
    const/4 p0, 0x1

    .line 59
    invoke-static {p0, v1, v1, v1}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0

    .line 64
    :cond_1
    invoke-static {v1, v1, v1, v1}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    return p0

    .line 69
    :cond_2
    :goto_0
    iget p0, p1, Lz3/r;->P:I

    .line 70
    .line 71
    if-nez p0, :cond_3

    .line 72
    .line 73
    const/4 p0, 0x4

    .line 74
    goto :goto_1

    .line 75
    :cond_3
    const/4 p0, 0x2

    .line 76
    :goto_1
    invoke-static {p0, v1, v1, v1}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    return p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "TextRenderer"

    .line 2
    .line 3
    return-object p0
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 5

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LB3/c;

    .line 9
    .line 10
    iget-object v0, p1, LB3/c;->a:LUf/l0;

    .line 11
    .line 12
    iget-object p0, p0, LT3/e;->g0:Landroidx/media3/exoplayer/c$b;

    .line 13
    .line 14
    iget-object v2, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 15
    .line 16
    iget-object v2, v2, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 17
    .line 18
    new-instance v3, LC2/b;

    .line 19
    .line 20
    const/4 v4, 0x2

    .line 21
    invoke-direct {v3, v0, v4}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    const/16 v0, 0x1b

    .line 25
    .line 26
    invoke-virtual {v2, v0, v3}, LC3/w;->f(ILC3/w$a;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 30
    .line 31
    iput-object p1, p0, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 32
    .line 33
    new-instance v2, LG4/M;

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    invoke-direct {v2, p1, v3}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 40
    .line 41
    invoke-virtual {p0, v0, v2}, LC3/w;->f(ILC3/w$a;)V

    .line 42
    .line 43
    .line 44
    return v1

    .line 45
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 48
    .line 49
    .line 50
    throw p0
.end method

.method public final isEnded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LT3/e;->j0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isReady()Z
    .locals 6

    .line 1
    iget-object v0, p0, LT3/e;->k0:Lz3/r;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, v0, Lz3/r;->o:Ljava/lang/String;

    .line 8
    .line 9
    const-string v2, "application/x-media3-cues"

    .line 10
    .line 11
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, LT3/e;->W:LT3/a;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-wide v2, p0, LT3/e;->l0:J

    .line 23
    .line 24
    invoke-interface {v0, v2, v3}, LT3/a;->d(J)J

    .line 25
    .line 26
    .line 27
    move-result-wide v2

    .line 28
    const-wide/high16 v4, -0x8000000000000000L

    .line 29
    .line 30
    cmp-long v0, v2, v4

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->maybeThrowStreamError()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    return v1

    .line 39
    :cond_2
    iget-boolean v0, p0, LT3/e;->j0:Z

    .line 40
    .line 41
    if-nez v0, :cond_6

    .line 42
    .line 43
    iget-boolean v0, p0, LT3/e;->i0:Z

    .line 44
    .line 45
    if-eqz v0, :cond_5

    .line 46
    .line 47
    iget-object v0, p0, LT3/e;->c0:Lw4/m;

    .line 48
    .line 49
    iget-wide v2, p0, LT3/e;->l0:J

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {v0}, Lw4/m;->getEventTimeCount()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-lez v4, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Lw4/m;->getEventTimeCount()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    sub-int/2addr v4, v1

    .line 64
    invoke-virtual {v0, v4}, Lw4/m;->getEventTime(I)J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    cmp-long v0, v4, v2

    .line 69
    .line 70
    if-lez v0, :cond_3

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    iget-object v0, p0, LT3/e;->d0:Lw4/m;

    .line 74
    .line 75
    iget-wide v2, p0, LT3/e;->l0:J

    .line 76
    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    invoke-virtual {v0}, Lw4/m;->getEventTimeCount()I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-lez v4, :cond_4

    .line 84
    .line 85
    invoke-virtual {v0}, Lw4/m;->getEventTimeCount()I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    sub-int/2addr v4, v1

    .line 90
    invoke-virtual {v0, v4}, Lw4/m;->getEventTime(I)J

    .line 91
    .line 92
    .line 93
    move-result-wide v4

    .line 94
    cmp-long v0, v4, v2

    .line 95
    .line 96
    if-lez v0, :cond_4

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    iget-object p0, p0, LT3/e;->b0:Lw4/l;

    .line 100
    .line 101
    if-nez p0, :cond_6

    .line 102
    .line 103
    :cond_5
    :goto_0
    return v1

    .line 104
    :catch_0
    :cond_6
    const/4 p0, 0x0

    .line 105
    return p0
.end method

.method public final p()V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LT3/e;->k0:Lz3/r;

    .line 3
    .line 4
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v1, p0, LT3/e;->m0:J

    .line 10
    .line 11
    new-instance v3, LB3/c;

    .line 12
    .line 13
    sget-object v4, LUf/l0;->e:LUf/l0;

    .line 14
    .line 15
    iget-wide v5, p0, LT3/e;->l0:J

    .line 16
    .line 17
    invoke-virtual {p0, v5, v6}, LT3/e;->B(J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v5

    .line 21
    invoke-direct {v3, v5, v6, v4}, LB3/c;-><init>(JLjava/util/List;)V

    .line 22
    .line 23
    .line 24
    iget-object v4, p0, LT3/e;->f0:Landroid/os/Handler;

    .line 25
    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    const/4 v5, 0x1

    .line 29
    invoke-virtual {v4, v5, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3}, Landroid/os/Message;->sendToTarget()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v4, p0, LT3/e;->g0:Landroidx/media3/exoplayer/c$b;

    .line 38
    .line 39
    iget-object v5, v4, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 40
    .line 41
    iget-object v5, v5, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 42
    .line 43
    new-instance v6, LC2/b;

    .line 44
    .line 45
    iget-object v7, v3, LB3/c;->a:LUf/l0;

    .line 46
    .line 47
    const/4 v8, 0x2

    .line 48
    invoke-direct {v6, v7, v8}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    const/16 v7, 0x1b

    .line 52
    .line 53
    invoke-virtual {v5, v7, v6}, LC3/w;->f(ILC3/w$a;)V

    .line 54
    .line 55
    .line 56
    iget-object v4, v4, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 57
    .line 58
    iput-object v3, v4, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 59
    .line 60
    new-instance v5, LG4/M;

    .line 61
    .line 62
    const/4 v6, 0x1

    .line 63
    invoke-direct {v5, v3, v6}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    iget-object v3, v4, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 67
    .line 68
    invoke-virtual {v3, v7, v5}, LC3/w;->f(ILC3/w$a;)V

    .line 69
    .line 70
    .line 71
    :goto_0
    iput-wide v1, p0, LT3/e;->l0:J

    .line 72
    .line 73
    iget-object v1, p0, LT3/e;->a0:Lw4/i;

    .line 74
    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    invoke-virtual {p0}, LT3/e;->D()V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, LT3/e;->a0:Lw4/i;

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    invoke-interface {v1}, LH3/d;->release()V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, LT3/e;->a0:Lw4/i;

    .line 89
    .line 90
    const/4 v0, 0x0

    .line 91
    iput v0, p0, LT3/e;->Z:I

    .line 92
    .line 93
    :cond_1
    return-void
.end method

.method public final r(JZZ)V
    .locals 2

    .line 1
    iput-wide p1, p0, LT3/e;->l0:J

    .line 2
    .line 3
    iget-object p1, p0, LT3/e;->W:LT3/a;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, LT3/a;->clear()V

    .line 8
    .line 9
    .line 10
    :cond_0
    new-instance p1, LB3/c;

    .line 11
    .line 12
    sget-object p2, LUf/l0;->e:LUf/l0;

    .line 13
    .line 14
    iget-wide p3, p0, LT3/e;->l0:J

    .line 15
    .line 16
    invoke-virtual {p0, p3, p4}, LT3/e;->B(J)J

    .line 17
    .line 18
    .line 19
    move-result-wide p3

    .line 20
    invoke-direct {p1, p3, p4, p2}, LB3/c;-><init>(JLjava/util/List;)V

    .line 21
    .line 22
    .line 23
    iget-object p2, p0, LT3/e;->f0:Landroid/os/Handler;

    .line 24
    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    const/4 p3, 0x1

    .line 28
    invoke-virtual {p2, p3, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object p2, p0, LT3/e;->g0:Landroidx/media3/exoplayer/c$b;

    .line 37
    .line 38
    iget-object p3, p2, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 39
    .line 40
    iget-object p3, p3, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 41
    .line 42
    new-instance p4, LC2/b;

    .line 43
    .line 44
    iget-object v0, p1, LB3/c;->a:LUf/l0;

    .line 45
    .line 46
    const/4 v1, 0x2

    .line 47
    invoke-direct {p4, v0, v1}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    const/16 v0, 0x1b

    .line 51
    .line 52
    invoke-virtual {p3, v0, p4}, LC3/w;->f(ILC3/w$a;)V

    .line 53
    .line 54
    .line 55
    iget-object p2, p2, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 56
    .line 57
    iput-object p1, p2, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 58
    .line 59
    new-instance p3, LG4/M;

    .line 60
    .line 61
    const/4 p4, 0x1

    .line 62
    invoke-direct {p3, p1, p4}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p2, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 66
    .line 67
    invoke-virtual {p1, v0, p3}, LC3/w;->f(ILC3/w$a;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    const/4 p1, 0x0

    .line 71
    iput-boolean p1, p0, LT3/e;->i0:Z

    .line 72
    .line 73
    iput-boolean p1, p0, LT3/e;->j0:Z

    .line 74
    .line 75
    const-wide p2, -0x7fffffffffffffffL    # -4.9E-324

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    iput-wide p2, p0, LT3/e;->m0:J

    .line 81
    .line 82
    iget-object p2, p0, LT3/e;->k0:Lz3/r;

    .line 83
    .line 84
    if-eqz p2, :cond_3

    .line 85
    .line 86
    iget-object p2, p2, Lz3/r;->o:Ljava/lang/String;

    .line 87
    .line 88
    const-string p3, "application/x-media3-cues"

    .line 89
    .line 90
    invoke-static {p2, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    if-nez p2, :cond_3

    .line 95
    .line 96
    iget p2, p0, LT3/e;->Z:I

    .line 97
    .line 98
    if-eqz p2, :cond_2

    .line 99
    .line 100
    invoke-virtual {p0}, LT3/e;->D()V

    .line 101
    .line 102
    .line 103
    iget-object p2, p0, LT3/e;->a0:Lw4/i;

    .line 104
    .line 105
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    invoke-interface {p2}, LH3/d;->release()V

    .line 109
    .line 110
    .line 111
    const/4 p2, 0x0

    .line 112
    iput-object p2, p0, LT3/e;->a0:Lw4/i;

    .line 113
    .line 114
    iput p1, p0, LT3/e;->Z:I

    .line 115
    .line 116
    invoke-virtual {p0}, LT3/e;->C()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_2
    invoke-virtual {p0}, LT3/e;->D()V

    .line 121
    .line 122
    .line 123
    iget-object p1, p0, LT3/e;->a0:Lw4/i;

    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    invoke-interface {p1}, LH3/d;->flush()V

    .line 129
    .line 130
    .line 131
    iget-wide p2, p0, Landroidx/media3/exoplayer/a;->x:J

    .line 132
    .line 133
    invoke-interface {p1, p2, p3}, LH3/d;->a(J)V

    .line 134
    .line 135
    .line 136
    :cond_3
    return-void
.end method

.method public final render(JJ)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    const/4 v4, 0x2

    .line 6
    const/4 v5, 0x1

    .line 7
    iget-boolean v0, v1, Landroidx/media3/exoplayer/a;->H:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-wide v6, v1, LT3/e;->m0:J

    .line 12
    .line 13
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    cmp-long v0, v6, v8

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    cmp-long v0, v2, v6

    .line 23
    .line 24
    if-ltz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, LT3/e;->D()V

    .line 27
    .line 28
    .line 29
    iput-boolean v5, v1, LT3/e;->j0:Z

    .line 30
    .line 31
    :cond_0
    iget-boolean v0, v1, LT3/e;->j0:Z

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    goto/16 :goto_10

    .line 36
    .line 37
    :cond_1
    iget-object v0, v1, LT3/e;->k0:Lz3/r;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget-object v0, v0, Lz3/r;->o:Ljava/lang/String;

    .line 43
    .line 44
    const-string v6, "application/x-media3-cues"

    .line 45
    .line 46
    invoke-static {v0, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iget-object v7, v1, LT3/e;->g0:Landroidx/media3/exoplayer/c$b;

    .line 51
    .line 52
    iget-object v8, v1, LT3/e;->f0:Landroid/os/Handler;

    .line 53
    .line 54
    const/4 v9, 0x0

    .line 55
    const/4 v10, 0x4

    .line 56
    const/4 v11, -0x4

    .line 57
    iget-object v12, v1, LT3/e;->h0:LI3/b0;

    .line 58
    .line 59
    if-eqz v0, :cond_a

    .line 60
    .line 61
    iget-object v0, v1, LT3/e;->W:LT3/a;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    iget-boolean v0, v1, LT3/e;->i0:Z

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    goto/16 :goto_1

    .line 71
    .line 72
    :cond_2
    iget-object v0, v1, LT3/e;->V:LH3/f;

    .line 73
    .line 74
    invoke-virtual {v1, v12, v0, v9}, Landroidx/media3/exoplayer/a;->y(LI3/b0;LH3/f;I)I

    .line 75
    .line 76
    .line 77
    move-result v12

    .line 78
    if-eq v12, v11, :cond_3

    .line 79
    .line 80
    goto/16 :goto_1

    .line 81
    .line 82
    :cond_3
    invoke-virtual {v0, v10}, LH3/a;->e(I)Z

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_4

    .line 87
    .line 88
    iput-boolean v5, v1, LT3/e;->i0:Z

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    invoke-virtual {v0}, LH3/f;->p()V

    .line 92
    .line 93
    .line 94
    iget-object v10, v0, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 95
    .line 96
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    iget-wide v13, v0, LH3/f;->f:J

    .line 100
    .line 101
    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->array()[B

    .line 102
    .line 103
    .line 104
    move-result-object v11

    .line 105
    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    invoke-virtual {v10}, Ljava/nio/Buffer;->limit()I

    .line 110
    .line 111
    .line 112
    move-result v10

    .line 113
    iget-object v15, v1, LT3/e;->U:Lw4/a;

    .line 114
    .line 115
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 119
    .line 120
    .line 121
    move-result-object v15

    .line 122
    invoke-virtual {v15, v11, v12, v10}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v15, v9}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 126
    .line 127
    .line 128
    const-class v10, Landroid/os/Bundle;

    .line 129
    .line 130
    invoke-virtual {v10}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 131
    .line 132
    .line 133
    move-result-object v10

    .line 134
    invoke-virtual {v15, v10}, Landroid/os/Parcel;->readBundle(Ljava/lang/ClassLoader;)Landroid/os/Bundle;

    .line 135
    .line 136
    .line 137
    move-result-object v10

    .line 138
    invoke-virtual {v15}, Landroid/os/Parcel;->recycle()V

    .line 139
    .line 140
    .line 141
    const-string v11, "c"

    .line 142
    .line 143
    invoke-virtual {v10, v11}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 144
    .line 145
    .line 146
    move-result-object v11

    .line 147
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    new-instance v12, Lw4/c;

    .line 151
    .line 152
    sget-object v15, LUf/E;->b:LUf/E$b;

    .line 153
    .line 154
    new-instance v15, LUf/E$a;

    .line 155
    .line 156
    invoke-direct {v15}, LUf/E$a;-><init>()V

    .line 157
    .line 158
    .line 159
    :goto_0
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    if-ge v9, v6, :cond_5

    .line 164
    .line 165
    invoke-interface {v11, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    check-cast v6, Landroid/os/Bundle;

    .line 170
    .line 171
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    invoke-static {v6}, LB3/a;->b(Landroid/os/Bundle;)LB3/a;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    invoke-virtual {v15, v6}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    add-int/2addr v9, v5

    .line 182
    goto :goto_0

    .line 183
    :cond_5
    invoke-virtual {v15}, LUf/E$a;->g()LUf/l0;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    const-string v9, "d"

    .line 188
    .line 189
    invoke-virtual {v10, v9}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 190
    .line 191
    .line 192
    move-result-wide v15

    .line 193
    move-object v11, v12

    .line 194
    move-object v12, v6

    .line 195
    invoke-direct/range {v11 .. v16}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0}, LH3/f;->g()V

    .line 199
    .line 200
    .line 201
    iget-object v0, v1, LT3/e;->W:LT3/a;

    .line 202
    .line 203
    invoke-interface {v0, v11, v2, v3}, LT3/a;->c(Lw4/c;J)Z

    .line 204
    .line 205
    .line 206
    move-result v9

    .line 207
    :goto_1
    iget-object v0, v1, LT3/e;->W:LT3/a;

    .line 208
    .line 209
    iget-wide v10, v1, LT3/e;->l0:J

    .line 210
    .line 211
    invoke-interface {v0, v10, v11}, LT3/a;->d(J)J

    .line 212
    .line 213
    .line 214
    move-result-wide v10

    .line 215
    const-wide/high16 v12, -0x8000000000000000L

    .line 216
    .line 217
    cmp-long v0, v10, v12

    .line 218
    .line 219
    if-nez v0, :cond_6

    .line 220
    .line 221
    iget-boolean v6, v1, LT3/e;->i0:Z

    .line 222
    .line 223
    if-eqz v6, :cond_6

    .line 224
    .line 225
    if-nez v9, :cond_6

    .line 226
    .line 227
    iput-boolean v5, v1, LT3/e;->j0:Z

    .line 228
    .line 229
    :cond_6
    if-eqz v0, :cond_7

    .line 230
    .line 231
    cmp-long v0, v10, v2

    .line 232
    .line 233
    if-gtz v0, :cond_7

    .line 234
    .line 235
    move v9, v5

    .line 236
    :cond_7
    if-eqz v9, :cond_9

    .line 237
    .line 238
    iget-object v0, v1, LT3/e;->W:LT3/a;

    .line 239
    .line 240
    invoke-interface {v0, v2, v3}, LT3/a;->a(J)LUf/E;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    iget-object v6, v1, LT3/e;->W:LT3/a;

    .line 245
    .line 246
    invoke-interface {v6, v2, v3}, LT3/a;->b(J)J

    .line 247
    .line 248
    .line 249
    move-result-wide v9

    .line 250
    new-instance v6, LB3/c;

    .line 251
    .line 252
    invoke-virtual {v1, v9, v10}, LT3/e;->B(J)J

    .line 253
    .line 254
    .line 255
    move-result-wide v11

    .line 256
    invoke-direct {v6, v11, v12, v0}, LB3/c;-><init>(JLjava/util/List;)V

    .line 257
    .line 258
    .line 259
    if-eqz v8, :cond_8

    .line 260
    .line 261
    invoke-virtual {v8, v5, v6}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 266
    .line 267
    .line 268
    goto :goto_2

    .line 269
    :cond_8
    iget-object v0, v7, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 270
    .line 271
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 272
    .line 273
    new-instance v8, LC2/b;

    .line 274
    .line 275
    iget-object v11, v6, LB3/c;->a:LUf/l0;

    .line 276
    .line 277
    invoke-direct {v8, v11, v4}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 278
    .line 279
    .line 280
    const/16 v4, 0x1b

    .line 281
    .line 282
    invoke-virtual {v0, v4, v8}, LC3/w;->f(ILC3/w$a;)V

    .line 283
    .line 284
    .line 285
    iget-object v0, v7, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 286
    .line 287
    iput-object v6, v0, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 288
    .line 289
    new-instance v7, LG4/M;

    .line 290
    .line 291
    invoke-direct {v7, v6, v5}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 292
    .line 293
    .line 294
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 295
    .line 296
    invoke-virtual {v0, v4, v7}, LC3/w;->f(ILC3/w$a;)V

    .line 297
    .line 298
    .line 299
    :goto_2
    iget-object v0, v1, LT3/e;->W:LT3/a;

    .line 300
    .line 301
    invoke-interface {v0, v9, v10}, LT3/a;->e(J)V

    .line 302
    .line 303
    .line 304
    :cond_9
    iput-wide v2, v1, LT3/e;->l0:J

    .line 305
    .line 306
    return-void

    .line 307
    :cond_a
    invoke-virtual {v1}, LT3/e;->z()V

    .line 308
    .line 309
    .line 310
    iput-wide v2, v1, LT3/e;->l0:J

    .line 311
    .line 312
    iget-object v0, v1, LT3/e;->d0:Lw4/m;

    .line 313
    .line 314
    const-string v6, "Subtitle decoding failed. streamFormat="

    .line 315
    .line 316
    const/4 v13, 0x0

    .line 317
    if-nez v0, :cond_c

    .line 318
    .line 319
    iget-object v0, v1, LT3/e;->a0:Lw4/i;

    .line 320
    .line 321
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    invoke-interface {v0, v2, v3}, Lw4/i;->setPositionUs(J)V

    .line 325
    .line 326
    .line 327
    :try_start_0
    iget-object v0, v1, LT3/e;->a0:Lw4/i;

    .line 328
    .line 329
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    invoke-interface {v0}, LH3/d;->dequeueOutputBuffer()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    check-cast v0, Lw4/m;

    .line 337
    .line 338
    iput-object v0, v1, LT3/e;->d0:Lw4/m;
    :try_end_0
    .catch Lw4/j; {:try_start_0 .. :try_end_0} :catch_0

    .line 339
    .line 340
    goto :goto_4

    .line 341
    :catch_0
    move-exception v0

    .line 342
    new-instance v2, Ljava/lang/StringBuilder;

    .line 343
    .line 344
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    iget-object v3, v1, LT3/e;->k0:Lz3/r;

    .line 348
    .line 349
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-static {v2, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 357
    .line 358
    .line 359
    new-instance v0, LB3/c;

    .line 360
    .line 361
    sget-object v2, LUf/l0;->e:LUf/l0;

    .line 362
    .line 363
    iget-wide v10, v1, LT3/e;->l0:J

    .line 364
    .line 365
    invoke-virtual {v1, v10, v11}, LT3/e;->B(J)J

    .line 366
    .line 367
    .line 368
    move-result-wide v10

    .line 369
    invoke-direct {v0, v10, v11, v2}, LB3/c;-><init>(JLjava/util/List;)V

    .line 370
    .line 371
    .line 372
    if-eqz v8, :cond_b

    .line 373
    .line 374
    invoke-virtual {v8, v5, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 379
    .line 380
    .line 381
    goto :goto_3

    .line 382
    :cond_b
    iget-object v2, v7, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 383
    .line 384
    iget-object v2, v2, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 385
    .line 386
    new-instance v3, LC2/b;

    .line 387
    .line 388
    iget-object v6, v0, LB3/c;->a:LUf/l0;

    .line 389
    .line 390
    invoke-direct {v3, v6, v4}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 391
    .line 392
    .line 393
    const/16 v4, 0x1b

    .line 394
    .line 395
    invoke-virtual {v2, v4, v3}, LC3/w;->f(ILC3/w$a;)V

    .line 396
    .line 397
    .line 398
    iget-object v2, v7, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 399
    .line 400
    iput-object v0, v2, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 401
    .line 402
    new-instance v3, LG4/M;

    .line 403
    .line 404
    invoke-direct {v3, v0, v5}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 405
    .line 406
    .line 407
    iget-object v0, v2, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 408
    .line 409
    invoke-virtual {v0, v4, v3}, LC3/w;->f(ILC3/w$a;)V

    .line 410
    .line 411
    .line 412
    :goto_3
    invoke-virtual {v1}, LT3/e;->D()V

    .line 413
    .line 414
    .line 415
    iget-object v0, v1, LT3/e;->a0:Lw4/i;

    .line 416
    .line 417
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 418
    .line 419
    .line 420
    invoke-interface {v0}, LH3/d;->release()V

    .line 421
    .line 422
    .line 423
    iput-object v13, v1, LT3/e;->a0:Lw4/i;

    .line 424
    .line 425
    iput v9, v1, LT3/e;->Z:I

    .line 426
    .line 427
    invoke-virtual {v1}, LT3/e;->C()V

    .line 428
    .line 429
    .line 430
    goto/16 :goto_10

    .line 431
    .line 432
    :cond_c
    :goto_4
    iget v0, v1, Landroidx/media3/exoplayer/a;->h:I

    .line 433
    .line 434
    if-eq v0, v4, :cond_d

    .line 435
    .line 436
    goto/16 :goto_10

    .line 437
    .line 438
    :cond_d
    iget-object v0, v1, LT3/e;->c0:Lw4/m;

    .line 439
    .line 440
    if-eqz v0, :cond_e

    .line 441
    .line 442
    invoke-virtual {v1}, LT3/e;->A()J

    .line 443
    .line 444
    .line 445
    move-result-wide v14

    .line 446
    move v0, v9

    .line 447
    :goto_5
    cmp-long v14, v14, v2

    .line 448
    .line 449
    if-gtz v14, :cond_f

    .line 450
    .line 451
    iget v0, v1, LT3/e;->e0:I

    .line 452
    .line 453
    add-int/2addr v0, v5

    .line 454
    iput v0, v1, LT3/e;->e0:I

    .line 455
    .line 456
    invoke-virtual {v1}, LT3/e;->A()J

    .line 457
    .line 458
    .line 459
    move-result-wide v14

    .line 460
    move v0, v5

    .line 461
    goto :goto_5

    .line 462
    :cond_e
    move v0, v9

    .line 463
    :cond_f
    iget-object v14, v1, LT3/e;->d0:Lw4/m;

    .line 464
    .line 465
    if-eqz v14, :cond_10

    .line 466
    .line 467
    invoke-virtual {v14, v10}, LH3/a;->e(I)Z

    .line 468
    .line 469
    .line 470
    move-result v15

    .line 471
    if-eqz v15, :cond_12

    .line 472
    .line 473
    if-nez v0, :cond_10

    .line 474
    .line 475
    invoke-virtual {v1}, LT3/e;->A()J

    .line 476
    .line 477
    .line 478
    move-result-wide v14

    .line 479
    const-wide v16, 0x7fffffffffffffffL

    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    cmp-long v14, v14, v16

    .line 485
    .line 486
    if-nez v14, :cond_10

    .line 487
    .line 488
    iget v14, v1, LT3/e;->Z:I

    .line 489
    .line 490
    if-ne v14, v4, :cond_11

    .line 491
    .line 492
    invoke-virtual {v1}, LT3/e;->D()V

    .line 493
    .line 494
    .line 495
    iget-object v14, v1, LT3/e;->a0:Lw4/i;

    .line 496
    .line 497
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 498
    .line 499
    .line 500
    invoke-interface {v14}, LH3/d;->release()V

    .line 501
    .line 502
    .line 503
    iput-object v13, v1, LT3/e;->a0:Lw4/i;

    .line 504
    .line 505
    iput v9, v1, LT3/e;->Z:I

    .line 506
    .line 507
    invoke-virtual {v1}, LT3/e;->C()V

    .line 508
    .line 509
    .line 510
    :cond_10
    :goto_6
    move-object v15, v12

    .line 511
    goto :goto_7

    .line 512
    :cond_11
    invoke-virtual {v1}, LT3/e;->D()V

    .line 513
    .line 514
    .line 515
    iput-boolean v5, v1, LT3/e;->j0:Z

    .line 516
    .line 517
    goto :goto_6

    .line 518
    :cond_12
    move-object v15, v12

    .line 519
    iget-wide v11, v14, LH3/g;->b:J

    .line 520
    .line 521
    cmp-long v11, v11, v2

    .line 522
    .line 523
    if-gtz v11, :cond_14

    .line 524
    .line 525
    iget-object v0, v1, LT3/e;->c0:Lw4/m;

    .line 526
    .line 527
    if-eqz v0, :cond_13

    .line 528
    .line 529
    invoke-virtual {v0}, LH3/g;->n()V

    .line 530
    .line 531
    .line 532
    :cond_13
    invoke-virtual {v14, v2, v3}, Lw4/m;->getNextEventTimeIndex(J)I

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    iput v0, v1, LT3/e;->e0:I

    .line 537
    .line 538
    iput-object v14, v1, LT3/e;->c0:Lw4/m;

    .line 539
    .line 540
    iput-object v13, v1, LT3/e;->d0:Lw4/m;

    .line 541
    .line 542
    move v0, v5

    .line 543
    :cond_14
    :goto_7
    if-eqz v0, :cond_19

    .line 544
    .line 545
    iget-object v0, v1, LT3/e;->c0:Lw4/m;

    .line 546
    .line 547
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 548
    .line 549
    .line 550
    iget-object v0, v1, LT3/e;->c0:Lw4/m;

    .line 551
    .line 552
    invoke-virtual {v0, v2, v3}, Lw4/m;->getNextEventTimeIndex(J)I

    .line 553
    .line 554
    .line 555
    move-result v0

    .line 556
    if-eqz v0, :cond_17

    .line 557
    .line 558
    iget-object v11, v1, LT3/e;->c0:Lw4/m;

    .line 559
    .line 560
    invoke-virtual {v11}, Lw4/m;->getEventTimeCount()I

    .line 561
    .line 562
    .line 563
    move-result v11

    .line 564
    if-nez v11, :cond_15

    .line 565
    .line 566
    goto :goto_8

    .line 567
    :cond_15
    const/4 v11, -0x1

    .line 568
    if-ne v0, v11, :cond_16

    .line 569
    .line 570
    iget-object v0, v1, LT3/e;->c0:Lw4/m;

    .line 571
    .line 572
    invoke-virtual {v0}, Lw4/m;->getEventTimeCount()I

    .line 573
    .line 574
    .line 575
    move-result v11

    .line 576
    sub-int/2addr v11, v5

    .line 577
    invoke-virtual {v0, v11}, Lw4/m;->getEventTime(I)J

    .line 578
    .line 579
    .line 580
    move-result-wide v11

    .line 581
    goto :goto_9

    .line 582
    :cond_16
    iget-object v11, v1, LT3/e;->c0:Lw4/m;

    .line 583
    .line 584
    sub-int/2addr v0, v5

    .line 585
    invoke-virtual {v11, v0}, Lw4/m;->getEventTime(I)J

    .line 586
    .line 587
    .line 588
    move-result-wide v11

    .line 589
    goto :goto_9

    .line 590
    :cond_17
    :goto_8
    iget-object v0, v1, LT3/e;->c0:Lw4/m;

    .line 591
    .line 592
    iget-wide v11, v0, LH3/g;->b:J

    .line 593
    .line 594
    :goto_9
    invoke-virtual {v1, v11, v12}, LT3/e;->B(J)J

    .line 595
    .line 596
    .line 597
    move-result-wide v11

    .line 598
    new-instance v0, LB3/c;

    .line 599
    .line 600
    iget-object v14, v1, LT3/e;->c0:Lw4/m;

    .line 601
    .line 602
    invoke-virtual {v14, v2, v3}, Lw4/m;->getCues(J)Ljava/util/List;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    invoke-direct {v0, v11, v12, v2}, LB3/c;-><init>(JLjava/util/List;)V

    .line 607
    .line 608
    .line 609
    if-eqz v8, :cond_18

    .line 610
    .line 611
    invoke-virtual {v8, v5, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 612
    .line 613
    .line 614
    move-result-object v0

    .line 615
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 616
    .line 617
    .line 618
    goto :goto_a

    .line 619
    :cond_18
    iget-object v2, v7, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 620
    .line 621
    iget-object v2, v2, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 622
    .line 623
    new-instance v3, LC2/b;

    .line 624
    .line 625
    iget-object v11, v0, LB3/c;->a:LUf/l0;

    .line 626
    .line 627
    invoke-direct {v3, v11, v4}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 628
    .line 629
    .line 630
    const/16 v11, 0x1b

    .line 631
    .line 632
    invoke-virtual {v2, v11, v3}, LC3/w;->f(ILC3/w$a;)V

    .line 633
    .line 634
    .line 635
    iget-object v2, v7, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 636
    .line 637
    iput-object v0, v2, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 638
    .line 639
    new-instance v3, LG4/M;

    .line 640
    .line 641
    invoke-direct {v3, v0, v5}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 642
    .line 643
    .line 644
    iget-object v0, v2, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 645
    .line 646
    invoke-virtual {v0, v11, v3}, LC3/w;->f(ILC3/w$a;)V

    .line 647
    .line 648
    .line 649
    :cond_19
    :goto_a
    iget v0, v1, LT3/e;->Z:I

    .line 650
    .line 651
    if-ne v0, v4, :cond_1a

    .line 652
    .line 653
    goto/16 :goto_10

    .line 654
    .line 655
    :cond_1a
    :goto_b
    :try_start_1
    iget-boolean v0, v1, LT3/e;->i0:Z

    .line 656
    .line 657
    if-nez v0, :cond_22

    .line 658
    .line 659
    iget-object v0, v1, LT3/e;->b0:Lw4/l;

    .line 660
    .line 661
    if-nez v0, :cond_1c

    .line 662
    .line 663
    iget-object v0, v1, LT3/e;->a0:Lw4/i;

    .line 664
    .line 665
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 666
    .line 667
    .line 668
    invoke-interface {v0}, LH3/d;->dequeueInputBuffer()Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object v0

    .line 672
    check-cast v0, Lw4/l;

    .line 673
    .line 674
    if-nez v0, :cond_1b

    .line 675
    .line 676
    goto/16 :goto_10

    .line 677
    .line 678
    :cond_1b
    iput-object v0, v1, LT3/e;->b0:Lw4/l;

    .line 679
    .line 680
    goto :goto_c

    .line 681
    :catch_1
    move-exception v0

    .line 682
    goto :goto_e

    .line 683
    :cond_1c
    :goto_c
    iget v2, v1, LT3/e;->Z:I

    .line 684
    .line 685
    if-ne v2, v5, :cond_1d

    .line 686
    .line 687
    iput v10, v0, LH3/a;->a:I

    .line 688
    .line 689
    iget-object v2, v1, LT3/e;->a0:Lw4/i;

    .line 690
    .line 691
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 692
    .line 693
    .line 694
    invoke-interface {v2, v0}, LH3/d;->b(Lw4/l;)V

    .line 695
    .line 696
    .line 697
    iput-object v13, v1, LT3/e;->b0:Lw4/l;

    .line 698
    .line 699
    iput v4, v1, LT3/e;->Z:I

    .line 700
    .line 701
    return-void

    .line 702
    :cond_1d
    invoke-virtual {v1, v15, v0, v9}, Landroidx/media3/exoplayer/a;->y(LI3/b0;LH3/f;I)I

    .line 703
    .line 704
    .line 705
    move-result v2

    .line 706
    const/4 v3, -0x4

    .line 707
    if-ne v2, v3, :cond_20

    .line 708
    .line 709
    invoke-virtual {v0, v10}, LH3/a;->e(I)Z

    .line 710
    .line 711
    .line 712
    move-result v2

    .line 713
    if-eqz v2, :cond_1e

    .line 714
    .line 715
    iput-boolean v5, v1, LT3/e;->i0:Z

    .line 716
    .line 717
    iput-boolean v9, v1, LT3/e;->Y:Z

    .line 718
    .line 719
    goto :goto_d

    .line 720
    :cond_1e
    iget-object v2, v15, LI3/b0;->b:Ljava/lang/Object;

    .line 721
    .line 722
    check-cast v2, Lz3/r;

    .line 723
    .line 724
    if-nez v2, :cond_1f

    .line 725
    .line 726
    goto/16 :goto_10

    .line 727
    .line 728
    :cond_1f
    iget-wide v11, v2, Lz3/r;->t:J

    .line 729
    .line 730
    iput-wide v11, v0, Lw4/l;->j:J

    .line 731
    .line 732
    invoke-virtual {v0}, LH3/f;->p()V

    .line 733
    .line 734
    .line 735
    iget-boolean v2, v1, LT3/e;->Y:Z

    .line 736
    .line 737
    invoke-virtual {v0, v5}, LH3/a;->e(I)Z

    .line 738
    .line 739
    .line 740
    move-result v11

    .line 741
    xor-int/2addr v11, v5

    .line 742
    and-int/2addr v2, v11

    .line 743
    iput-boolean v2, v1, LT3/e;->Y:Z

    .line 744
    .line 745
    :goto_d
    iget-boolean v2, v1, LT3/e;->Y:Z

    .line 746
    .line 747
    if-nez v2, :cond_1a

    .line 748
    .line 749
    iget-object v2, v1, LT3/e;->a0:Lw4/i;

    .line 750
    .line 751
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 752
    .line 753
    .line 754
    invoke-interface {v2, v0}, LH3/d;->b(Lw4/l;)V

    .line 755
    .line 756
    .line 757
    iput-object v13, v1, LT3/e;->b0:Lw4/l;
    :try_end_1
    .catch Lw4/j; {:try_start_1 .. :try_end_1} :catch_1

    .line 758
    .line 759
    goto :goto_b

    .line 760
    :cond_20
    const/4 v0, -0x3

    .line 761
    if-ne v2, v0, :cond_1a

    .line 762
    .line 763
    goto :goto_10

    .line 764
    :goto_e
    new-instance v2, Ljava/lang/StringBuilder;

    .line 765
    .line 766
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 767
    .line 768
    .line 769
    iget-object v3, v1, LT3/e;->k0:Lz3/r;

    .line 770
    .line 771
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 772
    .line 773
    .line 774
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 775
    .line 776
    .line 777
    move-result-object v2

    .line 778
    invoke-static {v2, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 779
    .line 780
    .line 781
    new-instance v0, LB3/c;

    .line 782
    .line 783
    sget-object v2, LUf/l0;->e:LUf/l0;

    .line 784
    .line 785
    iget-wide v10, v1, LT3/e;->l0:J

    .line 786
    .line 787
    invoke-virtual {v1, v10, v11}, LT3/e;->B(J)J

    .line 788
    .line 789
    .line 790
    move-result-wide v10

    .line 791
    invoke-direct {v0, v10, v11, v2}, LB3/c;-><init>(JLjava/util/List;)V

    .line 792
    .line 793
    .line 794
    if-eqz v8, :cond_21

    .line 795
    .line 796
    invoke-virtual {v8, v5, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 801
    .line 802
    .line 803
    goto :goto_f

    .line 804
    :cond_21
    iget-object v2, v7, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 805
    .line 806
    iget-object v2, v2, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 807
    .line 808
    new-instance v3, LC2/b;

    .line 809
    .line 810
    iget-object v6, v0, LB3/c;->a:LUf/l0;

    .line 811
    .line 812
    invoke-direct {v3, v6, v4}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 813
    .line 814
    .line 815
    const/16 v4, 0x1b

    .line 816
    .line 817
    invoke-virtual {v2, v4, v3}, LC3/w;->f(ILC3/w$a;)V

    .line 818
    .line 819
    .line 820
    iget-object v2, v7, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 821
    .line 822
    iput-object v0, v2, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 823
    .line 824
    new-instance v3, LG4/M;

    .line 825
    .line 826
    invoke-direct {v3, v0, v5}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 827
    .line 828
    .line 829
    iget-object v0, v2, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 830
    .line 831
    invoke-virtual {v0, v4, v3}, LC3/w;->f(ILC3/w$a;)V

    .line 832
    .line 833
    .line 834
    :goto_f
    invoke-virtual {v1}, LT3/e;->D()V

    .line 835
    .line 836
    .line 837
    iget-object v0, v1, LT3/e;->a0:Lw4/i;

    .line 838
    .line 839
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 840
    .line 841
    .line 842
    invoke-interface {v0}, LH3/d;->release()V

    .line 843
    .line 844
    .line 845
    iput-object v13, v1, LT3/e;->a0:Lw4/i;

    .line 846
    .line 847
    iput v9, v1, LT3/e;->Z:I

    .line 848
    .line 849
    invoke-virtual {v1}, LT3/e;->C()V

    .line 850
    .line 851
    .line 852
    :cond_22
    :goto_10
    return-void
.end method

.method public final w([Lz3/r;JJLR3/v$b;)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    aget-object p1, p1, p2

    .line 3
    .line 4
    iput-object p1, p0, LT3/e;->k0:Lz3/r;

    .line 5
    .line 6
    iget-object p1, p1, Lz3/r;->o:Ljava/lang/String;

    .line 7
    .line 8
    const-string p2, "application/x-media3-cues"

    .line 9
    .line 10
    invoke-static {p1, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 p2, 0x1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, LT3/e;->z()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, LT3/e;->a0:Lw4/i;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iput p2, p0, LT3/e;->Z:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p0}, LT3/e;->C()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iget-object p1, p0, LT3/e;->k0:Lz3/r;

    .line 32
    .line 33
    iget p1, p1, Lz3/r;->M:I

    .line 34
    .line 35
    if-ne p1, p2, :cond_2

    .line 36
    .line 37
    new-instance p1, LT3/c;

    .line 38
    .line 39
    invoke-direct {p1}, LT3/c;-><init>()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    new-instance p1, LDg/i;

    .line 44
    .line 45
    invoke-direct {p1}, LDg/i;-><init>()V

    .line 46
    .line 47
    .line 48
    :goto_0
    iput-object p1, p0, LT3/e;->W:LT3/a;

    .line 49
    .line 50
    return-void
.end method

.method public final z()V
    .locals 2

    .line 1
    iget-object v0, p0, LT3/e;->k0:Lz3/r;

    .line 2
    .line 3
    iget-object v0, v0, Lz3/r;->o:Ljava/lang/String;

    .line 4
    .line 5
    const-string v1, "application/cea-608"

    .line 6
    .line 7
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, LT3/e;->k0:Lz3/r;

    .line 14
    .line 15
    iget-object v0, v0, Lz3/r;->o:Ljava/lang/String;

    .line 16
    .line 17
    const-string v1, "application/x-mp4-cea-608"

    .line 18
    .line 19
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LT3/e;->k0:Lz3/r;

    .line 26
    .line 27
    iget-object v0, v0, Lz3/r;->o:Ljava/lang/String;

    .line 28
    .line 29
    const-string v1, "application/cea-708"

    .line 30
    .line 31
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 41
    :goto_1
    iget-object p0, p0, LT3/e;->k0:Lz3/r;

    .line 42
    .line 43
    iget-object p0, p0, Lz3/r;->o:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v1, "application/x-media3-cues"

    .line 51
    .line 52
    filled-new-array {p0, v1}, [Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    const-string v1, "Legacy decoding is disabled, can\'t handle %s samples (expected %s)."

    .line 57
    .line 58
    invoke-static {v1, p0}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0
.end method
