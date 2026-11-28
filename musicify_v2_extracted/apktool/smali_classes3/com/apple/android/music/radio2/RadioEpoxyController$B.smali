.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioEpoxyController;->buildLegacyRadioHeroList(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/h0<",
        "Lcom/apple/android/music/e1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/RadioStation;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/StationEvent;

.field public final synthetic d:Lcom/apple/android/music/radio2/RadioEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$B;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$B;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$B;->c:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$B;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V
    .locals 13

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, Lcom/apple/android/music/e1;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object v1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v1, v2

    .line 11
    :goto_0
    instance-of v3, v1, Lq8/Kc;

    .line 12
    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    move-object v2, v1

    .line 16
    check-cast v2, Lq8/Kc;

    .line 17
    .line 18
    :cond_1
    if-eqz v2, :cond_6

    .line 19
    .line 20
    iget-object v1, v2, Lq8/Kc;->h0:Landroid/view/TextureView;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v3, v2, Lq8/Kc;->n0:Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v3, :cond_6

    .line 29
    .line 30
    instance-of v3, v1, LY7/d;

    .line 31
    .line 32
    if-eqz v3, :cond_6

    .line 33
    .line 34
    const/high16 v3, 0x42c80000    # 100.0f

    .line 35
    .line 36
    cmpg-float v3, p4, v3

    .line 37
    .line 38
    if-nez v3, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v3, 0x0

    .line 42
    cmpg-float v3, p4, v3

    .line 43
    .line 44
    if-nez v3, :cond_3

    .line 45
    .line 46
    :goto_1
    invoke-static {}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-object v3, v1

    .line 50
    check-cast v3, LY7/d;

    .line 51
    .line 52
    invoke-virtual {v3}, LY7/d;->c()Z

    .line 53
    .line 54
    .line 55
    iget-object v3, v2, Lq8/Kc;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 56
    .line 57
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    :cond_3
    const/high16 v3, 0x42700000    # 60.0f

    .line 61
    .line 62
    cmpl-float v4, p4, v3

    .line 63
    .line 64
    iget-object v5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$B;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 65
    .line 66
    iget-object v6, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$B;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 67
    .line 68
    iget-object v7, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$B;->c:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 69
    .line 70
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$B;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 71
    .line 72
    const-string v8, " "

    .line 73
    .line 74
    const v9, 0x7f140857

    .line 75
    .line 76
    .line 77
    const/high16 v10, 0x42c60000    # 99.0f

    .line 78
    .line 79
    const/4 v11, 0x1

    .line 80
    if-ltz v4, :cond_4

    .line 81
    .line 82
    cmpl-float v4, p3, v10

    .line 83
    .line 84
    if-ltz v4, :cond_4

    .line 85
    .line 86
    move-object v4, v1

    .line 87
    check-cast v4, LY7/d;

    .line 88
    .line 89
    invoke-virtual {v4}, LY7/d;->c()Z

    .line 90
    .line 91
    .line 92
    move-result v12

    .line 93
    if-nez v12, :cond_4

    .line 94
    .line 95
    invoke-virtual {v4}, LY7/d;->b()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    const-string v3, "EditorialHero"

    .line 103
    .line 104
    const/16 v4, 0x60

    .line 105
    .line 106
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 107
    .line 108
    const/4 v10, -0x1

    .line 109
    const/4 v12, 0x0

    .line 110
    move-object/from16 p4, v1

    .line 111
    .line 112
    move-object p1, v2

    .line 113
    move-object/from16 p3, v3

    .line 114
    .line 115
    move/from16 p6, v4

    .line 116
    .line 117
    move-object p0, v5

    .line 118
    move p2, v10

    .line 119
    move-object/from16 p5, v12

    .line 120
    .line 121
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    iput-object v2, v1, LN8/c$b;->j:Ljava/lang/String;

    .line 130
    .line 131
    invoke-static {v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Landroid/content/Context;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v2, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-static {v2, v8, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    iput-object v2, v1, LN8/c$b;->k:Ljava/lang/String;

    .line 148
    .line 149
    iput-boolean v11, v1, LN8/c$b;->l:Z

    .line 150
    .line 151
    iput-boolean v11, v1, LN8/c$b;->m:Z

    .line 152
    .line 153
    invoke-virtual {v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    if-eqz v0, :cond_6

    .line 158
    .line 159
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v0, v1, v2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_4
    move-object v4, v5

    .line 172
    cmpg-float v3, p4, v3

    .line 173
    .line 174
    if-ltz v3, :cond_5

    .line 175
    .line 176
    cmpg-float v3, p3, v10

    .line 177
    .line 178
    if-gez v3, :cond_6

    .line 179
    .line 180
    :cond_5
    check-cast v1, LY7/d;

    .line 181
    .line 182
    invoke-virtual {v1}, LY7/d;->c()Z

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-eqz v3, :cond_6

    .line 187
    .line 188
    invoke-virtual {v1}, LY7/d;->a()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    const-string v3, "EditorialHero"

    .line 196
    .line 197
    const/16 v5, 0x60

    .line 198
    .line 199
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 200
    .line 201
    const/4 v10, -0x1

    .line 202
    const/4 v12, 0x0

    .line 203
    move-object/from16 p4, v1

    .line 204
    .line 205
    move-object p1, v2

    .line 206
    move-object/from16 p3, v3

    .line 207
    .line 208
    move-object p0, v4

    .line 209
    move/from16 p6, v5

    .line 210
    .line 211
    move p2, v10

    .line 212
    move-object/from16 p5, v12

    .line 213
    .line 214
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    iput-object v2, v1, LN8/c$b;->j:Ljava/lang/String;

    .line 223
    .line 224
    invoke-static {v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Landroid/content/Context;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-virtual {v2, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-static {v2, v8, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    iput-object v2, v1, LN8/c$b;->k:Ljava/lang/String;

    .line 241
    .line 242
    iput-boolean v11, v1, LN8/c$b;->l:Z

    .line 243
    .line 244
    const/4 v2, 0x0

    .line 245
    iput-boolean v2, v1, LN8/c$b;->m:Z

    .line 246
    .line 247
    invoke-virtual {v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    if-eqz v0, :cond_6

    .line 252
    .line 253
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    invoke-virtual {v0, v1, v2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    :cond_6
    return-void
.end method
