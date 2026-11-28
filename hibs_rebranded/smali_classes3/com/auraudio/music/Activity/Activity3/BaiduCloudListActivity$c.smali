.class public Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/N0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->A3(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$c;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 0

    return-void
.end method

.method public onComplete(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$c;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->setLoginSuccess(Landroid/os/Bundle;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 9
    .line 10
    const-string v0, "tag-n bcs login success"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->z3(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, ""

    .line 28
    .line 29
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onServerAdded(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onException(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$c;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f130457

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
