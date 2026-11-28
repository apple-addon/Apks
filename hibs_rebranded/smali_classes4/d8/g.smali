.class public Ld8/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/google/common/io/CountingOutputStream;

.field public final b:Ljava/io/DataOutput;


# direct methods
.method public constructor <init>(Ljava/io/OutputStream;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    new-instance v0, Lcom/google/common/io/CountingOutputStream;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lcom/google/common/io/CountingOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Ld8/g;->a:Lcom/google/common/io/CountingOutputStream;

    .line 12
    .line 13
    new-instance p1, Lcom/google/common/io/LittleEndianDataOutputStream;

    .line 14
    .line 15
    invoke-direct {p1, v0}, Lcom/google/common/io/LittleEndianDataOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string v0, "Invalid OutputStream: null"

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method


# virtual methods
.method public a(Le8/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Le8/a;->b:Le8/a;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Le8/a;->a()B

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    int-to-long v0, v0

    .line 11
    iget-object v2, p0, Ld8/g;->a:Lcom/google/common/io/CountingOutputStream;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/google/common/io/CountingOutputStream;->getCount()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    add-long/2addr v0, v2

    .line 18
    invoke-virtual {p1}, Le8/a;->a()B

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    not-int p1, p1

    .line 23
    int-to-long v2, p1

    .line 24
    and-long/2addr v0, v2

    .line 25
    iget-object p1, p0, Ld8/g;->a:Lcom/google/common/io/CountingOutputStream;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/google/common/io/CountingOutputStream;->getCount()J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    sub-long/2addr v0, v2

    .line 32
    invoke-virtual {p0, v0, v1}, Ld8/g;->c(J)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public b()J
    .locals 2

    .line 1
    iget-object v0, p0, Ld8/g;->a:Lcom/google/common/io/CountingOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/common/io/CountingOutputStream;->getCount()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public c(J)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    const-wide/16 v0, 0x1

    .line 2
    .line 3
    sub-long v0, p1, v0

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v4, p1, v2

    .line 8
    .line 9
    if-lez v4, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-virtual {p0, p1}, Ld8/g;->h(I)V

    .line 13
    .line 14
    .line 15
    move-wide p1, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void
.end method

.method public d(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->write(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e([B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->write([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Ljava/io/DataOutput;->write([BII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->writeByte(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->writeBytes(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public j(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->writeChar(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->writeChars(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l(D)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/io/DataOutput;->writeDouble(D)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(F)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->writeFloat(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o(J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    long-to-int p2, p1

    .line 2
    invoke-virtual {p0, p2}, Ld8/g;->n(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public p(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/io/DataOutput;->writeLong(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/g;->b:Ljava/io/DataOutput;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/io/DataOutput;->writeShort(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
