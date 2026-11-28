.class public final LRe/o1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/G;

.field public final synthetic b:LRe/k4;

.field public final synthetic c:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;LRe/G;LRe/k4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/o1;->a:LRe/G;

    .line 5
    .line 6
    iput-object p3, p0, LRe/o1;->b:LRe/k4;

    .line 7
    .line 8
    iput-object p1, p0, LRe/o1;->c:LRe/V0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget-object v0, p0, LRe/o1;->c:LRe/V0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LRe/o1;->a:LRe/G;

    .line 7
    .line 8
    iget-object v2, v1, LRe/G;->a:Ljava/lang/String;

    .line 9
    .line 10
    const-string v3, "_cmp"

    .line 11
    .line 12
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget-object v3, v0, LRe/V0;->f:LRe/c4;

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    iget-object v2, v1, LRe/G;->b:LRe/F;

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    iget-object v2, v2, LRe/F;->a:Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/os/BaseBundle;->size()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string v4, "_cis"

    .line 34
    .line 35
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-string v4, "referrer broadcast"

    .line 40
    .line 41
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-nez v4, :cond_1

    .line 46
    .line 47
    const-string v4, "referrer API"

    .line 48
    .line 49
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    :cond_1
    invoke-virtual {v3}, LRe/c4;->j()LRe/m0;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v1}, LRe/G;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    iget-object v2, v2, LRe/m0;->x:LRe/o0;

    .line 64
    .line 65
    const-string v5, "Event has been filtered "

    .line 66
    .line 67
    invoke-virtual {v2, v4, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    new-instance v6, LRe/G;

    .line 71
    .line 72
    iget-object v9, v1, LRe/G;->c:Ljava/lang/String;

    .line 73
    .line 74
    iget-wide v10, v1, LRe/G;->d:J

    .line 75
    .line 76
    const-string v7, "_cmpx"

    .line 77
    .line 78
    iget-object v8, v1, LRe/G;->b:LRe/F;

    .line 79
    .line 80
    invoke-direct/range {v6 .. v11}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 81
    .line 82
    .line 83
    move-object v1, v6

    .line 84
    :cond_2
    :goto_0
    iget-object v2, v1, LRe/G;->a:Ljava/lang/String;

    .line 85
    .line 86
    iget-object v4, v3, LRe/c4;->a:LRe/G0;

    .line 87
    .line 88
    iget-object v5, v3, LRe/c4;->g:LRe/j4;

    .line 89
    .line 90
    invoke-static {v4}, LRe/c4;->t(LRe/Y3;)V

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, LRe/o1;->b:LRe/k4;

    .line 94
    .line 95
    iget-object v6, p0, LRe/k4;->a:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-eqz v7, :cond_3

    .line 102
    .line 103
    goto/16 :goto_6

    .line 104
    .line 105
    :cond_3
    iget-object v4, v4, LRe/G0;->h:LF/a;

    .line 106
    .line 107
    invoke-virtual {v4, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Lcom/google/android/gms/internal/measurement/t1;

    .line 112
    .line 113
    if-nez v4, :cond_4

    .line 114
    .line 115
    goto/16 :goto_6

    .line 116
    .line 117
    :cond_4
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t1;->t()I

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_b

    .line 122
    .line 123
    invoke-virtual {v3}, LRe/c4;->j()LRe/m0;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    .line 128
    .line 129
    const-string v6, "EES config found for"

    .line 130
    .line 131
    iget-object v7, p0, LRe/k4;->a:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {v4, v7, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object v4, v3, LRe/c4;->a:LRe/G0;

    .line 137
    .line 138
    invoke-static {v4}, LRe/c4;->t(LRe/Y3;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-eqz v6, :cond_5

    .line 146
    .line 147
    const/4 v4, 0x0

    .line 148
    goto :goto_1

    .line 149
    :cond_5
    iget-object v4, v4, LRe/G0;->k:LRe/J0;

    .line 150
    .line 151
    invoke-virtual {v4, v7}, LF/w;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    check-cast v4, Lcom/google/android/gms/internal/measurement/A;

    .line 156
    .line 157
    :goto_1
    if-nez v4, :cond_6

    .line 158
    .line 159
    invoke-virtual {v3}, LRe/c4;->j()LRe/m0;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    const-string v3, "EES not loaded for"

    .line 164
    .line 165
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 166
    .line 167
    invoke-virtual {v2, v7, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v1, p0}, LRe/V0;->O3(LRe/G;LRe/k4;)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_6
    :try_start_0
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 175
    .line 176
    .line 177
    iget-object v6, v1, LRe/G;->b:LRe/F;

    .line 178
    .line 179
    invoke-virtual {v6}, LRe/F;->b0()Landroid/os/Bundle;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    const/4 v7, 0x1

    .line 184
    invoke-static {v6, v7}, LRe/j4;->C(Landroid/os/Bundle;Z)Ljava/util/HashMap;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    sget-object v7, LRe/D1;->d:[Ljava/lang/String;

    .line 189
    .line 190
    sget-object v8, LRe/D1;->b:[Ljava/lang/String;

    .line 191
    .line 192
    invoke-static {v2, v7, v8}, LP0/o;->q(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    if-nez v7, :cond_7

    .line 197
    .line 198
    move-object v7, v2

    .line 199
    :cond_7
    new-instance v8, Lcom/google/android/gms/internal/measurement/e;

    .line 200
    .line 201
    iget-wide v9, v1, LRe/G;->d:J

    .line 202
    .line 203
    invoke-direct {v8, v7, v9, v10, v6}, Lcom/google/android/gms/internal/measurement/e;-><init>(Ljava/lang/String;JLjava/util/HashMap;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v4, v8}, Lcom/google/android/gms/internal/measurement/A;->b(Lcom/google/android/gms/internal/measurement/e;)Z

    .line 207
    .line 208
    .line 209
    move-result v6
    :try_end_0
    .catch Lcom/google/android/gms/internal/measurement/Y; {:try_start_0 .. :try_end_0} :catch_0

    .line 210
    goto :goto_2

    .line 211
    :catch_0
    invoke-virtual {v3}, LRe/c4;->j()LRe/m0;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    const-string v7, "EES error. appId, eventName"

    .line 216
    .line 217
    iget-object v8, p0, LRe/k4;->b:Ljava/lang/String;

    .line 218
    .line 219
    iget-object v6, v6, LRe/m0;->f:LRe/o0;

    .line 220
    .line 221
    invoke-virtual {v6, v7, v8, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    const/4 v6, 0x0

    .line 225
    :goto_2
    if-nez v6, :cond_8

    .line 226
    .line 227
    invoke-virtual {v3}, LRe/c4;->j()LRe/m0;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    iget-object v3, v3, LRe/m0;->H:LRe/o0;

    .line 232
    .line 233
    const-string v4, "EES was not applied to event"

    .line 234
    .line 235
    invoke-virtual {v3, v2, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, v1, p0}, LRe/V0;->O3(LRe/G;LRe/k4;)V

    .line 239
    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_8
    iget-object v6, v4, Lcom/google/android/gms/internal/measurement/A;->c:Lcom/google/android/gms/internal/measurement/d;

    .line 243
    .line 244
    iget-object v7, v6, Lcom/google/android/gms/internal/measurement/d;->b:Lcom/google/android/gms/internal/measurement/e;

    .line 245
    .line 246
    iget-object v6, v6, Lcom/google/android/gms/internal/measurement/d;->a:Lcom/google/android/gms/internal/measurement/e;

    .line 247
    .line 248
    invoke-virtual {v7, v6}, Lcom/google/android/gms/internal/measurement/e;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    iget-object v7, v4, Lcom/google/android/gms/internal/measurement/A;->c:Lcom/google/android/gms/internal/measurement/d;

    .line 253
    .line 254
    if-nez v6, :cond_9

    .line 255
    .line 256
    invoke-virtual {v3}, LRe/c4;->j()LRe/m0;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    const-string v6, "EES edited event"

    .line 261
    .line 262
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 263
    .line 264
    invoke-virtual {v1, v2, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 268
    .line 269
    .line 270
    iget-object v1, v7, Lcom/google/android/gms/internal/measurement/d;->b:Lcom/google/android/gms/internal/measurement/e;

    .line 271
    .line 272
    invoke-static {v1}, LRe/j4;->r(Lcom/google/android/gms/internal/measurement/e;)LRe/G;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-virtual {v0, v1, p0}, LRe/V0;->O3(LRe/G;LRe/k4;)V

    .line 277
    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_9
    invoke-virtual {v0, v1, p0}, LRe/V0;->O3(LRe/G;LRe/k4;)V

    .line 281
    .line 282
    .line 283
    :goto_3
    iget-object v1, v4, Lcom/google/android/gms/internal/measurement/A;->c:Lcom/google/android/gms/internal/measurement/d;

    .line 284
    .line 285
    iget-object v1, v1, Lcom/google/android/gms/internal/measurement/d;->c:Ljava/util/ArrayList;

    .line 286
    .line 287
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    if-nez v1, :cond_a

    .line 292
    .line 293
    iget-object v1, v7, Lcom/google/android/gms/internal/measurement/d;->c:Ljava/util/ArrayList;

    .line 294
    .line 295
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    if-eqz v2, :cond_a

    .line 304
    .line 305
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    check-cast v2, Lcom/google/android/gms/internal/measurement/e;

    .line 310
    .line 311
    invoke-virtual {v3}, LRe/c4;->j()LRe/m0;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    iget-object v6, v2, Lcom/google/android/gms/internal/measurement/e;->a:Ljava/lang/String;

    .line 316
    .line 317
    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    .line 318
    .line 319
    const-string v7, "EES logging created event"

    .line 320
    .line 321
    invoke-virtual {v4, v6, v7}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 325
    .line 326
    .line 327
    invoke-static {v2}, LRe/j4;->r(Lcom/google/android/gms/internal/measurement/e;)LRe/G;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    invoke-virtual {v0, v2, p0}, LRe/V0;->O3(LRe/G;LRe/k4;)V

    .line 332
    .line 333
    .line 334
    goto :goto_4

    .line 335
    :cond_a
    :goto_5
    return-void

    .line 336
    :cond_b
    :goto_6
    invoke-virtual {v0, v1, p0}, LRe/V0;->O3(LRe/G;LRe/k4;)V

    .line 337
    .line 338
    .line 339
    return-void
.end method
