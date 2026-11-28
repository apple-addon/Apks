.class public abstract LUf/h;
.super LUf/k;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LUf/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LUf/k<",
        "TE;>;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J


# instance fields
.field public transient c:LUf/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/i0<",
            "TE;>;"
        }
    .end annotation
.end field

.field public transient d:J


# direct methods
.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->defaultReadObject()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0}, LUf/h;->e()LUf/i0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, LUf/h;->c:LUf/i0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-ge v1, v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {p0, v3, v2}, LUf/h;->d(ILjava/lang/Object;)I

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method private writeObject(Ljava/io/ObjectOutputStream;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectOutputStream;->defaultWriteObject()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LUf/k;->entrySet()Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, LUf/k$b;

    .line 9
    .line 10
    invoke-virtual {v0}, LUf/k$b;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, LUf/k;->entrySet()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, LUf/k$b;

    .line 22
    .line 23
    invoke-virtual {p0}, LUf/k$b;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, LUf/f0$a;

    .line 38
    .line 39
    invoke-interface {v0}, LUf/f0$a;->a()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1, v1}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v0}, LUf/f0$a;->getCount()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    return-void
.end method


# virtual methods
.method public final clear()V
    .locals 6

    .line 1
    iget-object v0, p0, LUf/h;->c:LUf/i0;

    .line 2
    .line 3
    iget v1, v0, LUf/i0;->d:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, 0x1

    .line 6
    .line 7
    iput v1, v0, LUf/i0;->d:I

    .line 8
    .line 9
    iget-object v1, v0, LUf/i0;->a:[Ljava/lang/Object;

    .line 10
    .line 11
    iget v2, v0, LUf/i0;->c:I

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-static {v1, v3, v2, v4}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, v0, LUf/i0;->b:[I

    .line 19
    .line 20
    iget v2, v0, LUf/i0;->c:I

    .line 21
    .line 22
    invoke-static {v1, v3, v2, v3}, Ljava/util/Arrays;->fill([IIII)V

    .line 23
    .line 24
    .line 25
    iget-object v1, v0, LUf/i0;->e:[I

    .line 26
    .line 27
    const/4 v2, -0x1

    .line 28
    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([II)V

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, LUf/i0;->f:[J

    .line 32
    .line 33
    const-wide/16 v4, -0x1

    .line 34
    .line 35
    invoke-static {v1, v4, v5}, Ljava/util/Arrays;->fill([JJ)V

    .line 36
    .line 37
    .line 38
    iput v3, v0, LUf/i0;->c:I

    .line 39
    .line 40
    const-wide/16 v0, 0x0

    .line 41
    .line 42
    iput-wide v0, p0, LUf/h;->d:J

    .line 43
    .line 44
    return-void
.end method

.method public final d(ILjava/lang/Object;)I
    .locals 9

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, LUf/h;->c:LUf/i0;

    .line 4
    .line 5
    invoke-virtual {p0, p2}, LUf/i0;->b(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    const/4 v1, 0x0

    .line 12
    if-lez p1, :cond_1

    .line 13
    .line 14
    move v2, v0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v2, v1

    .line 17
    :goto_0
    const-string v3, "occurrences cannot be negative: %s"

    .line 18
    .line 19
    invoke-static {p1, v3, v2}, LF3/m;->k(ILjava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, LUf/h;->c:LUf/i0;

    .line 23
    .line 24
    invoke-virtual {v2, p2}, LUf/i0;->d(Ljava/lang/Object;)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, -0x1

    .line 29
    if-ne v2, v3, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, LUf/h;->c:LUf/i0;

    .line 32
    .line 33
    invoke-virtual {v0, p1, p2}, LUf/i0;->f(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-wide v2, p0, LUf/h;->d:J

    .line 37
    .line 38
    int-to-long p1, p1

    .line 39
    add-long/2addr v2, p1

    .line 40
    iput-wide v2, p0, LUf/h;->d:J

    .line 41
    .line 42
    return v1

    .line 43
    :cond_2
    iget-object p2, p0, LUf/h;->c:LUf/i0;

    .line 44
    .line 45
    invoke-virtual {p2, v2}, LUf/i0;->c(I)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    int-to-long v3, p2

    .line 50
    int-to-long v5, p1

    .line 51
    add-long/2addr v3, v5

    .line 52
    const-wide/32 v7, 0x7fffffff

    .line 53
    .line 54
    .line 55
    cmp-long p1, v3, v7

    .line 56
    .line 57
    if-gtz p1, :cond_3

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    move v0, v1

    .line 61
    :goto_1
    const-string p1, "too many occurrences: %s"

    .line 62
    .line 63
    invoke-static {v0, p1, v3, v4}, LF3/m;->o(ZLjava/lang/String;J)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, LUf/h;->c:LUf/i0;

    .line 67
    .line 68
    long-to-int v0, v3

    .line 69
    iget v1, p1, LUf/i0;->c:I

    .line 70
    .line 71
    invoke-static {v2, v1}, LF3/m;->s(II)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p1, LUf/i0;->b:[I

    .line 75
    .line 76
    aput v0, p1, v2

    .line 77
    .line 78
    iget-wide v0, p0, LUf/h;->d:J

    .line 79
    .line 80
    add-long/2addr v0, v5

    .line 81
    iput-wide v0, p0, LUf/h;->d:J

    .line 82
    .line 83
    return p2
.end method

.method public abstract e()LUf/i0;
.end method

.method public final f(ILjava/lang/Object;)I
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, LUf/h;->c:LUf/i0;

    .line 4
    .line 5
    invoke-virtual {p0, p2}, LUf/i0;->b(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    if-lez p1, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move v1, v0

    .line 16
    :goto_0
    const-string v2, "occurrences cannot be negative: %s"

    .line 17
    .line 18
    invoke-static {p1, v2, v1}, LF3/m;->k(ILjava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, LUf/h;->c:LUf/i0;

    .line 22
    .line 23
    invoke-virtual {v1, p2}, LUf/i0;->d(Ljava/lang/Object;)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    const/4 v1, -0x1

    .line 28
    if-ne p2, v1, :cond_2

    .line 29
    .line 30
    return v0

    .line 31
    :cond_2
    iget-object v0, p0, LUf/h;->c:LUf/i0;

    .line 32
    .line 33
    invoke-virtual {v0, p2}, LUf/i0;->c(I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-le v0, p1, :cond_3

    .line 38
    .line 39
    iget-object v1, p0, LUf/h;->c:LUf/i0;

    .line 40
    .line 41
    sub-int v2, v0, p1

    .line 42
    .line 43
    iget v3, v1, LUf/i0;->c:I

    .line 44
    .line 45
    invoke-static {p2, v3}, LF3/m;->s(II)V

    .line 46
    .line 47
    .line 48
    iget-object v1, v1, LUf/i0;->b:[I

    .line 49
    .line 50
    aput v2, v1, p2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    iget-object p1, p0, LUf/h;->c:LUf/i0;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, LUf/i0;->g(I)I

    .line 56
    .line 57
    .line 58
    move p1, v0

    .line 59
    :goto_1
    iget-wide v1, p0, LUf/h;->d:J

    .line 60
    .line 61
    int-to-long p1, p1

    .line 62
    sub-long/2addr v1, p1

    .line 63
    iput-wide v1, p0, LUf/h;->d:J

    .line 64
    .line 65
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LUf/g0$d;

    .line 2
    .line 3
    invoke-virtual {p0}, LUf/k;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LUf/k$b;

    .line 8
    .line 9
    invoke-virtual {v1}, LUf/k$b;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, p0, v1}, LUf/g0$d;-><init>(LUf/h;Ljava/util/Iterator;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final size()I
    .locals 2

    .line 1
    iget-wide v0, p0, LUf/h;->d:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LYf/b;->m1(J)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final v0(Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/h;->c:LUf/i0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LUf/i0;->b(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
