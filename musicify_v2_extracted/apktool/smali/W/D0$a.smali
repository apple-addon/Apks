.class public final LW/D0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/f0$b;
.implements LW/E0;
.implements LW/f0$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW/D0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW/D0$a$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:LAd/c;

.field public final c:LW/I0;

.field public final d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LW/f0$c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public e:LO1/a;

.field public f:Lm1/M0$b;

.field public g:Lm1/M0$a;

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Ljava/lang/Object;

.field public l:Z

.field public m:LW/D0$a$a;

.field public n:Z

.field public o:J

.field public p:J

.field public q:J

.field public r:Z

.field public final synthetic s:LW/D0;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(LW/D0;ILAd/c;LW/I0;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LAd/c;",
            "LW/I0;",
            "Loi/l<",
            "-",
            "LW/f0$c;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LW/D0$a;->s:LW/D0;

    .line 3
    iput p2, p0, LW/D0$a;->a:I

    .line 4
    iput-object p3, p0, LW/D0$a;->b:LAd/c;

    .line 5
    iput-object p4, p0, LW/D0$a;->c:LW/I0;

    .line 6
    iput-object p5, p0, LW/D0$a;->d:Loi/l;

    .line 7
    invoke-static {}, LHj/e;->a()J

    move-result-wide p1

    .line 8
    iput-wide p1, p0, LW/D0$a;->q:J

    return-void
.end method


# virtual methods
.method public final a(I)J
    .locals 0

    .line 1
    iget-object p0, p0, LW/D0$a;->f:Lm1/M0$b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lm1/M0$b;->a(I)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0

    .line 10
    :cond_0
    const-wide/16 p0, 0x0

    .line 11
    .line 12
    return-wide p0
.end method

.method public final b()I
    .locals 0

    .line 1
    iget-object p0, p0, LW/D0$a;->f:Lm1/M0$b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lm1/M0$b;->b()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LW/D0$a;->n:Z

    .line 3
    .line 4
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LW/D0$a;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LW/D0$a;->i:Z

    .line 7
    .line 8
    invoke-virtual {p0}, LW/D0$a;->e()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final d(LW/F0;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LW/D0$a;->s:LW/D0;

    .line 2
    .line 3
    iget-boolean v0, v0, LW/D0;->d:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    iget-boolean v0, p0, LW/D0$a;->n:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const-string v0, "compose:lazy:prefetch:execute:urgent"

    .line 14
    .line 15
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :try_start_0
    invoke-virtual {p0, p1}, LW/D0$a;->f(LW/F0;)Z

    .line 19
    .line 20
    .line 21
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p0

    .line 27
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-virtual {p0, p1}, LW/D0$a;->f(LW/F0;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    :goto_0
    const-string p1, "compose:lazy:prefetch:execute:item"

    .line 36
    .line 37
    const-wide/16 v0, -0x1

    .line 38
    .line 39
    invoke-static {p1, v0, v1}, Landroid/os/Trace;->setCounter(Ljava/lang/String;J)V

    .line 40
    .line 41
    .line 42
    return p0
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, LW/D0$a;->g:Lm1/M0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lm1/M0$a;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LW/D0$a;->g:Lm1/M0$a;

    .line 10
    .line 11
    iget-object v1, p0, LW/D0$a;->f:Lm1/M0$b;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v1}, Lm1/M0$b;->dispose()V

    .line 16
    .line 17
    .line 18
    :cond_1
    iput-object v0, p0, LW/D0$a;->f:Lm1/M0$b;

    .line 19
    .line 20
    iput-object v0, p0, LW/D0$a;->m:LW/D0$a$a;

    .line 21
    .line 22
    return-void
.end method

.method public final f(LW/F0;)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget v2, v0, LW/D0$a;->a:I

    .line 5
    .line 6
    int-to-long v3, v2

    .line 7
    const-string v5, "compose:lazy:prefetch:execute:item"

    .line 8
    .line 9
    invoke-static {v5, v3, v4}, Landroid/os/Trace;->setCounter(Ljava/lang/String;J)V

    .line 10
    .line 11
    .line 12
    iget-object v6, v0, LW/D0$a;->s:LW/D0;

    .line 13
    .line 14
    iget-object v6, v6, LW/D0;->a:LW/H;

    .line 15
    .line 16
    iget-object v6, v6, LW/H;->b:LF7/f;

    .line 17
    .line 18
    invoke-virtual {v6}, LF7/f;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    check-cast v6, LW/L;

    .line 23
    .line 24
    iget-boolean v7, v0, LW/D0$a;->i:Z

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    if-nez v7, :cond_1e

    .line 28
    .line 29
    invoke-interface {v6}, LW/L;->getItemCount()I

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-ltz v2, :cond_1e

    .line 34
    .line 35
    if-ge v2, v7, :cond_1e

    .line 36
    .line 37
    invoke-interface {v6, v2}, LW/L;->f(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    iget-object v9, v0, LW/D0$a;->k:Ljava/lang/Object;

    .line 42
    .line 43
    if-eqz v9, :cond_0

    .line 44
    .line 45
    invoke-virtual {v7, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    if-nez v9, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0}, LW/D0$a;->e()V

    .line 52
    .line 53
    .line 54
    return v8

    .line 55
    :cond_0
    invoke-interface {v6, v2}, LW/L;->d(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    iget-object v6, v0, LW/D0$a;->b:LAd/c;

    .line 60
    .line 61
    iget-object v9, v6, LAd/c;->d:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v9, LW/b;

    .line 64
    .line 65
    iget-object v10, v6, LAd/c;->c:Ljava/lang/Object;

    .line 66
    .line 67
    if-ne v10, v2, :cond_1

    .line 68
    .line 69
    if-eqz v9, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    iget-object v9, v6, LAd/c;->b:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v9, LF/K;

    .line 75
    .line 76
    invoke-virtual {v9, v2}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    if-nez v10, :cond_2

    .line 81
    .line 82
    new-instance v10, LW/b;

    .line 83
    .line 84
    invoke-direct {v10}, LW/b;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v9, v2, v10}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    move-object v9, v10

    .line 91
    check-cast v9, LW/b;

    .line 92
    .line 93
    iput-object v2, v6, LAd/c;->c:Ljava/lang/Object;

    .line 94
    .line 95
    iput-object v9, v6, LAd/c;->d:Ljava/lang/Object;

    .line 96
    .line 97
    :goto_0
    invoke-virtual {v0}, LW/D0$a;->g()Z

    .line 98
    .line 99
    .line 100
    invoke-interface/range {p1 .. p1}, LW/F0;->a()J

    .line 101
    .line 102
    .line 103
    move-result-wide v10

    .line 104
    iput-wide v10, v0, LW/D0$a;->o:J

    .line 105
    .line 106
    invoke-static {}, LHj/e;->a()J

    .line 107
    .line 108
    .line 109
    move-result-wide v12

    .line 110
    iput-wide v12, v0, LW/D0$a;->q:J

    .line 111
    .line 112
    const-wide/16 v12, 0x0

    .line 113
    .line 114
    iput-wide v12, v0, LW/D0$a;->p:J

    .line 115
    .line 116
    const-string v6, "compose:lazy:prefetch:available_time_nanos"

    .line 117
    .line 118
    invoke-static {v6, v10, v11}, Landroid/os/Trace;->setCounter(Ljava/lang/String;J)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, LW/D0$a;->g()Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-nez v6, :cond_4

    .line 126
    .line 127
    iget-wide v10, v0, LW/D0$a;->o:J

    .line 128
    .line 129
    iget-wide v14, v9, LW/b;->a:J

    .line 130
    .line 131
    move-wide/from16 v16, v12

    .line 132
    .line 133
    iget-wide v12, v9, LW/b;->b:J

    .line 134
    .line 135
    add-long/2addr v14, v12

    .line 136
    invoke-virtual {v0, v10, v11, v14, v15}, LW/D0$a;->k(JJ)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-eqz v6, :cond_3

    .line 141
    .line 142
    const-string v6, "compose:lazy:prefetch:compose"

    .line 143
    .line 144
    invoke-static {v6}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    :try_start_0
    invoke-virtual {v0, v7, v2, v9}, LW/D0$a;->i(Ljava/lang/Object;Ljava/lang/Object;LW/b;)V

    .line 148
    .line 149
    .line 150
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 151
    .line 152
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :catchall_0
    move-exception v0

    .line 157
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 158
    .line 159
    .line 160
    throw v0

    .line 161
    :cond_3
    :goto_1
    invoke-virtual {v0}, LW/D0$a;->g()Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-nez v2, :cond_5

    .line 166
    .line 167
    goto/16 :goto_b

    .line 168
    .line 169
    :cond_4
    move-wide/from16 v16, v12

    .line 170
    .line 171
    :cond_5
    iget-object v2, v0, LW/D0$a;->g:Lm1/M0$a;

    .line 172
    .line 173
    const/4 v6, 0x0

    .line 174
    if-eqz v2, :cond_7

    .line 175
    .line 176
    iget-wide v10, v0, LW/D0$a;->o:J

    .line 177
    .line 178
    iget-wide v12, v9, LW/b;->c:J

    .line 179
    .line 180
    invoke-virtual {v0, v10, v11, v12, v13}, LW/D0$a;->k(JJ)Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-eqz v2, :cond_16

    .line 185
    .line 186
    const-string v2, "compose:lazy:prefetch:apply"

    .line 187
    .line 188
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    :try_start_1
    iget-object v2, v0, LW/D0$a;->g:Lm1/M0$a;

    .line 192
    .line 193
    if-eqz v2, :cond_6

    .line 194
    .line 195
    invoke-interface {v2}, Lm1/M0$a;->apply()Lm1/M0$b;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    iput-object v2, v0, LW/D0$a;->f:Lm1/M0$b;

    .line 200
    .line 201
    iput-object v6, v0, LW/D0$a;->g:Lm1/M0$a;

    .line 202
    .line 203
    iput-boolean v1, v0, LW/D0$a;->j:Z

    .line 204
    .line 205
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 206
    .line 207
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0}, LW/D0$a;->l()V

    .line 211
    .line 212
    .line 213
    iget-wide v10, v0, LW/D0$a;->p:J

    .line 214
    .line 215
    iget-wide v12, v9, LW/b;->c:J

    .line 216
    .line 217
    invoke-static {v10, v11, v12, v13}, LW/b;->a(JJ)J

    .line 218
    .line 219
    .line 220
    move-result-wide v10

    .line 221
    iput-wide v10, v9, LW/b;->c:J

    .line 222
    .line 223
    goto :goto_3

    .line 224
    :catchall_1
    move-exception v0

    .line 225
    goto :goto_2

    .line 226
    :cond_6
    :try_start_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 227
    .line 228
    const-string v1, "Nothing to apply!"

    .line 229
    .line 230
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 234
    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 235
    .line 236
    .line 237
    throw v0

    .line 238
    :cond_7
    :goto_3
    iget-boolean v2, v0, LW/D0$a;->l:Z

    .line 239
    .line 240
    if-nez v2, :cond_8

    .line 241
    .line 242
    iget-wide v10, v0, LW/D0$a;->o:J

    .line 243
    .line 244
    cmp-long v2, v10, v16

    .line 245
    .line 246
    if-lez v2, :cond_16

    .line 247
    .line 248
    const-string v2, "compose:lazy:prefetch:resolve-nested"

    .line 249
    .line 250
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    :try_start_3
    invoke-virtual {v0}, LW/D0$a;->j()LW/D0$a$a;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    iput-object v2, v0, LW/D0$a;->m:LW/D0$a$a;

    .line 258
    .line 259
    iput-boolean v1, v0, LW/D0$a;->l:Z

    .line 260
    .line 261
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 262
    .line 263
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 264
    .line 265
    .line 266
    goto :goto_4

    .line 267
    :catchall_2
    move-exception v0

    .line 268
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 269
    .line 270
    .line 271
    throw v0

    .line 272
    :cond_8
    :goto_4
    iget-object v2, v0, LW/D0$a;->m:LW/D0$a$a;

    .line 273
    .line 274
    if-eqz v2, :cond_14

    .line 275
    .line 276
    iget v7, v9, LW/b;->e:I

    .line 277
    .line 278
    iget-boolean v10, v0, LW/D0$a;->n:Z

    .line 279
    .line 280
    iget-object v11, v2, LW/D0$a$a;->b:[Ljava/util/List;

    .line 281
    .line 282
    iget v12, v2, LW/D0$a$a;->c:I

    .line 283
    .line 284
    iget-object v13, v2, LW/D0$a$a;->a:Ljava/util/List;

    .line 285
    .line 286
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 287
    .line 288
    .line 289
    move-result v14

    .line 290
    if-lt v12, v14, :cond_9

    .line 291
    .line 292
    goto/16 :goto_a

    .line 293
    .line 294
    :cond_9
    iget-object v12, v2, LW/D0$a$a;->f:LW/D0$a;

    .line 295
    .line 296
    iget-boolean v12, v12, LW/D0$a;->i:Z

    .line 297
    .line 298
    if-eqz v12, :cond_a

    .line 299
    .line 300
    const-string v12, "Should not execute nested prefetch on canceled request"

    .line 301
    .line 302
    invoke-static {v12}, LR/d;->c(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    :cond_a
    const-string v12, "compose:lazy:prefetch:update_nested_prefetch_count"

    .line 306
    .line 307
    invoke-static {v12}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    :try_start_4
    move-object v12, v13

    .line 311
    check-cast v12, Ljava/util/Collection;

    .line 312
    .line 313
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 314
    .line 315
    .line 316
    move-result v12

    .line 317
    move v14, v8

    .line 318
    :goto_5
    if-ge v14, v12, :cond_b

    .line 319
    .line 320
    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v15

    .line 324
    check-cast v15, LW/f0;

    .line 325
    .line 326
    iput v7, v15, LW/f0;->e:I

    .line 327
    .line 328
    add-int/2addr v14, v1

    .line 329
    goto :goto_5

    .line 330
    :cond_b
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 331
    .line 332
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 333
    .line 334
    .line 335
    const-string v7, "compose:lazy:prefetch:nested"

    .line 336
    .line 337
    invoke-static {v7}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    :goto_6
    :try_start_5
    iget v7, v2, LW/D0$a$a;->c:I

    .line 341
    .line 342
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 343
    .line 344
    .line 345
    move-result v12

    .line 346
    if-ge v7, v12, :cond_13

    .line 347
    .line 348
    iget v7, v2, LW/D0$a$a;->c:I

    .line 349
    .line 350
    aget-object v7, v11, v7

    .line 351
    .line 352
    if-nez v7, :cond_e

    .line 353
    .line 354
    invoke-interface/range {p1 .. p1}, LW/F0;->a()J

    .line 355
    .line 356
    .line 357
    move-result-wide v14
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 358
    cmp-long v7, v14, v16

    .line 359
    .line 360
    if-gtz v7, :cond_c

    .line 361
    .line 362
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 363
    .line 364
    .line 365
    return v1

    .line 366
    :cond_c
    :try_start_6
    iget v7, v2, LW/D0$a$a;->c:I

    .line 367
    .line 368
    invoke-interface {v13, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v12

    .line 372
    check-cast v12, LW/f0;

    .line 373
    .line 374
    iget-object v14, v12, LW/f0;->b:Loi/l;

    .line 375
    .line 376
    if-nez v14, :cond_d

    .line 377
    .line 378
    sget-object v12, Lbi/x;->a:Lbi/x;

    .line 379
    .line 380
    goto :goto_7

    .line 381
    :cond_d
    new-instance v15, LW/f0$a;

    .line 382
    .line 383
    iget v6, v12, LW/f0;->e:I

    .line 384
    .line 385
    invoke-direct {v15, v12, v6}, LW/f0$a;-><init>(LW/f0;I)V

    .line 386
    .line 387
    .line 388
    invoke-interface {v14, v15}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    iget-object v6, v15, LW/f0$a;->b:Ljava/util/ArrayList;

    .line 392
    .line 393
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 394
    .line 395
    .line 396
    move-result v14

    .line 397
    iput v14, v12, LW/f0;->g:I

    .line 398
    .line 399
    move-object v12, v6

    .line 400
    :goto_7
    aput-object v12, v11, v7

    .line 401
    .line 402
    :cond_e
    iget v6, v2, LW/D0$a$a;->c:I

    .line 403
    .line 404
    aget-object v6, v11, v6

    .line 405
    .line 406
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 407
    .line 408
    .line 409
    :goto_8
    iget v7, v2, LW/D0$a$a;->d:I

    .line 410
    .line 411
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 412
    .line 413
    .line 414
    move-result v12

    .line 415
    if-ge v7, v12, :cond_12

    .line 416
    .line 417
    iget v7, v2, LW/D0$a$a;->d:I

    .line 418
    .line 419
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v7

    .line 423
    check-cast v7, LW/E0;

    .line 424
    .line 425
    if-eqz v10, :cond_10

    .line 426
    .line 427
    instance-of v12, v7, LW/D0$a;

    .line 428
    .line 429
    if-eqz v12, :cond_f

    .line 430
    .line 431
    move-object v12, v7

    .line 432
    check-cast v12, LW/D0$a;

    .line 433
    .line 434
    goto :goto_9

    .line 435
    :cond_f
    const/4 v12, 0x0

    .line 436
    :goto_9
    if-eqz v12, :cond_10

    .line 437
    .line 438
    iput-boolean v1, v12, LW/D0$a;->n:Z

    .line 439
    .line 440
    :cond_10
    iput-boolean v1, v2, LW/D0$a$a;->e:Z

    .line 441
    .line 442
    move-object/from16 v12, p1

    .line 443
    .line 444
    invoke-interface {v7, v12}, LW/E0;->d(LW/F0;)Z

    .line 445
    .line 446
    .line 447
    move-result v7
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 448
    if-eqz v7, :cond_11

    .line 449
    .line 450
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 451
    .line 452
    .line 453
    return v1

    .line 454
    :cond_11
    :try_start_7
    iget v7, v2, LW/D0$a$a;->d:I

    .line 455
    .line 456
    add-int/2addr v7, v1

    .line 457
    iput v7, v2, LW/D0$a$a;->d:I

    .line 458
    .line 459
    goto :goto_8

    .line 460
    :cond_12
    move-object/from16 v12, p1

    .line 461
    .line 462
    iput v8, v2, LW/D0$a$a;->d:I

    .line 463
    .line 464
    iget v6, v2, LW/D0$a$a;->c:I

    .line 465
    .line 466
    add-int/2addr v6, v1

    .line 467
    iput v6, v2, LW/D0$a$a;->c:I

    .line 468
    .line 469
    const/4 v6, 0x0

    .line 470
    goto/16 :goto_6

    .line 471
    .line 472
    :cond_13
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 473
    .line 474
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 475
    .line 476
    .line 477
    goto :goto_a

    .line 478
    :catchall_3
    move-exception v0

    .line 479
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 480
    .line 481
    .line 482
    throw v0

    .line 483
    :catchall_4
    move-exception v0

    .line 484
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 485
    .line 486
    .line 487
    throw v0

    .line 488
    :cond_14
    :goto_a
    iget-object v2, v0, LW/D0$a;->m:LW/D0$a$a;

    .line 489
    .line 490
    if-eqz v2, :cond_15

    .line 491
    .line 492
    iget-boolean v2, v2, LW/D0$a$a;->e:Z

    .line 493
    .line 494
    if-ne v2, v1, :cond_15

    .line 495
    .line 496
    invoke-virtual {v0}, LW/D0$a;->l()V

    .line 497
    .line 498
    .line 499
    invoke-static {v5, v3, v4}, Landroid/os/Trace;->setCounter(Ljava/lang/String;J)V

    .line 500
    .line 501
    .line 502
    iget-object v2, v0, LW/D0$a;->m:LW/D0$a$a;

    .line 503
    .line 504
    if-eqz v2, :cond_15

    .line 505
    .line 506
    iput-boolean v8, v2, LW/D0$a$a;->e:Z

    .line 507
    .line 508
    :cond_15
    iget-boolean v2, v0, LW/D0$a;->h:Z

    .line 509
    .line 510
    if-nez v2, :cond_17

    .line 511
    .line 512
    iget-object v2, v0, LW/D0$a;->e:LO1/a;

    .line 513
    .line 514
    if-eqz v2, :cond_17

    .line 515
    .line 516
    iget-wide v3, v0, LW/D0$a;->o:J

    .line 517
    .line 518
    iget-wide v5, v9, LW/b;->d:J

    .line 519
    .line 520
    invoke-virtual {v0, v3, v4, v5, v6}, LW/D0$a;->k(JJ)Z

    .line 521
    .line 522
    .line 523
    move-result v3

    .line 524
    if-eqz v3, :cond_16

    .line 525
    .line 526
    const-string v3, "compose:lazy:prefetch:measure"

    .line 527
    .line 528
    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    :try_start_8
    iget-wide v2, v2, LO1/a;->a:J

    .line 532
    .line 533
    invoke-virtual {v0, v2, v3}, LW/D0$a;->h(J)V

    .line 534
    .line 535
    .line 536
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 537
    .line 538
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v0}, LW/D0$a;->l()V

    .line 542
    .line 543
    .line 544
    iget-wide v2, v0, LW/D0$a;->p:J

    .line 545
    .line 546
    iget-wide v4, v9, LW/b;->d:J

    .line 547
    .line 548
    invoke-static {v2, v3, v4, v5}, LW/b;->a(JJ)J

    .line 549
    .line 550
    .line 551
    move-result-wide v2

    .line 552
    iput-wide v2, v9, LW/b;->d:J

    .line 553
    .line 554
    iget-object v2, v0, LW/D0$a;->d:Loi/l;

    .line 555
    .line 556
    if-eqz v2, :cond_17

    .line 557
    .line 558
    invoke-interface {v2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    goto :goto_c

    .line 562
    :catchall_5
    move-exception v0

    .line 563
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 564
    .line 565
    .line 566
    throw v0

    .line 567
    :cond_16
    :goto_b
    return v1

    .line 568
    :cond_17
    :goto_c
    iget-object v2, v0, LW/D0$a;->m:LW/D0$a$a;

    .line 569
    .line 570
    iget-boolean v3, v0, LW/D0$a;->h:Z

    .line 571
    .line 572
    if-eqz v3, :cond_1d

    .line 573
    .line 574
    iget-boolean v0, v0, LW/D0$a;->l:Z

    .line 575
    .line 576
    if-eqz v0, :cond_1d

    .line 577
    .line 578
    if-eqz v2, :cond_1d

    .line 579
    .line 580
    iget-object v0, v2, LW/D0$a$a;->a:Ljava/util/List;

    .line 581
    .line 582
    move-object v2, v0

    .line 583
    check-cast v2, Ljava/util/Collection;

    .line 584
    .line 585
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 586
    .line 587
    .line 588
    move-result v3

    .line 589
    const v4, 0x7fffffff

    .line 590
    .line 591
    .line 592
    move v6, v4

    .line 593
    move v5, v8

    .line 594
    :goto_d
    if-ge v5, v3, :cond_18

    .line 595
    .line 596
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v7

    .line 600
    check-cast v7, LW/f0;

    .line 601
    .line 602
    iget v7, v7, LW/f0;->f:I

    .line 603
    .line 604
    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    .line 605
    .line 606
    .line 607
    move-result v6

    .line 608
    add-int/2addr v5, v1

    .line 609
    goto :goto_d

    .line 610
    :cond_18
    if-ne v6, v4, :cond_19

    .line 611
    .line 612
    move v6, v8

    .line 613
    :cond_19
    iget v3, v9, LW/b;->e:I

    .line 614
    .line 615
    const/4 v5, -0x1

    .line 616
    if-ne v3, v5, :cond_1a

    .line 617
    .line 618
    move v3, v6

    .line 619
    goto :goto_e

    .line 620
    :cond_1a
    mul-int/lit8 v3, v3, 0x3

    .line 621
    .line 622
    add-int/2addr v3, v6

    .line 623
    div-int/lit8 v3, v3, 0x4

    .line 624
    .line 625
    :goto_e
    iput v3, v9, LW/b;->e:I

    .line 626
    .line 627
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 628
    .line 629
    .line 630
    move-result v2

    .line 631
    move v5, v4

    .line 632
    move v3, v8

    .line 633
    :goto_f
    if-ge v3, v2, :cond_1b

    .line 634
    .line 635
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v7

    .line 639
    check-cast v7, LW/f0;

    .line 640
    .line 641
    iget v7, v7, LW/f0;->g:I

    .line 642
    .line 643
    invoke-static {v5, v7}, Ljava/lang/Math;->min(II)I

    .line 644
    .line 645
    .line 646
    move-result v5

    .line 647
    add-int/2addr v3, v1

    .line 648
    goto :goto_f

    .line 649
    :cond_1b
    if-ne v5, v4, :cond_1c

    .line 650
    .line 651
    move v5, v8

    .line 652
    :cond_1c
    if-ge v5, v6, :cond_1d

    .line 653
    .line 654
    move-wide/from16 v0, v16

    .line 655
    .line 656
    iput-wide v0, v9, LW/b;->d:J

    .line 657
    .line 658
    :cond_1d
    return v8

    .line 659
    :cond_1e
    invoke-virtual {v0}, LW/D0$a;->e()V

    .line 660
    .line 661
    .line 662
    return v8
.end method

.method public final g()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LW/D0$a;->j:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    iget-object p0, p0, LW/D0$a;->g:Lm1/M0$a;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, Lm1/M0$a;->a()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-ne p0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_1
    :goto_0
    return v1
.end method

.method public final h(J)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LW/D0$a;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "Callers should check whether the request is still valid before calling performMeasure()"

    .line 6
    .line 7
    invoke-static {v0}, LR/d;->a(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-boolean v0, p0, LW/D0$a;->h:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-string v0, "Request was already measured!"

    .line 15
    .line 16
    invoke-static {v0}, LR/d;->a(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, LW/D0$a;->h:Z

    .line 21
    .line 22
    iget-object p0, p0, LW/D0$a;->f:Lm1/M0$b;

    .line 23
    .line 24
    if-eqz p0, :cond_3

    .line 25
    .line 26
    invoke-interface {p0}, Lm1/M0$b;->b()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    if-ge v1, v0, :cond_2

    .line 32
    .line 33
    invoke-interface {p0, v1, p1, p2}, Lm1/M0$b;->d(IJ)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return-void

    .line 40
    :cond_3
    const-string p0, "performComposition() must be called before performMeasure()"

    .line 41
    .line 42
    invoke-static {p0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 43
    .line 44
    .line 45
    new-instance p0, Lai/h;

    .line 46
    .line 47
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 48
    .line 49
    .line 50
    throw p0
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;LW/b;)V
    .locals 3

    .line 1
    iget-object v0, p0, LW/D0$a;->g:Lm1/M0$a;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LW/D0$a;->s:LW/D0;

    .line 6
    .line 7
    iget-object v1, v0, LW/D0;->a:LW/H;

    .line 8
    .line 9
    iget v2, p0, LW/D0$a;->a:I

    .line 10
    .line 11
    invoke-virtual {v1, p1, v2, p2}, LW/H;->a(Ljava/lang/Object;ILjava/lang/Object;)Loi/p;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, v0, LW/D0;->b:Lm1/M0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lm1/M0;->a()Lm1/P;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, v0, Lm1/P;->a:Lo1/E;

    .line 22
    .line 23
    invoke-virtual {v1}, Lo1/E;->b()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    new-instance p2, Lm1/U;

    .line 30
    .line 31
    invoke-direct {p2, v0, p1}, Lm1/U;-><init>(Lm1/P;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    move-object v0, p2

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    const/4 v1, 0x1

    .line 37
    invoke-virtual {v0, p1, p2, v1}, Lm1/P;->l(Ljava/lang/Object;Loi/p;Z)V

    .line 38
    .line 39
    .line 40
    new-instance p2, Lm1/V;

    .line 41
    .line 42
    invoke-direct {p2, v0, p1}, Lm1/V;-><init>(Lm1/P;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :goto_1
    iput-object v0, p0, LW/D0$a;->g:Lm1/M0$a;

    .line 47
    .line 48
    iput-object p1, p0, LW/D0$a;->k:Ljava/lang/Object;

    .line 49
    .line 50
    :cond_1
    const/4 p1, 0x0

    .line 51
    iput-boolean p1, p0, LW/D0$a;->r:Z

    .line 52
    .line 53
    :goto_2
    invoke-interface {v0}, Lm1/M0$a;->a()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_2

    .line 58
    .line 59
    iget-boolean p1, p0, LW/D0$a;->r:Z

    .line 60
    .line 61
    if-nez p1, :cond_2

    .line 62
    .line 63
    new-instance p1, LW/C0;

    .line 64
    .line 65
    invoke-direct {p1, p0, p3}, LW/C0;-><init>(LW/D0$a;LW/b;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v0, p1}, Lm1/M0$a;->b(LW/C0;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    invoke-virtual {p0}, LW/D0$a;->l()V

    .line 73
    .line 74
    .line 75
    iget-boolean p1, p0, LW/D0$a;->r:Z

    .line 76
    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    iget-wide p0, p0, LW/D0$a;->p:J

    .line 80
    .line 81
    iget-wide v0, p3, LW/b;->b:J

    .line 82
    .line 83
    invoke-static {p0, p1, v0, v1}, LW/b;->a(JJ)J

    .line 84
    .line 85
    .line 86
    move-result-wide p0

    .line 87
    iput-wide p0, p3, LW/b;->b:J

    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    iget-wide p0, p0, LW/D0$a;->p:J

    .line 91
    .line 92
    iget-wide v0, p3, LW/b;->a:J

    .line 93
    .line 94
    invoke-static {p0, p1, v0, v1}, LW/b;->a(JJ)J

    .line 95
    .line 96
    .line 97
    move-result-wide p0

    .line 98
    iput-wide p0, p3, LW/b;->a:J

    .line 99
    .line 100
    return-void
.end method

.method public final j()LW/D0$a$a;
    .locals 4

    .line 1
    iget-object v0, p0, LW/D0$a;->f:Lm1/M0$b;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v2, LR4/n;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {v2, v1, v3}, LR4/n;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v2}, Lm1/M0$b;->c(LR4/n;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Ljava/util/List;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    new-instance v1, LW/D0$a$a;

    .line 26
    .line 27
    invoke-direct {v1, p0, v0}, LW/D0$a$a;-><init>(LW/D0$a;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    return-object v1

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return-object p0

    .line 33
    :cond_1
    const-string p0, "Should precompose before resolving nested prefetch states"

    .line 34
    .line 35
    invoke-static {p0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 36
    .line 37
    .line 38
    new-instance p0, Lai/h;

    .line 39
    .line 40
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p0
.end method

.method public final k(JJ)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LW/D0$a;->n:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-wide/16 p3, 0x0

    .line 6
    .line 7
    :cond_0
    cmp-long p0, p1, p3

    .line 8
    .line 9
    if-lez p0, :cond_1

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_1
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final l()V
    .locals 11

    .line 1
    invoke-static {}, LHj/e;->a()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, LW/D0$a;->q:J

    .line 6
    .line 7
    sget-object v4, LHj/c;->NANOSECONDS:LHj/c;

    .line 8
    .line 9
    const-string v5, "unit"

    .line 10
    .line 11
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v5, 0x1

    .line 15
    .line 16
    sub-long v7, v2, v5

    .line 17
    .line 18
    or-long/2addr v7, v5

    .line 19
    const-wide v9, 0x7fffffffffffffffL

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    cmp-long v7, v7, v9

    .line 25
    .line 26
    if-nez v7, :cond_1

    .line 27
    .line 28
    cmp-long v4, v0, v2

    .line 29
    .line 30
    if-nez v4, :cond_0

    .line 31
    .line 32
    sget v2, LHj/a;->d:I

    .line 33
    .line 34
    const-wide/16 v2, 0x0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {v2, v3}, LHj/d;->d(J)J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    invoke-static {v2, v3}, LHj/a;->v(J)J

    .line 42
    .line 43
    .line 44
    move-result-wide v2

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    sub-long v7, v0, v5

    .line 47
    .line 48
    or-long/2addr v5, v7

    .line 49
    cmp-long v5, v5, v9

    .line 50
    .line 51
    if-nez v5, :cond_2

    .line 52
    .line 53
    invoke-static {v0, v1}, LHj/d;->d(J)J

    .line 54
    .line 55
    .line 56
    move-result-wide v2

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-static {v0, v1, v2, v3, v4}, LHj/d;->e(JJLHj/c;)J

    .line 59
    .line 60
    .line 61
    move-result-wide v2

    .line 62
    :goto_0
    const/4 v4, 0x1

    .line 63
    shr-long v5, v2, v4

    .line 64
    .line 65
    sget v7, LHj/a;->d:I

    .line 66
    .line 67
    long-to-int v2, v2

    .line 68
    and-int/2addr v2, v4

    .line 69
    if-nez v2, :cond_3

    .line 70
    .line 71
    move-wide v9, v5

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    const-wide v2, 0x8637bd05af6L

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    cmp-long v2, v5, v2

    .line 79
    .line 80
    if-lez v2, :cond_4

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    const-wide v2, -0x8637bd05af6L

    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    cmp-long v2, v5, v2

    .line 89
    .line 90
    if-gez v2, :cond_5

    .line 91
    .line 92
    const-wide/high16 v9, -0x8000000000000000L

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_5
    const v2, 0xf4240

    .line 96
    .line 97
    .line 98
    int-to-long v2, v2

    .line 99
    mul-long v9, v5, v2

    .line 100
    .line 101
    :goto_1
    iput-wide v9, p0, LW/D0$a;->p:J

    .line 102
    .line 103
    iget-wide v2, p0, LW/D0$a;->o:J

    .line 104
    .line 105
    sub-long/2addr v2, v9

    .line 106
    iput-wide v2, p0, LW/D0$a;->o:J

    .line 107
    .line 108
    iput-wide v0, p0, LW/D0$a;->q:J

    .line 109
    .line 110
    const-string p0, "compose:lazy:prefetch:available_time_nanos"

    .line 111
    .line 112
    invoke-static {p0, v2, v3}, Landroid/os/Trace;->setCounter(Ljava/lang/String;J)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "HandleAndRequestImpl { index = "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, LW/D0$a;->a:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", constraints = "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LW/D0$a;->e:LO1/a;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", isComposed = "

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, LW/D0$a;->g()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, ", isMeasured = "

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-boolean v1, p0, LW/D0$a;->h:Z

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v1, ", isCanceled = "

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget-boolean p0, p0, LW/D0$a;->i:Z

    .line 51
    .line 52
    const-string v1, " }"

    .line 53
    .line 54
    invoke-static {v0, p0, v1}, LJ3/h;->b(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
.end method
