.class Lcom/sun/jersey/api/client/filter/ReportingOutputStream;
.super Ljava/io/OutputStream;
.source "SourceFile"


# instance fields
.field private final listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

.field private final outputStream:Ljava/io/OutputStream;

.field private totalBytes:J


# direct methods
.method public constructor <init>(Ljava/io/OutputStream;Lcom/sun/jersey/api/client/filter/ContainerListener;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->totalBytes:J

    .line 7
    .line 8
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->outputStream:Ljava/io/OutputStream;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

    .line 11
    .line 12
    return-void
.end method

.method private report(J)V
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->totalBytes:J

    .line 2
    .line 3
    add-long/2addr v0, p1

    .line 4
    iput-wide v0, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->totalBytes:J

    .line 5
    .line 6
    iget-object v2, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

    .line 7
    .line 8
    invoke-virtual {v2, p1, p2, v0, v1}, Lcom/sun/jersey/api/client/filter/ContainerListener;->onSent(JJ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public flush()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->outputStream:Ljava/io/OutputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public write(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 5
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->outputStream:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write(I)V

    const-wide/16 v0, 0x1

    .line 6
    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->report(J)V

    return-void
.end method

.method public write([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->outputStream:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 2
    array-length p1, p1

    int-to-long v0, p1

    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->report(J)V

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
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->outputStream:Ljava/io/OutputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    int-to-long p1, p3

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;->report(J)V

    return-void
.end method
