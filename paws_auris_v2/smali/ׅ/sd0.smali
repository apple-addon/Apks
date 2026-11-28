.class public final Lׅ/sd0;
.super Ljava/io/FilterInputStream;
.source "_"


# instance fields
.field public B:Z


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/io/FilterInputStream;-><init>(Ljava/io/InputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final available()I
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/io/FilterInputStream;->available()I

    .line 2
    .line 3
    .line 4
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    throw v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    const/4 v1, 0x1

    .line 10
    iput-boolean v1, p0, Lׅ/sd0;->B:Z

    .line 11
    .line 12
    throw v0
.end method

.method public final close()V
    .locals 0

    .line 1
    invoke-super {p0}, Ljava/io/FilterInputStream;->close()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final read()I
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/io/FilterInputStream;->read()I

    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v0

    :catchall_0
    move-exception v0

    .line 2
    throw v0

    :catch_0
    move-exception v0

    const/4 v1, 0x1

    .line 3
    iput-boolean v1, p0, Lׅ/sd0;->B:Z

    .line 4
    throw v0
.end method

.method public final read([BII)I
    .locals 0

    .line 5
    :try_start_0
    invoke-super {p0, p1, p2, p3}, Ljava/io/FilterInputStream;->read([BII)I

    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return p1

    :catchall_0
    move-exception p1

    .line 6
    throw p1

    :catch_0
    move-exception p1

    const/4 p2, 0x1

    .line 7
    iput-boolean p2, p0, Lׅ/sd0;->B:Z

    .line 8
    throw p1
.end method

.method public final reset()V
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/io/FilterInputStream;->reset()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception v0

    .line 6
    throw v0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lׅ/sd0;->B:Z

    .line 10
    .line 11
    throw v0
.end method

.method public final skip(J)J
    .locals 0

    .line 1
    :try_start_0
    invoke-super {p0, p1, p2}, Ljava/io/FilterInputStream;->skip(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return-wide p1

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    throw p1

    .line 8
    :catch_0
    move-exception p1

    .line 9
    const/4 p2, 0x1

    .line 10
    iput-boolean p2, p0, Lׅ/sd0;->B:Z

    .line 11
    .line 12
    throw p1
.end method
