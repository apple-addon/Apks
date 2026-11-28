.class Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/music/common/T0<",
        "Lf9/b;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/common/T0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/T0<",
            "Lf9/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 2
    move-object v1, p1

    check-cast v1, Lf9/b;

    .line 3
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->l0:Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result p1

    const/16 v0, 0x8

    if-eq p1, v0, :cond_0

    .line 4
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->l0:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    .line 6
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFastScrollerEnabled()Z

    move-result p1

    const/4 v2, 0x1

    if-eqz p1, :cond_3

    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    invoke-virtual {p1}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 8
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 9
    iget-object v3, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 10
    iget-object v4, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    invoke-virtual {v3, v4}, Lcom/apple/android/music/library/FastScroller;->setRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    iget-object v3, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    iget-object v4, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 12
    new-instance v5, Lcom/apple/android/music/library/FastScroller$d;

    invoke-direct {v5, v4, v3}, Lcom/apple/android/music/library/FastScroller$d;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/library/FastScroller;)V

    .line 13
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v4

    if-eqz v4, :cond_2

    .line 14
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v4

    .line 15
    iput v4, v5, Lcom/apple/android/music/library/FastScroller$d;->c:I

    .line 16
    :cond_2
    invoke-virtual {v3, v5}, Lcom/apple/android/music/library/FastScroller;->setScrollListener(Lcom/apple/android/music/library/FastScroller$d;)V

    .line 17
    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 18
    iput-boolean v0, p1, Lcom/apple/android/music/library/FastScroller;->x:Z

    .line 19
    invoke-virtual {p1, v2}, Landroid/view/View;->setActivated(Z)V

    .line 20
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    invoke-virtual {p1, v1}, Lcom/apple/android/music/library/FastScroller;->setDataSource(Lf9/b;)V

    .line 21
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object v3, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 22
    iput-boolean v0, v3, Lcom/apple/android/music/library/FastScroller;->x:Z

    .line 23
    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    invoke-virtual {v3}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    move-result-object v3

    invoke-virtual {p1, v3}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    goto :goto_0

    .line 24
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 25
    iput-boolean v2, p1, Lcom/apple/android/music/library/FastScroller;->x:Z

    .line 26
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object v3, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Q:LIa/f;

    .line 27
    iput-object v1, v3, LIa/f;->a:LZ6/f;

    .line 28
    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    invoke-virtual {p1, v1}, Lh9/c;->A0(Lf9/b;)V

    .line 29
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddItemToPlaylistMode()Z

    move-result p1

    if-eqz p1, :cond_5

    .line 30
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 31
    iget-object v3, v1, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    if-eqz v3, :cond_4

    move v0, v2

    .line 32
    :cond_4
    iput-boolean v0, p1, Lh9/c;->a0:Z

    .line 33
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    move-result p1

    if-eqz p1, :cond_9

    .line 34
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 35
    iget-object p1, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    move-result p1

    const/4 v2, 0x6

    if-eq p1, v2, :cond_8

    const/16 v2, 0x1a

    if-eq p1, v2, :cond_7

    const/16 v2, 0x21

    if-eq p1, v2, :cond_6

    .line 36
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->P1(ILf9/b;)V

    goto :goto_1

    .line 37
    :cond_6
    iget-object p1, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    iget-object p1, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPidToDetail()J

    move-result-wide v2

    iget-object p1, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySearchAdamId()Ljava/lang/String;

    move-result-object v4

    const/16 v5, 0x1a

    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Q1(Lf9/b;JLjava/lang/String;I)V

    goto :goto_1

    .line 38
    :cond_7
    iget-object p1, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    iget-object p1, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPidToDetail()J

    move-result-wide v2

    iget-object p1, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySearchAdamId()Ljava/lang/String;

    move-result-object v4

    const/16 v5, 0x1b

    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Q1(Lf9/b;JLjava/lang/String;I)V

    goto :goto_1

    .line 39
    :cond_8
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->P1(ILf9/b;)V

    goto :goto_1

    .line 40
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object v0, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    move-result v0

    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object v2, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->W:Lcom/apple/android/music/common/x;

    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->R1(ILf9/b;)V

    .line 41
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPreviousDataSource()Lf9/b;

    move-result-object p0

    if-eqz p0, :cond_a

    .line 42
    invoke-virtual {p0}, Lf9/b;->release()V

    :cond_a
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 43
    check-cast p1, Lcom/apple/android/music/common/T0;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;->onChanged(Lcom/apple/android/music/common/T0;)V

    return-void
.end method
