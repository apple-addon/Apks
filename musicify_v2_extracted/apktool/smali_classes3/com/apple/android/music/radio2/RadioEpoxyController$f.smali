.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioEpoxyController;->buildExpandedSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/l0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic d:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$f;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$f;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$f;->c:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$f;->d:Lcom/apple/android/music/common/S0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/l0;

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
    instance-of v0, p2, Lq8/O7;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/O7;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_3

    .line 20
    .line 21
    new-instance p2, Lcom/apple/android/music/radio2/l;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$f;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$f;->d:Lcom/apple/android/music/common/S0;

    .line 26
    .line 27
    invoke-direct {p2, v1, v0, p3}, Lcom/apple/android/music/radio2/l;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 28
    .line 29
    .line 30
    iget-object v2, p1, Lq8/O7;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 31
    .line 32
    invoke-virtual {v2, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 33
    .line 34
    .line 35
    new-instance p2, Lcom/apple/android/music/radio2/m;

    .line 36
    .line 37
    invoke-direct {p2, v1, v0, p3}, Lcom/apple/android/music/radio2/m;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 41
    .line 42
    .line 43
    iget-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$f;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 44
    .line 45
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    const-string v3, "ShelfItem"

    .line 50
    .line 51
    const/16 v6, 0x60

    .line 52
    .line 53
    iget-object v1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 54
    .line 55
    const/4 v5, 0x0

    .line 56
    move v2, p3

    .line 57
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$f;->c:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    if-eqz p0, :cond_2

    .line 68
    .line 69
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-virtual {p0, p3, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 85
    .line 86
    const p2, 0x7f0a0786

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    return-void
.end method
