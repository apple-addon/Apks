.class public Lr7/c0;
.super Lr7/Q;
.source "SourceFile"


# instance fields
.field public g:Ljava/io/ByteArrayOutputStream;

.field public h:Ljava/util/zip/ZipOutputStream;


# direct methods
.method public constructor <init>(Lr7/L;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lr7/Q;-><init>(Lr7/L;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/io/ByteArrayOutputStream;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lr7/c0;->g:Ljava/io/ByteArrayOutputStream;

    .line 10
    .line 11
    new-instance p1, Ljava/util/zip/ZipOutputStream;

    .line 12
    .line 13
    iget-object v0, p0, Lr7/c0;->g:Ljava/io/ByteArrayOutputStream;

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/util/zip/ZipOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lr7/c0;->h:Ljava/util/zip/ZipOutputStream;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public end()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lr7/c0;->h:Ljava/util/zip/ZipOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/zip/ZipOutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    const v0, 0x7fffffff

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lr7/E;->q(I)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lr7/G;

    .line 13
    .line 14
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lr7/E;->write(Lr7/G;)V

    .line 18
    .line 19
    .line 20
    invoke-super {p0}, Lr7/E;->end()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception v0

    .line 25
    invoke-virtual {p0, v0}, Lr7/c0;->v(Ljava/lang/Exception;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public s(Lr7/G;)Lr7/G;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :goto_0
    :try_start_0
    invoke-virtual {p1}, Lr7/G;->T()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lr7/G;->Q()Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lr7/c0;->h:Ljava/util/zip/ZipOutputStream;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lr7/G;->X(Ljava/io/OutputStream;Ljava/nio/ByteBuffer;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lr7/G;->M(Ljava/nio/ByteBuffer;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_2

    .line 24
    :catch_0
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance v0, Lr7/G;

    .line 27
    .line 28
    iget-object v1, p0, Lr7/c0;->g:Ljava/io/ByteArrayOutputStream;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1}, Lr7/G;-><init>([B)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lr7/c0;->g:Ljava/io/ByteArrayOutputStream;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->reset()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-object v0

    .line 48
    :goto_1
    :try_start_1
    invoke-virtual {p0, v0}, Lr7/c0;->v(Ljava/lang/Exception;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    .line 50
    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 54
    .line 55
    .line 56
    :cond_2
    const/4 p1, 0x0

    .line 57
    return-object p1

    .line 58
    :goto_2
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 61
    .line 62
    .line 63
    :cond_3
    throw v0
.end method

.method public t()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr7/c0;->h:Ljava/util/zip/ZipOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/zip/ZipOutputStream;->closeEntry()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public u(Ljava/util/zip/ZipEntry;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr7/c0;->h:Ljava/util/zip/ZipOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/zip/ZipOutputStream;->putNextEntry(Ljava/util/zip/ZipEntry;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr7/E;->getClosedCallback()Ls7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
