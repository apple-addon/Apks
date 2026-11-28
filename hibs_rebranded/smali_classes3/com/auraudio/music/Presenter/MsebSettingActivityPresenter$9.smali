.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->downloadeMsebData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lokhttp3/ResponseBody;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

.field final synthetic val$isAddToList:Z

.field final synthetic val$msebInfo:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

.field final synthetic val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;ZLcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$msebInfo:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$isAddToList:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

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
    .locals 0

    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 4
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importServerDataToLocal(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lorg/json/JSONObject;

    .line 19
    .line 20
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string p1, "name"

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "mseb_data_is_checked"

    .line 34
    .line 35
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 36
    .line 37
    iget-object v2, v2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 38
    .line 39
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 49
    .line 50
    invoke-interface {v0, p1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    const/4 v3, 0x1

    .line 72
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catch_0
    move-exception p1

    .line 80
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    :goto_0
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->onNext(Lokhttp3/ResponseBody;)V

    return-void
.end method

.method public onNext(Lokhttp3/ResponseBody;)V
    .locals 4
    .param p1    # Lokhttp3/ResponseBody;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$msebInfo:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getShowName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importServerDataToLocal(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 5
    const-string p1, "name"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$msebInfo:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getShowName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$msebInfo:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getShowName()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_1

    .line 8
    :cond_0
    :goto_0
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$isAddToList:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Ljava/lang/String;)V

    .line 9
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    const-string v1, "mseb_data_is_checked"

    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    iget-object v2, v2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    invoke-interface {v0, p1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    if-eqz p1, :cond_2

    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {p1, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_3

    .line 12
    :goto_1
    :try_start_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_3

    .line 13
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_2
    :goto_3
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0
    .param p1    # Loa/c;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    return-void
.end method
