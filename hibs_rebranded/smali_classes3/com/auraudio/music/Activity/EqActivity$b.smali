.class public Lcom/auraudio/music/Activity/EqActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/EqActivity;->K4()Ljava/util/List;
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
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Ljava/util/concurrent/CountDownLatch;

.field public final synthetic c:Lcom/auraudio/music/Activity/EqActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/EqActivity;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$b;->c:Lcom/auraudio/music/Activity/EqActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/EqActivity$b;->a:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/EqActivity$b;->b:Ljava/util/concurrent/CountDownLatch;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 7

    .line 1
    :try_start_0
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/soundeffect/ServerConfigList;

    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigList;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    :goto_0
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigList;->getList()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity$b;->a:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigList;->getList()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;

    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;->getList()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;->getList()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_0

    .line 72
    .line 73
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 78
    .line 79
    new-instance v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 80
    .line 81
    new-instance v4, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getId()Ljava/lang/Long;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v5, ""

    .line 94
    .line 95
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getTitle()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    const/4 v6, 0x0

    .line 107
    invoke-direct {v3, v4, v5, v6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 108
    .line 109
    .line 110
    const/4 v4, 0x1

    .line 111
    invoke-virtual {v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerConfig(Z)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getConfigInfo()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setConfigData(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v3, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerConfigData(Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;)V

    .line 122
    .line 123
    .line 124
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity$b;->a:Ljava/util/List;

    .line 125
    .line 126
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    const-string v2, "eq"

    .line 143
    .line 144
    invoke-virtual {v1, v0, v2, p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->cacheConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;Lcom/auraudio/music/soundeffect/ServerConfigList;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$b;->b:Ljava/util/concurrent/CountDownLatch;

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$b;->b:Ljava/util/concurrent/CountDownLatch;

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity$b;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
