.class public Lantlr/actions/python/CodeLexer;
.super Lantlr/CharScanner;
.source "SourceFile"

# interfaces
.implements Lantlr/actions/python/CodeLexerTokenTypes;
.implements Lantlr/TokenStream;


# static fields
.field public static final _tokenSet_0:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_1:Lantlr/collections/impl/BitSet;


# instance fields
.field private antlrTool:Lantlr/Tool;

.field protected lineOffset:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    invoke-static {}, Lantlr/actions/python/CodeLexer;->mk_tokenSet_0()[J

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lantlr/actions/python/CodeLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 11
    .line 12
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 13
    .line 14
    invoke-static {}, Lantlr/actions/python/CodeLexer;->mk_tokenSet_1()[J

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lantlr/actions/python/CodeLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 1

    .line 7
    new-instance v0, Lantlr/LexerSharedInputState;

    invoke-direct {v0, p1}, Lantlr/LexerSharedInputState;-><init>(Lantlr/InputBuffer;)V

    invoke-direct {p0, v0}, Lantlr/actions/python/CodeLexer;-><init>(Lantlr/LexerSharedInputState;)V

    return-void
.end method

.method public constructor <init>(Lantlr/LexerSharedInputState;)V
    .locals 0

    .line 8
    invoke-direct {p0, p1}, Lantlr/CharScanner;-><init>(Lantlr/LexerSharedInputState;)V

    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lantlr/actions/python/CodeLexer;->lineOffset:I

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

    invoke-direct {p0, v0}, Lantlr/actions/python/CodeLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/Reader;)V
    .locals 1

    .line 6
    new-instance v0, Lantlr/CharBuffer;

    invoke-direct {v0, p1}, Lantlr/CharBuffer;-><init>(Ljava/io/Reader;)V

    invoke-direct {p0, v0}, Lantlr/actions/python/CodeLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILantlr/Tool;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/io/StringReader;

    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lantlr/actions/python/CodeLexer;-><init>(Ljava/io/Reader;)V

    .line 2
    invoke-virtual {p0, p3}, Lantlr/CharScanner;->setLine(I)V

    .line 3
    invoke-virtual {p0, p2}, Lantlr/CharScanner;->setFilename(Ljava/lang/String;)V

    .line 4
    iput-object p4, p0, Lantlr/actions/python/CodeLexer;->antlrTool:Lantlr/Tool;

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
    const-wide v2, -0x800000002408L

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


# virtual methods
.method public final mACTION(Z)V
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
    :goto_0
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x3

    .line 13
    if-lt v2, v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/16 v2, 0xff

    .line 20
    .line 21
    if-gt v1, v2, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {p0, v1}, Lantlr/actions/python/CodeLexer;->mSTUFF(Z)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    if-eqz p1, :cond_1

    .line 29
    .line 30
    const/4 p1, 0x4

    .line 31
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v1, Ljava/lang/String;

    .line 36
    .line 37
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 38
    .line 39
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 44
    .line 45
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    sub-int/2addr v3, v0

    .line 50
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    const/4 p1, 0x0

    .line 58
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 59
    .line 60
    return-void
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
    invoke-virtual {p0, v3}, Lantlr/actions/python/CodeLexer;->mSL_COMMENT(Z)V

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
    invoke-virtual {p0, v3}, Lantlr/actions/python/CodeLexer;->mML_COMMENT(Z)V

    .line 43
    .line 44
    .line 45
    :goto_0
    if-eqz p1, :cond_1

    .line 46
    .line 47
    const/4 p1, 0x6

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
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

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

.method public final mIGNWS(Z)V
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
    :goto_0
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0xff

    .line 13
    .line 14
    const/4 v4, 0x3

    .line 15
    const/16 v5, 0x20

    .line 16
    .line 17
    const/4 v6, 0x2

    .line 18
    if-ne v2, v5, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-lt v2, v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-gt v2, v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/16 v2, 0x9

    .line 41
    .line 42
    if-ne v1, v2, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-lt v1, v4, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-gt v1, v3, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(C)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    if-eqz p1, :cond_2

    .line 61
    .line 62
    const/16 p1, 0x8

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    new-instance v1, Ljava/lang/String;

    .line 69
    .line 70
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 71
    .line 72
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 77
    .line 78
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    sub-int/2addr v3, v0

    .line 83
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    const/4 p1, 0x0

    .line 91
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 92
    .line 93
    return-void
.end method

.method public final mML_COMMENT(Z)V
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
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 8
    .line 9
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const-string v2, "/*"

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 24
    .line 25
    const-string v2, "#"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    const/4 v1, 0x1

    .line 31
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/16 v3, 0x2a

    .line 36
    .line 37
    const/4 v4, 0x2

    .line 38
    if-ne v2, v3, :cond_0

    .line 39
    .line 40
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/16 v3, 0x2f

    .line 45
    .line 46
    if-ne v2, v3, :cond_0

    .line 47
    .line 48
    goto/16 :goto_1

    .line 49
    .line 50
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const-string v3, "# "

    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    const/16 v6, 0xa

    .line 58
    .line 59
    const/16 v7, 0xd

    .line 60
    .line 61
    if-ne v2, v7, :cond_1

    .line 62
    .line 63
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-ne v2, v6, :cond_1

    .line 68
    .line 69
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->match(C)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 76
    .line 77
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-virtual {p0, v5}, Lantlr/actions/python/CodeLexer;->mIGNWS(Z)V

    .line 82
    .line 83
    .line 84
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 85
    .line 86
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 90
    .line 91
    .line 92
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 93
    .line 94
    invoke-virtual {v1, v3}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    const/16 v8, 0xff

    .line 103
    .line 104
    const/4 v9, 0x3

    .line 105
    if-ne v2, v7, :cond_2

    .line 106
    .line 107
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-lt v2, v9, :cond_2

    .line 112
    .line 113
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-gt v2, v8, :cond_2

    .line 118
    .line 119
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 120
    .line 121
    .line 122
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 123
    .line 124
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    invoke-virtual {p0, v5}, Lantlr/actions/python/CodeLexer;->mIGNWS(Z)V

    .line 129
    .line 130
    .line 131
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 132
    .line 133
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 137
    .line 138
    .line 139
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 140
    .line 141
    invoke-virtual {v1, v3}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    if-ne v2, v6, :cond_3

    .line 150
    .line 151
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    if-lt v2, v9, :cond_3

    .line 156
    .line 157
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-gt v2, v8, :cond_3

    .line 162
    .line 163
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->match(C)V

    .line 164
    .line 165
    .line 166
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 167
    .line 168
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    invoke-virtual {p0, v5}, Lantlr/actions/python/CodeLexer;->mIGNWS(Z)V

    .line 173
    .line 174
    .line 175
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 176
    .line 177
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 181
    .line 182
    .line 183
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 184
    .line 185
    invoke-virtual {v1, v3}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    if-lt v2, v9, :cond_4

    .line 195
    .line 196
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-gt v1, v8, :cond_4

    .line 201
    .line 202
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-lt v1, v9, :cond_4

    .line 207
    .line 208
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-gt v1, v8, :cond_4

    .line 213
    .line 214
    const v1, 0xffff

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_0

    .line 221
    .line 222
    :cond_4
    :goto_1
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 223
    .line 224
    const-string v2, "\n"

    .line 225
    .line 226
    invoke-virtual {v1, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 230
    .line 231
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    const-string v2, "*/"

    .line 236
    .line 237
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 241
    .line 242
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 243
    .line 244
    .line 245
    if-eqz p1, :cond_5

    .line 246
    .line 247
    const/16 p1, 0x9

    .line 248
    .line 249
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    new-instance v1, Ljava/lang/String;

    .line 254
    .line 255
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 256
    .line 257
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 262
    .line 263
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    sub-int/2addr v3, v0

    .line 268
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_5
    const/4 p1, 0x0

    .line 276
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 277
    .line 278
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
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 8
    .line 9
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const-string v2, "//"

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 24
    .line 25
    const-string v2, "#"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    const/4 v1, 0x1

    .line 31
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v3, 0x2

    .line 36
    const/16 v4, 0xd

    .line 37
    .line 38
    const/16 v5, 0xa

    .line 39
    .line 40
    if-eq v2, v5, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-ne v2, v4, :cond_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const/4 v6, 0x3

    .line 54
    if-lt v2, v6, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    const/16 v7, 0xff

    .line 61
    .line 62
    if-gt v2, v7, :cond_1

    .line 63
    .line 64
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-lt v2, v6, :cond_1

    .line 69
    .line 70
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-gt v2, v7, :cond_1

    .line 75
    .line 76
    const v1, 0xffff

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    :goto_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-ne v2, v4, :cond_2

    .line 88
    .line 89
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-ne v2, v5, :cond_2

    .line 94
    .line 95
    const-string v1, "\r\n"

    .line 96
    .line 97
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-ne v2, v5, :cond_3

    .line 106
    .line 107
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-ne v2, v4, :cond_5

    .line 116
    .line 117
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 118
    .line 119
    .line 120
    :goto_2
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 121
    .line 122
    .line 123
    if-eqz p1, :cond_4

    .line 124
    .line 125
    const/4 p1, 0x7

    .line 126
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    new-instance v1, Ljava/lang/String;

    .line 131
    .line 132
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 133
    .line 134
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 139
    .line 140
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    sub-int/2addr v3, v0

    .line 145
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_4
    const/4 p1, 0x0

    .line 153
    :goto_3
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 154
    .line 155
    return-void

    .line 156
    :cond_5
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 157
    .line 158
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 175
    .line 176
    .line 177
    throw p1
.end method

.method public final mSTUFF(Z)V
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
    const/16 v4, 0x2f

    .line 14
    .line 15
    if-ne v2, v4, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/16 v5, 0x2a

    .line 22
    .line 23
    if-eq v2, v5, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-ne v2, v4, :cond_1

    .line 30
    .line 31
    :cond_0
    const/4 v1, 0x0

    .line 32
    invoke-virtual {p0, v1}, Lantlr/actions/python/CodeLexer;->mCOMMENT(Z)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/16 v5, 0xa

    .line 41
    .line 42
    const/16 v6, 0xd

    .line 43
    .line 44
    if-ne v2, v6, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-ne v2, v5, :cond_2

    .line 51
    .line 52
    const-string v1, "\r\n"

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-ne v2, v4, :cond_3

    .line 66
    .line 67
    sget-object v2, Lantlr/actions/python/CodeLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 68
    .line 69
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Lantlr/collections/impl/BitSet;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-ne v2, v6, :cond_4

    .line 91
    .line 92
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->match(C)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-ne v2, v5, :cond_5

    .line 104
    .line 105
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_5
    sget-object v2, Lantlr/actions/python/CodeLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 113
    .line 114
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-eqz v3, :cond_7

    .line 123
    .line 124
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Lantlr/collections/impl/BitSet;)V

    .line 125
    .line 126
    .line 127
    :goto_0
    if-eqz p1, :cond_6

    .line 128
    .line 129
    const/4 p1, 0x5

    .line 130
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    new-instance v1, Ljava/lang/String;

    .line 135
    .line 136
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 137
    .line 138
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 143
    .line 144
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    sub-int/2addr v3, v0

    .line 149
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_6
    const/4 p1, 0x0

    .line 157
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 158
    .line 159
    return-void

    .line 160
    :cond_7
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 161
    .line 162
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 179
    .line 180
    .line 181
    throw p1
.end method

.method public nextToken()Lantlr/Token;
    .locals 2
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
    invoke-virtual {p0, v0}, Lantlr/actions/python/CodeLexer;->mACTION(Z)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lantlr/Token;->getType()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lantlr/Token;->setType(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    return-object v0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    goto :goto_1

    .line 27
    :catch_1
    move-exception v0

    .line 28
    :try_start_1
    new-instance v1, Lantlr/TokenStreamRecognitionException;

    .line 29
    .line 30
    invoke-direct {v1, v0}, Lantlr/TokenStreamRecognitionException;-><init>(Lantlr/RecognitionException;)V

    .line 31
    .line 32
    .line 33
    throw v1
    :try_end_1
    .catch Lantlr/CharStreamException; {:try_start_1 .. :try_end_1} :catch_0

    .line 34
    :goto_1
    instance-of v1, v0, Lantlr/CharStreamIOException;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    new-instance v1, Lantlr/TokenStreamIOException;

    .line 39
    .line 40
    check-cast v0, Lantlr/CharStreamIOException;

    .line 41
    .line 42
    iget-object v0, v0, Lantlr/CharStreamIOException;->io:Ljava/io/IOException;

    .line 43
    .line 44
    invoke-direct {v1, v0}, Lantlr/TokenStreamIOException;-><init>(Ljava/io/IOException;)V

    .line 45
    .line 46
    .line 47
    throw v1

    .line 48
    :cond_1
    new-instance v1, Lantlr/TokenStreamException;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-direct {v1, v0}, Lantlr/TokenStreamException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v1
.end method

.method public reportError(Lantlr/RecognitionException;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/actions/python/CodeLexer;->antlrTool:Lantlr/Tool;

    .line 2
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "Syntax error in action: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    .line 3
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    move-result v2

    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    move-result v3

    .line 4
    invoke-virtual {v0, p1, v1, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    return-void
.end method

.method public reportError(Ljava/lang/String;)V
    .locals 4

    .line 5
    iget-object v0, p0, Lantlr/actions/python/CodeLexer;->antlrTool:Lantlr/Tool;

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
    iget-object v0, p0, Lantlr/actions/python/CodeLexer;->antlrTool:Lantlr/Tool;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lantlr/actions/python/CodeLexer;->antlrTool:Lantlr/Tool;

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
