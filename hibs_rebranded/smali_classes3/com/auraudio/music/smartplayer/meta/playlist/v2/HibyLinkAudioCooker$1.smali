.class Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMediaListInfoUpdate(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$2;->$SwitchMap$com$hiby$music$smartlink$client$SmartLinkUI:[I

    .line 4
    .line 5
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    aget v1, v1, v2

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getMetaList()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-lt v3, v2, :cond_1

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 34
    .line 35
    new-instance v15, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSongName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getDuration()J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    long-to-int v5, v5

    .line 46
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getFileSize()J

    .line 47
    .line 48
    .line 49
    move-result-wide v7

    .line 50
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getAlbum()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v9

    .line 54
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getArtist()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getStyle()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v11

    .line 62
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getYear()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v12

    .line 66
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getBitRate()J

    .line 67
    .line 68
    .line 69
    move-result-wide v13

    .line 70
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSampleRate()J

    .line 71
    .line 72
    .line 73
    move-result-wide v16

    .line 74
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSampleBits()I

    .line 75
    .line 76
    .line 77
    move-result v18

    .line 78
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getChannels()I

    .line 79
    .line 80
    .line 81
    move-result v19

    .line 82
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getFilePath()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v25

    .line 86
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getQuality()I

    .line 87
    .line 88
    .line 89
    move-result v26

    .line 90
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSongFormat()I

    .line 91
    .line 92
    .line 93
    move-result v27

    .line 94
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 95
    .line 96
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->getSongFormat()I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    invoke-static {v3, v6, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$100(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    const/16 v28, 0x0

    .line 109
    .line 110
    const/4 v6, 0x0

    .line 111
    const/16 v20, 0x0

    .line 112
    .line 113
    const/16 v21, 0x0

    .line 114
    .line 115
    const/16 v22, 0x0

    .line 116
    .line 117
    const-string v23, ""

    .line 118
    .line 119
    const/16 v24, 0x0

    .line 120
    .line 121
    move-object v3, v15

    .line 122
    move-object v2, v15

    .line 123
    move-wide/from16 v15, v16

    .line 124
    .line 125
    move/from16 v17, v18

    .line 126
    .line 127
    move/from16 v18, v19

    .line 128
    .line 129
    move-object/from16 v19, v25

    .line 130
    .line 131
    move/from16 v25, v26

    .line 132
    .line 133
    move/from16 v26, v27

    .line 134
    .line 135
    move/from16 v27, v1

    .line 136
    .line 137
    invoke-direct/range {v3 .. v28}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;-><init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIILjava/lang/String;IIILjava/lang/String;IIIILjava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 141
    .line 142
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    if-eqz v1, :cond_2

    .line 147
    .line 148
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 149
    .line 150
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    if-eqz v1, :cond_2

    .line 155
    .line 156
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 157
    .line 158
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    .line 163
    .line 164
    .line 165
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 166
    .line 167
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 172
    .line 173
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    new-instance v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkCookedAudioInfo;

    .line 178
    .line 179
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 180
    .line 181
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 186
    .line 187
    invoke-direct {v4, v5, v2, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 188
    .line 189
    .line 190
    const/4 v2, 0x0

    .line 191
    invoke-interface {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_1
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 196
    .line 197
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    if-eqz v1, :cond_2

    .line 202
    .line 203
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 204
    .line 205
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 210
    .line 211
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    const/4 v3, 0x0

    .line 216
    const/4 v4, -0x1

    .line 217
    invoke-interface {v1, v4, v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 218
    .line 219
    .line 220
    :cond_2
    :goto_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-virtual {v1, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 225
    .line 226
    .line 227
    :goto_1
    return-void
.end method
