.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;
.super Lcom/apple/android/music/M0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildPowerSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZZ)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic f0:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g0:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic h0:Ljava/lang/String;

.field public final synthetic i0:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
            ">;",
            "Lcom/apple/android/music/listennow/ListenNowEpoxyController;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->f0:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->g0:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->h0:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->i0:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/M0;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final bridge synthetic E(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->N(Lcom/airbnb/epoxy/l$a;)V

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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->O(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V
    .locals 8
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
    instance-of v0, p2, Lcom/apple/android/music/M0;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->g0:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 17
    .line 18
    const-string v2, "upcomingTime(...)"

    .line 19
    .line 20
    const-string v3, "liveBadge"

    .line 21
    .line 22
    const-string v4, "upcomingText"

    .line 23
    .line 24
    if-eqz v0, :cond_5

    .line 25
    .line 26
    instance-of v5, p1, Lq8/zb;

    .line 27
    .line 28
    if-eqz v5, :cond_5

    .line 29
    .line 30
    move-object v5, p2

    .line 31
    check-cast v5, Lcom/apple/android/music/M0;

    .line 32
    .line 33
    iget-object v6, v5, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v6, :cond_0

    .line 36
    .line 37
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-lez v6, :cond_0

    .line 42
    .line 43
    iget-boolean v6, p0, Lcom/apple/android/music/M0;->c0:Z

    .line 44
    .line 45
    if-eqz v6, :cond_0

    .line 46
    .line 47
    move-object v2, p1

    .line 48
    check-cast v2, Lq8/zb;

    .line 49
    .line 50
    iget-object v6, v2, Lq8/zb;->h0:Lq8/D3;

    .line 51
    .line 52
    iget-object v7, v6, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 53
    .line 54
    iget-object v5, v5, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v7, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    iget-object v2, v2, Lq8/zb;->d0:Landroid/view/View;

    .line 60
    .line 61
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v3, v6, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 65
    .line 66
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v1, v2, v3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_0

    .line 73
    .line 74
    :cond_0
    iget-boolean v6, v5, Lcom/apple/android/music/M0;->c0:Z

    .line 75
    .line 76
    if-eqz v6, :cond_1

    .line 77
    .line 78
    iget-object v6, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v6, :cond_1

    .line 81
    .line 82
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-lez v6, :cond_1

    .line 87
    .line 88
    move-object v2, p1

    .line 89
    check-cast v2, Lq8/zb;

    .line 90
    .line 91
    iget-object v5, v2, Lq8/zb;->h0:Lq8/D3;

    .line 92
    .line 93
    iget-object v5, v5, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 94
    .line 95
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-object v2, v2, Lq8/zb;->d0:Landroid/view/View;

    .line 99
    .line 100
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-static {v1, v5, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 104
    .line 105
    .line 106
    goto/16 :goto_0

    .line 107
    .line 108
    :cond_1
    iget-boolean v6, v5, Lcom/apple/android/music/M0;->c0:Z

    .line 109
    .line 110
    if-eqz v6, :cond_2

    .line 111
    .line 112
    iget-boolean v6, p0, Lcom/apple/android/music/M0;->c0:Z

    .line 113
    .line 114
    if-nez v6, :cond_2

    .line 115
    .line 116
    move-object v2, p1

    .line 117
    check-cast v2, Lq8/zb;

    .line 118
    .line 119
    iget-object v2, v2, Lq8/zb;->d0:Landroid/view/View;

    .line 120
    .line 121
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v1, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 125
    .line 126
    .line 127
    goto/16 :goto_0

    .line 128
    .line 129
    :cond_2
    iget-object v3, v5, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 130
    .line 131
    if-eqz v3, :cond_4

    .line 132
    .line 133
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-lez v3, :cond_4

    .line 138
    .line 139
    iget-object v3, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 140
    .line 141
    if-eqz v3, :cond_3

    .line 142
    .line 143
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    if-nez v3, :cond_4

    .line 148
    .line 149
    :cond_3
    move-object v2, p1

    .line 150
    check-cast v2, Lq8/zb;

    .line 151
    .line 152
    iget-object v2, v2, Lq8/zb;->h0:Lq8/D3;

    .line 153
    .line 154
    iget-object v3, v2, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 155
    .line 156
    iget-object v5, v5, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 159
    .line 160
    .line 161
    iget-object v2, v2, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 162
    .line 163
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v1, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_4
    iget-object v3, v5, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 171
    .line 172
    if-eqz v3, :cond_6

    .line 173
    .line 174
    iget-object v6, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 175
    .line 176
    if-eqz v6, :cond_6

    .line 177
    .line 178
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-nez v3, :cond_6

    .line 183
    .line 184
    move-object v3, p1

    .line 185
    check-cast v3, Lq8/zb;

    .line 186
    .line 187
    iget-object v3, v3, Lq8/zb;->h0:Lq8/D3;

    .line 188
    .line 189
    iget-object v3, v3, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 190
    .line 191
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iget-object v4, v5, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 195
    .line 196
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    iget-object v5, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 200
    .line 201
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    invoke-static {v1, v3, v4, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingUpdate(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_5
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 212
    .line 213
    const-class v3, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;

    .line 214
    .line 215
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-interface {v3}, Lvi/d;->i()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-interface {v3}, Lvi/d;->i()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    invoke-interface {v2}, Lvi/d;->i()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    new-instance v2, Ljava/lang/Throwable;

    .line 245
    .line 246
    invoke-direct {v2}, Ljava/lang/Throwable;-><init>()V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v2}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 250
    .line 251
    .line 252
    :cond_6
    :goto_0
    if-eqz v0, :cond_8

    .line 253
    .line 254
    instance-of v0, p1, Lq8/zb;

    .line 255
    .line 256
    if-eqz v0, :cond_8

    .line 257
    .line 258
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->i0:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 259
    .line 260
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->h0:Ljava/lang/String;

    .line 261
    .line 262
    if-nez v2, :cond_7

    .line 263
    .line 264
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    :cond_7
    move-object v4, v2

    .line 269
    iget-object v2, p0, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 270
    .line 271
    check-cast p2, Lcom/apple/android/music/M0;

    .line 272
    .line 273
    iget-object p2, p2, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 274
    .line 275
    check-cast p1, Lq8/zb;

    .line 276
    .line 277
    const-string v3, "videoTexture"

    .line 278
    .line 279
    iget-object p1, p1, Lq8/zb;->i0:Landroid/view/TextureView;

    .line 280
    .line 281
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-static {v1, v2, p2, p1, v4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$cardNeedsVideoPreparation(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z

    .line 285
    .line 286
    .line 287
    move-result p2

    .line 288
    if-eqz p2, :cond_8

    .line 289
    .line 290
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    iget-object v2, p0, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 294
    .line 295
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    const-string v6, "PosterItem"

    .line 300
    .line 301
    move-object v3, p1

    .line 302
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$prepareVideoForCard(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->f0:Lkotlin/jvm/internal/F;

    .line 307
    .line 308
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 309
    .line 310
    :cond_8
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
    instance-of v0, p1, Lq8/zb;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lq8/zb;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    if-eqz p1, :cond_2

    .line 17
    .line 18
    iget-object v1, p1, Lq8/zb;->p0:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "videoTexture"

    .line 21
    .line 22
    iget-object v2, p1, Lq8/zb;->i0:Landroid/view/TextureView;

    .line 23
    .line 24
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->h0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->i0:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 30
    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :cond_1
    move-object v3, p1

    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const-string v5, "PosterItem"

    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->g0:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 45
    .line 46
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$prepareVideoForCard(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->f0:Lkotlin/jvm/internal/F;

    .line 51
    .line 52
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 53
    .line 54
    :cond_2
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
    instance-of v0, p1, Lq8/zb;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lq8/zb;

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
    iget-object p1, p1, Lq8/zb;->i0:Landroid/view/TextureView;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->f0:Lkotlin/jvm/internal/F;

    .line 26
    .line 27
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->g0:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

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
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->N(Lcom/airbnb/epoxy/l$a;)V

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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;->O(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
