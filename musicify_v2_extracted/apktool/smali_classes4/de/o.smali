.class public final Lde/o;
.super Lde/D;
.source "MusicApp"


# instance fields
.field public final synthetic q:I

.field public final synthetic r:I

.field public final synthetic s:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;II)V
    .locals 0

    .line 1
    iput p2, p0, Lde/o;->q:I

    .line 2
    .line 3
    iput p3, p0, Lde/o;->r:I

    .line 4
    .line 5
    iput-object p1, p0, Lde/o;->s:Lde/h;

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-direct {p0, p1, p2}, Lde/D;-><init>(Lde/h;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lge/p;
        }
    .end annotation

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lde/o;->s:Lde/h;

    .line 7
    .line 8
    invoke-virtual {v1}, Lde/h;->f()Lde/d;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, v2, Lde/d;->e:Landroid/util/SparseIntArray;

    .line 19
    .line 20
    iget v3, p0, Lde/o;->q:I

    .line 21
    .line 22
    const/4 v4, -0x1

    .line 23
    invoke-virtual {v2, v3, v4}, Landroid/util/SparseIntArray;->get(II)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    if-ne v2, v4, :cond_4

    .line 30
    .line 31
    invoke-virtual {v1}, Lde/h;->g()Lbe/p;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    move v7, v5

    .line 39
    :goto_0
    iget-object v8, v2, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v9

    .line 45
    if-ge v7, v9, :cond_3

    .line 46
    .line 47
    if-ltz v7, :cond_1

    .line 48
    .line 49
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-lt v7, v9, :cond_0

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    check-cast v8, Lbe/n;

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_1
    :goto_1
    move-object v8, v6

    .line 64
    :goto_2
    invoke-static {v8}, Lne/m;->h(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget v8, v8, Lbe/n;->b:I

    .line 68
    .line 69
    if-ne v8, v3, :cond_2

    .line 70
    .line 71
    move v2, v7

    .line 72
    goto :goto_3

    .line 73
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    move v2, v4

    .line 77
    :cond_4
    :goto_3
    iget v7, p0, Lde/o;->r:I

    .line 78
    .line 79
    if-gez v7, :cond_5

    .line 80
    .line 81
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 82
    .line 83
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 84
    .line 85
    const-string v1, "Invalid request: Invalid newIndex "

    .line 86
    .line 87
    const-string v2, "."

    .line 88
    .line 89
    invoke-static {v7, v1, v2}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const/16 v2, 0x7d1

    .line 94
    .line 95
    invoke-direct {v0, v2, v1, v6, v6}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 96
    .line 97
    .line 98
    new-instance v1, Lde/C;

    .line 99
    .line 100
    invoke-direct {v1, p0, v0}, Lde/C;-><init>(Lde/D;Lcom/google/android/gms/common/api/Status;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_5
    if-ne v2, v7, :cond_6

    .line 108
    .line 109
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 110
    .line 111
    invoke-direct {v0, v5, v6, v6, v6}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 112
    .line 113
    .line 114
    new-instance v1, Lde/C;

    .line 115
    .line 116
    invoke-direct {v1, p0, v0}, Lde/C;-><init>(Lde/D;Lcom/google/android/gms/common/api/Status;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_6
    if-le v7, v2, :cond_7

    .line 124
    .line 125
    add-int/lit8 v7, v7, 0x1

    .line 126
    .line 127
    :cond_7
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1}, Lde/h;->f()Lde/d;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0, v7}, Lde/d;->d(I)I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_8

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_8
    invoke-virtual {v1}, Lde/h;->g()Lbe/p;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-nez v0, :cond_a

    .line 146
    .line 147
    :cond_9
    move v0, v5

    .line 148
    goto :goto_5

    .line 149
    :cond_a
    if-ltz v7, :cond_c

    .line 150
    .line 151
    iget-object v0, v0, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-lt v7, v2, :cond_b

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_b
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    move-object v6, v0

    .line 165
    check-cast v6, Lbe/n;

    .line 166
    .line 167
    :cond_c
    :goto_4
    if-eqz v6, :cond_9

    .line 168
    .line 169
    iget v0, v6, Lbe/n;->b:I

    .line 170
    .line 171
    :goto_5
    invoke-virtual {p0}, Lde/D;->m()Lge/r;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    filled-new-array {v3}, [I

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    iget-object v1, v1, Lde/h;->c:Lge/q;

    .line 180
    .line 181
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    new-instance v3, Lorg/json/JSONObject;

    .line 185
    .line 186
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, Lge/v;->c()J

    .line 190
    .line 191
    .line 192
    move-result-wide v6

    .line 193
    :try_start_0
    const-string v8, "requestId"

    .line 194
    .line 195
    invoke-virtual {v3, v8, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 196
    .line 197
    .line 198
    const-string v8, "type"

    .line 199
    .line 200
    const-string v9, "QUEUE_REORDER"

    .line 201
    .line 202
    invoke-virtual {v3, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 203
    .line 204
    .line 205
    const-string v8, "mediaSessionId"

    .line 206
    .line 207
    invoke-virtual {v1}, Lge/q;->e()J

    .line 208
    .line 209
    .line 210
    move-result-wide v9

    .line 211
    invoke-virtual {v3, v8, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 212
    .line 213
    .line 214
    new-instance v8, Lorg/json/JSONArray;

    .line 215
    .line 216
    invoke-direct {v8}, Lorg/json/JSONArray;-><init>()V

    .line 217
    .line 218
    .line 219
    aget v2, v2, v5

    .line 220
    .line 221
    invoke-virtual {v8, v5, v2}, Lorg/json/JSONArray;->put(II)Lorg/json/JSONArray;

    .line 222
    .line 223
    .line 224
    const-string v2, "itemIds"

    .line 225
    .line 226
    invoke-virtual {v3, v2, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 227
    .line 228
    .line 229
    if-eqz v0, :cond_d

    .line 230
    .line 231
    const-string v2, "insertBefore"

    .line 232
    .line 233
    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 234
    .line 235
    .line 236
    :cond_d
    iget v0, v1, Lge/q;->i:I

    .line 237
    .line 238
    if-eq v0, v4, :cond_e

    .line 239
    .line 240
    const/4 v5, 0x1

    .line 241
    :cond_e
    if-eqz v5, :cond_f

    .line 242
    .line 243
    const-string v2, "sequenceNumber"

    .line 244
    .line 245
    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 246
    .line 247
    .line 248
    :catch_0
    :cond_f
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    invoke-virtual {v1, v6, v7, v0}, Lge/v;->b(JLjava/lang/String;)V

    .line 253
    .line 254
    .line 255
    new-instance v0, Lge/o;

    .line 256
    .line 257
    invoke-direct {v0, v1, p0}, Lge/o;-><init>(Lge/q;Lge/r;)V

    .line 258
    .line 259
    .line 260
    iget-object p0, v1, Lge/q;->u:Lge/t;

    .line 261
    .line 262
    invoke-virtual {p0, v6, v7, v0}, Lge/t;->a(JLge/r;)V

    .line 263
    .line 264
    .line 265
    return-void
.end method
