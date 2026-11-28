.class public Ljavax/mail/internet/HeaderTokenizer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljavax/mail/internet/HeaderTokenizer$Token;
    }
.end annotation


# static fields
.field private static final EOFToken:Ljavax/mail/internet/HeaderTokenizer$Token;

.field public static final MIME:Ljava/lang/String; = "()<>@,;:\\\"\t []/?="

.field public static final RFC822:Ljava/lang/String; = "()<>@,;:\\\"\t .[]"


# instance fields
.field private currentPos:I

.field private delimiters:Ljava/lang/String;

.field private maxPos:I

.field private nextPos:I

.field private peekPos:I

.field private skipComments:Z

.field private string:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 2
    .line 3
    const/4 v1, -0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, Ljavax/mail/internet/HeaderTokenizer$Token;-><init>(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Ljavax/mail/internet/HeaderTokenizer;->EOFToken:Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 8
    const-string v0, "()<>@,;:\\\"\t .[]"

    invoke-direct {p0, p1, v0}, Ljavax/mail/internet/HeaderTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    .line 7
    invoke-direct {p0, p1, p2, v0}, Ljavax/mail/internet/HeaderTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 2
    const-string p1, ""

    :cond_0
    iput-object p1, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 3
    iput-boolean p3, p0, Ljavax/mail/internet/HeaderTokenizer;->skipComments:Z

    .line 4
    iput-object p2, p0, Ljavax/mail/internet/HeaderTokenizer;->delimiters:Ljava/lang/String;

    const/4 p2, 0x0

    .line 5
    iput p2, p0, Ljavax/mail/internet/HeaderTokenizer;->peekPos:I

    iput p2, p0, Ljavax/mail/internet/HeaderTokenizer;->nextPos:I

    iput p2, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    iput p1, p0, Ljavax/mail/internet/HeaderTokenizer;->maxPos:I

    return-void
.end method

.method private static filterToken(Ljava/lang/String;II)Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-lt p1, p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const/16 v5, 0xa

    .line 21
    .line 22
    if-ne v4, v5, :cond_1

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    :goto_1
    const/4 v2, 0x0

    .line 27
    goto :goto_2

    .line 28
    :cond_1
    if-nez v3, :cond_4

    .line 29
    .line 30
    const/16 v2, 0x5c

    .line 31
    .line 32
    const/4 v5, 0x1

    .line 33
    if-ne v4, v2, :cond_2

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x1

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v2, 0xd

    .line 39
    .line 40
    if-ne v4, v2, :cond_3

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_4
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    const/4 v3, 0x0

    .line 53
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 54
    .line 55
    goto :goto_0
.end method

.method private getNext()Ljavax/mail/internet/HeaderTokenizer$Token;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/internet/ParseException;
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    iget v3, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 5
    .line 6
    iget v4, p0, Ljavax/mail/internet/HeaderTokenizer;->maxPos:I

    .line 7
    .line 8
    if-lt v3, v4, :cond_0

    .line 9
    .line 10
    sget-object v0, Ljavax/mail/internet/HeaderTokenizer;->EOFToken:Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-direct {p0}, Ljavax/mail/internet/HeaderTokenizer;->skipWhiteSpace()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/4 v4, -0x4

    .line 18
    if-ne v3, v4, :cond_1

    .line 19
    .line 20
    sget-object v0, Ljavax/mail/internet/HeaderTokenizer;->EOFToken:Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    iget-object v3, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 24
    .line 25
    iget v5, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 26
    .line 27
    invoke-virtual {v3, v5}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const/4 v5, 0x0

    .line 32
    :goto_0
    const/16 v6, 0xd

    .line 33
    .line 34
    const/16 v7, 0x5c

    .line 35
    .line 36
    const/16 v8, 0x28

    .line 37
    .line 38
    if-eq v3, v8, :cond_d

    .line 39
    .line 40
    const/16 v4, 0x22

    .line 41
    .line 42
    if-ne v3, v4, :cond_7

    .line 43
    .line 44
    iget v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 45
    .line 46
    add-int/2addr v0, v2

    .line 47
    iput v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 48
    .line 49
    :goto_1
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 50
    .line 51
    iget v3, p0, Ljavax/mail/internet/HeaderTokenizer;->maxPos:I

    .line 52
    .line 53
    if-ge v1, v3, :cond_6

    .line 54
    .line 55
    iget-object v3, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-ne v1, v7, :cond_2

    .line 62
    .line 63
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 64
    .line 65
    add-int/2addr v1, v2

    .line 66
    iput v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 67
    .line 68
    :goto_2
    const/4 v5, 0x1

    .line 69
    goto :goto_4

    .line 70
    :cond_2
    if-ne v1, v6, :cond_3

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    if-ne v1, v4, :cond_5

    .line 74
    .line 75
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 76
    .line 77
    add-int/2addr v2, v1

    .line 78
    iput v2, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 79
    .line 80
    if-eqz v5, :cond_4

    .line 81
    .line 82
    iget-object v2, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v2, v0, v1}, Ljavax/mail/internet/HeaderTokenizer;->filterToken(Ljava/lang/String;II)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    goto :goto_3

    .line 89
    :cond_4
    iget-object v2, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v2, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    :goto_3
    new-instance v1, Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 96
    .line 97
    const/4 v2, -0x2

    .line 98
    invoke-direct {v1, v2, v0}, Ljavax/mail/internet/HeaderTokenizer$Token;-><init>(ILjava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-object v1

    .line 102
    :cond_5
    :goto_4
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 103
    .line 104
    add-int/2addr v1, v2

    .line 105
    iput v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_6
    new-instance v0, Ljavax/mail/internet/ParseException;

    .line 109
    .line 110
    const-string v1, "Unbalanced quoted string"

    .line 111
    .line 112
    invoke-direct {v0, v1}, Ljavax/mail/internet/ParseException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw v0

    .line 116
    :cond_7
    const/16 v5, 0x20

    .line 117
    .line 118
    if-lt v3, v5, :cond_c

    .line 119
    .line 120
    const/16 v6, 0x7f

    .line 121
    .line 122
    if-ge v3, v6, :cond_c

    .line 123
    .line 124
    iget-object v7, p0, Ljavax/mail/internet/HeaderTokenizer;->delimiters:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v7, v3}, Ljava/lang/String;->indexOf(I)I

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    if-ltz v7, :cond_8

    .line 131
    .line 132
    goto :goto_7

    .line 133
    :cond_8
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 134
    .line 135
    :goto_5
    iget v3, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 136
    .line 137
    iget v7, p0, Ljavax/mail/internet/HeaderTokenizer;->maxPos:I

    .line 138
    .line 139
    if-lt v3, v7, :cond_9

    .line 140
    .line 141
    goto :goto_6

    .line 142
    :cond_9
    iget-object v7, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {v7, v3}, Ljava/lang/String;->charAt(I)C

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-lt v3, v5, :cond_b

    .line 149
    .line 150
    if-ge v3, v6, :cond_b

    .line 151
    .line 152
    if-eq v3, v8, :cond_b

    .line 153
    .line 154
    if-eq v3, v5, :cond_b

    .line 155
    .line 156
    if-eq v3, v4, :cond_b

    .line 157
    .line 158
    iget-object v7, p0, Ljavax/mail/internet/HeaderTokenizer;->delimiters:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v7, v3}, Ljava/lang/String;->indexOf(I)I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    if-ltz v3, :cond_a

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_a
    iget v3, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 168
    .line 169
    add-int/2addr v3, v2

    .line 170
    iput v3, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 171
    .line 172
    goto :goto_5

    .line 173
    :cond_b
    :goto_6
    new-instance v2, Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 174
    .line 175
    iget-object v3, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 176
    .line 177
    iget v4, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 178
    .line 179
    invoke-virtual {v3, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-direct {v2, v0, v1}, Ljavax/mail/internet/HeaderTokenizer$Token;-><init>(ILjava/lang/String;)V

    .line 184
    .line 185
    .line 186
    return-object v2

    .line 187
    :cond_c
    :goto_7
    iget v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 188
    .line 189
    add-int/2addr v0, v2

    .line 190
    iput v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 191
    .line 192
    new-array v0, v2, [C

    .line 193
    .line 194
    aput-char v3, v0, v1

    .line 195
    .line 196
    new-instance v1, Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 197
    .line 198
    new-instance v2, Ljava/lang/String;

    .line 199
    .line 200
    invoke-direct {v2, v0}, Ljava/lang/String;-><init>([C)V

    .line 201
    .line 202
    .line 203
    invoke-direct {v1, v3, v2}, Ljavax/mail/internet/HeaderTokenizer$Token;-><init>(ILjava/lang/String;)V

    .line 204
    .line 205
    .line 206
    return-object v1

    .line 207
    :cond_d
    iget v3, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 208
    .line 209
    add-int/2addr v3, v2

    .line 210
    iput v3, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 211
    .line 212
    const/4 v9, 0x1

    .line 213
    :goto_8
    if-lez v9, :cond_13

    .line 214
    .line 215
    iget v10, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 216
    .line 217
    iget v11, p0, Ljavax/mail/internet/HeaderTokenizer;->maxPos:I

    .line 218
    .line 219
    if-lt v10, v11, :cond_e

    .line 220
    .line 221
    goto :goto_b

    .line 222
    :cond_e
    iget-object v11, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 223
    .line 224
    invoke-virtual {v11, v10}, Ljava/lang/String;->charAt(I)C

    .line 225
    .line 226
    .line 227
    move-result v10

    .line 228
    if-ne v10, v7, :cond_f

    .line 229
    .line 230
    iget v5, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 231
    .line 232
    add-int/2addr v5, v2

    .line 233
    iput v5, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 234
    .line 235
    :goto_9
    const/4 v5, 0x1

    .line 236
    goto :goto_a

    .line 237
    :cond_f
    if-ne v10, v6, :cond_10

    .line 238
    .line 239
    goto :goto_9

    .line 240
    :cond_10
    if-ne v10, v8, :cond_11

    .line 241
    .line 242
    add-int/2addr v9, v2

    .line 243
    goto :goto_a

    .line 244
    :cond_11
    const/16 v11, 0x29

    .line 245
    .line 246
    if-ne v10, v11, :cond_12

    .line 247
    .line 248
    add-int/2addr v9, v0

    .line 249
    :cond_12
    :goto_a
    iget v10, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 250
    .line 251
    add-int/2addr v10, v2

    .line 252
    iput v10, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 253
    .line 254
    goto :goto_8

    .line 255
    :cond_13
    :goto_b
    if-nez v9, :cond_17

    .line 256
    .line 257
    iget-boolean v6, p0, Ljavax/mail/internet/HeaderTokenizer;->skipComments:Z

    .line 258
    .line 259
    if-nez v6, :cond_15

    .line 260
    .line 261
    if-eqz v5, :cond_14

    .line 262
    .line 263
    iget-object v0, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 264
    .line 265
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 266
    .line 267
    sub-int/2addr v1, v2

    .line 268
    invoke-static {v0, v3, v1}, Ljavax/mail/internet/HeaderTokenizer;->filterToken(Ljava/lang/String;II)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    goto :goto_c

    .line 273
    :cond_14
    iget-object v0, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 274
    .line 275
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 276
    .line 277
    sub-int/2addr v1, v2

    .line 278
    invoke-virtual {v0, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    :goto_c
    new-instance v1, Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 283
    .line 284
    const/4 v2, -0x3

    .line 285
    invoke-direct {v1, v2, v0}, Ljavax/mail/internet/HeaderTokenizer$Token;-><init>(ILjava/lang/String;)V

    .line 286
    .line 287
    .line 288
    return-object v1

    .line 289
    :cond_15
    invoke-direct {p0}, Ljavax/mail/internet/HeaderTokenizer;->skipWhiteSpace()I

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    if-ne v3, v4, :cond_16

    .line 294
    .line 295
    sget-object v0, Ljavax/mail/internet/HeaderTokenizer;->EOFToken:Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 296
    .line 297
    return-object v0

    .line 298
    :cond_16
    iget-object v3, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 299
    .line 300
    iget v6, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 301
    .line 302
    invoke-virtual {v3, v6}, Ljava/lang/String;->charAt(I)C

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    goto/16 :goto_0

    .line 307
    .line 308
    :cond_17
    new-instance v0, Ljavax/mail/internet/ParseException;

    .line 309
    .line 310
    const-string v1, "Unbalanced comments"

    .line 311
    .line 312
    invoke-direct {v0, v1}, Ljavax/mail/internet/ParseException;-><init>(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    throw v0
.end method

.method private skipWhiteSpace()I
    .locals 2

    .line 1
    :goto_0
    iget v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 2
    .line 3
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->maxPos:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, -0x4

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v1, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v1, 0x20

    .line 16
    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    const/16 v1, 0x9

    .line 20
    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    const/16 v1, 0xd

    .line 24
    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    const/16 v1, 0xa

    .line 28
    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    iget v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 32
    .line 33
    return v0

    .line 34
    :cond_1
    iget v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 35
    .line 36
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    iput v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 39
    .line 40
    goto :goto_0
.end method


# virtual methods
.method public getRemainder()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Ljavax/mail/internet/HeaderTokenizer;->string:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->nextPos:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public next()Ljavax/mail/internet/HeaderTokenizer$Token;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/internet/ParseException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ljavax/mail/internet/HeaderTokenizer;->nextPos:I

    .line 2
    .line 3
    iput v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljavax/mail/internet/HeaderTokenizer;->getNext()Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 10
    .line 11
    iput v1, p0, Ljavax/mail/internet/HeaderTokenizer;->peekPos:I

    .line 12
    .line 13
    iput v1, p0, Ljavax/mail/internet/HeaderTokenizer;->nextPos:I

    .line 14
    .line 15
    return-object v0
.end method

.method public peek()Ljavax/mail/internet/HeaderTokenizer$Token;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/internet/ParseException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ljavax/mail/internet/HeaderTokenizer;->peekPos:I

    .line 2
    .line 3
    iput v0, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljavax/mail/internet/HeaderTokenizer;->getNext()Ljavax/mail/internet/HeaderTokenizer$Token;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Ljavax/mail/internet/HeaderTokenizer;->currentPos:I

    .line 10
    .line 11
    iput v1, p0, Ljavax/mail/internet/HeaderTokenizer;->peekPos:I

    .line 12
    .line 13
    return-object v0
.end method
