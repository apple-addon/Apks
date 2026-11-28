.class public final synthetic LRe/Q1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public synthetic b:Ljava/lang/Object;

.field public synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LRe/Q1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lge/I;Lge/J;Lge/f;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRe/Q1;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/Q1;->b:Ljava/lang/Object;

    iput-object p3, p0, LRe/Q1;->c:Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, LRe/Q1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRe/Q1;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lge/J;

    .line 9
    .line 10
    iget-object p0, p0, LRe/Q1;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lge/f;

    .line 13
    .line 14
    iget-object v1, p0, Lge/f;->d:Lbe/d;

    .line 15
    .line 16
    iget-object v2, v0, Lge/J;->f0:Lbe/d;

    .line 17
    .line 18
    invoke-static {v1, v2}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-object v3, v0, Lge/J;->h0:Lce/W;

    .line 23
    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    iput-object v1, v0, Lge/J;->f0:Lbe/d;

    .line 27
    .line 28
    invoke-virtual {v3, v1}, Lce/W;->onApplicationMetadataChanged(Lbe/d;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-wide v1, p0, Lge/f;->a:D

    .line 32
    .line 33
    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/4 v5, 0x1

    .line 38
    const/4 v6, 0x0

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    iget-wide v7, v0, Lge/J;->q0:D

    .line 42
    .line 43
    sub-double v7, v1, v7

    .line 44
    .line 45
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(D)D

    .line 46
    .line 47
    .line 48
    move-result-wide v7

    .line 49
    const-wide v9, 0x3e7ad7f29abcaf48L    # 1.0E-7

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    cmpl-double v4, v7, v9

    .line 55
    .line 56
    if-lez v4, :cond_1

    .line 57
    .line 58
    iput-wide v1, v0, Lge/J;->q0:D

    .line 59
    .line 60
    move v1, v5

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    move v1, v6

    .line 63
    :goto_0
    iget-boolean v2, v0, Lge/J;->n0:Z

    .line 64
    .line 65
    iget-boolean v4, p0, Lge/f;->b:Z

    .line 66
    .line 67
    if-eq v4, v2, :cond_2

    .line 68
    .line 69
    iput-boolean v4, v0, Lge/J;->n0:Z

    .line 70
    .line 71
    move v1, v5

    .line 72
    :cond_2
    iget-wide v7, p0, Lge/f;->g:D

    .line 73
    .line 74
    invoke-static {v7, v8}, Ljava/lang/Double;->isNaN(D)Z

    .line 75
    .line 76
    .line 77
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    iget-boolean v4, v0, Lge/J;->p0:Z

    .line 82
    .line 83
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    filled-new-array {v2, v4}, [Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    sget-object v4, Lge/J;->y0:Lge/b;

    .line 92
    .line 93
    const-string v7, "hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 94
    .line 95
    invoke-virtual {v4, v7, v2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    if-eqz v3, :cond_4

    .line 99
    .line 100
    if-nez v1, :cond_3

    .line 101
    .line 102
    iget-boolean v1, v0, Lge/J;->p0:Z

    .line 103
    .line 104
    if-eqz v1, :cond_4

    .line 105
    .line 106
    :cond_3
    invoke-virtual {v3}, Lce/W;->onVolumeChanged()V

    .line 107
    .line 108
    .line 109
    :cond_4
    iget v1, v0, Lge/J;->s0:I

    .line 110
    .line 111
    iget v2, p0, Lge/f;->c:I

    .line 112
    .line 113
    if-eq v2, v1, :cond_5

    .line 114
    .line 115
    iput v2, v0, Lge/J;->s0:I

    .line 116
    .line 117
    move v1, v5

    .line 118
    goto :goto_1

    .line 119
    :cond_5
    move v1, v6

    .line 120
    :goto_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    iget-boolean v7, v0, Lge/J;->p0:Z

    .line 125
    .line 126
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    const-string v7, "hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 135
    .line 136
    invoke-virtual {v4, v7, v2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    if-eqz v3, :cond_7

    .line 140
    .line 141
    if-nez v1, :cond_6

    .line 142
    .line 143
    iget-boolean v1, v0, Lge/J;->p0:Z

    .line 144
    .line 145
    if-eqz v1, :cond_7

    .line 146
    .line 147
    :cond_6
    iget v1, v0, Lge/J;->s0:I

    .line 148
    .line 149
    invoke-virtual {v3, v1}, Lce/W;->onActiveInputStateChanged(I)V

    .line 150
    .line 151
    .line 152
    :cond_7
    iget v1, v0, Lge/J;->t0:I

    .line 153
    .line 154
    iget v2, p0, Lge/f;->e:I

    .line 155
    .line 156
    if-eq v2, v1, :cond_8

    .line 157
    .line 158
    iput v2, v0, Lge/J;->t0:I

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_8
    move v5, v6

    .line 162
    :goto_2
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    iget-boolean v2, v0, Lge/J;->p0:Z

    .line 167
    .line 168
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    filled-new-array {v1, v2}, [Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    const-string v2, "hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 177
    .line 178
    invoke-virtual {v4, v2, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    if-eqz v3, :cond_a

    .line 182
    .line 183
    if-nez v5, :cond_9

    .line 184
    .line 185
    iget-boolean v1, v0, Lge/J;->p0:Z

    .line 186
    .line 187
    if-eqz v1, :cond_a

    .line 188
    .line 189
    :cond_9
    iget v1, v0, Lge/J;->t0:I

    .line 190
    .line 191
    invoke-virtual {v3, v1}, Lce/W;->onStandbyStateChanged(I)V

    .line 192
    .line 193
    .line 194
    :cond_a
    iget-object v1, v0, Lge/J;->r0:Lbe/y;

    .line 195
    .line 196
    iget-object p0, p0, Lge/f;->f:Lbe/y;

    .line 197
    .line 198
    invoke-static {v1, p0}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-nez v1, :cond_b

    .line 203
    .line 204
    iput-object p0, v0, Lge/J;->r0:Lbe/y;

    .line 205
    .line 206
    :cond_b
    iput-boolean v6, v0, Lge/J;->p0:Z

    .line 207
    .line 208
    return-void

    .line 209
    :pswitch_0
    iget-object v0, p0, LRe/Q1;->b:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v0, LRe/I1;

    .line 212
    .line 213
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 214
    .line 215
    invoke-virtual {v0}, LRe/R0;->s()LRe/K2;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    sget-object v1, LRe/B2;->zzd:LRe/B2;

    .line 220
    .line 221
    filled-new-array {v1}, [LRe/B2;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-static {v1}, LRe/U3;->a0([LRe/B2;)LRe/U3;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {v0}, LRe/O;->g()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0}, LRe/j0;->n()V

    .line 233
    .line 234
    .line 235
    const/4 v2, 0x0

    .line 236
    invoke-virtual {v0, v2}, LRe/K2;->B(Z)LRe/k4;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    new-instance v3, LRe/R2;

    .line 241
    .line 242
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 243
    .line 244
    .line 245
    iput-object v0, v3, LRe/R2;->a:LRe/K2;

    .line 246
    .line 247
    iget-object p0, p0, LRe/Q1;->c:Ljava/lang/Object;

    .line 248
    .line 249
    check-cast p0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 250
    .line 251
    iput-object p0, v3, LRe/R2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 252
    .line 253
    iput-object v2, v3, LRe/R2;->c:LRe/k4;

    .line 254
    .line 255
    iput-object v1, v3, LRe/R2;->d:LRe/U3;

    .line 256
    .line 257
    invoke-virtual {v0, v3}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 258
    .line 259
    .line 260
    return-void

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
