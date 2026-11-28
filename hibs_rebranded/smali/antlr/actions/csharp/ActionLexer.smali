.class public Lantlr/actions/csharp/ActionLexer;
.super Lantlr/CharScanner;
.source "SourceFile"

# interfaces
.implements Lantlr/actions/csharp/ActionLexerTokenTypes;
.implements Lantlr/TokenStream;


# static fields
.field public static final _tokenSet_0:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_1:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_10:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_11:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_12:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_13:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_14:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_15:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_16:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_17:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_18:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_19:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_2:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_20:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_21:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_22:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_23:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_24:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_25:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_26:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_3:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_4:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_5:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_6:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_7:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_8:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_9:Lantlr/collections/impl/BitSet;


# instance fields
.field private antlrTool:Lantlr/Tool;

.field protected currentRule:Lantlr/RuleBlock;

.field protected generator:Lantlr/CodeGenerator;

.field protected lineOffset:I

.field transInfo:Lantlr/ActionTransInfo;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_0()[J

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 11
    .line 12
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 13
    .line 14
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_1()[J

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 22
    .line 23
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 24
    .line 25
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_2()[J

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 33
    .line 34
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 35
    .line 36
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_3()[J

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 44
    .line 45
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 46
    .line 47
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_4()[J

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 52
    .line 53
    .line 54
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 55
    .line 56
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 57
    .line 58
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_5()[J

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 66
    .line 67
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 68
    .line 69
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_6()[J

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 74
    .line 75
    .line 76
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 77
    .line 78
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 79
    .line 80
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_7()[J

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 85
    .line 86
    .line 87
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_7:Lantlr/collections/impl/BitSet;

    .line 88
    .line 89
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 90
    .line 91
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_8()[J

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 96
    .line 97
    .line 98
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_8:Lantlr/collections/impl/BitSet;

    .line 99
    .line 100
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 101
    .line 102
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_9()[J

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 107
    .line 108
    .line 109
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_9:Lantlr/collections/impl/BitSet;

    .line 110
    .line 111
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 112
    .line 113
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_10()[J

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 118
    .line 119
    .line 120
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_10:Lantlr/collections/impl/BitSet;

    .line 121
    .line 122
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 123
    .line 124
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_11()[J

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 129
    .line 130
    .line 131
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_11:Lantlr/collections/impl/BitSet;

    .line 132
    .line 133
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 134
    .line 135
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_12()[J

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 140
    .line 141
    .line 142
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_12:Lantlr/collections/impl/BitSet;

    .line 143
    .line 144
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 145
    .line 146
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_13()[J

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 151
    .line 152
    .line 153
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_13:Lantlr/collections/impl/BitSet;

    .line 154
    .line 155
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 156
    .line 157
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_14()[J

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 162
    .line 163
    .line 164
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_14:Lantlr/collections/impl/BitSet;

    .line 165
    .line 166
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 167
    .line 168
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_15()[J

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 173
    .line 174
    .line 175
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_15:Lantlr/collections/impl/BitSet;

    .line 176
    .line 177
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 178
    .line 179
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_16()[J

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 184
    .line 185
    .line 186
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_16:Lantlr/collections/impl/BitSet;

    .line 187
    .line 188
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 189
    .line 190
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_17()[J

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 195
    .line 196
    .line 197
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_17:Lantlr/collections/impl/BitSet;

    .line 198
    .line 199
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 200
    .line 201
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_18()[J

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 206
    .line 207
    .line 208
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_18:Lantlr/collections/impl/BitSet;

    .line 209
    .line 210
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 211
    .line 212
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_19()[J

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 217
    .line 218
    .line 219
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_19:Lantlr/collections/impl/BitSet;

    .line 220
    .line 221
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 222
    .line 223
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_20()[J

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 228
    .line 229
    .line 230
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_20:Lantlr/collections/impl/BitSet;

    .line 231
    .line 232
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 233
    .line 234
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_21()[J

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 239
    .line 240
    .line 241
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_21:Lantlr/collections/impl/BitSet;

    .line 242
    .line 243
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 244
    .line 245
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_22()[J

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 250
    .line 251
    .line 252
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_22:Lantlr/collections/impl/BitSet;

    .line 253
    .line 254
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 255
    .line 256
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_23()[J

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 261
    .line 262
    .line 263
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_23:Lantlr/collections/impl/BitSet;

    .line 264
    .line 265
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 266
    .line 267
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_24()[J

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 272
    .line 273
    .line 274
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_24:Lantlr/collections/impl/BitSet;

    .line 275
    .line 276
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 277
    .line 278
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_25()[J

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 283
    .line 284
    .line 285
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_25:Lantlr/collections/impl/BitSet;

    .line 286
    .line 287
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 288
    .line 289
    invoke-static {}, Lantlr/actions/csharp/ActionLexer;->mk_tokenSet_26()[J

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 294
    .line 295
    .line 296
    sput-object v0, Lantlr/actions/csharp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

    .line 297
    .line 298
    return-void
.end method

.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 1

    .line 7
    new-instance v0, Lantlr/LexerSharedInputState;

    invoke-direct {v0, p1}, Lantlr/LexerSharedInputState;-><init>(Lantlr/InputBuffer;)V

    invoke-direct {p0, v0}, Lantlr/actions/csharp/ActionLexer;-><init>(Lantlr/LexerSharedInputState;)V

    return-void
.end method

.method public constructor <init>(Lantlr/LexerSharedInputState;)V
    .locals 0

    .line 8
    invoke-direct {p0, p1}, Lantlr/CharScanner;-><init>(Lantlr/LexerSharedInputState;)V

    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lantlr/actions/csharp/ActionLexer;->lineOffset:I

    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lantlr/CharScanner;->caseSensitiveLiterals:Z

    .line 11
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->setCaseSensitive(Z)V

    .line 12
    new-instance p1, Ljava/util/Hashtable;

    invoke-direct {p1}, Ljava/util/Hashtable;-><init>()V

    iput-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 1

    .line 5
    new-instance v0, Lantlr/ByteBuffer;

    invoke-direct {v0, p1}, Lantlr/ByteBuffer;-><init>(Ljava/io/InputStream;)V

    invoke-direct {p0, v0}, Lantlr/actions/csharp/ActionLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/Reader;)V
    .locals 1

    .line 6
    new-instance v0, Lantlr/CharBuffer;

    invoke-direct {v0, p1}, Lantlr/CharBuffer;-><init>(Ljava/io/Reader;)V

    invoke-direct {p0, v0}, Lantlr/actions/csharp/ActionLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lantlr/RuleBlock;Lantlr/CodeGenerator;Lantlr/ActionTransInfo;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/io/StringReader;

    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lantlr/actions/csharp/ActionLexer;-><init>(Ljava/io/Reader;)V

    .line 2
    iput-object p2, p0, Lantlr/actions/csharp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 3
    iput-object p3, p0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 4
    iput-object p4, p0, Lantlr/actions/csharp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    return-void
.end method

.method private static final mk_tokenSet_0()[J
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [J

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-wide v2, -0x1800000008L

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    aput-wide v2, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    :goto_0
    const/4 v2, 0x3

    .line 15
    if-le v1, v2, :cond_0

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    const-wide/16 v2, -0x1

    .line 19
    .line 20
    aput-wide v2, v0, v1

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0
.end method

.method private static final mk_tokenSet_1()[J
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [J

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-wide v2, -0x840000000008L

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    aput-wide v2, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    :goto_0
    const/4 v2, 0x3

    .line 15
    if-le v1, v2, :cond_0

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    const-wide/16 v2, -0x1

    .line 19
    .line 20
    aput-wide v2, v0, v1

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0
.end method

.method private static final mk_tokenSet_10()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ff010d00002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffe8ffffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_11()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ff089400000000L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffe87fffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_12()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ff1a9500002600L    # 1.99479437137812E-289

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffea7fffffeL    # 3.7857645700037357E-270

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_13()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    const-wide v2, 0x7fffffe87fffffeL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    return-object v0
.end method

.method private static final mk_tokenSet_14()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x2000ff0100002600L    # 1.58453465115535E-154

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide/32 v2, 0x28000000

    .line 14
    .line 15
    .line 16
    aput-wide v2, v0, v1

    .line 17
    .line 18
    return-object v0
.end method

.method private static final mk_tokenSet_15()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ff038d00002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffe8ffffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_16()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x2000be0100002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide/32 v2, 0x20000000

    .line 14
    .line 15
    .line 16
    aput-wide v2, v0, v1

    .line 17
    .line 18
    return-object v0
.end method

.method private static final mk_tokenSet_17()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x2000000100002600L    # 1.491669568808863E-154

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    return-object v0
.end method

.method private static final mk_tokenSet_18()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0xbe0100002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide/32 v2, 0x20000000

    .line 14
    .line 15
    .line 16
    aput-wide v2, v0, v1

    .line 17
    .line 18
    return-object v0
.end method

.method private static final mk_tokenSet_19()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x10c00000000L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffe8ffffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_2()[J
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [J

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-wide v2, -0x809c00002408L

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    aput-wide v2, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    :goto_0
    const/4 v2, 0x3

    .line 15
    if-le v1, v2, :cond_0

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    const-wide/16 v2, -0x1

    .line 19
    .line 20
    aput-wide v2, v0, v1

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0
.end method

.method private static final mk_tokenSet_20()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0xac0100002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    return-object v0
.end method

.method private static final mk_tokenSet_21()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ffad8d00002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffe8ffffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_22()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ff7b9500002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffeaffffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_23()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ff0a9500002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffe87fffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_24()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ff089500002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffe87fffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_25()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3fffe9500002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffea7fffffeL    # 3.7857645700037357E-270

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_26()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ffbe9500002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffea7fffffeL    # 3.7857645700037357E-270

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_3()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x100002600L    # 2.122000597E-314

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffe87fffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_4()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x100002600L    # 2.122000597E-314

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    return-object v0
.end method

.method private static final mk_tokenSet_5()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x10100002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    return-object v0
.end method

.method private static final mk_tokenSet_6()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3ff099500002600L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    aput-wide v2, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const-wide v2, 0x7fffffe87fffffeL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    aput-wide v2, v0, v1

    .line 19
    .line 20
    return-object v0
.end method

.method private static final mk_tokenSet_7()[J
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [J

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-wide v2, -0x400000008L

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    aput-wide v2, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const-wide/32 v2, -0x10000001

    .line 15
    .line 16
    .line 17
    aput-wide v2, v0, v1

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    :goto_0
    const/4 v2, 0x3

    .line 21
    if-le v1, v2, :cond_0

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    const-wide/16 v2, -0x1

    .line 25
    .line 26
    aput-wide v2, v0, v1

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0
.end method

.method private static final mk_tokenSet_8()[J
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [J

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-wide v2, -0x8000000008L

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    aput-wide v2, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const-wide/32 v2, -0x10000001

    .line 15
    .line 16
    .line 17
    aput-wide v2, v0, v1

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    :goto_0
    const/4 v2, 0x3

    .line 21
    if-le v1, v2, :cond_0

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    const-wide/16 v2, -0x1

    .line 25
    .line 26
    aput-wide v2, v0, v1

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0
.end method

.method private static final mk_tokenSet_9()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/high16 v2, 0x3ff000000000000L

    .line 6
    .line 7
    aput-wide v2, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const-wide v2, 0x7fffffe87fffffeL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    aput-wide v2, v0, v1

    .line 16
    .line 17
    return-object v0
.end method


# virtual methods
.method public final mACTION(Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    const/4 v3, 0x1

    .line 10
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/16 v5, 0x23

    .line 15
    .line 16
    if-eq v4, v5, :cond_4

    .line 17
    .line 18
    const/16 v5, 0x24

    .line 19
    .line 20
    if-eq v4, v5, :cond_3

    .line 21
    .line 22
    sget-object v4, Lantlr/actions/csharp/ActionLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 23
    .line 24
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    invoke-virtual {v4, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mSTUFF(Z)V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_0
    if-lt v2, v3, :cond_2

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    const/4 p1, 0x4

    .line 43
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v1, Ljava/lang/String;

    .line 48
    .line 49
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 50
    .line 51
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 56
    .line 57
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    sub-int/2addr v3, v0

    .line 62
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    const/4 p1, 0x0

    .line 70
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 74
    .line 75
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 92
    .line 93
    .line 94
    throw p1

    .line 95
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ITEM(Z)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mAST_ITEM(Z)V

    .line 100
    .line 101
    .line 102
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 103
    .line 104
    goto :goto_0
.end method

.method public final mARG(Z)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 4
    .line 5
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/16 v4, 0x22

    .line 15
    .line 16
    const/16 v5, 0x27

    .line 17
    .line 18
    const/16 v6, 0xff

    .line 19
    .line 20
    const/4 v7, 0x2

    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v9, 0x3

    .line 23
    if-eq v3, v5, :cond_2

    .line 24
    .line 25
    packed-switch v3, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_19:Lantlr/collections/impl/BitSet;

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 31
    .line 32
    .line 33
    move-result v10

    .line 34
    invoke-virtual {v3, v10}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-lt v3, v9, :cond_0

    .line 45
    .line 46
    invoke-virtual {v0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-gt v3, v6, :cond_0

    .line 51
    .line 52
    invoke-virtual {v0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-lt v3, v9, :cond_0

    .line 57
    .line 58
    invoke-virtual {v0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-gt v3, v6, :cond_0

    .line 63
    .line 64
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mTREE_ELEMENT(Z)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-ne v3, v4, :cond_1

    .line 73
    .line 74
    invoke-virtual {v0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-lt v3, v9, :cond_1

    .line 79
    .line 80
    invoke-virtual {v0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-gt v3, v6, :cond_1

    .line 85
    .line 86
    invoke-virtual {v0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-lt v3, v9, :cond_1

    .line 91
    .line 92
    invoke-virtual {v0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-gt v3, v6, :cond_1

    .line 97
    .line 98
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mSTRING(Z)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_1
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 103
    .line 104
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 121
    .line 122
    .line 123
    throw v1

    .line 124
    :pswitch_0
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mINT_OR_FLOAT(Z)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_2
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mCHAR(Z)V

    .line 129
    .line 130
    .line 131
    :goto_0
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_20:Lantlr/collections/impl/BitSet;

    .line 132
    .line 133
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    invoke-virtual {v3, v10}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_c

    .line 142
    .line 143
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_21:Lantlr/collections/impl/BitSet;

    .line 144
    .line 145
    invoke-virtual {v0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 146
    .line 147
    .line 148
    move-result v10

    .line 149
    invoke-virtual {v3, v10}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-eqz v3, :cond_c

    .line 154
    .line 155
    invoke-virtual {v0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-lt v3, v9, :cond_c

    .line 160
    .line 161
    invoke-virtual {v0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    if-gt v3, v6, :cond_c

    .line 166
    .line 167
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    const/16 v10, 0x20

    .line 172
    .line 173
    const/16 v11, 0xd

    .line 174
    .line 175
    const/16 v12, 0xa

    .line 176
    .line 177
    const/16 v13, 0x9

    .line 178
    .line 179
    const/16 v14, 0x2b

    .line 180
    .line 181
    const/16 v15, 0x2a

    .line 182
    .line 183
    const/16 v6, 0x2f

    .line 184
    .line 185
    const/16 v7, 0x2d

    .line 186
    .line 187
    if-eq v3, v13, :cond_4

    .line 188
    .line 189
    if-eq v3, v12, :cond_4

    .line 190
    .line 191
    if-eq v3, v11, :cond_4

    .line 192
    .line 193
    if-eq v3, v10, :cond_4

    .line 194
    .line 195
    if-eq v3, v7, :cond_5

    .line 196
    .line 197
    if-eq v3, v6, :cond_5

    .line 198
    .line 199
    if-eq v3, v15, :cond_5

    .line 200
    .line 201
    if-ne v3, v14, :cond_3

    .line 202
    .line 203
    goto :goto_1

    .line 204
    :cond_3
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 205
    .line 206
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 223
    .line 224
    .line 225
    throw v1

    .line 226
    :cond_4
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 227
    .line 228
    .line 229
    :cond_5
    :goto_1
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-eq v3, v15, :cond_9

    .line 234
    .line 235
    if-eq v3, v14, :cond_8

    .line 236
    .line 237
    if-eq v3, v7, :cond_7

    .line 238
    .line 239
    if-ne v3, v6, :cond_6

    .line 240
    .line 241
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->match(C)V

    .line 242
    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_6
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 246
    .line 247
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 264
    .line 265
    .line 266
    throw v1

    .line 267
    :cond_7
    invoke-virtual {v0, v7}, Lantlr/CharScanner;->match(C)V

    .line 268
    .line 269
    .line 270
    goto :goto_2

    .line 271
    :cond_8
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->match(C)V

    .line 272
    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_9
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->match(C)V

    .line 276
    .line 277
    .line 278
    :goto_2
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    if-eq v3, v13, :cond_a

    .line 283
    .line 284
    if-eq v3, v12, :cond_a

    .line 285
    .line 286
    if-eq v3, v11, :cond_a

    .line 287
    .line 288
    if-eq v3, v10, :cond_a

    .line 289
    .line 290
    const/16 v6, 0x5f

    .line 291
    .line 292
    if-eq v3, v6, :cond_b

    .line 293
    .line 294
    if-eq v3, v4, :cond_b

    .line 295
    .line 296
    const/16 v6, 0x23

    .line 297
    .line 298
    if-eq v3, v6, :cond_b

    .line 299
    .line 300
    if-eq v3, v5, :cond_b

    .line 301
    .line 302
    const/16 v6, 0x28

    .line 303
    .line 304
    if-eq v3, v6, :cond_b

    .line 305
    .line 306
    packed-switch v3, :pswitch_data_1

    .line 307
    .line 308
    .line 309
    packed-switch v3, :pswitch_data_2

    .line 310
    .line 311
    .line 312
    packed-switch v3, :pswitch_data_3

    .line 313
    .line 314
    .line 315
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 316
    .line 317
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 326
    .line 327
    .line 328
    move-result v4

    .line 329
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 330
    .line 331
    .line 332
    move-result v5

    .line 333
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 334
    .line 335
    .line 336
    throw v1

    .line 337
    :cond_a
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 338
    .line 339
    .line 340
    :cond_b
    :pswitch_1
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mARG(Z)V

    .line 341
    .line 342
    .line 343
    const/16 v6, 0xff

    .line 344
    .line 345
    const/4 v7, 0x2

    .line 346
    goto/16 :goto_0

    .line 347
    .line 348
    :cond_c
    if-eqz p1, :cond_d

    .line 349
    .line 350
    const/16 v2, 0x10

    .line 351
    .line 352
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    new-instance v3, Ljava/lang/String;

    .line 357
    .line 358
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 359
    .line 360
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 365
    .line 366
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 367
    .line 368
    .line 369
    move-result v5

    .line 370
    sub-int/2addr v5, v1

    .line 371
    invoke-direct {v3, v4, v1, v5}, Ljava/lang/String;-><init>([CII)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v2, v3}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    goto :goto_3

    .line 378
    :cond_d
    const/4 v2, 0x0

    .line 379
    :goto_3
    iput-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 380
    .line 381
    return-void

    .line 382
    nop

    .line 383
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

    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    :pswitch_data_1
    .packed-switch 0x30
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    :pswitch_data_2
    .packed-switch 0x41
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    :pswitch_data_3
    .packed-switch 0x61
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public final mAST_CONSTRUCTOR(Z)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 4
    .line 5
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 10
    .line 11
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/16 v3, 0x5b

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 18
    .line 19
    .line 20
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 21
    .line 22
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    const/16 v4, 0x23

    .line 31
    .line 32
    const/16 v5, 0x22

    .line 33
    .line 34
    const/16 v6, 0x5f

    .line 35
    .line 36
    const/16 v7, 0x28

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    const/16 v9, 0x20

    .line 40
    .line 41
    const/16 v10, 0xd

    .line 42
    .line 43
    const/16 v11, 0x9

    .line 44
    .line 45
    const/16 v12, 0xa

    .line 46
    .line 47
    if-eq v3, v11, :cond_0

    .line 48
    .line 49
    if-eq v3, v12, :cond_0

    .line 50
    .line 51
    if-eq v3, v10, :cond_0

    .line 52
    .line 53
    if-eq v3, v9, :cond_0

    .line 54
    .line 55
    if-eq v3, v7, :cond_1

    .line 56
    .line 57
    if-eq v3, v6, :cond_1

    .line 58
    .line 59
    if-eq v3, v5, :cond_1

    .line 60
    .line 61
    if-eq v3, v4, :cond_1

    .line 62
    .line 63
    packed-switch v3, :pswitch_data_0

    .line 64
    .line 65
    .line 66
    packed-switch v3, :pswitch_data_1

    .line 67
    .line 68
    .line 69
    packed-switch v3, :pswitch_data_2

    .line 70
    .line 71
    .line 72
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 91
    .line 92
    .line 93
    throw v1

    .line 94
    :cond_0
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 95
    .line 96
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 101
    .line 102
    .line 103
    iget-object v13, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 104
    .line 105
    invoke-virtual {v13, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 106
    .line 107
    .line 108
    :cond_1
    :pswitch_0
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 109
    .line 110
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mAST_CTOR_ELEMENT(Z)V

    .line 115
    .line 116
    .line 117
    iget-object v13, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 118
    .line 119
    invoke-virtual {v13, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 120
    .line 121
    .line 122
    iget-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 123
    .line 124
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 125
    .line 126
    .line 127
    move-result v13

    .line 128
    const/16 v14, 0x5d

    .line 129
    .line 130
    const/16 v15, 0x2c

    .line 131
    .line 132
    if-eq v13, v11, :cond_3

    .line 133
    .line 134
    if-eq v13, v12, :cond_3

    .line 135
    .line 136
    if-eq v13, v10, :cond_3

    .line 137
    .line 138
    if-eq v13, v9, :cond_3

    .line 139
    .line 140
    if-eq v13, v15, :cond_4

    .line 141
    .line 142
    if-ne v13, v14, :cond_2

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_2
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 146
    .line 147
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 164
    .line 165
    .line 166
    throw v1

    .line 167
    :cond_3
    iget-object v13, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 168
    .line 169
    invoke-virtual {v13}, Lantlr/ANTLRStringBuffer;->length()I

    .line 170
    .line 171
    .line 172
    move-result v13

    .line 173
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 174
    .line 175
    .line 176
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 177
    .line 178
    invoke-virtual {v14, v13}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 179
    .line 180
    .line 181
    :cond_4
    :goto_0
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 182
    .line 183
    .line 184
    move-result v13

    .line 185
    if-ne v13, v15, :cond_9

    .line 186
    .line 187
    sget-object v13, Lantlr/actions/csharp/ActionLexer;->_tokenSet_10:Lantlr/collections/impl/BitSet;

    .line 188
    .line 189
    const/4 v14, 0x2

    .line 190
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->LA(I)C

    .line 191
    .line 192
    .line 193
    move-result v14

    .line 194
    invoke-virtual {v13, v14}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 195
    .line 196
    .line 197
    move-result v13

    .line 198
    if-eqz v13, :cond_9

    .line 199
    .line 200
    const/4 v13, 0x3

    .line 201
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 202
    .line 203
    .line 204
    move-result v14

    .line 205
    if-lt v14, v13, :cond_9

    .line 206
    .line 207
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 208
    .line 209
    .line 210
    move-result v13

    .line 211
    const/16 v14, 0xff

    .line 212
    .line 213
    if-gt v13, v14, :cond_9

    .line 214
    .line 215
    iget-object v13, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 216
    .line 217
    invoke-virtual {v13}, Lantlr/ANTLRStringBuffer;->length()I

    .line 218
    .line 219
    .line 220
    move-result v13

    .line 221
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->match(C)V

    .line 222
    .line 223
    .line 224
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 225
    .line 226
    invoke-virtual {v14, v13}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 230
    .line 231
    .line 232
    move-result v13

    .line 233
    if-eq v13, v11, :cond_5

    .line 234
    .line 235
    if-eq v13, v12, :cond_5

    .line 236
    .line 237
    if-eq v13, v10, :cond_5

    .line 238
    .line 239
    if-eq v13, v9, :cond_5

    .line 240
    .line 241
    if-eq v13, v7, :cond_6

    .line 242
    .line 243
    if-eq v13, v6, :cond_6

    .line 244
    .line 245
    if-eq v13, v5, :cond_6

    .line 246
    .line 247
    if-eq v13, v4, :cond_6

    .line 248
    .line 249
    packed-switch v13, :pswitch_data_3

    .line 250
    .line 251
    .line 252
    packed-switch v13, :pswitch_data_4

    .line 253
    .line 254
    .line 255
    packed-switch v13, :pswitch_data_5

    .line 256
    .line 257
    .line 258
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 259
    .line 260
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 277
    .line 278
    .line 279
    throw v1

    .line 280
    :cond_5
    iget-object v13, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 281
    .line 282
    invoke-virtual {v13}, Lantlr/ANTLRStringBuffer;->length()I

    .line 283
    .line 284
    .line 285
    move-result v13

    .line 286
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 287
    .line 288
    .line 289
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 290
    .line 291
    invoke-virtual {v14, v13}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 292
    .line 293
    .line 294
    :cond_6
    :pswitch_1
    iget-object v13, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 295
    .line 296
    invoke-virtual {v13}, Lantlr/ANTLRStringBuffer;->length()I

    .line 297
    .line 298
    .line 299
    move-result v13

    .line 300
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mAST_CTOR_ELEMENT(Z)V

    .line 301
    .line 302
    .line 303
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 304
    .line 305
    invoke-virtual {v14, v13}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 306
    .line 307
    .line 308
    iget-object v13, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 309
    .line 310
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 311
    .line 312
    .line 313
    move-result v14

    .line 314
    if-eq v14, v11, :cond_8

    .line 315
    .line 316
    if-eq v14, v12, :cond_8

    .line 317
    .line 318
    if-eq v14, v10, :cond_8

    .line 319
    .line 320
    if-eq v14, v9, :cond_8

    .line 321
    .line 322
    if-eq v14, v15, :cond_c

    .line 323
    .line 324
    const/16 v4, 0x5d

    .line 325
    .line 326
    if-ne v14, v4, :cond_7

    .line 327
    .line 328
    goto :goto_2

    .line 329
    :cond_7
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 330
    .line 331
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 344
    .line 345
    .line 346
    move-result v5

    .line 347
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 348
    .line 349
    .line 350
    throw v1

    .line 351
    :cond_8
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 352
    .line 353
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 354
    .line 355
    .line 356
    move-result v4

    .line 357
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 358
    .line 359
    .line 360
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 361
    .line 362
    invoke-virtual {v14, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 363
    .line 364
    .line 365
    goto :goto_2

    .line 366
    :cond_9
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 367
    .line 368
    .line 369
    move-result v4

    .line 370
    if-eq v4, v15, :cond_b

    .line 371
    .line 372
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 373
    .line 374
    .line 375
    move-result v4

    .line 376
    const/16 v13, 0x5d

    .line 377
    .line 378
    if-ne v4, v13, :cond_a

    .line 379
    .line 380
    goto :goto_1

    .line 381
    :cond_a
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 382
    .line 383
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 384
    .line 385
    .line 386
    move-result v2

    .line 387
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v3

    .line 391
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 392
    .line 393
    .line 394
    move-result v4

    .line 395
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 396
    .line 397
    .line 398
    move-result v5

    .line 399
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 400
    .line 401
    .line 402
    throw v1

    .line 403
    :cond_b
    :goto_1
    const/4 v13, 0x0

    .line 404
    :cond_c
    :goto_2
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 405
    .line 406
    .line 407
    move-result v4

    .line 408
    if-eq v4, v15, :cond_e

    .line 409
    .line 410
    const/16 v14, 0x5d

    .line 411
    .line 412
    if-ne v4, v14, :cond_d

    .line 413
    .line 414
    const/4 v4, 0x0

    .line 415
    goto/16 :goto_3

    .line 416
    .line 417
    :cond_d
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 418
    .line 419
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 420
    .line 421
    .line 422
    move-result v2

    .line 423
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v3

    .line 427
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 428
    .line 429
    .line 430
    move-result v4

    .line 431
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 436
    .line 437
    .line 438
    throw v1

    .line 439
    :cond_e
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 440
    .line 441
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 442
    .line 443
    .line 444
    move-result v4

    .line 445
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->match(C)V

    .line 446
    .line 447
    .line 448
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 449
    .line 450
    invoke-virtual {v14, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 454
    .line 455
    .line 456
    move-result v4

    .line 457
    if-eq v4, v11, :cond_f

    .line 458
    .line 459
    if-eq v4, v12, :cond_f

    .line 460
    .line 461
    if-eq v4, v10, :cond_f

    .line 462
    .line 463
    if-eq v4, v9, :cond_f

    .line 464
    .line 465
    if-eq v4, v7, :cond_10

    .line 466
    .line 467
    if-eq v4, v6, :cond_10

    .line 468
    .line 469
    if-eq v4, v5, :cond_10

    .line 470
    .line 471
    const/16 v5, 0x23

    .line 472
    .line 473
    if-eq v4, v5, :cond_10

    .line 474
    .line 475
    packed-switch v4, :pswitch_data_6

    .line 476
    .line 477
    .line 478
    packed-switch v4, :pswitch_data_7

    .line 479
    .line 480
    .line 481
    packed-switch v4, :pswitch_data_8

    .line 482
    .line 483
    .line 484
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 485
    .line 486
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 487
    .line 488
    .line 489
    move-result v2

    .line 490
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v3

    .line 494
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 495
    .line 496
    .line 497
    move-result v4

    .line 498
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 499
    .line 500
    .line 501
    move-result v5

    .line 502
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 503
    .line 504
    .line 505
    throw v1

    .line 506
    :cond_f
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 507
    .line 508
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 509
    .line 510
    .line 511
    move-result v4

    .line 512
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 513
    .line 514
    .line 515
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 516
    .line 517
    invoke-virtual {v5, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 518
    .line 519
    .line 520
    :cond_10
    :pswitch_2
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 521
    .line 522
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mAST_CTOR_ELEMENT(Z)V

    .line 527
    .line 528
    .line 529
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 530
    .line 531
    invoke-virtual {v5, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 532
    .line 533
    .line 534
    iget-object v4, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 535
    .line 536
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 537
    .line 538
    .line 539
    move-result v5

    .line 540
    if-eq v5, v11, :cond_12

    .line 541
    .line 542
    if-eq v5, v12, :cond_12

    .line 543
    .line 544
    if-eq v5, v10, :cond_12

    .line 545
    .line 546
    if-eq v5, v9, :cond_12

    .line 547
    .line 548
    const/16 v6, 0x5d

    .line 549
    .line 550
    if-ne v5, v6, :cond_11

    .line 551
    .line 552
    goto :goto_3

    .line 553
    :cond_11
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 554
    .line 555
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v3

    .line 563
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 564
    .line 565
    .line 566
    move-result v4

    .line 567
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 568
    .line 569
    .line 570
    move-result v5

    .line 571
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 572
    .line 573
    .line 574
    throw v1

    .line 575
    :cond_12
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 576
    .line 577
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 578
    .line 579
    .line 580
    move-result v2

    .line 581
    invoke-virtual {v0, v8}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 582
    .line 583
    .line 584
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 585
    .line 586
    invoke-virtual {v5, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 587
    .line 588
    .line 589
    :goto_3
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 590
    .line 591
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 592
    .line 593
    .line 594
    move-result v2

    .line 595
    const/16 v5, 0x5d

    .line 596
    .line 597
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->match(C)V

    .line 598
    .line 599
    .line 600
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 601
    .line 602
    invoke-virtual {v5, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 603
    .line 604
    .line 605
    iget-object v2, v0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 606
    .line 607
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v3

    .line 611
    invoke-virtual {v2, v3}, Lantlr/CodeGenerator;->processStringForASTConstructor(Ljava/lang/String;)Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v2

    .line 615
    const-string v3, ","

    .line 616
    .line 617
    if-eqz v13, :cond_13

    .line 618
    .line 619
    new-instance v5, Ljava/lang/StringBuffer;

    .line 620
    .line 621
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v2

    .line 625
    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 629
    .line 630
    .line 631
    invoke-virtual {v13}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v2

    .line 635
    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 636
    .line 637
    .line 638
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    :cond_13
    if-eqz v4, :cond_14

    .line 643
    .line 644
    new-instance v5, Ljava/lang/StringBuffer;

    .line 645
    .line 646
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v2

    .line 650
    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 654
    .line 655
    .line 656
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v2

    .line 660
    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 661
    .line 662
    .line 663
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 664
    .line 665
    .line 666
    move-result-object v2

    .line 667
    :cond_14
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 668
    .line 669
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 670
    .line 671
    .line 672
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 673
    .line 674
    iget-object v4, v0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 675
    .line 676
    const/4 v5, 0x0

    .line 677
    invoke-virtual {v4, v5, v2}, Lantlr/CodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v2

    .line 681
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    if-eqz p1, :cond_15

    .line 685
    .line 686
    invoke-virtual {v0, v12}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 687
    .line 688
    .line 689
    move-result-object v14

    .line 690
    new-instance v2, Ljava/lang/String;

    .line 691
    .line 692
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 693
    .line 694
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 695
    .line 696
    .line 697
    move-result-object v3

    .line 698
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 699
    .line 700
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 701
    .line 702
    .line 703
    move-result v4

    .line 704
    sub-int/2addr v4, v1

    .line 705
    invoke-direct {v2, v3, v1, v4}, Ljava/lang/String;-><init>([CII)V

    .line 706
    .line 707
    .line 708
    invoke-virtual {v14, v2}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 709
    .line 710
    .line 711
    goto :goto_4

    .line 712
    :cond_15
    move-object v14, v5

    .line 713
    :goto_4
    iput-object v14, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 714
    .line 715
    return-void

    .line 716
    nop

    .line 717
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

    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    :pswitch_data_1
    .packed-switch 0x41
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    :pswitch_data_2
    .packed-switch 0x61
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    :pswitch_data_3
    .packed-switch 0x30
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x41
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x61
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_6
    .packed-switch 0x30
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    :pswitch_data_7
    .packed-switch 0x41
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    :pswitch_data_8
    .packed-switch 0x61
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method

.method public final mAST_CTOR_ELEMENT(Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0x22

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/16 v5, 0xff

    .line 16
    .line 17
    const/4 v6, 0x2

    .line 18
    const/4 v7, 0x3

    .line 19
    if-ne v2, v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-lt v2, v7, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-gt v2, v5, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-lt v2, v7, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-gt v2, v5, :cond_0

    .line 44
    .line 45
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mSTRING(Z)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_19:Lantlr/collections/impl/BitSet;

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_1

    .line 60
    .line 61
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-lt v2, v7, :cond_1

    .line 66
    .line 67
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-gt v2, v5, :cond_1

    .line 72
    .line 73
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mTREE_ELEMENT(Z)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    const/16 v3, 0x30

    .line 82
    .line 83
    if-lt v2, v3, :cond_3

    .line 84
    .line 85
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    const/16 v3, 0x39

    .line 90
    .line 91
    if-gt v2, v3, :cond_3

    .line 92
    .line 93
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mINT(Z)V

    .line 94
    .line 95
    .line 96
    :goto_0
    if-eqz p1, :cond_2

    .line 97
    .line 98
    const/16 p1, 0xb

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    new-instance v1, Ljava/lang/String;

    .line 105
    .line 106
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 107
    .line 108
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 113
    .line 114
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    sub-int/2addr v3, v0

    .line 119
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    const/4 p1, 0x0

    .line 127
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 128
    .line 129
    return-void

    .line 130
    :cond_3
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 131
    .line 132
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 149
    .line 150
    .line 151
    throw p1
.end method

.method public final mAST_ITEM(Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x2

    .line 13
    const/16 v4, 0x23

    .line 14
    .line 15
    if-ne v2, v4, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/16 v5, 0x28

    .line 22
    .line 23
    if-ne v2, v5, :cond_0

    .line 24
    .line 25
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 26
    .line 27
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 32
    .line 33
    .line 34
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 35
    .line 36
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mTREE(Z)V

    .line 40
    .line 41
    .line 42
    goto/16 :goto_2

    .line 43
    .line 44
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    const/16 v5, 0x3d

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    if-ne v2, v4, :cond_7

    .line 52
    .line 53
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 54
    .line 55
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    invoke-virtual {v2, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_7

    .line 64
    .line 65
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 66
    .line 67
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 72
    .line 73
    .line 74
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 75
    .line 76
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    const/16 v3, 0x9

    .line 84
    .line 85
    if-eq v2, v3, :cond_1

    .line 86
    .line 87
    const/16 v3, 0xa

    .line 88
    .line 89
    if-eq v2, v3, :cond_1

    .line 90
    .line 91
    const/16 v3, 0xd

    .line 92
    .line 93
    if-eq v2, v3, :cond_1

    .line 94
    .line 95
    const/16 v3, 0x20

    .line 96
    .line 97
    if-eq v2, v3, :cond_1

    .line 98
    .line 99
    const/16 v3, 0x5f

    .line 100
    .line 101
    if-eq v2, v3, :cond_2

    .line 102
    .line 103
    packed-switch v2, :pswitch_data_0

    .line 104
    .line 105
    .line 106
    packed-switch v2, :pswitch_data_1

    .line 107
    .line 108
    .line 109
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 110
    .line 111
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 128
    .line 129
    .line 130
    throw p1

    .line 131
    :cond_1
    invoke-virtual {p0, v6}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 132
    .line 133
    .line 134
    :cond_2
    :pswitch_0
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mID(Z)V

    .line 135
    .line 136
    .line 137
    iget-object v2, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 138
    .line 139
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    iget-object v4, p0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 144
    .line 145
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    iget-object v7, p0, Lantlr/actions/csharp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    .line 150
    .line 151
    invoke-virtual {v4, v2, v7}, Lantlr/CodeGenerator;->mapTreeId(Ljava/lang/String;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    if-eqz v2, :cond_3

    .line 156
    .line 157
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    if-nez v4, :cond_3

    .line 162
    .line 163
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 164
    .line 165
    invoke-virtual {v3, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 166
    .line 167
    .line 168
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 169
    .line 170
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_3
    const-string v2, "define"

    .line 175
    .line 176
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    if-nez v2, :cond_4

    .line 181
    .line 182
    const-string v2, "undef"

    .line 183
    .line 184
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    if-nez v2, :cond_4

    .line 189
    .line 190
    const-string v2, "if"

    .line 191
    .line 192
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    if-nez v2, :cond_4

    .line 197
    .line 198
    const-string v2, "elif"

    .line 199
    .line 200
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    if-nez v2, :cond_4

    .line 205
    .line 206
    const-string v2, "else"

    .line 207
    .line 208
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    if-nez v2, :cond_4

    .line 213
    .line 214
    const-string v2, "endif"

    .line 215
    .line 216
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-nez v2, :cond_4

    .line 221
    .line 222
    const-string v2, "line"

    .line 223
    .line 224
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    if-nez v2, :cond_4

    .line 229
    .line 230
    const-string v2, "error"

    .line 231
    .line 232
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    if-nez v2, :cond_4

    .line 237
    .line 238
    const-string v2, "warning"

    .line 239
    .line 240
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    if-nez v2, :cond_4

    .line 245
    .line 246
    const-string v2, "region"

    .line 247
    .line 248
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    if-nez v2, :cond_4

    .line 253
    .line 254
    const-string v2, "endregion"

    .line 255
    .line 256
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-eqz v2, :cond_5

    .line 261
    .line 262
    :cond_4
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 263
    .line 264
    invoke-virtual {v2, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 265
    .line 266
    .line 267
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 268
    .line 269
    new-instance v4, Ljava/lang/StringBuffer;

    .line 270
    .line 271
    const-string v7, "#"

    .line 272
    .line 273
    invoke-direct {v4, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    invoke-virtual {v2, v3}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    :cond_5
    :goto_0
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 287
    .line 288
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 293
    .line 294
    .line 295
    move-result v2

    .line 296
    if-eqz v2, :cond_6

    .line 297
    .line 298
    invoke-virtual {p0, v6}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 299
    .line 300
    .line 301
    :cond_6
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    if-ne v1, v5, :cond_c

    .line 306
    .line 307
    invoke-virtual {p0, v6}, Lantlr/actions/csharp/ActionLexer;->mVAR_ASSIGN(Z)V

    .line 308
    .line 309
    .line 310
    goto/16 :goto_2

    .line 311
    .line 312
    :cond_7
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 313
    .line 314
    .line 315
    move-result v2

    .line 316
    if-ne v2, v4, :cond_8

    .line 317
    .line 318
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    const/16 v7, 0x5b

    .line 323
    .line 324
    if-ne v2, v7, :cond_8

    .line 325
    .line 326
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 327
    .line 328
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 329
    .line 330
    .line 331
    move-result v2

    .line 332
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 333
    .line 334
    .line 335
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 336
    .line 337
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mAST_CONSTRUCTOR(Z)V

    .line 341
    .line 342
    .line 343
    goto :goto_2

    .line 344
    :cond_8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    if-ne v2, v4, :cond_e

    .line 349
    .line 350
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    if-ne v2, v4, :cond_e

    .line 355
    .line 356
    const-string v2, "##"

    .line 357
    .line 358
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    iget-object v3, p0, Lantlr/actions/csharp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 362
    .line 363
    if-eqz v3, :cond_9

    .line 364
    .line 365
    new-instance v2, Ljava/lang/StringBuffer;

    .line 366
    .line 367
    invoke-virtual {v3}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    const-string v3, "_AST"

    .line 379
    .line 380
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 388
    .line 389
    invoke-virtual {v3, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 390
    .line 391
    .line 392
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 393
    .line 394
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    iget-object v3, p0, Lantlr/actions/csharp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    .line 398
    .line 399
    if-eqz v3, :cond_a

    .line 400
    .line 401
    iput-object v2, v3, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    .line 402
    .line 403
    goto :goto_1

    .line 404
    :cond_9
    const-string v3, "\"##\" not valid in this context"

    .line 405
    .line 406
    invoke-virtual {p0, v3}, Lantlr/actions/csharp/ActionLexer;->reportWarning(Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 410
    .line 411
    invoke-virtual {v3, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 412
    .line 413
    .line 414
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 415
    .line 416
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    :cond_a
    :goto_1
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 420
    .line 421
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 422
    .line 423
    .line 424
    move-result v3

    .line 425
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 426
    .line 427
    .line 428
    move-result v2

    .line 429
    if-eqz v2, :cond_b

    .line 430
    .line 431
    invoke-virtual {p0, v6}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 432
    .line 433
    .line 434
    :cond_b
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    if-ne v1, v5, :cond_c

    .line 439
    .line 440
    invoke-virtual {p0, v6}, Lantlr/actions/csharp/ActionLexer;->mVAR_ASSIGN(Z)V

    .line 441
    .line 442
    .line 443
    :cond_c
    :goto_2
    if-eqz p1, :cond_d

    .line 444
    .line 445
    const/4 p1, 0x6

    .line 446
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 447
    .line 448
    .line 449
    move-result-object p1

    .line 450
    new-instance v1, Ljava/lang/String;

    .line 451
    .line 452
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 453
    .line 454
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 455
    .line 456
    .line 457
    move-result-object v2

    .line 458
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 459
    .line 460
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 461
    .line 462
    .line 463
    move-result v3

    .line 464
    sub-int/2addr v3, v0

    .line 465
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    goto :goto_3

    .line 472
    :cond_d
    const/4 p1, 0x0

    .line 473
    :goto_3
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 474
    .line 475
    return-void

    .line 476
    :cond_e
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 477
    .line 478
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 479
    .line 480
    .line 481
    move-result v0

    .line 482
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v1

    .line 486
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 487
    .line 488
    .line 489
    move-result v2

    .line 490
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 491
    .line 492
    .line 493
    move-result v3

    .line 494
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 495
    .line 496
    .line 497
    throw p1

    .line 498
    nop

    .line 499
    :pswitch_data_0
    .packed-switch 0x41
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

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
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    :pswitch_data_1
    .packed-switch 0x61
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final mCHAR(Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x27

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/16 v4, 0x5c

    .line 18
    .line 19
    if-ne v3, v4, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {p0, v2}, Lantlr/actions/csharp/ActionLexer;->mESC(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_8:Lantlr/collections/impl/BitSet;

    .line 27
    .line 28
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 39
    .line 40
    .line 41
    :goto_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 42
    .line 43
    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    const/16 p1, 0x16

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance v1, Ljava/lang/String;

    .line 53
    .line 54
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 55
    .line 56
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 61
    .line 62
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    sub-int/2addr v3, v0

    .line 67
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const/4 p1, 0x0

    .line 75
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 79
    .line 80
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 97
    .line 98
    .line 99
    throw p1
.end method

.method public final mCOMMENT(Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x2

    .line 14
    const/16 v5, 0x2f

    .line 15
    .line 16
    if-ne v2, v5, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ne v2, v5, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0, v3}, Lantlr/actions/csharp/ActionLexer;->mSL_COMMENT(Z)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-ne v2, v5, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/16 v4, 0x2a

    .line 39
    .line 40
    if-ne v2, v4, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0, v3}, Lantlr/actions/csharp/ActionLexer;->mML_COMMENT(Z)V

    .line 43
    .line 44
    .line 45
    :goto_0
    if-eqz p1, :cond_1

    .line 46
    .line 47
    const/16 p1, 0x13

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v1, Ljava/lang/String;

    .line 54
    .line 55
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 56
    .line 57
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 62
    .line 63
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    sub-int/2addr v3, v0

    .line 68
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    const/4 p1, 0x0

    .line 76
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 77
    .line 78
    return-void

    .line 79
    :cond_2
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 80
    .line 81
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 98
    .line 99
    .line 100
    throw p1
.end method

.method public final mDIGIT(Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x30

    .line 8
    .line 9
    const/16 v2, 0x39

    .line 10
    .line 11
    invoke-virtual {p0, v1, v2}, Lantlr/CharScanner;->matchRange(CC)V

    .line 12
    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/16 p1, 0x19

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v1, Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 25
    .line 26
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 31
    .line 32
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    sub-int/2addr v3, v0

    .line 37
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 p1, 0x0

    .line 45
    :goto_0
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 46
    .line 47
    return-void
.end method

.method public final mESC(Z)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x5c

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/16 v4, 0x22

    .line 18
    .line 19
    if-eq v3, v4, :cond_d

    .line 20
    .line 21
    const/16 v4, 0x27

    .line 22
    .line 23
    if-eq v3, v4, :cond_c

    .line 24
    .line 25
    if-eq v3, v1, :cond_b

    .line 26
    .line 27
    const/16 v1, 0x62

    .line 28
    .line 29
    if-eq v3, v1, :cond_a

    .line 30
    .line 31
    const/16 v1, 0x66

    .line 32
    .line 33
    if-eq v3, v1, :cond_9

    .line 34
    .line 35
    const/16 v1, 0x6e

    .line 36
    .line 37
    if-eq v3, v1, :cond_8

    .line 38
    .line 39
    const/16 v1, 0x72

    .line 40
    .line 41
    if-eq v3, v1, :cond_7

    .line 42
    .line 43
    const/16 v1, 0x74

    .line 44
    .line 45
    if-eq v3, v1, :cond_6

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    const/16 v4, 0x39

    .line 49
    .line 50
    const/16 v5, 0x30

    .line 51
    .line 52
    const/16 v6, 0xff

    .line 53
    .line 54
    const/4 v7, 0x3

    .line 55
    const/4 v8, 0x2

    .line 56
    packed-switch v3, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 78
    .line 79
    .line 80
    throw p1

    .line 81
    :pswitch_0
    const/16 v3, 0x34

    .line 82
    .line 83
    const/16 v9, 0x37

    .line 84
    .line 85
    invoke-virtual {p0, v3, v9}, Lantlr/CharScanner;->matchRange(CC)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-lt v3, v5, :cond_0

    .line 93
    .line 94
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-gt v3, v4, :cond_0

    .line 99
    .line 100
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-lt v3, v7, :cond_0

    .line 105
    .line 106
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-gt v3, v6, :cond_0

    .line 111
    .line 112
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mDIGIT(Z)V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_0

    .line 116
    .line 117
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-lt v1, v7, :cond_1

    .line 122
    .line 123
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-gt v1, v6, :cond_1

    .line 128
    .line 129
    goto/16 :goto_0

    .line 130
    .line 131
    :cond_1
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 132
    .line 133
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 150
    .line 151
    .line 152
    throw p1

    .line 153
    :pswitch_1
    const/16 v3, 0x33

    .line 154
    .line 155
    invoke-virtual {p0, v5, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    if-lt v3, v5, :cond_4

    .line 163
    .line 164
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    if-gt v3, v4, :cond_4

    .line 169
    .line 170
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-lt v3, v7, :cond_4

    .line 175
    .line 176
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-gt v3, v6, :cond_4

    .line 181
    .line 182
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mDIGIT(Z)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-lt v3, v5, :cond_2

    .line 190
    .line 191
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    if-gt v3, v4, :cond_2

    .line 196
    .line 197
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    if-lt v3, v7, :cond_2

    .line 202
    .line 203
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 204
    .line 205
    .line 206
    move-result v3

    .line 207
    if-gt v3, v6, :cond_2

    .line 208
    .line 209
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mDIGIT(Z)V

    .line 210
    .line 211
    .line 212
    goto :goto_0

    .line 213
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    if-lt v1, v7, :cond_3

    .line 218
    .line 219
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    if-gt v1, v6, :cond_3

    .line 224
    .line 225
    goto :goto_0

    .line 226
    :cond_3
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 227
    .line 228
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 241
    .line 242
    .line 243
    move-result v3

    .line 244
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 245
    .line 246
    .line 247
    throw p1

    .line 248
    :cond_4
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    if-lt v1, v7, :cond_5

    .line 253
    .line 254
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-gt v1, v6, :cond_5

    .line 259
    .line 260
    goto :goto_0

    .line 261
    :cond_5
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 262
    .line 263
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 280
    .line 281
    .line 282
    throw p1

    .line 283
    :cond_6
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 284
    .line 285
    .line 286
    goto :goto_0

    .line 287
    :cond_7
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 288
    .line 289
    .line 290
    goto :goto_0

    .line 291
    :cond_8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 292
    .line 293
    .line 294
    goto :goto_0

    .line 295
    :cond_9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 296
    .line 297
    .line 298
    goto :goto_0

    .line 299
    :cond_a
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 300
    .line 301
    .line 302
    goto :goto_0

    .line 303
    :cond_b
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 304
    .line 305
    .line 306
    goto :goto_0

    .line 307
    :cond_c
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 308
    .line 309
    .line 310
    goto :goto_0

    .line 311
    :cond_d
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 312
    .line 313
    .line 314
    :goto_0
    if-eqz p1, :cond_e

    .line 315
    .line 316
    const/16 p1, 0x18

    .line 317
    .line 318
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    new-instance v1, Ljava/lang/String;

    .line 323
    .line 324
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 325
    .line 326
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 331
    .line 332
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    sub-int/2addr v3, v0

    .line 337
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    goto :goto_1

    .line 344
    :cond_e
    const/4 p1, 0x0

    .line 345
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 346
    .line 347
    return-void

    .line 348
    nop

    .line 349
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final mID(Z)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0x5a

    .line 13
    .line 14
    const/16 v4, 0x41

    .line 15
    .line 16
    const/16 v5, 0x7a

    .line 17
    .line 18
    const/16 v6, 0x61

    .line 19
    .line 20
    const/16 v7, 0x5f

    .line 21
    .line 22
    packed-switch v2, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    :pswitch_0
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :pswitch_1
    invoke-virtual {p0, v6, v5}, Lantlr/CharScanner;->matchRange(CC)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :pswitch_2
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_3
    invoke-virtual {p0, v4, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 56
    .line 57
    .line 58
    :goto_0
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_9:Lantlr/collections/impl/BitSet;

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    invoke-virtual {v2, v8}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_1

    .line 69
    .line 70
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eq v2, v7, :cond_0

    .line 75
    .line 76
    packed-switch v2, :pswitch_data_1

    .line 77
    .line 78
    .line 79
    packed-switch v2, :pswitch_data_2

    .line 80
    .line 81
    .line 82
    packed-switch v2, :pswitch_data_3

    .line 83
    .line 84
    .line 85
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 104
    .line 105
    .line 106
    throw p1

    .line 107
    :pswitch_4
    invoke-virtual {p0, v6, v5}, Lantlr/CharScanner;->matchRange(CC)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :pswitch_5
    invoke-virtual {p0, v4, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :pswitch_6
    const/16 v2, 0x30

    .line 116
    .line 117
    const/16 v8, 0x39

    .line 118
    .line 119
    invoke-virtual {p0, v2, v8}, Lantlr/CharScanner;->matchRange(CC)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_0
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_1
    if-eqz p1, :cond_2

    .line 128
    .line 129
    const/16 p1, 0x11

    .line 130
    .line 131
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    new-instance v1, Ljava/lang/String;

    .line 136
    .line 137
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 138
    .line 139
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 144
    .line 145
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    sub-int/2addr v3, v0

    .line 150
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_2
    const/4 p1, 0x0

    .line 158
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_data_0
    .packed-switch 0x41
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    :pswitch_data_1
    .packed-switch 0x30
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x41
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x61
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch
.end method

.method public final mID_ELEMENT(Z)Z
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 4
    .line 5
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mID(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 14
    .line 15
    sget-object v4, Lantlr/actions/csharp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    invoke-virtual {v4, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v6, 0x2

    .line 26
    const/4 v7, 0x0

    .line 27
    if-eqz v5, :cond_0

    .line 28
    .line 29
    sget-object v5, Lantlr/actions/csharp/ActionLexer;->_tokenSet_14:Lantlr/collections/impl/BitSet;

    .line 30
    .line 31
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    invoke-virtual {v5, v8}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-eqz v5, :cond_0

    .line 40
    .line 41
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 42
    .line 43
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 48
    .line 49
    .line 50
    iget-object v8, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 51
    .line 52
    invoke-virtual {v8, v5}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    sget-object v5, Lantlr/actions/csharp/ActionLexer;->_tokenSet_14:Lantlr/collections/impl/BitSet;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    invoke-virtual {v5, v8}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_1b

    .line 67
    .line 68
    :goto_0
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    const/16 v10, 0x22

    .line 73
    .line 74
    const/16 v11, 0x5f

    .line 75
    .line 76
    const/16 v12, 0x28

    .line 77
    .line 78
    const/4 v13, 0x3

    .line 79
    const/16 v14, 0x20

    .line 80
    .line 81
    const/16 v15, 0xd

    .line 82
    .line 83
    const/16 v8, 0xa

    .line 84
    .line 85
    const/16 v9, 0x9

    .line 86
    .line 87
    if-eq v5, v12, :cond_10

    .line 88
    .line 89
    const/16 v4, 0x2e

    .line 90
    .line 91
    if-eq v5, v4, :cond_f

    .line 92
    .line 93
    const/16 v4, 0x5b

    .line 94
    .line 95
    if-eq v5, v4, :cond_8

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    const/16 v5, 0x2d

    .line 102
    .line 103
    if-ne v4, v5, :cond_1

    .line 104
    .line 105
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    const/16 v5, 0x3e

    .line 110
    .line 111
    if-ne v4, v5, :cond_1

    .line 112
    .line 113
    sget-object v4, Lantlr/actions/csharp/ActionLexer;->_tokenSet_13:Lantlr/collections/impl/BitSet;

    .line 114
    .line 115
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    invoke-virtual {v4, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-eqz v4, :cond_1

    .line 124
    .line 125
    const-string v2, "->"

    .line 126
    .line 127
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mID_ELEMENT(Z)Z

    .line 131
    .line 132
    .line 133
    goto/16 :goto_8

    .line 134
    .line 135
    :cond_1
    sget-object v4, Lantlr/actions/csharp/ActionLexer;->_tokenSet_16:Lantlr/collections/impl/BitSet;

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    invoke-virtual {v4, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    if-eqz v5, :cond_7

    .line 146
    .line 147
    iget-object v5, v0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 148
    .line 149
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    iget-object v10, v0, Lantlr/actions/csharp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    .line 154
    .line 155
    invoke-virtual {v5, v3, v10}, Lantlr/CodeGenerator;->mapTreeId(Ljava/lang/String;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    if-eqz v3, :cond_2

    .line 160
    .line 161
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 162
    .line 163
    invoke-virtual {v5, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 164
    .line 165
    .line 166
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 167
    .line 168
    invoke-virtual {v5, v3}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    :cond_2
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_17:Lantlr/collections/impl/BitSet;

    .line 172
    .line 173
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    invoke-virtual {v3, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    if-eqz v3, :cond_5

    .line 182
    .line 183
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    invoke-virtual {v4, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-eqz v3, :cond_5

    .line 192
    .line 193
    iget-object v3, v0, Lantlr/actions/csharp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    .line 194
    .line 195
    if-eqz v3, :cond_5

    .line 196
    .line 197
    iget-object v3, v3, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    .line 198
    .line 199
    if-eqz v3, :cond_5

    .line 200
    .line 201
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-eq v3, v9, :cond_4

    .line 206
    .line 207
    if-eq v3, v8, :cond_4

    .line 208
    .line 209
    if-eq v3, v15, :cond_4

    .line 210
    .line 211
    if-eq v3, v14, :cond_4

    .line 212
    .line 213
    const/16 v4, 0x3d

    .line 214
    .line 215
    if-ne v3, v4, :cond_3

    .line 216
    .line 217
    goto :goto_1

    .line 218
    :cond_3
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 219
    .line 220
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 237
    .line 238
    .line 239
    throw v1

    .line 240
    :cond_4
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 241
    .line 242
    .line 243
    :goto_1
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mVAR_ASSIGN(Z)V

    .line 244
    .line 245
    .line 246
    goto/16 :goto_9

    .line 247
    .line 248
    :cond_5
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_18:Lantlr/collections/impl/BitSet;

    .line 249
    .line 250
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    if-eqz v3, :cond_6

    .line 259
    .line 260
    goto/16 :goto_9

    .line 261
    .line 262
    :cond_6
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 263
    .line 264
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 273
    .line 274
    .line 275
    move-result v4

    .line 276
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 277
    .line 278
    .line 279
    move-result v5

    .line 280
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 281
    .line 282
    .line 283
    throw v1

    .line 284
    :cond_7
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 285
    .line 286
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 287
    .line 288
    .line 289
    move-result v2

    .line 290
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 295
    .line 296
    .line 297
    move-result v4

    .line 298
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 303
    .line 304
    .line 305
    throw v1

    .line 306
    :cond_8
    const/4 v3, 0x0

    .line 307
    :goto_2
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    if-ne v5, v4, :cond_d

    .line 312
    .line 313
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->match(C)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 317
    .line 318
    .line 319
    move-result v5

    .line 320
    if-eq v5, v9, :cond_9

    .line 321
    .line 322
    if-eq v5, v8, :cond_9

    .line 323
    .line 324
    if-eq v5, v15, :cond_9

    .line 325
    .line 326
    if-eq v5, v14, :cond_9

    .line 327
    .line 328
    if-eq v5, v11, :cond_a

    .line 329
    .line 330
    if-eq v5, v10, :cond_a

    .line 331
    .line 332
    const/16 v6, 0x23

    .line 333
    .line 334
    if-eq v5, v6, :cond_a

    .line 335
    .line 336
    const/16 v6, 0x27

    .line 337
    .line 338
    if-eq v5, v6, :cond_a

    .line 339
    .line 340
    if-eq v5, v12, :cond_a

    .line 341
    .line 342
    packed-switch v5, :pswitch_data_0

    .line 343
    .line 344
    .line 345
    packed-switch v5, :pswitch_data_1

    .line 346
    .line 347
    .line 348
    packed-switch v5, :pswitch_data_2

    .line 349
    .line 350
    .line 351
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 352
    .line 353
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 354
    .line 355
    .line 356
    move-result v2

    .line 357
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 366
    .line 367
    .line 368
    move-result v5

    .line 369
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 370
    .line 371
    .line 372
    throw v1

    .line 373
    :cond_9
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 374
    .line 375
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 376
    .line 377
    .line 378
    move-result v5

    .line 379
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 380
    .line 381
    .line 382
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 383
    .line 384
    invoke-virtual {v6, v5}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 385
    .line 386
    .line 387
    :cond_a
    :pswitch_0
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mARG(Z)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 391
    .line 392
    .line 393
    move-result v5

    .line 394
    const/16 v6, 0x5d

    .line 395
    .line 396
    if-eq v5, v9, :cond_c

    .line 397
    .line 398
    if-eq v5, v8, :cond_c

    .line 399
    .line 400
    if-eq v5, v15, :cond_c

    .line 401
    .line 402
    if-eq v5, v14, :cond_c

    .line 403
    .line 404
    if-ne v5, v6, :cond_b

    .line 405
    .line 406
    goto :goto_3

    .line 407
    :cond_b
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 408
    .line 409
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v3

    .line 417
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 418
    .line 419
    .line 420
    move-result v4

    .line 421
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 422
    .line 423
    .line 424
    move-result v5

    .line 425
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 426
    .line 427
    .line 428
    throw v1

    .line 429
    :cond_c
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 430
    .line 431
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 436
    .line 437
    .line 438
    iget-object v13, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 439
    .line 440
    invoke-virtual {v13, v5}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 441
    .line 442
    .line 443
    :goto_3
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->match(C)V

    .line 444
    .line 445
    .line 446
    add-int/lit8 v3, v3, 0x1

    .line 447
    .line 448
    goto/16 :goto_2

    .line 449
    .line 450
    :cond_d
    if-lt v3, v2, :cond_e

    .line 451
    .line 452
    goto/16 :goto_8

    .line 453
    .line 454
    :cond_e
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 455
    .line 456
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 457
    .line 458
    .line 459
    move-result v2

    .line 460
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v3

    .line 464
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 465
    .line 466
    .line 467
    move-result v4

    .line 468
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 469
    .line 470
    .line 471
    move-result v5

    .line 472
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 473
    .line 474
    .line 475
    throw v1

    .line 476
    :cond_f
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->match(C)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mID_ELEMENT(Z)Z

    .line 480
    .line 481
    .line 482
    goto/16 :goto_8

    .line 483
    .line 484
    :cond_10
    invoke-virtual {v0, v12}, Lantlr/CharScanner;->match(C)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 488
    .line 489
    .line 490
    move-result v3

    .line 491
    invoke-virtual {v4, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 492
    .line 493
    .line 494
    move-result v3

    .line 495
    const/16 v4, 0xff

    .line 496
    .line 497
    if-eqz v3, :cond_11

    .line 498
    .line 499
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_15:Lantlr/collections/impl/BitSet;

    .line 500
    .line 501
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 502
    .line 503
    .line 504
    move-result v5

    .line 505
    invoke-virtual {v3, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 506
    .line 507
    .line 508
    move-result v3

    .line 509
    if-eqz v3, :cond_11

    .line 510
    .line 511
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 512
    .line 513
    .line 514
    move-result v3

    .line 515
    if-lt v3, v13, :cond_11

    .line 516
    .line 517
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 518
    .line 519
    .line 520
    move-result v3

    .line 521
    if-gt v3, v4, :cond_11

    .line 522
    .line 523
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 524
    .line 525
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 526
    .line 527
    .line 528
    move-result v3

    .line 529
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 530
    .line 531
    .line 532
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 533
    .line 534
    invoke-virtual {v4, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 535
    .line 536
    .line 537
    goto :goto_4

    .line 538
    :cond_11
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_15:Lantlr/collections/impl/BitSet;

    .line 539
    .line 540
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 541
    .line 542
    .line 543
    move-result v5

    .line 544
    invoke-virtual {v3, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 545
    .line 546
    .line 547
    move-result v3

    .line 548
    if-eqz v3, :cond_1a

    .line 549
    .line 550
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 551
    .line 552
    .line 553
    move-result v3

    .line 554
    if-lt v3, v13, :cond_1a

    .line 555
    .line 556
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 557
    .line 558
    .line 559
    move-result v3

    .line 560
    if-gt v3, v4, :cond_1a

    .line 561
    .line 562
    :goto_4
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 563
    .line 564
    .line 565
    move-result v3

    .line 566
    if-eq v3, v9, :cond_16

    .line 567
    .line 568
    if-eq v3, v8, :cond_16

    .line 569
    .line 570
    if-eq v3, v15, :cond_16

    .line 571
    .line 572
    if-eq v3, v14, :cond_16

    .line 573
    .line 574
    if-eq v3, v11, :cond_12

    .line 575
    .line 576
    if-eq v3, v10, :cond_12

    .line 577
    .line 578
    const/16 v4, 0x23

    .line 579
    .line 580
    if-eq v3, v4, :cond_12

    .line 581
    .line 582
    packed-switch v3, :pswitch_data_3

    .line 583
    .line 584
    .line 585
    packed-switch v3, :pswitch_data_4

    .line 586
    .line 587
    .line 588
    packed-switch v3, :pswitch_data_5

    .line 589
    .line 590
    .line 591
    packed-switch v3, :pswitch_data_6

    .line 592
    .line 593
    .line 594
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 595
    .line 596
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v3

    .line 604
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 605
    .line 606
    .line 607
    move-result v4

    .line 608
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 609
    .line 610
    .line 611
    move-result v5

    .line 612
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 613
    .line 614
    .line 615
    throw v1

    .line 616
    :cond_12
    :pswitch_1
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mARG(Z)V

    .line 617
    .line 618
    .line 619
    :goto_5
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 620
    .line 621
    .line 622
    move-result v3

    .line 623
    const/16 v4, 0x2c

    .line 624
    .line 625
    if-ne v3, v4, :cond_16

    .line 626
    .line 627
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->match(C)V

    .line 628
    .line 629
    .line 630
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 631
    .line 632
    .line 633
    move-result v3

    .line 634
    if-eq v3, v9, :cond_14

    .line 635
    .line 636
    if-eq v3, v8, :cond_14

    .line 637
    .line 638
    if-eq v3, v15, :cond_14

    .line 639
    .line 640
    if-eq v3, v14, :cond_14

    .line 641
    .line 642
    if-eq v3, v11, :cond_13

    .line 643
    .line 644
    if-eq v3, v10, :cond_13

    .line 645
    .line 646
    const/16 v4, 0x23

    .line 647
    .line 648
    const/16 v5, 0x27

    .line 649
    .line 650
    if-eq v3, v4, :cond_15

    .line 651
    .line 652
    if-eq v3, v5, :cond_15

    .line 653
    .line 654
    if-eq v3, v12, :cond_15

    .line 655
    .line 656
    packed-switch v3, :pswitch_data_7

    .line 657
    .line 658
    .line 659
    packed-switch v3, :pswitch_data_8

    .line 660
    .line 661
    .line 662
    packed-switch v3, :pswitch_data_9

    .line 663
    .line 664
    .line 665
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 666
    .line 667
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 668
    .line 669
    .line 670
    move-result v2

    .line 671
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    move-result-object v3

    .line 675
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 676
    .line 677
    .line 678
    move-result v4

    .line 679
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 680
    .line 681
    .line 682
    move-result v5

    .line 683
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 684
    .line 685
    .line 686
    throw v1

    .line 687
    :cond_13
    const/16 v4, 0x23

    .line 688
    .line 689
    const/16 v5, 0x27

    .line 690
    .line 691
    goto :goto_6

    .line 692
    :cond_14
    const/16 v4, 0x23

    .line 693
    .line 694
    const/16 v5, 0x27

    .line 695
    .line 696
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 697
    .line 698
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 699
    .line 700
    .line 701
    move-result v3

    .line 702
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 703
    .line 704
    .line 705
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 706
    .line 707
    invoke-virtual {v6, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 708
    .line 709
    .line 710
    :cond_15
    :goto_6
    :pswitch_2
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mARG(Z)V

    .line 711
    .line 712
    .line 713
    goto :goto_5

    .line 714
    :cond_16
    :pswitch_3
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 715
    .line 716
    .line 717
    move-result v3

    .line 718
    const/16 v4, 0x29

    .line 719
    .line 720
    if-eq v3, v9, :cond_18

    .line 721
    .line 722
    if-eq v3, v8, :cond_18

    .line 723
    .line 724
    if-eq v3, v15, :cond_18

    .line 725
    .line 726
    if-eq v3, v14, :cond_18

    .line 727
    .line 728
    if-ne v3, v4, :cond_17

    .line 729
    .line 730
    goto :goto_7

    .line 731
    :cond_17
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 732
    .line 733
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 734
    .line 735
    .line 736
    move-result v2

    .line 737
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v3

    .line 741
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 742
    .line 743
    .line 744
    move-result v4

    .line 745
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 746
    .line 747
    .line 748
    move-result v5

    .line 749
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 750
    .line 751
    .line 752
    throw v1

    .line 753
    :cond_18
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 754
    .line 755
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 756
    .line 757
    .line 758
    move-result v2

    .line 759
    invoke-virtual {v0, v7}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 760
    .line 761
    .line 762
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 763
    .line 764
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 765
    .line 766
    .line 767
    :goto_7
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->match(C)V

    .line 768
    .line 769
    .line 770
    :goto_8
    const/4 v2, 0x0

    .line 771
    :goto_9
    if-eqz p1, :cond_19

    .line 772
    .line 773
    const/16 v3, 0xc

    .line 774
    .line 775
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 776
    .line 777
    .line 778
    move-result-object v3

    .line 779
    new-instance v4, Ljava/lang/String;

    .line 780
    .line 781
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 782
    .line 783
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 784
    .line 785
    .line 786
    move-result-object v5

    .line 787
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 788
    .line 789
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 790
    .line 791
    .line 792
    move-result v6

    .line 793
    sub-int/2addr v6, v1

    .line 794
    invoke-direct {v4, v5, v1, v6}, Ljava/lang/String;-><init>([CII)V

    .line 795
    .line 796
    .line 797
    invoke-virtual {v3, v4}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 798
    .line 799
    .line 800
    goto :goto_a

    .line 801
    :cond_19
    const/4 v3, 0x0

    .line 802
    :goto_a
    iput-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 803
    .line 804
    return v2

    .line 805
    :cond_1a
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 806
    .line 807
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 808
    .line 809
    .line 810
    move-result v2

    .line 811
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 812
    .line 813
    .line 814
    move-result-object v3

    .line 815
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 816
    .line 817
    .line 818
    move-result v4

    .line 819
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 820
    .line 821
    .line 822
    move-result v5

    .line 823
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 824
    .line 825
    .line 826
    throw v1

    .line 827
    :cond_1b
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 828
    .line 829
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 830
    .line 831
    .line 832
    move-result v2

    .line 833
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 834
    .line 835
    .line 836
    move-result-object v3

    .line 837
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 838
    .line 839
    .line 840
    move-result v4

    .line 841
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 842
    .line 843
    .line 844
    move-result v5

    .line 845
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 846
    .line 847
    .line 848
    throw v1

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

    :pswitch_data_1
    .packed-switch 0x41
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x61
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x27
        :pswitch_1
        :pswitch_1
        :pswitch_3
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x30
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x41
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_6
    .packed-switch 0x61
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_7
    .packed-switch 0x30
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    :pswitch_data_8
    .packed-switch 0x41
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    :pswitch_data_9
    .packed-switch 0x61
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method

.method public final mINT(Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    const/4 v3, 0x1

    .line 10
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/16 v5, 0x30

    .line 15
    .line 16
    if-lt v4, v5, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/16 v5, 0x39

    .line 23
    .line 24
    if-gt v4, v5, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mDIGIT(Z)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    if-lt v2, v3, :cond_2

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    const/16 p1, 0x1a

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v1, Ljava/lang/String;

    .line 43
    .line 44
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 45
    .line 46
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 51
    .line 52
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    sub-int/2addr v3, v0

    .line 57
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/4 p1, 0x0

    .line 65
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 69
    .line 70
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 87
    .line 88
    .line 89
    throw p1
.end method

.method public final mINT_OR_FLOAT(Z)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    const/4 v3, 0x1

    .line 10
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/16 v5, 0x39

    .line 15
    .line 16
    const/16 v6, 0x30

    .line 17
    .line 18
    const/4 v7, 0x2

    .line 19
    if-lt v4, v6, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-gt v4, v5, :cond_0

    .line 26
    .line 27
    sget-object v4, Lantlr/actions/csharp/ActionLexer;->_tokenSet_25:Lantlr/collections/impl/BitSet;

    .line 28
    .line 29
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    invoke-virtual {v4, v8}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mDIGIT(Z)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    if-lt v2, v3, :cond_7

    .line 46
    .line 47
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/16 v4, 0x4c

    .line 52
    .line 53
    if-ne v2, v4, :cond_1

    .line 54
    .line 55
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

    .line 56
    .line 57
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    invoke-virtual {v2, v8}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_1
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    const/16 v4, 0x6c

    .line 76
    .line 77
    if-ne v2, v4, :cond_2

    .line 78
    .line 79
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

    .line 80
    .line 81
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    invoke-virtual {v2, v8}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_2

    .line 90
    .line 91
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_2
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    const/16 v4, 0x2e

    .line 100
    .line 101
    if-ne v2, v4, :cond_3

    .line 102
    .line 103
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 104
    .line 105
    .line 106
    :goto_1
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-lt v2, v6, :cond_4

    .line 111
    .line 112
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-gt v2, v5, :cond_4

    .line 117
    .line 118
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

    .line 119
    .line 120
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    invoke-virtual {v2, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_4

    .line 129
    .line 130
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mDIGIT(Z)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_3
    sget-object v1, Lantlr/actions/csharp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

    .line 135
    .line 136
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    invoke-virtual {v1, v2}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-eqz v1, :cond_6

    .line 145
    .line 146
    :cond_4
    :goto_2
    if-eqz p1, :cond_5

    .line 147
    .line 148
    const/16 p1, 0x1b

    .line 149
    .line 150
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    new-instance v1, Ljava/lang/String;

    .line 155
    .line 156
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 157
    .line 158
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 163
    .line 164
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    sub-int/2addr v3, v0

    .line 169
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_5
    const/4 p1, 0x0

    .line 177
    :goto_3
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 178
    .line 179
    return-void

    .line 180
    :cond_6
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 181
    .line 182
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 195
    .line 196
    .line 197
    move-result v3

    .line 198
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 199
    .line 200
    .line 201
    throw p1

    .line 202
    :cond_7
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 203
    .line 204
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 221
    .line 222
    .line 223
    throw p1
.end method

.method public final mML_COMMENT(Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "/*"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/16 v3, 0x2a

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    if-ne v2, v3, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/16 v3, 0x2f

    .line 27
    .line 28
    if-ne v2, v3, :cond_0

    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/16 v3, 0xa

    .line 37
    .line 38
    const/16 v5, 0xd

    .line 39
    .line 40
    const/16 v6, 0xff

    .line 41
    .line 42
    const/4 v7, 0x3

    .line 43
    if-ne v2, v5, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-ne v2, v3, :cond_1

    .line 50
    .line 51
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-lt v2, v7, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-gt v2, v6, :cond_1

    .line 62
    .line 63
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-ne v2, v5, :cond_2

    .line 78
    .line 79
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-lt v2, v7, :cond_2

    .line 84
    .line 85
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-gt v2, v6, :cond_2

    .line 90
    .line 91
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-lt v2, v7, :cond_2

    .line 96
    .line 97
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-gt v2, v6, :cond_2

    .line 102
    .line 103
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-ne v2, v3, :cond_3

    .line 115
    .line 116
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-lt v2, v7, :cond_3

    .line 121
    .line 122
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-gt v2, v6, :cond_3

    .line 127
    .line 128
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-lt v2, v7, :cond_3

    .line 133
    .line 134
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-gt v2, v6, :cond_3

    .line 139
    .line 140
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 144
    .line 145
    .line 146
    goto/16 :goto_0

    .line 147
    .line 148
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-lt v2, v7, :cond_4

    .line 153
    .line 154
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-gt v1, v6, :cond_4

    .line 159
    .line 160
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-lt v1, v7, :cond_4

    .line 165
    .line 166
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-gt v1, v6, :cond_4

    .line 171
    .line 172
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    if-lt v1, v7, :cond_4

    .line 177
    .line 178
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->LA(I)C

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-gt v1, v6, :cond_4

    .line 183
    .line 184
    const v1, 0xffff

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 188
    .line 189
    .line 190
    goto/16 :goto_0

    .line 191
    .line 192
    :cond_4
    :goto_1
    const-string v1, "*/"

    .line 193
    .line 194
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    if-eqz p1, :cond_5

    .line 198
    .line 199
    const/16 p1, 0x15

    .line 200
    .line 201
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    new-instance v1, Ljava/lang/String;

    .line 206
    .line 207
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 208
    .line 209
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 214
    .line 215
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    sub-int/2addr v3, v0

    .line 220
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_5
    const/4 p1, 0x0

    .line 228
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 229
    .line 230
    return-void
.end method

.method public final mSL_COMMENT(Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "//"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x2

    .line 18
    const/16 v4, 0xd

    .line 19
    .line 20
    const/16 v5, 0xa

    .line 21
    .line 22
    if-eq v2, v5, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-ne v2, v4, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v6, 0x3

    .line 36
    if-lt v2, v6, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    const/16 v7, 0xff

    .line 43
    .line 44
    if-gt v2, v7, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-lt v2, v6, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-gt v2, v7, :cond_1

    .line 57
    .line 58
    const v1, 0xffff

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    :goto_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-ne v2, v4, :cond_2

    .line 70
    .line 71
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-ne v2, v5, :cond_2

    .line 76
    .line 77
    const-string v1, "\r\n"

    .line 78
    .line 79
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-ne v2, v5, :cond_3

    .line 88
    .line 89
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-ne v2, v4, :cond_5

    .line 98
    .line 99
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 100
    .line 101
    .line 102
    :goto_2
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 103
    .line 104
    .line 105
    if-eqz p1, :cond_4

    .line 106
    .line 107
    const/16 p1, 0x14

    .line 108
    .line 109
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-instance v1, Ljava/lang/String;

    .line 114
    .line 115
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 116
    .line 117
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 122
    .line 123
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    sub-int/2addr v3, v0

    .line 128
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_4
    const/4 p1, 0x0

    .line 136
    :goto_3
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 137
    .line 138
    return-void

    .line 139
    :cond_5
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 140
    .line 141
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 158
    .line 159
    .line 160
    throw p1
.end method

.method public final mSTRING(Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x22

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    :goto_0
    const/4 v2, 0x1

    .line 13
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/16 v4, 0x5c

    .line 18
    .line 19
    if-ne v3, v4, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {p0, v2}, Lantlr/actions/csharp/ActionLexer;->mESC(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_7:Lantlr/collections/impl/BitSet;

    .line 27
    .line 28
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {v3, v2}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 43
    .line 44
    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    const/16 p1, 0x17

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v1, Ljava/lang/String;

    .line 54
    .line 55
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 56
    .line 57
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 62
    .line 63
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    sub-int/2addr v3, v0

    .line 68
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    const/4 p1, 0x0

    .line 76
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 77
    .line 78
    return-void
.end method

.method public final mSTUFF(Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0xa

    .line 13
    .line 14
    if-eq v2, v3, :cond_9

    .line 15
    .line 16
    const/16 v4, 0x22

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    if-eq v2, v4, :cond_8

    .line 20
    .line 21
    const/16 v4, 0x27

    .line 22
    .line 23
    if-eq v2, v4, :cond_7

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/16 v4, 0x2f

    .line 30
    .line 31
    const/4 v6, 0x2

    .line 32
    if-ne v2, v4, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/16 v7, 0x2a

    .line 39
    .line 40
    if-eq v2, v7, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-ne v2, v4, :cond_1

    .line 47
    .line 48
    :cond_0
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mCOMMENT(Z)V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const/16 v5, 0xd

    .line 58
    .line 59
    if-ne v2, v5, :cond_2

    .line 60
    .line 61
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-ne v2, v3, :cond_2

    .line 66
    .line 67
    const-string v1, "\r\n"

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_0

    .line 76
    .line 77
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    const/16 v3, 0x5c

    .line 82
    .line 83
    if-ne v2, v3, :cond_3

    .line 84
    .line 85
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    const/16 v7, 0x23

    .line 90
    .line 91
    if-ne v2, v7, :cond_3

    .line 92
    .line 93
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 97
    .line 98
    .line 99
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 100
    .line 101
    invoke-virtual {v1, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 105
    .line 106
    const-string v2, "#"

    .line 107
    .line 108
    invoke-virtual {v1, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-ne v2, v4, :cond_4

    .line 117
    .line 118
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 119
    .line 120
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-eqz v3, :cond_4

    .line 129
    .line 130
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Lantlr/collections/impl/BitSet;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-ne v2, v5, :cond_5

    .line 142
    .line 143
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_5
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 151
    .line 152
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    if-eqz v3, :cond_6

    .line 161
    .line 162
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Lantlr/collections/impl/BitSet;)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_6
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 167
    .line 168
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 185
    .line 186
    .line 187
    throw p1

    .line 188
    :cond_7
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mCHAR(Z)V

    .line 189
    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_8
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mSTRING(Z)V

    .line 193
    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_9
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 200
    .line 201
    .line 202
    :goto_0
    if-eqz p1, :cond_a

    .line 203
    .line 204
    const/4 p1, 0x5

    .line 205
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    new-instance v1, Ljava/lang/String;

    .line 210
    .line 211
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 212
    .line 213
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 218
    .line 219
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    sub-int/2addr v3, v0

    .line 224
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    goto :goto_1

    .line 231
    :cond_a
    const/4 p1, 0x0

    .line 232
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 233
    .line 234
    return-void
.end method

.method public final mTEXT_ARG(Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0x9

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/16 v5, 0xd

    .line 16
    .line 17
    if-eq v2, v3, :cond_0

    .line 18
    .line 19
    const/16 v3, 0xa

    .line 20
    .line 21
    if-eq v2, v3, :cond_0

    .line 22
    .line 23
    if-eq v2, v5, :cond_0

    .line 24
    .line 25
    const/16 v3, 0x20

    .line 26
    .line 27
    if-eq v2, v3, :cond_0

    .line 28
    .line 29
    const/16 v3, 0x22

    .line 30
    .line 31
    if-eq v2, v3, :cond_1

    .line 32
    .line 33
    const/16 v3, 0x24

    .line 34
    .line 35
    if-eq v2, v3, :cond_1

    .line 36
    .line 37
    const/16 v3, 0x27

    .line 38
    .line 39
    if-eq v2, v3, :cond_1

    .line 40
    .line 41
    const/16 v3, 0x2b

    .line 42
    .line 43
    if-eq v2, v3, :cond_1

    .line 44
    .line 45
    const/16 v3, 0x5f

    .line 46
    .line 47
    if-eq v2, v3, :cond_1

    .line 48
    .line 49
    packed-switch v2, :pswitch_data_0

    .line 50
    .line 51
    .line 52
    packed-switch v2, :pswitch_data_1

    .line 53
    .line 54
    .line 55
    packed-switch v2, :pswitch_data_2

    .line 56
    .line 57
    .line 58
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    throw p1

    .line 80
    :cond_0
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 81
    .line 82
    .line 83
    :cond_1
    :pswitch_0
    const/4 v2, 0x0

    .line 84
    :goto_0
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_11:Lantlr/collections/impl/BitSet;

    .line 85
    .line 86
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    invoke-virtual {v3, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-eqz v3, :cond_4

    .line 95
    .line 96
    const/4 v3, 0x2

    .line 97
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    const/4 v7, 0x3

    .line 102
    if-lt v6, v7, :cond_4

    .line 103
    .line 104
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    const/16 v7, 0xff

    .line 109
    .line 110
    if-gt v6, v7, :cond_4

    .line 111
    .line 112
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG_ELEMENT(Z)V

    .line 113
    .line 114
    .line 115
    sget-object v6, Lantlr/actions/csharp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 116
    .line 117
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    invoke-virtual {v6, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-eqz v6, :cond_2

    .line 126
    .line 127
    sget-object v6, Lantlr/actions/csharp/ActionLexer;->_tokenSet_12:Lantlr/collections/impl/BitSet;

    .line 128
    .line 129
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    invoke-virtual {v6, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-eqz v3, :cond_2

    .line 138
    .line 139
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_2
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_12:Lantlr/collections/impl/BitSet;

    .line 144
    .line 145
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    invoke-virtual {v3, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-eqz v3, :cond_3

    .line 154
    .line 155
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_3
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 159
    .line 160
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 177
    .line 178
    .line 179
    throw p1

    .line 180
    :cond_4
    if-lt v2, v1, :cond_6

    .line 181
    .line 182
    if-eqz p1, :cond_5

    .line 183
    .line 184
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    new-instance v1, Ljava/lang/String;

    .line 189
    .line 190
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 191
    .line 192
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 197
    .line 198
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    sub-int/2addr v3, v0

    .line 203
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_5
    const/4 p1, 0x0

    .line 211
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 212
    .line 213
    return-void

    .line 214
    :cond_6
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 215
    .line 216
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 233
    .line 234
    .line 235
    throw p1

    .line 236
    nop

    .line 237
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

    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    :pswitch_data_1
    .packed-switch 0x41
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    :pswitch_data_2
    .packed-switch 0x61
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final mTEXT_ARG_ELEMENT(Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0x22

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    if-eq v2, v3, :cond_4

    .line 16
    .line 17
    const/16 v3, 0x24

    .line 18
    .line 19
    if-eq v2, v3, :cond_3

    .line 20
    .line 21
    const/16 v3, 0x27

    .line 22
    .line 23
    if-eq v2, v3, :cond_2

    .line 24
    .line 25
    const/16 v3, 0x2b

    .line 26
    .line 27
    if-eq v2, v3, :cond_1

    .line 28
    .line 29
    const/16 v3, 0x5f

    .line 30
    .line 31
    if-eq v2, v3, :cond_0

    .line 32
    .line 33
    packed-switch v2, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    packed-switch v2, :pswitch_data_1

    .line 37
    .line 38
    .line 39
    packed-switch v2, :pswitch_data_2

    .line 40
    .line 41
    .line 42
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    throw p1

    .line 64
    :pswitch_0
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mINT_OR_FLOAT(Z)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    :pswitch_1
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG_ID_ELEMENT(Z)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mCHAR(Z)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ITEM(Z)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mSTRING(Z)V

    .line 85
    .line 86
    .line 87
    :goto_0
    if-eqz p1, :cond_5

    .line 88
    .line 89
    const/16 p1, 0xe

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    new-instance v1, Ljava/lang/String;

    .line 96
    .line 97
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 98
    .line 99
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 104
    .line 105
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    sub-int/2addr v3, v0

    .line 110
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    const/4 p1, 0x0

    .line 118
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 119
    .line 120
    return-void

    .line 121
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

    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    :pswitch_data_1
    .packed-switch 0x41
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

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
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    :pswitch_data_2
    .packed-switch 0x61
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public final mTEXT_ARG_ID_ELEMENT(Z)V
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mID(Z)V

    .line 9
    .line 10
    .line 11
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/4 v4, 0x2

    .line 22
    const/4 v5, 0x0

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_22:Lantlr/collections/impl/BitSet;

    .line 26
    .line 27
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    invoke-virtual {v3, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 38
    .line 39
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 44
    .line 45
    .line 46
    iget-object v6, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 47
    .line 48
    invoke-virtual {v6, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_22:Lantlr/collections/impl/BitSet;

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    invoke-virtual {v3, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_f

    .line 63
    .line 64
    :goto_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    const/16 v6, 0x9

    .line 69
    .line 70
    if-eq v3, v6, :cond_d

    .line 71
    .line 72
    const/16 v7, 0xa

    .line 73
    .line 74
    if-eq v3, v7, :cond_d

    .line 75
    .line 76
    const/16 v8, 0xd

    .line 77
    .line 78
    if-eq v3, v8, :cond_d

    .line 79
    .line 80
    const/16 v9, 0x20

    .line 81
    .line 82
    if-eq v3, v9, :cond_d

    .line 83
    .line 84
    const/16 v10, 0x22

    .line 85
    .line 86
    if-eq v3, v10, :cond_d

    .line 87
    .line 88
    const/16 v10, 0x24

    .line 89
    .line 90
    if-eq v3, v10, :cond_d

    .line 91
    .line 92
    const/16 v10, 0x5d

    .line 93
    .line 94
    if-eq v3, v10, :cond_d

    .line 95
    .line 96
    const/16 v11, 0x5f

    .line 97
    .line 98
    if-eq v3, v11, :cond_d

    .line 99
    .line 100
    const/16 v11, 0xff

    .line 101
    .line 102
    const/4 v12, 0x3

    .line 103
    packed-switch v3, :pswitch_data_0

    .line 104
    .line 105
    .line 106
    packed-switch v3, :pswitch_data_1

    .line 107
    .line 108
    .line 109
    packed-switch v3, :pswitch_data_2

    .line 110
    .line 111
    .line 112
    packed-switch v3, :pswitch_data_3

    .line 113
    .line 114
    .line 115
    packed-switch v3, :pswitch_data_4

    .line 116
    .line 117
    .line 118
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 119
    .line 120
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 137
    .line 138
    .line 139
    throw p1

    .line 140
    :pswitch_0
    const/4 v2, 0x0

    .line 141
    :goto_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    const/16 v13, 0x5b

    .line 146
    .line 147
    if-ne v3, v13, :cond_5

    .line 148
    .line 149
    invoke-virtual {p0, v13}, Lantlr/CharScanner;->match(C)V

    .line 150
    .line 151
    .line 152
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 153
    .line 154
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    invoke-virtual {v3, v13}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    if-eqz v3, :cond_1

    .line 163
    .line 164
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_24:Lantlr/collections/impl/BitSet;

    .line 165
    .line 166
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 167
    .line 168
    .line 169
    move-result v13

    .line 170
    invoke-virtual {v3, v13}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-eqz v3, :cond_1

    .line 175
    .line 176
    invoke-virtual {p0, v12}, Lantlr/CharScanner;->LA(I)C

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-lt v3, v12, :cond_1

    .line 181
    .line 182
    invoke-virtual {p0, v12}, Lantlr/CharScanner;->LA(I)C

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-gt v3, v11, :cond_1

    .line 187
    .line 188
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 189
    .line 190
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 195
    .line 196
    .line 197
    iget-object v13, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 198
    .line 199
    invoke-virtual {v13, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_1
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_24:Lantlr/collections/impl/BitSet;

    .line 204
    .line 205
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 206
    .line 207
    .line 208
    move-result v13

    .line 209
    invoke-virtual {v3, v13}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    if-eqz v3, :cond_4

    .line 214
    .line 215
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    if-lt v3, v12, :cond_4

    .line 220
    .line 221
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 222
    .line 223
    .line 224
    move-result v3

    .line 225
    if-gt v3, v11, :cond_4

    .line 226
    .line 227
    invoke-virtual {p0, v12}, Lantlr/CharScanner;->LA(I)C

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    if-lt v3, v12, :cond_4

    .line 232
    .line 233
    invoke-virtual {p0, v12}, Lantlr/CharScanner;->LA(I)C

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    if-gt v3, v11, :cond_4

    .line 238
    .line 239
    :goto_2
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG(Z)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    if-eq v3, v6, :cond_3

    .line 247
    .line 248
    if-eq v3, v7, :cond_3

    .line 249
    .line 250
    if-eq v3, v8, :cond_3

    .line 251
    .line 252
    if-eq v3, v9, :cond_3

    .line 253
    .line 254
    if-ne v3, v10, :cond_2

    .line 255
    .line 256
    goto :goto_3

    .line 257
    :cond_2
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 258
    .line 259
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 276
    .line 277
    .line 278
    throw p1

    .line 279
    :cond_3
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 280
    .line 281
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 282
    .line 283
    .line 284
    move-result v3

    .line 285
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 286
    .line 287
    .line 288
    iget-object v13, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 289
    .line 290
    invoke-virtual {v13, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 291
    .line 292
    .line 293
    :goto_3
    invoke-virtual {p0, v10}, Lantlr/CharScanner;->match(C)V

    .line 294
    .line 295
    .line 296
    add-int/lit8 v2, v2, 0x1

    .line 297
    .line 298
    goto/16 :goto_1

    .line 299
    .line 300
    :cond_4
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 301
    .line 302
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 311
    .line 312
    .line 313
    move-result v2

    .line 314
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 315
    .line 316
    .line 317
    move-result v3

    .line 318
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 319
    .line 320
    .line 321
    throw p1

    .line 322
    :cond_5
    if-lt v2, v1, :cond_6

    .line 323
    .line 324
    goto/16 :goto_7

    .line 325
    .line 326
    :cond_6
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 327
    .line 328
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 329
    .line 330
    .line 331
    move-result v0

    .line 332
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 341
    .line 342
    .line 343
    move-result v3

    .line 344
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 345
    .line 346
    .line 347
    throw p1

    .line 348
    :pswitch_1
    const/16 v1, 0x2e

    .line 349
    .line 350
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG_ID_ELEMENT(Z)V

    .line 354
    .line 355
    .line 356
    goto/16 :goto_7

    .line 357
    .line 358
    :pswitch_2
    const-string v1, "->"

    .line 359
    .line 360
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG_ID_ELEMENT(Z)V

    .line 364
    .line 365
    .line 366
    goto/16 :goto_7

    .line 367
    .line 368
    :pswitch_3
    const/16 v3, 0x28

    .line 369
    .line 370
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 374
    .line 375
    .line 376
    move-result v3

    .line 377
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 378
    .line 379
    .line 380
    move-result v2

    .line 381
    if-eqz v2, :cond_7

    .line 382
    .line 383
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_23:Lantlr/collections/impl/BitSet;

    .line 384
    .line 385
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 386
    .line 387
    .line 388
    move-result v3

    .line 389
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    if-eqz v2, :cond_7

    .line 394
    .line 395
    invoke-virtual {p0, v12}, Lantlr/CharScanner;->LA(I)C

    .line 396
    .line 397
    .line 398
    move-result v2

    .line 399
    if-lt v2, v12, :cond_7

    .line 400
    .line 401
    invoke-virtual {p0, v12}, Lantlr/CharScanner;->LA(I)C

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    if-gt v2, v11, :cond_7

    .line 406
    .line 407
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 408
    .line 409
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 414
    .line 415
    .line 416
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 417
    .line 418
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 419
    .line 420
    .line 421
    goto :goto_4

    .line 422
    :cond_7
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_23:Lantlr/collections/impl/BitSet;

    .line 423
    .line 424
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 425
    .line 426
    .line 427
    move-result v3

    .line 428
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    if-eqz v2, :cond_c

    .line 433
    .line 434
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 435
    .line 436
    .line 437
    move-result v2

    .line 438
    if-lt v2, v12, :cond_c

    .line 439
    .line 440
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 441
    .line 442
    .line 443
    move-result v2

    .line 444
    if-gt v2, v11, :cond_c

    .line 445
    .line 446
    :cond_8
    :goto_4
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_24:Lantlr/collections/impl/BitSet;

    .line 447
    .line 448
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 449
    .line 450
    .line 451
    move-result v3

    .line 452
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 453
    .line 454
    .line 455
    move-result v2

    .line 456
    if-eqz v2, :cond_9

    .line 457
    .line 458
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 459
    .line 460
    .line 461
    move-result v2

    .line 462
    if-lt v2, v12, :cond_9

    .line 463
    .line 464
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 465
    .line 466
    .line 467
    move-result v2

    .line 468
    if-gt v2, v11, :cond_9

    .line 469
    .line 470
    invoke-virtual {p0, v12}, Lantlr/CharScanner;->LA(I)C

    .line 471
    .line 472
    .line 473
    move-result v2

    .line 474
    if-lt v2, v12, :cond_9

    .line 475
    .line 476
    invoke-virtual {p0, v12}, Lantlr/CharScanner;->LA(I)C

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    if-gt v2, v11, :cond_9

    .line 481
    .line 482
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG(Z)V

    .line 483
    .line 484
    .line 485
    :goto_5
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 486
    .line 487
    .line 488
    move-result v2

    .line 489
    const/16 v3, 0x2c

    .line 490
    .line 491
    if-ne v2, v3, :cond_8

    .line 492
    .line 493
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 494
    .line 495
    .line 496
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG(Z)V

    .line 497
    .line 498
    .line 499
    goto :goto_5

    .line 500
    :cond_9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    const/16 v3, 0x29

    .line 505
    .line 506
    if-eq v2, v6, :cond_b

    .line 507
    .line 508
    if-eq v2, v7, :cond_b

    .line 509
    .line 510
    if-eq v2, v8, :cond_b

    .line 511
    .line 512
    if-eq v2, v9, :cond_b

    .line 513
    .line 514
    if-ne v2, v3, :cond_a

    .line 515
    .line 516
    goto :goto_6

    .line 517
    :cond_a
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 518
    .line 519
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 520
    .line 521
    .line 522
    move-result v0

    .line 523
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 528
    .line 529
    .line 530
    move-result v2

    .line 531
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 532
    .line 533
    .line 534
    move-result v3

    .line 535
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 536
    .line 537
    .line 538
    throw p1

    .line 539
    :cond_b
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 540
    .line 541
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 542
    .line 543
    .line 544
    move-result v1

    .line 545
    invoke-virtual {p0, v5}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 546
    .line 547
    .line 548
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 549
    .line 550
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 551
    .line 552
    .line 553
    :goto_6
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 554
    .line 555
    .line 556
    goto :goto_7

    .line 557
    :cond_c
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 558
    .line 559
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 560
    .line 561
    .line 562
    move-result v0

    .line 563
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v1

    .line 567
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 568
    .line 569
    .line 570
    move-result v2

    .line 571
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 572
    .line 573
    .line 574
    move-result v3

    .line 575
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 576
    .line 577
    .line 578
    throw p1

    .line 579
    :cond_d
    :goto_7
    :pswitch_4
    if-eqz p1, :cond_e

    .line 580
    .line 581
    const/16 p1, 0xf

    .line 582
    .line 583
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 584
    .line 585
    .line 586
    move-result-object p1

    .line 587
    new-instance v1, Ljava/lang/String;

    .line 588
    .line 589
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 590
    .line 591
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 592
    .line 593
    .line 594
    move-result-object v2

    .line 595
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 596
    .line 597
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 598
    .line 599
    .line 600
    move-result v3

    .line 601
    sub-int/2addr v3, v0

    .line 602
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 603
    .line 604
    .line 605
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    goto :goto_8

    .line 609
    :cond_e
    const/4 p1, 0x0

    .line 610
    :goto_8
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 611
    .line 612
    return-void

    .line 613
    :cond_f
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 614
    .line 615
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 616
    .line 617
    .line 618
    move-result v0

    .line 619
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 624
    .line 625
    .line 626
    move-result v2

    .line 627
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 628
    .line 629
    .line 630
    move-result v3

    .line 631
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 632
    .line 633
    .line 634
    throw p1

    .line 635
    :pswitch_data_0
    .packed-switch 0x27
        :pswitch_4
        :pswitch_3
        :pswitch_4
    .end packed-switch

    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    :pswitch_data_1
    .packed-switch 0x2b
        :pswitch_4
        :pswitch_4
        :pswitch_2
        :pswitch_1
    .end packed-switch

    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    :pswitch_data_2
    .packed-switch 0x30
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    :pswitch_data_3
    .packed-switch 0x41
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_0
    .end packed-switch

    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    :pswitch_data_4
    .packed-switch 0x61
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch
.end method

.method public final mTEXT_ITEM(Z)V
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 4
    .line 5
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const-string v4, ": unknown rule or bad lookahead computation"

    .line 15
    .line 16
    const/16 v5, 0xff

    .line 17
    .line 18
    const/16 v6, 0x46

    .line 19
    .line 20
    const-string v7, ")"

    .line 21
    .line 22
    const/16 v10, 0x20

    .line 23
    .line 24
    const/16 v11, 0xd

    .line 25
    .line 26
    const/16 v12, 0xa

    .line 27
    .line 28
    const/16 v13, 0x9

    .line 29
    .line 30
    const/4 v14, 0x3

    .line 31
    const/4 v15, 0x2

    .line 32
    const/16 v8, 0x28

    .line 33
    .line 34
    const/16 v16, 0x0

    .line 35
    .line 36
    const/16 v9, 0x24

    .line 37
    .line 38
    if-ne v3, v9, :cond_5

    .line 39
    .line 40
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-ne v3, v6, :cond_5

    .line 45
    .line 46
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->LA(I)C

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const/16 v6, 0x4f

    .line 51
    .line 52
    if-ne v3, v6, :cond_5

    .line 53
    .line 54
    const-string v3, "$FOLLOW"

    .line 55
    .line 56
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    invoke-virtual {v3, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 72
    .line 73
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    invoke-virtual {v3, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->LA(I)C

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-lt v3, v14, :cond_2

    .line 88
    .line 89
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->LA(I)C

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-gt v3, v5, :cond_2

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eq v3, v13, :cond_1

    .line 100
    .line 101
    if-eq v3, v12, :cond_1

    .line 102
    .line 103
    if-eq v3, v11, :cond_1

    .line 104
    .line 105
    if-eq v3, v10, :cond_1

    .line 106
    .line 107
    if-ne v3, v8, :cond_0

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_0
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 111
    .line 112
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 129
    .line 130
    .line 131
    throw v1

    .line 132
    :cond_1
    const/4 v3, 0x0

    .line 133
    invoke-virtual {v0, v3}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 134
    .line 135
    .line 136
    :goto_0
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG(Z)V

    .line 140
    .line 141
    .line 142
    iget-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 143
    .line 144
    const/16 v5, 0x29

    .line 145
    .line 146
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->match(C)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_2
    move-object/from16 v3, v16

    .line 151
    .line 152
    :goto_1
    iget-object v5, v0, Lantlr/actions/csharp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 153
    .line 154
    invoke-virtual {v5}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    if-eqz v3, :cond_3

    .line 159
    .line 160
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    :cond_3
    iget-object v3, v0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 165
    .line 166
    invoke-virtual {v3, v5, v2}, Lantlr/CodeGenerator;->getFOLLOWBitSet(Ljava/lang/String;I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    if-nez v2, :cond_4

    .line 171
    .line 172
    new-instance v2, Ljava/lang/StringBuffer;

    .line 173
    .line 174
    const-string v3, "$FOLLOW("

    .line 175
    .line 176
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v2, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->reportError(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    goto/16 :goto_8

    .line 196
    .line 197
    :cond_4
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 198
    .line 199
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 200
    .line 201
    .line 202
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 203
    .line 204
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_8

    .line 208
    .line 209
    :cond_5
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    if-ne v3, v9, :cond_b

    .line 214
    .line 215
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    const/16 v6, 0x46

    .line 220
    .line 221
    if-ne v3, v6, :cond_b

    .line 222
    .line 223
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->LA(I)C

    .line 224
    .line 225
    .line 226
    move-result v3

    .line 227
    const/16 v6, 0x49

    .line 228
    .line 229
    if-ne v3, v6, :cond_b

    .line 230
    .line 231
    const-string v3, "$FIRST"

    .line 232
    .line 233
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 237
    .line 238
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 239
    .line 240
    .line 241
    move-result v6

    .line 242
    invoke-virtual {v3, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    if-eqz v3, :cond_8

    .line 247
    .line 248
    sget-object v3, Lantlr/actions/csharp/ActionLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 249
    .line 250
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    invoke-virtual {v3, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    if-eqz v3, :cond_8

    .line 259
    .line 260
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->LA(I)C

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    if-lt v3, v14, :cond_8

    .line 265
    .line 266
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->LA(I)C

    .line 267
    .line 268
    .line 269
    move-result v3

    .line 270
    if-gt v3, v5, :cond_8

    .line 271
    .line 272
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 273
    .line 274
    .line 275
    move-result v3

    .line 276
    if-eq v3, v13, :cond_7

    .line 277
    .line 278
    if-eq v3, v12, :cond_7

    .line 279
    .line 280
    if-eq v3, v11, :cond_7

    .line 281
    .line 282
    if-eq v3, v10, :cond_7

    .line 283
    .line 284
    if-ne v3, v8, :cond_6

    .line 285
    .line 286
    goto :goto_2

    .line 287
    :cond_6
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 288
    .line 289
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 298
    .line 299
    .line 300
    move-result v4

    .line 301
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 306
    .line 307
    .line 308
    throw v1

    .line 309
    :cond_7
    const/4 v3, 0x0

    .line 310
    invoke-virtual {v0, v3}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 311
    .line 312
    .line 313
    :goto_2
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG(Z)V

    .line 317
    .line 318
    .line 319
    iget-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 320
    .line 321
    const/16 v5, 0x29

    .line 322
    .line 323
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->match(C)V

    .line 324
    .line 325
    .line 326
    goto :goto_3

    .line 327
    :cond_8
    move-object/from16 v3, v16

    .line 328
    .line 329
    :goto_3
    iget-object v5, v0, Lantlr/actions/csharp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 330
    .line 331
    invoke-virtual {v5}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v5

    .line 335
    if-eqz v3, :cond_9

    .line 336
    .line 337
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v5

    .line 341
    :cond_9
    iget-object v3, v0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 342
    .line 343
    invoke-virtual {v3, v5, v2}, Lantlr/CodeGenerator;->getFIRSTBitSet(Ljava/lang/String;I)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    if-nez v2, :cond_a

    .line 348
    .line 349
    new-instance v2, Ljava/lang/StringBuffer;

    .line 350
    .line 351
    const-string v3, "$FIRST("

    .line 352
    .line 353
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v2, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->reportError(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    goto/16 :goto_8

    .line 373
    .line 374
    :cond_a
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 375
    .line 376
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 377
    .line 378
    .line 379
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 380
    .line 381
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    goto/16 :goto_8

    .line 385
    .line 386
    :cond_b
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 387
    .line 388
    .line 389
    move-result v3

    .line 390
    if-ne v3, v9, :cond_e

    .line 391
    .line 392
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 393
    .line 394
    .line 395
    move-result v3

    .line 396
    const/16 v4, 0x61

    .line 397
    .line 398
    if-ne v3, v4, :cond_e

    .line 399
    .line 400
    const-string v3, "$append"

    .line 401
    .line 402
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 406
    .line 407
    .line 408
    move-result v3

    .line 409
    if-eq v3, v13, :cond_d

    .line 410
    .line 411
    if-eq v3, v12, :cond_d

    .line 412
    .line 413
    if-eq v3, v11, :cond_d

    .line 414
    .line 415
    if-eq v3, v10, :cond_d

    .line 416
    .line 417
    if-ne v3, v8, :cond_c

    .line 418
    .line 419
    goto :goto_4

    .line 420
    :cond_c
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 421
    .line 422
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 423
    .line 424
    .line 425
    move-result v2

    .line 426
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v3

    .line 430
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 435
    .line 436
    .line 437
    move-result v5

    .line 438
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 439
    .line 440
    .line 441
    throw v1

    .line 442
    :cond_d
    const/4 v3, 0x0

    .line 443
    invoke-virtual {v0, v3}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 444
    .line 445
    .line 446
    :goto_4
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG(Z)V

    .line 450
    .line 451
    .line 452
    iget-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 453
    .line 454
    const/16 v3, 0x29

    .line 455
    .line 456
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 457
    .line 458
    .line 459
    new-instance v3, Ljava/lang/StringBuffer;

    .line 460
    .line 461
    const-string v4, "text.Append("

    .line 462
    .line 463
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 471
    .line 472
    .line 473
    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 474
    .line 475
    .line 476
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v2

    .line 480
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 481
    .line 482
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 483
    .line 484
    .line 485
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 486
    .line 487
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    goto/16 :goto_8

    .line 491
    .line 492
    :cond_e
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 493
    .line 494
    .line 495
    move-result v3

    .line 496
    if-ne v3, v9, :cond_18

    .line 497
    .line 498
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 499
    .line 500
    .line 501
    move-result v3

    .line 502
    const/16 v4, 0x73

    .line 503
    .line 504
    if-ne v3, v4, :cond_18

    .line 505
    .line 506
    const-string v3, "$set"

    .line 507
    .line 508
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 512
    .line 513
    .line 514
    move-result v3

    .line 515
    const/16 v4, 0x54

    .line 516
    .line 517
    if-ne v3, v4, :cond_11

    .line 518
    .line 519
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 520
    .line 521
    .line 522
    move-result v3

    .line 523
    const/16 v5, 0x65

    .line 524
    .line 525
    if-ne v3, v5, :cond_11

    .line 526
    .line 527
    const-string v3, "Text"

    .line 528
    .line 529
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 530
    .line 531
    .line 532
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    if-eq v3, v13, :cond_10

    .line 537
    .line 538
    if-eq v3, v12, :cond_10

    .line 539
    .line 540
    if-eq v3, v11, :cond_10

    .line 541
    .line 542
    if-eq v3, v10, :cond_10

    .line 543
    .line 544
    if-ne v3, v8, :cond_f

    .line 545
    .line 546
    goto :goto_5

    .line 547
    :cond_f
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 548
    .line 549
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v3

    .line 557
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 558
    .line 559
    .line 560
    move-result v4

    .line 561
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 562
    .line 563
    .line 564
    move-result v5

    .line 565
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 566
    .line 567
    .line 568
    throw v1

    .line 569
    :cond_10
    const/4 v3, 0x0

    .line 570
    invoke-virtual {v0, v3}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 571
    .line 572
    .line 573
    :goto_5
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 574
    .line 575
    .line 576
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG(Z)V

    .line 577
    .line 578
    .line 579
    iget-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 580
    .line 581
    const/16 v3, 0x29

    .line 582
    .line 583
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 584
    .line 585
    .line 586
    new-instance v3, Ljava/lang/StringBuffer;

    .line 587
    .line 588
    const-string v4, "text.Length = _begin; text.Append("

    .line 589
    .line 590
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 598
    .line 599
    .line 600
    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 601
    .line 602
    .line 603
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v2

    .line 607
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 608
    .line 609
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 610
    .line 611
    .line 612
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 613
    .line 614
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    goto/16 :goto_8

    .line 618
    .line 619
    :cond_11
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 620
    .line 621
    .line 622
    move-result v3

    .line 623
    if-ne v3, v4, :cond_14

    .line 624
    .line 625
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 626
    .line 627
    .line 628
    move-result v3

    .line 629
    const/16 v5, 0x6f

    .line 630
    .line 631
    if-ne v3, v5, :cond_14

    .line 632
    .line 633
    const-string v3, "Token"

    .line 634
    .line 635
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 636
    .line 637
    .line 638
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 639
    .line 640
    .line 641
    move-result v3

    .line 642
    if-eq v3, v13, :cond_13

    .line 643
    .line 644
    if-eq v3, v12, :cond_13

    .line 645
    .line 646
    if-eq v3, v11, :cond_13

    .line 647
    .line 648
    if-eq v3, v10, :cond_13

    .line 649
    .line 650
    if-ne v3, v8, :cond_12

    .line 651
    .line 652
    goto :goto_6

    .line 653
    :cond_12
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 654
    .line 655
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 656
    .line 657
    .line 658
    move-result v2

    .line 659
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    move-result-object v3

    .line 663
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 664
    .line 665
    .line 666
    move-result v4

    .line 667
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 668
    .line 669
    .line 670
    move-result v5

    .line 671
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 672
    .line 673
    .line 674
    throw v1

    .line 675
    :cond_13
    const/4 v3, 0x0

    .line 676
    invoke-virtual {v0, v3}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 677
    .line 678
    .line 679
    :goto_6
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 680
    .line 681
    .line 682
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG(Z)V

    .line 683
    .line 684
    .line 685
    iget-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 686
    .line 687
    const/16 v3, 0x29

    .line 688
    .line 689
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 690
    .line 691
    .line 692
    new-instance v3, Ljava/lang/StringBuffer;

    .line 693
    .line 694
    const-string v4, "_token = "

    .line 695
    .line 696
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 697
    .line 698
    .line 699
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v2

    .line 703
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 704
    .line 705
    .line 706
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 707
    .line 708
    .line 709
    move-result-object v2

    .line 710
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 711
    .line 712
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 713
    .line 714
    .line 715
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 716
    .line 717
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 718
    .line 719
    .line 720
    goto/16 :goto_8

    .line 721
    .line 722
    :cond_14
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 723
    .line 724
    .line 725
    move-result v3

    .line 726
    if-ne v3, v4, :cond_17

    .line 727
    .line 728
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 729
    .line 730
    .line 731
    move-result v3

    .line 732
    const/16 v4, 0x79

    .line 733
    .line 734
    if-ne v3, v4, :cond_17

    .line 735
    .line 736
    const-string v3, "Type"

    .line 737
    .line 738
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 739
    .line 740
    .line 741
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 742
    .line 743
    .line 744
    move-result v3

    .line 745
    if-eq v3, v13, :cond_16

    .line 746
    .line 747
    if-eq v3, v12, :cond_16

    .line 748
    .line 749
    if-eq v3, v11, :cond_16

    .line 750
    .line 751
    if-eq v3, v10, :cond_16

    .line 752
    .line 753
    if-ne v3, v8, :cond_15

    .line 754
    .line 755
    goto :goto_7

    .line 756
    :cond_15
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 757
    .line 758
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 759
    .line 760
    .line 761
    move-result v2

    .line 762
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v3

    .line 766
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 767
    .line 768
    .line 769
    move-result v4

    .line 770
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 771
    .line 772
    .line 773
    move-result v5

    .line 774
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 775
    .line 776
    .line 777
    throw v1

    .line 778
    :cond_16
    const/4 v3, 0x0

    .line 779
    invoke-virtual {v0, v3}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 780
    .line 781
    .line 782
    :goto_7
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 783
    .line 784
    .line 785
    invoke-virtual {v0, v2}, Lantlr/actions/csharp/ActionLexer;->mTEXT_ARG(Z)V

    .line 786
    .line 787
    .line 788
    iget-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 789
    .line 790
    const/16 v3, 0x29

    .line 791
    .line 792
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 793
    .line 794
    .line 795
    new-instance v3, Ljava/lang/StringBuffer;

    .line 796
    .line 797
    const-string v4, "_ttype = "

    .line 798
    .line 799
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 800
    .line 801
    .line 802
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    move-result-object v2

    .line 806
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 807
    .line 808
    .line 809
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 810
    .line 811
    .line 812
    move-result-object v2

    .line 813
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 814
    .line 815
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 816
    .line 817
    .line 818
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 819
    .line 820
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 821
    .line 822
    .line 823
    goto :goto_8

    .line 824
    :cond_17
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 825
    .line 826
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 827
    .line 828
    .line 829
    move-result v2

    .line 830
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 831
    .line 832
    .line 833
    move-result-object v3

    .line 834
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 835
    .line 836
    .line 837
    move-result v4

    .line 838
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 839
    .line 840
    .line 841
    move-result v5

    .line 842
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 843
    .line 844
    .line 845
    throw v1

    .line 846
    :cond_18
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 847
    .line 848
    .line 849
    move-result v3

    .line 850
    if-ne v3, v9, :cond_1a

    .line 851
    .line 852
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 853
    .line 854
    .line 855
    move-result v3

    .line 856
    const/16 v4, 0x67

    .line 857
    .line 858
    if-ne v3, v4, :cond_1a

    .line 859
    .line 860
    const-string v2, "$getText"

    .line 861
    .line 862
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 863
    .line 864
    .line 865
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 866
    .line 867
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 868
    .line 869
    .line 870
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 871
    .line 872
    const-string v3, "text.ToString(_begin, text.Length-_begin)"

    .line 873
    .line 874
    invoke-virtual {v2, v3}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 875
    .line 876
    .line 877
    :goto_8
    if-eqz p1, :cond_19

    .line 878
    .line 879
    const/4 v2, 0x7

    .line 880
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 881
    .line 882
    .line 883
    move-result-object v2

    .line 884
    new-instance v3, Ljava/lang/String;

    .line 885
    .line 886
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 887
    .line 888
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 889
    .line 890
    .line 891
    move-result-object v4

    .line 892
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 893
    .line 894
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 895
    .line 896
    .line 897
    move-result v5

    .line 898
    sub-int/2addr v5, v1

    .line 899
    invoke-direct {v3, v4, v1, v5}, Ljava/lang/String;-><init>([CII)V

    .line 900
    .line 901
    .line 902
    invoke-virtual {v2, v3}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 903
    .line 904
    .line 905
    goto :goto_9

    .line 906
    :cond_19
    move-object/from16 v2, v16

    .line 907
    .line 908
    :goto_9
    iput-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 909
    .line 910
    return-void

    .line 911
    :cond_1a
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 912
    .line 913
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 914
    .line 915
    .line 916
    move-result v2

    .line 917
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 918
    .line 919
    .line 920
    move-result-object v3

    .line 921
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 922
    .line 923
    .line 924
    move-result v4

    .line 925
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 926
    .line 927
    .line 928
    move-result v5

    .line 929
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 930
    .line 931
    .line 932
    throw v1
.end method

.method public final mTREE(Z)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 4
    .line 5
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    new-instance v2, Lantlr/collections/impl/Vector;

    .line 10
    .line 11
    const/16 v3, 0xa

    .line 12
    .line 13
    invoke-direct {v2, v3}, Lantlr/collections/impl/Vector;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 17
    .line 18
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/16 v5, 0x28

    .line 23
    .line 24
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->match(C)V

    .line 25
    .line 26
    .line 27
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 28
    .line 29
    invoke-virtual {v6, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    const/16 v7, 0x23

    .line 38
    .line 39
    const/16 v8, 0x22

    .line 40
    .line 41
    const/16 v9, 0x5f

    .line 42
    .line 43
    const/4 v10, 0x0

    .line 44
    const/16 v11, 0x20

    .line 45
    .line 46
    const/16 v12, 0xd

    .line 47
    .line 48
    const/16 v13, 0x9

    .line 49
    .line 50
    if-eq v6, v13, :cond_0

    .line 51
    .line 52
    if-eq v6, v3, :cond_0

    .line 53
    .line 54
    if-eq v6, v12, :cond_0

    .line 55
    .line 56
    if-eq v6, v11, :cond_0

    .line 57
    .line 58
    if-eq v6, v5, :cond_1

    .line 59
    .line 60
    if-eq v6, v9, :cond_1

    .line 61
    .line 62
    if-eq v6, v8, :cond_1

    .line 63
    .line 64
    if-eq v6, v7, :cond_1

    .line 65
    .line 66
    packed-switch v6, :pswitch_data_0

    .line 67
    .line 68
    .line 69
    packed-switch v6, :pswitch_data_1

    .line 70
    .line 71
    .line 72
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 73
    .line 74
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 91
    .line 92
    .line 93
    throw v1

    .line 94
    :cond_0
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 95
    .line 96
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    invoke-virtual {v0, v10}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 101
    .line 102
    .line 103
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 104
    .line 105
    invoke-virtual {v14, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 106
    .line 107
    .line 108
    :cond_1
    :pswitch_0
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 109
    .line 110
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    invoke-virtual {v0, v4}, Lantlr/actions/csharp/ActionLexer;->mTREE_ELEMENT(Z)V

    .line 115
    .line 116
    .line 117
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 118
    .line 119
    invoke-virtual {v14, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 120
    .line 121
    .line 122
    iget-object v6, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 123
    .line 124
    iget-object v14, v0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 125
    .line 126
    invoke-virtual {v6}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    invoke-virtual {v14, v6}, Lantlr/CodeGenerator;->processStringForASTConstructor(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v2, v6}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    const/16 v14, 0x29

    .line 142
    .line 143
    const/16 v15, 0x2c

    .line 144
    .line 145
    if-eq v6, v13, :cond_3

    .line 146
    .line 147
    if-eq v6, v3, :cond_3

    .line 148
    .line 149
    if-eq v6, v12, :cond_3

    .line 150
    .line 151
    if-eq v6, v11, :cond_3

    .line 152
    .line 153
    if-eq v6, v14, :cond_4

    .line 154
    .line 155
    if-ne v6, v15, :cond_2

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_2
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 159
    .line 160
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 177
    .line 178
    .line 179
    throw v1

    .line 180
    :cond_3
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 181
    .line 182
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    invoke-virtual {v0, v10}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 187
    .line 188
    .line 189
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 190
    .line 191
    invoke-virtual {v14, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 192
    .line 193
    .line 194
    :cond_4
    :goto_0
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    if-ne v6, v15, :cond_9

    .line 199
    .line 200
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 201
    .line 202
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->match(C)V

    .line 207
    .line 208
    .line 209
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 210
    .line 211
    invoke-virtual {v14, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 215
    .line 216
    .line 217
    move-result v6

    .line 218
    if-eq v6, v13, :cond_5

    .line 219
    .line 220
    if-eq v6, v3, :cond_5

    .line 221
    .line 222
    if-eq v6, v12, :cond_5

    .line 223
    .line 224
    if-eq v6, v11, :cond_5

    .line 225
    .line 226
    if-eq v6, v5, :cond_6

    .line 227
    .line 228
    if-eq v6, v9, :cond_6

    .line 229
    .line 230
    if-eq v6, v8, :cond_6

    .line 231
    .line 232
    if-eq v6, v7, :cond_6

    .line 233
    .line 234
    packed-switch v6, :pswitch_data_2

    .line 235
    .line 236
    .line 237
    packed-switch v6, :pswitch_data_3

    .line 238
    .line 239
    .line 240
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 241
    .line 242
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 255
    .line 256
    .line 257
    move-result v5

    .line 258
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 259
    .line 260
    .line 261
    throw v1

    .line 262
    :cond_5
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 263
    .line 264
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    invoke-virtual {v0, v10}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 269
    .line 270
    .line 271
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 272
    .line 273
    invoke-virtual {v14, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 274
    .line 275
    .line 276
    :cond_6
    :pswitch_1
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 277
    .line 278
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 279
    .line 280
    .line 281
    move-result v6

    .line 282
    invoke-virtual {v0, v4}, Lantlr/actions/csharp/ActionLexer;->mTREE_ELEMENT(Z)V

    .line 283
    .line 284
    .line 285
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 286
    .line 287
    invoke-virtual {v14, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 288
    .line 289
    .line 290
    iget-object v6, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 291
    .line 292
    iget-object v14, v0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 293
    .line 294
    invoke-virtual {v6}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    invoke-virtual {v14, v6}, Lantlr/CodeGenerator;->processStringForASTConstructor(Ljava/lang/String;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    invoke-virtual {v2, v6}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 306
    .line 307
    .line 308
    move-result v6

    .line 309
    if-eq v6, v13, :cond_8

    .line 310
    .line 311
    if-eq v6, v3, :cond_8

    .line 312
    .line 313
    if-eq v6, v12, :cond_8

    .line 314
    .line 315
    if-eq v6, v11, :cond_8

    .line 316
    .line 317
    const/16 v14, 0x29

    .line 318
    .line 319
    if-eq v6, v14, :cond_4

    .line 320
    .line 321
    if-ne v6, v15, :cond_7

    .line 322
    .line 323
    goto/16 :goto_0

    .line 324
    .line 325
    :cond_7
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 326
    .line 327
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 328
    .line 329
    .line 330
    move-result v2

    .line 331
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 340
    .line 341
    .line 342
    move-result v5

    .line 343
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 344
    .line 345
    .line 346
    throw v1

    .line 347
    :cond_8
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 348
    .line 349
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 350
    .line 351
    .line 352
    move-result v6

    .line 353
    invoke-virtual {v0, v10}, Lantlr/actions/csharp/ActionLexer;->mWS(Z)V

    .line 354
    .line 355
    .line 356
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 357
    .line 358
    invoke-virtual {v14, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 359
    .line 360
    .line 361
    goto/16 :goto_0

    .line 362
    .line 363
    :cond_9
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 364
    .line 365
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 366
    .line 367
    .line 368
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 369
    .line 370
    iget-object v4, v0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 371
    .line 372
    invoke-virtual {v4, v2}, Lantlr/CodeGenerator;->getASTCreateString(Lantlr/collections/impl/Vector;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 380
    .line 381
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 382
    .line 383
    .line 384
    move-result v2

    .line 385
    const/16 v3, 0x29

    .line 386
    .line 387
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 388
    .line 389
    .line 390
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 391
    .line 392
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 393
    .line 394
    .line 395
    if-eqz p1, :cond_a

    .line 396
    .line 397
    const/16 v2, 0x8

    .line 398
    .line 399
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    new-instance v3, Ljava/lang/String;

    .line 404
    .line 405
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 406
    .line 407
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 408
    .line 409
    .line 410
    move-result-object v4

    .line 411
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 412
    .line 413
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 414
    .line 415
    .line 416
    move-result v5

    .line 417
    sub-int/2addr v5, v1

    .line 418
    invoke-direct {v3, v4, v1, v5}, Ljava/lang/String;-><init>([CII)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v2, v3}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    goto :goto_1

    .line 425
    :cond_a
    const/4 v2, 0x0

    .line 426
    :goto_1
    iput-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 427
    .line 428
    return-void

    .line 429
    :pswitch_data_0
    .packed-switch 0x41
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    :pswitch_data_1
    .packed-switch 0x61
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 488
    .line 489
    .line 490
    .line 491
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
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    :pswitch_data_2
    .packed-switch 0x41
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    :pswitch_data_3
    .packed-switch 0x61
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public final mTREE_ELEMENT(Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0x22

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    if-eq v2, v3, :cond_7

    .line 17
    .line 18
    const/16 v3, 0x28

    .line 19
    .line 20
    if-eq v2, v3, :cond_6

    .line 21
    .line 22
    const/16 v6, 0x5f

    .line 23
    .line 24
    if-eq v2, v6, :cond_5

    .line 25
    .line 26
    packed-switch v2, :pswitch_data_0

    .line 27
    .line 28
    .line 29
    packed-switch v2, :pswitch_data_1

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/4 v6, 0x2

    .line 37
    const/16 v7, 0x23

    .line 38
    .line 39
    if-ne v2, v7, :cond_0

    .line 40
    .line 41
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-ne v2, v3, :cond_0

    .line 46
    .line 47
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 48
    .line 49
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 54
    .line 55
    .line 56
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 57
    .line 58
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mTREE(Z)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-ne v2, v7, :cond_1

    .line 71
    .line 72
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    const/16 v3, 0x5b

    .line 77
    .line 78
    if-ne v2, v3, :cond_1

    .line 79
    .line 80
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 81
    .line 82
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 87
    .line 88
    .line 89
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 90
    .line 91
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mAST_CONSTRUCTOR(Z)V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_0

    .line 98
    .line 99
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-ne v2, v7, :cond_2

    .line 104
    .line 105
    sget-object v2, Lantlr/actions/csharp/ActionLexer;->_tokenSet_13:Lantlr/collections/impl/BitSet;

    .line 106
    .line 107
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_2

    .line 116
    .line 117
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 118
    .line 119
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 124
    .line 125
    .line 126
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 127
    .line 128
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, v1}, Lantlr/actions/csharp/ActionLexer;->mID_ELEMENT(Z)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    iget-object v2, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 136
    .line 137
    if-nez v1, :cond_8

    .line 138
    .line 139
    iget-object v1, p0, Lantlr/actions/csharp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 140
    .line 141
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v1, v2, v5}, Lantlr/CodeGenerator;->mapTreeId(Ljava/lang/String;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    if-eqz v1, :cond_8

    .line 150
    .line 151
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 152
    .line 153
    invoke-virtual {v2, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 154
    .line 155
    .line 156
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 157
    .line 158
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-ne v2, v7, :cond_4

    .line 167
    .line 168
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-ne v2, v7, :cond_4

    .line 173
    .line 174
    const-string v1, "##"

    .line 175
    .line 176
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    iget-object v2, p0, Lantlr/actions/csharp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 180
    .line 181
    if-eqz v2, :cond_3

    .line 182
    .line 183
    new-instance v1, Ljava/lang/StringBuffer;

    .line 184
    .line 185
    invoke-virtual {v2}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    const-string v2, "_AST"

    .line 197
    .line 198
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 206
    .line 207
    invoke-virtual {v2, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 208
    .line 209
    .line 210
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 211
    .line 212
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    goto :goto_0

    .line 216
    :cond_3
    const-string v2, "\"##\" not valid in this context"

    .line 217
    .line 218
    invoke-virtual {p0, v2}, Lantlr/actions/csharp/ActionLexer;->reportError(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 222
    .line 223
    invoke-virtual {v2, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 224
    .line 225
    .line 226
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 227
    .line 228
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    goto :goto_0

    .line 232
    :cond_4
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 233
    .line 234
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 251
    .line 252
    .line 253
    throw p1

    .line 254
    :pswitch_0
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mAST_CONSTRUCTOR(Z)V

    .line 255
    .line 256
    .line 257
    goto :goto_0

    .line 258
    :cond_5
    :pswitch_1
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mID_ELEMENT(Z)Z

    .line 259
    .line 260
    .line 261
    goto :goto_0

    .line 262
    :cond_6
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mTREE(Z)V

    .line 263
    .line 264
    .line 265
    goto :goto_0

    .line 266
    :cond_7
    invoke-virtual {p0, v4}, Lantlr/actions/csharp/ActionLexer;->mSTRING(Z)V

    .line 267
    .line 268
    .line 269
    :cond_8
    :goto_0
    if-eqz p1, :cond_9

    .line 270
    .line 271
    const/16 p1, 0x9

    .line 272
    .line 273
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    new-instance p1, Ljava/lang/String;

    .line 278
    .line 279
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 280
    .line 281
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 286
    .line 287
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    sub-int/2addr v2, v0

    .line 292
    invoke-direct {p1, v1, v0, v2}, Ljava/lang/String;-><init>([CII)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v5, p1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    :cond_9
    iput-object v5, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 299
    .line 300
    return-void

    .line 301
    :pswitch_data_0
    .packed-switch 0x41
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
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
    .line 358
    .line 359
    :pswitch_data_1
    .packed-switch 0x61
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public final mVAR_ASSIGN(Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x3d

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eq v3, v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lantlr/actions/csharp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v3, v1, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    iput-boolean v2, v1, Lantlr/ActionTransInfo;->assignToRoot:Z

    .line 28
    .line 29
    :cond_0
    if-eqz p1, :cond_1

    .line 30
    .line 31
    const/16 p1, 0x12

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v1, Ljava/lang/String;

    .line 38
    .line 39
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 40
    .line 41
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 46
    .line 47
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    sub-int/2addr v3, v0

    .line 52
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 p1, 0x0

    .line 60
    :goto_0
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 61
    .line 62
    return-void
.end method

.method public final mWS(Z)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    const/4 v2, 0x1

    .line 9
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/16 v4, 0xa

    .line 14
    .line 15
    const/16 v5, 0xd

    .line 16
    .line 17
    if-ne v3, v5, :cond_0

    .line 18
    .line 19
    const/4 v3, 0x2

    .line 20
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-ne v3, v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/16 v6, 0x20

    .line 41
    .line 42
    if-ne v3, v6, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->match(C)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    const/16 v6, 0x9

    .line 53
    .line 54
    if-ne v3, v6, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->match(C)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-ne v3, v5, :cond_3

    .line 65
    .line 66
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-ne v3, v4, :cond_4

    .line 78
    .line 79
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 83
    .line 84
    .line 85
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    if-lt v1, v2, :cond_6

    .line 89
    .line 90
    if-eqz p1, :cond_5

    .line 91
    .line 92
    const/16 p1, 0x1c

    .line 93
    .line 94
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    new-instance v1, Ljava/lang/String;

    .line 99
    .line 100
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 101
    .line 102
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 107
    .line 108
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    sub-int/2addr v3, v0

    .line 113
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_5
    const/4 p1, 0x0

    .line 121
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 122
    .line 123
    return-void

    .line 124
    :cond_6
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 125
    .line 126
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 143
    .line 144
    .line 145
    throw p1
.end method

.method public nextToken()Lantlr/Token;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    :goto_0
    invoke-virtual {p0}, Lantlr/CharScanner;->resetText()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    :try_start_0
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x3

    .line 10
    if-lt v1, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/16 v2, 0xff

    .line 17
    .line 18
    if-gt v1, v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lantlr/actions/csharp/ActionLexer;->mACTION(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :catch_0
    move-exception v0

    .line 25
    goto :goto_3

    .line 26
    :catch_1
    move-exception v0

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const v2, 0xffff

    .line 33
    .line 34
    .line 35
    if-ne v1, v2, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lantlr/CharScanner;->uponEOF()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 45
    .line 46
    :goto_1
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 47
    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v0}, Lantlr/Token;->getType()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iget-object v1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Lantlr/Token;->setType(I)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_2
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    invoke-direct {v1, v0, v2, v3, v4}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 82
    .line 83
    .line 84
    throw v1
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_0

    .line 85
    :goto_2
    :try_start_1
    new-instance v1, Lantlr/TokenStreamRecognitionException;

    .line 86
    .line 87
    invoke-direct {v1, v0}, Lantlr/TokenStreamRecognitionException;-><init>(Lantlr/RecognitionException;)V

    .line 88
    .line 89
    .line 90
    throw v1
    :try_end_1
    .catch Lantlr/CharStreamException; {:try_start_1 .. :try_end_1} :catch_0

    .line 91
    :goto_3
    instance-of v1, v0, Lantlr/CharStreamIOException;

    .line 92
    .line 93
    if-eqz v1, :cond_3

    .line 94
    .line 95
    new-instance v1, Lantlr/TokenStreamIOException;

    .line 96
    .line 97
    check-cast v0, Lantlr/CharStreamIOException;

    .line 98
    .line 99
    iget-object v0, v0, Lantlr/CharStreamIOException;->io:Ljava/io/IOException;

    .line 100
    .line 101
    invoke-direct {v1, v0}, Lantlr/TokenStreamIOException;-><init>(Ljava/io/IOException;)V

    .line 102
    .line 103
    .line 104
    throw v1

    .line 105
    :cond_3
    new-instance v1, Lantlr/TokenStreamException;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-direct {v1, v0}, Lantlr/TokenStreamException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw v1
.end method

.method public reportError(Lantlr/RecognitionException;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/actions/csharp/ActionLexer;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "Syntax error in action: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    move-result v2

    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    move-result v3

    invoke-virtual {v0, p1, v1, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    return-void
.end method

.method public reportError(Ljava/lang/String;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lantlr/actions/csharp/ActionLexer;->antlrTool:Lantlr/Tool;

    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    move-result v2

    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    move-result v3

    invoke-virtual {v0, p1, v1, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    return-void
.end method

.method public reportWarning(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/actions/csharp/ActionLexer;->antlrTool:Lantlr/Tool;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lantlr/actions/csharp/ActionLexer;->antlrTool:Lantlr/Tool;

    .line 14
    .line 15
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-virtual {v0, p1, v1, v2, v3}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public setLineOffset(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->setLine(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setTool(Lantlr/Tool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/actions/csharp/ActionLexer;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    return-void
.end method
