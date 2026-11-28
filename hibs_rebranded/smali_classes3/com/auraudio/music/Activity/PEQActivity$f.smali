.class public Lcom/auraudio/music/Activity/PEQActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/PEQActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$f;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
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
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity$f;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 7
    .line 8
    invoke-static {v1}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v1, v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity$f;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 17
    .line 18
    invoke-static {v1}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getSystemPrefabs()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;

    .line 43
    .line 44
    new-instance v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;->getName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v2}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;->getName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const/4 v6, 0x1

    .line 55
    invoke-virtual {v2}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$PeqInfo;->getUrl()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-direct {v3, v4, v5, v6, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    return-object v0
.end method

.method public b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity$f;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v0, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity$f;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getConfigsOnServer()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v0

    .line 25
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    return-object v0
.end method

.method public c()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity$f;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v0, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity$f;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getCachedConfigs()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v0

    .line 25
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    return-object v0
.end method

.method public d()Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "migratedPeqKey"

    .line 4
    .line 5
    const-string v2, "KEY_PEQ"

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    invoke-virtual {v5, v1, v6, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    if-nez v5, :cond_5

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/soundeffect/PeqDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PeqDataManager;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v5}, Lcom/auraudio/music/soundeffect/PeqDataManager;->loadPeqDataListFromLocal()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    if-eqz v5, :cond_5

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/soundeffect/PeqDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PeqDataManager;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    const-string v7, "__temp__"

    .line 38
    .line 39
    invoke-virtual {v6, v7}, Lcom/auraudio/music/soundeffect/PeqDataManager;->getPeqData(Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    invoke-virtual {v7, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-static {}, Lcom/auraudio/music/soundeffect/PeqDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PeqDataManager;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    check-cast v8, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;

    .line 60
    .line 61
    iget-object v8, v8, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->name:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v7, v8, v6}, Lcom/auraudio/music/soundeffect/PeqDataManager;->savePeqData(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-eqz v6, :cond_4

    .line 75
    .line 76
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    check-cast v6, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;

    .line 81
    .line 82
    iget-object v7, v6, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->name:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 88
    if-eqz v7, :cond_0

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PeqDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PeqDataManager;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    iget-object v8, v6, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->name:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v7, v8}, Lcom/auraudio/music/soundeffect/PeqDataManager;->getPeqData(Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    if-eqz v7, :cond_1

    .line 102
    .line 103
    new-instance v8, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 104
    .line 105
    invoke-direct {v8}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 106
    .line 107
    .line 108
    iget-object v9, v7, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;->name:Ljava/lang/String;

    .line 109
    .line 110
    iput-object v9, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 111
    .line 112
    iput-object v0, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 113
    .line 114
    iput-object v0, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 115
    .line 116
    iget-wide v9, v7, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;->pre_amp:D

    .line 117
    .line 118
    iput-wide v9, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 119
    .line 120
    new-instance v9, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 123
    .line 124
    .line 125
    iput-object v9, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 126
    .line 127
    iget-object v7, v7, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;->bands:Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    if-eqz v9, :cond_2

    .line 138
    .line 139
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    check-cast v9, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;

    .line 144
    .line 145
    iget-object v10, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 146
    .line 147
    new-instance v11, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 148
    .line 149
    invoke-direct {v11}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;-><init>()V

    .line 150
    .line 151
    .line 152
    iget v12, v9, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->filter:I

    .line 153
    .line 154
    invoke-virtual {v11, v12}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setFilter(I)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    iget-wide v12, v9, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->q:D

    .line 159
    .line 160
    invoke-virtual {v11, v12, v13}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setQ(D)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    iget v12, v9, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->on:I

    .line 165
    .line 166
    invoke-virtual {v11, v12}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setOn(I)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 167
    .line 168
    .line 169
    move-result-object v11

    .line 170
    iget-wide v12, v9, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->freq:D

    .line 171
    .line 172
    invoke-virtual {v11, v12, v13}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setFreq(D)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    iget-wide v12, v9, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->gain:D

    .line 177
    .line 178
    invoke-virtual {v11, v12, v13}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->setGain(D)Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 179
    .line 180
    .line 181
    move-result-object v9

    .line 182
    invoke-interface {v10, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 183
    .line 184
    .line 185
    goto :goto_1

    .line 186
    :catch_0
    move-exception v6

    .line 187
    goto :goto_2

    .line 188
    :cond_1
    const/4 v8, 0x0

    .line 189
    :cond_2
    if-nez v8, :cond_3

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_3
    :try_start_2
    new-instance v7, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 193
    .line 194
    invoke-direct {v7}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 195
    .line 196
    .line 197
    iput-boolean v3, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->ischecked:Z

    .line 198
    .line 199
    iget-object v6, v6, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->name:Ljava/lang/String;

    .line 200
    .line 201
    iput-object v6, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 202
    .line 203
    new-instance v6, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 204
    .line 205
    invoke-virtual {v7}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v9

    .line 209
    invoke-virtual {v7}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v10

    .line 213
    invoke-direct {v6, v9, v10, v8}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v7, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 217
    .line 218
    .line 219
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    invoke-virtual {v8, v2, v7}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 224
    .line 225
    .line 226
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    invoke-virtual {v7, v2, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 231
    .line 232
    .line 233
    goto/16 :goto_0

    .line 234
    .line 235
    :catch_1
    move-exception v0

    .line 236
    goto :goto_3

    .line 237
    :goto_2
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 238
    .line 239
    .line 240
    goto/16 :goto_0

    .line 241
    .line 242
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    invoke-virtual {v0, v1, v3, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 251
    .line 252
    .line 253
    goto :goto_4

    .line 254
    :goto_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 255
    .line 256
    .line 257
    :cond_5
    :goto_4
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v0, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItemsFromLocal(Ljava/lang/String;)Ljava/util/List;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    new-instance v1, Ljava/util/ArrayList;

    .line 266
    .line 267
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    add-int/2addr v2, v3

    .line 272
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 273
    .line 274
    .line 275
    new-instance v2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 276
    .line 277
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity$f;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 278
    .line 279
    const v5, 0x7f1303fe

    .line 280
    .line 281
    .line 282
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    const-string v5, "_none_"

    .line 287
    .line 288
    invoke-direct {v2, v5, v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 289
    .line 290
    .line 291
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    if-eqz v2, :cond_7

    .line 303
    .line 304
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    check-cast v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 309
    .line 310
    iget-object v3, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 311
    .line 312
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    if-eqz v3, :cond_6

    .line 317
    .line 318
    goto :goto_5

    .line 319
    :cond_6
    new-instance v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 320
    .line 321
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v6

    .line 329
    invoke-direct {v3, v5, v6, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getServerDataId()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    invoke-virtual {v3, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerDataId(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    goto :goto_5

    .line 343
    :cond_7
    return-object v1
.end method

.method public e()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity$f;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getCachedSystems()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception v0

    .line 15
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    :goto_0
    return-object v0
.end method
