.class public final synthetic LO4/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LO4/C;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO4/C;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LO4/C;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LO4/C;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget p0, Lx0/G0;->f:F

    .line 11
    .line 12
    sget v0, Lx0/G0;->g:F

    .line 13
    .line 14
    check-cast v2, Lx0/G0$b;

    .line 15
    .line 16
    invoke-virtual {v2}, Lx0/G0$b;->invoke()F

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-static {p0, v0, v1}, LO1/q;->m(FFF)F

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    new-instance v0, LO1/f;

    .line 25
    .line 26
    invoke-direct {v0, p0}, LO1/f;-><init>(F)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :pswitch_0
    check-cast v2, Lq0/j;

    .line 31
    .line 32
    iget-object p0, v2, Lq0/j;->i:Lz0/C0;

    .line 33
    .line 34
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-nez p0, :cond_9

    .line 39
    .line 40
    iget-object p0, v2, Lq0/j;->g:Lz0/z0;

    .line 41
    .line 42
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    iget-object v4, v2, Lq0/j;->e:Lz0/C0;

    .line 51
    .line 52
    if-nez v3, :cond_8

    .line 53
    .line 54
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v2}, Lq0/j;->b()Lq0/J;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-interface {v4, v3}, Lq0/J;->c(Ljava/lang/Object;)F

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    iget-object v6, v2, Lq0/j;->b:LCk/h0;

    .line 67
    .line 68
    invoke-virtual {v6}, LCk/h0;->invoke()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    check-cast v6, Ljava/lang/Number;

    .line 73
    .line 74
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    cmpg-float v7, v5, p0

    .line 79
    .line 80
    if-nez v7, :cond_0

    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :cond_0
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    if-eqz v8, :cond_1

    .line 89
    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :cond_1
    iget-object v2, v2, Lq0/j;->a:LSb/N2;

    .line 93
    .line 94
    if-gez v7, :cond_4

    .line 95
    .line 96
    cmpl-float v0, v0, v6

    .line 97
    .line 98
    if-ltz v0, :cond_2

    .line 99
    .line 100
    invoke-interface {v4, p0, v1}, Lq0/J;->a(FZ)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_1

    .line 108
    .line 109
    :cond_2
    invoke-interface {v4, p0, v1}, Lq0/J;->a(FZ)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v4, v0}, Lq0/J;->c(Ljava/lang/Object;)F

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    sub-float/2addr v1, v5

    .line 121
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v2, v1}, LSb/N2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    check-cast v1, Ljava/lang/Number;

    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    add-float/2addr v1, v5

    .line 144
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    cmpg-float p0, p0, v1

    .line 149
    .line 150
    if-gez p0, :cond_3

    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_3
    move-object p0, v0

    .line 154
    goto :goto_1

    .line 155
    :cond_4
    neg-float v1, v6

    .line 156
    cmpg-float v1, v0, v1

    .line 157
    .line 158
    const/4 v6, 0x0

    .line 159
    if-gtz v1, :cond_5

    .line 160
    .line 161
    invoke-interface {v4, p0, v6}, Lq0/J;->a(FZ)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_5
    invoke-interface {v4, p0, v6}, Lq0/J;->a(FZ)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-interface {v4, v1}, Lq0/J;->c(Ljava/lang/Object;)F

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    sub-float v4, v5, v4

    .line 181
    .line 182
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-virtual {v2, v4}, LSb/N2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    check-cast v2, Ljava/lang/Number;

    .line 195
    .line 196
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    sub-float/2addr v5, v2

    .line 205
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    cmpg-float v0, p0, v0

    .line 210
    .line 211
    if-gez v0, :cond_6

    .line 212
    .line 213
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 214
    .line 215
    .line 216
    move-result p0

    .line 217
    cmpg-float p0, p0, v2

    .line 218
    .line 219
    if-gez p0, :cond_7

    .line 220
    .line 221
    goto :goto_0

    .line 222
    :cond_6
    cmpl-float p0, p0, v2

    .line 223
    .line 224
    if-lez p0, :cond_7

    .line 225
    .line 226
    :goto_0
    move-object p0, v3

    .line 227
    goto :goto_1

    .line 228
    :cond_7
    move-object p0, v1

    .line 229
    goto :goto_1

    .line 230
    :cond_8
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    :cond_9
    :goto_1
    return-object p0

    .line 235
    :pswitch_1
    check-cast v2, Ljava/lang/Throwable;

    .line 236
    .line 237
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    const-string v0, "accept: onclick setSocialProfileAdditionalSettings error "

    .line 242
    .line 243
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    return-object p0

    .line 248
    :pswitch_2
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 249
    .line 250
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 251
    .line 252
    new-instance v5, Landroid/os/Bundle;

    .line 253
    .line 254
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 255
    .line 256
    .line 257
    const-string p0, "is.fragment.standalone"

    .line 258
    .line 259
    invoke-virtual {v5, p0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 260
    .line 261
    .line 262
    const-string p0, "pageContext"

    .line 263
    .line 264
    const-string v0, "Profile"

    .line 265
    .line 266
    invoke-virtual {v5, p0, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    const/4 v6, 0x0

    .line 274
    const/4 v7, 0x0

    .line 275
    const v4, 0x7f0a0a0b

    .line 276
    .line 277
    .line 278
    const/16 v8, 0xc

    .line 279
    .line 280
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 281
    .line 282
    .line 283
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 284
    .line 285
    return-object p0

    .line 286
    :pswitch_3
    check-cast v2, Lcom/apple/android/music/radio2/w;

    .line 287
    .line 288
    invoke-static {v2}, Lcom/apple/android/music/radio2/w;->v1(Lcom/apple/android/music/radio2/w;)Lkotlin/Unit;

    .line 289
    .line 290
    .line 291
    move-result-object p0

    .line 292
    return-object p0

    .line 293
    :pswitch_4
    new-instance p0, Landroidx/lifecycle/MediatorLiveData;

    .line 294
    .line 295
    invoke-direct {p0}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 296
    .line 297
    .line 298
    new-instance v0, Lcom/apple/android/music/commerce/fragments/e;

    .line 299
    .line 300
    check-cast v2, Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 301
    .line 302
    invoke-direct {v0, v2, v1}, Lcom/apple/android/music/commerce/fragments/e;-><init>(Ljava/lang/Object;I)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {p0, v0}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 306
    .line 307
    .line 308
    return-object p0

    .line 309
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 310
    .line 311
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 312
    .line 313
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 314
    .line 315
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    invoke-static {v1}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/g;Lu3/a;)V

    .line 328
    .line 329
    .line 330
    return-object p0

    .line 331
    :pswitch_6
    check-cast v2, LO4/E;

    .line 332
    .line 333
    iget-object p0, v2, LO4/E;->l:Ljava/lang/Object;

    .line 334
    .line 335
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    check-cast p0, Ljava/lang/String;

    .line 340
    .line 341
    if-eqz p0, :cond_a

    .line 342
    .line 343
    new-instance v0, LGj/n;

    .line 344
    .line 345
    sget-object v1, LGj/q;->IGNORE_CASE:LGj/q;

    .line 346
    .line 347
    invoke-direct {v0, p0, v1}, LGj/n;-><init>(Ljava/lang/String;LGj/q;)V

    .line 348
    .line 349
    .line 350
    goto :goto_2

    .line 351
    :cond_a
    const/4 v0, 0x0

    .line 352
    :goto_2
    return-object v0

    .line 353
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
