.class public final Lcom/apple/android/music/profiles2/ArtistInfoFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/profiles2/ArtistInfoFragment;",
        "LYb/f;",
        "<init>",
        "()V",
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
.field public static final synthetic b:I


# instance fields
.field public final a:Lai/t;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LSa/s;

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    invoke-direct {v0, p0, v1}, LSa/s;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;->a:Lai/t;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 7

    .line 1
    const p2, 0x53518e59    # 9.0003636E11f

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;->a:Lai/t;

    .line 8
    .line 9
    invoke-virtual {p2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    move-object v0, p2

    .line 14
    check-cast v0, Lla/U0;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Lz0/n;->J()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    sget p2, Lla/n1;->a:F

    .line 23
    .line 24
    const p2, -0x39f33f72

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 28
    .line 29
    .line 30
    sget-object p2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 31
    .line 32
    invoke-interface {p1, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    check-cast p2, Landroid/content/Context;

    .line 37
    .line 38
    const v1, 0x6a544cea

    .line 39
    .line 40
    .line 41
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    if-nez v1, :cond_1

    .line 56
    .line 57
    if-ne v2, v3, :cond_4

    .line 58
    .line 59
    :cond_1
    sget v1, Lla/a;->k:I

    .line 60
    .line 61
    sget-object v1, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    iget-object v1, v0, Lla/U0;->y:Ljava/lang/String;

    .line 67
    .line 68
    if-nez v1, :cond_2

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    const-string v2, "#"

    .line 72
    .line 73
    invoke-static {v1, v2, v4}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    :goto_0
    :try_start_0
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    goto :goto_2

    .line 89
    :catch_0
    :goto_1
    const/4 v1, -0x1

    .line 90
    :goto_2
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iget-object v2, v0, Lla/U0;->x:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {p2, v2, v1}, Lla/a$a;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)Lla/a;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    move-object v1, v2

    .line 104
    check-cast v1, Lla/a;

    .line 105
    .line 106
    invoke-interface {p1}, Lz0/n;->J()V

    .line 107
    .line 108
    .line 109
    invoke-interface {p1}, Lz0/n;->J()V

    .line 110
    .line 111
    .line 112
    invoke-static {p1}, LRb/I;->a(Lz0/n;)Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    const v2, 0x721e4298

    .line 117
    .line 118
    .line 119
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    invoke-interface {p1, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    or-int/2addr v2, v5

    .line 131
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    if-nez v2, :cond_5

    .line 136
    .line 137
    if-ne v5, v3, :cond_6

    .line 138
    .line 139
    :cond_5
    new-instance v5, Lcom/apple/android/music/profiles2/ArtistInfoFragment$a;

    .line 140
    .line 141
    const/4 v2, 0x0

    .line 142
    invoke-direct {v5, p0, v1, v2}, Lcom/apple/android/music/profiles2/ArtistInfoFragment$a;-><init>(Lcom/apple/android/music/profiles2/ArtistInfoFragment;Lla/a;Lkotlin/coroutines/Continuation;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_6
    check-cast v5, Loi/p;

    .line 149
    .line 150
    invoke-interface {p1}, Lz0/n;->J()V

    .line 151
    .line 152
    .line 153
    invoke-static {v1, v5, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    if-eqz p2, :cond_9

    .line 157
    .line 158
    const p2, -0x2e542f2d

    .line 159
    .line 160
    .line 161
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 162
    .line 163
    .line 164
    const p2, 0x721e6921

    .line 165
    .line 166
    .line 167
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result p2

    .line 174
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    if-nez p2, :cond_7

    .line 179
    .line 180
    if-ne v2, v3, :cond_8

    .line 181
    .line 182
    :cond_7
    new-instance v2, LN5/B;

    .line 183
    .line 184
    const/16 p2, 0xd

    .line 185
    .line 186
    invoke-direct {v2, p0, p2}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 187
    .line 188
    .line 189
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :cond_8
    check-cast v2, Loi/a;

    .line 193
    .line 194
    invoke-interface {p1}, Lz0/n;->J()V

    .line 195
    .line 196
    .line 197
    new-instance p2, LS1/H;

    .line 198
    .line 199
    const/4 v3, 0x3

    .line 200
    invoke-direct {p2, v3, v4, v4}, LS1/H;-><init>(IZZ)V

    .line 201
    .line 202
    .line 203
    new-instance v3, Lcom/apple/android/music/profiles2/ArtistInfoFragment$b;

    .line 204
    .line 205
    invoke-direct {v3, v0, v1, p0}, Lcom/apple/android/music/profiles2/ArtistInfoFragment$b;-><init>(Lla/U0;Lla/a;Lcom/apple/android/music/profiles2/ArtistInfoFragment;)V

    .line 206
    .line 207
    .line 208
    const p0, 0x45f4c90b

    .line 209
    .line 210
    .line 211
    const/4 v0, 0x1

    .line 212
    invoke-static {p0, v0, v3, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    const/16 v0, 0x1b0

    .line 217
    .line 218
    invoke-static {v2, p2, p0, p1, v0}, LS1/j;->a(Loi/a;LS1/H;LH0/h;Lz0/n;I)V

    .line 219
    .line 220
    .line 221
    invoke-interface {p1}, Lz0/n;->J()V

    .line 222
    .line 223
    .line 224
    move-object v5, p1

    .line 225
    goto :goto_3

    .line 226
    :cond_9
    const p2, -0x2e49283d

    .line 227
    .line 228
    .line 229
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 230
    .line 231
    .line 232
    const p2, 0x721ebfa1

    .line 233
    .line 234
    .line 235
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 236
    .line 237
    .line 238
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result p2

    .line 242
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    if-nez p2, :cond_a

    .line 247
    .line 248
    if-ne v2, v3, :cond_b

    .line 249
    .line 250
    :cond_a
    new-instance v2, LSa/t;

    .line 251
    .line 252
    const/4 p2, 0x6

    .line 253
    invoke-direct {v2, p0, p2}, LSa/t;-><init>(Ljava/lang/Object;I)V

    .line 254
    .line 255
    .line 256
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    :cond_b
    check-cast v2, Loi/a;

    .line 260
    .line 261
    invoke-interface {p1}, Lz0/n;->J()V

    .line 262
    .line 263
    .line 264
    const p2, 0x721eca2d

    .line 265
    .line 266
    .line 267
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 268
    .line 269
    .line 270
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result p2

    .line 274
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    if-nez p2, :cond_c

    .line 279
    .line 280
    if-ne v4, v3, :cond_d

    .line 281
    .line 282
    :cond_c
    new-instance v4, LO/l;

    .line 283
    .line 284
    const/4 p2, 0x7

    .line 285
    invoke-direct {v4, p0, p2}, LO/l;-><init>(Ljava/lang/Object;I)V

    .line 286
    .line 287
    .line 288
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    :cond_d
    check-cast v4, Loi/a;

    .line 292
    .line 293
    invoke-interface {p1}, Lz0/n;->J()V

    .line 294
    .line 295
    .line 296
    const/16 v6, 0x180

    .line 297
    .line 298
    move-object v3, v2

    .line 299
    const/4 v2, 0x0

    .line 300
    move-object v5, p1

    .line 301
    invoke-static/range {v0 .. v6}, Lla/n1;->d(Lla/U0;Lla/a;ZLoi/a;Loi/a;Lz0/n;I)V

    .line 302
    .line 303
    .line 304
    invoke-interface {v5}, Lz0/n;->J()V

    .line 305
    .line 306
    .line 307
    :goto_3
    invoke-interface {v5}, Lz0/n;->J()V

    .line 308
    .line 309
    .line 310
    return-void
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;->a:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lla/U0;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lla/U0;->a:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "ArtistBiography"

    .line 2
    .line 3
    return-object p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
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
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-virtual {p1, p2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, p2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setBottomGradientVisible(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
