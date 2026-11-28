.class public final LRe/f1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/V0;LRe/k4;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRe/f1;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/f1;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/f1;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LVe/v;LVe/k;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRe/f1;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/f1;->b:Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, LRe/f1;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Llh/b;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LRe/f1;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LRe/f1;->c:Ljava/lang/Object;

    .line 5
    new-instance p1, Llh/h;

    .line 6
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LRe/f1;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, LRe/f1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRe/f1;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Llh/h;

    .line 9
    .line 10
    invoke-virtual {v0}, Llh/h;->b()Llh/g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, LRe/f1;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Llh/b;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Llh/b;->c(Llh/g;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "No pending post available"

    .line 27
    .line 28
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :pswitch_0
    iget-object v0, p0, LRe/f1;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, LVe/v;

    .line 35
    .line 36
    iget-object v1, v0, LVe/v;->b:Ljava/lang/Object;

    .line 37
    .line 38
    monitor-enter v1

    .line 39
    :try_start_0
    iget-object v0, v0, LVe/v;->c:LVe/e;

    .line 40
    .line 41
    iget-object p0, p0, LRe/f1;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, LVe/k;

    .line 44
    .line 45
    invoke-interface {v0, p0}, LVe/e;->b(LVe/k;)V

    .line 46
    .line 47
    .line 48
    monitor-exit v1

    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw p0

    .line 53
    :pswitch_1
    iget-object v0, p0, LRe/f1;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, LRe/V0;

    .line 56
    .line 57
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 58
    .line 59
    invoke-virtual {v1}, LRe/c4;->i0()V

    .line 60
    .line 61
    .line 62
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 63
    .line 64
    invoke-static {v0}, LF9/k;->f(LRe/c4;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, LRe/f1;->b:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p0, LRe/k4;

    .line 70
    .line 71
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object v1, p0, LRe/k4;->a:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {v1}, Lne/m;->e(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    sget-object v3, LRe/I;->x0:LRe/S;

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    invoke-virtual {v2, v4, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    const/4 v3, 0x0

    .line 91
    if-eqz v2, :cond_1

    .line 92
    .line 93
    invoke-virtual {v0}, LRe/c4;->b()Lse/a;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 101
    .line 102
    .line 103
    move-result-wide v5

    .line 104
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    sget-object v7, LRe/I;->g0:LRe/S;

    .line 109
    .line 110
    invoke-virtual {v2, v4, v7}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 115
    .line 116
    .line 117
    sget-object v7, LRe/I;->e:LRe/S;

    .line 118
    .line 119
    invoke-virtual {v7, v4}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    check-cast v7, Ljava/lang/Long;

    .line 124
    .line 125
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 126
    .line 127
    .line 128
    move-result-wide v7

    .line 129
    sub-long/2addr v5, v7

    .line 130
    :goto_0
    if-ge v3, v2, :cond_2

    .line 131
    .line 132
    invoke-virtual {v0, v5, v6, v4}, LRe/c4;->R(JLjava/lang/String;)Z

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    if-eqz v7, :cond_2

    .line 137
    .line 138
    add-int/lit8 v3, v3, 0x1

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_1
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 142
    .line 143
    .line 144
    sget-object v2, LRe/I;->l:LRe/S;

    .line 145
    .line 146
    invoke-virtual {v2, v4}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    check-cast v2, Ljava/lang/Integer;

    .line 151
    .line 152
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    int-to-long v5, v2

    .line 157
    :goto_1
    int-to-long v7, v3

    .line 158
    cmp-long v2, v7, v5

    .line 159
    .line 160
    if-gez v2, :cond_2

    .line 161
    .line 162
    const-wide/16 v7, 0x0

    .line 163
    .line 164
    invoke-virtual {v0, v7, v8, v1}, LRe/c4;->R(JLjava/lang/String;)Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    if-eqz v2, :cond_2

    .line 169
    .line 170
    add-int/lit8 v3, v3, 0x1

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_2
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    sget-object v3, LRe/I;->y0:LRe/S;

    .line 178
    .line 179
    invoke-virtual {v2, v4, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-eqz v2, :cond_3

    .line 184
    .line 185
    invoke-virtual {v0}, LRe/c4;->k()LRe/O0;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-virtual {v2}, LRe/O0;->g()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0}, LRe/c4;->J()V

    .line 193
    .line 194
    .line 195
    :cond_3
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    sget-object v3, LRe/I;->P0:LRe/S;

    .line 200
    .line 201
    invoke-virtual {v2, v4, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-eqz v2, :cond_5

    .line 206
    .line 207
    iget p0, p0, LRe/k4;->i0:I

    .line 208
    .line 209
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/S1$b;->e(I)Lcom/google/android/gms/internal/measurement/S1$b;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    iget-object v2, v0, LRe/c4;->k:LRe/b4;

    .line 214
    .line 215
    invoke-virtual {v2}, LRe/u1;->g()V

    .line 216
    .line 217
    .line 218
    iget-object v3, v2, LRe/u1;->a:LRe/R0;

    .line 219
    .line 220
    iget-object v3, v3, LRe/R0;->g:LRe/j;

    .line 221
    .line 222
    sget-object v5, LRe/I;->O0:LRe/S;

    .line 223
    .line 224
    invoke-virtual {v3, v4, v5}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    if-eqz v3, :cond_5

    .line 229
    .line 230
    sget-object v3, Lcom/google/android/gms/internal/measurement/S1$b;->zzb:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 231
    .line 232
    if-ne p0, v3, :cond_5

    .line 233
    .line 234
    invoke-static {v1}, LRe/b4;->o(Ljava/lang/String;)Z

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    if-eqz p0, :cond_4

    .line 239
    .line 240
    goto :goto_2

    .line 241
    :cond_4
    invoke-virtual {v2}, LRe/T3;->l()LRe/G0;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    invoke-virtual {p0, v1}, LRe/G0;->z(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/t1;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    if-eqz p0, :cond_5

    .line 250
    .line 251
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t1;->N()Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    if-eqz v2, :cond_5

    .line 256
    .line 257
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t1;->E()Lcom/google/android/gms/internal/measurement/y1;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/y1;->w()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 266
    .line 267
    .line 268
    move-result p0

    .line 269
    if-nez p0, :cond_5

    .line 270
    .line 271
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    const-string v2, "[sgtm] Going background, trigger client side upload. appId"

    .line 276
    .line 277
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 278
    .line 279
    invoke-virtual {p0, v1, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0}, LRe/c4;->b()Lse/a;

    .line 283
    .line 284
    .line 285
    move-result-object p0

    .line 286
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 290
    .line 291
    .line 292
    move-result-wide v2

    .line 293
    invoke-virtual {v0, v2, v3, v1}, LRe/c4;->E(JLjava/lang/String;)V

    .line 294
    .line 295
    .line 296
    :cond_5
    :goto_2
    return-void

    .line 297
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
