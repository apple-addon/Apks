.class public Ls5/e;
.super Ljava/io/OutputStream;
.source "SourceFile"


# instance fields
.field public final a:Ljava/io/OutputStream;

.field public final b:Ls5/a;

.field public c:J

.field public d:J


# direct methods
.method public constructor <init>(Ljava/io/OutputStream;Ls5/a;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls5/e;->a:Ljava/io/OutputStream;

    .line 5
    .line 6
    iput-object p2, p0, Ls5/e;->b:Ls5/a;

    .line 7
    .line 8
    iput-wide p3, p0, Ls5/e;->c:J

    .line 9
    .line 10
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
    iget-object v0, p0, Ls5/e;->a:Ljava/io/OutputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public flush()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls5/e;->a:Ljava/io/OutputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public write(I)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 8
    iget-object v0, p0, Ls5/e;->a:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write(I)V

    .line 9
    iget-wide v4, p0, Ls5/e;->c:J

    const-wide/16 v0, 0x0

    cmp-long p1, v4, v0

    if-gez p1, :cond_0

    .line 10
    iget-object v6, p0, Ls5/e;->b:Ls5/a;

    const-wide/16 v9, -0x1

    const/high16 v11, -0x40800000    # -1.0f

    const-wide/16 v7, -0x1

    invoke-interface/range {v6 .. v11}, Ls5/a;->a(JJF)V

    return-void

    .line 11
    :cond_0
    iget-wide v0, p0, Ls5/e;->d:J

    const-wide/16 v2, 0x1

    add-long/2addr v2, v0

    iput-wide v2, p0, Ls5/e;->d:J

    .line 12
    iget-object v1, p0, Ls5/e;->b:Ls5/a;

    long-to-float p1, v2

    const/high16 v0, 0x3f800000    # 1.0f

    mul-float p1, p1, v0

    long-to-float v0, v4

    div-float v6, p1, v0

    invoke-interface/range {v1 .. v6}, Ls5/a;->a(JJF)V

    return-void
.end method

.method public write([BII)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls5/e;->a:Ljava/io/OutputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    .line 2
    iget-wide v4, p0, Ls5/e;->c:J

    const-wide/16 v0, 0x0

    cmp-long p2, v4, v0

    if-gez p2, :cond_0

    .line 3
    iget-object v6, p0, Ls5/e;->b:Ls5/a;

    const-wide/16 v9, -0x1

    const/high16 v11, -0x40800000    # -1.0f

    const-wide/16 v7, -0x1

    invoke-interface/range {v6 .. v11}, Ls5/a;->a(JJF)V

    return-void

    .line 4
    :cond_0
    array-length p2, p1

    if-ge p3, p2, :cond_1

    .line 5
    iget-wide p1, p0, Ls5/e;->d:J

    int-to-long v0, p3

    add-long/2addr p1, v0

    iput-wide p1, p0, Ls5/e;->d:J

    goto :goto_0

    .line 6
    :cond_1
    iget-wide p2, p0, Ls5/e;->d:J

    array-length p1, p1

    int-to-long v0, p1

    add-long/2addr p2, v0

    iput-wide p2, p0, Ls5/e;->d:J

    .line 7
    :goto_0
    iget-object v1, p0, Ls5/e;->b:Ls5/a;

    iget-wide v2, p0, Ls5/e;->d:J

    long-to-float p1, v2

    const/high16 p2, 0x3f800000    # 1.0f

    mul-float p1, p1, p2

    long-to-float p2, v4

    div-float v6, p1, p2

    invoke-interface/range {v1 .. v6}, Ls5/a;->a(JJF)V

    return-void
.end method
