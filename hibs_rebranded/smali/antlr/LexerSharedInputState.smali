.class public Lantlr/LexerSharedInputState;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected column:I

.field protected filename:Ljava/lang/String;

.field public guessing:I

.field protected input:Lantlr/InputBuffer;

.field protected line:I

.field protected tokenStartColumn:I

.field protected tokenStartLine:I


# direct methods
.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lantlr/LexerSharedInputState;->column:I

    .line 3
    iput v0, p0, Lantlr/LexerSharedInputState;->line:I

    .line 4
    iput v0, p0, Lantlr/LexerSharedInputState;->tokenStartColumn:I

    .line 5
    iput v0, p0, Lantlr/LexerSharedInputState;->tokenStartLine:I

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lantlr/LexerSharedInputState;->guessing:I

    .line 7
    iput-object p1, p0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 1

    .line 8
    new-instance v0, Lantlr/ByteBuffer;

    invoke-direct {v0, p1}, Lantlr/ByteBuffer;-><init>(Ljava/io/InputStream;)V

    invoke-direct {p0, v0}, Lantlr/LexerSharedInputState;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/Reader;)V
    .locals 1

    .line 9
    new-instance v0, Lantlr/CharBuffer;

    invoke-direct {v0, p1}, Lantlr/CharBuffer;-><init>(Ljava/io/Reader;)V

    invoke-direct {p0, v0}, Lantlr/LexerSharedInputState;-><init>(Lantlr/InputBuffer;)V

    return-void
.end method


# virtual methods
.method public getColumn()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/LexerSharedInputState;->column:I

    .line 2
    .line 3
    return v0
.end method

.method public getFilename()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/LexerSharedInputState;->filename:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInput()Lantlr/InputBuffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLine()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/LexerSharedInputState;->line:I

    .line 2
    .line 3
    return v0
.end method

.method public getTokenStartColumn()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/LexerSharedInputState;->tokenStartColumn:I

    .line 2
    .line 3
    return v0
.end method

.method public getTokenStartLine()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/LexerSharedInputState;->tokenStartLine:I

    .line 2
    .line 3
    return v0
.end method

.method public reset()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lantlr/LexerSharedInputState;->column:I

    .line 3
    .line 4
    iput v0, p0, Lantlr/LexerSharedInputState;->line:I

    .line 5
    .line 6
    iput v0, p0, Lantlr/LexerSharedInputState;->tokenStartColumn:I

    .line 7
    .line 8
    iput v0, p0, Lantlr/LexerSharedInputState;->tokenStartLine:I

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, Lantlr/LexerSharedInputState;->guessing:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lantlr/LexerSharedInputState;->filename:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p0, Lantlr/LexerSharedInputState;->input:Lantlr/InputBuffer;

    .line 17
    .line 18
    invoke-virtual {v0}, Lantlr/InputBuffer;->reset()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
