.class public final Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;
.super LYb/e;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\t\u00b2\u0006\u0016\u0010\u0006\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0008\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;",
        "LYb/e;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/common/T0;",
        "",
        "saveResult",
        "",
        "showEditNameDialog",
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


# static fields
.field public static final g:F

.field public static final h:F


# instance fields
.field public final e:Landroidx/lifecycle/d0;

.field public f:LSb/s1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g:F

    .line 5
    .line 6
    const/16 v0, 0x8

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->h:F

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$a;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$b;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$a;)V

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
    new-instance v2, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment$e;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->e:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method

.method public static h1(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;Ljava/lang/String;Landroid/net/Uri;I)V
    .locals 17

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object/from16 v0, p1

    .line 9
    .line 10
    :goto_0
    and-int/lit8 v2, p3, 0x2

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    move-object v2, v1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move-object/from16 v2, p2

    .line 17
    .line 18
    :goto_1
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sget-object v3, LXa/q;->a:LXa/q;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    sget-object v3, LXa/q;->d:LQj/l0;

    .line 27
    .line 28
    iget-object v3, v3, LQj/l0;->a:LQj/j0;

    .line 29
    .line 30
    invoke-interface {v3}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 35
    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move-object v4, v1

    .line 44
    :goto_2
    const-string v5, ""

    .line 45
    .line 46
    if-nez v4, :cond_3

    .line 47
    .line 48
    move-object v12, v5

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    move-object v12, v4

    .line 51
    :goto_3
    if-eqz v3, :cond_4

    .line 52
    .line 53
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    if-eqz v4, :cond_4

    .line 58
    .line 59
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHandle()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :cond_4
    if-nez v1, :cond_5

    .line 64
    .line 65
    move-object v8, v5

    .line 66
    :goto_4
    move-object/from16 v1, p0

    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_5
    move-object v8, v1

    .line 70
    goto :goto_4

    .line 71
    :goto_5
    iget-object v1, v1, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->e:Landroidx/lifecycle/d0;

    .line 72
    .line 73
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 78
    .line 79
    new-instance v6, Ldb/c;

    .line 80
    .line 81
    if-nez v0, :cond_6

    .line 82
    .line 83
    move-object v7, v12

    .line 84
    goto :goto_6

    .line 85
    :cond_6
    move-object v7, v0

    .line 86
    :goto_6
    const/4 v0, 0x1

    .line 87
    const/4 v4, 0x0

    .line 88
    if-eqz v3, :cond_7

    .line 89
    .line 90
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->isPrivate()Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-ne v5, v0, :cond_7

    .line 95
    .line 96
    move v9, v0

    .line 97
    goto :goto_7

    .line 98
    :cond_7
    move v9, v4

    .line 99
    :goto_7
    sget-object v10, Lbi/x;->a:Lbi/x;

    .line 100
    .line 101
    if-eqz v3, :cond_8

    .line 102
    .line 103
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->hideListeningTo()Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-ne v3, v0, :cond_8

    .line 108
    .line 109
    move v4, v0

    .line 110
    :cond_8
    xor-int/lit8 v11, v4, 0x1

    .line 111
    .line 112
    const/4 v14, 0x0

    .line 113
    const/4 v15, 0x0

    .line 114
    const/16 v16, 0x0

    .line 115
    .line 116
    move-object v13, v8

    .line 117
    invoke-direct/range {v6 .. v16}, Ldb/c;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;ZZZ)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, v6, v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->saveEditProfile(Ldb/c;Landroid/net/Uri;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method


# virtual methods
.method public final d1(Lz0/n;)V
    .locals 14

    .line 1
    const/4 v1, 0x7

    .line 2
    const/4 v2, 0x1

    .line 3
    const v3, -0x695661af

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v3}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 10
    .line 11
    invoke-interface {p1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    move-object v8, v3

    .line 16
    check-cast v8, Landroid/content/Context;

    .line 17
    .line 18
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->e:Landroidx/lifecycle/d0;

    .line 19
    .line 20
    invoke-virtual {v3}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->getSaveResult()Landroidx/lifecycle/H;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {v3, p1}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v4, 0x0

    .line 35
    new-array v6, v4, [Ljava/lang/Object;

    .line 36
    .line 37
    const v7, -0x141b57de

    .line 38
    .line 39
    .line 40
    invoke-interface {p1, v7}, Lz0/n;->P(I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 48
    .line 49
    if-ne v7, v9, :cond_0

    .line 50
    .line 51
    new-instance v7, LX2/i;

    .line 52
    .line 53
    invoke-direct {v7, v2}, LX2/i;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    check-cast v7, Loi/a;

    .line 60
    .line 61
    invoke-interface {p1}, Lz0/n;->J()V

    .line 62
    .line 63
    .line 64
    const/16 v10, 0x30

    .line 65
    .line 66
    invoke-static {v6, v7, p1, v10}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    check-cast v6, Lz0/t0;

    .line 71
    .line 72
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    check-cast v7, Lcom/apple/android/music/common/T0;

    .line 77
    .line 78
    const v11, -0x141b4e71

    .line 79
    .line 80
    .line 81
    invoke-interface {p1, v11}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p1, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v11

    .line 88
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v12

    .line 92
    or-int/2addr v11, v12

    .line 93
    invoke-interface {p1, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v12

    .line 97
    or-int/2addr v11, v12

    .line 98
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v12

    .line 102
    const/4 v13, 0x0

    .line 103
    if-nez v11, :cond_1

    .line 104
    .line 105
    if-ne v12, v9, :cond_2

    .line 106
    .line 107
    :cond_1
    new-instance v12, Lcom/apple/android/music/social/fragments/h;

    .line 108
    .line 109
    invoke-direct {v12, p0, v8, v3, v13}, Lcom/apple/android/music/social/fragments/h;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;Landroid/content/Context;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {p1, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_2
    check-cast v12, Loi/p;

    .line 116
    .line 117
    invoke-interface {p1}, Lz0/n;->J()V

    .line 118
    .line 119
    .line 120
    invoke-static {v7, v12, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 121
    .line 122
    .line 123
    const v3, -0x141b1532

    .line 124
    .line 125
    .line 126
    invoke-interface {p1, v3}, Lz0/n;->P(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    check-cast v3, Ljava/lang/Boolean;

    .line 134
    .line 135
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-eqz v3, :cond_9

    .line 140
    .line 141
    sget-object v2, LXa/q;->a:LXa/q;

    .line 142
    .line 143
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    sget-object v2, LXa/q;->d:LQj/l0;

    .line 147
    .line 148
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 149
    .line 150
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    check-cast v2, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 155
    .line 156
    if-eqz v2, :cond_3

    .line 157
    .line 158
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v13

    .line 162
    :cond_3
    if-nez v13, :cond_4

    .line 163
    .line 164
    const-string v13, ""

    .line 165
    .line 166
    :cond_4
    const v2, -0x141b0659

    .line 167
    .line 168
    .line 169
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 170
    .line 171
    .line 172
    invoke-interface {p1, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    if-nez v2, :cond_5

    .line 181
    .line 182
    if-ne v3, v9, :cond_6

    .line 183
    .line 184
    :cond_5
    new-instance v3, LCk/e0;

    .line 185
    .line 186
    invoke-direct {v3, v6, v1}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 187
    .line 188
    .line 189
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :cond_6
    check-cast v3, Loi/a;

    .line 193
    .line 194
    invoke-interface {p1}, Lz0/n;->J()V

    .line 195
    .line 196
    .line 197
    const v2, -0x141aff34

    .line 198
    .line 199
    .line 200
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 201
    .line 202
    .line 203
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    if-nez v2, :cond_7

    .line 212
    .line 213
    if-ne v6, v9, :cond_8

    .line 214
    .line 215
    :cond_7
    new-instance v6, LY9/i;

    .line 216
    .line 217
    invoke-direct {v6, p0, v1}, LY9/i;-><init>(Ljava/lang/Object;I)V

    .line 218
    .line 219
    .line 220
    invoke-interface {p1, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    :cond_8
    check-cast v6, Loi/l;

    .line 224
    .line 225
    invoke-interface {p1}, Lz0/n;->J()V

    .line 226
    .line 227
    .line 228
    invoke-static {v13, v3, v6, p1, v4}, Lcb/i;->a(Ljava/lang/String;Loi/a;Loi/l;Lz0/n;I)V

    .line 229
    .line 230
    .line 231
    invoke-interface {p1}, Lz0/n;->J()V

    .line 232
    .line 233
    .line 234
    invoke-interface {p1}, Lz0/n;->J()V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_9
    invoke-interface {p1}, Lz0/n;->J()V

    .line 239
    .line 240
    .line 241
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 242
    .line 243
    const/high16 v3, 0x3f800000    # 1.0f

    .line 244
    .line 245
    invoke-static {v1, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    sget-object v3, LSb/v;->a:LSb/v;

    .line 250
    .line 251
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    const/4 v3, 0x0

    .line 255
    invoke-static {v3, p1, v10, v2}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    invoke-static {v1, v4}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    sget v4, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->h:F

    .line 264
    .line 265
    invoke-static {v1, v3, v4, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    sget-object v3, LS/e;->a:LS/e$k;

    .line 270
    .line 271
    sget v3, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g:F

    .line 272
    .line 273
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 278
    .line 279
    const/4 v7, 0x6

    .line 280
    invoke-static {v3, v4, p1, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    invoke-interface {p1}, Lz0/n;->m()J

    .line 285
    .line 286
    .line 287
    move-result-wide v10

    .line 288
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 289
    .line 290
    .line 291
    move-result v4

    .line 292
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    invoke-static {v1, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 301
    .line 302
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 303
    .line 304
    .line 305
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 306
    .line 307
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 308
    .line 309
    .line 310
    move-result-object v11

    .line 311
    if-eqz v11, :cond_14

    .line 312
    .line 313
    invoke-interface {p1}, Lz0/n;->G()V

    .line 314
    .line 315
    .line 316
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 317
    .line 318
    .line 319
    move-result v11

    .line 320
    if-eqz v11, :cond_a

    .line 321
    .line 322
    invoke-interface {p1, v10}, Lz0/n;->H(Loi/a;)V

    .line 323
    .line 324
    .line 325
    goto :goto_0

    .line 326
    :cond_a
    invoke-interface {p1}, Lz0/n;->r()V

    .line 327
    .line 328
    .line 329
    :goto_0
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 330
    .line 331
    invoke-static {v3, v10, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 332
    .line 333
    .line 334
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 335
    .line 336
    invoke-static {v7, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 337
    .line 338
    .line 339
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 344
    .line 345
    invoke-static {p1, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 346
    .line 347
    .line 348
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 349
    .line 350
    invoke-static {p1, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 351
    .line 352
    .line 353
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 354
    .line 355
    invoke-static {v1, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 356
    .line 357
    .line 358
    const v1, 0x7f14090b

    .line 359
    .line 360
    .line 361
    invoke-static {p1, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    const v3, 0xe0642c5

    .line 366
    .line 367
    .line 368
    invoke-interface {p1, v3}, Lz0/n;->P(I)V

    .line 369
    .line 370
    .line 371
    invoke-interface {p1, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v4

    .line 379
    if-nez v3, :cond_b

    .line 380
    .line 381
    if-ne v4, v9, :cond_c

    .line 382
    .line 383
    :cond_b
    new-instance v4, Lb0/K;

    .line 384
    .line 385
    invoke-direct {v4, v6, v2}, Lb0/K;-><init>(Lz0/t0;I)V

    .line 386
    .line 387
    .line 388
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    :cond_c
    check-cast v4, Loi/a;

    .line 392
    .line 393
    invoke-interface {p1}, Lz0/n;->J()V

    .line 394
    .line 395
    .line 396
    move-object v2, v1

    .line 397
    const v1, 0x7f080638

    .line 398
    .line 399
    .line 400
    const/4 v3, 0x0

    .line 401
    const/4 v6, 0x6

    .line 402
    const/4 v7, 0x4

    .line 403
    move-object v0, p0

    .line 404
    move-object v5, p1

    .line 405
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g1(ILjava/lang/String;Ljava/lang/Float;Loi/a;Lz0/n;II)V

    .line 406
    .line 407
    .line 408
    const v1, 0x7f14090a

    .line 409
    .line 410
    .line 411
    invoke-static {p1, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v2

    .line 415
    const v1, 0xe065f2c

    .line 416
    .line 417
    .line 418
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 419
    .line 420
    .line 421
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v3

    .line 429
    if-nez v1, :cond_d

    .line 430
    .line 431
    if-ne v3, v9, :cond_e

    .line 432
    .line 433
    :cond_d
    new-instance v3, LCk/h0;

    .line 434
    .line 435
    const/16 v1, 0xa

    .line 436
    .line 437
    invoke-direct {v3, p0, v1}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 438
    .line 439
    .line 440
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 441
    .line 442
    .line 443
    :cond_e
    move-object v4, v3

    .line 444
    check-cast v4, Loi/a;

    .line 445
    .line 446
    invoke-interface {p1}, Lz0/n;->J()V

    .line 447
    .line 448
    .line 449
    const v1, 0x7f080337

    .line 450
    .line 451
    .line 452
    const/4 v3, 0x0

    .line 453
    const/4 v7, 0x4

    .line 454
    move-object v0, p0

    .line 455
    move-object v5, p1

    .line 456
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g1(ILjava/lang/String;Ljava/lang/Float;Loi/a;Lz0/n;II)V

    .line 457
    .line 458
    .line 459
    move v10, v6

    .line 460
    const v1, 0xe066891

    .line 461
    .line 462
    .line 463
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v8}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 467
    .line 468
    .line 469
    move-result-object v1

    .line 470
    const-string v2, "android.hardware.camera.any"

    .line 471
    .line 472
    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    if-eqz v1, :cond_11

    .line 477
    .line 478
    const v1, 0x7f140908

    .line 479
    .line 480
    .line 481
    invoke-static {p1, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    const v1, 0x3fa66666    # 1.3f

    .line 486
    .line 487
    .line 488
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 489
    .line 490
    .line 491
    move-result-object v3

    .line 492
    const v1, 0xe069466

    .line 493
    .line 494
    .line 495
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 496
    .line 497
    .line 498
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v4

    .line 506
    if-nez v1, :cond_f

    .line 507
    .line 508
    if-ne v4, v9, :cond_10

    .line 509
    .line 510
    :cond_f
    new-instance v4, LQ9/f;

    .line 511
    .line 512
    const/16 v1, 0x8

    .line 513
    .line 514
    invoke-direct {v4, p0, v1}, LQ9/f;-><init>(Ljava/lang/Object;I)V

    .line 515
    .line 516
    .line 517
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    :cond_10
    check-cast v4, Loi/a;

    .line 521
    .line 522
    invoke-interface {p1}, Lz0/n;->J()V

    .line 523
    .line 524
    .line 525
    const/4 v7, 0x0

    .line 526
    const v1, 0x7f0807a7

    .line 527
    .line 528
    .line 529
    const/16 v6, 0x186

    .line 530
    .line 531
    move-object v0, p0

    .line 532
    move-object v5, p1

    .line 533
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g1(ILjava/lang/String;Ljava/lang/Float;Loi/a;Lz0/n;II)V

    .line 534
    .line 535
    .line 536
    :cond_11
    invoke-interface {p1}, Lz0/n;->J()V

    .line 537
    .line 538
    .line 539
    const v1, 0x7f14090c

    .line 540
    .line 541
    .line 542
    invoke-static {p1, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v2

    .line 546
    const v1, 0xe06b326

    .line 547
    .line 548
    .line 549
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 550
    .line 551
    .line 552
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 553
    .line 554
    .line 555
    move-result v1

    .line 556
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    if-nez v1, :cond_12

    .line 561
    .line 562
    if-ne v3, v9, :cond_13

    .line 563
    .line 564
    :cond_12
    new-instance v3, LX8/t;

    .line 565
    .line 566
    const/4 v1, 0x5

    .line 567
    invoke-direct {v3, p0, v1}, LX8/t;-><init>(Ljava/lang/Object;I)V

    .line 568
    .line 569
    .line 570
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 571
    .line 572
    .line 573
    :cond_13
    move-object v4, v3

    .line 574
    check-cast v4, Loi/a;

    .line 575
    .line 576
    invoke-interface {p1}, Lz0/n;->J()V

    .line 577
    .line 578
    .line 579
    const v1, 0x7f08063f

    .line 580
    .line 581
    .line 582
    const/4 v3, 0x0

    .line 583
    const/4 v7, 0x4

    .line 584
    move-object v0, p0

    .line 585
    move-object v5, p1

    .line 586
    move v6, v10

    .line 587
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g1(ILjava/lang/String;Ljava/lang/Float;Loi/a;Lz0/n;II)V

    .line 588
    .line 589
    .line 590
    invoke-interface {p1}, Lz0/n;->u()V

    .line 591
    .line 592
    .line 593
    invoke-interface {p1}, Lz0/n;->J()V

    .line 594
    .line 595
    .line 596
    return-void

    .line 597
    :cond_14
    invoke-static {}, LNj/K;->g()V

    .line 598
    .line 599
    .line 600
    throw v13
.end method

.method public final g1(ILjava/lang/String;Ljava/lang/Float;Loi/a;Lz0/n;II)V
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v6, p6

    .line 2
    .line 3
    const/16 v0, 0x30

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    const v2, -0x6744cd74

    .line 7
    .line 8
    .line 9
    move-object/from16 v3, p5

    .line 10
    .line 11
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    and-int/lit8 v3, v6, 0x6

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    move/from16 v3, p1

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Lz0/q;->e(I)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    move v4, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v4, 0x2

    .line 30
    :goto_0
    or-int/2addr v4, v6

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move/from16 v3, p1

    .line 33
    .line 34
    move v4, v6

    .line 35
    :goto_1
    and-int/lit8 v5, v6, 0x30

    .line 36
    .line 37
    move-object/from16 v9, p2

    .line 38
    .line 39
    if-nez v5, :cond_3

    .line 40
    .line 41
    invoke-virtual {v2, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    const/16 v5, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v5, 0x10

    .line 51
    .line 52
    :goto_2
    or-int/2addr v4, v5

    .line 53
    :cond_3
    and-int/lit8 v1, p7, 0x4

    .line 54
    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    or-int/lit16 v4, v4, 0x180

    .line 58
    .line 59
    :cond_4
    move-object/from16 v5, p3

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_5
    and-int/lit16 v5, v6, 0x180

    .line 63
    .line 64
    if-nez v5, :cond_4

    .line 65
    .line 66
    move-object/from16 v5, p3

    .line 67
    .line 68
    invoke-virtual {v2, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    if-eqz v7, :cond_6

    .line 73
    .line 74
    const/16 v7, 0x100

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_6
    const/16 v7, 0x80

    .line 78
    .line 79
    :goto_3
    or-int/2addr v4, v7

    .line 80
    :goto_4
    and-int/lit16 v7, v6, 0xc00

    .line 81
    .line 82
    move-object/from16 v14, p4

    .line 83
    .line 84
    if-nez v7, :cond_8

    .line 85
    .line 86
    invoke-virtual {v2, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_7

    .line 91
    .line 92
    const/16 v7, 0x800

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_7
    const/16 v7, 0x400

    .line 96
    .line 97
    :goto_5
    or-int/2addr v4, v7

    .line 98
    :cond_8
    and-int/lit16 v4, v4, 0x493

    .line 99
    .line 100
    const/16 v7, 0x492

    .line 101
    .line 102
    if-ne v4, v7, :cond_a

    .line 103
    .line 104
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-nez v4, :cond_9

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_9
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 112
    .line 113
    .line 114
    move-object v4, v5

    .line 115
    goto/16 :goto_9

    .line 116
    .line 117
    :cond_a
    :goto_6
    if-eqz v1, :cond_b

    .line 118
    .line 119
    const/4 v1, 0x0

    .line 120
    move-object/from16 v20, v1

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_b
    move-object/from16 v20, v5

    .line 124
    .line 125
    :goto_7
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 126
    .line 127
    const/high16 v4, 0x3f800000    # 1.0f

    .line 128
    .line 129
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 130
    .line 131
    .line 132
    move-result-object v10

    .line 133
    const/4 v12, 0x0

    .line 134
    const/4 v13, 0x0

    .line 135
    const/4 v11, 0x0

    .line 136
    const/16 v15, 0xf

    .line 137
    .line 138
    invoke-static/range {v10 .. v15}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 143
    .line 144
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    check-cast v5, Lbc/l;

    .line 149
    .line 150
    iget v5, v5, Lbc/l;->g:F

    .line 151
    .line 152
    sget v7, Lcom/apple/android/music/ui/modal/H;->a:F

    .line 153
    .line 154
    invoke-static {v1, v5, v7}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    sget-object v5, LO0/c$a;->k:LO0/e$b;

    .line 159
    .line 160
    sget-object v7, LS/e;->a:LS/e$k;

    .line 161
    .line 162
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    check-cast v4, Lbc/l;

    .line 167
    .line 168
    iget v4, v4, Lbc/l;->g:F

    .line 169
    .line 170
    invoke-static {v4}, LS/e;->g(F)LS/e$j;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-static {v4, v5, v2, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iget-wide v4, v2, Lz0/q;->T:J

    .line 179
    .line 180
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    invoke-virtual {v2}, Lz0/q;->T()Lz0/J0;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    invoke-static {v1, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 193
    .line 194
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 198
    .line 199
    invoke-virtual {v2}, Lz0/q;->G()V

    .line 200
    .line 201
    .line 202
    iget-boolean v8, v2, Lz0/q;->S:Z

    .line 203
    .line 204
    if-eqz v8, :cond_c

    .line 205
    .line 206
    invoke-virtual {v2, v7}, Lz0/q;->H(Loi/a;)V

    .line 207
    .line 208
    .line 209
    goto :goto_8

    .line 210
    :cond_c
    invoke-virtual {v2}, Lz0/q;->r()V

    .line 211
    .line 212
    .line 213
    :goto_8
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 214
    .line 215
    invoke-static {v0, v7, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 216
    .line 217
    .line 218
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 219
    .line 220
    invoke-static {v5, v0, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 221
    .line 222
    .line 223
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 228
    .line 229
    invoke-static {v2, v0, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 230
    .line 231
    .line 232
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 233
    .line 234
    invoke-static {v2, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 235
    .line 236
    .line 237
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 238
    .line 239
    invoke-static {v1, v0, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 240
    .line 241
    .line 242
    new-instance v10, Lcom/apple/android/music/ui/modal/X;

    .line 243
    .line 244
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 245
    .line 246
    .line 247
    move-result-object v11

    .line 248
    sget v17, Lcom/apple/android/music/ui/modal/H;->g:F

    .line 249
    .line 250
    const/16 v23, 0x0

    .line 251
    .line 252
    const/16 v24, 0x0

    .line 253
    .line 254
    const/4 v12, 0x0

    .line 255
    const/4 v13, 0x0

    .line 256
    const/4 v14, 0x0

    .line 257
    const-wide/16 v15, 0x0

    .line 258
    .line 259
    const/16 v18, 0x0

    .line 260
    .line 261
    const/16 v19, 0x0

    .line 262
    .line 263
    const/16 v21, 0x0

    .line 264
    .line 265
    const/16 v22, 0x0

    .line 266
    .line 267
    const v25, 0xffdde

    .line 268
    .line 269
    .line 270
    invoke-direct/range {v10 .. v25}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 271
    .line 272
    .line 273
    const/4 v0, 0x0

    .line 274
    invoke-static {v10, v2, v0}, Lcom/apple/android/music/ui/modal/ContextMenuImageKt;->a(Lcom/apple/android/music/ui/modal/X;Lz0/n;I)V

    .line 275
    .line 276
    .line 277
    new-instance v7, Lcom/apple/android/music/ui/modal/c0;

    .line 278
    .line 279
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 280
    .line 281
    invoke-virtual {v2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    check-cast v1, Lbc/a;

    .line 286
    .line 287
    iget-wide v10, v1, Lbc/a;->z:J

    .line 288
    .line 289
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 290
    .line 291
    invoke-virtual {v2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    check-cast v1, Lbc/g;

    .line 296
    .line 297
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 298
    .line 299
    invoke-virtual {v1, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 300
    .line 301
    .line 302
    move-result-object v12

    .line 303
    const/4 v8, 0x0

    .line 304
    const/4 v13, 0x0

    .line 305
    const/16 v14, 0x71

    .line 306
    .line 307
    invoke-direct/range {v7 .. v14}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 308
    .line 309
    .line 310
    invoke-static {v7, v2, v0}, Lcom/apple/android/music/ui/modal/b0;->a(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V

    .line 311
    .line 312
    .line 313
    const/4 v0, 0x1

    .line 314
    invoke-virtual {v2, v0}, Lz0/q;->Y(Z)V

    .line 315
    .line 316
    .line 317
    move-object/from16 v4, v20

    .line 318
    .line 319
    :goto_9
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    if-eqz v8, :cond_d

    .line 324
    .line 325
    new-instance v0, Lcom/apple/android/music/social/fragments/g;

    .line 326
    .line 327
    move-object/from16 v1, p0

    .line 328
    .line 329
    move-object/from16 v5, p4

    .line 330
    .line 331
    move/from16 v7, p7

    .line 332
    .line 333
    move v2, v3

    .line 334
    move-object/from16 v3, p2

    .line 335
    .line 336
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/social/fragments/g;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;ILjava/lang/String;Ljava/lang/Float;Loi/a;II)V

    .line 337
    .line 338
    .line 339
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 340
    .line 341
    :cond_d
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance v3, LCk/k0;

    .line 5
    .line 6
    const/4 p1, 0x5

    .line 7
    invoke-direct {v3, p0, p1}, LCk/k0;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v5, LN5/P;

    .line 11
    .line 12
    const/16 p1, 0x8

    .line 13
    .line 14
    invoke-direct {v5, p0, p1}, LN5/P;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const-string v1, "temp_light_identity_photo.png"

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
    iput-object p0, v0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->f:LSb/s1;

    .line 29
    .line 30
    return-void
.end method
