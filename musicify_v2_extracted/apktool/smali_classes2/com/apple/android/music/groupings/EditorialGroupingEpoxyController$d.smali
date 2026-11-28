.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildExpandedSwoosh(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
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
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

.field public final synthetic e:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->e:Lcom/apple/android/music/common/S0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 10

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
    iget-object p2, p1, Lq8/Me;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 28
    .line 29
    invoke-static {v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$getContext$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const v3, 0x7f0b000e

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, LX8/d;

    .line 50
    .line 51
    iget-object v2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->e:Lcom/apple/android/music/common/S0;

    .line 52
    .line 53
    iget-object v3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    iget-object v8, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->c:Ljava/lang/String;

    .line 56
    .line 57
    invoke-direct {v0, v2, v3, p3, v8}, LX8/d;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    new-instance v0, LX8/e;

    .line 64
    .line 65
    invoke-direct {v0, v2, v3, p3, v8}, LX8/e;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    iget-object v4, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 78
    .line 79
    const/16 v9, 0x40

    .line 80
    .line 81
    const-string v6, "ShelfItem"

    .line 82
    .line 83
    move v5, p3

    .line 84
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    if-eqz p3, :cond_2

    .line 93
    .line 94
    invoke-virtual {p2}, LN8/c$b;->a()LN8/c;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-virtual {p3, p2, p0}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_2
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 110
    .line 111
    const p2, 0x7f0a0786

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    return-void
.end method
