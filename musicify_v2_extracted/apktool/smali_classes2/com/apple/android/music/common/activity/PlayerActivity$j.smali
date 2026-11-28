.class public final Lcom/apple/android/music/common/activity/PlayerActivity$j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/PlayerActivity;->onActivityResult(IILandroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# virtual methods
.method public final onDestroy(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onResume(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->showPendingDialogs()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
