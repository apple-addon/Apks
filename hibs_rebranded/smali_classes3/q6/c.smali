.class public Lq6/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:D

.field public b:D


# direct methods
.method public constructor <init>(DD)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lq6/c;->a:D

    .line 5
    .line 6
    iput-wide p3, p0, Lq6/c;->b:D

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(D)Lq6/c;
    .locals 4

    .line 1
    iget-wide v0, p0, Lq6/c;->a:D

    .line 2
    .line 3
    add-double/2addr v0, p1

    .line 4
    new-instance p1, Lq6/c;

    .line 5
    .line 6
    iget-wide v2, p0, Lq6/c;->b:D

    .line 7
    .line 8
    invoke-direct {p1, v0, v1, v2, v3}, Lq6/c;-><init>(DD)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method

.method public b(Lq6/c;)Lq6/c;
    .locals 6

    .line 1
    invoke-virtual {p1}, Lq6/c;->e()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p1}, Lq6/c;->d()D

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    iget-wide v4, p0, Lq6/c;->a:D

    .line 10
    .line 11
    add-double/2addr v4, v0

    .line 12
    iget-wide v0, p0, Lq6/c;->b:D

    .line 13
    .line 14
    add-double/2addr v0, v2

    .line 15
    new-instance p1, Lq6/c;

    .line 16
    .line 17
    invoke-direct {p1, v4, v5, v0, v1}, Lq6/c;-><init>(DD)V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method

.method public c(Lq6/c;)Lq6/c;
    .locals 14

    .line 1
    invoke-virtual {p1}, Lq6/c;->e()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p1}, Lq6/c;->d()D

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    iget-wide v4, p0, Lq6/c;->a:D

    .line 10
    .line 11
    mul-double v6, v4, v0

    .line 12
    .line 13
    iget-wide v8, p0, Lq6/c;->b:D

    .line 14
    .line 15
    mul-double v10, v8, v2

    .line 16
    .line 17
    add-double/2addr v6, v10

    .line 18
    mul-double v10, v0, v0

    .line 19
    .line 20
    mul-double v12, v2, v2

    .line 21
    .line 22
    add-double/2addr v10, v12

    .line 23
    div-double/2addr v6, v10

    .line 24
    mul-double v8, v8, v0

    .line 25
    .line 26
    mul-double v4, v4, v2

    .line 27
    .line 28
    sub-double/2addr v8, v4

    .line 29
    div-double/2addr v8, v10

    .line 30
    new-instance p1, Lq6/c;

    .line 31
    .line 32
    invoke-direct {p1, v6, v7, v8, v9}, Lq6/c;-><init>(DD)V

    .line 33
    .line 34
    .line 35
    return-object p1
.end method

.method public d()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lq6/c;->b:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public e()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lq6/c;->a:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public f(D)Lq6/c;
    .locals 4

    .line 1
    iget-wide v0, p0, Lq6/c;->a:D

    .line 2
    .line 3
    mul-double v0, v0, p1

    .line 4
    .line 5
    iget-wide v2, p0, Lq6/c;->b:D

    .line 6
    .line 7
    mul-double v2, v2, p1

    .line 8
    .line 9
    new-instance p1, Lq6/c;

    .line 10
    .line 11
    invoke-direct {p1, v0, v1, v2, v3}, Lq6/c;-><init>(DD)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public g(Lq6/c;)Lq6/c;
    .locals 12

    .line 1
    invoke-virtual {p1}, Lq6/c;->e()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p1}, Lq6/c;->d()D

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    iget-wide v4, p0, Lq6/c;->a:D

    .line 10
    .line 11
    mul-double v6, v4, v0

    .line 12
    .line 13
    iget-wide v8, p0, Lq6/c;->b:D

    .line 14
    .line 15
    mul-double v10, v8, v2

    .line 16
    .line 17
    sub-double/2addr v6, v10

    .line 18
    mul-double v8, v8, v0

    .line 19
    .line 20
    mul-double v4, v4, v2

    .line 21
    .line 22
    add-double/2addr v8, v4

    .line 23
    new-instance p1, Lq6/c;

    .line 24
    .line 25
    invoke-direct {p1, v6, v7, v8, v9}, Lq6/c;-><init>(DD)V

    .line 26
    .line 27
    .line 28
    return-object p1
.end method

.method public h(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lq6/c;->b:D

    .line 2
    .line 3
    return-void
.end method

.method public i(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lq6/c;->a:D

    .line 2
    .line 3
    return-void
.end method

.method public j(Lq6/c;)Lq6/c;
    .locals 6

    .line 1
    invoke-virtual {p1}, Lq6/c;->e()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p1}, Lq6/c;->d()D

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    iget-wide v4, p0, Lq6/c;->a:D

    .line 10
    .line 11
    sub-double/2addr v4, v0

    .line 12
    iget-wide v0, p0, Lq6/c;->b:D

    .line 13
    .line 14
    sub-double/2addr v0, v2

    .line 15
    new-instance p1, Lq6/c;

    .line 16
    .line 17
    invoke-direct {p1, v4, v5, v0, v1}, Lq6/c;-><init>(DD)V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method
