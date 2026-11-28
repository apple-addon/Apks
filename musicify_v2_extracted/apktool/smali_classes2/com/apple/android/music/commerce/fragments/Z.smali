.class public final synthetic Lcom/apple/android/music/commerce/fragments/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/Z;->a:I

    iput-object p3, p0, Lcom/apple/android/music/commerce/fragments/Z;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 2
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/Z;->a:I

    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/Z;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/commerce/fragments/Z;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/Z;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/replayinapp/a;

    .line 10
    .line 11
    check-cast p2, Landroid/os/Bundle;

    .line 12
    .line 13
    const-string p0, "assetKind"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string p0, "extras"

    .line 19
    .line 20
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string p0, "KEY_RELATIONSHIP_TITLE"

    .line 24
    .line 25
    invoke-virtual {p2, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-string v2, "KEY_SHELF_INDEX"

    .line 30
    .line 31
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    sget v2, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 36
    .line 37
    check-cast v1, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getSelectedTabStateFlow()LQj/x0;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Lwa/B0;

    .line 52
    .line 53
    invoke-static {p2, p0}, Lcom/apple/android/music/metrics/c;->e(ILjava/lang/String;)Ljava/util/HashMap;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {v1}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    iput-object p0, p2, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 62
    .line 63
    sget-object p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a$a;->a:[I

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    aget p0, p0, p2

    .line 70
    .line 71
    const/4 p2, 0x0

    .line 72
    if-eq p0, v0, :cond_7

    .line 73
    .line 74
    const/4 v0, 0x2

    .line 75
    if-eq p0, v0, :cond_5

    .line 76
    .line 77
    const/4 v0, 0x3

    .line 78
    if-eq p0, v0, :cond_3

    .line 79
    .line 80
    const/4 v0, 0x4

    .line 81
    if-eq p0, v0, :cond_1

    .line 82
    .line 83
    :cond_0
    move-object p0, p2

    .line 84
    goto/16 :goto_4

    .line 85
    .line 86
    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-eqz p0, :cond_0

    .line 91
    .line 92
    if-eqz v2, :cond_2

    .line 93
    .line 94
    invoke-interface {v2}, Lwa/B0;->getYear()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    goto :goto_0

    .line 103
    :cond_2
    move-object v0, p2

    .line 104
    :goto_0
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const v3, 0x7f1408a5

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v3, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    goto :goto_4

    .line 120
    :cond_3
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-eqz p0, :cond_0

    .line 125
    .line 126
    if-eqz v2, :cond_4

    .line 127
    .line 128
    invoke-interface {v2}, Lwa/B0;->getYear()I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    goto :goto_1

    .line 137
    :cond_4
    move-object v0, p2

    .line 138
    :goto_1
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const v3, 0x7f14088e

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, v3, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    goto :goto_4

    .line 154
    :cond_5
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    if-eqz p0, :cond_0

    .line 159
    .line 160
    if-eqz v2, :cond_6

    .line 161
    .line 162
    invoke-interface {v2}, Lwa/B0;->getYear()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    goto :goto_2

    .line 171
    :cond_6
    move-object v0, p2

    .line 172
    :goto_2
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    const v3, 0x7f140890

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0, v3, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    goto :goto_4

    .line 188
    :cond_7
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    if-eqz p0, :cond_0

    .line 193
    .line 194
    if-eqz v2, :cond_8

    .line 195
    .line 196
    invoke-interface {v2}, Lwa/B0;->getYear()I

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    goto :goto_3

    .line 205
    :cond_8
    move-object v0, p2

    .line 206
    :goto_3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    const v3, 0x7f1408a7

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, v3, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    :goto_4
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-static {v0, p0}, Lcom/apple/android/music/metrics/b;->L(Landroid/content/Context;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    if-nez v2, :cond_a

    .line 229
    .line 230
    new-instance p0, Lcom/apple/android/music/ui/modal/a;

    .line 231
    .line 232
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    if-eqz p1, :cond_9

    .line 237
    .line 238
    const v0, 0x7f140891

    .line 239
    .line 240
    .line 241
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    goto :goto_5

    .line 246
    :cond_9
    move-object p1, p2

    .line 247
    :goto_5
    new-instance v0, Lcom/apple/android/music/library2/q;

    .line 248
    .line 249
    const/4 v2, 0x6

    .line 250
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/library2/q;-><init>(Ljava/lang/Object;I)V

    .line 251
    .line 252
    .line 253
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1, p0}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 257
    .line 258
    .line 259
    goto :goto_6

    .line 260
    :cond_a
    invoke-virtual {v1, v2, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->u1(Lwa/B0;Lcom/apple/android/music/replayinapp/a;)V

    .line 261
    .line 262
    .line 263
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 264
    .line 265
    return-object p0

    .line 266
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 267
    .line 268
    check-cast p2, Ljava/lang/Integer;

    .line 269
    .line 270
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 271
    .line 272
    .line 273
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 274
    .line 275
    .line 276
    move-result p0

    .line 277
    check-cast v1, Lmc/s;

    .line 278
    .line 279
    invoke-virtual {v1, p1, p0}, Lmc/s;->f1(Lz0/n;I)V

    .line 280
    .line 281
    .line 282
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 283
    .line 284
    return-object p0

    .line 285
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 286
    .line 287
    check-cast p2, Ljava/lang/Integer;

    .line 288
    .line 289
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 290
    .line 291
    .line 292
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 293
    .line 294
    .line 295
    move-result p0

    .line 296
    check-cast v1, LN8/d;

    .line 297
    .line 298
    invoke-static {v1, p1, p0}, Lue/a;->b(LN8/d;Lz0/n;I)V

    .line 299
    .line 300
    .line 301
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 302
    .line 303
    return-object p0

    .line 304
    :pswitch_2
    check-cast p1, Lz0/n;

    .line 305
    .line 306
    check-cast p2, Ljava/lang/Integer;

    .line 307
    .line 308
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 312
    .line 313
    .line 314
    move-result p0

    .line 315
    check-cast v1, Lcom/apple/android/music/ui/modal/X;

    .line 316
    .line 317
    invoke-static {v1, p1, p0}, Lcom/apple/android/music/ui/modal/ContextMenuImageKt;->a(Lcom/apple/android/music/ui/modal/X;Lz0/n;I)V

    .line 318
    .line 319
    .line 320
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 321
    .line 322
    return-object p0

    .line 323
    :pswitch_3
    check-cast p1, Lz0/n;

    .line 324
    .line 325
    check-cast p2, Ljava/lang/Integer;

    .line 326
    .line 327
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 328
    .line 329
    .line 330
    sget p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 331
    .line 332
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 333
    .line 334
    .line 335
    move-result p0

    .line 336
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 337
    .line 338
    invoke-virtual {v1, p1, p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->w1(Lz0/n;I)V

    .line 339
    .line 340
    .line 341
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 342
    .line 343
    return-object p0

    .line 344
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 345
    .line 346
    check-cast p2, LNj/G;

    .line 347
    .line 348
    const-string p0, "cause"

    .line 349
    .line 350
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    const-string p0, "<unused var>"

    .line 354
    .line 355
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    const/4 p0, 0x0

    .line 359
    check-cast v1, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;

    .line 360
    .line 361
    invoke-virtual {v1, p0, p0}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 362
    .line 363
    .line 364
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 365
    .line 366
    return-object p0

    .line 367
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
