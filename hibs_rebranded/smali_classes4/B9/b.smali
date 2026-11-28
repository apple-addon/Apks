.class public LB9/b;
.super Lantlr/LLkParser;
.source "SourceFile"

# interfaces
.implements LB9/c;


# static fields
.field public static final a:[Ljava/lang/String;

.field public static final b:Lantlr/collections/impl/BitSet;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const-string v10, "DIGIT"

    .line 2
    .line 3
    const-string v11, "LETTER"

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
    const-string v4, "META_CONTENT_TYPE"

    .line 14
    .line 15
    const-string v5, "XML_ENCODING_DECL"

    .line 16
    .line 17
    const-string v6, "IDENTIFIER"

    .line 18
    .line 19
    const-string v7, "SPACING"

    .line 20
    .line 21
    const-string v8, "NEWLINE"

    .line 22
    .line 23
    const-string v9, "SPACE"

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, LB9/b;->a:[Ljava/lang/String;

    .line 30
    .line 31
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 32
    .line 33
    invoke-static {}, LB9/b;->mk_tokenSet_0()[J

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>([J)V

    .line 38
    .line 39
    .line 40
    sput-object v0, LB9/b;->b:Lantlr/collections/impl/BitSet;

    .line 41
    .line 42
    return-void
.end method

.method public constructor <init>(Lantlr/ParserSharedInputState;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lantlr/LLkParser;-><init>(Lantlr/ParserSharedInputState;I)V

    .line 3
    sget-object p1, LB9/b;->a:[Ljava/lang/String;

    iput-object p1, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lantlr/TokenBuffer;)V
    .locals 1

    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-direct {p0, p1, v0}, LB9/b;-><init>(Lantlr/TokenBuffer;I)V

    return-void
.end method

.method public constructor <init>(Lantlr/TokenBuffer;I)V
    .locals 0

    .line 8
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenBuffer;I)V

    .line 9
    sget-object p1, LB9/b;->a:[Ljava/lang/String;

    iput-object p1, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lantlr/TokenStream;)V
    .locals 1

    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-direct {p0, p1, v0}, LB9/b;-><init>(Lantlr/TokenStream;I)V

    return-void
.end method

.method public constructor <init>(Lantlr/TokenStream;I)V
    .locals 0

    .line 10
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenStream;I)V

    .line 11
    sget-object p1, LB9/b;->a:[Ljava/lang/String;

    iput-object p1, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    return-void
.end method

.method private static final mk_tokenSet_0()[J
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    return-object v0

    .line 8
    nop

    .line 9
    :array_0
    .array-data 8
        0x2
        0x0
    .end array-data
.end method


# virtual methods
.method public final a()Ljava/lang/String;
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
    const/4 v1, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LA(I)I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-eq v2, v0, :cond_2

    .line 8
    .line 9
    const/4 v3, 0x4

    .line 10
    if-eq v2, v3, :cond_1

    .line 11
    .line 12
    const/4 v3, 0x5

    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v3}, Lantlr/Parser;->match(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_1

    .line 27
    :catch_0
    move-exception v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance v2, Lantlr/NoViableAltException;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-direct {v2, v0, v3}, Lantlr/NoViableAltException;-><init>(Lantlr/Token;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v2

    .line 43
    :cond_1
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p0, v3}, Lantlr/Parser;->match(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    goto :goto_1

    .line 55
    :goto_0
    invoke-virtual {p0, v0}, Lantlr/Parser;->reportError(Lantlr/RecognitionException;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lantlr/LLkParser;->consume()V

    .line 59
    .line 60
    .line 61
    sget-object v0, LB9/b;->b:Lantlr/collections/impl/BitSet;

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_1
    return-object v1
.end method
