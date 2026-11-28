.class public final Lr7/b0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/b0;->g(Ljava/io/InputStream;JLr7/L;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public a:I

.field public b:Lr7/G;

.field public c:LD7/a;

.field public final synthetic d:Lr7/L;

.field public final synthetic e:Ljava/io/InputStream;

.field public final synthetic f:J

.field public final synthetic g:Ls7/a;


# direct methods
.method public constructor <init>(Lr7/L;Ljava/io/InputStream;JLs7/a;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lr7/b0$b;->d:Lr7/L;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/b0$b;->e:Ljava/io/InputStream;

    .line 4
    .line 5
    iput-wide p3, p0, Lr7/b0$b;->f:J

    .line 6
    .line 7
    iput-object p5, p0, Lr7/b0$b;->g:Ls7/a;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput p1, p0, Lr7/b0$b;->a:I

    .line 14
    .line 15
    new-instance p1, Lr7/G;

    .line 16
    .line 17
    invoke-direct {p1}, Lr7/G;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lr7/b0$b;->b:Lr7/G;

    .line 21
    .line 22
    new-instance p1, LD7/a;

    .line 23
    .line 24
    invoke-direct {p1}, LD7/a;-><init>()V

    .line 25
    .line 26
    .line 27
    const-wide/32 v0, 0x100000

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v1, p3, p4}, Ljava/lang/Math;->min(JJ)J

    .line 31
    .line 32
    .line 33
    move-result-wide p2

    .line 34
    long-to-int p3, p2

    .line 35
    invoke-virtual {p1, p3}, LD7/a;->f(I)LD7/a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lr7/b0$b;->c:LD7/a;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public a()V
    .locals 8

    .line 1
    :cond_0
    :try_start_0
    iget-object v0, p0, Lr7/b0$b;->b:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/G;->w()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, Lr7/b0$b;->c:LD7/a;

    .line 10
    .line 11
    invoke-virtual {v0}, LD7/a;->a()Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-wide v1, p0, Lr7/b0$b;->f:J

    .line 16
    .line 17
    iget v3, p0, Lr7/b0$b;->a:I

    .line 18
    .line 19
    int-to-long v3, v3

    .line 20
    sub-long/2addr v1, v3

    .line 21
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    int-to-long v3, v3

    .line 26
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    iget-object v3, p0, Lr7/b0$b;->e:Ljava/io/InputStream;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    long-to-int v2, v1

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {v3, v4, v1, v2}, Ljava/io/InputStream;->read([BII)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    const/4 v3, -0x1

    .line 43
    if-eq v2, v3, :cond_2

    .line 44
    .line 45
    iget v3, p0, Lr7/b0$b;->a:I

    .line 46
    .line 47
    int-to-long v3, v3

    .line 48
    iget-wide v5, p0, Lr7/b0$b;->f:J

    .line 49
    .line 50
    cmp-long v7, v3, v5

    .line 51
    .line 52
    if-nez v7, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object v3, p0, Lr7/b0$b;->c:LD7/a;

    .line 56
    .line 57
    int-to-long v4, v2

    .line 58
    invoke-virtual {v3, v4, v5}, LD7/a;->g(J)V

    .line 59
    .line 60
    .line 61
    iget v3, p0, Lr7/b0$b;->a:I

    .line 62
    .line 63
    add-int/2addr v3, v2

    .line 64
    iput v3, p0, Lr7/b0$b;->a:I

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 70
    .line 71
    .line 72
    iget-object v1, p0, Lr7/b0$b;->b:Lr7/G;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catch_0
    move-exception v0

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lr7/b0$b;->b()V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lr7/b0$b;->g:Ls7/a;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-interface {v0, v1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    :goto_1
    iget-object v0, p0, Lr7/b0$b;->d:Lr7/L;

    .line 91
    .line 92
    iget-object v1, p0, Lr7/b0$b;->b:Lr7/G;

    .line 93
    .line 94
    invoke-interface {v0, v1}, Lr7/L;->write(Lr7/G;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lr7/b0$b;->b:Lr7/G;

    .line 98
    .line 99
    invoke-virtual {v0}, Lr7/G;->w()Z

    .line 100
    .line 101
    .line 102
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    if-eqz v0, :cond_0

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :goto_2
    invoke-virtual {p0}, Lr7/b0$b;->b()V

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, Lr7/b0$b;->g:Ls7/a;

    .line 110
    .line 111
    invoke-interface {v1, v0}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 112
    .line 113
    .line 114
    :goto_3
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lr7/b0$b;->d:Lr7/L;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lr7/b0$b;->d:Lr7/L;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lr7/b0$b;->b:Lr7/G;

    .line 13
    .line 14
    invoke-virtual {v0}, Lr7/G;->O()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lr7/b0$b;->e:Ljava/io/InputStream;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    new-array v1, v1, [Ljava/io/Closeable;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    aput-object v0, v1, v2

    .line 24
    .line 25
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
