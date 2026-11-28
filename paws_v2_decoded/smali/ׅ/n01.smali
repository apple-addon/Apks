.class public final Lׅ/n01;
.super Landroid/os/Handler;
.source "_"


# instance fields
.field public A:I

.field public final B:Lׅ/ls0;

.field public final X:Lcom/maxmpz/audioplayer/rest/RestProvider;

.field public А:I

.field public final В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public final Х:[Ljava/lang/String;

.field public х:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Landroid/os/Looper;Lׅ/ls0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/n01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    iput-object p3, p0, Lׅ/n01;->B:Lׅ/ls0;

    .line 7
    .line 8
    const/4 p2, -0x1

    .line 9
    iput p2, p0, Lׅ/n01;->A:I

    .line 10
    .line 11
    const-string p2, ""

    .line 12
    .line 13
    filled-new-array {p2, p2}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    iput-object p2, p0, Lׅ/n01;->Х:[Ljava/lang/String;

    .line 18
    .line 19
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 20
    .line 21
    const-string p2, "__RestProvider"

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string p2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    .line 28
    .line 29
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast p1, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 33
    .line 34
    iput-object p1, p0, Lׅ/n01;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final B(Ljava/util/ArrayList;Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/n01;->B:Lׅ/ls0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/fs0;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 8
    .line 9
    invoke-virtual {v1, p2}, Landroid/media/session/MediaSession;->setQueueTitle(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    new-instance p2, Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    add-int/lit8 v3, v3, 0x1

    .line 30
    .line 31
    check-cast v4, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;

    .line 32
    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    iget-wide v4, v4, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;->A:J

    .line 36
    .line 37
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-virtual {p2, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_0

    .line 46
    .line 47
    const-string v6, "Found duplicate queue id: "

    .line 48
    .line 49
    invoke-static {v6, v4, v5}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    new-instance v7, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    const-string v8, "id of each queue item should be unique"

    .line 56
    .line 57
    invoke-direct {v7, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v8, "MediaSessionCompat"

    .line 61
    .line 62
    invoke-static {v8, v6, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 63
    .line 64
    .line 65
    :cond_0
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {p2, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    const-string p2, "queue shouldn\'t have null items"

    .line 76
    .line 77
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p1

    .line 81
    :cond_2
    iget-object p2, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p2, Lׅ/fs0;

    .line 84
    .line 85
    iget-object v0, p2, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 86
    .line 87
    iput-object p1, p2, Lׅ/fs0;->X:Ljava/util/ArrayList;

    .line 88
    .line 89
    new-instance p2, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-direct {p2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    :goto_1
    if-ge v2, v1, :cond_4

    .line 103
    .line 104
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    add-int/lit8 v2, v2, 0x1

    .line 109
    .line 110
    check-cast v3, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;

    .line 111
    .line 112
    iget-object v4, v3, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;->X:Landroid/media/session/MediaSession$QueueItem;

    .line 113
    .line 114
    if-nez v4, :cond_3

    .line 115
    .line 116
    iget-object v4, v3, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;->B:Landroid/support/v4/media/MediaDescriptionCompat;

    .line 117
    .line 118
    invoke-virtual {v4}, Landroid/support/v4/media/MediaDescriptionCompat;->В()Landroid/media/MediaDescription;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    iget-wide v5, v3, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;->A:J

    .line 123
    .line 124
    invoke-static {v4, v5, v6}, Lׅ/ks0;->В(Landroid/media/MediaDescription;J)Landroid/media/session/MediaSession$QueueItem;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    iput-object v4, v3, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;->X:Landroid/media/session/MediaSession$QueueItem;

    .line 129
    .line 130
    :cond_3
    invoke-virtual {p2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_4
    invoke-virtual {v0, p2}, Landroid/media/session/MediaSession;->setQueue(Ljava/util/List;)V

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_6

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_3

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Lׅ/m22;

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, Lׅ/n01;->х:Ljava/util/ArrayList;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget v0, p1, Lׅ/m22;->X:I

    .line 24
    .line 25
    iget v1, p0, Lׅ/n01;->А:I

    .line 26
    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    iget v0, p1, Lׅ/m22;->y:I

    .line 30
    .line 31
    div-int/lit8 v0, v0, 0x28

    .line 32
    .line 33
    iget v1, p0, Lׅ/n01;->A:I

    .line 34
    .line 35
    if-ne v1, v0, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p0, p1}, Lׅ/n01;->В(Lׅ/m22;)Ljava/util/ArrayList;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object p1, p1, Lׅ/m22;->Н:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p0, v0, p1}, Lׅ/n01;->B(Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void

    .line 48
    :cond_3
    iget-object p1, p0, Lׅ/n01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 49
    .line 50
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 51
    .line 52
    iget-object p1, p1, Lׅ/o11;->К:Lׅ/m22;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lׅ/n01;->В(Lׅ/m22;)Ljava/util/ArrayList;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz p1, :cond_4

    .line 59
    .line 60
    iget-object p1, p1, Lׅ/m22;->Н:Ljava/lang/String;

    .line 61
    .line 62
    if-nez p1, :cond_5

    .line 63
    .line 64
    :cond_4
    const-string p1, ""

    .line 65
    .line 66
    :cond_5
    invoke-virtual {p0, v0, p1}, Lׅ/n01;->B(Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_6
    const/4 p1, 0x0

    .line 71
    iput-object p1, p0, Lׅ/n01;->х:Ljava/util/ArrayList;

    .line 72
    .line 73
    const/4 p1, 0x0

    .line 74
    iput p1, p0, Lׅ/n01;->А:I

    .line 75
    .line 76
    const/4 p1, -0x1

    .line 77
    iput p1, p0, Lׅ/n01;->A:I

    .line 78
    .line 79
    return-void
.end method

.method public final В(Lׅ/m22;)Ljava/util/ArrayList;
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v3, "PSMediaSessionQueueHelper"

    .line 6
    .line 7
    iget-object v0, v1, Lׅ/n01;->х:Ljava/util/ArrayList;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/16 v4, 0x28

    .line 14
    .line 15
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, v1, Lׅ/n01;->х:Ljava/util/ArrayList;

    .line 19
    .line 20
    :goto_0
    move-object v4, v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :goto_1
    sget-object v0, Lׅ/p20;->o1:Lׅ/mt1;

    .line 27
    .line 28
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1, v5}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 34
    .line 35
    .line 36
    return-object v4

    .line 37
    :cond_1
    if-nez v2, :cond_2

    .line 38
    .line 39
    goto/16 :goto_10

    .line 40
    .line 41
    :cond_2
    invoke-virtual {v2}, Lׅ/m22;->p()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    goto/16 :goto_10

    .line 48
    .line 49
    :cond_3
    iget v6, v2, Lׅ/m22;->X:I

    .line 50
    .line 51
    iget-object v7, v2, Lׅ/m22;->Z:Lׅ/ie1;

    .line 52
    .line 53
    iget v8, v2, Lׅ/m22;->y:I

    .line 54
    .line 55
    div-int/lit8 v0, v8, 0x28

    .line 56
    .line 57
    mul-int/lit8 v9, v0, 0x28

    .line 58
    .line 59
    iput v0, v1, Lׅ/n01;->A:I

    .line 60
    .line 61
    if-lez v9, :cond_4

    .line 62
    .line 63
    add-int/lit8 v9, v9, -0x1

    .line 64
    .line 65
    const/16 v0, 0x2a

    .line 66
    .line 67
    move v10, v9

    .line 68
    const/16 v9, 0x2a

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    const/16 v0, 0x29

    .line 72
    .line 73
    move v10, v9

    .line 74
    const/16 v9, 0x29

    .line 75
    .line 76
    :goto_2
    iget-object v11, v2, Lׅ/m22;->j:Landroid/net/Uri;

    .line 77
    .line 78
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v12, v1, Lׅ/n01;->Х:[Ljava/lang/String;

    .line 83
    .line 84
    const/4 v13, 0x0

    .line 85
    aput-object v0, v12, v13

    .line 86
    .line 87
    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    aput-object v0, v12, v5

    .line 92
    .line 93
    const/16 v19, 0x0

    .line 94
    .line 95
    :try_start_0
    invoke-virtual {v7}, Lׅ/je1;->U()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v7}, Lׅ/je1;->e()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v14

    .line 103
    invoke-virtual {v7}, Lׅ/je1;->B0()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v15

    .line 107
    invoke-virtual {v7}, Lׅ/je1;->x0()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v13

    .line 111
    const-string v5, "folder_files.updated_at"

    .line 112
    .line 113
    filled-new-array {v0, v14, v15, v13, v5}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v14

    .line 117
    const-string v0, "?,?"

    .line 118
    .line 119
    invoke-virtual {v11}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    const-string v13, "lim"

    .line 124
    .line 125
    invoke-virtual {v5, v13, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 130
    .line 131
    .line 132
    move-result-object v13
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1

    .line 133
    move-object/from16 v16, v12

    .line 134
    .line 135
    const/4 v5, 0x0

    .line 136
    :try_start_1
    iget-object v12, v1, Lׅ/n01;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 137
    .line 138
    const/16 v17, 0x0

    .line 139
    .line 140
    const/16 v18, 0x0

    .line 141
    .line 142
    const/4 v15, 0x0

    .line 143
    invoke-virtual/range {v12 .. v18}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 144
    .line 145
    .line 146
    move-result-object v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 147
    move-object v11, v0

    .line 148
    goto :goto_4

    .line 149
    :catch_0
    move-exception v0

    .line 150
    move-object v11, v13

    .line 151
    goto :goto_3

    .line 152
    :catch_1
    move-exception v0

    .line 153
    const/4 v5, 0x0

    .line 154
    :goto_3
    new-instance v12, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    const-string v13, "uri="

    .line 157
    .line 158
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v11

    .line 168
    invoke-static {v3, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 169
    .line 170
    .line 171
    move-object/from16 v11, v19

    .line 172
    .line 173
    :goto_4
    if-nez v11, :cond_5

    .line 174
    .line 175
    goto/16 :goto_10

    .line 176
    .line 177
    :cond_5
    invoke-interface {v11}, Landroid/database/Cursor;->getCount()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-gtz v0, :cond_6

    .line 182
    .line 183
    goto/16 :goto_10

    .line 184
    .line 185
    :cond_6
    sub-int/2addr v8, v10

    .line 186
    if-ltz v8, :cond_e

    .line 187
    .line 188
    if-ge v8, v0, :cond_e

    .line 189
    .line 190
    iget-object v0, v2, Lׅ/m22;->i:Landroid/net/Uri;

    .line 191
    .line 192
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    new-instance v2, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    const-string v8, ""

    .line 199
    .line 200
    if-nez v0, :cond_7

    .line 201
    .line 202
    move-object v0, v8

    .line 203
    :cond_7
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-static {v2}, Lׅ/vp0;->o(Ljava/lang/StringBuilder;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    invoke-static {v7, v5}, Lׅ/th;->х(Lׅ/rg1;Z)Landroid/net/Uri$Builder;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    if-eqz v7, :cond_8

    .line 218
    .line 219
    invoke-virtual {v7}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    goto :goto_5

    .line 224
    :cond_8
    move-object/from16 v7, v19

    .line 225
    .line 226
    :goto_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 227
    .line 228
    .line 229
    move-result-wide v12

    .line 230
    invoke-static {v12, v13}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v12

    .line 234
    const/4 v13, 0x0

    .line 235
    :goto_6
    :try_start_2
    invoke-interface {v11}, Landroid/database/Cursor;->moveToNext()Z

    .line 236
    .line 237
    .line 238
    move-result v14

    .line 239
    if-eqz v14, :cond_d

    .line 240
    .line 241
    if-ge v13, v9, :cond_d

    .line 242
    .line 243
    invoke-interface {v11, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 244
    .line 245
    .line 246
    move-result-wide v14

    .line 247
    const/4 v5, 0x1

    .line 248
    invoke-interface {v11, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v22

    .line 252
    const/4 v5, 0x2

    .line 253
    invoke-interface {v11, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v23

    .line 257
    const/4 v5, 0x3

    .line 258
    invoke-interface {v11, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 259
    .line 260
    .line 261
    move-result-wide v17

    .line 262
    const/4 v5, 0x4

    .line 263
    invoke-interface {v11, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    if-eqz v7, :cond_c

    .line 268
    .line 269
    move-object/from16 p1, v5

    .line 270
    .line 271
    invoke-virtual {v7}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    if-eqz p1, :cond_a

    .line 276
    .line 277
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 278
    .line 279
    .line 280
    move-result v19

    .line 281
    if-nez v19, :cond_9

    .line 282
    .line 283
    goto :goto_8

    .line 284
    :cond_9
    move-object/from16 v19, p1

    .line 285
    .line 286
    :goto_7
    move-object/from16 p1, v7

    .line 287
    .line 288
    goto :goto_9

    .line 289
    :catchall_0
    move-exception v0

    .line 290
    goto/16 :goto_f

    .line 291
    .line 292
    :catch_2
    move-exception v0

    .line 293
    move-object v9, v8

    .line 294
    goto/16 :goto_d

    .line 295
    .line 296
    :cond_a
    :goto_8
    move-object/from16 v19, v12

    .line 297
    .line 298
    goto :goto_7

    .line 299
    :goto_9
    invoke-static/range {v17 .. v18}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v7

    .line 303
    invoke-virtual {v5, v7}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    const-string v7, "up_at"

    .line 308
    .line 309
    if-nez v19, :cond_b

    .line 310
    .line 311
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 312
    .line 313
    .line 314
    move-result-wide v17

    .line 315
    invoke-static/range {v17 .. v18}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v19

    .line 319
    :cond_b
    move/from16 v17, v9

    .line 320
    .line 321
    move-object/from16 v9, v19

    .line 322
    .line 323
    invoke-virtual {v5, v7, v9}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 324
    .line 325
    .line 326
    move-result-object v5

    .line 327
    invoke-virtual {v5}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 328
    .line 329
    .line 330
    move-result-object v19

    .line 331
    :goto_a
    move-object/from16 v26, v19

    .line 332
    .line 333
    goto :goto_b

    .line 334
    :cond_c
    move-object/from16 p1, v7

    .line 335
    .line 336
    move/from16 v17, v9

    .line 337
    .line 338
    goto :goto_a

    .line 339
    :goto_b
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v2, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v21
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteBlobTooBigException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 349
    add-int v5, v10, v13

    .line 350
    .line 351
    const/16 v7, 0x10

    .line 352
    .line 353
    shl-long/2addr v14, v7

    .line 354
    const/4 v7, 0x1

    .line 355
    add-int/2addr v5, v7

    .line 356
    const v9, 0xffff

    .line 357
    .line 358
    .line 359
    and-int/2addr v5, v9

    .line 360
    move-object v9, v8

    .line 361
    int-to-long v7, v5

    .line 362
    or-long/2addr v7, v14

    .line 363
    :try_start_3
    new-instance v5, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;

    .line 364
    .line 365
    new-instance v20, Landroid/support/v4/media/MediaDescriptionCompat;

    .line 366
    .line 367
    const/16 v28, 0x0

    .line 368
    .line 369
    const/16 v27, 0x0

    .line 370
    .line 371
    const/16 v25, 0x0

    .line 372
    .line 373
    const/16 v24, 0x0

    .line 374
    .line 375
    invoke-direct/range {v20 .. v28}, Landroid/support/v4/media/MediaDescriptionCompat;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroid/os/Bundle;Landroid/net/Uri;)V

    .line 376
    .line 377
    .line 378
    move-object/from16 v14, v20

    .line 379
    .line 380
    invoke-direct {v5, v14, v7, v8}, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;-><init>(Landroid/support/v4/media/MediaDescriptionCompat;J)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteBlobTooBigException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 384
    .line 385
    .line 386
    add-int/lit8 v13, v13, 0x1

    .line 387
    .line 388
    move-object/from16 v7, p1

    .line 389
    .line 390
    move-object v8, v9

    .line 391
    move/from16 v9, v17

    .line 392
    .line 393
    move-object/from16 v19, v26

    .line 394
    .line 395
    const/4 v5, 0x0

    .line 396
    goto/16 :goto_6

    .line 397
    .line 398
    :catch_3
    move-exception v0

    .line 399
    goto :goto_d

    .line 400
    :cond_d
    :goto_c
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 401
    .line 402
    .line 403
    goto :goto_e

    .line 404
    :goto_d
    :try_start_4
    invoke-static {v3, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 405
    .line 406
    .line 407
    goto :goto_c

    .line 408
    :goto_e
    iput v6, v1, Lׅ/n01;->А:I

    .line 409
    .line 410
    return-object v4

    .line 411
    :goto_f
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 412
    .line 413
    .line 414
    throw v0

    .line 415
    :cond_e
    :goto_10
    return-object v4
.end method
