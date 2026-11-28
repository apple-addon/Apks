.class Lcom/apple/android/music/common/activity/BaseActivity$5;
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
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$5;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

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
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity$5;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->U0(Z)V

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$5;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->s0:Landroid/view/View;

    if-nez p1, :cond_0

    return-void

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/16 v1, 0x1c

    const-class v2, Ljava/lang/Boolean;

    invoke-interface {p1, v1, v2, v0}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->s0:Landroid/view/View;

    const/16 p1, 0x8

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void

    .line 7
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->s0:Landroid/view/View;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity$5;->onUpdate(Ljava/lang/Boolean;)V

    return-void
.end method
