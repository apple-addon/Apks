.class Lcom/apple/android/music/library/fragments/LibraryActivityFragment$6;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$6;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V
    .locals 2

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$6;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 4
    sget-object v1, LQb/a;->a:LQb/a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LQb/a;->h()Z

    move-result v1

    if-eq v0, v1, :cond_0

    .line 5
    invoke-static {}, LQb/a;->h()Z

    move-result v0

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 8
    :cond_0
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    if-ne p1, v0, :cond_1

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->s1()V

    :cond_1
    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$6;->onUpdate(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    return-void
.end method
