.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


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
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/M0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Integer;

.field public b:Ljava/lang/Integer;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

.field public final synthetic h:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Z

.field public final synthetic k:Lcom/apple/android/music/common/S0;

.field public final synthetic l:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Landroidx/lifecycle/MutableLiveData;ZLcom/apple/android/music/common/S0;Landroidx/lifecycle/K;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/listennow/ListenNowEpoxyController;",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;Z",
            "Lcom/apple/android/music/common/S0;",
            "Landroidx/lifecycle/K<",
            "[",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->e:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->f:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->g:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->h:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->j:Z

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->k:Lcom/apple/android/music/common/S0;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->l:Landroidx/lifecycle/K;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(Lq8/zb;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->a:Ljava/lang/Integer;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v3, p1, Lq8/zb;->q0:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    const/4 v3, 0x3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-ne v3, v2, :cond_1

    .line 22
    .line 23
    move v3, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v3, v2

    .line 26
    :goto_0
    iget-object v4, p1, Lq8/zb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->b:Ljava/lang/Integer;

    .line 32
    .line 33
    if-eqz v0, :cond_5

    .line 34
    .line 35
    if-eqz v3, :cond_5

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    add-int/2addr v3, v0

    .line 46
    iget-object p1, p1, Lq8/zb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 47
    .line 48
    if-eq v3, v2, :cond_4

    .line 49
    .line 50
    if-eq v3, v1, :cond_3

    .line 51
    .line 52
    const/16 v0, 0x8

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 63
    .line 64
    .line 65
    :cond_5
    :goto_1
    const/4 p1, 0x0

    .line 66
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->a:Ljava/lang/Integer;

    .line 67
    .line 68
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->b:Ljava/lang/Integer;

    .line 69
    .line 70
    return-void
.end method

.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 11

    .line 1
    move-object v1, p1

    .line 2
    check-cast v1, Lcom/apple/android/music/M0;

    .line 3
    .line 4
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object p2, p1

    .line 13
    :goto_0
    instance-of v0, p2, Lq8/zb;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    check-cast p2, Lq8/zb;

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move-object p2, p1

    .line 21
    :goto_1
    if-eqz p2, :cond_7

    .line 22
    .line 23
    new-instance v0, LJ4/v;

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, p0, v2, p2}, LJ4/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v2, p2, Lq8/zb;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 32
    .line 33
    .line 34
    new-instance v0, LJ4/w;

    .line 35
    .line 36
    const/4 v2, 0x5

    .line 37
    invoke-direct {v0, p0, v2, p2}, LJ4/w;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p2, Lq8/zb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    instance-of v0, v3, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 48
    .line 49
    iget-object v10, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    move-object v0, v3

    .line 54
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 55
    .line 56
    invoke-static {v10, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getChinAccessibilitySubtitle(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    :goto_2
    invoke-virtual {v2, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    new-instance v5, Landroid/os/Bundle;

    .line 69
    .line 70
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v0, "KEY_IS_LIVE_NOW"

    .line 74
    .line 75
    iget-boolean v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->j:Z

    .line 76
    .line 77
    invoke-virtual {v5, v0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 78
    .line 79
    .line 80
    new-instance v0, Lcom/apple/android/music/listennow/s;

    .line 81
    .line 82
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->k:Lcom/apple/android/music/common/S0;

    .line 83
    .line 84
    move v4, p3

    .line 85
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/listennow/s;-><init>(Lcom/apple/android/music/M0;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/os/Bundle;)V

    .line 86
    .line 87
    .line 88
    iget-object p3, p2, Lq8/zb;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 89
    .line 90
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    new-instance v0, Lcom/apple/android/music/listennow/t;

    .line 94
    .line 95
    invoke-direct {v0, v2, v3, v4}, Lcom/apple/android/music/listennow/t;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 99
    .line 100
    .line 101
    iget-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->e:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 102
    .line 103
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    const-string v6, "PosterItem"

    .line 108
    .line 109
    const/16 v9, 0x60

    .line 110
    .line 111
    move v5, v4

    .line 112
    iget-object v4, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 113
    .line 114
    const/4 v8, 0x0

    .line 115
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    move v4, v5

    .line 120
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iput-object v1, v0, LN8/c$b;->j:Ljava/lang/String;

    .line 125
    .line 126
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->f:Ljava/lang/String;

    .line 127
    .line 128
    iput-object v1, v0, LN8/c$b;->k:Ljava/lang/String;

    .line 129
    .line 130
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->g:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 131
    .line 132
    if-eqz v1, :cond_3

    .line 133
    .line 134
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    goto :goto_3

    .line 139
    :cond_3
    move-object v1, p1

    .line 140
    :goto_3
    const/4 v2, 0x0

    .line 141
    if-eqz v1, :cond_4

    .line 142
    .line 143
    const/4 v1, 0x1

    .line 144
    goto :goto_4

    .line 145
    :cond_4
    move v1, v2

    .line 146
    :goto_4
    iput-boolean v1, v0, LN8/c$b;->l:Z

    .line 147
    .line 148
    invoke-virtual {v10}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-eqz v1, :cond_5

    .line 153
    .line 154
    invoke-virtual {v0}, LN8/c$b;->a()LN8/c;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p3

    .line 162
    invoke-virtual {v1, v0, p3}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    :cond_5
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    iget-object v0, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 170
    .line 171
    const v1, 0x7f0a0786

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v1, p3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 178
    .line 179
    .line 180
    move-result-object p3

    .line 181
    if-eqz p3, :cond_7

    .line 182
    .line 183
    iget-object v6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->h:Landroidx/lifecycle/MutableLiveData;

    .line 184
    .line 185
    invoke-virtual {v6}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p3

    .line 189
    if-nez p3, :cond_7

    .line 190
    .line 191
    invoke-static {v10}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMViewLifecycleOwner$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/C;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    invoke-virtual {p2, p3}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 196
    .line 197
    .line 198
    invoke-static {v10}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMViewLifecycleOwner$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/C;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    if-eqz p2, :cond_6

    .line 203
    .line 204
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->l:Landroidx/lifecycle/K;

    .line 205
    .line 206
    if-eqz p0, :cond_6

    .line 207
    .line 208
    invoke-virtual {v6, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 209
    .line 210
    .line 211
    :cond_6
    invoke-virtual {v3, p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    if-eqz v5, :cond_7

    .line 216
    .line 217
    new-instance v4, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 218
    .line 219
    const/4 v7, 0x0

    .line 220
    const/4 v8, 0x4

    .line 221
    const/4 v9, 0x0

    .line 222
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    .line 223
    .line 224
    .line 225
    sget-object p0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 226
    .line 227
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 228
    .line 229
    .line 230
    :cond_7
    return-void
.end method
