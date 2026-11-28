.class public final Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;
.super LYb/e;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u000c\u00b2\u0006\u0014\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;",
        "LYb/e;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/common/T0;",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "userProfileResult",
        "",
        "updateResult",
        "",
        "imageUrl",
        "name",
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

.field public final f:Lh/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh/c<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$a;-><init>(Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$b;-><init>(Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment$e;-><init>(Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;->e:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    new-instance v0, Li/e;

    .line 50
    .line 51
    invoke-direct {v0}, Li/a;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v1, LG8/r;

    .line 55
    .line 56
    const/4 v2, 0x7

    .line 57
    invoke-direct {v1, p0, v2}, LG8/r;-><init>(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/o;->registerForActivityResult(Li/a;Lh/b;)Lh/c;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v1, "registerForActivityResult(...)"

    .line 65
    .line 66
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;->f:Lh/c;

    .line 70
    .line 71
    return-void
.end method


# virtual methods
.method public final d1(Lz0/n;)V
    .locals 12

    .line 1
    const v0, 0x4893c931

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->getUserProfileResult()Landroidx/lifecycle/H;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, p1}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->getUpdatePrivacyResult()Landroidx/lifecycle/H;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1, p1}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const v2, -0x21a156e0

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    if-ne v2, v3, :cond_0

    .line 45
    .line 46
    invoke-static {v4}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    check-cast v2, Lz0/t0;

    .line 54
    .line 55
    const v5, -0x21a14f00

    .line 56
    .line 57
    .line 58
    invoke-static {p1, v5}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    if-ne v5, v3, :cond_1

    .line 63
    .line 64
    invoke-static {v4}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    check-cast v5, Lz0/t0;

    .line 72
    .line 73
    invoke-interface {p1}, Lz0/n;->J()V

    .line 74
    .line 75
    .line 76
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    const v7, -0x21a145eb

    .line 79
    .line 80
    .line 81
    invoke-interface {p1, v7}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    if-nez v7, :cond_2

    .line 93
    .line 94
    if-ne v8, v3, :cond_3

    .line 95
    .line 96
    :cond_2
    new-instance v8, Lcom/apple/android/music/social/fragments/i;

    .line 97
    .line 98
    invoke-direct {v8, p0, v4}, Lcom/apple/android/music/social/fragments/i;-><init>(Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;Lkotlin/coroutines/Continuation;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p1, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    check-cast v8, Loi/p;

    .line 105
    .line 106
    invoke-interface {p1}, Lz0/n;->J()V

    .line 107
    .line 108
    .line 109
    invoke-static {v6, v8, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    check-cast v6, Lcom/apple/android/music/common/T0;

    .line 117
    .line 118
    const v7, -0x21a13b9b

    .line 119
    .line 120
    .line 121
    invoke-interface {p1, v7}, Lz0/n;->P(I)V

    .line 122
    .line 123
    .line 124
    invoke-interface {p1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    if-nez v7, :cond_4

    .line 133
    .line 134
    if-ne v8, v3, :cond_5

    .line 135
    .line 136
    :cond_4
    new-instance v8, Lcom/apple/android/music/social/fragments/j;

    .line 137
    .line 138
    invoke-direct {v8, v0, v5, v2, v4}, Lcom/apple/android/music/social/fragments/j;-><init>(Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 139
    .line 140
    .line 141
    invoke-interface {p1, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    check-cast v8, Loi/p;

    .line 145
    .line 146
    invoke-interface {p1}, Lz0/n;->J()V

    .line 147
    .line 148
    .line 149
    invoke-static {v6, v8, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 157
    .line 158
    const v6, -0x21a11500

    .line 159
    .line 160
    .line 161
    invoke-interface {p1, v6}, Lz0/n;->P(I)V

    .line 162
    .line 163
    .line 164
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    or-int/2addr v6, v7

    .line 173
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    if-nez v6, :cond_6

    .line 178
    .line 179
    if-ne v7, v3, :cond_7

    .line 180
    .line 181
    :cond_6
    new-instance v7, Lcom/apple/android/music/social/fragments/k;

    .line 182
    .line 183
    invoke-direct {v7, p0, v1, v4}, Lcom/apple/android/music/social/fragments/k;-><init>(Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {p1, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_7
    check-cast v7, Loi/p;

    .line 190
    .line 191
    invoke-interface {p1}, Lz0/n;->J()V

    .line 192
    .line 193
    .line 194
    invoke-static {v0, v7, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 195
    .line 196
    .line 197
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    move-object v6, v0

    .line 202
    check-cast v6, Ljava/lang/String;

    .line 203
    .line 204
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    move-object v7, v0

    .line 209
    check-cast v7, Ljava/lang/String;

    .line 210
    .line 211
    const v0, -0x21a0e555

    .line 212
    .line 213
    .line 214
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 215
    .line 216
    .line 217
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    if-nez v0, :cond_8

    .line 226
    .line 227
    if-ne v1, v3, :cond_9

    .line 228
    .line 229
    :cond_8
    new-instance v1, LN5/S;

    .line 230
    .line 231
    const/16 v0, 0x8

    .line 232
    .line 233
    invoke-direct {v1, p0, v0}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 234
    .line 235
    .line 236
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    :cond_9
    move-object v8, v1

    .line 240
    check-cast v8, Loi/a;

    .line 241
    .line 242
    invoke-interface {p1}, Lz0/n;->J()V

    .line 243
    .line 244
    .line 245
    const v0, -0x21a094ce

    .line 246
    .line 247
    .line 248
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 249
    .line 250
    .line 251
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    if-nez v0, :cond_a

    .line 260
    .line 261
    if-ne v1, v3, :cond_b

    .line 262
    .line 263
    :cond_a
    new-instance v1, LN5/T;

    .line 264
    .line 265
    const/16 v0, 0x9

    .line 266
    .line 267
    invoke-direct {v1, p0, v0}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 268
    .line 269
    .line 270
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    :cond_b
    move-object v9, v1

    .line 274
    check-cast v9, Loi/a;

    .line 275
    .line 276
    invoke-interface {p1}, Lz0/n;->J()V

    .line 277
    .line 278
    .line 279
    const/4 v11, 0x0

    .line 280
    move-object v10, p1

    .line 281
    invoke-static/range {v6 .. v11}, Lcb/p0;->b(Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V

    .line 282
    .line 283
    .line 284
    invoke-interface {v10}, Lz0/n;->J()V

    .line 285
    .line 286
    .line 287
    return-void
.end method

.method public final g1()Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 8
    .line 9
    return-object p0
.end method
