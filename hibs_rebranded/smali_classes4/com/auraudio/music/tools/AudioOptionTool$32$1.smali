.class Lcom/auraudio/music/tools/AudioOptionTool$32$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool$32;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

.field final synthetic val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field final synthetic val$code:I

.field final synthetic val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$32;ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$code:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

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
    iget v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$code:I

    .line 2
    .line 3
    if-ltz v0, :cond_5

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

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
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_3

    .line 18
    .line 19
    const-string v1, "http"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 28
    .line 29
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 30
    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 34
    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 38
    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    :cond_0
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 46
    .line 47
    iget-object v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1400(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;LP6/A;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 58
    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 62
    .line 63
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 64
    .line 65
    iget-object v2, v2, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1500(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 76
    .line 77
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 78
    .line 79
    iget-object v2, v2, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 80
    .line 81
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    iget-object v4, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 86
    .line 87
    iget v4, v4, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$queryPlayCountByDisplayName:I

    .line 88
    .line 89
    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1600(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;I)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 100
    .line 101
    if-eqz v1, :cond_4

    .line 102
    .line 103
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 104
    .line 105
    iget-object v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 106
    .line 107
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 108
    .line 109
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    iget-object v4, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 114
    .line 115
    iget v4, v4, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$queryPlayCountByDisplayName:I

    .line 116
    .line 117
    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1700(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;LP6/A;I)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 122
    .line 123
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 124
    .line 125
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 130
    .line 131
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    iget-object v3, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 136
    .line 137
    iget v3, v3, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$queryPlayCountByDisplayName:I

    .line 138
    .line 139
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1300(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V

    .line 140
    .line 141
    .line 142
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 143
    .line 144
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 145
    .line 146
    check-cast v0, Landroid/app/Activity;

    .line 147
    .line 148
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-nez v0, :cond_8

    .line 153
    .line 154
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 155
    .line 156
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 157
    .line 158
    check-cast v0, Landroid/app/Activity;

    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-nez v0, :cond_8

    .line 165
    .line 166
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-nez v0, :cond_8

    .line 175
    .line 176
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {v0}, LP6/A;->show()V

    .line 181
    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 185
    .line 186
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 187
    .line 188
    if-eqz v0, :cond_7

    .line 189
    .line 190
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 191
    .line 192
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 193
    .line 194
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 199
    .line 200
    new-instance v3, Lcom/hiby/music/sdk/MediaInfo;

    .line 201
    .line 202
    invoke-direct {v3}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 203
    .line 204
    .line 205
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1800(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 209
    .line 210
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 211
    .line 212
    check-cast v0, Landroid/app/Activity;

    .line 213
    .line 214
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-nez v0, :cond_6

    .line 219
    .line 220
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 221
    .line 222
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 223
    .line 224
    check-cast v0, Landroid/app/Activity;

    .line 225
    .line 226
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-nez v0, :cond_6

    .line 231
    .line 232
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    if-nez v0, :cond_6

    .line 241
    .line 242
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {v0}, LP6/A;->show()V

    .line 247
    .line 248
    .line 249
    :cond_6
    return-void

    .line 250
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$32$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$32;

    .line 251
    .line 252
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$32;->val$mContext:Landroid/content/Context;

    .line 253
    .line 254
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    const v2, 0x7f130738

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 269
    .line 270
    const-string v1, "Get AudioDetail failed , code < 0"

    .line 271
    .line 272
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    :cond_8
    :goto_1
    return-void
.end method
