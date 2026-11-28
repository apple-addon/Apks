.class public final LZ3/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/lang/String;

.field public d:I

.field public e:I

.field public f:LZ3/p;

.field public g:LZ3/M;


# direct methods
.method public constructor <init>(IILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LZ3/H;->a:I

    .line 5
    .line 6
    iput p2, p0, LZ3/H;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LZ3/H;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 3

    .line 1
    iput-object p1, p0, LZ3/H;->f:LZ3/p;

    .line 2
    .line 3
    const/16 v0, 0x400

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-interface {p1, v0, v1}, LZ3/p;->track(II)LZ3/M;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LZ3/H;->g:LZ3/M;

    .line 11
    .line 12
    new-instance v0, Lz3/r$a;

    .line 13
    .line 14
    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LZ3/H;->c:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {v1}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iput-object v2, v0, Lz3/r$a;->m:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v1}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, v0, Lz3/r$a;->n:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v0, p1}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LZ3/H;->f:LZ3/p;

    .line 35
    .line 36
    invoke-interface {p1}, LZ3/p;->endTracks()V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LZ3/H;->f:LZ3/p;

    .line 40
    .line 41
    new-instance v0, LZ3/I;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1, v0}, LZ3/p;->b(LZ3/F;)V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    iput p1, p0, LZ3/H;->e:I

    .line 51
    .line 52
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 5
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
    iget v2, p0, LZ3/H;->b:I

    .line 4
    .line 5
    iget p0, p0, LZ3/H;->a:I

    .line 6
    .line 7
    const/4 v3, -0x1

    .line 8
    if-eq p0, v3, :cond_0

    .line 9
    .line 10
    if-eq v2, v3, :cond_0

    .line 11
    .line 12
    move v3, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v3, v1

    .line 15
    :goto_0
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 16
    .line 17
    .line 18
    new-instance v3, LC3/K;

    .line 19
    .line 20
    invoke-direct {v3, v2}, LC3/K;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iget-object v4, v3, LC3/K;->a:[B

    .line 24
    .line 25
    check-cast p1, LZ3/j;

    .line 26
    .line 27
    invoke-virtual {p1, v4, v1, v2, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3}, LC3/K;->H()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-ne p1, p0, :cond_1

    .line 35
    .line 36
    return v0

    .line 37
    :cond_1
    return v1
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget p2, p0, LZ3/H;->e:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    const/4 v1, 0x2

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq p2, v2, :cond_1

    .line 7
    .line 8
    if-ne p2, v1, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 14
    .line 15
    .line 16
    throw p0

    .line 17
    :cond_1
    iget-object p2, p0, LZ3/H;->g:LZ3/M;

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    const/16 v3, 0x400

    .line 23
    .line 24
    invoke-interface {p2, p1, v3, v2}, LZ3/M;->a(Lz3/m;IZ)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const/4 p2, 0x0

    .line 29
    if-ne p1, v0, :cond_2

    .line 30
    .line 31
    iput v1, p0, LZ3/H;->e:I

    .line 32
    .line 33
    iget-object v2, p0, LZ3/H;->g:LZ3/M;

    .line 34
    .line 35
    iget v6, p0, LZ3/H;->d:I

    .line 36
    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    const-wide/16 v3, 0x0

    .line 40
    .line 41
    const/4 v5, 0x1

    .line 42
    invoke-interface/range {v2 .. v8}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 43
    .line 44
    .line 45
    iput p2, p0, LZ3/H;->d:I

    .line 46
    .line 47
    return p2

    .line 48
    :cond_2
    iget v0, p0, LZ3/H;->d:I

    .line 49
    .line 50
    add-int/2addr v0, p1

    .line 51
    iput v0, p0, LZ3/H;->d:I

    .line 52
    .line 53
    return p2
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 0

    .line 1
    const-wide/16 p3, 0x0

    .line 2
    .line 3
    cmp-long p1, p1, p3

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget p1, p0, LZ3/H;->e:I

    .line 9
    .line 10
    if-ne p1, p2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void

    .line 14
    :cond_1
    :goto_0
    iput p2, p0, LZ3/H;->e:I

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput p1, p0, LZ3/H;->d:I

    .line 18
    .line 19
    return-void
.end method
