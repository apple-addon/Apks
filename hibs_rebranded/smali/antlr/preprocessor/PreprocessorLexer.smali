.class public Lantlr/preprocessor/PreprocessorLexer;
.super Lantlr/CharScanner;
.source "SourceFile"

# interfaces
.implements Lantlr/preprocessor/PreprocessorTokenTypes;
.implements Lantlr/TokenStream;


# static fields
.field public static final _tokenSet_0:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_1:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_10:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_2:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_3:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_4:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_5:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_6:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_7:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_8:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_9:Lantlr/collections/impl/BitSet;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_0()[J

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 11
    .line 12
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 13
    .line 14
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_1()[J

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 22
    .line 23
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 24
    .line 25
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_2()[J

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 33
    .line 34
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 35
    .line 36
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_3()[J

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 44
    .line 45
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 46
    .line 47
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_4()[J

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 52
    .line 53
    .line 54
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 55
    .line 56
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 57
    .line 58
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_5()[J

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 66
    .line 67
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 68
    .line 69
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_6()[J

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 74
    .line 75
    .line 76
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 77
    .line 78
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 79
    .line 80
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_7()[J

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 85
    .line 86
    .line 87
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_7:Lantlr/collections/impl/BitSet;

    .line 88
    .line 89
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 90
    .line 91
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_8()[J

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 96
    .line 97
    .line 98
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_8:Lantlr/collections/impl/BitSet;

    .line 99
    .line 100
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 101
    .line 102
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_9()[J

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 107
    .line 108
    .line 109
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_9:Lantlr/collections/impl/BitSet;

    .line 110
    .line 111
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 112
    .line 113
    invoke-static {}, Lantlr/preprocessor/PreprocessorLexer;->mk_tokenSet_10()[J

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 118
    .line 119
    .line 120
    sput-object v0, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_10:Lantlr/collections/impl/BitSet;

    .line 121
    .line 122
    return-void
.end method

.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 1

    .line 3
    new-instance v0, Lantlr/LexerSharedInputState;

    invoke-direct {v0, p1}, Lantlr/LexerSharedInputState;-><init>(Lantlr/InputBuffer;)V

    invoke-direct {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;-><init>(Lantlr/LexerSharedInputState;)V

    return-void
.end method

.method public constructor <init>(Lantlr/LexerSharedInputState;)V
    .locals 3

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

    .line 8
    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "public"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x12

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "class"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "throws"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x17

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "catch"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x1a

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "private"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x11

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "extends"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "protected"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x10

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "returns"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x15

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "tokens"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/4 v2, 0x4

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "exception"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x19

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 1

    .line 1
    new-instance v0, Lantlr/ByteBuffer;

    invoke-direct {v0, p1}, Lantlr/ByteBuffer;-><init>(Ljava/io/InputStream;)V

    invoke-direct {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/Reader;)V
    .locals 1

    .line 2
    new-instance v0, Lantlr/CharBuffer;

    invoke-direct {v0, p1}, Lantlr/CharBuffer;-><init>(Ljava/io/Reader;)V

    invoke-direct {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;-><init>(Lantlr/InputBuffer;)V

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
    const-wide v2, -0x800000000000008L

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
    const-wide v2, 0x800100002600L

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
    const-wide/high16 v2, 0x800000000000000L

    .line 14
    .line 15
    aput-wide v2, v0, v1

    .line 16
    .line 17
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
    const-wide v2, -0x20000000008L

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
    const-wide v2, -0x800020000000008L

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
    const/4 v1, 0x1

    .line 13
    const-wide/high16 v2, 0x1000000000000000L

    .line 14
    .line 15
    aput-wide v2, v0, v1

    .line 16
    .line 17
    return-object v0
.end method

.method private static final mk_tokenSet_5()[J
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
    const-wide v2, -0x800838400002408L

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
    const-wide v2, -0x800000000000001L

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    aput-wide v2, v0, v1

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    :goto_0
    const/4 v2, 0x3

    .line 23
    if-le v1, v2, :cond_0

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    const-wide/16 v2, -0x1

    .line 27
    .line 28
    aput-wide v2, v0, v1

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0
.end method

.method private static final mk_tokenSet_6()[J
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
    const-wide v2, 0x800500002600L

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
    const-wide/high16 v2, 0x800000000000000L

    .line 14
    .line 15
    aput-wide v2, v0, v1

    .line 16
    .line 17
    return-object v0
.end method


# virtual methods
.method public final mACTION(Z)V
    .locals 11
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
    const/16 v1, 0x7b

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
    const/16 v4, 0x7d

    .line 18
    .line 19
    if-ne v3, v4, :cond_0

    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/16 v5, 0xa

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/16 v7, 0xff

    .line 31
    .line 32
    const/4 v8, 0x3

    .line 33
    const/4 v9, 0x2

    .line 34
    if-eq v3, v5, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/16 v5, 0xd

    .line 41
    .line 42
    if-ne v3, v5, :cond_2

    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-lt v3, v8, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-gt v3, v7, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v6}, Lantlr/preprocessor/PreprocessorLexer;->mNEWLINE(Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-ne v3, v1, :cond_3

    .line 65
    .line 66
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-lt v3, v8, :cond_3

    .line 71
    .line 72
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-gt v3, v7, :cond_3

    .line 77
    .line 78
    invoke-virtual {p0, v6}, Lantlr/preprocessor/PreprocessorLexer;->mACTION(Z)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    const/16 v5, 0x27

    .line 87
    .line 88
    if-ne v3, v5, :cond_4

    .line 89
    .line 90
    sget-object v3, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 91
    .line 92
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    invoke-virtual {v3, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_4

    .line 101
    .line 102
    invoke-virtual {p0, v6}, Lantlr/preprocessor/PreprocessorLexer;->mCHAR_LITERAL(Z)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_4
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    const/16 v5, 0x2f

    .line 111
    .line 112
    if-ne v3, v5, :cond_6

    .line 113
    .line 114
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    const/16 v10, 0x2a

    .line 119
    .line 120
    if-eq v3, v10, :cond_5

    .line 121
    .line 122
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-ne v3, v5, :cond_6

    .line 127
    .line 128
    :cond_5
    invoke-virtual {p0, v6}, Lantlr/preprocessor/PreprocessorLexer;->mCOMMENT(Z)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_6
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    const/16 v5, 0x22

    .line 137
    .line 138
    if-ne v3, v5, :cond_7

    .line 139
    .line 140
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-lt v3, v8, :cond_7

    .line 145
    .line 146
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-gt v3, v7, :cond_7

    .line 151
    .line 152
    invoke-virtual {p0, v6}, Lantlr/preprocessor/PreprocessorLexer;->mSTRING_LITERAL(Z)V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_0

    .line 156
    .line 157
    :cond_7
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    if-lt v3, v8, :cond_8

    .line 162
    .line 163
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    if-gt v2, v7, :cond_8

    .line 168
    .line 169
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-lt v2, v8, :cond_8

    .line 174
    .line 175
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    if-gt v2, v7, :cond_8

    .line 180
    .line 181
    const v2, 0xffff

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->matchNot(C)V

    .line 185
    .line 186
    .line 187
    goto/16 :goto_0

    .line 188
    .line 189
    :cond_8
    :goto_1
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 190
    .line 191
    .line 192
    if-eqz p1, :cond_9

    .line 193
    .line 194
    const/4 p1, 0x7

    .line 195
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    new-instance v1, Ljava/lang/String;

    .line 200
    .line 201
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 202
    .line 203
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 208
    .line 209
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    sub-int/2addr v3, v0

    .line 214
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_9
    const/4 p1, 0x0

    .line 222
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 223
    .line 224
    return-void
.end method

.method public final mALT(Z)V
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
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual {v1, v2}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x3

    .line 26
    if-lt v2, v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/16 v2, 0xff

    .line 33
    .line 34
    if-gt v1, v2, :cond_0

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-virtual {p0, v1}, Lantlr/preprocessor/PreprocessorLexer;->mELEMENT(Z)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    if-eqz p1, :cond_1

    .line 42
    .line 43
    const/16 p1, 0x1b

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance v1, Ljava/lang/String;

    .line 50
    .line 51
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 52
    .line 53
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 58
    .line 59
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    sub-int/2addr v3, v0

    .line 64
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    const/4 p1, 0x0

    .line 72
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 73
    .line 74
    return-void
.end method

.method public final mARG_ACTION(Z)V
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
    const/16 v1, 0x5b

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
    const/16 v4, 0x5d

    .line 18
    .line 19
    if-ne v3, v4, :cond_0

    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v5, 0x0

    .line 28
    const/16 v6, 0xff

    .line 29
    .line 30
    const/4 v7, 0x3

    .line 31
    const/4 v8, 0x2

    .line 32
    if-ne v3, v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-lt v3, v7, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-gt v3, v6, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mARG_ACTION(Z)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    const/16 v9, 0xa

    .line 55
    .line 56
    if-eq v3, v9, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    const/16 v9, 0xd

    .line 63
    .line 64
    if-ne v3, v9, :cond_3

    .line 65
    .line 66
    :cond_2
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-lt v3, v7, :cond_3

    .line 71
    .line 72
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-gt v3, v6, :cond_3

    .line 77
    .line 78
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mNEWLINE(Z)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    const/16 v9, 0x27

    .line 87
    .line 88
    if-ne v3, v9, :cond_4

    .line 89
    .line 90
    sget-object v3, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 91
    .line 92
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    invoke-virtual {v3, v9}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_4

    .line 101
    .line 102
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mCHAR_LITERAL(Z)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_4
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    const/16 v9, 0x22

    .line 111
    .line 112
    if-ne v3, v9, :cond_5

    .line 113
    .line 114
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-lt v3, v7, :cond_5

    .line 119
    .line 120
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-gt v3, v6, :cond_5

    .line 125
    .line 126
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mSTRING_LITERAL(Z)V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_5
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-lt v3, v7, :cond_6

    .line 135
    .line 136
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-gt v2, v6, :cond_6

    .line 141
    .line 142
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    if-lt v2, v7, :cond_6

    .line 147
    .line 148
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-gt v2, v6, :cond_6

    .line 153
    .line 154
    const v2, 0xffff

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->matchNot(C)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :cond_6
    :goto_1
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 163
    .line 164
    .line 165
    if-eqz p1, :cond_7

    .line 166
    .line 167
    const/16 p1, 0x14

    .line 168
    .line 169
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    new-instance v1, Ljava/lang/String;

    .line 174
    .line 175
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 176
    .line 177
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 182
    .line 183
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    sub-int/2addr v3, v0

    .line 188
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_7
    const/4 p1, 0x0

    .line 196
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 197
    .line 198
    return-void
.end method

.method public final mASSIGN_RHS(Z)V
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
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 8
    .line 9
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/16 v2, 0x3d

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(C)V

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
    :goto_0
    const/4 v1, 0x1

    .line 24
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/16 v3, 0x3b

    .line 29
    .line 30
    if-ne v2, v3, :cond_0

    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/16 v4, 0x22

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    const/16 v6, 0xff

    .line 42
    .line 43
    const/4 v7, 0x3

    .line 44
    const/4 v8, 0x2

    .line 45
    if-ne v2, v4, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-lt v2, v7, :cond_1

    .line 52
    .line 53
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-gt v2, v6, :cond_1

    .line 58
    .line 59
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mSTRING_LITERAL(Z)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    const/16 v4, 0x27

    .line 68
    .line 69
    if-ne v2, v4, :cond_2

    .line 70
    .line 71
    sget-object v2, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 72
    .line 73
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-virtual {v2, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_2

    .line 82
    .line 83
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mCHAR_LITERAL(Z)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    const/16 v4, 0xa

    .line 92
    .line 93
    if-eq v2, v4, :cond_3

    .line 94
    .line 95
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    const/16 v4, 0xd

    .line 100
    .line 101
    if-ne v2, v4, :cond_4

    .line 102
    .line 103
    :cond_3
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-lt v2, v7, :cond_4

    .line 108
    .line 109
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-gt v2, v6, :cond_4

    .line 114
    .line 115
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mNEWLINE(Z)V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-lt v2, v7, :cond_5

    .line 124
    .line 125
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-gt v1, v6, :cond_5

    .line 130
    .line 131
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-lt v1, v7, :cond_5

    .line 136
    .line 137
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-gt v1, v6, :cond_5

    .line 142
    .line 143
    const v1, 0xffff

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_5
    :goto_1
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 151
    .line 152
    .line 153
    if-eqz p1, :cond_6

    .line 154
    .line 155
    const/16 p1, 0xe

    .line 156
    .line 157
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    new-instance v1, Ljava/lang/String;

    .line 162
    .line 163
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 164
    .line 165
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 170
    .line 171
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    sub-int/2addr v3, v0

    .line 176
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_6
    const/4 p1, 0x0

    .line 184
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 185
    .line 186
    return-void
.end method

.method public final mBANG(Z)V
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
    const/16 v1, 0x21

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x13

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

.method public final mCHAR_LITERAL(Z)V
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
    invoke-virtual {p0, v2}, Lantlr/preprocessor/PreprocessorLexer;->mESC(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_8:Lantlr/collections/impl/BitSet;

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
    const/16 p1, 0x26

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

.method public final mCOMMA(Z)V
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
    const/16 v1, 0x2c

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x18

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

.method public final mCOMMENT(Z)V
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
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x2

    .line 13
    const/16 v3, 0x2f

    .line 14
    .line 15
    if-ne v0, v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-ne v0, v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Lantlr/preprocessor/PreprocessorLexer;->mSL_COMMENT(Z)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-ne v0, v3, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/16 v2, 0x2a

    .line 38
    .line 39
    if-ne v0, v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0, v1}, Lantlr/preprocessor/PreprocessorLexer;->mML_COMMENT(Z)V

    .line 42
    .line 43
    .line 44
    :goto_0
    const/4 p1, 0x0

    .line 45
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    new-instance v0, Lantlr/NoViableAltForCharException;

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    invoke-direct {v0, p1, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    throw v0
.end method

.method public final mCURLY_BLOCK_SCARF(Z)V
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
    const/16 v1, 0x7b

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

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
    const/16 v3, 0x7d

    .line 18
    .line 19
    if-ne v2, v3, :cond_0

    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/16 v4, 0xa

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    const/16 v6, 0xff

    .line 31
    .line 32
    const/4 v7, 0x3

    .line 33
    const/4 v8, 0x2

    .line 34
    if-eq v2, v4, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/16 v4, 0xd

    .line 41
    .line 42
    if-ne v2, v4, :cond_2

    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-lt v2, v7, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-gt v2, v6, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mNEWLINE(Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    const/16 v4, 0x22

    .line 65
    .line 66
    if-ne v2, v4, :cond_3

    .line 67
    .line 68
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-lt v2, v7, :cond_3

    .line 73
    .line 74
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-gt v2, v6, :cond_3

    .line 79
    .line 80
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mSTRING_LITERAL(Z)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    const/16 v4, 0x27

    .line 89
    .line 90
    if-ne v2, v4, :cond_4

    .line 91
    .line 92
    sget-object v2, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_6:Lantlr/collections/impl/BitSet;

    .line 93
    .line 94
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    invoke-virtual {v2, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_4

    .line 103
    .line 104
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mCHAR_LITERAL(Z)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    const/16 v4, 0x2f

    .line 113
    .line 114
    if-ne v2, v4, :cond_6

    .line 115
    .line 116
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    const/16 v9, 0x2a

    .line 121
    .line 122
    if-eq v2, v9, :cond_5

    .line 123
    .line 124
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-ne v2, v4, :cond_6

    .line 129
    .line 130
    :cond_5
    invoke-virtual {p0, v5}, Lantlr/preprocessor/PreprocessorLexer;->mCOMMENT(Z)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_6
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-lt v2, v7, :cond_7

    .line 139
    .line 140
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-gt v1, v6, :cond_7

    .line 145
    .line 146
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-lt v1, v7, :cond_7

    .line 151
    .line 152
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-gt v1, v6, :cond_7

    .line 157
    .line 158
    const v1, 0xffff

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_0

    .line 165
    .line 166
    :cond_7
    :goto_1
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 167
    .line 168
    .line 169
    if-eqz p1, :cond_8

    .line 170
    .line 171
    const/16 p1, 0x20

    .line 172
    .line 173
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    new-instance v1, Ljava/lang/String;

    .line 178
    .line 179
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 180
    .line 181
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 186
    .line 187
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    sub-int/2addr v3, v0

    .line 192
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_8
    const/4 p1, 0x0

    .line 200
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 201
    .line 202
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
    const/16 p1, 0x29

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

.method public final mELEMENT(Z)V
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
    const/16 v3, 0xa

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    if-eq v2, v3, :cond_6

    .line 16
    .line 17
    const/16 v3, 0xd

    .line 18
    .line 19
    if-eq v2, v3, :cond_6

    .line 20
    .line 21
    const/16 v3, 0x22

    .line 22
    .line 23
    if-eq v2, v3, :cond_5

    .line 24
    .line 25
    const/16 v3, 0x2f

    .line 26
    .line 27
    if-eq v2, v3, :cond_4

    .line 28
    .line 29
    const/16 v3, 0x7b

    .line 30
    .line 31
    if-eq v2, v3, :cond_3

    .line 32
    .line 33
    const/16 v3, 0x27

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    const/16 v3, 0x28

    .line 38
    .line 39
    if-eq v2, v3, :cond_1

    .line 40
    .line 41
    sget-object v2, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(Lantlr/collections/impl/BitSet;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 58
    .line 59
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 76
    .line 77
    .line 78
    throw p1

    .line 79
    :cond_1
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mSUBRULE_BLOCK(Z)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mCHAR_LITERAL(Z)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mACTION(Z)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mCOMMENT(Z)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_5
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mSTRING_LITERAL(Z)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_6
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mNEWLINE(Z)V

    .line 100
    .line 101
    .line 102
    :goto_0
    if-eqz p1, :cond_7

    .line 103
    .line 104
    const/16 p1, 0x1c

    .line 105
    .line 106
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    new-instance v1, Ljava/lang/String;

    .line 111
    .line 112
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 113
    .line 114
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 119
    .line 120
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    sub-int/2addr v3, v0

    .line 125
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_7
    const/4 p1, 0x0

    .line 133
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 134
    .line 135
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
    if-eq v3, v4, :cond_10

    .line 20
    .line 21
    const/16 v4, 0x27

    .line 22
    .line 23
    if-eq v3, v4, :cond_f

    .line 24
    .line 25
    if-eq v3, v1, :cond_e

    .line 26
    .line 27
    const/16 v1, 0x66

    .line 28
    .line 29
    if-eq v3, v1, :cond_d

    .line 30
    .line 31
    const/16 v1, 0x6e

    .line 32
    .line 33
    if-eq v3, v1, :cond_c

    .line 34
    .line 35
    const/16 v1, 0x72

    .line 36
    .line 37
    if-eq v3, v1, :cond_b

    .line 38
    .line 39
    const/16 v1, 0x77

    .line 40
    .line 41
    if-eq v3, v1, :cond_a

    .line 42
    .line 43
    const/16 v1, 0x61

    .line 44
    .line 45
    if-eq v3, v1, :cond_9

    .line 46
    .line 47
    const/16 v1, 0x62

    .line 48
    .line 49
    if-eq v3, v1, :cond_8

    .line 50
    .line 51
    const/16 v1, 0x74

    .line 52
    .line 53
    if-eq v3, v1, :cond_7

    .line 54
    .line 55
    const/16 v1, 0x75

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    if-eq v3, v1, :cond_6

    .line 59
    .line 60
    const/16 v1, 0x39

    .line 61
    .line 62
    const/16 v5, 0x30

    .line 63
    .line 64
    const/16 v6, 0xff

    .line 65
    .line 66
    const/4 v7, 0x3

    .line 67
    const/4 v8, 0x2

    .line 68
    packed-switch v3, :pswitch_data_0

    .line 69
    .line 70
    .line 71
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 72
    .line 73
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :pswitch_0
    const/16 v3, 0x34

    .line 94
    .line 95
    const/16 v9, 0x37

    .line 96
    .line 97
    invoke-virtual {p0, v3, v9}, Lantlr/CharScanner;->matchRange(CC)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-lt v3, v5, :cond_0

    .line 105
    .line 106
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-gt v3, v1, :cond_0

    .line 111
    .line 112
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-lt v1, v7, :cond_0

    .line 117
    .line 118
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-gt v1, v6, :cond_0

    .line 123
    .line 124
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mDIGIT(Z)V

    .line 125
    .line 126
    .line 127
    goto/16 :goto_0

    .line 128
    .line 129
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-lt v1, v7, :cond_1

    .line 134
    .line 135
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    if-gt v1, v6, :cond_1

    .line 140
    .line 141
    goto/16 :goto_0

    .line 142
    .line 143
    :cond_1
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 144
    .line 145
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 162
    .line 163
    .line 164
    throw p1

    .line 165
    :pswitch_1
    const/16 v3, 0x33

    .line 166
    .line 167
    invoke-virtual {p0, v5, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-lt v3, v5, :cond_4

    .line 175
    .line 176
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-gt v3, v1, :cond_4

    .line 181
    .line 182
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-lt v3, v7, :cond_4

    .line 187
    .line 188
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-gt v3, v6, :cond_4

    .line 193
    .line 194
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mDIGIT(Z)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    if-lt v3, v5, :cond_2

    .line 202
    .line 203
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 204
    .line 205
    .line 206
    move-result v3

    .line 207
    if-gt v3, v1, :cond_2

    .line 208
    .line 209
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-lt v1, v7, :cond_2

    .line 214
    .line 215
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->LA(I)C

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-gt v1, v6, :cond_2

    .line 220
    .line 221
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mDIGIT(Z)V

    .line 222
    .line 223
    .line 224
    goto/16 :goto_0

    .line 225
    .line 226
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    if-lt v1, v7, :cond_3

    .line 231
    .line 232
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    if-gt v1, v6, :cond_3

    .line 237
    .line 238
    goto/16 :goto_0

    .line 239
    .line 240
    :cond_3
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 241
    .line 242
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 259
    .line 260
    .line 261
    throw p1

    .line 262
    :cond_4
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    if-lt v1, v7, :cond_5

    .line 267
    .line 268
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    if-gt v1, v6, :cond_5

    .line 273
    .line 274
    goto :goto_0

    .line 275
    :cond_5
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 276
    .line 277
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 294
    .line 295
    .line 296
    throw p1

    .line 297
    :cond_6
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mXDIGIT(Z)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mXDIGIT(Z)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mXDIGIT(Z)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mXDIGIT(Z)V

    .line 310
    .line 311
    .line 312
    goto :goto_0

    .line 313
    :cond_7
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 314
    .line 315
    .line 316
    goto :goto_0

    .line 317
    :cond_8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 318
    .line 319
    .line 320
    goto :goto_0

    .line 321
    :cond_9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 322
    .line 323
    .line 324
    goto :goto_0

    .line 325
    :cond_a
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 326
    .line 327
    .line 328
    goto :goto_0

    .line 329
    :cond_b
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 330
    .line 331
    .line 332
    goto :goto_0

    .line 333
    :cond_c
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 334
    .line 335
    .line 336
    goto :goto_0

    .line 337
    :cond_d
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 338
    .line 339
    .line 340
    goto :goto_0

    .line 341
    :cond_e
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 342
    .line 343
    .line 344
    goto :goto_0

    .line 345
    :cond_f
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 346
    .line 347
    .line 348
    goto :goto_0

    .line 349
    :cond_10
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 350
    .line 351
    .line 352
    :goto_0
    if-eqz p1, :cond_11

    .line 353
    .line 354
    const/16 p1, 0x28

    .line 355
    .line 356
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    new-instance v1, Ljava/lang/String;

    .line 361
    .line 362
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 363
    .line 364
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 369
    .line 370
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    sub-int/2addr v3, v0

    .line 375
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    goto :goto_1

    .line 382
    :cond_11
    const/4 p1, 0x0

    .line 383
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 384
    .line 385
    return-void

    .line 386
    nop

    .line 387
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
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eq v2, v7, :cond_1

    .line 63
    .line 64
    packed-switch v2, :pswitch_data_1

    .line 65
    .line 66
    .line 67
    packed-switch v2, :pswitch_data_2

    .line 68
    .line 69
    .line 70
    packed-switch v2, :pswitch_data_3

    .line 71
    .line 72
    .line 73
    new-instance v1, Ljava/lang/String;

    .line 74
    .line 75
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 76
    .line 77
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 82
    .line 83
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    sub-int/2addr v3, v0

    .line 88
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 89
    .line 90
    .line 91
    const/16 v2, 0x9

    .line 92
    .line 93
    invoke-virtual {p0, v1, v2}, Lantlr/CharScanner;->testLiteralsTable(Ljava/lang/String;I)I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz p1, :cond_0

    .line 98
    .line 99
    const/4 p1, -0x1

    .line 100
    if-eq v1, p1, :cond_0

    .line 101
    .line 102
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    new-instance v1, Ljava/lang/String;

    .line 107
    .line 108
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 109
    .line 110
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 115
    .line 116
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    sub-int/2addr v3, v0

    .line 121
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_0
    const/4 p1, 0x0

    .line 129
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 130
    .line 131
    return-void

    .line 132
    :pswitch_4
    invoke-virtual {p0, v6, v5}, Lantlr/CharScanner;->matchRange(CC)V

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :pswitch_5
    invoke-virtual {p0, v4, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :pswitch_6
    const/16 v2, 0x30

    .line 141
    .line 142
    const/16 v8, 0x39

    .line 143
    .line 144
    invoke-virtual {p0, v2, v8}, Lantlr/CharScanner;->matchRange(CC)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_1
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 149
    .line 150
    .line 151
    goto :goto_0

    .line 152
    nop

    .line 153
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

.method public final mID_OR_KEYWORD(Z)V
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
    invoke-virtual {v0, v2}, Lantlr/preprocessor/PreprocessorLexer;->mID(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v3, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 14
    .line 15
    invoke-virtual {v3}, Lantlr/Token;->getType()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    sget-object v5, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_9:Lantlr/collections/impl/BitSet;

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    invoke-virtual {v5, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    const/16 v8, 0xff

    .line 30
    .line 31
    const/4 v9, 0x3

    .line 32
    const/16 v11, 0x20

    .line 33
    .line 34
    const/16 v12, 0xa

    .line 35
    .line 36
    const/16 v13, 0x9

    .line 37
    .line 38
    const/16 v14, 0xd

    .line 39
    .line 40
    const/4 v15, 0x2

    .line 41
    const/4 v7, 0x0

    .line 42
    if-eqz v6, :cond_7

    .line 43
    .line 44
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-lt v6, v9, :cond_7

    .line 49
    .line 50
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-gt v6, v8, :cond_7

    .line 55
    .line 56
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    const-string v10, "header"

    .line 61
    .line 62
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eqz v6, :cond_7

    .line 67
    .line 68
    sget-object v3, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_0

    .line 79
    .line 80
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-virtual {v5, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_0

    .line 89
    .line 90
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    invoke-virtual {v5, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-eqz v3, :cond_6

    .line 103
    .line 104
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-lt v3, v9, :cond_6

    .line 109
    .line 110
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-gt v3, v8, :cond_6

    .line 115
    .line 116
    :goto_0
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-eq v3, v13, :cond_3

    .line 121
    .line 122
    if-eq v3, v12, :cond_3

    .line 123
    .line 124
    if-eq v3, v14, :cond_3

    .line 125
    .line 126
    if-eq v3, v11, :cond_3

    .line 127
    .line 128
    const/16 v4, 0x22

    .line 129
    .line 130
    if-eq v3, v4, :cond_2

    .line 131
    .line 132
    const/16 v4, 0x2f

    .line 133
    .line 134
    if-eq v3, v4, :cond_3

    .line 135
    .line 136
    const/16 v4, 0x7b

    .line 137
    .line 138
    if-ne v3, v4, :cond_1

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_1
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 142
    .line 143
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 160
    .line 161
    .line 162
    throw v1

    .line 163
    :cond_2
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mSTRING_LITERAL(Z)V

    .line 164
    .line 165
    .line 166
    :cond_3
    :goto_1
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    if-eq v3, v13, :cond_5

    .line 171
    .line 172
    if-eq v3, v12, :cond_5

    .line 173
    .line 174
    if-eq v3, v14, :cond_5

    .line 175
    .line 176
    if-eq v3, v11, :cond_5

    .line 177
    .line 178
    const/16 v4, 0x2f

    .line 179
    .line 180
    if-eq v3, v4, :cond_4

    .line 181
    .line 182
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mACTION(Z)V

    .line 183
    .line 184
    .line 185
    const/4 v4, 0x5

    .line 186
    goto/16 :goto_4

    .line 187
    .line 188
    :cond_4
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mCOMMENT(Z)V

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_5
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_6
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 197
    .line 198
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getLine()I

    .line 207
    .line 208
    .line 209
    move-result v4

    .line 210
    invoke-virtual/range {p0 .. p0}, Lantlr/CharScanner;->getColumn()I

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    invoke-direct {v1, v2, v3, v4, v5}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 215
    .line 216
    .line 217
    throw v1

    .line 218
    :cond_7
    sget-object v5, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_10:Lantlr/collections/impl/BitSet;

    .line 219
    .line 220
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    invoke-virtual {v5, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 225
    .line 226
    .line 227
    move-result v6

    .line 228
    if-eqz v6, :cond_a

    .line 229
    .line 230
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 231
    .line 232
    .line 233
    move-result v6

    .line 234
    if-lt v6, v9, :cond_a

    .line 235
    .line 236
    invoke-virtual {v0, v15}, Lantlr/CharScanner;->LA(I)C

    .line 237
    .line 238
    .line 239
    move-result v6

    .line 240
    if-gt v6, v8, :cond_a

    .line 241
    .line 242
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    const-string v8, "tokens"

    .line 247
    .line 248
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    if-eqz v6, :cond_a

    .line 253
    .line 254
    :goto_2
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    if-eq v3, v13, :cond_9

    .line 259
    .line 260
    if-eq v3, v12, :cond_9

    .line 261
    .line 262
    if-eq v3, v14, :cond_9

    .line 263
    .line 264
    if-eq v3, v11, :cond_9

    .line 265
    .line 266
    const/16 v4, 0x2f

    .line 267
    .line 268
    if-eq v3, v4, :cond_8

    .line 269
    .line 270
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mCURLY_BLOCK_SCARF(Z)V

    .line 271
    .line 272
    .line 273
    const/16 v4, 0xc

    .line 274
    .line 275
    goto :goto_4

    .line 276
    :cond_8
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mCOMMENT(Z)V

    .line 277
    .line 278
    .line 279
    goto :goto_2

    .line 280
    :cond_9
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 281
    .line 282
    .line 283
    goto :goto_2

    .line 284
    :cond_a
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 285
    .line 286
    .line 287
    move-result v6

    .line 288
    invoke-virtual {v5, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    if-eqz v5, :cond_d

    .line 293
    .line 294
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    const-string v5, "options"

    .line 299
    .line 300
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    if-eqz v3, :cond_d

    .line 305
    .line 306
    :goto_3
    invoke-virtual {v0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 307
    .line 308
    .line 309
    move-result v3

    .line 310
    if-eq v3, v13, :cond_c

    .line 311
    .line 312
    if-eq v3, v12, :cond_c

    .line 313
    .line 314
    if-eq v3, v14, :cond_c

    .line 315
    .line 316
    if-eq v3, v11, :cond_c

    .line 317
    .line 318
    const/16 v5, 0x2f

    .line 319
    .line 320
    if-eq v3, v5, :cond_b

    .line 321
    .line 322
    const/16 v3, 0x7b

    .line 323
    .line 324
    invoke-virtual {v0, v3}, Lantlr/CharScanner;->match(C)V

    .line 325
    .line 326
    .line 327
    const/16 v4, 0xd

    .line 328
    .line 329
    goto :goto_4

    .line 330
    :cond_b
    const/16 v3, 0x7b

    .line 331
    .line 332
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mCOMMENT(Z)V

    .line 333
    .line 334
    .line 335
    goto :goto_3

    .line 336
    :cond_c
    const/16 v3, 0x7b

    .line 337
    .line 338
    const/16 v5, 0x2f

    .line 339
    .line 340
    invoke-virtual {v0, v7}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 341
    .line 342
    .line 343
    goto :goto_3

    .line 344
    :cond_d
    :goto_4
    if-eqz p1, :cond_e

    .line 345
    .line 346
    const/4 v2, -0x1

    .line 347
    if-eq v4, v2, :cond_e

    .line 348
    .line 349
    invoke-virtual {v0, v4}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    new-instance v3, Ljava/lang/String;

    .line 354
    .line 355
    iget-object v4, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 356
    .line 357
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 358
    .line 359
    .line 360
    move-result-object v4

    .line 361
    iget-object v5, v0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 362
    .line 363
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->length()I

    .line 364
    .line 365
    .line 366
    move-result v5

    .line 367
    sub-int/2addr v5, v1

    .line 368
    invoke-direct {v3, v4, v1, v5}, Ljava/lang/String;-><init>([CII)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v2, v3}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    goto :goto_5

    .line 375
    :cond_e
    const/4 v2, 0x0

    .line 376
    :goto_5
    iput-object v2, v0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 377
    .line 378
    return-void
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
    const/16 p1, 0x1d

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

.method public final mML_COMMENT(Z)V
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
    goto :goto_1

    .line 31
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/16 v3, 0xa

    .line 36
    .line 37
    const/16 v5, 0xff

    .line 38
    .line 39
    const/4 v6, 0x3

    .line 40
    if-eq v2, v3, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    const/16 v3, 0xd

    .line 47
    .line 48
    if-ne v2, v3, :cond_2

    .line 49
    .line 50
    :cond_1
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-lt v2, v6, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-gt v2, v5, :cond_2

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    invoke-virtual {p0, v1}, Lantlr/preprocessor/PreprocessorLexer;->mNEWLINE(Z)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-lt v2, v6, :cond_3

    .line 72
    .line 73
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-gt v1, v5, :cond_3

    .line 78
    .line 79
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-lt v1, v6, :cond_3

    .line 84
    .line 85
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-gt v1, v5, :cond_3

    .line 90
    .line 91
    const v1, 0xffff

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->matchNot(C)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    :goto_1
    const-string v1, "*/"

    .line 99
    .line 100
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    if-eqz p1, :cond_4

    .line 104
    .line 105
    const/16 p1, 0x25

    .line 106
    .line 107
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    new-instance v1, Ljava/lang/String;

    .line 112
    .line 113
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 114
    .line 115
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 120
    .line 121
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    sub-int/2addr v3, v0

    .line 126
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_4
    const/4 p1, 0x0

    .line 134
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 135
    .line 136
    return-void
.end method

.method public final mNEWLINE(Z)V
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
    const/16 v3, 0xa

    .line 13
    .line 14
    const/16 v4, 0xd

    .line 15
    .line 16
    if-ne v2, v4, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-ne v2, v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-ne v2, v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-ne v2, v3, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 58
    .line 59
    .line 60
    :goto_0
    if-eqz p1, :cond_2

    .line 61
    .line 62
    const/16 p1, 0x22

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

    .line 94
    :cond_3
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 95
    .line 96
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 113
    .line 114
    .line 115
    throw p1
.end method

.method public final mRCURLY(Z)V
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
    const/16 v1, 0x7d

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0xf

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
    const/16 p1, 0x1e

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

.method public final mRULE_BLOCK(Z)V
    .locals 12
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
    const/16 v1, 0x3a

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-virtual {v1, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v3, 0x2

    .line 24
    const/4 v4, 0x0

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 28
    .line 29
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    invoke-virtual {v1, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 40
    .line 41
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 46
    .line 47
    .line 48
    iget-object v5, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 49
    .line 50
    invoke-virtual {v5, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 55
    .line 56
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    invoke-virtual {v1, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_a

    .line 65
    .line 66
    :goto_0
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mALT(Z)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    const/16 v5, 0x20

    .line 74
    .line 75
    const/16 v6, 0xd

    .line 76
    .line 77
    const/16 v7, 0xa

    .line 78
    .line 79
    const/16 v8, 0x9

    .line 80
    .line 81
    const/16 v9, 0x3b

    .line 82
    .line 83
    const/16 v10, 0x7c

    .line 84
    .line 85
    if-eq v1, v8, :cond_2

    .line 86
    .line 87
    if-eq v1, v7, :cond_2

    .line 88
    .line 89
    if-eq v1, v6, :cond_2

    .line 90
    .line 91
    if-eq v1, v5, :cond_2

    .line 92
    .line 93
    if-eq v1, v9, :cond_3

    .line 94
    .line 95
    if-ne v1, v10, :cond_1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 99
    .line 100
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    :cond_2
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 121
    .line 122
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 127
    .line 128
    .line 129
    iget-object v11, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 130
    .line 131
    invoke-virtual {v11, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 132
    .line 133
    .line 134
    :cond_3
    :goto_1
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-ne v1, v10, :cond_8

    .line 139
    .line 140
    invoke-virtual {p0, v10}, Lantlr/CharScanner;->match(C)V

    .line 141
    .line 142
    .line 143
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 144
    .line 145
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    invoke-virtual {v1, v11}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_4

    .line 154
    .line 155
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 156
    .line 157
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    invoke-virtual {v1, v11}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_4

    .line 166
    .line 167
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 168
    .line 169
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 174
    .line 175
    .line 176
    iget-object v11, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 177
    .line 178
    invoke-virtual {v11, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_4
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 183
    .line 184
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    invoke-virtual {v1, v11}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-eqz v1, :cond_7

    .line 193
    .line 194
    :goto_2
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mALT(Z)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    if-eq v1, v8, :cond_6

    .line 202
    .line 203
    if-eq v1, v7, :cond_6

    .line 204
    .line 205
    if-eq v1, v6, :cond_6

    .line 206
    .line 207
    if-eq v1, v5, :cond_6

    .line 208
    .line 209
    if-eq v1, v9, :cond_3

    .line 210
    .line 211
    if-ne v1, v10, :cond_5

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_5
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 215
    .line 216
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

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
    :cond_6
    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 237
    .line 238
    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->length()I

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 243
    .line 244
    .line 245
    iget-object v11, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 246
    .line 247
    invoke-virtual {v11, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 248
    .line 249
    .line 250
    goto :goto_1

    .line 251
    :cond_7
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 252
    .line 253
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 270
    .line 271
    .line 272
    throw p1

    .line 273
    :cond_8
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->match(C)V

    .line 274
    .line 275
    .line 276
    if-eqz p1, :cond_9

    .line 277
    .line 278
    const/16 p1, 0x16

    .line 279
    .line 280
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    new-instance v1, Ljava/lang/String;

    .line 285
    .line 286
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 287
    .line 288
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 293
    .line 294
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    sub-int/2addr v3, v0

    .line 299
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    goto :goto_3

    .line 306
    :cond_9
    const/4 p1, 0x0

    .line 307
    :goto_3
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 308
    .line 309
    return-void

    .line 310
    :cond_a
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 311
    .line 312
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 325
    .line 326
    .line 327
    move-result v3

    .line 328
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 329
    .line 330
    .line 331
    throw p1
.end method

.method public final mSEMI(Z)V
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
    const/16 v1, 0x3b

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0xb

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
    const/16 v3, 0xa

    .line 18
    .line 19
    if-eq v2, v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/16 v3, 0xd

    .line 26
    .line 27
    if-ne v2, v3, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x3

    .line 35
    if-lt v2, v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/16 v2, 0xff

    .line 42
    .line 43
    if-gt v1, v2, :cond_1

    .line 44
    .line 45
    const/4 v1, 0x2

    .line 46
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-lt v4, v3, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-gt v1, v2, :cond_1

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
    const/4 v1, 0x0

    .line 66
    invoke-virtual {p0, v1}, Lantlr/preprocessor/PreprocessorLexer;->mNEWLINE(Z)V

    .line 67
    .line 68
    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    const/16 p1, 0x24

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    new-instance v1, Ljava/lang/String;

    .line 78
    .line 79
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 80
    .line 81
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 86
    .line 87
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    sub-int/2addr v3, v0

    .line 92
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_2
    const/4 p1, 0x0

    .line 100
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 101
    .line 102
    return-void
.end method

.method public final mSTRING_LITERAL(Z)V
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
    invoke-virtual {p0, v2}, Lantlr/preprocessor/PreprocessorLexer;->mESC(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_7:Lantlr/collections/impl/BitSet;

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
    const/16 p1, 0x27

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

.method public final mSUBRULE_BLOCK(Z)V
    .locals 11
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
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-virtual {v1, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v3, 0x2

    .line 24
    const/4 v4, 0x0

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 28
    .line 29
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    invoke-virtual {v1, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 44
    .line 45
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    invoke-virtual {v1, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_d

    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mALT(Z)V

    .line 56
    .line 57
    .line 58
    :goto_1
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 59
    .line 60
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    invoke-virtual {v1, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const/16 v5, 0x20

    .line 69
    .line 70
    const/16 v6, 0xd

    .line 71
    .line 72
    const/16 v7, 0xa

    .line 73
    .line 74
    const/16 v8, 0x9

    .line 75
    .line 76
    if-eqz v1, :cond_5

    .line 77
    .line 78
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 79
    .line 80
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    invoke-virtual {v1, v9}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-eqz v9, :cond_5

    .line 89
    .line 90
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    const/16 v10, 0x7c

    .line 95
    .line 96
    if-eq v9, v8, :cond_2

    .line 97
    .line 98
    if-eq v9, v7, :cond_2

    .line 99
    .line 100
    if-eq v9, v6, :cond_2

    .line 101
    .line 102
    if-eq v9, v5, :cond_2

    .line 103
    .line 104
    if-ne v9, v10, :cond_1

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_1
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 108
    .line 109
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 126
    .line 127
    .line 128
    throw p1

    .line 129
    :cond_2
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 130
    .line 131
    .line 132
    :goto_2
    invoke-virtual {p0, v10}, Lantlr/CharScanner;->match(C)V

    .line 133
    .line 134
    .line 135
    sget-object v5, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 136
    .line 137
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    invoke-virtual {v5, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    if-eqz v5, :cond_3

    .line 146
    .line 147
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    invoke-virtual {v1, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    if-eqz v5, :cond_3

    .line 156
    .line 157
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_3
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    invoke-virtual {v1, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    if-eqz v1, :cond_4

    .line 170
    .line 171
    :goto_3
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mALT(Z)V

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_4
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 176
    .line 177
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 194
    .line 195
    .line 196
    throw p1

    .line 197
    :cond_5
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    const/16 v9, 0x29

    .line 202
    .line 203
    if-eq v1, v8, :cond_7

    .line 204
    .line 205
    if-eq v1, v7, :cond_7

    .line 206
    .line 207
    if-eq v1, v6, :cond_7

    .line 208
    .line 209
    if-eq v1, v5, :cond_7

    .line 210
    .line 211
    if-ne v1, v9, :cond_6

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_6
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 215
    .line 216
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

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
    :cond_7
    invoke-virtual {p0, v4}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 237
    .line 238
    .line 239
    :goto_4
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->match(C)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    const/16 v4, 0x3d

    .line 247
    .line 248
    if-ne v1, v4, :cond_8

    .line 249
    .line 250
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    const/16 v3, 0x3e

    .line 255
    .line 256
    if-ne v1, v3, :cond_8

    .line 257
    .line 258
    const-string v1, "=>"

    .line 259
    .line 260
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_8
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    const/16 v3, 0x2a

    .line 269
    .line 270
    if-ne v1, v3, :cond_9

    .line 271
    .line 272
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 273
    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_9
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 277
    .line 278
    .line 279
    move-result v1

    .line 280
    const/16 v3, 0x2b

    .line 281
    .line 282
    if-ne v1, v3, :cond_a

    .line 283
    .line 284
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 285
    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_a
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    const/16 v2, 0x3f

    .line 293
    .line 294
    if-ne v1, v2, :cond_b

    .line 295
    .line 296
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(C)V

    .line 297
    .line 298
    .line 299
    :cond_b
    :goto_5
    if-eqz p1, :cond_c

    .line 300
    .line 301
    const/4 p1, 0x6

    .line 302
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    new-instance v1, Ljava/lang/String;

    .line 307
    .line 308
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 309
    .line 310
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 315
    .line 316
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    sub-int/2addr v3, v0

    .line 321
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    goto :goto_6

    .line 328
    :cond_c
    const/4 p1, 0x0

    .line 329
    :goto_6
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 330
    .line 331
    return-void

    .line 332
    :cond_d
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 333
    .line 334
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 343
    .line 344
    .line 345
    move-result v2

    .line 346
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 347
    .line 348
    .line 349
    move-result v3

    .line 350
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 351
    .line 352
    .line 353
    throw p1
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
    const/4 p1, 0x0

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    const/4 v1, 0x1

    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/16 v3, 0x20

    .line 14
    .line 15
    if-ne v2, v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/16 v3, 0x9

    .line 26
    .line 27
    if-ne v2, v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/16 v3, 0xa

    .line 38
    .line 39
    if-eq v2, v3, :cond_4

    .line 40
    .line 41
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/16 v3, 0xd

    .line 46
    .line 47
    if-ne v2, v3, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    if-lt v0, v1, :cond_3

    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 54
    .line 55
    return-void

    .line 56
    :cond_3
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 75
    .line 76
    .line 77
    throw p1

    .line 78
    :cond_4
    :goto_1
    invoke-virtual {p0, p1}, Lantlr/preprocessor/PreprocessorLexer;->mNEWLINE(Z)V

    .line 79
    .line 80
    .line 81
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 82
    .line 83
    goto :goto_0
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
    const/16 p1, 0x2a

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
    if-eq v1, v2, :cond_c

    .line 12
    .line 13
    const/16 v2, 0xa

    .line 14
    .line 15
    if-eq v1, v2, :cond_c

    .line 16
    .line 17
    const/16 v2, 0xd

    .line 18
    .line 19
    if-eq v1, v2, :cond_c

    .line 20
    .line 21
    const/16 v2, 0x27

    .line 22
    .line 23
    if-eq v1, v2, :cond_b

    .line 24
    .line 25
    const/16 v2, 0x29

    .line 26
    .line 27
    if-eq v1, v2, :cond_a

    .line 28
    .line 29
    const/16 v2, 0x2c

    .line 30
    .line 31
    if-eq v1, v2, :cond_9

    .line 32
    .line 33
    const/16 v2, 0x2f

    .line 34
    .line 35
    if-eq v1, v2, :cond_8

    .line 36
    .line 37
    const/16 v2, 0x3d

    .line 38
    .line 39
    if-eq v1, v2, :cond_7

    .line 40
    .line 41
    const/16 v2, 0x5f

    .line 42
    .line 43
    if-eq v1, v2, :cond_6

    .line 44
    .line 45
    const/16 v2, 0x7d

    .line 46
    .line 47
    if-eq v1, v2, :cond_5

    .line 48
    .line 49
    const/16 v2, 0x3a

    .line 50
    .line 51
    if-eq v1, v2, :cond_4

    .line 52
    .line 53
    const/16 v2, 0x3b

    .line 54
    .line 55
    if-eq v1, v2, :cond_3

    .line 56
    .line 57
    packed-switch v1, :pswitch_data_0

    .line 58
    .line 59
    .line 60
    packed-switch v1, :pswitch_data_1

    .line 61
    .line 62
    .line 63
    packed-switch v1, :pswitch_data_2

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    const/16 v2, 0x28

    .line 71
    .line 72
    if-ne v1, v2, :cond_0

    .line 73
    .line 74
    sget-object v1, Lantlr/preprocessor/PreprocessorLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 75
    .line 76
    const/4 v3, 0x2

    .line 77
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    invoke-virtual {v1, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_0

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mSUBRULE_BLOCK(Z)V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_1

    .line 91
    .line 92
    :catch_0
    move-exception v0

    .line 93
    goto/16 :goto_3

    .line 94
    .line 95
    :catch_1
    move-exception v0

    .line 96
    goto/16 :goto_2

    .line 97
    .line 98
    :cond_0
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-ne v1, v2, :cond_1

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mLPAREN(Z)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_1

    .line 108
    .line 109
    :cond_1
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    const v2, 0xffff

    .line 114
    .line 115
    .line 116
    if-ne v1, v2, :cond_2

    .line 117
    .line 118
    invoke-virtual {p0}, Lantlr/CharScanner;->uponEOF()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    iput-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_2
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 129
    .line 130
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    invoke-direct {v1, v0, v2, v3, v4}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 147
    .line 148
    .line 149
    throw v1

    .line 150
    :pswitch_0
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mACTION(Z)V

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :pswitch_1
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mARG_ACTION(Z)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :pswitch_2
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mSTRING_LITERAL(Z)V

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :pswitch_3
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mBANG(Z)V

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_3
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mSEMI(Z)V

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_4
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mRULE_BLOCK(Z)V

    .line 171
    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_5
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mRCURLY(Z)V

    .line 175
    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_6
    :pswitch_4
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mID_OR_KEYWORD(Z)V

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_7
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mASSIGN_RHS(Z)V

    .line 183
    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_8
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mCOMMENT(Z)V

    .line 187
    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_9
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mCOMMA(Z)V

    .line 191
    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_a
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mRPAREN(Z)V

    .line 195
    .line 196
    .line 197
    goto :goto_1

    .line 198
    :cond_b
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mCHAR_LITERAL(Z)V

    .line 199
    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_c
    :pswitch_5
    invoke-virtual {p0, v0}, Lantlr/preprocessor/PreprocessorLexer;->mWS(Z)V

    .line 203
    .line 204
    .line 205
    :goto_1
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 206
    .line 207
    if-nez v0, :cond_d

    .line 208
    .line 209
    goto/16 :goto_0

    .line 210
    .line 211
    :cond_d
    invoke-virtual {v0}, Lantlr/Token;->getType()I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->testLiteralsTable(I)I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    iget-object v1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 220
    .line 221
    invoke-virtual {v1, v0}, Lantlr/Token;->setType(I)V

    .line 222
    .line 223
    .line 224
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_0

    .line 225
    .line 226
    return-object v0

    .line 227
    :goto_2
    :try_start_1
    new-instance v1, Lantlr/TokenStreamRecognitionException;

    .line 228
    .line 229
    invoke-direct {v1, v0}, Lantlr/TokenStreamRecognitionException;-><init>(Lantlr/RecognitionException;)V

    .line 230
    .line 231
    .line 232
    throw v1
    :try_end_1
    .catch Lantlr/CharStreamException; {:try_start_1 .. :try_end_1} :catch_0

    .line 233
    :goto_3
    instance-of v1, v0, Lantlr/CharStreamIOException;

    .line 234
    .line 235
    if-eqz v1, :cond_e

    .line 236
    .line 237
    new-instance v1, Lantlr/TokenStreamIOException;

    .line 238
    .line 239
    check-cast v0, Lantlr/CharStreamIOException;

    .line 240
    .line 241
    iget-object v0, v0, Lantlr/CharStreamIOException;->io:Ljava/io/IOException;

    .line 242
    .line 243
    invoke-direct {v1, v0}, Lantlr/TokenStreamIOException;-><init>(Ljava/io/IOException;)V

    .line 244
    .line 245
    .line 246
    throw v1

    .line 247
    :cond_e
    new-instance v1, Lantlr/TokenStreamException;

    .line 248
    .line 249
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-direct {v1, v0}, Lantlr/TokenStreamException;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    throw v1

    .line 257
    :pswitch_data_0
    .packed-switch 0x20
        :pswitch_5
        :pswitch_3
        :pswitch_2
    .end packed-switch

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
    :pswitch_data_1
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
        :pswitch_1
    .end packed-switch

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
.end method
