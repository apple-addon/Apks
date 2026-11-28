.class public final LO/N;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "Li1/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13"
    f = "DragGestureDetector.kt"
    l = {
        0xf8,
        0xfe,
        0x45c,
        0x486,
        0x117,
        0x4ad,
        0x4d8,
        0x4e4
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public final synthetic H:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Li1/x;",
            "Li1/x;",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic L:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Li1/x;",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic M:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic Q:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Li1/x;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Lkotlin/jvm/internal/E;

.field public d:Lkotlin/jvm/internal/E;

.field public e:LO/x1;

.field public f:Li1/x;

.field public g:Z

.field public h:F

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic x:Lkotlin/jvm/internal/E;

.field public final synthetic y:LO/D0;


# direct methods
.method public constructor <init>(Loi/a;Lkotlin/jvm/internal/E;LO/D0;Loi/q;Loi/p;Loi/a;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/internal/E;",
            "LO/D0;",
            "Loi/q<",
            "-",
            "Li1/x;",
            "-",
            "Li1/x;",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Li1/x;",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Li1/x;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/N;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/N;->l:Loi/a;

    .line 2
    .line 3
    iput-object p2, p0, LO/N;->x:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iput-object p3, p0, LO/N;->y:LO/D0;

    .line 6
    .line 7
    iput-object p4, p0, LO/N;->H:Loi/q;

    .line 8
    .line 9
    iput-object p5, p0, LO/N;->L:Loi/p;

    .line 10
    .line 11
    iput-object p6, p0, LO/N;->M:Loi/a;

    .line 12
    .line 13
    iput-object p7, p0, LO/N;->Q:Loi/l;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LO/N;

    .line 2
    .line 3
    iget-object v6, p0, LO/N;->M:Loi/a;

    .line 4
    .line 5
    iget-object v7, p0, LO/N;->Q:Loi/l;

    .line 6
    .line 7
    iget-object v1, p0, LO/N;->l:Loi/a;

    .line 8
    .line 9
    iget-object v2, p0, LO/N;->x:Lkotlin/jvm/internal/E;

    .line 10
    .line 11
    iget-object v3, p0, LO/N;->y:LO/D0;

    .line 12
    .line 13
    iget-object v4, p0, LO/N;->H:Loi/q;

    .line 14
    .line 15
    iget-object v5, p0, LO/N;->L:Loi/p;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, LO/N;-><init>(Loi/a;Lkotlin/jvm/internal/E;LO/D0;Loi/q;Loi/p;Loi/a;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, LO/N;->k:Ljava/lang/Object;

    .line 22
    .line 23
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li1/c;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO/N;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/N;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/N;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LO/N;->j:I

    .line 6
    .line 7
    iget-object v3, v0, LO/N;->x:Lkotlin/jvm/internal/E;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v7, 0x1

    .line 11
    iget-object v12, v0, LO/N;->y:LO/D0;

    .line 12
    .line 13
    const/4 v13, 0x0

    .line 14
    packed-switch v2, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v0

    .line 25
    :pswitch_0
    iget-object v2, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 26
    .line 27
    iget-object v3, v0, LO/N;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v3, Li1/c;

    .line 30
    .line 31
    iget-object v5, v0, LO/N;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v5, Loi/p;

    .line 34
    .line 35
    iget-object v6, v0, LO/N;->k:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v6, Li1/c;

    .line 38
    .line 39
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    move-object/from16 v7, p1

    .line 43
    .line 44
    goto/16 :goto_27

    .line 45
    .line 46
    :pswitch_1
    iget v2, v0, LO/N;->h:F

    .line 47
    .line 48
    iget-object v14, v0, LO/N;->f:Li1/x;

    .line 49
    .line 50
    iget-object v15, v0, LO/N;->e:LO/x1;

    .line 51
    .line 52
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    iget-object v8, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 58
    .line 59
    iget-object v9, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 60
    .line 61
    const-wide v18, 0x7fffffff7fffffffL

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    iget-object v10, v0, LO/N;->b:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v10, Li1/c;

    .line 69
    .line 70
    iget-object v11, v0, LO/N;->a:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v11, Li1/x;

    .line 73
    .line 74
    iget-object v5, v0, LO/N;->k:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v5, Li1/c;

    .line 77
    .line 78
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    move-object v7, v3

    .line 82
    move-object v4, v8

    .line 83
    move-object v6, v10

    .line 84
    move-object v10, v15

    .line 85
    move-object v8, v5

    .line 86
    move-object v5, v11

    .line 87
    move-object v15, v12

    .line 88
    const-wide/16 v12, 0x0

    .line 89
    .line 90
    goto/16 :goto_22

    .line 91
    .line 92
    :pswitch_2
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    const-wide v18, 0x7fffffff7fffffffL

    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    iget v2, v0, LO/N;->h:F

    .line 103
    .line 104
    iget-object v5, v0, LO/N;->e:LO/x1;

    .line 105
    .line 106
    iget-object v6, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 107
    .line 108
    iget-object v8, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 109
    .line 110
    iget-object v9, v0, LO/N;->b:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v9, Li1/c;

    .line 113
    .line 114
    iget-object v10, v0, LO/N;->a:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v10, Li1/x;

    .line 117
    .line 118
    iget-object v11, v0, LO/N;->k:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v11, Li1/c;

    .line 121
    .line 122
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    move-object v7, v3

    .line 126
    move-object/from16 v20, v5

    .line 127
    .line 128
    move-object v4, v6

    .line 129
    move-object v6, v9

    .line 130
    move-object v5, v10

    .line 131
    move-object v9, v8

    .line 132
    move-object v8, v11

    .line 133
    move-object/from16 v11, p1

    .line 134
    .line 135
    :goto_0
    move/from16 v25, v2

    .line 136
    .line 137
    goto/16 :goto_1a

    .line 138
    .line 139
    :pswitch_3
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    const-wide v18, 0x7fffffff7fffffffL

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    iget-object v2, v0, LO/N;->b:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v2, Li1/x;

    .line 152
    .line 153
    iget-object v5, v0, LO/N;->a:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v5, Li1/x;

    .line 156
    .line 157
    iget-object v6, v0, LO/N;->k:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v6, Li1/c;

    .line 160
    .line 161
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    move-object/from16 v4, p1

    .line 165
    .line 166
    move-object v7, v3

    .line 167
    goto/16 :goto_14

    .line 168
    .line 169
    :pswitch_4
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    const-wide v18, 0x7fffffff7fffffffL

    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    iget v2, v0, LO/N;->h:F

    .line 180
    .line 181
    iget-object v5, v0, LO/N;->f:Li1/x;

    .line 182
    .line 183
    iget-object v6, v0, LO/N;->e:LO/x1;

    .line 184
    .line 185
    iget-object v8, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 186
    .line 187
    iget-object v9, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 188
    .line 189
    iget-object v10, v0, LO/N;->b:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast v10, Li1/c;

    .line 192
    .line 193
    iget-object v11, v0, LO/N;->a:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast v11, Li1/x;

    .line 196
    .line 197
    iget-object v14, v0, LO/N;->k:Ljava/lang/Object;

    .line 198
    .line 199
    check-cast v14, Li1/c;

    .line 200
    .line 201
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    move-object v7, v9

    .line 205
    move-object v9, v6

    .line 206
    move-object v6, v10

    .line 207
    move-object v10, v11

    .line 208
    move-object v11, v7

    .line 209
    move-object v7, v3

    .line 210
    goto/16 :goto_f

    .line 211
    .line 212
    :pswitch_5
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    const-wide v18, 0x7fffffff7fffffffL

    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    iget v2, v0, LO/N;->h:F

    .line 223
    .line 224
    iget-object v5, v0, LO/N;->e:LO/x1;

    .line 225
    .line 226
    iget-object v6, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 227
    .line 228
    iget-object v8, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 229
    .line 230
    iget-object v9, v0, LO/N;->b:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v9, Li1/c;

    .line 233
    .line 234
    iget-object v10, v0, LO/N;->a:Ljava/lang/Object;

    .line 235
    .line 236
    check-cast v10, Li1/x;

    .line 237
    .line 238
    iget-object v11, v0, LO/N;->k:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v11, Li1/c;

    .line 241
    .line 242
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    move-object v14, v11

    .line 246
    move-object v11, v8

    .line 247
    move-object v8, v14

    .line 248
    move-object/from16 v14, p1

    .line 249
    .line 250
    move-object/from16 v20, v5

    .line 251
    .line 252
    move-object v5, v6

    .line 253
    move-object v6, v9

    .line 254
    :goto_1
    move/from16 v25, v2

    .line 255
    .line 256
    goto/16 :goto_6

    .line 257
    .line 258
    :pswitch_6
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    const-wide v18, 0x7fffffff7fffffffL

    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    iget-boolean v2, v0, LO/N;->g:Z

    .line 269
    .line 270
    iget-object v5, v0, LO/N;->a:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast v5, Li1/x;

    .line 273
    .line 274
    iget-object v6, v0, LO/N;->k:Ljava/lang/Object;

    .line 275
    .line 276
    check-cast v6, Li1/c;

    .line 277
    .line 278
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    move-object/from16 v8, p1

    .line 282
    .line 283
    goto :goto_3

    .line 284
    :pswitch_7
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    const-wide v18, 0x7fffffff7fffffffL

    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    iget-object v2, v0, LO/N;->k:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast v2, Li1/c;

    .line 297
    .line 298
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    move-object/from16 v5, p1

    .line 302
    .line 303
    :cond_0
    move-object v6, v2

    .line 304
    goto :goto_2

    .line 305
    :pswitch_8
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    const-wide v18, 0x7fffffff7fffffffL

    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    iget-object v2, v0, LO/N;->k:Ljava/lang/Object;

    .line 319
    .line 320
    check-cast v2, Li1/c;

    .line 321
    .line 322
    sget-object v5, Li1/p;->Initial:Li1/p;

    .line 323
    .line 324
    iput-object v2, v0, LO/N;->k:Ljava/lang/Object;

    .line 325
    .line 326
    iput v7, v0, LO/N;->j:I

    .line 327
    .line 328
    invoke-static {v2, v13, v5, v0}, LO/n1;->b(Li1/c;ZLi1/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v5

    .line 332
    if-ne v5, v1, :cond_0

    .line 333
    .line 334
    goto/16 :goto_26

    .line 335
    .line 336
    :goto_2
    check-cast v5, Li1/x;

    .line 337
    .line 338
    iget-object v2, v0, LO/N;->l:Loi/a;

    .line 339
    .line 340
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    check-cast v2, Ljava/lang/Boolean;

    .line 345
    .line 346
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-nez v2, :cond_1

    .line 351
    .line 352
    invoke-virtual {v5}, Li1/x;->a()V

    .line 353
    .line 354
    .line 355
    :cond_1
    iput-object v6, v0, LO/N;->k:Ljava/lang/Object;

    .line 356
    .line 357
    iput-object v5, v0, LO/N;->a:Ljava/lang/Object;

    .line 358
    .line 359
    iput-boolean v2, v0, LO/N;->g:Z

    .line 360
    .line 361
    const/4 v8, 0x2

    .line 362
    iput v8, v0, LO/N;->j:I

    .line 363
    .line 364
    invoke-static {v6, v4, v0, v8}, LO/n1;->c(Li1/c;Li1/p;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v8

    .line 368
    if-ne v8, v1, :cond_2

    .line 369
    .line 370
    goto/16 :goto_26

    .line 371
    .line 372
    :cond_2
    :goto_3
    check-cast v8, Li1/x;

    .line 373
    .line 374
    const-wide/16 v9, 0x0

    .line 375
    .line 376
    iput-wide v9, v3, Lkotlin/jvm/internal/E;->a:J

    .line 377
    .line 378
    if-eqz v2, :cond_12

    .line 379
    .line 380
    :goto_4
    iget-wide v9, v8, Li1/x;->a:J

    .line 381
    .line 382
    invoke-interface {v6}, Li1/c;->R0()Li1/o;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-static {v2, v9, v10}, LO/S;->h(Li1/o;J)Z

    .line 387
    .line 388
    .line 389
    move-result v2

    .line 390
    if-eqz v2, :cond_3

    .line 391
    .line 392
    move-object v7, v3

    .line 393
    move-object v5, v4

    .line 394
    goto/16 :goto_10

    .line 395
    .line 396
    :cond_3
    invoke-interface {v6}, Li1/c;->getViewConfiguration()Lp1/p1;

    .line 397
    .line 398
    .line 399
    move-result-object v2

    .line 400
    iget v5, v8, Li1/x;->i:I

    .line 401
    .line 402
    invoke-static {v2, v5}, LO/S;->i(Lp1/p1;I)F

    .line 403
    .line 404
    .line 405
    move-result v2

    .line 406
    new-instance v5, Lkotlin/jvm/internal/E;

    .line 407
    .line 408
    invoke-direct {v5}, Lkotlin/jvm/internal/E;-><init>()V

    .line 409
    .line 410
    .line 411
    iput-wide v9, v5, Lkotlin/jvm/internal/E;->a:J

    .line 412
    .line 413
    new-instance v9, LO/x1;

    .line 414
    .line 415
    const-wide/16 v10, 0x0

    .line 416
    .line 417
    invoke-direct {v9, v10, v11, v12}, LO/x1;-><init>(JLO/D0;)V

    .line 418
    .line 419
    .line 420
    move-object v11, v3

    .line 421
    move-object v10, v8

    .line 422
    move-object v8, v6

    .line 423
    :goto_5
    iput-object v8, v0, LO/N;->k:Ljava/lang/Object;

    .line 424
    .line 425
    iput-object v10, v0, LO/N;->a:Ljava/lang/Object;

    .line 426
    .line 427
    iput-object v6, v0, LO/N;->b:Ljava/lang/Object;

    .line 428
    .line 429
    iput-object v11, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 430
    .line 431
    iput-object v5, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 432
    .line 433
    iput-object v9, v0, LO/N;->e:LO/x1;

    .line 434
    .line 435
    iput-object v4, v0, LO/N;->f:Li1/x;

    .line 436
    .line 437
    iput v2, v0, LO/N;->h:F

    .line 438
    .line 439
    const/4 v14, 0x3

    .line 440
    iput v14, v0, LO/N;->j:I

    .line 441
    .line 442
    sget-object v14, Li1/p;->Main:Li1/p;

    .line 443
    .line 444
    invoke-interface {v6, v14, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v14

    .line 448
    if-ne v14, v1, :cond_4

    .line 449
    .line 450
    goto/16 :goto_26

    .line 451
    .line 452
    :cond_4
    move-object/from16 v20, v9

    .line 453
    .line 454
    goto/16 :goto_1

    .line 455
    .line 456
    :goto_6
    check-cast v14, Li1/o;

    .line 457
    .line 458
    iget-object v2, v14, Li1/o;->a:Ljava/lang/Object;

    .line 459
    .line 460
    move-object v9, v2

    .line 461
    check-cast v9, Ljava/util/Collection;

    .line 462
    .line 463
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 464
    .line 465
    .line 466
    move-result v9

    .line 467
    move v15, v13

    .line 468
    :goto_7
    if-ge v15, v9, :cond_6

    .line 469
    .line 470
    invoke-interface {v2, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v21

    .line 474
    move-object/from16 v7, v21

    .line 475
    .line 476
    check-cast v7, Li1/x;

    .line 477
    .line 478
    move-object/from16 p1, v14

    .line 479
    .line 480
    iget-wide v13, v7, Li1/x;->a:J

    .line 481
    .line 482
    move-object/from16 v22, v2

    .line 483
    .line 484
    move-object v7, v3

    .line 485
    iget-wide v2, v5, Lkotlin/jvm/internal/E;->a:J

    .line 486
    .line 487
    invoke-static {v13, v14, v2, v3}, Li1/w;->a(JJ)Z

    .line 488
    .line 489
    .line 490
    move-result v2

    .line 491
    if-eqz v2, :cond_5

    .line 492
    .line 493
    goto :goto_8

    .line 494
    :cond_5
    add-int/lit8 v15, v15, 0x1

    .line 495
    .line 496
    move-object/from16 v14, p1

    .line 497
    .line 498
    move-object v3, v7

    .line 499
    move-object/from16 v2, v22

    .line 500
    .line 501
    const/4 v7, 0x1

    .line 502
    const/4 v13, 0x0

    .line 503
    goto :goto_7

    .line 504
    :cond_6
    move-object v7, v3

    .line 505
    move-object/from16 p1, v14

    .line 506
    .line 507
    move-object/from16 v21, v4

    .line 508
    .line 509
    :goto_8
    move-object/from16 v2, v21

    .line 510
    .line 511
    check-cast v2, Li1/x;

    .line 512
    .line 513
    if-nez v2, :cond_7

    .line 514
    .line 515
    :goto_9
    move-object v5, v4

    .line 516
    :goto_a
    move-object v6, v8

    .line 517
    move-object v8, v10

    .line 518
    goto/16 :goto_10

    .line 519
    .line 520
    :cond_7
    invoke-virtual {v2}, Li1/x;->b()Z

    .line 521
    .line 522
    .line 523
    move-result v3

    .line 524
    if-eqz v3, :cond_8

    .line 525
    .line 526
    goto :goto_9

    .line 527
    :cond_8
    invoke-static {v2}, LOc/c;->g(Li1/x;)Z

    .line 528
    .line 529
    .line 530
    move-result v3

    .line 531
    if-eqz v3, :cond_c

    .line 532
    .line 533
    move-object/from16 v14, p1

    .line 534
    .line 535
    iget-object v2, v14, Li1/o;->a:Ljava/lang/Object;

    .line 536
    .line 537
    move-object v3, v2

    .line 538
    check-cast v3, Ljava/util/Collection;

    .line 539
    .line 540
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 541
    .line 542
    .line 543
    move-result v3

    .line 544
    const/4 v9, 0x0

    .line 545
    :goto_b
    if-ge v9, v3, :cond_a

    .line 546
    .line 547
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    move-result-object v13

    .line 551
    move-object v14, v13

    .line 552
    check-cast v14, Li1/x;

    .line 553
    .line 554
    iget-boolean v14, v14, Li1/x;->d:Z

    .line 555
    .line 556
    if-eqz v14, :cond_9

    .line 557
    .line 558
    goto :goto_c

    .line 559
    :cond_9
    add-int/lit8 v9, v9, 0x1

    .line 560
    .line 561
    goto :goto_b

    .line 562
    :cond_a
    move-object v13, v4

    .line 563
    :goto_c
    check-cast v13, Li1/x;

    .line 564
    .line 565
    if-nez v13, :cond_b

    .line 566
    .line 567
    goto :goto_9

    .line 568
    :cond_b
    iget-wide v2, v13, Li1/x;->a:J

    .line 569
    .line 570
    iput-wide v2, v5, Lkotlin/jvm/internal/E;->a:J

    .line 571
    .line 572
    move-object v9, v5

    .line 573
    move-object/from16 v14, v20

    .line 574
    .line 575
    move/from16 v13, v25

    .line 576
    .line 577
    goto :goto_d

    .line 578
    :cond_c
    iget-wide v13, v2, Li1/x;->c:J

    .line 579
    .line 580
    move-object v9, v5

    .line 581
    iget-wide v4, v2, Li1/x;->g:J

    .line 582
    .line 583
    move-wide/from16 v23, v4

    .line 584
    .line 585
    move-wide/from16 v21, v13

    .line 586
    .line 587
    invoke-virtual/range {v20 .. v25}, LO/x1;->a(JJF)J

    .line 588
    .line 589
    .line 590
    move-result-wide v4

    .line 591
    move-object/from16 v14, v20

    .line 592
    .line 593
    move/from16 v13, v25

    .line 594
    .line 595
    and-long v20, v4, v18

    .line 596
    .line 597
    cmp-long v15, v20, v16

    .line 598
    .line 599
    if-eqz v15, :cond_e

    .line 600
    .line 601
    invoke-virtual {v2}, Li1/x;->a()V

    .line 602
    .line 603
    .line 604
    iput-wide v4, v11, Lkotlin/jvm/internal/E;->a:J

    .line 605
    .line 606
    invoke-virtual {v2}, Li1/x;->b()Z

    .line 607
    .line 608
    .line 609
    move-result v4

    .line 610
    if-eqz v4, :cond_d

    .line 611
    .line 612
    move-object v5, v2

    .line 613
    goto :goto_a

    .line 614
    :cond_d
    const-wide/16 v4, 0x0

    .line 615
    .line 616
    iput-wide v4, v14, LO/x1;->b:J

    .line 617
    .line 618
    :goto_d
    move-object v3, v7

    .line 619
    move-object v5, v9

    .line 620
    move v2, v13

    .line 621
    move-object v9, v14

    .line 622
    :goto_e
    const/4 v4, 0x0

    .line 623
    const/4 v7, 0x1

    .line 624
    const/4 v13, 0x0

    .line 625
    goto/16 :goto_5

    .line 626
    .line 627
    :cond_e
    sget-object v4, Li1/p;->Final:Li1/p;

    .line 628
    .line 629
    iput-object v8, v0, LO/N;->k:Ljava/lang/Object;

    .line 630
    .line 631
    iput-object v10, v0, LO/N;->a:Ljava/lang/Object;

    .line 632
    .line 633
    iput-object v6, v0, LO/N;->b:Ljava/lang/Object;

    .line 634
    .line 635
    iput-object v11, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 636
    .line 637
    iput-object v9, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 638
    .line 639
    iput-object v14, v0, LO/N;->e:LO/x1;

    .line 640
    .line 641
    iput-object v2, v0, LO/N;->f:Li1/x;

    .line 642
    .line 643
    iput v13, v0, LO/N;->h:F

    .line 644
    .line 645
    const/4 v5, 0x4

    .line 646
    iput v5, v0, LO/N;->j:I

    .line 647
    .line 648
    invoke-interface {v6, v4, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object v4

    .line 652
    if-ne v4, v1, :cond_f

    .line 653
    .line 654
    goto/16 :goto_26

    .line 655
    .line 656
    :cond_f
    move-object v5, v14

    .line 657
    move-object v14, v8

    .line 658
    move-object v8, v9

    .line 659
    move-object v9, v5

    .line 660
    move-object v5, v2

    .line 661
    move v2, v13

    .line 662
    :goto_f
    invoke-virtual {v5}, Li1/x;->b()Z

    .line 663
    .line 664
    .line 665
    move-result v4

    .line 666
    if-eqz v4, :cond_11

    .line 667
    .line 668
    move-object v8, v10

    .line 669
    move-object v6, v14

    .line 670
    const/4 v5, 0x0

    .line 671
    :goto_10
    if-eqz v5, :cond_13

    .line 672
    .line 673
    invoke-virtual {v5}, Li1/x;->b()Z

    .line 674
    .line 675
    .line 676
    move-result v2

    .line 677
    if-eqz v2, :cond_10

    .line 678
    .line 679
    goto :goto_11

    .line 680
    :cond_10
    move-object v3, v7

    .line 681
    const/4 v4, 0x0

    .line 682
    const/4 v7, 0x1

    .line 683
    const/4 v13, 0x0

    .line 684
    goto/16 :goto_4

    .line 685
    .line 686
    :cond_11
    move-object v3, v7

    .line 687
    move-object v5, v8

    .line 688
    move-object v8, v14

    .line 689
    goto :goto_e

    .line 690
    :cond_12
    move-object v7, v3

    .line 691
    :cond_13
    :goto_11
    if-nez v5, :cond_2a

    .line 692
    .line 693
    invoke-interface {v6}, Li1/c;->R0()Li1/o;

    .line 694
    .line 695
    .line 696
    move-result-object v2

    .line 697
    iget-object v2, v2, Li1/o;->a:Ljava/lang/Object;

    .line 698
    .line 699
    move-object v4, v2

    .line 700
    check-cast v4, Ljava/util/Collection;

    .line 701
    .line 702
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 703
    .line 704
    .line 705
    move-result v4

    .line 706
    const/4 v9, 0x0

    .line 707
    :goto_12
    if-ge v9, v4, :cond_2a

    .line 708
    .line 709
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 710
    .line 711
    .line 712
    move-result-object v10

    .line 713
    check-cast v10, Li1/x;

    .line 714
    .line 715
    iget-boolean v10, v10, Li1/x;->d:Z

    .line 716
    .line 717
    if-eqz v10, :cond_29

    .line 718
    .line 719
    move-object v2, v5

    .line 720
    move-object v5, v8

    .line 721
    :goto_13
    sget-object v4, Li1/p;->Final:Li1/p;

    .line 722
    .line 723
    iput-object v6, v0, LO/N;->k:Ljava/lang/Object;

    .line 724
    .line 725
    iput-object v5, v0, LO/N;->a:Ljava/lang/Object;

    .line 726
    .line 727
    iput-object v2, v0, LO/N;->b:Ljava/lang/Object;

    .line 728
    .line 729
    const/4 v3, 0x0

    .line 730
    iput-object v3, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 731
    .line 732
    iput-object v3, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 733
    .line 734
    iput-object v3, v0, LO/N;->e:LO/x1;

    .line 735
    .line 736
    iput-object v3, v0, LO/N;->f:Li1/x;

    .line 737
    .line 738
    const/4 v8, 0x5

    .line 739
    iput v8, v0, LO/N;->j:I

    .line 740
    .line 741
    invoke-interface {v6, v4, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 742
    .line 743
    .line 744
    move-result-object v4

    .line 745
    if-ne v4, v1, :cond_14

    .line 746
    .line 747
    goto/16 :goto_26

    .line 748
    .line 749
    :cond_14
    :goto_14
    check-cast v4, Li1/o;

    .line 750
    .line 751
    iget-object v8, v4, Li1/o;->a:Ljava/lang/Object;

    .line 752
    .line 753
    move-object v9, v8

    .line 754
    check-cast v9, Ljava/util/Collection;

    .line 755
    .line 756
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 757
    .line 758
    .line 759
    move-result v9

    .line 760
    const/4 v10, 0x0

    .line 761
    :goto_15
    iget-object v11, v4, Li1/o;->a:Ljava/lang/Object;

    .line 762
    .line 763
    if-ge v10, v9, :cond_17

    .line 764
    .line 765
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v13

    .line 769
    check-cast v13, Li1/x;

    .line 770
    .line 771
    invoke-virtual {v13}, Li1/x;->b()Z

    .line 772
    .line 773
    .line 774
    move-result v13

    .line 775
    if-eqz v13, :cond_16

    .line 776
    .line 777
    move-object v4, v11

    .line 778
    check-cast v4, Ljava/util/Collection;

    .line 779
    .line 780
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 781
    .line 782
    .line 783
    move-result v4

    .line 784
    const/4 v8, 0x0

    .line 785
    :goto_16
    if-ge v8, v4, :cond_17

    .line 786
    .line 787
    invoke-interface {v11, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    move-result-object v9

    .line 791
    check-cast v9, Li1/x;

    .line 792
    .line 793
    iget-boolean v9, v9, Li1/x;->d:Z

    .line 794
    .line 795
    if-eqz v9, :cond_15

    .line 796
    .line 797
    goto :goto_13

    .line 798
    :cond_15
    add-int/lit8 v8, v8, 0x1

    .line 799
    .line 800
    goto :goto_16

    .line 801
    :cond_16
    add-int/lit8 v10, v10, 0x1

    .line 802
    .line 803
    goto :goto_15

    .line 804
    :cond_17
    move-object v4, v11

    .line 805
    check-cast v4, Ljava/util/Collection;

    .line 806
    .line 807
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 808
    .line 809
    .line 810
    move-result v4

    .line 811
    const/4 v8, 0x0

    .line 812
    :goto_17
    if-ge v8, v4, :cond_28

    .line 813
    .line 814
    invoke-interface {v11, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 815
    .line 816
    .line 817
    move-result-object v9

    .line 818
    check-cast v9, Li1/x;

    .line 819
    .line 820
    iget-boolean v9, v9, Li1/x;->d:Z

    .line 821
    .line 822
    if-eqz v9, :cond_27

    .line 823
    .line 824
    invoke-static {v11}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v2

    .line 828
    check-cast v2, Li1/x;

    .line 829
    .line 830
    if-eqz v2, :cond_18

    .line 831
    .line 832
    iget-wide v9, v2, Li1/x;->c:J

    .line 833
    .line 834
    goto :goto_18

    .line 835
    :cond_18
    const-wide/16 v9, 0x0

    .line 836
    .line 837
    :goto_18
    iget-wide v13, v5, Li1/x;->c:J

    .line 838
    .line 839
    invoke-static {v9, v10, v13, v14}, LU0/c;->e(JJ)J

    .line 840
    .line 841
    .line 842
    move-result-wide v8

    .line 843
    invoke-interface {v6}, Li1/c;->R0()Li1/o;

    .line 844
    .line 845
    .line 846
    move-result-object v2

    .line 847
    iget-wide v10, v5, Li1/x;->a:J

    .line 848
    .line 849
    invoke-static {v2, v10, v11}, LO/S;->h(Li1/o;J)Z

    .line 850
    .line 851
    .line 852
    move-result v2

    .line 853
    if-eqz v2, :cond_19

    .line 854
    .line 855
    move-object v8, v5

    .line 856
    move-object v15, v12

    .line 857
    const/4 v5, 0x0

    .line 858
    const-wide/16 v12, 0x0

    .line 859
    .line 860
    goto/16 :goto_23

    .line 861
    .line 862
    :cond_19
    invoke-interface {v6}, Li1/c;->getViewConfiguration()Lp1/p1;

    .line 863
    .line 864
    .line 865
    move-result-object v2

    .line 866
    iget v4, v5, Li1/x;->i:I

    .line 867
    .line 868
    invoke-static {v2, v4}, LO/S;->i(Lp1/p1;I)F

    .line 869
    .line 870
    .line 871
    move-result v2

    .line 872
    new-instance v4, Lkotlin/jvm/internal/E;

    .line 873
    .line 874
    invoke-direct {v4}, Lkotlin/jvm/internal/E;-><init>()V

    .line 875
    .line 876
    .line 877
    iput-wide v10, v4, Lkotlin/jvm/internal/E;->a:J

    .line 878
    .line 879
    new-instance v10, LO/x1;

    .line 880
    .line 881
    invoke-direct {v10, v8, v9, v12}, LO/x1;-><init>(JLO/D0;)V

    .line 882
    .line 883
    .line 884
    move-object v8, v6

    .line 885
    move-object v9, v7

    .line 886
    :goto_19
    iput-object v8, v0, LO/N;->k:Ljava/lang/Object;

    .line 887
    .line 888
    iput-object v5, v0, LO/N;->a:Ljava/lang/Object;

    .line 889
    .line 890
    iput-object v6, v0, LO/N;->b:Ljava/lang/Object;

    .line 891
    .line 892
    iput-object v9, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 893
    .line 894
    iput-object v4, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 895
    .line 896
    iput-object v10, v0, LO/N;->e:LO/x1;

    .line 897
    .line 898
    const/4 v3, 0x0

    .line 899
    iput-object v3, v0, LO/N;->f:Li1/x;

    .line 900
    .line 901
    iput v2, v0, LO/N;->h:F

    .line 902
    .line 903
    const/4 v11, 0x6

    .line 904
    iput v11, v0, LO/N;->j:I

    .line 905
    .line 906
    sget-object v11, Li1/p;->Main:Li1/p;

    .line 907
    .line 908
    invoke-interface {v6, v11, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 909
    .line 910
    .line 911
    move-result-object v11

    .line 912
    if-ne v11, v1, :cond_1a

    .line 913
    .line 914
    goto/16 :goto_26

    .line 915
    .line 916
    :cond_1a
    move-object/from16 v20, v10

    .line 917
    .line 918
    goto/16 :goto_0

    .line 919
    .line 920
    :goto_1a
    check-cast v11, Li1/o;

    .line 921
    .line 922
    iget-object v2, v11, Li1/o;->a:Ljava/lang/Object;

    .line 923
    .line 924
    move-object v10, v2

    .line 925
    check-cast v10, Ljava/util/Collection;

    .line 926
    .line 927
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 928
    .line 929
    .line 930
    move-result v10

    .line 931
    const/4 v13, 0x0

    .line 932
    :goto_1b
    if-ge v13, v10, :cond_1c

    .line 933
    .line 934
    invoke-interface {v2, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 935
    .line 936
    .line 937
    move-result-object v14

    .line 938
    move-object v15, v14

    .line 939
    check-cast v15, Li1/x;

    .line 940
    .line 941
    move-object/from16 v21, v2

    .line 942
    .line 943
    iget-wide v2, v15, Li1/x;->a:J

    .line 944
    .line 945
    move-object v15, v12

    .line 946
    move/from16 v22, v13

    .line 947
    .line 948
    iget-wide v12, v4, Lkotlin/jvm/internal/E;->a:J

    .line 949
    .line 950
    invoke-static {v2, v3, v12, v13}, Li1/w;->a(JJ)Z

    .line 951
    .line 952
    .line 953
    move-result v2

    .line 954
    if-eqz v2, :cond_1b

    .line 955
    .line 956
    move-object v3, v14

    .line 957
    goto :goto_1c

    .line 958
    :cond_1b
    add-int/lit8 v13, v22, 0x1

    .line 959
    .line 960
    move-object v12, v15

    .line 961
    move-object/from16 v2, v21

    .line 962
    .line 963
    goto :goto_1b

    .line 964
    :cond_1c
    move-object v15, v12

    .line 965
    const/4 v3, 0x0

    .line 966
    :goto_1c
    move-object v14, v3

    .line 967
    check-cast v14, Li1/x;

    .line 968
    .line 969
    if-nez v14, :cond_1d

    .line 970
    .line 971
    :goto_1d
    move-object v6, v8

    .line 972
    const-wide/16 v12, 0x0

    .line 973
    .line 974
    :goto_1e
    move-object v8, v5

    .line 975
    const/4 v5, 0x0

    .line 976
    goto/16 :goto_23

    .line 977
    .line 978
    :cond_1d
    invoke-virtual {v14}, Li1/x;->b()Z

    .line 979
    .line 980
    .line 981
    move-result v2

    .line 982
    if-eqz v2, :cond_1e

    .line 983
    .line 984
    goto :goto_1d

    .line 985
    :cond_1e
    invoke-static {v14}, LOc/c;->g(Li1/x;)Z

    .line 986
    .line 987
    .line 988
    move-result v2

    .line 989
    if-eqz v2, :cond_22

    .line 990
    .line 991
    iget-object v2, v11, Li1/o;->a:Ljava/lang/Object;

    .line 992
    .line 993
    move-object v3, v2

    .line 994
    check-cast v3, Ljava/util/Collection;

    .line 995
    .line 996
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 997
    .line 998
    .line 999
    move-result v3

    .line 1000
    const/4 v10, 0x0

    .line 1001
    :goto_1f
    if-ge v10, v3, :cond_20

    .line 1002
    .line 1003
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v11

    .line 1007
    move-object v12, v11

    .line 1008
    check-cast v12, Li1/x;

    .line 1009
    .line 1010
    iget-boolean v12, v12, Li1/x;->d:Z

    .line 1011
    .line 1012
    if-eqz v12, :cond_1f

    .line 1013
    .line 1014
    move-object v3, v11

    .line 1015
    goto :goto_20

    .line 1016
    :cond_1f
    add-int/lit8 v10, v10, 0x1

    .line 1017
    .line 1018
    goto :goto_1f

    .line 1019
    :cond_20
    const/4 v3, 0x0

    .line 1020
    :goto_20
    check-cast v3, Li1/x;

    .line 1021
    .line 1022
    if-nez v3, :cond_21

    .line 1023
    .line 1024
    goto :goto_1d

    .line 1025
    :cond_21
    iget-wide v2, v3, Li1/x;->a:J

    .line 1026
    .line 1027
    iput-wide v2, v4, Lkotlin/jvm/internal/E;->a:J

    .line 1028
    .line 1029
    move-object/from16 v11, v20

    .line 1030
    .line 1031
    move/from16 v10, v25

    .line 1032
    .line 1033
    const-wide/16 v12, 0x0

    .line 1034
    .line 1035
    goto :goto_21

    .line 1036
    :cond_22
    iget-wide v2, v14, Li1/x;->c:J

    .line 1037
    .line 1038
    iget-wide v10, v14, Li1/x;->g:J

    .line 1039
    .line 1040
    move-wide/from16 v21, v2

    .line 1041
    .line 1042
    move-wide/from16 v23, v10

    .line 1043
    .line 1044
    invoke-virtual/range {v20 .. v25}, LO/x1;->a(JJF)J

    .line 1045
    .line 1046
    .line 1047
    move-result-wide v2

    .line 1048
    move-object/from16 v11, v20

    .line 1049
    .line 1050
    move/from16 v10, v25

    .line 1051
    .line 1052
    and-long v2, v2, v18

    .line 1053
    .line 1054
    cmp-long v2, v2, v16

    .line 1055
    .line 1056
    if-eqz v2, :cond_25

    .line 1057
    .line 1058
    invoke-virtual {v14}, Li1/x;->a()V

    .line 1059
    .line 1060
    .line 1061
    const/4 v2, 0x0

    .line 1062
    invoke-static {v14, v2}, LOc/c;->m(Li1/x;Z)J

    .line 1063
    .line 1064
    .line 1065
    move-result-wide v12

    .line 1066
    iput-wide v12, v9, Lkotlin/jvm/internal/E;->a:J

    .line 1067
    .line 1068
    invoke-virtual {v14}, Li1/x;->b()Z

    .line 1069
    .line 1070
    .line 1071
    move-result v2

    .line 1072
    if-eqz v2, :cond_23

    .line 1073
    .line 1074
    move-object v6, v8

    .line 1075
    const-wide/16 v12, 0x0

    .line 1076
    .line 1077
    move-object v8, v5

    .line 1078
    move-object v5, v14

    .line 1079
    goto :goto_23

    .line 1080
    :cond_23
    const-wide/16 v12, 0x0

    .line 1081
    .line 1082
    iput-wide v12, v11, LO/x1;->b:J

    .line 1083
    .line 1084
    :goto_21
    move v2, v10

    .line 1085
    move-object v10, v11

    .line 1086
    :cond_24
    move-object v12, v15

    .line 1087
    goto/16 :goto_19

    .line 1088
    .line 1089
    :cond_25
    const-wide/16 v12, 0x0

    .line 1090
    .line 1091
    sget-object v2, Li1/p;->Final:Li1/p;

    .line 1092
    .line 1093
    iput-object v8, v0, LO/N;->k:Ljava/lang/Object;

    .line 1094
    .line 1095
    iput-object v5, v0, LO/N;->a:Ljava/lang/Object;

    .line 1096
    .line 1097
    iput-object v6, v0, LO/N;->b:Ljava/lang/Object;

    .line 1098
    .line 1099
    iput-object v9, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 1100
    .line 1101
    iput-object v4, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 1102
    .line 1103
    iput-object v11, v0, LO/N;->e:LO/x1;

    .line 1104
    .line 1105
    iput-object v14, v0, LO/N;->f:Li1/x;

    .line 1106
    .line 1107
    iput v10, v0, LO/N;->h:F

    .line 1108
    .line 1109
    const/4 v3, 0x7

    .line 1110
    iput v3, v0, LO/N;->j:I

    .line 1111
    .line 1112
    invoke-interface {v6, v2, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v2

    .line 1116
    if-ne v2, v1, :cond_26

    .line 1117
    .line 1118
    goto/16 :goto_26

    .line 1119
    .line 1120
    :cond_26
    move v2, v10

    .line 1121
    move-object v10, v11

    .line 1122
    :goto_22
    invoke-virtual {v14}, Li1/x;->b()Z

    .line 1123
    .line 1124
    .line 1125
    move-result v3

    .line 1126
    if-eqz v3, :cond_24

    .line 1127
    .line 1128
    move-object v6, v8

    .line 1129
    goto/16 :goto_1e

    .line 1130
    .line 1131
    :goto_23
    move-object v12, v15

    .line 1132
    goto/16 :goto_11

    .line 1133
    .line 1134
    :cond_27
    move-object v15, v12

    .line 1135
    const-wide/16 v12, 0x0

    .line 1136
    .line 1137
    add-int/lit8 v8, v8, 0x1

    .line 1138
    .line 1139
    move-object v12, v15

    .line 1140
    goto/16 :goto_17

    .line 1141
    .line 1142
    :cond_28
    move-object v8, v5

    .line 1143
    move-object v5, v2

    .line 1144
    goto/16 :goto_11

    .line 1145
    .line 1146
    :cond_29
    move-object v15, v12

    .line 1147
    const-wide/16 v12, 0x0

    .line 1148
    .line 1149
    add-int/lit8 v9, v9, 0x1

    .line 1150
    .line 1151
    move-object v12, v15

    .line 1152
    goto/16 :goto_12

    .line 1153
    .line 1154
    :cond_2a
    if-eqz v5, :cond_39

    .line 1155
    .line 1156
    iget-wide v2, v7, Lkotlin/jvm/internal/E;->a:J

    .line 1157
    .line 1158
    new-instance v4, LU0/c;

    .line 1159
    .line 1160
    invoke-direct {v4, v2, v3}, LU0/c;-><init>(J)V

    .line 1161
    .line 1162
    .line 1163
    iget-object v2, v0, LO/N;->H:Loi/q;

    .line 1164
    .line 1165
    invoke-interface {v2, v8, v5, v4}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1166
    .line 1167
    .line 1168
    iget-wide v2, v7, Lkotlin/jvm/internal/E;->a:J

    .line 1169
    .line 1170
    new-instance v4, LU0/c;

    .line 1171
    .line 1172
    invoke-direct {v4, v2, v3}, LU0/c;-><init>(J)V

    .line 1173
    .line 1174
    .line 1175
    iget-object v2, v0, LO/N;->L:Loi/p;

    .line 1176
    .line 1177
    invoke-interface {v2, v5, v4}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1178
    .line 1179
    .line 1180
    invoke-interface {v6}, Li1/c;->R0()Li1/o;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v3

    .line 1184
    iget-wide v4, v5, Li1/x;->a:J

    .line 1185
    .line 1186
    invoke-static {v3, v4, v5}, LO/S;->h(Li1/o;J)Z

    .line 1187
    .line 1188
    .line 1189
    move-result v3

    .line 1190
    if-eqz v3, :cond_2b

    .line 1191
    .line 1192
    const/4 v4, 0x0

    .line 1193
    goto/16 :goto_2e

    .line 1194
    .line 1195
    :cond_2b
    :goto_24
    new-instance v3, Lkotlin/jvm/internal/E;

    .line 1196
    .line 1197
    invoke-direct {v3}, Lkotlin/jvm/internal/E;-><init>()V

    .line 1198
    .line 1199
    .line 1200
    iput-wide v4, v3, Lkotlin/jvm/internal/E;->a:J

    .line 1201
    .line 1202
    move-object v5, v2

    .line 1203
    move-object v2, v3

    .line 1204
    move-object v3, v6

    .line 1205
    :goto_25
    iput-object v6, v0, LO/N;->k:Ljava/lang/Object;

    .line 1206
    .line 1207
    iput-object v5, v0, LO/N;->a:Ljava/lang/Object;

    .line 1208
    .line 1209
    iput-object v3, v0, LO/N;->b:Ljava/lang/Object;

    .line 1210
    .line 1211
    iput-object v2, v0, LO/N;->c:Lkotlin/jvm/internal/E;

    .line 1212
    .line 1213
    const/4 v4, 0x0

    .line 1214
    iput-object v4, v0, LO/N;->d:Lkotlin/jvm/internal/E;

    .line 1215
    .line 1216
    iput-object v4, v0, LO/N;->e:LO/x1;

    .line 1217
    .line 1218
    iput-object v4, v0, LO/N;->f:Li1/x;

    .line 1219
    .line 1220
    const/16 v7, 0x8

    .line 1221
    .line 1222
    iput v7, v0, LO/N;->j:I

    .line 1223
    .line 1224
    sget-object v7, Li1/p;->Main:Li1/p;

    .line 1225
    .line 1226
    invoke-interface {v3, v7, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v7

    .line 1230
    if-ne v7, v1, :cond_2c

    .line 1231
    .line 1232
    :goto_26
    return-object v1

    .line 1233
    :cond_2c
    :goto_27
    check-cast v7, Li1/o;

    .line 1234
    .line 1235
    iget-object v8, v7, Li1/o;->a:Ljava/lang/Object;

    .line 1236
    .line 1237
    move-object v9, v8

    .line 1238
    check-cast v9, Ljava/util/Collection;

    .line 1239
    .line 1240
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 1241
    .line 1242
    .line 1243
    move-result v9

    .line 1244
    const/4 v10, 0x0

    .line 1245
    :goto_28
    if-ge v10, v9, :cond_2e

    .line 1246
    .line 1247
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v11

    .line 1251
    move-object v12, v11

    .line 1252
    check-cast v12, Li1/x;

    .line 1253
    .line 1254
    iget-wide v12, v12, Li1/x;->a:J

    .line 1255
    .line 1256
    iget-wide v14, v2, Lkotlin/jvm/internal/E;->a:J

    .line 1257
    .line 1258
    invoke-static {v12, v13, v14, v15}, Li1/w;->a(JJ)Z

    .line 1259
    .line 1260
    .line 1261
    move-result v12

    .line 1262
    if-eqz v12, :cond_2d

    .line 1263
    .line 1264
    goto :goto_29

    .line 1265
    :cond_2d
    add-int/lit8 v10, v10, 0x1

    .line 1266
    .line 1267
    goto :goto_28

    .line 1268
    :cond_2e
    move-object v11, v4

    .line 1269
    :goto_29
    move-object v8, v11

    .line 1270
    check-cast v8, Li1/x;

    .line 1271
    .line 1272
    if-nez v8, :cond_2f

    .line 1273
    .line 1274
    move-object v3, v4

    .line 1275
    const/4 v7, 0x1

    .line 1276
    goto :goto_2d

    .line 1277
    :cond_2f
    invoke-static {v8}, LOc/c;->g(Li1/x;)Z

    .line 1278
    .line 1279
    .line 1280
    move-result v9

    .line 1281
    if-eqz v9, :cond_33

    .line 1282
    .line 1283
    iget-object v7, v7, Li1/o;->a:Ljava/lang/Object;

    .line 1284
    .line 1285
    move-object v9, v7

    .line 1286
    check-cast v9, Ljava/util/Collection;

    .line 1287
    .line 1288
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 1289
    .line 1290
    .line 1291
    move-result v9

    .line 1292
    const/4 v10, 0x0

    .line 1293
    :goto_2a
    if-ge v10, v9, :cond_31

    .line 1294
    .line 1295
    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v11

    .line 1299
    move-object v12, v11

    .line 1300
    check-cast v12, Li1/x;

    .line 1301
    .line 1302
    iget-boolean v12, v12, Li1/x;->d:Z

    .line 1303
    .line 1304
    if-eqz v12, :cond_30

    .line 1305
    .line 1306
    goto :goto_2b

    .line 1307
    :cond_30
    add-int/lit8 v10, v10, 0x1

    .line 1308
    .line 1309
    goto :goto_2a

    .line 1310
    :cond_31
    move-object v11, v4

    .line 1311
    :goto_2b
    check-cast v11, Li1/x;

    .line 1312
    .line 1313
    if-nez v11, :cond_32

    .line 1314
    .line 1315
    const/4 v7, 0x1

    .line 1316
    goto :goto_2c

    .line 1317
    :cond_32
    iget-wide v7, v11, Li1/x;->a:J

    .line 1318
    .line 1319
    iput-wide v7, v2, Lkotlin/jvm/internal/E;->a:J

    .line 1320
    .line 1321
    const/4 v7, 0x1

    .line 1322
    goto :goto_25

    .line 1323
    :cond_33
    const/4 v7, 0x1

    .line 1324
    invoke-static {v8, v7}, LOc/c;->m(Li1/x;Z)J

    .line 1325
    .line 1326
    .line 1327
    move-result-wide v9

    .line 1328
    invoke-static {v9, v10}, LU0/c;->c(J)F

    .line 1329
    .line 1330
    .line 1331
    move-result v9

    .line 1332
    const/4 v10, 0x0

    .line 1333
    cmpg-float v9, v9, v10

    .line 1334
    .line 1335
    if-nez v9, :cond_34

    .line 1336
    .line 1337
    goto/16 :goto_25

    .line 1338
    .line 1339
    :cond_34
    :goto_2c
    move-object v3, v8

    .line 1340
    :goto_2d
    if-nez v3, :cond_35

    .line 1341
    .line 1342
    goto :goto_2e

    .line 1343
    :cond_35
    invoke-virtual {v3}, Li1/x;->b()Z

    .line 1344
    .line 1345
    .line 1346
    move-result v2

    .line 1347
    if-eqz v2, :cond_36

    .line 1348
    .line 1349
    goto :goto_2e

    .line 1350
    :cond_36
    invoke-static {v3}, LOc/c;->g(Li1/x;)Z

    .line 1351
    .line 1352
    .line 1353
    move-result v2

    .line 1354
    if-eqz v2, :cond_38

    .line 1355
    .line 1356
    move-object v4, v3

    .line 1357
    :goto_2e
    if-nez v4, :cond_37

    .line 1358
    .line 1359
    iget-object v0, v0, LO/N;->M:Loi/a;

    .line 1360
    .line 1361
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 1362
    .line 1363
    .line 1364
    goto :goto_2f

    .line 1365
    :cond_37
    iget-object v0, v0, LO/N;->Q:Loi/l;

    .line 1366
    .line 1367
    invoke-interface {v0, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1368
    .line 1369
    .line 1370
    goto :goto_2f

    .line 1371
    :cond_38
    const/4 v2, 0x0

    .line 1372
    invoke-static {v3, v2}, LOc/c;->m(Li1/x;Z)J

    .line 1373
    .line 1374
    .line 1375
    move-result-wide v8

    .line 1376
    new-instance v10, LU0/c;

    .line 1377
    .line 1378
    invoke-direct {v10, v8, v9}, LU0/c;-><init>(J)V

    .line 1379
    .line 1380
    .line 1381
    invoke-interface {v5, v3, v10}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1382
    .line 1383
    .line 1384
    invoke-virtual {v3}, Li1/x;->a()V

    .line 1385
    .line 1386
    .line 1387
    iget-wide v8, v3, Li1/x;->a:J

    .line 1388
    .line 1389
    move-object v2, v5

    .line 1390
    move-wide v4, v8

    .line 1391
    goto/16 :goto_24

    .line 1392
    .line 1393
    :cond_39
    :goto_2f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1394
    .line 1395
    return-object v0

    .line 1396
    nop

    .line 1397
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
