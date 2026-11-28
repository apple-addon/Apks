.class public final Lpa/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lsa/f;

.field public final b:Ljava/lang/String;

.field public c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

.field public final d:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lsa/f;LY9/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpa/d;->a:Lsa/f;

    .line 5
    .line 6
    const-class p1, Lpa/d;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lpa/d;->b:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 23
    .line 24
    new-instance p1, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lpa/d;->d:Ljava/util/ArrayList;

    .line 30
    .line 31
    return-void
.end method

.method public static b(Ljava/lang/String;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V
    .locals 1

    .line 1
    const-string p0, "queue"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string p1, "getContentItemList(...)"

    .line 14
    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p0, Ljava/lang/Iterable;

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTitle()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSubtitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getContentItemList(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast v0, Ljava/lang/Iterable;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    move-object v2, v1

    .line 32
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const-string v4, "getIdentifier(...)"

    .line 43
    .line 44
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 v1, 0x0

    .line 55
    :goto_0
    check-cast v1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 56
    .line 57
    iget-object v0, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v0, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iget-object v1, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 85
    .line 86
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1, v0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setContentItem(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iput-object p1, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 99
    .line 100
    return-void

    .line 101
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    monitor-enter p0

    .line 105
    :try_start_0
    iget-object v0, p0, Lpa/d;->d:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    .line 109
    .line 110
    monitor-exit p0

    .line 111
    return-void

    .line 112
    :catchall_0
    move-exception p1

    .line 113
    monitor-exit p0

    .line 114
    throw p1
.end method

.method public final c(IZZLjava/util/ArrayList;Lgi/c;)Ljava/io/Serializable;
    .locals 17

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    instance-of v1, v0, Lpa/c;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lpa/c;

    .line 9
    .line 10
    iget v2, v1, Lpa/c;->x:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lpa/c;->x:I

    .line 20
    .line 21
    move-object/from16 v2, p0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, Lpa/c;

    .line 25
    .line 26
    move-object/from16 v2, p0

    .line 27
    .line 28
    invoke-direct {v1, v2, v0}, Lpa/c;-><init>(Lpa/d;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v0, v1, Lpa/c;->k:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v4, v1, Lpa/c;->x:I

    .line 36
    .line 37
    const/4 v5, 0x2

    .line 38
    const/4 v6, 0x1

    .line 39
    if-eqz v4, :cond_4

    .line 40
    .line 41
    if-eq v4, v6, :cond_3

    .line 42
    .line 43
    if-ne v4, v5, :cond_2

    .line 44
    .line 45
    iget v2, v1, Lpa/c;->j:I

    .line 46
    .line 47
    iget v4, v1, Lpa/c;->h:I

    .line 48
    .line 49
    iget v7, v1, Lpa/c;->g:I

    .line 50
    .line 51
    iget v8, v1, Lpa/c;->f:I

    .line 52
    .line 53
    iget-boolean v9, v1, Lpa/c;->e:Z

    .line 54
    .line 55
    iget-boolean v10, v1, Lpa/c;->d:Z

    .line 56
    .line 57
    iget-object v11, v1, Lpa/c;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 58
    .line 59
    iget-object v12, v1, Lpa/c;->b:Ljava/util/List;

    .line 60
    .line 61
    check-cast v12, Ljava/util/List;

    .line 62
    .line 63
    iget-object v13, v1, Lpa/c;->a:Lpa/d;

    .line 64
    .line 65
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    move/from16 v16, v8

    .line 69
    .line 70
    move-object v8, v1

    .line 71
    move v1, v9

    .line 72
    move v9, v2

    .line 73
    move-object v2, v13

    .line 74
    move v13, v4

    .line 75
    move-object v4, v12

    .line 76
    move-object v12, v11

    .line 77
    move/from16 v11, v16

    .line 78
    .line 79
    goto/16 :goto_4

    .line 80
    .line 81
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 82
    .line 83
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 84
    .line 85
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v0

    .line 89
    :cond_3
    iget v2, v1, Lpa/c;->j:I

    .line 90
    .line 91
    iget v4, v1, Lpa/c;->h:I

    .line 92
    .line 93
    iget v7, v1, Lpa/c;->g:I

    .line 94
    .line 95
    iget v8, v1, Lpa/c;->f:I

    .line 96
    .line 97
    iget-boolean v9, v1, Lpa/c;->e:Z

    .line 98
    .line 99
    iget-boolean v10, v1, Lpa/c;->d:Z

    .line 100
    .line 101
    iget-object v11, v1, Lpa/c;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 102
    .line 103
    iget-object v12, v1, Lpa/c;->b:Ljava/util/List;

    .line 104
    .line 105
    check-cast v12, Ljava/util/List;

    .line 106
    .line 107
    iget-object v13, v1, Lpa/c;->a:Lpa/d;

    .line 108
    .line 109
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    goto/16 :goto_2

    .line 113
    .line 114
    :cond_4
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const/4 v4, 0x0

    .line 122
    move/from16 v7, p1

    .line 123
    .line 124
    invoke-static {v4, v7}, Lui/j;->n(II)Lui/f;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    const/16 v7, 0x32

    .line 129
    .line 130
    invoke-static {v7, v4}, Lui/j;->m(ILui/f;)Lui/d;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    iget v8, v4, Lui/d;->a:I

    .line 135
    .line 136
    iget v9, v4, Lui/d;->b:I

    .line 137
    .line 138
    iget v4, v4, Lui/d;->c:I

    .line 139
    .line 140
    if-lez v4, :cond_5

    .line 141
    .line 142
    if-le v8, v9, :cond_6

    .line 143
    .line 144
    :cond_5
    if-gez v4, :cond_a

    .line 145
    .line 146
    if-gt v9, v8, :cond_a

    .line 147
    .line 148
    :cond_6
    move v10, v7

    .line 149
    move v11, v8

    .line 150
    move v12, v9

    .line 151
    move-object v7, v0

    .line 152
    move-object v8, v1

    .line 153
    move v9, v4

    .line 154
    move/from16 v0, p2

    .line 155
    .line 156
    move/from16 v1, p3

    .line 157
    .line 158
    move-object/from16 v4, p4

    .line 159
    .line 160
    :goto_1
    sget-object v13, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 161
    .line 162
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 163
    .line 164
    .line 165
    move-result-object v14

    .line 166
    const-string v15, "newBuilder(...)"

    .line 167
    .line 168
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v13, v14}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 172
    .line 173
    .line 174
    move-result-object v13

    .line 175
    sget-object v14, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_PlaybackQueueRequest:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 176
    .line 177
    invoke-virtual {v13, v14}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 178
    .line 179
    .line 180
    sget-object v14, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$Companion;

    .line 181
    .line 182
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    invoke-static {v5, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v14, v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    invoke-virtual {v5, v11}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->setLocation(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5, v10}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->setLength(I)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v5, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->setIncludeMetadata(Z)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v5, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->setIncludeParticipants(Z)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v5, v6}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->setIncludeAvailableArtworkFormats(Z)V

    .line 206
    .line 207
    .line 208
    if-eqz v4, :cond_7

    .line 209
    .line 210
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->getContentItemIdentifiers()Ldh/a;

    .line 211
    .line 212
    .line 213
    move-result-object v14

    .line 214
    move-object v6, v4

    .line 215
    check-cast v6, Ljava/lang/Iterable;

    .line 216
    .line 217
    invoke-virtual {v5, v14, v6}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->addAllContentItemIdentifiers(Ldh/a;Ljava/lang/Iterable;)V

    .line 218
    .line 219
    .line 220
    :cond_7
    sget-object v6, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;

    .line 221
    .line 222
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 223
    .line 224
    .line 225
    move-result-object v14

    .line 226
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v6, v14}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    invoke-static {}, Lsa/e;->a()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 234
    .line 235
    .line 236
    move-result-object v14

    .line 237
    invoke-virtual {v6, v14}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->setClient(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v6}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    invoke-virtual {v5, v6}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 248
    .line 249
    .line 250
    move-result-object v5

    .line 251
    invoke-virtual {v13, v5}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setPlaybackQueueRequest(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v13}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    iput-object v2, v8, Lpa/c;->a:Lpa/d;

    .line 259
    .line 260
    move-object v6, v4

    .line 261
    check-cast v6, Ljava/util/List;

    .line 262
    .line 263
    iput-object v6, v8, Lpa/c;->b:Ljava/util/List;

    .line 264
    .line 265
    iput-object v7, v8, Lpa/c;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 266
    .line 267
    iput-boolean v0, v8, Lpa/c;->d:Z

    .line 268
    .line 269
    iput-boolean v1, v8, Lpa/c;->e:Z

    .line 270
    .line 271
    iput v10, v8, Lpa/c;->f:I

    .line 272
    .line 273
    iput v11, v8, Lpa/c;->g:I

    .line 274
    .line 275
    iput v12, v8, Lpa/c;->h:I

    .line 276
    .line 277
    iput v9, v8, Lpa/c;->j:I

    .line 278
    .line 279
    const/4 v6, 0x1

    .line 280
    iput v6, v8, Lpa/c;->x:I

    .line 281
    .line 282
    iget-object v13, v2, Lpa/d;->a:Lsa/f;

    .line 283
    .line 284
    invoke-static {v5, v13, v8}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    if-ne v5, v3, :cond_8

    .line 289
    .line 290
    goto :goto_3

    .line 291
    :cond_8
    move v13, v12

    .line 292
    move-object v12, v4

    .line 293
    move v4, v13

    .line 294
    move v13, v11

    .line 295
    move-object v11, v7

    .line 296
    move v7, v13

    .line 297
    move-object v13, v2

    .line 298
    move v2, v9

    .line 299
    move v9, v1

    .line 300
    move-object v1, v8

    .line 301
    move v8, v10

    .line 302
    move v10, v0

    .line 303
    move-object v0, v5

    .line 304
    :goto_2
    check-cast v0, LNj/N;

    .line 305
    .line 306
    iput-object v13, v1, Lpa/c;->a:Lpa/d;

    .line 307
    .line 308
    move-object v5, v12

    .line 309
    check-cast v5, Ljava/util/List;

    .line 310
    .line 311
    iput-object v5, v1, Lpa/c;->b:Ljava/util/List;

    .line 312
    .line 313
    iput-object v11, v1, Lpa/c;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 314
    .line 315
    iput-boolean v10, v1, Lpa/c;->d:Z

    .line 316
    .line 317
    iput-boolean v9, v1, Lpa/c;->e:Z

    .line 318
    .line 319
    iput v8, v1, Lpa/c;->f:I

    .line 320
    .line 321
    iput v7, v1, Lpa/c;->g:I

    .line 322
    .line 323
    iput v4, v1, Lpa/c;->h:I

    .line 324
    .line 325
    iput v2, v1, Lpa/c;->j:I

    .line 326
    .line 327
    const/4 v5, 0x2

    .line 328
    iput v5, v1, Lpa/c;->x:I

    .line 329
    .line 330
    invoke-interface {v0, v1}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    if-ne v0, v3, :cond_1

    .line 335
    .line 336
    :goto_3
    return-object v3

    .line 337
    :goto_4
    check-cast v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 338
    .line 339
    iget-object v14, v2, Lpa/d;->b:Ljava/lang/String;

    .line 340
    .line 341
    invoke-virtual {v12}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemList()Ljava/util/List;

    .line 342
    .line 343
    .line 344
    move-result-object v14

    .line 345
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 346
    .line 347
    .line 348
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 349
    .line 350
    .line 351
    move-result-object v14

    .line 352
    invoke-virtual {v14}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 353
    .line 354
    .line 355
    move-result-object v14

    .line 356
    invoke-virtual {v14}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 357
    .line 358
    .line 359
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 360
    .line 361
    .line 362
    move-result-object v14

    .line 363
    invoke-virtual {v14}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 364
    .line 365
    .line 366
    move-result-object v14

    .line 367
    invoke-virtual {v14}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getQueueIdentifier()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {v12, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemList()Ljava/util/List;

    .line 383
    .line 384
    .line 385
    move-result-object v12

    .line 386
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 387
    .line 388
    .line 389
    move-result v12

    .line 390
    if-ge v12, v11, :cond_9

    .line 391
    .line 392
    goto :goto_5

    .line 393
    :cond_9
    if-eq v7, v13, :cond_a

    .line 394
    .line 395
    add-int/2addr v7, v9

    .line 396
    move v12, v7

    .line 397
    move-object v7, v0

    .line 398
    move v0, v10

    .line 399
    move v10, v11

    .line 400
    move v11, v12

    .line 401
    move v12, v13

    .line 402
    goto/16 :goto_1

    .line 403
    .line 404
    :cond_a
    :goto_5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemCount()I

    .line 405
    .line 406
    .line 407
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getQueueIdentifier()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    const-string v1, "build(...)"

    .line 415
    .line 416
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    return-object v0
.end method

.method public final d(ILgi/c;)Ljava/lang/Object;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p2, Lpa/b;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    move-object v1, p2

    .line 7
    check-cast v1, Lpa/b;

    .line 8
    .line 9
    iget v2, v1, Lpa/b;->f:I

    .line 10
    .line 11
    const/high16 v3, -0x80000000

    .line 12
    .line 13
    and-int v4, v2, v3

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    sub-int/2addr v2, v3

    .line 18
    iput v2, v1, Lpa/b;->f:I

    .line 19
    .line 20
    :goto_0
    move-object v7, v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    new-instance v1, Lpa/b;

    .line 23
    .line 24
    invoke-direct {v1, p0, p2}, Lpa/b;-><init>(Lpa/d;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :goto_1
    iget-object p2, v7, Lpa/b;->d:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v7, Lpa/b;->f:I

    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v0, :cond_1

    .line 37
    .line 38
    iget-object p0, v7, Lpa/b;->c:Lkotlin/jvm/internal/F;

    .line 39
    .line 40
    iget-object p1, v7, Lpa/b;->b:Lkotlin/jvm/internal/F;

    .line 41
    .line 42
    iget-object v1, v7, Lpa/b;->a:Lpa/d;

    .line 43
    .line 44
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    monitor-enter p0

    .line 60
    :try_start_0
    iget-object p2, p0, Lpa/d;->d:Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    .line 63
    .line 64
    .line 65
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 66
    .line 67
    monitor-exit p0

    .line 68
    iget-object p2, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 69
    .line 70
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    const-string v2, "getContentItemList(...)"

    .line 75
    .line 76
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    check-cast p2, Ljava/lang/Iterable;

    .line 80
    .line 81
    new-instance v6, Ljava/util/ArrayList;

    .line 82
    .line 83
    const/16 v2, 0xa

    .line 84
    .line 85
    invoke-static {p2, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    invoke-direct {v6, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_3

    .line 101
    .line 102
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 107
    .line 108
    invoke-virtual {v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_3
    const-string p2, "Old queue"

    .line 117
    .line 118
    iget-object v2, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 119
    .line 120
    const-string v3, "prevQueue"

    .line 121
    .line 122
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-static {p2, v2}, Lpa/d;->b(Ljava/lang/String;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 126
    .line 127
    .line 128
    new-instance p2, Lkotlin/jvm/internal/F;

    .line 129
    .line 130
    invoke-direct {p2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 131
    .line 132
    .line 133
    iput-object p0, v7, Lpa/b;->a:Lpa/d;

    .line 134
    .line 135
    iput-object p2, v7, Lpa/b;->b:Lkotlin/jvm/internal/F;

    .line 136
    .line 137
    iput-object p2, v7, Lpa/b;->c:Lkotlin/jvm/internal/F;

    .line 138
    .line 139
    iput v0, v7, Lpa/b;->f:I

    .line 140
    .line 141
    const/4 v4, 0x1

    .line 142
    const/4 v5, 0x1

    .line 143
    move-object v2, p0

    .line 144
    move v3, p1

    .line 145
    invoke-virtual/range {v2 .. v7}, Lpa/d;->c(IZZLjava/util/ArrayList;Lgi/c;)Ljava/io/Serializable;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    if-ne p0, v1, :cond_4

    .line 150
    .line 151
    return-object v1

    .line 152
    :cond_4
    move-object p1, p2

    .line 153
    move-object v1, v2

    .line 154
    move-object p2, p0

    .line 155
    move-object p0, p1

    .line 156
    :goto_3
    iput-object p2, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 157
    .line 158
    const-string p0, "Downloaded queue"

    .line 159
    .line 160
    iget-object p2, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 163
    .line 164
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    invoke-static {p0, p2}, Lpa/d;->b(Ljava/lang/String;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 168
    .line 169
    .line 170
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 175
    .line 176
    .line 177
    move-result p0

    .line 178
    const/4 p2, 0x0

    .line 179
    move v2, p2

    .line 180
    :goto_4
    if-ge v2, p0, :cond_10

    .line 181
    .line 182
    new-instance v3, Lkotlin/jvm/internal/F;

    .line 183
    .line 184
    invoke-direct {v3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 185
    .line 186
    .line 187
    iget-object v4, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v4, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 190
    .line 191
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    iput-object v4, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 200
    .line 201
    iget-object v4, v1, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 202
    .line 203
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    const-string v5, "getContentItemList(...)"

    .line 208
    .line 209
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    check-cast v4, Ljava/lang/Iterable;

    .line 213
    .line 214
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    if-eqz v5, :cond_6

    .line 223
    .line 224
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    move-object v6, v5

    .line 229
    check-cast v6, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 230
    .line 231
    invoke-virtual {v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v6

    .line 235
    iget-object v7, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast v7, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 238
    .line 239
    invoke-virtual {v7}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v7

    .line 243
    const-string v8, "getIdentifier(...)"

    .line 244
    .line 245
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v6, v7}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    if-nez v6, :cond_5

    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_6
    const/4 v5, 0x0

    .line 256
    :goto_5
    check-cast v5, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 257
    .line 258
    if-eqz v5, :cond_f

    .line 259
    .line 260
    iget-object v4, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 261
    .line 262
    const-string v6, "element"

    .line 263
    .line 264
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    check-cast v4, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 268
    .line 269
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    invoke-virtual {v5, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    const-string v5, "build(...)"

    .line 282
    .line 283
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    iput-object v4, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 287
    .line 288
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasAssociatedParticipantIdentifier()Z

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    if-nez v5, :cond_7

    .line 293
    .line 294
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    goto/16 :goto_8

    .line 298
    .line 299
    :cond_7
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasAssociatedParticipantIdentifier()Z

    .line 300
    .line 301
    .line 302
    move-result v5

    .line 303
    const-string v6, "newBuilder(...)"

    .line 304
    .line 305
    if-eqz v5, :cond_8

    .line 306
    .line 307
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    const-string v7, "getAssociatedParticipantIdentifier(...)"

    .line 312
    .line 313
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    const-string v7, "sp."

    .line 317
    .line 318
    invoke-static {v5, v7, v0}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 319
    .line 320
    .line 321
    move-result v5

    .line 322
    if-eqz v5, :cond_8

    .line 323
    .line 324
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 325
    .line 326
    .line 327
    move-result-object v5

    .line 328
    sget-object v7, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl$Companion;

    .line 329
    .line 330
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 331
    .line 332
    .line 333
    move-result-object v8

    .line 334
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v7, v8}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;

    .line 338
    .line 339
    .line 340
    move-result-object v7

    .line 341
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    invoke-virtual {v7, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;->setParticipantIdentifier(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v7}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    invoke-virtual {v5, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeMetadata(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    :cond_8
    iget-object v5, v1, Lpa/d;->a:Lsa/f;

    .line 361
    .line 362
    iget-object v5, v5, Lsa/f;->l:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 363
    .line 364
    const-string v7, "queueAttributions"

    .line 365
    .line 366
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getParticipantsList()Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v7

    .line 373
    const-string v8, "getParticipantsList(...)"

    .line 374
    .line 375
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    check-cast v7, Ljava/lang/Iterable;

    .line 379
    .line 380
    new-instance v8, Ljava/util/ArrayList;

    .line 381
    .line 382
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 383
    .line 384
    .line 385
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 386
    .line 387
    .line 388
    move-result-object v7

    .line 389
    :cond_9
    :goto_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 390
    .line 391
    .line 392
    move-result v9

    .line 393
    if-eqz v9, :cond_b

    .line 394
    .line 395
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v9

    .line 399
    move-object v10, v9

    .line 400
    check-cast v10, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;

    .line 401
    .line 402
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v11

    .line 406
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v12

    .line 410
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    move-result v11

    .line 414
    if-nez v11, :cond_a

    .line 415
    .line 416
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentity()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;

    .line 417
    .line 418
    .line 419
    move-result-object v10

    .line 420
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;->getIdentifier()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v10

    .line 424
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v11

    .line 428
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v10

    .line 432
    if-eqz v10, :cond_9

    .line 433
    .line 434
    :cond_a
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    goto :goto_6

    .line 438
    :cond_b
    invoke-static {v8}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v7

    .line 442
    check-cast v7, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;

    .line 443
    .line 444
    if-eqz v7, :cond_e

    .line 445
    .line 446
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 447
    .line 448
    .line 449
    move-result-object v4

    .line 450
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl$Companion;

    .line 451
    .line 452
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 453
    .line 454
    .line 455
    move-result-object v8

    .line 456
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v5, v8}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;

    .line 460
    .line 461
    .line 462
    move-result-object v5

    .line 463
    invoke-virtual {v7}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentity()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;

    .line 464
    .line 465
    .line 466
    move-result-object v6

    .line 467
    invoke-virtual {v6}, Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;->getDisplayName()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    if-nez v6, :cond_c

    .line 472
    .line 473
    const-string v6, ""

    .line 474
    .line 475
    :cond_c
    invoke-virtual {v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;->setParticipantName(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v7}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentity()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;

    .line 479
    .line 480
    .line 481
    move-result-object v6

    .line 482
    invoke-virtual {v6}, Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;->getIdentifier()Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v6

    .line 486
    invoke-virtual {v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;->setParticipantIdentifier(Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v7}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentity()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;

    .line 490
    .line 491
    .line 492
    move-result-object v6

    .line 493
    invoke-virtual {v6}, Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;->getType()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf$UserIdentityType;

    .line 494
    .line 495
    .line 496
    move-result-object v6

    .line 497
    sget-object v7, Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf$UserIdentityType;->ResolvableIdentity:Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf$UserIdentityType;

    .line 498
    .line 499
    if-ne v6, v7, :cond_d

    .line 500
    .line 501
    move v6, v0

    .line 502
    goto :goto_7

    .line 503
    :cond_d
    move v6, p2

    .line 504
    :goto_7
    invoke-virtual {v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;->setIsResolvableParticipant(Z)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    invoke-virtual {v4, v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeMetadata(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    const-string v5, "build(...)"

    .line 520
    .line 521
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 522
    .line 523
    .line 524
    goto :goto_8

    .line 525
    :cond_e
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getParticipantsCount()I

    .line 526
    .line 527
    .line 528
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    :goto_8
    iput-object v4, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 535
    .line 536
    iget-object v4, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 537
    .line 538
    check-cast v4, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 539
    .line 540
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 541
    .line 542
    .line 543
    move-result-object v4

    .line 544
    iget-object v3, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 545
    .line 546
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 547
    .line 548
    invoke-virtual {v4, v2, v3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setContentItem(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 553
    .line 554
    .line 555
    move-result-object v3

    .line 556
    iput-object v3, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 557
    .line 558
    :cond_f
    add-int/2addr v2, v0

    .line 559
    goto/16 :goto_4

    .line 560
    .line 561
    :cond_10
    const-string p0, "Processed queue"

    .line 562
    .line 563
    iget-object p2, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 564
    .line 565
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 566
    .line 567
    invoke-static {p0, p2}, Lpa/d;->b(Ljava/lang/String;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 568
    .line 569
    .line 570
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 571
    .line 572
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 573
    .line 574
    iput-object p0, v1, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 575
    .line 576
    monitor-enter v1

    .line 577
    :try_start_1
    iget-object p0, v1, Lpa/d;->d:Ljava/util/ArrayList;

    .line 578
    .line 579
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 580
    .line 581
    .line 582
    iget-object p0, v1, Lpa/d;->d:Ljava/util/ArrayList;

    .line 583
    .line 584
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 585
    .line 586
    .line 587
    move-result-object p0

    .line 588
    check-cast p0, Ljava/lang/Iterable;

    .line 589
    .line 590
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 591
    .line 592
    .line 593
    move-result-object p0

    .line 594
    :goto_9
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 595
    .line 596
    .line 597
    move-result p2

    .line 598
    if-eqz p2, :cond_11

    .line 599
    .line 600
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object p2

    .line 604
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 605
    .line 606
    invoke-virtual {v1, p2}, Lpa/d;->a(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 607
    .line 608
    .line 609
    goto :goto_9

    .line 610
    :catchall_0
    move-exception v0

    .line 611
    move-object p0, v0

    .line 612
    goto :goto_a

    .line 613
    :cond_11
    iget-object p0, v1, Lpa/d;->d:Ljava/util/ArrayList;

    .line 614
    .line 615
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 616
    .line 617
    .line 618
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 619
    .line 620
    monitor-exit v1

    .line 621
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 622
    .line 623
    return-object p0

    .line 624
    :goto_a
    monitor-exit v1

    .line 625
    throw p0

    .line 626
    :catchall_1
    move-exception v0

    .line 627
    move-object v2, p0

    .line 628
    move-object p0, v0

    .line 629
    monitor-exit v2

    .line 630
    throw p0
.end method
