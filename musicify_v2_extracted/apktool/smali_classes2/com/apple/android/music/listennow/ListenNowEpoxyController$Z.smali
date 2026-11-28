.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;
.super Lcom/apple/android/music/r1;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildSuperHero(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic W:Lkotlin/jvm/internal/F;

.field public final synthetic X:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic Y:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

.field public final synthetic Z:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic a0:Lkotlin/jvm/internal/F;

.field public final synthetic b0:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

.field public final synthetic c0:Lkotlin/jvm/internal/F;

.field public final synthetic d0:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/jvm/internal/F;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lkotlin/jvm/internal/F;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->W:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->X:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->Y:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->Z:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->a0:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->b0:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->c0:Lkotlin/jvm/internal/F;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->d0:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/android/music/r1;-><init>()V

    .line 18
    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final bridge synthetic E(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->N(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic F(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->O(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/l$a;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/l;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 10
    .line 11
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->X:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 15
    .line 16
    const-string v1, "upcomingTime(...)"

    .line 17
    .line 18
    const-string v2, "liveBadge"

    .line 19
    .line 20
    const-string v3, "upcomingText"

    .line 21
    .line 22
    instance-of v4, p2, Lcom/apple/android/music/r1;

    .line 23
    .line 24
    if-eqz v4, :cond_5

    .line 25
    .line 26
    instance-of v4, p1, Lq8/re;

    .line 27
    .line 28
    if-eqz v4, :cond_5

    .line 29
    .line 30
    move-object v4, p2

    .line 31
    check-cast v4, Lcom/apple/android/music/r1;

    .line 32
    .line 33
    iget-object v5, v4, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v5, :cond_0

    .line 36
    .line 37
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-lez v5, :cond_0

    .line 42
    .line 43
    iget-object v5, p0, Lcom/apple/android/music/r1;->T:Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_0

    .line 50
    .line 51
    move-object v1, p1

    .line 52
    check-cast v1, Lq8/re;

    .line 53
    .line 54
    iget-object v5, v1, Lq8/re;->d0:Lq8/D3;

    .line 55
    .line 56
    iget-object v6, v5, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    iget-object v4, v4, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, v1, Lq8/re;->a0:Landroid/view/View;

    .line 64
    .line 65
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v2, v5, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v0, v1, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_0

    .line 77
    .line 78
    :cond_0
    iget-object v5, v4, Lcom/apple/android/music/r1;->T:Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_1

    .line 85
    .line 86
    iget-object v5, p0, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v5, :cond_1

    .line 89
    .line 90
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-lez v5, :cond_1

    .line 95
    .line 96
    move-object v1, p1

    .line 97
    check-cast v1, Lq8/re;

    .line 98
    .line 99
    iget-object v4, v1, Lq8/re;->d0:Lq8/D3;

    .line 100
    .line 101
    iget-object v4, v4, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 102
    .line 103
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object v1, v1, Lq8/re;->a0:Landroid/view/View;

    .line 107
    .line 108
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v0, v4, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 112
    .line 113
    .line 114
    goto/16 :goto_0

    .line 115
    .line 116
    :cond_1
    iget-object v5, v4, Lcom/apple/android/music/r1;->T:Ljava/lang/Boolean;

    .line 117
    .line 118
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_2

    .line 123
    .line 124
    iget-object v5, p0, Lcom/apple/android/music/r1;->T:Ljava/lang/Boolean;

    .line 125
    .line 126
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-nez v5, :cond_2

    .line 131
    .line 132
    move-object v1, p1

    .line 133
    check-cast v1, Lq8/re;

    .line 134
    .line 135
    iget-object v1, v1, Lq8/re;->a0:Landroid/view/View;

    .line 136
    .line 137
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_0

    .line 144
    .line 145
    :cond_2
    iget-object v2, v4, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 146
    .line 147
    if-eqz v2, :cond_4

    .line 148
    .line 149
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-lez v2, :cond_4

    .line 154
    .line 155
    iget-object v2, p0, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 156
    .line 157
    if-eqz v2, :cond_3

    .line 158
    .line 159
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    if-nez v2, :cond_4

    .line 164
    .line 165
    :cond_3
    move-object v1, p1

    .line 166
    check-cast v1, Lq8/re;

    .line 167
    .line 168
    iget-object v1, v1, Lq8/re;->d0:Lq8/D3;

    .line 169
    .line 170
    iget-object v2, v1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 171
    .line 172
    iget-object v4, v4, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    iget-object v1, v1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 178
    .line 179
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-static {v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 183
    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_4
    iget-object v2, v4, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 187
    .line 188
    if-eqz v2, :cond_6

    .line 189
    .line 190
    iget-object v5, p0, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 191
    .line 192
    if-eqz v5, :cond_6

    .line 193
    .line 194
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    if-nez v2, :cond_6

    .line 199
    .line 200
    move-object v2, p1

    .line 201
    check-cast v2, Lq8/re;

    .line 202
    .line 203
    iget-object v2, v2, Lq8/re;->d0:Lq8/D3;

    .line 204
    .line 205
    iget-object v2, v2, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 206
    .line 207
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    iget-object v3, v4, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 211
    .line 212
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    iget-object v4, p0, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 216
    .line 217
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-static {v0, v2, v3, v4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingUpdate(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    goto :goto_0

    .line 224
    :cond_5
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 228
    .line 229
    const-class v2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;

    .line 230
    .line 231
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-interface {v2}, Lvi/d;->i()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    invoke-interface {v2}, Lvi/d;->i()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-interface {v1}, Lvi/d;->i()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    new-instance v1, Ljava/lang/Throwable;

    .line 261
    .line 262
    invoke-direct {v1}, Ljava/lang/Throwable;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 266
    .line 267
    .line 268
    :cond_6
    :goto_0
    instance-of v1, p2, Lcom/apple/android/music/r1;

    .line 269
    .line 270
    if-eqz v1, :cond_7

    .line 271
    .line 272
    instance-of v1, p1, Lq8/re;

    .line 273
    .line 274
    if-eqz v1, :cond_7

    .line 275
    .line 276
    iget-object v1, p0, Lcom/apple/android/music/r1;->H:Ljava/lang/String;

    .line 277
    .line 278
    check-cast p2, Lcom/apple/android/music/r1;

    .line 279
    .line 280
    iget-object p2, p2, Lcom/apple/android/music/r1;->H:Ljava/lang/String;

    .line 281
    .line 282
    check-cast p1, Lq8/re;

    .line 283
    .line 284
    const-string v2, "videoTexture"

    .line 285
    .line 286
    iget-object p1, p1, Lq8/re;->e0:Landroid/view/TextureView;

    .line 287
    .line 288
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->b0:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 292
    .line 293
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getCaption()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    invoke-static {v0, v1, p2, p1, v3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$cardNeedsVideoPreparation(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z

    .line 298
    .line 299
    .line 300
    move-result p2

    .line 301
    if-eqz p2, :cond_7

    .line 302
    .line 303
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getCaption()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    iget-object v1, p0, Lcom/apple/android/music/r1;->H:Ljava/lang/String;

    .line 310
    .line 311
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getCaption()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->d0:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 316
    .line 317
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v4

    .line 321
    const-string v5, "PosterItem"

    .line 322
    .line 323
    move-object v2, p1

    .line 324
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$prepareVideoForCard(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->c0:Lkotlin/jvm/internal/F;

    .line 329
    .line 330
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 331
    .line 332
    :cond_7
    return-void
.end method

.method public final N(Lcom/airbnb/epoxy/l$a;)V
    .locals 6

    .line 1
    const-string v0, "vh"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    instance-of v0, p1, Lq8/re;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lq8/re;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object v1, p1, Lq8/re;->h0:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "videoTexture"

    .line 21
    .line 22
    iget-object v2, p1, Lq8/re;->e0:Landroid/view/TextureView;

    .line 23
    .line 24
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->Y:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getCaption()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->Z:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const-string v5, "PosterItem"

    .line 40
    .line 41
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->X:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 42
    .line 43
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$prepareVideoForCard(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->W:Lkotlin/jvm/internal/F;

    .line 48
    .line 49
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public final O(Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    const-string v0, "vh"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    instance-of v0, p1, Lq8/re;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lq8/re;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const-string v0, "videoTexture"

    .line 19
    .line 20
    iget-object p1, p1, Lq8/re;->e0:Landroid/view/TextureView;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->a0:Lkotlin/jvm/internal/F;

    .line 26
    .line 27
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->X:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 32
    .line 33
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$cleanupVideoForCard(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/TextureView;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public final bridge synthetic f(Lcom/airbnb/epoxy/u;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic h(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic u(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->N(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic v(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;->O(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
