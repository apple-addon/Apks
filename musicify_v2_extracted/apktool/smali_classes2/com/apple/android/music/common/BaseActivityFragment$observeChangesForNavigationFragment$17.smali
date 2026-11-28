.class public final Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$17;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "com/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$17",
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
.field final synthetic this$0:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$17;->this$0:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$17;->onUpdate(Ljava/lang/String;)V

    return-void
.end method

.method public onUpdate(Ljava/lang/String;)V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$17;->this$0:Lcom/apple/android/music/common/BaseActivityFragment;

    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlayerLevelAttributesReaderInterface()Lcom/apple/android/music/viewmodel/a;

    move-result-object v0

    if-eqz v0, :cond_0

    const/16 v1, 0x27

    .line 3
    const-class v2, Ljava/lang/Long;

    .line 4
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$17;->this$0:Lcom/apple/android/music/common/BaseActivityFragment;

    const-string v1, "null cannot be cast to non-null type kotlin.Long"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    invoke-virtual {p0, p1, v0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->updatePlaybackTrack(Ljava/lang/String;J)V

    return-void
.end method
