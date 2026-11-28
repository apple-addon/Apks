.class Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->deleteMsebData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

.field final synthetic val$s:Lcom/auraudio/music/soundeffect/SoundEffectConfig;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->val$s:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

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

.method public onSuccess(Ljava/lang/Object;)V
    .locals 5

    .line 1
    const-string p1, "mseb_data_is_checked"

    .line 2
    .line 3
    const v0, 0x7f1303fe

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const-string v3, "KEY_MSEB"

    .line 12
    .line 13
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->val$s:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 14
    .line 15
    invoke-virtual {v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v2, v3, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->deleteData(Ljava/lang/String;Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->val$s:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iget-object v3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 29
    .line 30
    iget-object v3, v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 31
    .line 32
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v2, v3, v1}, Lcom/auraudio/music/tools/Util;->deleteEqSet(Ljava/lang/String;Landroid/content/Context;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget-object v3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 44
    .line 45
    iget-object v3, v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 46
    .line 47
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const-string v4, ""

    .line 52
    .line 53
    invoke-virtual {v2, p1, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iget-object v3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->val$s:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 58
    .line 59
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_0

    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iget-object v3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 74
    .line 75
    iget-object v3, v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 76
    .line 77
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 82
    .line 83
    iget-object v4, v4, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 84
    .line 85
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-virtual {v2, p1, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :catchall_0
    move-exception p1

    .line 94
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    :cond_0
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 102
    .line 103
    iget-object v2, v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 104
    .line 105
    const v3, 0x7f1301ec

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-static {p1, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->val$s:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_1

    .line 122
    .line 123
    new-instance p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 124
    .line 125
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 126
    .line 127
    iget-object v2, v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 128
    .line 129
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-string v2, "_none_"

    .line 134
    .line 135
    invoke-direct {p1, v2, v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 136
    .line 137
    .line 138
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 146
    .line 147
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->access$100(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 159
    .line 160
    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 161
    .line 162
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 163
    .line 164
    .line 165
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 166
    .line 167
    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 168
    .line 169
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 170
    .line 171
    .line 172
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_2

    .line 181
    .line 182
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const-string v1, "mseb"

    .line 195
    .line 196
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->clearCachedConfigs(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 200
    .line 201
    iget-object p1, p1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 202
    .line 203
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    .line 204
    .line 205
    .line 206
    return-void
.end method
