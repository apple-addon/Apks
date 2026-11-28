.class Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Lexer"
.end annotation


# static fields
.field public static final TOKEN_AND_OR:I = 0x3

.field public static final TOKEN_CLOSE_PAREN:I = 0x2

.field public static final TOKEN_COLUMN:I = 0x4

.field public static final TOKEN_COMPARE:I = 0x5

.field public static final TOKEN_END:I = 0x9

.field public static final TOKEN_IS:I = 0x7

.field public static final TOKEN_NULL:I = 0x8

.field public static final TOKEN_OPEN_PAREN:I = 0x1

.field public static final TOKEN_START:I = 0x0

.field public static final TOKEN_VALUE:I = 0x6


# instance fields
.field private final mAllowedColumns:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mChars:[C

.field private mCurrentToken:I

.field private mOffset:I

.field private final mSelection:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Set;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mSelection:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mAllowedColumns:Ljava/util/Set;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    new-array p2, p2, [C

    .line 18
    .line 19
    iput-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mChars:[C

    .line 20
    .line 21
    array-length v1, p2

    .line 22
    invoke-virtual {p1, v0, v1, p2, v0}, Ljava/lang/String;->getChars(II[CI)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->advance()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private static final isIdentifierChar(C)Z
    .locals 1

    const/16 v0, 0x5f

    if-eq p0, v0, :cond_3

    const/16 v0, 0x41

    if-lt p0, v0, :cond_0

    const/16 v0, 0x5a

    if-le p0, v0, :cond_3

    :cond_0
    const/16 v0, 0x61

    if-lt p0, v0, :cond_1

    const/16 v0, 0x7a

    if-le p0, v0, :cond_3

    :cond_1
    const/16 v0, 0x30

    if-lt p0, v0, :cond_2

    const/16 v0, 0x39

    if-gt p0, v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 p0, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method private static final isIdentifierStart(C)Z
    .locals 1

    const/16 v0, 0x5f

    if-eq p0, v0, :cond_2

    const/16 v0, 0x41

    if-lt p0, v0, :cond_0

    const/16 v0, 0x5a

    if-le p0, v0, :cond_2

    :cond_0
    const/16 v0, 0x61

    if-lt p0, v0, :cond_1

    const/16 v0, 0x7a

    if-gt p0, v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method


# virtual methods
.method public advance()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mChars:[C

    .line 2
    .line 3
    :goto_0
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 4
    .line 5
    array-length v2, v0

    .line 6
    if-ge v1, v2, :cond_0

    .line 7
    .line 8
    aget-char v2, v0, v1

    .line 9
    .line 10
    const/16 v3, 0x20

    .line 11
    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    array-length v2, v0

    .line 20
    if-ne v1, v2, :cond_1

    .line 21
    .line 22
    const/16 v0, 0x9

    .line 23
    .line 24
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    aget-char v2, v0, v1

    .line 28
    .line 29
    const/16 v3, 0x28

    .line 30
    .line 31
    const/4 v4, 0x1

    .line 32
    if-ne v2, v3, :cond_2

    .line 33
    .line 34
    add-int/2addr v1, v4

    .line 35
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 36
    .line 37
    iput v4, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    const/16 v3, 0x29

    .line 41
    .line 42
    const/4 v5, 0x2

    .line 43
    if-ne v2, v3, :cond_3

    .line 44
    .line 45
    add-int/2addr v1, v4

    .line 46
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 47
    .line 48
    iput v5, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    const/16 v3, 0x3f

    .line 52
    .line 53
    const/4 v6, 0x6

    .line 54
    if-ne v2, v3, :cond_4

    .line 55
    .line 56
    add-int/2addr v1, v4

    .line 57
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 58
    .line 59
    iput v6, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 60
    .line 61
    return-void

    .line 62
    :cond_4
    const/4 v3, 0x5

    .line 63
    const/16 v7, 0x3d

    .line 64
    .line 65
    if-ne v2, v7, :cond_6

    .line 66
    .line 67
    add-int/lit8 v2, v1, 0x1

    .line 68
    .line 69
    iput v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 70
    .line 71
    iput v3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 72
    .line 73
    array-length v3, v0

    .line 74
    if-ge v2, v3, :cond_5

    .line 75
    .line 76
    aget-char v0, v0, v2

    .line 77
    .line 78
    if-ne v0, v7, :cond_5

    .line 79
    .line 80
    add-int/2addr v1, v5

    .line 81
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 82
    .line 83
    :cond_5
    return-void

    .line 84
    :cond_6
    const/16 v8, 0x3e

    .line 85
    .line 86
    if-ne v2, v8, :cond_8

    .line 87
    .line 88
    add-int/lit8 v2, v1, 0x1

    .line 89
    .line 90
    iput v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 91
    .line 92
    iput v3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 93
    .line 94
    array-length v3, v0

    .line 95
    if-ge v2, v3, :cond_7

    .line 96
    .line 97
    aget-char v0, v0, v2

    .line 98
    .line 99
    if-ne v0, v7, :cond_7

    .line 100
    .line 101
    add-int/2addr v1, v5

    .line 102
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 103
    .line 104
    :cond_7
    return-void

    .line 105
    :cond_8
    const/16 v9, 0x3c

    .line 106
    .line 107
    if-ne v2, v9, :cond_b

    .line 108
    .line 109
    add-int/lit8 v2, v1, 0x1

    .line 110
    .line 111
    iput v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 112
    .line 113
    iput v3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 114
    .line 115
    array-length v3, v0

    .line 116
    if-ge v2, v3, :cond_a

    .line 117
    .line 118
    aget-char v0, v0, v2

    .line 119
    .line 120
    if-eq v0, v7, :cond_9

    .line 121
    .line 122
    if-ne v0, v8, :cond_a

    .line 123
    .line 124
    :cond_9
    add-int/2addr v1, v5

    .line 125
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 126
    .line 127
    :cond_a
    return-void

    .line 128
    :cond_b
    const/16 v8, 0x21

    .line 129
    .line 130
    if-ne v2, v8, :cond_d

    .line 131
    .line 132
    add-int/lit8 v2, v1, 0x1

    .line 133
    .line 134
    iput v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 135
    .line 136
    iput v3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 137
    .line 138
    array-length v3, v0

    .line 139
    if-ge v2, v3, :cond_c

    .line 140
    .line 141
    aget-char v0, v0, v2

    .line 142
    .line 143
    if-ne v0, v7, :cond_c

    .line 144
    .line 145
    add-int/2addr v1, v5

    .line 146
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 147
    .line 148
    return-void

    .line 149
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 150
    .line 151
    const-string v1, "Unexpected character after !"

    .line 152
    .line 153
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw v0

    .line 157
    :cond_d
    invoke-static {v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->isIdentifierStart(C)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_14

    .line 162
    .line 163
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 164
    .line 165
    add-int/lit8 v2, v1, 0x1

    .line 166
    .line 167
    iput v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 168
    .line 169
    :goto_1
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 170
    .line 171
    array-length v3, v0

    .line 172
    if-ge v2, v3, :cond_e

    .line 173
    .line 174
    aget-char v2, v0, v2

    .line 175
    .line 176
    invoke-static {v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->isIdentifierChar(C)Z

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    if-eqz v2, :cond_e

    .line 181
    .line 182
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 183
    .line 184
    add-int/2addr v2, v4

    .line 185
    iput v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_e
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mSelection:Ljava/lang/String;

    .line 189
    .line 190
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 191
    .line 192
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 197
    .line 198
    sub-int/2addr v2, v1

    .line 199
    const/4 v1, 0x4

    .line 200
    if-gt v2, v1, :cond_12

    .line 201
    .line 202
    const-string v2, "IS"

    .line 203
    .line 204
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_f

    .line 209
    .line 210
    const/4 v0, 0x7

    .line 211
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 212
    .line 213
    return-void

    .line 214
    :cond_f
    const-string v2, "OR"

    .line 215
    .line 216
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-nez v2, :cond_11

    .line 221
    .line 222
    const-string v2, "AND"

    .line 223
    .line 224
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    if-eqz v2, :cond_10

    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_10
    const-string v2, "NULL"

    .line 232
    .line 233
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    if-eqz v2, :cond_12

    .line 238
    .line 239
    const/16 v0, 0x8

    .line 240
    .line 241
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 242
    .line 243
    return-void

    .line 244
    :cond_11
    :goto_2
    const/4 v0, 0x3

    .line 245
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 246
    .line 247
    return-void

    .line 248
    :cond_12
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mAllowedColumns:Ljava/util/Set;

    .line 249
    .line 250
    invoke-interface {v2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_13

    .line 255
    .line 256
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 257
    .line 258
    return-void

    .line 259
    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 260
    .line 261
    const-string v1, "unrecognized column or keyword"

    .line 262
    .line 263
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    throw v0

    .line 267
    :cond_14
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 268
    .line 269
    aget-char v2, v0, v1

    .line 270
    .line 271
    const/16 v3, 0x27

    .line 272
    .line 273
    if-ne v2, v3, :cond_18

    .line 274
    .line 275
    add-int/2addr v1, v4

    .line 276
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 277
    .line 278
    :goto_3
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 279
    .line 280
    array-length v2, v0

    .line 281
    if-ge v1, v2, :cond_16

    .line 282
    .line 283
    aget-char v2, v0, v1

    .line 284
    .line 285
    if-ne v2, v3, :cond_15

    .line 286
    .line 287
    add-int/lit8 v2, v1, 0x1

    .line 288
    .line 289
    array-length v5, v0

    .line 290
    if-ge v2, v5, :cond_16

    .line 291
    .line 292
    add-int/lit8 v2, v1, 0x1

    .line 293
    .line 294
    aget-char v2, v0, v2

    .line 295
    .line 296
    if-ne v2, v3, :cond_16

    .line 297
    .line 298
    add-int/lit8 v1, v1, 0x1

    .line 299
    .line 300
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 301
    .line 302
    :cond_15
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 303
    .line 304
    add-int/2addr v1, v4

    .line 305
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 306
    .line 307
    goto :goto_3

    .line 308
    :cond_16
    array-length v0, v0

    .line 309
    if-eq v1, v0, :cond_17

    .line 310
    .line 311
    add-int/2addr v1, v4

    .line 312
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 313
    .line 314
    iput v6, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 315
    .line 316
    return-void

    .line 317
    :cond_17
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 318
    .line 319
    const-string v1, "unterminated string"

    .line 320
    .line 321
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    throw v0

    .line 325
    :cond_18
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 326
    .line 327
    new-instance v2, Ljava/lang/StringBuilder;

    .line 328
    .line 329
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 330
    .line 331
    .line 332
    const-string v3, "illegal character: "

    .line 333
    .line 334
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    iget v3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mOffset:I

    .line 338
    .line 339
    aget-char v0, v0, v3

    .line 340
    .line 341
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    throw v1
.end method

.method public currentToken()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$Lexer;->mCurrentToken:I

    .line 2
    .line 3
    return v0
.end method
