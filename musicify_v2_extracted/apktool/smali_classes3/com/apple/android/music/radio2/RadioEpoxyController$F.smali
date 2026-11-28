.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioEpoxyController;->buildLinksList(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/r0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/Link;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic d:Lcom/apple/android/music/common/S0;

.field public final synthetic e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/Link;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->a:Lcom/apple/android/music/mediaapi/models/Link;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->c:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->d:Lcom/apple/android/music/common/S0;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/r0;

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
    instance-of v0, p2, Lq8/G8;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/G8;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_3

    .line 20
    .line 21
    new-instance p2, Lcom/apple/android/music/radio2/r;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->a:Lcom/apple/android/music/mediaapi/models/Link;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->d:Lcom/apple/android/music/common/S0;

    .line 26
    .line 27
    iget v2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->e:I

    .line 28
    .line 29
    invoke-direct {p2, v0, v1, v2}, Lcom/apple/android/music/radio2/r;-><init>(Lcom/apple/android/music/mediaapi/models/Link;Lcom/apple/android/music/common/S0;I)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p1, Lq8/G8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 33
    .line 34
    invoke-virtual {v1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    iget-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 38
    .line 39
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 40
    .line 41
    invoke-static {v0, p1, p3, p2}, Lcom/apple/android/music/metrics/c;->a(Lcom/apple/android/music/mediaapi/models/Link;Landroid/view/View;ILcom/apple/android/music/mediaapi/models/MediaEntity;)LN8/c$b;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$F;->c:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    invoke-virtual {v0}, LN8/c$b;->a()LN8/c;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p0, v0, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    const p2, 0x7f0a0786

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    return-void
.end method
