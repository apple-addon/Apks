.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildPowerSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZZ)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/h0<",
        "Lcom/apple/android/music/N0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lcom/apple/android/music/listennow/ListenNowEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->c:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->f:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V
    .locals 14

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    move-object v2, p1

    .line 4
    check-cast v2, Lcom/apple/android/music/N0;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, v1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object v1, v2

    .line 13
    :goto_0
    instance-of v3, v1, Lq8/Bb;

    .line 14
    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    check-cast v1, Lq8/Bb;

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move-object v1, v2

    .line 21
    :goto_1
    if-eqz v1, :cond_c

    .line 22
    .line 23
    iget-object v3, v1, Lq8/Bb;->l0:Landroid/view/TextureView;

    .line 24
    .line 25
    invoke-virtual {v3}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget-object v4, v1, Lq8/Bb;->p0:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v4, :cond_c

    .line 32
    .line 33
    instance-of v4, v3, LY7/d;

    .line 34
    .line 35
    if-eqz v4, :cond_c

    .line 36
    .line 37
    const/high16 v4, 0x42c80000    # 100.0f

    .line 38
    .line 39
    cmpg-float v4, p4, v4

    .line 40
    .line 41
    if-nez v4, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/4 v4, 0x0

    .line 45
    cmpg-float v4, p4, v4

    .line 46
    .line 47
    if-nez v4, :cond_3

    .line 48
    .line 49
    :goto_2
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-object v4, v3

    .line 53
    check-cast v4, LY7/d;

    .line 54
    .line 55
    invoke-virtual {v4}, LY7/d;->c()Z

    .line 56
    .line 57
    .line 58
    :cond_3
    const/high16 v4, 0x42700000    # 60.0f

    .line 59
    .line 60
    cmpl-float v5, p4, v4

    .line 61
    .line 62
    iget-object v6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    iget-object v7, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 65
    .line 66
    iget-object v8, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->f:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 67
    .line 68
    const/high16 v9, 0x42c60000    # 99.0f

    .line 69
    .line 70
    const/4 v10, 0x1

    .line 71
    iget-object v11, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->c:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 72
    .line 73
    iget-object v12, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->d:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->e:Ljava/lang/String;

    .line 76
    .line 77
    if-ltz v5, :cond_7

    .line 78
    .line 79
    cmpl-float v5, p3, v9

    .line 80
    .line 81
    if-ltz v5, :cond_7

    .line 82
    .line 83
    move-object v5, v3

    .line 84
    check-cast v5, LY7/d;

    .line 85
    .line 86
    invoke-virtual {v5}, LY7/d;->c()Z

    .line 87
    .line 88
    .line 89
    move-result v13

    .line 90
    if-nez v13, :cond_7

    .line 91
    .line 92
    invoke-virtual {v5}, LY7/d;->b()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    const-string v4, "PosterItem"

    .line 100
    .line 101
    const/16 v5, 0x60

    .line 102
    .line 103
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 104
    .line 105
    const/4 v9, -0x1

    .line 106
    const/4 v13, 0x0

    .line 107
    move-object p1, v1

    .line 108
    move-object/from16 p4, v3

    .line 109
    .line 110
    move-object/from16 p3, v4

    .line 111
    .line 112
    move/from16 p6, v5

    .line 113
    .line 114
    move-object p0, v6

    .line 115
    move/from16 p2, v9

    .line 116
    .line 117
    move-object/from16 p5, v13

    .line 118
    .line 119
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    move-object v5, p0

    .line 124
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    if-nez v3, :cond_4

    .line 129
    .line 130
    if-eqz v11, :cond_5

    .line 131
    .line 132
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    goto :goto_3

    .line 137
    :cond_4
    move-object v2, v3

    .line 138
    :cond_5
    :goto_3
    iput-object v2, v1, LN8/c$b;->j:Ljava/lang/String;

    .line 139
    .line 140
    if-nez v12, :cond_6

    .line 141
    .line 142
    move-object v12, v0

    .line 143
    :cond_6
    iput-object v12, v1, LN8/c$b;->k:Ljava/lang/String;

    .line 144
    .line 145
    iput-boolean v10, v1, LN8/c$b;->l:Z

    .line 146
    .line 147
    iput-boolean v10, v1, LN8/c$b;->m:Z

    .line 148
    .line 149
    invoke-virtual {v8}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_c

    .line 154
    .line 155
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v0, v1, v2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_7
    move-object v5, v6

    .line 168
    cmpg-float v4, p4, v4

    .line 169
    .line 170
    if-ltz v4, :cond_8

    .line 171
    .line 172
    cmpg-float v4, p3, v9

    .line 173
    .line 174
    if-gez v4, :cond_c

    .line 175
    .line 176
    :cond_8
    check-cast v3, LY7/d;

    .line 177
    .line 178
    invoke-virtual {v3}, LY7/d;->c()Z

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    if-eqz v4, :cond_c

    .line 183
    .line 184
    invoke-virtual {v3}, LY7/d;->a()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    const-string v4, "PosterItem"

    .line 192
    .line 193
    const/16 v6, 0x60

    .line 194
    .line 195
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 196
    .line 197
    const/4 v9, -0x1

    .line 198
    const/4 v13, 0x0

    .line 199
    move-object p1, v1

    .line 200
    move-object/from16 p4, v3

    .line 201
    .line 202
    move-object/from16 p3, v4

    .line 203
    .line 204
    move-object p0, v5

    .line 205
    move/from16 p6, v6

    .line 206
    .line 207
    move/from16 p2, v9

    .line 208
    .line 209
    move-object/from16 p5, v13

    .line 210
    .line 211
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    if-nez v3, :cond_9

    .line 220
    .line 221
    if-eqz v11, :cond_a

    .line 222
    .line 223
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    goto :goto_4

    .line 228
    :cond_9
    move-object v2, v3

    .line 229
    :cond_a
    :goto_4
    iput-object v2, v1, LN8/c$b;->j:Ljava/lang/String;

    .line 230
    .line 231
    if-nez v12, :cond_b

    .line 232
    .line 233
    move-object v12, v0

    .line 234
    :cond_b
    iput-object v12, v1, LN8/c$b;->k:Ljava/lang/String;

    .line 235
    .line 236
    iput-boolean v10, v1, LN8/c$b;->l:Z

    .line 237
    .line 238
    const/4 v0, 0x0

    .line 239
    iput-boolean v0, v1, LN8/c$b;->m:Z

    .line 240
    .line 241
    invoke-virtual {v8}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    if-eqz v0, :cond_c

    .line 246
    .line 247
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    invoke-virtual {v0, v1, v2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    :cond_c
    return-void
.end method
