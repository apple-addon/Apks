.class public final Lge/q;
.super Lge/v;
.source "MusicApp"


# static fields
.field public static final y:Ljava/lang/String;


# instance fields
.field public e:J

.field public f:Lbe/p;

.field public g:Ljava/lang/Long;

.field public h:Lde/F;

.field public i:I

.field public final j:Lge/t;

.field public final k:Lge/t;

.field public final l:Lge/t;

.field public final m:Lge/t;

.field public final n:Lge/t;

.field public final o:Lge/t;

.field public final p:Lge/t;

.field public final q:Lge/t;

.field public final r:Lge/t;

.field public final s:Lge/t;

.field public final t:Lge/t;

.field public final u:Lge/t;

.field public final v:Lge/t;

.field public final w:Lge/t;

.field public final x:Lge/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lge/a;->a:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    const-string v0, "urn:x-cast:com.google.cast.media"

    .line 4
    .line 5
    sput-object v0, Lge/q;->y:Ljava/lang/String;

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
    sget-object v1, Lge/q;->y:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lge/v;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, -0x1

    .line 9
    iput v1, v0, Lge/q;->i:I

    .line 10
    .line 11
    new-instance v1, Lge/t;

    .line 12
    .line 13
    const-string v2, "load"

    .line 14
    .line 15
    const-wide/32 v3, 0x5265c00

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v3, v4, v2}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, v0, Lge/q;->j:Lge/t;

    .line 22
    .line 23
    new-instance v2, Lge/t;

    .line 24
    .line 25
    const-string v5, "pause"

    .line 26
    .line 27
    invoke-direct {v2, v3, v4, v5}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iput-object v2, v0, Lge/q;->k:Lge/t;

    .line 31
    .line 32
    new-instance v5, Lge/t;

    .line 33
    .line 34
    const-string v6, "play"

    .line 35
    .line 36
    invoke-direct {v5, v3, v4, v6}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iput-object v5, v0, Lge/q;->l:Lge/t;

    .line 40
    .line 41
    new-instance v6, Lge/t;

    .line 42
    .line 43
    const-string v7, "stop"

    .line 44
    .line 45
    invoke-direct {v6, v3, v4, v7}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iput-object v6, v0, Lge/q;->m:Lge/t;

    .line 49
    .line 50
    new-instance v7, Lge/t;

    .line 51
    .line 52
    const-wide/16 v8, 0x2710

    .line 53
    .line 54
    const-string v10, "seek"

    .line 55
    .line 56
    invoke-direct {v7, v8, v9, v10}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iput-object v7, v0, Lge/q;->n:Lge/t;

    .line 60
    .line 61
    new-instance v8, Lge/t;

    .line 62
    .line 63
    const-string v9, "volume"

    .line 64
    .line 65
    invoke-direct {v8, v3, v4, v9}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iput-object v8, v0, Lge/q;->o:Lge/t;

    .line 69
    .line 70
    new-instance v9, Lge/t;

    .line 71
    .line 72
    const-string v10, "mute"

    .line 73
    .line 74
    invoke-direct {v9, v3, v4, v10}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iput-object v9, v0, Lge/q;->p:Lge/t;

    .line 78
    .line 79
    new-instance v10, Lge/t;

    .line 80
    .line 81
    const-string v11, "status"

    .line 82
    .line 83
    invoke-direct {v10, v3, v4, v11}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iput-object v10, v0, Lge/q;->q:Lge/t;

    .line 87
    .line 88
    new-instance v11, Lge/t;

    .line 89
    .line 90
    const-string v12, "activeTracks"

    .line 91
    .line 92
    invoke-direct {v11, v3, v4, v12}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    new-instance v12, Lge/t;

    .line 96
    .line 97
    const-string v13, "trackStyle"

    .line 98
    .line 99
    invoke-direct {v12, v3, v4, v13}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 100
    .line 101
    .line 102
    new-instance v13, Lge/t;

    .line 103
    .line 104
    const-string v14, "queueInsert"

    .line 105
    .line 106
    invoke-direct {v13, v3, v4, v14}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iput-object v13, v0, Lge/q;->r:Lge/t;

    .line 110
    .line 111
    new-instance v14, Lge/t;

    .line 112
    .line 113
    const-string v15, "queueUpdate"

    .line 114
    .line 115
    invoke-direct {v14, v3, v4, v15}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iput-object v14, v0, Lge/q;->s:Lge/t;

    .line 119
    .line 120
    new-instance v15, Lge/t;

    .line 121
    .line 122
    move-object/from16 v16, v14

    .line 123
    .line 124
    const-string v14, "queueRemove"

    .line 125
    .line 126
    invoke-direct {v15, v3, v4, v14}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iput-object v15, v0, Lge/q;->t:Lge/t;

    .line 130
    .line 131
    new-instance v14, Lge/t;

    .line 132
    .line 133
    move-object/from16 v17, v15

    .line 134
    .line 135
    const-string v15, "queueReorder"

    .line 136
    .line 137
    invoke-direct {v14, v3, v4, v15}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iput-object v14, v0, Lge/q;->u:Lge/t;

    .line 141
    .line 142
    new-instance v15, Lge/t;

    .line 143
    .line 144
    move-object/from16 v18, v14

    .line 145
    .line 146
    const-string v14, "queueFetchItemIds"

    .line 147
    .line 148
    invoke-direct {v15, v3, v4, v14}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iput-object v15, v0, Lge/q;->v:Lge/t;

    .line 152
    .line 153
    new-instance v14, Lge/t;

    .line 154
    .line 155
    move-object/from16 v19, v15

    .line 156
    .line 157
    const-string v15, "queueFetchItemRange"

    .line 158
    .line 159
    invoke-direct {v14, v3, v4, v15}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 160
    .line 161
    .line 162
    iput-object v14, v0, Lge/q;->x:Lge/t;

    .line 163
    .line 164
    new-instance v15, Lge/t;

    .line 165
    .line 166
    move-object/from16 v20, v14

    .line 167
    .line 168
    const-string v14, "queueFetchItems"

    .line 169
    .line 170
    invoke-direct {v15, v3, v4, v14}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 171
    .line 172
    .line 173
    iput-object v15, v0, Lge/q;->w:Lge/t;

    .line 174
    .line 175
    new-instance v14, Lge/t;

    .line 176
    .line 177
    const-string v15, "setPlaybackRate"

    .line 178
    .line 179
    invoke-direct {v14, v3, v4, v15}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 180
    .line 181
    .line 182
    new-instance v15, Lge/t;

    .line 183
    .line 184
    move-object/from16 v21, v14

    .line 185
    .line 186
    const-string v14, "skipAd"

    .line 187
    .line 188
    invoke-direct {v15, v3, v4, v14}, Lge/t;-><init>(JLjava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1}, Lge/v;->a(Lge/t;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0, v2}, Lge/v;->a(Lge/t;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v5}, Lge/v;->a(Lge/t;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, v6}, Lge/v;->a(Lge/t;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0, v7}, Lge/v;->a(Lge/t;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v8}, Lge/v;->a(Lge/t;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v9}, Lge/v;->a(Lge/t;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v10}, Lge/v;->a(Lge/t;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v11}, Lge/v;->a(Lge/t;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0, v12}, Lge/v;->a(Lge/t;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, v13}, Lge/v;->a(Lge/t;)V

    .line 222
    .line 223
    .line 224
    move-object/from16 v1, v16

    .line 225
    .line 226
    invoke-virtual {v0, v1}, Lge/v;->a(Lge/t;)V

    .line 227
    .line 228
    .line 229
    move-object/from16 v1, v17

    .line 230
    .line 231
    invoke-virtual {v0, v1}, Lge/v;->a(Lge/t;)V

    .line 232
    .line 233
    .line 234
    move-object/from16 v1, v18

    .line 235
    .line 236
    invoke-virtual {v0, v1}, Lge/v;->a(Lge/t;)V

    .line 237
    .line 238
    .line 239
    move-object/from16 v1, v19

    .line 240
    .line 241
    invoke-virtual {v0, v1}, Lge/v;->a(Lge/t;)V

    .line 242
    .line 243
    .line 244
    move-object/from16 v1, v20

    .line 245
    .line 246
    invoke-virtual {v0, v1}, Lge/v;->a(Lge/t;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v0, v1}, Lge/v;->a(Lge/t;)V

    .line 250
    .line 251
    .line 252
    move-object/from16 v1, v21

    .line 253
    .line 254
    invoke-virtual {v0, v1}, Lge/v;->a(Lge/t;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, v15}, Lge/v;->a(Lge/t;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v0}, Lge/q;->m()V

    .line 261
    .line 262
    .line 263
    return-void
