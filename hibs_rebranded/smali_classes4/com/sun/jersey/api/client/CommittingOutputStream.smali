.class public abstract Lcom/sun/jersey/api/client/CommittingOutputStream;
.super Ljava/io/OutputStream;
.source "SourceFile"


# instance fields
.field private isCommitted:Z

.field private o:Ljava/io/OutputStream;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/io/OutputStream;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->o:Ljava/io/OutputStream;

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method private commitWrite()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->isCommitted:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->isCommitted:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/CommittingOutputStream;->commit()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->o:Ljava/io/OutputStream;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/CommittingOutputStream;->getOutputStream()Ljava/io/OutputStream;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->o:Ljava/io/OutputStream;

    .line 20
    .line 21
    :cond_0
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/client/CommittingOutputStream;->commitWrite()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->o:Ljava/io/OutputStream;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public abstract commit()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public flush()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/client/CommittingOutputStream;->commitWrite()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->o:Ljava/io/OutputStream;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public getOutputStream()Ljava/io/OutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public write(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 5
    invoke-direct {p0}, Lcom/sun/jersey/api/client/CommittingOutputStream;->commitWrite()V

    .line 6
    iget-object v0, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->o:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write(I)V

    return-void
.end method

.method public write([B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/client/CommittingOutputStream;->commitWrite()V

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->o:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    return-void
.end method

.method public write([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Lcom/sun/jersey/api/client/CommittingOutputStream;->commitWrite()V

    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/client/CommittingOutputStream;->o:Ljava/io/OutputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    return-void
.end method
