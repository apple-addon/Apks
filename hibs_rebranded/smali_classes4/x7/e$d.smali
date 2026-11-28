.class public Lx7/e$d;
.super Lr7/P;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public h:Lx7/e$h;

.field public i:Lr7/G;

.field public j:Z

.field public k:LD7/a;

.field public l:Z

.field public m:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lx7/e$h;J)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lr7/P;-><init>()V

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
    iput-object v0, p0, Lx7/e$d;->i:Lr7/G;

    .line 10
    .line 11
    new-instance v0, LD7/a;

    .line 12
    .line 13
    invoke-direct {v0}, LD7/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lx7/e$d;->k:LD7/a;

    .line 17
    .line 18
    new-instance v0, Lx7/e$d$a;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lx7/e$d$a;-><init>(Lx7/e$d;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lx7/e$d;->m:Ljava/lang/Runnable;

    .line 24
    .line 25
    iput-object p1, p0, Lx7/e$d;->h:Lx7/e$h;

    .line 26
    .line 27
    iget-object p1, p0, Lx7/e$d;->k:LD7/a;

    .line 28
    .line 29
    long-to-int p3, p2

    .line 30
    invoke-virtual {p1, p3}, LD7/a;->e(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public N(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lx7/e$d;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lx7/e$d;->h:Lx7/e$h;

    .line 7
    .line 8
    invoke-virtual {v0}, Lx7/e$h;->a()Ljava/io/FileInputStream;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    new-array v1, v1, [Ljava/io/Closeable;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object v0, v1, v2

    .line 17
    .line 18
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 19
    .line 20
    .line 21
    invoke-super {p0, p1}, Lr7/J;->N(Ljava/lang/Exception;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public O()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lr7/P;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lx7/e$d;->m:Ljava/lang/Runnable;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public P()V
    .locals 6

    .line 1
    iget-object v0, p0, Lx7/e$d;->i:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lx7/e$d;->i:Lr7/G;

    .line 10
    .line 11
    invoke-super {p0, p0, v0}, Lr7/P;->w(Lr7/I;Lr7/G;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lx7/e$d;->i:Lr7/G;

    .line 15
    .line 16
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-lez v0, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    const/4 v0, 0x1

    .line 24
    :try_start_0
    iget-object v1, p0, Lx7/e$d;->k:LD7/a;

    .line 25
    .line 26
    invoke-virtual {v1}, LD7/a;->a()Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Lx7/e$d;->h:Lx7/e$h;

    .line 31
    .line 32
    invoke-virtual {v2}, Lx7/e$h;->a()Ljava/io/FileInputStream;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    invoke-virtual {v2, v3, v4, v5}, Ljava/io/FileInputStream;->read([BII)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const/4 v3, -0x1

    .line 53
    if-ne v2, v3, :cond_1

    .line 54
    .line 55
    invoke-static {v1}, Lr7/G;->M(Ljava/nio/ByteBuffer;)V

    .line 56
    .line 57
    .line 58
    iput-boolean v0, p0, Lx7/e$d;->l:Z

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    invoke-virtual {p0, v1}, Lx7/e$d;->N(Ljava/lang/Exception;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :catch_0
    move-exception v1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iget-object v3, p0, Lx7/e$d;->k:LD7/a;

    .line 68
    .line 69
    int-to-long v4, v2

    .line 70
    invoke-virtual {v3, v4, v5}, LD7/a;->g(J)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, Lx7/e$d;->i:Lr7/G;

    .line 77
    .line 78
    invoke-virtual {v2, v1}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lx7/e$d;->i:Lr7/G;

    .line 82
    .line 83
    invoke-super {p0, p0, v0}, Lr7/P;->w(Lr7/I;Lr7/G;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lx7/e$d;->i:Lr7/G;

    .line 87
    .line 88
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-lez v0, :cond_2

    .line 93
    .line 94
    return-void

    .line 95
    :cond_2
    invoke-virtual {p0}, Lr7/P;->getServer()Lr7/y;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-object v1, p0, Lx7/e$d;->m:Ljava/lang/Runnable;

    .line 100
    .line 101
    const-wide/16 v2, 0xa

    .line 102
    .line 103
    invoke-virtual {v0, v1, v2, v3}, Lr7/y;->e0(Ljava/lang/Runnable;J)Lu7/a;

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :goto_0
    iput-boolean v0, p0, Lx7/e$d;->l:Z

    .line 108
    .line 109
    invoke-virtual {p0, v1}, Lx7/e$d;->N(Ljava/lang/Exception;)V

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public close()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lr7/P;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lr7/P;->getServer()Lr7/y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lx7/e$d$b;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lx7/e$d$b;-><init>(Lx7/e$d;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Lx7/e$d;->i:Lr7/G;

    .line 29
    .line 30
    invoke-virtual {v0}, Lr7/G;->O()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lx7/e$d;->h:Lx7/e$h;

    .line 34
    .line 35
    invoke-virtual {v0}, Lx7/e$h;->a()Ljava/io/FileInputStream;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v1, 0x1

    .line 40
    new-array v1, v1, [Ljava/io/Closeable;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    aput-object v0, v1, v2

    .line 44
    .line 45
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 46
    .line 47
    .line 48
    invoke-super {p0}, Lr7/P;->close()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public isPaused()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/e$d;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public resume()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lx7/e$d;->j:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lx7/e$d;->O()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
