.class Lcom/tencent/open/b/h$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/tencent/open/b/h;->d()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/tencent/open/b/h;


# direct methods
.method public constructor <init>(Lcom/tencent/open/b/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/tencent/open/b/h$3;->a:Lcom/tencent/open/b/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "openSDK_LOG.ReportManager"

    .line 4
    .line 5
    :try_start_0
    iget-object v0, v1, Lcom/tencent/open/b/h$3;->a:Lcom/tencent/open/b/h;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/tencent/open/b/h;->c()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v4, "-->doReportVia, params: "

    .line 20
    .line 21
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v2, v0}, Lcom/tencent/open/log/SLog;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/tencent/open/b/f;->a()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 43
    .line 44
    .line 45
    move-result-wide v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    const/4 v0, 0x0

    .line 47
    const/4 v8, 0x0

    .line 48
    :cond_1
    const/4 v9, 0x1

    .line 49
    add-int/lit8 v10, v0, 0x1

    .line 50
    .line 51
    :try_start_1
    invoke-static {}, Lcom/tencent/open/a/f;->a()Lcom/tencent/open/a/f;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v13, "https://appsupport.qq.com/cgi-bin/appstage/mstats_batch_report"

    .line 56
    .line 57
    invoke-virtual {v0, v13, v3}, Lcom/tencent/open/a/f;->b(Ljava/lang/String;Ljava/util/Map;)Lcom/tencent/open/a/g;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, Lcom/tencent/open/a/g;->d()I

    .line 62
    .line 63
    .line 64
    move-result v13

    .line 65
    new-instance v14, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v15, "-->reportVia: statusCode "

    .line 71
    .line 72
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v13

    .line 82
    invoke-static {v2, v13}, Lcom/tencent/open/log/SLog;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v0}, Lcom/tencent/open/a/g;->a()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v13

    .line 89
    invoke-static {v13}, Lcom/tencent/open/utils/n;->d(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 90
    .line 91
    .line 92
    move-result-object v13

    .line 93
    invoke-interface {v0}, Lcom/tencent/open/a/g;->c()I

    .line 94
    .line 95
    .line 96
    move-result v14

    .line 97
    int-to-long v14, v14

    .line 98
    invoke-interface {v0}, Lcom/tencent/open/a/g;->b()I

    .line 99
    .line 100
    .line 101
    move-result v7
    :try_end_1
    .catch Ljava/net/SocketTimeoutException; {:try_start_1 .. :try_end_1} :catch_7
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_6
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 102
    move/from16 v17, v10

    .line 103
    .line 104
    int-to-long v9, v7

    .line 105
    :try_start_2
    invoke-interface {v0}, Lcom/tencent/open/a/g;->d()I

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    const/16 v11, 0xc8

    .line 110
    .line 111
    if-eq v7, v11, :cond_2

    .line 112
    .line 113
    invoke-interface {v0}, Lcom/tencent/open/a/g;->d()I

    .line 114
    .line 115
    .line 116
    move-result v8
    :try_end_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 117
    move-wide/from16 v18, v5

    .line 118
    .line 119
    move-wide/from16 v22, v9

    .line 120
    .line 121
    move-wide/from16 v20, v14

    .line 122
    .line 123
    :goto_0
    const/4 v7, 0x0

    .line 124
    goto/16 :goto_d

    .line 125
    .line 126
    :catchall_0
    move-exception v0

    .line 127
    goto/16 :goto_f

    .line 128
    .line 129
    :catch_0
    const-wide/16 v11, 0x0

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :catch_1
    move-exception v0

    .line 133
    :goto_1
    const-wide/16 v11, 0x0

    .line 134
    .line 135
    goto :goto_8

    .line 136
    :catch_2
    :goto_2
    const-wide/16 v11, 0x0

    .line 137
    .line 138
    goto :goto_a

    .line 139
    :catch_3
    :goto_3
    const-wide/16 v11, 0x0

    .line 140
    .line 141
    goto :goto_b

    .line 142
    :cond_2
    :try_start_3
    const-string v0, "ret"

    .line 143
    .line 144
    invoke-virtual {v13, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    move-result v0
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 148
    if-eqz v0, :cond_3

    .line 149
    .line 150
    :goto_4
    const-wide/16 v11, 0x0

    .line 151
    .line 152
    goto :goto_5

    .line 153
    :catch_4
    nop

    .line 154
    goto :goto_4

    .line 155
    :goto_5
    cmp-long v0, v9, v11

    .line 156
    .line 157
    if-eqz v0, :cond_4

    .line 158
    .line 159
    :cond_3
    move-wide/from16 v18, v5

    .line 160
    .line 161
    move-wide/from16 v22, v9

    .line 162
    .line 163
    move-wide/from16 v20, v14

    .line 164
    .line 165
    const/4 v7, 0x1

    .line 166
    goto :goto_d

    .line 167
    :cond_4
    move-wide v11, v14

    .line 168
    :goto_6
    move/from16 v0, v17

    .line 169
    .line 170
    goto :goto_c

    .line 171
    :catch_5
    move-exception v0

    .line 172
    move/from16 v17, v10

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :catch_6
    move/from16 v17, v10

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :catch_7
    move/from16 v17, v10

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :goto_7
    const/4 v8, -0x6

    .line 182
    move v0, v4

    .line 183
    move-wide v9, v11

    .line 184
    goto :goto_c

    .line 185
    :goto_8
    :try_start_4
    invoke-static {v0}, Lcom/tencent/open/utils/HttpUtils;->getErrorCodeFromException(Ljava/io/IOException;)I

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    :goto_9
    move-wide v9, v11

    .line 190
    goto :goto_6

    .line 191
    :goto_a
    const/4 v8, -0x4

    .line 192
    goto :goto_9

    .line 193
    :goto_b
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 194
    .line 195
    .line 196
    move-result-wide v5

    .line 197
    const/4 v8, -0x8

    .line 198
    goto :goto_9

    .line 199
    :goto_c
    if-lt v0, v4, :cond_1

    .line 200
    .line 201
    move-wide/from16 v18, v5

    .line 202
    .line 203
    move-wide/from16 v22, v9

    .line 204
    .line 205
    move-wide/from16 v20, v11

    .line 206
    .line 207
    goto :goto_0

    .line 208
    :goto_d
    iget-object v0, v1, Lcom/tencent/open/b/h$3;->a:Lcom/tencent/open/b/h;

    .line 209
    .line 210
    const-string v17, "mapp_apptrace_sdk"

    .line 211
    .line 212
    const/16 v25, 0x0

    .line 213
    .line 214
    const/16 v26, 0x0

    .line 215
    .line 216
    move-object/from16 v16, v0

    .line 217
    .line 218
    move/from16 v24, v8

    .line 219
    .line 220
    invoke-virtual/range {v16 .. v26}, Lcom/tencent/open/b/h;->a(Ljava/lang/String;JJJILjava/lang/String;Z)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 221
    .line 222
    .line 223
    const-string v0, "report_via"

    .line 224
    .line 225
    if-eqz v7, :cond_5

    .line 226
    .line 227
    :try_start_5
    invoke-static {v0}, Lcom/tencent/open/b/g;->a(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    goto :goto_e

    .line 231
    :cond_5
    iget-object v3, v1, Lcom/tencent/open/b/h$3;->a:Lcom/tencent/open/b/h;

    .line 232
    .line 233
    iget-object v3, v3, Lcom/tencent/open/b/h;->d:Ljava/util/List;

    .line 234
    .line 235
    invoke-static {v0, v3}, Lcom/tencent/open/b/g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 236
    .line 237
    .line 238
    :goto_e
    iget-object v0, v1, Lcom/tencent/open/b/h$3;->a:Lcom/tencent/open/b/h;

    .line 239
    .line 240
    iget-object v0, v0, Lcom/tencent/open/b/h;->d:Ljava/util/List;

    .line 241
    .line 242
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 243
    .line 244
    .line 245
    new-instance v0, Ljava/lang/StringBuilder;

    .line 246
    .line 247
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 248
    .line 249
    .line 250
    const-string v3, "-->doReportVia, uploadSuccess: "

    .line 251
    .line 252
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    const-string v3, " resultCode: "

    .line 259
    .line 260
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-static {v2, v0}, Lcom/tencent/open/log/SLog;->i(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 271
    .line 272
    .line 273
    goto :goto_10

    .line 274
    :goto_f
    const-string v3, "-->doReportVia, exception in serial executor."

    .line 275
    .line 276
    invoke-static {v2, v3, v0}, Lcom/tencent/open/log/SLog;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 277
    .line 278
    .line 279
    :goto_10
    return-void
.end method
