.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "PlayModeObservableOnSubscribe"
.end annotation


# instance fields
.field mListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;->mListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;->mListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe$1;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe$1;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;Lja/D;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->setmLisener(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayModeChangedinterfance;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
