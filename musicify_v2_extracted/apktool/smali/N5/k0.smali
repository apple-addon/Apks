.class public final synthetic LN5/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:LN5/j0$b;

.field public final synthetic b:LN5/j0;


# direct methods
.method public synthetic constructor <init>(LN5/j0$b;LN5/j0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN5/k0;->a:LN5/j0$b;

    .line 5
    .line 6
    iput-object p2, p0, LN5/k0;->b:LN5/j0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LN5/k0;->a:LN5/j0$b;

    .line 2
    .line 3
    instance-of v1, v0, LN5/j0$b$b;

    .line 4
    .line 5
    iget-object p0, p0, LN5/k0;->b:LN5/j0;

    .line 6
    .line 7
    iget-object v2, p0, LN5/j0;->a:LU5/z;

    .line 8
    .line 9
    iget-object v3, p0, LN5/j0;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v4, p0, LN5/j0;->j:LU5/A;

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    if-eqz v1, :cond_9

    .line 16
    .line 17
    check-cast v0, LN5/j0$b$b;

    .line 18
    .line 19
    iget-object v0, v0, LN5/j0$b$b;->a:Landroidx/work/c$a;

    .line 20
    .line 21
    invoke-interface {v4, v3}, LU5/A;->h(Ljava/lang/String;)LM5/C$b;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v7, p0, LN5/j0;->i:Landroidx/work/impl/WorkDatabase;

    .line 26
    .line 27
    invoke-virtual {v7}, Landroidx/work/impl/WorkDatabase;->f()LU5/w;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    invoke-interface {v7, v3}, LU5/w;->a(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object v7, LM5/C$b;->RUNNING:LM5/C$b;

    .line 38
    .line 39
    if-ne v1, v7, :cond_8

    .line 40
    .line 41
    instance-of v1, v0, Landroidx/work/c$a$c;

    .line 42
    .line 43
    if-eqz v1, :cond_4

    .line 44
    .line 45
    sget v1, LN5/p0;->a:I

    .line 46
    .line 47
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, LU5/z;->c()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, LN5/j0;->c()V

    .line 61
    .line 62
    .line 63
    :cond_1
    :goto_0
    move v5, v6

    .line 64
    goto/16 :goto_2

    .line 65
    .line 66
    :cond_2
    sget-object v1, LM5/C$b;->SUCCEEDED:LM5/C$b;

    .line 67
    .line 68
    invoke-interface {v4, v1, v3}, LU5/A;->o(LM5/C$b;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    const-string v1, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success"

    .line 72
    .line 73
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast v0, Landroidx/work/c$a$c;

    .line 77
    .line 78
    iget-object v0, v0, Landroidx/work/c$a$c;->a:Landroidx/work/b;

    .line 79
    .line 80
    const-string v1, "getOutputData(...)"

    .line 81
    .line 82
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v4, v3, v0}, LU5/A;->u(Ljava/lang/String;Landroidx/work/b;)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, LN5/j0;->g:LC4/f;

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    iget-object p0, p0, LN5/j0;->k:LU5/b;

    .line 98
    .line 99
    invoke-interface {p0, v3}, LU5/b;->a(Ljava/lang/String;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_1

    .line 112
    .line 113
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    check-cast v3, Ljava/lang/String;

    .line 118
    .line 119
    invoke-interface {v4, v3}, LU5/A;->h(Ljava/lang/String;)LM5/C$b;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    sget-object v7, LM5/C$b;->BLOCKED:LM5/C$b;

    .line 124
    .line 125
    if-ne v5, v7, :cond_3

    .line 126
    .line 127
    invoke-interface {p0, v3}, LU5/b;->b(Ljava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-eqz v5, :cond_3

    .line 132
    .line 133
    sget v5, LN5/p0;->a:I

    .line 134
    .line 135
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    sget-object v5, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 143
    .line 144
    invoke-interface {v4, v5, v3}, LU5/A;->o(LM5/C$b;Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    invoke-interface {v4, v0, v1, v3}, LU5/A;->t(JLjava/lang/String;)V

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_4
    instance-of v1, v0, Landroidx/work/c$a$b;

    .line 152
    .line 153
    if-eqz v1, :cond_5

    .line 154
    .line 155
    sget v0, LN5/p0;->a:I

    .line 156
    .line 157
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    const/16 v0, -0x100

    .line 165
    .line 166
    invoke-virtual {p0, v0}, LN5/j0;->b(I)V

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_5
    sget v1, LN5/p0;->a:I

    .line 171
    .line 172
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2}, LU5/z;->c()Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_6

    .line 184
    .line 185
    invoke-virtual {p0}, LN5/j0;->c()V

    .line 186
    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_6
    if-nez v0, :cond_7

    .line 190
    .line 191
    new-instance v0, Landroidx/work/c$a$a;

    .line 192
    .line 193
    invoke-direct {v0}, Landroidx/work/c$a$a;-><init>()V

    .line 194
    .line 195
    .line 196
    :cond_7
    invoke-virtual {p0, v0}, LN5/j0;->d(Landroidx/work/c$a;)V

    .line 197
    .line 198
    .line 199
    goto/16 :goto_0

    .line 200
    .line 201
    :cond_8
    invoke-virtual {v1}, LM5/C$b;->a()Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-nez v0, :cond_1

    .line 206
    .line 207
    const/16 v0, -0x200

    .line 208
    .line 209
    invoke-virtual {p0, v0}, LN5/j0;->b(I)V

    .line 210
    .line 211
    .line 212
    :goto_2
    move v6, v5

    .line 213
    goto :goto_3

    .line 214
    :cond_9
    instance-of v1, v0, LN5/j0$b$a;

    .line 215
    .line 216
    if-eqz v1, :cond_a

    .line 217
    .line 218
    check-cast v0, LN5/j0$b$a;

    .line 219
    .line 220
    iget-object v0, v0, LN5/j0$b$a;->a:Landroidx/work/c$a;

    .line 221
    .line 222
    invoke-virtual {p0, v0}, LN5/j0;->d(Landroidx/work/c$a;)V

    .line 223
    .line 224
    .line 225
    goto :goto_3

    .line 226
    :cond_a
    instance-of v1, v0, LN5/j0$b$c;

    .line 227
    .line 228
    if-eqz v1, :cond_d

    .line 229
    .line 230
    check-cast v0, LN5/j0$b$c;

    .line 231
    .line 232
    iget v0, v0, LN5/j0$b$c;->a:I

    .line 233
    .line 234
    iget-object v1, v2, LU5/z;->y:Ljava/lang/Boolean;

    .line 235
    .line 236
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 237
    .line 238
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    if-eqz v1, :cond_b

    .line 243
    .line 244
    sget v1, LN5/p0;->a:I

    .line 245
    .line 246
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, v0}, LN5/j0;->b(I)V

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_b
    invoke-interface {v4, v3}, LU5/A;->h(Ljava/lang/String;)LM5/C$b;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    if-eqz p0, :cond_c

    .line 262
    .line 263
    invoke-virtual {p0}, LM5/C$b;->a()Z

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    if-nez v1, :cond_c

    .line 268
    .line 269
    sget v1, LN5/p0;->a:I

    .line 270
    .line 271
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 279
    .line 280
    .line 281
    sget-object p0, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 282
    .line 283
    invoke-interface {v4, p0, v3}, LU5/A;->o(LM5/C$b;Ljava/lang/String;)I

    .line 284
    .line 285
    .line 286
    invoke-interface {v4, v3, v0}, LU5/A;->setStopReason(Ljava/lang/String;I)V

    .line 287
    .line 288
    .line 289
    const-wide/16 v0, -0x1

    .line 290
    .line 291
    invoke-interface {v4, v0, v1, v3}, LU5/A;->c(JLjava/lang/String;)I

    .line 292
    .line 293
    .line 294
    goto :goto_2

    .line 295
    :cond_c
    sget v0, LN5/p0;->a:I

    .line 296
    .line 297
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    .line 306
    .line 307
    goto/16 :goto_0

    .line 308
    .line 309
    :goto_3
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    return-object p0

    .line 314
    :cond_d
    new-instance p0, Lai/n;

    .line 315
    .line 316
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 317
    .line 318
    .line 319
    throw p0
.end method
