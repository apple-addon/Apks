.class Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$7;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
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
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$7;->this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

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
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$7;->this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getPriorLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v0

    if-eq v0, p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$7;->this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    invoke-virtual {v0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->setPriorLibraryState(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$7;->this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->loadData()V

    :cond_0
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/library/model/LibraryState;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$7;->onChanged(Lcom/apple/android/music/library/model/LibraryState;)V

    return-void
.end method
