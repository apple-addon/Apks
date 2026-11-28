.class public final LC3/O$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC3/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation


# instance fields
.field public final a:I

.field public b:Ljava/lang/Object;

.field public c:I

.field public d:I

.field public e:Z

.field public f:J

.field public final synthetic g:LC3/O;


# direct methods
.method public constructor <init>(LC3/O;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC3/O$d;->g:LC3/O;

    .line 5
    .line 6
    iput p2, p0, LC3/O$d;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 15

    .line 1
    iget-object v0, p0, LC3/O$d;->g:LC3/O;

    .line 2
    .line 3
    iget-object v1, v0, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-object v3, v0, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v3}, Landroidx/media3/exoplayer/c;->getCurrentPeriodIndex()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {v1, v2}, Lz3/M;->l(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :goto_0
    invoke-virtual {v3}, Landroidx/media3/exoplayer/c;->getCurrentAdGroupIndex()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-virtual {v3}, Landroidx/media3/exoplayer/c;->getCurrentAdIndexInAdGroup()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-virtual {v3}, Landroidx/media3/exoplayer/c;->getCurrentPosition()J

    .line 36
    .line 37
    .line 38
    move-result-wide v6

    .line 39
    const/4 v8, -0x1

    .line 40
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    if-ne v4, v8, :cond_1

    .line 48
    .line 49
    iget-object v8, v0, LC3/O;->e:Lz3/M$b;

    .line 50
    .line 51
    invoke-virtual {v1, v2, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 52
    .line 53
    .line 54
    iget-wide v11, v8, Lz3/M$b;->e:J

    .line 55
    .line 56
    invoke-static {v11, v12}, LC3/d0;->e0(J)J

    .line 57
    .line 58
    .line 59
    move-result-wide v11

    .line 60
    sub-long/2addr v6, v11

    .line 61
    iget-wide v11, v8, Lz3/M$b;->d:J

    .line 62
    .line 63
    invoke-static {v11, v12}, LC3/d0;->e0(J)J

    .line 64
    .line 65
    .line 66
    move-result-wide v11

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    if-eq v4, v8, :cond_2

    .line 69
    .line 70
    invoke-virtual {v3}, Landroidx/media3/exoplayer/c;->getDuration()J

    .line 71
    .line 72
    .line 73
    move-result-wide v11

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    move-wide v11, v9

    .line 76
    :goto_1
    invoke-virtual {v3}, Lz3/h;->isPlaying()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    iget-object v8, v0, LC3/O;->f:LC3/t;

    .line 81
    .line 82
    const/4 v13, 0x3

    .line 83
    if-eqz v1, :cond_6

    .line 84
    .line 85
    cmp-long v14, v11, v9

    .line 86
    .line 87
    if-eqz v14, :cond_6

    .line 88
    .line 89
    cmp-long v14, v6, v11

    .line 90
    .line 91
    if-gez v14, :cond_3

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    iget-object v1, v0, LC3/O;->d:LC3/Q;

    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 100
    .line 101
    .line 102
    move-result-wide v6

    .line 103
    iget-boolean v1, p0, LC3/O$d;->e:Z

    .line 104
    .line 105
    iget v3, p0, LC3/O$d;->a:I

    .line 106
    .line 107
    if-eqz v1, :cond_5

    .line 108
    .line 109
    iget-object v1, p0, LC3/O$d;->b:Ljava/lang/Object;

    .line 110
    .line 111
    invoke-static {v2, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_5

    .line 116
    .line 117
    iget v1, p0, LC3/O$d;->c:I

    .line 118
    .line 119
    if-ne v4, v1, :cond_5

    .line 120
    .line 121
    iget v1, p0, LC3/O$d;->d:I

    .line 122
    .line 123
    if-ne v5, v1, :cond_5

    .line 124
    .line 125
    iget-wide v1, p0, LC3/O$d;->f:J

    .line 126
    .line 127
    sub-long/2addr v6, v1

    .line 128
    int-to-long v1, v3

    .line 129
    cmp-long p0, v6, v1

    .line 130
    .line 131
    if-ltz p0, :cond_4

    .line 132
    .line 133
    new-instance p0, LC3/P;

    .line 134
    .line 135
    invoke-direct {p0, v13, v3}, LC3/P;-><init>(II)V

    .line 136
    .line 137
    .line 138
    iget-object v0, v0, LC3/O;->c:LC3/O$a;

    .line 139
    .line 140
    check-cast v0, Landroidx/media3/exoplayer/c$b;

    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    .line 144
    .line 145
    new-instance v1, LI3/k;

    .line 146
    .line 147
    const/4 v2, 0x2

    .line 148
    const/16 v3, 0x3eb

    .line 149
    .line 150
    invoke-direct {v1, v2, p0, v3}, LI3/k;-><init>(ILjava/lang/Exception;I)V

    .line 151
    .line 152
    .line 153
    iget-object p0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 154
    .line 155
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/c;->H0(LI3/k;)V

    .line 156
    .line 157
    .line 158
    :cond_4
    return-void

    .line 159
    :cond_5
    const/4 v0, 0x1

    .line 160
    iput-boolean v0, p0, LC3/O$d;->e:Z

    .line 161
    .line 162
    iput-wide v6, p0, LC3/O$d;->f:J

    .line 163
    .line 164
    iput-object v2, p0, LC3/O$d;->b:Ljava/lang/Object;

    .line 165
    .line 166
    iput v4, p0, LC3/O$d;->c:I

    .line 167
    .line 168
    iput v5, p0, LC3/O$d;->d:I

    .line 169
    .line 170
    invoke-interface {v8, v13}, LC3/t;->removeMessages(I)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v8, v13, v3}, LC3/t;->a(II)Z

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_6
    :goto_2
    invoke-interface {v8, v13}, LC3/t;->removeMessages(I)V

    .line 178
    .line 179
    .line 180
    if-eqz v1, :cond_7

    .line 181
    .line 182
    cmp-long v0, v11, v9

    .line 183
    .line 184
    if-eqz v0, :cond_7

    .line 185
    .line 186
    sub-long/2addr v11, v6

    .line 187
    long-to-float v0, v11

    .line 188
    invoke-virtual {v3}, Landroidx/media3/exoplayer/c;->getPlaybackParameters()Lz3/E;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    iget v1, v1, Lz3/E;->a:F

    .line 193
    .line 194
    div-float/2addr v0, v1

    .line 195
    float-to-double v0, v0

    .line 196
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 197
    .line 198
    .line 199
    move-result-wide v0

    .line 200
    double-to-int v0, v0

    .line 201
    invoke-interface {v8, v13, v0}, LC3/t;->a(II)Z

    .line 202
    .line 203
    .line 204
    :cond_7
    const/4 v0, 0x0

    .line 205
    iput-boolean v0, p0, LC3/O$d;->e:Z

    .line 206
    .line 207
    return-void
.end method
