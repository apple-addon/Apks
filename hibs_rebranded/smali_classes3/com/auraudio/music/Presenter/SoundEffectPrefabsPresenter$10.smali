.class Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->deleteEqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

.field final synthetic val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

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
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 8
    .line 9
    const v1, 0x7f1301e8

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->onSuccess(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onSuccess(Lorg/json/JSONObject;)V
    .locals 3

    .line 2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v0

    const-string v1, "KEY_EQ"

    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager;->deleteData(Ljava/lang/String;Ljava/lang/String;)Z

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    new-instance p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    const v1, 0x7f1303fe

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const-string v2, "_none_"

    invoke-direct {p1, v2, v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 5
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->access$000(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 10
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    move-result-object p1

    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v0

    const-string v1, "eq"

    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->clearCachedConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)V

    .line 11
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method
