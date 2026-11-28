.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildTrackSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/s1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

.field public final synthetic e:Lp7/a;

.field public final synthetic f:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lp7/a;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->e:Lp7/a;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->f:Lcom/apple/android/music/common/S0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 9

    .line 1
    check-cast p1, Lcom/apple/android/music/s1;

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
    instance-of v0, p2, Lq8/ye;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/ye;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_3

    .line 20
    .line 21
    new-instance p2, LX8/m;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->e:Lp7/a;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 26
    .line 27
    iget-object v6, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->c:Ljava/lang/String;

    .line 28
    .line 29
    invoke-direct {p2, v0, p3, v1, v6}, LX8/m;-><init>(Lp7/a;ILcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {v0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    new-instance v2, LX8/n;

    .line 38
    .line 39
    iget-object v4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    iget-object v3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->f:Lcom/apple/android/music/common/S0;

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    move v5, p3

    .line 45
    invoke-direct/range {v2 .. v7}, LX8/n;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    move-object p2, v4

    .line 49
    move v4, v5

    .line 50
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 51
    .line 52
    .line 53
    new-instance p3, LX8/o;

    .line 54
    .line 55
    invoke-direct {p3, v3, p2, v4, v6}, LX8/o;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p1, Lq8/ye;->c0:Landroid/widget/ImageView;

    .line 59
    .line 60
    invoke-virtual {v2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 64
    .line 65
    move-object v7, v6

    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    iget-object v3, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 71
    .line 72
    const/16 v8, 0x40

    .line 73
    .line 74
    const-string v5, "ShelfItem"

    .line 75
    .line 76
    move-object v2, p2

    .line 77
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    if-eqz p2, :cond_2

    .line 86
    .line 87
    invoke-virtual {p1}, LN8/c$b;->a()LN8/c;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p2, p1, p0}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :cond_2
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    const p1, 0x7f0a0786

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    return-void
.end method
