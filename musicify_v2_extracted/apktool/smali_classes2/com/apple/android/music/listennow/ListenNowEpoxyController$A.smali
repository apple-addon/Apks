.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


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
        "Lcom/airbnb/epoxy/i0<",
        "Lcom/apple/android/music/M0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    check-cast p1, Lcom/apple/android/music/M0;

    .line 4
    .line 5
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, p1

    .line 14
    :goto_0
    instance-of v2, p2, Lq8/zb;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    check-cast p2, Lq8/zb;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object p2, p1

    .line 22
    :goto_1
    if-eqz p2, :cond_c

    .line 23
    .line 24
    const-string v2, "explanation"

    .line 25
    .line 26
    iget-object v3, p2, Lq8/zb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    if-eqz p3, :cond_b

    .line 29
    .line 30
    if-eq p3, v1, :cond_a

    .line 31
    .line 32
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 33
    .line 34
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    iget-object v10, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 37
    .line 38
    const/4 v4, 0x5

    .line 39
    if-eq p3, v4, :cond_3

    .line 40
    .line 41
    const/4 p0, 0x6

    .line 42
    if-eq p3, p0, :cond_2

    .line 43
    .line 44
    goto/16 :goto_6

    .line 45
    .line 46
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-eqz p0, :cond_c

    .line 51
    .line 52
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, v3, p1}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    invoke-static {v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMSocialBadging$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)LXa/b;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    invoke-virtual {p3, v3}, LXa/b;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    if-eqz p3, :cond_4

    .line 72
    .line 73
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {p3, v3, v4}, LN8/d;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)LN8/c;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    goto :goto_2

    .line 82
    :cond_4
    move-object p3, p1

    .line 83
    :goto_2
    if-nez p3, :cond_9

    .line 84
    .line 85
    const p3, 0x7f0a0786

    .line 86
    .line 87
    .line 88
    iget-object v4, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 89
    .line 90
    invoke-virtual {v4, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    instance-of v4, p3, Ljava/lang/Integer;

    .line 95
    .line 96
    if-eqz v4, :cond_5

    .line 97
    .line 98
    check-cast p3, Ljava/lang/Integer;

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_5
    move-object p3, p1

    .line 102
    :goto_3
    if-eqz p3, :cond_6

    .line 103
    .line 104
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result p3

    .line 108
    :goto_4
    move v5, p3

    .line 109
    goto :goto_5

    .line 110
    :cond_6
    const/4 p3, -0x1

    .line 111
    goto :goto_4

    .line 112
    :goto_5
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    const-string v6, "PosterItem"

    .line 117
    .line 118
    const/16 v9, 0x60

    .line 119
    .line 120
    iget-object v4, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 121
    .line 122
    const/4 v8, 0x0

    .line 123
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    iput-object p3, p2, LN8/c$b;->j:Ljava/lang/String;

    .line 132
    .line 133
    iget-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->d:Ljava/lang/String;

    .line 134
    .line 135
    iput-object p3, p2, LN8/c$b;->k:Ljava/lang/String;

    .line 136
    .line 137
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 138
    .line 139
    if-eqz p0, :cond_7

    .line 140
    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    :cond_7
    if-eqz p1, :cond_8

    .line 146
    .line 147
    move v0, v1

    .line 148
    :cond_8
    iput-boolean v0, p2, LN8/c$b;->l:Z

    .line 149
    .line 150
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    if-eqz p0, :cond_c

    .line 155
    .line 156
    invoke-virtual {p2}, LN8/c$b;->a()LN8/c;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-virtual {p0, p1, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :cond_9
    invoke-virtual {p3}, LN8/c;->a()V

    .line 169
    .line 170
    .line 171
    return-void

    .line 172
    :cond_a
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 176
    .line 177
    .line 178
    move-result p0

    .line 179
    if-nez p0, :cond_c

    .line 180
    .line 181
    new-array p0, v1, [Landroid/view/View;

    .line 182
    .line 183
    aput-object v3, p0, v0

    .line 184
    .line 185
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->e([Landroid/view/View;)V

    .line 186
    .line 187
    .line 188
    return-void

    .line 189
    :cond_b
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    if-nez p0, :cond_c

    .line 197
    .line 198
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 199
    .line 200
    new-array p0, v1, [Landroid/view/View;

    .line 201
    .line 202
    aput-object v3, p0, v0

    .line 203
    .line 204
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->k([Landroid/view/View;)V

    .line 205
    .line 206
    .line 207
    :cond_c
    :goto_6
    return-void
.end method
