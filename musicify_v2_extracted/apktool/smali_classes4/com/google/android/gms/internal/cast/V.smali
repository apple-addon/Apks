.class public final synthetic Lcom/google/android/gms/internal/cast/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/X;

.field public final synthetic b:LN4/m$g;

.field public final synthetic c:LN4/m$g;

.field public final synthetic d:LT1/c$a;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/cast/X;LN4/m$g;LN4/m$g;LT1/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/V;->a:Lcom/google/android/gms/internal/cast/X;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/V;->b:LN4/m$g;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/android/gms/internal/cast/V;->c:LN4/m$g;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/google/android/gms/internal/cast/V;->d:LT1/c$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/V;->a:Lcom/google/android/gms/internal/cast/X;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/google/android/gms/internal/cast/X;->a:Lcom/google/android/gms/internal/cast/d0;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v2, Ljava/util/HashSet;

    .line 11
    .line 12
    iget-object v3, v1, Lcom/google/android/gms/internal/cast/d0;->b:Ljava/util/Set;

    .line 13
    .line 14
    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/HashSet;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    sget-object v4, Lcom/google/android/gms/internal/cast/d0;->j:Lge/b;

    .line 22
    .line 23
    iget-object v5, v0, Lcom/google/android/gms/internal/cast/V;->d:LT1/c$a;

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v7, 0x0

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    new-array v0, v7, [Ljava/lang/Object;

    .line 30
    .line 31
    const-string v1, "No need to prepare transfer without any callback"

    .line 32
    .line 33
    invoke-virtual {v4, v1, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5, v6}, LT1/c$a;->a(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-object v2, v0, Lcom/google/android/gms/internal/cast/V;->b:LN4/m$g;

    .line 41
    .line 42
    iget v2, v2, LN4/m$g;->l:I

    .line 43
    .line 44
    const/4 v8, 0x1

    .line 45
    if-eq v2, v8, :cond_1

    .line 46
    .line 47
    new-array v0, v7, [Ljava/lang/Object;

    .line 48
    .line 49
    const-string v1, "No need to prepare transfer when transferring from local"

    .line 50
    .line 51
    invoke-virtual {v4, v1, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5, v6}, LT1/c$a;->a(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/d0;->d()Lde/h;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-eqz v2, :cond_b

    .line 63
    .line 64
    invoke-virtual {v2}, Lde/h;->j()Z

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    if-nez v9, :cond_2

    .line 69
    .line 70
    goto/16 :goto_5

    .line 71
    .line 72
    :cond_2
    new-array v9, v7, [Ljava/lang/Object;

    .line 73
    .line 74
    const-string v10, "Prepare route transfer for changing endpoint"

    .line 75
    .line 76
    invoke-virtual {v4, v10, v9}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/V;->c:LN4/m$g;

    .line 80
    .line 81
    iget v9, v0, LN4/m$g;->l:I

    .line 82
    .line 83
    if-nez v9, :cond_3

    .line 84
    .line 85
    sget-object v0, Lcom/google/android/gms/internal/cast/N2;->zzP:Lcom/google/android/gms/internal/cast/N2;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/t3;->a(Lcom/google/android/gms/internal/cast/N2;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    iget-object v0, v0, LN4/m$g;->s:Landroid/os/Bundle;

    .line 92
    .line 93
    invoke-static {v0}, Lcom/google/android/gms/cast/CastDevice;->a0(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-nez v0, :cond_4

    .line 98
    .line 99
    const/4 v8, 0x3

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    const/4 v8, 0x2

    .line 102
    :goto_0
    iput v8, v1, Lcom/google/android/gms/internal/cast/d0;->e:I

    .line 103
    .line 104
    iput-object v5, v1, Lcom/google/android/gms/internal/cast/d0;->h:LT1/c$a;

    .line 105
    .line 106
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    const-string v5, "notify transferring with type = %d"

    .line 115
    .line 116
    invoke-virtual {v4, v5, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    new-instance v0, Ljava/util/HashSet;

    .line 120
    .line 121
    invoke-direct {v0, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-eqz v3, :cond_5

    .line 133
    .line 134
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    check-cast v3, Lce/m;

    .line 139
    .line 140
    iget v4, v1, Lcom/google/android/gms/internal/cast/d0;->e:I

    .line 141
    .line 142
    invoke-virtual {v3, v4}, Lce/m;->onTransferring(I)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_5
    iput-object v6, v1, Lcom/google/android/gms/internal/cast/d0;->i:Lbe/q;

    .line 147
    .line 148
    const-string v0, "Must be called from the main thread."

    .line 149
    .line 150
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2}, Lde/h;->B()Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-nez v0, :cond_6

    .line 158
    .line 159
    new-instance v0, Lge/p;

    .line 160
    .line 161
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 162
    .line 163
    .line 164
    invoke-static {v0}, LVe/n;->d(Ljava/lang/Exception;)LVe/F;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    goto/16 :goto_4

    .line 169
    .line 170
    :cond_6
    new-instance v0, LVe/l;

    .line 171
    .line 172
    invoke-direct {v0}, LVe/l;-><init>()V

    .line 173
    .line 174
    .line 175
    iput-object v0, v2, Lde/h;->g:LVe/l;

    .line 176
    .line 177
    new-array v0, v7, [Ljava/lang/Object;

    .line 178
    .line 179
    sget-object v3, Lde/h;->x:Lge/b;

    .line 180
    .line 181
    const-string v4, "create SessionState with cached mediaInfo and mediaStatus"

    .line 182
    .line 183
    invoke-virtual {v3, v4, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2}, Lde/h;->e()Lcom/google/android/gms/cast/MediaInfo;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    invoke-virtual {v2}, Lde/h;->g()Lbe/p;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    if-eqz v8, :cond_9

    .line 195
    .line 196
    if-nez v0, :cond_7

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_7
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 200
    .line 201
    invoke-virtual {v2}, Lde/h;->b()J

    .line 202
    .line 203
    .line 204
    move-result-wide v11

    .line 205
    iget-object v9, v0, Lbe/p;->X:Lbe/m;

    .line 206
    .line 207
    iget-wide v13, v0, Lbe/p;->d:D

    .line 208
    .line 209
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 210
    .line 211
    invoke-static {v13, v14, v3, v4}, Ljava/lang/Double;->compare(DD)I

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    if-gtz v3, :cond_8

    .line 216
    .line 217
    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    .line 218
    .line 219
    invoke-static {v13, v14, v3, v4}, Ljava/lang/Double;->compare(DD)I

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    if-ltz v3, :cond_8

    .line 224
    .line 225
    iget-object v15, v0, Lbe/p;->l:[J

    .line 226
    .line 227
    iget-object v0, v0, Lbe/p;->L:Lorg/json/JSONObject;

    .line 228
    .line 229
    new-instance v7, Lbe/j;

    .line 230
    .line 231
    const/16 v20, 0x0

    .line 232
    .line 233
    const-wide/16 v21, 0x0

    .line 234
    .line 235
    const/16 v17, 0x0

    .line 236
    .line 237
    const/16 v18, 0x0

    .line 238
    .line 239
    const/16 v19, 0x0

    .line 240
    .line 241
    move-object/from16 v16, v0

    .line 242
    .line 243
    invoke-direct/range {v7 .. v22}, Lbe/j;-><init>(Lcom/google/android/gms/cast/MediaInfo;Lbe/m;Ljava/lang/Boolean;JD[JLorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 244
    .line 245
    .line 246
    new-instance v0, Lbe/q;

    .line 247
    .line 248
    invoke-direct {v0, v7, v6}, Lbe/q;-><init>(Lbe/j;Lorg/json/JSONObject;)V

    .line 249
    .line 250
    .line 251
    move-object v6, v0

    .line 252
    goto :goto_2

    .line 253
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 254
    .line 255
    const-string v1, "playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX"

    .line 256
    .line 257
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    throw v0

    .line 261
    :cond_9
    :goto_2
    if-eqz v6, :cond_a

    .line 262
    .line 263
    iget-object v0, v2, Lde/h;->g:LVe/l;

    .line 264
    .line 265
    invoke-virtual {v0, v6}, LVe/l;->b(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    goto :goto_3

    .line 269
    :cond_a
    iget-object v0, v2, Lde/h;->g:LVe/l;

    .line 270
    .line 271
    new-instance v3, Lge/p;

    .line 272
    .line 273
    invoke-direct {v3}, Ljava/lang/Exception;-><init>()V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0, v3}, LVe/l;->a(Ljava/lang/Exception;)V

    .line 277
    .line 278
    .line 279
    :goto_3
    iget-object v0, v2, Lde/h;->g:LVe/l;

    .line 280
    .line 281
    iget-object v0, v0, LVe/l;->a:LVe/F;

    .line 282
    .line 283
    :goto_4
    new-instance v2, LZ3/h;

    .line 284
    .line 285
    invoke-direct {v2, v1}, LZ3/h;-><init>(Lcom/google/android/gms/internal/cast/d0;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    .line 290
    .line 291
    sget-object v3, LVe/m;->a:LVe/E;

    .line 292
    .line 293
    invoke-virtual {v0, v3, v2}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 294
    .line 295
    .line 296
    new-instance v2, Lcom/google/android/gms/internal/cast/b7;

    .line 297
    .line 298
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/cast/b7;-><init>(Lcom/google/android/gms/internal/cast/d0;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v0, v2}, LVe/F;->d(LVe/f;)LVe/F;

    .line 302
    .line 303
    .line 304
    iget-object v0, v1, Lcom/google/android/gms/internal/cast/d0;->c:Lcom/google/android/gms/internal/cast/s0;

    .line 305
    .line 306
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    iget-object v1, v1, Lcom/google/android/gms/internal/cast/d0;->d:LOa/j;

    .line 310
    .line 311
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    const-wide/16 v2, 0x4e20

    .line 315
    .line 316
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 317
    .line 318
    .line 319
    return-void

    .line 320
    :cond_b
    :goto_5
    new-array v0, v7, [Ljava/lang/Object;

    .line 321
    .line 322
    const-string v1, "No need to prepare transfer when there is no media session"

    .line 323
    .line 324
    invoke-virtual {v4, v1, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v5, v6}, LT1/c$a;->a(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    return-void
.end method
