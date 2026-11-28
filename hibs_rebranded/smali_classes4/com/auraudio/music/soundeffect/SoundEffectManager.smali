.class public Lcom/auraudio/music/soundeffect/SoundEffectManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/soundeffect/SoundEffectManager$InstanceHolder;
    }
.end annotation


# instance fields
.field private final gson:Lcom/google/gson/Gson;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/google/gson/Gson;

    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/soundeffect/SoundEffectManager;->gson:Lcom/google/gson/Gson;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/soundeffect/SoundEffectManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager$InstanceHolder;->access$100()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getSoundEffectConfigFromSharedPreference(Ljava/lang/String;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, ""

    .line 10
    .line 11
    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/SoundEffectManager;->gson:Lcom/google/gson/Gson;

    .line 24
    .line 25
    const-class v2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 26
    .line 27
    invoke-virtual {v0, p1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    return-object p1

    .line 34
    :catch_0
    move-exception p1

    .line 35
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    return-object v1
.end method

.method private toJsonString(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/SoundEffectManager;->gson:Lcom/google/gson/Gson;

    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private toJsonString(Ljava/util/List;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/SoundEffectManager;->gson:Lcom/google/gson/Gson;

    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public cacheSystemPrefabs(Ljava/lang/String;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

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
    const-string v2, "systemPrefabs_"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {p0, p2}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->toJsonString(Ljava/util/List;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public getCachedSystemPrefabs(Ljava/lang/String;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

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
    const-string v2, "systemPrefabs_"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, ""

    .line 27
    .line 28
    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/4 v1, 0x0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/SoundEffectManager;->gson:Lcom/google/gson/Gson;

    .line 41
    .line 42
    new-instance v2, Lcom/auraudio/music/soundeffect/SoundEffectManager$1;

    .line 43
    .line 44
    invoke-direct {v2, p0}, Lcom/auraudio/music/soundeffect/SoundEffectManager$1;-><init>(Lcom/auraudio/music/soundeffect/SoundEffectManager;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0, p1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    return-object p1

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    return-object v1
.end method

.method public getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;
    .locals 1

    .line 1
    const-string v0, "sound_effect_eq"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSoundEffectConfigFromSharedPreference(Ljava/lang/String;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;
    .locals 1

    .line 1
    const-string v0, "sound_effect_mseb"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSoundEffectConfigFromSharedPreference(Ljava/lang/String;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;
    .locals 1

    .line 1
    const-string v0, "sound_effect_peq"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSoundEffectConfigFromSharedPreference(Ljava/lang/String;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->toJsonString(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "sound_effect_eq"

    .line 14
    .line 15
    invoke-virtual {v0, v2, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->toJsonString(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "sound_effect_mseb"

    .line 14
    .line 15
    invoke-virtual {v0, v2, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->toJsonString(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "sound_effect_peq"

    .line 14
    .line 15
    invoke-virtual {v0, v2, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
