.class public final Lׅ/xf2;
.super Lׅ/ak2;
.source "_"


# static fields
.field public static final o:Ljava/lang/String;


# instance fields
.field public final H:Lׅ/mg2;

.field public final K:Lׅ/mg2;

.field public final O:Lׅ/mg2;

.field public final P:Lׅ/mg2;

.field public X:Ljava/lang/Long;

.field public final p:Lׅ/mg2;

.field public x:Lׅ/xz1;

.field public y:I

.field public final К:Lׅ/mg2;

.field public final Н:Lׅ/mg2;

.field public final О:Lׅ/mg2;

.field public final Р:Lׅ/mg2;

.field public Х:Lcom/google/android/gms/cast/MediaStatus;

.field public final о:Lׅ/mg2;

.field public final р:Lׅ/mg2;

.field public final у:Lׅ/mg2;

.field public х:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    const-string v0, "urn:x-cast:com.google.cast.media"

    .line 4
    .line 5
    sput-object v0, Lׅ/xf2;->o:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lׅ/xf2;->o:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/ak2;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, -0x1

    .line 9
    iput v1, v0, Lׅ/xf2;->y:I

    .line 10
    .line 11
    new-instance v1, Lׅ/mg2;

    .line 12
    .line 13
    const-string v2, "load"

    .line 14
    .line 15
    const-wide/32 v3, 0x5265c00

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v2, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 19
    .line 20
    .line 21
    iput-object v1, v0, Lׅ/xf2;->у:Lׅ/mg2;

    .line 22
    .line 23
    new-instance v2, Lׅ/mg2;

    .line 24
    .line 25
    const-string v5, "pause"

    .line 26
    .line 27
    invoke-direct {v2, v5, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 28
    .line 29
    .line 30
    iput-object v2, v0, Lׅ/xf2;->К:Lׅ/mg2;

    .line 31
    .line 32
    new-instance v5, Lׅ/mg2;

    .line 33
    .line 34
    const-string v6, "play"

    .line 35
    .line 36
    invoke-direct {v5, v6, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 37
    .line 38
    .line 39
    iput-object v5, v0, Lׅ/xf2;->K:Lׅ/mg2;

    .line 40
    .line 41
    new-instance v6, Lׅ/mg2;

    .line 42
    .line 43
    const-string v7, "stop"

    .line 44
    .line 45
    invoke-direct {v6, v7, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 46
    .line 47
    .line 48
    iput-object v6, v0, Lׅ/xf2;->Н:Lׅ/mg2;

    .line 49
    .line 50
    new-instance v7, Lׅ/mg2;

    .line 51
    .line 52
    const-wide/16 v8, 0x2710

    .line 53
    .line 54
    const-string v10, "seek"

    .line 55
    .line 56
    invoke-direct {v7, v10, v8, v9}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 57
    .line 58
    .line 59
    iput-object v7, v0, Lׅ/xf2;->H:Lׅ/mg2;

    .line 60
    .line 61
    new-instance v8, Lׅ/mg2;

    .line 62
    .line 63
    const-string v9, "volume"

    .line 64
    .line 65
    invoke-direct {v8, v9, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 66
    .line 67
    .line 68
    iput-object v8, v0, Lׅ/xf2;->Р:Lׅ/mg2;

    .line 69
    .line 70
    new-instance v9, Lׅ/mg2;

    .line 71
    .line 72
    const-string v10, "mute"

    .line 73
    .line 74
    invoke-direct {v9, v10, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 75
    .line 76
    .line 77
    iput-object v9, v0, Lׅ/xf2;->P:Lׅ/mg2;

    .line 78
    .line 79
    new-instance v10, Lׅ/mg2;

    .line 80
    .line 81
    const-string v11, "status"

    .line 82
    .line 83
    invoke-direct {v10, v11, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 84
    .line 85
    .line 86
    iput-object v10, v0, Lׅ/xf2;->р:Lׅ/mg2;

    .line 87
    .line 88
    new-instance v11, Lׅ/mg2;

    .line 89
    .line 90
    const-string v12, "activeTracks"

    .line 91
    .line 92
    invoke-direct {v11, v12, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 93
    .line 94
    .line 95
    new-instance v12, Lׅ/mg2;

    .line 96
    .line 97
    const-string v13, "trackStyle"

    .line 98
    .line 99
    invoke-direct {v12, v13, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 100
    .line 101
    .line 102
    new-instance v13, Lׅ/mg2;

    .line 103
    .line 104
    const-string v14, "queueInsert"

    .line 105
    .line 106
    invoke-direct {v13, v14, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 107
    .line 108
    .line 109
    new-instance v14, Lׅ/mg2;

    .line 110
    .line 111
    const-string v15, "queueUpdate"

    .line 112
    .line 113
    invoke-direct {v14, v15, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 114
    .line 115
    .line 116
    iput-object v14, v0, Lׅ/xf2;->p:Lׅ/mg2;

    .line 117
    .line 118
    new-instance v15, Lׅ/mg2;

    .line 119
    .line 120
    move-object/from16 v16, v14

    .line 121
    .line 122
    const-string v14, "queueRemove"

    .line 123
    .line 124
    invoke-direct {v15, v14, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 125
    .line 126
    .line 127
    new-instance v14, Lׅ/mg2;

    .line 128
    .line 129
    move-object/from16 v17, v15

    .line 130
    .line 131
    const-string v15, "queueReorder"

    .line 132
    .line 133
    invoke-direct {v14, v15, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 134
    .line 135
    .line 136
    new-instance v15, Lׅ/mg2;

    .line 137
    .line 138
    move-object/from16 v18, v14

    .line 139
    .line 140
    const-string v14, "queueFetchItemIds"

    .line 141
    .line 142
    invoke-direct {v15, v14, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 143
    .line 144
    .line 145
    iput-object v15, v0, Lׅ/xf2;->О:Lׅ/mg2;

    .line 146
    .line 147
    new-instance v14, Lׅ/mg2;

    .line 148
    .line 149
    move-object/from16 v19, v15

    .line 150
    .line 151
    const-string v15, "queueFetchItemRange"

    .line 152
    .line 153
    invoke-direct {v14, v15, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 154
    .line 155
    .line 156
    iput-object v14, v0, Lׅ/xf2;->о:Lׅ/mg2;

    .line 157
    .line 158
    new-instance v15, Lׅ/mg2;

    .line 159
    .line 160
    move-object/from16 v20, v14

    .line 161
    .line 162
    const-string v14, "queueFetchItems"

    .line 163
    .line 164
    invoke-direct {v15, v14, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 165
    .line 166
    .line 167
    iput-object v15, v0, Lׅ/xf2;->O:Lׅ/mg2;

    .line 168
    .line 169
    new-instance v14, Lׅ/mg2;

    .line 170
    .line 171
    const-string v15, "setPlaybackRate"

    .line 172
    .line 173
    invoke-direct {v14, v15, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 174
    .line 175
    .line 176
    new-instance v15, Lׅ/mg2;

    .line 177
    .line 178
    move-object/from16 v21, v14

    .line 179
    .line 180
    const-string v14, "skipAd"

    .line 181
    .line 182
    invoke-direct {v15, v14, v3, v4}, Lׅ/mg2;-><init>(Ljava/lang/String;J)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, v1}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, v2}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v5}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0, v6}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v7}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, v8}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0, v9}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v10}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v11}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v12}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v13}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 216
    .line 217
    .line 218
    move-object/from16 v1, v16

    .line 219
    .line 220
    invoke-virtual {v0, v1}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 221
    .line 222
    .line 223
    move-object/from16 v1, v17

    .line 224
    .line 225
    invoke-virtual {v0, v1}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 226
    .line 227
    .line 228
    move-object/from16 v1, v18

    .line 229
    .line 230
    invoke-virtual {v0, v1}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 231
    .line 232
    .line 233
    move-object/from16 v1, v19

    .line 234
    .line 235
    invoke-virtual {v0, v1}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 236
    .line 237
    .line 238
    move-object/from16 v1, v20

    .line 239
    .line 240
    invoke-virtual {v0, v1}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, v1}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 244
    .line 245
    .line 246
    move-object/from16 v1, v21

    .line 247
    .line 248
    invoke-virtual {v0, v1}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, v15}, Lׅ/ak2;->В(Lׅ/mg2;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0}, Lׅ/xf2;->X()V

    .line 255
    .line 256
    .line 257
    return-void
.end method

.method public static Н(Lorg/json/JSONArray;)[I
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    new-array v0, v0, [I

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->getInt(I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    aput v2, v0, v1

    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-object v0
.end method

.method public static Х(Lorg/json/JSONObject;)Lׅ/ya0;
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/google/android/gms/cast/MediaError;->В(Lorg/json/JSONObject;)Lcom/google/android/gms/cast/MediaError;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/ya0;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 10
    .line 11
    const-string v1, "customData"

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 20
    .line 21
    .line 22
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final A(Lׅ/dg2;I)V
    .locals 6

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/ak2;->B()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    :try_start_0
    const-string v3, "requestId"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 13
    .line 14
    .line 15
    const-string v3, "type"

    .line 16
    .line 17
    const-string v4, "QUEUE_UPDATE"

    .line 18
    .line 19
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 20
    .line 21
    .line 22
    const-string v3, "mediaSessionId"

    .line 23
    .line 24
    invoke-virtual {p0}, Lׅ/xf2;->Р()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    invoke-virtual {v0, v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    const-string v3, "jump"

    .line 34
    .line 35
    invoke-virtual {v0, v3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    :cond_0
    iget p2, p0, Lׅ/xf2;->y:I

    .line 39
    .line 40
    const/4 v3, -0x1

    .line 41
    if-eq p2, v3, :cond_1

    .line 42
    .line 43
    const-string v3, "sequenceNumber"

    .line 44
    .line 45
    invoke-virtual {v0, v3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    :catch_0
    :cond_1
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p0, p2, v1, v2}, Lׅ/ak2;->А(Ljava/lang/String;J)V

    .line 53
    .line 54
    .line 55
    new-instance p2, Lׅ/mf2;

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    invoke-direct {p2, p0, p1, v0}, Lׅ/mf2;-><init>(Lׅ/xf2;Lׅ/dg2;I)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lׅ/xf2;->p:Lׅ/mg2;

    .line 62
    .line 63
    invoke-virtual {p1, v1, v2, p2}, Lׅ/mg2;->В(JLׅ/dg2;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final H()J
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move-object v2, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v2, v0, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 9
    .line 10
    :goto_0
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    if-eqz v2, :cond_10

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto/16 :goto_7

    .line 17
    .line 18
    :cond_1
    iget-object v5, p0, Lׅ/xf2;->X:Ljava/lang/Long;

    .line 19
    .line 20
    if-eqz v5, :cond_c

    .line 21
    .line 22
    const-wide v6, 0x3e800000000L

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v5, v0}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_a

    .line 36
    .line 37
    iget-object v0, p0, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 38
    .line 39
    iget-object v2, v0, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 40
    .line 41
    if-eqz v2, :cond_5

    .line 42
    .line 43
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    iget-object v2, p0, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 48
    .line 49
    if-nez v2, :cond_2

    .line 50
    .line 51
    :goto_1
    move-object v6, p0

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    iget-object v2, v2, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 54
    .line 55
    if-nez v2, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    iget-wide v8, v2, Lcom/google/android/gms/cast/MediaLiveSeekableRange;->A:J

    .line 59
    .line 60
    iget-boolean v2, v2, Lcom/google/android/gms/cast/MediaLiveSeekableRange;->x:Z

    .line 61
    .line 62
    if-nez v2, :cond_4

    .line 63
    .line 64
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 65
    .line 66
    const-wide/16 v10, -0x1

    .line 67
    .line 68
    move-object v5, p0

    .line 69
    invoke-virtual/range {v5 .. v11}, Lׅ/xf2;->х(DJJ)J

    .line 70
    .line 71
    .line 72
    move-result-wide v3

    .line 73
    move-object v6, v5

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    move-object v6, p0

    .line 76
    move-wide v3, v8

    .line 77
    :goto_2
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    return-wide v0

    .line 82
    :cond_5
    move-object v6, p0

    .line 83
    if-nez v0, :cond_6

    .line 84
    .line 85
    move-object v0, v1

    .line 86
    goto :goto_3

    .line 87
    :cond_6
    iget-object v0, v0, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 88
    .line 89
    :goto_3
    if-eqz v0, :cond_7

    .line 90
    .line 91
    iget-wide v7, v0, Lcom/google/android/gms/cast/MediaInfo;->y:J

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_7
    move-wide v7, v3

    .line 95
    :goto_4
    cmp-long v0, v7, v3

    .line 96
    .line 97
    if-ltz v0, :cond_b

    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 100
    .line 101
    .line 102
    move-result-wide v7

    .line 103
    iget-object v0, v6, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 104
    .line 105
    if-nez v0, :cond_8

    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_8
    iget-object v1, v0, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 109
    .line 110
    :goto_5
    if-eqz v1, :cond_9

    .line 111
    .line 112
    iget-wide v3, v1, Lcom/google/android/gms/cast/MediaInfo;->y:J

    .line 113
    .line 114
    :cond_9
    invoke-static {v7, v8, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 115
    .line 116
    .line 117
    move-result-wide v0

    .line 118
    return-wide v0

    .line 119
    :cond_a
    move-object v6, p0

    .line 120
    :cond_b
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 121
    .line 122
    .line 123
    move-result-wide v0

    .line 124
    return-wide v0

    .line 125
    :cond_c
    move-object v6, p0

    .line 126
    iget-wide v7, v6, Lׅ/xf2;->х:J

    .line 127
    .line 128
    cmp-long v1, v7, v3

    .line 129
    .line 130
    if-nez v1, :cond_d

    .line 131
    .line 132
    goto :goto_7

    .line 133
    :cond_d
    iget-wide v6, v0, Lcom/google/android/gms/cast/MediaStatus;->x:D

    .line 134
    .line 135
    iget-wide v8, v0, Lcom/google/android/gms/cast/MediaStatus;->H:J

    .line 136
    .line 137
    iget v0, v0, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 138
    .line 139
    const-wide/16 v3, 0x0

    .line 140
    .line 141
    cmpl-double v1, v6, v3

    .line 142
    .line 143
    if-eqz v1, :cond_f

    .line 144
    .line 145
    const/4 v1, 0x2

    .line 146
    if-eq v0, v1, :cond_e

    .line 147
    .line 148
    goto :goto_6

    .line 149
    :cond_e
    iget-wide v10, v2, Lcom/google/android/gms/cast/MediaInfo;->y:J

    .line 150
    .line 151
    move-object v5, p0

    .line 152
    invoke-virtual/range {v5 .. v11}, Lׅ/xf2;->х(DJJ)J

    .line 153
    .line 154
    .line 155
    move-result-wide v0

    .line 156
    return-wide v0

    .line 157
    :cond_f
    :goto_6
    return-wide v8

    .line 158
    :cond_10
    :goto_7
    return-wide v3
.end method

.method public final K()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/xf2;->x:Lׅ/xz1;

    .line 2
    .line 3
    if-eqz v0, :cond_c

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lׅ/vb1;

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/vb1;->y:Lj$/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    invoke-virtual {v1}, Lj$/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0}, Lׅ/vb1;->x()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Lׅ/vb1;->x()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_0

    .line 43
    .line 44
    throw v3

    .line 45
    :cond_0
    throw v3

    .line 46
    :cond_1
    throw v3

    .line 47
    :cond_2
    new-instance v0, Ljava/lang/ClassCastException;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 50
    .line 51
    .line 52
    throw v0

    .line 53
    :cond_3
    iget-object v1, v0, Lׅ/vb1;->X:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_b

    .line 64
    .line 65
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    :cond_4
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_c

    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Lׅ/ak;

    .line 82
    .line 83
    iget v2, v1, Lׅ/ak;->В:I

    .line 84
    .line 85
    const/4 v4, 0x2

    .line 86
    packed-switch v2, :pswitch_data_0

    .line 87
    .line 88
    .line 89
    iget-object v1, v1, Lׅ/ak;->B:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v1, Lׅ/rj;

    .line 92
    .line 93
    iget-object v2, v1, Lׅ/rj;->у:Lׅ/vb1;

    .line 94
    .line 95
    if-eqz v2, :cond_5

    .line 96
    .line 97
    invoke-virtual {v2}, Lׅ/vb1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    goto :goto_1

    .line 102
    :cond_5
    move-object v2, v3

    .line 103
    :goto_1
    iget-object v1, v1, Lׅ/rj;->K:Lׅ/ts2;

    .line 104
    .line 105
    if-eqz v1, :cond_4

    .line 106
    .line 107
    if-nez v2, :cond_6

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_6
    iget-object v1, v1, Lׅ/ts2;->B:Lׅ/mm;

    .line 111
    .line 112
    invoke-virtual {v1}, Lׅ/mm;->y()Lׅ/gw2;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    new-instance v5, Lׅ/y10;

    .line 117
    .line 118
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 119
    .line 120
    .line 121
    iget v2, v2, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 122
    .line 123
    iput v2, v5, Lׅ/y10;->B:I

    .line 124
    .line 125
    new-instance v2, Lׅ/x32;

    .line 126
    .line 127
    invoke-direct {v2, v5}, Lׅ/x32;-><init>(Lׅ/y10;)V

    .line 128
    .line 129
    .line 130
    iget-object v5, v1, Lׅ/gw2;->Н:Lׅ/x32;

    .line 131
    .line 132
    if-eqz v5, :cond_7

    .line 133
    .line 134
    iget v5, v5, Lׅ/x32;->B:I

    .line 135
    .line 136
    if-ne v5, v4, :cond_7

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_7
    iget-wide v4, v1, Lׅ/gw2;->x:J

    .line 140
    .line 141
    iput-wide v4, v2, Lׅ/x32;->A:J

    .line 142
    .line 143
    iput-object v2, v1, Lׅ/gw2;->Н:Lׅ/x32;

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :pswitch_0
    iget-object v1, v1, Lׅ/ak;->B:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v1, Lׅ/jt2;

    .line 149
    .line 150
    invoke-virtual {v1}, Lׅ/jt2;->А()V

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :pswitch_1
    iget-object v1, v1, Lׅ/ak;->B:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v1, Lׅ/pq0;

    .line 157
    .line 158
    invoke-virtual {v1}, Lׅ/pq0;->х()J

    .line 159
    .line 160
    .line 161
    move-result-wide v4

    .line 162
    iget-wide v6, v1, Lׅ/pq0;->B:J

    .line 163
    .line 164
    cmp-long v2, v4, v6

    .line 165
    .line 166
    if-eqz v2, :cond_4

    .line 167
    .line 168
    iput-wide v4, v1, Lׅ/pq0;->B:J

    .line 169
    .line 170
    invoke-virtual {v1}, Lׅ/pq0;->А()V

    .line 171
    .line 172
    .line 173
    iget-wide v4, v1, Lׅ/pq0;->B:J

    .line 174
    .line 175
    const-wide/16 v6, 0x0

    .line 176
    .line 177
    cmp-long v2, v4, v6

    .line 178
    .line 179
    if-eqz v2, :cond_4

    .line 180
    .line 181
    invoke-virtual {v1}, Lׅ/pq0;->A()V

    .line 182
    .line 183
    .line 184
    goto :goto_0

    .line 185
    :pswitch_2
    iget-object v1, v1, Lׅ/ak;->B:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 188
    .line 189
    iget-object v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->Р:Lׅ/vb1;

    .line 190
    .line 191
    if-nez v2, :cond_8

    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_8
    invoke-virtual {v2}, Lׅ/vb1;->Х()I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    const/4 v5, 0x3

    .line 199
    if-eq v2, v5, :cond_9

    .line 200
    .line 201
    if-ne v2, v4, :cond_4

    .line 202
    .line 203
    :cond_9
    const/4 v2, 0x1

    .line 204
    iput-boolean v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->q:Z

    .line 205
    .line 206
    iget-object v4, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->О:Lcom/maxmpz/widget/StateBus;

    .line 207
    .line 208
    if-eqz v4, :cond_4

    .line 209
    .line 210
    iget-boolean v5, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->l:Z

    .line 211
    .line 212
    if-nez v5, :cond_4

    .line 213
    .line 214
    iget-boolean v5, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->m:Z

    .line 215
    .line 216
    if-nez v5, :cond_a

    .line 217
    .line 218
    goto/16 :goto_0

    .line 219
    .line 220
    :cond_a
    iget-boolean v5, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->n:Z

    .line 221
    .line 222
    if-eqz v5, :cond_4

    .line 223
    .line 224
    iput-boolean v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->l:Z

    .line 225
    .line 226
    const v2, 0x7f0d00a7

    .line 227
    .line 228
    .line 229
    invoke-interface {v4, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->O(I)V

    .line 234
    .line 235
    .line 236
    goto/16 :goto_0

    .line 237
    .line 238
    :cond_b
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    new-instance v0, Ljava/lang/ClassCastException;

    .line 246
    .line 247
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 248
    .line 249
    .line 250
    throw v0

    .line 251
    :cond_c
    return-void

    .line 252
    nop

    .line 253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final X()V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lׅ/xf2;->х:J

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/ak2;->A:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lׅ/mg2;

    .line 25
    .line 26
    const/16 v2, 0x7d2

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lׅ/mg2;->Х(I)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public final x(Lorg/json/JSONObject;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "sequenceNumber"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 p2, -0x1

    .line 10
    invoke-virtual {p1, v0, p2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lׅ/xf2;->y:I

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const-string p1, " message is missing a sequence number."

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 p2, 0x0

    .line 24
    new-array p2, p2, [Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v0, p0, Lׅ/ak2;->В:Lׅ/zm0;

    .line 27
    .line 28
    iget-object v1, v0, Lׅ/zm0;->В:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1, p2}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final y()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/xf2;->x:Lׅ/xz1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lׅ/vb1;

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/vb1;->X:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    :pswitch_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lׅ/ak;

    .line 38
    .line 39
    iget v2, v1, Lׅ/ak;->В:I

    .line 40
    .line 41
    packed-switch v2, :pswitch_data_0

    .line 42
    .line 43
    .line 44
    :pswitch_1
    goto :goto_0

    .line 45
    :pswitch_2
    iget-object v1, v1, Lׅ/ak;->B:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Lׅ/jt2;

    .line 48
    .line 49
    invoke-virtual {v1}, Lׅ/jt2;->А()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    new-instance v0, Ljava/lang/ClassCastException;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    return-void

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method public final К()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/xf2;->x:Lׅ/xz1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lׅ/vb1;

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/vb1;->X:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    :pswitch_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lׅ/ak;

    .line 38
    .line 39
    iget v2, v1, Lׅ/ak;->В:I

    .line 40
    .line 41
    packed-switch v2, :pswitch_data_0

    .line 42
    .line 43
    .line 44
    :pswitch_1
    goto :goto_0

    .line 45
    :pswitch_2
    iget-object v1, v1, Lׅ/ak;->B:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Lׅ/jt2;

    .line 48
    .line 49
    invoke-virtual {v1}, Lׅ/jt2;->А()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    new-instance v0, Ljava/lang/ClassCastException;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    return-void

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method public final Р()J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/xf2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide v0, v0, Lcom/google/android/gms/cast/MediaStatus;->A:J

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    new-instance v0, Lׅ/uf2;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final у()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/xf2;->x:Lׅ/xz1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lׅ/vb1;

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/vb1;->X:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    :pswitch_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lׅ/ak;

    .line 38
    .line 39
    iget v2, v1, Lׅ/ak;->В:I

    .line 40
    .line 41
    packed-switch v2, :pswitch_data_0

    .line 42
    .line 43
    .line 44
    :pswitch_1
    goto :goto_0

    .line 45
    :pswitch_2
    iget-object v1, v1, Lׅ/ak;->B:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Lׅ/jt2;

    .line 48
    .line 49
    invoke-virtual {v1}, Lׅ/jt2;->А()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    new-instance v0, Ljava/lang/ClassCastException;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    return-void

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method public final х(DJJ)J
    .locals 5

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lׅ/xf2;->х:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-gez v4, :cond_0

    .line 13
    .line 14
    move-wide v0, v2

    .line 15
    :cond_0
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-nez v4, :cond_1

    .line 18
    .line 19
    return-wide p3

    .line 20
    :cond_1
    long-to-double v0, v0

    .line 21
    mul-double v0, v0, p1

    .line 22
    .line 23
    double-to-long p1, v0

    .line 24
    add-long/2addr p3, p1

    .line 25
    cmp-long p1, p5, v2

    .line 26
    .line 27
    if-lez p1, :cond_2

    .line 28
    .line 29
    cmp-long p1, p3, p5

    .line 30
    .line 31
    if-lez p1, :cond_2

    .line 32
    .line 33
    return-wide p5

    .line 34
    :cond_2
    cmp-long p1, p3, v2

    .line 35
    .line 36
    if-ltz p1, :cond_3

    .line 37
    .line 38
    return-wide p3

    .line 39
    :cond_3
    return-wide v2
.end method
