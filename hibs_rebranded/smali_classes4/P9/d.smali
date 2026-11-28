.class public LP9/d;
.super LP9/a;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String; = "DEF"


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
    .locals 7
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
    const/4 v2, 0x1

    .line 4
    new-instance v3, Ljava/util/zip/Deflater;

    .line 5
    .line 6
    const/16 v4, 0x9

    .line 7
    .line 8
    invoke-direct {v3, v4}, Ljava/util/zip/Deflater;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    :try_start_0
    new-instance v5, Ljava/io/ByteArrayOutputStream;

    .line 13
    .line 14
    invoke-direct {v5}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 15
    .line 16
    .line 17
    :try_start_1
    new-instance v6, Ljava/util/zip/DeflaterOutputStream;

    .line 18
    .line 19
    invoke-direct {v6, v5, v3, v2}, Ljava/util/zip/DeflaterOutputStream;-><init>(Ljava/io/OutputStream;Ljava/util/zip/Deflater;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 20
    .line 21
    .line 22
    :try_start_2
    array-length v3, p1

    .line 23
    invoke-virtual {v6, p1, v1, v3}, Ljava/util/zip/DeflaterOutputStream;->write([BII)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v6}, Ljava/util/zip/DeflaterOutputStream;->flush()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 30
    .line 31
    .line 32
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    new-array v0, v0, [Ljava/io/Closeable;

    .line 34
    .line 35
    aput-object v5, v0, v1

    .line 36
    .line 37
    aput-object v6, v0, v2

    .line 38
    .line 39
    invoke-static {v0}, LR9/f;->s([Ljava/io/Closeable;)V

    .line 40
    .line 41
    .line 42
    return-object p1

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    :goto_0
    move-object v4, v5

    .line 45
    goto :goto_1

    .line 46
    :catchall_1
    move-exception p1

    .line 47
    move-object v6, v4

    .line 48
    goto :goto_0

    .line 49
    :catchall_2
    move-exception p1

    .line 50
    move-object v6, v4

    .line 51
    :goto_1
    new-array v0, v0, [Ljava/io/Closeable;

    .line 52
    .line 53
    aput-object v4, v0, v1

    .line 54
    .line 55
    aput-object v6, v0, v2

    .line 56
    .line 57
    invoke-static {v0}, LR9/f;->s([Ljava/io/Closeable;)V

    .line 58
    .line 59
    .line 60
    throw p1
.end method

.method public d([B)[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    const/4 v3, 0x0

    .line 5
    :try_start_0
    new-instance v4, Ljava/io/ByteArrayOutputStream;

    .line 6
    .line 7
    invoke-direct {v4}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 8
    .line 9
    .line 10
    :try_start_1
    new-instance v5, Ljava/util/zip/InflaterOutputStream;

    .line 11
    .line 12
    invoke-direct {v5, v4}, Ljava/util/zip/InflaterOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 13
    .line 14
    .line 15
    :try_start_2
    invoke-virtual {v5, p1}, Ljava/io/OutputStream;->write([B)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v5}, Ljava/util/zip/InflaterOutputStream;->flush()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 22
    .line 23
    .line 24
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 25
    new-array v2, v2, [Ljava/io/Closeable;

    .line 26
    .line 27
    aput-object v4, v2, v1

    .line 28
    .line 29
    aput-object v5, v2, v0

    .line 30
    .line 31
    invoke-static {v2}, LR9/f;->s([Ljava/io/Closeable;)V

    .line 32
    .line 33
    .line 34
    return-object p1

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    :goto_0
    move-object v3, v4

    .line 37
    goto :goto_1

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    move-object v5, v3

    .line 40
    goto :goto_0

    .line 41
    :catchall_2
    move-exception p1

    .line 42
    move-object v5, v3

    .line 43
    :goto_1
    new-array v2, v2, [Ljava/io/Closeable;

    .line 44
    .line 45
    aput-object v3, v2, v1

    .line 46
    .line 47
    aput-object v5, v2, v0

    .line 48
    .line 49
    invoke-static {v2}, LR9/f;->s([Ljava/io/Closeable;)V

    .line 50
    .line 51
    .line 52
    throw p1
.end method

.method public getAlgorithmName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "DEF"

    .line 2
    .line 3
    return-object v0
.end method
