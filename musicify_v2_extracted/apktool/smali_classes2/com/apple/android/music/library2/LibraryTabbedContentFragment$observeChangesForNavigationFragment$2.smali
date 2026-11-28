.class public final Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "",
        "onUpdate",
        "",
        "isChecked",
        "(Ljava/lang/Boolean;)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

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
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    sget v1, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v0

    .line 4
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    if-eq v0, v1, :cond_1

    .line 5
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    move-result v0

    if-nez v0, :cond_0

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setDownloadedMusicMode(Z)V

    return-void

    .line 8
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setDownloadedMusicMode(Z)V

    :cond_1
    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;->onUpdate(Ljava/lang/Boolean;)V

    return-void
.end method
