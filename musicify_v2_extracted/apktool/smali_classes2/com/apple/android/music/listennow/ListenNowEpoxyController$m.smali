.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildCircleCoverShelf(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/v1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Integer;

.field public b:Ljava/lang/Integer;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic e:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic f:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->d:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->e:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->f:Lcom/apple/android/music/common/S0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lq8/Me;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->a:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, Lq8/Me;->j0:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    :cond_0
    const/16 v0, 0x8

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    iget-object p1, p1, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :cond_2
    const/4 p1, 0x0

    .line 32
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->a:Ljava/lang/Integer;

    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->b:Ljava/lang/Integer;

    .line 35
    .line 36
    return-void
.end method

.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 9

    .line 1
    check-cast p1, Lcom/apple/android/music/v1;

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
    instance-of v0, p2, Lq8/Me;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/Me;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_3

    .line 20
    .line 21
    new-instance p2, LS5/h;

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    invoke-direct {p2, p0, v0, p1}, LS5/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 28
    .line 29
    invoke-virtual {v0, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 30
    .line 31
    .line 32
    new-instance p2, Lcom/apple/android/music/listennow/k;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-direct {p2, p0, v0, p1}, Lcom/apple/android/music/listennow/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p1, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    invoke-virtual {v0, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    iget-object p2, p1, Lq8/Me;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 44
    .line 45
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->e:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 50
    .line 51
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    const v3, 0x7f0b000e

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 67
    .line 68
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 69
    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/listennow/l;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->f:Lcom/apple/android/music/common/S0;

    .line 76
    .line 77
    invoke-direct {v0, v3, v2, p3}, Lcom/apple/android/music/listennow/l;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    new-instance v0, LX8/S;

    .line 84
    .line 85
    const/4 v4, 0x2

    .line 86
    invoke-direct {v0, v3, v2, p3, v4}, LX8/S;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 90
    .line 91
    .line 92
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->d:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    const-string v5, "ShelfItem"

    .line 99
    .line 100
    const/16 v8, 0x60

    .line 101
    .line 102
    iget-object v3, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 103
    .line 104
    const/4 v7, 0x0

    .line 105
    move v4, p3

    .line 106
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    if-eqz p3, :cond_2

    .line 115
    .line 116
    invoke-virtual {p2}, LN8/c$b;->a()LN8/c;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-virtual {p3, p2, p0}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_2
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 132
    .line 133
    const p2, 0x7f0a0786

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    :cond_3
    return-void
.end method
