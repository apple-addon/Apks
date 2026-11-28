.class public final Landroidx/glance/appwidget/AsyncRequestWorker$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/glance/appwidget/AsyncRequestWorker;->doWork(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Landroidx/work/c$a;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.glance.appwidget.AsyncRequestWorker$doWork$2"
    f = "AsyncRequestWorker.kt"
    l = {
        0x3e,
        0x44,
        0x4a,
        0x4f,
        0x58,
        0x5d
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/glance/appwidget/AsyncRequestWorker;


# direct methods
.method public constructor <init>(Landroidx/glance/appwidget/AsyncRequestWorker;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/glance/appwidget/AsyncRequestWorker;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/glance/appwidget/AsyncRequestWorker$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/glance/appwidget/AsyncRequestWorker$b;->c:Landroidx/glance/appwidget/AsyncRequestWorker;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Landroidx/glance/appwidget/AsyncRequestWorker$b;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/glance/appwidget/AsyncRequestWorker$b;->c:Landroidx/glance/appwidget/AsyncRequestWorker;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Landroidx/glance/appwidget/AsyncRequestWorker$b;-><init>(Landroidx/glance/appwidget/AsyncRequestWorker;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Landroidx/glance/appwidget/AsyncRequestWorker$b;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/AsyncRequestWorker$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/glance/appwidget/AsyncRequestWorker$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/AsyncRequestWorker$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/glance/appwidget/AsyncRequestWorker$b;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 11
    .line 12
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0

    .line 16
    :pswitch_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_4

    .line 20
    .line 21
    :pswitch_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Landroidx/glance/appwidget/AsyncRequestWorker$b;->b:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v2, p1

    .line 27
    check-cast v2, LNj/G;

    .line 28
    .line 29
    iget-object p1, p0, Landroidx/glance/appwidget/AsyncRequestWorker$b;->c:Landroidx/glance/appwidget/AsyncRequestWorker;

    .line 30
    .line 31
    iget-object v1, p1, Landroidx/glance/appwidget/AsyncRequestWorker;->b:Lc3/b;

    .line 32
    .line 33
    invoke-virtual {v1}, Lc3/b;->H()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    invoke-virtual {v1}, Lc3/b;->B()Lc3/b$g;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Lc3/b$g;->v()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {v3}, Landroidx/glance/appwidget/AsyncRequestWorker$a;->a(Ljava/lang/String;)Landroidx/glance/appwidget/a;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    if-eqz v3, :cond_9

    .line 52
    .line 53
    invoke-virtual {p1}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v1}, Lc3/b$g;->t()Landroidx/glance/appwidget/protobuf/z$d;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v1}, Lbi/v;->L0(Ljava/util/Collection;)[I

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const/4 v4, 0x1

    .line 66
    iput v4, p0, Landroidx/glance/appwidget/AsyncRequestWorker$b;->a:I

    .line 67
    .line 68
    invoke-virtual {v3, v2, p1, v1, p0}, Landroidx/glance/appwidget/a;->d(LNj/G;Landroid/content/Context;[ILgi/i;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-ne p0, v0, :cond_9

    .line 73
    .line 74
    goto/16 :goto_3

    .line 75
    .line 76
    :cond_0
    invoke-virtual {v1}, Lc3/b;->C()Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_1

    .line 81
    .line 82
    invoke-virtual {v1}, Lc3/b;->x()Lc3/b$b;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1}, Lc3/b$b;->v()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-static {v3}, Landroidx/glance/appwidget/AsyncRequestWorker$a;->a(Ljava/lang/String;)Landroidx/glance/appwidget/a;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    if-eqz v3, :cond_9

    .line 95
    .line 96
    invoke-virtual {p1}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v1}, Lc3/b$b;->t()Landroidx/glance/appwidget/protobuf/z$d;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {v1}, Lbi/v;->L0(Ljava/util/Collection;)[I

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    const/4 v4, 0x2

    .line 109
    iput v4, p0, Landroidx/glance/appwidget/AsyncRequestWorker$b;->a:I

    .line 110
    .line 111
    invoke-virtual {v3, v2, p1, v1, p0}, Landroidx/glance/appwidget/a;->a(LNj/G;Landroid/content/Context;[ILgi/c;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-ne p0, v0, :cond_9

    .line 116
    .line 117
    goto/16 :goto_3

    .line 118
    .line 119
    :cond_1
    invoke-virtual {v1}, Lc3/b;->D()Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-eqz v3, :cond_2

    .line 124
    .line 125
    invoke-virtual {v1}, Lc3/b;->y()Lc3/b$c;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v1}, Lc3/b$c;->x()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-static {v3}, Landroidx/glance/appwidget/AsyncRequestWorker$a;->a(Ljava/lang/String;)Landroidx/glance/appwidget/a;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    if-eqz v3, :cond_9

    .line 138
    .line 139
    move-object v4, v1

    .line 140
    move-object v1, v3

    .line 141
    invoke-virtual {p1}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    move-object p1, v4

    .line 146
    invoke-virtual {p1}, Lc3/b$c;->v()I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    invoke-virtual {p1}, Lc3/b$c;->u()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    const/4 p1, 0x3

    .line 155
    iput p1, p0, Landroidx/glance/appwidget/AsyncRequestWorker$b;->a:I

    .line 156
    .line 157
    move-object v6, p0

    .line 158
    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/a;->b(LNj/G;Landroid/content/Context;ILjava/lang/String;Lgi/i;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-ne p0, v0, :cond_9

    .line 163
    .line 164
    goto/16 :goto_3

    .line 165
    .line 166
    :cond_2
    move-object v6, p0

    .line 167
    invoke-virtual {v1}, Lc3/b;->G()Z

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    const/4 v3, 0x0

    .line 172
    if-eqz p0, :cond_6

    .line 173
    .line 174
    invoke-virtual {v1}, Lc3/b;->A()Lc3/b$f;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-virtual {p1}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Lc3/b$f;->v()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p0}, Lc3/b$f;->u()Landroidx/glance/appwidget/protobuf/i;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/i;->size()I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-nez v1, :cond_3

    .line 194
    .line 195
    sget-object p0, Landroidx/glance/appwidget/protobuf/z;->b:[B

    .line 196
    .line 197
    goto :goto_0

    .line 198
    :cond_3
    new-array v2, v1, [B

    .line 199
    .line 200
    invoke-virtual {p0, v1, v2}, Landroidx/glance/appwidget/protobuf/i;->g(I[B)V

    .line 201
    .line 202
    .line 203
    move-object p0, v2

    .line 204
    :goto_0
    sget v1, Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;->a:I

    .line 205
    .line 206
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    array-length v2, p0

    .line 211
    invoke-virtual {v1, p0, v3, v2}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 215
    .line 216
    .line 217
    sget-object p0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 218
    .line 219
    invoke-interface {p0, v1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    check-cast p0, Landroid/os/Bundle;

    .line 224
    .line 225
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 226
    .line 227
    .line 228
    invoke-static {p0}, Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver$a;->b(Landroid/os/Bundle;)LY2/f;

    .line 229
    .line 230
    .line 231
    const/4 p0, 0x4

    .line 232
    iput p0, v6, Landroidx/glance/appwidget/AsyncRequestWorker$b;->a:I

    .line 233
    .line 234
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    const-class p1, La3/a;

    .line 239
    .line 240
    invoke-virtual {p1, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-eqz p1, :cond_5

    .line 245
    .line 246
    new-array p1, v3, [Ljava/lang/Class;

    .line 247
    .line 248
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    new-array p1, v3, [Ljava/lang/Object;

    .line 253
    .line 254
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    const-string p1, "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback"

    .line 259
    .line 260
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    check-cast p0, La3/a;

    .line 264
    .line 265
    invoke-interface {p0}, La3/a;->a()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    if-ne p0, v0, :cond_4

    .line 270
    .line 271
    goto :goto_1

    .line 272
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 273
    .line 274
    :goto_1
    if-ne p0, v0, :cond_9

    .line 275
    .line 276
    goto/16 :goto_3

    .line 277
    .line 278
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 279
    .line 280
    const-string p1, "Provided class must implement ActionCallback."

    .line 281
    .line 282
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    throw p0

    .line 286
    :cond_6
    invoke-virtual {v1}, Lc3/b;->E()Z

    .line 287
    .line 288
    .line 289
    move-result p0

    .line 290
    if-eqz p0, :cond_7

    .line 291
    .line 292
    new-instance p0, LZ2/j0;

    .line 293
    .line 294
    invoke-virtual {p1}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    invoke-direct {p0, p1}, LZ2/j0;-><init>(Landroid/content/Context;)V

    .line 299
    .line 300
    .line 301
    const/4 p1, 0x5

    .line 302
    iput p1, v6, Landroidx/glance/appwidget/AsyncRequestWorker$b;->a:I

    .line 303
    .line 304
    invoke-virtual {p0, v6}, LZ2/j0;->a(Lgi/i;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    if-ne p0, v0, :cond_9

    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_7
    invoke-virtual {v1}, Lc3/b;->F()Z

    .line 312
    .line 313
    .line 314
    move-result p0

    .line 315
    if-eqz p0, :cond_9

    .line 316
    .line 317
    invoke-virtual {v1}, Lc3/b;->z()Lc3/b$e;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    invoke-virtual {p0}, Lc3/b$e;->x()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    invoke-static {v1}, Landroidx/glance/appwidget/AsyncRequestWorker$a;->a(Ljava/lang/String;)Landroidx/glance/appwidget/a;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    if-eqz v1, :cond_9

    .line 330
    .line 331
    invoke-virtual {p1}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    invoke-virtual {p0}, Lc3/b$e;->u()I

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    invoke-virtual {p0}, Lc3/b$e;->v()Landroidx/glance/appwidget/protobuf/i;

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/i;->size()I

    .line 344
    .line 345
    .line 346
    move-result v5

    .line 347
    if-nez v5, :cond_8

    .line 348
    .line 349
    sget-object p0, Landroidx/glance/appwidget/protobuf/z;->b:[B

    .line 350
    .line 351
    goto :goto_2

    .line 352
    :cond_8
    new-array v7, v5, [B

    .line 353
    .line 354
    invoke-virtual {p0, v5, v7}, Landroidx/glance/appwidget/protobuf/i;->g(I[B)V

    .line 355
    .line 356
    .line 357
    move-object p0, v7

    .line 358
    :goto_2
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    array-length v7, p0

    .line 363
    invoke-virtual {v5, p0, v3, v7}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v5, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 367
    .line 368
    .line 369
    sget-object p0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 370
    .line 371
    invoke-interface {p0, v5}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    check-cast p0, Landroid/os/Bundle;

    .line 376
    .line 377
    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    .line 378
    .line 379
    .line 380
    const/4 v3, 0x6

    .line 381
    iput v3, v6, Landroidx/glance/appwidget/AsyncRequestWorker$b;->a:I

    .line 382
    .line 383
    move-object v5, p0

    .line 384
    move-object v3, p1

    .line 385
    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/a;->c(LNj/G;Landroid/content/Context;ILandroid/os/Bundle;Lgi/i;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object p0

    .line 389
    if-ne p0, v0, :cond_9

    .line 390
    .line 391
    :goto_3
    return-object v0

    .line 392
    :cond_9
    :goto_4
    new-instance p0, Landroidx/work/c$a$c;

    .line 393
    .line 394
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 395
    .line 396
    .line 397
    return-object p0

    .line 398
    nop

    .line 399
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
