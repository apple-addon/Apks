.class public final Lka/d$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lka/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Lcom/airbnb/epoxy/r;Landroid/content/Context;Lq8/W2;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/Boolean;Z)V
    .locals 4

    .line 1
    const-string v0, "epoxyCtrl"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ctx"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "defaultBindingComponent"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "headerItem"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "viewCtrl"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    const-string v1, ":title"

    .line 28
    .line 29
    const-string v2, "recommendation:"

    .line 30
    .line 31
    if-eqz p4, :cond_3

    .line 32
    .line 33
    new-instance p6, Lcom/apple/android/music/S;

    .line 34
    .line 35
    invoke-direct {p6}, Lcom/apple/android/music/S;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p7

    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p7

    .line 57
    invoke-virtual {p6, p7}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p7

    .line 64
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 65
    .line 66
    .line 67
    iput-object p7, p6, Lcom/apple/android/music/S;->l:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p7

    .line 73
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 74
    .line 75
    .line 76
    iput-object p7, p6, Lcom/apple/android/music/S;->x:Ljava/lang/String;

    .line 77
    .line 78
    const/4 p7, 0x0

    .line 79
    invoke-virtual {p4, v0, p7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 80
    .line 81
    .line 82
    move-result-object p7

    .line 83
    invoke-virtual {p2, p7}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 92
    .line 93
    .line 94
    iput-object p2, p6, Lcom/apple/android/music/S;->y:Ljava/lang/Integer;

    .line 95
    .line 96
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    const/4 p7, 0x6

    .line 101
    if-ne p2, p7, :cond_0

    .line 102
    .line 103
    sget-object p2, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_0
    sget-object p2, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 107
    .line 108
    :goto_0
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 109
    .line 110
    .line 111
    iput-object p2, p6, Lcom/apple/android/music/S;->H:Lcom/apple/android/music/i0;

    .line 112
    .line 113
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 118
    .line 119
    .line 120
    iput p2, p6, Lcom/apple/android/music/S;->L:F

    .line 121
    .line 122
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 131
    .line 132
    .line 133
    iput-object p2, p6, Lcom/apple/android/music/S;->M:Ljava/lang/Integer;

    .line 134
    .line 135
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    if-eqz p2, :cond_1

    .line 140
    .line 141
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitleWithoutName()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    if-eqz p2, :cond_1

    .line 146
    .line 147
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    goto :goto_1

    .line 152
    :cond_1
    move-object p2, v0

    .line 153
    :goto_1
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 154
    .line 155
    .line 156
    iput-object p2, p6, Lcom/apple/android/music/S;->T:Ljava/lang/String;

    .line 157
    .line 158
    sget-object p2, Lka/d;->a:Lai/t;

    .line 159
    .line 160
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    if-eqz p2, :cond_2

    .line 165
    .line 166
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    :cond_2
    invoke-static {p1, v0}, Lka/d$a;->j(Landroid/content/Context;Ljava/lang/String;)Landroid/text/SpannableString;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 175
    .line 176
    .line 177
    iput-object p1, p6, Lcom/apple/android/music/S;->Q:Landroid/text/SpannableString;

    .line 178
    .line 179
    xor-int/lit8 p1, p8, 0x1

    .line 180
    .line 181
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 182
    .line 183
    .line 184
    iput-boolean p1, p6, Lcom/apple/android/music/S;->U:Z

    .line 185
    .line 186
    new-instance p1, Lcom/apple/android/music/common/F;

    .line 187
    .line 188
    invoke-direct {p1, p3, p5, p4}, Lcom/apple/android/music/common/F;-><init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/io/Serializable;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 192
    .line 193
    .line 194
    new-instance p2, Lcom/airbnb/epoxy/q0;

    .line 195
    .line 196
    invoke-direct {p2, p1}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 197
    .line 198
    .line 199
    iput-object p2, p6, Lcom/apple/android/music/S;->V:Lcom/airbnb/epoxy/q0;

    .line 200
    .line 201
    new-instance p1, LJ4/J0;

    .line 202
    .line 203
    invoke-direct {p1, p4, p3}, LJ4/J0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p6}, Lcom/airbnb/epoxy/w;->t()V

    .line 207
    .line 208
    .line 209
    iput-object p1, p6, Lcom/apple/android/music/S;->k:LJ4/J0;

    .line 210
    .line 211
    invoke-interface {p0, p6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :cond_3
    new-instance p2, Lcom/apple/android/music/F0;

    .line 216
    .line 217
    invoke-direct {p2}, Lcom/apple/android/music/F0;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p4

    .line 224
    new-instance v3, Ljava/lang/StringBuilder;

    .line 225
    .line 226
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p4

    .line 239
    invoke-virtual {p2, p4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 240
    .line 241
    .line 242
    sget-object p4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 243
    .line 244
    invoke-static {p7, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    if-eqz v1, :cond_4

    .line 249
    .line 250
    sget-object v1, Lka/d;->a:Lai/t;

    .line 251
    .line 252
    invoke-static {p1, p6}, Lka/d$a;->j(Landroid/content/Context;Ljava/lang/String;)Landroid/text/SpannableString;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    goto :goto_2

    .line 257
    :cond_4
    new-instance p1, Landroid/text/SpannableString;

    .line 258
    .line 259
    if-nez p6, :cond_5

    .line 260
    .line 261
    const-string p6, " "

    .line 262
    .line 263
    :cond_5
    invoke-direct {p1, p6}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 264
    .line 265
    .line 266
    :goto_2
    xor-int/lit8 p6, p8, 0x1

    .line 267
    .line 268
    invoke-virtual {p2, p6}, Lcom/apple/android/music/F0;->N(Z)Lcom/apple/android/music/F0;

    .line 269
    .line 270
    .line 271
    invoke-virtual {p2, p1}, Lcom/apple/android/music/F0;->O(Landroid/text/SpannableString;)Lcom/apple/android/music/F0;

    .line 272
    .line 273
    .line 274
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-virtual {p2}, Lcom/airbnb/epoxy/w;->t()V

    .line 279
    .line 280
    .line 281
    iput-object p1, p2, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

    .line 282
    .line 283
    invoke-static {p7, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    if-eqz p1, :cond_6

    .line 288
    .line 289
    new-instance p1, Lka/a;

    .line 290
    .line 291
    invoke-direct {p1, p5, p3}, Lka/a;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 292
    .line 293
    .line 294
    goto :goto_3

    .line 295
    :cond_6
    move-object p1, v0

    .line 296
    :goto_3
    invoke-virtual {p2}, Lcom/airbnb/epoxy/w;->t()V

    .line 297
    .line 298
    .line 299
    if-nez p1, :cond_7

    .line 300
    .line 301
    iput-object v0, p2, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 302
    .line 303
    goto :goto_4

    .line 304
    :cond_7
    new-instance p4, Lcom/airbnb/epoxy/q0;

    .line 305
    .line 306
    invoke-direct {p4, p1}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 307
    .line 308
    .line 309
    iput-object p4, p2, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 310
    .line 311
    :goto_4
    new-instance p1, LJ4/H;

    .line 312
    .line 313
    invoke-direct {p1, p7, p3}, LJ4/H;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {p2}, Lcom/airbnb/epoxy/w;->t()V

    .line 317
    .line 318
    .line 319
    iput-object p1, p2, Lcom/apple/android/music/F0;->k:Lcom/airbnb/epoxy/b0;

    .line 320
    .line 321
    invoke-interface {p0, p2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 322
    .line 323
    .line 324
    return-void
.end method

.method public static b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialArtwork()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-interface {v2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x1

    .line 19
    if-ne v2, v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialArtwork()Ljava/util/Map;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object p1, v1

    .line 35
    :goto_0
    if-nez p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    const/4 v2, 0x6

    .line 42
    if-eq p0, v2, :cond_2

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_1
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_2
    return-object p1
.end method

.method public static c(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MOTION_ARTIST_WIDE_16X9:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MOTION_ARTIST_SQUARE_1X1:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 16
    .line 17
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    const/4 v0, 0x1

    .line 38
    if-ne p1, v0, :cond_1

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MOTION_ARTIST_SINGULAR_16X9:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 42
    .line 43
    return-object p0
.end method

.method public static d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-static {}, Lja/u0;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    sget-object v0, Lka/d;->a:Lai/t;

    .line 10
    .line 11
    invoke-static {p0, p1}, Lka/d$a;->c(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-object v0

    .line 29
    :cond_1
    :goto_0
    invoke-static {p0, p1}, Lka/d$a;->h(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_2
    sget-object v0, Lka/d;->a:Lai/t;

    .line 35
    .line 36
    invoke-static {p0, p1}, Lka/d$a;->h(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_3
    const/4 p0, 0x0

    .line 42
    return-object p0
.end method

.method public static e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "ctx"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "entity"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    new-instance v0, Ljava/util/Date;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/util/Date;->before(Ljava/util/Date;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v1, 0x2

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 36
    .line 37
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {v1, p0}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 55
    .line 56
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v1, v0}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const v0, 0x7f140816

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :cond_1
    const/4 p0, 0x0

    .line 81
    return-object p0
.end method

.method public static f(Ljava/util/Date;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object v0, Lka/d;->b:Lai/t;

    .line 4
    .line 5
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getValue(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Ljava/time/format/DateTimeFormatter;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/util/Date;->toInstant()Ljava/time/Instant;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {}, Ljava/time/ZoneId;->systemDefault()Ljava/time/ZoneId;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p0, v1}, Ljava/time/Instant;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Ljava/time/ZonedDateTime;->toLocalDate()Ljava/time/LocalDate;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v0, p0}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const-string v0, "format(...)"

    .line 37
    .line 38
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_0
    const/4 p0, 0x0

    .line 43
    return-object p0
.end method

.method public static g(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p0, :cond_3

    .line 12
    .line 13
    const-string p0, "centeredFullscreenBackground"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lka/d$a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p0, v0

    .line 27
    :goto_0
    sget-object v1, Lj7/a;->EDITORIAL_OVERRIDE:Lj7/a;

    .line 28
    .line 29
    invoke-static {p0, v1}, Li7/e;->j(Ljava/lang/String;Lj7/a;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-nez p0, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHero()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :cond_1
    sget-object p0, Lj7/a;->vc:Lj7/a;

    .line 52
    .line 53
    invoke-static {v0, p0}, Li7/e;->j(Ljava/lang/String;Lj7/a;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    :cond_2
    sget-object p1, Lka/d;->a:Lai/t;

    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_3
    const-string p0, "vipSquare"

    .line 61
    .line 62
    invoke-static {p1, p0}, Lka/d$a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    move-object p0, v0

    .line 74
    :goto_1
    if-nez p0, :cond_6

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-eqz p0, :cond_5

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHero()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_5

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    :cond_5
    move-object p0, v0

    .line 93
    :cond_6
    sget-object p1, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 94
    .line 95
    invoke-static {p0, p1}, Li7/e;->j(Ljava/lang/String;Lj7/a;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    sget-object p1, Lka/d;->a:Lai/t;

    .line 100
    .line 101
    return-object p0
.end method

.method public static h(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p0, :cond_3

    .line 12
    .line 13
    const-string p0, "centeredFullscreenBackground"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lka/d$a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p0, v0

    .line 27
    :goto_0
    if-nez p0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHero()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :cond_1
    move-object p0, v0

    .line 46
    :cond_2
    sget-object p1, Lka/d;->a:Lai/t;

    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_3
    const-string p0, "vipSquare"

    .line 50
    .line 51
    invoke-static {p1, p0}, Lka/d$a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    goto :goto_1

    .line 62
    :cond_4
    move-object p0, v0

    .line 63
    :goto_1
    if-nez p0, :cond_6

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-eqz p0, :cond_5

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHero()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-eqz p0, :cond_5

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    :cond_5
    move-object p0, v0

    .line 82
    :cond_6
    sget-object p1, Lka/d;->a:Lai/t;

    .line 83
    .line 84
    return-object p0
.end method

.method public static i(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "ctx"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v1, 0x7f120030

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v1, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_1
    const/4 p0, 0x0

    .line 49
    return-object p0
.end method

.method public static j(Landroid/content/Context;Ljava/lang/String;)Landroid/text/SpannableString;
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0804f1

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {p0, v2, v2, v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 25
    .line 26
    .line 27
    :cond_0
    if-nez p1, :cond_1

    .line 28
    .line 29
    new-instance p0, Landroid/text/SpannableString;

    .line 30
    .line 31
    const-string p1, " "

    .line 32
    .line 33
    invoke-direct {p0, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    if-eqz p0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    add-int/lit8 v1, v0, 0x2

    .line 44
    .line 45
    new-instance v2, Landroid/text/SpannableString;

    .line 46
    .line 47
    const-string v3, "\u00a0\u00a0"

    .line 48
    .line 49
    invoke-virtual {p1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-direct {v2, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    new-instance p1, Landroid/text/style/ImageSpan;

    .line 57
    .line 58
    const/4 v3, 0x1

    .line 59
    invoke-direct {p1, p0, v3}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 60
    .line 61
    .line 62
    add-int/2addr v0, v3

    .line 63
    const/16 p0, 0x12

    .line 64
    .line 65
    invoke-virtual {v2, p1, v0, v1, p0}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 66
    .line 67
    .line 68
    return-object v2

    .line 69
    :cond_2
    new-instance p0, Landroid/text/SpannableString;

    .line 70
    .line 71
    invoke-direct {p0, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    return-object p0
.end method

.method public static k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    :cond_0
    const-string v0, ""

    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    sget-object v1, Lka/d;->a:Lai/t;

    .line 33
    .line 34
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "getValue(...)"

    .line 39
    .line 40
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast v1, Ljava/time/format/DateTimeFormatter;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/util/Date;->toInstant()Ljava/time/Instant;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {}, Ljava/time/ZoneId;->systemDefault()Ljava/time/ZoneId;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {p0, v2}, Ljava/time/Instant;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Ljava/time/ZonedDateTime;->toLocalDate()Ljava/time/LocalDate;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {v1, p0}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const-string v1, "format(...)"

    .line 66
    .line 67
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const/4 p0, 0x0

    .line 72
    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_3

    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_3
    if-nez p0, :cond_4

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_4
    const-string v1, " \u2022 "

    .line 83
    .line 84
    invoke-static {v0, v1, p0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0
.end method
