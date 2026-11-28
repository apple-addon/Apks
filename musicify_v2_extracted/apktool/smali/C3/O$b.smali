.class public final LC3/O$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC3/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:I

.field public b:Ljava/lang/Object;

.field public c:I

.field public d:I

.field public e:J

.field public f:J

.field public g:Z

.field public h:J

.field public final synthetic i:LC3/O;


# direct methods
.method public constructor <init>(LC3/O;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC3/O$b;->i:LC3/O;

    .line 5
    .line 6
    iput p2, p0, LC3/O$b;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LC3/O$b;->i:LC3/O;

    .line 4
    .line 5
    iget-object v2, v1, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getPlaybackState()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x2

    .line 12
    iget-object v4, v1, LC3/O;->f:LC3/t;

    .line 13
    .line 14
    const/4 v5, 0x1

    .line 15
    if-ne v2, v3, :cond_0

    .line 16
    .line 17
    iget-object v2, v1, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 18
    .line 19
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getPlayWhenReady()Z

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    if-eqz v6, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getPlaybackSuppressionReason()I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-eqz v6, :cond_1

    .line 30
    .line 31
    :cond_0
    move-object v1, v4

    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_1
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    invoke-virtual {v6}, Lz3/M;->p()Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-eqz v7, :cond_2

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getCurrentPeriodIndex()I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    invoke-virtual {v6, v7}, Lz3/M;->l(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    :goto_0
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getCurrentAdGroupIndex()I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getCurrentAdIndexInAdGroup()I

    .line 59
    .line 60
    .line 61
    move-result v9

    .line 62
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getBufferedPosition()J

    .line 63
    .line 64
    .line 65
    move-result-wide v10

    .line 66
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getCurrentPosition()J

    .line 67
    .line 68
    .line 69
    move-result-wide v12

    .line 70
    sub-long v12, v10, v12

    .line 71
    .line 72
    const-wide/16 v14, 0x0

    .line 73
    .line 74
    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->max(JJ)J

    .line 75
    .line 76
    .line 77
    move-result-wide v12

    .line 78
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getTotalBufferedDuration()J

    .line 79
    .line 80
    .line 81
    move-result-wide v16

    .line 82
    sub-long v12, v16, v12

    .line 83
    .line 84
    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->max(JJ)J

    .line 85
    .line 86
    .line 87
    move-result-wide v12

    .line 88
    if-eqz v7, :cond_3

    .line 89
    .line 90
    const/4 v2, -0x1

    .line 91
    if-ne v8, v2, :cond_3

    .line 92
    .line 93
    iget-object v2, v1, LC3/O;->e:Lz3/M$b;

    .line 94
    .line 95
    invoke-virtual {v6, v7, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    iget-wide v14, v2, Lz3/M$b;->e:J

    .line 100
    .line 101
    invoke-static {v14, v15}, LC3/d0;->e0(J)J

    .line 102
    .line 103
    .line 104
    move-result-wide v14

    .line 105
    sub-long/2addr v10, v14

    .line 106
    :cond_3
    iget-object v2, v1, LC3/O;->d:LC3/Q;

    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 112
    .line 113
    .line 114
    move-result-wide v14

    .line 115
    iget-boolean v2, v0, LC3/O$b;->g:Z

    .line 116
    .line 117
    iget v6, v0, LC3/O$b;->a:I

    .line 118
    .line 119
    if-eqz v2, :cond_5

    .line 120
    .line 121
    iget-object v2, v0, LC3/O$b;->b:Ljava/lang/Object;

    .line 122
    .line 123
    invoke-static {v7, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_5

    .line 128
    .line 129
    iget v2, v0, LC3/O$b;->c:I

    .line 130
    .line 131
    if-ne v8, v2, :cond_5

    .line 132
    .line 133
    iget v2, v0, LC3/O$b;->d:I

    .line 134
    .line 135
    if-ne v9, v2, :cond_5

    .line 136
    .line 137
    move-object/from16 v16, v4

    .line 138
    .line 139
    iget-wide v3, v0, LC3/O$b;->e:J

    .line 140
    .line 141
    cmp-long v3, v10, v3

    .line 142
    .line 143
    if-nez v3, :cond_6

    .line 144
    .line 145
    iget-wide v3, v0, LC3/O$b;->f:J

    .line 146
    .line 147
    cmp-long v3, v12, v3

    .line 148
    .line 149
    if-nez v3, :cond_6

    .line 150
    .line 151
    iget-wide v3, v0, LC3/O$b;->h:J

    .line 152
    .line 153
    sub-long/2addr v14, v3

    .line 154
    int-to-long v3, v6

    .line 155
    cmp-long v0, v14, v3

    .line 156
    .line 157
    if-ltz v0, :cond_4

    .line 158
    .line 159
    new-instance v0, LC3/P;

    .line 160
    .line 161
    invoke-direct {v0, v5, v6}, LC3/P;-><init>(II)V

    .line 162
    .line 163
    .line 164
    iget-object v1, v1, LC3/O;->c:LC3/O$a;

    .line 165
    .line 166
    check-cast v1, Landroidx/media3/exoplayer/c$b;

    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    new-instance v3, LI3/k;

    .line 172
    .line 173
    const/16 v4, 0x3eb

    .line 174
    .line 175
    const/4 v2, 0x2

    .line 176
    invoke-direct {v3, v2, v0, v4}, LI3/k;-><init>(ILjava/lang/Exception;I)V

    .line 177
    .line 178
    .line 179
    iget-object v0, v1, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 180
    .line 181
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/c;->H0(LI3/k;)V

    .line 182
    .line 183
    .line 184
    :cond_4
    return-void

    .line 185
    :cond_5
    move-object/from16 v16, v4

    .line 186
    .line 187
    :cond_6
    iput-boolean v5, v0, LC3/O$b;->g:Z

    .line 188
    .line 189
    iput-wide v14, v0, LC3/O$b;->h:J

    .line 190
    .line 191
    iput-object v7, v0, LC3/O$b;->b:Ljava/lang/Object;

    .line 192
    .line 193
    iput v8, v0, LC3/O$b;->c:I

    .line 194
    .line 195
    iput v9, v0, LC3/O$b;->d:I

    .line 196
    .line 197
    iput-wide v10, v0, LC3/O$b;->e:J

    .line 198
    .line 199
    iput-wide v12, v0, LC3/O$b;->f:J

    .line 200
    .line 201
    move-object/from16 v1, v16

    .line 202
    .line 203
    invoke-interface {v1, v5}, LC3/t;->removeMessages(I)V

    .line 204
    .line 205
    .line 206
    invoke-interface {v1, v5, v6}, LC3/t;->a(II)Z

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :goto_1
    iget-boolean v2, v0, LC3/O$b;->g:Z

    .line 211
    .line 212
    if-eqz v2, :cond_7

    .line 213
    .line 214
    invoke-interface {v1, v5}, LC3/t;->removeMessages(I)V

    .line 215
    .line 216
    .line 217
    :cond_7
    const/4 v1, 0x0

    .line 218
    iput-boolean v1, v0, LC3/O$b;->g:Z

    .line 219
    .line 220
    return-void
.end method
