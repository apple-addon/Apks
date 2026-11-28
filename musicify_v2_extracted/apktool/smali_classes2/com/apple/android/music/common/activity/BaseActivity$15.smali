.class Lcom/apple/android/music/common/activity/BaseActivity$15;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/BaseActivity;->L0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "LJ9/a;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$15;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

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
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity$15;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    iget-object v0, v0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    const/16 v1, 0x20

    invoke-interface {v0, v1, p1}, Lcom/apple/android/music/viewmodel/b;->setAttributeValue(ILjava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity$15;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-virtual {v0, v1, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->K0(ILjava/lang/Object;)V

    .line 4
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    move-result-object v0

    iput-object p1, v0, Lcom/apple/android/music/AppleMusicApplication;->H:LJ9/a;

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$15;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p1, :cond_0

    .line 6
    invoke-interface {p1}, LJ9/a;->sessionLiveData()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 7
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

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity$15;->onUpdate(LJ9/a;)V

    return-void
.end method
