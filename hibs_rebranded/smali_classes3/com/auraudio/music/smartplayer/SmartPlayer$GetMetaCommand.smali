.class Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;
.super Lcom/auraudio/music/smartplayer/meta/playlist/Command;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/SmartPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "GetMetaCommand"
.end annotation


# instance fields
.field callback:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;

.field index:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

.field uri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/SmartPlayer;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    const-string p1, "GetMeta"

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;-><init>(Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->callback:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->uri:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/SmartPlayer;Ljava/lang/String;Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;I)V
    .locals 0

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    const-string p1, "GetMeta"

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;-><init>(Ljava/lang/String;)V

    .line 7
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->uri:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->callback:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;

    .line 9
    iput p4, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->index:I

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->uri:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_2

    .line 12
    .line 13
    const-string v1, "iso"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->uri:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    iget v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->index:I

    .line 39
    .line 40
    if-lt v1, v2, :cond_1

    .line 41
    .line 42
    add-int/lit8 v2, v2, -0x1

    .line 43
    .line 44
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lcom/hiby/music/sdk/MediaInfo;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/4 v0, 0x0

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->uri:Ljava/lang/String;

    .line 58
    .line 59
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :goto_1
    if-nez v0, :cond_4

    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->callback:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;

    .line 66
    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;->onError()V

    .line 70
    .line 71
    .line 72
    :cond_3
    return-void

    .line 73
    :cond_4
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_5

    .line 80
    .line 81
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 84
    .line 85
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    sget v3, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 90
    .line 91
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_6

    .line 100
    .line 101
    :cond_5
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1}, LG6/g;->h()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 110
    .line 111
    :cond_6
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-nez v1, :cond_7

    .line 118
    .line 119
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 120
    .line 121
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 122
    .line 123
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    sget v3, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 128
    .line 129
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_8

    .line 138
    .line 139
    :cond_7
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v1}, LG6/g;->j()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 148
    .line 149
    :cond_8
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 150
    .line 151
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-nez v1, :cond_9

    .line 156
    .line 157
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 158
    .line 159
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 160
    .line 161
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    sget v3, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 166
    .line 167
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-eqz v1, :cond_a

    .line 176
    .line 177
    :cond_9
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-virtual {v1}, LG6/g;->i()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 186
    .line 187
    :cond_a
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->callback:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;

    .line 192
    .line 193
    if-eqz v2, :cond_b

    .line 194
    .line 195
    invoke-interface {v2, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;->onComplete(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    :cond_b
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->uri:Ljava/lang/String;

    .line 200
    .line 201
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 202
    .line 203
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$300(Lcom/auraudio/music/smartplayer/SmartPlayer;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    if-eqz v2, :cond_d

    .line 212
    .line 213
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 214
    .line 215
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1000(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    if-eqz v2, :cond_c

    .line 220
    .line 221
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 222
    .line 223
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1000(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 228
    .line 229
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1000(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    if-eqz v2, :cond_c

    .line 242
    .line 243
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 244
    .line 245
    if-eqz v3, :cond_c

    .line 246
    .line 247
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_c

    .line 254
    .line 255
    move-object v1, v2

    .line 256
    :cond_c
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 257
    .line 258
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1102(Lcom/auraudio/music/smartplayer/SmartPlayer;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 259
    .line 260
    .line 261
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 262
    .line 263
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 264
    .line 265
    .line 266
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 267
    .line 268
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1100(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;->updateAudioCount(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 273
    .line 274
    .line 275
    :cond_d
    return-void
.end method
