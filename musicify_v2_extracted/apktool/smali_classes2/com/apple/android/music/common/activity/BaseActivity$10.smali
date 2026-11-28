.class Lcom/apple/android/music/common/activity/BaseActivity$10;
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
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$10;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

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

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity$10;->onUpdate(Ljava/lang/String;)V

    return-void
.end method

.method public onUpdate(Ljava/lang/String;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$10;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->q0:Lt8/e;

    invoke-virtual {p0, p1}, Lt8/e;->d(Ljava/lang/String;)V

    return-void
.end method
