.class public Lantlr/ANTLRLexer;
.super Lantlr/CharScanner;
.source "SourceFile"

# interfaces
.implements Lantlr/ANTLRTokenTypes;
.implements Lantlr/TokenStream;


# static fields
.field public static final _tokenSet_0:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_1:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_2:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_3:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_4:Lantlr/collections/impl/BitSet;

.field public static final _tokenSet_5:Lantlr/collections/impl/BitSet;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    invoke-static {}, Lantlr/ANTLRLexer;->mk_tokenSet_0()[J

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lantlr/ANTLRLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 11
    .line 12
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 13
    .line 14
    invoke-static {}, Lantlr/ANTLRLexer;->mk_tokenSet_1()[J

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lantlr/ANTLRLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

    .line 22
    .line 23
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 24
    .line 25
    invoke-static {}, Lantlr/ANTLRLexer;->mk_tokenSet_2()[J

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lantlr/ANTLRLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

    .line 33
    .line 34
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 35
    .line 36
    invoke-static {}, Lantlr/ANTLRLexer;->mk_tokenSet_3()[J

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lantlr/ANTLRLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 44
    .line 45
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 46
    .line 47
    invoke-static {}, Lantlr/ANTLRLexer;->mk_tokenSet_4()[J

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 52
    .line 53
    .line 54
    sput-object v0, Lantlr/ANTLRLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 55
    .line 56
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 57
    .line 58
    invoke-static {}, Lantlr/ANTLRLexer;->mk_tokenSet_5()[J

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lantlr/ANTLRLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

    .line 66
    .line 67
    return-void
.end method

.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 1

    .line 3
    new-instance v0, Lantlr/LexerSharedInputState;

    invoke-direct {v0, p1}, Lantlr/LexerSharedInputState;-><init>(Lantlr/InputBuffer;)V

    invoke-direct {p0, v0}, Lantlr/ANTLRLexer;-><init>(Lantlr/LexerSharedInputState;)V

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

    const/16 v2, 0x1f

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "class"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "header"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/4 v2, 0x5

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "throws"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x25

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "lexclass"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x9

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "catch"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x28

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "private"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x20

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "options"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x33

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "extends"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0xb

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "protected"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x1e

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "TreeParser"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0xd

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "Parser"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x1d

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "Lexer"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0xc

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "returns"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x23

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "charVocabulary"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x12

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "tokens"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/4 v2, 0x4

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    new-instance v0, Lantlr/ANTLRHashString;

    const-string v1, "exception"

    invoke-direct {v0, v1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x27

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 1

    .line 1
    new-instance v0, Lantlr/ByteBuffer;

    invoke-direct {v0, p1}, Lantlr/ByteBuffer;-><init>(Ljava/io/InputStream;)V

    invoke-direct {p0, v0}, Lantlr/ANTLRLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/Reader;)V
    .locals 1

    .line 2
    new-instance v0, Lantlr/CharBuffer;

    invoke-direct {v0, p1}, Lantlr/CharBuffer;-><init>(Ljava/io/Reader;)V

    invoke-direct {p0, v0}, Lantlr/ANTLRLexer;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public static escapeCharValue(Ljava/lang/String;)I
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/16 v2, 0x5c

    .line 8
    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/4 v0, 0x2

    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/16 v4, 0x22

    .line 18
    .line 19
    if-eq v3, v4, :cond_c

    .line 20
    .line 21
    const/16 v4, 0x27

    .line 22
    .line 23
    if-eq v3, v4, :cond_c

    .line 24
    .line 25
    if-eq v3, v2, :cond_b

    .line 26
    .line 27
    const/16 v2, 0x62

    .line 28
    .line 29
    const/16 v4, 0x8

    .line 30
    .line 31
    if-eq v3, v2, :cond_a

    .line 32
    .line 33
    const/16 v2, 0x66

    .line 34
    .line 35
    if-eq v3, v2, :cond_9

    .line 36
    .line 37
    const/16 v2, 0x6e

    .line 38
    .line 39
    if-eq v3, v2, :cond_8

    .line 40
    .line 41
    const/16 v2, 0x72

    .line 42
    .line 43
    if-eq v3, v2, :cond_7

    .line 44
    .line 45
    const/16 v2, 0x74

    .line 46
    .line 47
    if-eq v3, v2, :cond_6

    .line 48
    .line 49
    const/16 v2, 0x75

    .line 50
    .line 51
    const/4 v5, 0x5

    .line 52
    const/4 v6, 0x4

    .line 53
    const/4 v7, 0x3

    .line 54
    if-eq v3, v2, :cond_4

    .line 55
    .line 56
    packed-switch v3, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    return v1

    .line 60
    :pswitch_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-le v1, v6, :cond_1

    .line 65
    .line 66
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_1

    .line 75
    .line 76
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    add-int/lit8 v0, v0, -0x30

    .line 81
    .line 82
    mul-int/lit8 v0, v0, 0x8

    .line 83
    .line 84
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    :goto_0
    add-int/lit8 p0, p0, -0x30

    .line 89
    .line 90
    :goto_1
    add-int/2addr v0, p0

    .line 91
    return v0

    .line 92
    :cond_1
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    :goto_2
    add-int/lit8 p0, p0, -0x30

    .line 97
    .line 98
    return p0

    .line 99
    :pswitch_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-le v1, v5, :cond_2

    .line 104
    .line 105
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_2

    .line 114
    .line 115
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    add-int/lit8 v0, v0, -0x30

    .line 120
    .line 121
    mul-int/lit8 v0, v0, 0x40

    .line 122
    .line 123
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    add-int/lit8 v1, v1, -0x30

    .line 128
    .line 129
    mul-int/lit8 v1, v1, 0x8

    .line 130
    .line 131
    add-int/2addr v0, v1

    .line 132
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    goto :goto_0

    .line 137
    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-le v1, v6, :cond_3

    .line 142
    .line 143
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_3

    .line 152
    .line 153
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    add-int/lit8 v0, v0, -0x30

    .line 158
    .line 159
    mul-int/lit8 v0, v0, 0x8

    .line 160
    .line 161
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 162
    .line 163
    .line 164
    move-result p0

    .line 165
    goto :goto_0

    .line 166
    :cond_3
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    goto :goto_2

    .line 171
    :cond_4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eq v0, v4, :cond_5

    .line 176
    .line 177
    return v1

    .line 178
    :cond_5
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    const/16 v1, 0x10

    .line 183
    .line 184
    invoke-static {v0, v1}, Ljava/lang/Character;->digit(CI)I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    mul-int/lit16 v0, v0, 0x1000

    .line 189
    .line 190
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    invoke-static {v2, v1}, Ljava/lang/Character;->digit(CI)I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    mul-int/lit16 v2, v2, 0x100

    .line 199
    .line 200
    add-int/2addr v0, v2

    .line 201
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    invoke-static {v2, v1}, Ljava/lang/Character;->digit(CI)I

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    mul-int/lit8 v2, v2, 0x10

    .line 210
    .line 211
    add-int/2addr v0, v2

    .line 212
    const/4 v2, 0x6

    .line 213
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 214
    .line 215
    .line 216
    move-result p0

    .line 217
    invoke-static {p0, v1}, Ljava/lang/Character;->digit(CI)I

    .line 218
    .line 219
    .line 220
    move-result p0

    .line 221
    goto/16 :goto_1

    .line 222
    .line 223
    :cond_6
    const/16 p0, 0x9

    .line 224
    .line 225
    return p0

    .line 226
    :cond_7
    const/16 p0, 0xd

    .line 227
    .line 228
    return p0

    .line 229
    :cond_8
    const/16 p0, 0xa

    .line 230
    .line 231
    return p0

    .line 232
    :cond_9
    const/16 p0, 0xc

    .line 233
    .line 234
    return p0

    .line 235
    :cond_a
    return v4

    .line 236
    :cond_b
    return v2

    .line 237
    :cond_c
    return v4

    .line 238
    nop

    .line 239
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
    const-wide v2, -0x8400002408L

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
    const-wide/32 v2, -0x28000001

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

.method private static final mk_tokenSet_4()[J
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

.method public static tokenTypeForCharLiteral(Ljava/lang/String;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-le v0, v1, :cond_0

    .line 7
    .line 8
    invoke-static {p0}, Lantlr/ANTLRLexer;->escapeCharValue(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method


# virtual methods
.method public final mACTION(Z)V
    .locals 7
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
    move-result p1

    .line 7
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {p0, v2}, Lantlr/ANTLRLexer;->mNESTED_ACTION(Z)V

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x7

    .line 25
    const/16 v4, 0x3f

    .line 26
    .line 27
    if-ne v2, v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 30
    .line 31
    .line 32
    const/16 v2, 0x2b

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v2, 0x7

    .line 36
    :goto_0
    const-string v4, "{"

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0}, Lantlr/CharScanner;->getText()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const-string v5, "}"

    .line 45
    .line 46
    invoke-static {v3, v4, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->setText(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-virtual {p0}, Lantlr/CharScanner;->getText()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const-string v5, "}?"

    .line 59
    .line 60
    invoke-static {v3, v4, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->setText(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :goto_1
    new-instance v3, Lantlr/CommonToken;

    .line 68
    .line 69
    new-instance v4, Ljava/lang/String;

    .line 70
    .line 71
    iget-object v5, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 72
    .line 73
    invoke-virtual {v5}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    iget-object v6, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 78
    .line 79
    invoke-virtual {v6}, Lantlr/ANTLRStringBuffer;->length()I

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    sub-int/2addr v6, p1

    .line 84
    invoke-direct {v4, v5, p1, v6}, Ljava/lang/String;-><init>([CII)V

    .line 85
    .line 86
    .line 87
    invoke-direct {v3, v2, v4}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v0}, Lantlr/CommonToken;->setLine(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v1}, Lantlr/CommonToken;->setColumn(I)V

    .line 94
    .line 95
    .line 96
    iput-object v3, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 97
    .line 98
    return-void
.end method

.method public final mARG_ACTION(Z)V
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
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mNESTED_ARG_ACTION(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lantlr/CharScanner;->getText()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "["

    .line 16
    .line 17
    const-string v3, "]"

    .line 18
    .line 19
    invoke-static {v1, v2, v3}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->setText(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/16 p1, 0x22

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance v1, Ljava/lang/String;

    .line 35
    .line 36
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 37
    .line 38
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 43
    .line 44
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    sub-int/2addr v3, v0

    .line 49
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 p1, 0x0

    .line 57
    :goto_0
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 58
    .line 59
    return-void
.end method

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
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance v1, Ljava/lang/String;

    .line 19
    .line 20
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 21
    .line 22
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 27
    .line 28
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    sub-int/2addr v3, v0

    .line 33
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p1, 0x0

    .line 41
    :goto_0
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 42
    .line 43
    return-void
.end method

.method public final mCARET(Z)V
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
    const/16 v1, 0x5e

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x31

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
    invoke-virtual {p0, v2}, Lantlr/ANTLRLexer;->mESC(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lantlr/ANTLRLexer;->_tokenSet_1:Lantlr/collections/impl/BitSet;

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
    const/16 p1, 0x13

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

.method public final mCLOSE_ELEMENT_OPTION(Z)V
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
    const/16 v1, 0x3e

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x1a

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

.method public final mCOLON(Z)V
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
    const/16 v1, 0x3a

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x24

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
    const/16 p1, 0x26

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
    const/4 v3, 0x2

    .line 13
    const/16 v4, 0x2f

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
    if-ne v2, v4, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mSL_COMMENT(Z)V

    .line 25
    .line 26
    .line 27
    const/16 v1, 0x35

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-ne v2, v4, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/16 v3, 0x2a

    .line 41
    .line 42
    if-ne v2, v3, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mML_COMMENT(Z)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 48
    .line 49
    invoke-virtual {v1}, Lantlr/Token;->getType()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    :goto_0
    const/16 v2, 0x8

    .line 54
    .line 55
    const/4 v3, -0x1

    .line 56
    if-eq v1, v2, :cond_1

    .line 57
    .line 58
    const/4 v1, -0x1

    .line 59
    :cond_1
    if-eqz p1, :cond_2

    .line 60
    .line 61
    if-eq v1, v3, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance v1, Ljava/lang/String;

    .line 68
    .line 69
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 70
    .line 71
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 76
    .line 77
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    sub-int/2addr v3, v0

    .line 82
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    const/4 p1, 0x0

    .line 90
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 91
    .line 92
    return-void

    .line 93
    :cond_3
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 94
    .line 95
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 112
    .line 113
    .line 114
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
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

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

.method public final mESC(Z)V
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
    if-eq v3, v1, :cond_6

    .line 58
    .line 59
    const/16 v1, 0xff

    .line 60
    .line 61
    const/4 v4, 0x3

    .line 62
    const/4 v5, 0x2

    .line 63
    const/16 v6, 0x30

    .line 64
    .line 65
    const/16 v7, 0x37

    .line 66
    .line 67
    packed-switch v3, :pswitch_data_0

    .line 68
    .line 69
    .line 70
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 71
    .line 72
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :pswitch_0
    const/16 v3, 0x34

    .line 93
    .line 94
    invoke-virtual {p0, v3, v7}, Lantlr/CharScanner;->matchRange(CC)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-lt v3, v6, :cond_0

    .line 102
    .line 103
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-gt v3, v7, :cond_0

    .line 108
    .line 109
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-lt v3, v4, :cond_0

    .line 114
    .line 115
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-gt v3, v1, :cond_0

    .line 120
    .line 121
    invoke-virtual {p0, v6, v7}, Lantlr/CharScanner;->matchRange(CC)V

    .line 122
    .line 123
    .line 124
    goto/16 :goto_0

    .line 125
    .line 126
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-lt v3, v4, :cond_1

    .line 131
    .line 132
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    if-gt v3, v1, :cond_1

    .line 137
    .line 138
    goto/16 :goto_0

    .line 139
    .line 140
    :cond_1
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 141
    .line 142
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 159
    .line 160
    .line 161
    throw p1

    .line 162
    :pswitch_1
    const/16 v3, 0x33

    .line 163
    .line 164
    invoke-virtual {p0, v6, v3}, Lantlr/CharScanner;->matchRange(CC)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    if-lt v3, v6, :cond_4

    .line 172
    .line 173
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    if-gt v3, v7, :cond_4

    .line 178
    .line 179
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    if-lt v3, v4, :cond_4

    .line 184
    .line 185
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-gt v3, v1, :cond_4

    .line 190
    .line 191
    invoke-virtual {p0, v6, v7}, Lantlr/CharScanner;->matchRange(CC)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 195
    .line 196
    .line 197
    move-result v3

    .line 198
    if-lt v3, v6, :cond_2

    .line 199
    .line 200
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-gt v3, v7, :cond_2

    .line 205
    .line 206
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    if-lt v3, v4, :cond_2

    .line 211
    .line 212
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    if-gt v3, v1, :cond_2

    .line 217
    .line 218
    invoke-virtual {p0, v6, v7}, Lantlr/CharScanner;->matchRange(CC)V

    .line 219
    .line 220
    .line 221
    goto/16 :goto_0

    .line 222
    .line 223
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 224
    .line 225
    .line 226
    move-result v3

    .line 227
    if-lt v3, v4, :cond_3

    .line 228
    .line 229
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-gt v3, v1, :cond_3

    .line 234
    .line 235
    goto/16 :goto_0

    .line 236
    .line 237
    :cond_3
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 238
    .line 239
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 252
    .line 253
    .line 254
    move-result v3

    .line 255
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 256
    .line 257
    .line 258
    throw p1

    .line 259
    :cond_4
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    if-lt v3, v4, :cond_5

    .line 264
    .line 265
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    if-gt v3, v1, :cond_5

    .line 270
    .line 271
    goto :goto_0

    .line 272
    :cond_5
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 273
    .line 274
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 287
    .line 288
    .line 289
    move-result v3

    .line 290
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 291
    .line 292
    .line 293
    throw p1

    .line 294
    :cond_6
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 295
    .line 296
    .line 297
    const/4 v1, 0x0

    .line 298
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mXDIGIT(Z)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mXDIGIT(Z)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mXDIGIT(Z)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mXDIGIT(Z)V

    .line 308
    .line 309
    .line 310
    goto :goto_0

    .line 311
    :cond_7
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 312
    .line 313
    .line 314
    goto :goto_0

    .line 315
    :cond_8
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 316
    .line 317
    .line 318
    goto :goto_0

    .line 319
    :cond_9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 320
    .line 321
    .line 322
    goto :goto_0

    .line 323
    :cond_a
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 324
    .line 325
    .line 326
    goto :goto_0

    .line 327
    :cond_b
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 328
    .line 329
    .line 330
    goto :goto_0

    .line 331
    :cond_c
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 332
    .line 333
    .line 334
    goto :goto_0

    .line 335
    :cond_d
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 336
    .line 337
    .line 338
    goto :goto_0

    .line 339
    :cond_e
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 340
    .line 341
    .line 342
    goto :goto_0

    .line 343
    :cond_f
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 344
    .line 345
    .line 346
    goto :goto_0

    .line 347
    :cond_10
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 348
    .line 349
    .line 350
    :goto_0
    if-eqz p1, :cond_11

    .line 351
    .line 352
    const/16 p1, 0x38

    .line 353
    .line 354
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    new-instance v1, Ljava/lang/String;

    .line 359
    .line 360
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 361
    .line 362
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 367
    .line 368
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 369
    .line 370
    .line 371
    move-result v3

    .line 372
    sub-int/2addr v3, v0

    .line 373
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    goto :goto_1

    .line 380
    :cond_11
    const/4 p1, 0x0

    .line 381
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 382
    .line 383
    return-void

    .line 384
    nop

    .line 385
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

.method public final mIMPLIES(Z)V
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
    const-string v1, "=>"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x30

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
    :goto_0
    const/4 v2, 0x1

    .line 9
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/16 v4, 0x30

    .line 14
    .line 15
    if-lt v3, v4, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/16 v5, 0x39

    .line 22
    .line 23
    if-gt v3, v5, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v4, v5}, Lantlr/CharScanner;->matchRange(CC)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    if-lt v1, v2, :cond_2

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    const/16 p1, 0x14

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v1, Ljava/lang/String;

    .line 42
    .line 43
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 44
    .line 45
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 50
    .line 51
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    sub-int/2addr v3, v0

    .line 56
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    const/4 p1, 0x0

    .line 64
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 68
    .line 69
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 86
    .line 87
    .line 88
    throw p1
.end method

.method public final mINTERNAL_RULE_REF(Z)I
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
    const/16 v1, 0x61

    .line 8
    .line 9
    const/16 v2, 0x7a

    .line 10
    .line 11
    invoke-virtual {p0, v1, v2}, Lantlr/CharScanner;->matchRange(CC)V

    .line 12
    .line 13
    .line 14
    :goto_0
    const/4 v3, 0x1

    .line 15
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/16 v4, 0x5f

    .line 20
    .line 21
    if-eq v3, v4, :cond_1

    .line 22
    .line 23
    packed-switch v3, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    packed-switch v3, :pswitch_data_1

    .line 27
    .line 28
    .line 29
    packed-switch v3, :pswitch_data_2

    .line 30
    .line 31
    .line 32
    const/16 v1, 0x29

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->testLiteralsTable(I)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    const/16 p1, 0x3e

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v2, Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 49
    .line 50
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v4, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 55
    .line 56
    invoke-virtual {v4}, Lantlr/ANTLRStringBuffer;->length()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    sub-int/2addr v4, v0

    .line 61
    invoke-direct {v2, v3, v0, v4}, Ljava/lang/String;-><init>([CII)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v2}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_0
    const/4 p1, 0x0

    .line 69
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 70
    .line 71
    return v1

    .line 72
    :pswitch_0
    invoke-virtual {p0, v1, v2}, Lantlr/CharScanner;->matchRange(CC)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_1
    const/16 v3, 0x41

    .line 77
    .line 78
    const/16 v4, 0x5a

    .line 79
    .line 80
    invoke-virtual {p0, v3, v4}, Lantlr/CharScanner;->matchRange(CC)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :pswitch_2
    const/16 v3, 0x30

    .line 85
    .line 86
    const/16 v4, 0x39

    .line 87
    .line 88
    invoke-virtual {p0, v3, v4}, Lantlr/CharScanner;->matchRange(CC)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    nop

    .line 97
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

    .line 98
    .line 99
    .line 100
    .line 101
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
    const/16 p1, 0x1b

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
    const-string v1, "/*"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/16 v3, 0x2f

    .line 18
    .line 19
    const/16 v4, 0xff

    .line 20
    .line 21
    const/4 v5, 0x3

    .line 22
    const/4 v6, 0x2

    .line 23
    const/16 v7, 0x2a

    .line 24
    .line 25
    if-ne v2, v7, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-lt v2, v5, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-gt v2, v4, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eq v2, v3, :cond_0

    .line 44
    .line 45
    invoke-virtual {p0, v7}, Lantlr/CharScanner;->match(C)V

    .line 46
    .line 47
    .line 48
    const/16 v2, 0x8

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-lt v2, v5, :cond_7

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-gt v2, v4, :cond_7

    .line 62
    .line 63
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-lt v2, v5, :cond_7

    .line 68
    .line 69
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-gt v2, v4, :cond_7

    .line 74
    .line 75
    const/16 v2, 0x37

    .line 76
    .line 77
    :goto_0
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-ne v8, v7, :cond_1

    .line 82
    .line 83
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-ne v8, v3, :cond_1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    const/16 v9, 0xa

    .line 95
    .line 96
    const/16 v10, 0xd

    .line 97
    .line 98
    if-ne v8, v10, :cond_2

    .line 99
    .line 100
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-ne v8, v9, :cond_2

    .line 105
    .line 106
    invoke-virtual {p0, v10}, Lantlr/CharScanner;->match(C)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->match(C)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-ne v8, v10, :cond_3

    .line 121
    .line 122
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    if-lt v8, v5, :cond_3

    .line 127
    .line 128
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    if-gt v8, v4, :cond_3

    .line 133
    .line 134
    invoke-virtual {p0, v10}, Lantlr/CharScanner;->match(C)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_3
    sget-object v8, Lantlr/ANTLRLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

    .line 142
    .line 143
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    invoke-virtual {v8, v10}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 148
    .line 149
    .line 150
    move-result v10

    .line 151
    if-eqz v10, :cond_4

    .line 152
    .line 153
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    if-lt v10, v5, :cond_4

    .line 158
    .line 159
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->LA(I)C

    .line 160
    .line 161
    .line 162
    move-result v10

    .line 163
    if-gt v10, v4, :cond_4

    .line 164
    .line 165
    invoke-virtual {p0, v8}, Lantlr/CharScanner;->match(Lantlr/collections/impl/BitSet;)V

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    if-ne v8, v9, :cond_5

    .line 174
    .line 175
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->match(C)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 179
    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_5
    :goto_1
    const-string v1, "*/"

    .line 183
    .line 184
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    if-eqz p1, :cond_6

    .line 188
    .line 189
    const/4 p1, -0x1

    .line 190
    if-eq v2, p1, :cond_6

    .line 191
    .line 192
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    new-instance v1, Ljava/lang/String;

    .line 197
    .line 198
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 199
    .line 200
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 205
    .line 206
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    sub-int/2addr v3, v0

    .line 211
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_6
    const/4 p1, 0x0

    .line 219
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 220
    .line 221
    return-void

    .line 222
    :cond_7
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 223
    .line 224
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 241
    .line 242
    .line 243
    throw p1
.end method

.method public final mNESTED_ACTION(Z)V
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
    const/16 v5, 0xd

    .line 28
    .line 29
    const/16 v6, 0xa

    .line 30
    .line 31
    const/16 v7, 0xff

    .line 32
    .line 33
    const/4 v8, 0x3

    .line 34
    const/4 v9, 0x2

    .line 35
    if-eq v3, v6, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-ne v3, v5, :cond_5

    .line 42
    .line 43
    :cond_1
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-lt v3, v8, :cond_5

    .line 48
    .line 49
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-gt v3, v7, :cond_5

    .line 54
    .line 55
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-ne v3, v5, :cond_2

    .line 60
    .line 61
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-ne v3, v6, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->match(C)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-ne v3, v5, :cond_3

    .line 82
    .line 83
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-lt v3, v8, :cond_3

    .line 88
    .line 89
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-gt v3, v7, :cond_3

    .line 94
    .line 95
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-ne v3, v6, :cond_4

    .line 107
    .line 108
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->match(C)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_4
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 116
    .line 117
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    invoke-direct {p1, v0, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 134
    .line 135
    .line 136
    throw p1

    .line 137
    :cond_5
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    const/4 v5, 0x0

    .line 142
    if-ne v3, v1, :cond_6

    .line 143
    .line 144
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-lt v3, v8, :cond_6

    .line 149
    .line 150
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-gt v3, v7, :cond_6

    .line 155
    .line 156
    invoke-virtual {p0, v5}, Lantlr/ANTLRLexer;->mNESTED_ACTION(Z)V

    .line 157
    .line 158
    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :cond_6
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    const/16 v6, 0x27

    .line 166
    .line 167
    if-ne v3, v6, :cond_7

    .line 168
    .line 169
    sget-object v3, Lantlr/ANTLRLexer;->_tokenSet_4:Lantlr/collections/impl/BitSet;

    .line 170
    .line 171
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    invoke-virtual {v3, v6}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    if-eqz v3, :cond_7

    .line 180
    .line 181
    invoke-virtual {p0, v5}, Lantlr/ANTLRLexer;->mCHAR_LITERAL(Z)V

    .line 182
    .line 183
    .line 184
    goto/16 :goto_0

    .line 185
    .line 186
    :cond_7
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    const/16 v6, 0x2f

    .line 191
    .line 192
    if-ne v3, v6, :cond_9

    .line 193
    .line 194
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 195
    .line 196
    .line 197
    move-result v3

    .line 198
    const/16 v10, 0x2a

    .line 199
    .line 200
    if-eq v3, v10, :cond_8

    .line 201
    .line 202
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    if-ne v3, v6, :cond_9

    .line 207
    .line 208
    :cond_8
    invoke-virtual {p0, v5}, Lantlr/ANTLRLexer;->mCOMMENT(Z)V

    .line 209
    .line 210
    .line 211
    goto/16 :goto_0

    .line 212
    .line 213
    :cond_9
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    const/16 v6, 0x22

    .line 218
    .line 219
    if-ne v3, v6, :cond_a

    .line 220
    .line 221
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 222
    .line 223
    .line 224
    move-result v3

    .line 225
    if-lt v3, v8, :cond_a

    .line 226
    .line 227
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    if-gt v3, v7, :cond_a

    .line 232
    .line 233
    invoke-virtual {p0, v5}, Lantlr/ANTLRLexer;->mSTRING_LITERAL(Z)V

    .line 234
    .line 235
    .line 236
    goto/16 :goto_0

    .line 237
    .line 238
    :cond_a
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 239
    .line 240
    .line 241
    move-result v3

    .line 242
    if-lt v3, v8, :cond_b

    .line 243
    .line 244
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-gt v2, v7, :cond_b

    .line 249
    .line 250
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-lt v2, v8, :cond_b

    .line 255
    .line 256
    invoke-virtual {p0, v9}, Lantlr/CharScanner;->LA(I)C

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-gt v2, v7, :cond_b

    .line 261
    .line 262
    const v2, 0xffff

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->matchNot(C)V

    .line 266
    .line 267
    .line 268
    goto/16 :goto_0

    .line 269
    .line 270
    :cond_b
    :goto_1
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 271
    .line 272
    .line 273
    if-eqz p1, :cond_c

    .line 274
    .line 275
    const/16 p1, 0x3c

    .line 276
    .line 277
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    new-instance v1, Ljava/lang/String;

    .line 282
    .line 283
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 284
    .line 285
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 290
    .line 291
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 292
    .line 293
    .line 294
    move-result v3

    .line 295
    sub-int/2addr v3, v0

    .line 296
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    goto :goto_2

    .line 303
    :cond_c
    const/4 p1, 0x0

    .line 304
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 305
    .line 306
    return-void
.end method

.method public final mNESTED_ARG_ACTION(Z)V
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
    const/16 v4, 0xa

    .line 18
    .line 19
    if-eq v3, v4, :cond_7

    .line 20
    .line 21
    const/16 v5, 0x22

    .line 22
    .line 23
    const/4 v6, 0x0

    .line 24
    if-eq v3, v5, :cond_6

    .line 25
    .line 26
    const/16 v5, 0x27

    .line 27
    .line 28
    if-eq v3, v5, :cond_5

    .line 29
    .line 30
    if-eq v3, v1, :cond_4

    .line 31
    .line 32
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v5, 0x2

    .line 37
    const/16 v6, 0xd

    .line 38
    .line 39
    if-ne v3, v6, :cond_0

    .line 40
    .line 41
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-ne v3, v4, :cond_0

    .line 46
    .line 47
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->match(C)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-ne v3, v6, :cond_1

    .line 62
    .line 63
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    const/4 v4, 0x3

    .line 68
    if-lt v3, v4, :cond_1

    .line 69
    .line 70
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->LA(I)C

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    const/16 v4, 0xff

    .line 75
    .line 76
    if-gt v3, v4, :cond_1

    .line 77
    .line 78
    invoke-virtual {p0, v6}, Lantlr/CharScanner;->match(C)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    sget-object v3, Lantlr/ANTLRLexer;->_tokenSet_3:Lantlr/collections/impl/BitSet;

    .line 86
    .line 87
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-virtual {v3, v2}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    const/16 v3, 0x5d

    .line 96
    .line 97
    if-eqz v2, :cond_2

    .line 98
    .line 99
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->matchNot(C)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 104
    .line 105
    .line 106
    if-eqz p1, :cond_3

    .line 107
    .line 108
    const/16 p1, 0x3b

    .line 109
    .line 110
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    new-instance v1, Ljava/lang/String;

    .line 115
    .line 116
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 117
    .line 118
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 123
    .line 124
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    sub-int/2addr v3, v0

    .line 129
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_3
    const/4 p1, 0x0

    .line 137
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 138
    .line 139
    return-void

    .line 140
    :cond_4
    invoke-virtual {p0, v6}, Lantlr/ANTLRLexer;->mNESTED_ARG_ACTION(Z)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_0

    .line 144
    .line 145
    :cond_5
    invoke-virtual {p0, v6}, Lantlr/ANTLRLexer;->mCHAR_LITERAL(Z)V

    .line 146
    .line 147
    .line 148
    goto/16 :goto_0

    .line 149
    .line 150
    :cond_6
    invoke-virtual {p0, v6}, Lantlr/ANTLRLexer;->mSTRING_LITERAL(Z)V

    .line 151
    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :cond_7
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 159
    .line 160
    .line 161
    goto/16 :goto_0
.end method

.method public final mNOT_OP(Z)V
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
    const/16 v1, 0x7e

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x2a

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

.method public final mOPEN_ELEMENT_OPTION(Z)V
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
    const/16 v1, 0x3c

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x19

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

.method public final mOR(Z)V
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
    const/16 v1, 0x7c

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x15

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

.method public final mPLUS(Z)V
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
    const/16 v1, 0x2b

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x2f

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

.method public final mQUESTION(Z)V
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
    const/16 v1, 0x3f

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x2d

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

.method public final mRANGE(Z)V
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
    const-string v1, ".."

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x16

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
    const/16 p1, 0x11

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
    const/16 p1, 0x1c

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

.method public final mRULE_REF(Z)V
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
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mINTERNAL_RULE_REF(Z)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0x33

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    const/16 v5, 0x7b

    .line 16
    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mWS_LOOP(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-ne v1, v5, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 29
    .line 30
    .line 31
    const/16 v2, 0xe

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v3, 0x4

    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mWS_LOOP(Z)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->LA(I)C

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-ne v1, v5, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0, v5}, Lantlr/CharScanner;->match(C)V

    .line 47
    .line 48
    .line 49
    const/16 v2, 0x17

    .line 50
    .line 51
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 52
    .line 53
    const/4 p1, -0x1

    .line 54
    if-eq v2, p1, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    new-instance v1, Ljava/lang/String;

    .line 61
    .line 62
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 63
    .line 64
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 69
    .line 70
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    sub-int/2addr v3, v0

    .line 75
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    const/4 p1, 0x0

    .line 83
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 84
    .line 85
    return-void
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
    const/16 p1, 0x10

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
    sget-object v1, Lantlr/ANTLRLexer;->_tokenSet_0:Lantlr/collections/impl/BitSet;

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
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Lantlr/collections/impl/BitSet;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/16 v3, 0xa

    .line 34
    .line 35
    const/16 v4, 0xd

    .line 36
    .line 37
    if-ne v1, v4, :cond_1

    .line 38
    .line 39
    const/4 v1, 0x2

    .line 40
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-ne v1, v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-ne v1, v4, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-ne v1, v3, :cond_4

    .line 68
    .line 69
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->match(C)V

    .line 70
    .line 71
    .line 72
    :goto_1
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 73
    .line 74
    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    const/16 p1, 0x36

    .line 78
    .line 79
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    new-instance v1, Ljava/lang/String;

    .line 84
    .line 85
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 86
    .line 87
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 92
    .line 93
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    sub-int/2addr v3, v0

    .line 98
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_3
    const/4 p1, 0x0

    .line 106
    :goto_2
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 107
    .line 108
    return-void

    .line 109
    :cond_4
    new-instance p1, Lantlr/NoViableAltForCharException;

    .line 110
    .line 111
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->LA(I)C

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
.end method

.method public final mSTAR(Z)V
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
    const/16 v1, 0x2a

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x2e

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
    invoke-virtual {p0, v2}, Lantlr/ANTLRLexer;->mESC(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lantlr/ANTLRLexer;->_tokenSet_2:Lantlr/collections/impl/BitSet;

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
    :cond_2
    const/4 p1, 0x0

    .line 75
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 76
    .line 77
    return-void
.end method

.method public final mTOKEN_REF(Z)V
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
    const/16 v1, 0x41

    .line 8
    .line 9
    const/16 v2, 0x5a

    .line 10
    .line 11
    invoke-virtual {p0, v1, v2}, Lantlr/CharScanner;->matchRange(CC)V

    .line 12
    .line 13
    .line 14
    :goto_0
    const/4 v3, 0x1

    .line 15
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/16 v4, 0x5f

    .line 20
    .line 21
    if-eq v3, v4, :cond_1

    .line 22
    .line 23
    packed-switch v3, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    packed-switch v3, :pswitch_data_1

    .line 27
    .line 28
    .line 29
    packed-switch v3, :pswitch_data_2

    .line 30
    .line 31
    .line 32
    const/16 v1, 0x18

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->testLiteralsTable(I)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    const/4 p1, -0x1

    .line 41
    if-eq v1, p1, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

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
    :cond_0
    const/4 p1, 0x0

    .line 70
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 71
    .line 72
    return-void

    .line 73
    :pswitch_0
    const/16 v3, 0x61

    .line 74
    .line 75
    const/16 v4, 0x7a

    .line 76
    .line 77
    invoke-virtual {p0, v3, v4}, Lantlr/CharScanner;->matchRange(CC)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :pswitch_1
    invoke-virtual {p0, v1, v2}, Lantlr/CharScanner;->matchRange(CC)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :pswitch_2
    const/16 v3, 0x30

    .line 86
    .line 87
    const/16 v4, 0x39

    .line 88
    .line 89
    invoke-virtual {p0, v3, v4}, Lantlr/CharScanner;->matchRange(CC)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    invoke-virtual {p0, v4}, Lantlr/CharScanner;->match(C)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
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

    .line 98
    .line 99
    .line 100
    .line 101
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

.method public final mTREE_BEGIN(Z)V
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
    const-string v1, "#("

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x2c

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

.method public final mWILDCARD(Z)V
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
    const/16 v1, 0x2e

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p1, 0x32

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
    const/16 v2, 0x20

    .line 20
    .line 21
    if-eq v0, v2, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/16 v2, 0xd

    .line 28
    .line 29
    if-ne v0, v2, :cond_0

    .line 30
    .line 31
    const/4 v0, 0x2

    .line 32
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-ne v0, v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(C)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-ne v0, v2, :cond_1

    .line 53
    .line 54
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(C)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    new-instance v0, Lantlr/NoViableAltForCharException;

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    invoke-direct {v0, p1, v1, v2, v3}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 80
    .line 81
    .line 82
    throw v0

    .line 83
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->match(C)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lantlr/CharScanner;->newline()V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->match(C)V

    .line 95
    .line 96
    .line 97
    :goto_0
    const/4 p1, 0x0

    .line 98
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 99
    .line 100
    return-void
.end method

.method public final mWS_LOOP(Z)V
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
    move-result v1

    .line 12
    const/16 v2, 0x9

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-eq v1, v2, :cond_2

    .line 16
    .line 17
    const/16 v2, 0xa

    .line 18
    .line 19
    if-eq v1, v2, :cond_2

    .line 20
    .line 21
    const/16 v2, 0xd

    .line 22
    .line 23
    if-eq v1, v2, :cond_2

    .line 24
    .line 25
    const/16 v2, 0x20

    .line 26
    .line 27
    if-eq v1, v2, :cond_2

    .line 28
    .line 29
    const/16 v2, 0x2f

    .line 30
    .line 31
    if-eq v1, v2, :cond_1

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    const/16 p1, 0x3d

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v1, Ljava/lang/String;

    .line 42
    .line 43
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 44
    .line 45
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 50
    .line 51
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    sub-int/2addr v3, v0

    .line 56
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_0
    const/4 p1, 0x0

    .line 64
    :goto_1
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    invoke-virtual {p0, v3}, Lantlr/ANTLRLexer;->mCOMMENT(Z)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    invoke-virtual {p0, v3}, Lantlr/ANTLRLexer;->mWS(Z)V

    .line 72
    .line 73
    .line 74
    goto :goto_0
.end method

.method public final mWS_OPT(Z)V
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
    sget-object v1, Lantlr/ANTLRLexer;->_tokenSet_5:Lantlr/collections/impl/BitSet;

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
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p0, v1}, Lantlr/ANTLRLexer;->mWS(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    if-eqz p1, :cond_1

    .line 25
    .line 26
    const/16 p1, 0x3f

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v1, Ljava/lang/String;

    .line 33
    .line 34
    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 35
    .line 36
    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    iget-object v3, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 41
    .line 42
    invoke-virtual {v3}, Lantlr/ANTLRStringBuffer;->length()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    sub-int/2addr v3, v0

    .line 47
    invoke-direct {v1, v2, v0, v3}, Ljava/lang/String;-><init>([CII)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v1}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 p1, 0x0

    .line 55
    :goto_0
    iput-object p1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 56
    .line 57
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
    const/16 p1, 0x3a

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
    if-eq v1, v2, :cond_8

    .line 12
    .line 13
    const/16 v2, 0xa

    .line 14
    .line 15
    if-eq v1, v2, :cond_8

    .line 16
    .line 17
    const/16 v2, 0xd

    .line 18
    .line 19
    if-eq v1, v2, :cond_8

    .line 20
    .line 21
    const/16 v2, 0x5e

    .line 22
    .line 23
    if-eq v1, v2, :cond_7

    .line 24
    .line 25
    const/16 v2, 0x3e

    .line 26
    .line 27
    if-eq v1, v2, :cond_6

    .line 28
    .line 29
    const/16 v3, 0x3f

    .line 30
    .line 31
    if-eq v1, v3, :cond_5

    .line 32
    .line 33
    packed-switch v1, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    packed-switch v1, :pswitch_data_1

    .line 37
    .line 38
    .line 39
    packed-switch v1, :pswitch_data_2

    .line 40
    .line 41
    .line 42
    packed-switch v1, :pswitch_data_3

    .line 43
    .line 44
    .line 45
    packed-switch v1, :pswitch_data_4

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    const/4 v3, 0x2

    .line 53
    const/16 v4, 0x3d

    .line 54
    .line 55
    if-ne v1, v4, :cond_0

    .line 56
    .line 57
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-ne v1, v2, :cond_0

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mIMPLIES(Z)V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_1

    .line 67
    .line 68
    :catch_0
    move-exception v0

    .line 69
    goto/16 :goto_3

    .line 70
    .line 71
    :catch_1
    move-exception v0

    .line 72
    goto/16 :goto_2

    .line 73
    .line 74
    :cond_0
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    const/16 v2, 0x2e

    .line 79
    .line 80
    if-ne v1, v2, :cond_1

    .line 81
    .line 82
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-ne v1, v2, :cond_1

    .line 87
    .line 88
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mRANGE(Z)V

    .line 89
    .line 90
    .line 91
    goto/16 :goto_1

    .line 92
    .line 93
    :cond_1
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-ne v1, v4, :cond_2

    .line 98
    .line 99
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mASSIGN(Z)V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_1

    .line 103
    .line 104
    :cond_2
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-ne v1, v2, :cond_3

    .line 109
    .line 110
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mWILDCARD(Z)V

    .line 111
    .line 112
    .line 113
    goto/16 :goto_1

    .line 114
    .line 115
    :cond_3
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    const v2, 0xffff

    .line 120
    .line 121
    .line 122
    if-ne v1, v2, :cond_4

    .line 123
    .line 124
    invoke-virtual {p0}, Lantlr/CharScanner;->uponEOF()V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iput-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 132
    .line 133
    goto/16 :goto_1

    .line 134
    .line 135
    :cond_4
    new-instance v1, Lantlr/NoViableAltForCharException;

    .line 136
    .line 137
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    invoke-direct {v1, v0, v2, v3, v4}, Lantlr/NoViableAltForCharException;-><init>(CLjava/lang/String;II)V

    .line 154
    .line 155
    .line 156
    throw v1

    .line 157
    :pswitch_0
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mNOT_OP(Z)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :pswitch_1
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mRCURLY(Z)V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_1

    .line 166
    .line 167
    :pswitch_2
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mOR(Z)V

    .line 168
    .line 169
    .line 170
    goto/16 :goto_1

    .line 171
    .line 172
    :pswitch_3
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mACTION(Z)V

    .line 173
    .line 174
    .line 175
    goto :goto_1

    .line 176
    :pswitch_4
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mRULE_REF(Z)V

    .line 177
    .line 178
    .line 179
    goto :goto_1

    .line 180
    :pswitch_5
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mARG_ACTION(Z)V

    .line 181
    .line 182
    .line 183
    goto :goto_1

    .line 184
    :pswitch_6
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mTOKEN_REF(Z)V

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :pswitch_7
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mOPEN_ELEMENT_OPTION(Z)V

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :pswitch_8
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mSEMI(Z)V

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :pswitch_9
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mCOLON(Z)V

    .line 197
    .line 198
    .line 199
    goto :goto_1

    .line 200
    :pswitch_a
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mINT(Z)V

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :pswitch_b
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mCOMMENT(Z)V

    .line 205
    .line 206
    .line 207
    goto :goto_1

    .line 208
    :pswitch_c
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mCOMMA(Z)V

    .line 209
    .line 210
    .line 211
    goto :goto_1

    .line 212
    :pswitch_d
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mPLUS(Z)V

    .line 213
    .line 214
    .line 215
    goto :goto_1

    .line 216
    :pswitch_e
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mSTAR(Z)V

    .line 217
    .line 218
    .line 219
    goto :goto_1

    .line 220
    :pswitch_f
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mRPAREN(Z)V

    .line 221
    .line 222
    .line 223
    goto :goto_1

    .line 224
    :pswitch_10
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mLPAREN(Z)V

    .line 225
    .line 226
    .line 227
    goto :goto_1

    .line 228
    :pswitch_11
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mCHAR_LITERAL(Z)V

    .line 229
    .line 230
    .line 231
    goto :goto_1

    .line 232
    :pswitch_12
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mTREE_BEGIN(Z)V

    .line 233
    .line 234
    .line 235
    goto :goto_1

    .line 236
    :pswitch_13
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mSTRING_LITERAL(Z)V

    .line 237
    .line 238
    .line 239
    goto :goto_1

    .line 240
    :pswitch_14
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mBANG(Z)V

    .line 241
    .line 242
    .line 243
    goto :goto_1

    .line 244
    :cond_5
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mQUESTION(Z)V

    .line 245
    .line 246
    .line 247
    goto :goto_1

    .line 248
    :cond_6
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mCLOSE_ELEMENT_OPTION(Z)V

    .line 249
    .line 250
    .line 251
    goto :goto_1

    .line 252
    :cond_7
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mCARET(Z)V

    .line 253
    .line 254
    .line 255
    goto :goto_1

    .line 256
    :cond_8
    :pswitch_15
    invoke-virtual {p0, v0}, Lantlr/ANTLRLexer;->mWS(Z)V

    .line 257
    .line 258
    .line 259
    :goto_1
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 260
    .line 261
    if-nez v0, :cond_9

    .line 262
    .line 263
    goto/16 :goto_0

    .line 264
    .line 265
    :cond_9
    invoke-virtual {v0}, Lantlr/Token;->getType()I

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    iget-object v1, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 270
    .line 271
    invoke-virtual {v1, v0}, Lantlr/Token;->setType(I)V

    .line 272
    .line 273
    .line 274
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_0

    .line 275
    .line 276
    return-object v0

    .line 277
    :goto_2
    :try_start_1
    new-instance v1, Lantlr/TokenStreamRecognitionException;

    .line 278
    .line 279
    invoke-direct {v1, v0}, Lantlr/TokenStreamRecognitionException;-><init>(Lantlr/RecognitionException;)V

    .line 280
    .line 281
    .line 282
    throw v1
    :try_end_1
    .catch Lantlr/CharStreamException; {:try_start_1 .. :try_end_1} :catch_0

    .line 283
    :goto_3
    instance-of v1, v0, Lantlr/CharStreamIOException;

    .line 284
    .line 285
    if-eqz v1, :cond_a

    .line 286
    .line 287
    new-instance v1, Lantlr/TokenStreamIOException;

    .line 288
    .line 289
    check-cast v0, Lantlr/CharStreamIOException;

    .line 290
    .line 291
    iget-object v0, v0, Lantlr/CharStreamIOException;->io:Ljava/io/IOException;

    .line 292
    .line 293
    invoke-direct {v1, v0}, Lantlr/TokenStreamIOException;-><init>(Ljava/io/IOException;)V

    .line 294
    .line 295
    .line 296
    throw v1

    .line 297
    :cond_a
    new-instance v1, Lantlr/TokenStreamException;

    .line 298
    .line 299
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-direct {v1, v0}, Lantlr/TokenStreamException;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    throw v1

    .line 307
    :pswitch_data_0
    .packed-switch 0x20
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
    .end packed-switch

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
    :pswitch_data_1
    .packed-switch 0x27
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
    .end packed-switch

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
    :pswitch_data_2
    .packed-switch 0x2f
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch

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
    .line 364
    .line 365
    .line 366
    .line 367
    :pswitch_data_3
    .packed-switch 0x41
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
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_5
    .end packed-switch

    .line 368
    .line 369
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
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
