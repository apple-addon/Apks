.class Lcom/apple/android/music/common/activity/TopNavigationActivity$3;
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


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$3;->this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    sget-boolean p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1:Z

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$3;->this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-virtual {p0, p1, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->d1(ZZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
