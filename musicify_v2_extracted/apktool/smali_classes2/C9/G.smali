.class public final LC9/G;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC9/G$a;
    }
.end annotation


# direct methods
.method public static final a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    const-string v2, "tracks"

    .line 12
    .line 13
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    array-length v2, v1

    .line 28
    move v3, v0

    .line 29
    :goto_0
    if-ge v0, v2, :cond_1

    .line 30
    .line 31
    aget-object v4, v1, v0

    .line 32
    .line 33
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAudioTraits()Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    or-int/2addr v3, v4

    .line 62
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    move v0, v3

    .line 66
    :cond_2
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    const v1, 0x7fffffff

    .line 70
    .line 71
    .line 72
    if-eq v0, v1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-eqz p0, :cond_3

    .line 79
    .line 80
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setAudioTraits(Ljava/lang/Integer;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    return-void
.end method

.method public static final b(Ljava/util/List;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp9/a;",
            ">;)",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    if-eqz p0, :cond_8

    .line 13
    .line 14
    check-cast p0, Ljava/lang/Iterable;

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    move-wide v4, v2

    .line 21
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    if-eqz v6, :cond_7

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    check-cast v6, Lp9/a;

    .line 32
    .line 33
    const-string v7, "id"

    .line 34
    .line 35
    if-eqz v6, :cond_4

    .line 36
    .line 37
    iget-object v8, v6, Lp9/a;->e:Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v8, :cond_4

    .line 40
    .line 41
    sget-object v9, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 42
    .line 43
    const-class v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 44
    .line 45
    invoke-virtual {v9, v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 46
    .line 47
    .line 48
    move-result-object v9

    .line 49
    invoke-static {v8, v9}, LC9/G;->k(Ljava/lang/String;Lvi/d;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    check-cast v8, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    iput-object v1, v6, Lp9/a;->e:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v9, v6, Lp9/a;->d:Ljava/lang/Long;

    .line 58
    .line 59
    if-eqz v9, :cond_1

    .line 60
    .line 61
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 62
    .line 63
    .line 64
    move-result-wide v9

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move-wide v9, v2

    .line 67
    :goto_1
    invoke-static {v4, v5, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 68
    .line 69
    .line 70
    move-result-wide v4

    .line 71
    if-eqz v8, :cond_2

    .line 72
    .line 73
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_2
    iget-object v8, v6, Lp9/a;->a:Ljava/lang/String;

    .line 77
    .line 78
    if-eqz v8, :cond_3

    .line 79
    .line 80
    invoke-virtual {v6}, Lp9/a;->a()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    invoke-static {}, LC9/G;->e()J

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw v1

    .line 91
    :cond_4
    if-eqz v6, :cond_6

    .line 92
    .line 93
    iget-object v8, v6, Lp9/a;->a:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v8, :cond_5

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw v1

    .line 102
    :cond_6
    :goto_2
    if-eqz v6, :cond_0

    .line 103
    .line 104
    invoke-virtual {v6}, Lp9/a;->a()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_7
    move-wide v2, v4

    .line 109
    :cond_8
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    if-nez p0, :cond_9

    .line 114
    .line 115
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 116
    .line 117
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 118
    .line 119
    .line 120
    const/4 p0, 0x0

    .line 121
    new-array p0, p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    check-cast p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 128
    .line 129
    invoke-virtual {v1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {v1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setExpiration(Ljava/lang/Long;)V

    .line 137
    .line 138
    .line 139
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 140
    .line 141
    invoke-virtual {v1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setFromCache(Ljava/lang/Boolean;)V

    .line 142
    .line 143
    .line 144
    :cond_9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 145
    .line 146
    .line 147
    return-object v1
.end method

.method public static final c(Lcom/apple/android/medialibrary/results/d;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/medialibrary/results/d;->f:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    invoke-static {v1}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0x3e8

    .line 10
    .line 11
    int-to-long v2, v2

    .line 12
    iget-wide v4, v0, Lcom/apple/android/medialibrary/results/d;->h:J

    .line 13
    .line 14
    mul-long/2addr v4, v2

    .line 15
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget v7, v0, Lcom/apple/android/medialibrary/results/d;->j:I

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    invoke-virtual {v2, v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPlaylistItemsDownloadedCount(Ljava/lang/Integer;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    instance-of v8, v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 41
    .line 42
    if-eqz v8, :cond_1

    .line 43
    .line 44
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move-object v2, v3

    .line 48
    :goto_0
    if-eqz v2, :cond_3

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    if-eqz v8, :cond_3

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getItemCount()I

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 64
    .line 65
    .line 66
    if-lez v8, :cond_3

    .line 67
    .line 68
    if-ne v7, v8, :cond_2

    .line 69
    .line 70
    const/4 v7, 0x1

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    move v7, v6

    .line 73
    :goto_1
    invoke-virtual {v2, v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 74
    .line 75
    .line 76
    :cond_3
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 77
    .line 78
    if-eqz v2, :cond_5

    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    instance-of v7, v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 85
    .line 86
    if-eqz v7, :cond_4

    .line 87
    .line 88
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    move-object v2, v3

    .line 92
    :goto_2
    if-eqz v2, :cond_6

    .line 93
    .line 94
    invoke-virtual {v2, v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setLibraryDurationInMillis(J)V

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    if-eqz v2, :cond_6

    .line 103
    .line 104
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-virtual {v2, v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDurationInMillis(Ljava/lang/Long;)V

    .line 109
    .line 110
    .line 111
    :cond_6
    :goto_3
    invoke-static/range {p0 .. p1}, LC9/G;->q(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    .line 114
    move-result-object v13

    .line 115
    array-length v0, v13

    .line 116
    if-nez v0, :cond_7

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_7
    invoke-static {v13, v3}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    aget-object v0, v13, v6

    .line 124
    .line 125
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-eqz v0, :cond_8

    .line 130
    .line 131
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-nez v2, :cond_8

    .line 142
    .line 143
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->MUSIC_VIDEOS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 144
    .line 145
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-nez v2, :cond_8

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_8
    const-string v0, "tracks"

    .line 157
    .line 158
    :goto_4
    new-instance v7, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 159
    .line 160
    const/16 v16, 0x0

    .line 161
    .line 162
    const/16 v17, 0x0

    .line 163
    .line 164
    const/4 v8, 0x0

    .line 165
    const/4 v9, 0x0

    .line 166
    const/4 v10, 0x0

    .line 167
    const/4 v11, 0x0

    .line 168
    const/4 v12, 0x0

    .line 169
    const/16 v18, 0x31f

    .line 170
    .line 171
    const/16 v19, 0x0

    .line 172
    .line 173
    move-object/from16 v15, p1

    .line 174
    .line 175
    invoke-direct/range {v7 .. v19}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 176
    .line 177
    .line 178
    new-instance v2, Lkotlin/Pair;

    .line 179
    .line 180
    invoke-direct {v2, v0, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-static {v2}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setRelationships(Ljava/util/Map;)V

    .line 188
    .line 189
    .line 190
    invoke-static {v1}, LC9/G;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 191
    .line 192
    .line 193
    :goto_5
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 194
    .line 195
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 196
    .line 197
    .line 198
    filled-new-array {v1}, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 206
    .line 207
    .line 208
    return-object v0
.end method

.method public static final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)J
    .locals 11

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    if-eqz p0, :cond_3

    .line 8
    .line 9
    const-string v2, "tracks"

    .line 10
    .line 11
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 16
    .line 17
    if-eqz p0, :cond_3

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_3

    .line 24
    .line 25
    array-length v2, p0

    .line 26
    const/4 v3, 0x0

    .line 27
    move-wide v5, v0

    .line 28
    move v4, v3

    .line 29
    :goto_0
    if-ge v3, v2, :cond_2

    .line 30
    .line 31
    aget-object v7, p0, v3

    .line 32
    .line 33
    add-int/lit8 v8, v4, 0x1

    .line 34
    .line 35
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    if-eqz v9, :cond_0

    .line 40
    .line 41
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    if-eqz v9, :cond_0

    .line 46
    .line 47
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v9

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    move-wide v9, v0

    .line 53
    :goto_1
    add-long/2addr v5, v9

    .line 54
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    if-eqz v7, :cond_1

    .line 59
    .line 60
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v7, v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPositionInCatalogPlaylist(Ljava/lang/Integer;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 68
    .line 69
    move v4, v8

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    return-wide v5

    .line 72
    :cond_3
    return-wide v0
.end method

.method public static final e()J
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x3e8

    .line 6
    .line 7
    int-to-long v2, v2

    .line 8
    div-long/2addr v0, v2

    .line 9
    return-wide v0
.end method

.method public static final f()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/util/TimeZone;->getRawOffset()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    int-to-long v0, v0

    .line 14
    sget-object v2, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 15
    .line 16
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    invoke-virtual {v2, v0, v1, v3}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    const-wide/16 v2, 0x0

    .line 23
    .line 24
    cmp-long v2, v0, v2

    .line 25
    .line 26
    if-ltz v2, :cond_0

    .line 27
    .line 28
    const-string v2, "+"

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0

    .line 35
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method

.method public static final g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_2

    .line 7
    .line 8
    const-string v1, "tracks"

    .line 9
    .line 10
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    if-eqz p0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    array-length v1, p0

    .line 25
    move v2, v0

    .line 26
    :goto_0
    if-ge v2, v1, :cond_2

    .line 27
    .line 28
    aget-object v3, p0, v2

    .line 29
    .line 30
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    if-eqz v4, :cond_0

    .line 35
    .line 36
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getExtendedAssetUrls()Ljava/util/Map;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-eqz v5, :cond_0

    .line 55
    .line 56
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Ljava/util/Map$Entry;

    .line 61
    .line 62
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 67
    .line 68
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    check-cast v5, Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_0
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    if-eqz v3, :cond_1

    .line 83
    .line 84
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getExtendedAssetUrls()Ljava/util/Map;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    if-eqz v3, :cond_1

    .line 89
    .line 90
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    const/4 v4, 0x1

    .line 95
    xor-int/2addr v3, v4

    .line 96
    if-ne v3, v4, :cond_1

    .line 97
    .line 98
    return v4

    .line 99
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_2
    return v0
.end method

.method public static final h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;
    .locals 9

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_d

    .line 7
    .line 8
    array-length v1, p0

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_8

    .line 12
    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    new-instance v2, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    array-length v3, p0

    .line 22
    move v4, v1

    .line 23
    :goto_0
    if-ge v4, v3, :cond_3

    .line 24
    .line 25
    aget-object v5, p0, v4

    .line 26
    .line 27
    invoke-virtual {p1, v5}, Lcom/apple/android/music/collection/mediaapi/fragment/m0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    check-cast v6, Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_1

    .line 38
    .line 39
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {p0}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :cond_3
    move-object p0, v2

    .line 50
    check-cast p0, Ljava/util/Collection;

    .line 51
    .line 52
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    move p1, v1

    .line 57
    :goto_1
    if-ge p1, p0, :cond_d

    .line 58
    .line 59
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 64
    .line 65
    instance-of v4, v3, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 66
    .line 67
    if-eqz v4, :cond_4

    .line 68
    .line 69
    move-object v4, v3

    .line 70
    check-cast v4, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 71
    .line 72
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;->catalogId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    if-nez v4, :cond_5

    .line 77
    .line 78
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    :cond_5
    :goto_2
    if-eqz v4, :cond_8

    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-nez v5, :cond_6

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_6
    invoke-virtual {v0, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Ljava/util/Set;

    .line 101
    .line 102
    if-eqz v5, :cond_7

    .line 103
    .line 104
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-interface {v5, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    filled-new-array {v5}, [Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-static {v5}, Lbi/L;->t([Ljava/lang/Object;)Ljava/util/Set;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    :cond_8
    :goto_3
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    if-eqz v3, :cond_9

    .line 132
    .line 133
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getFormerIds()[Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    goto :goto_4

    .line 138
    :cond_9
    const/4 v3, 0x0

    .line 139
    :goto_4
    if-eqz v3, :cond_c

    .line 140
    .line 141
    array-length v4, v3

    .line 142
    move v5, v1

    .line 143
    :goto_5
    if-ge v5, v4, :cond_c

    .line 144
    .line 145
    aget-object v6, v3, v5

    .line 146
    .line 147
    invoke-virtual {v0, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    check-cast v6, Ljava/util/Set;

    .line 152
    .line 153
    if-eqz v6, :cond_a

    .line 154
    .line 155
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object v7

    .line 159
    invoke-interface {v6, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_a
    invoke-static {v3}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    :goto_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-eqz v7, :cond_b

    .line 176
    .line 177
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    check-cast v7, Ljava/lang/String;

    .line 182
    .line 183
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v8

    .line 187
    filled-new-array {v8}, [Ljava/lang/Integer;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    invoke-static {v8}, Lbi/L;->t([Ljava/lang/Object;)Ljava/util/Set;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    invoke-interface {v0, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    goto :goto_6

    .line 199
    :cond_b
    :goto_7
    add-int/lit8 v5, v5, 0x1

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_c
    add-int/lit8 p1, p1, 0x1

    .line 203
    .line 204
    goto/16 :goto_1

    .line 205
    .line 206
    :cond_d
    :goto_8
    return-object v0
.end method

.method public static final i(Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-eqz p0, :cond_3

    .line 11
    .line 12
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-string v0, "0"

    .line 20
    .line 21
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 31
    return p0
.end method

.method public static final j(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 1

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    instance-of p0, p0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public static final k(Ljava/lang/String;Lvi/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lvi/d<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "jsonString"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "classOfT"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 19
    .line 20
    const-string v1, "UTF_8"

    .line 21
    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string v0, "getBytes(...)"

    .line 32
    .line 33
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {v1, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 37
    .line 38
    .line 39
    const-string p0, "<this>"

    .line 40
    .line 41
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p1}, LEg/b;->g(Lvi/d;)Lbk/c;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    sget-object p1, Lx9/a2;->a:Lgk/r;

    .line 51
    .line 52
    invoke-static {p1, p0, v1}, LFd/d;->e(Lgk/r;Lbk/c;Ljava/io/InputStream;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {v1}, Ljava/io/ByteArrayInputStream;->close()V

    .line 57
    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_1
    invoke-static {p1}, Lfk/a0;->c(Lvi/d;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x0

    .line 64
    throw p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    :catch_0
    move-exception p0

    .line 66
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catch_1
    move-exception p0

    .line 71
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    :goto_0
    const/4 p0, 0x0

    .line 75
    return-object p0
.end method

.method public static final l()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "omit[resource]"

    .line 4
    .line 5
    const-string v2, "autos"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v2, "relate[playlists]"

    .line 13
    .line 14
    const-string v3, "curator"

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    filled-new-array {v0, v1}, [Lkotlin/Pair;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public static final m(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 12

    .line 1
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v2, v1

    .line 12
    :goto_0
    check-cast v2, Ljava/util/Collection;

    .line 13
    .line 14
    if-eqz v2, :cond_a

    .line 15
    .line 16
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    goto/16 :goto_8

    .line 23
    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    check-cast v2, Ljava/util/Collection;

    .line 34
    .line 35
    new-array v3, v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 36
    .line 37
    invoke-interface {v2, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move-object v2, v1

    .line 45
    :goto_1
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 46
    .line 47
    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    if-eqz v2, :cond_9

    .line 51
    .line 52
    array-length v4, v2

    .line 53
    if-nez v4, :cond_3

    .line 54
    .line 55
    goto :goto_7

    .line 56
    :cond_3
    array-length v4, v2

    .line 57
    move v5, v0

    .line 58
    :goto_2
    if-ge v5, v4, :cond_9

    .line 59
    .line 60
    aget-object v6, v2, v5

    .line 61
    .line 62
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    if-eqz v7, :cond_5

    .line 67
    .line 68
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-nez v8, :cond_4

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    invoke-interface {v3, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    :cond_5
    :goto_3
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    if-eqz v6, :cond_6

    .line 87
    .line 88
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getFormerIds()[Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    goto :goto_4

    .line 93
    :cond_6
    move-object v6, v1

    .line 94
    :goto_4
    if-eqz v6, :cond_8

    .line 95
    .line 96
    array-length v7, v6

    .line 97
    move v8, v0

    .line 98
    :goto_5
    if-ge v8, v7, :cond_8

    .line 99
    .line 100
    aget-object v9, v6, v8

    .line 101
    .line 102
    invoke-static {v6}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 111
    .line 112
    .line 113
    move-result v10

    .line 114
    if-eqz v10, :cond_7

    .line 115
    .line 116
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v10

    .line 120
    check-cast v10, Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v11

    .line 126
    invoke-interface {v3, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_7
    add-int/lit8 v8, v8, 0x1

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_8
    add-int/lit8 v5, v5, 0x1

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_9
    :goto_7
    move-object v0, v3

    .line 137
    :cond_a
    :goto_8
    if-eqz p0, :cond_b

    .line 138
    .line 139
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setIdsToIndex(Ljava/util/Map;)V

    .line 140
    .line 141
    .line 142
    :cond_b
    return-void
.end method

.method public static final n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 2

    .line 1
    const-string v0, "mediaApiResponse"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v0, v1}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setIdsToIndex(Ljava/util/Map;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static final o(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 1

    .line 1
    const-string v0, "queryResults"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    instance-of v0, p0, Lcom/apple/android/medialibrary/results/d;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, Lcom/apple/android/medialibrary/results/d;

    .line 12
    .line 13
    invoke-static {v0, p2}, LC9/G;->c(Lcom/apple/android/medialibrary/results/d;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p2, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setSvQueryResults(Lcom/apple/android/medialibrary/results/l;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-object p2

    .line 23
    :cond_1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {p0, p2}, LC9/G;->q(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {v0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 33
    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setSvQueryResults(Lcom/apple/android/medialibrary/results/l;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    :cond_2
    return-object v0

    .line 41
    :catch_0
    move-exception p0

    .line 42
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method public static synthetic p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 1

    .line 1
    and-int/lit8 v0, p3, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x4

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    :cond_1
    invoke-static {p0, p1, p2}, LC9/G;->o(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final q(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 4

    .line 1
    const-string v0, "queryResults"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getOffset()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v2, v1

    .line 19
    :goto_0
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getLimit()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/16 p1, 0x64

    .line 27
    .line 28
    :goto_1
    if-lt v2, v0, :cond_2

    .line 29
    .line 30
    new-array p0, v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_2
    sub-int/2addr v0, v2

    .line 34
    if-ge v0, p1, :cond_3

    .line 35
    .line 36
    move p1, v0

    .line 37
    :cond_3
    new-array v0, p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    :goto_2
    if-ge v1, p1, :cond_4

    .line 40
    .line 41
    add-int v3, v1, v2

    .line 42
    .line 43
    invoke-virtual {p0, v3}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {v3}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    aput-object v3, v0, v1

    .line 52
    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    return-object v0
.end method

.method public static final r(Ljava/util/List;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp9/b;",
            ">;)",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    if-eqz p0, :cond_10

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    move-wide v4, v2

    .line 18
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    if-eqz v6, :cond_f

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    check-cast v6, Lp9/b;

    .line 29
    .line 30
    if-eqz v6, :cond_6

    .line 31
    .line 32
    new-instance v7, Lkotlin/jvm/internal/F;

    .line 33
    .line 34
    invoke-direct {v7}, Lkotlin/jvm/internal/F;-><init>()V

    .line 35
    .line 36
    .line 37
    :try_start_0
    iget-object v8, v6, Lp9/b;->i:Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v8, :cond_3

    .line 40
    .line 41
    const-class v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    sget-object v10, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 44
    .line 45
    invoke-virtual {v10, v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 46
    .line 47
    .line 48
    move-result-object v9

    .line 49
    invoke-static {v8, v9}, LC9/G;->k(Ljava/lang/String;Lvi/d;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    move-object v9, v8

    .line 54
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    instance-of v10, v9, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 57
    .line 58
    if-eqz v10, :cond_1

    .line 59
    .line 60
    move-object v10, v9

    .line 61
    check-cast v10, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catch_0
    move-exception v8

    .line 65
    goto :goto_3

    .line 66
    :cond_1
    move-object v10, v1

    .line 67
    :goto_1
    if-eqz v10, :cond_2

    .line 68
    .line 69
    check-cast v9, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 70
    .line 71
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getExpiration()Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    invoke-virtual {v10, v9}, Lcom/apple/android/music/mediaapi/models/Recommendation;->setExpiration(Ljava/lang/Long;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    iput-object v8, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 79
    .line 80
    :cond_3
    iget-object v8, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 81
    .line 82
    if-eqz v8, :cond_5

    .line 83
    .line 84
    iget-object v9, v6, Lp9/b;->h:Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v9, :cond_5

    .line 87
    .line 88
    instance-of v10, v8, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 89
    .line 90
    if-eqz v10, :cond_4

    .line 91
    .line 92
    check-cast v8, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    move-object v8, v1

    .line 96
    :goto_2
    if-eqz v8, :cond_5

    .line 97
    .line 98
    const-class v10, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 99
    .line 100
    sget-object v11, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 101
    .line 102
    invoke-virtual {v11, v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 103
    .line 104
    .line 105
    move-result-object v10

    .line 106
    invoke-static {v9, v10}, LC9/G;->k(Ljava/lang/String;Lvi/d;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 111
    .line 112
    invoke-virtual {v8, v9}, Lcom/apple/android/music/mediaapi/models/Recommendation;->setParentMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    .line 114
    .line 115
    goto :goto_4

    .line 116
    :goto_3
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    :cond_5
    :goto_4
    iget-object v7, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_6
    move-object v7, v1

    .line 125
    :goto_5
    if-eqz v6, :cond_7

    .line 126
    .line 127
    iput-object v1, v6, Lp9/b;->i:Ljava/lang/String;

    .line 128
    .line 129
    :cond_7
    const-string v8, "id"

    .line 130
    .line 131
    if-eqz v7, :cond_b

    .line 132
    .line 133
    iget-object v9, v6, Lp9/b;->g:Ljava/lang/Long;

    .line 134
    .line 135
    if-eqz v9, :cond_8

    .line 136
    .line 137
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 138
    .line 139
    .line 140
    move-result-wide v9

    .line 141
    goto :goto_6

    .line 142
    :cond_8
    move-wide v9, v2

    .line 143
    :goto_6
    invoke-static {v4, v5, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 144
    .line 145
    .line 146
    move-result-wide v4

    .line 147
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    iget-object v6, v6, Lp9/b;->a:Ljava/lang/String;

    .line 151
    .line 152
    if-eqz v6, :cond_a

    .line 153
    .line 154
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    if-eqz v6, :cond_9

    .line 159
    .line 160
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    if-eqz v6, :cond_9

    .line 165
    .line 166
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    :cond_9
    invoke-static {}, LC9/G;->e()J

    .line 170
    .line 171
    .line 172
    invoke-static {}, LC9/G;->e()J

    .line 173
    .line 174
    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :cond_a
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    throw v1

    .line 181
    :cond_b
    if-eqz v6, :cond_d

    .line 182
    .line 183
    iget-object v7, v6, Lp9/b;->a:Ljava/lang/String;

    .line 184
    .line 185
    if-eqz v7, :cond_c

    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_c
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw v1

    .line 192
    :cond_d
    :goto_7
    if-eqz v6, :cond_0

    .line 193
    .line 194
    iget-object v6, v6, Lp9/b;->b:Ljava/lang/String;

    .line 195
    .line 196
    if-eqz v6, :cond_e

    .line 197
    .line 198
    goto/16 :goto_0

    .line 199
    .line 200
    :cond_e
    const-string p0, "type"

    .line 201
    .line 202
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw v1

    .line 206
    :cond_f
    move-wide v2, v4

    .line 207
    :cond_10
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 208
    .line 209
    .line 210
    move-result p0

    .line 211
    if-nez p0, :cond_13

    .line 212
    .line 213
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 214
    .line 215
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 216
    .line 217
    .line 218
    const/4 v4, 0x0

    .line 219
    new-array v5, v4, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 220
    .line 221
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    check-cast v5, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 226
    .line 227
    invoke-virtual {p0, v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 228
    .line 229
    .line 230
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    invoke-virtual {p0, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setExpiration(Ljava/lang/Long;)V

    .line 235
    .line 236
    .line 237
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 238
    .line 239
    invoke-virtual {p0, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setFromCache(Ljava/lang/Boolean;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 247
    .line 248
    if-eqz v2, :cond_11

    .line 249
    .line 250
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 251
    .line 252
    goto :goto_8

    .line 253
    :cond_11
    move-object v0, v1

    .line 254
    :goto_8
    if-eqz v0, :cond_12

    .line 255
    .line 256
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    :cond_12
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

    .line 261
    .line 262
    .line 263
    move-object v1, p0

    .line 264
    :cond_13
    return-object v1
.end method

.method public static s(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/ArrayList;
    .locals 11

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-nez v1, :cond_1

    .line 15
    .line 16
    goto :goto_4

    .line 17
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    array-length v2, v1

    .line 25
    const/4 v3, 0x0

    .line 26
    move v4, v3

    .line 27
    :goto_1
    if-ge v4, v2, :cond_4

    .line 28
    .line 29
    aget-object v5, v1, v4

    .line 30
    .line 31
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    if-eqz v6, :cond_3

    .line 36
    .line 37
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    if-eqz v6, :cond_3

    .line 42
    .line 43
    new-instance v6, Lp9/a;

    .line 44
    .line 45
    invoke-direct {v6}, Lp9/a;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object v7, v6, Lp9/a;->a:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iput-object v7, v6, Lp9/a;->b:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getExpiration()Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    if-eqz v7, :cond_2

    .line 71
    .line 72
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 73
    .line 74
    .line 75
    move-result-wide v7

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    const-wide/16 v7, 0x3c

    .line 78
    .line 79
    :goto_2
    invoke-static {}, LC9/G;->e()J

    .line 80
    .line 81
    .line 82
    move-result-wide v9

    .line 83
    add-long/2addr v9, v7

    .line 84
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    iput-object v7, v6, Lp9/a;->d:Ljava/lang/Long;

    .line 89
    .line 90
    invoke-static {v5}, Lx9/a2;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    iput-object v5, v6, Lp9/a;->e:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    iput-object v5, v6, Lp9/a;->f:Ljava/lang/Integer;

    .line 105
    .line 106
    iput v3, v6, Lp9/a;->c:I

    .line 107
    .line 108
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_3
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_4
    :goto_4
    return-object v0
.end method

.method public static final t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LM6/d;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    :cond_1
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_a

    .line 24
    .line 25
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_a

    .line 36
    .line 37
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->MUSIC_VIDEOS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_a

    .line 48
    .line 49
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->MOVIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    goto/16 :goto_2

    .line 62
    .line 63
    :cond_2
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-nez v2, :cond_9

    .line 74
    .line 75
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_ALBUM:Lcom/apple/android/music/mediaapi/models/Type;

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_3

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 89
    .line 90
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-nez v2, :cond_8

    .line 99
    .line 100
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 101
    .line 102
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_4

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_4
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-eqz v2, :cond_5

    .line 124
    .line 125
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_5
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->GENRES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 129
    .line 130
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-eqz v2, :cond_6

    .line 139
    .line 140
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeGenre:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_6
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->TVSHOWS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 144
    .line 145
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_7

    .line 154
    .line 155
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_7
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_8
    :goto_0
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_9
    :goto_1
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_a
    :goto_2
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 168
    .line 169
    :goto_3
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 170
    .line 171
    if-ne v1, v2, :cond_b

    .line 172
    .line 173
    return-object v0

    .line 174
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    if-eqz v2, :cond_c

    .line 179
    .line 180
    const-wide/16 v3, 0x0

    .line 181
    .line 182
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 183
    .line 184
    .line 185
    move-result-wide v5

    .line 186
    cmp-long v3, v5, v3

    .line 187
    .line 188
    if-eqz v3, :cond_c

    .line 189
    .line 190
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    sget-object p0, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 196
    .line 197
    .line 198
    move-result-wide v2

    .line 199
    new-instance v0, LM6/d;

    .line 200
    .line 201
    invoke-direct {v0, v1, p0, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 202
    .line 203
    .line 204
    return-object v0

    .line 205
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    if-eqz v2, :cond_11

    .line 210
    .line 211
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    if-nez v3, :cond_d

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_d
    invoke-static {v2}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    if-nez v3, :cond_e

    .line 223
    .line 224
    const/4 v3, 0x1

    .line 225
    goto :goto_4

    .line 226
    :cond_e
    const/4 v3, 0x0

    .line 227
    :goto_4
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 228
    .line 229
    if-nez v4, :cond_10

    .line 230
    .line 231
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 232
    .line 233
    if-eqz v4, :cond_f

    .line 234
    .line 235
    if-eqz v3, :cond_f

    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_f
    instance-of v3, p0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 239
    .line 240
    if-eqz v3, :cond_11

    .line 241
    .line 242
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    sget-object p0, LM6/d$b;->ID_TYPE_UNIVERSAL_CLOUD_ID:LM6/d$b;

    .line 246
    .line 247
    new-instance v0, LM6/d;

    .line 248
    .line 249
    invoke-direct {v0, v1, p0, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    return-object v0

    .line 253
    :cond_10
    :goto_5
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    sget-object p0, LM6/d$b;->ID_TYPE_STORE_CLOUD_ID:LM6/d$b;

    .line 257
    .line 258
    new-instance v0, LM6/d;

    .line 259
    .line 260
    invoke-direct {v0, v1, p0, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    return-object v0

    .line 264
    :cond_11
    :goto_6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    if-eqz v2, :cond_17

    .line 269
    .line 270
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    if-nez v3, :cond_12

    .line 275
    .line 276
    goto :goto_7

    .line 277
    :cond_12
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 278
    .line 279
    if-ne v1, p0, :cond_13

    .line 280
    .line 281
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    new-instance v0, LM6/d;

    .line 285
    .line 286
    sget-object v1, LM6/d$b;->ID_TYPE_STORE_CLOUD_ID:LM6/d$b;

    .line 287
    .line 288
    invoke-direct {v0, p0, v1, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    return-object v0

    .line 292
    :cond_13
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    sget-object p0, LM6/d$b;->ID_TYPE_SUBSCRIPTION_STORE_ID:LM6/d$b;

    .line 296
    .line 297
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 298
    .line 299
    if-eq v1, v0, :cond_14

    .line 300
    .line 301
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 302
    .line 303
    if-ne v1, v0, :cond_15

    .line 304
    .line 305
    :cond_14
    sget-object p0, LM6/d$b;->ID_TYPE_STORE_ID:LM6/d$b;

    .line 306
    .line 307
    :cond_15
    invoke-static {v2}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    if-eqz v0, :cond_16

    .line 312
    .line 313
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 314
    .line 315
    .line 316
    move-result-wide v2

    .line 317
    new-instance v0, LM6/d;

    .line 318
    .line 319
    invoke-direct {v0, v1, p0, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 320
    .line 321
    .line 322
    return-object v0

    .line 323
    :cond_16
    new-instance v0, LM6/d;

    .line 324
    .line 325
    invoke-direct {v0, v1, p0, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    return-object v0

    .line 329
    :cond_17
    :goto_7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    if-eqz v2, :cond_18

    .line 334
    .line 335
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    goto :goto_8

    .line 340
    :cond_18
    move-object v2, v0

    .line 341
    :goto_8
    if-eqz v2, :cond_19

    .line 342
    .line 343
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    if-lez v3, :cond_19

    .line 348
    .line 349
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    sget-object p0, LM6/d$b;->ID_TYPE_STORE_CLOUD_ID:LM6/d$b;

    .line 353
    .line 354
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 355
    .line 356
    .line 357
    move-result-wide v2

    .line 358
    new-instance v0, LM6/d;

    .line 359
    .line 360
    invoke-direct {v0, v1, p0, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 361
    .line 362
    .line 363
    return-object v0

    .line 364
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 365
    .line 366
    .line 367
    move-result-object p0

    .line 368
    if-eqz p0, :cond_1a

    .line 369
    .line 370
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object p0

    .line 374
    goto :goto_9

    .line 375
    :cond_1a
    move-object p0, v0

    .line 376
    :goto_9
    if-eqz p0, :cond_1b

    .line 377
    .line 378
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    if-lez v2, :cond_1b

    .line 383
    .line 384
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    invoke-static {v1, p0}, LM6/d;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$e;Ljava/lang/String;)LM6/d;

    .line 388
    .line 389
    .line 390
    move-result-object p0

    .line 391
    return-object p0

    .line 392
    :cond_1b
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    return-object v0
.end method

.method public static final u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_8

    .line 3
    .line 4
    invoke-static {p0}, LC9/G;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LM6/d;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    filled-new-array {v1}, [LM6/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v3, ""

    .line 21
    .line 22
    if-eqz v2, :cond_3

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getFormerIds()[Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_3

    .line 29
    .line 30
    array-length v4, v2

    .line 31
    const/4 v5, 0x0

    .line 32
    :goto_0
    if-ge v5, v4, :cond_3

    .line 33
    .line 34
    aget-object v6, v2, v5

    .line 35
    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    sget-object v7, Lcom/apple/android/music/mediaapi/models/MediaEntityFactory;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntityFactory$Companion;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    if-nez v8, :cond_0

    .line 45
    .line 46
    move-object v8, v3

    .line 47
    :cond_0
    invoke-virtual {v7, v8, v6}, Lcom/apple/android/music/mediaapi/models/MediaEntityFactory$Companion;->createEntity(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object v6, v0

    .line 53
    :goto_1
    invoke-static {v6}, LC9/G;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LM6/d;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-eqz v2, :cond_4

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRedeliveryId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :cond_4
    if-eqz v0, :cond_7

    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_5

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_5
    sget-object v2, Lcom/apple/android/music/mediaapi/models/MediaEntityFactory;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntityFactory$Companion;

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-nez p0, :cond_6

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_6
    move-object v3, p0

    .line 94
    :goto_2
    invoke-virtual {v2, v3, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntityFactory$Companion;->createEntity(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0}, LC9/G;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LM6/d;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-eqz p0, :cond_7

    .line 103
    .line 104
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_7
    :goto_3
    return-object v1

    .line 108
    :cond_8
    return-object v0
.end method

.method public static final v([Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_4

    .line 7
    .line 8
    array-length v1, p0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_4

    .line 11
    .line 12
    aget-object v3, p0, v2

    .line 13
    .line 14
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    if-nez v4, :cond_3

    .line 19
    .line 20
    invoke-static {v3}, LC9/G;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    invoke-static {v4}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    const/4 v4, 0x0

    .line 32
    :goto_1
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    if-eqz v4, :cond_3

    .line 47
    .line 48
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_4
    return-object v0
.end method
