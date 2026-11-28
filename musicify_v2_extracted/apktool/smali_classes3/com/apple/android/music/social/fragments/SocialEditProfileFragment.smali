.class public final Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;
.super LYb/e;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u000e\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u0016\u0010\u0008\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u0016\u0010\t\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\r\u001a\u00020\u000c8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;",
        "LYb/e;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/social/viewmodel/a;",
        "uiState",
        "Lcom/apple/android/music/common/T0;",
        "",
        "saveResult",
        "deleteResult",
        "Landroid/net/Uri;",
        "croppedImageUri",
        "",
        "showDeletedDialog",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final e:Landroidx/lifecycle/d0;

.field public f:LSb/s1;

.field public g:Z


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$a;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$b;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$a;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment$e;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->e:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final d1(Lz0/n;)V
    .locals 15

    .line 1
    move-object/from16 v6, p1

    .line 2
    .line 3
    const v0, 0x31409967

    .line 4
    .line 5
    .line 6
    invoke-interface {v6, v0}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 10
    .line 11
    invoke-interface {v6, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->getEditUiState()Landroidx/lifecycle/H;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sget-object v2, Lcom/apple/android/music/social/viewmodel/a$b;->a:Lcom/apple/android/music/social/viewmodel/a$b;

    .line 26
    .line 27
    const/16 v3, 0x30

    .line 28
    .line 29
    invoke-static {v1, v2, v6, v3}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->getSaveResult()Landroidx/lifecycle/H;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {v2, v6}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->getDeleteResult()Landroidx/lifecycle/H;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-static {v3, v6}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v4}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getPickedImageUri()Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-static {v4, v6}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    const v5, 0x73b63a8b

    .line 70
    .line 71
    .line 72
    invoke-interface {v6, v5}, Lz0/n;->P(I)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 80
    .line 81
    if-ne v5, v11, :cond_0

    .line 82
    .line 83
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 84
    .line 85
    invoke-static {v5}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-interface {v6, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_0
    move-object v12, v5

    .line 93
    check-cast v12, Lz0/t0;

    .line 94
    .line 95
    invoke-interface {v6}, Lz0/n;->J()V

    .line 96
    .line 97
    .line 98
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    check-cast v5, Lcom/apple/android/music/common/T0;

    .line 103
    .line 104
    const/4 v7, 0x0

    .line 105
    if-eqz v5, :cond_1

    .line 106
    .line 107
    iget-object v5, v5, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_1
    move-object v5, v7

    .line 111
    :goto_0
    sget-object v8, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 112
    .line 113
    const/4 v13, 0x1

    .line 114
    if-eq v5, v8, :cond_4

    .line 115
    .line 116
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    check-cast v5, Lcom/apple/android/music/common/T0;

    .line 121
    .line 122
    if-eqz v5, :cond_2

    .line 123
    .line 124
    iget-object v5, v5, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_2
    move-object v5, v7

    .line 128
    :goto_1
    if-ne v5, v8, :cond_3

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_3
    const/4 v5, 0x0

    .line 132
    goto :goto_3

    .line 133
    :cond_4
    :goto_2
    move v5, v13

    .line 134
    :goto_3
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    const v9, 0x73b65388

    .line 137
    .line 138
    .line 139
    invoke-interface {v6, v9}, Lz0/n;->P(I)V

    .line 140
    .line 141
    .line 142
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v9

    .line 146
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    if-nez v9, :cond_5

    .line 151
    .line 152
    if-ne v10, v11, :cond_6

    .line 153
    .line 154
    :cond_5
    new-instance v10, Lcom/apple/android/music/social/fragments/c;

    .line 155
    .line 156
    invoke-direct {v10, p0, v7}, Lcom/apple/android/music/social/fragments/c;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;Lkotlin/coroutines/Continuation;)V

    .line 157
    .line 158
    .line 159
    invoke-interface {v6, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    :cond_6
    check-cast v10, Loi/p;

    .line 163
    .line 164
    invoke-interface {v6}, Lz0/n;->J()V

    .line 165
    .line 166
    .line 167
    invoke-static {v8, v10, v6}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    check-cast v8, Lcom/apple/android/music/common/T0;

    .line 175
    .line 176
    const v9, 0x73b65f19

    .line 177
    .line 178
    .line 179
    invoke-interface {v6, v9}, Lz0/n;->P(I)V

    .line 180
    .line 181
    .line 182
    invoke-interface {v6, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v9

    .line 186
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v10

    .line 190
    or-int/2addr v9, v10

    .line 191
    invoke-interface {v6, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v10

    .line 195
    or-int/2addr v9, v10

    .line 196
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v10

    .line 200
    if-nez v9, :cond_7

    .line 201
    .line 202
    if-ne v10, v11, :cond_8

    .line 203
    .line 204
    :cond_7
    new-instance v10, Lcom/apple/android/music/social/fragments/d;

    .line 205
    .line 206
    invoke-direct {v10, p0, v0, v2, v7}, Lcom/apple/android/music/social/fragments/d;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;Landroid/content/Context;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 207
    .line 208
    .line 209
    invoke-interface {v6, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    :cond_8
    check-cast v10, Loi/p;

    .line 213
    .line 214
    invoke-interface {v6}, Lz0/n;->J()V

    .line 215
    .line 216
    .line 217
    invoke-static {v8, v10, v6}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 218
    .line 219
    .line 220
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v8

    .line 224
    check-cast v8, Lcom/apple/android/music/common/T0;

    .line 225
    .line 226
    const v9, 0x73b6c831

    .line 227
    .line 228
    .line 229
    invoke-interface {v6, v9}, Lz0/n;->P(I)V

    .line 230
    .line 231
    .line 232
    invoke-interface {v6, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v9

    .line 236
    invoke-interface {v6, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v10

    .line 240
    or-int/2addr v9, v10

    .line 241
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v10

    .line 245
    if-nez v9, :cond_9

    .line 246
    .line 247
    if-ne v10, v11, :cond_a

    .line 248
    .line 249
    :cond_9
    new-instance v10, Lcom/apple/android/music/social/fragments/e;

    .line 250
    .line 251
    invoke-direct {v10, v0, v7, v3, v12}, Lcom/apple/android/music/social/fragments/e;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;Lz0/t0;Lz0/t0;)V

    .line 252
    .line 253
    .line 254
    invoke-interface {v6, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    :cond_a
    check-cast v10, Loi/p;

    .line 258
    .line 259
    invoke-interface {v6}, Lz0/n;->J()V

    .line 260
    .line 261
    .line 262
    invoke-static {v8, v10, v6}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    check-cast v0, Lcom/apple/android/music/social/viewmodel/a;

    .line 270
    .line 271
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    check-cast v1, Landroid/net/Uri;

    .line 276
    .line 277
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    check-cast v2, Lcom/apple/android/music/common/T0;

    .line 282
    .line 283
    if-eqz v2, :cond_b

    .line 284
    .line 285
    iget-object v2, v2, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_b
    move-object v2, v7

    .line 289
    :goto_4
    instance-of v3, v2, Ldb/f;

    .line 290
    .line 291
    if-eqz v3, :cond_c

    .line 292
    .line 293
    check-cast v2, Ldb/f;

    .line 294
    .line 295
    goto :goto_5

    .line 296
    :cond_c
    move-object v2, v7

    .line 297
    :goto_5
    if-eqz v2, :cond_d

    .line 298
    .line 299
    iget-object v7, v2, Ldb/f;->b:Ljava/lang/String;

    .line 300
    .line 301
    :cond_d
    move-object v3, v7

    .line 302
    const v2, 0x73b714b6

    .line 303
    .line 304
    .line 305
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 306
    .line 307
    .line 308
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    if-nez v2, :cond_e

    .line 317
    .line 318
    if-ne v7, v11, :cond_f

    .line 319
    .line 320
    :cond_e
    new-instance v7, LSa/p;

    .line 321
    .line 322
    const/4 v2, 0x5

    .line 323
    invoke-direct {v7, p0, v2}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 324
    .line 325
    .line 326
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    :cond_f
    check-cast v7, Loi/a;

    .line 330
    .line 331
    invoke-interface {v6}, Lz0/n;->J()V

    .line 332
    .line 333
    .line 334
    const v2, 0x73b71968

    .line 335
    .line 336
    .line 337
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 338
    .line 339
    .line 340
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v8

    .line 348
    if-nez v2, :cond_10

    .line 349
    .line 350
    if-ne v8, v11, :cond_11

    .line 351
    .line 352
    :cond_10
    new-instance v8, LCk/V;

    .line 353
    .line 354
    const/4 v2, 0x4

    .line 355
    invoke-direct {v8, p0, v2}, LCk/V;-><init>(Ljava/lang/Object;I)V

    .line 356
    .line 357
    .line 358
    invoke-interface {v6, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    :cond_11
    check-cast v8, Loi/a;

    .line 362
    .line 363
    invoke-interface {v6}, Lz0/n;->J()V

    .line 364
    .line 365
    .line 366
    const v2, 0x73b720f6

    .line 367
    .line 368
    .line 369
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 370
    .line 371
    .line 372
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v9

    .line 380
    if-nez v2, :cond_12

    .line 381
    .line 382
    if-ne v9, v11, :cond_13

    .line 383
    .line 384
    :cond_12
    new-instance v9, LSa/r;

    .line 385
    .line 386
    const/4 v2, 0x4

    .line 387
    invoke-direct {v9, p0, v2}, LSa/r;-><init>(Ljava/lang/Object;I)V

    .line 388
    .line 389
    .line 390
    invoke-interface {v6, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    :cond_13
    check-cast v9, Loi/a;

    .line 394
    .line 395
    invoke-interface {v6}, Lz0/n;->J()V

    .line 396
    .line 397
    .line 398
    const v2, 0x73b7298b

    .line 399
    .line 400
    .line 401
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 402
    .line 403
    .line 404
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v2

    .line 408
    invoke-interface {v6, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v10

    .line 412
    or-int/2addr v2, v10

    .line 413
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v10

    .line 417
    if-nez v2, :cond_14

    .line 418
    .line 419
    if-ne v10, v11, :cond_15

    .line 420
    .line 421
    :cond_14
    new-instance v10, LY9/g;

    .line 422
    .line 423
    const/4 v2, 0x5

    .line 424
    invoke-direct {v10, p0, v2, v4}, LY9/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 425
    .line 426
    .line 427
    invoke-interface {v6, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    :cond_15
    check-cast v10, Loi/l;

    .line 431
    .line 432
    invoke-interface {v6}, Lz0/n;->J()V

    .line 433
    .line 434
    .line 435
    const v2, 0x73b734c6

    .line 436
    .line 437
    .line 438
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 439
    .line 440
    .line 441
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    move-result v2

    .line 445
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    if-nez v2, :cond_16

    .line 450
    .line 451
    if-ne v4, v11, :cond_17

    .line 452
    .line 453
    :cond_16
    new-instance v4, LN5/B;

    .line 454
    .line 455
    const/4 v2, 0x7

    .line 456
    invoke-direct {v4, p0, v2}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 457
    .line 458
    .line 459
    invoke-interface {v6, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    :cond_17
    check-cast v4, Loi/a;

    .line 463
    .line 464
    invoke-interface {v6}, Lz0/n;->J()V

    .line 465
    .line 466
    .line 467
    move-object v2, v1

    .line 468
    move v1, v5

    .line 469
    move-object v5, v8

    .line 470
    move-object v8, v4

    .line 471
    move-object v4, v7

    .line 472
    move-object v7, v10

    .line 473
    const/4 v10, 0x0

    .line 474
    move-object v14, v9

    .line 475
    move-object v9, v6

    .line 476
    move-object v6, v14

    .line 477
    invoke-static/range {v0 .. v10}, Lcb/b0;->i(Lcom/apple/android/music/social/viewmodel/a;ZLandroid/net/Uri;Ljava/lang/String;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Lz0/n;I)V

    .line 478
    .line 479
    .line 480
    move-object v6, v9

    .line 481
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    check-cast v0, Ljava/lang/Boolean;

    .line 486
    .line 487
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 488
    .line 489
    .line 490
    move-result v0

    .line 491
    if-eqz v0, :cond_1a

    .line 492
    .line 493
    const v0, 0x73b7426f

    .line 494
    .line 495
    .line 496
    invoke-interface {v6, v0}, Lz0/n;->P(I)V

    .line 497
    .line 498
    .line 499
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    move-result v0

    .line 503
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    if-nez v0, :cond_18

    .line 508
    .line 509
    if-ne v1, v11, :cond_19

    .line 510
    .line 511
    :cond_18
    new-instance v1, LSb/G2;

    .line 512
    .line 513
    const/4 v0, 0x2

    .line 514
    invoke-direct {v1, p0, v0, v12}, LSb/G2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 515
    .line 516
    .line 517
    invoke-interface {v6, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    :cond_19
    move-object v0, v1

    .line 521
    check-cast v0, Loi/a;

    .line 522
    .line 523
    invoke-interface {v6}, Lz0/n;->J()V

    .line 524
    .line 525
    .line 526
    new-instance p0, Lcom/apple/android/music/social/fragments/f;

    .line 527
    .line 528
    const/4 v1, 0x0

    .line 529
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/social/fragments/f;-><init>(ILoi/a;)V

    .line 530
    .line 531
    .line 532
    const v1, 0x68d8929a

    .line 533
    .line 534
    .line 535
    invoke-static {v1, v13, p0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    sget-object v4, Lcom/apple/android/music/social/fragments/a;->a:LH0/h;

    .line 540
    .line 541
    sget-object v5, Lcom/apple/android/music/social/fragments/a;->b:LH0/h;

    .line 542
    .line 543
    const/4 v2, 0x0

    .line 544
    const/4 v3, 0x0

    .line 545
    const v7, 0x36030

    .line 546
    .line 547
    .line 548
    const/16 v8, 0xc

    .line 549
    .line 550
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/p;->a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 551
    .line 552
    .line 553
    :cond_1a
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 554
    .line 555
    .line 556
    return-void
.end method

.method public final g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance v3, LCk/H;

    .line 5
    .line 6
    const/4 p1, 0x6

    .line 7
    invoke-direct {v3, p0, p1}, LCk/H;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v5, LSa/o;

    .line 11
    .line 12
    const/16 p1, 0x9

    .line 13
    .line 14
    invoke-direct {v5, p0, p1}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const-string v1, "temp_photo_upload.png"

    .line 20
    .line 21
    const/16 v6, 0xa

    .line 22
    .line 23
    move-object v0, p0

    .line 24
    invoke-static/range {v0 .. v6}, LSb/q1;->a(Landroidx/fragment/app/o;Ljava/lang/String;Ljava/lang/String;Loi/l;LI/A0;Loi/a;I)LSb/s1;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->f:LSb/s1;

    .line 29
    .line 30
    return-void
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 3

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g:Z

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lkotlin/Pair;

    .line 13
    .line 14
    const-string v2, "social_edit_profile_deleted"

    .line 15
    .line 16
    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    filled-new-array {v1}, [Lkotlin/Pair;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "social_edit_profile_result"

    .line 28
    .line 29
    invoke-static {v0, p0, v1}, Lk8/V;->d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
