.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioEpoxyController;->buildGalileoRadioStations(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/h0<",
        "Lcom/apple/android/music/C0;",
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
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$q;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$q;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$q;->c:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$q;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V
    .locals 12

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, Lcom/apple/android/music/C0;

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
    instance-of v3, v1, Lq8/ia;

    .line 12
    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    move-object v2, v1

    .line 16
    check-cast v2, Lq8/ia;

    .line 17
    .line 18
    :cond_1
    if-eqz v2, :cond_6

    .line 19
    .line 20
    iget-object v1, v2, Lq8/ia;->l0:Landroid/view/TextureView;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v3, v2, Lq8/ia;->q0:Ljava/lang/String;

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
    :cond_3
    const/high16 v3, 0x42700000    # 60.0f

    .line 56
    .line 57
    cmpl-float v4, p4, v3

    .line 58
    .line 59
    iget-object v5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$q;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 60
    .line 61
    iget-object v6, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$q;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 62
    .line 63
    iget-object v7, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$q;->c:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 64
    .line 65
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$q;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 66
    .line 67
    const-string v8, " "

    .line 68
    .line 69
    const/high16 v9, 0x42c60000    # 99.0f

    .line 70
    .line 71
    const/4 v10, 0x1

    .line 72
    if-ltz v4, :cond_4

    .line 73
    .line 74
    cmpl-float v4, p3, v9

    .line 75
    .line 76
    if-ltz v4, :cond_4

    .line 77
    .line 78
    move-object v4, v1

    .line 79
    check-cast v4, LY7/d;

    .line 80
    .line 81
    invoke-virtual {v4}, LY7/d;->c()Z

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    if-nez v11, :cond_4

    .line 86
    .line 87
    invoke-virtual {v4}, LY7/d;->b()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    const-string v3, "PowerSwooshItem"

    .line 95
    .line 96
    const/16 v4, 0x60

    .line 97
    .line 98
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 99
    .line 100
    const/4 v9, -0x1

    .line 101
    const/4 v11, 0x0

    .line 102
    move-object/from16 p4, v1

    .line 103
    .line 104
    move-object p1, v2

    .line 105
    move-object p3, v3

    .line 106
    move/from16 p6, v4

    .line 107
    .line 108
    move-object p0, v5

    .line 109
    move p2, v9

    .line 110
    move-object/from16 p5, v11

    .line 111
    .line 112
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    move-object v4, p0

    .line 117
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    iput-object v2, v1, LN8/c$b;->j:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-static {v2, v8, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    iput-object v2, v1, LN8/c$b;->k:Ljava/lang/String;

    .line 136
    .line 137
    iput-boolean v10, v1, LN8/c$b;->l:Z

    .line 138
    .line 139
    iput-boolean v10, v1, LN8/c$b;->m:Z

    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-eqz v0, :cond_6

    .line 146
    .line 147
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v0, v1, v2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_4
    move-object v4, v5

    .line 160
    cmpg-float v3, p4, v3

    .line 161
    .line 162
    if-ltz v3, :cond_5

    .line 163
    .line 164
    cmpg-float v3, p3, v9

    .line 165
    .line 166
    if-gez v3, :cond_6

    .line 167
    .line 168
    :cond_5
    check-cast v1, LY7/d;

    .line 169
    .line 170
    invoke-virtual {v1}, LY7/d;->c()Z

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-eqz v3, :cond_6

    .line 175
    .line 176
    invoke-virtual {v1}, LY7/d;->a()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    const-string v3, "PowerSwooshItem"

    .line 184
    .line 185
    const/16 v5, 0x60

    .line 186
    .line 187
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 188
    .line 189
    const/4 v9, -0x1

    .line 190
    const/4 v11, 0x0

    .line 191
    move-object/from16 p4, v1

    .line 192
    .line 193
    move-object p1, v2

    .line 194
    move-object p3, v3

    .line 195
    move-object p0, v4

    .line 196
    move/from16 p6, v5

    .line 197
    .line 198
    move p2, v9

    .line 199
    move-object/from16 p5, v11

    .line 200
    .line 201
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    iput-object v2, v1, LN8/c$b;->j:Ljava/lang/String;

    .line 210
    .line 211
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-static {v2, v8, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    iput-object v2, v1, LN8/c$b;->k:Ljava/lang/String;

    .line 224
    .line 225
    iput-boolean v10, v1, LN8/c$b;->l:Z

    .line 226
    .line 227
    const/4 v2, 0x0

    .line 228
    iput-boolean v2, v1, LN8/c$b;->m:Z

    .line 229
    .line 230
    invoke-virtual {v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    if-eqz v0, :cond_6

    .line 235
    .line 236
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    invoke-virtual {v0, v1, v2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :cond_6
    return-void
.end method
