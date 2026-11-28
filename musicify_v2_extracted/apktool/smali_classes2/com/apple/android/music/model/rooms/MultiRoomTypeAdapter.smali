.class public Lcom/apple/android/music/model/rooms/MultiRoomTypeAdapter;
.super Lcom/google/gson/TypeAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/gson/TypeAdapter<",
        "Lcom/apple/android/music/model/PageModule;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/gson/TypeAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cloneSegmentInformation(Lcom/apple/android/music/model/PageModule;)Lcom/apple/android/music/model/PageModule;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getRoomUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PageModule;->setRoomUrl(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getDescription()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PageModule;->setDescription(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getSeparatorOverride()Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getSeparatorOverride()Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->getSeparatorOverrideType()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PageModule;->setSeparatorOverride(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule$DisplayType;->getDisplayType()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PageModule;->setViewDisplayType(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 66
    .line 67
    .line 68
    return-object p0
.end method

.method private readAdamIds(Lcom/google/gson/stream/JsonReader;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/gson/stream/JsonReader;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/gson/stream/JsonToken;->NULL:Lcom/google/gson/stream/JsonToken;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->peek()Lcom/google/gson/stream/JsonToken;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextNull()V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-static {p1}, LHd/a;->d(Lcom/google/gson/stream/JsonReader;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endArray()V

    .line 37
    .line 38
    .line 39
    return-object p0
.end method

.method private readLink(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/CollectionItemView;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 5
    .line 6
    const/16 v0, 0x10

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "url"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-string v1, "title"

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const-string v1, "target"

    .line 54
    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    const-string v0, "external"

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLinkExternal(Z)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 80
    .line 81
    .line 82
    return-object p0
.end method

.method private readSegment(Lcom/google/gson/stream/JsonReader;)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/gson/stream/JsonReader;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/PageModule;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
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
    new-instance v1, Lcom/apple/android/music/model/PageModule;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v2, Lcom/google/gson/stream/JsonToken;->NULL:Lcom/google/gson/stream/JsonToken;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->peek()Lcom/google/gson/stream/JsonToken;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextNull()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 32
    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    move v5, v4

    .line 37
    move-object v4, v3

    .line 38
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    const/4 v7, 0x5

    .line 43
    if-eqz v6, :cond_1e

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    const-string v8, "title"

    .line 50
    .line 51
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    if-eqz v9, :cond_1

    .line 56
    .line 57
    invoke-static {p1}, Lcom/apple/android/music/typeadapter/TypeAdapterUtil;->nextOptionalString(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const-string v9, "fcMetadata"

    .line 66
    .line 67
    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v9

    .line 71
    if-eqz v9, :cond_11

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 74
    .line 75
    .line 76
    :goto_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-eqz v6, :cond_10

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    const-string v8, "lockupStyle"

    .line 87
    .line 88
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_f

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    const-string v8, "Spotlight"

    .line 99
    .line 100
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-eqz v8, :cond_2

    .line 105
    .line 106
    const/4 v6, 0x1

    .line 107
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    const-string v8, "Spotlight+ShortCopy"

    .line 112
    .line 113
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-nez v8, :cond_e

    .line 118
    .line 119
    const-string v8, "Spotlight+Copy"

    .line 120
    .line 121
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    if-eqz v8, :cond_3

    .line 126
    .line 127
    goto/16 :goto_5

    .line 128
    .line 129
    :cond_3
    const-string v8, "Grid"

    .line 130
    .line 131
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-eqz v8, :cond_4

    .line 136
    .line 137
    const/4 v6, 0x3

    .line 138
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_4
    const-string v8, "Grid+ShortCopy"

    .line 143
    .line 144
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v8

    .line 148
    if-nez v8, :cond_d

    .line 149
    .line 150
    const-string v8, "Grid+Copy"

    .line 151
    .line 152
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-eqz v8, :cond_5

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_5
    const-string v8, "Default"

    .line 160
    .line 161
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    if-eqz v8, :cond_6

    .line 166
    .line 167
    invoke-virtual {v1, v7}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_6
    const-string v8, "Default+ShortCopy"

    .line 172
    .line 173
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v8

    .line 177
    if-nez v8, :cond_c

    .line 178
    .line 179
    const-string v8, "Default+Copy"

    .line 180
    .line 181
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v8

    .line 185
    if-eqz v8, :cond_7

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_7
    const-string v8, "Exclusive"

    .line 189
    .line 190
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v8

    .line 194
    if-eqz v8, :cond_8

    .line 195
    .line 196
    const/4 v6, 0x7

    .line 197
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 198
    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_8
    const-string v8, "Exclusive+ShortCopy"

    .line 202
    .line 203
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v8

    .line 207
    if-nez v8, :cond_b

    .line 208
    .line 209
    const-string v8, "Exclusive+Copy"

    .line 210
    .line 211
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v8

    .line 215
    if-eqz v8, :cond_9

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_9
    const-string v8, "SmallStack"

    .line 219
    .line 220
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    if-eqz v6, :cond_a

    .line 225
    .line 226
    const/16 v6, 0x9

    .line 227
    .line 228
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 229
    .line 230
    .line 231
    goto/16 :goto_1

    .line 232
    .line 233
    :cond_a
    invoke-virtual {v1, v7}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 234
    .line 235
    .line 236
    goto/16 :goto_1

    .line 237
    .line 238
    :cond_b
    :goto_2
    const/16 v6, 0x8

    .line 239
    .line 240
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :cond_c
    :goto_3
    const/4 v6, 0x6

    .line 246
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 247
    .line 248
    .line 249
    goto/16 :goto_1

    .line 250
    .line 251
    :cond_d
    :goto_4
    const/4 v6, 0x4

    .line 252
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 253
    .line 254
    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :cond_e
    :goto_5
    const/4 v6, 0x2

    .line 258
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 259
    .line 260
    .line 261
    goto/16 :goto_1

    .line 262
    .line 263
    :cond_f
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 264
    .line 265
    .line 266
    goto/16 :goto_1

    .line 267
    .line 268
    :cond_10
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 269
    .line 270
    .line 271
    goto/16 :goto_0

    .line 272
    .line 273
    :cond_11
    const-string v7, "adamIds"

    .line 274
    .line 275
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    if-eqz v7, :cond_12

    .line 280
    .line 281
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/rooms/MultiRoomTypeAdapter;->readAdamIds(Lcom/google/gson/stream/JsonReader;)Ljava/util/List;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    .line 286
    .line 287
    .line 288
    goto/16 :goto_0

    .line 289
    .line 290
    :cond_12
    const-string v7, "seeAllUrl"

    .line 291
    .line 292
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v7

    .line 296
    if-eqz v7, :cond_15

    .line 297
    .line 298
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 299
    .line 300
    .line 301
    :goto_6
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 302
    .line 303
    .line 304
    move-result v6

    .line 305
    if-eqz v6, :cond_14

    .line 306
    .line 307
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v6

    .line 311
    const-string v7, "url"

    .line 312
    .line 313
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v6

    .line 317
    if-eqz v6, :cond_13

    .line 318
    .line 319
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v6

    .line 323
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setRoomUrl(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    goto :goto_6

    .line 327
    :cond_13
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 328
    .line 329
    .line 330
    goto :goto_6

    .line 331
    :cond_14
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 332
    .line 333
    .line 334
    goto/16 :goto_0

    .line 335
    .line 336
    :cond_15
    const-string v7, "fcKind"

    .line 337
    .line 338
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v7

    .line 342
    if-eqz v7, :cond_16

    .line 343
    .line 344
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    goto/16 :goto_0

    .line 349
    .line 350
    :cond_16
    const-string v7, "displayStyle"

    .line 351
    .line 352
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v7

    .line 356
    if-eqz v7, :cond_17

    .line 357
    .line 358
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v4

    .line 362
    goto/16 :goto_0

    .line 363
    .line 364
    :cond_17
    const-string v7, "children"

    .line 365
    .line 366
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v7

    .line 370
    if-eqz v7, :cond_19

    .line 371
    .line 372
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginArray()V

    .line 373
    .line 374
    .line 375
    :goto_7
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 376
    .line 377
    .line 378
    move-result v6

    .line 379
    if-eqz v6, :cond_18

    .line 380
    .line 381
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/rooms/MultiRoomTypeAdapter;->readLink(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/CollectionItemView;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    goto :goto_7

    .line 389
    :cond_18
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endArray()V

    .line 390
    .line 391
    .line 392
    goto/16 :goto_0

    .line 393
    .line 394
    :cond_19
    const-string v7, "description"

    .line 395
    .line 396
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    move-result v7

    .line 400
    if-eqz v7, :cond_1a

    .line 401
    .line 402
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v6

    .line 406
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setDescription(Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    goto/16 :goto_0

    .line 410
    .line 411
    :cond_1a
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result v7

    .line 415
    if-eqz v7, :cond_1b

    .line 416
    .line 417
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v6

    .line 421
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    goto/16 :goto_0

    .line 425
    .line 426
    :cond_1b
    const-string v7, "separatorOverride"

    .line 427
    .line 428
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v7

    .line 432
    if-eqz v7, :cond_1c

    .line 433
    .line 434
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v6

    .line 438
    invoke-virtual {v1, v6}, Lcom/apple/android/music/model/PageModule;->setSeparatorOverride(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    goto/16 :goto_0

    .line 442
    .line 443
    :cond_1c
    const-string v7, "listType"

    .line 444
    .line 445
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v6

    .line 449
    if-eqz v6, :cond_1d

    .line 450
    .line 451
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextBoolean()Z

    .line 452
    .line 453
    .line 454
    move-result v5

    .line 455
    goto/16 :goto_0

    .line 456
    .line 457
    :cond_1d
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 458
    .line 459
    .line 460
    goto/16 :goto_0

    .line 461
    .line 462
    :cond_1e
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 463
    .line 464
    .line 465
    move-result v6

    .line 466
    if-nez v6, :cond_21

    .line 467
    .line 468
    if-eqz v3, :cond_21

    .line 469
    .line 470
    if-eqz v4, :cond_21

    .line 471
    .line 472
    const/16 v5, 0x195

    .line 473
    .line 474
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v5

    .line 478
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v5

    .line 482
    if-eqz v5, :cond_20

    .line 483
    .line 484
    const-string v3, "link"

    .line 485
    .line 486
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    move-result v3

    .line 490
    if-eqz v3, :cond_1f

    .line 491
    .line 492
    const/16 v3, 0xd

    .line 493
    .line 494
    invoke-virtual {v1, v3}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 495
    .line 496
    .line 497
    goto :goto_8

    .line 498
    :cond_1f
    const-string v3, "button"

    .line 499
    .line 500
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    move-result v3

    .line 504
    if-eqz v3, :cond_22

    .line 505
    .line 506
    const/16 v3, 0xe

    .line 507
    .line 508
    invoke-virtual {v1, v3}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 509
    .line 510
    .line 511
    goto :goto_8

    .line 512
    :cond_20
    const/16 v5, 0x194

    .line 513
    .line 514
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v5

    .line 518
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    move-result v3

    .line 522
    if-eqz v3, :cond_22

    .line 523
    .line 524
    const/16 v3, 0xf

    .line 525
    .line 526
    invoke-virtual {v1, v3}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v1, v4}, Lcom/apple/android/music/model/PageModule;->setViewDisplayType(Ljava/lang/String;)V

    .line 530
    .line 531
    .line 532
    goto :goto_8

    .line 533
    :cond_21
    const/16 v4, 0x159

    .line 534
    .line 535
    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v4

    .line 539
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v3

    .line 543
    if-eqz v3, :cond_22

    .line 544
    .line 545
    if-eqz v5, :cond_22

    .line 546
    .line 547
    sget-object v3, Lcom/apple/android/music/model/PageModule$DisplayType;->EXPANDED:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 548
    .line 549
    invoke-virtual {v3}, Lcom/apple/android/music/model/PageModule$DisplayType;->getDisplayType()Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v3

    .line 553
    invoke-virtual {v1, v3}, Lcom/apple/android/music/model/PageModule;->setViewDisplayType(Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    :cond_22
    :goto_8
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 557
    .line 558
    .line 559
    move-result v3

    .line 560
    if-nez v3, :cond_23

    .line 561
    .line 562
    invoke-virtual {v1, v7}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 563
    .line 564
    .line 565
    :cond_23
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 569
    .line 570
    .line 571
    move-result p1

    .line 572
    if-nez p1, :cond_25

    .line 573
    .line 574
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 575
    .line 576
    .line 577
    move-result-object p1

    .line 578
    :goto_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 579
    .line 580
    .line 581
    move-result v2

    .line 582
    if-eqz v2, :cond_24

    .line 583
    .line 584
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v2

    .line 588
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 589
    .line 590
    invoke-direct {p0, v1}, Lcom/apple/android/music/model/rooms/MultiRoomTypeAdapter;->cloneSegmentInformation(Lcom/apple/android/music/model/PageModule;)Lcom/apple/android/music/model/PageModule;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v4

    .line 598
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/PageModule;->setLabel(Ljava/lang/String;)V

    .line 599
    .line 600
    .line 601
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object v4

    .line 605
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/PageModule;->setUrl(Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 609
    .line 610
    .line 611
    move-result v4

    .line 612
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/PageModule;->setContentType(I)V

    .line 613
    .line 614
    .line 615
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->isLinkExternal()Z

    .line 616
    .line 617
    .line 618
    move-result v2

    .line 619
    invoke-virtual {v3, v2}, Lcom/apple/android/music/model/PageModule;->setLinkExternal(Z)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    goto :goto_9

    .line 626
    :cond_24
    return-object v0

    .line 627
    :cond_25
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 628
    .line 629
    .line 630
    return-object v0
.end method


# virtual methods
.method public read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/PageModule;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/apple/android/music/model/PageModule;

    invoke-direct {v0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 4
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    const/4 v3, 0x0

    move-object v4, v3

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_7

    .line 7
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    move-result-object v5

    .line 8
    const-string v6, "pageTitle"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    const/16 v7, 0xa

    if-eqz v6, :cond_2

    if-nez v3, :cond_1

    .line 9
    new-instance v3, Lcom/apple/android/music/model/PageModule;

    invoke-direct {v3}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 10
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/typeadapter/TypeAdapterUtil;->nextOptionalString(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 11
    invoke-virtual {v3, v7}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    goto :goto_0

    .line 12
    :cond_2
    const-string v6, "description"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    .line 13
    new-instance v4, Lcom/apple/android/music/model/PageModule;

    invoke-direct {v4}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 14
    invoke-static {p1}, Lcom/apple/android/music/typeadapter/TypeAdapterUtil;->nextHTMLString(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Lcom/apple/android/music/model/PageModule;->setDescription(Ljava/lang/String;)V

    const/16 v5, 0xc

    .line 15
    invoke-virtual {v4, v5}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    goto :goto_0

    .line 16
    :cond_3
    const-string v6, "uber"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    .line 17
    new-instance v5, Lcom/apple/android/music/typeadapter/UberArtworkTypeAdapter;

    invoke-direct {v5}, Lcom/apple/android/music/typeadapter/UberArtworkTypeAdapter;-><init>()V

    .line 18
    invoke-virtual {v5, p1}, Lcom/apple/android/music/typeadapter/UberArtworkTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Lw2/b;

    move-result-object v5

    if-eqz v5, :cond_0

    .line 19
    new-instance v3, Lcom/apple/android/music/model/PageModule;

    invoke-direct {v3}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 20
    iget-object v6, v5, Lw2/b;->a:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v3, v6}, Lcom/apple/android/music/model/PageModule;->setImageUrl(Ljava/lang/String;)V

    .line 21
    iget-object v5, v5, Lw2/b;->b:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/PageModule;->setUberBgColor(I)V

    const/4 v5, 0x1

    .line 22
    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/PageModule;->setUberImage(Z)V

    .line 23
    invoke-virtual {v3, v7}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    goto :goto_0

    .line 24
    :cond_4
    const-string v6, "segments"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    .line 25
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginArray()V

    .line 26
    :goto_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    .line 27
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/rooms/MultiRoomTypeAdapter;->readSegment(Lcom/google/gson/stream/JsonReader;)Ljava/util/List;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    .line 28
    :cond_5
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endArray()V

    goto/16 :goto_0

    .line 29
    :cond_6
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    goto/16 :goto_0

    .line 30
    :cond_7
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    if-eqz v3, :cond_8

    .line 31
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_8
    if-eqz v4, :cond_9

    .line 32
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    :cond_9
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 34
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PageModule;->setChildren(Ljava/util/List;)V

    return-object v0
.end method

.method public bridge synthetic read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/rooms/MultiRoomTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/PageModule;

    move-result-object p0

    return-object p0
.end method

.method public write(Lcom/google/gson/stream/JsonWriter;Lcom/apple/android/music/model/PageModule;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public bridge synthetic write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/model/rooms/MultiRoomTypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Lcom/apple/android/music/model/PageModule;)V

    return-void
.end method
