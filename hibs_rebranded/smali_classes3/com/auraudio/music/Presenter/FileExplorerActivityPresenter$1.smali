.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->onClickBatchModeButton()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mView:Lt5/v$a;

    .line 4
    .line 5
    invoke-interface {p1}, Lt5/v$a;->updateUI()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public callbackUpdateUI(I)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-eq p1, v1, :cond_0

    .line 6
    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mView:Lt5/v$a;

    .line 13
    .line 14
    invoke-interface {p1}, Lt5/v$a;->updateUI()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eq p1, v0, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->refresh()V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mView:Lt5/v$a;

    .line 34
    .line 35
    invoke-interface {p1}, Lt5/v$a;->updateUI()V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 39
    .line 40
    iget-object v0, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mView:Lt5/v$a;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)Lcom/auraudio/music/tools/BatchModeTool;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    const/16 p1, 0x8

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 56
    .line 57
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mView:Lt5/v$a;

    .line 58
    .line 59
    invoke-interface {p1}, Lt5/v$a;->j()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    :goto_1
    invoke-interface {v0, p1}, Lt5/v$a;->i(I)V

    .line 64
    .line 65
    .line 66
    return-void
.end method
