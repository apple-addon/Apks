.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;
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
        "Lcom/apple/android/music/M0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/lang/String;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V
    .locals 11

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, Lcom/apple/android/music/M0;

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
    instance-of v3, v1, Lq8/zb;

    .line 12
    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    move-object v2, v1

    .line 16
    check-cast v2, Lq8/zb;

    .line 17
    .line 18
    :cond_1
    if-eqz v2, :cond_6

    .line 19
    .line 20
    iget-object v1, v2, Lq8/zb;->i0:Landroid/view/TextureView;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v3, v2, Lq8/zb;->p0:Ljava/lang/String;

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
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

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
    iget-object v5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 60
    .line 61
    iget-object v6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 62
    .line 63
    iget-object v7, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 64
    .line 65
    const/high16 v8, 0x42c60000    # 99.0f

    .line 66
    .line 67
    const/4 v9, 0x1

    .line 68
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->c:Ljava/lang/String;

    .line 69
    .line 70
    if-ltz v4, :cond_4

    .line 71
    .line 72
    cmpl-float v4, p3, v8

    .line 73
    .line 74
    if-ltz v4, :cond_4

    .line 75
    .line 76
    move-object v4, v1

    .line 77
    check-cast v4, LY7/d;

    .line 78
    .line 79
    invoke-virtual {v4}, LY7/d;->c()Z

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    if-nez v10, :cond_4

    .line 84
    .line 85
    invoke-virtual {v4}, LY7/d;->b()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const-string v3, "PosterItem"

    .line 93
    .line 94
    const/16 v4, 0x60

    .line 95
    .line 96
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 97
    .line 98
    const/4 v8, -0x1

    .line 99
    const/4 v10, 0x0

    .line 100
    move-object p4, v1

    .line 101
    move-object p1, v2

    .line 102
    move-object p3, v3

    .line 103
    move/from16 p6, v4

    .line 104
    .line 105
    move-object p0, v5

    .line 106
    move p2, v8

    .line 107
    move-object/from16 p5, v10

    .line 108
    .line 109
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    move-object v4, p0

    .line 114
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    iput-object v2, v1, LN8/c$b;->j:Ljava/lang/String;

    .line 119
    .line 120
    iput-object v0, v1, LN8/c$b;->k:Ljava/lang/String;

    .line 121
    .line 122
    iput-boolean v9, v1, LN8/c$b;->l:Z

    .line 123
    .line 124
    iput-boolean v9, v1, LN8/c$b;->m:Z

    .line 125
    .line 126
    invoke-virtual {v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    if-eqz v0, :cond_6

    .line 131
    .line 132
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v0, v1, v2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_4
    move-object v4, v5

    .line 145
    cmpg-float v3, p4, v3

    .line 146
    .line 147
    if-ltz v3, :cond_5

    .line 148
    .line 149
    cmpg-float v3, p3, v8

    .line 150
    .line 151
    if-gez v3, :cond_6

    .line 152
    .line 153
    :cond_5
    check-cast v1, LY7/d;

    .line 154
    .line 155
    invoke-virtual {v1}, LY7/d;->c()Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-eqz v3, :cond_6

    .line 160
    .line 161
    invoke-virtual {v1}, LY7/d;->a()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    const-string v3, "PosterItem"

    .line 169
    .line 170
    const/16 v5, 0x60

    .line 171
    .line 172
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 173
    .line 174
    const/4 v8, -0x1

    .line 175
    const/4 v10, 0x0

    .line 176
    move-object p4, v1

    .line 177
    move-object p1, v2

    .line 178
    move-object p3, v3

    .line 179
    move-object p0, v4

    .line 180
    move/from16 p6, v5

    .line 181
    .line 182
    move p2, v8

    .line 183
    move-object/from16 p5, v10

    .line 184
    .line 185
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    iput-object v2, v1, LN8/c$b;->j:Ljava/lang/String;

    .line 194
    .line 195
    iput-object v0, v1, LN8/c$b;->k:Ljava/lang/String;

    .line 196
    .line 197
    iput-boolean v9, v1, LN8/c$b;->l:Z

    .line 198
    .line 199
    const/4 v0, 0x0

    .line 200
    iput-boolean v0, v1, LN8/c$b;->m:Z

    .line 201
    .line 202
    invoke-virtual {v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    if-eqz v0, :cond_6

    .line 207
    .line 208
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {v0, v1, v2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    :cond_6
    return-void
.end method
