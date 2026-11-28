.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildHeroView(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/d1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

.field public final synthetic g:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->f:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->g:Lcom/apple/android/music/common/S0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 11

    .line 1
    check-cast p1, Lcom/apple/android/music/d1;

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
    instance-of v0, p2, Lq8/Ic;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p2, Lq8/Ic;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object p2, p1

    .line 20
    :goto_1
    if-eqz p2, :cond_4

    .line 21
    .line 22
    new-instance v0, LX8/f;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->g:Lcom/apple/android/music/common/S0;

    .line 27
    .line 28
    iget-object v4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->d:Ljava/lang/String;

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    move v3, p3

    .line 32
    invoke-direct/range {v0 .. v5}, LX8/f;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    iget-object p3, p2, Lq8/Ic;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 36
    .line 37
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 38
    .line 39
    .line 40
    move v5, v3

    .line 41
    move-object v3, v2

    .line 42
    move-object v2, v1

    .line 43
    new-instance v1, LX8/g;

    .line 44
    .line 45
    const/4 v6, 0x0

    .line 46
    move v10, v5

    .line 47
    move-object v5, v4

    .line 48
    move v4, v10

    .line 49
    invoke-direct/range {v1 .. v6}, LX8/g;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    move-object v2, v3

    .line 53
    move v3, v4

    .line 54
    move-object v4, v5

    .line 55
    invoke-virtual {p3, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 56
    .line 57
    .line 58
    const/4 p3, 0x1

    .line 59
    invoke-static {v2, p1, p3, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    instance-of p1, p1, Lcom/apple/android/music/model/Link;

    .line 64
    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    const-string p1, "link"

    .line 68
    .line 69
    :goto_2
    move-object v6, p1

    .line 70
    goto :goto_3

    .line 71
    :cond_2
    const-string p1, "ShelfItem"

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    move v5, v3

    .line 81
    iget-object v3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 82
    .line 83
    move-object v8, v4

    .line 84
    iget-object v4, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 85
    .line 86
    iget-object v9, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->e:Ljava/lang/String;

    .line 87
    .line 88
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/c;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LN8/c$b;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    move v3, v5

    .line 93
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;->f:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_3

    .line 100
    .line 101
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p0, p3, p1}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    iget-object p1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 117
    .line 118
    const p2, 0x7f0a0786

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_4
    return-void
.end method
