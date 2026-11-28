.class Lcom/auraudio/music/Presenter/PeqActivityPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getDataFromServer()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 0

    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lna/f;
        .end annotation
    .end param

    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$3;->onNext(Ljava/util/List;)V

    return-void
.end method

.method public onNext(Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)LK6/a;

    move-result-object v0

    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)LK6/a;

    move-result-object v0

    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)LK6/a;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0
    .param p1    # Loa/c;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    return-void
.end method
