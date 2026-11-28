.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildLinksList(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V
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
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Link;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/Link;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;->b:Lcom/apple/android/music/mediaapi/models/Link;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;->d:I

    .line 11
    .line 12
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
    if-eqz p1, :cond_2

    .line 20
    .line 21
    new-instance p2, LX8/h;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;->b:Lcom/apple/android/music/mediaapi/models/Link;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;->a:Lcom/apple/android/music/common/S0;

    .line 26
    .line 27
    iget v2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;->c:I

    .line 28
    .line 29
    iget p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;->d:I

    .line 30
    .line 31
    invoke-direct {p2, v1, v0, v2, p0}, LX8/h;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/Link;II)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p1, Lq8/G8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 35
    .line 36
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 44
    .line 45
    const p2, 0x7f0a0786

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method
