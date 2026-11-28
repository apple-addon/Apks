.class public Lcom/auraudio/music/soundeffect/ServerConfigManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/soundeffect/ServerConfigManager$InstanceHolder;,
        Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;,
        Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;,
        Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;,
        Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;
    }
.end annotation


# instance fields
.field private userConfigs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/soundeffect/ServerConfigList;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager;->userConfigs:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method private getConfigCacheKey(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, "_"

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public static getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager$InstanceHolder;->access$000()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public cacheConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;Lcom/auraudio/music/soundeffect/ServerConfigList;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager;->userConfigs:Ljava/util/Map;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigCacheKey(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    new-instance v0, Lcom/google/gson/Gson;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v2, "cacheConfigs_user_"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigCacheKey(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {v0, p1, p3, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    return-void
.end method

.method public clearCachedConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager;->userConfigs:Ljava/util/Map;

    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigCacheKey(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "cacheConfigs_user_"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigCacheKey(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string p2, ""

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public getCachedConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/ServerConfigList;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager;->userConfigs:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager;->userConfigs:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigList;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "cacheConfigs_user_"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigCacheKey(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    const-string v1, ""

    .line 48
    .line 49
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    const/4 v0, 0x0

    .line 58
    if-eqz p2, :cond_1

    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_1
    :try_start_0
    new-instance p2, Lcom/google/gson/Gson;

    .line 62
    .line 63
    invoke-direct {p2}, Lcom/google/gson/Gson;-><init>()V

    .line 64
    .line 65
    .line 66
    const-class v1, Lcom/auraudio/music/soundeffect/ServerConfigList;

    .line 67
    .line 68
    invoke-virtual {p2, p1, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigList;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    return-object p1

    .line 75
    :catch_0
    move-exception p1

    .line 76
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    return-object v0
.end method

.method public getConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v1, v2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$102(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/Long;)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    invoke-static {v1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$202(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-static {v1, p3}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$302(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-static {v1, p4}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$402(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-static {v1, p5}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$502(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    invoke-static {v1, v2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$602(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getId()Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {v1, p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$102(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/Long;)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {v1, p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$602(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    goto/16 :goto_2

    .line 55
    .line 56
    :cond_0
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-nez p2, :cond_1

    .line 65
    .line 66
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-static {p2}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-static {v1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$102(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/Long;)Ljava/lang/Long;

    .line 75
    .line 76
    .line 77
    :cond_1
    const-string p2, "peq"

    .line 78
    .line 79
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    if-eqz p2, :cond_2

    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    new-instance p3, Lcom/auraudio/music/soundeffect/ServerConfigManager$2;

    .line 94
    .line 95
    invoke-direct {p3, p0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$2;-><init>(Lcom/auraudio/music/soundeffect/ServerConfigManager;)V

    .line 96
    .line 97
    .line 98
    const-string p4, "KEY_PEQ"

    .line 99
    .line 100
    invoke-virtual {p1, p4, p2, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 105
    .line 106
    if-eqz p1, :cond_6

    .line 107
    .line 108
    new-instance p2, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    .line 109
    .line 110
    invoke-direct {p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;-><init>()V

    .line 111
    .line 112
    .line 113
    iget-object p3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 114
    .line 115
    invoke-static {p2, p3}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->access$702(Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;Ljava/util/List;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    iget-wide p3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 119
    .line 120
    invoke-static {p2, p3, p4}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->access$802(Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;D)D

    .line 121
    .line 122
    .line 123
    invoke-static {v1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$602(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    goto/16 :goto_2

    .line 127
    .line 128
    :cond_2
    const-string p2, "eq"

    .line 129
    .line 130
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result p2

    .line 134
    if-eqz p2, :cond_4

    .line 135
    .line 136
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    const-string p2, "KEY_EQ"

    .line 141
    .line 142
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p3

    .line 146
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginData(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    if-eqz p1, :cond_6

    .line 151
    .line 152
    new-instance p2, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;

    .line 153
    .line 154
    invoke-direct {p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    instance-of p3, p3, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 162
    .line 163
    if-nez p3, :cond_3

    .line 164
    .line 165
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 170
    .line 171
    .line 172
    move-result-object p4

    .line 173
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;->getValue()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p4, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    const-class p4, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 182
    .line 183
    invoke-virtual {p3, p1, p4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 188
    .line 189
    move-object v2, p1

    .line 190
    goto :goto_0

    .line 191
    :catch_0
    move-exception p1

    .line 192
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 193
    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;->getValue()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    move-object v2, p1

    .line 201
    check-cast v2, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 202
    .line 203
    :goto_0
    if-eqz v2, :cond_6

    .line 204
    .line 205
    iget-object p1, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 206
    .line 207
    invoke-virtual {p2, p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;->setValue([F)V

    .line 208
    .line 209
    .line 210
    invoke-static {v1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$602(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_4
    const-string p2, "mseb"

    .line 215
    .line 216
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_6

    .line 221
    .line 222
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    const-string p2, "KEY_MSEB"

    .line 227
    .line 228
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p3

    .line 232
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginData(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    if-eqz p1, :cond_6

    .line 237
    .line 238
    new-instance p2, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 239
    .line 240
    invoke-direct {p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;->getValue()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p3

    .line 247
    instance-of p3, p3, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 248
    .line 249
    if-nez p3, :cond_5

    .line 250
    .line 251
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 252
    .line 253
    .line 254
    move-result-object p3

    .line 255
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 256
    .line 257
    .line 258
    move-result-object p4

    .line 259
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;->getValue()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    invoke-virtual {p4, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    const-class p4, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 268
    .line 269
    invoke-virtual {p3, p1, p4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 274
    .line 275
    move-object v2, p1

    .line 276
    goto :goto_1

    .line 277
    :catch_1
    move-exception p1

    .line 278
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 279
    .line 280
    .line 281
    goto :goto_1

    .line 282
    :cond_5
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;->getValue()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    move-object v2, p1

    .line 287
    check-cast v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 288
    .line 289
    :goto_1
    if-eqz v2, :cond_6

    .line 290
    .line 291
    iget-object p1, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 292
    .line 293
    invoke-virtual {p2, p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->setDatalist(Ljava/util/List;)V

    .line 294
    .line 295
    .line 296
    iget p1, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 297
    .line 298
    invoke-virtual {p2, p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->setRange(I)V

    .line 299
    .line 300
    .line 301
    invoke-static {v1, p2}, Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;->access$602(Lcom/auraudio/music/soundeffect/ServerConfigManager$PluginConfigItem;Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    :cond_6
    :goto_2
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    return-object v0
.end method

.method public savePluginConfigToServer(Ljava/lang/String;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const p3, 0x7f130534

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v0, v1, p1, v2, p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->savePluginConfig(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance p2, Lcom/auraudio/music/soundeffect/ServerConfigManager$1;

    .line 74
    .line 75
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/soundeffect/ServerConfigManager$1;-><init>(Lcom/auraudio/music/soundeffect/ServerConfigManager;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
