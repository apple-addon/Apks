.class Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Response"
.end annotation


# instance fields
.field private mPos:I

.field final synthetic this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

.field private trackNo:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->mPos:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->trackNo:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 2

    .line 1
    const/4 p2, 0x3

    .line 2
    if-eq p1, p2, :cond_1

    .line 3
    .line 4
    const/16 p2, 0xb

    .line 5
    .line 6
    if-eq p1, p2, :cond_0

    .line 7
    .line 8
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "default : onError  "

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->access$000(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object p2, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 38
    .line 39
    invoke-static {p2}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->access$000(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    const v0, 0x7f13035f

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 59
    .line 60
    const-string p2, "USERPROFILE_TYPE : onError"

    .line 61
    .line 62
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/16 v0, 0xb

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    if-eq v2, v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v3, "default : "

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    goto/16 :goto_4

    .line 36
    .line 37
    :cond_0
    :try_start_0
    move-object/from16 v0, p1

    .line 38
    .line 39
    check-cast v0, Lorg/json/JSONObject;

    .line 40
    .line 41
    const-string v2, "name"

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    move-object/from16 v0, p1

    .line 48
    .line 49
    check-cast v0, Lorg/json/JSONObject;

    .line 50
    .line 51
    const-string v2, "playtimes"

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v2, Ljava/text/SimpleDateFormat;

    .line 58
    .line 59
    const-string v3, "hh:mm:ss"

    .line 60
    .line 61
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-direct {v2, v3, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    :try_start_1
    invoke-virtual {v2, v0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 74
    .line 75
    .line 76
    move-result-wide v5
    :try_end_1
    .catch Ljava/text/ParseException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 77
    long-to-int v0, v5

    .line 78
    move v5, v0

    .line 79
    goto :goto_0

    .line 80
    :catch_0
    move-exception v0

    .line 81
    goto/16 :goto_3

    .line 82
    .line 83
    :catch_1
    move-exception v0

    .line 84
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    :goto_0
    move-object/from16 v0, p1

    .line 89
    .line 90
    check-cast v0, Lorg/json/JSONObject;

    .line 91
    .line 92
    const-string v2, "audioFileList"

    .line 93
    .line 94
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const/16 v2, 0x10

    .line 99
    .line 100
    if-eqz v0, :cond_3

    .line 101
    .line 102
    :goto_1
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    if-ge v3, v6, :cond_2

    .line 107
    .line 108
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    const-string v7, "bitDepth"

    .line 113
    .line 114
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    if-le v6, v2, :cond_1

    .line 119
    .line 120
    move v2, v6

    .line 121
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_2
    move/from16 v17, v2

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_3
    const/16 v17, 0x10

    .line 128
    .line 129
    :goto_2
    move-object/from16 v0, p1

    .line 130
    .line 131
    check-cast v0, Lorg/json/JSONObject;

    .line 132
    .line 133
    const-string v2, "size"

    .line 134
    .line 135
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    const/high16 v2, 0x100000

    .line 140
    .line 141
    mul-int v0, v0, v2

    .line 142
    .line 143
    move-object/from16 v2, p1

    .line 144
    .line 145
    check-cast v2, Lorg/json/JSONObject;

    .line 146
    .line 147
    const-string v3, "albumname"

    .line 148
    .line 149
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    move-object/from16 v2, p1

    .line 154
    .line 155
    check-cast v2, Lorg/json/JSONObject;

    .line 156
    .line 157
    const-string v3, "artistname"

    .line 158
    .line 159
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v10

    .line 163
    move-object/from16 v2, p1

    .line 164
    .line 165
    check-cast v2, Lorg/json/JSONObject;

    .line 166
    .line 167
    const-string v3, "publishtime"

    .line 168
    .line 169
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v12

    .line 173
    new-instance v2, LZ8/a;

    .line 174
    .line 175
    int-to-long v7, v0

    .line 176
    const-string v11, ""

    .line 177
    .line 178
    const-string v20, ""

    .line 179
    .line 180
    iget v0, v1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->trackNo:I

    .line 181
    .line 182
    const/16 v25, 0x0

    .line 183
    .line 184
    const/16 v26, 0x0

    .line 185
    .line 186
    const/4 v6, 0x0

    .line 187
    const-wide/16 v13, 0x0

    .line 188
    .line 189
    const-wide/16 v15, 0x0

    .line 190
    .line 191
    const/16 v18, 0x2

    .line 192
    .line 193
    const/16 v19, 0x0

    .line 194
    .line 195
    const/16 v21, 0x0

    .line 196
    .line 197
    const/16 v22, 0x0

    .line 198
    .line 199
    const/16 v24, 0x0

    .line 200
    .line 201
    move-object v3, v2

    .line 202
    move/from16 v23, v0

    .line 203
    .line 204
    invoke-direct/range {v3 .. v26}, LZ8/a;-><init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    new-instance v0, Landroid/content/Intent;

    .line 208
    .line 209
    iget-object v3, v1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 210
    .line 211
    invoke-static {v3}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->access$000(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Landroid/content/Context;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    const-class v4, Lcom/auraudio/music/dingfang/SongInformationActivity;

    .line 216
    .line 217
    invoke-direct {v0, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 218
    .line 219
    .line 220
    new-instance v3, Landroid/os/Bundle;

    .line 221
    .line 222
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 223
    .line 224
    .line 225
    const-string v4, "AUDIOITEM"

    .line 226
    .line 227
    invoke-virtual {v3, v4, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, v3}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 231
    .line 232
    .line 233
    iget-object v2, v1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 234
    .line 235
    invoke-static {v2}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->access$000(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Landroid/content/Context;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-virtual {v2, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 240
    .line 241
    .line 242
    goto :goto_4

    .line 243
    :goto_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 244
    .line 245
    .line 246
    iget-object v0, v1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 247
    .line 248
    invoke-static {v0}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->access$000(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Landroid/content/Context;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    iget-object v2, v1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 253
    .line 254
    invoke-static {v2}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->access$000(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Landroid/content/Context;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    const v3, 0x7f13035f

    .line 263
    .line 264
    .line 265
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    invoke-static {v0, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    :goto_4
    return-void
.end method
