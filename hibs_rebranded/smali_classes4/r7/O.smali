.class public Lr7/O;
.super Lr7/J;
.source "SourceFile"


# instance fields
.field public d:Lr7/y;

.field public e:Ljava/io/File;

.field public f:Ls7/d;

.field public g:Z

.field public h:Lr7/G;

.field public i:Ljava/nio/channels/FileChannel;

.field public j:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lr7/y;Ljava/io/File;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lr7/J;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lr7/G;

    .line 5
    .line 6
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr7/O;->h:Lr7/G;

    .line 10
    .line 11
    new-instance v0, Lr7/O$a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lr7/O$a;-><init>(Lr7/O;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lr7/O;->j:Ljava/lang/Runnable;

    .line 17
    .line 18
    iput-object p1, p0, Lr7/O;->d:Lr7/y;

    .line 19
    .line 20
    iput-object p2, p0, Lr7/O;->e:Ljava/io/File;

    .line 21
    .line 22
    invoke-virtual {p1}, Lr7/y;->G()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    xor-int/lit8 p1, p1, 0x1

    .line 27
    .line 28
    iput-boolean p1, p0, Lr7/O;->g:Z

    .line 29
    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Lr7/O;->O()V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method


# virtual methods
.method public K()Ls7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/O;->f:Ls7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public N(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lr7/O;->i:Ljava/nio/channels/FileChannel;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljava/io/Closeable;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v0, v1, v2

    .line 8
    .line 9
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 10
    .line 11
    .line 12
    invoke-super {p0, p1}, Lr7/J;->N(Ljava/lang/Exception;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/O;->d:Lr7/y;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/O;->j:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lr7/O;->i:Ljava/nio/channels/FileChannel;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    return-void
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/O;->d:Lr7/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public isChunked()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isPaused()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lr7/O;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public m(Ls7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/O;->f:Ls7/d;

    .line 2
    .line 3
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lr7/O;->g:Z

    .line 3
    .line 4
    return-void
.end method

.method public resume()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lr7/O;->g:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lr7/O;->O()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
