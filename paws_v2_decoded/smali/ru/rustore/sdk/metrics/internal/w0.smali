.class public final Lru/rustore/sdk/metrics/internal/w0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/metrics/internal/r0;

.field public final b:Lru/rustore/sdk/metrics/internal/v0;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/r0;Lru/rustore/sdk/metrics/internal/v0;)V
    .locals 1

    .line 1
    const-string v0, "persistentMetricsEventRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "remoteMetricsEventRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/w0;->a:Lru/rustore/sdk/metrics/internal/r0;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/metrics/internal/w0;->b:Lru/rustore/sdk/metrics/internal/v0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/metrics/internal/z0;
    .locals 13

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/metrics/internal/w0;->a:Lru/rustore/sdk/metrics/internal/r0;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/metrics/internal/r0;->a:Lru/rustore/sdk/metrics/internal/m0;

    .line 4
    .line 5
    const-string v1, "\n            SELECT * FROM metrics_event_table\n            LIMIT 10\n        "

    .line 6
    .line 7
    invoke-static {v1}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lru/rustore/sdk/metrics/internal/m0;->b:Lkotlin/Lazy;

    .line 17
    .line 18
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    new-array v3, v3, [Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :try_start_0
    const-string v1, "uuid"

    .line 32
    .line 33
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const-string v3, "metrics_event"

    .line 38
    .line 39
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_0

    .line 48
    .line 49
    new-instance v4, Lru/rustore/sdk/metrics/internal/n0;

    .line 50
    .line 51
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-direct {v4, v5, v6}, Lru/rustore/sdk/metrics/internal/n0;-><init>(Ljava/lang/String;[B)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v1

    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :cond_0
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 70
    .line 71
    .line 72
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    new-instance v1, Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_2

    .line 94
    .line 95
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Lru/rustore/sdk/metrics/internal/n0;

    .line 100
    .line 101
    const-string v3, "dto"

    .line 102
    .line 103
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    new-instance v3, Lru/rustore/sdk/metrics/internal/h0;

    .line 107
    .line 108
    iget-object v4, v2, Lru/rustore/sdk/metrics/internal/n0;->a:Ljava/lang/String;

    .line 109
    .line 110
    iget-object v2, v2, Lru/rustore/sdk/metrics/internal/n0;->b:[B

    .line 111
    .line 112
    invoke-static {v2}, Lkotlin/text/StringsKt;->decodeToString([B)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    const-string v5, "jsonString"

    .line 117
    .line 118
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    new-instance v5, Lorg/json/JSONObject;

    .line 122
    .line 123
    invoke-direct {v5, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    new-instance v2, Lru/rustore/sdk/metrics/MetricsEvent;

    .line 127
    .line 128
    const-string v6, "name"

    .line 129
    .line 130
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    const-string v7, "data"

    .line 135
    .line 136
    invoke-virtual {v5, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    new-instance v8, Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v7}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    :goto_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    if-eqz v10, :cond_1

    .line 154
    .line 155
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    check-cast v10, Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {v7, v10}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v11

    .line 165
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v11

    .line 169
    new-instance v12, Lkotlin/Pair;

    .line 170
    .line 171
    invoke-direct {v12, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_1
    invoke-static {v8}, Lkotlin/collections/MapsKt;->X(Ljava/util/ArrayList;)Ljava/util/Map;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    const-string v8, "time"

    .line 183
    .line 184
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 185
    .line 186
    .line 187
    move-result-wide v8

    .line 188
    invoke-direct {v2, v6, v7, v8, v9}, Lru/rustore/sdk/metrics/MetricsEvent;-><init>(Ljava/lang/String;Ljava/util/Map;J)V

    .line 189
    .line 190
    .line 191
    invoke-direct {v3, v4, v2}, Lru/rustore/sdk/metrics/internal/h0;-><init>(Ljava/lang/String;Lru/rustore/sdk/metrics/MetricsEvent;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    goto :goto_1

    .line 198
    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_3

    .line 203
    .line 204
    sget-object v0, Lru/rustore/sdk/metrics/internal/z0$b;->a:Lru/rustore/sdk/metrics/internal/z0$b;

    .line 205
    .line 206
    return-object v0

    .line 207
    :cond_3
    :try_start_1
    iget-object v0, p0, Lru/rustore/sdk/metrics/internal/w0;->b:Lru/rustore/sdk/metrics/internal/v0;

    .line 208
    .line 209
    invoke-virtual {v0, v1}, Lru/rustore/sdk/metrics/internal/v0;->a(Ljava/util/List;)V

    .line 210
    .line 211
    .line 212
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 213
    .line 214
    goto :goto_3

    .line 215
    :catchall_1
    move-exception v0

    .line 216
    invoke-static {v0}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    :goto_3
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    if-nez v2, :cond_4

    .line 225
    .line 226
    check-cast v0, Lkotlin/Unit;

    .line 227
    .line 228
    new-instance v0, Lru/rustore/sdk/metrics/internal/z0$d;

    .line 229
    .line 230
    invoke-direct {v0, v1}, Lru/rustore/sdk/metrics/internal/z0$d;-><init>(Ljava/util/ArrayList;)V

    .line 231
    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_4
    instance-of v0, v2, Lru/rustore/sdk/metrics/internal/i;

    .line 235
    .line 236
    if-eqz v0, :cond_5

    .line 237
    .line 238
    new-instance v0, Lru/rustore/sdk/metrics/internal/z0$c;

    .line 239
    .line 240
    invoke-direct {v0, v1}, Lru/rustore/sdk/metrics/internal/z0$c;-><init>(Ljava/util/ArrayList;)V

    .line 241
    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_5
    sget-object v0, Lru/rustore/sdk/metrics/internal/z0$a;->a:Lru/rustore/sdk/metrics/internal/z0$a;

    .line 245
    .line 246
    :goto_4
    return-object v0

    .line 247
    :goto_5
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 248
    :catchall_2
    move-exception v2

    .line 249
    invoke-static {v0, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 250
    .line 251
    .line 252
    throw v2
.end method
