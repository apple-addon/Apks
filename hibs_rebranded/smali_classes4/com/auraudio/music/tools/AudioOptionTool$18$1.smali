.class Lcom/auraudio/music/tools/AudioOptionTool$18$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool$18;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

.field final synthetic val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field final synthetic val$code:I

.field final synthetic val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$18;ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$code:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$code:I

    .line 2
    .line 3
    if-ltz v0, :cond_a

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->isSmbProxyUrl(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    invoke-static {}, La5/f;->e()La5/f;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1, v0}, La5/f;->h(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaMediaInfo;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->path:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 38
    .line 39
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->size:J

    .line 40
    .line 41
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 42
    .line 43
    iget-object v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->style:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 46
    .line 47
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->startLocationMilli:J

    .line 48
    .line 49
    long-to-int v3, v2

    .line 50
    iput v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->startLocation:I

    .line 51
    .line 52
    iget v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->isMmqEncoding:I

    .line 53
    .line 54
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->isMmqEncoding:I

    .line 55
    .line 56
    iget-object v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->year:Ljava/lang/String;

    .line 57
    .line 58
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->album:Ljava/lang/String;

    .line 61
    .line 62
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->albumArtist:Ljava/lang/String;

    .line 65
    .line 66
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->albumArtist:Ljava/lang/String;

    .line 67
    .line 68
    iget v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->audiotype:I

    .line 69
    .line 70
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->audiotype:I

    .line 71
    .line 72
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->bitRate:J

    .line 73
    .line 74
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 75
    .line 76
    iget-object v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->artist:Ljava/lang/String;

    .line 77
    .line 78
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 79
    .line 80
    iget v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->channel:I

    .line 81
    .line 82
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 83
    .line 84
    iget v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->diskNo:I

    .line 85
    .line 86
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->diskno:I

    .line 87
    .line 88
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->length:J

    .line 89
    .line 90
    long-to-int v3, v2

    .line 91
    iput v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 92
    .line 93
    iget v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->quality:I

    .line 94
    .line 95
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->quality:I

    .line 96
    .line 97
    iget v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->saFormat:I

    .line 98
    .line 99
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 100
    .line 101
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->sampleRate:J

    .line 102
    .line 103
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 104
    .line 105
    iget v1, v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->sampleSize:I

    .line 106
    .line 107
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 108
    .line 109
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 110
    .line 111
    iget-object v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 112
    .line 113
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->playCount()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->playCount:I

    .line 118
    .line 119
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 120
    .line 121
    iget-object v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    iget-object v3, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 128
    .line 129
    iget v3, v3, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$queryPlayCountByDisplayName:I

    .line 130
    .line 131
    invoke-static {v1, v2, v0, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1300(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_0
    const-string v1, "http://"

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_1

    .line 142
    .line 143
    new-instance v1, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    const-string v2, "[common]"

    .line 149
    .line 150
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/meta/MetaGetter;->getInstance()Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    new-instance v2, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;

    .line 165
    .line 166
    const/4 v3, 0x0

    .line 167
    const/4 v4, 0x1

    .line 168
    invoke-direct {v2, v0, v3, v4}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;-><init>(Ljava/lang/String;ZZ)V

    .line 169
    .line 170
    .line 171
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$18$1$1;

    .line 172
    .line 173
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/AudioOptionTool$18$1$1;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$18$1;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1, v2, v0}, Lcom/hiby/music/sdk/meta/MetaGetter;->put(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_2
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-nez v1, :cond_7

    .line 185
    .line 186
    const-string v1, "http"

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_7

    .line 193
    .line 194
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 195
    .line 196
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 197
    .line 198
    if-nez v1, :cond_3

    .line 199
    .line 200
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 201
    .line 202
    if-nez v1, :cond_3

    .line 203
    .line 204
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 205
    .line 206
    if-eqz v1, :cond_7

    .line 207
    .line 208
    :cond_3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 209
    .line 210
    if-eqz v1, :cond_4

    .line 211
    .line 212
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 213
    .line 214
    iget-object v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 215
    .line 216
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1400(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;LP6/A;)V

    .line 221
    .line 222
    .line 223
    goto/16 :goto_0

    .line 224
    .line 225
    :cond_4
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 226
    .line 227
    if-eqz v1, :cond_5

    .line 228
    .line 229
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 230
    .line 231
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 232
    .line 233
    iget-object v2, v2, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 234
    .line 235
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1500(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;)V

    .line 240
    .line 241
    .line 242
    goto :goto_0

    .line 243
    :cond_5
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 244
    .line 245
    if-eqz v1, :cond_6

    .line 246
    .line 247
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 248
    .line 249
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 250
    .line 251
    iget-object v2, v2, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 252
    .line 253
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1500(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;)V

    .line 258
    .line 259
    .line 260
    goto :goto_0

    .line 261
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 262
    .line 263
    iget-object v1, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 264
    .line 265
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 266
    .line 267
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 268
    .line 269
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    iget-object v4, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 274
    .line 275
    iget v4, v4, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$queryPlayCountByDisplayName:I

    .line 276
    .line 277
    invoke-static {v1, v2, v0, v3, v4}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1600(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;I)V

    .line 278
    .line 279
    .line 280
    goto :goto_0

    .line 281
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 282
    .line 283
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 288
    .line 289
    if-eqz v1, :cond_8

    .line 290
    .line 291
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 292
    .line 293
    iget-object v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 294
    .line 295
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 296
    .line 297
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    iget-object v4, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 302
    .line 303
    iget v4, v4, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$queryPlayCountByDisplayName:I

    .line 304
    .line 305
    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1700(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;LP6/A;I)V

    .line 306
    .line 307
    .line 308
    goto :goto_0

    .line 309
    :cond_8
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 310
    .line 311
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$uri:Ljava/lang/String;

    .line 312
    .line 313
    const-string v1, "http://cdn.sonyselect"

    .line 314
    .line 315
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-eqz v0, :cond_9

    .line 320
    .line 321
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 322
    .line 323
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 328
    .line 329
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 334
    .line 335
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 336
    .line 337
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 338
    .line 339
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 344
    .line 345
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    iget-object v3, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 350
    .line 351
    iget v3, v3, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$queryPlayCountByDisplayName:I

    .line 352
    .line 353
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1300(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V

    .line 354
    .line 355
    .line 356
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 357
    .line 358
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 359
    .line 360
    check-cast v0, Landroid/app/Activity;

    .line 361
    .line 362
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    if-nez v0, :cond_d

    .line 367
    .line 368
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 369
    .line 370
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 371
    .line 372
    check-cast v0, Landroid/app/Activity;

    .line 373
    .line 374
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    if-nez v0, :cond_d

    .line 379
    .line 380
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 385
    .line 386
    .line 387
    move-result v0

    .line 388
    if-nez v0, :cond_d

    .line 389
    .line 390
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    invoke-virtual {v0}, LP6/A;->show()V

    .line 395
    .line 396
    .line 397
    goto :goto_1

    .line 398
    :cond_a
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 399
    .line 400
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 401
    .line 402
    if-eqz v0, :cond_c

    .line 403
    .line 404
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 405
    .line 406
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 407
    .line 408
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 413
    .line 414
    new-instance v3, Lcom/hiby/music/sdk/MediaInfo;

    .line 415
    .line 416
    invoke-direct {v3}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 417
    .line 418
    .line 419
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1800(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 420
    .line 421
    .line 422
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 423
    .line 424
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 425
    .line 426
    check-cast v0, Landroid/app/Activity;

    .line 427
    .line 428
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    if-nez v0, :cond_b

    .line 433
    .line 434
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 435
    .line 436
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 437
    .line 438
    check-cast v0, Landroid/app/Activity;

    .line 439
    .line 440
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 441
    .line 442
    .line 443
    move-result v0

    .line 444
    if-nez v0, :cond_b

    .line 445
    .line 446
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 451
    .line 452
    .line 453
    move-result v0

    .line 454
    if-nez v0, :cond_b

    .line 455
    .line 456
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    invoke-virtual {v0}, LP6/A;->show()V

    .line 461
    .line 462
    .line 463
    :cond_b
    return-void

    .line 464
    :cond_c
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 465
    .line 466
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 467
    .line 468
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    const v2, 0x7f130738

    .line 473
    .line 474
    .line 475
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 483
    .line 484
    const-string v1, "Get AudioDetail failed , code < 0"

    .line 485
    .line 486
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    :cond_d
    :goto_1
    return-void
.end method
