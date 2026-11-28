.class public Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;
.super Lׅ/jg0;
.source "_"

# interfaces
.implements Lׅ/hg0;


# instance fields
.field public x:Ljava/nio/charset/CharsetDecoder;

.field public y:Ljava/nio/charset/CharsetDecoder;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/jg0;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-gtz p3, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    add-int/2addr p3, p2

    .line 15
    invoke-virtual {p1, p3}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 19
    .line 20
    .line 21
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/nio/charset/CharsetDecoder;->decode(Ljava/nio/ByteBuffer;)Ljava/nio/CharBuffer;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2}, Ljava/nio/CharBuffer;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2
    :try_end_0
    .catch Ljava/nio/charset/MalformedInputException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 36
    .line 37
    .line 38
    return-object p2

    .line 39
    :catchall_0
    move-exception p2

    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception p2

    .line 42
    :try_start_1
    const-string p3, " FFmpegPluginService"

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/nio/charset/MalformedInputException;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-static {p3, p2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :goto_0
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 69
    .line 70
    .line 71
    throw p2
.end method

.method public static у(Ljava/lang/String;)Z
    .locals 8

    .line 1
    const-string v0, "&#"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eq v0, v1, :cond_7

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v3, v0, 0x3

    .line 16
    .line 17
    const/16 v4, 0x3b

    .line 18
    .line 19
    const/4 v5, 0x4

    .line 20
    const/4 v6, 0x1

    .line 21
    if-le v1, v3, :cond_4

    .line 22
    .line 23
    add-int/lit8 v1, v0, 0x2

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/16 v7, 0x78

    .line 30
    .line 31
    if-ne v1, v7, :cond_4

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-ge v3, v1, :cond_7

    .line 39
    .line 40
    if-gt v0, v5, :cond_7

    .line 41
    .line 42
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-nez v7, :cond_2

    .line 51
    .line 52
    const/16 v7, 0x61

    .line 53
    .line 54
    if-lt v1, v7, :cond_0

    .line 55
    .line 56
    const/16 v7, 0x66

    .line 57
    .line 58
    if-le v1, v7, :cond_2

    .line 59
    .line 60
    :cond_0
    const/16 v7, 0x41

    .line 61
    .line 62
    if-lt v1, v7, :cond_1

    .line 63
    .line 64
    const/16 v7, 0x46

    .line 65
    .line 66
    if-le v1, v7, :cond_2

    .line 67
    .line 68
    :cond_1
    if-ne v1, v4, :cond_3

    .line 69
    .line 70
    if-ne v0, v5, :cond_3

    .line 71
    .line 72
    return v6

    .line 73
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 74
    .line 75
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_4
    add-int/lit8 v0, v0, 0x2

    .line 79
    .line 80
    const/4 v1, 0x0

    .line 81
    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-ge v0, v3, :cond_7

    .line 86
    .line 87
    if-gt v1, v5, :cond_7

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    invoke-static {v3}, Ljava/lang/Character;->isDigit(C)Z

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    if-nez v7, :cond_5

    .line 98
    .line 99
    if-ne v3, v4, :cond_6

    .line 100
    .line 101
    if-ne v1, v5, :cond_6

    .line 102
    .line 103
    return v6

    .line 104
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 105
    .line 106
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_7
    return v2
.end method


# virtual methods
.method public final x(I[BLׅ/d51;)Z
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Ljava/nio/Buffer;->capacity()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x0

    .line 20
    const-string v5, " FFmpegPluginService"

    .line 21
    .line 22
    const/16 v6, 0x20

    .line 23
    .line 24
    if-ge v3, v6, :cond_0

    .line 25
    .line 26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v3, "onMsg bad msg size="

    .line 29
    .line 30
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/nio/Buffer;->capacity()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v5, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return v4

    .line 48
    :cond_0
    const/16 v3, 0x14

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    const/4 v7, 0x1

    .line 55
    if-ne v3, v7, :cond_13

    .line 56
    .line 57
    const-string v3, ""

    .line 58
    .line 59
    const/16 v8, 0x1c

    .line 60
    .line 61
    :try_start_0
    invoke-virtual {v2, v8}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-lez v8, :cond_12

    .line 66
    .line 67
    iget-object v8, v1, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->x:Ljava/nio/charset/CharsetDecoder;

    .line 68
    .line 69
    if-nez v8, :cond_1

    .line 70
    .line 71
    sget-object v8, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 72
    .line 73
    invoke-virtual {v8}, Ljava/nio/charset/Charset;->newDecoder()Ljava/nio/charset/CharsetDecoder;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    iput-object v8, v1, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->x:Ljava/nio/charset/CharsetDecoder;

    .line 78
    .line 79
    sget-object v9, Ljava/nio/charset/CodingErrorAction;->REPORT:Ljava/nio/charset/CodingErrorAction;

    .line 80
    .line 81
    invoke-virtual {v8, v9}, Ljava/nio/charset/CharsetDecoder;->onMalformedInput(Ljava/nio/charset/CodingErrorAction;)Ljava/nio/charset/CharsetDecoder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v8, v9}, Ljava/nio/charset/CharsetDecoder;->onUnmappableCharacter(Ljava/nio/charset/CodingErrorAction;)Ljava/nio/charset/CharsetDecoder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception v0

    .line 89
    goto/16 :goto_9

    .line 90
    .line 91
    :cond_1
    :goto_0
    const/16 v9, 0x24

    .line 92
    .line 93
    :try_start_1
    invoke-virtual {v2, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 94
    .line 95
    .line 96
    move-result v10

    .line 97
    invoke-static {v8, v2, v9, v10}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 101
    add-int v12, v9, v10

    .line 102
    .line 103
    :try_start_2
    invoke-virtual {v2, v12}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 104
    .line 105
    .line 106
    move-result v12

    .line 107
    add-int/lit8 v10, v10, 0x28

    .line 108
    .line 109
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 113
    add-int/2addr v10, v12

    .line 114
    :try_start_3
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 115
    .line 116
    .line 117
    move-result v12

    .line 118
    add-int/lit8 v10, v10, 0x4

    .line 119
    .line 120
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v14
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 124
    add-int/2addr v10, v12

    .line 125
    :try_start_4
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 126
    .line 127
    .line 128
    move-result v12

    .line 129
    add-int/lit8 v10, v10, 0x4

    .line 130
    .line 131
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v15
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 135
    add-int/2addr v10, v12

    .line 136
    :try_start_5
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 137
    .line 138
    .line 139
    move-result v12

    .line 140
    add-int/lit8 v10, v10, 0x4

    .line 141
    .line 142
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v16
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 146
    add-int/2addr v10, v12

    .line 147
    :try_start_6
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    add-int/lit8 v10, v10, 0x4

    .line 152
    .line 153
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v17
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 157
    add-int/2addr v10, v12

    .line 158
    :try_start_7
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 159
    .line 160
    .line 161
    move-result v12

    .line 162
    add-int/lit8 v10, v10, 0x4

    .line 163
    .line 164
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v10
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 168
    :goto_1
    const/4 v12, 0x1

    .line 169
    goto/16 :goto_7

    .line 170
    .line 171
    :catchall_1
    move-object/from16 v17, v3

    .line 172
    .line 173
    goto :goto_6

    .line 174
    :catchall_2
    move-object/from16 v16, v3

    .line 175
    .line 176
    :goto_2
    move-object/from16 v17, v16

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :catchall_3
    move-object v15, v3

    .line 180
    :goto_3
    move-object/from16 v16, v15

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :catchall_4
    move-object v14, v3

    .line 184
    :goto_4
    move-object v15, v14

    .line 185
    goto :goto_3

    .line 186
    :catchall_5
    move-object v13, v3

    .line 187
    :goto_5
    move-object v14, v13

    .line 188
    goto :goto_4

    .line 189
    :catchall_6
    move-object v11, v3

    .line 190
    move-object v13, v11

    .line 191
    goto :goto_5

    .line 192
    :catchall_7
    :goto_6
    :try_start_8
    sget-object v10, Lׅ/sk;->В:Ljava/nio/charset/Charset;

    .line 193
    .line 194
    sget-object v12, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 195
    .line 196
    if-eq v10, v12, :cond_4

    .line 197
    .line 198
    iget-object v8, v1, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->y:Ljava/nio/charset/CharsetDecoder;

    .line 199
    .line 200
    if-eqz v8, :cond_2

    .line 201
    .line 202
    invoke-virtual {v8}, Ljava/nio/charset/CharsetDecoder;->charset()Ljava/nio/charset/Charset;

    .line 203
    .line 204
    .line 205
    move-result-object v12

    .line 206
    if-eq v12, v10, :cond_3

    .line 207
    .line 208
    :cond_2
    invoke-virtual {v10}, Ljava/nio/charset/Charset;->newDecoder()Ljava/nio/charset/CharsetDecoder;

    .line 209
    .line 210
    .line 211
    move-result-object v8

    .line 212
    iput-object v8, v1, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->y:Ljava/nio/charset/CharsetDecoder;

    .line 213
    .line 214
    sget-object v10, Ljava/nio/charset/CodingErrorAction;->REPORT:Ljava/nio/charset/CodingErrorAction;

    .line 215
    .line 216
    invoke-virtual {v8, v10}, Ljava/nio/charset/CharsetDecoder;->onMalformedInput(Ljava/nio/charset/CodingErrorAction;)Ljava/nio/charset/CharsetDecoder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v8, v10}, Ljava/nio/charset/CharsetDecoder;->onUnmappableCharacter(Ljava/nio/charset/CodingErrorAction;)Ljava/nio/charset/CharsetDecoder;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 220
    .line 221
    .line 222
    :cond_3
    :try_start_9
    invoke-virtual {v2, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 223
    .line 224
    .line 225
    move-result v10

    .line 226
    invoke-static {v8, v2, v9, v10}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v11

    .line 230
    add-int v12, v9, v10

    .line 231
    .line 232
    invoke-virtual {v2, v12}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 233
    .line 234
    .line 235
    move-result v12

    .line 236
    add-int/lit8 v10, v10, 0x28

    .line 237
    .line 238
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v13

    .line 242
    add-int/2addr v10, v12

    .line 243
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 244
    .line 245
    .line 246
    move-result v12

    .line 247
    add-int/lit8 v10, v10, 0x4

    .line 248
    .line 249
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v14

    .line 253
    add-int/2addr v10, v12

    .line 254
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 255
    .line 256
    .line 257
    move-result v12

    .line 258
    add-int/lit8 v10, v10, 0x4

    .line 259
    .line 260
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v15

    .line 264
    add-int/2addr v10, v12

    .line 265
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 266
    .line 267
    .line 268
    move-result v12

    .line 269
    add-int/lit8 v10, v10, 0x4

    .line 270
    .line 271
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v16

    .line 275
    add-int/2addr v10, v12

    .line 276
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 277
    .line 278
    .line 279
    move-result v12

    .line 280
    add-int/lit8 v10, v10, 0x4

    .line 281
    .line 282
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v17

    .line 286
    add-int/2addr v10, v12

    .line 287
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 288
    .line 289
    .line 290
    move-result v12

    .line 291
    add-int/lit8 v10, v10, 0x4

    .line 292
    .line 293
    invoke-static {v8, v2, v10, v12}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v10
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    .line 297
    goto/16 :goto_1

    .line 298
    .line 299
    :catchall_8
    nop

    .line 300
    :cond_4
    move-object v10, v3

    .line 301
    const/4 v12, 0x0

    .line 302
    :goto_7
    if-nez v12, :cond_5

    .line 303
    .line 304
    :try_start_a
    invoke-virtual {v2, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 305
    .line 306
    .line 307
    move-result v6

    .line 308
    new-instance v11, Ljava/lang/String;

    .line 309
    .line 310
    sget-object v10, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 311
    .line 312
    invoke-direct {v11, v0, v9, v6, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 313
    .line 314
    .line 315
    add-int/2addr v9, v6

    .line 316
    invoke-virtual {v2, v9}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 317
    .line 318
    .line 319
    move-result v9

    .line 320
    add-int/lit8 v6, v6, 0x28

    .line 321
    .line 322
    new-instance v13, Ljava/lang/String;

    .line 323
    .line 324
    invoke-direct {v13, v0, v6, v9, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 325
    .line 326
    .line 327
    add-int/2addr v6, v9

    .line 328
    invoke-virtual {v2, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 329
    .line 330
    .line 331
    move-result v9

    .line 332
    add-int/lit8 v6, v6, 0x4

    .line 333
    .line 334
    new-instance v14, Ljava/lang/String;

    .line 335
    .line 336
    invoke-direct {v14, v0, v6, v9, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 337
    .line 338
    .line 339
    add-int/2addr v6, v9

    .line 340
    invoke-virtual {v2, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 341
    .line 342
    .line 343
    move-result v9

    .line 344
    add-int/lit8 v6, v6, 0x4

    .line 345
    .line 346
    new-instance v15, Ljava/lang/String;

    .line 347
    .line 348
    invoke-direct {v15, v0, v6, v9, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 349
    .line 350
    .line 351
    add-int/2addr v6, v9

    .line 352
    invoke-virtual {v2, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 353
    .line 354
    .line 355
    move-result v9

    .line 356
    add-int/lit8 v6, v6, 0x4

    .line 357
    .line 358
    new-instance v12, Ljava/lang/String;

    .line 359
    .line 360
    invoke-direct {v12, v0, v6, v9, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 361
    .line 362
    .line 363
    add-int/2addr v6, v9

    .line 364
    invoke-virtual {v2, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    add-int/lit8 v6, v6, 0x4

    .line 369
    .line 370
    invoke-static {v8, v2, v6, v0}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v17

    .line 374
    add-int/2addr v6, v0

    .line 375
    invoke-virtual {v2, v6}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    add-int/lit8 v6, v6, 0x4

    .line 380
    .line 381
    invoke-static {v8, v2, v6, v0}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->К(Ljava/nio/charset/CharsetDecoder;Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v10

    .line 385
    move-object/from16 v16, v12

    .line 386
    .line 387
    :cond_5
    invoke-static {v13}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->у(Ljava/lang/String;)Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-eqz v0, :cond_6

    .line 392
    .line 393
    invoke-static {v13}, Lcom/maxmpz/utils/Utils;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v13

    .line 397
    :cond_6
    move-object v12, v13

    .line 398
    invoke-static {v14}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->у(Ljava/lang/String;)Z

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    if-eqz v0, :cond_7

    .line 403
    .line 404
    invoke-static {v14}, Lcom/maxmpz/utils/Utils;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v14

    .line 408
    :cond_7
    invoke-static {v15}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->у(Ljava/lang/String;)Z

    .line 409
    .line 410
    .line 411
    move-result v0

    .line 412
    if-eqz v0, :cond_8

    .line 413
    .line 414
    invoke-static {v15}, Lcom/maxmpz/utils/Utils;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v15

    .line 418
    :cond_8
    invoke-static/range {v16 .. v16}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->у(Ljava/lang/String;)Z

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    if-eqz v0, :cond_9

    .line 423
    .line 424
    invoke-static/range {v16 .. v16}, Lcom/maxmpz/utils/Utils;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v16

    .line 428
    :cond_9
    invoke-static/range {v17 .. v17}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->у(Ljava/lang/String;)Z

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    if-eqz v0, :cond_a

    .line 433
    .line 434
    invoke-static/range {v17 .. v17}, Lcom/maxmpz/utils/Utils;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v17

    .line 438
    :cond_a
    invoke-static {v10}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->у(Ljava/lang/String;)Z

    .line 439
    .line 440
    .line 441
    move-result v0

    .line 442
    if-eqz v0, :cond_b

    .line 443
    .line 444
    invoke-static {v10}, Lcom/maxmpz/utils/Utils;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v10

    .line 448
    :cond_b
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    if-lez v0, :cond_11

    .line 453
    .line 454
    const-string v0, "text="

    .line 455
    .line 456
    invoke-virtual {v14, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    const/4 v2, -0x1

    .line 461
    if-eq v0, v2, :cond_d

    .line 462
    .line 463
    add-int/lit8 v6, v0, 0x5

    .line 464
    .line 465
    invoke-virtual {v14, v6}, Ljava/lang/String;->charAt(I)C

    .line 466
    .line 467
    .line 468
    move-result v6

    .line 469
    const/16 v8, 0x22

    .line 470
    .line 471
    if-ne v6, v8, :cond_c

    .line 472
    .line 473
    add-int/lit8 v6, v0, 0x6

    .line 474
    .line 475
    invoke-virtual {v14, v8, v6}, Ljava/lang/String;->indexOf(II)I

    .line 476
    .line 477
    .line 478
    move-result v8

    .line 479
    if-eq v8, v2, :cond_c

    .line 480
    .line 481
    invoke-virtual {v14, v6, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v15

    .line 485
    :cond_c
    invoke-virtual {v14, v4, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v14

    .line 489
    :cond_d
    const-string v0, "-"

    .line 490
    .line 491
    invoke-virtual {v14, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    array-length v6, v0

    .line 496
    if-lez v6, :cond_11

    .line 497
    .line 498
    array-length v6, v0

    .line 499
    const/4 v8, 0x3

    .line 500
    const/4 v9, 0x2

    .line 501
    if-lt v6, v8, :cond_e

    .line 502
    .line 503
    const/4 v6, 0x0

    .line 504
    goto :goto_8

    .line 505
    :cond_e
    array-length v6, v0

    .line 506
    if-ne v6, v9, :cond_f

    .line 507
    .line 508
    const/4 v6, 0x0

    .line 509
    const/4 v9, 0x1

    .line 510
    goto :goto_8

    .line 511
    :cond_f
    const/4 v6, -0x1

    .line 512
    const/4 v9, 0x0

    .line 513
    :goto_8
    invoke-static {v15}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 514
    .line 515
    .line 516
    move-result v8

    .line 517
    if-eqz v8, :cond_10

    .line 518
    .line 519
    aget-object v8, v0, v9

    .line 520
    .line 521
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v8

    .line 525
    move-object v15, v8

    .line 526
    :cond_10
    if-eq v6, v2, :cond_11

    .line 527
    .line 528
    aget-object v0, v0, v6

    .line 529
    .line 530
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v16

    .line 534
    :cond_11
    move-object v13, v15

    .line 535
    move-object/from16 v14, v16

    .line 536
    .line 537
    move-object/from16 v15, v17

    .line 538
    .line 539
    move-object/from16 v16, v10

    .line 540
    .line 541
    filled-new-array/range {v11 .. v16}, [Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    iget-object v2, v1, Lׅ/jg0;->B:Landroid/content/Context;

    .line 546
    .line 547
    const v6, 0x7f0d0037

    .line 548
    .line 549
    .line 550
    invoke-static {v2, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 551
    .line 552
    .line 553
    move-result-object v2

    .line 554
    const v6, 0x7f0d03cc

    .line 555
    .line 556
    .line 557
    invoke-interface {v2, v6, v4, v4, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 558
    .line 559
    .line 560
    goto :goto_a

    .line 561
    :goto_9
    invoke-static {v5, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 562
    .line 563
    .line 564
    :cond_12
    :goto_a
    return v7

    .line 565
    :cond_13
    const-string v0, "onMsg bad msgID="

    .line 566
    .line 567
    invoke-static {v3, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v0

    .line 571
    invoke-static {v5, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    return v4
.end method

.method public final А()I
    .locals 1

    .line 1
    const v0, 0x7f020274

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final В(Lׅ/d51;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lׅ/p20;->a:Lׅ/pt1;

    .line 4
    .line 5
    iget v6, v1, Lׅ/zf0;->А:I

    .line 6
    .line 7
    sget-object v1, Lׅ/p20;->b:Lׅ/pt1;

    .line 8
    .line 9
    iget v7, v1, Lׅ/zf0;->А:I

    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    const/4 v9, 0x0

    .line 13
    iget v3, v0, Lׅ/jg0;->A:I

    .line 14
    .line 15
    const/4 v4, 0x5

    .line 16
    const/16 v5, 0x1000

    .line 17
    .line 18
    move-object/from16 v2, p1

    .line 19
    .line 20
    invoke-interface/range {v2 .. v9}, Lׅ/d51;->В(IIIIIII)Z

    .line 21
    .line 22
    .line 23
    sget-object v1, Lׅ/p20;->d:Lׅ/st1;

    .line 24
    .line 25
    iget-object v1, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/16 v2, 0x1000

    .line 40
    .line 41
    array-length v3, v1

    .line 42
    iget v4, v0, Lׅ/jg0;->A:I

    .line 43
    .line 44
    const/4 v5, 0x3

    .line 45
    invoke-static {v4, v5, v2, v3}, Lׅ/ww0;->A(IIII)Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 50
    .line 51
    .line 52
    move-object/from16 v10, p1

    .line 53
    .line 54
    invoke-interface {v10, v2}, Lׅ/d51;->B(Ljava/nio/ByteBuffer;)Z

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    move-object/from16 v10, p1

    .line 59
    .line 60
    const/16 v16, 0x0

    .line 61
    .line 62
    const/16 v17, 0x0

    .line 63
    .line 64
    iget v11, v0, Lׅ/jg0;->A:I

    .line 65
    .line 66
    const/4 v12, 0x4

    .line 67
    const/16 v13, 0x1000

    .line 68
    .line 69
    const/4 v14, 0x0

    .line 70
    const/4 v15, 0x0

    .line 71
    invoke-interface/range {v10 .. v17}, Lׅ/d51;->В(IIIIIII)Z

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final Х(ILׅ/d51;)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/decoder/ffmpeg/FfmpegPluginService;->В(Lׅ/d51;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final х()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
