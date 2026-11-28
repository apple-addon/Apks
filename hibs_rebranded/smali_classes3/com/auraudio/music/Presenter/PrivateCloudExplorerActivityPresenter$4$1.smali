.class Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;->onChangedError(Ljava/lang/Throwable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4$1;->this$1:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4$1;->this$1:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f130360

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
