.class public Lantlr/TokenStreamRecognitionException;
.super Lantlr/TokenStreamException;
.source "SourceFile"


# instance fields
.field public recog:Lantlr/RecognitionException;


# direct methods
.method public constructor <init>(Lantlr/RecognitionException;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lantlr/TokenStreamException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lantlr/TokenStreamRecognitionException;->recog:Lantlr/RecognitionException;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamRecognitionException;->recog:Lantlr/RecognitionException;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/RecognitionException;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
