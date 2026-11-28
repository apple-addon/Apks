.class public Lantlr/TokenStreamIOException;
.super Lantlr/TokenStreamException;
.source "SourceFile"


# instance fields
.field public io:Ljava/io/IOException;


# direct methods
.method public constructor <init>(Ljava/io/IOException;)V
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
    iput-object p1, p0, Lantlr/TokenStreamIOException;->io:Ljava/io/IOException;

    .line 9
    .line 10
    return-void
.end method
