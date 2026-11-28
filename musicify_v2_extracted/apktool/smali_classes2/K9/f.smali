.class public final LK9/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LK9/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LK9/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LK9/f;->a:LK9/f;

    .line 7
    .line 8
    return-void
.end method

.method public static a(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)Lo8/a$a;
    .locals 8

    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v0, "toString(...)"

    .line 10
    .line 11
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object v0, v1

    .line 56
    :goto_0
    if-nez v0, :cond_3

    .line 57
    .line 58
    invoke-static {p0, p3}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    check-cast p3, Ljava/lang/Long;

    .line 63
    .line 64
    invoke-static {p0, p4}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Ljava/lang/Long;

    .line 69
    .line 70
    const-wide/16 v4, 0x0

    .line 71
    .line 72
    if-nez p3, :cond_1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 76
    .line 77
    .line 78
    move-result-wide v6

    .line 79
    cmp-long v6, v6, v4

    .line 80
    .line 81
    if-eqz v6, :cond_5

    .line 82
    .line 83
    :goto_1
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    if-eqz p3, :cond_2

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_2
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    :cond_3
    :goto_2
    move-object v4, v0

    .line 97
    goto :goto_6

    .line 98
    :cond_4
    move-object v4, v1

    .line 99
    goto :goto_6

    .line 100
    :cond_5
    :goto_3
    if-eqz p2, :cond_8

    .line 101
    .line 102
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-eqz p2, :cond_8

    .line 107
    .line 108
    invoke-static {p2}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    if-eqz p2, :cond_8

    .line 113
    .line 114
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 115
    .line 116
    .line 117
    move-result-wide v6

    .line 118
    cmp-long p3, v6, v4

    .line 119
    .line 120
    if-lez p3, :cond_6

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_6
    move-object p2, v1

    .line 124
    :goto_4
    if-eqz p2, :cond_8

    .line 125
    .line 126
    invoke-virtual {p2}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    if-nez p2, :cond_7

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_7
    move-object v4, p2

    .line 134
    goto :goto_6

    .line 135
    :cond_8
    :goto_5
    if-eqz v0, :cond_4

    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    goto :goto_2

    .line 142
    :goto_6
    if-nez v4, :cond_9

    .line 143
    .line 144
    return-object v1

    .line 145
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-static {p2}, LGj/r;->i(Ljava/lang/Long;)Ljava/lang/Long;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    if-nez p2, :cond_a

    .line 154
    .line 155
    invoke-static {p0, p4}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    check-cast p0, Ljava/lang/Long;

    .line 160
    .line 161
    invoke-static {p0}, LGj/r;->i(Ljava/lang/Long;)Ljava/lang/Long;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    :cond_a
    move-object v5, p2

    .line 166
    new-instance p3, LK9/g;

    .line 167
    .line 168
    move-object v6, p1

    .line 169
    move-object v1, p3

    .line 170
    invoke-direct/range {v1 .. v6}, LK9/g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 171
    .line 172
    .line 173
    move-object p1, v2

    .line 174
    move-object p2, v3

    .line 175
    invoke-interface {p5, v4, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    if-nez v5, :cond_b

    .line 179
    .line 180
    invoke-virtual {p7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    goto :goto_7

    .line 184
    :cond_b
    invoke-interface {p6, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    :goto_7
    new-instance p0, Lo8/a$a;

    .line 188
    .line 189
    sget-object p4, Lo8/f$c;->a:Lo8/f$c;

    .line 190
    .line 191
    const/4 p5, 0x0

    .line 192
    invoke-direct/range {p0 .. p5}, Lo8/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lo8/f;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    return-object p0
.end method

.method public static b(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LEe/f;Z)LK9/h;
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getPlaylistEditRevisionStackMaxSize()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v2, v3

    .line 22
    :goto_0
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-lez v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    :goto_1
    move v9, v2

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    const/16 v2, 0x12c

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :goto_2
    new-instance v12, Lo8/i;

    .line 40
    .line 41
    if-lez v9, :cond_1d

    .line 42
    .line 43
    new-instance v4, Lo8/e;

    .line 44
    .line 45
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 46
    .line 47
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 51
    .line 52
    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    new-instance v7, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    new-instance v8, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-direct/range {v4 .. v9}, Lo8/e;-><init>(Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;I)V

    .line 66
    .line 67
    .line 68
    invoke-direct {v12, v4}, Lo8/i;-><init>(Lo8/e;)V

    .line 69
    .line 70
    .line 71
    if-eqz v1, :cond_1c

    .line 72
    .line 73
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    if-eqz v2, :cond_1c

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    invoke-static {v4, v2}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 85
    .line 86
    if-nez v2, :cond_2

    .line 87
    .line 88
    goto/16 :goto_e

    .line 89
    .line 90
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    if-eqz v5, :cond_4

    .line 95
    .line 96
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-nez v5, :cond_3

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    :goto_3
    move-object v11, v5

    .line 108
    goto :goto_5

    .line 109
    :cond_4
    :goto_4
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    goto :goto_3

    .line 114
    :goto_5
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 115
    .line 116
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 117
    .line 118
    .line 119
    if-eqz v11, :cond_5

    .line 120
    .line 121
    invoke-interface {v7, v11, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    :cond_5
    instance-of v5, v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 125
    .line 126
    const/16 v6, 0x1c

    .line 127
    .line 128
    const/16 v8, 0xe

    .line 129
    .line 130
    const-string v9, "Cannot get any item from this container "

    .line 131
    .line 132
    if-nez v5, :cond_8

    .line 133
    .line 134
    instance-of v10, v2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 135
    .line 136
    if-eqz v10, :cond_6

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_6
    if-eqz v0, :cond_7

    .line 140
    .line 141
    new-instance v1, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {v1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-static {v0, v1, v3, v8}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 154
    .line 155
    .line 156
    :cond_7
    new-instance v0, LK9/h;

    .line 157
    .line 158
    invoke-direct {v0, v11, v12, v7, v6}, LK9/h;-><init>(Ljava/lang/String;Lo8/i;Ljava/util/LinkedHashMap;I)V

    .line 159
    .line 160
    .line 161
    return-object v0

    .line 162
    :cond_8
    :goto_6
    new-instance v13, Ljava/util/LinkedHashMap;

    .line 163
    .line 164
    invoke-direct {v13}, Ljava/util/LinkedHashMap;-><init>()V

    .line 165
    .line 166
    .line 167
    new-instance v15, Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 170
    .line 171
    .line 172
    new-instance v14, Ljava/util/LinkedHashMap;

    .line 173
    .line 174
    invoke-direct {v14}, Ljava/util/LinkedHashMap;-><init>()V

    .line 175
    .line 176
    .line 177
    new-instance v10, Lci/c;

    .line 178
    .line 179
    invoke-direct {v10}, Lci/c;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v16

    .line 186
    const-string v17, ""

    .line 187
    .line 188
    if-nez v16, :cond_9

    .line 189
    .line 190
    move-object/from16 v4, v17

    .line 191
    .line 192
    goto :goto_7

    .line 193
    :cond_9
    move-object/from16 v4, v16

    .line 194
    .line 195
    :goto_7
    const-string v6, "playlist_id_key"

    .line 196
    .line 197
    invoke-virtual {v10, v6, v4}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    if-nez v4, :cond_a

    .line 205
    .line 206
    move-object/from16 v4, v17

    .line 207
    .line 208
    :cond_a
    const-string v6, "playlist_name_key"

    .line 209
    .line 210
    invoke-virtual {v10, v6, v4}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    instance-of v6, v4, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 218
    .line 219
    if-eqz v6, :cond_b

    .line 220
    .line 221
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 222
    .line 223
    goto :goto_8

    .line 224
    :cond_b
    move-object v4, v3

    .line 225
    :goto_8
    if-eqz v4, :cond_c

    .line 226
    .line 227
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCloudVersionHash()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    if-nez v4, :cond_d

    .line 232
    .line 233
    :cond_c
    move-object/from16 v4, v17

    .line 234
    .line 235
    :cond_d
    const-string v6, "playlist_version_hash_key"

    .line 236
    .line 237
    invoke-virtual {v10, v6, v4}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v10}, Lci/c;->b()Lci/c;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    new-instance v10, Lo8/a$f;

    .line 245
    .line 246
    invoke-direct {v10, v4}, Lo8/a$f;-><init>(Lci/c;)V

    .line 247
    .line 248
    .line 249
    instance-of v4, v2, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 250
    .line 251
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 252
    .line 253
    if-eqz v4, :cond_14

    .line 254
    .line 255
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSvQueryResults()Lcom/apple/android/medialibrary/results/l;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    if-eqz v0, :cond_e

    .line 260
    .line 261
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    if-eqz v1, :cond_f

    .line 266
    .line 267
    :cond_e
    move-object/from16 v19, v14

    .line 268
    .line 269
    move-object/from16 v20, v15

    .line 270
    .line 271
    goto/16 :goto_d

    .line 272
    .line 273
    :cond_f
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->b()[J

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    if-eqz v1, :cond_10

    .line 278
    .line 279
    invoke-static {v1}, Lbi/n;->l0([J)Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    move-object/from16 v16, v1

    .line 284
    .line 285
    goto :goto_9

    .line 286
    :cond_10
    move-object/from16 v16, v6

    .line 287
    .line 288
    :goto_9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->i()[J

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    if-eqz v1, :cond_11

    .line 293
    .line 294
    invoke-static {v1}, Lbi/n;->l0([J)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    :cond_11
    move-object/from16 v17, v6

    .line 299
    .line 300
    move-object/from16 v1, v16

    .line 301
    .line 302
    check-cast v1, Ljava/lang/Iterable;

    .line 303
    .line 304
    new-instance v6, Ljava/util/ArrayList;

    .line 305
    .line 306
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 307
    .line 308
    .line 309
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    const/4 v4, 0x0

    .line 314
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    if-eqz v2, :cond_e

    .line 319
    .line 320
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    add-int/lit8 v5, v4, 0x1

    .line 325
    .line 326
    if-ltz v4, :cond_13

    .line 327
    .line 328
    check-cast v2, Ljava/lang/Number;

    .line 329
    .line 330
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 331
    .line 332
    .line 333
    move-object/from16 v20, v15

    .line 334
    .line 335
    invoke-virtual {v0, v4}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 336
    .line 337
    .line 338
    move-result-object v15

    .line 339
    move-object/from16 v19, v14

    .line 340
    .line 341
    invoke-static {v15}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 342
    .line 343
    .line 344
    move-result-object v14

    .line 345
    sget-object v2, LK9/f;->a:LK9/f;

    .line 346
    .line 347
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 348
    .line 349
    .line 350
    move-object/from16 v18, v13

    .line 351
    .line 352
    move v13, v4

    .line 353
    invoke-static/range {v13 .. v20}, LK9/f;->a(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)Lo8/a$a;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    move-object/from16 v13, v18

    .line 358
    .line 359
    if-eqz v2, :cond_12

    .line 360
    .line 361
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    :cond_12
    move v4, v5

    .line 365
    move-object/from16 v14, v19

    .line 366
    .line 367
    move-object/from16 v15, v20

    .line 368
    .line 369
    goto :goto_a

    .line 370
    :cond_13
    invoke-static {}, Lbi/o;->z()V

    .line 371
    .line 372
    .line 373
    throw v3

    .line 374
    :cond_14
    move-object/from16 v19, v14

    .line 375
    .line 376
    move-object/from16 v20, v15

    .line 377
    .line 378
    if-nez v5, :cond_16

    .line 379
    .line 380
    instance-of v4, v2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 381
    .line 382
    if-eqz v4, :cond_15

    .line 383
    .line 384
    goto :goto_b

    .line 385
    :cond_15
    if-eqz v0, :cond_1a

    .line 386
    .line 387
    new-instance v1, Ljava/lang/StringBuilder;

    .line 388
    .line 389
    invoke-direct {v1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    invoke-static {v0, v1, v3, v8}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 400
    .line 401
    .line 402
    goto/16 :goto_d

    .line 403
    .line 404
    :cond_16
    :goto_b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    if-eqz v0, :cond_1b

    .line 409
    .line 410
    const-string v2, "tracks"

    .line 411
    .line 412
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 417
    .line 418
    if-eqz v0, :cond_1b

    .line 419
    .line 420
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    if-eqz v0, :cond_1b

    .line 425
    .line 426
    array-length v2, v0

    .line 427
    if-nez v2, :cond_17

    .line 428
    .line 429
    new-instance v0, LK9/h;

    .line 430
    .line 431
    const/16 v1, 0x1c

    .line 432
    .line 433
    invoke-direct {v0, v11, v12, v7, v1}, LK9/h;-><init>(Ljava/lang/String;Lo8/i;Ljava/util/LinkedHashMap;I)V

    .line 434
    .line 435
    .line 436
    return-object v0

    .line 437
    :cond_17
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSvQueryResults()Lcom/apple/android/medialibrary/results/l;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    if-eqz v2, :cond_18

    .line 442
    .line 443
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/l;->b()[J

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    if-eqz v2, :cond_18

    .line 448
    .line 449
    invoke-static {v2}, Lbi/n;->l0([J)Ljava/util/List;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    goto :goto_c

    .line 454
    :cond_18
    move-object v2, v6

    .line 455
    :goto_c
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSvQueryResults()Lcom/apple/android/medialibrary/results/l;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    if-eqz v3, :cond_19

    .line 460
    .line 461
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l;->i()[J

    .line 462
    .line 463
    .line 464
    move-result-object v3

    .line 465
    if-eqz v3, :cond_19

    .line 466
    .line 467
    invoke-static {v3}, Lbi/n;->l0([J)Ljava/util/List;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    :cond_19
    move-object v3, v6

    .line 472
    invoke-static {v0}, Lbi/n;->L([Ljava/lang/Object;)LFj/i;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    new-instance v4, LFj/h;

    .line 477
    .line 478
    invoke-direct {v4, v0}, LFj/h;-><init>(LFj/i;)V

    .line 479
    .line 480
    .line 481
    new-instance v0, LK9/d;

    .line 482
    .line 483
    move/from16 v5, p2

    .line 484
    .line 485
    invoke-direct {v0, v5}, LK9/d;-><init>(Z)V

    .line 486
    .line 487
    .line 488
    invoke-static {v4, v0}, LFj/t;->C(LFj/i;Loi/l;)LFj/e;

    .line 489
    .line 490
    .line 491
    move-result-object v8

    .line 492
    new-instance v0, LK9/e;

    .line 493
    .line 494
    move-object v4, v13

    .line 495
    move-object/from16 v5, v19

    .line 496
    .line 497
    move-object/from16 v6, v20

    .line 498
    .line 499
    invoke-direct/range {v0 .. v6}, LK9/e;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)V

    .line 500
    .line 501
    .line 502
    invoke-static {v8, v0}, LFj/t;->I(LFj/i;Loi/l;)LFj/e;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    invoke-static {v0}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 507
    .line 508
    .line 509
    move-result-object v6

    .line 510
    :cond_1a
    :goto_d
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    invoke-virtual {v0, v10}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 515
    .line 516
    .line 517
    check-cast v6, Ljava/util/Collection;

    .line 518
    .line 519
    invoke-virtual {v0, v6}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 520
    .line 521
    .line 522
    invoke-static {v0}, LBd/c;->d(Lci/b;)Lci/b;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    new-instance v1, Lo8/h;

    .line 527
    .line 528
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 529
    .line 530
    .line 531
    move-result-wide v2

    .line 532
    const-string v4, "Rev"

    .line 533
    .line 534
    invoke-static {v2, v3, v4}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    invoke-direct {v1, v2, v0}, Lo8/h;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v12, v1}, Lo8/i;->e(Lo8/h;)V

    .line 542
    .line 543
    .line 544
    new-instance v10, LK9/h;

    .line 545
    .line 546
    move-object/from16 v16, v7

    .line 547
    .line 548
    move-object/from16 v14, v19

    .line 549
    .line 550
    move-object/from16 v15, v20

    .line 551
    .line 552
    invoke-direct/range {v10 .. v16}, LK9/h;-><init>(Ljava/lang/String;Lo8/b;Ljava/util/LinkedHashMap;Ljava/util/HashMap;Ljava/util/ArrayList;Ljava/util/Map;)V

    .line 553
    .line 554
    .line 555
    return-object v10

    .line 556
    :cond_1b
    move-object v0, v7

    .line 557
    new-instance v1, LK9/h;

    .line 558
    .line 559
    const/16 v2, 0x1e

    .line 560
    .line 561
    invoke-direct {v1, v11, v3, v0, v2}, LK9/h;-><init>(Ljava/lang/String;Lo8/i;Ljava/util/LinkedHashMap;I)V

    .line 562
    .line 563
    .line 564
    return-object v1

    .line 565
    :cond_1c
    :goto_e
    new-instance v0, LK9/h;

    .line 566
    .line 567
    const/16 v1, 0x3d

    .line 568
    .line 569
    invoke-direct {v0, v3, v12, v3, v1}, LK9/h;-><init>(Ljava/lang/String;Lo8/i;Ljava/util/LinkedHashMap;I)V

    .line 570
    .line 571
    .line 572
    return-object v0

    .line 573
    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 574
    .line 575
    const-string v1, "maxUndoDepth must be positive"

    .line 576
    .line 577
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    throw v0
.end method
