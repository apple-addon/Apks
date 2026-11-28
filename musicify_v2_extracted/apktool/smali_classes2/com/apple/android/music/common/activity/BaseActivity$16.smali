.class Lcom/apple/android/music/common/activity/BaseActivity$16;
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
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$16;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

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

    if-eqz p1, :cond_0

    .line 2
    sget v0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    invoke-interface {p1}, LJ9/a;->y()LJ9/a$c;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 3
    invoke-interface {p1}, LJ9/a;->release()V

    .line 4
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$16;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    iget-object p1, p1, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    const/16 v0, 0x20

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/viewmodel/b;->setAttributeValue(ILjava/lang/Object;)V

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$16;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/common/activity/BaseActivity;->K0(ILjava/lang/Object;)V

    .line 6
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    move-result-object p1

    iput-object v1, p1, Lcom/apple/android/music/AppleMusicApplication;->H:LJ9/a;

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$16;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_0
    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ9/a;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity$16;->onUpdate(LJ9/a;)V

    return-void
.end method
