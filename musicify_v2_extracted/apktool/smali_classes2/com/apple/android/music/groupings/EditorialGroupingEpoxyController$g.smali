.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$g;
.super Lc8/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildExpandedSwoosh(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic X:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$g;->X:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 2
    .line 3
    invoke-direct {p0}, Lc8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final u(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    const-string v0, "view"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$g;->X:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$getMImpressionRecyclerViews$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final v(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    const-string v0, "view"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$g;->X:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$getMImpressionRecyclerViews$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method
