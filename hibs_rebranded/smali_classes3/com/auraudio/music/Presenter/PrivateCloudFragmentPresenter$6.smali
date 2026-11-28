.class Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/N0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkDropBoxLoginIn(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

.field final synthetic val$context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$6;->val$context:Landroid/content/Context;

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
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$300(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->setLoginSuccess(Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 13
    .line 14
    const-string v0, "tag-s dropbox login success"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$200(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Lt5/P$a;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Lt5/P$a;->M0()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onException(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$6;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 7
    .line 8
    const-string v0, "tag-s dropbox login exception"

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
