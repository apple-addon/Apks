.class Lcom/apple/android/music/common/activity/TopNavigationActivity$6;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/TopNavigationActivity;->L0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Landroid/os/Bundle;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$6;->this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Landroid/os/Bundle;)V
    .locals 1

    .line 2
    sget-boolean v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1:Z

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$6;->this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    const/16 v0, 0x50

    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/os/Bundle;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity$6;->onUpdate(Landroid/os/Bundle;)V

    return-void
.end method
