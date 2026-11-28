.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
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

.field final synthetic val$aritist:Ljava/lang/String;

.field final synthetic val$length:I

.field final synthetic val$musicName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->val$musicName:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->val$aritist:Ljava/lang/String;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->val$length:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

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
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {p1}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeRoonTime(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lt5/l$a;->O(Ljava/lang/String;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->val$musicName:Ljava/lang/String;

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->val$aritist:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f130737

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->val$aritist:Ljava/lang/String;

    .line 6
    :goto_0
    invoke-interface {p1, v0, v1}, Lt5/l$a;->k1(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    iget v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->val$length:I

    invoke-interface {p1, v0}, Lt5/l$a;->c0(I)V

    :cond_1
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->onNext(Ljava/lang/Integer;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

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
