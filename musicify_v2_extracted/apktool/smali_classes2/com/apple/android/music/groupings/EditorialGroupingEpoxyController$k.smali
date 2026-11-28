.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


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
        "Lcom/airbnb/epoxy/i0<",
        "Lcom/apple/android/music/d1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/d1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    if-nez p3, :cond_4

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, p1

    .line 14
    :goto_0
    instance-of p3, p2, Lq8/Ic;

    .line 15
    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    check-cast p2, Lq8/Ic;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object p2, p1

    .line 22
    :goto_1
    if-eqz p2, :cond_4

    .line 23
    .line 24
    const p3, 0x7f0a0786

    .line 25
    .line 26
    .line 27
    iget-object v0, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v0, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    instance-of v0, p3, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    move-object p1, p3

    .line 38
    check-cast p1, Ljava/lang/Integer;

    .line 39
    .line 40
    :cond_2
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    :goto_2
    move v2, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    const/4 p1, -0x1

    .line 49
    goto :goto_2

    .line 50
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    const-string v3, "ShelfItem"

    .line 59
    .line 60
    const/16 v6, 0x40

    .line 61
    .line 62
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 63
    .line 64
    iget-object v5, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;->c:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;->d:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_4

    .line 77
    .line 78
    invoke-virtual {p2}, LN8/c$b;->a()LN8/c;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p0, p2, p1}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    return-void
.end method
