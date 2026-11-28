.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;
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
        "Lcom/apple/android/music/N0;",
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

.field public final synthetic f:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

.field public final synthetic k:Z

.field public final synthetic l:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;ZLcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->e:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->f:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->g:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->h:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->j:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 17
    .line 18
    iput-boolean p8, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->k:Z

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->l:Lcom/apple/android/music/common/S0;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(Lq8/Bb;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->a:Ljava/lang/Integer;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v3, p1, Lq8/Bb;->s0:Ljava/lang/String;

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
    iget-object v4, p1, Lq8/Bb;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->b:Ljava/lang/Integer;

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
    iget-object p1, p1, Lq8/Bb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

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
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->a:Ljava/lang/Integer;

    .line 67
    .line 68
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->b:Ljava/lang/Integer;

    .line 69
    .line 70
    return-void
.end method

.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 10

    .line 1
    move-object v1, p1

    .line 2
    check-cast v1, Lcom/apple/android/music/N0;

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
    instance-of v0, p2, Lq8/Bb;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    check-cast p2, Lq8/Bb;

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move-object p2, p1

    .line 21
    :goto_1
    if-eqz p2, :cond_9

    .line 22
    .line 23
    new-instance v0, LC3/d;

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, p0, v2, p2}, LC3/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v2, p2, Lq8/Bb;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 32
    .line 33
    .line 34
    new-instance v0, LC3/e;

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, p0, v2, p2}, LC3/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p2, Lq8/Bb;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    instance-of v0, v3, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 48
    .line 49
    move-object v4, v2

    .line 50
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    move-object v0, v3

    .line 55
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 56
    .line 57
    invoke-static {v2, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getChinAccessibilitySubtitle(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :goto_2
    invoke-virtual {v4, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    new-instance v6, Landroid/os/Bundle;

    .line 70
    .line 71
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v0, "KEY_ARTWORK_FLAVOR"

    .line 75
    .line 76
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUPER_HERO_TALL:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 77
    .line 78
    invoke-virtual {v6, v0, v4}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 79
    .line 80
    .line 81
    const-string v0, "KEY_IS_LIVE_NOW"

    .line 82
    .line 83
    iget-boolean v4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->k:Z

    .line 84
    .line 85
    invoke-virtual {v6, v0, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    new-instance v0, Lcom/apple/android/music/listennow/u;

    .line 89
    .line 90
    iget-object v4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->l:Lcom/apple/android/music/common/S0;

    .line 91
    .line 92
    move v5, p3

    .line 93
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/listennow/u;-><init>(Lcom/apple/android/music/N0;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;ILandroid/os/Bundle;)V

    .line 94
    .line 95
    .line 96
    iget-object p3, p2, Lq8/Bb;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 97
    .line 98
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 99
    .line 100
    .line 101
    new-instance v0, Lcom/apple/android/music/listennow/v;

    .line 102
    .line 103
    invoke-direct {v0, v4, v3, v5, v6}, Lcom/apple/android/music/listennow/v;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/os/Bundle;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 107
    .line 108
    .line 109
    iget-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->e:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 110
    .line 111
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    const-string v6, "PosterItem"

    .line 116
    .line 117
    const/16 v9, 0x60

    .line 118
    .line 119
    iget-object v4, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 120
    .line 121
    const/4 v8, 0x0

    .line 122
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    if-nez v1, :cond_4

    .line 131
    .line 132
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->f:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 133
    .line 134
    if-eqz v1, :cond_3

    .line 135
    .line 136
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    goto :goto_3

    .line 141
    :cond_3
    move-object v1, p1

    .line 142
    :cond_4
    :goto_3
    iput-object v1, v0, LN8/c$b;->j:Ljava/lang/String;

    .line 143
    .line 144
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->g:Ljava/lang/String;

    .line 145
    .line 146
    if-nez v1, :cond_5

    .line 147
    .line 148
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->h:Ljava/lang/String;

    .line 149
    .line 150
    :cond_5
    iput-object v1, v0, LN8/c$b;->k:Ljava/lang/String;

    .line 151
    .line 152
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->j:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 153
    .line 154
    if-eqz p0, :cond_6

    .line 155
    .line 156
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    :cond_6
    if-eqz p1, :cond_7

    .line 161
    .line 162
    const/4 p0, 0x1

    .line 163
    goto :goto_4

    .line 164
    :cond_7
    const/4 p0, 0x0

    .line 165
    :goto_4
    iput-boolean p0, v0, LN8/c$b;->l:Z

    .line 166
    .line 167
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    if-eqz p0, :cond_8

    .line 172
    .line 173
    invoke-virtual {v0}, LN8/c$b;->a()LN8/c;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p3

    .line 181
    invoke-virtual {p0, p1, p3}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    :cond_8
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    iget-object p1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 189
    .line 190
    const p2, 0x7f0a0786

    .line 191
    .line 192
    .line 193
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :cond_9
    return-void
.end method
