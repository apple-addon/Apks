.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildRecommendedFriendsSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/B1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic c:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic d:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;->c:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;->d:Lcom/apple/android/music/common/S0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/music/B1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p2, p1

    .line 12
    :goto_0
    instance-of v0, p2, Lq8/af;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/af;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_3

    .line 20
    .line 21
    new-instance p2, Lcom/apple/android/music/listennow/w;

    .line 22
    .line 23
    invoke-direct {p2, p1}, Lcom/apple/android/music/listennow/w;-><init>(Lq8/af;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p1, Lq8/af;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    invoke-virtual {v0, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    new-instance p2, Lcom/apple/android/music/listennow/x;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;->d:Lcom/apple/android/music/common/S0;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 36
    .line 37
    invoke-direct {p2, v0, v1, p3}, Lcom/apple/android/music/listennow/x;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p1, Lq8/af;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 41
    .line 42
    invoke-virtual {v2, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    new-instance p2, Lcom/apple/android/music/listennow/y;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-direct {p2, p3, v2, v0, v1}, Lcom/apple/android/music/listennow/y;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object v2, p1, Lq8/af;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 52
    .line 53
    invoke-virtual {v2, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    .line 55
    .line 56
    new-instance p2, Lcom/apple/android/music/listennow/z;

    .line 57
    .line 58
    invoke-direct {p2, v0, v1, p3}, Lcom/apple/android/music/listennow/z;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 59
    .line 60
    .line 61
    iget-object v2, p1, Lq8/af;->Y:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 62
    .line 63
    invoke-virtual {v2, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    new-instance p2, Lcom/apple/android/music/listennow/A;

    .line 67
    .line 68
    invoke-direct {p2, v0, v1, p3}, Lcom/apple/android/music/listennow/A;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p1, Lq8/af;->X:Landroid/widget/ImageView;

    .line 72
    .line 73
    invoke-virtual {v0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 77
    .line 78
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    const-string v4, "ShelfItem"

    .line 83
    .line 84
    const/16 v7, 0x60

    .line 85
    .line 86
    iget-object v2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 87
    .line 88
    const/4 v6, 0x0

    .line 89
    move v3, p3

    .line 90
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;->c:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-eqz p0, :cond_2

    .line 101
    .line 102
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p0, p3, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 118
    .line 119
    const p2, 0x7f0a0786

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_3
    return-void
.end method
