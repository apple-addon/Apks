.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildSuperHero(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/r1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

.field public final synthetic f:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic g:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

.field public final synthetic h:Z

.field public final synthetic j:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->d:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->f:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->g:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 17
    .line 18
    iput-boolean p8, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->j:Lcom/apple/android/music/common/S0;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, Lcom/apple/android/music/r1;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Lcom/airbnb/epoxy/l$a;

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, v1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v7

    .line 18
    :goto_0
    instance-of v3, v1, Lq8/re;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    check-cast v1, Lq8/re;

    .line 23
    .line 24
    move-object v8, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-object v8, v7

    .line 27
    :goto_1
    if-eqz v8, :cond_5

    .line 28
    .line 29
    new-instance v6, Landroid/os/Bundle;

    .line 30
    .line 31
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 32
    .line 33
    .line 34
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->g:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v3, "KEY_ARTWORK_FLAVOR"

    .line 41
    .line 42
    invoke-virtual {v6, v3, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 43
    .line 44
    .line 45
    const-string v1, "KEY_IS_LIVE_NOW"

    .line 46
    .line 47
    iget-boolean v3, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->h:Z

    .line 48
    .line 49
    invoke-virtual {v6, v1, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 50
    .line 51
    .line 52
    new-instance v1, Lcom/apple/android/music/listennow/F;

    .line 53
    .line 54
    iget-object v3, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->f:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 55
    .line 56
    iget-object v4, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    iget-object v5, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->j:Lcom/apple/android/music/common/S0;

    .line 59
    .line 60
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/listennow/F;-><init>(Lcom/apple/android/music/r1;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Landroid/os/Bundle;)V

    .line 61
    .line 62
    .line 63
    iget-object v2, v8, Lq8/re;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 64
    .line 65
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    new-instance v1, Lcom/apple/android/music/listennow/G;

    .line 69
    .line 70
    invoke-direct {v1, v5, v4, v6}, Lcom/apple/android/music/listennow/G;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v13

    .line 82
    const-string v12, "PosterItem"

    .line 83
    .line 84
    const/16 v15, 0x60

    .line 85
    .line 86
    iget-object v10, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 87
    .line 88
    iget v11, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->b:I

    .line 89
    .line 90
    const/4 v14, 0x0

    .line 91
    move-object v9, v4

    .line 92
    invoke-static/range {v9 .. v15}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iget-object v5, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->d:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 97
    .line 98
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    if-nez v6, :cond_2

    .line 103
    .line 104
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    :cond_2
    iput-object v6, v2, LN8/c$b;->j:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getCaption()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    iput-object v4, v2, LN8/c$b;->k:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v0, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 117
    .line 118
    if-eqz v0, :cond_3

    .line 119
    .line 120
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    :cond_3
    if-eqz v7, :cond_4

    .line 125
    .line 126
    const/4 v0, 0x1

    .line 127
    goto :goto_2

    .line 128
    :cond_4
    const/4 v0, 0x0

    .line 129
    :goto_2
    iput-boolean v0, v2, LN8/c$b;->l:Z

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iput-object v0, v2, LN8/c$b;->n:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    if-eqz v0, :cond_5

    .line 142
    .line 143
    invoke-virtual {v2}, LN8/c$b;->a()LN8/c;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v0, v2, v1}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    :cond_5
    return-void
.end method
