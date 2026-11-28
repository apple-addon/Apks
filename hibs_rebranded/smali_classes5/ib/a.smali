.class public Lib/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lib/a$a;
    }
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Lib/a$a;",
            ">;"
        }
    .end annotation
.end field

.field public c:[B

.field public d:I

.field public e:I

.field public f:I

.field public g:Lib/a;


# direct methods
.method public constructor <init>([BI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lib/a;->c:[B

    .line 5
    .line 6
    iput p2, p0, Lib/a;->e:I

    .line 7
    .line 8
    iput p2, p0, Lib/a;->d:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput p1, p0, Lib/a;->f:I

    .line 12
    .line 13
    iput-object p0, p0, Lib/a;->g:Lib/a;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 4

    .line 1
    iget v0, p0, Lib/a;->e:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lib/a;->e:I

    .line 5
    .line 6
    iget p1, p0, Lib/a;->d:I

    .line 7
    .line 8
    sub-int v1, v0, p1

    .line 9
    .line 10
    iget-object v2, p0, Lib/a;->g:Lib/a;

    .line 11
    .line 12
    iget v3, v2, Lib/a;->f:I

    .line 13
    .line 14
    if-le v1, v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, p1

    .line 17
    iput v0, v2, Lib/a;->f:I

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public b(I)I
    .locals 2

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    iget v0, p0, Lib/a;->e:I

    .line 4
    .line 5
    iget v1, p0, Lib/a;->d:I

    .line 6
    .line 7
    sub-int/2addr v0, v1

    .line 8
    add-int v1, v0, p1

    .line 9
    .line 10
    not-int p1, p1

    .line 11
    and-int/2addr p1, v1

    .line 12
    sub-int/2addr p1, v0

    .line 13
    invoke-virtual {p0, p1}, Lib/a;->a(I)V

    .line 14
    .line 15
    .line 16
    return p1
.end method

.method public c(IB)I
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lib/a;->b(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    move v0, p1

    .line 6
    :goto_0
    if-lez v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lib/a;->c:[B

    .line 9
    .line 10
    iget v2, p0, Lib/a;->e:I

    .line 11
    .line 12
    sub-int/2addr v2, v0

    .line 13
    aput-byte p2, v1, v2

    .line 14
    .line 15
    add-int/lit8 v0, v0, -0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return p1
.end method

.method public d()J
    .locals 3

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lib/a;->b(I)I

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lib/a;->c:[B

    .line 7
    .line 8
    iget v2, p0, Lib/a;->e:I

    .line 9
    .line 10
    invoke-static {v1, v2}, LNb/c;->l([BI)J

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    invoke-virtual {p0, v0}, Lib/a;->a(I)V

    .line 15
    .line 16
    .line 17
    return-wide v1
.end method

.method public e()I
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lib/a;->c:[B

    .line 6
    .line 7
    iget v2, p0, Lib/a;->e:I

    .line 8
    .line 9
    invoke-static {v1, v2}, LNb/c;->j([BI)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0, v0}, Lib/a;->a(I)V

    .line 14
    .line 15
    .line 16
    return v1
.end method

.method public f()I
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lib/a;->c:[B

    .line 6
    .line 7
    iget v2, p0, Lib/a;->e:I

    .line 8
    .line 9
    invoke-static {v1, v2}, LNb/c;->h([BI)S

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0, v0}, Lib/a;->a(I)V

    .line 14
    .line 15
    .line 16
    return v1
.end method

.method public g()I
    .locals 2

    .line 1
    iget-object v0, p0, Lib/a;->c:[B

    .line 2
    .line 3
    iget v1, p0, Lib/a;->e:I

    .line 4
    .line 5
    aget-byte v0, v0, v1

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0xff

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v1}, Lib/a;->a(I)V

    .line 11
    .line 12
    .line 13
    return v0
.end method

.method public h()Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget v0, p0, Lib/a;->e:I

    .line 6
    .line 7
    iget-object v1, p0, Lib/a;->c:[B

    .line 8
    .line 9
    invoke-static {v1, v0}, LNb/c;->j([BI)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/lit8 v0, v0, 0xc

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    add-int/lit8 v1, v1, -0x1

    .line 18
    .line 19
    mul-int/lit8 v1, v1, 0x2

    .line 20
    .line 21
    if-ltz v1, :cond_0

    .line 22
    .line 23
    const v2, 0xffff

    .line 24
    .line 25
    .line 26
    if-gt v1, v2, :cond_0

    .line 27
    .line 28
    iget-object v2, p0, Lib/a;->c:[B

    .line 29
    .line 30
    invoke-static {v2, v0, v1}, LNb/f;->d([BII)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    add-int/lit8 v1, v1, 0x2

    .line 35
    .line 36
    add-int/2addr v0, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance v0, Lib/b;

    .line 39
    .line 40
    const-string v1, "invalid array conformance"

    .line 41
    .line 42
    invoke-direct {v0, v1}, Lib/b;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_1
    const/4 v2, 0x0

    .line 47
    :goto_0
    iget v1, p0, Lib/a;->e:I

    .line 48
    .line 49
    sub-int/2addr v0, v1

    .line 50
    invoke-virtual {p0, v0}, Lib/a;->a(I)V

    .line 51
    .line 52
    .line 53
    return-object v2
.end method

.method public i(I)Lib/a;
    .locals 3

    .line 1
    new-instance v0, Lib/a;

    .line 2
    .line 3
    iget-object v1, p0, Lib/a;->c:[B

    .line 4
    .line 5
    iget v2, p0, Lib/a;->d:I

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lib/a;-><init>([BI)V

    .line 8
    .line 9
    .line 10
    iput p1, v0, Lib/a;->e:I

    .line 11
    .line 12
    iget-object p1, p0, Lib/a;->g:Lib/a;

    .line 13
    .line 14
    iput-object p1, v0, Lib/a;->g:Lib/a;

    .line 15
    .line 16
    return-object v0
.end method

.method public j(J)V
    .locals 3

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lib/a;->b(I)I

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lib/a;->c:[B

    .line 7
    .line 8
    iget v2, p0, Lib/a;->e:I

    .line 9
    .line 10
    invoke-static {p1, p2, v1, v2}, LNb/c;->x(J[BI)I

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lib/a;->a(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public k(I)V
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lib/a;->c:[B

    .line 6
    .line 7
    iget v2, p0, Lib/a;->e:I

    .line 8
    .line 9
    invoke-static {p1, v1, v2}, LNb/c;->v(I[BI)I

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lib/a;->a(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public l(Ljava/lang/Object;I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lib/a;->k(I)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    if-eq p2, v0, :cond_2

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-eq p2, v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x3

    .line 15
    if-eq p2, v0, :cond_2

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    invoke-virtual {p0, p1}, Lib/a;->r(Ljava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Lib/a;->k(I)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_2
    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-virtual {p0, p1}, Lib/a;->k(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public m(I)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    int-to-short p1, p1

    .line 6
    iget-object v1, p0, Lib/a;->c:[B

    .line 7
    .line 8
    iget v2, p0, Lib/a;->e:I

    .line 9
    .line 10
    invoke-static {p1, v1, v2}, LNb/c;->t(S[BI)I

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lib/a;->a(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public n(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lib/a;->c:[B

    .line 2
    .line 3
    iget v1, p0, Lib/a;->e:I

    .line 4
    .line 5
    and-int/lit16 p1, p1, 0xff

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    aput-byte p1, v0, v1

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-virtual {p0, p1}, Lib/a;->a(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public o(Ljava/lang/String;)V
    .locals 6

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget v0, p0, Lib/a;->e:I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/lit8 v2, v1, 0x1

    .line 12
    .line 13
    iget-object v3, p0, Lib/a;->c:[B

    .line 14
    .line 15
    invoke-static {v2, v3, v0}, LNb/c;->v(I[BI)I

    .line 16
    .line 17
    .line 18
    add-int/lit8 v3, v0, 0x4

    .line 19
    .line 20
    iget-object v4, p0, Lib/a;->c:[B

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-static {v5, v4, v3}, LNb/c;->v(I[BI)I

    .line 24
    .line 25
    .line 26
    add-int/lit8 v3, v0, 0x8

    .line 27
    .line 28
    iget-object v4, p0, Lib/a;->c:[B

    .line 29
    .line 30
    invoke-static {v2, v4, v3}, LNb/c;->v(I[BI)I

    .line 31
    .line 32
    .line 33
    add-int/lit8 v0, v0, 0xc

    .line 34
    .line 35
    invoke-static {p1}, LNb/f;->h(Ljava/lang/String;)[B

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object v2, p0, Lib/a;->c:[B

    .line 40
    .line 41
    mul-int/lit8 v1, v1, 0x2

    .line 42
    .line 43
    invoke-static {p1, v5, v2, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 44
    .line 45
    .line 46
    add-int/2addr v0, v1

    .line 47
    iget-object p1, p0, Lib/a;->c:[B

    .line 48
    .line 49
    add-int/lit8 v1, v0, 0x1

    .line 50
    .line 51
    aput-byte v5, p1, v0

    .line 52
    .line 53
    add-int/lit8 v0, v0, 0x2

    .line 54
    .line 55
    aput-byte v5, p1, v1

    .line 56
    .line 57
    iget p1, p0, Lib/a;->e:I

    .line 58
    .line 59
    sub-int/2addr v0, p1

    .line 60
    invoke-virtual {p0, v0}, Lib/a;->a(I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public p()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lib/a;->c:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public q()I
    .locals 2

    .line 1
    iget-object v0, p0, Lib/a;->c:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    iget v1, p0, Lib/a;->d:I

    .line 5
    .line 6
    sub-int/2addr v0, v1

    .line 7
    return v0
.end method

.method public final r(Ljava/lang/Object;)I
    .locals 3

    .line 1
    iget-object v0, p0, Lib/a;->b:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lib/a;->b:Ljava/util/Map;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput v0, p0, Lib/a;->a:I

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lib/a;->b:Ljava/util/Map;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lib/a$a;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Lib/a$a;

    .line 26
    .line 27
    iget v1, p0, Lib/a;->a:I

    .line 28
    .line 29
    add-int/lit8 v2, v1, 0x1

    .line 30
    .line 31
    iput v2, p0, Lib/a;->a:I

    .line 32
    .line 33
    invoke-direct {v0, v1, p1}, Lib/a$a;-><init>(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lib/a;->b:Ljava/util/Map;

    .line 37
    .line 38
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_1
    iget p1, v0, Lib/a$a;->a:I

    .line 42
    .line 43
    return p1
.end method

.method public s()I
    .locals 1

    .line 1
    iget v0, p0, Lib/a;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public t()I
    .locals 1

    .line 1
    iget-object v0, p0, Lib/a;->g:Lib/a;

    .line 2
    .line 3
    iget v0, v0, Lib/a;->f:I

    .line 4
    .line 5
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "start="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lib/a;->d:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ",index="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lib/a;->e:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ",length="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lib/a;->t()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method

.method public u()I
    .locals 2

    .line 1
    iget-object v0, p0, Lib/a;->c:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    iget v1, p0, Lib/a;->e:I

    .line 5
    .line 6
    sub-int/2addr v0, v1

    .line 7
    return v0
.end method

.method public v([BII)V
    .locals 2

    .line 1
    iget-object v0, p0, Lib/a;->c:[B

    .line 2
    .line 3
    iget v1, p0, Lib/a;->e:I

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p3}, Lib/a;->a(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public w()V
    .locals 1

    .line 1
    iget v0, p0, Lib/a;->d:I

    .line 2
    .line 3
    iput v0, p0, Lib/a;->e:I

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lib/a;->f:I

    .line 7
    .line 8
    iput-object p0, p0, Lib/a;->g:Lib/a;

    .line 9
    .line 10
    return-void
.end method

.method public x(I)V
    .locals 0

    .line 1
    iput p1, p0, Lib/a;->e:I

    .line 2
    .line 3
    return-void
.end method

.method public y(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lib/a;->g:Lib/a;

    .line 2
    .line 3
    iput p1, v0, Lib/a;->f:I

    .line 4
    .line 5
    return-void
.end method

.method public z([BII)V
    .locals 2

    .line 1
    iget-object v0, p0, Lib/a;->c:[B

    .line 2
    .line 3
    iget v1, p0, Lib/a;->e:I

    .line 4
    .line 5
    invoke-static {p1, p2, v0, v1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p3}, Lib/a;->a(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
