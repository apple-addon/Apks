.class public final Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;
.super LYb/e;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0015\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0008\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002\u00b2\u0006,\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r \u000e*\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b0\u000b8\nX\u008a\u0084\u0002\u00b2\u0006\u0016\u0010\u0011\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00108\nX\u008a\u0084\u0002\u00b2\u0006\u0016\u0010\u0013\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00108\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u000c8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;",
        "LYb/e;",
        "<init>",
        "()V",
        "",
        "isLoading",
        "isButtonVisible",
        "showNoContacts",
        "showError",
        "Lcom/apple/android/music/model/social/ContactsPageData;",
        "contactsPageData",
        "",
        "",
        "Lcom/apple/android/music/model/SocialProfileStatus;",
        "kotlin.jvm.PlatformType",
        "statusOverrides",
        "Lcom/apple/android/music/common/T0;",
        "contactsResult",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "userProfileResult",
        "profileShareUrl",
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
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$a;-><init>(Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$b;-><init>(Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment$e;-><init>(Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->e:Landroidx/lifecycle/d0;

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
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    const v0, 0x70a87d90

    .line 6
    .line 7
    .line 8
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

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
    check-cast v2, Landroid/content/Context;

    .line 19
    .line 20
    const v0, -0x1616ad06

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
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 31
    .line 32
    if-ne v0, v8, :cond_0

    .line 33
    .line 34
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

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
    move-object v5, v0

    .line 44
    check-cast v5, Lz0/t0;

    .line 45
    .line 46
    const v0, -0x1616a4c6

    .line 47
    .line 48
    .line 49
    invoke-static {v10, v0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-ne v0, v8, :cond_1

    .line 54
    .line 55
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    move-object v4, v0

    .line 65
    check-cast v4, Lz0/t0;

    .line 66
    .line 67
    const v0, -0x16169ca6

    .line 68
    .line 69
    .line 70
    invoke-static {v10, v0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-ne v0, v8, :cond_2

    .line 75
    .line 76
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 77
    .line 78
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    move-object v7, v0

    .line 86
    check-cast v7, Lz0/t0;

    .line 87
    .line 88
    const v0, -0x16169526

    .line 89
    .line 90
    .line 91
    invoke-static {v10, v0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-ne v0, v8, :cond_3

    .line 96
    .line 97
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_3
    move-object v9, v0

    .line 107
    check-cast v9, Lz0/t0;

    .line 108
    .line 109
    const v0, -0x16168cb4

    .line 110
    .line 111
    .line 112
    invoke-static {v10, v0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const/4 v11, 0x0

    .line 117
    if-ne v0, v8, :cond_4

    .line 118
    .line 119
    invoke-static {v11}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    move-object v12, v0

    .line 127
    check-cast v12, Lz0/t0;

    .line 128
    .line 129
    invoke-interface {v10}, Lz0/n;->J()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->getStatusOverrides()Landroidx/lifecycle/MutableLiveData;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sget-object v3, Lbi/y;->a:Lbi/y;

    .line 141
    .line 142
    const/16 v6, 0x30

    .line 143
    .line 144
    invoke-static {v0, v3, v10, v6}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 145
    .line 146
    .line 147
    move-result-object v13

    .line 148
    const v0, -0x16167771

    .line 149
    .line 150
    .line 151
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 152
    .line 153
    .line 154
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    if-nez v0, :cond_5

    .line 163
    .line 164
    if-ne v3, v8, :cond_6

    .line 165
    .line 166
    :cond_5
    new-instance v3, LBa/O;

    .line 167
    .line 168
    const/4 v0, 0x5

    .line 169
    invoke-direct {v3, v1, v0}, LBa/O;-><init>(Ljava/lang/Object;I)V

    .line 170
    .line 171
    .line 172
    invoke-interface {v10, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_6
    move-object v14, v3

    .line 176
    check-cast v14, Loi/a;

    .line 177
    .line 178
    invoke-interface {v10}, Lz0/n;->J()V

    .line 179
    .line 180
    .line 181
    new-instance v0, Li/e;

    .line 182
    .line 183
    invoke-direct {v0}, Li/a;-><init>()V

    .line 184
    .line 185
    .line 186
    const v3, -0x16165378

    .line 187
    .line 188
    .line 189
    invoke-interface {v10, v3}, Lz0/n;->P(I)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    invoke-interface {v10, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    or-int/2addr v3, v6

    .line 201
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    if-nez v3, :cond_7

    .line 206
    .line 207
    if-ne v6, v8, :cond_8

    .line 208
    .line 209
    :cond_7
    new-instance v6, Lcom/apple/android/music/social/fragments/onboarding/a;

    .line 210
    .line 211
    invoke-direct {v6, v2, v1, v5, v4}, Lcom/apple/android/music/social/fragments/onboarding/a;-><init>(Landroid/content/Context;Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lz0/t0;Lz0/t0;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v10, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    :cond_8
    check-cast v6, Loi/l;

    .line 218
    .line 219
    invoke-interface {v10}, Lz0/n;->J()V

    .line 220
    .line 221
    .line 222
    invoke-static {v0, v6, v10}, LW/K;->g(Li/e;Loi/l;Lz0/n;)Lf/j;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->getContactsListLiveData()Landroidx/lifecycle/H;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v0, v10}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 235
    .line 236
    .line 237
    move-result-object v15

    .line 238
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->getUserProfileLiveData()Landroidx/lifecycle/H;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-static {v0, v10}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    invoke-virtual {v6}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->getProfileShareUrlLiveData()Landroidx/lifecycle/H;

    .line 255
    .line 256
    .line 257
    move-result-object v6

    .line 258
    invoke-static {v6, v10}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    sget-object v11, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 263
    .line 264
    move-object/from16 v17, v0

    .line 265
    .line 266
    const v0, -0x16161a39

    .line 267
    .line 268
    .line 269
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 270
    .line 271
    .line 272
    invoke-interface {v10, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v18

    .line 280
    or-int v0, v0, v18

    .line 281
    .line 282
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v18

    .line 286
    or-int v0, v0, v18

    .line 287
    .line 288
    move/from16 v18, v0

    .line 289
    .line 290
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    if-nez v18, :cond_a

    .line 295
    .line 296
    if-ne v0, v8, :cond_9

    .line 297
    .line 298
    goto :goto_0

    .line 299
    :cond_9
    move-object/from16 v20, v6

    .line 300
    .line 301
    move-object/from16 v19, v17

    .line 302
    .line 303
    move-object/from16 v17, v4

    .line 304
    .line 305
    goto :goto_1

    .line 306
    :cond_a
    :goto_0
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/d;

    .line 307
    .line 308
    move-object/from16 v18, v6

    .line 309
    .line 310
    const/4 v6, 0x0

    .line 311
    move-object/from16 v19, v2

    .line 312
    .line 313
    move-object v2, v1

    .line 314
    move-object/from16 v1, v19

    .line 315
    .line 316
    move-object/from16 v19, v17

    .line 317
    .line 318
    move-object/from16 v20, v18

    .line 319
    .line 320
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/social/fragments/onboarding/d;-><init>(Landroid/content/Context;Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lf/j;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 321
    .line 322
    .line 323
    move-object/from16 v17, v2

    .line 324
    .line 325
    move-object v2, v1

    .line 326
    move-object/from16 v1, v17

    .line 327
    .line 328
    move-object/from16 v17, v4

    .line 329
    .line 330
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    :goto_1
    check-cast v0, Loi/p;

    .line 334
    .line 335
    invoke-interface {v10}, Lz0/n;->J()V

    .line 336
    .line 337
    .line 338
    invoke-static {v11, v0, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 339
    .line 340
    .line 341
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    move-object v11, v0

    .line 346
    check-cast v11, Lcom/apple/android/music/common/T0;

    .line 347
    .line 348
    const v0, -0x1615d6cb

    .line 349
    .line 350
    .line 351
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 352
    .line 353
    .line 354
    invoke-interface {v10, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    or-int/2addr v0, v3

    .line 363
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    if-nez v0, :cond_c

    .line 368
    .line 369
    if-ne v3, v8, :cond_b

    .line 370
    .line 371
    goto :goto_2

    .line 372
    :cond_b
    move-object v15, v7

    .line 373
    move-object v6, v9

    .line 374
    move-object/from16 v18, v12

    .line 375
    .line 376
    move-object v12, v1

    .line 377
    move-object v9, v2

    .line 378
    goto :goto_3

    .line 379
    :cond_c
    :goto_2
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/e;

    .line 380
    .line 381
    move-object v3, v5

    .line 382
    move-object v5, v7

    .line 383
    const/4 v7, 0x0

    .line 384
    move-object v6, v9

    .line 385
    move-object v4, v12

    .line 386
    move-object v9, v2

    .line 387
    move-object v2, v15

    .line 388
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/social/fragments/onboarding/e;-><init>(Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 389
    .line 390
    .line 391
    move-object v12, v1

    .line 392
    move-object/from16 v18, v4

    .line 393
    .line 394
    move-object v15, v5

    .line 395
    move-object v5, v3

    .line 396
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    move-object v3, v0

    .line 400
    :goto_3
    check-cast v3, Loi/p;

    .line 401
    .line 402
    invoke-interface {v10}, Lz0/n;->J()V

    .line 403
    .line 404
    .line 405
    invoke-static {v11, v3, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 406
    .line 407
    .line 408
    invoke-interface/range {v19 .. v19}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 413
    .line 414
    const v1, -0x16158548

    .line 415
    .line 416
    .line 417
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 418
    .line 419
    .line 420
    move-object/from16 v4, v19

    .line 421
    .line 422
    invoke-interface {v10, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    move-result v1

    .line 426
    invoke-interface {v10, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result v2

    .line 430
    or-int/2addr v1, v2

    .line 431
    invoke-interface {v10, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    or-int/2addr v1, v2

    .line 436
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    if-nez v1, :cond_e

    .line 441
    .line 442
    if-ne v2, v8, :cond_d

    .line 443
    .line 444
    goto :goto_4

    .line 445
    :cond_d
    move-object v1, v2

    .line 446
    move-object v2, v9

    .line 447
    move-object v3, v14

    .line 448
    goto :goto_5

    .line 449
    :cond_e
    :goto_4
    new-instance v1, Lcom/apple/android/music/social/fragments/onboarding/f;

    .line 450
    .line 451
    const/4 v7, 0x0

    .line 452
    move-object v2, v9

    .line 453
    move-object v3, v14

    .line 454
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/social/fragments/onboarding/f;-><init>(Landroid/content/Context;Loi/a;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 455
    .line 456
    .line 457
    invoke-interface {v10, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    :goto_5
    check-cast v1, Loi/p;

    .line 461
    .line 462
    invoke-interface {v10}, Lz0/n;->J()V

    .line 463
    .line 464
    .line 465
    invoke-static {v0, v1, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 466
    .line 467
    .line 468
    const v0, 0x7f140195

    .line 469
    .line 470
    .line 471
    invoke-static {v10, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    const v1, 0x7f140194

    .line 476
    .line 477
    .line 478
    invoke-static {v10, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v1

    .line 482
    invoke-interface/range {v18 .. v18}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    check-cast v4, Lcom/apple/android/music/model/social/ContactsPageData;

    .line 487
    .line 488
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v7

    .line 492
    check-cast v7, Ljava/util/Map;

    .line 493
    .line 494
    const v9, -0x16151748

    .line 495
    .line 496
    .line 497
    invoke-interface {v10, v9}, Lz0/n;->P(I)V

    .line 498
    .line 499
    .line 500
    invoke-interface {v10, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    move-result v4

    .line 504
    invoke-interface {v10, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    move-result v7

    .line 508
    or-int/2addr v4, v7

    .line 509
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v7

    .line 513
    if-nez v4, :cond_10

    .line 514
    .line 515
    if-ne v7, v8, :cond_f

    .line 516
    .line 517
    goto :goto_6

    .line 518
    :cond_f
    move-object/from16 v23, v15

    .line 519
    .line 520
    goto/16 :goto_16

    .line 521
    .line 522
    :cond_10
    :goto_6
    invoke-interface/range {v18 .. v18}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v4

    .line 526
    check-cast v4, Lcom/apple/android/music/model/social/ContactsPageData;

    .line 527
    .line 528
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v7

    .line 532
    check-cast v7, Ljava/util/Map;

    .line 533
    .line 534
    const-string v9, "SheetContent$lambda$15(...)"

    .line 535
    .line 536
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 537
    .line 538
    .line 539
    if-nez v4, :cond_11

    .line 540
    .line 541
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 542
    .line 543
    move-object v7, v0

    .line 544
    move-object/from16 v23, v15

    .line 545
    .line 546
    goto/16 :goto_15

    .line 547
    .line 548
    :cond_11
    new-instance v9, Ljava/util/ArrayList;

    .line 549
    .line 550
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v4}, Lcom/apple/android/music/model/social/ContactsPageData;->getContactsToFollow()Ljava/util/List;

    .line 554
    .line 555
    .line 556
    move-result-object v11

    .line 557
    const-string v18, ""

    .line 558
    .line 559
    const-string v14, "@"

    .line 560
    .line 561
    if-eqz v11, :cond_1b

    .line 562
    .line 563
    check-cast v11, Ljava/lang/Iterable;

    .line 564
    .line 565
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 566
    .line 567
    .line 568
    move-result-object v11

    .line 569
    :goto_7
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 570
    .line 571
    .line 572
    move-result v21

    .line 573
    if-eqz v21, :cond_1b

    .line 574
    .line 575
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v21

    .line 579
    move-object/from16 v22, v4

    .line 580
    .line 581
    move-object/from16 v4, v21

    .line 582
    .line 583
    check-cast v4, Lcom/apple/android/music/model/SocialProfile;

    .line 584
    .line 585
    if-nez v4, :cond_13

    .line 586
    .line 587
    :cond_12
    move-object/from16 v21, v11

    .line 588
    .line 589
    :goto_8
    move-object/from16 v23, v15

    .line 590
    .line 591
    goto/16 :goto_e

    .line 592
    .line 593
    :cond_13
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v21

    .line 597
    if-eqz v21, :cond_12

    .line 598
    .line 599
    invoke-static/range {v21 .. v21}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 600
    .line 601
    .line 602
    move-result v23

    .line 603
    if-nez v23, :cond_14

    .line 604
    .line 605
    move-object/from16 v33, v21

    .line 606
    .line 607
    move-object/from16 v21, v11

    .line 608
    .line 609
    move-object/from16 v11, v33

    .line 610
    .line 611
    goto :goto_9

    .line 612
    :cond_14
    move-object/from16 v21, v11

    .line 613
    .line 614
    const/4 v11, 0x0

    .line 615
    :goto_9
    if-nez v11, :cond_15

    .line 616
    .line 617
    goto :goto_8

    .line 618
    :cond_15
    move-object/from16 v23, v15

    .line 619
    .line 620
    const-string v15, "_follow"

    .line 621
    .line 622
    invoke-virtual {v11, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v25

    .line 626
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v15

    .line 630
    if-nez v15, :cond_16

    .line 631
    .line 632
    move-object/from16 v27, v18

    .line 633
    .line 634
    goto :goto_a

    .line 635
    :cond_16
    move-object/from16 v27, v15

    .line 636
    .line 637
    :goto_a
    invoke-virtual {v4}, Lcom/apple/android/music/model/SocialProfile;->getContactDetails()Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 638
    .line 639
    .line 640
    move-result-object v15

    .line 641
    if-eqz v15, :cond_17

    .line 642
    .line 643
    invoke-virtual {v15}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getEmails()Ljava/util/List;

    .line 644
    .line 645
    .line 646
    move-result-object v15

    .line 647
    if-eqz v15, :cond_17

    .line 648
    .line 649
    invoke-static {v15}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v15

    .line 653
    check-cast v15, Ljava/lang/String;

    .line 654
    .line 655
    move-object/from16 v28, v15

    .line 656
    .line 657
    goto :goto_b

    .line 658
    :cond_17
    const/16 v28, 0x0

    .line 659
    .line 660
    :goto_b
    invoke-virtual {v4}, Lcom/apple/android/music/model/SocialProfile;->getHandle()Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v15

    .line 664
    move-object/from16 v26, v11

    .line 665
    .line 666
    if-eqz v15, :cond_19

    .line 667
    .line 668
    const/4 v11, 0x0

    .line 669
    invoke-static {v15, v14, v11}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 670
    .line 671
    .line 672
    move-result v24

    .line 673
    if-eqz v24, :cond_18

    .line 674
    .line 675
    goto :goto_c

    .line 676
    :cond_18
    invoke-virtual {v14, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v15

    .line 680
    :goto_c
    move-object/from16 v29, v15

    .line 681
    .line 682
    goto :goto_d

    .line 683
    :cond_19
    const/16 v29, 0x0

    .line 684
    .line 685
    :goto_d
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v30

    .line 689
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 690
    .line 691
    .line 692
    move-result-object v11

    .line 693
    invoke-interface {v7, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v11

    .line 697
    check-cast v11, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 698
    .line 699
    if-nez v11, :cond_1a

    .line 700
    .line 701
    invoke-virtual {v4}, Lcom/apple/android/music/model/SocialProfile;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 702
    .line 703
    .line 704
    move-result-object v11

    .line 705
    if-nez v11, :cond_1a

    .line 706
    .line 707
    sget-object v11, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 708
    .line 709
    :cond_1a
    move-object/from16 v31, v11

    .line 710
    .line 711
    iget-boolean v4, v4, Lcom/apple/android/music/model/SocialProfile;->isPrivate:Z

    .line 712
    .line 713
    new-instance v24, Lab/a$a;

    .line 714
    .line 715
    move/from16 v32, v4

    .line 716
    .line 717
    invoke-direct/range {v24 .. v32}, Lab/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/SocialProfileStatus;Z)V

    .line 718
    .line 719
    .line 720
    move-object/from16 v4, v24

    .line 721
    .line 722
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 723
    .line 724
    .line 725
    :goto_e
    move-object/from16 v11, v21

    .line 726
    .line 727
    move-object/from16 v4, v22

    .line 728
    .line 729
    move-object/from16 v15, v23

    .line 730
    .line 731
    goto/16 :goto_7

    .line 732
    .line 733
    :cond_1b
    move-object/from16 v22, v4

    .line 734
    .line 735
    move-object/from16 v23, v15

    .line 736
    .line 737
    new-instance v4, Ljava/util/ArrayList;

    .line 738
    .line 739
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 740
    .line 741
    .line 742
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/model/social/ContactsPageData;->getContactsToInvite()Ljava/util/List;

    .line 743
    .line 744
    .line 745
    move-result-object v7

    .line 746
    if-eqz v7, :cond_22

    .line 747
    .line 748
    check-cast v7, Ljava/lang/Iterable;

    .line 749
    .line 750
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 751
    .line 752
    .line 753
    move-result-object v7

    .line 754
    :goto_f
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 755
    .line 756
    .line 757
    move-result v11

    .line 758
    if-eqz v11, :cond_22

    .line 759
    .line 760
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v11

    .line 764
    check-cast v11, Lcom/apple/android/music/model/SocialProfile;

    .line 765
    .line 766
    if-nez v11, :cond_1c

    .line 767
    .line 768
    move-object/from16 v21, v7

    .line 769
    .line 770
    const/4 v11, 0x0

    .line 771
    goto :goto_14

    .line 772
    :cond_1c
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 773
    .line 774
    .line 775
    move-result-object v15

    .line 776
    if-nez v15, :cond_1d

    .line 777
    .line 778
    move-object/from16 v15, v18

    .line 779
    .line 780
    :cond_1d
    move-object/from16 v21, v7

    .line 781
    .line 782
    const-string v7, "_invite"

    .line 783
    .line 784
    invoke-virtual {v15, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object v25

    .line 788
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v7

    .line 792
    if-nez v7, :cond_1e

    .line 793
    .line 794
    move-object/from16 v27, v18

    .line 795
    .line 796
    goto :goto_10

    .line 797
    :cond_1e
    move-object/from16 v27, v7

    .line 798
    .line 799
    :goto_10
    invoke-virtual {v11}, Lcom/apple/android/music/model/SocialProfile;->getContactDetails()Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 800
    .line 801
    .line 802
    move-result-object v7

    .line 803
    if-eqz v7, :cond_1f

    .line 804
    .line 805
    invoke-virtual {v7}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getEmails()Ljava/util/List;

    .line 806
    .line 807
    .line 808
    move-result-object v7

    .line 809
    if-eqz v7, :cond_1f

    .line 810
    .line 811
    invoke-static {v7}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 812
    .line 813
    .line 814
    move-result-object v7

    .line 815
    check-cast v7, Ljava/lang/String;

    .line 816
    .line 817
    move-object/from16 v28, v7

    .line 818
    .line 819
    goto :goto_11

    .line 820
    :cond_1f
    const/16 v28, 0x0

    .line 821
    .line 822
    :goto_11
    invoke-virtual {v11}, Lcom/apple/android/music/model/SocialProfile;->getHandle()Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v7

    .line 826
    move-object/from16 v22, v11

    .line 827
    .line 828
    const/4 v11, 0x0

    .line 829
    if-eqz v7, :cond_21

    .line 830
    .line 831
    invoke-static {v7, v14, v11}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 832
    .line 833
    .line 834
    move-result v19

    .line 835
    if-eqz v19, :cond_20

    .line 836
    .line 837
    goto :goto_12

    .line 838
    :cond_20
    invoke-virtual {v14, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 839
    .line 840
    .line 841
    move-result-object v7

    .line 842
    :goto_12
    move-object/from16 v29, v7

    .line 843
    .line 844
    goto :goto_13

    .line 845
    :cond_21
    const/16 v29, 0x0

    .line 846
    .line 847
    :goto_13
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 848
    .line 849
    .line 850
    move-result-object v30

    .line 851
    sget-object v31, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 852
    .line 853
    new-instance v24, Lab/a$a;

    .line 854
    .line 855
    const/16 v32, 0x0

    .line 856
    .line 857
    move-object/from16 v26, v15

    .line 858
    .line 859
    invoke-direct/range {v24 .. v32}, Lab/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/SocialProfileStatus;Z)V

    .line 860
    .line 861
    .line 862
    move-object/from16 v7, v24

    .line 863
    .line 864
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 865
    .line 866
    .line 867
    :goto_14
    move-object/from16 v7, v21

    .line 868
    .line 869
    goto :goto_f

    .line 870
    :cond_22
    new-instance v7, Ljava/util/ArrayList;

    .line 871
    .line 872
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 873
    .line 874
    .line 875
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 876
    .line 877
    .line 878
    move-result v11

    .line 879
    if-nez v11, :cond_23

    .line 880
    .line 881
    new-instance v11, Lab/a$b;

    .line 882
    .line 883
    invoke-direct {v11, v0}, Lab/a$b;-><init>(Ljava/lang/String;)V

    .line 884
    .line 885
    .line 886
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 887
    .line 888
    .line 889
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 890
    .line 891
    .line 892
    :cond_23
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 893
    .line 894
    .line 895
    move-result v0

    .line 896
    if-nez v0, :cond_24

    .line 897
    .line 898
    new-instance v0, Lab/a$b;

    .line 899
    .line 900
    invoke-direct {v0, v1}, Lab/a$b;-><init>(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 904
    .line 905
    .line 906
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 907
    .line 908
    .line 909
    :cond_24
    :goto_15
    invoke-interface {v10, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 910
    .line 911
    .line 912
    :goto_16
    check-cast v7, Ljava/util/List;

    .line 913
    .line 914
    invoke-interface {v10}, Lz0/n;->J()V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v12}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->i1()Z

    .line 918
    .line 919
    .line 920
    move-result v0

    .line 921
    xor-int/lit8 v0, v0, 0x1

    .line 922
    .line 923
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 924
    .line 925
    .line 926
    move-result-object v1

    .line 927
    check-cast v1, Ljava/lang/Boolean;

    .line 928
    .line 929
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 930
    .line 931
    .line 932
    move-result v1

    .line 933
    invoke-interface/range {v17 .. v17}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 934
    .line 935
    .line 936
    move-result-object v4

    .line 937
    check-cast v4, Ljava/lang/Boolean;

    .line 938
    .line 939
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 940
    .line 941
    .line 942
    move-result v4

    .line 943
    invoke-interface/range {v23 .. v23}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 944
    .line 945
    .line 946
    move-result-object v9

    .line 947
    check-cast v9, Ljava/lang/Boolean;

    .line 948
    .line 949
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 950
    .line 951
    .line 952
    move-result v9

    .line 953
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 954
    .line 955
    .line 956
    move-result-object v11

    .line 957
    check-cast v11, Ljava/lang/Boolean;

    .line 958
    .line 959
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 960
    .line 961
    .line 962
    move-result v11

    .line 963
    const v14, -0x1614de04

    .line 964
    .line 965
    .line 966
    invoke-interface {v10, v14}, Lz0/n;->P(I)V

    .line 967
    .line 968
    .line 969
    invoke-interface {v10, v12}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 970
    .line 971
    .line 972
    move-result v14

    .line 973
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v15

    .line 977
    if-nez v14, :cond_25

    .line 978
    .line 979
    if-ne v15, v8, :cond_26

    .line 980
    .line 981
    :cond_25
    new-instance v15, LCk/C;

    .line 982
    .line 983
    const/4 v14, 0x6

    .line 984
    invoke-direct {v15, v12, v14}, LCk/C;-><init>(Ljava/lang/Object;I)V

    .line 985
    .line 986
    .line 987
    invoke-interface {v10, v15}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 988
    .line 989
    .line 990
    :cond_26
    check-cast v15, Loi/a;

    .line 991
    .line 992
    invoke-interface {v10}, Lz0/n;->J()V

    .line 993
    .line 994
    .line 995
    const v14, -0x1614d4ba

    .line 996
    .line 997
    .line 998
    invoke-interface {v10, v14}, Lz0/n;->P(I)V

    .line 999
    .line 1000
    .line 1001
    invoke-interface {v10, v12}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1002
    .line 1003
    .line 1004
    move-result v14

    .line 1005
    invoke-interface {v10, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1006
    .line 1007
    .line 1008
    move-result v16

    .line 1009
    or-int v14, v14, v16

    .line 1010
    .line 1011
    invoke-interface {v10, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1012
    .line 1013
    .line 1014
    move-result v16

    .line 1015
    or-int v14, v14, v16

    .line 1016
    .line 1017
    move/from16 v16, v0

    .line 1018
    .line 1019
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v0

    .line 1023
    if-nez v14, :cond_27

    .line 1024
    .line 1025
    if-ne v0, v8, :cond_28

    .line 1026
    .line 1027
    :cond_27
    new-instance v0, Lcom/apple/android/music/library3/librarypin/b;

    .line 1028
    .line 1029
    invoke-direct {v0, v12, v2, v3, v5}, Lcom/apple/android/music/library3/librarypin/b;-><init>(Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Landroid/content/Context;Loi/a;Lz0/t0;)V

    .line 1030
    .line 1031
    .line 1032
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1033
    .line 1034
    .line 1035
    :cond_28
    check-cast v0, Loi/a;

    .line 1036
    .line 1037
    invoke-interface {v10}, Lz0/n;->J()V

    .line 1038
    .line 1039
    .line 1040
    const v3, -0x1614a44d

    .line 1041
    .line 1042
    .line 1043
    invoke-interface {v10, v3}, Lz0/n;->P(I)V

    .line 1044
    .line 1045
    .line 1046
    invoke-interface {v10, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1047
    .line 1048
    .line 1049
    move-result v3

    .line 1050
    invoke-interface {v10, v12}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1051
    .line 1052
    .line 1053
    move-result v14

    .line 1054
    or-int/2addr v3, v14

    .line 1055
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v14

    .line 1059
    if-nez v3, :cond_29

    .line 1060
    .line 1061
    if-ne v14, v8, :cond_2a

    .line 1062
    .line 1063
    :cond_29
    new-instance v14, Lcom/apple/android/music/social/fragments/onboarding/b;

    .line 1064
    .line 1065
    invoke-direct {v14, v2, v12, v6, v5}, Lcom/apple/android/music/social/fragments/onboarding/b;-><init>(Landroid/content/Context;Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lz0/t0;Lz0/t0;)V

    .line 1066
    .line 1067
    .line 1068
    invoke-interface {v10, v14}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1069
    .line 1070
    .line 1071
    :cond_2a
    check-cast v14, Loi/a;

    .line 1072
    .line 1073
    invoke-interface {v10}, Lz0/n;->J()V

    .line 1074
    .line 1075
    .line 1076
    const v3, -0x16147c01

    .line 1077
    .line 1078
    .line 1079
    invoke-interface {v10, v3}, Lz0/n;->P(I)V

    .line 1080
    .line 1081
    .line 1082
    move-object/from16 v3, v20

    .line 1083
    .line 1084
    invoke-interface {v10, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1085
    .line 1086
    .line 1087
    move-result v5

    .line 1088
    invoke-interface {v10, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1089
    .line 1090
    .line 1091
    move-result v6

    .line 1092
    or-int/2addr v5, v6

    .line 1093
    invoke-interface {v10, v12}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1094
    .line 1095
    .line 1096
    move-result v6

    .line 1097
    or-int/2addr v5, v6

    .line 1098
    invoke-interface {v10, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1099
    .line 1100
    .line 1101
    move-result v6

    .line 1102
    or-int/2addr v5, v6

    .line 1103
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v6

    .line 1107
    if-nez v5, :cond_2b

    .line 1108
    .line 1109
    if-ne v6, v8, :cond_2c

    .line 1110
    .line 1111
    :cond_2b
    new-instance v6, Lcom/apple/android/music/social/fragments/onboarding/c;

    .line 1112
    .line 1113
    invoke-direct {v6, v2, v12, v3, v13}, Lcom/apple/android/music/social/fragments/onboarding/c;-><init>(Landroid/content/Context;Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lz0/t0;Lz0/t0;)V

    .line 1114
    .line 1115
    .line 1116
    invoke-interface {v10, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1117
    .line 1118
    .line 1119
    :cond_2c
    check-cast v6, Loi/l;

    .line 1120
    .line 1121
    invoke-interface {v10}, Lz0/n;->J()V

    .line 1122
    .line 1123
    .line 1124
    move v2, v4

    .line 1125
    move v4, v11

    .line 1126
    const/4 v11, 0x0

    .line 1127
    move-object v5, v7

    .line 1128
    move v3, v9

    .line 1129
    move-object v8, v14

    .line 1130
    move-object v7, v0

    .line 1131
    move-object v9, v6

    .line 1132
    move-object v6, v15

    .line 1133
    move/from16 v0, v16

    .line 1134
    .line 1135
    invoke-static/range {v0 .. v11}, Lcb/L;->e(ZZZZZLjava/util/List;Loi/a;Loi/a;Loi/a;Loi/l;Lz0/n;I)V

    .line 1136
    .line 1137
    .line 1138
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 1139
    .line 1140
    .line 1141
    return-void
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "socialOnboardingFollowFriends"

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

.method public final h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final i1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const-string v1, "is.fragment.standalone"

    .line 9
    .line 10
    invoke-virtual {p0, v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne p0, v1, :cond_0

    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    return v0
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 1

    .line 1
    invoke-super {p0, p1}, LYb/e;->onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->i1()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const v0, 0x7f1501d8

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroid/view/Window;->setWindowAnimations(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-object p1
.end method
