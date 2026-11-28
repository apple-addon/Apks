.class public Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->initView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 7
    .line 8
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v1, v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 17
    .line 18
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getSystemPrefabs()Ljava/util/List;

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
    check-cast v2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    .line 43
    .line 44
    new-instance v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getUrl()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const/4 v6, 0x1

    .line 55
    invoke-virtual {v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getUrl()Ljava/lang/String;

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
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 7
    .line 8
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v1, v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 17
    .line 18
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getConfigsOnServer()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception v1

    .line 30
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    :cond_0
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
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->f()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public d()Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "isMigratedMsebKey"

    .line 2
    .line 3
    const-string v1, "KEY_MSEB"

    .line 4
    .line 5
    new-instance v2, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 11
    .line 12
    invoke-static {v3}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    instance-of v3, v3, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 17
    .line 18
    if-eqz v3, :cond_5

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v4, v0, v5, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_3

    .line 34
    .line 35
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 36
    .line 37
    invoke-static {v4}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->X3(Landroid/app/Activity;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_2

    .line 50
    .line 51
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    check-cast v5, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;

    .line 56
    .line 57
    invoke-static {v5}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;->a(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    if-eqz v6, :cond_0

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    :try_start_1
    invoke-static {v5}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;->a(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-static {v6, v7}, Lcom/auraudio/music/tools/Util;->getMSebDataFromLocal(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 80
    if-nez v6, :cond_1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    :try_start_2
    new-instance v7, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 84
    .line 85
    invoke-direct {v7}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 86
    .line 87
    .line 88
    new-instance v8, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 89
    .line 90
    invoke-direct {v8}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-static {v5}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;->a(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    iput-object v5, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 98
    .line 99
    const/4 v9, 0x3

    .line 100
    iput v9, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 101
    .line 102
    iput-object v6, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 103
    .line 104
    iput-object v6, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;

    .line 105
    .line 106
    invoke-virtual {v7, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object v5, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v7, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iget-object v5, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v7, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    new-instance v5, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 120
    .line 121
    invoke-virtual {v7}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    invoke-virtual {v7}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    invoke-direct {v5, v6, v9, v8}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v7, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 133
    .line 134
    .line 135
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    invoke-virtual {v6, v1, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-virtual {v5, v1, v7}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :catch_0
    move-exception v0

    .line 151
    goto :goto_1

    .line 152
    :catch_1
    move-exception v5

    .line 153
    invoke-static {v5}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    const/4 v6, 0x1

    .line 166
    invoke-virtual {v4, v0, v6, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 171
    .line 172
    .line 173
    :cond_3
    :goto_2
    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 174
    .line 175
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 176
    .line 177
    const v5, 0x7f1303fe

    .line 178
    .line 179
    .line 180
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    const-string v5, "_none_"

    .line 185
    .line 186
    invoke-direct {v0, v5, v4, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItemsFromLocal(Ljava/lang/String;)Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    if-eqz v1, :cond_5

    .line 209
    .line 210
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    check-cast v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 215
    .line 216
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 221
    .line 222
    .line 223
    move-result v4

    .line 224
    if-eqz v4, :cond_4

    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_4
    new-instance v4, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 228
    .line 229
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v6

    .line 237
    invoke-direct {v4, v5, v6, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getServerDataId()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-virtual {v4, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerDataId(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_5
    return-object v2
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
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;->g()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public f()Ljava/util/List;
    .locals 8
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v3, "mseb"

    .line 22
    .line 23
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getCachedConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/ServerConfigList;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigList;->getList()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigList;->getList()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;->getList()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList;->getList()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_1

    .line 74
    .line 75
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 80
    .line 81
    new-instance v4, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 82
    .line 83
    new-instance v5, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getId()Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v6, ""

    .line 96
    .line 97
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getTitle()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    const/4 v7, 0x0

    .line 109
    invoke-direct {v4, v5, v6, v7}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 110
    .line 111
    .line 112
    const/4 v5, 0x1

    .line 113
    invoke-virtual {v4, v5}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerConfig(Z)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getConfigInfo()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {v4, v5}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setConfigData(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerConfigData(Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_2
    return-object v0
.end method

.method public g()Ljava/util/List;
    .locals 2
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
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mseb"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getCachedSystemPrefabs(Ljava/lang/String;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object v0
.end method
