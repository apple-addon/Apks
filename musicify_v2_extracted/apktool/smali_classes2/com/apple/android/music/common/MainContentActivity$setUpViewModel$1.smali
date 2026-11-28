.class public final Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$1;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/MainContentActivity;->L0()V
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
        "com/apple/android/music/common/MainContentActivity$setUpViewModel$1",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "LJ9/a;",
        "session",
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
.field final synthetic this$0:Lcom/apple/android/music/common/MainContentActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainContentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$1;->this$0:Lcom/apple/android/music/common/MainContentActivity;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(LJ9/a;)V
    .locals 1

    iget-object p0, p0, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$1;->this$0:Lcom/apple/android/music/common/MainContentActivity;

    .line 2
    sget-object v0, Lcom/apple/android/music/common/MainContentActivity;->v1:[Ljava/lang/Integer;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p1, :cond_0

    .line 4
    invoke-interface {p1}, LJ9/a;->sessionLiveData()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1}, LJ9/a;->sessionLiveData()Landroidx/lifecycle/MutableLiveData;

    move-result-object p1

    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->O0:Landroidx/lifecycle/K;

    invoke-virtual {p1, p0, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ9/a;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$1;->onUpdate(LJ9/a;)V

    return-void
.end method
