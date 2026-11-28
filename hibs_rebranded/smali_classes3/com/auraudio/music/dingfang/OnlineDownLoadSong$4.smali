.class Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->downloadAll2(Landroid/content/Context;Lorg/json/JSONArray;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$disks:Lorg/json/JSONArray;

.field final synthetic val$downloadDiskNum:I

.field final synthetic val$isNeedPrice:Z

.field final synthetic val$mContext:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lorg/json/JSONArray;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$mContext:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$disks:Lorg/json/JSONArray;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$downloadDiskNum:I

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$isNeedPrice:Z

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f130210

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 11

    .line 1
    const/4 p3, 0x3

    .line 2
    if-eq p2, p3, :cond_0

    .line 3
    .line 4
    goto/16 :goto_6

    .line 5
    .line 6
    :cond_0
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 7
    .line 8
    new-instance p3, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v0, "STREAM USERPROFILE_TYPE : "

    .line 14
    .line 15
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p2, p3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/MemberCache;->getmStreamUser()Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->setJsonData(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance p2, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;

    .line 43
    .line 44
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/DingFan/MemberCache;->setmStreamUser(Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    :try_start_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->getInService()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string p3, "N"

    .line 55
    .line 56
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$mContext:Landroid/content/Context;

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    const p3, 0x7f130213

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :catch_0
    move-exception p1

    .line 80
    goto/16 :goto_5

    .line 81
    .line 82
    :cond_2
    const/4 p1, 0x0

    .line 83
    const/4 p3, 0x0

    .line 84
    const/4 v0, 0x0

    .line 85
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$disks:Lorg/json/JSONArray;

    .line 86
    .line 87
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 88
    .line 89
    .line 90
    move-result v1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    const-string v2, "musics"

    .line 92
    .line 93
    if-ge p3, v1, :cond_3

    .line 94
    .line 95
    :try_start_1
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$disks:Lorg/json/JSONArray;

    .line 96
    .line 97
    invoke-virtual {v1, p3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    add-int/2addr v0, v1

    .line 110
    add-int/lit8 p3, p3, 0x1

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->getLeftCount()I

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    if-le p2, v0, :cond_8

    .line 118
    .line 119
    const/4 p2, 0x0

    .line 120
    :goto_2
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$disks:Lorg/json/JSONArray;

    .line 121
    .line 122
    invoke-virtual {p3}, Lorg/json/JSONArray;->length()I

    .line 123
    .line 124
    .line 125
    move-result p3

    .line 126
    if-ge p2, p3, :cond_7

    .line 127
    .line 128
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$disks:Lorg/json/JSONArray;

    .line 129
    .line 130
    invoke-virtual {p3, p2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$disks:Lorg/json/JSONArray;

    .line 135
    .line 136
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    const/4 v1, 0x1

    .line 141
    if-le v0, v1, :cond_4

    .line 142
    .line 143
    const-string v0, "name"

    .line 144
    .line 145
    invoke-virtual {p3, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    :cond_4
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$downloadDiskNum:I

    .line 150
    .line 151
    if-eq v0, v1, :cond_5

    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_5
    invoke-virtual {p3, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 155
    .line 156
    .line 157
    move-result-object p3

    .line 158
    const/4 v0, 0x0

    .line 159
    :goto_3
    invoke-virtual {p3}, Lorg/json/JSONArray;->length()I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-ge v0, v3, :cond_6

    .line 164
    .line 165
    invoke-virtual {p3, v0}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$mContext:Landroid/content/Context;

    .line 170
    .line 171
    iget-boolean v9, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$isNeedPrice:Z

    .line 172
    .line 173
    new-instance v10, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4$1;

    .line 174
    .line 175
    invoke-direct {v10, p0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4$1;-><init>(Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;)V

    .line 176
    .line 177
    .line 178
    const-wide/16 v6, -0x1

    .line 179
    .line 180
    const/4 v8, 0x0

    .line 181
    move v5, v1

    .line 182
    invoke-static/range {v3 .. v10}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->access$200(Landroid/content/Context;Lorg/json/JSONObject;IJZZLcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;)V

    .line 183
    .line 184
    .line 185
    add-int/lit8 v0, v0, 0x1

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_6
    :goto_4
    add-int/lit8 p2, p2, 0x1

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$mContext:Landroid/content/Context;

    .line 192
    .line 193
    const p2, 0x7f13062c

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    goto :goto_6

    .line 204
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$mContext:Landroid/content/Context;

    .line 205
    .line 206
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    const p3, 0x7f130217

    .line 211
    .line 212
    .line 213
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 218
    .line 219
    .line 220
    goto :goto_6

    .line 221
    :goto_5
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 222
    .line 223
    .line 224
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$4;->val$mContext:Landroid/content/Context;

    .line 225
    .line 226
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    const p3, 0x7f130210

    .line 231
    .line 232
    .line 233
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    :goto_6
    return-void
.end method
