.class public final Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;
.super LYb/e;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0014\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0008\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002\u00b2\u0006\u0010\u0010\t\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\u000c8\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\nX\u008a\u0084\u0002\u00b2\u0006\u0016\u0010\u0013\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u000f8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;",
        "LYb/e;",
        "<init>",
        "()V",
        "",
        "name",
        "handle",
        "",
        "isLoading",
        "serverImageUrl",
        "originalName",
        "originalHandle",
        "Landroid/net/Uri;",
        "croppedImageUri",
        "isLoadingLive",
        "Lcom/apple/android/music/common/T0;",
        "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;",
        "userProfileResult",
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

.field public f:LSb/s1;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$a;-><init>(Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$b;-><init>(Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment$e;-><init>(Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->e:Landroidx/lifecycle/d0;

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
    const v0, -0x123c1fb0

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
    const v3, 0x6c06501e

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
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 25
    .line 26
    if-ne v3, v10, :cond_0

    .line 27
    .line 28
    new-instance v3, LRb/h;

    .line 29
    .line 30
    const/4 v4, 0x3

    .line 31
    invoke-direct {v3, v4}, LRb/h;-><init>(I)V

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
    move-object v7, v2

    .line 49
    check-cast v7, Lz0/t0;

    .line 50
    .line 51
    new-array v2, v0, [Ljava/lang/Object;

    .line 52
    .line 53
    const v3, 0x6c0657de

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
    if-ne v3, v10, :cond_1

    .line 64
    .line 65
    new-instance v3, LRb/k;

    .line 66
    .line 67
    const/4 v5, 0x5

    .line 68
    invoke-direct {v3, v5}, LRb/k;-><init>(I)V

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
    move-object v5, v2

    .line 84
    check-cast v5, Lz0/t0;

    .line 85
    .line 86
    const v2, 0x6c065dea

    .line 87
    .line 88
    .line 89
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    if-ne v2, v10, :cond_2

    .line 97
    .line 98
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_2
    move-object v3, v2

    .line 108
    check-cast v3, Lz0/t0;

    .line 109
    .line 110
    invoke-interface {v11}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    new-array v2, v0, [Ljava/lang/Object;

    .line 114
    .line 115
    const v6, 0x6c066829

    .line 116
    .line 117
    .line 118
    invoke-interface {v11, v6}, Lz0/n;->P(I)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    if-ne v6, v10, :cond_3

    .line 126
    .line 127
    new-instance v6, LRb/l;

    .line 128
    .line 129
    const/4 v8, 0x4

    .line 130
    invoke-direct {v6, v8}, LRb/l;-><init>(I)V

    .line 131
    .line 132
    .line 133
    invoke-interface {v11, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_3
    check-cast v6, Loi/a;

    .line 137
    .line 138
    invoke-interface {v11}, Lz0/n;->J()V

    .line 139
    .line 140
    .line 141
    invoke-static {v2, v6, v11, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    move-object v8, v2

    .line 146
    check-cast v8, Lz0/t0;

    .line 147
    .line 148
    new-array v2, v0, [Ljava/lang/Object;

    .line 149
    .line 150
    const v6, 0x6c067209

    .line 151
    .line 152
    .line 153
    invoke-interface {v11, v6}, Lz0/n;->P(I)V

    .line 154
    .line 155
    .line 156
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    if-ne v6, v10, :cond_4

    .line 161
    .line 162
    new-instance v6, LO/H;

    .line 163
    .line 164
    const/4 v9, 0x4

    .line 165
    invoke-direct {v6, v9}, LO/H;-><init>(I)V

    .line 166
    .line 167
    .line 168
    invoke-interface {v11, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    :cond_4
    check-cast v6, Loi/a;

    .line 172
    .line 173
    invoke-interface {v11}, Lz0/n;->J()V

    .line 174
    .line 175
    .line 176
    invoke-static {v2, v6, v11, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    check-cast v2, Lz0/t0;

    .line 181
    .line 182
    new-array v6, v0, [Ljava/lang/Object;

    .line 183
    .line 184
    const v9, 0x6c067c29

    .line 185
    .line 186
    .line 187
    invoke-interface {v11, v9}, Lz0/n;->P(I)V

    .line 188
    .line 189
    .line 190
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v9

    .line 194
    if-ne v9, v10, :cond_5

    .line 195
    .line 196
    new-instance v9, LCk/v0;

    .line 197
    .line 198
    const/16 v12, 0x8

    .line 199
    .line 200
    invoke-direct {v9, v12}, LCk/v0;-><init>(I)V

    .line 201
    .line 202
    .line 203
    invoke-interface {v11, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    :cond_5
    check-cast v9, Loi/a;

    .line 207
    .line 208
    invoke-interface {v11}, Lz0/n;->J()V

    .line 209
    .line 210
    .line 211
    invoke-static {v6, v9, v11, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    move-object v9, v4

    .line 216
    check-cast v9, Lz0/t0;

    .line 217
    .line 218
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    invoke-virtual {v4}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getPickedImageUri()Landroidx/lifecycle/MutableLiveData;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    invoke-static {v4, v11}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 227
    .line 228
    .line 229
    move-result-object v12

    .line 230
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    check-cast v4, Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    if-lez v4, :cond_6

    .line 241
    .line 242
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    check-cast v4, Ljava/lang/String;

    .line 247
    .line 248
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 249
    .line 250
    .line 251
    move-result v4

    .line 252
    if-lez v4, :cond_6

    .line 253
    .line 254
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    check-cast v4, Ljava/lang/Boolean;

    .line 259
    .line 260
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 261
    .line 262
    .line 263
    move-result v4

    .line 264
    if-nez v4, :cond_6

    .line 265
    .line 266
    const/4 v0, 0x1

    .line 267
    :cond_6
    move v13, v0

    .line 268
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->isLoadingLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-static {v0, v11}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    invoke-virtual {v4}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getUserProfileResult()Landroidx/lifecycle/MutableLiveData;

    .line 285
    .line 286
    .line 287
    move-result-object v4

    .line 288
    invoke-static {v4, v11}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 293
    .line 294
    .line 295
    move-result-object v6

    .line 296
    invoke-virtual {v6}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getUpdateSocialProfileResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 297
    .line 298
    .line 299
    move-result-object v6

    .line 300
    invoke-static {v6, v11}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 301
    .line 302
    .line 303
    move-result-object v14

    .line 304
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 305
    .line 306
    invoke-interface {v11, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v6

    .line 310
    move-object v15, v6

    .line 311
    check-cast v15, Landroid/content/Context;

    .line 312
    .line 313
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 314
    .line 315
    move-object/from16 v16, v12

    .line 316
    .line 317
    const v12, 0x6c06bc91

    .line 318
    .line 319
    .line 320
    invoke-interface {v11, v12}, Lz0/n;->P(I)V

    .line 321
    .line 322
    .line 323
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v12

    .line 327
    move/from16 v17, v12

    .line 328
    .line 329
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v12

    .line 333
    move/from16 v18, v13

    .line 334
    .line 335
    const/4 v13, 0x0

    .line 336
    if-nez v17, :cond_7

    .line 337
    .line 338
    if-ne v12, v10, :cond_8

    .line 339
    .line 340
    :cond_7
    new-instance v12, Lcom/apple/android/music/social/fragments/onboarding/m;

    .line 341
    .line 342
    invoke-direct {v12, v1, v13}, Lcom/apple/android/music/social/fragments/onboarding/m;-><init>(Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;Lkotlin/coroutines/Continuation;)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v11, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    :cond_8
    check-cast v12, Loi/p;

    .line 349
    .line 350
    invoke-interface {v11}, Lz0/n;->J()V

    .line 351
    .line 352
    .line 353
    invoke-static {v6, v12, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 354
    .line 355
    .line 356
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v6

    .line 360
    check-cast v6, Ljava/lang/Boolean;

    .line 361
    .line 362
    const v12, 0x6c06ce71

    .line 363
    .line 364
    .line 365
    invoke-interface {v11, v12}, Lz0/n;->P(I)V

    .line 366
    .line 367
    .line 368
    invoke-interface {v11, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v12

    .line 372
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v13

    .line 376
    if-nez v12, :cond_9

    .line 377
    .line 378
    if-ne v13, v10, :cond_a

    .line 379
    .line 380
    :cond_9
    new-instance v13, Lcom/apple/android/music/social/fragments/onboarding/n;

    .line 381
    .line 382
    const/4 v12, 0x0

    .line 383
    invoke-direct {v13, v0, v3, v12}, Lcom/apple/android/music/social/fragments/onboarding/n;-><init>(Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 384
    .line 385
    .line 386
    invoke-interface {v11, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    :cond_a
    check-cast v13, Loi/p;

    .line 390
    .line 391
    invoke-interface {v11}, Lz0/n;->J()V

    .line 392
    .line 393
    .line 394
    invoke-static {v6, v13, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 395
    .line 396
    .line 397
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    move-object v12, v0

    .line 402
    check-cast v12, Lcom/apple/android/music/common/T0;

    .line 403
    .line 404
    const v0, 0x6c06dd94

    .line 405
    .line 406
    .line 407
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 408
    .line 409
    .line 410
    invoke-interface {v11, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    move-result v0

    .line 414
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    move-result v6

    .line 418
    or-int/2addr v0, v6

    .line 419
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v6

    .line 423
    or-int/2addr v0, v6

    .line 424
    invoke-interface {v11, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    move-result v6

    .line 428
    or-int/2addr v0, v6

    .line 429
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v6

    .line 433
    or-int/2addr v0, v6

    .line 434
    invoke-interface {v11, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v6

    .line 438
    or-int/2addr v0, v6

    .line 439
    invoke-interface {v11, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v6

    .line 443
    or-int/2addr v0, v6

    .line 444
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v6

    .line 448
    if-nez v0, :cond_c

    .line 449
    .line 450
    if-ne v6, v10, :cond_b

    .line 451
    .line 452
    goto :goto_0

    .line 453
    :cond_b
    move-object v4, v3

    .line 454
    move-object v13, v9

    .line 455
    move-object v9, v2

    .line 456
    goto :goto_1

    .line 457
    :cond_c
    :goto_0
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/o;

    .line 458
    .line 459
    move-object v6, v5

    .line 460
    move-object v5, v2

    .line 461
    move-object v2, v4

    .line 462
    move-object v4, v7

    .line 463
    move-object v7, v9

    .line 464
    const/4 v9, 0x0

    .line 465
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/social/fragments/onboarding/o;-><init>(Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 466
    .line 467
    .line 468
    move-object v9, v5

    .line 469
    move-object v5, v6

    .line 470
    move-object v13, v7

    .line 471
    move-object v7, v4

    .line 472
    move-object v4, v3

    .line 473
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 474
    .line 475
    .line 476
    move-object v6, v0

    .line 477
    :goto_1
    check-cast v6, Loi/p;

    .line 478
    .line 479
    invoke-interface {v11}, Lz0/n;->J()V

    .line 480
    .line 481
    .line 482
    invoke-static {v12, v6, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 483
    .line 484
    .line 485
    invoke-interface {v14}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    move-object v12, v0

    .line 490
    check-cast v12, Lcom/apple/android/music/common/T0;

    .line 491
    .line 492
    const v0, 0x6c077850

    .line 493
    .line 494
    .line 495
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 496
    .line 497
    .line 498
    invoke-interface {v11, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 503
    .line 504
    .line 505
    move-result v2

    .line 506
    or-int/2addr v0, v2

    .line 507
    invoke-interface {v11, v15}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    move-result v2

    .line 511
    or-int/2addr v0, v2

    .line 512
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v2

    .line 516
    or-int/2addr v0, v2

    .line 517
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v2

    .line 521
    if-nez v0, :cond_e

    .line 522
    .line 523
    if-ne v2, v10, :cond_d

    .line 524
    .line 525
    goto :goto_2

    .line 526
    :cond_d
    move-object v0, v2

    .line 527
    move-object v2, v15

    .line 528
    goto :goto_3

    .line 529
    :cond_e
    :goto_2
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/p;

    .line 530
    .line 531
    const/4 v6, 0x0

    .line 532
    move-object v3, v14

    .line 533
    move-object v2, v15

    .line 534
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/social/fragments/onboarding/p;-><init>(Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;Landroid/content/Context;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 535
    .line 536
    .line 537
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    :goto_3
    check-cast v0, Loi/p;

    .line 541
    .line 542
    invoke-interface {v11}, Lz0/n;->J()V

    .line 543
    .line 544
    .line 545
    invoke-static {v12, v0, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 546
    .line 547
    .line 548
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v0

    .line 552
    check-cast v0, Landroid/net/Uri;

    .line 553
    .line 554
    if-eqz v0, :cond_f

    .line 555
    .line 556
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    check-cast v0, Landroid/net/Uri;

    .line 561
    .line 562
    sget-object v3, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 563
    .line 564
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    move-result v0

    .line 568
    if-nez v0, :cond_f

    .line 569
    .line 570
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    check-cast v0, Landroid/net/Uri;

    .line 575
    .line 576
    :goto_4
    move-object v12, v0

    .line 577
    goto :goto_5

    .line 578
    :cond_f
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    check-cast v0, Ljava/lang/String;

    .line 583
    .line 584
    goto :goto_4

    .line 585
    :goto_5
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    move-object v14, v0

    .line 590
    check-cast v14, Ljava/lang/String;

    .line 591
    .line 592
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    move-object v15, v0

    .line 597
    check-cast v15, Ljava/lang/String;

    .line 598
    .line 599
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    check-cast v0, Ljava/lang/Boolean;

    .line 604
    .line 605
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 606
    .line 607
    .line 608
    move-result v17

    .line 609
    const v0, 0x6c084195

    .line 610
    .line 611
    .line 612
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 613
    .line 614
    .line 615
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 616
    .line 617
    .line 618
    move-result v0

    .line 619
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v3

    .line 623
    if-nez v0, :cond_10

    .line 624
    .line 625
    if-ne v3, v10, :cond_11

    .line 626
    .line 627
    :cond_10
    new-instance v3, LFj/m;

    .line 628
    .line 629
    const/16 v0, 0xa

    .line 630
    .line 631
    invoke-direct {v3, v1, v0}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 632
    .line 633
    .line 634
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 635
    .line 636
    .line 637
    :cond_11
    move-object/from16 v19, v3

    .line 638
    .line 639
    check-cast v19, Loi/a;

    .line 640
    .line 641
    invoke-interface {v11}, Lz0/n;->J()V

    .line 642
    .line 643
    .line 644
    const v0, 0x6c084ad4

    .line 645
    .line 646
    .line 647
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 648
    .line 649
    .line 650
    move/from16 v0, v18

    .line 651
    .line 652
    invoke-interface {v11, v0}, Lz0/n;->c(Z)Z

    .line 653
    .line 654
    .line 655
    move-result v3

    .line 656
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 657
    .line 658
    .line 659
    move-result v6

    .line 660
    or-int/2addr v3, v6

    .line 661
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 662
    .line 663
    .line 664
    move-result v6

    .line 665
    or-int/2addr v3, v6

    .line 666
    move-object/from16 v6, v16

    .line 667
    .line 668
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 669
    .line 670
    .line 671
    move-result v8

    .line 672
    or-int/2addr v3, v8

    .line 673
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 674
    .line 675
    .line 676
    move-result v8

    .line 677
    or-int/2addr v3, v8

    .line 678
    invoke-interface {v11, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 679
    .line 680
    .line 681
    move-result v8

    .line 682
    or-int/2addr v3, v8

    .line 683
    invoke-interface {v11, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 684
    .line 685
    .line 686
    move-result v8

    .line 687
    or-int/2addr v3, v8

    .line 688
    invoke-interface {v11, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 689
    .line 690
    .line 691
    move-result v8

    .line 692
    or-int/2addr v3, v8

    .line 693
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v8

    .line 697
    if-nez v3, :cond_12

    .line 698
    .line 699
    if-ne v8, v10, :cond_13

    .line 700
    .line 701
    :cond_12
    move/from16 v18, v0

    .line 702
    .line 703
    goto :goto_6

    .line 704
    :cond_13
    move-object v4, v7

    .line 705
    goto :goto_7

    .line 706
    :goto_6
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/l;

    .line 707
    .line 708
    move-object v3, v2

    .line 709
    move-object v8, v9

    .line 710
    move-object v9, v13

    .line 711
    move-object v2, v1

    .line 712
    move/from16 v1, v18

    .line 713
    .line 714
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/social/fragments/onboarding/l;-><init>(ZLcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;Landroid/content/Context;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 715
    .line 716
    .line 717
    move-object v1, v2

    .line 718
    move-object v4, v7

    .line 719
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 720
    .line 721
    .line 722
    move-object v8, v0

    .line 723
    :goto_7
    check-cast v8, Loi/a;

    .line 724
    .line 725
    invoke-interface {v11}, Lz0/n;->J()V

    .line 726
    .line 727
    .line 728
    const v0, 0x6c08fe40

    .line 729
    .line 730
    .line 731
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 732
    .line 733
    .line 734
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 735
    .line 736
    .line 737
    move-result v0

    .line 738
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v2

    .line 742
    if-nez v0, :cond_14

    .line 743
    .line 744
    if-ne v2, v10, :cond_15

    .line 745
    .line 746
    :cond_14
    new-instance v2, LCk/e0;

    .line 747
    .line 748
    const/16 v0, 0x8

    .line 749
    .line 750
    invoke-direct {v2, v1, v0}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 751
    .line 752
    .line 753
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 754
    .line 755
    .line 756
    :cond_15
    move-object v6, v2

    .line 757
    check-cast v6, Loi/a;

    .line 758
    .line 759
    invoke-interface {v11}, Lz0/n;->J()V

    .line 760
    .line 761
    .line 762
    const v0, 0x6c08cff5

    .line 763
    .line 764
    .line 765
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 766
    .line 767
    .line 768
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 769
    .line 770
    .line 771
    move-result v0

    .line 772
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 773
    .line 774
    .line 775
    move-result-object v2

    .line 776
    if-nez v0, :cond_16

    .line 777
    .line 778
    if-ne v2, v10, :cond_17

    .line 779
    .line 780
    :cond_16
    new-instance v2, LI/Q;

    .line 781
    .line 782
    const/4 v0, 0x7

    .line 783
    invoke-direct {v2, v1, v0}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 784
    .line 785
    .line 786
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 787
    .line 788
    .line 789
    :cond_17
    move-object v7, v2

    .line 790
    check-cast v7, Loi/a;

    .line 791
    .line 792
    invoke-interface {v11}, Lz0/n;->J()V

    .line 793
    .line 794
    .line 795
    const v0, 0x6c08d964

    .line 796
    .line 797
    .line 798
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 799
    .line 800
    .line 801
    invoke-interface {v11, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 802
    .line 803
    .line 804
    move-result v0

    .line 805
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 806
    .line 807
    .line 808
    move-result v2

    .line 809
    or-int/2addr v0, v2

    .line 810
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 811
    .line 812
    .line 813
    move-result-object v2

    .line 814
    if-nez v0, :cond_18

    .line 815
    .line 816
    if-ne v2, v10, :cond_19

    .line 817
    .line 818
    :cond_18
    new-instance v2, LO/r;

    .line 819
    .line 820
    const/4 v0, 0x3

    .line 821
    invoke-direct {v2, v1, v0, v4}, LO/r;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 822
    .line 823
    .line 824
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 825
    .line 826
    .line 827
    :cond_19
    check-cast v2, Loi/l;

    .line 828
    .line 829
    invoke-interface {v11}, Lz0/n;->J()V

    .line 830
    .line 831
    .line 832
    const v0, 0x6c08e8c6

    .line 833
    .line 834
    .line 835
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 836
    .line 837
    .line 838
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 839
    .line 840
    .line 841
    move-result v0

    .line 842
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 843
    .line 844
    .line 845
    move-result v3

    .line 846
    or-int/2addr v0, v3

    .line 847
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v3

    .line 851
    if-nez v0, :cond_1a

    .line 852
    .line 853
    if-ne v3, v10, :cond_1b

    .line 854
    .line 855
    :cond_1a
    new-instance v3, LW/u;

    .line 856
    .line 857
    const/4 v0, 0x2

    .line 858
    invoke-direct {v3, v1, v0, v5}, LW/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 859
    .line 860
    .line 861
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 862
    .line 863
    .line 864
    :cond_1b
    move-object v9, v3

    .line 865
    check-cast v9, Loi/l;

    .line 866
    .line 867
    const v0, 0x6c08f873

    .line 868
    .line 869
    .line 870
    invoke-static {v11, v0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    move-result-object v0

    .line 874
    if-ne v0, v10, :cond_1c

    .line 875
    .line 876
    new-instance v0, Lcom/apple/android/music/library3/T;

    .line 877
    .line 878
    const/4 v1, 0x1

    .line 879
    invoke-direct {v0, v1}, Lcom/apple/android/music/library3/T;-><init>(I)V

    .line 880
    .line 881
    .line 882
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 883
    .line 884
    .line 885
    :cond_1c
    move-object v10, v0

    .line 886
    check-cast v10, Loi/p;

    .line 887
    .line 888
    invoke-interface {v11}, Lz0/n;->J()V

    .line 889
    .line 890
    .line 891
    move-object v5, v8

    .line 892
    move-object v8, v2

    .line 893
    move-object v2, v12

    .line 894
    const/4 v12, 0x0

    .line 895
    move-object v0, v14

    .line 896
    move-object v1, v15

    .line 897
    move/from16 v3, v17

    .line 898
    .line 899
    move-object/from16 v4, v19

    .line 900
    .line 901
    invoke-static/range {v0 .. v12}, Lcb/P0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Comparable;ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/p;Lz0/n;I)V

    .line 902
    .line 903
    .line 904
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 905
    .line 906
    .line 907
    return-void
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "socialOnboardingSetupId"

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

.method public final h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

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
    new-instance v3, LE8/a;

    .line 5
    .line 6
    const/4 p1, 0x4

    .line 7
    invoke-direct {v3, p0, p1}, LE8/a;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v5, LCk/h0;

    .line 11
    .line 12
    const/16 p1, 0xb

    .line 13
    .line 14
    invoke-direct {v5, p0, p1}, LCk/h0;-><init>(Ljava/lang/Object;I)V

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
    iput-object p0, v0, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->f:LSb/s1;

    .line 29
    .line 30
    return-void
.end method