.end method

.method public static h(Lorg/json/JSONArray;)[I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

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

.method public static n(Lorg/json/JSONObject;)LG/b;
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/google/android/gms/cast/MediaError;->a0(Lorg/json/JSONObject;)Lcom/google/android/gms/cast/MediaError;

    .line 2
    .line 3
    .line 4
    new-instance v0, LG/b;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lge/a;->a:Ljava/util/regex/Pattern;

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
.method public final d(Lge/r;IILjava/lang/Integer;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;,
            Ljava/lang/IllegalStateException;,
            Lge/p;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lge/v;->c()J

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
    invoke-virtual {p0}, Lge/q;->e()J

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
    const-string v3, "currentItemId"

    .line 34
    .line 35
    invoke-virtual {v0, v3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    :cond_0
    if-eqz p3, :cond_1

    .line 39
    .line 40
    const-string p2, "jump"

    .line 41
    .line 42
    invoke-virtual {v0, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-static {p4}, LE0/x;->q(Ljava/lang/Integer;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    if-eqz p2, :cond_2

    .line 50
    .line 51
    const-string p3, "repeatMode"

    .line 52
    .line 53
    invoke-virtual {v0, p3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 54
    .line 55
    .line 56
    :cond_2
    iget p2, p0, Lge/q;->i:I

    .line 57
    .line 58
    const/4 p3, -0x1

    .line 59
    if-eq p2, p3, :cond_3

    .line 60
    .line 61
    const/4 p3, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    const/4 p3, 0x0

    .line 64
    :goto_0
    if-eqz p3, :cond_4

    .line 65
    .line 66
    const-string p3, "sequenceNumber"

    .line 67
    .line 68
    invoke-virtual {v0, p3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    .line 71
    :catch_0
    :cond_4
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p0, v1, v2, p2}, Lge/v;->b(JLjava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance p2, Lge/o;

    .line 79
    .line 80
    invoke-direct {p2, p0, p1}, Lge/o;-><init>(Lge/q;Lge/r;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, Lge/q;->s:Lge/t;

    .line 84
    .line 85
    invoke-virtual {p0, v1, v2, p2}, Lge/t;->a(JLge/r;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final e()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lge/p;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lge/q;->f:Lbe/p;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-wide v0, p0, Lbe/p;->b:J

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    new-instance p0, Lge/p;

    .line 9
    .line 10
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final f(JJD)J
    .locals 4

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lge/q;->e:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long p0, v0, v2

    .line 11
    .line 12
    if-gez p0, :cond_0

    .line 13
    .line 14
    move-wide v0, v2

    .line 15
    :cond_0
    cmp-long p0, v0, v2

    .line 16
    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    return-wide p1

    .line 20
    :cond_1
    long-to-double v0, v0

    .line 21
    mul-double/2addr v0, p5

    .line 22
    double-to-long p5, v0

    .line 23
    add-long/2addr p1, p5

    .line 24
    cmp-long p0, p3, v2

    .line 25
    .line 26
    if-lez p0, :cond_2

    .line 27
    .line 28
    cmp-long p0, p1, p3

    .line 29
    .line 30
    if-lez p0, :cond_2

    .line 31
    .line 32
    return-wide p3

    .line 33
    :cond_2
    cmp-long p0, p1, v2

    .line 34
    .line 35
    if-ltz p0, :cond_3

    .line 36
    .line 37
    return-wide p1

    .line 38
    :cond_3
    return-wide v2
.end method

.method public final g(Lorg/json/JSONObject;Ljava/lang/String;)V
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
    iput p1, p0, Lge/q;->i:I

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
    iget-object p0, p0, Lge/v;->a:Lge/b;

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final i()V
    .locals 7

    .line 1
    iget-object p0, p0, Lge/q;->h:Lde/F;

    .line 2
    .line 3
    if-eqz p0, :cond_6

    .line 4
    .line 5
    iget-object p0, p0, Lde/F;->a:Lde/h;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lde/h;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_4

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lde/H;

    .line 31
    .line 32
    invoke-virtual {p0}, Lde/h;->j()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    iget-boolean v2, v1, Lde/H;->d:Z

    .line 39
    .line 40
    if-nez v2, :cond_1

    .line 41
    .line 42
    iget-object v2, v1, Lde/H;->e:Lde/h;

    .line 43
    .line 44
    iget-object v3, v2, Lde/h;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 45
    .line 46
    iget-object v4, v1, Lde/H;->c:Lde/G;

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 49
    .line 50
    .line 51
    const/4 v3, 0x1

    .line 52
    iput-boolean v3, v1, Lde/H;->d:Z

    .line 53
    .line 54
    iget-wide v5, v1, Lde/H;->b:J

    .line 55
    .line 56
    iget-object v2, v2, Lde/h;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 57
    .line 58
    invoke-virtual {v2, v4, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {p0}, Lde/h;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-nez v2, :cond_2

    .line 67
    .line 68
    iget-boolean v2, v1, Lde/H;->d:Z

    .line 69
    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    iget-object v2, v1, Lde/H;->e:Lde/h;

    .line 73
    .line 74
    iget-object v2, v2, Lde/h;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 75
    .line 76
    iget-object v3, v1, Lde/H;->c:Lde/G;

    .line 77
    .line 78
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 79
    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    iput-boolean v2, v1, Lde/H;->d:Z

    .line 83
    .line 84
    :cond_2
    :goto_1
    iget-boolean v2, v1, Lde/H;->d:Z

    .line 85
    .line 86
    if-eqz v2, :cond_0

    .line 87
    .line 88
    invoke-virtual {p0}, Lde/h;->k()Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-nez v2, :cond_3

    .line 93
    .line 94
    invoke-virtual {p0}, Lde/h;->y()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-nez v2, :cond_3

    .line 99
    .line 100
    invoke-virtual {p0}, Lde/h;->n()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-nez v2, :cond_3

    .line 105
    .line 106
    invoke-virtual {p0}, Lde/h;->m()Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_0

    .line 111
    .line 112
    :cond_3
    iget-object v1, v1, Lde/H;->a:Ljava/util/HashSet;

    .line 113
    .line 114
    invoke-virtual {p0, v1}, Lde/h;->C(Ljava/util/HashSet;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_4
    iget-object v0, p0, Lde/h;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_5

    .line 129
    .line 130
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    check-cast v1, Lde/h$b;

    .line 135
    .line 136
    invoke-interface {v1}, Lde/h$b;->f()V

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_5
    iget-object p0, p0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 141
    .line 142
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_6

    .line 151
    .line 152
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Lde/h$a;

    .line 157
    .line 158
    invoke-virtual {v0}, Lde/h$a;->onStatusUpdated()V

    .line 159
    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_6
    return-void
.end method

.method public final j()V
    .locals 2

    .line 1
    iget-object p0, p0, Lge/q;->h:Lde/F;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lde/F;->a:Lde/h;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lde/h;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lde/h$b;

    .line 27
    .line 28
    invoke-interface {v1}, Lde/h$b;->b()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p0, p0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lde/h$a;

    .line 49
    .line 50
    invoke-virtual {v0}, Lde/h$a;->onMetadataUpdated()V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    return-void
.end method

.method public final k()V
    .locals 2

    .line 1
    iget-object p0, p0, Lge/q;->h:Lde/F;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lde/F;->a:Lde/h;

    .line 6
    .line 7
    iget-object v0, p0, Lde/h;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lde/h$b;

    .line 24
    .line 25
    invoke-interface {v1}, Lde/h$b;->c()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p0, p0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lde/h$a;

    .line 46
    .line 47
    invoke-virtual {v0}, Lde/h$a;->onQueueStatusUpdated()V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    return-void
.end method

.method public final l()V
    .locals 2

    .line 1
    iget-object p0, p0, Lge/q;->h:Lde/F;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lde/F;->a:Lde/h;

    .line 6
    .line 7
    iget-object v0, p0, Lde/h;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lde/h$b;

    .line 24
    .line 25
    invoke-interface {v1}, Lde/h$b;->e()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p0, p0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lde/h$a;

    .line 46
    .line 47
    invoke-virtual {v0}, Lde/h$a;->onPreloadStatusUpdated()V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    return-void
.end method

.method public final m()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lge/q;->e:J

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lge/q;->f:Lbe/p;

    .line 7
    .line 8
    iget-object p0, p0, Lge/v;->d:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lge/t;

    .line 25
    .line 26
    const/16 v1, 0x7d2

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lge/t;->e(I)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public final o()J
    .locals 11

    .line 1
    iget-object v0, p0, Lge/q;->f:Lbe/p;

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
    iget-object v2, v0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 9
    .line 10
    :goto_0
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    if-eqz v2, :cond_e

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto/16 :goto_5

    .line 17
    .line 18
    :cond_1
    iget-object v5, p0, Lge/q;->g:Ljava/lang/Long;

    .line 19
    .line 20
    if-eqz v5, :cond_b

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
    iget-object v0, p0, Lge/q;->f:Lbe/p;

    .line 38
    .line 39
    iget-object v2, v0, Lbe/p;->W:Lbe/i;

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
    iget-object v2, p0, Lge/q;->f:Lbe/p;

    .line 48
    .line 49
    if-nez v2, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    iget-object v2, v2, Lbe/p;->W:Lbe/i;

    .line 53
    .line 54
    if-nez v2, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    iget-boolean v3, v2, Lbe/i;->d:Z

    .line 58
    .line 59
    iget-wide v5, v2, Lbe/i;->b:J

    .line 60
    .line 61
    if-nez v3, :cond_4

    .line 62
    .line 63
    const-wide/high16 v9, 0x3ff0000000000000L    # 1.0

    .line 64
    .line 65
    const-wide/16 v7, -0x1

    .line 66
    .line 67
    move-object v4, p0

    .line 68
    invoke-virtual/range {v4 .. v10}, Lge/q;->f(JJD)J

    .line 69
    .line 70
    .line 71
    move-result-wide v3

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    move-wide v3, v5

    .line 74
    :goto_1
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 75
    .line 76
    .line 77
    move-result-wide v0

    .line 78
    return-wide v0

    .line 79
    :cond_5
    if-nez v0, :cond_6

    .line 80
    .line 81
    move-object v0, v1

    .line 82
    goto :goto_2

    .line 83
    :cond_6
    iget-object v0, v0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 84
    .line 85
    :goto_2
    if-eqz v0, :cond_7

    .line 86
    .line 87
    iget-wide v6, v0, Lcom/google/android/gms/cast/MediaInfo;->e:J

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_7
    move-wide v6, v3

    .line 91
    :goto_3
    cmp-long v0, v6, v3

    .line 92
    .line 93
    if-ltz v0, :cond_a

    .line 94
    .line 95
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 96
    .line 97
    .line 98
    move-result-wide v5

    .line 99
    iget-object p0, p0, Lge/q;->f:Lbe/p;

    .line 100
    .line 101
    if-nez p0, :cond_8

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_8
    iget-object v1, p0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 105
    .line 106
    :goto_4
    if-eqz v1, :cond_9

    .line 107
    .line 108
    iget-wide v3, v1, Lcom/google/android/gms/cast/MediaInfo;->e:J

    .line 109
    .line 110
    :cond_9
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 111
    .line 112
    .line 113
    move-result-wide v0

    .line 114
    return-wide v0

    .line 115
    :cond_a
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 116
    .line 117
    .line 118
    move-result-wide v0

    .line 119
    return-wide v0

    .line 120
    :cond_b
    iget-wide v5, p0, Lge/q;->e:J

    .line 121
    .line 122
    cmp-long v1, v5, v3

    .line 123
    .line 124
    if-nez v1, :cond_c

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_c
    iget-wide v7, v0, Lbe/p;->d:D

    .line 128
    .line 129
    iget-wide v3, v0, Lbe/p;->g:J

    .line 130
    .line 131
    iget v0, v0, Lbe/p;->e:I

    .line 132
    .line 133
    const-wide/16 v5, 0x0

    .line 134
    .line 135
    cmpl-double v1, v7, v5

    .line 136
    .line 137
    if-eqz v1, :cond_e

    .line 138
    .line 139
    const/4 v1, 0x2

    .line 140
    if-eq v0, v1, :cond_d

    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_d
    iget-wide v5, v2, Lcom/google/android/gms/cast/MediaInfo;->e:J

    .line 144
    .line 145
    move-object v2, p0

    .line 146
    invoke-virtual/range {v2 .. v8}, Lge/q;->f(JJD)J

    .line 147
    .line 148
    .line 149
    move-result-wide v0

    .line 150
    return-wide v0

    .line 151
    :cond_e
    :goto_5
    return-wide v3
.end method
