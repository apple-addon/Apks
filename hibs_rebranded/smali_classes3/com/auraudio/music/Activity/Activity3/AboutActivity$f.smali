.class public Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/AboutActivity;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/AboutActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/AboutActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/AboutActivity;

    .line 2
    .line 3
    const v1, 0x7f13023d

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/AboutActivity;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->showUpdateVersionDialog(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/AboutActivity;

    .line 2
    .line 3
    const v0, 0x7f13046b

    .line 4
    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/AboutActivity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->L3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)Lq/rorbin/badgeview/QBadgeView;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/AboutActivity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->L3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)Lq/rorbin/badgeview/QBadgeView;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/16 v0, 0x8

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;->a(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
