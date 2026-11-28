.class Lcom/apple/android/music/library/fragments/LibraryFragment$16;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/music/library/model/LibraryState;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$16;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$16;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    sget-object v1, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    move-result v0

    if-nez v0, :cond_3

    .line 4
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    const/4 v1, 0x0

    if-ne v0, p1, :cond_1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$16;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 6
    new-instance p1, Ld9/e;

    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    invoke-direct {p1, v0}, Ld9/e;-><init>(Ld9/g;)V

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->b0:Landroidx/recyclerview/widget/p;

    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 9
    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/p;

    invoke-direct {v0, p1}, Landroidx/recyclerview/widget/p;-><init>(Landroidx/recyclerview/widget/p$d;)V

    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->b0:Landroidx/recyclerview/widget/p;

    .line 10
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->L1()V

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->showLibraryEdit()V

    return-void

    .line 13
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$16;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 14
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->b0:Landroidx/recyclerview/widget/p;

    if-eqz p1, :cond_2

    .line 15
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 16
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->L1()V

    .line 17
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->hideEditModeState()V

    return-void

    .line 18
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$16;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getPreviousLibraryStateObserved()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v0

    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    if-ne v0, v1, :cond_4

    if-eq v1, p1, :cond_4

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$16;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshHeaders()V

    :cond_4
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/library/model/LibraryState;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryFragment$16;->onChanged(Lcom/apple/android/music/library/model/LibraryState;)V

    return-void
.end method
