.class public Lantlr/preprocessor/Preprocessor;
.super Lantlr/LLkParser;
.source "SourceFile"

# interfaces
.implements Lantlr/preprocessor/PreprocessorTokenTypes;


# static fields
.field public static final _tokenNames:[Ljava/lang/String;

.field public static final _tokenSet_0:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_1:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_2:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_3:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_4:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_5:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_6:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_7:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_8:Lantlr/collections/impl/BitSet;


# instance fields
.field private antlrTool:Lantlr/Tool;


# direct methods
.method static constructor <clinit>()V
    .locals 43

    .line 1
    const-string v41, "DIGIT"

    .line 2
    .line 3
    const-string v42, "XDIGIT"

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
    const-string v4, "\"tokens\""

    .line 14
    .line 15
    const-string v5, "HEADER_ACTION"

    .line 16
    .line 17
    const-string v6, "SUBRULE_BLOCK"

    .line 18
    .line 19
    const-string v7, "ACTION"

    .line 20
    .line 21
    const-string v8, "\"class\""

    .line 22
    .line 23
    const-string v9, "ID"

    .line 24
    .line 25
    const-string v10, "\"extends\""

    .line 26
    .line 27
    const-string v11, "SEMI"

    .line 28
    .line 29
    const-string v12, "TOKENS_SPEC"

    .line 30
    .line 31
    const-string v13, "OPTIONS_START"

    .line 32
    .line 33
    const-string v14, "ASSIGN_RHS"

    .line 34
    .line 35
    const-string v15, "RCURLY"

    .line 36
    .line 37
    const-string v16, "\"protected\""

    .line 38
    .line 39
    const-string v17, "\"private\""

    .line 40
    .line 41
    const-string v18, "\"public\""

    .line 42
    .line 43
    const-string v19, "BANG"

    .line 44
    .line 45
    const-string v20, "ARG_ACTION"

    .line 46
    .line 47
    const-string v21, "\"returns\""

    .line 48
    .line 49
    const-string v22, "RULE_BLOCK"

    .line 50
    .line 51
    const-string v23, "\"throws\""

    .line 52
    .line 53
    const-string v24, "COMMA"

    .line 54
    .line 55
    const-string v25, "\"exception\""

    .line 56
    .line 57
    const-string v26, "\"catch\""

    .line 58
    .line 59
    const-string v27, "ALT"

    .line 60
    .line 61
    const-string v28, "ELEMENT"

    .line 62
    .line 63
    const-string v29, "LPAREN"

    .line 64
    .line 65
    const-string v30, "RPAREN"

    .line 66
    .line 67
    const-string v31, "ID_OR_KEYWORD"

    .line 68
    .line 69
    const-string v32, "CURLY_BLOCK_SCARF"

    .line 70
    .line 71
    const-string v33, "WS"

    .line 72
    .line 73
    const-string v34, "NEWLINE"

    .line 74
    .line 75
    const-string v35, "COMMENT"

    .line 76
    .line 77
    const-string v36, "SL_COMMENT"

    .line 78
    .line 79
    const-string v37, "ML_COMMENT"

    .line 80
    .line 81
    const-string v38, "CHAR_LITERAL"

    .line 82
    .line 83
    const-string v39, "STRING_LITERAL"

    .line 84
    .line 85
    const-string v40, "ESC"

    .line 86
    .line 87
    filled-new-array/range {v0 .. v42}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenNames:[Ljava/lang/String;

    .line 92
    .line 93
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 94
    .line 95
    invoke-static {}, Lantlr/preprocessor/Preprocessor;->mk_tokenSet_0()[J

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 100
    .line 101
    .line 102
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 103
    .line 104
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 105
    .line 106
    invoke-static {}, Lantlr/preprocessor/Preprocessor;->mk_tokenSet_1()[J

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 111
    .line 112
    .line 113
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 114
    .line 115
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 116
    .line 117
    invoke-static {}, Lantlr/preprocessor/Preprocessor;->mk_tokenSet_2()[J

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 122
    .line 123
    .line 124
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 125
    .line 126
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 127
    .line 128
    invoke-static {}, Lantlr/preprocessor/Preprocessor;->mk_tokenSet_3()[J

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 133
    .line 134
    .line 135
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 136
    .line 137
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 138
    .line 139
    invoke-static {}, Lantlr/preprocessor/Preprocessor;->mk_tokenSet_4()[J

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 144
    .line 145
    .line 146
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 147
    .line 148
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 149
    .line 150
    invoke-static {}, Lantlr/preprocessor/Preprocessor;->mk_tokenSet_5()[J

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 155
    .line 156
    .line 157
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 158
    .line 159
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 160
    .line 161
    invoke-static {}, Lantlr/preprocessor/Preprocessor;->mk_tokenSet_6()[J

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 166
    .line 167
    .line 168
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 169
    .line 170
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 171
    .line 172
    invoke-static {}, Lantlr/preprocessor/Preprocessor;->mk_tokenSet_7()[J

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 177
    .line 178
    .line 179
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_7:Lantlr/collections/impl/BitSet;

    .line 180
    .line 181
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 182
    .line 183
    invoke-static {}, Lantlr/preprocessor/Preprocessor;->mk_tokenSet_8()[J

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 188
    .line 189
    .line 190
    sput-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_8:Lantlr/collections/impl/BitSet;

    .line 191
    .line 192
    return-void
.end method

.method public constructor <init>(Lantlr/ParserSharedInputState;)V
    .locals 1

    const/4 v0, 0x1

    .line 7
    invoke-direct {p0, p1, v0}, Lantlr/LLkParser;-><init>(Lantlr/ParserSharedInputState;I)V

    .line 8
    sget-object p1, Lantlr/preprocessor/Preprocessor;->_tokenNames:[Ljava/lang/String;

    iput-object p1, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lantlr/TokenBuffer;)V
    .locals 1

    const/4 v0, 0x1

    .line 3
    invoke-direct {p0, p1, v0}, Lantlr/preprocessor/Preprocessor;-><init>(Lantlr/TokenBuffer;I)V

    return-void
.end method

.method public constructor <init>(Lantlr/TokenBuffer;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenBuffer;I)V

    .line 2
    sget-object p1, Lantlr/preprocessor/Preprocessor;->_tokenNames:[Ljava/lang/String;

    iput-object p1, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lantlr/TokenStream;)V
    .locals 1

    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, p1, v0}, Lantlr/preprocessor/Preprocessor;-><init>(Lantlr/TokenStream;I)V

    return-void
.end method

.method public constructor <init>(Lantlr/TokenStream;I)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenStream;I)V

    .line 5
    sget-object p1, Lantlr/preprocessor/Preprocessor;->_tokenNames:[Ljava/lang/String;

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
    const-wide/32 v2, 0x471382

    .line 6
    .line 7
    .line 8
    aput-wide v2, v0, v1

    .line 9
    .line 10
    return-object v0
.end method

.method private static final mk_tokenSet_2()[J
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/32 v2, 0x70200

    .line 6
    .line 7
    .line 8
    aput-wide v2, v0, v1

    .line 9
    .line 10
    return-object v0
.end method

.method private static final mk_tokenSet_3()[J
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/16 v2, 0x182

    .line 6
    .line 7
    aput-wide v2, v0, v1

    .line 8
    .line 9
    return-object v0
.end method

.method private static final mk_tokenSet_4()[J
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/16 v2, 0x800

    .line 6
    .line 7
    aput-wide v2, v0, v1

    .line 8
    .line 9
    return-object v0
.end method

.method private static final mk_tokenSet_5()[J
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/32 v2, 0x70382

    .line 6
    .line 7
    .line 8
    aput-wide v2, v0, v1

    .line 9
    .line 10
    return-object v0
.end method

.method private static final mk_tokenSet_6()[J
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/32 v2, 0x402080

    .line 6
    .line 7
    .line 8
    aput-wide v2, v0, v1

    .line 9
    .line 10
    return-object v0
.end method

.method private static final mk_tokenSet_7()[J
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/32 v2, 0x2070382

    .line 6
    .line 7
    .line 8
    aput-wide v2, v0, v1

    .line 9
    .line 10
    return-object v0
.end method

.method private static final mk_tokenSet_8()[J
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/32 v2, 0x6070382

    .line 6
    .line 7
    .line 8
    aput-wide v2, v0, v1

    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public final class_def(Ljava/lang/String;Lantlr/preprocessor/Hierarchy;)Lantlr/preprocessor/Grammar;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    new-instance v0, Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lantlr/collections/impl/IndexedVector;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    :try_start_0
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/16 v4, 0x8

    .line 15
    .line 16
    const/4 v5, 0x7

    .line 17
    if-eq v3, v5, :cond_1

    .line 18
    .line 19
    if-ne v3, v4, :cond_0

    .line 20
    .line 21
    move-object v3, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Lantlr/NoViableAltException;

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-direct {p1, p2, v0}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :catch_0
    move-exception p1

    .line 38
    goto/16 :goto_4

    .line 39
    .line 40
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {p0, v5}, Lantlr/Parser;->match(I)V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-virtual {p0, v4}, Lantlr/Parser;->match(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    const/16 v6, 0x9

    .line 55
    .line 56
    invoke-virtual {p0, v6}, Lantlr/Parser;->match(I)V

    .line 57
    .line 58
    .line 59
    const/16 v7, 0xa

    .line 60
    .line 61
    invoke-virtual {p0, v7}, Lantlr/Parser;->match(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    invoke-virtual {p0, v6}, Lantlr/Parser;->match(I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    const/4 v9, 0x6

    .line 76
    const/16 v10, 0xb

    .line 77
    .line 78
    if-eq v8, v9, :cond_3

    .line 79
    .line 80
    if-ne v8, v10, :cond_2

    .line 81
    .line 82
    move-object v8, v2

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    new-instance p1, Lantlr/NoViableAltException;

    .line 85
    .line 86
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-direct {p1, p2, v0}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :cond_3
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->superClass()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    :goto_1
    invoke-virtual {p0, v10}, Lantlr/Parser;->match(I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    invoke-virtual {p2, v9}, Lantlr/preprocessor/Hierarchy;->getGrammar(Ljava/lang/String;)Lantlr/preprocessor/Grammar;

    .line 110
    .line 111
    .line 112
    move-result-object v9
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    if-nez v9, :cond_d

    .line 114
    .line 115
    :try_start_1
    new-instance p1, Lantlr/preprocessor/Grammar;

    .line 116
    .line 117
    invoke-virtual {p2}, Lantlr/preprocessor/Hierarchy;->getTool()Lantlr/Tool;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v7}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    invoke-direct {p1, p2, v4, v7, v0}, Lantlr/preprocessor/Grammar;-><init>(Lantlr/Tool;Ljava/lang/String;Ljava/lang/String;Lantlr/collections/impl/IndexedVector;)V
    :try_end_1
    .catch Lantlr/RecognitionException; {:try_start_1 .. :try_end_1} :catch_2

    .line 130
    .line 131
    .line 132
    :try_start_2
    iput-object v8, p1, Lantlr/preprocessor/Grammar;->superClass:Ljava/lang/String;

    .line 133
    .line 134
    if-eqz v3, :cond_4

    .line 135
    .line 136
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    invoke-virtual {p1, p2}, Lantlr/preprocessor/Grammar;->setPreambleAction(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catch_1
    move-exception p2

    .line 145
    move-object v2, p1

    .line 146
    move-object p1, p2

    .line 147
    goto/16 :goto_4

    .line 148
    .line 149
    :cond_4
    :goto_2
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    const/16 v0, 0xc

    .line 154
    .line 155
    if-eq p2, v5, :cond_6

    .line 156
    .line 157
    if-eq p2, v6, :cond_6

    .line 158
    .line 159
    if-eq p2, v0, :cond_6

    .line 160
    .line 161
    const/16 v3, 0xd

    .line 162
    .line 163
    if-eq p2, v3, :cond_5

    .line 164
    .line 165
    packed-switch p2, :pswitch_data_0

    .line 166
    .line 167
    .line 168
    new-instance p2, Lantlr/NoViableAltException;

    .line 169
    .line 170
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-direct {p2, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p2

    .line 182
    :cond_5
    invoke-virtual {p0, p1}, Lantlr/preprocessor/Preprocessor;->optionSpec(Lantlr/preprocessor/Grammar;)Lantlr/collections/impl/IndexedVector;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    :cond_6
    :pswitch_0
    invoke-virtual {p1, v2}, Lantlr/preprocessor/Grammar;->setOptions(Lantlr/collections/impl/IndexedVector;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 190
    .line 191
    .line 192
    move-result p2

    .line 193
    if-eq p2, v5, :cond_8

    .line 194
    .line 195
    if-eq p2, v6, :cond_8

    .line 196
    .line 197
    if-eq p2, v0, :cond_7

    .line 198
    .line 199
    packed-switch p2, :pswitch_data_1

    .line 200
    .line 201
    .line 202
    new-instance p2, Lantlr/NoViableAltException;

    .line 203
    .line 204
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    invoke-direct {p2, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p2

    .line 216
    :cond_7
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 217
    .line 218
    .line 219
    move-result-object p2

    .line 220
    invoke-virtual {p0, v0}, Lantlr/Parser;->match(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    invoke-virtual {p1, p2}, Lantlr/preprocessor/Grammar;->setTokenSection(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    :cond_8
    :pswitch_1
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 231
    .line 232
    .line 233
    move-result p2

    .line 234
    if-eq p2, v5, :cond_9

    .line 235
    .line 236
    if-eq p2, v6, :cond_a

    .line 237
    .line 238
    packed-switch p2, :pswitch_data_2

    .line 239
    .line 240
    .line 241
    new-instance p2, Lantlr/NoViableAltException;

    .line 242
    .line 243
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    invoke-direct {p2, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    throw p2

    .line 255
    :cond_9
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 256
    .line 257
    .line 258
    move-result-object p2

    .line 259
    invoke-virtual {p0, v5}, Lantlr/Parser;->match(I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    invoke-virtual {p1, p2}, Lantlr/preprocessor/Grammar;->setMemberAction(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    :cond_a
    :pswitch_2
    const/4 p2, 0x0

    .line 270
    :goto_3
    sget-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 271
    .line 272
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    invoke-virtual {v0, v2}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    if-eqz v0, :cond_b

    .line 281
    .line 282
    invoke-virtual {p0, p1}, Lantlr/preprocessor/Preprocessor;->rule(Lantlr/preprocessor/Grammar;)V

    .line 283
    .line 284
    .line 285
    add-int/lit8 p2, p2, 0x1

    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_b
    if-lt p2, v1, :cond_c

    .line 289
    .line 290
    goto :goto_5

    .line 291
    :cond_c
    new-instance p2, Lantlr/NoViableAltException;

    .line 292
    .line 293
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    invoke-direct {p2, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    throw p2
    :try_end_2
    .catch Lantlr/RecognitionException; {:try_start_2 .. :try_end_2} :catch_1

    .line 305
    :catch_2
    move-exception p1

    .line 306
    move-object v2, v9

    .line 307
    goto :goto_4

    .line 308
    :cond_d
    :try_start_3
    new-instance p2, Lantlr/SemanticException;

    .line 309
    .line 310
    new-instance v0, Ljava/lang/StringBuffer;

    .line 311
    .line 312
    const-string v1, "redefinition of grammar "

    .line 313
    .line 314
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-virtual {v4}, Lantlr/Token;->getLine()I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    invoke-virtual {v4}, Lantlr/Token;->getColumn()I

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    invoke-direct {p2, v0, p1, v1, v3}, Lantlr/SemanticException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    .line 337
    .line 338
    .line 339
    throw p2
    :try_end_3
    .catch Lantlr/RecognitionException; {:try_start_3 .. :try_end_3} :catch_0

    .line 340
    :goto_4
    invoke-virtual {p0, p1}, Lantlr/preprocessor/Preprocessor;->reportError(Lantlr/RecognitionException;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 344
    .line 345
    .line 346
    sget-object p1, Lantlr/preprocessor/Preprocessor;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 347
    .line 348
    invoke-virtual {p0, p1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 349
    .line 350
    .line 351
    move-object p1, v2

    .line 352
    :goto_5
    return-object p1

    .line 353
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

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
    .packed-switch 0x10
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    :pswitch_data_2
    .packed-switch 0x10
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method

.method public final exceptionGroup()Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    :goto_0
    const/4 v1, 0x1

    .line 4
    :try_start_0
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/16 v2, 0x19

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->exceptionSpec()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v2, Ljava/lang/StringBuffer;

    .line 17
    .line 18
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception v1

    .line 34
    invoke-virtual {p0, v1}, Lantlr/preprocessor/Preprocessor;->reportError(Lantlr/RecognitionException;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 38
    .line 39
    .line 40
    sget-object v1, Lantlr/preprocessor/Preprocessor;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 41
    .line 42
    invoke-virtual {p0, v1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-object v0
.end method

.method public final exceptionHandler()Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0, v0}, Lantlr/Parser;->match(I)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/16 v2, 0x14

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Lantlr/Parser;->match(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v2, 0x7

    .line 21
    invoke-virtual {p0, v2}, Lantlr/Parser;->match(I)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuffer;

    .line 25
    .line 26
    const-string v3, "line.separator"

    .line 27
    .line 28
    invoke-static {v3}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v3, "catch "

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    const-string v1, " "

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    goto :goto_0

    .line 68
    :catch_0
    move-exception v0

    .line 69
    invoke-virtual {p0, v0}, Lantlr/preprocessor/Preprocessor;->reportError(Lantlr/RecognitionException;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 73
    .line 74
    .line 75
    sget-object v0, Lantlr/preprocessor/Preprocessor;->_tokenSet_8:Lantlr/collections/impl/BitSet;

    .line 76
    .line 77
    invoke-virtual {p0, v0}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 78
    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    :goto_0
    return-object v0
.end method

.method public final exceptionSpec()Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "line.separator"

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "exception "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/16 v1, 0x19

    .line 26
    .line 27
    :try_start_0
    invoke-virtual {p0, v1}, Lantlr/Parser;->match(I)V

    .line 28
    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    invoke-virtual {p0, v2}, Lantlr/LLkParser;->LA(I)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    const/16 v4, 0x1a

    .line 36
    .line 37
    if-eq v3, v2, :cond_1

    .line 38
    .line 39
    const/16 v5, 0x14

    .line 40
    .line 41
    if-eq v3, v5, :cond_0

    .line 42
    .line 43
    const/4 v5, 0x7

    .line 44
    if-eq v3, v5, :cond_1

    .line 45
    .line 46
    const/16 v5, 0x8

    .line 47
    .line 48
    if-eq v3, v5, :cond_1

    .line 49
    .line 50
    const/16 v5, 0x9

    .line 51
    .line 52
    if-eq v3, v5, :cond_1

    .line 53
    .line 54
    if-eq v3, v1, :cond_1

    .line 55
    .line 56
    if-eq v3, v4, :cond_1

    .line 57
    .line 58
    packed-switch v3, :pswitch_data_0

    .line 59
    .line 60
    .line 61
    new-instance v1, Lantlr/NoViableAltException;

    .line 62
    .line 63
    invoke-virtual {p0, v2}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-direct {v1, v2, v3}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v1

    .line 75
    :catch_0
    move-exception v1

    .line 76
    goto :goto_1

    .line 77
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p0, v5}, Lantlr/Parser;->match(I)V

    .line 82
    .line 83
    .line 84
    new-instance v3, Ljava/lang/StringBuffer;

    .line 85
    .line 86
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    :cond_1
    :goto_0
    :pswitch_0
    invoke-virtual {p0, v2}, Lantlr/LLkParser;->LA(I)I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-ne v1, v4, :cond_2

    .line 109
    .line 110
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->exceptionHandler()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    new-instance v3, Ljava/lang/StringBuffer;

    .line 115
    .line 116
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 130
    goto :goto_0

    .line 131
    :goto_1
    invoke-virtual {p0, v1}, Lantlr/preprocessor/Preprocessor;->reportError(Lantlr/RecognitionException;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 135
    .line 136
    .line 137
    sget-object v1, Lantlr/preprocessor/Preprocessor;->_tokenSet_7:Lantlr/collections/impl/BitSet;

    .line 138
    .line 139
    invoke-virtual {p0, v1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 140
    .line 141
    .line 142
    :cond_2
    return-object v0

    .line 143
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public getTool()Lantlr/Tool;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Preprocessor;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    return-object v0
.end method

.method public final grammarFile(Lantlr/preprocessor/Hierarchy;Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    :goto_0
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x5

    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v2}, Lantlr/Parser;->match(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Lantlr/preprocessor/Hierarchy;->getFile(Ljava/lang/String;)Lantlr/preprocessor/GrammarFile;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v1, v0}, Lantlr/preprocessor/GrammarFile;->addHeaderAction(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto :goto_3

    .line 30
    :cond_0
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/16 v2, 0x8

    .line 35
    .line 36
    const/4 v3, 0x7

    .line 37
    const/4 v4, 0x0

    .line 38
    if-eq v1, v0, :cond_3

    .line 39
    .line 40
    const/16 v5, 0xd

    .line 41
    .line 42
    if-eq v1, v5, :cond_2

    .line 43
    .line 44
    if-eq v1, v3, :cond_3

    .line 45
    .line 46
    if-ne v1, v2, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p1, Lantlr/NoViableAltException;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-direct {p1, p2, v0}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1

    .line 63
    :cond_2
    invoke-virtual {p0, v4}, Lantlr/preprocessor/Preprocessor;->optionSpec(Lantlr/preprocessor/Grammar;)Lantlr/collections/impl/IndexedVector;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    :cond_3
    :goto_1
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eq v1, v3, :cond_5

    .line 72
    .line 73
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-ne v1, v2, :cond_4

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    invoke-virtual {p0, v0}, Lantlr/Parser;->match(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_5
    :goto_2
    invoke-virtual {p0, p2, p1}, Lantlr/preprocessor/Preprocessor;->class_def(Ljava/lang/String;Lantlr/preprocessor/Hierarchy;)Lantlr/preprocessor/Grammar;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-eqz v1, :cond_6

    .line 89
    .line 90
    if-eqz v4, :cond_6

    .line 91
    .line 92
    invoke-virtual {p1, p2}, Lantlr/preprocessor/Hierarchy;->getFile(Ljava/lang/String;)Lantlr/preprocessor/GrammarFile;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v5, v4}, Lantlr/preprocessor/GrammarFile;->setOptions(Lantlr/collections/impl/IndexedVector;)V

    .line 97
    .line 98
    .line 99
    :cond_6
    if-eqz v1, :cond_3

    .line 100
    .line 101
    invoke-virtual {v1, p2}, Lantlr/preprocessor/Grammar;->setFileName(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v1}, Lantlr/preprocessor/Hierarchy;->addGrammar(Lantlr/preprocessor/Grammar;)V
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :goto_3
    invoke-virtual {p0, p1}, Lantlr/preprocessor/Preprocessor;->reportError(Lantlr/RecognitionException;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 112
    .line 113
    .line 114
    sget-object p1, Lantlr/preprocessor/Preprocessor;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 117
    .line 118
    .line 119
    :goto_4
    return-void
.end method

.method public final optionSpec(Lantlr/preprocessor/Grammar;)Lantlr/collections/impl/IndexedVector;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    new-instance v0, Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    invoke-direct {v0}, Lantlr/collections/impl/IndexedVector;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0xd

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0, v1}, Lantlr/Parser;->match(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    :goto_0
    const/4 v1, 0x1

    .line 12
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/16 v3, 0x9

    .line 17
    .line 18
    if-ne v2, v3, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p0, v3}, Lantlr/Parser;->match(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const/16 v4, 0xe

    .line 32
    .line 33
    invoke-virtual {p0, v4}, Lantlr/Parser;->match(I)V

    .line 34
    .line 35
    .line 36
    new-instance v4, Lantlr/preprocessor/Option;

    .line 37
    .line 38
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    invoke-direct {v4, v5, v6, p1}, Lantlr/preprocessor/Option;-><init>(Ljava/lang/String;Ljava/lang/String;Lantlr/preprocessor/Grammar;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v4}, Lantlr/preprocessor/Option;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {v0, v5, v4}, Lantlr/collections/impl/IndexedVector;->appendElement(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    const-string v5, "importVocab"

    .line 63
    .line 64
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_1

    .line 69
    .line 70
    iput-boolean v1, p1, Lantlr/preprocessor/Grammar;->specifiedVocabulary:Z

    .line 71
    .line 72
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iput-object v1, p1, Lantlr/preprocessor/Grammar;->importVocab:Ljava/lang/String;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catch_0
    move-exception p1

    .line 80
    goto :goto_1

    .line 81
    :cond_1
    if-eqz p1, :cond_0

    .line 82
    .line 83
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    const-string v4, "exportVocab"

    .line 88
    .line 89
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_0

    .line 94
    .line 95
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    sub-int/2addr v3, v1

    .line 108
    const/4 v1, 0x0

    .line 109
    invoke-virtual {v2, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iput-object v1, p1, Lantlr/preprocessor/Grammar;->exportVocab:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    iput-object v1, p1, Lantlr/preprocessor/Grammar;->exportVocab:Ljava/lang/String;

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_2
    const/16 p1, 0xf

    .line 123
    .line 124
    invoke-virtual {p0, p1}, Lantlr/Parser;->match(I)V
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :goto_1
    invoke-virtual {p0, p1}, Lantlr/preprocessor/Preprocessor;->reportError(Lantlr/RecognitionException;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 132
    .line 133
    .line 134
    sget-object p1, Lantlr/preprocessor/Preprocessor;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 135
    .line 136
    invoke-virtual {p0, p1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 137
    .line 138
    .line 139
    :goto_2
    return-object v0
.end method

.method public reportError(Lantlr/RecognitionException;)V
    .locals 4

    .line 4
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->getTool()Lantlr/Tool;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->getTool()Lantlr/Tool;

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
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->getTool()Lantlr/Tool;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->getTool()Lantlr/Tool;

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
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->getTool()Lantlr/Tool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->getTool()Lantlr/Tool;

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

.method public final rule(Lantlr/preprocessor/Grammar;)V
    .locals 12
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
    const/4 v3, 0x0

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    packed-switch v1, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    new-instance p1, Lantlr/NoViableAltException;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-direct {p1, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto/16 :goto_8

    .line 30
    .line 31
    :pswitch_0
    const/16 v1, 0x12

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lantlr/Parser;->match(I)V

    .line 34
    .line 35
    .line 36
    const-string v1, "public"

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_1
    const/16 v1, 0x11

    .line 40
    .line 41
    invoke-virtual {p0, v1}, Lantlr/Parser;->match(I)V

    .line 42
    .line 43
    .line 44
    const-string v1, "private"

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :pswitch_2
    const/16 v1, 0x10

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Lantlr/Parser;->match(I)V

    .line 50
    .line 51
    .line 52
    const-string v1, "protected"

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object v1, v3

    .line 56
    :goto_0
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {p0, v2}, Lantlr/Parser;->match(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    const/16 v5, 0xd

    .line 68
    .line 69
    const/4 v6, 0x7

    .line 70
    if-eq v2, v6, :cond_1

    .line 71
    .line 72
    if-eq v2, v5, :cond_1

    .line 73
    .line 74
    packed-switch v2, :pswitch_data_1

    .line 75
    .line 76
    .line 77
    new-instance p1, Lantlr/NoViableAltException;

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-direct {p1, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1

    .line 91
    :pswitch_3
    const/16 v2, 0x13

    .line 92
    .line 93
    invoke-virtual {p0, v2}, Lantlr/Parser;->match(I)V

    .line 94
    .line 95
    .line 96
    const/4 v2, 0x1

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    :pswitch_4
    const/4 v2, 0x0

    .line 99
    :goto_1
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    const/16 v8, 0x14

    .line 104
    .line 105
    if-eq v7, v6, :cond_2

    .line 106
    .line 107
    if-eq v7, v5, :cond_2

    .line 108
    .line 109
    packed-switch v7, :pswitch_data_2

    .line 110
    .line 111
    .line 112
    new-instance p1, Lantlr/NoViableAltException;

    .line 113
    .line 114
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-direct {p1, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p1

    .line 126
    :pswitch_5
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    invoke-virtual {p0, v8}, Lantlr/Parser;->match(I)V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_2
    :pswitch_6
    move-object v7, v3

    .line 135
    :goto_2
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    if-eq v9, v6, :cond_3

    .line 140
    .line 141
    if-eq v9, v5, :cond_3

    .line 142
    .line 143
    packed-switch v9, :pswitch_data_3

    .line 144
    .line 145
    .line 146
    new-instance p1, Lantlr/NoViableAltException;

    .line 147
    .line 148
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-direct {p1, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p1

    .line 160
    :pswitch_7
    const/16 v9, 0x15

    .line 161
    .line 162
    invoke-virtual {p0, v9}, Lantlr/Parser;->match(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    invoke-virtual {p0, v8}, Lantlr/Parser;->match(I)V

    .line 170
    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_3
    :pswitch_8
    move-object v9, v3

    .line 174
    :goto_3
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    const/16 v10, 0x16

    .line 179
    .line 180
    if-eq v8, v6, :cond_5

    .line 181
    .line 182
    if-eq v8, v5, :cond_5

    .line 183
    .line 184
    if-eq v8, v10, :cond_5

    .line 185
    .line 186
    const/16 v11, 0x17

    .line 187
    .line 188
    if-ne v8, v11, :cond_4

    .line 189
    .line 190
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->throwsSpec()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    goto :goto_4

    .line 195
    :cond_4
    new-instance p1, Lantlr/NoViableAltException;

    .line 196
    .line 197
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-direct {p1, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw p1
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 209
    :cond_5
    const-string v8, ""

    .line 210
    .line 211
    :goto_4
    :try_start_1
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 212
    .line 213
    .line 214
    move-result v11

    .line 215
    if-eq v11, v6, :cond_8

    .line 216
    .line 217
    if-eq v11, v5, :cond_7

    .line 218
    .line 219
    if-ne v11, v10, :cond_6

    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_6
    new-instance p1, Lantlr/NoViableAltException;

    .line 223
    .line 224
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-direct {p1, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw p1

    .line 236
    :cond_7
    invoke-virtual {p0, v3}, Lantlr/preprocessor/Preprocessor;->optionSpec(Lantlr/preprocessor/Grammar;)Lantlr/collections/impl/IndexedVector;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    goto :goto_6

    .line 241
    :cond_8
    :goto_5
    move-object v5, v3

    .line 242
    :goto_6
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 243
    .line 244
    .line 245
    move-result v11

    .line 246
    if-eq v11, v6, :cond_a

    .line 247
    .line 248
    if-ne v11, v10, :cond_9

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_9
    new-instance p1, Lantlr/NoViableAltException;

    .line 252
    .line 253
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-direct {p1, v0, v1}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    throw p1

    .line 265
    :cond_a
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {p0, v6}, Lantlr/Parser;->match(I)V

    .line 270
    .line 271
    .line 272
    :goto_7
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {p0, v10}, Lantlr/Parser;->match(I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0}, Lantlr/preprocessor/Preprocessor;->exceptionGroup()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v6

    .line 283
    new-instance v10, Ljava/lang/StringBuffer;

    .line 284
    .line 285
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-direct {v10, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v10, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    new-instance v6, Lantlr/preprocessor/Rule;

    .line 304
    .line 305
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v4

    .line 309
    invoke-direct {v6, v4, v0, v5, p1}, Lantlr/preprocessor/Rule;-><init>(Ljava/lang/String;Ljava/lang/String;Lantlr/collections/impl/IndexedVector;Lantlr/preprocessor/Grammar;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v6, v8}, Lantlr/preprocessor/Rule;->setThrowsSpec(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    if-eqz v7, :cond_b

    .line 316
    .line 317
    invoke-virtual {v7}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-virtual {v6, v0}, Lantlr/preprocessor/Rule;->setArgs(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    :cond_b
    if-eqz v9, :cond_c

    .line 325
    .line 326
    invoke-virtual {v9}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-virtual {v6, v0}, Lantlr/preprocessor/Rule;->setReturnValue(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    :cond_c
    if-eqz v3, :cond_d

    .line 334
    .line 335
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-virtual {v6, v0}, Lantlr/preprocessor/Rule;->setInitAction(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    :cond_d
    if-eqz v2, :cond_e

    .line 343
    .line 344
    invoke-virtual {v6}, Lantlr/preprocessor/Rule;->setBang()V

    .line 345
    .line 346
    .line 347
    :cond_e
    invoke-virtual {v6, v1}, Lantlr/preprocessor/Rule;->setVisibility(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    if-eqz p1, :cond_f

    .line 351
    .line 352
    invoke-virtual {p1, v6}, Lantlr/preprocessor/Grammar;->addRule(Lantlr/preprocessor/Rule;)V
    :try_end_1
    .catch Lantlr/RecognitionException; {:try_start_1 .. :try_end_1} :catch_0

    .line 353
    .line 354
    .line 355
    goto :goto_9

    .line 356
    :goto_8
    invoke-virtual {p0, p1}, Lantlr/preprocessor/Preprocessor;->reportError(Lantlr/RecognitionException;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 360
    .line 361
    .line 362
    sget-object p1, Lantlr/preprocessor/Preprocessor;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 363
    .line 364
    invoke-virtual {p0, p1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 365
    .line 366
    .line 367
    :cond_f
    :goto_9
    return-void

    .line 368
    nop

    .line 369
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    :pswitch_data_1
    .packed-switch 0x13
        :pswitch_3
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    .line 380
    .line 381
    .line 382
    .line 383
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
    :pswitch_data_2
    .packed-switch 0x14
        :pswitch_5
        :pswitch_6
        :pswitch_6
        :pswitch_6
    .end packed-switch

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
    :pswitch_data_3
    .packed-switch 0x15
        :pswitch_7
        :pswitch_8
        :pswitch_8
    .end packed-switch
.end method

.method public setTool(Lantlr/Tool;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Preprocessor;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lantlr/preprocessor/Preprocessor;->antlrTool:Lantlr/Tool;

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

.method public final superClass()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x6

    .line 11
    :try_start_0
    invoke-virtual {p0, v1}, Lantlr/Parser;->match(I)V
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception v1

    .line 16
    invoke-virtual {p0, v1}, Lantlr/preprocessor/Preprocessor;->reportError(Lantlr/RecognitionException;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 20
    .line 21
    .line 22
    sget-object v1, Lantlr/preprocessor/Preprocessor;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-object v0
.end method

.method public final throwsSpec()Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const-string v0, "throws "

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0, v1}, Lantlr/Parser;->match(I)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/16 v3, 0x9

    .line 14
    .line 15
    invoke-virtual {p0, v3}, Lantlr/Parser;->match(I)V

    .line 16
    .line 17
    .line 18
    new-instance v4, Ljava/lang/StringBuffer;

    .line 19
    .line 20
    invoke-direct {v4, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/16 v4, 0x18

    .line 39
    .line 40
    if-ne v2, v4, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0, v4}, Lantlr/Parser;->match(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {p0, v3}, Lantlr/Parser;->match(I)V

    .line 50
    .line 51
    .line 52
    new-instance v4, Ljava/lang/StringBuffer;

    .line 53
    .line 54
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string v5, ","

    .line 62
    .line 63
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    goto :goto_0

    .line 78
    :catch_0
    move-exception v1

    .line 79
    invoke-virtual {p0, v1}, Lantlr/preprocessor/Preprocessor;->reportError(Lantlr/RecognitionException;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 83
    .line 84
    .line 85
    sget-object v1, Lantlr/preprocessor/Preprocessor;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 88
    .line 89
    .line 90
    :cond_0
    return-object v0
.end method
