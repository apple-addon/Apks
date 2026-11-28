.class Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doDeleteConfigFromServer(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/smartplayer/user/Callback;)V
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

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

.field final synthetic val$config:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

.field final synthetic val$dataType:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/smartplayer/user/Callback;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$config:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$dataType:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->onSuccess(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onSuccess(Lorg/json/JSONObject;)V
    .locals 5

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$config:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "resultCode"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    const-string v1, "result"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 4
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 6
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$config:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    move-result p1

    const/4 v0, 0x1

    const/4 v1, 0x2

    if-eqz p1, :cond_5

    .line 8
    new-instance p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v2, v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    const v3, 0x7f1303fe

    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const-string v4, "_none_"

    invoke-direct {p1, v4, v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 9
    iget v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$dataType:I

    if-ne v2, v1, :cond_2

    .line 10
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v2

    invoke-virtual {v2, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    goto :goto_0

    :cond_2
    if-ne v2, v0, :cond_3

    .line 11
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v2

    invoke-virtual {v2, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    goto :goto_0

    :cond_3
    if-nez v2, :cond_4

    .line 12
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v2

    invoke-virtual {v2, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 13
    :cond_4
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v2, v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v2, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v2, v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v2, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 15
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$config:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object p1

    .line 16
    iget v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->val$dataType:I

    if-ne v2, v1, :cond_6

    .line 17
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    const-string v1, "KEY_PEQ"

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->clearServerDataId(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_6
    if-ne v2, v0, :cond_7

    .line 18
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    const-string v1, "KEY_MSEB"

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->clearServerDataId(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_7
    if-nez v2, :cond_8

    .line 19
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    const-string v1, "KEY_EQ"

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->clearServerDataId(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    :cond_8
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    return-void
.end method
