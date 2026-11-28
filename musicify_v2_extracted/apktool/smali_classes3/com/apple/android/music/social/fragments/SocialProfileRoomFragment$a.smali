.class public final Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$a;->a:Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x2

    .line 2
    move-object v10, p1

    .line 3
    check-cast v10, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    and-int/lit8 p1, p1, 0x3

    .line 12
    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v10}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v10}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_1

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget p1, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->c:I

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$a;->a:Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->getUiState()Landroidx/lifecycle/H;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    sget-object p2, Lcom/apple/android/music/social/viewmodel/c$d;->a:Lcom/apple/android/music/social/viewmodel/c$d;

    .line 40
    .line 41
    const/16 v1, 0x30

    .line 42
    .line 43
    invoke-static {p1, p2, v10, v1}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object p2, LRb/n;->i:Lz0/E1;

    .line 48
    .line 49
    invoke-interface {v10, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    check-cast p2, LN8/q;

    .line 54
    .line 55
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lcom/apple/android/music/social/viewmodel/c;

    .line 60
    .line 61
    const v2, -0x723874fd

    .line 62
    .line 63
    .line 64
    invoke-interface {v10, v2}, Lz0/n;->P(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v10, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-interface {v10, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    or-int/2addr v2, v3

    .line 76
    invoke-interface {v10, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    or-int/2addr v2, v3

    .line 81
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 86
    .line 87
    if-nez v2, :cond_2

    .line 88
    .line 89
    if-ne v3, v4, :cond_3

    .line 90
    .line 91
    :cond_2
    new-instance v3, Lcom/apple/android/music/social/fragments/s;

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    invoke-direct {v3, p0, p2, p1, v2}, Lcom/apple/android/music/social/fragments/s;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;LN8/q;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v10, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    check-cast v3, Loi/p;

    .line 101
    .line 102
    invoke-interface {v10}, Lz0/n;->J()V

    .line 103
    .line 104
    .line 105
    invoke-static {v1, v3, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->titleRes()I

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    invoke-static {v10, p2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    move-object v2, p1

    .line 125
    check-cast v2, Lcom/apple/android/music/social/viewmodel/c;

    .line 126
    .line 127
    const p1, -0x7238422b

    .line 128
    .line 129
    .line 130
    invoke-interface {v10, p1}, Lz0/n;->P(I)V

    .line 131
    .line 132
    .line 133
    invoke-interface {v10, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    if-nez p1, :cond_4

    .line 142
    .line 143
    if-ne p2, v4, :cond_5

    .line 144
    .line 145
    :cond_4
    new-instance p2, LAa/f;

    .line 146
    .line 147
    const/16 p1, 0x9

    .line 148
    .line 149
    invoke-direct {p2, p0, p1}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v10, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_5
    move-object v3, p2

    .line 156
    check-cast v3, Loi/a;

    .line 157
    .line 158
    invoke-interface {v10}, Lz0/n;->J()V

    .line 159
    .line 160
    .line 161
    const p1, -0x72383742

    .line 162
    .line 163
    .line 164
    invoke-interface {v10, p1}, Lz0/n;->P(I)V

    .line 165
    .line 166
    .line 167
    invoke-interface {v10, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    if-nez p1, :cond_6

    .line 176
    .line 177
    if-ne p2, v4, :cond_7

    .line 178
    .line 179
    :cond_6
    new-instance p2, LSb/k0;

    .line 180
    .line 181
    const/4 p1, 0x5

    .line 182
    invoke-direct {p2, p0, p1}, LSb/k0;-><init>(Ljava/lang/Object;I)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v10, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :cond_7
    check-cast p2, Loi/l;

    .line 189
    .line 190
    invoke-interface {v10}, Lz0/n;->J()V

    .line 191
    .line 192
    .line 193
    const p1, -0x72382e5c

    .line 194
    .line 195
    .line 196
    invoke-interface {v10, p1}, Lz0/n;->P(I)V

    .line 197
    .line 198
    .line 199
    invoke-interface {v10, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    if-nez p1, :cond_8

    .line 208
    .line 209
    if-ne v5, v4, :cond_9

    .line 210
    .line 211
    :cond_8
    new-instance v5, Lcom/apple/android/music/social/fragments/r;

    .line 212
    .line 213
    invoke-direct {v5, p0}, Lcom/apple/android/music/social/fragments/r;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;)V

    .line 214
    .line 215
    .line 216
    invoke-interface {v10, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_9
    check-cast v5, Loi/p;

    .line 220
    .line 221
    invoke-interface {v10}, Lz0/n;->J()V

    .line 222
    .line 223
    .line 224
    const p1, -0x72381d95

    .line 225
    .line 226
    .line 227
    invoke-interface {v10, p1}, Lz0/n;->P(I)V

    .line 228
    .line 229
    .line 230
    invoke-interface {v10, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    if-nez p1, :cond_a

    .line 239
    .line 240
    if-ne v6, v4, :cond_b

    .line 241
    .line 242
    :cond_a
    new-instance v6, LR4/i;

    .line 243
    .line 244
    const/16 p1, 0x8

    .line 245
    .line 246
    invoke-direct {v6, p0, p1}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 247
    .line 248
    .line 249
    invoke-interface {v10, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    :cond_b
    check-cast v6, Loi/l;

    .line 253
    .line 254
    invoke-interface {v10}, Lz0/n;->J()V

    .line 255
    .line 256
    .line 257
    const p1, -0x723812cf

    .line 258
    .line 259
    .line 260
    invoke-interface {v10, p1}, Lz0/n;->P(I)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v10, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    if-nez p1, :cond_c

    .line 272
    .line 273
    if-ne v7, v4, :cond_d

    .line 274
    .line 275
    :cond_c
    new-instance v7, LAa/j;

    .line 276
    .line 277
    const/4 p1, 0x1

    .line 278
    invoke-direct {v7, p0, p1}, LAa/j;-><init>(Ljava/lang/Object;I)V

    .line 279
    .line 280
    .line 281
    invoke-interface {v10, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    :cond_d
    check-cast v7, Loi/q;

    .line 285
    .line 286
    invoke-interface {v10}, Lz0/n;->J()V

    .line 287
    .line 288
    .line 289
    const p1, -0x7237ec5c

    .line 290
    .line 291
    .line 292
    invoke-interface {v10, p1}, Lz0/n;->P(I)V

    .line 293
    .line 294
    .line 295
    invoke-interface {v10, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result p1

    .line 299
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    if-nez p1, :cond_e

    .line 304
    .line 305
    if-ne v8, v4, :cond_f

    .line 306
    .line 307
    :cond_e
    new-instance v8, LAa/k;

    .line 308
    .line 309
    invoke-direct {v8, p0, v0}, LAa/k;-><init>(Ljava/lang/Object;I)V

    .line 310
    .line 311
    .line 312
    invoke-interface {v10, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :cond_f
    check-cast v8, Loi/p;

    .line 316
    .line 317
    invoke-interface {v10}, Lz0/n;->J()V

    .line 318
    .line 319
    .line 320
    const p1, -0x7237dc29

    .line 321
    .line 322
    .line 323
    invoke-interface {v10, p1}, Lz0/n;->P(I)V

    .line 324
    .line 325
    .line 326
    invoke-interface {v10, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result p1

    .line 330
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    if-nez p1, :cond_10

    .line 335
    .line 336
    if-ne v0, v4, :cond_11

    .line 337
    .line 338
    :cond_10
    new-instance v0, LBa/K;

    .line 339
    .line 340
    const/4 p1, 0x6

    .line 341
    invoke-direct {v0, p0, p1}, LBa/K;-><init>(Ljava/lang/Object;I)V

    .line 342
    .line 343
    .line 344
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    :cond_11
    move-object v9, v0

    .line 348
    check-cast v9, Loi/a;

    .line 349
    .line 350
    invoke-interface {v10}, Lz0/n;->J()V

    .line 351
    .line 352
    .line 353
    const/4 v11, 0x0

    .line 354
    move-object v4, p2

    .line 355
    invoke-static/range {v1 .. v11}, Lcb/Y0;->e(Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/c;Loi/a;Loi/l;Loi/p;Loi/l;Loi/q;Loi/p;Loi/a;Lz0/n;I)V

    .line 356
    .line 357
    .line 358
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 359
    .line 360
    return-object p0
.end method
