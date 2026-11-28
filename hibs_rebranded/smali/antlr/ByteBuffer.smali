.class public Lantlr/ByteBuffer;
.super Lantlr/InputBuffer;
.source "SourceFile"


# instance fields
.field public transient input:Ljava/io/InputStream;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lantlr/InputBuffer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/ByteBuffer;->input:Ljava/io/InputStream;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public fill(I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lantlr/InputBuffer;->syncConsume()V

    .line 2
    .line 3
    .line 4
    :goto_0
    iget-object v0, p0, Lantlr/InputBuffer;->queue:Lantlr/CharQueue;

    .line 5
    .line 6
    iget v1, v0, Lantlr/CharQueue;->nbrEntries:I

    .line 7
    .line 8
    iget v2, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 9
    .line 10
    add-int/2addr v2, p1

    .line 11
    if-lt v1, v2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v1, p0, Lantlr/ByteBuffer;->input:Ljava/io/InputStream;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/io/InputStream;->read()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    int-to-char v1, v1

    .line 21
    invoke-virtual {v0, v1}, Lantlr/CharQueue;->append(C)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception p1

    .line 26
    new-instance v0, Lantlr/CharStreamIOException;

    .line 27
    .line 28
    invoke-direct {v0, p1}, Lantlr/CharStreamIOException;-><init>(Ljava/io/IOException;)V

    .line 29
    .line 30
    .line 31
    throw v0
.end method
