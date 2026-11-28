.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayModeChangedinterfance;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;->subscribe(Lja/D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;

.field final synthetic val$e:Lja/D;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;Lja/D;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe$1;->val$e:Lja/D;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public verifyPlayModel(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;->mListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe$1;->val$e:Lja/D;

    .line 8
    .line 9
    invoke-interface {v0}, Lja/D;->isDisposed()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe$1;->val$e:Lja/D;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
