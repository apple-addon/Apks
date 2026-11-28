.class Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->onClickBatchModeButton()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callbackUpdateSelect(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lt5/O$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lt5/O$a;->updateUI()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public callbackUpdateUI(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lt5/O$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lt5/O$a;->updateUI()V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lt5/O$a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lcom/auraudio/music/tools/BatchModeTool;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const/16 v0, 0x8

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lt5/O$a;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Lt5/O$a;->j()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    :goto_1
    invoke-interface {p1, v0}, Lt5/O$a;->i(I)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
