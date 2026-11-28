.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "scanfile_broadcast"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :cond_0
    const-string p2, "viewpager_broadcast"

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_1
    sget-object p2, LP6/F1;->J:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_3

    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 60
    .line 61
    .line 62
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 63
    .line 64
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->M3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_0

    .line 68
    .line 69
    :cond_3
    sget-object p2, LP6/F1;->L:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-eqz p2, :cond_4

    .line 76
    .line 77
    goto/16 :goto_0

    .line 78
    .line 79
    :cond_4
    const-string p2, "JNIManager.hi.server.connect"

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    const/16 v0, 0x20

    .line 86
    .line 87
    if-eqz p2, :cond_7

    .line 88
    .line 89
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string p2, "LastConnectIsClient"

    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 96
    .line 97
    const/4 v2, 0x0

    .line 98
    invoke-virtual {p1, p2, v2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 108
    .line 109
    invoke-virtual {p1, p2, v2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 110
    .line 111
    .line 112
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->Create_M3U_Playlist:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 119
    .line 120
    invoke-virtual {p1, p2, v2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 121
    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-nez p1, :cond_5

    .line 132
    .line 133
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-eqz p1, :cond_6

    .line 142
    .line 143
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->updateHiByLinkDateToClient()V

    .line 148
    .line 149
    .line 150
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 151
    .line 152
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->N3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 153
    .line 154
    .line 155
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    new-instance p2, LH4/D;

    .line 160
    .line 161
    sget-object v1, LH4/D;->h:Ljava/lang/String;

    .line 162
    .line 163
    invoke-direct {p2, v1, v0}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_7
    const-string p2, "JNIManager.hi.server.disconnect"

    .line 171
    .line 172
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result p2

    .line 176
    if-eqz p2, :cond_8

    .line 177
    .line 178
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 179
    .line 180
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->N3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 181
    .line 182
    .line 183
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    new-instance p2, LH4/D;

    .line 188
    .line 189
    sget-object v1, LH4/D;->h:Ljava/lang/String;

    .line 190
    .line 191
    invoke-direct {p2, v1, v0}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    goto :goto_0

    .line 198
    :cond_8
    const-string p2, "JNIManager.hi.song.list.update"

    .line 199
    .line 200
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result p2

    .line 204
    if-eqz p2, :cond_9

    .line 205
    .line 206
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    new-instance p2, LH4/D;

    .line 211
    .line 212
    sget-object v0, LH4/D;->e:Ljava/lang/String;

    .line 213
    .line 214
    const/4 v1, 0x3

    .line 215
    invoke-direct {p2, v0, v1}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    goto :goto_0

    .line 222
    :cond_9
    const-string p2, "JNIManager.hi.new.song.list.fail"

    .line 223
    .line 224
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result p1

    .line 228
    if-eqz p1, :cond_a

    .line 229
    .line 230
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    new-instance p2, Lcom/auraudio/music/smartplayer/event/DeleteEvent;

    .line 235
    .line 236
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Playlist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 237
    .line 238
    const/4 v1, 0x1

    .line 239
    invoke-direct {p2, v0, v1, v1}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;-><init>(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    :cond_a
    :goto_0
    return-void
.end method
