.class public final Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;
.super LYb/e;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u000e\u00b2\u0006\u0014\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006 \u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0008 \t*\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00070\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u000c\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\r\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;",
        "LYb/e;",
        "<init>",
        "()V",
        "",
        "Lab/b;",
        "playlists",
        "",
        "",
        "kotlin.jvm.PlatformType",
        "selectedIds",
        "",
        "isLoading",
        "showError",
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
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$a;-><init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$b;-><init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$e;-><init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->e:Landroidx/lifecycle/d0;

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

.method public static final h1(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Ljava/lang/String;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v3, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const-string v0, "key_profile_id"

    .line 16
    .line 17
    invoke-virtual {v3, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    new-instance v1, Lcom/apple/android/music/navigation/deeplink/b;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    const/16 v7, 0x1c

    .line 24
    .line 25
    const v2, 0x7f0a0096

    .line 26
    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 31
    .line 32
    .line 33
    sget-object p1, LM9/p;->f:LPj/c;

    .line 34
    .line 35
    invoke-interface {p1, v1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const/4 p1, 0x0

    .line 43
    const v0, 0x7f0a0087

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0, p1, p1, p1}, LO4/w;->e(ILandroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final d1(Lz0/n;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    const v0, -0x17acb3d0

    .line 6
    .line 7
    .line 8
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lq3/c;->a:Lz0/O0;

    .line 12
    .line 13
    invoke-interface {v10, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    move-object v2, v0

    .line 18
    check-cast v2, Landroidx/lifecycle/C;

    .line 19
    .line 20
    const v0, 0xf313447

    .line 21
    .line 22
    .line 23
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 31
    .line 32
    if-ne v0, v7, :cond_0

    .line 33
    .line 34
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 35
    .line 36
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    move-object v4, v0

    .line 44
    check-cast v4, Lz0/t0;

    .line 45
    .line 46
    invoke-interface {v10}, Lz0/n;->J()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->i1()Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->getSelectedPlaylistIds()Landroidx/lifecycle/MutableLiveData;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sget-object v3, Lbi/z;->a:Lbi/z;

    .line 58
    .line 59
    const/16 v5, 0x30

    .line 60
    .line 61
    invoke-static {v0, v3, v10, v5}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    const v0, 0xf31496d

    .line 66
    .line 67
    .line 68
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-ne v0, v7, :cond_1

    .line 76
    .line 77
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    move-object v3, v0

    .line 87
    check-cast v3, Lz0/t0;

    .line 88
    .line 89
    const v0, 0xf3150ed

    .line 90
    .line 91
    .line 92
    invoke-static {v10, v0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-ne v0, v7, :cond_2

    .line 97
    .line 98
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_2
    move-object v5, v0

    .line 108
    check-cast v5, Lz0/t0;

    .line 109
    .line 110
    invoke-interface {v10}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Ljava/util/List;

    .line 118
    .line 119
    check-cast v0, Ljava/util/Collection;

    .line 120
    .line 121
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_3

    .line 126
    .line 127
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Ljava/util/Set;

    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    check-cast v6, Ljava/util/List;

    .line 142
    .line 143
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    if-ne v0, v6, :cond_3

    .line 148
    .line 149
    const/4 v0, 0x1

    .line 150
    :goto_0
    move v9, v0

    .line 151
    goto :goto_1

    .line 152
    :cond_3
    const/4 v0, 0x0

    .line 153
    goto :goto_0

    .line 154
    :goto_1
    sget-object v11, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    const v0, 0xf317156

    .line 157
    .line 158
    .line 159
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    invoke-interface {v10, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    or-int/2addr v0, v6

    .line 171
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    if-nez v0, :cond_4

    .line 176
    .line 177
    if-ne v6, v7, :cond_5

    .line 178
    .line 179
    :cond_4
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/w;

    .line 180
    .line 181
    const/4 v6, 0x0

    .line 182
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/social/fragments/onboarding/w;-><init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Landroidx/lifecycle/C;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    move-object v6, v0

    .line 189
    :cond_5
    check-cast v6, Loi/p;

    .line 190
    .line 191
    invoke-interface {v10}, Lz0/n;->J()V

    .line 192
    .line 193
    .line 194
    invoke-static {v11, v6, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 195
    .line 196
    .line 197
    if-eqz v9, :cond_6

    .line 198
    .line 199
    const v0, 0xf33240f

    .line 200
    .line 201
    .line 202
    const v2, 0x7f140b6c

    .line 203
    .line 204
    .line 205
    :goto_2
    invoke-static {v10, v0, v2, v10}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    move-object v2, v0

    .line 210
    goto :goto_3

    .line 211
    :cond_6
    const v0, 0xf332bcd

    .line 212
    .line 213
    .line 214
    const v2, 0x7f1402ef

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :goto_3
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, Ljava/util/List;

    .line 223
    .line 224
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    check-cast v6, Ljava/util/Set;

    .line 229
    .line 230
    const-string v11, "SheetContent$lambda$3(...)"

    .line 231
    .line 232
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v11

    .line 239
    check-cast v11, Ljava/lang/Boolean;

    .line 240
    .line 241
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 242
    .line 243
    .line 244
    move-result v11

    .line 245
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v12

    .line 249
    check-cast v12, Ljava/lang/Boolean;

    .line 250
    .line 251
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 252
    .line 253
    .line 254
    move-result v12

    .line 255
    const v13, 0xf334f4f

    .line 256
    .line 257
    .line 258
    invoke-interface {v10, v13}, Lz0/n;->P(I)V

    .line 259
    .line 260
    .line 261
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v13

    .line 265
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v14

    .line 269
    if-nez v13, :cond_7

    .line 270
    .line 271
    if-ne v14, v7, :cond_8

    .line 272
    .line 273
    :cond_7
    new-instance v14, LI/q0;

    .line 274
    .line 275
    const/4 v13, 0x6

    .line 276
    invoke-direct {v14, v1, v13}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 277
    .line 278
    .line 279
    invoke-interface {v10, v14}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    :cond_8
    check-cast v14, Loi/a;

    .line 283
    .line 284
    invoke-interface {v10}, Lz0/n;->J()V

    .line 285
    .line 286
    .line 287
    const v13, 0xf335862

    .line 288
    .line 289
    .line 290
    invoke-interface {v10, v13}, Lz0/n;->P(I)V

    .line 291
    .line 292
    .line 293
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v13

    .line 297
    invoke-interface {v10, v9}, Lz0/n;->c(Z)Z

    .line 298
    .line 299
    .line 300
    move-result v15

    .line 301
    or-int/2addr v13, v15

    .line 302
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v15

    .line 306
    if-nez v13, :cond_9

    .line 307
    .line 308
    if-ne v15, v7, :cond_a

    .line 309
    .line 310
    :cond_9
    new-instance v15, Lcom/apple/android/music/social/fragments/onboarding/q;

    .line 311
    .line 312
    invoke-direct {v15, v1, v9, v4}, Lcom/apple/android/music/social/fragments/onboarding/q;-><init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;ZLz0/t0;)V

    .line 313
    .line 314
    .line 315
    invoke-interface {v10, v15}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    :cond_a
    check-cast v15, Loi/a;

    .line 319
    .line 320
    invoke-interface {v10}, Lz0/n;->J()V

    .line 321
    .line 322
    .line 323
    const v4, 0xf336f6f

    .line 324
    .line 325
    .line 326
    invoke-interface {v10, v4}, Lz0/n;->P(I)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v4

    .line 333
    invoke-interface {v10, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v9

    .line 337
    or-int/2addr v4, v9

    .line 338
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v9

    .line 342
    if-nez v4, :cond_b

    .line 343
    .line 344
    if-ne v9, v7, :cond_c

    .line 345
    .line 346
    :cond_b
    new-instance v9, Lcom/apple/android/music/social/fragments/onboarding/r;

    .line 347
    .line 348
    const/4 v4, 0x0

    .line 349
    invoke-direct {v9, v1, v4, v8}, Lcom/apple/android/music/social/fragments/onboarding/r;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    invoke-interface {v10, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :cond_c
    check-cast v9, Loi/l;

    .line 356
    .line 357
    invoke-interface {v10}, Lz0/n;->J()V

    .line 358
    .line 359
    .line 360
    const v4, 0xf338730

    .line 361
    .line 362
    .line 363
    invoke-interface {v10, v4}, Lz0/n;->P(I)V

    .line 364
    .line 365
    .line 366
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v4

    .line 370
    invoke-interface {v10, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v13

    .line 374
    or-int/2addr v4, v13

    .line 375
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v13

    .line 379
    if-nez v4, :cond_d

    .line 380
    .line 381
    if-ne v13, v7, :cond_e

    .line 382
    .line 383
    :cond_d
    new-instance v13, Lcom/apple/android/music/social/fragments/onboarding/s;

    .line 384
    .line 385
    invoke-direct {v13, v1, v3, v8}, Lcom/apple/android/music/social/fragments/onboarding/s;-><init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Lz0/t0;Lz0/t0;)V

    .line 386
    .line 387
    .line 388
    invoke-interface {v10, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    :cond_e
    check-cast v13, Loi/a;

    .line 392
    .line 393
    invoke-interface {v10}, Lz0/n;->J()V

    .line 394
    .line 395
    .line 396
    const v4, 0xf3396b8

    .line 397
    .line 398
    .line 399
    invoke-interface {v10, v4}, Lz0/n;->P(I)V

    .line 400
    .line 401
    .line 402
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v4

    .line 406
    invoke-interface {v10, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v16

    .line 410
    or-int v4, v4, v16

    .line 411
    .line 412
    move-object/from16 v16, v0

    .line 413
    .line 414
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    if-nez v4, :cond_f

    .line 419
    .line 420
    if-ne v0, v7, :cond_10

    .line 421
    .line 422
    :cond_f
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/t;

    .line 423
    .line 424
    invoke-direct {v0, v1, v5, v3, v8}, Lcom/apple/android/music/social/fragments/onboarding/t;-><init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 425
    .line 426
    .line 427
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    :cond_10
    check-cast v0, Loi/a;

    .line 431
    .line 432
    invoke-interface {v10}, Lz0/n;->J()V

    .line 433
    .line 434
    .line 435
    move v3, v11

    .line 436
    const/4 v11, 0x0

    .line 437
    move-object v1, v6

    .line 438
    move-object v7, v9

    .line 439
    move v4, v12

    .line 440
    move-object v8, v13

    .line 441
    move-object v5, v14

    .line 442
    move-object v6, v15

    .line 443
    move-object v9, v0

    .line 444
    move-object/from16 v0, v16

    .line 445
    .line 446
    invoke-static/range {v0 .. v11}, Lcb/d1;->c(Ljava/util/List;Ljava/util/Set;Ljava/lang/String;ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lz0/n;I)V

    .line 447
    .line 448
    .line 449
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 450
    .line 451
    .line 452
    return-void
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "socialOnboardingSharePlaylists"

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

.method public final i1()Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 8
    .line 9
    return-object p0
.end method
