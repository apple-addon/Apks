.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;-><init>(Landroid/content/Context;LXa/b;Landroidx/lifecycle/C;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$getMImpressionRecyclerViews$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImpressionLogger()LN8/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$getMImpressionRecyclerViews$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method
