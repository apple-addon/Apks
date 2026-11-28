.class Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$3;->this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Boolean;)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$3;->this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->U:Lcom/apple/android/music/library/FastScroller;

    invoke-virtual {p1}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$3;->this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->U:Lcom/apple/android/music/library/FastScroller;

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p1, Lcom/apple/android/music/library/FastScroller;->x:Z

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    return-void

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$3;->this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->U:Lcom/apple/android/music/library/FastScroller;

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p1, Lcom/apple/android/music/library/FastScroller;->x:Z

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView;->M0:Ljava/util/ArrayList;

    if-eqz p0, :cond_1

    .line 10
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    :cond_1
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$3;->onChanged(Ljava/lang/Boolean;)V

    return-void
.end method
