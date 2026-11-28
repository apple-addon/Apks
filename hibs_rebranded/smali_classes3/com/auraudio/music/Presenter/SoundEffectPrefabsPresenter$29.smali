.class Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doSaveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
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
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

.field final synthetic val$sourceDataItem:Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

.field final synthetic val$type:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->val$sourceDataItem:Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->val$type:Ljava/lang/String;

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
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 11
    .line 12
    iget-object v2, v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 13
    .line 14
    const v3, 0x7f1301d0

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->onSuccess(Ljava/lang/String;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 3

    .line 2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v1, v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    const v2, 0x7f1301d1

    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 3
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v1

    const-class v2, Lcom/auraudio/music/soundeffect/ServerConfigSave;

    invoke-virtual {v1, p1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigSave;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 4
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigSave;->getList()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigSave;->getList()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigSave;->getList()Ljava/util/List;

    move-result-object p1

    const/4 v1, 0x0

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigSave$ConfigItem;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigSave$ConfigItem;->getId()Ljava/lang/Long;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ""

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->val$sourceDataItem:Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setServerDataId(Ljava/lang/String;)V

    .line 9
    const-string p1, "peq"

    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->val$type:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 10
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object p1

    const-string v0, "KEY_PEQ"

    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->val$sourceDataItem:Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->updateDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)Z

    goto :goto_1

    .line 11
    :cond_1
    const-string p1, "mseb"

    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->val$type:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 12
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object p1

    const-string v0, "KEY_MSEB"

    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->val$sourceDataItem:Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->updateDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)Z

    goto :goto_1

    .line 13
    :cond_2
    const-string p1, "eq"

    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->val$type:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 14
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object p1

    const-string v0, "KEY_EQ"

    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->val$sourceDataItem:Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->updateDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)Z

    .line 15
    :cond_3
    :goto_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    move-result-object p1

    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v1, v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    move-result v1

    invoke-static {v1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->convertDataType(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->clearCachedConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)V

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    return-void
.end method
