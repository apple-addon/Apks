.class public abstract Lantlr/CharScanner;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/TokenStream;


# static fields
.field public static final EOF_CHAR:C = '\uffff'

.field static final NO_CHAR:C


# instance fields
.field protected _returnToken:Lantlr/Token;

.field protected caseSensitive:Z

.field protected caseSensitiveLiterals:Z

.field protected commitToPath:Z

.field protected hashString:Lantlr/ANTLRHashString;

.field protected inputState:Lantlr/LexerSharedInputState;

.field protected literals:Ljava/util/Hashtable;

.field protected saveConsumedInput:Z

.field protected tabsize:I

.field protected text:Lantlr/ANTLRStringBuffer;

.field protected tokenObjectClass:Ljava/lang/Class;

.field protected traceDepth:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lantlr/CharScanner;->saveConsumedInput:Z

    .line 3
    iput-boolean v0, p0, Lantlr/CharScanner;->caseSensitive:Z

    .line 4
    iput-boolean v0, p0, Lantlr/CharScanner;->caseSensitiveLiterals:Z

    const/16 v0, 0x8

    .line 5
    iput v0, p0, Lantlr/CharScanner;->tabsize:I

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lantlr/CharScanner;->commitToPath:Z

    .line 8
    iput v0, p0, Lantlr/CharScanner;->traceDepth:I

    .line 9
    new-instance v0, Lantlr/ANTLRStringBuffer;

    invoke-direct {v0}, Lantlr/ANTLRStringBuffer;-><init>()V

    iput-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 10
    new-instance v0, Lantlr/ANTLRHashString;

    invoke-direct {v0, p0}, Lantlr/ANTLRHashString;-><init>(Lantlr/CharScanner;)V

    iput-object v0, p0, Lantlr/CharScanner;->hashString:Lantlr/ANTLRHashString;

    .line 11
    const-string v0, "antlr.CommonToken"

    invoke-virtual {p0, v0}, Lantlr/CharScanner;->setTokenObjectClass(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 1

    .line 12
    invoke-direct {p0}, Lantlr/CharScanner;-><init>()V

    .line 13
    new-instance v0, Lantlr/LexerSharedInputState;

    invoke-direct {v0, p1}, Lantlr/LexerSharedInputState;-><init>(Lantlr/InputBuffer;)V

    iput-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    return-void
.end method

.method public constructor <init>(Lantlr/LexerSharedInputState;)V
    .locals 0

    .line 14
    invoke-direct {p0}, Lantlr/CharScanner;-><init>()V

    .line 15
    iput-object p1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    return-void
.end method


# virtual methods
.method public LA(I)C
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lantlr/CharScanner;->caseSensitive:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 6
    .line 7
    iget-object v0, v0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lantlr/InputBuffer;->LA(I)C

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 15
    .line 16
    iget-object v0, v0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lantlr/InputBuffer;->LA(I)C

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->toLower(C)C

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public append(C)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/CharScanner;->saveConsumedInput:Z

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    invoke-virtual {v0, p1}, Lantlr/ANTLRStringBuffer;->append(C)V

    :cond_0
    return-void
.end method

.method public append(Ljava/lang/String;)V
    .locals 1

    .line 3
    iget-boolean v0, p0, Lantlr/CharScanner;->saveConsumedInput:Z

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    invoke-virtual {v0, p1}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public commit()V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 4
    .line 5
    invoke-virtual {v0}, Lantlr/InputBuffer;->commit()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public consume()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iget v0, v0, Lantlr/LexerSharedInputState;->guessing:I

    .line 4
    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-boolean v2, p0, Lantlr/CharScanner;->caseSensitive:Z

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->append(C)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v2, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 21
    .line 22
    iget-object v2, v2, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 23
    .line 24
    invoke-virtual {v2, v0}, Lantlr/InputBuffer;->LA(I)C

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-virtual {p0, v2}, Lantlr/CharScanner;->append(C)V

    .line 29
    .line 30
    .line 31
    :goto_0
    const/16 v2, 0x9

    .line 32
    .line 33
    if-ne v1, v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lantlr/CharScanner;->tab()V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget-object v1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 40
    .line 41
    iget v2, v1, Lantlr/LexerSharedInputState;->column:I

    .line 42
    .line 43
    add-int/2addr v2, v0

    .line 44
    iput v2, v1, Lantlr/LexerSharedInputState;->column:I

    .line 45
    .line 46
    :cond_2
    :goto_1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 47
    .line 48
    iget-object v0, v0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 49
    .line 50
    invoke-virtual {v0}, Lantlr/InputBuffer;->consume()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public consumeUntil(I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    :goto_0
    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    move-result v1

    const v2, 0xffff

    if-eq v1, v2, :cond_1

    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    move-result v0

    if-ne v0, p1, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lantlr/CharScanner;->consume()V

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public consumeUntil(Lantlr/collections/impl/BitSet;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    :goto_0
    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    move-result v1

    const v2, 0xffff

    if-eq v1, v2, :cond_1

    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    move-result v0

    invoke-virtual {p1, v0}, Lantlr/collections/impl/BitSet;->member(I)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    invoke-virtual {p0}, Lantlr/CharScanner;->consume()V

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public getCaseSensitive()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/CharScanner;->caseSensitive:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getCaseSensitiveLiterals()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/CharScanner;->caseSensitiveLiterals:Z

    .line 2
    .line 3
    return v0
.end method

.method public getColumn()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iget v0, v0, Lantlr/LexerSharedInputState;->column:I

    .line 4
    .line 5
    return v0
.end method

.method public getCommitToPath()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/CharScanner;->commitToPath:Z

    .line 2
    .line 3
    return v0
.end method

.method public getFilename()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/LexerSharedInputState;->filename:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method

.method public getInputBuffer()Lantlr/InputBuffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 4
    .line 5
    return-object v0
.end method

.method public getInputState()Lantlr/LexerSharedInputState;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLine()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iget v0, v0, Lantlr/LexerSharedInputState;->line:I

    .line 4
    .line 5
    return v0
.end method

.method public getTabSize()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/CharScanner;->tabsize:I

    .line 2
    .line 3
    return v0
.end method

.method public getText()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getTokenObject()Lantlr/Token;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->_returnToken:Lantlr/Token;

    .line 2
    .line 3
    return-object v0
.end method

.method public makeToken(I)Lantlr/Token;
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lantlr/CharScanner;->tokenObjectClass:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lantlr/Token;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lantlr/Token;->setType(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 13
    .line 14
    iget p1, p1, Lantlr/LexerSharedInputState;->tokenStartColumn:I

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lantlr/Token;->setColumn(I)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 20
    .line 21
    iget p1, p1, Lantlr/LexerSharedInputState;->tokenStartLine:I

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lantlr/Token;->setLine(I)V
    :try_end_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-object v0

    .line 27
    :catch_0
    new-instance p1, Ljava/lang/StringBuffer;

    .line 28
    .line 29
    const-string v0, "Token class is not accessible"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lantlr/CharScanner;->tokenObjectClass:Ljava/lang/Class;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->panic(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catch_1
    new-instance p1, Ljava/lang/StringBuffer;

    .line 48
    .line 49
    const-string v0, "can\'t instantiate token: "

    .line 50
    .line 51
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lantlr/CharScanner;->tokenObjectClass:Ljava/lang/Class;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->panic(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    sget-object p1, Lantlr/Token;->badToken:Lantlr/Token;

    .line 67
    .line 68
    return-object p1
.end method

.method public mark()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 4
    .line 5
    invoke-virtual {v0}, Lantlr/InputBuffer;->mark()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public match(C)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    move-result v1

    if-ne v1, p1, :cond_0

    .line 2
    invoke-virtual {p0}, Lantlr/CharScanner;->consume()V

    return-void

    .line 3
    :cond_0
    new-instance v1, Lantlr/MismatchedCharException;

    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    move-result v0

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2, p0}, Lantlr/MismatchedCharException;-><init>(CCZLantlr/CharScanner;)V

    throw v1
.end method

.method public match(Lantlr/collections/impl/BitSet;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    move-result v1

    invoke-virtual {p1, v1}, Lantlr/collections/impl/BitSet;->member(I)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    invoke-virtual {p0}, Lantlr/CharScanner;->consume()V

    return-void

    .line 6
    :cond_0
    new-instance v1, Lantlr/MismatchedCharException;

    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    move-result v0

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2, p0}, Lantlr/MismatchedCharException;-><init>(CLantlr/collections/impl/BitSet;ZLantlr/CharScanner;)V

    throw v1
.end method

.method public match(Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-lt v2, v0, :cond_0

    return-void

    :cond_0
    const/4 v3, 0x1

    .line 8
    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    move-result v4

    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v5

    if-ne v4, v5, :cond_1

    .line 9
    invoke-virtual {p0}, Lantlr/CharScanner;->consume()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 10
    :cond_1
    new-instance v0, Lantlr/MismatchedCharException;

    invoke-virtual {p0, v3}, Lantlr/CharScanner;->LA(I)C

    move-result v3

    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result p1

    invoke-direct {v0, v3, p1, v1, p0}, Lantlr/MismatchedCharException;-><init>(CCZLantlr/CharScanner;)V

    throw v0
.end method

.method public matchNot(C)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eq v1, p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lantlr/CharScanner;->consume()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v1, Lantlr/MismatchedCharException;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-direct {v1, v2, p1, v0, p0}, Lantlr/MismatchedCharException;-><init>(CCZLantlr/CharScanner;)V

    .line 19
    .line 20
    .line 21
    throw v1
.end method

.method public matchRange(CC)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v1, p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-gt v1, p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lantlr/CharScanner;->consume()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v1, Lantlr/MismatchedCharException;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->LA(I)C

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v6, 0x0

    .line 25
    move-object v2, v1

    .line 26
    move v4, p1

    .line 27
    move v5, p2

    .line 28
    move-object v7, p0

    .line 29
    invoke-direct/range {v2 .. v7}, Lantlr/MismatchedCharException;-><init>(CCCZLantlr/CharScanner;)V

    .line 30
    .line 31
    .line 32
    throw v1
.end method

.method public newline()V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iget v1, v0, Lantlr/LexerSharedInputState;->line:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    add-int/2addr v1, v2

    .line 7
    iput v1, v0, Lantlr/LexerSharedInputState;->line:I

    .line 8
    .line 9
    iput v2, v0, Lantlr/LexerSharedInputState;->column:I

    .line 10
    .line 11
    return-void
.end method

.method public panic()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    const-string v1, "CharScanner: panic"

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 2
    const-string v0, ""

    invoke-static {v0}, Lantlr/Utils;->error(Ljava/lang/String;)V

    return-void
.end method

.method public panic(Ljava/lang/String;)V
    .locals 3

    .line 3
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "CharScanner; panic: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    invoke-static {p1}, Lantlr/Utils;->error(Ljava/lang/String;)V

    return-void
.end method

.method public reportError(Lantlr/RecognitionException;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    return-void
.end method

.method public reportError(Ljava/lang/String;)V
    .locals 3

    .line 2
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    .line 3
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "error: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 4
    :cond_0
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, ": error: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public reportWarning(Ljava/lang/String;)V
    .locals 3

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
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuffer;

    .line 10
    .line 11
    const-string v2, "warning: "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuffer;

    .line 30
    .line 31
    invoke-virtual {p0}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v2, ": warning: "

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method public resetText()V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lantlr/ANTLRStringBuffer;->setLength(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 8
    .line 9
    iget v1, v0, Lantlr/LexerSharedInputState;->column:I

    .line 10
    .line 11
    iput v1, v0, Lantlr/LexerSharedInputState;->tokenStartColumn:I

    .line 12
    .line 13
    iget v1, v0, Lantlr/LexerSharedInputState;->line:I

    .line 14
    .line 15
    iput v1, v0, Lantlr/LexerSharedInputState;->tokenStartLine:I

    .line 16
    .line 17
    return-void
.end method

.method public rewind(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lantlr/InputBuffer;->rewind(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCaseSensitive(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/CharScanner;->caseSensitive:Z

    .line 2
    .line 3
    return-void
.end method

.method public setColumn(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iput p1, v0, Lantlr/LexerSharedInputState;->column:I

    .line 4
    .line 5
    return-void
.end method

.method public setCommitToPath(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/CharScanner;->commitToPath:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFilename(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iput-object p1, v0, Lantlr/LexerSharedInputState;->filename:Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

.method public setInputState(Lantlr/LexerSharedInputState;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    return-void
.end method

.method public setLine(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 2
    .line 3
    iput p1, v0, Lantlr/LexerSharedInputState;->line:I

    .line 4
    .line 5
    return-void
.end method

.method public setTabSize(I)V
    .locals 0

    .line 1
    iput p1, p0, Lantlr/CharScanner;->tabsize:I

    .line 2
    .line 3
    return-void
.end method

.method public setText(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/CharScanner;->resetText()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lantlr/ANTLRStringBuffer;->append(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setTokenObjectClass(Ljava/lang/String;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {p1}, Lantlr/Utils;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lantlr/CharScanner;->tokenObjectClass:Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :catch_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 9
    .line 10
    const-string v1, "ClassNotFoundException: "

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->panic(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method public tab()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/CharScanner;->getColumn()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    iget v1, p0, Lantlr/CharScanner;->tabsize:I

    .line 8
    .line 9
    div-int/2addr v0, v1

    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 11
    .line 12
    mul-int v0, v0, v1

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lantlr/CharScanner;->setColumn(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public testLiteralsTable(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/CharScanner;->hashString:Lantlr/ANTLRHashString;

    iget-object v1, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    invoke-virtual {v1}, Lantlr/ANTLRStringBuffer;->getBuffer()[C

    move-result-object v1

    iget-object v2, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    invoke-virtual {v2}, Lantlr/ANTLRStringBuffer;->length()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Lantlr/ANTLRHashString;->setBuffer([CI)V

    .line 2
    iget-object v0, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    iget-object v1, p0, Lantlr/CharScanner;->hashString:Lantlr/ANTLRHashString;

    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :cond_0
    return p1
.end method

.method public testLiteralsTable(Ljava/lang/String;I)I
    .locals 1

    .line 4
    new-instance v0, Lantlr/ANTLRHashString;

    invoke-direct {v0, p1, p0}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    .line 5
    iget-object p1, p0, Lantlr/CharScanner;->literals:Ljava/util/Hashtable;

    invoke-virtual {p1, v0}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_0

    .line 6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p2

    :cond_0
    return p2
.end method

.method public toLower(C)C
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Character;->toLowerCase(C)C

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public traceIn(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lantlr/CharScanner;->traceDepth:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lantlr/CharScanner;->traceDepth:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lantlr/CharScanner;->traceIndent()V

    .line 8
    .line 9
    .line 10
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 11
    .line 12
    new-instance v2, Ljava/lang/StringBuffer;

    .line 13
    .line 14
    const-string v3, "> lexer "

    .line 15
    .line 16
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 20
    .line 21
    .line 22
    const-string p1, "; c=="

    .line 23
    .line 24
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lantlr/CharScanner;->LA(I)C

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public traceIndent()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lantlr/CharScanner;->traceDepth:I

    .line 3
    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    const-string v2, " "

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    goto :goto_0
.end method

.method public traceOut(Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lantlr/CharScanner;->traceIndent()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuffer;

    .line 7
    .line 8
    const-string v2, "< lexer "

    .line 9
    .line 10
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    const-string p1, "; c=="

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-virtual {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget v0, p0, Lantlr/CharScanner;->traceDepth:I

    .line 37
    .line 38
    sub-int/2addr v0, p1

    .line 39
    iput v0, p0, Lantlr/CharScanner;->traceDepth:I

    .line 40
    .line 41
    return-void
.end method

.method public uponEOF()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    return-void
.end method
