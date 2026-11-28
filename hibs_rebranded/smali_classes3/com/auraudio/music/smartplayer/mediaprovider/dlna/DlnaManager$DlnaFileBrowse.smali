.class public Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;
.super Lorg/teleal/cling/support/contentdirectory/callback/Browse;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DlnaFileBrowse"
.end annotation


# instance fields
.field private callback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;

.field private dlnaItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

.field private service:Lorg/teleal/cling/model/meta/Service;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Lorg/teleal/cling/model/meta/Service;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;)V
    .locals 9

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->getContainer()Lorg/teleal/cling/support/model/container/Container;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lorg/teleal/cling/support/model/DIDLObject;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    sget-object v3, Lorg/teleal/cling/support/model/BrowseFlag;->DIRECT_CHILDREN:Lorg/teleal/cling/support/model/BrowseFlag;

    .line 12
    .line 13
    new-instance p1, Lorg/teleal/cling/support/model/SortCriterion;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    const-string v1, "dc:title"

    .line 17
    .line 18
    invoke-direct {p1, v0, v1}, Lorg/teleal/cling/support/model/SortCriterion;-><init>(ZLjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-array v8, v0, [Lorg/teleal/cling/support/model/SortCriterion;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    aput-object p1, v8, v0

    .line 25
    .line 26
    const-string v4, "*"

    .line 27
    .line 28
    const-wide/16 v5, 0x0

    .line 29
    .line 30
    const/4 v7, 0x0

    .line 31
    move-object v0, p0

    .line 32
    move-object v1, p2

    .line 33
    invoke-direct/range {v0 .. v8}, Lorg/teleal/cling/support/contentdirectory/callback/Browse;-><init>(Lorg/teleal/cling/model/meta/Service;Ljava/lang/String;Lorg/teleal/cling/support/model/BrowseFlag;Ljava/lang/String;JLjava/lang/Long;[Lorg/teleal/cling/support/model/SortCriterion;)V

    .line 34
    .line 35
    .line 36
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->service:Lorg/teleal/cling/model/meta/Service;

    .line 37
    .line 38
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->dlnaItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 39
    .line 40
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public failure(Lorg/teleal/cling/model/action/ActionInvocation;Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->dlnaItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 27
    .line 28
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;

    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    invoke-interface {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;->onFail(Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void

    .line 56
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    throw p1
.end method

.method public received(Lorg/teleal/cling/model/action/ActionInvocation;Lorg/teleal/cling/support/model/DIDLContent;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "tag-s DlnaFileBrowse received,didlContent:"

    .line 11
    .line 12
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual/range {p2 .. p2}, Lorg/teleal/cling/support/model/DIDLContent;->getContainers()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v9, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v10, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v11, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 50
    .line 51
    .line 52
    const/4 v12, 0x0

    .line 53
    :try_start_0
    invoke-virtual/range {p2 .. p2}, Lorg/teleal/cling/support/model/DIDLContent;->getContainers()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v13

    .line 61
    :goto_0
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_0

    .line 66
    .line 67
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    check-cast v3, Lorg/teleal/cling/support/model/container/Container;

    .line 72
    .line 73
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 74
    .line 75
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->service:Lorg/teleal/cling/model/meta/Service;

    .line 76
    .line 77
    iget-object v6, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->dlnaItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 78
    .line 79
    invoke-direct {v4, v3, v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;-><init>(Lorg/teleal/cling/support/model/container/Container;Lorg/teleal/cling/model/meta/Service;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v10, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 86
    .line 87
    iget-object v8, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;

    .line 88
    .line 89
    move-object v4, v9

    .line 90
    move-object v5, v10

    .line 91
    move-object v6, v11

    .line 92
    move-object v7, v0

    .line 93
    invoke-static/range {v3 .. v8}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception v0

    .line 98
    goto/16 :goto_c

    .line 99
    .line 100
    :catch_0
    move-exception v0

    .line 101
    goto/16 :goto_8

    .line 102
    .line 103
    :cond_0
    invoke-virtual/range {p2 .. p2}, Lorg/teleal/cling/support/model/DIDLContent;->getItems()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v13

    .line 111
    :cond_1
    :goto_1
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-eqz v3, :cond_9

    .line 116
    .line 117
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    check-cast v3, Lorg/teleal/cling/support/model/item/Item;

    .line 122
    .line 123
    invoke-virtual {v3}, Lorg/teleal/cling/support/model/DIDLObject;->getFirstResource()Lorg/teleal/cling/support/model/Res;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    if-eqz v4, :cond_1

    .line 128
    .line 129
    invoke-virtual {v3}, Lorg/teleal/cling/support/model/DIDLObject;->getFirstResource()Lorg/teleal/cling/support/model/Res;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v5}, Lorg/teleal/cling/support/model/Res;->getProtocolInfo()Lorg/teleal/cling/support/model/ProtocolInfo;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-virtual {v5}, Lorg/teleal/cling/support/model/ProtocolInfo;->getContentFormat()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    sget-object v6, Lcom/auraudio/music/smartplayer/utils/RecorderL;->mimeTypeArray_File:[Ljava/lang/String;

    .line 142
    .line 143
    array-length v7, v6

    .line 144
    const/4 v8, 0x0

    .line 145
    const/4 v14, 0x0

    .line 146
    :goto_2
    if-ge v14, v7, :cond_3

    .line 147
    .line 148
    aget-object v15, v6, v14

    .line 149
    .line 150
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 151
    .line 152
    .line 153
    move-result v16

    .line 154
    if-nez v16, :cond_2

    .line 155
    .line 156
    invoke-virtual {v15, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result v15

    .line 160
    if-eqz v15, :cond_2

    .line 161
    .line 162
    const/4 v6, 0x1

    .line 163
    goto :goto_3

    .line 164
    :cond_2
    add-int/lit8 v14, v14, 0x1

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_3
    const/4 v6, 0x0

    .line 168
    :goto_3
    if-nez v6, :cond_4

    .line 169
    .line 170
    iget-object v6, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 171
    .line 172
    invoke-virtual {v4}, Lorg/teleal/cling/support/model/Res;->getValue()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-static {v6, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Ljava/lang/String;)Z

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    :cond_4
    if-nez v6, :cond_7

    .line 181
    .line 182
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v4, v5}, Landroid/webkit/MimeTypeMap;->getExtensionFromMimeType(Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 191
    .line 192
    .line 193
    move-result v7

    .line 194
    if-eqz v7, :cond_5

    .line 195
    .line 196
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/RecorderL;->getExtensionForMineType(Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    :cond_5
    sget-object v7, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 201
    .line 202
    array-length v14, v7

    .line 203
    :goto_4
    if-ge v8, v14, :cond_7

    .line 204
    .line 205
    aget-object v15, v7, v8

    .line 206
    .line 207
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 208
    .line 209
    .line 210
    move-result v16

    .line 211
    if-nez v16, :cond_6

    .line 212
    .line 213
    invoke-virtual {v15, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 214
    .line 215
    .line 216
    move-result v15

    .line 217
    if-eqz v15, :cond_6

    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_7
    if-eqz v6, :cond_8

    .line 224
    .line 225
    :goto_5
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 226
    .line 227
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->service:Lorg/teleal/cling/model/meta/Service;

    .line 228
    .line 229
    iget-object v6, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->dlnaItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 230
    .line 231
    invoke-direct {v4, v3, v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;-><init>(Lorg/teleal/cling/support/model/item/Item;Lorg/teleal/cling/model/meta/Service;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;)V

    .line 232
    .line 233
    .line 234
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 235
    .line 236
    .line 237
    const-string v3, ""

    .line 238
    .line 239
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->setEmbeddedCueString(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    invoke-interface {v9, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 246
    .line 247
    iget-object v8, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;

    .line 248
    .line 249
    move-object v4, v9

    .line 250
    move-object v5, v10

    .line 251
    move-object v6, v11

    .line 252
    move-object v7, v0

    .line 253
    invoke-static/range {v3 .. v8}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;)V

    .line 254
    .line 255
    .line 256
    goto/16 :goto_1

    .line 257
    .line 258
    :cond_8
    const-string v4, "DlnaManager"

    .line 259
    .line 260
    new-instance v6, Ljava/lang/StringBuilder;

    .line 261
    .line 262
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 263
    .line 264
    .line 265
    const-string v7, "dlna item name: "

    .line 266
    .line 267
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v3}, Lorg/teleal/cling/support/model/DIDLObject;->getTitle()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    const-string v3, " is not support MimeType "

    .line 278
    .line 279
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    invoke-static {v4, v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 290
    .line 291
    .line 292
    goto/16 :goto_1

    .line 293
    .line 294
    :cond_9
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->dlnaItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 295
    .line 296
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 301
    .line 302
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Landroid/util/LruCache;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    invoke-virtual {v3, v2, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 310
    .line 311
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    monitor-enter v3

    .line 316
    :try_start_1
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 317
    .line 318
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    invoke-interface {v4, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v4

    .line 326
    if-eqz v4, :cond_a

    .line 327
    .line 328
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 329
    .line 330
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    invoke-interface {v4, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 338
    .line 339
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    .line 344
    .line 345
    .line 346
    goto :goto_6

    .line 347
    :catchall_1
    move-exception v0

    .line 348
    goto :goto_7

    .line 349
    :cond_a
    :goto_6
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 350
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;

    .line 351
    .line 352
    if-eqz v2, :cond_c

    .line 353
    .line 354
    invoke-interface {v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 355
    .line 356
    .line 357
    goto :goto_a

    .line 358
    :goto_7
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 359
    throw v0

    .line 360
    :goto_8
    :try_start_3
    new-instance v3, Ljava/lang/StringBuilder;

    .line 361
    .line 362
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 363
    .line 364
    .line 365
    const-string v4, "Creating DIDL tree nodes failed: "

    .line 366
    .line 367
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    new-instance v3, Lorg/teleal/cling/model/action/ActionException;

    .line 381
    .line 382
    sget-object v4, Lorg/teleal/cling/model/types/ErrorCode;->ACTION_FAILED:Lorg/teleal/cling/model/types/ErrorCode;

    .line 383
    .line 384
    new-instance v5, Ljava/lang/StringBuilder;

    .line 385
    .line 386
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 387
    .line 388
    .line 389
    const-string v6, "Can\'t create list childs: "

    .line 390
    .line 391
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v5

    .line 401
    invoke-direct {v3, v4, v5, v0}, Lorg/teleal/cling/model/action/ActionException;-><init>(Lorg/teleal/cling/model/types/ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v2, v3}, Lorg/teleal/cling/model/action/ActionInvocation;->setFailure(Lorg/teleal/cling/model/action/ActionException;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v1, v2, v12}, Lorg/teleal/cling/controlpoint/ActionCallback;->failure(Lorg/teleal/cling/model/action/ActionInvocation;Lorg/teleal/cling/model/message/UpnpResponse;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 408
    .line 409
    .line 410
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->dlnaItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 411
    .line 412
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 417
    .line 418
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 419
    .line 420
    .line 421
    move-result-object v2

    .line 422
    monitor-enter v2

    .line 423
    :try_start_4
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 424
    .line 425
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 426
    .line 427
    .line 428
    move-result-object v3

    .line 429
    invoke-interface {v3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v3

    .line 433
    if-eqz v3, :cond_b

    .line 434
    .line 435
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 436
    .line 437
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 438
    .line 439
    .line 440
    move-result-object v3

    .line 441
    invoke-interface {v3, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 445
    .line 446
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 451
    .line 452
    .line 453
    goto :goto_9

    .line 454
    :catchall_2
    move-exception v0

    .line 455
    goto :goto_b

    .line 456
    :cond_b
    :goto_9
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 457
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;

    .line 458
    .line 459
    if-eqz v0, :cond_c

    .line 460
    .line 461
    const-string v2, "error"

    .line 462
    .line 463
    invoke-interface {v0, v12, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;->onFail(Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    :cond_c
    :goto_a
    return-void

    .line 467
    :goto_b
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 468
    throw v0

    .line 469
    :goto_c
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->dlnaItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 470
    .line 471
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v2

    .line 475
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 476
    .line 477
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 478
    .line 479
    .line 480
    move-result-object v3

    .line 481
    monitor-enter v3

    .line 482
    :try_start_6
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 483
    .line 484
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    invoke-interface {v4, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    move-result v4

    .line 492
    if-eqz v4, :cond_d

    .line 493
    .line 494
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 495
    .line 496
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    invoke-interface {v4, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 504
    .line 505
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 506
    .line 507
    .line 508
    move-result-object v2

    .line 509
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    .line 510
    .line 511
    .line 512
    goto :goto_d

    .line 513
    :catchall_3
    move-exception v0

    .line 514
    goto :goto_e

    .line 515
    :cond_d
    :goto_d
    monitor-exit v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 516
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;

    .line 517
    .line 518
    if-eqz v2, :cond_e

    .line 519
    .line 520
    const-string v3, "error"

    .line 521
    .line 522
    invoke-interface {v2, v12, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;->onFail(Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    :cond_e
    throw v0

    .line 526
    :goto_e
    :try_start_7
    monitor-exit v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 527
    throw v0
.end method

.method public updateStatus(Lorg/teleal/cling/support/contentdirectory/callback/Browse$Status;)V
    .locals 0

    .line 1
    const-string p1, "tag-s DlnaFileBrowse updateStatus"

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
