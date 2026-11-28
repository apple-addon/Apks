.class public final Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$1;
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
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "com/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$1",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "",
        "onUpdate",
        "",
        "payload",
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
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 v0, 0x1

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {p1, v1, v0, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->commitChangesToLibrarySections$default(Lcom/apple/android/music/library2/LibraryViewModel;Ljava/util/List;ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 27
    .line 28
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->f()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method
