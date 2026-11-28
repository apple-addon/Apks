.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$observeChangesForNavigationFragment$1;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "LJ9/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$observeChangesForNavigationFragment$1",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "LJ9/a;",
        "payload",
        "",
        "onUpdate",
        "(LJ9/a;)V",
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
.field final synthetic this$0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(LJ9/a;)V
    .locals 1

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object p1

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->endSession()V

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object p1

    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setEndSessionTriggeredExternally(Z)V

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->onBackPressed()Z

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ9/a;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$observeChangesForNavigationFragment$1;->onUpdate(LJ9/a;)V

    return-void
.end method
