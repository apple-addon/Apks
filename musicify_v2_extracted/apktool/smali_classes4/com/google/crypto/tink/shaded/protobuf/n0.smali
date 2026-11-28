.class public final Lcom/google/crypto/tink/shaded/protobuf/n0;
.super Lcom/google/crypto/tink/shaded/protobuf/l0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/crypto/tink/shaded/protobuf/l0<",
        "Lcom/google/crypto/tink/shaded/protobuf/m0;",
        "Lcom/google/crypto/tink/shaded/protobuf/m0;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(IILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p3, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    shl-int/lit8 p0, p1, 0x3

    .line 4
    .line 5
    or-int/lit8 p0, p0, 0x5

    .line 6
    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p3, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m0;->b(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final b(IJLjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p4, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    shl-int/lit8 p0, p1, 0x3

    .line 4
    .line 5
    or-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p4, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m0;->b(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final c(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    check-cast p3, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    shl-int/lit8 p0, p2, 0x3

    .line 6
    .line 7
    or-int/lit8 p0, p0, 0x3

    .line 8
    .line 9
    invoke-virtual {p1, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/m0;->b(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final d(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/h;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    shl-int/lit8 p0, p2, 0x3

    .line 4
    .line 5
    or-int/lit8 p0, p0, 0x2

    .line 6
    .line 7
    invoke-virtual {p1, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/m0;->b(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final e(IJLjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p4, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    shl-int/lit8 p0, p1, 0x3

    .line 4
    .line 5
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p4, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/m0;->b(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final f(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;
    .locals 1

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/m0;->f:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    new-instance p0, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p0, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 15
    .line 16
    :cond_0
    return-object p0
.end method

.method public final g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    return-object p0
.end method

.method public final h(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/m0;->a()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final i(Ljava/lang/Object;)I
    .locals 6

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    iget p0, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->d:I

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p0, v0, :cond_0

    .line 7
    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    move v0, p0

    .line 11
    :goto_0
    iget v1, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->a:I

    .line 12
    .line 13
    if-ge p0, v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->b:[I

    .line 16
    .line 17
    aget v1, v1, p0

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    ushr-int/2addr v1, v2

    .line 21
    iget-object v3, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->c:[Ljava/lang/Object;

    .line 22
    .line 23
    aget-object v3, v3, p0

    .line 24
    .line 25
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x2

    .line 33
    mul-int/2addr v4, v5

    .line 34
    invoke-static {v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/k;->r1(II)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    add-int/2addr v1, v4

    .line 39
    invoke-static {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/k;->h1(ILcom/google/crypto/tink/shaded/protobuf/h;)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    add-int/2addr v2, v1

    .line 44
    add-int/2addr v0, v2

    .line 45
    add-int/lit8 p0, p0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iput v0, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->d:I

    .line 49
    .line 50
    return v0
.end method

.method public final j(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m0;->e:Z

    .line 7
    .line 8
    return-void
.end method

.method public final k(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;
    .locals 5

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/m0;->f:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 6
    .line 7
    invoke-virtual {p2, p0}, Lcom/google/crypto/tink/shaded/protobuf/m0;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    iget p0, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->a:I

    .line 15
    .line 16
    iget v0, p2, Lcom/google/crypto/tink/shaded/protobuf/m0;->a:I

    .line 17
    .line 18
    add-int/2addr p0, v0

    .line 19
    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->b:[I

    .line 20
    .line 21
    invoke-static {v0, p0}, Ljava/util/Arrays;->copyOf([II)[I

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p2, Lcom/google/crypto/tink/shaded/protobuf/m0;->b:[I

    .line 26
    .line 27
    iget v2, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->a:I

    .line 28
    .line 29
    iget v3, p2, Lcom/google/crypto/tink/shaded/protobuf/m0;->a:I

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-static {v1, v4, v0, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->c:[Ljava/lang/Object;

    .line 36
    .line 37
    invoke-static {v1, p0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v2, p2, Lcom/google/crypto/tink/shaded/protobuf/m0;->c:[Ljava/lang/Object;

    .line 42
    .line 43
    iget p1, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->a:I

    .line 44
    .line 45
    iget p2, p2, Lcom/google/crypto/tink/shaded/protobuf/m0;->a:I

    .line 46
    .line 47
    invoke-static {v2, v4, v1, p1, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 48
    .line 49
    .line 50
    new-instance p1, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 51
    .line 52
    const/4 p2, 0x1

    .line 53
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/m0;-><init>(I[I[Ljava/lang/Object;Z)V

    .line 54
    .line 55
    .line 56
    return-object p1
.end method

.method public final m()Lcom/google/crypto/tink/shaded/protobuf/m0;
    .locals 0

    .line 1
    new-instance p0, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/m0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final n(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 4
    .line 5
    iput-object p2, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 6
    .line 7
    return-void
.end method

.method public final o(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    iput-object p2, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    return-void
.end method

.method public final p(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    iput-boolean p0, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->e:Z

    .line 5
    .line 6
    return-object p1
.end method

.method public final q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/t0$a;->ASCENDING:Lcom/google/crypto/tink/shaded/protobuf/t0$a;

    .line 12
    .line 13
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/t0$a;->DESCENDING:Lcom/google/crypto/tink/shaded/protobuf/t0$a;

    .line 14
    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    iget p0, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->a:I

    .line 18
    .line 19
    add-int/lit8 p0, p0, -0x1

    .line 20
    .line 21
    :goto_0
    if-ltz p0, :cond_1

    .line 22
    .line 23
    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->b:[I

    .line 24
    .line 25
    aget v0, v0, p0

    .line 26
    .line 27
    ushr-int/lit8 v0, v0, 0x3

    .line 28
    .line 29
    iget-object v1, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->c:[Ljava/lang/Object;

    .line 30
    .line 31
    aget-object v1, v1, p0

    .line 32
    .line 33
    invoke-virtual {p2, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/l;->l(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 p0, p0, -0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 p0, 0x0

    .line 40
    :goto_1
    iget v0, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->a:I

    .line 41
    .line 42
    if-ge p0, v0, :cond_1

    .line 43
    .line 44
    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->b:[I

    .line 45
    .line 46
    aget v0, v0, p0

    .line 47
    .line 48
    ushr-int/lit8 v0, v0, 0x3

    .line 49
    .line 50
    iget-object v1, p1, Lcom/google/crypto/tink/shaded/protobuf/m0;->c:[Ljava/lang/Object;

    .line 51
    .line 52
    aget-object v1, v1, p0

    .line 53
    .line 54
    invoke-virtual {p2, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/l;->l(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    add-int/lit8 p0, p0, 0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    return-void
.end method

.method public final r(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/m0;->c(Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
