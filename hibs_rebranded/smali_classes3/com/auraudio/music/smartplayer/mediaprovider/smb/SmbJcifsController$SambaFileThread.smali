.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SambaFileThread"
.end annotation


# instance fields
.field private callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

.field private mRootName:Ljava/lang/String;

.field private path:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->path:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 9
    .line 10
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->mRootName:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 21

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
    new-instance v0, LXb/j0;

    .line 27
    .line 28
    iget-object v8, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->path:Ljava/lang/String;

    .line 29
    .line 30
    invoke-direct {v0, v8}, LXb/j0;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, LXb/j0;->c0()[LXb/j0;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    array-length v9, v8

    .line 38
    const/4 v10, 0x0

    .line 39
    :goto_0
    if-ge v10, v9, :cond_3

    .line 40
    .line 41
    aget-object v0, v8, v10

    .line 42
    .line 43
    invoke-virtual {v0}, LXb/j0;->C()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    const-string v12, "$/"

    .line 48
    .line 49
    invoke-virtual {v11, v12}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v11
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    if-nez v11, :cond_2

    .line 54
    .line 55
    :try_start_1
    invoke-virtual {v0}, LXb/j0;->S()Z

    .line 56
    .line 57
    .line 58
    move-result v11

    .line 59
    if-eqz v11, :cond_0

    .line 60
    .line 61
    iget-object v11, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 62
    .line 63
    invoke-virtual {v0}, LXb/j0;->F()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    invoke-static {v11, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v16

    .line 71
    new-instance v11, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 72
    .line 73
    invoke-virtual {v0}, LXb/j0;->C()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v15

    .line 77
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->mRootName:Ljava/lang/String;

    .line 78
    .line 79
    const-wide/16 v18, -0x1

    .line 80
    .line 81
    const/4 v14, 0x1

    .line 82
    move-object v13, v11

    .line 83
    move-object/from16 v17, v0

    .line 84
    .line 85
    invoke-direct/range {v13 .. v19}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;-><init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v4, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :catchall_0
    move-exception v0

    .line 93
    goto/16 :goto_6

    .line 94
    .line 95
    :catch_0
    move-exception v0

    .line 96
    goto/16 :goto_4

    .line 97
    .line 98
    :catch_1
    move-exception v0

    .line 99
    goto :goto_2

    .line 100
    :cond_0
    invoke-virtual {v0}, LXb/j0;->C()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v11

    .line 104
    invoke-static {v11}, Lcom/hiby/music/sdk/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v11

    .line 108
    sget-object v12, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 109
    .line 110
    array-length v13, v12

    .line 111
    const/4 v14, 0x0

    .line 112
    :goto_1
    if-ge v14, v13, :cond_2

    .line 113
    .line 114
    aget-object v15, v12, v14

    .line 115
    .line 116
    if-eqz v11, :cond_1

    .line 117
    .line 118
    invoke-virtual {v11, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 119
    .line 120
    .line 121
    move-result v15

    .line 122
    if-eqz v15, :cond_1

    .line 123
    .line 124
    const-string v11, ""

    .line 125
    .line 126
    iget-object v12, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 127
    .line 128
    invoke-virtual {v0}, LXb/j0;->F()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v13

    .line 132
    invoke-static {v12, v13}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v17

    .line 136
    new-instance v12, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 137
    .line 138
    invoke-virtual {v0}, LXb/j0;->C()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v16

    .line 142
    iget-object v13, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->mRootName:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {v0}, LXb/j0;->getContentLength()I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    int-to-long v14, v0

    .line 149
    const/4 v0, 0x0

    .line 150
    move-wide/from16 v19, v14

    .line 151
    .line 152
    move-object v14, v12

    .line 153
    move v15, v0

    .line 154
    move-object/from16 v18, v13

    .line 155
    .line 156
    invoke-direct/range {v14 .. v20}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;-><init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v12, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->setEmbeddedCueString(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch LXb/i0; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 164
    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_1
    add-int/lit8 v14, v14, 0x1

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :goto_2
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 171
    .line 172
    .line 173
    :cond_2
    :goto_3
    add-int/lit8 v10, v10, 0x1

    .line 174
    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->sortSmbFile(Ljava/util/List;)Ljava/util/List;

    .line 182
    .line 183
    .line 184
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->sortSmbFile(Ljava/util/List;)Ljava/util/List;

    .line 189
    .line 190
    .line 191
    invoke-interface {v5, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 192
    .line 193
    .line 194
    invoke-interface {v5, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 195
    .line 196
    .line 197
    const-string v0, "dir_list"

    .line 198
    .line 199
    invoke-interface {v2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    const-string v0, "file_list"

    .line 203
    .line 204
    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    const-string v0, "everything"

    .line 208
    .line 209
    invoke-interface {v2, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    const/4 v7, 0x1

    .line 213
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->SUCCESS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 214
    .line 215
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 216
    .line 217
    if-eqz v0, :cond_5

    .line 218
    .line 219
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 220
    .line 221
    .line 222
    goto :goto_5

    .line 223
    :goto_4
    :try_start_3
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 224
    .line 225
    const/4 v4, 0x0

    .line 226
    invoke-static {v3, v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 227
    .line 228
    .line 229
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 230
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 231
    .line 232
    if-eqz v3, :cond_5

    .line 233
    .line 234
    if-eqz v7, :cond_4

    .line 235
    .line 236
    invoke-interface {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 237
    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_4
    invoke-interface {v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 241
    .line 242
    .line 243
    :cond_5
    :goto_5
    return-void

    .line 244
    :goto_6
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 245
    .line 246
    if-eqz v3, :cond_7

    .line 247
    .line 248
    if-eqz v7, :cond_6

    .line 249
    .line 250
    invoke-interface {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 251
    .line 252
    .line 253
    goto :goto_7

    .line 254
    :cond_6
    invoke-interface {v3, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 255
    .line 256
    .line 257
    :cond_7
    :goto_7
    throw v0
.end method
