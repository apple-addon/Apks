.class public Lantlr/actions/cpp/ActionLexer;
.super Lantlr/CharScanner;
.source "SourceFile"

# interfaces
.implements Lantlr/actions/cpp/ActionLexerTokenTypes;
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
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_0()[J

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 11
    .line 12
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 13
    .line 14
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_1()[J

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 22
    .line 23
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 24
    .line 25
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_2()[J

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 33
    .line 34
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 35
    .line 36
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_3()[J

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 44
    .line 45
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 46
    .line 47
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_4()[J

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 52
    .line 53
    .line 54
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 55
    .line 56
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 57
    .line 58
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_5()[J

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 66
    .line 67
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 68
    .line 69
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_6()[J

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 74
    .line 75
    .line 76
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 77
    .line 78
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 79
    .line 80
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_7()[J

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 85
    .line 86
    .line 87
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_7:Lantlr/collections/impl/BitSet;

    .line 88
    .line 89
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 90
    .line 91
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_8()[J

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 96
    .line 97
    .line 98
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_8:Lantlr/collections/impl/BitSet;

    .line 99
    .line 100
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 101
    .line 102
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_9()[J

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 107
    .line 108
    .line 109
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_9:Lantlr/collections/impl/BitSet;

    .line 110
    .line 111
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 112
    .line 113
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_10()[J

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 118
    .line 119
    .line 120
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_10:Lantlr/collections/impl/BitSet;

    .line 121
    .line 122
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 123
    .line 124
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_11()[J

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 129
    .line 130
    .line 131
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_11:Lantlr/collections/impl/BitSet;

    .line 132
    .line 133
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 134
    .line 135
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_12()[J

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 140
    .line 141
    .line 142
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_12:Lantlr/collections/impl/BitSet;

    .line 143
    .line 144
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 145
    .line 146
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_13()[J

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 151
    .line 152
    .line 153
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_13:Lantlr/collections/impl/BitSet;

    .line 154
    .line 155
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 156
    .line 157
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_14()[J

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 162
    .line 163
    .line 164
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_14:Lantlr/collections/impl/BitSet;

    .line 165
    .line 166
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 167
    .line 168
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_15()[J

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 173
    .line 174
    .line 175
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_15:Lantlr/collections/impl/BitSet;

    .line 176
    .line 177
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 178
    .line 179
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_16()[J

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 184
    .line 185
    .line 186
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_16:Lantlr/collections/impl/BitSet;

    .line 187
    .line 188
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 189
    .line 190
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_17()[J

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 195
    .line 196
    .line 197
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_17:Lantlr/collections/impl/BitSet;

    .line 198
    .line 199
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 200
    .line 201
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_18()[J

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 206
    .line 207
    .line 208
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_18:Lantlr/collections/impl/BitSet;

    .line 209
    .line 210
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 211
    .line 212
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_19()[J

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 217
    .line 218
    .line 219
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_19:Lantlr/collections/impl/BitSet;

    .line 220
    .line 221
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 222
    .line 223
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_20()[J

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 228
    .line 229
    .line 230
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_20:Lantlr/collections/impl/BitSet;

    .line 231
    .line 232
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 233
    .line 234
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_21()[J

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 239
    .line 240
    .line 241
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_21:Lantlr/collections/impl/BitSet;

    .line 242
    .line 243
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 244
    .line 245
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_22()[J

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 250
    .line 251
    .line 252
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_22:Lantlr/collections/impl/BitSet;

    .line 253
    .line 254
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 255
    .line 256
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_23()[J

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 261
    .line 262
    .line 263
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_23:Lantlr/collections/impl/BitSet;

    .line 264
    .line 265
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 266
    .line 267
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_24()[J

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 272
    .line 273
    .line 274
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_24:Lantlr/collections/impl/BitSet;

    .line 275
    .line 276
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 277
    .line 278
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_25()[J

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 283
    .line 284
    .line 285
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_25:Lantlr/collections/impl/BitSet;

    .line 286
    .line 287
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 288
    .line 289
    invoke-static {}, Lantlr/actions/cpp/ActionLexer;->mk_tokenSet_26()[J

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 294
    .line 295
    .line 296
    sput-object v0, Lantlr/actions/cpp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

    .line 297
    .line 298
    return-void
.end method

.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 1

    .line 7
    new-instance v0, Lantlr/LexerSharedInputState;

    invoke-direct {v0, p1}, Lantlr/LexerSharedInputState;-><init>(Lantlr/InputBuffer;)V

    invoke-direct {p0, v0}, Lantlr/actions/cpp/ActionLexer;-><init>(Lantlr/LexerSharedInputState;)V

    return-void
.end method

.method public constructor <init>(Lantlr/LexerSharedInputState;)V
    .locals 0

    .line 8
    invoke-direct {p0, p1}, Lantlr/CharScanner;-><init>(Lantlr/LexerSharedInputState;)V

    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lantlr/actions/cpp/ActionLexer;->lineOffset:I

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

    invoke-direct {p0, v0}, Lantlr/actions/cpp/ActionLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/Reader;)V
    .locals 1

    .line 6
    new-instance v0, Lantlr/CharBuffer;

    invoke-direct {v0, p1}, Lantlr/CharBuffer;-><init>(Ljava/io/Reader;)V

    invoke-direct {p0, v0}, Lantlr/actions/cpp/ActionLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lantlr/RuleBlock;Lantlr/CodeGenerator;Lantlr/ActionTransInfo;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/io/StringReader;

    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lantlr/actions/cpp/ActionLexer;-><init>(Ljava/io/Reader;)V

    .line 2
    iput-object p2, p0, Lantlr/actions/cpp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 3
    iput-object p3, p0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 4
    iput-object p4, p0, Lantlr/actions/cpp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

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
    const-wide v2, 0x7ff089400000000L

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
    const-wide v2, 0x7ff1a9500002600L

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
    const-wide/high16 v2, 0x400000000000000L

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

.method private static final mk_tokenSet_13()[J
    .locals 4

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide v2, 0x3400ff0100002600L    # 3.3845454728352894E-58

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

.method private static final mk_tokenSet_14()[J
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
    const-wide v2, -0x4000000000000008L    # -1.9999999999999982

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
    const-wide v2, 0x7ff038d00002600L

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
    const-wide v2, 0x400010c00000000L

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
    const-wide v2, 0x7ffad8d00002600L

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
    const-wide v2, 0x7ff7b9500002600L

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
    const-wide v2, 0x7ff0a9500002600L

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
    const-wide v2, 0x7ff089500002600L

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
    const-wide v2, 0x7fffe9500002600L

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
    const-wide v2, 0x7ffbe9500002600L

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
    const-wide v2, 0x400000100002600L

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
    const-wide v2, 0x7ff099500002600L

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
    const-wide/high16 v2, 0x7ff000000000000L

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
    sget-object v4, Lantlr/actions/cpp/ActionLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mSTUFF(Z)V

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
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ITEM(Z)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mAST_ITEM(Z)V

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
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_19:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {v0, v8}, Lantlr/actions/cpp/ActionLexer;->mTREE_ELEMENT(Z)V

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
    invoke-virtual {v0, v8}, Lantlr/actions/cpp/ActionLexer;->mSTRING(Z)V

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
    invoke-virtual {v0, v8}, Lantlr/actions/cpp/ActionLexer;->mINT_OR_FLOAT(Z)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_2
    invoke-virtual {v0, v8}, Lantlr/actions/cpp/ActionLexer;->mCHAR(Z)V

    .line 129
    .line 130
    .line 131
    :goto_0
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_20:Lantlr/collections/impl/BitSet;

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
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_21:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {v0, v8}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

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
    invoke-virtual {v0, v8}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 338
    .line 339
    .line 340
    :cond_b
    :pswitch_1
    invoke-virtual {v0, v8}, Lantlr/actions/cpp/ActionLexer;->mARG(Z)V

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
    .line 432
    .line 433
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
    .line 490
    .line 491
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
    invoke-virtual {v0, v8}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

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
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mAST_CTOR_ELEMENT(Z)V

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
    const/16 v14, 0x2c

    .line 129
    .line 130
    const/16 v15, 0x5d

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
    if-eq v13, v14, :cond_4

    .line 141
    .line 142
    if-ne v13, v15, :cond_2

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
    invoke-virtual {v0, v8}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 174
    .line 175
    .line 176
    iget-object v8, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 177
    .line 178
    invoke-virtual {v8, v13}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 179
    .line 180
    .line 181
    :cond_4
    :goto_0
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 182
    .line 183
    .line 184
    move-result v8

    .line 185
    const/4 v13, 0x0

    .line 186
    if-eq v8, v14, :cond_6

    .line 187
    .line 188
    if-ne v8, v15, :cond_5

    .line 189
    .line 190
    move-object v4, v13

    .line 191
    goto/16 :goto_1

    .line 192
    .line 193
    :cond_5
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 194
    .line 195
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 212
    .line 213
    .line 214
    throw v1

    .line 215
    :cond_6
    iget-object v8, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 216
    .line 217
    invoke-virtual {v8}, Lantlr/ANTLRStringBuffer;->length()I

    .line 218
    .line 219
    .line 220
    move-result v8

    .line 221
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->match(C)V

    .line 222
    .line 223
    .line 224
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 225
    .line 226
    invoke-virtual {v14, v8}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 230
    .line 231
    .line 232
    move-result v8

    .line 233
    if-eq v8, v11, :cond_7

    .line 234
    .line 235
    if-eq v8, v12, :cond_7

    .line 236
    .line 237
    if-eq v8, v10, :cond_7

    .line 238
    .line 239
    if-eq v8, v9, :cond_7

    .line 240
    .line 241
    if-eq v8, v7, :cond_8

    .line 242
    .line 243
    if-eq v8, v6, :cond_8

    .line 244
    .line 245
    if-eq v8, v5, :cond_8

    .line 246
    .line 247
    if-eq v8, v4, :cond_8

    .line 248
    .line 249
    packed-switch v8, :pswitch_data_3

    .line 250
    .line 251
    .line 252
    packed-switch v8, :pswitch_data_4

    .line 253
    .line 254
    .line 255
    packed-switch v8, :pswitch_data_5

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
    :cond_7
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 281
    .line 282
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 283
    .line 284
    .line 285
    move-result v4

    .line 286
    const/4 v5, 0x0

    .line 287
    invoke-virtual {v0, v5}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 288
    .line 289
    .line 290
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 291
    .line 292
    invoke-virtual {v5, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 293
    .line 294
    .line 295
    :cond_8
    :pswitch_1
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 296
    .line 297
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 298
    .line 299
    .line 300
    move-result v4

    .line 301
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mAST_CTOR_ELEMENT(Z)V

    .line 302
    .line 303
    .line 304
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 305
    .line 306
    invoke-virtual {v5, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 307
    .line 308
    .line 309
    iget-object v4, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 310
    .line 311
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 312
    .line 313
    .line 314
    move-result v5

    .line 315
    if-eq v5, v11, :cond_a

    .line 316
    .line 317
    if-eq v5, v12, :cond_a

    .line 318
    .line 319
    if-eq v5, v10, :cond_a

    .line 320
    .line 321
    if-eq v5, v9, :cond_a

    .line 322
    .line 323
    if-ne v5, v15, :cond_9

    .line 324
    .line 325
    goto :goto_1

    .line 326
    :cond_9
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 327
    .line 328
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 329
    .line 330
    .line 331
    move-result v2

    .line 332
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 337
    .line 338
    .line 339
    move-result v4

    .line 340
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 345
    .line 346
    .line 347
    throw v1

    .line 348
    :cond_a
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 349
    .line 350
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    const/4 v5, 0x0

    .line 355
    invoke-virtual {v0, v5}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 356
    .line 357
    .line 358
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 359
    .line 360
    invoke-virtual {v5, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 361
    .line 362
    .line 363
    :goto_1
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 364
    .line 365
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->match(C)V

    .line 370
    .line 371
    .line 372
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 373
    .line 374
    invoke-virtual {v5, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 375
    .line 376
    .line 377
    iget-object v2, v0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 378
    .line 379
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v3

    .line 383
    invoke-virtual {v2, v3}, Lantlr/CodeGenerator;->processStringForASTConstructor(Ljava/lang/String;)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    if-eqz v4, :cond_b

    .line 388
    .line 389
    new-instance v3, Ljava/lang/StringBuffer;

    .line 390
    .line 391
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    const-string v2, ","

    .line 399
    .line 400
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    :cond_b
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 415
    .line 416
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 417
    .line 418
    .line 419
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 420
    .line 421
    iget-object v4, v0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 422
    .line 423
    invoke-virtual {v4, v13, v2}, Lantlr/CodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    if-eqz p1, :cond_c

    .line 431
    .line 432
    invoke-virtual {v0, v12}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 433
    .line 434
    .line 435
    move-result-object v13

    .line 436
    new-instance v2, Ljava/lang/String;

    .line 437
    .line 438
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 439
    .line 440
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 441
    .line 442
    .line 443
    move-result-object v3

    .line 444
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 445
    .line 446
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 447
    .line 448
    .line 449
    move-result v4

    .line 450
    sub-int/2addr v4, v1

    .line 451
    invoke-direct {v2, v3, v1, v4}, Ljava/lang/String;-><init>([CII)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v13, v2}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    :cond_c
    iput-object v13, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 458
    .line 459
    return-void

    .line 460
    nop

    .line 461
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
        :pswitch_0
    .end packed-switch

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
    .line 544
    .line 545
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
        :pswitch_1
    .end packed-switch

    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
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

    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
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
    .line 682
    .line 683
    .line 684
    .line 685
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
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mSTRING(Z)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_19:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mTREE_ELEMENT(Z)V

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
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mINT(Z)V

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
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mTREE(Z)V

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
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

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
    const/16 v3, 0x3a

    .line 100
    .line 101
    if-eq v2, v3, :cond_2

    .line 102
    .line 103
    const/16 v3, 0x5f

    .line 104
    .line 105
    if-eq v2, v3, :cond_2

    .line 106
    .line 107
    packed-switch v2, :pswitch_data_0

    .line 108
    .line 109
    .line 110
    packed-switch v2, :pswitch_data_1

    .line 111
    .line 112
    .line 113
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 114
    .line 115
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    throw p1

    .line 135
    :cond_1
    invoke-virtual {p0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 136
    .line 137
    .line 138
    :cond_2
    :pswitch_0
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mID(Z)V

    .line 139
    .line 140
    .line 141
    iget-object v2, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 142
    .line 143
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    iget-object v4, p0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 148
    .line 149
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    iget-object v7, p0, Lantlr/actions/cpp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    .line 154
    .line 155
    invoke-virtual {v4, v2, v7}, Lantlr/CodeGenerator;->mapTreeId(Ljava/lang/String;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    if-eqz v2, :cond_3

    .line 160
    .line 161
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    if-nez v4, :cond_3

    .line 166
    .line 167
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 168
    .line 169
    invoke-virtual {v3, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 170
    .line 171
    .line 172
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 173
    .line 174
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    goto/16 :goto_0

    .line 178
    .line 179
    :cond_3
    const-string v2, "if"

    .line 180
    .line 181
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-nez v2, :cond_4

    .line 186
    .line 187
    const-string v2, "define"

    .line 188
    .line 189
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-nez v2, :cond_4

    .line 194
    .line 195
    const-string v2, "ifdef"

    .line 196
    .line 197
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    if-nez v2, :cond_4

    .line 202
    .line 203
    const-string v2, "ifndef"

    .line 204
    .line 205
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-nez v2, :cond_4

    .line 210
    .line 211
    const-string v2, "else"

    .line 212
    .line 213
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    if-nez v2, :cond_4

    .line 218
    .line 219
    const-string v2, "elif"

    .line 220
    .line 221
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v2

    .line 225
    if-nez v2, :cond_4

    .line 226
    .line 227
    const-string v2, "endif"

    .line 228
    .line 229
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    if-nez v2, :cond_4

    .line 234
    .line 235
    const-string v2, "warning"

    .line 236
    .line 237
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-nez v2, :cond_4

    .line 242
    .line 243
    const-string v2, "error"

    .line 244
    .line 245
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    if-nez v2, :cond_4

    .line 250
    .line 251
    const-string v2, "ident"

    .line 252
    .line 253
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v2

    .line 257
    if-nez v2, :cond_4

    .line 258
    .line 259
    const-string v2, "pragma"

    .line 260
    .line 261
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    if-nez v2, :cond_4

    .line 266
    .line 267
    const-string v2, "include"

    .line 268
    .line 269
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    if-eqz v2, :cond_5

    .line 274
    .line 275
    :cond_4
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 276
    .line 277
    invoke-virtual {v2, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 278
    .line 279
    .line 280
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 281
    .line 282
    new-instance v4, Ljava/lang/StringBuffer;

    .line 283
    .line 284
    const-string v7, "#"

    .line 285
    .line 286
    invoke-direct {v4, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    invoke-virtual {v2, v3}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    :cond_5
    :goto_0
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 300
    .line 301
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    if-eqz v2, :cond_6

    .line 310
    .line 311
    invoke-virtual {p0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 312
    .line 313
    .line 314
    :cond_6
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    if-ne v1, v5, :cond_c

    .line 319
    .line 320
    invoke-virtual {p0, v6}, Lantlr/actions/cpp/ActionLexer;->mVAR_ASSIGN(Z)V

    .line 321
    .line 322
    .line 323
    goto/16 :goto_2

    .line 324
    .line 325
    :cond_7
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    if-ne v2, v4, :cond_8

    .line 330
    .line 331
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    const/16 v7, 0x5b

    .line 336
    .line 337
    if-ne v2, v7, :cond_8

    .line 338
    .line 339
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 340
    .line 341
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 346
    .line 347
    .line 348
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 349
    .line 350
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mAST_CONSTRUCTOR(Z)V

    .line 354
    .line 355
    .line 356
    goto :goto_2

    .line 357
    :cond_8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    if-ne v2, v4, :cond_e

    .line 362
    .line 363
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    if-ne v2, v4, :cond_e

    .line 368
    .line 369
    const-string v2, "##"

    .line 370
    .line 371
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    iget-object v3, p0, Lantlr/actions/cpp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 375
    .line 376
    if-eqz v3, :cond_9

    .line 377
    .line 378
    new-instance v2, Ljava/lang/StringBuffer;

    .line 379
    .line 380
    invoke-virtual {v3}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    const-string v3, "_AST"

    .line 392
    .line 393
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 394
    .line 395
    .line 396
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v2

    .line 400
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 401
    .line 402
    invoke-virtual {v3, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 403
    .line 404
    .line 405
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 406
    .line 407
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    iget-object v3, p0, Lantlr/actions/cpp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    .line 411
    .line 412
    if-eqz v3, :cond_a

    .line 413
    .line 414
    iput-object v2, v3, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    .line 415
    .line 416
    goto :goto_1

    .line 417
    :cond_9
    const-string v3, "\"##\" not valid in this context"

    .line 418
    .line 419
    invoke-virtual {p0, v3}, Lantlr/actions/cpp/ActionLexer;->reportWarning(Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 423
    .line 424
    invoke-virtual {v3, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 425
    .line 426
    .line 427
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 428
    .line 429
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    :cond_a
    :goto_1
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 433
    .line 434
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 435
    .line 436
    .line 437
    move-result v3

    .line 438
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 439
    .line 440
    .line 441
    move-result v2

    .line 442
    if-eqz v2, :cond_b

    .line 443
    .line 444
    invoke-virtual {p0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 445
    .line 446
    .line 447
    :cond_b
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 448
    .line 449
    .line 450
    move-result v1

    .line 451
    if-ne v1, v5, :cond_c

    .line 452
    .line 453
    invoke-virtual {p0, v6}, Lantlr/actions/cpp/ActionLexer;->mVAR_ASSIGN(Z)V

    .line 454
    .line 455
    .line 456
    :cond_c
    :goto_2
    if-eqz p1, :cond_d

    .line 457
    .line 458
    const/4 p1, 0x6

    .line 459
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 460
    .line 461
    .line 462
    move-result-object p1

    .line 463
    new-instance v1, Ljava/lang/String;

    .line 464
    .line 465
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 466
    .line 467
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 468
    .line 469
    .line 470
    move-result-object v2

    .line 471
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 472
    .line 473
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 474
    .line 475
    .line 476
    move-result v3

    .line 477
    sub-int/2addr v3, v0

    .line 478
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    goto :goto_3

    .line 485
    :cond_d
    const/4 p1, 0x0

    .line 486
    :goto_3
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 487
    .line 488
    return-void

    .line 489
    :cond_e
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 490
    .line 491
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 492
    .line 493
    .line 494
    move-result v0

    .line 495
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 500
    .line 501
    .line 502
    move-result v2

    .line 503
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 504
    .line 505
    .line 506
    move-result v3

    .line 507
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 508
    .line 509
    .line 510
    throw p1

    .line 511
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
    invoke-virtual {p0, v2}, Lantlr/actions/cpp/ActionLexer;->mESC(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_8:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v3}, Lantlr/actions/cpp/ActionLexer;->mSL_COMMENT(Z)V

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
    invoke-virtual {p0, v3}, Lantlr/actions/cpp/ActionLexer;->mML_COMMENT(Z)V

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
    if-eq v3, v4, :cond_e

    .line 20
    .line 21
    const/16 v4, 0x27

    .line 22
    .line 23
    if-eq v3, v4, :cond_d

    .line 24
    .line 25
    if-eq v3, v1, :cond_c

    .line 26
    .line 27
    const/16 v1, 0x62

    .line 28
    .line 29
    if-eq v3, v1, :cond_b

    .line 30
    .line 31
    const/16 v1, 0x66

    .line 32
    .line 33
    if-eq v3, v1, :cond_a

    .line 34
    .line 35
    const/16 v1, 0x6e

    .line 36
    .line 37
    if-eq v3, v1, :cond_9

    .line 38
    .line 39
    const/16 v1, 0x72

    .line 40
    .line 41
    if-eq v3, v1, :cond_8

    .line 42
    .line 43
    const/16 v1, 0x74

    .line 44
    .line 45
    if-eq v3, v1, :cond_7

    .line 46
    .line 47
    const/16 v1, 0x76

    .line 48
    .line 49
    if-eq v3, v1, :cond_6

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    const/16 v4, 0x39

    .line 53
    .line 54
    const/16 v5, 0x30

    .line 55
    .line 56
    const/16 v6, 0xff

    .line 57
    .line 58
    const/4 v7, 0x3

    .line 59
    const/4 v8, 0x2

    .line 60
    packed-switch v3, :pswitch_data_0

    .line 61
    .line 62
    .line 63
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 64
    .line 65
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :pswitch_0
    const/16 v3, 0x34

    .line 86
    .line 87
    const/16 v9, 0x37

    .line 88
    .line 89
    invoke-virtual {p0, v3, v9}, Lantlr/CharScanner;->matchRange(CC)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-lt v3, v5, :cond_0

    .line 97
    .line 98
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-gt v3, v4, :cond_0

    .line 103
    .line 104
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-lt v3, v7, :cond_0

    .line 109
    .line 110
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-gt v3, v6, :cond_0

    .line 115
    .line 116
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mDIGIT(Z)V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_0

    .line 120
    .line 121
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-lt v1, v7, :cond_1

    .line 126
    .line 127
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-gt v1, v6, :cond_1

    .line 132
    .line 133
    goto/16 :goto_0

    .line 134
    .line 135
    :cond_1
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 136
    .line 137
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 154
    .line 155
    .line 156
    throw p1

    .line 157
    :pswitch_1
    const/16 v3, 0x33

    .line 158
    .line 159
    invoke-virtual {p0, v5, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    if-lt v3, v5, :cond_4

    .line 167
    .line 168
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    if-gt v3, v4, :cond_4

    .line 173
    .line 174
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    if-lt v3, v7, :cond_4

    .line 179
    .line 180
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    if-gt v3, v6, :cond_4

    .line 185
    .line 186
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mDIGIT(Z)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-lt v3, v5, :cond_2

    .line 194
    .line 195
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-gt v3, v4, :cond_2

    .line 200
    .line 201
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-lt v3, v7, :cond_2

    .line 206
    .line 207
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    if-gt v3, v6, :cond_2

    .line 212
    .line 213
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mDIGIT(Z)V

    .line 214
    .line 215
    .line 216
    goto/16 :goto_0

    .line 217
    .line 218
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-lt v1, v7, :cond_3

    .line 223
    .line 224
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    if-gt v1, v6, :cond_3

    .line 229
    .line 230
    goto :goto_0

    .line 231
    :cond_3
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 232
    .line 233
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 250
    .line 251
    .line 252
    throw p1

    .line 253
    :cond_4
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    if-lt v1, v7, :cond_5

    .line 258
    .line 259
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    if-gt v1, v6, :cond_5

    .line 264
    .line 265
    goto :goto_0

    .line 266
    :cond_5
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 267
    .line 268
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 285
    .line 286
    .line 287
    throw p1

    .line 288
    :cond_6
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 289
    .line 290
    .line 291
    goto :goto_0

    .line 292
    :cond_7
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 293
    .line 294
    .line 295
    goto :goto_0

    .line 296
    :cond_8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 297
    .line 298
    .line 299
    goto :goto_0

    .line 300
    :cond_9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 301
    .line 302
    .line 303
    goto :goto_0

    .line 304
    :cond_a
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 305
    .line 306
    .line 307
    goto :goto_0

    .line 308
    :cond_b
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 309
    .line 310
    .line 311
    goto :goto_0

    .line 312
    :cond_c
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 313
    .line 314
    .line 315
    goto :goto_0

    .line 316
    :cond_d
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 317
    .line 318
    .line 319
    goto :goto_0

    .line 320
    :cond_e
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 321
    .line 322
    .line 323
    :goto_0
    if-eqz p1, :cond_f

    .line 324
    .line 325
    const/16 p1, 0x18

    .line 326
    .line 327
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    new-instance v1, Ljava/lang/String;

    .line 332
    .line 333
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 334
    .line 335
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 340
    .line 341
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 342
    .line 343
    .line 344
    move-result v3

    .line 345
    sub-int/2addr v3, v0

    .line 346
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    goto :goto_1

    .line 353
    :cond_f
    const/4 p1, 0x0

    .line 354
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 355
    .line 356
    return-void

    .line 357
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
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0x3a

    .line 13
    .line 14
    const-string v4, "::"

    .line 15
    .line 16
    const/16 v5, 0x5a

    .line 17
    .line 18
    const/16 v6, 0x41

    .line 19
    .line 20
    const/16 v7, 0x7a

    .line 21
    .line 22
    const/16 v8, 0x61

    .line 23
    .line 24
    const/16 v9, 0x5f

    .line 25
    .line 26
    if-eq v2, v3, :cond_1

    .line 27
    .line 28
    if-eq v2, v9, :cond_0

    .line 29
    .line 30
    packed-switch v2, :pswitch_data_0

    .line 31
    .line 32
    .line 33
    packed-switch v2, :pswitch_data_1

    .line 34
    .line 35
    .line 36
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :pswitch_0
    invoke-virtual {p0, v8, v7}, Lantlr/CharScanner;->matchRange(CC)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :pswitch_1
    invoke-virtual {p0, v6, v5}, Lantlr/CharScanner;->matchRange(CC)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->match(C)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :goto_0
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_9:Lantlr/collections/impl/BitSet;

    .line 74
    .line 75
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eq v2, v9, :cond_2

    .line 90
    .line 91
    packed-switch v2, :pswitch_data_2

    .line 92
    .line 93
    .line 94
    packed-switch v2, :pswitch_data_3

    .line 95
    .line 96
    .line 97
    packed-switch v2, :pswitch_data_4

    .line 98
    .line 99
    .line 100
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 101
    .line 102
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 119
    .line 120
    .line 121
    throw p1

    .line 122
    :pswitch_2
    invoke-virtual {p0, v8, v7}, Lantlr/CharScanner;->matchRange(CC)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :pswitch_3
    invoke-virtual {p0, v6, v5}, Lantlr/CharScanner;->matchRange(CC)V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :pswitch_4
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :pswitch_5
    const/16 v2, 0x30

    .line 135
    .line 136
    const/16 v3, 0x39

    .line 137
    .line 138
    invoke-virtual {p0, v2, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_2
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->match(C)V

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_3
    if-eqz p1, :cond_4

    .line 147
    .line 148
    const/16 p1, 0x11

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
    goto :goto_1

    .line 176
    :cond_4
    const/4 p1, 0x0

    .line 177
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 178
    .line 179
    return-void

    .line 180
    nop

    .line 181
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
    .end packed-switch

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

    :pswitch_data_2
    .packed-switch 0x30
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
        :pswitch_4
    .end packed-switch

    :pswitch_data_3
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
    .end packed-switch

    :pswitch_data_4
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
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mID(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 14
    .line 15
    sget-object v4, Lantlr/actions/cpp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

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
    move-result v4

    .line 25
    const/4 v5, 0x2

    .line 26
    const/4 v6, 0x0

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    sget-object v4, Lantlr/actions/cpp/ActionLexer;->_tokenSet_13:Lantlr/collections/impl/BitSet;

    .line 30
    .line 31
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    invoke-virtual {v4, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 42
    .line 43
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 48
    .line 49
    .line 50
    iget-object v7, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 51
    .line 52
    invoke-virtual {v7, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    sget-object v4, Lantlr/actions/cpp/ActionLexer;->_tokenSet_13:Lantlr/collections/impl/BitSet;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    invoke-virtual {v4, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_20

    .line 67
    .line 68
    :goto_0
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    const/16 v10, 0x5f

    .line 73
    .line 74
    const/16 v11, 0x3e

    .line 75
    .line 76
    const/16 v12, 0x3c

    .line 77
    .line 78
    const/4 v13, 0x3

    .line 79
    const/16 v14, 0x28

    .line 80
    .line 81
    const/16 v15, 0x20

    .line 82
    .line 83
    const/16 v7, 0xd

    .line 84
    .line 85
    const/16 v8, 0xa

    .line 86
    .line 87
    const/16 v9, 0x9

    .line 88
    .line 89
    if-eq v4, v14, :cond_11

    .line 90
    .line 91
    const/16 v14, 0x2e

    .line 92
    .line 93
    if-eq v4, v14, :cond_10

    .line 94
    .line 95
    const/16 v14, 0x3a

    .line 96
    .line 97
    if-eq v4, v14, :cond_f

    .line 98
    .line 99
    if-eq v4, v12, :cond_11

    .line 100
    .line 101
    const/16 v12, 0x5b

    .line 102
    .line 103
    if-eq v4, v12, :cond_8

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    const/16 v10, 0x2d

    .line 110
    .line 111
    if-ne v4, v10, :cond_1

    .line 112
    .line 113
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-ne v4, v11, :cond_1

    .line 118
    .line 119
    sget-object v4, Lantlr/actions/cpp/ActionLexer;->_tokenSet_12:Lantlr/collections/impl/BitSet;

    .line 120
    .line 121
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    invoke-virtual {v4, v10}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-eqz v4, :cond_1

    .line 130
    .line 131
    const-string v2, "->"

    .line 132
    .line 133
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mID_ELEMENT(Z)Z

    .line 137
    .line 138
    .line 139
    goto/16 :goto_b

    .line 140
    .line 141
    :cond_1
    sget-object v4, Lantlr/actions/cpp/ActionLexer;->_tokenSet_16:Lantlr/collections/impl/BitSet;

    .line 142
    .line 143
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    invoke-virtual {v4, v10}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 148
    .line 149
    .line 150
    move-result v10

    .line 151
    if-eqz v10, :cond_7

    .line 152
    .line 153
    iget-object v10, v0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 154
    .line 155
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    iget-object v11, v0, Lantlr/actions/cpp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    .line 160
    .line 161
    invoke-virtual {v10, v3, v11}, Lantlr/CodeGenerator;->mapTreeId(Ljava/lang/String;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    if-eqz v3, :cond_2

    .line 166
    .line 167
    iget-object v10, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 168
    .line 169
    invoke-virtual {v10, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 170
    .line 171
    .line 172
    iget-object v10, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 173
    .line 174
    invoke-virtual {v10, v3}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    :cond_2
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_17:Lantlr/collections/impl/BitSet;

    .line 178
    .line 179
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    invoke-virtual {v3, v10}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-eqz v3, :cond_5

    .line 188
    .line 189
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    invoke-virtual {v4, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    if-eqz v3, :cond_5

    .line 198
    .line 199
    iget-object v3, v0, Lantlr/actions/cpp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

    .line 200
    .line 201
    if-eqz v3, :cond_5

    .line 202
    .line 203
    iget-object v3, v3, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    .line 204
    .line 205
    if-eqz v3, :cond_5

    .line 206
    .line 207
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    if-eq v3, v9, :cond_4

    .line 212
    .line 213
    if-eq v3, v8, :cond_4

    .line 214
    .line 215
    if-eq v3, v7, :cond_4

    .line 216
    .line 217
    if-eq v3, v15, :cond_4

    .line 218
    .line 219
    const/16 v4, 0x3d

    .line 220
    .line 221
    if-ne v3, v4, :cond_3

    .line 222
    .line 223
    goto :goto_1

    .line 224
    :cond_3
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 225
    .line 226
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 235
    .line 236
    .line 237
    move-result v4

    .line 238
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 243
    .line 244
    .line 245
    throw v1

    .line 246
    :cond_4
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 247
    .line 248
    .line 249
    :goto_1
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mVAR_ASSIGN(Z)V

    .line 250
    .line 251
    .line 252
    goto/16 :goto_c

    .line 253
    .line 254
    :cond_5
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_18:Lantlr/collections/impl/BitSet;

    .line 255
    .line 256
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 257
    .line 258
    .line 259
    move-result v4

    .line 260
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    if-eqz v3, :cond_6

    .line 265
    .line 266
    goto/16 :goto_c

    .line 267
    .line 268
    :cond_6
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 269
    .line 270
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 279
    .line 280
    .line 281
    move-result v4

    .line 282
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 287
    .line 288
    .line 289
    throw v1

    .line 290
    :cond_7
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 291
    .line 292
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 293
    .line 294
    .line 295
    move-result v2

    .line 296
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 301
    .line 302
    .line 303
    move-result v4

    .line 304
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 305
    .line 306
    .line 307
    move-result v5

    .line 308
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 309
    .line 310
    .line 311
    throw v1

    .line 312
    :cond_8
    const/4 v3, 0x0

    .line 313
    :goto_2
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 314
    .line 315
    .line 316
    move-result v4

    .line 317
    if-ne v4, v12, :cond_d

    .line 318
    .line 319
    invoke-virtual {v0, v12}, Lantlr/CharScanner;->match(C)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 323
    .line 324
    .line 325
    move-result v4

    .line 326
    if-eq v4, v9, :cond_9

    .line 327
    .line 328
    if-eq v4, v8, :cond_9

    .line 329
    .line 330
    if-eq v4, v7, :cond_9

    .line 331
    .line 332
    if-eq v4, v15, :cond_9

    .line 333
    .line 334
    if-eq v4, v10, :cond_a

    .line 335
    .line 336
    const/16 v5, 0x22

    .line 337
    .line 338
    if-eq v4, v5, :cond_a

    .line 339
    .line 340
    const/16 v5, 0x23

    .line 341
    .line 342
    if-eq v4, v5, :cond_a

    .line 343
    .line 344
    const/16 v5, 0x27

    .line 345
    .line 346
    if-eq v4, v5, :cond_a

    .line 347
    .line 348
    const/16 v5, 0x28

    .line 349
    .line 350
    if-eq v4, v5, :cond_a

    .line 351
    .line 352
    packed-switch v4, :pswitch_data_0

    .line 353
    .line 354
    .line 355
    packed-switch v4, :pswitch_data_1

    .line 356
    .line 357
    .line 358
    packed-switch v4, :pswitch_data_2

    .line 359
    .line 360
    .line 361
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 362
    .line 363
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 372
    .line 373
    .line 374
    move-result v4

    .line 375
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 376
    .line 377
    .line 378
    move-result v5

    .line 379
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 380
    .line 381
    .line 382
    throw v1

    .line 383
    :cond_9
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 384
    .line 385
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 386
    .line 387
    .line 388
    move-result v4

    .line 389
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 390
    .line 391
    .line 392
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 393
    .line 394
    invoke-virtual {v5, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 395
    .line 396
    .line 397
    :cond_a
    :pswitch_0
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mARG(Z)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 401
    .line 402
    .line 403
    move-result v4

    .line 404
    const/16 v5, 0x5d

    .line 405
    .line 406
    if-eq v4, v9, :cond_c

    .line 407
    .line 408
    if-eq v4, v8, :cond_c

    .line 409
    .line 410
    if-eq v4, v7, :cond_c

    .line 411
    .line 412
    if-eq v4, v15, :cond_c

    .line 413
    .line 414
    if-ne v4, v5, :cond_b

    .line 415
    .line 416
    goto :goto_3

    .line 417
    :cond_b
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
    :cond_c
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 440
    .line 441
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 442
    .line 443
    .line 444
    move-result v4

    .line 445
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 446
    .line 447
    .line 448
    iget-object v11, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 449
    .line 450
    invoke-virtual {v11, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 451
    .line 452
    .line 453
    :goto_3
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->match(C)V

    .line 454
    .line 455
    .line 456
    add-int/lit8 v3, v3, 0x1

    .line 457
    .line 458
    goto/16 :goto_2

    .line 459
    .line 460
    :cond_d
    if-lt v3, v2, :cond_e

    .line 461
    .line 462
    goto/16 :goto_b

    .line 463
    .line 464
    :cond_e
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 465
    .line 466
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v3

    .line 474
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 475
    .line 476
    .line 477
    move-result v4

    .line 478
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 479
    .line 480
    .line 481
    move-result v5

    .line 482
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 483
    .line 484
    .line 485
    throw v1

    .line 486
    :cond_f
    const-string v2, "::"

    .line 487
    .line 488
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mID_ELEMENT(Z)Z

    .line 492
    .line 493
    .line 494
    goto/16 :goto_b

    .line 495
    .line 496
    :cond_10
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->match(C)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mID_ELEMENT(Z)Z

    .line 500
    .line 501
    .line 502
    goto/16 :goto_b

    .line 503
    .line 504
    :cond_11
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 505
    .line 506
    .line 507
    move-result v3

    .line 508
    const/16 v4, 0x28

    .line 509
    .line 510
    if-eq v3, v4, :cond_13

    .line 511
    .line 512
    if-ne v3, v12, :cond_14

    .line 513
    .line 514
    invoke-virtual {v0, v12}, Lantlr/CharScanner;->match(C)V

    .line 515
    .line 516
    .line 517
    :goto_4
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_14:Lantlr/collections/impl/BitSet;

    .line 518
    .line 519
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 520
    .line 521
    .line 522
    move-result v4

    .line 523
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 524
    .line 525
    .line 526
    move-result v3

    .line 527
    if-eqz v3, :cond_12

    .line 528
    .line 529
    invoke-virtual {v0, v11}, Lantlr/CharScanner;->matchNot(C)V

    .line 530
    .line 531
    .line 532
    goto :goto_4

    .line 533
    :cond_12
    invoke-virtual {v0, v11}, Lantlr/CharScanner;->match(C)V

    .line 534
    .line 535
    .line 536
    :cond_13
    const/16 v3, 0x28

    .line 537
    .line 538
    goto :goto_5

    .line 539
    :cond_14
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 540
    .line 541
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 542
    .line 543
    .line 544
    move-result v2

    .line 545
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    move-result-object v3

    .line 549
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 550
    .line 551
    .line 552
    move-result v4

    .line 553
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 554
    .line 555
    .line 556
    move-result v5

    .line 557
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 558
    .line 559
    .line 560
    throw v1

    .line 561
    :goto_5
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 562
    .line 563
    .line 564
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 565
    .line 566
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 567
    .line 568
    .line 569
    move-result v4

    .line 570
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 571
    .line 572
    .line 573
    move-result v3

    .line 574
    const/16 v4, 0xff

    .line 575
    .line 576
    if-eqz v3, :cond_15

    .line 577
    .line 578
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_15:Lantlr/collections/impl/BitSet;

    .line 579
    .line 580
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 581
    .line 582
    .line 583
    move-result v11

    .line 584
    invoke-virtual {v3, v11}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 585
    .line 586
    .line 587
    move-result v3

    .line 588
    if-eqz v3, :cond_15

    .line 589
    .line 590
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 591
    .line 592
    .line 593
    move-result v3

    .line 594
    if-lt v3, v13, :cond_15

    .line 595
    .line 596
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 597
    .line 598
    .line 599
    move-result v3

    .line 600
    if-gt v3, v4, :cond_15

    .line 601
    .line 602
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 603
    .line 604
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 605
    .line 606
    .line 607
    move-result v3

    .line 608
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 609
    .line 610
    .line 611
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 612
    .line 613
    invoke-virtual {v4, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 614
    .line 615
    .line 616
    goto :goto_6

    .line 617
    :cond_15
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_15:Lantlr/collections/impl/BitSet;

    .line 618
    .line 619
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 620
    .line 621
    .line 622
    move-result v11

    .line 623
    invoke-virtual {v3, v11}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 624
    .line 625
    .line 626
    move-result v3

    .line 627
    if-eqz v3, :cond_1f

    .line 628
    .line 629
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    if-lt v3, v13, :cond_1f

    .line 634
    .line 635
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 636
    .line 637
    .line 638
    move-result v3

    .line 639
    if-gt v3, v4, :cond_1f

    .line 640
    .line 641
    :goto_6
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 642
    .line 643
    .line 644
    move-result v3

    .line 645
    if-eq v3, v9, :cond_1b

    .line 646
    .line 647
    if-eq v3, v8, :cond_1b

    .line 648
    .line 649
    if-eq v3, v7, :cond_1b

    .line 650
    .line 651
    if-eq v3, v15, :cond_1b

    .line 652
    .line 653
    if-eq v3, v10, :cond_16

    .line 654
    .line 655
    const/16 v4, 0x22

    .line 656
    .line 657
    if-eq v3, v4, :cond_16

    .line 658
    .line 659
    const/16 v4, 0x23

    .line 660
    .line 661
    if-eq v3, v4, :cond_16

    .line 662
    .line 663
    packed-switch v3, :pswitch_data_3

    .line 664
    .line 665
    .line 666
    packed-switch v3, :pswitch_data_4

    .line 667
    .line 668
    .line 669
    packed-switch v3, :pswitch_data_5

    .line 670
    .line 671
    .line 672
    packed-switch v3, :pswitch_data_6

    .line 673
    .line 674
    .line 675
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 676
    .line 677
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 678
    .line 679
    .line 680
    move-result v2

    .line 681
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object v3

    .line 685
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 686
    .line 687
    .line 688
    move-result v4

    .line 689
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 690
    .line 691
    .line 692
    move-result v5

    .line 693
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 694
    .line 695
    .line 696
    throw v1

    .line 697
    :cond_16
    :pswitch_1
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mARG(Z)V

    .line 698
    .line 699
    .line 700
    :goto_7
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 701
    .line 702
    .line 703
    move-result v3

    .line 704
    const/16 v4, 0x2c

    .line 705
    .line 706
    if-ne v3, v4, :cond_1b

    .line 707
    .line 708
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->match(C)V

    .line 709
    .line 710
    .line 711
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 712
    .line 713
    .line 714
    move-result v3

    .line 715
    if-eq v3, v9, :cond_19

    .line 716
    .line 717
    if-eq v3, v8, :cond_19

    .line 718
    .line 719
    if-eq v3, v7, :cond_19

    .line 720
    .line 721
    if-eq v3, v15, :cond_19

    .line 722
    .line 723
    const/16 v4, 0x22

    .line 724
    .line 725
    const/16 v5, 0x23

    .line 726
    .line 727
    if-eq v3, v10, :cond_18

    .line 728
    .line 729
    if-eq v3, v4, :cond_18

    .line 730
    .line 731
    const/16 v11, 0x27

    .line 732
    .line 733
    if-eq v3, v5, :cond_17

    .line 734
    .line 735
    const/16 v12, 0x28

    .line 736
    .line 737
    if-eq v3, v11, :cond_1a

    .line 738
    .line 739
    if-eq v3, v12, :cond_1a

    .line 740
    .line 741
    packed-switch v3, :pswitch_data_7

    .line 742
    .line 743
    .line 744
    packed-switch v3, :pswitch_data_8

    .line 745
    .line 746
    .line 747
    packed-switch v3, :pswitch_data_9

    .line 748
    .line 749
    .line 750
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 751
    .line 752
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 753
    .line 754
    .line 755
    move-result v2

    .line 756
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 757
    .line 758
    .line 759
    move-result-object v3

    .line 760
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 761
    .line 762
    .line 763
    move-result v4

    .line 764
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 765
    .line 766
    .line 767
    move-result v5

    .line 768
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 769
    .line 770
    .line 771
    throw v1

    .line 772
    :cond_17
    :goto_8
    const/16 v12, 0x28

    .line 773
    .line 774
    goto :goto_9

    .line 775
    :cond_18
    const/16 v11, 0x27

    .line 776
    .line 777
    goto :goto_8

    .line 778
    :cond_19
    const/16 v4, 0x22

    .line 779
    .line 780
    const/16 v5, 0x23

    .line 781
    .line 782
    const/16 v11, 0x27

    .line 783
    .line 784
    const/16 v12, 0x28

    .line 785
    .line 786
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 787
    .line 788
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 789
    .line 790
    .line 791
    move-result v3

    .line 792
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 793
    .line 794
    .line 795
    iget-object v13, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 796
    .line 797
    invoke-virtual {v13, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 798
    .line 799
    .line 800
    :cond_1a
    :goto_9
    :pswitch_2
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mARG(Z)V

    .line 801
    .line 802
    .line 803
    goto :goto_7

    .line 804
    :cond_1b
    :pswitch_3
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 805
    .line 806
    .line 807
    move-result v3

    .line 808
    const/16 v4, 0x29

    .line 809
    .line 810
    if-eq v3, v9, :cond_1d

    .line 811
    .line 812
    if-eq v3, v8, :cond_1d

    .line 813
    .line 814
    if-eq v3, v7, :cond_1d

    .line 815
    .line 816
    if-eq v3, v15, :cond_1d

    .line 817
    .line 818
    if-ne v3, v4, :cond_1c

    .line 819
    .line 820
    goto :goto_a

    .line 821
    :cond_1c
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 822
    .line 823
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 824
    .line 825
    .line 826
    move-result v2

    .line 827
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 828
    .line 829
    .line 830
    move-result-object v3

    .line 831
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 832
    .line 833
    .line 834
    move-result v4

    .line 835
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 836
    .line 837
    .line 838
    move-result v5

    .line 839
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 840
    .line 841
    .line 842
    throw v1

    .line 843
    :cond_1d
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 844
    .line 845
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 846
    .line 847
    .line 848
    move-result v2

    .line 849
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 850
    .line 851
    .line 852
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 853
    .line 854
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 855
    .line 856
    .line 857
    :goto_a
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->match(C)V

    .line 858
    .line 859
    .line 860
    :goto_b
    const/4 v2, 0x0

    .line 861
    :goto_c
    if-eqz p1, :cond_1e

    .line 862
    .line 863
    const/16 v3, 0xc

    .line 864
    .line 865
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 866
    .line 867
    .line 868
    move-result-object v3

    .line 869
    new-instance v4, Ljava/lang/String;

    .line 870
    .line 871
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 872
    .line 873
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 874
    .line 875
    .line 876
    move-result-object v5

    .line 877
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 878
    .line 879
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 880
    .line 881
    .line 882
    move-result v6

    .line 883
    sub-int/2addr v6, v1

    .line 884
    invoke-direct {v4, v5, v1, v6}, Ljava/lang/String;-><init>([CII)V

    .line 885
    .line 886
    .line 887
    invoke-virtual {v3, v4}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 888
    .line 889
    .line 890
    goto :goto_d

    .line 891
    :cond_1e
    const/4 v3, 0x0

    .line 892
    :goto_d
    iput-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 893
    .line 894
    return v2

    .line 895
    :cond_1f
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 896
    .line 897
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 898
    .line 899
    .line 900
    move-result v2

    .line 901
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v3

    .line 905
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 906
    .line 907
    .line 908
    move-result v4

    .line 909
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 910
    .line 911
    .line 912
    move-result v5

    .line 913
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 914
    .line 915
    .line 916
    throw v1

    .line 917
    :cond_20
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 918
    .line 919
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 920
    .line 921
    .line 922
    move-result v2

    .line 923
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v3

    .line 927
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 928
    .line 929
    .line 930
    move-result v4

    .line 931
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 932
    .line 933
    .line 934
    move-result v5

    .line 935
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 936
    .line 937
    .line 938
    throw v1

    .line 939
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
        :pswitch_0
    .end packed-switch

    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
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

    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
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

    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    :pswitch_data_3
    .packed-switch 0x27
        :pswitch_1
        :pswitch_1
        :pswitch_3
    .end packed-switch

    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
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
        :pswitch_1
    .end packed-switch

    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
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

    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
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

    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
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
        :pswitch_2
    .end packed-switch

    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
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

    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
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
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mDIGIT(Z)V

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
    sget-object v4, Lantlr/actions/cpp/ActionLexer;->_tokenSet_25:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mDIGIT(Z)V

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
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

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
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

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
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mDIGIT(Z)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_3
    sget-object v1, Lantlr/actions/cpp/ActionLexer;->_tokenSet_26:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v2}, Lantlr/actions/cpp/ActionLexer;->mESC(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_7:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v5}, Lantlr/actions/cpp/ActionLexer;->mCOMMENT(Z)V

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
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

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
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v5}, Lantlr/actions/cpp/ActionLexer;->mCHAR(Z)V

    .line 189
    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_8
    invoke-virtual {p0, v5}, Lantlr/actions/cpp/ActionLexer;->mSTRING(Z)V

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
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 81
    .line 82
    .line 83
    :cond_1
    :pswitch_0
    const/4 v2, 0x0

    .line 84
    :goto_0
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_10:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG_ELEMENT(Z)V

    .line 113
    .line 114
    .line 115
    sget-object v6, Lantlr/actions/cpp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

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
    sget-object v6, Lantlr/actions/cpp/ActionLexer;->_tokenSet_11:Lantlr/collections/impl/BitSet;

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
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_2
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_11:Lantlr/collections/impl/BitSet;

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
    .line 262
    .line 263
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
    .line 318
    .line 319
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
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mINT_OR_FLOAT(Z)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    :pswitch_1
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG_ID_ELEMENT(Z)V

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
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mCHAR(Z)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ITEM(Z)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mSTRING(Z)V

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
        :pswitch_1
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
    .line 146
    .line 147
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
    .line 202
    .line 203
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
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mID(Z)V

    .line 11
    .line 12
    .line 13
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/4 v5, 0x2

    .line 24
    const/4 v6, 0x0

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    sget-object v4, Lantlr/actions/cpp/ActionLexer;->_tokenSet_22:Lantlr/collections/impl/BitSet;

    .line 28
    .line 29
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    invoke-virtual {v4, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 40
    .line 41
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 46
    .line 47
    .line 48
    iget-object v7, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 49
    .line 50
    invoke-virtual {v7, v4}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    sget-object v4, Lantlr/actions/cpp/ActionLexer;->_tokenSet_22:Lantlr/collections/impl/BitSet;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    invoke-virtual {v4, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_14

    .line 65
    .line 66
    :goto_0
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    const/16 v7, 0x20

    .line 71
    .line 72
    const/16 v8, 0xd

    .line 73
    .line 74
    const/16 v9, 0xa

    .line 75
    .line 76
    const/16 v10, 0x9

    .line 77
    .line 78
    const/16 v11, 0x28

    .line 79
    .line 80
    const/16 v12, 0xff

    .line 81
    .line 82
    const/4 v13, 0x3

    .line 83
    if-eq v4, v11, :cond_c

    .line 84
    .line 85
    const/16 v3, 0x5b

    .line 86
    .line 87
    if-eq v4, v3, :cond_5

    .line 88
    .line 89
    const/16 v3, 0x2d

    .line 90
    .line 91
    if-eq v4, v3, :cond_4

    .line 92
    .line 93
    const/16 v3, 0x2e

    .line 94
    .line 95
    if-eq v4, v3, :cond_3

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    const/16 v4, 0x3a

    .line 102
    .line 103
    if-ne v3, v4, :cond_1

    .line 104
    .line 105
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-ne v3, v4, :cond_1

    .line 110
    .line 111
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_12:Lantlr/collections/impl/BitSet;

    .line 112
    .line 113
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_1

    .line 122
    .line 123
    const-string v2, "::"

    .line 124
    .line 125
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG_ID_ELEMENT(Z)V

    .line 129
    .line 130
    .line 131
    goto/16 :goto_7

    .line 132
    .line 133
    :cond_1
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_11:Lantlr/collections/impl/BitSet;

    .line 134
    .line 135
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-eqz v3, :cond_2

    .line 144
    .line 145
    goto/16 :goto_7

    .line 146
    .line 147
    :cond_2
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 148
    .line 149
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 166
    .line 167
    .line 168
    throw v1

    .line 169
    :cond_3
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG_ID_ELEMENT(Z)V

    .line 173
    .line 174
    .line 175
    goto/16 :goto_7

    .line 176
    .line 177
    :cond_4
    const-string v2, "->"

    .line 178
    .line 179
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG_ID_ELEMENT(Z)V

    .line 183
    .line 184
    .line 185
    goto/16 :goto_7

    .line 186
    .line 187
    :cond_5
    const/4 v4, 0x0

    .line 188
    :goto_1
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 189
    .line 190
    .line 191
    move-result v11

    .line 192
    if-ne v11, v3, :cond_a

    .line 193
    .line 194
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 195
    .line 196
    .line 197
    sget-object v11, Lantlr/actions/cpp/ActionLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 198
    .line 199
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 200
    .line 201
    .line 202
    move-result v14

    .line 203
    invoke-virtual {v11, v14}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 204
    .line 205
    .line 206
    move-result v11

    .line 207
    if-eqz v11, :cond_6

    .line 208
    .line 209
    sget-object v11, Lantlr/actions/cpp/ActionLexer;->_tokenSet_24:Lantlr/collections/impl/BitSet;

    .line 210
    .line 211
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    invoke-virtual {v11, v14}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 216
    .line 217
    .line 218
    move-result v11

    .line 219
    if-eqz v11, :cond_6

    .line 220
    .line 221
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 222
    .line 223
    .line 224
    move-result v11

    .line 225
    if-lt v11, v13, :cond_6

    .line 226
    .line 227
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 228
    .line 229
    .line 230
    move-result v11

    .line 231
    if-gt v11, v12, :cond_6

    .line 232
    .line 233
    iget-object v11, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 234
    .line 235
    invoke-virtual {v11}, Lantlr/ANTLRStringBuffer;->length()I

    .line 236
    .line 237
    .line 238
    move-result v11

    .line 239
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 240
    .line 241
    .line 242
    iget-object v14, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 243
    .line 244
    invoke-virtual {v14, v11}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 245
    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_6
    sget-object v11, Lantlr/actions/cpp/ActionLexer;->_tokenSet_24:Lantlr/collections/impl/BitSet;

    .line 249
    .line 250
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 251
    .line 252
    .line 253
    move-result v14

    .line 254
    invoke-virtual {v11, v14}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 255
    .line 256
    .line 257
    move-result v11

    .line 258
    if-eqz v11, :cond_9

    .line 259
    .line 260
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 261
    .line 262
    .line 263
    move-result v11

    .line 264
    if-lt v11, v13, :cond_9

    .line 265
    .line 266
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 267
    .line 268
    .line 269
    move-result v11

    .line 270
    if-gt v11, v12, :cond_9

    .line 271
    .line 272
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 273
    .line 274
    .line 275
    move-result v11

    .line 276
    if-lt v11, v13, :cond_9

    .line 277
    .line 278
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 279
    .line 280
    .line 281
    move-result v11

    .line 282
    if-gt v11, v12, :cond_9

    .line 283
    .line 284
    :goto_2
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG(Z)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 288
    .line 289
    .line 290
    move-result v11

    .line 291
    const/16 v14, 0x5d

    .line 292
    .line 293
    if-eq v11, v10, :cond_8

    .line 294
    .line 295
    if-eq v11, v9, :cond_8

    .line 296
    .line 297
    if-eq v11, v8, :cond_8

    .line 298
    .line 299
    if-eq v11, v7, :cond_8

    .line 300
    .line 301
    if-ne v11, v14, :cond_7

    .line 302
    .line 303
    goto :goto_3

    .line 304
    :cond_7
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 305
    .line 306
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 315
    .line 316
    .line 317
    move-result v4

    .line 318
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 319
    .line 320
    .line 321
    move-result v5

    .line 322
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 323
    .line 324
    .line 325
    throw v1

    .line 326
    :cond_8
    iget-object v11, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 327
    .line 328
    invoke-virtual {v11}, Lantlr/ANTLRStringBuffer;->length()I

    .line 329
    .line 330
    .line 331
    move-result v11

    .line 332
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 333
    .line 334
    .line 335
    iget-object v15, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 336
    .line 337
    invoke-virtual {v15, v11}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 338
    .line 339
    .line 340
    :goto_3
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->match(C)V

    .line 341
    .line 342
    .line 343
    add-int/lit8 v4, v4, 0x1

    .line 344
    .line 345
    goto/16 :goto_1

    .line 346
    .line 347
    :cond_9
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 348
    .line 349
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 350
    .line 351
    .line 352
    move-result v2

    .line 353
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 358
    .line 359
    .line 360
    move-result v4

    .line 361
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 366
    .line 367
    .line 368
    throw v1

    .line 369
    :cond_a
    if-lt v4, v2, :cond_b

    .line 370
    .line 371
    goto/16 :goto_7

    .line 372
    .line 373
    :cond_b
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 374
    .line 375
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 376
    .line 377
    .line 378
    move-result v2

    .line 379
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v3

    .line 383
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 388
    .line 389
    .line 390
    move-result v5

    .line 391
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 392
    .line 393
    .line 394
    throw v1

    .line 395
    :cond_c
    invoke-virtual {v0, v11}, Lantlr/CharScanner;->match(C)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 399
    .line 400
    .line 401
    move-result v4

    .line 402
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 403
    .line 404
    .line 405
    move-result v3

    .line 406
    if-eqz v3, :cond_d

    .line 407
    .line 408
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_23:Lantlr/collections/impl/BitSet;

    .line 409
    .line 410
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 411
    .line 412
    .line 413
    move-result v4

    .line 414
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 415
    .line 416
    .line 417
    move-result v3

    .line 418
    if-eqz v3, :cond_d

    .line 419
    .line 420
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    if-lt v3, v13, :cond_d

    .line 425
    .line 426
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 427
    .line 428
    .line 429
    move-result v3

    .line 430
    if-gt v3, v12, :cond_d

    .line 431
    .line 432
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 433
    .line 434
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 435
    .line 436
    .line 437
    move-result v3

    .line 438
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 439
    .line 440
    .line 441
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 442
    .line 443
    invoke-virtual {v4, v3}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 444
    .line 445
    .line 446
    goto :goto_4

    .line 447
    :cond_d
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_23:Lantlr/collections/impl/BitSet;

    .line 448
    .line 449
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 450
    .line 451
    .line 452
    move-result v4

    .line 453
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 454
    .line 455
    .line 456
    move-result v3

    .line 457
    if-eqz v3, :cond_13

    .line 458
    .line 459
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 460
    .line 461
    .line 462
    move-result v3

    .line 463
    if-lt v3, v13, :cond_13

    .line 464
    .line 465
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 466
    .line 467
    .line 468
    move-result v3

    .line 469
    if-gt v3, v12, :cond_13

    .line 470
    .line 471
    :cond_e
    :goto_4
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_24:Lantlr/collections/impl/BitSet;

    .line 472
    .line 473
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 474
    .line 475
    .line 476
    move-result v4

    .line 477
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 478
    .line 479
    .line 480
    move-result v3

    .line 481
    if-eqz v3, :cond_f

    .line 482
    .line 483
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 484
    .line 485
    .line 486
    move-result v3

    .line 487
    if-lt v3, v13, :cond_f

    .line 488
    .line 489
    invoke-virtual {v0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 490
    .line 491
    .line 492
    move-result v3

    .line 493
    if-gt v3, v12, :cond_f

    .line 494
    .line 495
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 496
    .line 497
    .line 498
    move-result v3

    .line 499
    if-lt v3, v13, :cond_f

    .line 500
    .line 501
    invoke-virtual {v0, v13}, Lantlr/CharScanner;->LA(I)C

    .line 502
    .line 503
    .line 504
    move-result v3

    .line 505
    if-gt v3, v12, :cond_f

    .line 506
    .line 507
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG(Z)V

    .line 508
    .line 509
    .line 510
    :goto_5
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 511
    .line 512
    .line 513
    move-result v3

    .line 514
    const/16 v4, 0x2c

    .line 515
    .line 516
    if-ne v3, v4, :cond_e

    .line 517
    .line 518
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->match(C)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG(Z)V

    .line 522
    .line 523
    .line 524
    goto :goto_5

    .line 525
    :cond_f
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 526
    .line 527
    .line 528
    move-result v3

    .line 529
    const/16 v4, 0x29

    .line 530
    .line 531
    if-eq v3, v10, :cond_11

    .line 532
    .line 533
    if-eq v3, v9, :cond_11

    .line 534
    .line 535
    if-eq v3, v8, :cond_11

    .line 536
    .line 537
    if-eq v3, v7, :cond_11

    .line 538
    .line 539
    if-ne v3, v4, :cond_10

    .line 540
    .line 541
    goto :goto_6

    .line 542
    :cond_10
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 543
    .line 544
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 545
    .line 546
    .line 547
    move-result v2

    .line 548
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 553
    .line 554
    .line 555
    move-result v4

    .line 556
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 557
    .line 558
    .line 559
    move-result v5

    .line 560
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 561
    .line 562
    .line 563
    throw v1

    .line 564
    :cond_11
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 565
    .line 566
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 567
    .line 568
    .line 569
    move-result v2

    .line 570
    invoke-virtual {v0, v6}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 571
    .line 572
    .line 573
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 574
    .line 575
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 576
    .line 577
    .line 578
    :goto_6
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->match(C)V

    .line 579
    .line 580
    .line 581
    :goto_7
    if-eqz p1, :cond_12

    .line 582
    .line 583
    const/16 v2, 0xf

    .line 584
    .line 585
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 586
    .line 587
    .line 588
    move-result-object v2

    .line 589
    new-instance v3, Ljava/lang/String;

    .line 590
    .line 591
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 592
    .line 593
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 594
    .line 595
    .line 596
    move-result-object v4

    .line 597
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 598
    .line 599
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 600
    .line 601
    .line 602
    move-result v5

    .line 603
    sub-int/2addr v5, v1

    .line 604
    invoke-direct {v3, v4, v1, v5}, Ljava/lang/String;-><init>([CII)V

    .line 605
    .line 606
    .line 607
    invoke-virtual {v2, v3}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    goto :goto_8

    .line 611
    :cond_12
    const/4 v2, 0x0

    .line 612
    :goto_8
    iput-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 613
    .line 614
    return-void

    .line 615
    :cond_13
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 616
    .line 617
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 618
    .line 619
    .line 620
    move-result v2

    .line 621
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v3

    .line 625
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 626
    .line 627
    .line 628
    move-result v4

    .line 629
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 630
    .line 631
    .line 632
    move-result v5

    .line 633
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 634
    .line 635
    .line 636
    throw v1

    .line 637
    :cond_14
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 638
    .line 639
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 640
    .line 641
    .line 642
    move-result v2

    .line 643
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v3

    .line 647
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 648
    .line 649
    .line 650
    move-result v4

    .line 651
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 652
    .line 653
    .line 654
    move-result v5

    .line 655
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 656
    .line 657
    .line 658
    throw v1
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
    const-string v5, ")"

    .line 17
    .line 18
    const/16 v6, 0xff

    .line 19
    .line 20
    const/16 v7, 0x46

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
    if-ne v3, v7, :cond_5

    .line 45
    .line 46
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->LA(I)C

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const/16 v7, 0x4f

    .line 51
    .line 52
    if-ne v3, v7, :cond_5

    .line 53
    .line 54
    const-string v3, "$FOLLOW"

    .line 55
    .line 56
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    invoke-virtual {v3, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 72
    .line 73
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    invoke-virtual {v3, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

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
    if-gt v3, v6, :cond_2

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
    invoke-virtual {v0, v3}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 134
    .line 135
    .line 136
    :goto_0
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG(Z)V

    .line 140
    .line 141
    .line 142
    iget-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 143
    .line 144
    const/16 v6, 0x29

    .line 145
    .line 146
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->match(C)V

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
    iget-object v6, v0, Lantlr/actions/cpp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 153
    .line 154
    invoke-virtual {v6}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    if-eqz v3, :cond_3

    .line 159
    .line 160
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    :cond_3
    iget-object v3, v0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 165
    .line 166
    invoke-virtual {v3, v6, v2}, Lantlr/CodeGenerator;->getFOLLOWBitSet(Ljava/lang/String;I)Ljava/lang/String;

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
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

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
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->reportError(Ljava/lang/String;)V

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
    const/16 v7, 0x46

    .line 220
    .line 221
    if-ne v3, v7, :cond_b

    .line 222
    .line 223
    invoke-virtual {v0, v14}, Lantlr/CharScanner;->LA(I)C

    .line 224
    .line 225
    .line 226
    move-result v3

    .line 227
    const/16 v7, 0x49

    .line 228
    .line 229
    if-ne v3, v7, :cond_b

    .line 230
    .line 231
    const-string v3, "$FIRST"

    .line 232
    .line 233
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 237
    .line 238
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 239
    .line 240
    .line 241
    move-result v7

    .line 242
    invoke-virtual {v3, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    if-eqz v3, :cond_8

    .line 247
    .line 248
    sget-object v3, Lantlr/actions/cpp/ActionLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 249
    .line 250
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 251
    .line 252
    .line 253
    move-result v7

    .line 254
    invoke-virtual {v3, v7}, Lantlr/collections/impl/BitSet;->member(I)Z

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
    if-gt v3, v6, :cond_8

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
    invoke-virtual {v0, v3}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 311
    .line 312
    .line 313
    :goto_2
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG(Z)V

    .line 317
    .line 318
    .line 319
    iget-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 320
    .line 321
    const/16 v6, 0x29

    .line 322
    .line 323
    invoke-virtual {v0, v6}, Lantlr/CharScanner;->match(C)V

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
    iget-object v6, v0, Lantlr/actions/cpp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 330
    .line 331
    invoke-virtual {v6}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v6

    .line 335
    if-eqz v3, :cond_9

    .line 336
    .line 337
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v6

    .line 341
    :cond_9
    iget-object v3, v0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 342
    .line 343
    invoke-virtual {v3, v6, v2}, Lantlr/CodeGenerator;->getFIRSTBitSet(Ljava/lang/String;I)Ljava/lang/String;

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
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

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
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->reportError(Ljava/lang/String;)V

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
    invoke-virtual {v0, v3}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 444
    .line 445
    .line 446
    :goto_4
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG(Z)V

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
    const-string v4, "text += "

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
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v2

    .line 477
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 478
    .line 479
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 480
    .line 481
    .line 482
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 483
    .line 484
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    goto/16 :goto_8

    .line 488
    .line 489
    :cond_e
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 490
    .line 491
    .line 492
    move-result v3

    .line 493
    if-ne v3, v9, :cond_18

    .line 494
    .line 495
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 496
    .line 497
    .line 498
    move-result v3

    .line 499
    const/16 v4, 0x73

    .line 500
    .line 501
    if-ne v3, v4, :cond_18

    .line 502
    .line 503
    const-string v3, "$set"

    .line 504
    .line 505
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 509
    .line 510
    .line 511
    move-result v3

    .line 512
    const/16 v4, 0x54

    .line 513
    .line 514
    if-ne v3, v4, :cond_11

    .line 515
    .line 516
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 517
    .line 518
    .line 519
    move-result v3

    .line 520
    const/16 v5, 0x65

    .line 521
    .line 522
    if-ne v3, v5, :cond_11

    .line 523
    .line 524
    const-string v3, "Text"

    .line 525
    .line 526
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 530
    .line 531
    .line 532
    move-result v3

    .line 533
    if-eq v3, v13, :cond_10

    .line 534
    .line 535
    if-eq v3, v12, :cond_10

    .line 536
    .line 537
    if-eq v3, v11, :cond_10

    .line 538
    .line 539
    if-eq v3, v10, :cond_10

    .line 540
    .line 541
    if-ne v3, v8, :cond_f

    .line 542
    .line 543
    goto :goto_5

    .line 544
    :cond_f
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 545
    .line 546
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 547
    .line 548
    .line 549
    move-result v2

    .line 550
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v3

    .line 554
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 555
    .line 556
    .line 557
    move-result v4

    .line 558
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 559
    .line 560
    .line 561
    move-result v5

    .line 562
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 563
    .line 564
    .line 565
    throw v1

    .line 566
    :cond_10
    const/4 v3, 0x0

    .line 567
    invoke-virtual {v0, v3}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 568
    .line 569
    .line 570
    :goto_5
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG(Z)V

    .line 574
    .line 575
    .line 576
    iget-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 577
    .line 578
    const/16 v3, 0x29

    .line 579
    .line 580
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 581
    .line 582
    .line 583
    new-instance v3, Ljava/lang/StringBuffer;

    .line 584
    .line 585
    const-string v4, "{ text.erase(_begin); text += "

    .line 586
    .line 587
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 595
    .line 596
    .line 597
    const-string v2, "; }"

    .line 598
    .line 599
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 600
    .line 601
    .line 602
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 607
    .line 608
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 609
    .line 610
    .line 611
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 612
    .line 613
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    goto/16 :goto_8

    .line 617
    .line 618
    :cond_11
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 619
    .line 620
    .line 621
    move-result v3

    .line 622
    if-ne v3, v4, :cond_14

    .line 623
    .line 624
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 625
    .line 626
    .line 627
    move-result v3

    .line 628
    const/16 v5, 0x6f

    .line 629
    .line 630
    if-ne v3, v5, :cond_14

    .line 631
    .line 632
    const-string v3, "Token"

    .line 633
    .line 634
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 638
    .line 639
    .line 640
    move-result v3

    .line 641
    if-eq v3, v13, :cond_13

    .line 642
    .line 643
    if-eq v3, v12, :cond_13

    .line 644
    .line 645
    if-eq v3, v11, :cond_13

    .line 646
    .line 647
    if-eq v3, v10, :cond_13

    .line 648
    .line 649
    if-ne v3, v8, :cond_12

    .line 650
    .line 651
    goto :goto_6

    .line 652
    :cond_12
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 653
    .line 654
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 655
    .line 656
    .line 657
    move-result v2

    .line 658
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v3

    .line 662
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 663
    .line 664
    .line 665
    move-result v4

    .line 666
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 667
    .line 668
    .line 669
    move-result v5

    .line 670
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 671
    .line 672
    .line 673
    throw v1

    .line 674
    :cond_13
    const/4 v3, 0x0

    .line 675
    invoke-virtual {v0, v3}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 676
    .line 677
    .line 678
    :goto_6
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 679
    .line 680
    .line 681
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG(Z)V

    .line 682
    .line 683
    .line 684
    iget-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 685
    .line 686
    const/16 v3, 0x29

    .line 687
    .line 688
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 689
    .line 690
    .line 691
    new-instance v3, Ljava/lang/StringBuffer;

    .line 692
    .line 693
    const-string v4, "_token = "

    .line 694
    .line 695
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 696
    .line 697
    .line 698
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 699
    .line 700
    .line 701
    move-result-object v2

    .line 702
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 703
    .line 704
    .line 705
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 706
    .line 707
    .line 708
    move-result-object v2

    .line 709
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 710
    .line 711
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 712
    .line 713
    .line 714
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 715
    .line 716
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    goto/16 :goto_8

    .line 720
    .line 721
    :cond_14
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 722
    .line 723
    .line 724
    move-result v3

    .line 725
    if-ne v3, v4, :cond_17

    .line 726
    .line 727
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 728
    .line 729
    .line 730
    move-result v3

    .line 731
    const/16 v4, 0x79

    .line 732
    .line 733
    if-ne v3, v4, :cond_17

    .line 734
    .line 735
    const-string v3, "Type"

    .line 736
    .line 737
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 738
    .line 739
    .line 740
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 741
    .line 742
    .line 743
    move-result v3

    .line 744
    if-eq v3, v13, :cond_16

    .line 745
    .line 746
    if-eq v3, v12, :cond_16

    .line 747
    .line 748
    if-eq v3, v11, :cond_16

    .line 749
    .line 750
    if-eq v3, v10, :cond_16

    .line 751
    .line 752
    if-ne v3, v8, :cond_15

    .line 753
    .line 754
    goto :goto_7

    .line 755
    :cond_15
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 756
    .line 757
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 758
    .line 759
    .line 760
    move-result v2

    .line 761
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 762
    .line 763
    .line 764
    move-result-object v3

    .line 765
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 766
    .line 767
    .line 768
    move-result v4

    .line 769
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 770
    .line 771
    .line 772
    move-result v5

    .line 773
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 774
    .line 775
    .line 776
    throw v1

    .line 777
    :cond_16
    const/4 v3, 0x0

    .line 778
    invoke-virtual {v0, v3}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 779
    .line 780
    .line 781
    :goto_7
    invoke-virtual {v0, v8}, Lantlr/CharScanner;->match(C)V

    .line 782
    .line 783
    .line 784
    invoke-virtual {v0, v2}, Lantlr/actions/cpp/ActionLexer;->mTEXT_ARG(Z)V

    .line 785
    .line 786
    .line 787
    iget-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 788
    .line 789
    const/16 v3, 0x29

    .line 790
    .line 791
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 792
    .line 793
    .line 794
    new-instance v3, Ljava/lang/StringBuffer;

    .line 795
    .line 796
    const-string v4, "_ttype = "

    .line 797
    .line 798
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 799
    .line 800
    .line 801
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v2

    .line 805
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 806
    .line 807
    .line 808
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v2

    .line 812
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 813
    .line 814
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 815
    .line 816
    .line 817
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 818
    .line 819
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 820
    .line 821
    .line 822
    goto :goto_8

    .line 823
    :cond_17
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 824
    .line 825
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 826
    .line 827
    .line 828
    move-result v2

    .line 829
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 830
    .line 831
    .line 832
    move-result-object v3

    .line 833
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 834
    .line 835
    .line 836
    move-result v4

    .line 837
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 838
    .line 839
    .line 840
    move-result v5

    .line 841
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 842
    .line 843
    .line 844
    throw v1

    .line 845
    :cond_18
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 846
    .line 847
    .line 848
    move-result v3

    .line 849
    if-ne v3, v9, :cond_1a

    .line 850
    .line 851
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 852
    .line 853
    .line 854
    move-result v3

    .line 855
    const/16 v4, 0x67

    .line 856
    .line 857
    if-ne v3, v4, :cond_1a

    .line 858
    .line 859
    const-string v2, "$getText"

    .line 860
    .line 861
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 862
    .line 863
    .line 864
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 865
    .line 866
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 867
    .line 868
    .line 869
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 870
    .line 871
    const-string v3, "text.substr(_begin,text.length()-_begin)"

    .line 872
    .line 873
    invoke-virtual {v2, v3}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 874
    .line 875
    .line 876
    :goto_8
    if-eqz p1, :cond_19

    .line 877
    .line 878
    const/4 v2, 0x7

    .line 879
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 880
    .line 881
    .line 882
    move-result-object v2

    .line 883
    new-instance v3, Ljava/lang/String;

    .line 884
    .line 885
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 886
    .line 887
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 888
    .line 889
    .line 890
    move-result-object v4

    .line 891
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 892
    .line 893
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 894
    .line 895
    .line 896
    move-result v5

    .line 897
    sub-int/2addr v5, v1

    .line 898
    invoke-direct {v3, v4, v1, v5}, Ljava/lang/String;-><init>([CII)V

    .line 899
    .line 900
    .line 901
    invoke-virtual {v2, v3}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 902
    .line 903
    .line 904
    goto :goto_9

    .line 905
    :cond_19
    move-object/from16 v2, v16

    .line 906
    .line 907
    :goto_9
    iput-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 908
    .line 909
    return-void

    .line 910
    :cond_1a
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 911
    .line 912
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 913
    .line 914
    .line 915
    move-result v2

    .line 916
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 917
    .line 918
    .line 919
    move-result-object v3

    .line 920
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 921
    .line 922
    .line 923
    move-result v4

    .line 924
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 925
    .line 926
    .line 927
    move-result v5

    .line 928
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 929
    .line 930
    .line 931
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
    const/16 v10, 0x3a

    .line 44
    .line 45
    const/4 v11, 0x0

    .line 46
    const/16 v12, 0x20

    .line 47
    .line 48
    const/16 v13, 0xd

    .line 49
    .line 50
    const/16 v14, 0x9

    .line 51
    .line 52
    if-eq v6, v14, :cond_0

    .line 53
    .line 54
    if-eq v6, v3, :cond_0

    .line 55
    .line 56
    if-eq v6, v13, :cond_0

    .line 57
    .line 58
    if-eq v6, v12, :cond_0

    .line 59
    .line 60
    if-eq v6, v5, :cond_1

    .line 61
    .line 62
    if-eq v6, v10, :cond_1

    .line 63
    .line 64
    if-eq v6, v9, :cond_1

    .line 65
    .line 66
    if-eq v6, v8, :cond_1

    .line 67
    .line 68
    if-eq v6, v7, :cond_1

    .line 69
    .line 70
    packed-switch v6, :pswitch_data_0

    .line 71
    .line 72
    .line 73
    packed-switch v6, :pswitch_data_1

    .line 74
    .line 75
    .line 76
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 77
    .line 78
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 95
    .line 96
    .line 97
    throw v1

    .line 98
    :cond_0
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 99
    .line 100
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    invoke-virtual {v0, v11}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 105
    .line 106
    .line 107
    iget-object v15, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 108
    .line 109
    invoke-virtual {v15, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 110
    .line 111
    .line 112
    :cond_1
    :pswitch_0
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 113
    .line 114
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    invoke-virtual {v0, v4}, Lantlr/actions/cpp/ActionLexer;->mTREE_ELEMENT(Z)V

    .line 119
    .line 120
    .line 121
    iget-object v15, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 122
    .line 123
    invoke-virtual {v15, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 124
    .line 125
    .line 126
    iget-object v6, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 127
    .line 128
    iget-object v15, v0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 129
    .line 130
    invoke-virtual {v6}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v15, v6}, Lantlr/CodeGenerator;->processStringForASTConstructor(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    invoke-virtual {v2, v6}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    const/16 v15, 0x29

    .line 146
    .line 147
    const/16 v7, 0x2c

    .line 148
    .line 149
    if-eq v6, v14, :cond_3

    .line 150
    .line 151
    if-eq v6, v3, :cond_3

    .line 152
    .line 153
    if-eq v6, v13, :cond_3

    .line 154
    .line 155
    if-eq v6, v12, :cond_3

    .line 156
    .line 157
    if-eq v6, v15, :cond_4

    .line 158
    .line 159
    if-ne v6, v7, :cond_2

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_2
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 163
    .line 164
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 181
    .line 182
    .line 183
    throw v1

    .line 184
    :cond_3
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 185
    .line 186
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 187
    .line 188
    .line 189
    move-result v6

    .line 190
    invoke-virtual {v0, v11}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 191
    .line 192
    .line 193
    iget-object v15, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 194
    .line 195
    invoke-virtual {v15, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 196
    .line 197
    .line 198
    :cond_4
    :goto_0
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    if-ne v6, v7, :cond_b

    .line 203
    .line 204
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 205
    .line 206
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 207
    .line 208
    .line 209
    move-result v6

    .line 210
    invoke-virtual {v0, v7}, Lantlr/CharScanner;->match(C)V

    .line 211
    .line 212
    .line 213
    iget-object v15, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 214
    .line 215
    invoke-virtual {v15, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 219
    .line 220
    .line 221
    move-result v6

    .line 222
    if-eq v6, v14, :cond_6

    .line 223
    .line 224
    if-eq v6, v3, :cond_6

    .line 225
    .line 226
    if-eq v6, v13, :cond_6

    .line 227
    .line 228
    if-eq v6, v12, :cond_6

    .line 229
    .line 230
    if-eq v6, v5, :cond_5

    .line 231
    .line 232
    if-eq v6, v10, :cond_5

    .line 233
    .line 234
    if-eq v6, v9, :cond_5

    .line 235
    .line 236
    if-eq v6, v8, :cond_5

    .line 237
    .line 238
    const/16 v15, 0x23

    .line 239
    .line 240
    if-eq v6, v15, :cond_7

    .line 241
    .line 242
    packed-switch v6, :pswitch_data_2

    .line 243
    .line 244
    .line 245
    packed-switch v6, :pswitch_data_3

    .line 246
    .line 247
    .line 248
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 249
    .line 250
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 259
    .line 260
    .line 261
    move-result v4

    .line 262
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 263
    .line 264
    .line 265
    move-result v5

    .line 266
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 267
    .line 268
    .line 269
    throw v1

    .line 270
    :cond_5
    const/16 v15, 0x23

    .line 271
    .line 272
    goto :goto_1

    .line 273
    :cond_6
    const/16 v15, 0x23

    .line 274
    .line 275
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 276
    .line 277
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 278
    .line 279
    .line 280
    move-result v6

    .line 281
    invoke-virtual {v0, v11}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 282
    .line 283
    .line 284
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 285
    .line 286
    invoke-virtual {v5, v6}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 287
    .line 288
    .line 289
    :cond_7
    :goto_1
    :pswitch_1
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 290
    .line 291
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    invoke-virtual {v0, v4}, Lantlr/actions/cpp/ActionLexer;->mTREE_ELEMENT(Z)V

    .line 296
    .line 297
    .line 298
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 299
    .line 300
    invoke-virtual {v6, v5}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 301
    .line 302
    .line 303
    iget-object v5, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 304
    .line 305
    iget-object v6, v0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 306
    .line 307
    invoke-virtual {v5}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    invoke-virtual {v6, v5}, Lantlr/CodeGenerator;->processStringForASTConstructor(Ljava/lang/String;)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    invoke-virtual {v2, v5}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 319
    .line 320
    .line 321
    move-result v5

    .line 322
    if-eq v5, v14, :cond_9

    .line 323
    .line 324
    if-eq v5, v3, :cond_9

    .line 325
    .line 326
    if-eq v5, v13, :cond_9

    .line 327
    .line 328
    if-eq v5, v12, :cond_9

    .line 329
    .line 330
    const/16 v6, 0x29

    .line 331
    .line 332
    if-eq v5, v6, :cond_a

    .line 333
    .line 334
    if-ne v5, v7, :cond_8

    .line 335
    .line 336
    goto :goto_2

    .line 337
    :cond_8
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 338
    .line 339
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 340
    .line 341
    .line 342
    move-result v2

    .line 343
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 348
    .line 349
    .line 350
    move-result v4

    .line 351
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 352
    .line 353
    .line 354
    move-result v5

    .line 355
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 356
    .line 357
    .line 358
    throw v1

    .line 359
    :cond_9
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 360
    .line 361
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    invoke-virtual {v0, v11}, Lantlr/actions/cpp/ActionLexer;->mWS(Z)V

    .line 366
    .line 367
    .line 368
    iget-object v6, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 369
    .line 370
    invoke-virtual {v6, v5}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 371
    .line 372
    .line 373
    :cond_a
    :goto_2
    const/16 v5, 0x28

    .line 374
    .line 375
    goto/16 :goto_0

    .line 376
    .line 377
    :cond_b
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 378
    .line 379
    invoke-virtual {v3, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 380
    .line 381
    .line 382
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 383
    .line 384
    iget-object v4, v0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 385
    .line 386
    invoke-virtual {v4, v2}, Lantlr/CodeGenerator;->getASTCreateString(Lantlr/collections/impl/Vector;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    iget-object v2, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 394
    .line 395
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 396
    .line 397
    .line 398
    move-result v2

    .line 399
    const/16 v3, 0x29

    .line 400
    .line 401
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 402
    .line 403
    .line 404
    iget-object v3, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 405
    .line 406
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 407
    .line 408
    .line 409
    if-eqz p1, :cond_c

    .line 410
    .line 411
    const/16 v2, 0x8

    .line 412
    .line 413
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    new-instance v3, Ljava/lang/String;

    .line 418
    .line 419
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 420
    .line 421
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 426
    .line 427
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 428
    .line 429
    .line 430
    move-result v5

    .line 431
    sub-int/2addr v5, v1

    .line 432
    invoke-direct {v3, v4, v1, v5}, Ljava/lang/String;-><init>([CII)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v2, v3}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    goto :goto_3

    .line 439
    :cond_c
    const/4 v2, 0x0

    .line 440
    :goto_3
    iput-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 441
    .line 442
    return-void

    .line 443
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
    .line 556
    .line 557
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
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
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
    const/16 v6, 0x3a

    .line 23
    .line 24
    if-eq v2, v6, :cond_5

    .line 25
    .line 26
    const/16 v6, 0x5f

    .line 27
    .line 28
    if-eq v2, v6, :cond_5

    .line 29
    .line 30
    packed-switch v2, :pswitch_data_0

    .line 31
    .line 32
    .line 33
    packed-switch v2, :pswitch_data_1

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/4 v6, 0x2

    .line 41
    const/16 v7, 0x23

    .line 42
    .line 43
    if-ne v2, v7, :cond_0

    .line 44
    .line 45
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-ne v2, v3, :cond_0

    .line 50
    .line 51
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 52
    .line 53
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 58
    .line 59
    .line 60
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 61
    .line 62
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mTREE(Z)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-ne v2, v7, :cond_1

    .line 75
    .line 76
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    const/16 v3, 0x5b

    .line 81
    .line 82
    if-ne v2, v3, :cond_1

    .line 83
    .line 84
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 85
    .line 86
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 91
    .line 92
    .line 93
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 94
    .line 95
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mAST_CONSTRUCTOR(Z)V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_0

    .line 102
    .line 103
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-ne v2, v7, :cond_2

    .line 108
    .line 109
    sget-object v2, Lantlr/actions/cpp/ActionLexer;->_tokenSet_12:Lantlr/collections/impl/BitSet;

    .line 110
    .line 111
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_2

    .line 120
    .line 121
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 122
    .line 123
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 128
    .line 129
    .line 130
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 131
    .line 132
    invoke-virtual {v3, v2}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v1}, Lantlr/actions/cpp/ActionLexer;->mID_ELEMENT(Z)Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    iget-object v2, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 140
    .line 141
    if-nez v1, :cond_8

    .line 142
    .line 143
    iget-object v1, p0, Lantlr/actions/cpp/ActionLexer;->generator:Lantlr/CodeGenerator;

    .line 144
    .line 145
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v1, v2, v5}, Lantlr/CodeGenerator;->mapTreeId(Ljava/lang/String;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    if-eqz v1, :cond_8

    .line 154
    .line 155
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 156
    .line 157
    invoke-virtual {v2, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 158
    .line 159
    .line 160
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 161
    .line 162
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-ne v2, v7, :cond_4

    .line 171
    .line 172
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-ne v2, v7, :cond_4

    .line 177
    .line 178
    const-string v1, "##"

    .line 179
    .line 180
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iget-object v2, p0, Lantlr/actions/cpp/ActionLexer;->currentRule:Lantlr/RuleBlock;

    .line 184
    .line 185
    if-eqz v2, :cond_3

    .line 186
    .line 187
    new-instance v1, Ljava/lang/StringBuffer;

    .line 188
    .line 189
    invoke-virtual {v2}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    const-string v2, "_AST"

    .line 201
    .line 202
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 210
    .line 211
    invoke-virtual {v2, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 212
    .line 213
    .line 214
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 215
    .line 216
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    goto :goto_0

    .line 220
    :cond_3
    const-string v2, "\"##\" not valid in this context"

    .line 221
    .line 222
    invoke-virtual {p0, v2}, Lantlr/actions/cpp/ActionLexer;->reportError(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 226
    .line 227
    invoke-virtual {v2, v0}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 228
    .line 229
    .line 230
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 231
    .line 232
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    goto :goto_0

    .line 236
    :cond_4
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 237
    .line 238
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 255
    .line 256
    .line 257
    throw p1

    .line 258
    :pswitch_0
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mAST_CONSTRUCTOR(Z)V

    .line 259
    .line 260
    .line 261
    goto :goto_0

    .line 262
    :cond_5
    :pswitch_1
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mID_ELEMENT(Z)Z

    .line 263
    .line 264
    .line 265
    goto :goto_0

    .line 266
    :cond_6
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mTREE(Z)V

    .line 267
    .line 268
    .line 269
    goto :goto_0

    .line 270
    :cond_7
    invoke-virtual {p0, v4}, Lantlr/actions/cpp/ActionLexer;->mSTRING(Z)V

    .line 271
    .line 272
    .line 273
    :cond_8
    :goto_0
    if-eqz p1, :cond_9

    .line 274
    .line 275
    const/16 p1, 0x9

    .line 276
    .line 277
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    new-instance p1, Ljava/lang/String;

    .line 282
    .line 283
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 284
    .line 285
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 290
    .line 291
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    .line 292
    .line 293
    .line 294
    move-result v2

    .line 295
    sub-int/2addr v2, v0

    .line 296
    invoke-direct {p1, v1, v0, v2}, Ljava/lang/String;-><init>([CII)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v5, p1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    :cond_9
    iput-object v5, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 303
    .line 304
    return-void

    .line 305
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
    .line 360
    .line 361
    .line 362
    .line 363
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
    iget-object v1, p0, Lantlr/actions/cpp/ActionLexer;->transInfo:Lantlr/ActionTransInfo;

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
    invoke-virtual {p0, v0}, Lantlr/actions/cpp/ActionLexer;->mACTION(Z)V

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
    iget-object v0, p0, Lantlr/actions/cpp/ActionLexer;->antlrTool:Lantlr/Tool;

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
    iget-object v0, p0, Lantlr/actions/cpp/ActionLexer;->antlrTool:Lantlr/Tool;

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
    iget-object v0, p0, Lantlr/actions/cpp/ActionLexer;->antlrTool:Lantlr/Tool;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lantlr/actions/cpp/ActionLexer;->antlrTool:Lantlr/Tool;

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
    iput-object p1, p0, Lantlr/actions/cpp/ActionLexer;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    return-void
.end method
