.class public LVb/o;
.super Ljava/io/InputStream;
.source "SourceFile"


# static fields
.field public static final h:I = 0x100


# instance fields
.field public a:Ljava/io/InputStream;

.field public b:LVb/n;

.field public c:I

.field public d:I

.field public e:I

.field public f:[B

.field public g:[B


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/o;->a:Ljava/io/InputStream;

    .line 5
    .line 6
    const/4 p1, 0x4

    .line 7
    new-array p1, p1, [B

    .line 8
    .line 9
    iput-object p1, p0, LVb/o;->f:[B

    .line 10
    .line 11
    const/16 p1, 0x100

    .line 12
    .line 13
    new-array p1, p1, [B

    .line 14
    .line 15
    iput-object p1, p0, LVb/o;->g:[B

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public available()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LVb/o;->d:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    iget-object v0, p0, LVb/o;->a:Ljava/io/InputStream;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LVb/o;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public declared-synchronized read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LVb/o;->g:[B

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v2, v1}, LVb/o;->read([BII)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-gez v0, :cond_0

    .line 3
    monitor-exit p0

    const/4 v0, -0x1

    return v0

    .line 4
    :cond_0
    :try_start_1
    iget-object v0, p0, LVb/o;->g:[B

    aget-byte v0, v0, v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    and-int/lit16 v0, v0, 0xff

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LVb/o;->read([BII)I

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized read([BII)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    monitor-enter p0

    const/4 v0, 0x0

    if-nez p3, :cond_0

    .line 8
    monitor-exit p0

    return v0

    .line 9
    :cond_0
    :try_start_0
    iput v0, p0, LVb/o;->c:I

    .line 10
    :cond_1
    :goto_0
    iget v1, p0, LVb/o;->d:I

    const/4 v2, -0x1

    if-lez v1, :cond_4

    .line 11
    iget-object v3, p0, LVb/o;->a:Ljava/io/InputStream;

    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-virtual {v3, p1, p2, v1}, Ljava/io/InputStream;->read([BII)I

    move-result v1

    iput v1, p0, LVb/o;->e:I

    if-ne v1, v2, :cond_3

    .line 12
    iget p1, p0, LVb/o;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lez p1, :cond_2

    move v2, p1

    :cond_2
    monitor-exit p0

    return v2

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 13
    :cond_3
    :try_start_1
    iget v2, p0, LVb/o;->c:I

    add-int/2addr v2, v1

    iput v2, p0, LVb/o;->c:I

    add-int/2addr p2, v1

    sub-int/2addr p3, v1

    .line 14
    iget v3, p0, LVb/o;->d:I

    sub-int/2addr v3, v1

    iput v3, p0, LVb/o;->d:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez p3, :cond_1

    .line 15
    monitor-exit p0

    return v2

    .line 16
    :cond_4
    :try_start_2
    iget-object v1, p0, LVb/o;->a:Ljava/io/InputStream;

    iget-object v3, p0, LVb/o;->f:[B

    invoke-static {v1, v3, v0}, LVb/n;->e(Ljava/io/InputStream;[BI)I

    move-result v1

    if-eq v1, v2, :cond_6

    if-eqz v1, :cond_5

    goto :goto_0

    .line 17
    :cond_5
    iget-object v1, p0, LVb/o;->f:[B

    invoke-static {v1, v0}, LVb/n;->d([BI)I

    move-result v1

    iput v1, p0, LVb/o;->d:I

    goto :goto_0

    .line 18
    :cond_6
    iget p1, p0, LVb/o;->c:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-lez p1, :cond_7

    .line 19
    monitor-exit p0

    return p1

    .line 20
    :cond_7
    monitor-exit p0

    return v2

    :goto_1
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized skip(J)J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x0

    .line 3
    .line 4
    cmp-long v2, p1, v0

    .line 5
    .line 6
    if-gtz v2, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    move-wide v2, p1

    .line 11
    :goto_0
    cmp-long v4, v2, v0

    .line 12
    .line 13
    if-lez v4, :cond_2

    .line 14
    .line 15
    :try_start_0
    iget-object v4, p0, LVb/o;->g:[B

    .line 16
    .line 17
    const-wide/16 v5, 0x100

    .line 18
    .line 19
    invoke-static {v5, v6, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide v5

    .line 23
    long-to-int v6, v5

    .line 24
    const/4 v5, 0x0

    .line 25
    invoke-virtual {p0, v4, v5, v6}, LVb/o;->read([BII)I

    .line 26
    .line 27
    .line 28
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    if-gez v4, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    int-to-long v4, v4

    .line 33
    sub-long/2addr v2, v4

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    monitor-exit p0

    .line 37
    throw p1

    .line 38
    :cond_2
    :goto_1
    sub-long/2addr p1, v2

    .line 39
    monitor-exit p0

    .line 40
    return-wide p1
.end method
