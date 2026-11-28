.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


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
        "Lcom/airbnb/epoxy/i0<",
        "Lcom/apple/android/music/v1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/v1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    if-nez p3, :cond_5

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$getSocialBadging$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)LXa/b;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    invoke-virtual {p3, v0}, LXa/b;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    const/4 p3, 0x0

    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move-object p2, p3

    .line 27
    :goto_0
    instance-of v1, p2, Lq8/Me;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    check-cast p2, Lq8/Me;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    move-object p2, p3

    .line 35
    :goto_1
    if-eqz p2, :cond_5

    .line 36
    .line 37
    const v1, 0x7f0a0786

    .line 38
    .line 39
    .line 40
    iget-object v2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 41
    .line 42
    invoke-virtual {v2, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    instance-of v2, v1, Ljava/lang/Integer;

    .line 47
    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    move-object p3, v1

    .line 51
    check-cast p3, Ljava/lang/Integer;

    .line 52
    .line 53
    :cond_3
    if-eqz p3, :cond_4

    .line 54
    .line 55
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    :goto_2
    move v2, p3

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    const/4 p3, -0x1

    .line 62
    goto :goto_2

    .line 63
    :goto_3
    iget-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 64
    .line 65
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    const-string v3, "ShelfItem"

    .line 70
    .line 71
    const/16 v6, 0x40

    .line 72
    .line 73
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 74
    .line 75
    iget-object v5, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;->d:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-eqz p1, :cond_5

    .line 86
    .line 87
    invoke-virtual {p0}, LN8/c$b;->a()LN8/c;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p1, p0, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :cond_5
    return-void
.end method
