.class public LXb/O0;
.super LXb/l0;
.source "SourceFile"


# static fields
.field public static final m:I = 0x1000


# instance fields
.field public g:[B

.field public h:I

.field public i:I

.field public j:I

.field public k:Z

.field public l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LXb/o0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    iget v0, p1, LXb/o0;->y2:I

    .line 2
    .line 3
    const v1, -0xff01

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    or-int/lit8 v0, v0, 0x20

    .line 8
    .line 9
    invoke-direct {p0, p1, v0}, LXb/l0;-><init>(LXb/j0;I)V

    .line 10
    .line 11
    .line 12
    const/16 v0, 0x1000

    .line 13
    .line 14
    new-array v0, v0, [B

    .line 15
    .line 16
    iput-object v0, p0, LXb/O0;->g:[B

    .line 17
    .line 18
    iget p1, p1, LXb/o0;->y2:I

    .line 19
    .line 20
    const/16 v0, 0x600

    .line 21
    .line 22
    and-int/2addr p1, v0

    .line 23
    if-eq p1, v0, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    iput-boolean p1, p0, LXb/O0;->k:Z

    .line 29
    .line 30
    new-instance p1, Ljava/lang/Object;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LXb/O0;->l:Ljava/lang/Object;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public available()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 2
    .line 3
    sget v0, LYb/f;->b:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 9
    .line 10
    const-string v1, "Named Pipe available() does not apply to TRANSACT Named Pipes"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public f([BII)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, LXb/l0;->read([BII)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public g([BII)I
    .locals 6

    .line 1
    iget-object v0, p0, LXb/O0;->g:[B

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    iget v2, p0, LXb/O0;->j:I

    .line 5
    .line 6
    sub-int/2addr v1, v2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-le p3, v1, :cond_2

    .line 9
    .line 10
    array-length v1, v0

    .line 11
    mul-int/lit8 v1, v1, 0x2

    .line 12
    .line 13
    sub-int v4, v1, v2

    .line 14
    .line 15
    if-le p3, v4, :cond_0

    .line 16
    .line 17
    add-int v1, p3, v2

    .line 18
    .line 19
    :cond_0
    new-array v1, v1, [B

    .line 20
    .line 21
    iput-object v1, p0, LXb/O0;->g:[B

    .line 22
    .line 23
    array-length v4, v0

    .line 24
    iget v5, p0, LXb/O0;->h:I

    .line 25
    .line 26
    sub-int/2addr v4, v5

    .line 27
    if-le v2, v4, :cond_1

    .line 28
    .line 29
    invoke-static {v0, v5, v1, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, LXb/O0;->g:[B

    .line 33
    .line 34
    iget v2, p0, LXb/O0;->j:I

    .line 35
    .line 36
    sub-int/2addr v2, v4

    .line 37
    invoke-static {v0, v3, v1, v4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {v0, v5, v1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 42
    .line 43
    .line 44
    :goto_0
    iput v3, p0, LXb/O0;->h:I

    .line 45
    .line 46
    iget v0, p0, LXb/O0;->j:I

    .line 47
    .line 48
    iput v0, p0, LXb/O0;->i:I

    .line 49
    .line 50
    :cond_2
    iget-object v0, p0, LXb/O0;->g:[B

    .line 51
    .line 52
    array-length v1, v0

    .line 53
    iget v2, p0, LXb/O0;->i:I

    .line 54
    .line 55
    sub-int/2addr v1, v2

    .line 56
    if-le p3, v1, :cond_3

    .line 57
    .line 58
    invoke-static {p1, p2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 59
    .line 60
    .line 61
    add-int/2addr p2, v1

    .line 62
    iget-object v0, p0, LXb/O0;->g:[B

    .line 63
    .line 64
    sub-int v1, p3, v1

    .line 65
    .line 66
    invoke-static {p1, p2, v0, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    invoke-static {p1, p2, v0, v2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 71
    .line 72
    .line 73
    :goto_1
    iget p1, p0, LXb/O0;->i:I

    .line 74
    .line 75
    add-int/2addr p1, p3

    .line 76
    iget-object p2, p0, LXb/O0;->g:[B

    .line 77
    .line 78
    array-length p2, p2

    .line 79
    rem-int/2addr p1, p2

    .line 80
    iput p1, p0, LXb/O0;->i:I

    .line 81
    .line 82
    iget p1, p0, LXb/O0;->j:I

    .line 83
    .line 84
    add-int/2addr p1, p3

    .line 85
    iput p1, p0, LXb/O0;->j:I

    .line 86
    .line 87
    return p3
.end method

.method public read()I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 14
    iget-object v0, p0, LXb/O0;->l:Ljava/lang/Object;

    monitor-enter v0

    .line 15
    :goto_0
    :try_start_0
    iget v1, p0, LXb/O0;->j:I

    if-nez v1, :cond_0

    .line 16
    iget-object v1, p0, LXb/O0;->l:Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    :catch_0
    move-exception v1

    goto :goto_1

    .line 17
    :cond_0
    :try_start_1
    iget-object v1, p0, LXb/O0;->g:[B

    iget v2, p0, LXb/O0;->h:I

    aget-byte v3, v1, v2

    and-int/lit16 v3, v3, 0xff

    add-int/lit8 v2, v2, 0x1

    .line 18
    array-length v1, v1

    rem-int/2addr v2, v1

    iput v2, p0, LXb/O0;->h:I

    .line 19
    monitor-exit v0

    return v3

    .line 20
    :goto_1
    new-instance v2, Ljava/io/IOException;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v2

    .line 21
    :goto_2
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 22
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LXb/O0;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    if-gtz p3, :cond_0

    return v0

    .line 2
    :cond_0
    iget-object v1, p0, LXb/O0;->l:Ljava/lang/Object;

    monitor-enter v1

    .line 3
    :goto_0
    :try_start_0
    iget v2, p0, LXb/O0;->j:I

    if-nez v2, :cond_1

    .line 4
    iget-object v2, p0, LXb/O0;->l:Ljava/lang/Object;

    invoke-virtual {v2}, Ljava/lang/Object;->wait()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_2

    .line 5
    :cond_1
    :try_start_1
    iget-object v3, p0, LXb/O0;->g:[B

    array-length v4, v3

    iget v5, p0, LXb/O0;->h:I

    sub-int/2addr v4, v5

    if-le p3, v2, :cond_2

    move p3, v2

    :cond_2
    if-le v2, v4, :cond_3

    if-le p3, v4, :cond_3

    .line 6
    invoke-static {v3, v5, p1, p2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr p2, v4

    .line 7
    iget-object v2, p0, LXb/O0;->g:[B

    sub-int v3, p3, v4

    invoke-static {v2, v0, p1, p2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_1

    .line 8
    :cond_3
    invoke-static {v3, v5, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    :goto_1
    iget p1, p0, LXb/O0;->j:I

    sub-int/2addr p1, p3

    iput p1, p0, LXb/O0;->j:I

    .line 10
    iget p1, p0, LXb/O0;->h:I

    add-int/2addr p1, p3

    iget-object p2, p0, LXb/O0;->g:[B

    array-length p2, p2

    rem-int/2addr p1, p2

    iput p1, p0, LXb/O0;->h:I

    .line 11
    monitor-exit v1

    return p3

    .line 12
    :goto_2
    new-instance p2, Ljava/io/IOException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 13
    :goto_3
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
