.class Lcom/apple/android/music/common/activity/BaseActivity$17;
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


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$17;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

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
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$17;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 10
    .line 11
    const/16 v0, 0x20

    .line 12
    .line 13
    const-class v1, LJ9/a;

    .line 14
    .line 15
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, LJ9/a;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-interface {p1}, LJ9/a;->a()V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$17;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/BaseActivity;->C0()V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$17;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    invoke-static {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->u0(Lcom/apple/android/music/common/activity/BaseActivity;Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
