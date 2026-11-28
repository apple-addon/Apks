.class Ljavax/mail/internet/MailDateParser;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field index:I

.field orig:[C


# direct methods
.method public constructor <init>([C)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 6
    .line 7
    iput-object p1, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public getIndex()I
    .locals 1

    .line 1
    iget v0, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 2
    .line 3
    return v0
.end method

.method public parseAlphaTimeZone()I
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const-string v0, "Bad Alpha TimeZone"

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 4
    .line 5
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 6
    .line 7
    add-int/lit8 v3, v2, 0x1

    .line 8
    .line 9
    iput v3, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 10
    .line 11
    aget-char v4, v1, v2

    .line 12
    .line 13
    const/16 v5, 0x74

    .line 14
    .line 15
    const/16 v6, 0x54

    .line 16
    .line 17
    const/4 v7, 0x1

    .line 18
    const/4 v8, 0x0

    .line 19
    sparse-switch v4, :sswitch_data_0

    .line 20
    .line 21
    .line 22
    new-instance v1, Ljava/text/ParseException;

    .line 23
    .line 24
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 25
    .line 26
    invoke-direct {v1, v0, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    throw v1

    .line 30
    :sswitch_0
    add-int/lit8 v2, v2, 0x2

    .line 31
    .line 32
    iput v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 33
    .line 34
    aget-char v2, v1, v3

    .line 35
    .line 36
    if-eq v2, v6, :cond_1

    .line 37
    .line 38
    if-ne v2, v5, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    new-instance v1, Ljava/text/ParseException;

    .line 42
    .line 43
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 44
    .line 45
    invoke-direct {v1, v0, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    throw v1

    .line 49
    :cond_1
    :goto_0
    const/4 v7, 0x0

    .line 50
    goto :goto_1

    .line 51
    :sswitch_1
    const/16 v8, 0x1e0

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :sswitch_2
    const/16 v8, 0x1a4

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :sswitch_3
    add-int/lit8 v4, v2, 0x2

    .line 58
    .line 59
    iput v4, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 60
    .line 61
    aget-char v3, v1, v3

    .line 62
    .line 63
    const/16 v7, 0x4d

    .line 64
    .line 65
    if-eq v3, v7, :cond_2

    .line 66
    .line 67
    const/16 v7, 0x6d

    .line 68
    .line 69
    if-ne v3, v7, :cond_3

    .line 70
    .line 71
    :cond_2
    add-int/lit8 v2, v2, 0x3

    .line 72
    .line 73
    iput v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 74
    .line 75
    aget-char v2, v1, v4

    .line 76
    .line 77
    if-eq v2, v6, :cond_1

    .line 78
    .line 79
    if-ne v2, v5, :cond_3

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    new-instance v1, Ljava/text/ParseException;

    .line 83
    .line 84
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 85
    .line 86
    invoke-direct {v1, v0, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 87
    .line 88
    .line 89
    throw v1
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 90
    :sswitch_4
    const/16 v8, 0x12c

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :sswitch_5
    const/16 v8, 0x168

    .line 94
    .line 95
    :goto_1
    if-eqz v7, :cond_a

    .line 96
    .line 97
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 98
    .line 99
    add-int/lit8 v3, v2, 0x1

    .line 100
    .line 101
    iput v3, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 102
    .line 103
    aget-char v4, v1, v2

    .line 104
    .line 105
    const/16 v7, 0x53

    .line 106
    .line 107
    if-eq v4, v7, :cond_8

    .line 108
    .line 109
    const/16 v7, 0x73

    .line 110
    .line 111
    if-ne v4, v7, :cond_4

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_4
    const/16 v7, 0x44

    .line 115
    .line 116
    if-eq v4, v7, :cond_5

    .line 117
    .line 118
    const/16 v7, 0x64

    .line 119
    .line 120
    if-ne v4, v7, :cond_a

    .line 121
    .line 122
    :cond_5
    add-int/lit8 v2, v2, 0x2

    .line 123
    .line 124
    iput v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 125
    .line 126
    aget-char v1, v1, v3

    .line 127
    .line 128
    if-eq v1, v6, :cond_7

    .line 129
    .line 130
    if-eq v1, v5, :cond_6

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_6
    new-instance v1, Ljava/text/ParseException;

    .line 134
    .line 135
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 136
    .line 137
    invoke-direct {v1, v0, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 138
    .line 139
    .line 140
    throw v1

    .line 141
    :cond_7
    :goto_2
    add-int/lit8 v8, v8, -0x3c

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_8
    :goto_3
    add-int/lit8 v2, v2, 0x2

    .line 145
    .line 146
    iput v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 147
    .line 148
    aget-char v1, v1, v3

    .line 149
    .line 150
    if-eq v1, v6, :cond_a

    .line 151
    .line 152
    if-ne v1, v5, :cond_9

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_9
    new-instance v1, Ljava/text/ParseException;

    .line 156
    .line 157
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 158
    .line 159
    invoke-direct {v1, v0, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 160
    .line 161
    .line 162
    throw v1

    .line 163
    :cond_a
    :goto_4
    return v8

    .line 164
    :catch_0
    new-instance v1, Ljava/text/ParseException;

    .line 165
    .line 166
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 167
    .line 168
    invoke-direct {v1, v0, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 169
    .line 170
    .line 171
    throw v1

    .line 172
    nop

    .line 173
    :sswitch_data_0
    .sparse-switch
        0x43 -> :sswitch_5
        0x45 -> :sswitch_4
        0x47 -> :sswitch_3
        0x4d -> :sswitch_2
        0x50 -> :sswitch_1
        0x55 -> :sswitch_0
        0x63 -> :sswitch_5
        0x65 -> :sswitch_4
        0x67 -> :sswitch_3
        0x6d -> :sswitch_2
        0x70 -> :sswitch_1
        0x75 -> :sswitch_0
    .end sparse-switch
.end method

.method public parseMonth()I
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 4
    .line 5
    iget v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 6
    .line 7
    add-int/lit8 v3, v2, 0x1

    .line 8
    .line 9
    iput v3, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 10
    .line 11
    aget-char v4, v1, v2

    .line 12
    .line 13
    const/16 v7, 0x72

    .line 14
    .line 15
    const/16 v8, 0x52

    .line 16
    .line 17
    const/16 v10, 0x50

    .line 18
    .line 19
    const/16 v11, 0x41

    .line 20
    .line 21
    const/4 v12, 0x3

    .line 22
    if-eq v4, v11, :cond_18

    .line 23
    .line 24
    const/16 v13, 0x44

    .line 25
    .line 26
    const/16 v14, 0x63

    .line 27
    .line 28
    const/16 v15, 0x43

    .line 29
    .line 30
    const/16 v5, 0x65

    .line 31
    .line 32
    const/16 v6, 0x45

    .line 33
    .line 34
    if-eq v4, v13, :cond_15

    .line 35
    .line 36
    const/16 v13, 0x46

    .line 37
    .line 38
    if-eq v4, v13, :cond_12

    .line 39
    .line 40
    const/16 v13, 0x4a

    .line 41
    .line 42
    const/16 v9, 0x61

    .line 43
    .line 44
    if-eq v4, v13, :cond_b

    .line 45
    .line 46
    const/16 v13, 0x53

    .line 47
    .line 48
    if-eq v4, v13, :cond_8

    .line 49
    .line 50
    if-eq v4, v9, :cond_18

    .line 51
    .line 52
    const/16 v13, 0x64

    .line 53
    .line 54
    if-eq v4, v13, :cond_15

    .line 55
    .line 56
    const/16 v13, 0x66

    .line 57
    .line 58
    if-eq v4, v13, :cond_12

    .line 59
    .line 60
    const/16 v13, 0x6a

    .line 61
    .line 62
    if-eq v4, v13, :cond_b

    .line 63
    .line 64
    const/16 v13, 0x73

    .line 65
    .line 66
    if-eq v4, v13, :cond_8

    .line 67
    .line 68
    packed-switch v4, :pswitch_data_0

    .line 69
    .line 70
    .line 71
    packed-switch v4, :pswitch_data_1

    .line 72
    .line 73
    .line 74
    goto/16 :goto_3

    .line 75
    .line 76
    :pswitch_0
    add-int/lit8 v4, v2, 0x2

    .line 77
    .line 78
    iput v4, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 79
    .line 80
    aget-char v3, v1, v3

    .line 81
    .line 82
    if-eq v3, v15, :cond_0

    .line 83
    .line 84
    if-ne v3, v14, :cond_1e

    .line 85
    .line 86
    :cond_0
    add-int/2addr v2, v12

    .line 87
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 88
    .line 89
    aget-char v1, v1, v4

    .line 90
    .line 91
    const/16 v2, 0x54

    .line 92
    .line 93
    if-eq v1, v2, :cond_1

    .line 94
    .line 95
    const/16 v2, 0x74

    .line 96
    .line 97
    if-ne v1, v2, :cond_1e

    .line 98
    .line 99
    :cond_1
    const/16 v1, 0x9

    .line 100
    .line 101
    return v1

    .line 102
    :pswitch_1
    add-int/lit8 v4, v2, 0x2

    .line 103
    .line 104
    iput v4, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 105
    .line 106
    aget-char v3, v1, v3

    .line 107
    .line 108
    const/16 v5, 0x4f

    .line 109
    .line 110
    if-eq v3, v5, :cond_2

    .line 111
    .line 112
    const/16 v5, 0x6f

    .line 113
    .line 114
    if-ne v3, v5, :cond_1e

    .line 115
    .line 116
    :cond_2
    add-int/2addr v2, v12

    .line 117
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 118
    .line 119
    aget-char v1, v1, v4

    .line 120
    .line 121
    const/16 v2, 0x56

    .line 122
    .line 123
    if-eq v1, v2, :cond_3

    .line 124
    .line 125
    const/16 v2, 0x76

    .line 126
    .line 127
    if-ne v1, v2, :cond_1e

    .line 128
    .line 129
    :cond_3
    const/16 v1, 0xa

    .line 130
    .line 131
    return v1

    .line 132
    :pswitch_2
    add-int/lit8 v4, v2, 0x2

    .line 133
    .line 134
    iput v4, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 135
    .line 136
    aget-char v3, v1, v3

    .line 137
    .line 138
    if-eq v3, v11, :cond_4

    .line 139
    .line 140
    if-ne v3, v9, :cond_1e

    .line 141
    .line 142
    :cond_4
    add-int/2addr v2, v12

    .line 143
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 144
    .line 145
    aget-char v1, v1, v4

    .line 146
    .line 147
    if-eq v1, v8, :cond_7

    .line 148
    .line 149
    if-ne v1, v7, :cond_5

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_5
    const/16 v2, 0x59

    .line 153
    .line 154
    if-eq v1, v2, :cond_6

    .line 155
    .line 156
    const/16 v2, 0x79

    .line 157
    .line 158
    if-ne v1, v2, :cond_1e

    .line 159
    .line 160
    :cond_6
    const/4 v1, 0x4

    .line 161
    return v1

    .line 162
    :cond_7
    :goto_0
    const/4 v1, 0x2

    .line 163
    return v1

    .line 164
    :cond_8
    add-int/lit8 v4, v2, 0x2

    .line 165
    .line 166
    iput v4, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 167
    .line 168
    aget-char v3, v1, v3

    .line 169
    .line 170
    if-eq v3, v6, :cond_9

    .line 171
    .line 172
    if-ne v3, v5, :cond_1e

    .line 173
    .line 174
    :cond_9
    add-int/2addr v2, v12

    .line 175
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 176
    .line 177
    aget-char v1, v1, v4

    .line 178
    .line 179
    if-eq v1, v10, :cond_a

    .line 180
    .line 181
    const/16 v2, 0x70

    .line 182
    .line 183
    if-ne v1, v2, :cond_1e

    .line 184
    .line 185
    :cond_a
    const/16 v1, 0x8

    .line 186
    .line 187
    return v1

    .line 188
    :cond_b
    add-int/lit8 v4, v2, 0x2

    .line 189
    .line 190
    iput v4, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 191
    .line 192
    aget-char v3, v1, v3

    .line 193
    .line 194
    const/16 v5, 0x6e

    .line 195
    .line 196
    const/16 v6, 0x4e

    .line 197
    .line 198
    if-eq v3, v11, :cond_10

    .line 199
    .line 200
    const/16 v7, 0x55

    .line 201
    .line 202
    if-eq v3, v7, :cond_c

    .line 203
    .line 204
    if-eq v3, v9, :cond_10

    .line 205
    .line 206
    const/16 v7, 0x75

    .line 207
    .line 208
    if-ne v3, v7, :cond_1e

    .line 209
    .line 210
    :cond_c
    add-int/2addr v2, v12

    .line 211
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 212
    .line 213
    aget-char v1, v1, v4

    .line 214
    .line 215
    if-eq v1, v6, :cond_f

    .line 216
    .line 217
    if-ne v1, v5, :cond_d

    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_d
    const/16 v2, 0x4c

    .line 221
    .line 222
    if-eq v1, v2, :cond_e

    .line 223
    .line 224
    const/16 v2, 0x6c

    .line 225
    .line 226
    if-ne v1, v2, :cond_1e

    .line 227
    .line 228
    :cond_e
    const/4 v1, 0x6

    .line 229
    return v1

    .line 230
    :cond_f
    :goto_1
    const/4 v1, 0x5

    .line 231
    return v1

    .line 232
    :cond_10
    add-int/2addr v2, v12

    .line 233
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 234
    .line 235
    aget-char v1, v1, v4

    .line 236
    .line 237
    if-eq v1, v6, :cond_11

    .line 238
    .line 239
    if-ne v1, v5, :cond_1e

    .line 240
    .line 241
    :cond_11
    const/4 v1, 0x0

    .line 242
    return v1

    .line 243
    :cond_12
    add-int/lit8 v4, v2, 0x2

    .line 244
    .line 245
    iput v4, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 246
    .line 247
    aget-char v3, v1, v3

    .line 248
    .line 249
    if-eq v3, v6, :cond_13

    .line 250
    .line 251
    if-ne v3, v5, :cond_1e

    .line 252
    .line 253
    :cond_13
    add-int/2addr v2, v12

    .line 254
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 255
    .line 256
    aget-char v1, v1, v4

    .line 257
    .line 258
    const/16 v2, 0x42

    .line 259
    .line 260
    if-eq v1, v2, :cond_14

    .line 261
    .line 262
    const/16 v2, 0x62

    .line 263
    .line 264
    if-ne v1, v2, :cond_1e

    .line 265
    .line 266
    :cond_14
    const/4 v1, 0x1

    .line 267
    return v1

    .line 268
    :cond_15
    add-int/lit8 v4, v2, 0x2

    .line 269
    .line 270
    iput v4, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 271
    .line 272
    aget-char v3, v1, v3

    .line 273
    .line 274
    if-eq v3, v6, :cond_16

    .line 275
    .line 276
    if-ne v3, v5, :cond_1e

    .line 277
    .line 278
    :cond_16
    add-int/2addr v2, v12

    .line 279
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 280
    .line 281
    aget-char v1, v1, v4

    .line 282
    .line 283
    if-eq v1, v15, :cond_17

    .line 284
    .line 285
    if-ne v1, v14, :cond_1e

    .line 286
    .line 287
    :cond_17
    const/16 v1, 0xb

    .line 288
    .line 289
    return v1

    .line 290
    :cond_18
    add-int/lit8 v4, v2, 0x2

    .line 291
    .line 292
    iput v4, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 293
    .line 294
    aget-char v3, v1, v3

    .line 295
    .line 296
    if-eq v3, v10, :cond_1c

    .line 297
    .line 298
    const/16 v5, 0x70

    .line 299
    .line 300
    if-ne v3, v5, :cond_19

    .line 301
    .line 302
    goto :goto_2

    .line 303
    :cond_19
    const/16 v5, 0x55

    .line 304
    .line 305
    if-eq v3, v5, :cond_1a

    .line 306
    .line 307
    const/16 v5, 0x75

    .line 308
    .line 309
    if-ne v3, v5, :cond_1e

    .line 310
    .line 311
    :cond_1a
    add-int/2addr v2, v12

    .line 312
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 313
    .line 314
    aget-char v1, v1, v4

    .line 315
    .line 316
    const/16 v2, 0x47

    .line 317
    .line 318
    if-eq v1, v2, :cond_1b

    .line 319
    .line 320
    const/16 v2, 0x67

    .line 321
    .line 322
    if-ne v1, v2, :cond_1e

    .line 323
    .line 324
    :cond_1b
    const/4 v1, 0x7

    .line 325
    return v1

    .line 326
    :cond_1c
    :goto_2
    add-int/2addr v2, v12

    .line 327
    iput v2, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 328
    .line 329
    aget-char v1, v1, v4
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 330
    .line 331
    if-eq v1, v8, :cond_1d

    .line 332
    .line 333
    if-ne v1, v7, :cond_1e

    .line 334
    .line 335
    :cond_1d
    return v12

    .line 336
    :catch_0
    :cond_1e
    :goto_3
    new-instance v1, Ljava/text/ParseException;

    .line 337
    .line 338
    const-string v2, "Bad Month"

    .line 339
    .line 340
    iget v3, v0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 341
    .line 342
    invoke-direct {v1, v2, v3}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 343
    .line 344
    .line 345
    throw v1

    .line 346
    nop

    .line 347
    :pswitch_data_0
    .packed-switch 0x4d
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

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
    :pswitch_data_1
    .packed-switch 0x6d
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public parseNumber()I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    iget v3, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 7
    .line 8
    const-string v4, "No Number found"

    .line 9
    .line 10
    if-lt v3, v0, :cond_1

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    new-instance v0, Ljava/text/ParseException;

    .line 16
    .line 17
    iget v1, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 18
    .line 19
    invoke-direct {v0, v4, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    throw v0

    .line 23
    :cond_1
    iget-object v5, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 24
    .line 25
    aget-char v5, v5, v3

    .line 26
    .line 27
    const/4 v6, 0x1

    .line 28
    packed-switch v5, :pswitch_data_0

    .line 29
    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    return v2

    .line 34
    :cond_2
    new-instance v0, Ljava/text/ParseException;

    .line 35
    .line 36
    iget v1, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 37
    .line 38
    invoke-direct {v0, v4, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :pswitch_0
    mul-int/lit8 v2, v2, 0xa

    .line 43
    .line 44
    add-int/lit8 v2, v2, 0x9

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :pswitch_1
    mul-int/lit8 v2, v2, 0xa

    .line 48
    .line 49
    add-int/lit8 v2, v2, 0x8

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :pswitch_2
    mul-int/lit8 v2, v2, 0xa

    .line 53
    .line 54
    add-int/lit8 v2, v2, 0x7

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :pswitch_3
    mul-int/lit8 v2, v2, 0xa

    .line 58
    .line 59
    add-int/lit8 v2, v2, 0x6

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :pswitch_4
    mul-int/lit8 v2, v2, 0xa

    .line 63
    .line 64
    add-int/lit8 v2, v2, 0x5

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :pswitch_5
    mul-int/lit8 v2, v2, 0xa

    .line 68
    .line 69
    add-int/lit8 v2, v2, 0x4

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :pswitch_6
    mul-int/lit8 v2, v2, 0xa

    .line 73
    .line 74
    add-int/lit8 v2, v2, 0x3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :pswitch_7
    mul-int/lit8 v2, v2, 0xa

    .line 78
    .line 79
    add-int/lit8 v2, v2, 0x2

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :pswitch_8
    mul-int/lit8 v2, v2, 0xa

    .line 83
    .line 84
    add-int/2addr v2, v6

    .line 85
    goto :goto_1

    .line 86
    :pswitch_9
    mul-int/lit8 v2, v2, 0xa

    .line 87
    .line 88
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 89
    .line 90
    iput v3, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 91
    .line 92
    const/4 v1, 0x1

    .line 93
    goto :goto_0

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_9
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

.method public parseNumericTimeZone()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 2
    .line 3
    iget v1, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    iput v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 8
    .line 9
    aget-char v0, v0, v1

    .line 10
    .line 11
    const/16 v1, 0x2b

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 v1, 0x2d

    .line 18
    .line 19
    if-ne v0, v1, :cond_2

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    :goto_0
    invoke-virtual {p0}, Ljavax/mail/internet/MailDateParser;->parseNumber()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    div-int/lit8 v2, v1, 0x64

    .line 27
    .line 28
    mul-int/lit8 v2, v2, 0x3c

    .line 29
    .line 30
    rem-int/lit8 v1, v1, 0x64

    .line 31
    .line 32
    add-int/2addr v2, v1

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    neg-int v0, v2

    .line 36
    return v0

    .line 37
    :cond_1
    return v2

    .line 38
    :cond_2
    new-instance v0, Ljava/text/ParseException;

    .line 39
    .line 40
    const-string v1, "Bad Numeric TimeZone"

    .line 41
    .line 42
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 43
    .line 44
    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    throw v0
.end method

.method public parseTimeZone()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 2
    .line 3
    iget-object v1, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    if-ge v0, v2, :cond_2

    .line 7
    .line 8
    aget-char v0, v1, v0

    .line 9
    .line 10
    const/16 v1, 0x2b

    .line 11
    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/16 v1, 0x2d

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Ljavax/mail/internet/MailDateParser;->parseAlphaTimeZone()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_1
    :goto_0
    invoke-virtual {p0}, Ljavax/mail/internet/MailDateParser;->parseNumericTimeZone()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    return v0

    .line 29
    :cond_2
    new-instance v0, Ljava/text/ParseException;

    .line 30
    .line 31
    const-string v1, "No more characters"

    .line 32
    .line 33
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 34
    .line 35
    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    throw v0
.end method

.method public peekChar()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 2
    .line 3
    iget-object v1, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    if-ge v0, v2, :cond_0

    .line 7
    .line 8
    aget-char v0, v1, v0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    new-instance v0, Ljava/text/ParseException;

    .line 12
    .line 13
    const-string v1, "No more characters"

    .line 14
    .line 15
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public skipChar(C)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 2
    .line 3
    iget-object v1, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    if-ge v0, v2, :cond_1

    .line 7
    .line 8
    aget-char v1, v1, v0

    .line 9
    .line 10
    if-ne v1, p1, :cond_0

    .line 11
    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    iput v0, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p1, Ljava/text/ParseException;

    .line 18
    .line 19
    const-string v0, "Wrong char"

    .line 20
    .line 21
    iget v1, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 22
    .line 23
    invoke-direct {p1, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    new-instance p1, Ljava/text/ParseException;

    .line 28
    .line 29
    const-string v0, "No more characters"

    .line 30
    .line 31
    iget v1, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 32
    .line 33
    invoke-direct {p1, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    throw p1
.end method

.method public skipIfChar(C)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 2
    .line 3
    iget-object v1, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    if-ge v0, v2, :cond_1

    .line 7
    .line 8
    aget-char v1, v1, v0

    .line 9
    .line 10
    if-ne v1, p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    add-int/2addr v0, p1

    .line 14
    iput v0, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 15
    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_1
    new-instance p1, Ljava/text/ParseException;

    .line 20
    .line 21
    const-string v0, "No more characters"

    .line 22
    .line 23
    iget v1, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 24
    .line 25
    invoke-direct {p1, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public skipUntilNumber()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    :goto_0
    :try_start_0
    iget-object v0, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 2
    .line 3
    iget v1, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 4
    .line 5
    aget-char v0, v0, v1

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    iput v1, p0, Ljavax/mail/internet/MailDateParser;->index:I
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_0
    return-void

    .line 16
    :catch_0
    new-instance v0, Ljava/text/ParseException;

    .line 17
    .line 18
    const-string v1, "No Number Found"

    .line 19
    .line 20
    iget v2, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    throw v0

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_0
        :pswitch_0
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

.method public skipWhiteSpace()V
    .locals 4

    .line 1
    iget-object v0, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    :goto_0
    iget v1, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 5
    .line 6
    if-lt v1, v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v2, p0, Ljavax/mail/internet/MailDateParser;->orig:[C

    .line 10
    .line 11
    aget-char v2, v2, v1

    .line 12
    .line 13
    const/16 v3, 0x9

    .line 14
    .line 15
    if-eq v2, v3, :cond_1

    .line 16
    .line 17
    const/16 v3, 0xa

    .line 18
    .line 19
    if-eq v2, v3, :cond_1

    .line 20
    .line 21
    const/16 v3, 0xd

    .line 22
    .line 23
    if-eq v2, v3, :cond_1

    .line 24
    .line 25
    const/16 v3, 0x20

    .line 26
    .line 27
    if-eq v2, v3, :cond_1

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    iput v1, p0, Ljavax/mail/internet/MailDateParser;->index:I

    .line 33
    .line 34
    goto :goto_0
.end method
