.class public Lcom/auraudio/music/tools/PEQDataApplyTool;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/PEQDataApplyTool;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/PEQDataApplyTool;->lambda$doApplyValueForEQWithLocal$0(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method private doApplyForPEQ(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
    .locals 13

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-boolean v0, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-wide v3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 15
    .line 16
    double-to-float v3, v3

    .line 17
    const/high16 v4, 0x42c80000    # 100.0f

    .line 18
    .line 19
    mul-float v3, v3, v4

    .line 20
    .line 21
    float-to-int v3, v3

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-virtual {v0, v3, v4}, LZ6/n;->x1(ILZ6/q;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, v2, v4}, LZ6/n;->w1(ILZ6/q;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/4 v3, 0x0

    .line 40
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 51
    .line 52
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    add-int/lit8 v1, v3, 0x1

    .line 57
    .line 58
    iget v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 59
    .line 60
    iget v5, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 61
    .line 62
    iget-wide v6, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 63
    .line 64
    double-to-int v6, v6

    .line 65
    iget-wide v7, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 66
    .line 67
    const-wide/high16 v9, 0x4059000000000000L    # 100.0

    .line 68
    .line 69
    mul-double v7, v7, v9

    .line 70
    .line 71
    double-to-int v7, v7

    .line 72
    iget-wide v11, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 73
    .line 74
    mul-double v11, v11, v9

    .line 75
    .line 76
    double-to-int v8, v11

    .line 77
    const/4 v9, 0x0

    .line 78
    invoke-virtual/range {v2 .. v9}, LZ6/n;->v1(IIIIIILZ6/q;)V

    .line 79
    .line 80
    .line 81
    move v3, v1

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    return-void

    .line 84
    :cond_2
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const-string v3, "enable"

    .line 89
    .line 90
    invoke-virtual {v0, v3, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 91
    .line 92
    .line 93
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iget-wide v3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 98
    .line 99
    double-to-float v3, v3

    .line 100
    const-string v4, "preamp"

    .line 101
    .line 102
    invoke-virtual {v0, v4, v3}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 103
    .line 104
    .line 105
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const-string v3, "en_preamp"

    .line 110
    .line 111
    invoke-virtual {v0, v3, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 115
    .line 116
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_3

    .line 125
    .line 126
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 131
    .line 132
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    add-int/lit8 v3, v1, 0x1

    .line 137
    .line 138
    const-string v4, "index"

    .line 139
    .line 140
    invoke-virtual {v2, v4, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 141
    .line 142
    .line 143
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    iget v2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 148
    .line 149
    const-string v4, "on"

    .line 150
    .line 151
    invoke-virtual {v1, v4, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    iget-wide v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 159
    .line 160
    double-to-float v2, v4

    .line 161
    const-string v4, "freq"

    .line 162
    .line 163
    invoke-virtual {v1, v4, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 164
    .line 165
    .line 166
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    iget-wide v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 171
    .line 172
    double-to-float v2, v4

    .line 173
    const-string v4, "Q"

    .line 174
    .line 175
    invoke-virtual {v1, v4, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 176
    .line 177
    .line 178
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    iget-wide v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 183
    .line 184
    double-to-float v2, v4

    .line 185
    const-string v4, "boost"

    .line 186
    .line 187
    invoke-virtual {v1, v4, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 188
    .line 189
    .line 190
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    const-string v2, "mode"

    .line 195
    .line 196
    iget v0, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 197
    .line 198
    invoke-virtual {v1, v2, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 199
    .line 200
    .line 201
    move v1, v3

    .line 202
    goto :goto_1

    .line 203
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 208
    .line 209
    .line 210
    return-void
.end method

.method private synthetic lambda$doApplyValueForEQWithLocal$0(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v1, Lcom/auraudio/music/tools/PEQDataApplyTool$1;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/PEQDataApplyTool$1;-><init>(Lcom/auraudio/music/tools/PEQDataApplyTool;)V

    .line 24
    .line 25
    .line 26
    const-string v2, "KEY_PEQ"

    .line 27
    .line 28
    invoke-virtual {v0, v2, p1, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    :goto_0
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/PEQDataApplyTool;->doApplyForPEQ(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    :catch_0
    return-void
.end method


# virtual methods
.method public doApplyValueForEQWithLocal(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/content/Context;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "PEQ_ISOPEN"

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {v0, v1, p2, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    new-instance p2, Ljava/lang/Thread;

    .line 30
    .line 31
    new-instance v0, Lcom/auraudio/music/tools/I1;

    .line 32
    .line 33
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/tools/I1;-><init>(Lcom/auraudio/music/tools/PEQDataApplyTool;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 40
    .line 41
    .line 42
    return-void
.end method
