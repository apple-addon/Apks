.class public final Lcom/apple/android/music/social/fragments/SocialProfileFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/SocialProfileFragment;",
        "LYb/i;",
        "<init>",
        "()V",
        "Lab/g;",
        "uiState",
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
.field public static final synthetic g:I


# instance fields
.field public a:LNj/J0;

.field public final b:Lz0/C0;

.field public final c:Lz0/C0;

.field public final d:Lz0/C0;

.field public final e:Landroidx/lifecycle/d0;

.field public final f:LZb/f;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iput-object v1, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->b:Lz0/C0;

    .line 11
    .line 12
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->c:Lz0/C0;

    .line 17
    .line 18
    const-string v0, ""

    .line 19
    .line 20
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->d:Lz0/C0;

    .line 25
    .line 26
    new-instance v0, LF7/b;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    invoke-direct {v0, p0, v1}, LF7/b;-><init>(Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment$d;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment$d;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFragment;)V

    .line 35
    .line 36
    .line 37
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 38
    .line 39
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialProfileFragment$e;

    .line 40
    .line 41
    invoke-direct {v3, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFragment$e;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFragment$d;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 49
    .line 50
    const-class v3, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialProfileFragment$f;

    .line 57
    .line 58
    invoke-direct {v3, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFragment$f;-><init>(Lai/k;)V

    .line 59
    .line 60
    .line 61
    new-instance v4, Lcom/apple/android/music/social/fragments/SocialProfileFragment$g;

    .line 62
    .line 63
    invoke-direct {v4, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFragment$g;-><init>(Lai/k;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->e:Landroidx/lifecycle/d0;

    .line 71
    .line 72
    new-instance v0, LZb/f;

    .line 73
    .line 74
    invoke-direct {v0}, LZb/f;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->f:LZb/f;

    .line 78
    .line 79
    return-void
.end method

.method public static final w1(Lcom/apple/android/music/social/fragments/SocialProfileFragment;I)Lcom/apple/android/music/ui/modal/X;
    .locals 16

    .line 1
    sget v7, Lcom/apple/android/music/ui/modal/H;->g:F

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f06010f

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {v0}, LF3/m;->c(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v5

    .line 18
    new-instance v0, Lcom/apple/android/music/ui/modal/X;

    .line 19
    .line 20
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v13, 0x0

    .line 25
    const/4 v14, 0x0

    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    const/4 v12, 0x0

    .line 34
    const v15, 0xfffce

    .line 35
    .line 36
    .line 37
    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 11

    .line 1
    const v1, 0x377a865f

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, LRb/n;->h:Lz0/E1;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->f:LZb/f;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment$a;

    .line 16
    .line 17
    invoke-direct {v2, p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment$a;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFragment;)V

    .line 18
    .line 19
    .line 20
    const v3, 0x3b8c599f

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    invoke-static {v3, v4, v2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/16 v3, 0x38

    .line 29
    .line 30
    invoke-static {v1, v2, p1, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    const v1, -0x22a8d5ee

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->b:Lz0/C0;

    .line 40
    .line 41
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    const v1, -0x22a8ce3f

    .line 56
    .line 57
    .line 58
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-nez v1, :cond_0

    .line 70
    .line 71
    if-ne v2, v10, :cond_1

    .line 72
    .line 73
    :cond_0
    new-instance v2, Lbb/b;

    .line 74
    .line 75
    const/4 v1, 0x3

    .line 76
    invoke-direct {v2, p0, v1}, Lbb/b;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    move-object v1, v2

    .line 83
    check-cast v1, Loi/a;

    .line 84
    .line 85
    invoke-interface {p1}, Lz0/n;->J()V

    .line 86
    .line 87
    .line 88
    new-instance v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment$b;

    .line 89
    .line 90
    invoke-direct {v2, p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment$b;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFragment;)V

    .line 91
    .line 92
    .line 93
    const v3, 0x26f2d7cc

    .line 94
    .line 95
    .line 96
    invoke-static {v3, v4, v2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialProfileFragment$c;

    .line 101
    .line 102
    invoke-direct {v3, p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment$c;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFragment;)V

    .line 103
    .line 104
    .line 105
    const v6, -0x5be5b0f6

    .line 106
    .line 107
    .line 108
    invoke-static {v6, v4, v3, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    sget-object v6, Lcom/apple/android/music/social/fragments/b;->a:LH0/h;

    .line 113
    .line 114
    const/4 v3, 0x0

    .line 115
    const/4 v5, 0x0

    .line 116
    const v8, 0x30c30

    .line 117
    .line 118
    .line 119
    const/16 v9, 0x14

    .line 120
    .line 121
    move-object v7, p1

    .line 122
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/ui/modal/p;->a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 123
    .line 124
    .line 125
    :cond_2
    invoke-interface {p1}, Lz0/n;->J()V

    .line 126
    .line 127
    .line 128
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->c:Lz0/C0;

    .line 129
    .line 130
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    check-cast v1, Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_d

    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->getSectionsState()Landroidx/lifecycle/H;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    instance-of v2, v1, Lab/g$c;

    .line 155
    .line 156
    const/4 v3, 0x0

    .line 157
    if-eqz v2, :cond_3

    .line 158
    .line 159
    check-cast v1, Lab/g$c;

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_3
    move-object v1, v3

    .line 163
    :goto_0
    if-eqz v1, :cond_6

    .line 164
    .line 165
    iget-object v1, v1, Lab/g$c;->a:Ljava/util/ArrayList;

    .line 166
    .line 167
    if-eqz v1, :cond_6

    .line 168
    .line 169
    new-instance v2, Ljava/util/ArrayList;

    .line 170
    .line 171
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 172
    .line 173
    .line 174
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    :cond_4
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    if-eqz v4, :cond_5

    .line 183
    .line 184
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    instance-of v6, v4, Lab/f$c;

    .line 189
    .line 190
    if-eqz v6, :cond_4

    .line 191
    .line 192
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_5
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    check-cast v1, Lab/f$c;

    .line 201
    .line 202
    if-eqz v1, :cond_6

    .line 203
    .line 204
    iget-object v1, v1, Lab/f$c;->a:Lab/c;

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_6
    move-object v1, v3

    .line 208
    :goto_2
    if-eqz v1, :cond_7

    .line 209
    .line 210
    iget-object v2, v1, Lab/c;->d:Ljava/lang/String;

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_7
    move-object v2, v3

    .line 214
    :goto_3
    if-eqz v1, :cond_8

    .line 215
    .line 216
    iget-object v3, v1, Lab/c;->b:Ljava/lang/String;

    .line 217
    .line 218
    :cond_8
    move-object v1, v3

    .line 219
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->d:Lz0/C0;

    .line 220
    .line 221
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    check-cast v3, Ljava/lang/String;

    .line 226
    .line 227
    const v4, -0x22a82e94

    .line 228
    .line 229
    .line 230
    invoke-interface {p1, v4}, Lz0/n;->P(I)V

    .line 231
    .line 232
    .line 233
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    if-nez v4, :cond_9

    .line 242
    .line 243
    if-ne v6, v10, :cond_a

    .line 244
    .line 245
    :cond_9
    new-instance v6, LF7/f;

    .line 246
    .line 247
    const/16 v4, 0xa

    .line 248
    .line 249
    invoke-direct {v6, p0, v4}, LF7/f;-><init>(Ljava/lang/Object;I)V

    .line 250
    .line 251
    .line 252
    invoke-interface {p1, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    :cond_a
    check-cast v6, Loi/a;

    .line 256
    .line 257
    invoke-interface {p1}, Lz0/n;->J()V

    .line 258
    .line 259
    .line 260
    const v4, -0x22a81e45

    .line 261
    .line 262
    .line 263
    invoke-interface {p1, v4}, Lz0/n;->P(I)V

    .line 264
    .line 265
    .line 266
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v4

    .line 270
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v7

    .line 274
    if-nez v4, :cond_b

    .line 275
    .line 276
    if-ne v7, v10, :cond_c

    .line 277
    .line 278
    :cond_b
    new-instance v7, LF7/g;

    .line 279
    .line 280
    const/4 v4, 0x7

    .line 281
    invoke-direct {v7, p0, v4}, LF7/g;-><init>(Ljava/lang/Object;I)V

    .line 282
    .line 283
    .line 284
    invoke-interface {p1, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    :cond_c
    move-object v4, v7

    .line 288
    check-cast v4, Loi/a;

    .line 289
    .line 290
    invoke-interface {p1}, Lz0/n;->J()V

    .line 291
    .line 292
    .line 293
    move-object v0, v2

    .line 294
    move-object v2, v3

    .line 295
    move-object v3, v6

    .line 296
    const/4 v6, 0x0

    .line 297
    move-object v5, p1

    .line 298
    invoke-static/range {v0 .. v6}, Lcb/l1;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V

    .line 299
    .line 300
    .line 301
    :cond_d
    invoke-interface {p1}, Lz0/n;->J()V

    .line 302
    .line 303
    .line 304
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->f:LZb/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Profile_0"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Profile"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->isInitialized()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageDetails()Ljava/util/HashMap;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->getProfileMetrics()Ldb/e;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageDetails()Ljava/util/HashMap;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    iget-object p0, v0, Ldb/e;->a:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance v1, Lkotlin/Pair;

    .line 36
    .line 37
    const-string v2, "followState"

    .line 38
    .line 39
    invoke-direct {v1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-boolean p0, v0, Ldb/e;->b:Z

    .line 43
    .line 44
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    new-instance v2, Lkotlin/Pair;

    .line 49
    .line 50
    const-string v3, "isVerified"

    .line 51
    .line 52
    invoke-direct {v2, v3, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-boolean p0, v0, Ldb/e;->c:Z

    .line 56
    .line 57
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    new-instance v0, Lkotlin/Pair;

    .line 62
    .line 63
    const-string v3, "isPrivate"

    .line 64
    .line 65
    invoke-direct {v0, v3, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    filled-new-array {v1, v2, v0}, [Lkotlin/Pair;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-static {p0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Profile"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    new-instance p0, Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->init(Landroid/os/Bundle;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->init(Landroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->isSelfProfile()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->reload(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->getProfileId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "key_profile_id"

    .line 18
    .line 19
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->getUrl()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v0, "url"

    .line 31
    .line 32
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->onStart()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->a:LNj/J0;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->a:LNj/J0;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "getViewLifecycleOwner(...)"

    .line 33
    .line 34
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, LSb/K1;

    .line 42
    .line 43
    const/16 v2, 0x8

    .line 44
    .line 45
    invoke-direct {v1, p0, v2}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0, v1}, LP9/f;->b(LNj/G;Loi/l;)LNj/J0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->a:LNj/J0;

    .line 53
    .line 54
    return-void
.end method

.method public final onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->onStop()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->a:LNj/J0;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->a:LNj/J0;

    .line 28
    .line 29
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 p2, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-static {p1, p2}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, p2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->reload(Z)V

    .line 37
    .line 38
    .line 39
    new-instance p1, Lcom/apple/android/music/social/fragments/o;

    .line 40
    .line 41
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/fragments/o;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFragment;)V

    .line 42
    .line 43
    .line 44
    const-string p2, "social_edit_profile_result"

    .line 45
    .line 46
    invoke-static {p0, p2, p1}, Lk8/V;->e(Landroidx/fragment/app/o;Ljava/lang/String;Loi/p;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final reload()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->reload(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final u1()V
    .locals 2

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->j()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "requireContext(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lcb/l1;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->d:Lz0/C0;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->c:Lz0/C0;

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->toggleFollow()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final v1(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->b:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
