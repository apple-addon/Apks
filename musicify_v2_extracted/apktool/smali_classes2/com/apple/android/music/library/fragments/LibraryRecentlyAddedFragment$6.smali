.class Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$6;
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
        "Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b<",
        "Lf9/b;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$6;->this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b<",
            "Lf9/b;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p1, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b;->b:Lf9/b;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$6;->this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 4
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->H:Li9/c;

    .line 5
    iput-object v0, v1, Lcom/apple/android/music/common/x;->b:Lcom/apple/android/music/L1;

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v2

    .line 7
    iput-object v2, v1, Lh9/d;->U:Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    invoke-virtual {v1, v0}, LZ6/d;->A(LZ6/f;)V

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->V:Lf8/a;

    iget-boolean p1, p1, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b;->a:Z

    invoke-virtual {v1, v0, p1}, Lf8/a;->g(LZ6/f;Z)V

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 11
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getPlaylistSessionId()I

    move-result v0

    .line 12
    iput v0, p1, Lh9/d;->T:I

    .line 13
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getPlaylistTrackCount()I

    move-result p0

    .line 14
    iput p0, p1, Lcom/apple/android/music/common/r;->c:I

    :cond_0
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$6;->onChanged(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b;)V

    return-void
.end method
