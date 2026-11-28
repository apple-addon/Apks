.class public Lantlr/ANTLRTokdefParser;
.super Lantlr/LLkParser;
.source "SourceFile"

# interfaces
.implements Lantlr/ANTLRTokdefParserTokenTypes;


# static fields
.field public static final _tokenNames:[Ljava/lang/String;

.field public static final _tokenSet_0:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_1:Lantlr/collections/impl/BitSet;


# instance fields
.field private antlrTool:Lantlr/Tool;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    const-string v14, "DIGIT"

    .line 2
    .line 3
    const-string v15, "XDIGIT"

    .line 4
    .line 5
    const-string v0, "<0>"

    .line 6
    .line 7
    const-string v1, "EOF"

    .line 8
    .line 9
    const-string v2, "<2>"

    .line 10
    .line 11
    const-string v3, "NULL_TREE_LOOKAHEAD"

    .line 12
    .line 13
    const-string v4, "ID"

    .line 14
    .line 15
    const-string v5, "STRING"

    .line 16
    .line 17
    const-string v6, "ASSIGN"

    .line 18
    .line 19
    const-string v7, "LPAREN"

    .line 20
    .line 21
    const-string v8, "RPAREN"

    .line 22
    .line 23
    const-string v9, "INT"

    .line 24
    .line 25
    const-string v10, "WS"

    .line 26
    .line 27
    const-string v11, "SL_COMMENT"

    .line 28
    .line 29
    const-string v12, "ML_COMMENT"

    .line 30
    .line 31
    const-string v13, "ESC"

    .line 32
    .line 33
    filled-new-array/range {v0 .. v15}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, Lantlr/ANTLRTokdefParser;->_tokenNames:[Ljava/lang/String;

    .line 38
    .line 39
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 40
    .line 41
    invoke-static {}, Lantlr/ANTLRTokdefParser;->mk_tokenSet_0()[J

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lantlr/ANTLRTokdefParser;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 49
    .line 50
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 51
    .line 52
    invoke-static {}, Lantlr/ANTLRTokdefParser;->mk_tokenSet_1()[J

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lantlr/ANTLRTokdefParser;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 60
    .line 61
    return-void
.end method

.method public constructor <init>(Lantlr/ParserSharedInputState;)V
    .locals 1

    const/4 v0, 0x3

    .line 7
    invoke-direct {p0, p1, v0}, Lantlr/LLkParser;-><init>(Lantlr/ParserSharedInputState;I)V

    .line 8
    sget-object p1, Lantlr/ANTLRTokdefParser;->_tokenNames:[Ljava/lang/String;

    iput-object p1, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lantlr/TokenBuffer;)V
    .locals 1

    const/4 v0, 0x3

    .line 3
    invoke-direct {p0, p1, v0}, Lantlr/ANTLRTokdefParser;-><init>(Lantlr/TokenBuffer;I)V

    return-void
.end method

.method public constructor <init>(Lantlr/TokenBuffer;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenBuffer;I)V

    .line 2
    sget-object p1, Lantlr/ANTLRTokdefParser;->_tokenNames:[Ljava/lang/String;

    iput-object p1, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lantlr/TokenStream;)V
    .locals 1

    const/4 v0, 0x3

    .line 6
    invoke-direct {p0, p1, v0}, Lantlr/ANTLRTokdefParser;-><init>(Lantlr/TokenStream;I)V

    return-void
.end method

.method public constructor <init>(Lantlr/TokenStream;I)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenStream;I)V

    .line 5
    sget-object p1, Lantlr/ANTLRTokdefParser;->_tokenNames:[Ljava/lang/String;

    iput-object p1, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    return-void
.end method

.method private static final mk_tokenSet_0()[J
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/16 v2, 0x2

    .line 6
    .line 7
    aput-wide v2, v0, v1

    .line 8
    .line 9
    return-object v0
.end method

.method private static final mk_tokenSet_1()[J
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/16 v2, 0x32

    .line 6
    .line 7
    aput-wide v2, v0, v1

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final file(Lantlr/ImportVocabTokenManager;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-virtual {p0, v1}, Lantlr/Parser;->match(I)V

    .line 7
    .line 8
    .line 9
    :goto_0
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eq v2, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x5

    .line 20
    if-ne v2, v3, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :catch_0
    move-exception p1

    .line 24
    goto :goto_2

    .line 25
    :cond_0
    :goto_1
    invoke-virtual {p0, p1}, Lantlr/ANTLRTokdefParser;->line(Lantlr/ImportVocabTokenManager;)V
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_2
    invoke-virtual {p0, p1}, Lantlr/ANTLRTokdefParser;->reportError(Lantlr/RecognitionException;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 33
    .line 34
    .line 35
    sget-object p1, Lantlr/ANTLRTokdefParser;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public getTool()Lantlr/Tool;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ANTLRTokdefParser;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    return-object v0
.end method

.method public final line(Lantlr/ImportVocabTokenManager;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/16 v2, 0x9

    .line 7
    .line 8
    const/4 v3, 0x6

    .line 9
    const/4 v4, 0x5

    .line 10
    const/4 v5, 0x0

    .line 11
    if-ne v1, v4, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0, v4}, Lantlr/Parser;->match(I)V

    .line 18
    .line 19
    .line 20
    move-object v6, v5

    .line 21
    move-object v5, v1

    .line 22
    move-object v1, v6

    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :catch_0
    move-exception p1

    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v6, 0x3

    .line 33
    const/4 v7, 0x2

    .line 34
    const/4 v8, 0x4

    .line 35
    if-ne v1, v8, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, v7}, Lantlr/LLkParser;->LA(I)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-ne v1, v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0, v6}, Lantlr/LLkParser;->LA(I)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-ne v1, v4, :cond_1

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p0, v8}, Lantlr/Parser;->match(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v3}, Lantlr/Parser;->match(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {p0, v4}, Lantlr/Parser;->match(I)V

    .line 64
    .line 65
    .line 66
    move-object v10, v6

    .line 67
    move-object v6, v5

    .line 68
    move-object v5, v10

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-ne v1, v8, :cond_2

    .line 75
    .line 76
    invoke-virtual {p0, v7}, Lantlr/LLkParser;->LA(I)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    const/4 v9, 0x7

    .line 81
    if-ne v1, v9, :cond_2

    .line 82
    .line 83
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {p0, v8}, Lantlr/Parser;->match(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v9}, Lantlr/Parser;->match(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {p0, v4}, Lantlr/Parser;->match(I)V

    .line 98
    .line 99
    .line 100
    const/16 v4, 0x8

    .line 101
    .line 102
    invoke-virtual {p0, v4}, Lantlr/Parser;->match(I)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_2
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-ne v1, v8, :cond_4

    .line 111
    .line 112
    invoke-virtual {p0, v7}, Lantlr/LLkParser;->LA(I)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-ne v1, v3, :cond_4

    .line 117
    .line 118
    invoke-virtual {p0, v6}, Lantlr/LLkParser;->LA(I)I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-ne v1, v2, :cond_4

    .line 123
    .line 124
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {p0, v8}, Lantlr/Parser;->match(I)V

    .line 129
    .line 130
    .line 131
    move-object v6, v5

    .line 132
    :goto_0
    invoke-virtual {p0, v3}, Lantlr/Parser;->match(I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {p0, v2}, Lantlr/Parser;->match(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz v5, :cond_3

    .line 151
    .line 152
    invoke-virtual {v5}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    invoke-virtual {p1, v2, v0}, Lantlr/ImportVocabTokenManager;->define(Ljava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    if-eqz v1, :cond_5

    .line 164
    .line 165
    invoke-virtual {v5}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {p1, v0}, Lantlr/SimpleTokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Lantlr/StringLiteralSymbol;

    .line 174
    .line 175
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-virtual {v0, v2}, Lantlr/StringLiteralSymbol;->setLabel(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {p1, v1, v0}, Lantlr/SimpleTokenManager;->mapToTokenSymbol(Ljava/lang/String;Lantlr/TokenSymbol;)V

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_3
    if-eqz v1, :cond_5

    .line 191
    .line 192
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    invoke-virtual {p1, v2, v0}, Lantlr/ImportVocabTokenManager;->define(Ljava/lang/String;I)V

    .line 201
    .line 202
    .line 203
    if-eqz v6, :cond_5

    .line 204
    .line 205
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {p1, v0}, Lantlr/SimpleTokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-virtual {v6}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-virtual {p1, v0}, Lantlr/TokenSymbol;->setParaphrase(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_4
    new-instance p1, Lantlr/NoViableAltException;

    .line 222
    .line 223
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-direct {p1, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    throw p1
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 235
    :goto_1
    invoke-virtual {p0, p1}, Lantlr/ANTLRTokdefParser;->reportError(Lantlr/RecognitionException;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 239
    .line 240
    .line 241
    sget-object p1, Lantlr/ANTLRTokdefParser;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 242
    .line 243
    invoke-virtual {p0, p1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 244
    .line 245
    .line 246
    :cond_5
    :goto_2
    return-void
.end method

.method public reportError(Lantlr/RecognitionException;)V
    .locals 4

    .line 4
    invoke-virtual {p0}, Lantlr/ANTLRTokdefParser;->getTool()Lantlr/Tool;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lantlr/ANTLRTokdefParser;->getTool()Lantlr/Tool;

    move-result-object v0

    invoke-virtual {p1}, Lantlr/RecognitionException;->getErrorMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lantlr/RecognitionException;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lantlr/RecognitionException;->getLine()I

    move-result v3

    invoke-virtual {p1}, Lantlr/RecognitionException;->getColumn()I

    move-result p1

    invoke-virtual {v0, v1, v2, v3, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    goto :goto_0

    .line 6
    :cond_0
    invoke-super {p0, p1}, Lantlr/Parser;->reportError(Lantlr/RecognitionException;)V

    :goto_0
    return-void
.end method

.method public reportError(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lantlr/ANTLRTokdefParser;->getTool()Lantlr/Tool;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lantlr/ANTLRTokdefParser;->getTool()Lantlr/Tool;

    move-result-object v0

    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    move-result-object v1

    const/4 v2, -0x1

    invoke-virtual {v0, p1, v1, v2, v2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-super {p0, p1}, Lantlr/Parser;->reportError(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public reportWarning(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lantlr/ANTLRTokdefParser;->getTool()Lantlr/Tool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lantlr/ANTLRTokdefParser;->getTool()Lantlr/Tool;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, -0x1

    .line 16
    invoke-virtual {v0, p1, v1, v2, v2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-super {p0, p1}, Lantlr/Parser;->reportWarning(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public setTool(Lantlr/Tool;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ANTLRTokdefParser;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lantlr/ANTLRTokdefParser;->antlrTool:Lantlr/Tool;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "antlr.Tool already registered"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method
