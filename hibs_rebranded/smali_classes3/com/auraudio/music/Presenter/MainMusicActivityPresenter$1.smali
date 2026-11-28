.class Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->getView(Lt5/F$a;Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/smartplayer/user/HibyUser;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

.field final synthetic val$activity:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$1;->val$activity:Landroid/app/Activity;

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
    .locals 1

    .line 1
    sget-object p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "tag-l loginByCache Auto login failed"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 3

    .line 2
    sget-object v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "tag-l loginByCache Auto login success, usr="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", token="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    invoke-static {}, LV4/a;->o()LV4/a;

    move-result-object v0

    invoke-virtual {v0}, LV4/a;->n()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-static {}, LV4/a;->o()LV4/a;

    move-result-object v0

    invoke-virtual {v0}, LV4/a;->r()V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$1;->val$activity:Landroid/app/Activity;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$1;->onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    return-void
.end method
