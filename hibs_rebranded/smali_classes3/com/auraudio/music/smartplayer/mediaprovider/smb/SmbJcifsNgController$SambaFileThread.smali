.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SambaFileThread"
.end annotation


# instance fields
.field private callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

.field private mRootName:Ljava/lang/String;

.field private path:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->path:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 9
    .line 10
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->mRootName:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v2, Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v3, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v4, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v5, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    sget-object v6, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 24
    .line 25
    const/4 v7, 0x0

    .line 26
    :try_start_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 27
    .line 28
    new-instance v9, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v10, "tag-n debug 7-24 SmbJcifsNgController load file = "

    .line 34
    .line 35
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v10, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->path:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    invoke-virtual {v0, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v0, LLb/P;

    .line 51
    .line 52
    iget-object v9, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->path:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v10, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 55
    .line 56
    invoke-static {v10, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ldb/d;

    .line 57
    .line 58
    .line 59
    move-result-object v10

    .line 60
    invoke-direct {v0, v9, v10}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, LLb/P;->c1()[LLb/P;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    array-length v10, v9

    .line 68
    const/4 v11, 0x0

    .line 69
    :goto_0
    if-ge v11, v10, :cond_3

    .line 70
    .line 71
    aget-object v0, v9, v11

    .line 72
    .line 73
    invoke-virtual {v0}, LLb/P;->getName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v12

    .line 77
    const-string v13, "$/"

    .line 78
    .line 79
    invoke-virtual {v12, v13}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v12
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    if-nez v12, :cond_2

    .line 84
    .line 85
    :try_start_1
    invoke-virtual {v0}, LLb/P;->e0()Z

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    if-eqz v12, :cond_0

    .line 90
    .line 91
    iget-object v12, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 92
    .line 93
    invoke-static {v12, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;LLb/P;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v16

    .line 97
    new-instance v12, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 98
    .line 99
    invoke-virtual {v0}, LLb/P;->getName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v15

    .line 103
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->mRootName:Ljava/lang/String;

    .line 104
    .line 105
    const-wide/16 v18, -0x1

    .line 106
    .line 107
    const/4 v14, 0x1

    .line 108
    move-object v13, v12

    .line 109
    move-object/from16 v17, v0

    .line 110
    .line 111
    invoke-direct/range {v13 .. v19}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;-><init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v4, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_3

    .line 118
    :catchall_0
    move-exception v0

    .line 119
    const/4 v8, 0x0

    .line 120
    goto/16 :goto_7

    .line 121
    .line 122
    :catch_0
    move-exception v0

    .line 123
    const/4 v8, 0x0

    .line 124
    goto/16 :goto_5

    .line 125
    .line 126
    :catch_1
    move-exception v0

    .line 127
    goto :goto_2

    .line 128
    :cond_0
    invoke-virtual {v0}, LLb/P;->getName()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v12

    .line 132
    invoke-static {v12}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v12

    .line 136
    sget-object v13, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 137
    .line 138
    array-length v14, v13

    .line 139
    const/4 v15, 0x0

    .line 140
    :goto_1
    if-ge v15, v14, :cond_2

    .line 141
    .line 142
    aget-object v8, v13, v15

    .line 143
    .line 144
    if-eqz v12, :cond_1

    .line 145
    .line 146
    invoke-virtual {v12, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    move-result v8

    .line 150
    if-eqz v8, :cond_1

    .line 151
    .line 152
    const-string v8, ""

    .line 153
    .line 154
    iget-object v12, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 155
    .line 156
    invoke-static {v12, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;LLb/P;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v20

    .line 160
    new-instance v12, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 161
    .line 162
    invoke-virtual {v0}, LLb/P;->getName()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v19

    .line 166
    iget-object v13, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->mRootName:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v0}, LLb/P;->length()J

    .line 169
    .line 170
    .line 171
    move-result-wide v22

    .line 172
    const/16 v18, 0x0

    .line 173
    .line 174
    move-object/from16 v17, v12

    .line 175
    .line 176
    move-object/from16 v21, v13

    .line 177
    .line 178
    invoke-direct/range {v17 .. v23}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;-><init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v12, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->setEmbeddedCueString(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 186
    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_1
    add-int/lit8 v15, v15, 0x1

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :goto_2
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 193
    .line 194
    .line 195
    :cond_2
    :goto_3
    add-int/lit8 v11, v11, 0x1

    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->sortSmbFile(Ljava/util/List;)Ljava/util/List;

    .line 204
    .line 205
    .line 206
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->sortSmbFile(Ljava/util/List;)Ljava/util/List;

    .line 211
    .line 212
    .line 213
    invoke-interface {v5, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 214
    .line 215
    .line 216
    invoke-interface {v5, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 217
    .line 218
    .line 219
    const-string v0, "dir_list"

    .line 220
    .line 221
    invoke-interface {v2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    const-string v0, "file_list"

    .line 225
    .line 226
    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    const-string v0, "everything"

    .line 230
    .line 231
    invoke-interface {v2, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 232
    .line 233
    .line 234
    const/4 v8, 0x1

    .line 235
    :try_start_3
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->SUCCESS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 236
    .line 237
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 238
    .line 239
    if-eqz v0, :cond_5

    .line 240
    .line 241
    :goto_4
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 242
    .line 243
    .line 244
    goto :goto_6

    .line 245
    :catchall_1
    move-exception v0

    .line 246
    goto :goto_7

    .line 247
    :catch_2
    move-exception v0

    .line 248
    :goto_5
    :try_start_4
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 249
    .line 250
    invoke-static {v3, v0, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    new-instance v3, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    .line 258
    .line 259
    const-string v4, "login error, "

    .line 260
    .line 261
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 276
    .line 277
    .line 278
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 279
    .line 280
    if-eqz v0, :cond_5

    .line 281
    .line 282
    if-eqz v8, :cond_4

    .line 283
    .line 284
    goto :goto_4

    .line 285
    :cond_4
    invoke-interface {v0, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 286
    .line 287
    .line 288
    :cond_5
    :goto_6
    return-void

    .line 289
    :goto_7
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 290
    .line 291
    if-eqz v3, :cond_7

    .line 292
    .line 293
    if-eqz v8, :cond_6

    .line 294
    .line 295
    invoke-interface {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 296
    .line 297
    .line 298
    goto :goto_8

    .line 299
    :cond_6
    invoke-interface {v3, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 300
    .line 301
    .line 302
    :cond_7
    :goto_8
    throw v0
.end method
