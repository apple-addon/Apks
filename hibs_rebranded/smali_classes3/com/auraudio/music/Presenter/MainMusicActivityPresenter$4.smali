.class Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->checkMmqState(Lcom/android/billingclient/api/Purchase;Lcom/auraudio/music/smartplayer/user/HibyUser;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

.field final synthetic val$hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$4;->val$hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Boolean;)V
    .locals 1

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$4;->val$hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateMmqStatus(Lcom/auraudio/music/smartplayer/user/Callback;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$4;->onSuccess(Ljava/lang/Boolean;)V

    return-void
.end method
