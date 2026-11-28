.class public Lcom/auraudio/cloudpan189/action/impl/ListFilesImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/cloudpan189/action/IListFiles;


# instance fields
.field private final gson:Lcom/google/gson/Gson;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/gson/Gson;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/cloudpan189/action/impl/ListFilesImpl;->gson:Lcom/google/gson/Gson;

    .line 10
    .line 11
    return-void
.end method

.method public static getTime(Ljava/lang/String;)J
    .locals 2

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyy-MM-dd HH:mm:ss"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {v0, p0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-wide v0

    .line 17
    :catch_0
    move-exception p0

    .line 18
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 19
    .line 20
    .line 21
    const-wide/16 v0, 0x0

    .line 22
    .line 23
    return-wide v0
.end method


# virtual methods
.method public listFiles(Ljava/lang/String;Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;)Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;
    .locals 11

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "req:"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "cloud189 req"

    .line 23
    .line 24
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "https://api.cloud.189.cn/open/file/listFiles.action"

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {v0, v2, v1, p1}, Lcom/auraudio/cloudpan189/util/Api;->sendHttpRequestWithAccessToken(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    new-instance v0, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v1, "resp:"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v1, "cloud189 resp"

    .line 56
    .line 57
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/cloudpan189/action/impl/ListFilesImpl;->gson:Lcom/google/gson/Gson;

    .line 61
    .line 62
    const-class v1, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;

    .line 63
    .line 64
    invoke-virtual {v0, p1, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;

    .line 69
    .line 70
    new-instance v0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;

    .line 71
    .line 72
    invoke-direct {v0}, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v1, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object v1, v0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->list:Ljava/util/List;

    .line 81
    .line 82
    if-nez p1, :cond_0

    .line 83
    .line 84
    iget-object p1, v0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->status:Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;

    .line 85
    .line 86
    const/4 p2, -0x1

    .line 87
    iput p2, p1, Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;->errorCode:I

    .line 88
    .line 89
    const-string p2, "error"

    .line 90
    .line 91
    iput-object p2, p1, Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;->message:Ljava/lang/String;

    .line 92
    .line 93
    return-object v0

    .line 94
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->getFileListAO()Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_2

    .line 99
    .line 100
    invoke-virtual {v1}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->getFolderList()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v1}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->getFileList()Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    const-wide/16 v5, 0x0

    .line 109
    .line 110
    if-eqz v3, :cond_1

    .line 111
    .line 112
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    if-eqz v7, :cond_1

    .line 121
    .line 122
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    check-cast v7, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FolderListDTO;

    .line 127
    .line 128
    new-instance v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    .line 129
    .line 130
    invoke-direct {v8}, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v7}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FolderListDTO;->getName()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v9

    .line 137
    iput-object v9, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v7}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FolderListDTO;->getCreateDate()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    invoke-static {v9}, Lcom/auraudio/cloudpan189/action/impl/ListFilesImpl;->getTime(Ljava/lang/String;)J

    .line 144
    .line 145
    .line 146
    move-result-wide v9

    .line 147
    iput-wide v9, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->cTime:J

    .line 148
    .line 149
    invoke-virtual {v7}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FolderListDTO;->getId()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    iput-object v9, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    .line 154
    .line 155
    const/4 v9, 0x1

    .line 156
    iput-boolean v9, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->isDir:Z

    .line 157
    .line 158
    invoke-virtual {v7}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FolderListDTO;->getParentId()Ljava/lang/Long;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    iput-object v7, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->parentId:Ljava/lang/String;

    .line 167
    .line 168
    iput-boolean v9, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->hasSubFolder:Z

    .line 169
    .line 170
    iput-wide v5, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->mTime:J

    .line 171
    .line 172
    invoke-virtual {v1}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->getCount()Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v7

    .line 176
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 177
    .line 178
    .line 179
    move-result v7

    .line 180
    int-to-long v9, v7

    .line 181
    iput-wide v9, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->size:J

    .line 182
    .line 183
    iget-object v7, v0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->list:Ljava/util/List;

    .line 184
    .line 185
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_1
    if-eqz v4, :cond_2

    .line 190
    .line 191
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-eqz v3, :cond_2

    .line 200
    .line 201
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    check-cast v3, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;

    .line 206
    .line 207
    new-instance v4, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    .line 208
    .line 209
    invoke-direct {v4}, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;-><init>()V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->getName()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v7

    .line 216
    iput-object v7, v4, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {v3}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->getCreateDate()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    invoke-static {v7}, Lcom/auraudio/cloudpan189/action/impl/ListFilesImpl;->getTime(Ljava/lang/String;)J

    .line 223
    .line 224
    .line 225
    move-result-wide v7

    .line 226
    iput-wide v7, v4, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->cTime:J

    .line 227
    .line 228
    invoke-virtual {v3}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->getId()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v7

    .line 232
    iput-object v7, v4, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    .line 233
    .line 234
    iget-object v7, p2, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->folderId:Ljava/lang/String;

    .line 235
    .line 236
    iput-object v7, v4, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->parentId:Ljava/lang/String;

    .line 237
    .line 238
    iput-boolean v2, v4, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->isDir:Z

    .line 239
    .line 240
    iput-boolean v2, v4, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->hasSubFolder:Z

    .line 241
    .line 242
    iput-wide v5, v4, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->mTime:J

    .line 243
    .line 244
    invoke-virtual {v3}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->getSize()Ljava/lang/Long;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 249
    .line 250
    .line 251
    move-result-wide v7

    .line 252
    iput-wide v7, v4, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->size:J

    .line 253
    .line 254
    iget-object v3, v0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->list:Ljava/util/List;

    .line 255
    .line 256
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    goto :goto_1

    .line 260
    :cond_2
    iget-object p2, v0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->status:Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;

    .line 261
    .line 262
    invoke-virtual {p1}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->getResCode()Ljava/lang/Integer;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    iput v1, p2, Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;->errorCode:I

    .line 271
    .line 272
    iget-object p2, v0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->status:Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;

    .line 273
    .line 274
    invoke-virtual {p1}, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->getResMessage()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    iput-object p1, p2, Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;->message:Ljava/lang/String;

    .line 279
    .line 280
    return-object v0
.end method
