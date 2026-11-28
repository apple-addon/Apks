.class public Lantlr/ParserSharedInputState;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected filename:Ljava/lang/String;

.field public guessing:I

.field protected input:Lantlr/TokenBuffer;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lantlr/ParserSharedInputState;->guessing:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getFilename()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ParserSharedInputState;->filename:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInput()Lantlr/TokenBuffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ParserSharedInputState;->input:Lantlr/TokenBuffer;

    .line 2
    .line 3
    return-object v0
.end method

.method public reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lantlr/ParserSharedInputState;->guessing:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lantlr/ParserSharedInputState;->filename:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/ParserSharedInputState;->input:Lantlr/TokenBuffer;

    .line 8
    .line 9
    invoke-virtual {v0}, Lantlr/TokenBuffer;->reset()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
