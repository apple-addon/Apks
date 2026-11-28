.class public final Lcom/apple/android/music/storeapi/bplist/h$a;
.super Lorg/xml/sax/helpers/DefaultHandler;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/bplist/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/util/ArrayDeque;

.field public b:Ljava/util/ArrayDeque;

.field public c:Ljava/lang/String;

.field public d:Ljava/io/Serializable;

.field public e:Ljava/lang/StringBuilder;

.field public f:Lcom/apple/android/music/storeapi/bplist/a;


# virtual methods
.method public final characters([CII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3}, Ljava/lang/String;-><init>([CII)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->b:Ljava/util/ArrayDeque;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/lang/String;

    .line 13
    .line 14
    if-eqz p1, :cond_8

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_8

    .line 21
    .line 22
    const/4 p2, -0x1

    .line 23
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    sparse-switch p3, :sswitch_data_0

    .line 28
    .line 29
    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :sswitch_0
    const-string p3, "integer"

    .line 33
    .line 34
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p2, 0x7

    .line 42
    goto :goto_0

    .line 43
    :sswitch_1
    const-string p3, "false"

    .line 44
    .line 45
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 p2, 0x6

    .line 53
    goto :goto_0

    .line 54
    :sswitch_2
    const-string p3, "true"

    .line 55
    .line 56
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_2

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 p2, 0x5

    .line 64
    goto :goto_0

    .line 65
    :sswitch_3
    const-string p3, "real"

    .line 66
    .line 67
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_3

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    const/4 p2, 0x4

    .line 75
    goto :goto_0

    .line 76
    :sswitch_4
    const-string p3, "date"

    .line 77
    .line 78
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_4

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    const/4 p2, 0x3

    .line 86
    goto :goto_0

    .line 87
    :sswitch_5
    const-string p3, "data"

    .line 88
    .line 89
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_5

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_5
    const/4 p2, 0x2

    .line 97
    goto :goto_0

    .line 98
    :sswitch_6
    const-string p3, "key"

    .line 99
    .line 100
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_6

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_6
    const/4 p2, 0x1

    .line 108
    goto :goto_0

    .line 109
    :sswitch_7
    const-string p3, "string"

    .line 110
    .line 111
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-nez p1, :cond_7

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_7
    const/4 p2, 0x0

    .line 119
    :goto_0
    packed-switch p2, :pswitch_data_0

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_8
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 130
    .line 131
    const-string p2, "Invalid tag="

    .line 132
    .line 133
    invoke-static {p2, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw p0

    .line 141
    :sswitch_data_0
    .sparse-switch
        -0x352a9fef -> :sswitch_7
        0x19e5f -> :sswitch_6
        0x2eefaa -> :sswitch_5
        0x2eefae -> :sswitch_4
        0x35599e -> :sswitch_3
        0x36758e -> :sswitch_2
        0x5cb1923 -> :sswitch_1
        0x74b5813e -> :sswitch_0
    .end sparse-switch

    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final endDocument()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->a:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->b:Ljava/util/ArrayDeque;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 19
    .line 20
    const-string v0, "End Of Document while parsing!"

    .line 21
    .line 22
    invoke-direct {p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public final endElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string p1, "Invalid qName="

    .line 2
    .line 3
    if-eqz p3, :cond_d

    .line 4
    .line 5
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_d

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->b:Ljava/util/ArrayDeque;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_c

    .line 24
    .line 25
    const/4 p2, 0x0

    .line 26
    :try_start_0
    invoke-virtual {p3}, Ljava/lang/String;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x1

    .line 31
    const/4 v2, 0x0

    .line 32
    sparse-switch v0, :sswitch_data_0

    .line 33
    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :sswitch_0
    const-string v0, "integer"

    .line 38
    .line 39
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    const/16 v0, 0x9

    .line 46
    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :catchall_0
    move-exception p1

    .line 50
    goto/16 :goto_7

    .line 51
    .line 52
    :catch_0
    move-exception p1

    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :sswitch_1
    const-string v0, "plist"

    .line 56
    .line 57
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    move v0, v2

    .line 64
    goto :goto_1

    .line 65
    :sswitch_2
    const-string v0, "false"

    .line 66
    .line 67
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_0

    .line 72
    .line 73
    const/4 v0, 0x4

    .line 74
    goto :goto_1

    .line 75
    :sswitch_3
    const-string v0, "array"

    .line 76
    .line 77
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_0

    .line 82
    .line 83
    move v0, v1

    .line 84
    goto :goto_1

    .line 85
    :sswitch_4
    const-string v0, "true"

    .line 86
    .line 87
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_0

    .line 92
    .line 93
    const/4 v0, 0x3

    .line 94
    goto :goto_1

    .line 95
    :sswitch_5
    const-string v0, "real"

    .line 96
    .line 97
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_0

    .line 102
    .line 103
    const/16 v0, 0xa

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :sswitch_6
    const-string v0, "dict"

    .line 107
    .line 108
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_0

    .line 113
    .line 114
    const/4 v0, 0x2

    .line 115
    goto :goto_1

    .line 116
    :sswitch_7
    const-string v0, "date"

    .line 117
    .line 118
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_0

    .line 123
    .line 124
    const/16 v0, 0x8

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :sswitch_8
    const-string v0, "data"

    .line 128
    .line 129
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_0

    .line 134
    .line 135
    const/4 v0, 0x7

    .line 136
    goto :goto_1

    .line 137
    :sswitch_9
    const-string v0, "key"

    .line 138
    .line 139
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_0

    .line 144
    .line 145
    const/4 v0, 0x6

    .line 146
    goto :goto_1

    .line 147
    :sswitch_a
    const-string v0, "string"

    .line 148
    .line 149
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    if-eqz v0, :cond_0

    .line 154
    .line 155
    const/4 v0, 0x5

    .line 156
    goto :goto_1

    .line 157
    :cond_0
    :goto_0
    const/4 v0, -0x1

    .line 158
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->a:Ljava/util/ArrayDeque;

    .line 159
    .line 160
    packed-switch v0, :pswitch_data_0

    .line 161
    .line 162
    .line 163
    :try_start_1
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 164
    .line 165
    invoke-virtual {p1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    throw v0

    .line 173
    :pswitch_0
    iget-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    const-string p3, "nan"

    .line 180
    .line 181
    invoke-virtual {p1, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 182
    .line 183
    .line 184
    move-result p3

    .line 185
    if-eqz p3, :cond_1

    .line 186
    .line 187
    const-wide/high16 v0, 0x7ff8000000000000L    # Double.NaN

    .line 188
    .line 189
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 194
    .line 195
    goto/16 :goto_4

    .line 196
    .line 197
    :cond_1
    const-string p3, "+infinity"

    .line 198
    .line 199
    invoke-virtual {p1, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 200
    .line 201
    .line 202
    move-result p3

    .line 203
    if-nez p3, :cond_5

    .line 204
    .line 205
    const-string p3, "+inf"

    .line 206
    .line 207
    invoke-virtual {p1, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    move-result p3

    .line 211
    if-nez p3, :cond_5

    .line 212
    .line 213
    const-string p3, "infinity"

    .line 214
    .line 215
    invoke-virtual {p1, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 216
    .line 217
    .line 218
    move-result p3

    .line 219
    if-eqz p3, :cond_2

    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_2
    const-string p3, "-infinity"

    .line 223
    .line 224
    invoke-virtual {p1, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 225
    .line 226
    .line 227
    move-result p3

    .line 228
    if-nez p3, :cond_4

    .line 229
    .line 230
    const-string p3, "-inf"

    .line 231
    .line 232
    invoke-virtual {p1, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 233
    .line 234
    .line 235
    move-result p3

    .line 236
    if-eqz p3, :cond_3

    .line 237
    .line 238
    goto :goto_2

    .line 239
    :cond_3
    invoke-static {p1}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 244
    .line 245
    goto/16 :goto_4

    .line 246
    .line 247
    :cond_4
    :goto_2
    const-wide/high16 v0, -0x10000000000000L    # Double.NEGATIVE_INFINITY

    .line 248
    .line 249
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 254
    .line 255
    goto/16 :goto_4

    .line 256
    .line 257
    :cond_5
    :goto_3
    const-wide/high16 v0, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    .line 258
    .line 259
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 264
    .line 265
    goto :goto_4

    .line 266
    :pswitch_1
    iget-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 267
    .line 268
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-static {p1}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 277
    .line 278
    goto :goto_4

    .line 279
    :pswitch_2
    sget-object p1, Lcom/apple/android/music/storeapi/bplist/g;->a:Ljava/text/SimpleDateFormat;

    .line 280
    .line 281
    iget-object p3, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object p3

    .line 287
    invoke-virtual {p1, p3}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 292
    .line 293
    goto :goto_4

    .line 294
    :pswitch_3
    iget-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 295
    .line 296
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    const-string p3, "\\s+"

    .line 301
    .line 302
    const-string v0, ""

    .line 303
    .line 304
    invoke-virtual {p1, p3, v0}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 309
    .line 310
    .line 311
    move-result p3

    .line 312
    if-ge p3, v1, :cond_6

    .line 313
    .line 314
    new-array p1, v2, [B

    .line 315
    .line 316
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 317
    .line 318
    goto :goto_4

    .line 319
    :cond_6
    const-string p3, "US-ASCII"

    .line 320
    .line 321
    invoke-virtual {p1, p3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/e;->a([B)[B

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 330
    .line 331
    goto :goto_4

    .line 332
    :pswitch_4
    iget-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 333
    .line 334
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object p1

    .line 338
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->c:Ljava/lang/String;

    .line 339
    .line 340
    goto :goto_4

    .line 341
    :pswitch_5
    iget-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 342
    .line 343
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object p1

    .line 347
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 348
    .line 349
    goto :goto_4

    .line 350
    :pswitch_6
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 351
    .line 352
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 353
    .line 354
    goto :goto_4

    .line 355
    :pswitch_7
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 356
    .line 357
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 358
    .line 359
    goto :goto_4

    .line 360
    :pswitch_8
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 361
    .line 362
    .line 363
    :goto_4
    iput-object p2, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 364
    .line 365
    iget-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->c:Ljava/lang/String;

    .line 366
    .line 367
    if-eqz p1, :cond_8

    .line 368
    .line 369
    iget-object p3, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 370
    .line 371
    if-eqz p3, :cond_8

    .line 372
    .line 373
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    instance-of p3, p1, Ljava/util/Map;

    .line 378
    .line 379
    if-eqz p3, :cond_7

    .line 380
    .line 381
    check-cast p1, Ljava/util/Map;

    .line 382
    .line 383
    iget-object p3, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->c:Ljava/lang/String;

    .line 384
    .line 385
    iget-object v0, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 386
    .line 387
    invoke-interface {p1, p3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    iput-object p2, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->c:Ljava/lang/String;

    .line 391
    .line 392
    iput-object p2, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 393
    .line 394
    return-void

    .line 395
    :cond_7
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 396
    .line 397
    const-string p2, "Invalid hierarchy - key value pair found for non dictionary container="

    .line 398
    .line 399
    invoke-static {p1, p2}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object p1

    .line 403
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    throw p0

    .line 407
    :cond_8
    if-nez p1, :cond_b

    .line 408
    .line 409
    iget-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 410
    .line 411
    if-eqz p1, :cond_b

    .line 412
    .line 413
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object p1

    .line 417
    instance-of p3, p1, Lcom/apple/android/music/storeapi/bplist/a;

    .line 418
    .line 419
    if-eqz p3, :cond_9

    .line 420
    .line 421
    check-cast p1, Lcom/apple/android/music/storeapi/bplist/a;

    .line 422
    .line 423
    iget-object p3, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 424
    .line 425
    invoke-virtual {p1, p3}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    goto :goto_5

    .line 429
    :cond_9
    instance-of p3, p1, Ljava/util/List;

    .line 430
    .line 431
    if-eqz p3, :cond_a

    .line 432
    .line 433
    check-cast p1, Ljava/util/List;

    .line 434
    .line 435
    iget-object p3, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 436
    .line 437
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    :goto_5
    iput-object p2, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 441
    .line 442
    return-void

    .line 443
    :cond_a
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 444
    .line 445
    const-string p2, "Invalid hierarchy - key is missing for dictionary container="

    .line 446
    .line 447
    invoke-static {p1, p2}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object p1

    .line 451
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    throw p0

    .line 455
    :cond_b
    return-void

    .line 456
    :goto_6
    :try_start_2
    new-instance p3, Lorg/xml/sax/SAXException;

    .line 457
    .line 458
    const-string v0, "Parse Error"

    .line 459
    .line 460
    invoke-direct {p3, v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 461
    .line 462
    .line 463
    throw p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 464
    :goto_7
    iput-object p2, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 465
    .line 466
    throw p1

    .line 467
    :cond_c
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 468
    .line 469
    const-string p1, "tag mismatch open="

    .line 470
    .line 471
    const-string v0, ", close="

    .line 472
    .line 473
    invoke-static {p1, p2, v0, p3}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object p1

    .line 477
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    throw p0

    .line 481
    :cond_d
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 482
    .line 483
    invoke-static {p1, p3}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object p1

    .line 487
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    throw p0

    .line 491
    :sswitch_data_0
    .sparse-switch
        -0x352a9fef -> :sswitch_a
        0x19e5f -> :sswitch_9
        0x2eefaa -> :sswitch_8
        0x2eefae -> :sswitch_7
        0x2f0bb6 -> :sswitch_6
        0x35599e -> :sswitch_5
        0x36758e -> :sswitch_4
        0x58c7259 -> :sswitch_3
        0x5cb1923 -> :sswitch_2
        0x65cf90e -> :sswitch_1
        0x74b5813e -> :sswitch_0
    .end sparse-switch

    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final startDocument()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final startElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string p1, "Invalid qName="

    .line 2
    .line 3
    if-eqz p3, :cond_11

    .line 4
    .line 5
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_11

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->b:Ljava/util/ArrayDeque;

    .line 12
    .line 13
    invoke-virtual {p2, p3}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->a:Ljava/util/ArrayDeque;

    .line 17
    .line 18
    const-string p4, "Invalid hierarchy"

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    const/4 v1, -0x1

    .line 22
    invoke-virtual {p3}, Ljava/lang/String;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    sparse-switch v2, :sswitch_data_0

    .line 27
    .line 28
    .line 29
    goto/16 :goto_0

    .line 30
    .line 31
    :sswitch_0
    const-string v2, "integer"

    .line 32
    .line 33
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    goto/16 :goto_0

    .line 40
    .line 41
    :cond_0
    const/16 v1, 0xa

    .line 42
    .line 43
    goto/16 :goto_0

    .line 44
    .line 45
    :sswitch_1
    const-string v2, "plist"

    .line 46
    .line 47
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_1

    .line 52
    .line 53
    goto/16 :goto_0

    .line 54
    .line 55
    :cond_1
    const/16 v1, 0x9

    .line 56
    .line 57
    goto/16 :goto_0

    .line 58
    .line 59
    :sswitch_2
    const-string v2, "false"

    .line 60
    .line 61
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_2

    .line 66
    .line 67
    goto/16 :goto_0

    .line 68
    .line 69
    :cond_2
    const/16 v1, 0x8

    .line 70
    .line 71
    goto/16 :goto_0

    .line 72
    .line 73
    :sswitch_3
    const-string v2, "array"

    .line 74
    .line 75
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-nez v2, :cond_3

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    const/4 v1, 0x7

    .line 83
    goto :goto_0

    .line 84
    :sswitch_4
    const-string v2, "true"

    .line 85
    .line 86
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-nez v2, :cond_4

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    const/4 v1, 0x6

    .line 94
    goto :goto_0

    .line 95
    :sswitch_5
    const-string v2, "real"

    .line 96
    .line 97
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_5

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_5
    const/4 v1, 0x5

    .line 105
    goto :goto_0

    .line 106
    :sswitch_6
    const-string v2, "dict"

    .line 107
    .line 108
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_6

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_6
    const/4 v1, 0x4

    .line 116
    goto :goto_0

    .line 117
    :sswitch_7
    const-string v2, "date"

    .line 118
    .line 119
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-nez v2, :cond_7

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_7
    const/4 v1, 0x3

    .line 127
    goto :goto_0

    .line 128
    :sswitch_8
    const-string v2, "data"

    .line 129
    .line 130
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-nez v2, :cond_8

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_8
    const/4 v1, 0x2

    .line 138
    goto :goto_0

    .line 139
    :sswitch_9
    const-string v2, "key"

    .line 140
    .line 141
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-nez v2, :cond_9

    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_9
    const/4 v1, 0x1

    .line 149
    goto :goto_0

    .line 150
    :sswitch_a
    const-string v2, "string"

    .line 151
    .line 152
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-nez v2, :cond_a

    .line 157
    .line 158
    goto :goto_0

    .line 159
    :cond_a
    const/4 v1, 0x0

    .line 160
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 161
    .line 162
    .line 163
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 164
    .line 165
    invoke-virtual {p1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    throw p0

    .line 173
    :pswitch_0
    new-instance p1, Lcom/apple/android/music/storeapi/bplist/a;

    .line 174
    .line 175
    invoke-direct {p1}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 176
    .line 177
    .line 178
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->f:Lcom/apple/android/music/storeapi/bplist/a;

    .line 179
    .line 180
    invoke-virtual {p2, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :pswitch_1
    new-instance p1, Ljava/util/ArrayList;

    .line 185
    .line 186
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p2}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p3

    .line 193
    instance-of v1, p3, Lcom/apple/android/music/storeapi/bplist/a;

    .line 194
    .line 195
    if-eqz v1, :cond_b

    .line 196
    .line 197
    check-cast p3, Lcom/apple/android/music/storeapi/bplist/a;

    .line 198
    .line 199
    invoke-virtual {p3, p1}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_b
    instance-of v1, p3, Ljava/util/List;

    .line 204
    .line 205
    if-eqz v1, :cond_c

    .line 206
    .line 207
    check-cast p3, Ljava/util/List;

    .line 208
    .line 209
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_c
    instance-of v1, p3, Ljava/util/Map;

    .line 214
    .line 215
    if-eqz v1, :cond_d

    .line 216
    .line 217
    iget-object v1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->c:Ljava/lang/String;

    .line 218
    .line 219
    if-eqz v1, :cond_d

    .line 220
    .line 221
    check-cast p3, Ljava/util/Map;

    .line 222
    .line 223
    invoke-interface {p3, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    iput-object v0, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->c:Ljava/lang/String;

    .line 227
    .line 228
    :goto_1
    invoke-virtual {p2, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :cond_d
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 233
    .line 234
    invoke-direct {p0, p4}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p0

    .line 238
    :pswitch_2
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 239
    .line 240
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p3

    .line 247
    instance-of v1, p3, Lcom/apple/android/music/storeapi/bplist/a;

    .line 248
    .line 249
    if-eqz v1, :cond_e

    .line 250
    .line 251
    check-cast p3, Lcom/apple/android/music/storeapi/bplist/a;

    .line 252
    .line 253
    invoke-virtual {p3, p1}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_e
    instance-of v1, p3, Ljava/util/List;

    .line 258
    .line 259
    if-eqz v1, :cond_f

    .line 260
    .line 261
    check-cast p3, Ljava/util/List;

    .line 262
    .line 263
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    goto :goto_2

    .line 267
    :cond_f
    instance-of v1, p3, Ljava/util/Map;

    .line 268
    .line 269
    if-eqz v1, :cond_10

    .line 270
    .line 271
    iget-object v1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->c:Ljava/lang/String;

    .line 272
    .line 273
    if-eqz v1, :cond_10

    .line 274
    .line 275
    check-cast p3, Ljava/util/Map;

    .line 276
    .line 277
    invoke-interface {p3, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    iput-object v0, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->c:Ljava/lang/String;

    .line 281
    .line 282
    :goto_2
    invoke-virtual {p2, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    return-void

    .line 286
    :cond_10
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 287
    .line 288
    invoke-direct {p0, p4}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    throw p0

    .line 292
    :pswitch_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 293
    .line 294
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 295
    .line 296
    .line 297
    iput-object p1, p0, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 298
    .line 299
    return-void

    .line 300
    :cond_11
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 301
    .line 302
    invoke-static {p1, p3}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    throw p0

    .line 310
    nop

    .line 311
    :sswitch_data_0
    .sparse-switch
        -0x352a9fef -> :sswitch_a
        0x19e5f -> :sswitch_9
        0x2eefaa -> :sswitch_8
        0x2eefae -> :sswitch_7
        0x2f0bb6 -> :sswitch_6
        0x35599e -> :sswitch_5
        0x36758e -> :sswitch_4
        0x58c7259 -> :sswitch_3
        0x5cb1923 -> :sswitch_2
        0x65cf90e -> :sswitch_1
        0x74b5813e -> :sswitch_0
    .end sparse-switch

    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_3
        :pswitch_1
        :pswitch_3
        :pswitch_0
        :pswitch_3
    .end packed-switch
.end method
