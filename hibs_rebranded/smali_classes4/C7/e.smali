.class public LC7/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/L;


# instance fields
.field public a:Lr7/y;

.field public b:Ljava/io/OutputStream;

.field public c:Ls7/j;

.field public d:Z

.field public e:Ljava/lang/Exception;

.field public f:Ls7/a;

.field public g:Ls7/j;


# direct methods
.method public constructor <init>(Lr7/y;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LC7/e;-><init>(Lr7/y;Ljava/io/OutputStream;)V

    return-void
.end method

.method public constructor <init>(Lr7/y;Ljava/io/OutputStream;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LC7/e;->a:Lr7/y;

    .line 5
    invoke-virtual {p0, p2}, LC7/e;->f(Ljava/io/OutputStream;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/io/OutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC7/e;->b:Ljava/io/OutputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LC7/e;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LC7/e;->d:Z

    .line 8
    .line 9
    iput-object p1, p0, LC7/e;->e:Ljava/lang/Exception;

    .line 10
    .line 11
    iget-object v0, p0, LC7/e;->f:Ls7/a;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public end()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LC7/e;->b:Ljava/io/OutputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, LC7/e;->e(Ljava/lang/Exception;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_2

    .line 16
    :goto_1
    invoke-virtual {p0, v0}, LC7/e;->e(Ljava/lang/Exception;)V

    .line 17
    .line 18
    .line 19
    :goto_2
    return-void
.end method

.method public f(Ljava/io/OutputStream;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC7/e;->b:Ljava/io/OutputStream;

    .line 2
    .line 3
    return-void
.end method

.method public getClosedCallback()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, LC7/e;->f:Ls7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, LC7/e;->a:Lr7/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWriteableCallback()Ls7/j;
    .locals 1

    .line 1
    iget-object v0, p0, LC7/e;->c:Ls7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ls7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC7/e;->g:Ls7/j;

    .line 2
    .line 3
    return-void
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LC7/e;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public setClosedCallback(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC7/e;->f:Ls7/a;

    .line 2
    .line 3
    return-void
.end method

.method public setWriteableCallback(Ls7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC7/e;->c:Ls7/j;

    .line 2
    .line 3
    return-void
.end method

.method public write(Lr7/G;)V
    .locals 5

    .line 1
    :goto_0
    :try_start_0
    invoke-virtual {p1}, Lr7/G;->T()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lr7/G;->Q()Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, LC7/e;->d()Ljava/io/OutputStream;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    add-int/2addr v3, v4

    .line 28
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-virtual {v1, v2, v3, v4}, Ljava/io/OutputStream;->write([BII)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Lr7/G;->M(Ljava/nio/ByteBuffer;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_4

    .line 41
    :catch_0
    move-exception v0

    .line 42
    goto :goto_2

    .line 43
    :cond_0
    :goto_1
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :goto_2
    :try_start_1
    invoke-virtual {p0, v0}, LC7/e;->e(Ljava/lang/Exception;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :goto_3
    return-void

    .line 52
    :goto_4
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 53
    .line 54
    .line 55
    throw v0
.end method
