.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLj8/B;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/y1;",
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
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;->c:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;->d:Lcom/apple/android/music/common/S0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/music/y1;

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
    instance-of v0, p2, Lq8/Se;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/Se;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_3

    .line 20
    .line 21
    new-instance v0, LX8/i;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    iget-object v4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 26
    .line 27
    move-object v2, v1

    .line 28
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;->d:Lcom/apple/android/music/common/S0;

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    move v3, p3

    .line 32
    invoke-direct/range {v0 .. v5}, LX8/i;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/io/Serializable;I)V

    .line 33
    .line 34
    .line 35
    move-object p2, v4

    .line 36
    iget-object p3, p1, Lq8/Se;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 37
    .line 38
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/listennow/B;

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-direct {v0, v3, v4, v1, v2}, Lcom/apple/android/music/listennow/B;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const-string v4, "ShelfItem"

    .line 55
    .line 56
    const/16 v7, 0x60

    .line 57
    .line 58
    move-object v1, v2

    .line 59
    iget-object v2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 60
    .line 61
    const/4 v6, 0x0

    .line 62
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;->c:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-eqz p0, :cond_2

    .line 73
    .line 74
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p0, p3, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 90
    .line 91
    const p2, 0x7f0a0786

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    return-void
.end method
