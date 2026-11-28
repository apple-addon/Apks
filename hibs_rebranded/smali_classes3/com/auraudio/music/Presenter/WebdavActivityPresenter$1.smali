.class Lcom/auraudio/music/Presenter/WebdavActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb7/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->setView(Lt5/p0$a;Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/WebdavActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WebdavActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDelete(Le7/a;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onError(Le7/a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WebdavActivityPresenter;

    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Ljava/lang/Throwable;)V

    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WebdavActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Ljava/lang/Throwable;)V

    return-void
.end method

.method public onListFiles(Le7/a;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le7/a;",
            "Ljava/util/List<",
            "Le7/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onRequestEnd(Le7/a;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WebdavActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)Lt5/p0$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lt5/p0$a;->k()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onRequestStart(Le7/a;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WebdavActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)Lt5/p0$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lt5/p0$a;->l()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onUpload(Le7/a;Z)V
    .locals 0

    .line 1
    return-void
.end method
