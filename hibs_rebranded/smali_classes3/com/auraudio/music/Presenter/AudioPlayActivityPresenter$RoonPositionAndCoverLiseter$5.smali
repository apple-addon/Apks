.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->updataStreamFomatInfomation(Ljava/lang/String;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

.field final synthetic val$bits:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;->val$bits:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->cancel()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->cancel()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onNext(Ljava/lang/Integer;)V
    .locals 2

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    if-eqz p1, :cond_1

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    iget v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;->val$bits:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-interface {p1, v1}, Lt5/l$a;->M(Z)V

    :cond_1
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;->onNext(Ljava/lang/Integer;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 10
    .line 11
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$102(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Loa/c;)Loa/c;

    .line 12
    .line 13
    .line 14
    return-void
.end method
