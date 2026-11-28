.class public final Lׅ/hf0;
.super Lׅ/d30;
.source "_"


# instance fields
.field public final X:Ljava/util/regex/Matcher;

.field public final x:Ljava/util/regex/Matcher;

.field public final y:Ljava/util/LinkedHashMap;

.field public final К:Ljava/util/LinkedHashMap;

.field public final Х:Ljava/util/regex/Matcher;

.field public final у:Ljava/util/regex/Matcher;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/f30;)V
    .locals 8

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/d30;-><init>(Landroid/content/Context;Lׅ/f30;)V

    .line 2
    .line 3
    .line 4
    const-string p2, "skin_[0-9a-f]+_.+"

    .line 5
    .line 6
    invoke-static {p2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const-string v0, ""

    .line 11
    .line 12
    invoke-virtual {p2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iput-object p2, p0, Lׅ/hf0;->Х:Ljava/util/regex/Matcher;

    .line 17
    .line 18
    const-string p2, "output_[a-z0-9]+"

    .line 19
    .line 20
    invoke-static {p2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iput-object p2, p0, Lׅ/hf0;->X:Ljava/util/regex/Matcher;

    .line 29
    .line 30
    sget-object p2, Lׅ/uh;->х:[Ljava/lang/String;

    .line 31
    .line 32
    new-instance v1, Lׅ/y9;

    .line 33
    .line 34
    const/16 v2, 0xc

    .line 35
    .line 36
    invoke-direct {v1, v2}, Lׅ/y9;-><init>(I)V

    .line 37
    .line 38
    .line 39
    const/16 v2, 0x1e

    .line 40
    .line 41
    const-string v3, "|"

    .line 42
    .line 43
    invoke-static {p2, v3, v1, v2}, Lkotlin/collections/ArraysKt;->p([Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v2, "(?:.*?\u001f)?((?:"

    .line 50
    .line 51
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p2, ")_[a-z0-9]+_).+"

    .line 58
    .line 59
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {p2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    iput-object p2, p0, Lׅ/hf0;->x:Ljava/util/regex/Matcher;

    .line 75
    .line 76
    const/4 p2, 0x0

    .line 77
    invoke-static {p2}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-static {v2}, Lkotlin/collections/MapsKt;->A(I)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    const/16 v3, 0x10

    .line 90
    .line 91
    if-ge v2, v3, :cond_0

    .line 92
    .line 93
    const/16 v2, 0x10

    .line 94
    .line 95
    :cond_0
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 96
    .line 97
    invoke-direct {v4, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    const/4 v5, 0x0

    .line 105
    :goto_0
    if-ge v5, v2, :cond_1

    .line 106
    .line 107
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    add-int/lit8 v5, v5, 0x1

    .line 112
    .line 113
    move-object v7, v6

    .line 114
    check-cast v7, Ljava/lang/String;

    .line 115
    .line 116
    invoke-interface {v4, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_1
    iput-object v4, p0, Lׅ/hf0;->y:Ljava/util/LinkedHashMap;

    .line 121
    .line 122
    const-string v1, "[a-z0-9]+\\.[a-z0-9.]+_[0-9a-f]+_.+"

    .line 123
    .line 124
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iput-object v0, p0, Lׅ/hf0;->у:Ljava/util/regex/Matcher;

    .line 133
    .line 134
    invoke-static {p1}, Lׅ/qq0;->о(Landroid/content/Context;)[Ljava/io/File;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-static {p1}, Lׅ/qq0;->o(Landroid/content/Context;)[Ljava/io/File;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-static {v0, p1}, Lkotlin/collections/ArraysKt;->О([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    array-length v0, p1

    .line 147
    invoke-static {v0}, Lkotlin/collections/MapsKt;->A(I)I

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-ge v0, v3, :cond_2

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_2
    move v3, v0

    .line 155
    :goto_1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 156
    .line 157
    invoke-direct {v0, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 158
    .line 159
    .line 160
    array-length v1, p1

    .line 161
    :goto_2
    if-ge p2, v1, :cond_3

    .line 162
    .line 163
    aget-object v2, p1, p2

    .line 164
    .line 165
    move-object v3, v2

    .line 166
    check-cast v3, Ljava/io/File;

    .line 167
    .line 168
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    add-int/lit8 p2, p2, 0x1

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_3
    iput-object v0, p0, Lׅ/hf0;->К:Ljava/util/LinkedHashMap;

    .line 179
    .line 180
    return-void
.end method

.method public static A(IZ)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string p1, "preset_id"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p1, "NULL"

    .line 7
    .line 8
    :goto_0
    const/16 v0, 0x3e7

    .line 9
    .line 10
    if-lt p0, v0, :cond_1

    .line 11
    .line 12
    const-string p0, ", total_played_times"

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    const-string p0, ""

    .line 16
    .line 17
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v1, "\n                    SELECT\n                    path,\n                    readable_name,\n                    file_type,\n                    cue_offset_ms,\n                    rating,\n                    played_at,\n                    played_fully_at,\n                    played_times,\n                    last_pos,\n                    "

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p1, "\n                    "

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p0, "\n                    FROM tracks"

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static B([B)[B
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 6
    .line 7
    .line 8
    const-class p0, Lcom/auris/audioplayer/Sync;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    const-string v1, "dS"

    .line 12
    .line 13
    invoke-static {v1}, Lcom/auris/audioplayer/Sync;->B(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-static {v1, v0}, Lcom/auris/audioplayer/Sync;->В(ILjava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    const/4 v0, -0x1

    .line 21
    invoke-static {v0}, Lcom/auris/audioplayer/Sync;->native_lock(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v1}, Lcom/auris/audioplayer/Sync;->native_close(I)V

    .line 26
    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-static {v0, v1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 32
    .line 33
    .line 34
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    monitor-exit p0

    .line 36
    return-object v0

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    monitor-exit p0

    .line 40
    const/4 p0, 0x0

    .line 41
    return-object p0

    .line 42
    :goto_0
    monitor-exit p0

    .line 43
    throw v0
.end method

.method public static Х(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V
    .locals 11

    .line 1
    const-string v0, "prefs"

    .line 2
    .line 3
    const-string v1, " WHERE file=?"

    .line 4
    .line 5
    const-string v2, "SELECT "

    .line 6
    .line 7
    const-string v3, "name, type, value "

    .line 8
    .line 9
    const-string v4, " FROM "

    .line 10
    .line 11
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    filled-new-array {p1}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, v0, p1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_1d

    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p2}, Lׅ/y40;->H()Ljava/util/LinkedHashMap;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :cond_0
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v1, 0x0

    .line 42
    if-eqz v0, :cond_1c

    .line 43
    .line 44
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    if-nez v0, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    if-eqz p3, :cond_2

    .line 57
    .line 58
    invoke-interface {p3, v0}, Lׅ/m50;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-nez v0, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception p1

    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    const-string v5, "ImporterImpl"

    .line 73
    .line 74
    if-nez v4, :cond_3

    .line 75
    .line 76
    goto/16 :goto_3

    .line 77
    .line 78
    :cond_3
    if-eqz v3, :cond_1b

    .line 79
    .line 80
    :try_start_1
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    if-nez v4, :cond_4

    .line 85
    .line 86
    goto/16 :goto_3

    .line 87
    .line 88
    :cond_4
    :try_start_2
    invoke-virtual {p1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Lׅ/ce;

    .line 93
    .line 94
    if-nez v4, :cond_5

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_5
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    const/16 v7, 0x62

    .line 102
    .line 103
    const/16 v8, 0xa

    .line 104
    .line 105
    const/4 v9, 0x2

    .line 106
    if-eq v6, v7, :cond_17

    .line 107
    .line 108
    const/16 v1, 0x66

    .line 109
    .line 110
    if-eq v6, v1, :cond_14

    .line 111
    .line 112
    const/16 v1, 0x69

    .line 113
    .line 114
    if-eq v6, v1, :cond_11

    .line 115
    .line 116
    const/16 v1, 0x6c

    .line 117
    .line 118
    if-eq v6, v1, :cond_e

    .line 119
    .line 120
    const/16 v1, 0x6e

    .line 121
    .line 122
    if-eq v6, v1, :cond_d

    .line 123
    .line 124
    const/16 v1, 0x73

    .line 125
    .line 126
    if-eq v6, v1, :cond_a

    .line 127
    .line 128
    const/16 v1, 0xb6e

    .line 129
    .line 130
    if-eq v6, v1, :cond_6

    .line 131
    .line 132
    goto/16 :goto_1

    .line 133
    .line 134
    :cond_6
    const-string v1, "[i"

    .line 135
    .line 136
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-nez v1, :cond_7

    .line 141
    .line 142
    goto/16 :goto_1

    .line 143
    .line 144
    :cond_7
    instance-of v1, v4, Lׅ/si0;

    .line 145
    .line 146
    if-eqz v1, :cond_9

    .line 147
    .line 148
    invoke-interface {p0, v9}, Landroid/database/Cursor;->getBlob(I)[B

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-eqz v1, :cond_8

    .line 153
    .line 154
    invoke-static {v1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 159
    .line 160
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->asIntBuffer()Ljava/nio/IntBuffer;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {v1}, Ljava/nio/Buffer;->remaining()I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    new-array v2, v2, [I

    .line 173
    .line 174
    invoke-virtual {v1, v2}, Ljava/nio/IntBuffer;->get([I)Ljava/nio/IntBuffer;

    .line 175
    .line 176
    .line 177
    check-cast v4, Lׅ/si0;

    .line 178
    .line 179
    invoke-virtual {v4, v2}, Lׅ/si0;->К([I)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_0

    .line 183
    .line 184
    :catchall_1
    move-exception v1

    .line 185
    goto/16 :goto_2

    .line 186
    .line 187
    :cond_8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 188
    .line 189
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 190
    .line 191
    .line 192
    const-string v2, "importPrefs IntArrayPrefBase BAD bytes key="

    .line 193
    .line 194
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-static {v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 205
    .line 206
    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 210
    .line 211
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 212
    .line 213
    .line 214
    const-string v2, "importPrefs !IntArrayPrefBase key="

    .line 215
    .line 216
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-static {v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 227
    .line 228
    .line 229
    goto/16 :goto_0

    .line 230
    .line 231
    :cond_a
    const-string v1, "s"

    .line 232
    .line 233
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    if-nez v1, :cond_b

    .line 238
    .line 239
    goto/16 :goto_1

    .line 240
    .line 241
    :cond_b
    instance-of v1, v4, Lׅ/fy1;

    .line 242
    .line 243
    if-eqz v1, :cond_c

    .line 244
    .line 245
    invoke-interface {p0, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    check-cast v4, Lׅ/fy1;

    .line 250
    .line 251
    invoke-virtual {v4, v1}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    goto/16 :goto_0

    .line 255
    .line 256
    :cond_c
    new-instance v1, Ljava/lang/StringBuilder;

    .line 257
    .line 258
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 259
    .line 260
    .line 261
    const-string v2, "importPrefs !string key="

    .line 262
    .line 263
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-static {v5, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 274
    .line 275
    .line 276
    goto/16 :goto_0

    .line 277
    .line 278
    :cond_d
    const-string v1, "n"

    .line 279
    .line 280
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    if-nez v1, :cond_0

    .line 285
    .line 286
    goto/16 :goto_1

    .line 287
    .line 288
    :cond_e
    const-string v1, "l"

    .line 289
    .line 290
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    if-nez v1, :cond_f

    .line 295
    .line 296
    goto/16 :goto_1

    .line 297
    .line 298
    :cond_f
    instance-of v1, v4, Lׅ/zn0;

    .line 299
    .line 300
    if-eqz v1, :cond_10

    .line 301
    .line 302
    invoke-interface {p0, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    check-cast v4, Lׅ/zn0;

    .line 307
    .line 308
    invoke-static {v8}, Lkotlin/text/CharsKt;->В(I)V

    .line 309
    .line 310
    .line 311
    invoke-static {v1, v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    .line 312
    .line 313
    .line 314
    move-result-wide v1

    .line 315
    invoke-virtual {v4, v1, v2}, Lׅ/zn0;->у(J)V

    .line 316
    .line 317
    .line 318
    goto/16 :goto_0

    .line 319
    .line 320
    :cond_10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 321
    .line 322
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 323
    .line 324
    .line 325
    const-string v2, "importPrefs !long key="

    .line 326
    .line 327
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    invoke-static {v5, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 338
    .line 339
    .line 340
    goto/16 :goto_0

    .line 341
    .line 342
    :cond_11
    const-string v1, "i"

    .line 343
    .line 344
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-nez v1, :cond_12

    .line 349
    .line 350
    goto :goto_1

    .line 351
    :cond_12
    instance-of v1, v4, Lׅ/qg0;

    .line 352
    .line 353
    if-eqz v1, :cond_13

    .line 354
    .line 355
    invoke-interface {p0, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    check-cast v4, Lׅ/qg0;

    .line 360
    .line 361
    invoke-static {v8}, Lkotlin/text/CharsKt;->В(I)V

    .line 362
    .line 363
    .line 364
    invoke-static {v1, v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    .line 365
    .line 366
    .line 367
    move-result-wide v1

    .line 368
    long-to-int v2, v1

    .line 369
    invoke-virtual {v4, v2}, Lׅ/qg0;->у(I)V

    .line 370
    .line 371
    .line 372
    goto/16 :goto_0

    .line 373
    .line 374
    :cond_13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 377
    .line 378
    .line 379
    const-string v2, "importPrefs !int key="

    .line 380
    .line 381
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    invoke-static {v5, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 392
    .line 393
    .line 394
    goto/16 :goto_0

    .line 395
    .line 396
    :cond_14
    const-string v1, "f"

    .line 397
    .line 398
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    move-result v1

    .line 402
    if-nez v1, :cond_15

    .line 403
    .line 404
    goto :goto_1

    .line 405
    :cond_15
    instance-of v1, v4, Lׅ/t50;

    .line 406
    .line 407
    if-eqz v1, :cond_16

    .line 408
    .line 409
    invoke-interface {p0, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    check-cast v4, Lׅ/t50;

    .line 414
    .line 415
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    invoke-virtual {v4, v1}, Lׅ/t50;->у(F)V

    .line 420
    .line 421
    .line 422
    goto/16 :goto_0

    .line 423
    .line 424
    :cond_16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 425
    .line 426
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 427
    .line 428
    .line 429
    const-string v2, "importPrefs !float key="

    .line 430
    .line 431
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    invoke-static {v5, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 442
    .line 443
    .line 444
    goto/16 :goto_0

    .line 445
    .line 446
    :cond_17
    const-string v6, "b"

    .line 447
    .line 448
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v6

    .line 452
    if-nez v6, :cond_18

    .line 453
    .line 454
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 455
    .line 456
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 457
    .line 458
    .line 459
    const-string v2, "invalid type="

    .line 460
    .line 461
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 462
    .line 463
    .line 464
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 465
    .line 466
    .line 467
    const-string v2, " for key="

    .line 468
    .line 469
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    invoke-static {v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 480
    .line 481
    .line 482
    goto/16 :goto_0

    .line 483
    .line 484
    :cond_18
    instance-of v6, v4, Lׅ/ih;

    .line 485
    .line 486
    if-eqz v6, :cond_1a

    .line 487
    .line 488
    invoke-interface {p0, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v6

    .line 492
    check-cast v4, Lׅ/ih;

    .line 493
    .line 494
    invoke-static {v8}, Lkotlin/text/CharsKt;->В(I)V

    .line 495
    .line 496
    .line 497
    invoke-static {v6, v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    .line 498
    .line 499
    .line 500
    move-result-wide v6

    .line 501
    const-wide/16 v8, 0x1

    .line 502
    .line 503
    cmp-long v10, v6, v8

    .line 504
    .line 505
    if-nez v10, :cond_19

    .line 506
    .line 507
    const/4 v1, 0x1

    .line 508
    :cond_19
    invoke-virtual {v4, v1}, Lׅ/ih;->у(Z)V

    .line 509
    .line 510
    .line 511
    goto/16 :goto_0

    .line 512
    .line 513
    :cond_1a
    new-instance v1, Ljava/lang/StringBuilder;

    .line 514
    .line 515
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 516
    .line 517
    .line 518
    const-string v2, "importPrefs !boolean key="

    .line 519
    .line 520
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    invoke-static {v5, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 531
    .line 532
    .line 533
    goto/16 :goto_0

    .line 534
    .line 535
    :goto_2
    :try_start_3
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    new-instance v2, Ljava/lang/StringBuilder;

    .line 540
    .line 541
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 542
    .line 543
    .line 544
    const-string v4, "failed to parse key="

    .line 545
    .line 546
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 547
    .line 548
    .line 549
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    const-string v0, " type="

    .line 553
    .line 554
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 555
    .line 556
    .line 557
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    const-string v0, " "

    .line 561
    .line 562
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 563
    .line 564
    .line 565
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 566
    .line 567
    .line 568
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v0

    .line 572
    invoke-static {v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 573
    .line 574
    .line 575
    goto/16 :goto_0

    .line 576
    .line 577
    :cond_1b
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 578
    .line 579
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 580
    .line 581
    .line 582
    const-string v2, "skipping empty key="

    .line 583
    .line 584
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 588
    .line 589
    .line 590
    const-string v0, " or type="

    .line 591
    .line 592
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 596
    .line 597
    .line 598
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    invoke-static {v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 603
    .line 604
    .line 605
    goto/16 :goto_0

    .line 606
    .line 607
    :cond_1c
    invoke-virtual {p2, v1, v1}, Lׅ/y40;->C(ZZ)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 608
    .line 609
    .line 610
    goto :goto_5

    .line 611
    :goto_4
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 612
    :catchall_2
    move-exception p2

    .line 613
    invoke-static {p0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 614
    .line 615
    .line 616
    throw p2

    .line 617
    :cond_1d
    :goto_5
    const/4 p1, 0x0

    .line 618
    invoke-static {p0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 619
    .line 620
    .line 621
    return-void
.end method

.method public static х(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Lׅ/x51;JJZ)V
    .locals 33

    .line 1
    invoke-virtual/range {p0 .. p0}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    move/from16 v1, p7

    .line 6
    .line 7
    invoke-static {v0, v1}, Lׅ/hf0;->A(IZ)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, " WHERE export_type=? AND playlist_id IS ?"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "1"

    .line 18
    .line 19
    invoke-static/range {p3 .. p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    move-object/from16 v3, p0

    .line 28
    .line 29
    invoke-virtual {v3, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_c

    .line 34
    .line 35
    :try_start_0
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-lez v2, :cond_c

    .line 40
    .line 41
    invoke-static/range {p5 .. p6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    const-string v9, "ImporterImpl"

    .line 46
    .line 47
    const-string v10, "SELECT MAX(sort) FROM playlists INNER JOIN playlist_entries ON playlist_id=playlists._id WHERE playlists._id=?"

    .line 48
    .line 49
    filled-new-array {v7}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    const-wide/16 v12, 0x0

    .line 54
    .line 55
    move-object/from16 v8, p1

    .line 56
    .line 57
    invoke-static/range {v8 .. v13}, Lׅ/qq0;->p(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 58
    .line 59
    .line 60
    move-result-wide v2

    .line 61
    long-to-int v3, v2

    .line 62
    move v8, v3

    .line 63
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_c

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    const/4 v2, 0x1

    .line 78
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 82
    const/4 v2, 0x2

    .line 83
    :try_start_1
    invoke-interface {v1, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_0

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_0
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 91
    .line 92
    .line 93
    :goto_1
    const/4 v2, 0x3

    .line 94
    invoke-interface {v1, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    const-wide/16 v9, -0x1

    .line 99
    .line 100
    if-eqz v3, :cond_1

    .line 101
    .line 102
    move-wide v14, v9

    .line 103
    goto :goto_2

    .line 104
    :cond_1
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 105
    .line 106
    .line 107
    move-result-wide v2

    .line 108
    move-wide v14, v2

    .line 109
    :goto_2
    const/4 v2, 0x4

    .line 110
    invoke-interface {v1, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_2

    .line 115
    .line 116
    const/4 v2, -0x1

    .line 117
    const/4 v11, -0x1

    .line 118
    goto :goto_3

    .line 119
    :cond_2
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    move v11, v2

    .line 124
    :goto_3
    const/4 v2, 0x5

    .line 125
    invoke-interface {v1, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-eqz v3, :cond_3

    .line 130
    .line 131
    move-wide v12, v9

    .line 132
    goto :goto_4

    .line 133
    :cond_3
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 134
    .line 135
    .line 136
    move-result-wide v2

    .line 137
    move-wide v12, v2

    .line 138
    :goto_4
    const/4 v2, 0x6

    .line 139
    invoke-interface {v1, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-eqz v3, :cond_4

    .line 144
    .line 145
    move-wide/from16 v21, v9

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_4
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 149
    .line 150
    .line 151
    move-result-wide v2

    .line 152
    move-wide/from16 v21, v2

    .line 153
    .line 154
    :goto_5
    const/4 v2, 0x7

    .line 155
    invoke-interface {v1, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-eqz v3, :cond_5

    .line 160
    .line 161
    move-wide/from16 v23, v9

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :cond_5
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 165
    .line 166
    .line 167
    move-result-wide v2

    .line 168
    move-wide/from16 v23, v2

    .line 169
    .line 170
    :goto_6
    const/16 v2, 0x8

    .line 171
    .line 172
    invoke-interface {v1, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    if-eqz v3, :cond_6

    .line 177
    .line 178
    :goto_7
    move-wide/from16 v27, v9

    .line 179
    .line 180
    goto :goto_8

    .line 181
    :cond_6
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 182
    .line 183
    .line 184
    move-result-wide v9

    .line 185
    goto :goto_7

    .line 186
    :goto_8
    const/16 v2, 0x9

    .line 187
    .line 188
    invoke-interface {v1, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    const-wide/16 v30, 0x0

    .line 193
    .line 194
    if-eqz v3, :cond_7

    .line 195
    .line 196
    move-wide/from16 v2, v30

    .line 197
    .line 198
    goto :goto_9

    .line 199
    :cond_7
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 200
    .line 201
    .line 202
    move-result-wide v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 203
    :goto_9
    const/16 v4, 0x3e7

    .line 204
    .line 205
    if-lt v0, v4, :cond_9

    .line 206
    .line 207
    const/16 v4, 0xa

    .line 208
    .line 209
    :try_start_2
    invoke-interface {v1, v4}, Landroid/database/Cursor;->isNull(I)Z

    .line 210
    .line 211
    .line 212
    move-result v9

    .line 213
    if-eqz v9, :cond_8

    .line 214
    .line 215
    move-wide/from16 v9, v23

    .line 216
    .line 217
    goto :goto_a

    .line 218
    :cond_8
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 219
    .line 220
    .line 221
    move-result-wide v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 222
    :goto_a
    move-wide/from16 v25, v9

    .line 223
    .line 224
    goto :goto_d

    .line 225
    :goto_b
    move-object/from16 p0, v1

    .line 226
    .line 227
    :goto_c
    move-object v1, v0

    .line 228
    goto :goto_10

    .line 229
    :cond_9
    move-wide/from16 v25, v23

    .line 230
    .line 231
    :goto_d
    const/16 v16, 0x1

    .line 232
    .line 233
    const/16 v17, 0x1

    .line 234
    .line 235
    const/4 v4, 0x0

    .line 236
    const-wide/16 v9, 0x0

    .line 237
    .line 238
    move/from16 v32, v0

    .line 239
    .line 240
    move-object/from16 p0, v1

    .line 241
    .line 242
    move-wide v0, v2

    .line 243
    move-object/from16 v3, p2

    .line 244
    .line 245
    :try_start_3
    invoke-virtual/range {v3 .. v17}, Lׅ/v51;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJJZZ)J

    .line 246
    .line 247
    .line 248
    move-result-wide v17

    .line 249
    cmp-long v2, v17, v30

    .line 250
    .line 251
    if-eqz v2, :cond_b

    .line 252
    .line 253
    if-lez v2, :cond_a

    .line 254
    .line 255
    const-wide/16 v19, -0x1

    .line 256
    .line 257
    const/16 v29, -0x1

    .line 258
    .line 259
    move-object/from16 v16, p2

    .line 260
    .line 261
    invoke-virtual/range {v16 .. v29}, Lׅ/x51;->O(JJJJJJI)Z

    .line 262
    .line 263
    .line 264
    move-wide/from16 v2, v17

    .line 265
    .line 266
    cmp-long v4, v0, v30

    .line 267
    .line 268
    if-eqz v4, :cond_a

    .line 269
    .line 270
    move-object/from16 v4, p2

    .line 271
    .line 272
    invoke-virtual {v4, v2, v3, v0, v1}, Lׅ/x51;->О(JJ)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 273
    .line 274
    .line 275
    goto :goto_e

    .line 276
    :cond_a
    move-object/from16 v4, p2

    .line 277
    .line 278
    :goto_e
    add-int/lit8 v8, v8, 0x1

    .line 279
    .line 280
    :goto_f
    move-object/from16 v1, p0

    .line 281
    .line 282
    move/from16 v0, v32

    .line 283
    .line 284
    goto/16 :goto_0

    .line 285
    .line 286
    :cond_b
    move-object/from16 v4, p2

    .line 287
    .line 288
    goto :goto_f

    .line 289
    :catchall_0
    move-exception v0

    .line 290
    goto :goto_c

    .line 291
    :catchall_1
    move-exception v0

    .line 292
    goto :goto_b

    .line 293
    :catchall_2
    move-exception v0

    .line 294
    goto :goto_b

    .line 295
    :cond_c
    move-object v2, v1

    .line 296
    goto :goto_11

    .line 297
    :goto_10
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 298
    :catchall_3
    move-exception v0

    .line 299
    move-object/from16 v2, p0

    .line 300
    .line 301
    invoke-static {v2, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 302
    .line 303
    .line 304
    throw v0

    .line 305
    :goto_11
    const/4 v0, 0x0

    .line 306
    invoke-static {v2, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 307
    .line 308
    .line 309
    return-void
.end method


# virtual methods
.method public final X(Landroid/net/Uri;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p4

    .line 6
    .line 7
    move-object/from16 v4, p5

    .line 8
    .line 9
    move-object/from16 v0, p6

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    const/4 v7, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v7, 0x0

    .line 16
    :goto_0
    if-eqz v4, :cond_1

    .line 17
    .line 18
    const/4 v8, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/4 v8, 0x0

    .line 21
    :goto_1
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const/4 v9, 0x1

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    const/4 v9, 0x0

    .line 26
    :goto_2
    iget-object v10, v1, Lׅ/d30;->B:Landroid/content/Context;

    .line 27
    .line 28
    const-string v11, "settings-export"

    .line 29
    .line 30
    invoke-virtual {v10, v11}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 31
    .line 32
    .line 33
    move-result-object v12

    .line 34
    invoke-virtual {v12}, Ljava/io/File;->exists()Z

    .line 35
    .line 36
    .line 37
    move-result v13

    .line 38
    if-eqz v13, :cond_4

    .line 39
    .line 40
    if-eqz p2, :cond_3

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    goto :goto_3

    .line 44
    :cond_3
    invoke-virtual {v12}, Ljava/io/File;->delete()Z

    .line 45
    .line 46
    .line 47
    :cond_4
    :goto_3
    const-string v13, "lists-export"

    .line 48
    .line 49
    invoke-virtual {v10, v13}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 50
    .line 51
    .line 52
    move-result-object v14

    .line 53
    invoke-virtual {v14}, Ljava/io/File;->exists()Z

    .line 54
    .line 55
    .line 56
    move-result v15

    .line 57
    if-eqz v15, :cond_6

    .line 58
    .line 59
    if-eqz p2, :cond_5

    .line 60
    .line 61
    const/4 v8, 0x0

    .line 62
    goto :goto_4

    .line 63
    :cond_5
    invoke-virtual {v14}, Ljava/io/File;->delete()Z

    .line 64
    .line 65
    .line 66
    :cond_6
    :goto_4
    if-nez v7, :cond_7

    .line 67
    .line 68
    if-nez v8, :cond_7

    .line 69
    .line 70
    if-eqz v9, :cond_15

    .line 71
    .line 72
    :cond_7
    invoke-virtual {v10}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    const-string v15, "r"

    .line 77
    .line 78
    invoke-virtual {v5, v2, v15}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    if-eqz v5, :cond_1b

    .line 83
    .line 84
    :try_start_0
    new-instance v6, Lׅ/zb2;

    .line 85
    .line 86
    invoke-direct {v6, v5}, Lׅ/zb2;-><init>(Landroid/os/ParcelFileDescriptor;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 87
    .line 88
    .line 89
    :try_start_1
    invoke-virtual {v6}, Lׅ/zb2;->B()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v17
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 93
    if-eqz v17, :cond_8

    .line 94
    .line 95
    const/16 v16, 0x1

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_8
    const/16 v16, 0x0

    .line 99
    .line 100
    :goto_5
    move-object/from16 v20, v17

    .line 101
    .line 102
    move/from16 v17, v7

    .line 103
    .line 104
    move-object/from16 v7, v20

    .line 105
    .line 106
    :goto_6
    if-eqz v7, :cond_13

    .line 107
    .line 108
    :try_start_2
    invoke-virtual {v11, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v18

    .line 112
    if-eqz v18, :cond_d

    .line 113
    .line 114
    if-eqz v17, :cond_c

    .line 115
    .line 116
    invoke-virtual {v6}, Lׅ/zb2;->А()[B

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-static {v7}, Lׅ/hf0;->B([B)[B

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    if-eqz v7, :cond_a

    .line 125
    .line 126
    move/from16 v18, v8

    .line 127
    .line 128
    array-length v8, v7

    .line 129
    if-lez v8, :cond_9

    .line 130
    .line 131
    new-instance v8, Ljava/io/FileOutputStream;

    .line 132
    .line 133
    move/from16 v19, v9

    .line 134
    .line 135
    const/4 v9, 0x0

    .line 136
    invoke-direct {v8, v12, v9}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 137
    .line 138
    .line 139
    :try_start_3
    invoke-virtual {v8, v7}, Ljava/io/FileOutputStream;->write([B)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 140
    .line 141
    .line 142
    :try_start_4
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 143
    .line 144
    .line 145
    goto :goto_9

    .line 146
    :catchall_0
    move-exception v0

    .line 147
    :goto_7
    move-object v7, v0

    .line 148
    goto/16 :goto_f

    .line 149
    .line 150
    :catchall_1
    move-exception v0

    .line 151
    move-object v7, v0

    .line 152
    :try_start_5
    throw v7
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 153
    :catchall_2
    move-exception v0

    .line 154
    :try_start_6
    invoke-static {v8, v7}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 155
    .line 156
    .line 157
    throw v0

    .line 158
    :cond_9
    :goto_8
    move/from16 v19, v9

    .line 159
    .line 160
    goto :goto_9

    .line 161
    :cond_a
    move/from16 v18, v8

    .line 162
    .line 163
    goto :goto_8

    .line 164
    :goto_9
    if-nez v18, :cond_b

    .line 165
    .line 166
    if-nez v19, :cond_b

    .line 167
    .line 168
    const/4 v7, 0x0

    .line 169
    :goto_a
    const/4 v8, 0x0

    .line 170
    goto :goto_e

    .line 171
    :cond_b
    move/from16 v8, v18

    .line 172
    .line 173
    move/from16 v9, v19

    .line 174
    .line 175
    const/16 v17, 0x0

    .line 176
    .line 177
    goto :goto_c

    .line 178
    :cond_c
    move/from16 v18, v8

    .line 179
    .line 180
    move/from16 v19, v9

    .line 181
    .line 182
    goto :goto_b

    .line 183
    :cond_d
    move/from16 v18, v8

    .line 184
    .line 185
    move/from16 v19, v9

    .line 186
    .line 187
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    if-eqz v8, :cond_f

    .line 192
    .line 193
    if-eqz v18, :cond_12

    .line 194
    .line 195
    invoke-virtual {v6, v14}, Lׅ/zb2;->В(Ljava/io/File;)V

    .line 196
    .line 197
    .line 198
    if-nez v17, :cond_e

    .line 199
    .line 200
    if-nez v19, :cond_e

    .line 201
    .line 202
    goto :goto_d

    .line 203
    :cond_e
    move/from16 v9, v19

    .line 204
    .line 205
    const/4 v8, 0x0

    .line 206
    goto :goto_c

    .line 207
    :cond_f
    if-eqz v19, :cond_12

    .line 208
    .line 209
    if-eqz v0, :cond_10

    .line 210
    .line 211
    invoke-interface {v0, v6, v7}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v7

    .line 215
    check-cast v7, Ljava/lang/Boolean;

    .line 216
    .line 217
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 218
    .line 219
    .line 220
    move-result v7

    .line 221
    if-nez v7, :cond_11

    .line 222
    .line 223
    :cond_10
    const/16 v19, 0x0

    .line 224
    .line 225
    :cond_11
    if-nez v17, :cond_12

    .line 226
    .line 227
    if-nez v18, :cond_12

    .line 228
    .line 229
    if-nez v19, :cond_12

    .line 230
    .line 231
    goto :goto_d

    .line 232
    :cond_12
    :goto_b
    move/from16 v8, v18

    .line 233
    .line 234
    move/from16 v9, v19

    .line 235
    .line 236
    :goto_c
    invoke-virtual {v6}, Lׅ/zb2;->B()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v7
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 240
    goto/16 :goto_6

    .line 241
    .line 242
    :cond_13
    :goto_d
    move/from16 v7, v17

    .line 243
    .line 244
    goto :goto_a

    .line 245
    :goto_e
    :try_start_7
    invoke-static {v6, v8}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 246
    .line 247
    .line 248
    goto :goto_10

    .line 249
    :catchall_3
    move-exception v0

    .line 250
    move-object v2, v0

    .line 251
    goto/16 :goto_15

    .line 252
    .line 253
    :catch_0
    nop

    .line 254
    goto :goto_10

    .line 255
    :catchall_4
    move-exception v0

    .line 256
    move/from16 v17, v7

    .line 257
    .line 258
    const/16 v16, 0x0

    .line 259
    .line 260
    goto :goto_7

    .line 261
    :goto_f
    :try_start_8
    throw v7
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 262
    :catchall_5
    move-exception v0

    .line 263
    :try_start_9
    invoke-static {v6, v7}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 264
    .line 265
    .line 266
    throw v0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 267
    :catch_1
    nop

    .line 268
    move/from16 v7, v17

    .line 269
    .line 270
    goto :goto_10

    .line 271
    :catch_2
    nop

    .line 272
    const/16 v16, 0x0

    .line 273
    .line 274
    :goto_10
    invoke-interface {v5}, Ljava/io/Closeable;->close()V

    .line 275
    .line 276
    .line 277
    if-nez v16, :cond_15

    .line 278
    .line 279
    if-eqz v7, :cond_15

    .line 280
    .line 281
    invoke-virtual {v10}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-virtual {v0, v2, v15}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    if-eqz v2, :cond_14

    .line 290
    .line 291
    :try_start_a
    invoke-virtual {v1, v2, v12}, Lׅ/hf0;->А(Landroid/os/ParcelFileDescriptor;Ljava/io/File;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 292
    .line 293
    .line 294
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 295
    .line 296
    .line 297
    goto :goto_12

    .line 298
    :catchall_6
    move-exception v0

    .line 299
    move-object v3, v0

    .line 300
    goto :goto_11

    .line 301
    :cond_14
    :try_start_b
    new-instance v0, Ljava/lang/RuntimeException;

    .line 302
    .line 303
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 304
    .line 305
    .line 306
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 307
    :goto_11
    :try_start_c
    throw v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 308
    :catchall_7
    move-exception v0

    .line 309
    invoke-static {v2, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 310
    .line 311
    .line 312
    throw v0

    .line 313
    :cond_15
    :goto_12
    if-eqz v3, :cond_17

    .line 314
    .line 315
    invoke-virtual {v12}, Ljava/io/File;->exists()Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-eqz v0, :cond_16

    .line 320
    .line 321
    invoke-virtual {v12}, Ljava/io/File;->isFile()Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-eqz v0, :cond_16

    .line 326
    .line 327
    invoke-virtual {v12}, Ljava/io/File;->canRead()Z

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_16

    .line 332
    .line 333
    invoke-virtual {v12}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    sget v2, Lׅ/rs;->X:I

    .line 338
    .line 339
    const/4 v8, 0x0

    .line 340
    const/4 v9, 0x0

    .line 341
    invoke-virtual {v10, v0, v9, v8}, Landroid/content/Context;->openOrCreateDatabase(Ljava/lang/String;ILandroid/database/sqlite/SQLiteDatabase$CursorFactory;)Landroid/database/sqlite/SQLiteDatabase;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    :try_start_d
    invoke-interface {v3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 346
    .line 347
    .line 348
    invoke-static {v2, v8}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 349
    .line 350
    .line 351
    goto :goto_13

    .line 352
    :catchall_8
    move-exception v0

    .line 353
    move-object v3, v0

    .line 354
    :try_start_e
    throw v3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 355
    :catchall_9
    move-exception v0

    .line 356
    invoke-static {v2, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 357
    .line 358
    .line 359
    throw v0

    .line 360
    :cond_16
    const/4 v8, 0x0

    .line 361
    invoke-interface {v3, v8}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    :cond_17
    :goto_13
    if-eqz v4, :cond_19

    .line 365
    .line 366
    invoke-virtual {v14}, Ljava/io/File;->exists()Z

    .line 367
    .line 368
    .line 369
    move-result v0

    .line 370
    if-eqz v0, :cond_18

    .line 371
    .line 372
    invoke-virtual {v14}, Ljava/io/File;->isFile()Z

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    if-eqz v0, :cond_18

    .line 377
    .line 378
    invoke-virtual {v14}, Ljava/io/File;->canRead()Z

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    if-eqz v0, :cond_18

    .line 383
    .line 384
    invoke-virtual {v14}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    sget v2, Lׅ/rs;->X:I

    .line 389
    .line 390
    const/4 v8, 0x0

    .line 391
    const/4 v9, 0x0

    .line 392
    invoke-virtual {v10, v0, v9, v8}, Landroid/content/Context;->openOrCreateDatabase(Ljava/lang/String;ILandroid/database/sqlite/SQLiteDatabase$CursorFactory;)Landroid/database/sqlite/SQLiteDatabase;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    :try_start_f
    invoke-interface {v4, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_a

    .line 397
    .line 398
    .line 399
    invoke-static {v2, v8}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 400
    .line 401
    .line 402
    goto :goto_14

    .line 403
    :catchall_a
    move-exception v0

    .line 404
    move-object v3, v0

    .line 405
    :try_start_10
    throw v3
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_b

    .line 406
    :catchall_b
    move-exception v0

    .line 407
    invoke-static {v2, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 408
    .line 409
    .line 410
    throw v0

    .line 411
    :cond_18
    const/4 v8, 0x0

    .line 412
    invoke-interface {v4, v8}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    :cond_19
    :goto_14
    if-eqz p3, :cond_1a

    .line 416
    .line 417
    invoke-virtual {v12}, Ljava/io/File;->delete()Z

    .line 418
    .line 419
    .line 420
    invoke-virtual {v14}, Ljava/io/File;->delete()Z

    .line 421
    .line 422
    .line 423
    :cond_1a
    return-void

    .line 424
    :cond_1b
    :try_start_11
    new-instance v0, Ljava/lang/RuntimeException;

    .line 425
    .line 426
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 427
    .line 428
    .line 429
    throw v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_3

    .line 430
    :goto_15
    :try_start_12
    throw v2
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_c

    .line 431
    :catchall_c
    move-exception v0

    .line 432
    invoke-static {v5, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 433
    .line 434
    .line 435
    throw v0
.end method

.method public final А(Landroid/os/ParcelFileDescriptor;Ljava/io/File;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/FileInputStream;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-static {v0}, Lkotlin/io/CloseableKt;->readBytes(Ljava/io/InputStream;)[B

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 14
    invoke-virtual {v0}, Ljava/io/FileInputStream;->close()V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, Lׅ/hf0;->B([B)[B

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 v0, 0x0

    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 25
    .line 26
    invoke-direct {v1, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Ljava/util/zip/ZipInputStream;

    .line 30
    .line 31
    invoke-direct {p1, v1}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    .line 32
    .line 33
    .line 34
    :try_start_1
    invoke-virtual {p1}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :goto_0
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/util/zip/ZipEntry;->isDirectory()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-nez v2, :cond_0

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const-string v2, "settings-export"

    .line 51
    .line 52
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    new-instance v1, Ljava/io/FileOutputStream;

    .line 59
    .line 60
    invoke-direct {v1, p2, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    .line 63
    :try_start_2
    invoke-static {p1, v1}, Lkotlin/io/CloseableKt;->copyTo$default(Ljava/io/InputStream;Ljava/io/OutputStream;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    .line 65
    .line 66
    :try_start_3
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/util/zip/ZipInputStream;->close()V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :catchall_0
    move-exception p2

    .line 74
    goto :goto_1

    .line 75
    :catchall_1
    move-exception p2

    .line 76
    :try_start_4
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    :catchall_2
    move-exception v0

    .line 78
    :try_start_5
    invoke-static {v1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_0
    invoke-virtual {p1}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    .line 83
    .line 84
    .line 85
    move-result-object v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    invoke-virtual {p1}, Ljava/util/zip/ZipInputStream;->close()V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :goto_1
    :try_start_6
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 92
    :catchall_3
    move-exception v0

    .line 93
    invoke-static {p1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    throw v0

    .line 97
    :cond_2
    :goto_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 98
    .line 99
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    const/4 v1, 0x1

    .line 104
    new-array v1, v1, [Ljava/lang/Object;

    .line 105
    .line 106
    aput-object p2, v1, v0

    .line 107
    .line 108
    iget-object p2, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 109
    .line 110
    const v0, 0x7f0801ec

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2, v0, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p1

    .line 121
    :catchall_4
    move-exception p1

    .line 122
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 123
    :catchall_5
    move-exception p2

    .line 124
    invoke-static {v0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    throw p2
.end method
