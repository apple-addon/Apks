.class public final synthetic LK/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/model/BaseContentItem;J)V
    .locals 0

    .line 1
    const/4 p2, 0x1

    iput p2, p0, LK/b0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LK/b0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LK/b0;->a:I

    iput-object p1, p0, LK/b0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    iget-object v4, p0, LK/b0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LK/b0;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, LV0/M;

    .line 13
    .line 14
    const-string p0, "$this$graphicsLayer"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v2}, LV0/M;->P(I)V

    .line 20
    .line 21
    .line 22
    check-cast v4, Lz0/D1;

    .line 23
    .line 24
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Ljava/lang/Number;

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_0
    check-cast p1, Lw0/y1;

    .line 41
    .line 42
    iget p0, p1, Lw0/y1;->a:I

    .line 43
    .line 44
    check-cast v4, Lw0/p1;

    .line 45
    .line 46
    invoke-virtual {v4}, Lw0/p1;->d()Ljava/lang/Long;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v0

    .line 56
    iget-object p1, v4, Lw0/p1;->c:Lx0/N;

    .line 57
    .line 58
    invoke-virtual {p1, v0, v1}, Lx0/N;->f(J)Lx0/P;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-wide v0, p1, Lx0/P;->e:J

    .line 63
    .line 64
    invoke-virtual {v4, v0, v1}, Lw0/p1;->e(J)V

    .line 65
    .line 66
    .line 67
    :cond_0
    iget-object p1, v4, Lw0/p1;->h:Lz0/C0;

    .line 68
    .line 69
    new-instance v0, Lw0/y1;

    .line 70
    .line 71
    invoke-direct {v0, p0}, Lw0/y1;-><init>(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_1
    check-cast p1, LV0/M;

    .line 81
    .line 82
    check-cast v4, Loi/a;

    .line 83
    .line 84
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Ljava/lang/Number;

    .line 89
    .line 90
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 95
    .line 96
    .line 97
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0

    .line 100
    :pswitch_2
    move-object v0, p1

    .line 101
    check-cast v0, LX0/c;

    .line 102
    .line 103
    const-string p0, "$this$drawWithContent"

    .line 104
    .line 105
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v0}, LX0/c;->Z1()V

    .line 109
    .line 110
    .line 111
    check-cast v4, Lla/D1;

    .line 112
    .line 113
    iget-object v1, v4, Lla/D1;->a:LV0/v;

    .line 114
    .line 115
    const/4 v8, 0x0

    .line 116
    const/4 v9, 0x0

    .line 117
    const-wide/16 v2, 0x0

    .line 118
    .line 119
    const-wide/16 v4, 0x0

    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    const/4 v7, 0x0

    .line 123
    const/16 v10, 0x7e

    .line 124
    .line 125
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 126
    .line 127
    .line 128
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0

    .line 131
    :pswitch_3
    check-cast p1, Lb0/N0;

    .line 132
    .line 133
    check-cast v4, Ll0/b1;

    .line 134
    .line 135
    invoke-virtual {v4}, LO0/i$c;->f2()LNj/G;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    sget-object v0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 140
    .line 141
    new-instance v1, Ll0/c1;

    .line 142
    .line 143
    invoke-direct {v1, p1, v4, v3}, Ll0/c1;-><init>(Lb0/N0;Ll0/b1;Lkotlin/coroutines/Continuation;)V

    .line 144
    .line 145
    .line 146
    invoke-static {p0, v3, v0, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 147
    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_4
    check-cast p1, Landroidx/databinding/ViewDataBinding;

    .line 153
    .line 154
    const-string p0, "$this$splitIntoCharacters"

    .line 155
    .line 156
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    check-cast v4, Lcom/apple/android/music/player/A;

    .line 160
    .line 161
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    invoke-static {p1}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    return-object p0

    .line 169
    :pswitch_5
    check-cast p1, Lw6/c;

    .line 170
    .line 171
    sget p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 172
    .line 173
    if-eqz p1, :cond_1

    .line 174
    .line 175
    iget-object v3, p1, Lw6/c;->a:Lw6/c$a;

    .line 176
    .line 177
    :cond_1
    sget-object p0, Lw6/c$a;->REVISION_NUMBER_UPDATE:Lw6/c$a;

    .line 178
    .line 179
    if-ne v3, p0, :cond_2

    .line 180
    .line 181
    instance-of p0, p1, Lw6/a;

    .line 182
    .line 183
    if-eqz p0, :cond_2

    .line 184
    .line 185
    check-cast p1, Lw6/a;

    .line 186
    .line 187
    iget-wide v2, p1, Lw6/a;->b:J

    .line 188
    .line 189
    iget-wide p0, p1, Lw6/a;->c:J

    .line 190
    .line 191
    cmp-long p0, p0, v2

    .line 192
    .line 193
    if-lez p0, :cond_2

    .line 194
    .line 195
    check-cast v4, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 196
    .line 197
    invoke-interface {v4, v1}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 198
    .line 199
    .line 200
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 201
    .line 202
    return-object p0

    .line 203
    :pswitch_6
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 204
    .line 205
    check-cast p1, Lkotlin/Pair;

    .line 206
    .line 207
    invoke-static {v4, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->s1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/Pair;)Lkotlin/Unit;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    return-object p0

    .line 212
    :pswitch_7
    check-cast p1, Le/t;

    .line 213
    .line 214
    sget p0, Lb9/b;->d:I

    .line 215
    .line 216
    const-string p0, "$this$addCallback"

    .line 217
    .line 218
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    new-instance v5, Lcom/apple/android/music/ui/modal/V;

    .line 222
    .line 223
    check-cast v4, Lb9/b;

    .line 224
    .line 225
    const p0, 0x7f14016c

    .line 226
    .line 227
    .line 228
    invoke-virtual {v4, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    const p0, 0x7f14016b

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    new-instance p0, Lcom/apple/android/music/ui/modal/V$b;

    .line 240
    .line 241
    const p1, 0x7f140797

    .line 242
    .line 243
    .line 244
    invoke-virtual {v4, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    const-string v1, "getString(...)"

    .line 249
    .line 250
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    const/4 v2, 0x6

    .line 254
    invoke-direct {p0, p1, v3, v2}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 255
    .line 256
    .line 257
    new-instance p1, Lcom/apple/android/music/ui/modal/V$b;

    .line 258
    .line 259
    const v2, 0x7f140bf3

    .line 260
    .line 261
    .line 262
    invoke-virtual {v4, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    new-instance v1, LI/s0;

    .line 270
    .line 271
    invoke-direct {v1, v4, v0}, LI/s0;-><init>(Ljava/lang/Object;I)V

    .line 272
    .line 273
    .line 274
    invoke-direct {p1, v2, v1, v0}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 275
    .line 276
    .line 277
    filled-new-array {p0, p1}, [Lcom/apple/android/music/ui/modal/V$b;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 282
    .line 283
    .line 284
    move-result-object v8

    .line 285
    const/16 v10, 0x38

    .line 286
    .line 287
    const/4 v9, 0x0

    .line 288
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v4, v5}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 292
    .line 293
    .line 294
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 295
    .line 296
    return-object p0

    .line 297
    :pswitch_8
    check-cast p1, Lz0/S;

    .line 298
    .line 299
    new-instance p0, LW/G;

    .line 300
    .line 301
    check-cast v4, LW/H$a;

    .line 302
    .line 303
    invoke-direct {p0, v4, v1}, LW/G;-><init>(Ljava/lang/Object;I)V

    .line 304
    .line 305
    .line 306
    return-object p0

    .line 307
    :pswitch_9
    check-cast p1, Ljava/lang/Integer;

    .line 308
    .line 309
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 310
    .line 311
    .line 312
    check-cast v4, Ljava/lang/String;

    .line 313
    .line 314
    return-object v4

    .line 315
    :pswitch_a
    check-cast p1, Ljava/lang/Throwable;

    .line 316
    .line 317
    const-string p0, "e"

    .line 318
    .line 319
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    check-cast v4, Lcom/apple/android/music/model/BaseContentItem;

    .line 323
    .line 324
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    return-object v3

    .line 331
    :pswitch_b
    check-cast p1, LU0/c;

    .line 332
    .line 333
    check-cast v4, LK/Z;

    .line 334
    .line 335
    iget-boolean p0, v4, LK/c;->X:Z

    .line 336
    .line 337
    if-eqz p0, :cond_3

    .line 338
    .line 339
    iget-object p0, v4, LK/c;->Y:Loi/a;

    .line 340
    .line 341
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 345
    .line 346
    return-object p0

    .line 347
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
