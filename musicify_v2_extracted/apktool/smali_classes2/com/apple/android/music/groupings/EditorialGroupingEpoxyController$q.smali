.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildStandardBrickRow(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/z1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

.field public final synthetic e:Lcom/apple/android/music/common/S0;

.field public final synthetic f:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->e:Lcom/apple/android/music/common/S0;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 10

    .line 1
    check-cast p1, Lcom/apple/android/music/z1;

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
    instance-of v0, p2, Lq8/Ue;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/Ue;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_3

    .line 20
    .line 21
    new-instance v0, LX8/i;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->e:Lcom/apple/android/music/common/S0;

    .line 26
    .line 27
    iget-object v4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->c:Ljava/lang/String;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    move v3, p3

    .line 31
    invoke-direct/range {v0 .. v5}, LX8/i;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/io/Serializable;I)V

    .line 32
    .line 33
    .line 34
    iget-object p2, p1, Lq8/Ue;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 35
    .line 36
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    new-instance p3, LX8/j;

    .line 40
    .line 41
    invoke-direct {p3, v1, v2, v3, v4}, LX8/j;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 45
    .line 46
    .line 47
    iget-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    move v5, v3

    .line 54
    iget-object v3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    move-object v8, v4

    .line 57
    iget-object v4, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 58
    .line 59
    const/16 v9, 0x40

    .line 60
    .line 61
    const-string v6, "ShelfItem"

    .line 62
    .line 63
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    move v3, v5

    .line 68
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_2

    .line 75
    .line 76
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p0, p3, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 92
    .line 93
    const p2, 0x7f0a0786

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    return-void
.end method
