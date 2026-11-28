.class Lcom/apple/android/music/common/activity/TopNavigationActivity$5;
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
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$5;->this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;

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
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$5;->this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const/16 v0, 0x2e

    invoke-interface {p0, v0, p1}, Lcom/apple/android/music/viewmodel/b;->setAttributeValue(ILjava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity$5;->onUpdate(Ljava/lang/Boolean;)V

    return-void
.end method
