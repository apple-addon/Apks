.class Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$8;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$8;->this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 2

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$8;->this$0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 5
    :cond_0
    iget p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    const/16 v0, 0x1e

    if-eq p1, v0, :cond_2

    const/16 v0, 0x32

    if-eq p1, v0, :cond_1

    const/16 v0, 0x33

    if-eq p1, v0, :cond_1

    const/16 v0, 0x3c

    if-eq p1, v0, :cond_2

    const/16 v0, 0x3d

    if-eq p1, v0, :cond_2

    return-void

    .line 6
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    return-void

    .line 7
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->loadData()V

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$8;->onUpdate(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    return-void
.end method
