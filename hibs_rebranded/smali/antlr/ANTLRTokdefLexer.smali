.class public Lantlr/ANTLRTokdefLexer;
.super Lantlr/CharScanner;
.source "SourceFile"

# interfaces
.implements Lantlr/ANTLRTokdefParserTokenTypes;
.implements Lantlr/TokenStream;


# static fields
.field public static final _tokenSet_0:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_1:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_2:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_3:Lantlr/collections/impl/BitSet;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    invoke-static {}, Lantlr/ANTLRTokdefLexer;->mk_tokenSet_0()[J

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lantlr/ANTLRTokdefLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 11
    .line 12
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 13
    .line 14
    invoke-static {}, Lantlr/ANTLRTokdefLexer;->mk_tokenSet_1()[J

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lantlr/ANTLRTokdefLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 22
    .line 23
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 24
    .line 25
    invoke-static {}, Lantlr/ANTLRTokdefLexer;->mk_tokenSet_2()[J

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lantlr/ANTLRTokdefLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 33
    .line 34
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 35
    .line 36
    invoke-static {}, Lantlr/ANTLRTokdefLexer;->mk_tokenSet_3()[J

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lantlr/ANTLRTokdefLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 44
    .line 45
    return-void
.end method

.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 1

    .line 3
    new-instance v0, Lantlr/LexerSharedInputState;

    invoke-direct {v0, p1}, Lantlr/LexerSharedInputState;-><init>(Lantlr/InputBuffer;)V

    invoke-direct {p0, v0}, Lantlr/ANTLRTokdefLexer;-><init>(Lantlr/LexerSharedInputState;)V

    return-void
.end method

.method public constructor <init>(Lantlr/LexerSharedInputState;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Lantlr/CharScanner;-><init>(Lantlr/LexerSharedInputState;)V

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lantlr/CharScanner;->caseSensitiveLiterals:Z

    .line 6
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->setCaseSensitive(Z)V

    .line 7
    new-instance p1, Ljava/util/Hashtable;

    invoke-direct {p1}, Ljava/util/Hashtable;-><init>()V

    iput-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 1

    .line 1
    new-instance v0, Lantlr/ByteBuffer;

    invoke-direct {v0, p1}, Lantlr/ByteBuffer;-><init>(Ljava/io/InputStream;)V

    invoke-direct {p0, v0}, Lantlr/ANTLRTokdefLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/Reader;)V
    .locals 1

    .line 2
    new-instance v0, Lantlr/CharBuffer;

    invoke-direct {v0, p1}, Lantlr/CharBuffer;-><init>(Ljava/io/Reader;)V

    invoke-direct {p0, v0}, Lantlr/ANTLRTokdefLexer;-><init>(Lantlr/InputBuffer;)V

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
    const-wide/16 v2, -0x2408

    .line 7
    .line 8
    aput-wide v2, v0, v1

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    :goto_0
    const/4 v2, 0x3

    .line 12
    if-le v1, v2, :cond_0

    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    const-wide/16 v2, -0x1

    .line 16
    .line 17
    aput-wide v2, v0, v1

    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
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
    const-wide v2, -0x800000000008L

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
    const-wide v2, -0x40000000408L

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

.method private static final mk_tokenSet_3()[J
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


# virtual methods
.method public final mASSIGN(Z)V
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
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x6

    .line 15
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v1, Ljava/lang/String;

    .line 20
    .line 21
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 22
    .line 23
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 28
    .line 29
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    sub-int/2addr v3, v0

    .line 34
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p1, 0x0

    .line 42
    :goto_0
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 43
    .line 44
    return-void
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
    const/16 p1, 0xe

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
    const/16 v1, 0x75

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    if-eq v3, v1, :cond_6

    .line 51
    .line 52
    const/16 v1, 0x39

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
    if-gt v3, v1, :cond_0

    .line 103
    .line 104
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-lt v1, v7, :cond_0

    .line 109
    .line 110
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-gt v1, v6, :cond_0

    .line 115
    .line 116
    invoke-virtual {p0, v4}, Lantlr/ANTLRTokdefLexer;->mDIGIT(Z)V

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
    if-gt v3, v1, :cond_4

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
    invoke-virtual {p0, v4}, Lantlr/ANTLRTokdefLexer;->mDIGIT(Z)V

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
    if-gt v3, v1, :cond_2

    .line 200
    .line 201
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    if-lt v1, v7, :cond_2

    .line 206
    .line 207
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    if-gt v1, v6, :cond_2

    .line 212
    .line 213
    invoke-virtual {p0, v4}, Lantlr/ANTLRTokdefLexer;->mDIGIT(Z)V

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
    invoke-virtual {p0, v4}, Lantlr/ANTLRTokdefLexer;->mXDIGIT(Z)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {p0, v4}, Lantlr/ANTLRTokdefLexer;->mXDIGIT(Z)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {p0, v4}, Lantlr/ANTLRTokdefLexer;->mXDIGIT(Z)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p0, v4}, Lantlr/ANTLRTokdefLexer;->mXDIGIT(Z)V

    .line 301
    .line 302
    .line 303
    goto :goto_0

    .line 304
    :cond_7
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 305
    .line 306
    .line 307
    goto :goto_0

    .line 308
    :cond_8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 309
    .line 310
    .line 311
    goto :goto_0

    .line 312
    :cond_9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 313
    .line 314
    .line 315
    goto :goto_0

    .line 316
    :cond_a
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 317
    .line 318
    .line 319
    goto :goto_0

    .line 320
    :cond_b
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 321
    .line 322
    .line 323
    goto :goto_0

    .line 324
    :cond_c
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 325
    .line 326
    .line 327
    goto :goto_0

    .line 328
    :cond_d
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 329
    .line 330
    .line 331
    goto :goto_0

    .line 332
    :cond_e
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 333
    .line 334
    .line 335
    :goto_0
    if-eqz p1, :cond_f

    .line 336
    .line 337
    const/16 p1, 0xd

    .line 338
    .line 339
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    new-instance v1, Ljava/lang/String;

    .line 344
    .line 345
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 346
    .line 347
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 352
    .line 353
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 354
    .line 355
    .line 356
    move-result v3

    .line 357
    sub-int/2addr v3, v0

    .line 358
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    goto :goto_1

    .line 365
    :cond_f
    const/4 p1, 0x0

    .line 366
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 367
    .line 368
    return-void

    .line 369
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
    packed-switch v2, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    packed-switch v2, :pswitch_data_1

    .line 24
    .line 25
    .line 26
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    throw p1

    .line 48
    :pswitch_0
    invoke-virtual {p0, v6, v5}, Lantlr/CharScanner;->matchRange(CC)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :pswitch_1
    invoke-virtual {p0, v4, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    const/16 v7, 0x5f

    .line 60
    .line 61
    if-eq v2, v7, :cond_1

    .line 62
    .line 63
    packed-switch v2, :pswitch_data_2

    .line 64
    .line 65
    .line 66
    packed-switch v2, :pswitch_data_3

    .line 67
    .line 68
    .line 69
    packed-switch v2, :pswitch_data_4

    .line 70
    .line 71
    .line 72
    if-eqz p1, :cond_0

    .line 73
    .line 74
    const/4 p1, 0x4

    .line 75
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    new-instance v1, Ljava/lang/String;

    .line 80
    .line 81
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 82
    .line 83
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 88
    .line 89
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    sub-int/2addr v3, v0

    .line 94
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_0
    const/4 p1, 0x0

    .line 102
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 103
    .line 104
    return-void

    .line 105
    :pswitch_2
    invoke-virtual {p0, v6, v5}, Lantlr/CharScanner;->matchRange(CC)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :pswitch_3
    invoke-virtual {p0, v4, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :pswitch_4
    const/16 v2, 0x30

    .line 114
    .line 115
    const/16 v7, 0x39

    .line 116
    .line 117
    invoke-virtual {p0, v2, v7}, Lantlr/CharScanner;->matchRange(CC)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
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
    invoke-virtual {p0, v1}, Lantlr/ANTLRTokdefLexer;->mDIGIT(Z)V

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
    const/16 p1, 0x9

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

.method public final mLPAREN(Z)V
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
    const/16 v1, 0x28

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x7

    .line 15
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v1, Ljava/lang/String;

    .line 20
    .line 21
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 22
    .line 23
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 28
    .line 29
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    sub-int/2addr v3, v0

    .line 34
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p1, 0x0

    .line 42
    :goto_0
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 43
    .line 44
    return-void
.end method

.method public final mML_COMMENT(Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    const-string p1, "/*"

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/16 v1, 0x2a

    .line 17
    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    sget-object v0, Lantlr/ANTLRTokdefLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {v0, v2}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 34
    .line 35
    .line 36
    const/16 p1, 0x2f

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->matchNot(C)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/16 v2, 0xa

    .line 47
    .line 48
    if-ne v0, v2, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(C)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    sget-object v0, Lantlr/ANTLRTokdefLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    invoke-virtual {v0, p1}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_2

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const-string p1, "*/"

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const/4 p1, 0x0

    .line 79
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 80
    .line 81
    return-void
.end method

.method public final mRPAREN(Z)V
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
    const/16 v1, 0x29

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x8

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v1, Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 23
    .line 24
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 29
    .line 30
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    sub-int/2addr v3, v0

    .line 35
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 p1, 0x0

    .line 43
    :goto_0
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 44
    .line 45
    return-void
.end method

.method public final mSL_COMMENT(Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    const-string p1, "//"

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    sget-object p1, Lantlr/ANTLRTokdefLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p1, v1}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->match(Lantlr/collections/impl/BitSet;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/16 v1, 0xa

    .line 33
    .line 34
    if-eq p1, v1, :cond_2

    .line 35
    .line 36
    const/16 v2, 0xd

    .line 37
    .line 38
    if-ne p1, v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(C)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-ne p1, v1, :cond_3

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 72
    .line 73
    .line 74
    throw p1

    .line 75
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 76
    .line 77
    .line 78
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 79
    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 83
    .line 84
    return-void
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
    invoke-virtual {p0, v2}, Lantlr/ANTLRTokdefLexer;->mESC(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lantlr/ANTLRTokdefLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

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
    const/4 p1, 0x5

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
    :cond_2
    const/4 p1, 0x0

    .line 75
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 76
    .line 77
    return-void
.end method

.method public final mWS(Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/RecognitionException;,
            Lantlr/CharStreamException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/16 v1, 0x9

    .line 12
    .line 13
    if-eq v0, v1, :cond_4

    .line 14
    .line 15
    const/16 v1, 0xa

    .line 16
    .line 17
    if-eq v0, v1, :cond_3

    .line 18
    .line 19
    const/16 v2, 0xd

    .line 20
    .line 21
    if-eq v0, v2, :cond_1

    .line 22
    .line 23
    const/16 v1, 0x20

    .line 24
    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v0, Lantlr/NoViableAltForCharException;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-direct {v0, p1, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 50
    .line 51
    .line 52
    throw v0

    .line 53
    :cond_1
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(C)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-ne p1, v1, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 63
    .line 64
    .line 65
    :cond_2
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 77
    .line 78
    .line 79
    :goto_0
    const/4 p1, 0x0

    .line 80
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 81
    .line 82
    return-void
.end method

.method public final mXDIGIT(Z)V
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
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    packed-switch v2, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    packed-switch v2, :pswitch_data_1

    .line 16
    .line 17
    .line 18
    packed-switch v2, :pswitch_data_2

    .line 19
    .line 20
    .line 21
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    throw p1

    .line 43
    :pswitch_0
    const/16 v1, 0x61

    .line 44
    .line 45
    const/16 v2, 0x66

    .line 46
    .line 47
    invoke-virtual {p0, v1, v2}, Lantlr/CharScanner;->matchRange(CC)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :pswitch_1
    const/16 v1, 0x41

    .line 52
    .line 53
    const/16 v2, 0x46

    .line 54
    .line 55
    invoke-virtual {p0, v1, v2}, Lantlr/CharScanner;->matchRange(CC)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :pswitch_2
    const/16 v1, 0x30

    .line 60
    .line 61
    const/16 v2, 0x39

    .line 62
    .line 63
    invoke-virtual {p0, v1, v2}, Lantlr/CharScanner;->matchRange(CC)V

    .line 64
    .line 65
    .line 66
    :goto_0
    if-eqz p1, :cond_0

    .line 67
    .line 68
    const/16 p1, 0xf

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    new-instance v1, Ljava/lang/String;

    .line 75
    .line 76
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 77
    .line 78
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 83
    .line 84
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    sub-int/2addr v3, v0

    .line 89
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_0
    const/4 p1, 0x0

    .line 97
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 98
    .line 99
    return-void

    .line 100
    nop

    .line 101
    :pswitch_data_0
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

    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    :pswitch_data_1
    .packed-switch 0x41
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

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
    :pswitch_data_2
    .packed-switch 0x61
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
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
    const/16 v2, 0x9

    .line 10
    .line 11
    if-eq v1, v2, :cond_7

    .line 12
    .line 13
    const/16 v2, 0xa

    .line 14
    .line 15
    if-eq v1, v2, :cond_7

    .line 16
    .line 17
    const/16 v2, 0xd

    .line 18
    .line 19
    if-eq v1, v2, :cond_7

    .line 20
    .line 21
    const/16 v2, 0x20

    .line 22
    .line 23
    if-eq v1, v2, :cond_7

    .line 24
    .line 25
    const/16 v2, 0x22

    .line 26
    .line 27
    if-eq v1, v2, :cond_6

    .line 28
    .line 29
    const/16 v2, 0x3d

    .line 30
    .line 31
    if-eq v1, v2, :cond_5

    .line 32
    .line 33
    const/16 v2, 0x28

    .line 34
    .line 35
    if-eq v1, v2, :cond_4

    .line 36
    .line 37
    const/16 v2, 0x29

    .line 38
    .line 39
    if-eq v1, v2, :cond_3

    .line 40
    .line 41
    packed-switch v1, :pswitch_data_0

    .line 42
    .line 43
    .line 44
    packed-switch v1, :pswitch_data_1

    .line 45
    .line 46
    .line 47
    packed-switch v1, :pswitch_data_2

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const/4 v2, 0x2

    .line 55
    const/16 v3, 0x2f

    .line 56
    .line 57
    if-ne v1, v3, :cond_0

    .line 58
    .line 59
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-ne v1, v3, :cond_0

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lantlr/ANTLRTokdefLexer;->mSL_COMMENT(Z)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :catch_0
    move-exception v0

    .line 70
    goto/16 :goto_3

    .line 71
    .line 72
    :catch_1
    move-exception v0

    .line 73
    goto/16 :goto_2

    .line 74
    .line 75
    :cond_0
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-ne v1, v3, :cond_1

    .line 80
    .line 81
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    const/16 v2, 0x2a

    .line 86
    .line 87
    if-ne v1, v2, :cond_1

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Lantlr/ANTLRTokdefLexer;->mML_COMMENT(Z)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    const v2, 0xffff

    .line 98
    .line 99
    .line 100
    if-ne v1, v2, :cond_2

    .line 101
    .line 102
    invoke-virtual {p0}, Lantlr/CharScanner;->uponEOF()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iput-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_2
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 113
    .line 114
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    invoke-direct {v1, v0, v2, v3, v4}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 131
    .line 132
    .line 133
    throw v1

    .line 134
    :pswitch_0
    invoke-virtual {p0, v0}, Lantlr/ANTLRTokdefLexer;->mID(Z)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :pswitch_1
    invoke-virtual {p0, v0}, Lantlr/ANTLRTokdefLexer;->mINT(Z)V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_3
    invoke-virtual {p0, v0}, Lantlr/ANTLRTokdefLexer;->mRPAREN(Z)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_4
    invoke-virtual {p0, v0}, Lantlr/ANTLRTokdefLexer;->mLPAREN(Z)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_5
    invoke-virtual {p0, v0}, Lantlr/ANTLRTokdefLexer;->mASSIGN(Z)V

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_6
    invoke-virtual {p0, v0}, Lantlr/ANTLRTokdefLexer;->mSTRING(Z)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_7
    invoke-virtual {p0, v0}, Lantlr/ANTLRTokdefLexer;->mWS(Z)V

    .line 159
    .line 160
    .line 161
    :goto_1
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 162
    .line 163
    if-nez v0, :cond_8

    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_8
    invoke-virtual {v0}, Lantlr/Token;->getType()I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    iget-object v1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 172
    .line 173
    invoke-virtual {v1, v0}, Lantlr/Token;->setType(I)V

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_0

    .line 177
    .line 178
    return-object v0

    .line 179
    :goto_2
    :try_start_1
    new-instance v1, Lantlr/TokenStreamRecognitionException;

    .line 180
    .line 181
    invoke-direct {v1, v0}, Lantlr/TokenStreamRecognitionException;-><init>(Lantlr/RecognitionException;)V

    .line 182
    .line 183
    .line 184
    throw v1
    :try_end_1
    .catch Lantlr/CharStreamException; {:try_start_1 .. :try_end_1} :catch_0

    .line 185
    :goto_3
    instance-of v1, v0, Lantlr/CharStreamIOException;

    .line 186
    .line 187
    if-eqz v1, :cond_9

    .line 188
    .line 189
    new-instance v1, Lantlr/TokenStreamIOException;

    .line 190
    .line 191
    check-cast v0, Lantlr/CharStreamIOException;

    .line 192
    .line 193
    iget-object v0, v0, Lantlr/CharStreamIOException;->io:Ljava/io/IOException;

    .line 194
    .line 195
    invoke-direct {v1, v0}, Lantlr/TokenStreamIOException;-><init>(Ljava/io/IOException;)V

    .line 196
    .line 197
    .line 198
    throw v1

    .line 199
    :cond_9
    new-instance v1, Lantlr/TokenStreamException;

    .line 200
    .line 201
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-direct {v1, v0}, Lantlr/TokenStreamException;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw v1

    .line 209
    :pswitch_data_0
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

    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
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

    .line 234
    .line 235
    .line 236
    .line 237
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
