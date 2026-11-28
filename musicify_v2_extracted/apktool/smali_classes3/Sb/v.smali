.class public final LSb/v;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LSb/v;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LSb/v;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LSb/v;->a:LSb/v;

    .line 7
    .line 8
    return-void
.end method

.method public static c(Lz0/n;)F
    .locals 12

    .line 1
    const v0, -0xd468998

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 8
    .line 9
    invoke-static {p0}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v0, v0, LS/w1;->l:LS/k1;

    .line 14
    .line 15
    invoke-static {v0, p0}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LS/m0;->a()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sget-object v1, Lf/g;->a:Lz0/J;

    .line 24
    .line 25
    invoke-interface {p0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroid/app/Activity;

    .line 30
    .line 31
    const v2, 0x12b10097

    .line 32
    .line 33
    .line 34
    invoke-interface {p0, v2}, Lz0/n;->P(I)V

    .line 35
    .line 36
    .line 37
    instance-of v2, v1, Lcom/apple/android/music/common/MainActivity;

    .line 38
    .line 39
    const-string v3, "Local and anonymous classes can not be ViewModels"

    .line 40
    .line 41
    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 42
    .line 43
    const-string v5, "factory"

    .line 44
    .line 45
    const-class v6, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 46
    .line 47
    const/4 v7, 0x0

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    move-object v8, v1

    .line 51
    check-cast v8, Le/i;

    .line 52
    .line 53
    new-instance v9, LSb/p;

    .line 54
    .line 55
    invoke-direct {v9, v8}, LSb/p;-><init>(Le/i;)V

    .line 56
    .line 57
    .line 58
    sget-object v9, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 59
    .line 60
    invoke-virtual {v9, v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    new-instance v10, LSb/q;

    .line 65
    .line 66
    invoke-direct {v10, v8}, LSb/q;-><init>(Le/i;)V

    .line 67
    .line 68
    .line 69
    new-instance v10, LSb/r;

    .line 70
    .line 71
    invoke-direct {v10, v8}, LSb/r;-><init>(Le/i;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v8}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    invoke-virtual {v8}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 79
    .line 80
    .line 81
    move-result-object v11

    .line 82
    invoke-virtual {v8}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-static {v11, v5, v10, v11, v8}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-interface {v9}, Lvi/d;->h()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v10

    .line 94
    if-eqz v10, :cond_0

    .line 95
    .line 96
    invoke-virtual {v4, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    invoke-virtual {v8, v10, v9}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    check-cast v8, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 105
    .line 106
    invoke-virtual {v8}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    invoke-static {v8, p0}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    goto :goto_0

    .line 115
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 116
    .line 117
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p0

    .line 121
    :cond_1
    move-object v8, v7

    .line 122
    :goto_0
    invoke-interface {p0}, Lz0/n;->J()V

    .line 123
    .line 124
    .line 125
    if-eqz v8, :cond_2

    .line 126
    .line 127
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    check-cast v8, Ljava/lang/Integer;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_2
    move-object v8, v7

    .line 135
    :goto_1
    const v9, 0x12b12129

    .line 136
    .line 137
    .line 138
    invoke-interface {p0, v9}, Lz0/n;->P(I)V

    .line 139
    .line 140
    .line 141
    if-nez v8, :cond_3

    .line 142
    .line 143
    move-object v9, v7

    .line 144
    goto :goto_2

    .line 145
    :cond_3
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 146
    .line 147
    .line 148
    move-result v8

    .line 149
    invoke-static {p0, v8}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    new-instance v9, LO1/f;

    .line 154
    .line 155
    invoke-direct {v9, v8}, LO1/f;-><init>(F)V

    .line 156
    .line 157
    .line 158
    :goto_2
    invoke-interface {p0}, Lz0/n;->J()V

    .line 159
    .line 160
    .line 161
    const/4 v8, 0x0

    .line 162
    if-eqz v9, :cond_4

    .line 163
    .line 164
    iget v9, v9, LO1/f;->a:F

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_4
    int-to-float v9, v8

    .line 168
    :goto_3
    const v10, 0x12b1285a

    .line 169
    .line 170
    .line 171
    invoke-interface {p0, v10}, Lz0/n;->P(I)V

    .line 172
    .line 173
    .line 174
    if-eqz v2, :cond_6

    .line 175
    .line 176
    check-cast v1, Le/i;

    .line 177
    .line 178
    new-instance v2, LSb/s;

    .line 179
    .line 180
    invoke-direct {v2, v1}, LSb/s;-><init>(Le/i;)V

    .line 181
    .line 182
    .line 183
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 184
    .line 185
    invoke-virtual {v2, v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    new-instance v6, LSb/t;

    .line 190
    .line 191
    invoke-direct {v6, v1}, LSb/t;-><init>(Le/i;)V

    .line 192
    .line 193
    .line 194
    new-instance v6, LSb/u;

    .line 195
    .line 196
    invoke-direct {v6, v1}, LSb/u;-><init>(Le/i;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    invoke-virtual {v1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 204
    .line 205
    .line 206
    move-result-object v10

    .line 207
    invoke-virtual {v1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-static {v10, v5, v6, v10, v1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    if-eqz v5, :cond_5

    .line 220
    .line 221
    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    invoke-virtual {v1, v3, v2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    check-cast v1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 230
    .line 231
    invoke-virtual {v1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-static {v1, p0}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    goto :goto_4

    .line 240
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 241
    .line 242
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw p0

    .line 246
    :cond_6
    move-object v1, v7

    .line 247
    :goto_4
    invoke-interface {p0}, Lz0/n;->J()V

    .line 248
    .line 249
    .line 250
    if-eqz v1, :cond_7

    .line 251
    .line 252
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    check-cast v1, Ljava/lang/Integer;

    .line 257
    .line 258
    goto :goto_5

    .line 259
    :cond_7
    move-object v1, v7

    .line 260
    :goto_5
    if-nez v1, :cond_8

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_8
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    invoke-static {p0, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    new-instance v7, LO1/f;

    .line 272
    .line 273
    invoke-direct {v7, v1}, LO1/f;-><init>(F)V

    .line 274
    .line 275
    .line 276
    :goto_6
    if-eqz v7, :cond_9

    .line 277
    .line 278
    iget v1, v7, LO1/f;->a:F

    .line 279
    .line 280
    goto :goto_7

    .line 281
    :cond_9
    int-to-float v1, v8

    .line 282
    :goto_7
    invoke-static {v0}, LO1/f;->g(F)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    invoke-static {v9}, LO1/f;->g(F)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    invoke-static {v1}, LO1/f;->g(F)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    add-float/2addr v0, v9

    .line 292
    add-float/2addr v0, v1

    .line 293
    invoke-interface {p0}, Lz0/n;->J()V

    .line 294
    .line 295
    .line 296
    return v0
.end method

.method public static d(FLz0/n;II)LS/T0;
    .locals 0

    .line 1
    const p2, -0x5858df76

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 p2, p3, 0x1

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    int-to-float p0, p0

    .line 13
    :cond_0
    invoke-static {p1}, LSb/v;->c(Lz0/n;)F

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    add-float/2addr p2, p0

    .line 18
    const/4 p0, 0x7

    .line 19
    const/4 p3, 0x0

    .line 20
    invoke-static {p3, p3, p3, p2, p0}, LS/O0;->b(FFFFI)LS/T0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p1}, Lz0/n;->J()V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public static e(ZFLz0/n;II)LS/T0;
    .locals 0

    .line 1
    const p3, 0x7f70488f

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 p3, p4, 0x1

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    :cond_0
    and-int/lit8 p3, p4, 0x2

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    int-to-float p1, p1

    .line 18
    :cond_1
    invoke-static {p0, p2}, LSb/v;->f(ZLz0/n;)F

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-static {p2}, LSb/v;->c(Lz0/n;)F

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    add-float/2addr p3, p1

    .line 27
    const/4 p1, 0x5

    .line 28
    const/4 p4, 0x0

    .line 29
    invoke-static {p4, p0, p4, p3, p1}, LS/O0;->b(FFFFI)LS/T0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p2}, Lz0/n;->J()V

    .line 34
    .line 35
    .line 36
    return-object p0
.end method

.method public static f(ZLz0/n;)F
    .locals 1

    .line 1
    const v0, -0x44ed6b26

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 8
    .line 9
    invoke-static {p1}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v0, v0, LS/w1;->l:LS/k1;

    .line 14
    .line 15
    invoke-static {v0, p1}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LS/m0;->d()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    sget p0, Lw0/k6;->a:F

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    int-to-float p0, p0

    .line 30
    :goto_0
    add-float/2addr v0, p0

    .line 31
    invoke-interface {p1}, Lz0/n;->J()V

    .line 32
    .line 33
    .line 34
    return v0
.end method

.method public static g(ZLz0/n;II)LS/T0;
    .locals 0

    .line 1
    const p2, 0x77981216

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    and-int/2addr p3, p2

    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    move p0, p2

    .line 12
    :cond_0
    invoke-static {p0, p1}, LSb/v;->f(ZLz0/n;)F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const/16 p2, 0xd

    .line 17
    .line 18
    const/4 p3, 0x0

    .line 19
    invoke-static {p3, p0, p3, p3, p2}, LS/O0;->b(FFFFI)LS/T0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p1}, Lz0/n;->J()V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method


# virtual methods
.method public final a(Lz0/n;I)V
    .locals 2

    .line 1
    const v0, 0x48d52b5d

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p2, 0x3

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 25
    .line 26
    invoke-static {p1}, LSb/v;->c(Lz0/n;)F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0, p1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 35
    .line 36
    .line 37
    :goto_1
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    new-instance v0, LSb/o;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, p2, v1, p0}, LSb/o;-><init>(IILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method public final b(Lz0/n;I)V
    .locals 2

    .line 1
    const v0, -0x4cf11987

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p2, 0x13

    .line 9
    .line 10
    const/16 v1, 0x12

    .line 11
    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-static {v1, p1}, LSb/v;->f(ZLz0/n;)F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0, p1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 37
    .line 38
    .line 39
    :goto_1
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    new-instance v0, LSb/n;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-direct {v0, p2, v1, p0}, LSb/n;-><init>(IILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 52
    .line 53
    :cond_2
    return-void
.end method
