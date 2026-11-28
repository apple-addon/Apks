.class public final Lcom/apple/android/music/common/BaseActivityFragment$setDisplayOfflineBanner$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/BaseActivityFragment;->setDisplayOfflineBanner(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Landroidx/lifecycle/C;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/BaseActivityFragment$setDisplayOfflineBanner$1",
        "Landroidx/lifecycle/K;",
        "Landroidx/lifecycle/C;",
        "value",
        "",
        "onChanged",
        "(Landroidx/lifecycle/C;)V",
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
.field final synthetic $performAction:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/BaseActivityFragment;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment$setDisplayOfflineBanner$1;->this$0:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/BaseActivityFragment$setDisplayOfflineBanner$1;->$performAction:Loi/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Landroidx/lifecycle/C;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment$setDisplayOfflineBanner$1;->this$0:Lcom/apple/android/music/common/BaseActivityFragment;

    invoke-virtual {p1}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment$setDisplayOfflineBanner$1;->$performAction:Loi/a;

    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/lifecycle/C;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment$setDisplayOfflineBanner$1;->onChanged(Landroidx/lifecycle/C;)V

    return-void
.end method
