.class Lcom/apple/android/music/common/activity/BaseActivity$11;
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
        "Lkc/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$11;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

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
    check-cast p1, Lkc/b;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity$11;->onUpdate(Lkc/b;)V

    return-void
.end method

.method public onUpdate(Lkc/b;)V
    .locals 1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$11;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 3
    iget-object v0, p1, Lkc/b;->b:Landroid/content/Intent;

    .line 4
    iget p1, p1, Lkc/b;->a:I

    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    return-void
.end method
