.class public LA3/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Lcom/fasterxml/jackson/core/e;

.field public final c:Z

.field public final d:LF3/a;

.field public e:[B

.field public f:[B

.field public g:[B

.field public h:[C

.field public i:[C

.field public j:[C


# direct methods
.method public constructor <init>(LF3/a;Ljava/lang/Object;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA3/d;->d:LF3/a;

    .line 5
    .line 6
    iput-object p2, p0, LA3/d;->a:Ljava/lang/Object;

    .line 7
    .line 8
    iput-boolean p3, p0, LA3/d;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    const-string v0, "Trying to call same allocXxx() method second time"

    .line 7
    .line 8
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw p1
.end method

.method public final b([B[B)V
    .locals 0

    .line 1
    if-eq p1, p2, :cond_1

    .line 2
    .line 3
    array-length p1, p1

    .line 4
    array-length p2, p2

    .line 5
    if-lt p1, p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, LA3/d;->z()Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    throw p1

    .line 13
    :cond_1
    :goto_0
    return-void
.end method

.method public final c([C[C)V
    .locals 0

    .line 1
    if-eq p1, p2, :cond_1

    .line 2
    .line 3
    array-length p1, p1

    .line 4
    array-length p2, p2

    .line 5
    if-lt p1, p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, LA3/d;->z()Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    throw p1

    .line 13
    :cond_1
    :goto_0
    return-void
.end method

.method public d()[B
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->g:[B

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    invoke-virtual {v0, v1}, LF3/a;->a(I)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/d;->g:[B

    .line 14
    .line 15
    return-object v0
.end method

.method public e(I)[B
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->g:[B

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    invoke-virtual {v0, v1, p1}, LF3/a;->b(II)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LA3/d;->g:[B

    .line 14
    .line 15
    return-object p1
.end method

.method public f()[C
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->i:[C

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, LF3/a;->c(I)[C

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/d;->i:[C

    .line 14
    .line 15
    return-object v0
.end method

.method public g(I)[C
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->j:[C

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    invoke-virtual {v0, v1, p1}, LF3/a;->d(II)[C

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LA3/d;->j:[C

    .line 14
    .line 15
    return-object p1
.end method

.method public h()[B
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->e:[B

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, LF3/a;->a(I)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/d;->e:[B

    .line 14
    .line 15
    return-object v0
.end method

.method public i(I)[B
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->e:[B

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1, p1}, LF3/a;->b(II)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LA3/d;->e:[B

    .line 14
    .line 15
    return-object p1
.end method

.method public j()[C
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->h:[C

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, LF3/a;->c(I)[C

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/d;->h:[C

    .line 14
    .line 15
    return-object v0
.end method

.method public k(I)[C
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->h:[C

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1, p1}, LF3/a;->d(II)[C

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LA3/d;->h:[C

    .line 14
    .line 15
    return-object p1
.end method

.method public l()[B
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->f:[B

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, LF3/a;->a(I)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/d;->f:[B

    .line 14
    .line 15
    return-object v0
.end method

.method public m(I)[B
    .locals 2

    .line 1
    iget-object v0, p0, LA3/d;->f:[B

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LA3/d;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1, p1}, LF3/a;->b(II)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LA3/d;->f:[B

    .line 14
    .line 15
    return-object p1
.end method

.method public n()LF3/n;
    .locals 2

    .line 1
    new-instance v0, LF3/n;

    .line 2
    .line 3
    iget-object v1, p0, LA3/d;->d:LF3/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LF3/n;-><init>(LF3/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public o()Lcom/fasterxml/jackson/core/e;
    .locals 1

    .line 1
    iget-object v0, p0, LA3/d;->b:Lcom/fasterxml/jackson/core/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LA3/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LA3/d;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public r([B)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LA3/d;->g:[B

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LA3/d;->b([B[B)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LA3/d;->g:[B

    .line 10
    .line 11
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-virtual {v0, v1, p1}, LF3/a;->i(I[B)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public s([C)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LA3/d;->i:[C

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LA3/d;->c([C[C)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LA3/d;->i:[C

    .line 10
    .line 11
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1, p1}, LF3/a;->j(I[C)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public t([C)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LA3/d;->j:[C

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LA3/d;->c([C[C)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LA3/d;->j:[C

    .line 10
    .line 11
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-virtual {v0, v1, p1}, LF3/a;->j(I[C)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public u([B)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LA3/d;->e:[B

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LA3/d;->b([B[B)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LA3/d;->e:[B

    .line 10
    .line 11
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1, p1}, LF3/a;->i(I[B)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public v([C)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LA3/d;->h:[C

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LA3/d;->c([C[C)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LA3/d;->h:[C

    .line 10
    .line 11
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1, p1}, LF3/a;->j(I[C)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public w([B)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LA3/d;->f:[B

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LA3/d;->b([B[B)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LA3/d;->f:[B

    .line 10
    .line 11
    iget-object v0, p0, LA3/d;->d:LF3/a;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1, p1}, LF3/a;->i(I[B)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public x(Lcom/fasterxml/jackson/core/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA3/d;->b:Lcom/fasterxml/jackson/core/e;

    .line 2
    .line 3
    return-void
.end method

.method public y(Lcom/fasterxml/jackson/core/e;)LA3/d;
    .locals 0

    .line 1
    iput-object p1, p0, LA3/d;->b:Lcom/fasterxml/jackson/core/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z()Ljava/lang/IllegalArgumentException;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    const-string v1, "Trying to release buffer smaller than original"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
