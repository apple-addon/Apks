.class public LP9/e;
.super LP9/a;
.source "SourceFile"

# interfaces
.implements LN9/e;


# static fields
.field public static final a:Ljava/lang/String; = "GZIP"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LP9/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public c([B)[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    new-instance v2, Ljava/io/ByteArrayOutputStream;

    .line 4
    .line 5
    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v3, Ljava/util/zip/GZIPOutputStream;

    .line 9
    .line 10
    const/4 v4, 0x1

    .line 11
    invoke-direct {v3, v2, v4}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;Z)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    array-length v5, p1

    .line 15
    invoke-virtual {v3, p1, v1, v5}, Ljava/util/zip/GZIPOutputStream;->write([BII)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/util/zip/GZIPOutputStream;->finish()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 22
    .line 23
    .line 24
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    new-array v0, v0, [Ljava/io/Closeable;

    .line 26
    .line 27
    aput-object v3, v0, v1

    .line 28
    .line 29
    aput-object v2, v0, v4

    .line 30
    .line 31
    invoke-static {v0}, LR9/f;->s([Ljava/io/Closeable;)V

    .line 32
    .line 33
    .line 34
    return-object p1

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    new-array v0, v0, [Ljava/io/Closeable;

    .line 37
    .line 38
    aput-object v3, v0, v1

    .line 39
    .line 40
    aput-object v2, v0, v4

    .line 41
    .line 42
    invoke-static {v0}, LR9/f;->s([Ljava/io/Closeable;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public d([B)[B
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x0

    .line 5
    const/16 v4, 0x200

    .line 6
    .line 7
    new-array v4, v4, [B

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    :try_start_0
    new-instance v6, Ljava/io/ByteArrayInputStream;

    .line 11
    .line 12
    invoke-direct {v6, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 13
    .line 14
    .line 15
    :try_start_1
    new-instance p1, Ljava/util/zip/GZIPInputStream;

    .line 16
    .line 17
    invoke-direct {p1, v6}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 18
    .line 19
    .line 20
    :try_start_2
    new-instance v7, Ljava/io/ByteArrayOutputStream;

    .line 21
    .line 22
    invoke-direct {v7}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 23
    .line 24
    .line 25
    :try_start_3
    invoke-virtual {p1, v4}, Ljava/io/InputStream;->read([B)I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    :goto_0
    const/4 v8, -0x1

    .line 30
    if-eq v5, v8, :cond_0

    .line 31
    .line 32
    invoke-virtual {v7, v4, v3, v5}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v4}, Ljava/io/InputStream;->read([B)I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v4

    .line 41
    :goto_1
    move-object v5, v6

    .line 42
    goto :goto_2

    .line 43
    :cond_0
    invoke-virtual {v7}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 44
    .line 45
    .line 46
    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 47
    new-array v2, v2, [Ljava/io/Closeable;

    .line 48
    .line 49
    aput-object v6, v2, v3

    .line 50
    .line 51
    aput-object p1, v2, v1

    .line 52
    .line 53
    aput-object v7, v2, v0

    .line 54
    .line 55
    invoke-static {v2}, LR9/f;->s([Ljava/io/Closeable;)V

    .line 56
    .line 57
    .line 58
    return-object v4

    .line 59
    :catchall_1
    move-exception v4

    .line 60
    move-object v7, v5

    .line 61
    goto :goto_1

    .line 62
    :catchall_2
    move-exception v4

    .line 63
    move-object p1, v5

    .line 64
    move-object v7, p1

    .line 65
    goto :goto_1

    .line 66
    :catchall_3
    move-exception v4

    .line 67
    move-object p1, v5

    .line 68
    move-object v7, p1

    .line 69
    :goto_2
    new-array v2, v2, [Ljava/io/Closeable;

    .line 70
    .line 71
    aput-object v5, v2, v3

    .line 72
    .line 73
    aput-object p1, v2, v1

    .line 74
    .line 75
    aput-object v7, v2, v0

    .line 76
    .line 77
    invoke-static {v2}, LR9/f;->s([Ljava/io/Closeable;)V

    .line 78
    .line 79
    .line 80
    throw v4
.end method

.method public getAlgorithmName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "GZIP"

    .line 2
    .line 3
    return-object v0
.end method
