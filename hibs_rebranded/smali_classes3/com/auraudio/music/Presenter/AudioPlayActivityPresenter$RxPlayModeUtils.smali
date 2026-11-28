.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RxPlayModeUtils"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static addPlayModeControl(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;",
            ")",
            "Lja/B<",
            "Lcom/auraudio/music/smartplayer/meta/PlayMode;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils;->checkisNull(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils$PlayModeObservableOnSubscribe;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static checkisNull(Ljava/lang/Object;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 5
    .line 6
    const-string v0, "RxUtils scroolConrol can not be Null"

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw p0
.end method
