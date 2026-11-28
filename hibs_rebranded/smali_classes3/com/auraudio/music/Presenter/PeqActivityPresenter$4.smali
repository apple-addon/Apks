.class Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getConfigsOnServer()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

.field final synthetic val$configOnServerDataList:Ljava/util/List;

.field final synthetic val$countDownLatch:Ljava/util/concurrent/CountDownLatch;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;->val$configOnServerDataList:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;->val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;->onSuccess(Ljava/lang/String;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 7

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/soundeffect/ServerConfigList;

    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigList;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigList;->getList()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;->val$configOnServerDataList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigList;->getList()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;->getList()Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;->getList()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 9
    new-instance v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getId()Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ""

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getTitle()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    invoke-direct {v3, v4, v5, v6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    const/4 v4, 0x1

    .line 10
    invoke-virtual {v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerConfig(Z)V

    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getConfigInfo()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setConfigData(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v3, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerConfigData(Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;)V

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;->val$configOnServerDataList:Ljava/util/List;

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 14
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v0

    .line 15
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    move-result-object v1

    const-string v2, "peq"

    invoke-virtual {v1, v0, v2, p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->cacheConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;Lcom/auraudio/music/soundeffect/ServerConfigList;)V

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$4;->val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method
