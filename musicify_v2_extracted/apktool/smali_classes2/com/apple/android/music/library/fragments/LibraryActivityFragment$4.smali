.class Lcom/apple/android/music/library/fragments/LibraryActivityFragment$4;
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
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$4;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Ljava/lang/Boolean;)V
    .locals 1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$4;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    sget v0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->j:I

    if-nez p1, :cond_0

    const/4 p1, 0x0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setDownloadedMusicMode(Z)V

    return-void

    :cond_0
    const/4 p1, 0x1

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setDownloadedMusicMode(Z)V

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$4;->onUpdate(Ljava/lang/Boolean;)V

    return-void
.end method
