.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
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
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->e:Lcom/apple/android/music/common/S0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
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
    new-instance v0, LX8/k;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->e:Lcom/apple/android/music/common/S0;

    .line 26
    .line 27
    iget-object v4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->c:Ljava/lang/String;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    move-object v3, v2

    .line 31
    move-object v2, v1

    .line 32
    move-object v1, v3

    .line 33
    move v3, p3

    .line 34
    invoke-direct/range {v0 .. v5}, LX8/k;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    move-object v8, v2

    .line 38
    move-object v2, v1

    .line 39
    move-object v1, v8

    .line 40
    iget-object p2, p1, Lq8/Me;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 41
    .line 42
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    move-object v5, v4

    .line 46
    move v4, v3

    .line 47
    move-object v3, v1

    .line 48
    new-instance v1, LX8/l;

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    invoke-direct/range {v1 .. v6}, LX8/l;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 52
    .line 53
    .line 54
    move-object p3, v1

    .line 55
    move-object v1, v3

    .line 56
    move v3, v4

    .line 57
    move-object v4, v5

    .line 58
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 59
    .line 60
    .line 61
    iget-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 62
    .line 63
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    iget-object v2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 68
    .line 69
    const/16 v7, 0x40

    .line 70
    .line 71
    move-object v6, v4

    .line 72
    const-string v4, "ShelfItem"

    .line 73
    .line 74
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-eqz p0, :cond_2

    .line 85
    .line 86
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p0, p3, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 102
    .line 103
    const p2, 0x7f0a0786

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    return-void
.end method
