.class public final LPj/c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPj/j;
.implements LNj/W0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LPj/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LPj/j<",
        "TE;>;",
        "LNj/W0;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:LNj/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/l<",
            "-",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LPj/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/c<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LPj/c;)V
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
    iput-object p1, p0, LPj/c$a;->c:LPj/c;

    .line 5
    .line 6
    sget-object p1, LPj/g;->p:LUj/y;

    .line 7
    .line 8
    iput-object p1, p0, LPj/c$a;->a:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lgi/c;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, LPj/c$a;->a:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, LPj/g;->p:LUj/y;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    sget-object v1, LPj/g;->l:LUj/y;

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_6

    .line 13
    .line 14
    :cond_0
    sget-object v0, LPj/c;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 15
    .line 16
    iget-object v6, p0, LPj/c$a;->c:LPj/c;

    .line 17
    .line 18
    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, LPj/m;

    .line 23
    .line 24
    :goto_0
    invoke-virtual {v6}, LPj/c;->u()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    sget-object v0, LPj/g;->l:LUj/y;

    .line 31
    .line 32
    iput-object v0, p0, LPj/c$a;->a:Ljava/lang/Object;

    .line 33
    .line 34
    invoke-virtual {v6}, LPj/c;->n()Ljava/lang/Throwable;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    goto/16 :goto_6

    .line 42
    .line 43
    :cond_1
    sget v1, LUj/x;->a:I

    .line 44
    .line 45
    throw v0

    .line 46
    :cond_2
    sget-object v1, LPj/c;->c:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 47
    .line 48
    invoke-virtual {v1, v6}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    sget v1, LPj/g;->b:I

    .line 53
    .line 54
    int-to-long v7, v1

    .line 55
    div-long v9, v3, v7

    .line 56
    .line 57
    rem-long v7, v3, v7

    .line 58
    .line 59
    long-to-int v8, v7

    .line 60
    iget-wide v11, v0, LUj/v;->c:J

    .line 61
    .line 62
    cmp-long v1, v11, v9

    .line 63
    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    invoke-virtual {v6, v9, v10, v0}, LPj/c;->m(JLPj/m;)LPj/m;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-nez v1, :cond_4

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move-object v1, v0

    .line 74
    :cond_4
    const/4 v11, 0x0

    .line 75
    move-object v7, v1

    .line 76
    move-wide v9, v3

    .line 77
    invoke-virtual/range {v6 .. v11}, LPj/c;->M(LPj/m;IJLjava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sget-object v7, LPj/g;->m:LUj/y;

    .line 82
    .line 83
    if-eq v0, v7, :cond_13

    .line 84
    .line 85
    sget-object v9, LPj/g;->o:LUj/y;

    .line 86
    .line 87
    if-ne v0, v9, :cond_6

    .line 88
    .line 89
    invoke-virtual {v6}, LPj/c;->q()J

    .line 90
    .line 91
    .line 92
    move-result-wide v7

    .line 93
    cmp-long v0, v3, v7

    .line 94
    .line 95
    if-gez v0, :cond_5

    .line 96
    .line 97
    invoke-virtual {v1}, LUj/c;->b()V

    .line 98
    .line 99
    .line 100
    :cond_5
    move-object v0, v1

    .line 101
    goto :goto_0

    .line 102
    :cond_6
    sget-object v10, LPj/g;->n:LUj/y;

    .line 103
    .line 104
    if-ne v0, v10, :cond_12

    .line 105
    .line 106
    iget-object v0, p0, LPj/c$a;->c:LPj/c;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-static {v2}, LBi/e;->g(Lkotlin/coroutines/Continuation;)LNj/l;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    :try_start_0
    iput-object v10, p0, LPj/c$a;->b:LNj/l;

    .line 117
    .line 118
    move-object v5, p0

    .line 119
    move v2, v8

    .line 120
    invoke-virtual/range {v0 .. v5}, LPj/c;->M(LPj/m;IJLjava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    if-ne v8, v7, :cond_7

    .line 125
    .line 126
    invoke-virtual {p0, v1, v2}, LPj/c$a;->c(LUj/v;I)V

    .line 127
    .line 128
    .line 129
    goto/16 :goto_4

    .line 130
    .line 131
    :cond_7
    const/4 v7, 0x0

    .line 132
    if-ne v8, v9, :cond_11

    .line 133
    .line 134
    invoke-virtual {v0}, LPj/c;->q()J

    .line 135
    .line 136
    .line 137
    move-result-wide v8

    .line 138
    cmp-long v2, v3, v8

    .line 139
    .line 140
    if-gez v2, :cond_8

    .line 141
    .line 142
    invoke-virtual {v1}, LUj/c;->b()V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :catchall_0
    move-exception v0

    .line 147
    goto/16 :goto_5

    .line 148
    .line 149
    :cond_8
    :goto_1
    sget-object v1, LPj/c;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 150
    .line 151
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    check-cast v1, LPj/m;

    .line 156
    .line 157
    :cond_9
    :goto_2
    invoke-virtual {v0}, LPj/c;->u()Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_b

    .line 162
    .line 163
    iget-object v0, p0, LPj/c$a;->b:LNj/l;

    .line 164
    .line 165
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    iput-object v7, p0, LPj/c$a;->b:LNj/l;

    .line 169
    .line 170
    sget-object v1, LPj/g;->l:LUj/y;

    .line 171
    .line 172
    iput-object v1, p0, LPj/c$a;->a:Ljava/lang/Object;

    .line 173
    .line 174
    invoke-virtual {v6}, LPj/c;->n()Ljava/lang/Throwable;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    if-nez v1, :cond_a

    .line 179
    .line 180
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 181
    .line 182
    invoke-virtual {v0, v1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_a
    invoke-static {v1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v0, v1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_b
    sget-object v2, LPj/c;->c:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 195
    .line 196
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 197
    .line 198
    .line 199
    move-result-wide v3

    .line 200
    sget v2, LPj/g;->b:I

    .line 201
    .line 202
    int-to-long v8, v2

    .line 203
    div-long v11, v3, v8

    .line 204
    .line 205
    rem-long v8, v3, v8

    .line 206
    .line 207
    long-to-int v2, v8

    .line 208
    iget-wide v8, v1, LUj/v;->c:J

    .line 209
    .line 210
    cmp-long v8, v8, v11

    .line 211
    .line 212
    if-eqz v8, :cond_d

    .line 213
    .line 214
    invoke-virtual {v0, v11, v12, v1}, LPj/c;->m(JLPj/m;)LPj/m;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    if-nez v8, :cond_c

    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_c
    move-object v1, v8

    .line 222
    :cond_d
    move-object v5, p0

    .line 223
    invoke-virtual/range {v0 .. v5}, LPj/c;->M(LPj/m;IJLjava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v8

    .line 227
    sget-object v9, LPj/g;->m:LUj/y;

    .line 228
    .line 229
    if-ne v8, v9, :cond_e

    .line 230
    .line 231
    invoke-virtual {p0, v1, v2}, LPj/c$a;->c(LUj/v;I)V

    .line 232
    .line 233
    .line 234
    goto :goto_4

    .line 235
    :cond_e
    sget-object v2, LPj/g;->o:LUj/y;

    .line 236
    .line 237
    if-ne v8, v2, :cond_f

    .line 238
    .line 239
    invoke-virtual {v0}, LPj/c;->q()J

    .line 240
    .line 241
    .line 242
    move-result-wide v8

    .line 243
    cmp-long v2, v3, v8

    .line 244
    .line 245
    if-gez v2, :cond_9

    .line 246
    .line 247
    invoke-virtual {v1}, LUj/c;->b()V

    .line 248
    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_f
    sget-object v0, LPj/g;->n:LUj/y;

    .line 252
    .line 253
    if-eq v8, v0, :cond_10

    .line 254
    .line 255
    invoke-virtual {v1}, LUj/c;->b()V

    .line 256
    .line 257
    .line 258
    iput-object v8, p0, LPj/c$a;->a:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v7, p0, LPj/c$a;->b:LNj/l;

    .line 261
    .line 262
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 263
    .line 264
    :goto_3
    invoke-virtual {v10, v0, v7}, LNj/l;->E(Ljava/lang/Object;Loi/q;)V

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 269
    .line 270
    const-string v1, "unexpected"

    .line 271
    .line 272
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    throw v0

    .line 276
    :cond_11
    invoke-virtual {v1}, LUj/c;->b()V

    .line 277
    .line 278
    .line 279
    iput-object v8, p0, LPj/c$a;->a:Ljava/lang/Object;

    .line 280
    .line 281
    iput-object v7, p0, LPj/c$a;->b:LNj/l;

    .line 282
    .line 283
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 284
    .line 285
    goto :goto_3

    .line 286
    :goto_4
    invoke-virtual {v10}, LNj/l;->r()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 291
    .line 292
    return-object v0

    .line 293
    :goto_5
    invoke-virtual {v10}, LNj/l;->A()V

    .line 294
    .line 295
    .line 296
    throw v0

    .line 297
    :cond_12
    invoke-virtual {v1}, LUj/c;->b()V

    .line 298
    .line 299
    .line 300
    iput-object v0, p0, LPj/c$a;->a:Ljava/lang/Object;

    .line 301
    .line 302
    :goto_6
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    return-object v0

    .line 307
    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 308
    .line 309
    const-string v1, "unreachable"

    .line 310
    .line 311
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    throw v0
.end method

.method public final c(LUj/v;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LUj/v<",
            "*>;I)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LPj/c$a;->b:LNj/l;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LNj/l;->c(LUj/v;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final next()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LPj/c$a;->a:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, LPj/g;->p:LUj/y;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iput-object v1, p0, LPj/c$a;->a:Ljava/lang/Object;

    .line 8
    .line 9
    sget-object v1, LPj/g;->l:LUj/y;

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, LPj/c;->b:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 15
    .line 16
    iget-object p0, p0, LPj/c$a;->c:LPj/c;

    .line 17
    .line 18
    invoke-virtual {p0}, LPj/c;->o()Ljava/lang/Throwable;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget v0, LUj/x;->a:I

    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v0, "`hasNext()` has not been invoked"

    .line 28
    .line 29
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0
.end method
