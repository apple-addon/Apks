.class public Lantlr/RecognitionException;
.super Lantlr/ANTLRException;
.source "SourceFile"


# instance fields
.field public column:I

.field public fileName:Ljava/lang/String;

.field public line:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "parsing error"

    invoke-direct {p0, v0}, Lantlr/ANTLRException;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lantlr/RecognitionException;->fileName:Ljava/lang/String;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lantlr/RecognitionException;->line:I

    .line 4
    iput v0, p0, Lantlr/RecognitionException;->column:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Lantlr/ANTLRException;-><init>(Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lantlr/RecognitionException;->fileName:Ljava/lang/String;

    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lantlr/RecognitionException;->line:I

    .line 8
    iput p1, p0, Lantlr/RecognitionException;->column:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    const/4 v0, -0x1

    .line 9
    invoke-direct {p0, p1, p2, p3, v0}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;II)V
    .locals 0

    .line 10
    invoke-direct {p0, p1}, Lantlr/ANTLRException;-><init>(Ljava/lang/String;)V

    .line 11
    iput-object p2, p0, Lantlr/RecognitionException;->fileName:Ljava/lang/String;

    .line 12
    iput p3, p0, Lantlr/RecognitionException;->line:I

    .line 13
    iput p4, p0, Lantlr/RecognitionException;->column:I

    return-void
.end method


# virtual methods
.method public getColumn()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/RecognitionException;->column:I

    .line 2
    .line 3
    return v0
.end method

.method public getErrorMessage()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getFilename()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/RecognitionException;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLine()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/RecognitionException;->line:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-static {}, Lantlr/FileLineFormatter;->getFormatter()Lantlr/FileLineFormatter;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lantlr/RecognitionException;->fileName:Ljava/lang/String;

    .line 8
    .line 9
    iget v3, p0, Lantlr/RecognitionException;->line:I

    .line 10
    .line 11
    iget v4, p0, Lantlr/RecognitionException;->column:I

    .line 12
    .line 13
    invoke-virtual {v1, v2, v3, v4}, Lantlr/FileLineFormatter;->getFormatString(Ljava/lang/String;II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
