.class public final Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;
.super LYb/e;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\r\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0008\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\t\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u0014\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;",
        "LYb/e;",
        "<init>",
        "()V",
        "",
        "isPrivate",
        "isContactsCheckAllowed",
        "isDiscoverableByContact",
        "isLoading",
        "showError",
        "Lcom/apple/android/music/common/T0;",
        "",
        "updateResult",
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


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$a;-><init>(Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$b;-><init>(Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment$e;-><init>(Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;->e:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method

.method public static final g1(Lz0/t0;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d1(Lz0/n;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v11, p1

    .line 4
    .line 5
    const v0, -0x4117d032

    .line 6
    .line 7
    .line 8
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    new-array v2, v0, [Ljava/lang/Object;

    .line 13
    .line 14
    const v3, -0x4dfebf01

    .line 15
    .line 16
    .line 17
    invoke-interface {v11, v3}, Lz0/n;->P(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 25
    .line 26
    if-ne v3, v7, :cond_0

    .line 27
    .line 28
    new-instance v3, LSa/n;

    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    invoke-direct {v3, v4}, LSa/n;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    check-cast v3, Loi/a;

    .line 38
    .line 39
    invoke-interface {v11}, Lz0/n;->J()V

    .line 40
    .line 41
    .line 42
    const/16 v4, 0x30

    .line 43
    .line 44
    invoke-static {v2, v3, v11, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    move-object v6, v2

    .line 49
    check-cast v6, Lz0/t0;

    .line 50
    .line 51
    new-array v2, v0, [Ljava/lang/Object;

    .line 52
    .line 53
    const v3, -0x4dfeb501

    .line 54
    .line 55
    .line 56
    invoke-interface {v11, v3}, Lz0/n;->P(I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-ne v3, v7, :cond_1

    .line 64
    .line 65
    new-instance v3, LY9/e;

    .line 66
    .line 67
    const/4 v5, 0x2

    .line 68
    invoke-direct {v3, v5}, LY9/e;-><init>(I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    check-cast v3, Loi/a;

    .line 75
    .line 76
    invoke-interface {v11}, Lz0/n;->J()V

    .line 77
    .line 78
    .line 79
    invoke-static {v2, v3, v11, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    move-object v8, v2

    .line 84
    check-cast v8, Lz0/t0;

    .line 85
    .line 86
    new-array v0, v0, [Ljava/lang/Object;

    .line 87
    .line 88
    const v2, -0x4dfeaae0

    .line 89
    .line 90
    .line 91
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-ne v2, v7, :cond_2

    .line 99
    .line 100
    new-instance v2, LV/b0;

    .line 101
    .line 102
    const/4 v3, 0x2

    .line 103
    invoke-direct {v2, v3}, LV/b0;-><init>(I)V

    .line 104
    .line 105
    .line 106
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_2
    check-cast v2, Loi/a;

    .line 110
    .line 111
    invoke-interface {v11}, Lz0/n;->J()V

    .line 112
    .line 113
    .line 114
    invoke-static {v0, v2, v11, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    move-object v9, v0

    .line 119
    check-cast v9, Lz0/t0;

    .line 120
    .line 121
    const v0, -0x4dfea477

    .line 122
    .line 123
    .line 124
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-ne v0, v7, :cond_3

    .line 132
    .line 133
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 134
    .line 135
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_3
    move-object v3, v0

    .line 143
    check-cast v3, Lz0/t0;

    .line 144
    .line 145
    const v0, -0x4dfe9cf7

    .line 146
    .line 147
    .line 148
    invoke-static {v11, v0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    if-ne v0, v7, :cond_4

    .line 153
    .line 154
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 155
    .line 156
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :cond_4
    move-object v2, v0

    .line 164
    check-cast v2, Lz0/t0;

    .line 165
    .line 166
    invoke-interface {v11}, Lz0/n;->J()V

    .line 167
    .line 168
    .line 169
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 170
    .line 171
    const v4, -0x4dfe8824

    .line 172
    .line 173
    .line 174
    invoke-interface {v11, v4}, Lz0/n;->P(I)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    if-nez v4, :cond_5

    .line 186
    .line 187
    if-ne v5, v7, :cond_6

    .line 188
    .line 189
    :cond_5
    new-instance v5, Lcom/apple/android/music/social/fragments/onboarding/j;

    .line 190
    .line 191
    const/4 v4, 0x0

    .line 192
    invoke-direct {v5, v1, v4}, Lcom/apple/android/music/social/fragments/onboarding/j;-><init>(Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;Lkotlin/coroutines/Continuation;)V

    .line 193
    .line 194
    .line 195
    invoke-interface {v11, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_6
    check-cast v5, Loi/p;

    .line 199
    .line 200
    invoke-interface {v11}, Lz0/n;->J()V

    .line 201
    .line 202
    .line 203
    invoke-static {v0, v5, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 204
    .line 205
    .line 206
    iget-object v0, v1, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;->e:Landroidx/lifecycle/d0;

    .line 207
    .line 208
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    check-cast v0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;

    .line 213
    .line 214
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->getUpdateResult()Landroidx/lifecycle/H;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-static {v0, v11}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    move-object v10, v4

    .line 227
    check-cast v10, Lcom/apple/android/music/common/T0;

    .line 228
    .line 229
    const v4, -0x4dfe7687

    .line 230
    .line 231
    .line 232
    invoke-interface {v11, v4}, Lz0/n;->P(I)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v11, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    or-int/2addr v4, v5

    .line 244
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    if-nez v4, :cond_7

    .line 249
    .line 250
    if-ne v5, v7, :cond_8

    .line 251
    .line 252
    :cond_7
    move-object v4, v2

    .line 253
    move-object v2, v0

    .line 254
    goto :goto_0

    .line 255
    :cond_8
    move-object v4, v2

    .line 256
    goto :goto_1

    .line 257
    :goto_0
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/k;

    .line 258
    .line 259
    const/4 v5, 0x0

    .line 260
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/social/fragments/onboarding/k;-><init>(Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    move-object v5, v0

    .line 267
    :goto_1
    check-cast v5, Loi/p;

    .line 268
    .line 269
    invoke-interface {v11}, Lz0/n;->J()V

    .line 270
    .line 271
    .line 272
    invoke-static {v10, v5, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 273
    .line 274
    .line 275
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    check-cast v0, Ljava/lang/Boolean;

    .line 280
    .line 281
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 282
    .line 283
    .line 284
    move-result v10

    .line 285
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    check-cast v0, Ljava/lang/Boolean;

    .line 290
    .line 291
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 292
    .line 293
    .line 294
    move-result v12

    .line 295
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    check-cast v0, Ljava/lang/Boolean;

    .line 300
    .line 301
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 302
    .line 303
    .line 304
    move-result v13

    .line 305
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    check-cast v0, Ljava/lang/Boolean;

    .line 310
    .line 311
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 312
    .line 313
    .line 314
    move-result v14

    .line 315
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    check-cast v0, Ljava/lang/Boolean;

    .line 320
    .line 321
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 322
    .line 323
    .line 324
    move-result v15

    .line 325
    const v0, -0x4dfe1c95

    .line 326
    .line 327
    .line 328
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 329
    .line 330
    .line 331
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    if-nez v0, :cond_9

    .line 340
    .line 341
    if-ne v2, v7, :cond_a

    .line 342
    .line 343
    :cond_9
    new-instance v2, LSa/p;

    .line 344
    .line 345
    const/4 v0, 0x6

    .line 346
    invoke-direct {v2, v1, v0}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 347
    .line 348
    .line 349
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    :cond_a
    move-object/from16 v16, v2

    .line 353
    .line 354
    check-cast v16, Loi/a;

    .line 355
    .line 356
    invoke-interface {v11}, Lz0/n;->J()V

    .line 357
    .line 358
    .line 359
    const v0, -0x4dfe13c7

    .line 360
    .line 361
    .line 362
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 363
    .line 364
    .line 365
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    if-nez v0, :cond_b

    .line 374
    .line 375
    if-ne v2, v7, :cond_c

    .line 376
    .line 377
    :cond_b
    new-instance v2, LG7/f;

    .line 378
    .line 379
    const/4 v0, 0x3

    .line 380
    invoke-direct {v2, v6, v0}, LG7/f;-><init>(Ljava/lang/Object;I)V

    .line 381
    .line 382
    .line 383
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    :cond_c
    move-object/from16 v17, v2

    .line 387
    .line 388
    check-cast v17, Loi/l;

    .line 389
    .line 390
    invoke-interface {v11}, Lz0/n;->J()V

    .line 391
    .line 392
    .line 393
    const v0, -0x4dfe0b99

    .line 394
    .line 395
    .line 396
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 397
    .line 398
    .line 399
    invoke-interface {v11, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    if-nez v0, :cond_d

    .line 408
    .line 409
    if-ne v2, v7, :cond_e

    .line 410
    .line 411
    :cond_d
    new-instance v2, LBa/f0;

    .line 412
    .line 413
    const/4 v0, 0x6

    .line 414
    invoke-direct {v2, v9, v0}, LBa/f0;-><init>(Ljava/lang/Object;I)V

    .line 415
    .line 416
    .line 417
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    :cond_e
    move-object/from16 v18, v2

    .line 421
    .line 422
    check-cast v18, Loi/l;

    .line 423
    .line 424
    invoke-interface {v11}, Lz0/n;->J()V

    .line 425
    .line 426
    .line 427
    const v0, -0x4dfe01da

    .line 428
    .line 429
    .line 430
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 431
    .line 432
    .line 433
    invoke-interface {v11, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    if-nez v0, :cond_f

    .line 442
    .line 443
    if-ne v2, v7, :cond_10

    .line 444
    .line 445
    :cond_f
    new-instance v2, Lb9/W;

    .line 446
    .line 447
    const/4 v0, 0x1

    .line 448
    invoke-direct {v2, v8, v0}, Lb9/W;-><init>(Lz0/t0;I)V

    .line 449
    .line 450
    .line 451
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 452
    .line 453
    .line 454
    :cond_10
    move-object/from16 v19, v2

    .line 455
    .line 456
    check-cast v19, Loi/l;

    .line 457
    .line 458
    invoke-interface {v11}, Lz0/n;->J()V

    .line 459
    .line 460
    .line 461
    const v0, -0x4dfdfa59

    .line 462
    .line 463
    .line 464
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 465
    .line 466
    .line 467
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    move-result v0

    .line 471
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    or-int/2addr v0, v2

    .line 476
    invoke-interface {v11, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    or-int/2addr v0, v2

    .line 481
    invoke-interface {v11, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v2

    .line 485
    or-int/2addr v0, v2

    .line 486
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v2

    .line 490
    if-nez v0, :cond_12

    .line 491
    .line 492
    if-ne v2, v7, :cond_11

    .line 493
    .line 494
    goto :goto_2

    .line 495
    :cond_11
    move-object v0, v2

    .line 496
    move-object v2, v3

    .line 497
    move-object v3, v6

    .line 498
    move-object v5, v8

    .line 499
    move-object v4, v9

    .line 500
    goto :goto_3

    .line 501
    :cond_12
    :goto_2
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/h;

    .line 502
    .line 503
    move-object v2, v4

    .line 504
    move-object v4, v6

    .line 505
    move-object v6, v8

    .line 506
    move-object v5, v9

    .line 507
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/social/fragments/onboarding/h;-><init>(Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 508
    .line 509
    .line 510
    move-object v2, v3

    .line 511
    move-object v3, v4

    .line 512
    move-object v4, v5

    .line 513
    move-object v5, v6

    .line 514
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 515
    .line 516
    .line 517
    :goto_3
    move-object v9, v0

    .line 518
    check-cast v9, Loi/a;

    .line 519
    .line 520
    invoke-interface {v11}, Lz0/n;->J()V

    .line 521
    .line 522
    .line 523
    const v0, -0x4dfddefb

    .line 524
    .line 525
    .line 526
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 527
    .line 528
    .line 529
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v0

    .line 533
    invoke-interface {v11, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v6

    .line 537
    or-int/2addr v0, v6

    .line 538
    invoke-interface {v11, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    move-result v6

    .line 542
    or-int/2addr v0, v6

    .line 543
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 544
    .line 545
    .line 546
    move-result v6

    .line 547
    or-int/2addr v0, v6

    .line 548
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v6

    .line 552
    if-nez v0, :cond_13

    .line 553
    .line 554
    if-ne v6, v7, :cond_14

    .line 555
    .line 556
    :cond_13
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/i;

    .line 557
    .line 558
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/social/fragments/onboarding/i;-><init>(Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 559
    .line 560
    .line 561
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 562
    .line 563
    .line 564
    move-object v6, v0

    .line 565
    :cond_14
    check-cast v6, Loi/a;

    .line 566
    .line 567
    invoke-interface {v11}, Lz0/n;->J()V

    .line 568
    .line 569
    .line 570
    move v1, v12

    .line 571
    const/4 v12, 0x0

    .line 572
    move v0, v10

    .line 573
    move v2, v13

    .line 574
    move v3, v14

    .line 575
    move v4, v15

    .line 576
    move-object/from16 v5, v16

    .line 577
    .line 578
    move-object/from16 v7, v18

    .line 579
    .line 580
    move-object/from16 v8, v19

    .line 581
    .line 582
    move-object v10, v6

    .line 583
    move-object/from16 v6, v17

    .line 584
    .line 585
    invoke-static/range {v0 .. v12}, Lcb/w0;->e(ZZZZZLoi/a;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Lz0/n;I)V

    .line 586
    .line 587
    .line 588
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 589
    .line 590
    .line 591
    return-void
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "socialOnboardingPrivacy"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Picker"

    .line 2
    .line 3
    return-object p0
.end method
