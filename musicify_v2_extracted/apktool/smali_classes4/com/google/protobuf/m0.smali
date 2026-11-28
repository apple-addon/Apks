.class public final Lcom/google/protobuf/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/A0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/protobuf/A0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/g0;

.field public final b:Lcom/google/protobuf/L0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/L0<",
            "**>;"
        }
    .end annotation
.end field

.field public final c:Z

.field public final d:Lcom/google/protobuf/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/y<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/protobuf/L0;Lcom/google/protobuf/y;Lcom/google/protobuf/g0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/L0<",
            "**>;",
            "Lcom/google/protobuf/y<",
            "*>;",
            "Lcom/google/protobuf/g0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/m0;->b:Lcom/google/protobuf/L0;

    .line 5
    .line 6
    invoke-virtual {p2, p3}, Lcom/google/protobuf/y;->e(Lcom/google/protobuf/g0;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput-boolean p1, p0, Lcom/google/protobuf/m0;->c:Z

    .line 11
    .line 12
    iput-object p2, p0, Lcom/google/protobuf/m0;->d:Lcom/google/protobuf/y;

    .line 13
    .line 14
    iput-object p3, p0, Lcom/google/protobuf/m0;->a:Lcom/google/protobuf/g0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/protobuf/m0;->b:Lcom/google/protobuf/L0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, p2}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/google/protobuf/L0;->k(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, p1, v1}, Lcom/google/protobuf/L0;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-boolean v0, p0, Lcom/google/protobuf/m0;->c:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, Lcom/google/protobuf/m0;->d:Lcom/google/protobuf/y;

    .line 25
    .line 26
    invoke-static {p0, p1, p2}, Lcom/google/protobuf/B0;->z(Lcom/google/protobuf/y;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/m0;->b:Lcom/google/protobuf/L0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/protobuf/L0;->j(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/protobuf/m0;->d:Lcom/google/protobuf/y;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/google/protobuf/y;->f(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/m0;->d:Lcom/google/protobuf/y;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/D;->m()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final d()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/m0;->a:Lcom/google/protobuf/g0;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/google/protobuf/H;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/google/protobuf/H;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/H;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lcom/google/protobuf/H;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-interface {p0}, Lcom/google/protobuf/g0;->newBuilderForType()Lcom/google/protobuf/g0$a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Lcom/google/protobuf/g0$a;->buildPartial()Lcom/google/protobuf/g0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final e(Ljava/lang/Object;Lcom/google/protobuf/U0;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/protobuf/U0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/m0;->d:Lcom/google/protobuf/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/protobuf/D;->p()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/google/protobuf/D$c;

    .line 28
    .line 29
    invoke-interface {v2}, Lcom/google/protobuf/D$c;->h()Lcom/google/protobuf/T0$c;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    sget-object v4, Lcom/google/protobuf/T0$c;->MESSAGE:Lcom/google/protobuf/T0$c;

    .line 34
    .line 35
    if-ne v3, v4, :cond_1

    .line 36
    .line 37
    invoke-interface {v2}, Lcom/google/protobuf/D$c;->i()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    invoke-interface {v2}, Lcom/google/protobuf/D$c;->k()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_1

    .line 48
    .line 49
    instance-of v3, v1, Lcom/google/protobuf/N$a;

    .line 50
    .line 51
    if-eqz v3, :cond_0

    .line 52
    .line 53
    invoke-interface {v2}, Lcom/google/protobuf/D$c;->getNumber()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    check-cast v1, Lcom/google/protobuf/N$a;

    .line 58
    .line 59
    iget-object v1, v1, Lcom/google/protobuf/N$a;->a:Ljava/util/Map$Entry;

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lcom/google/protobuf/N;

    .line 66
    .line 67
    invoke-virtual {v1}, Lcom/google/protobuf/O;->b()Lcom/google/protobuf/h;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    move-object v3, p2

    .line 72
    check-cast v3, Lcom/google/protobuf/l;

    .line 73
    .line 74
    invoke-virtual {v3, v2, v1}, Lcom/google/protobuf/l;->o(ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-interface {v2}, Lcom/google/protobuf/D$c;->getNumber()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    move-object v3, p2

    .line 87
    check-cast v3, Lcom/google/protobuf/l;

    .line 88
    .line 89
    invoke-virtual {v3, v2, v1}, Lcom/google/protobuf/l;->o(ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 94
    .line 95
    const-string p1, "Found invalid MessageSet item."

    .line 96
    .line 97
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p0

    .line 101
    :cond_2
    iget-object p0, p0, Lcom/google/protobuf/m0;->b:Lcom/google/protobuf/L0;

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/L0;->r(Ljava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public final f(Lcom/google/protobuf/b;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/m0;->b:Lcom/google/protobuf/L0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/protobuf/L0;->i(Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-boolean v1, p0, Lcom/google/protobuf/m0;->c:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/protobuf/m0;->d:Lcom/google/protobuf/y;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/D;->i()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    add-int/2addr p0, v0

    .line 26
    return p0

    .line 27
    :cond_0
    return v0
.end method

.method public final g(Ljava/lang/Object;Lcom/google/protobuf/y0;Lcom/google/protobuf/x;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/protobuf/y0;",
            "Lcom/google/protobuf/x;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v5, p0, Lcom/google/protobuf/m0;->b:Lcom/google/protobuf/L0;

    .line 2
    .line 3
    invoke-virtual {v5, p1}, Lcom/google/protobuf/L0;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    iget-object v3, p0, Lcom/google/protobuf/m0;->d:Lcom/google/protobuf/y;

    .line 8
    .line 9
    invoke-virtual {v3, p1}, Lcom/google/protobuf/y;->d(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    :goto_0
    :try_start_0
    invoke-interface {p2}, Lcom/google/protobuf/y0;->A()I

    .line 14
    .line 15
    .line 16
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    const v1, 0x7fffffff

    .line 18
    .line 19
    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v5, p1, v6}, Lcom/google/protobuf/L0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    move-object v0, p0

    .line 27
    move-object v1, p2

    .line 28
    move-object v2, p3

    .line 29
    :try_start_1
    invoke-virtual/range {v0 .. v6}, Lcom/google/protobuf/m0;->j(Lcom/google/protobuf/y0;Lcom/google/protobuf/x;Lcom/google/protobuf/y;Lcom/google/protobuf/D;Lcom/google/protobuf/L0;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    move-object p0, v0

    .line 36
    move-object p2, v1

    .line 37
    move-object p3, v2

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v5, p1, v6}, Lcom/google/protobuf/L0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    move-object p0, v0

    .line 45
    invoke-virtual {v5, p1, v6}, Lcom/google/protobuf/L0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    throw p0
.end method

.method public final h(Lcom/google/protobuf/H;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/m0;->b:Lcom/google/protobuf/L0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-boolean v1, p0, Lcom/google/protobuf/m0;->c:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/protobuf/m0;->d:Lcom/google/protobuf/y;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    mul-int/lit8 v0, v0, 0x35

    .line 22
    .line 23
    iget-object p0, p0, Lcom/google/protobuf/D;->a:Lcom/google/protobuf/E0;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/protobuf/E0;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    add-int/2addr p0, v0

    .line 30
    return p0

    .line 31
    :cond_0
    return v0
.end method

.method public final i(Lcom/google/protobuf/H;Lcom/google/protobuf/H;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/m0;->b:Lcom/google/protobuf/L0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, p2}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/google/protobuf/m0;->c:Z

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object p0, p0, Lcom/google/protobuf/m0;->d:Lcom/google/protobuf/y;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p2}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p1, p0}, Lcom/google/protobuf/D;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_1
    const/4 p0, 0x1

    .line 39
    return p0
.end method

.method public final j(Lcom/google/protobuf/y0;Lcom/google/protobuf/x;Lcom/google/protobuf/y;Lcom/google/protobuf/D;Lcom/google/protobuf/L0;Ljava/lang/Object;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            "ET::",
            "Lcom/google/protobuf/D$c<",
            "TET;>;>(",
            "Lcom/google/protobuf/y0;",
            "Lcom/google/protobuf/x;",
            "Lcom/google/protobuf/y<",
            "TET;>;",
            "Lcom/google/protobuf/D<",
            "TET;>;",
            "Lcom/google/protobuf/L0<",
            "TUT;TUB;>;TUB;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/google/protobuf/y0;->getTag()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, 0xb

    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/protobuf/m0;->a:Lcom/google/protobuf/g0;

    .line 9
    .line 10
    if-eq v0, v2, :cond_2

    .line 11
    .line 12
    and-int/lit8 v2, v0, 0x7

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-ne v2, v3, :cond_1

    .line 16
    .line 17
    ushr-int/lit8 v0, v0, 0x3

    .line 18
    .line 19
    invoke-virtual {p3, p2, p0, v0}, Lcom/google/protobuf/y;->b(Lcom/google/protobuf/x;Lcom/google/protobuf/g0;I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p5, p6, p1}, Lcom/google/protobuf/L0;->l(Ljava/lang/Object;Lcom/google/protobuf/y0;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0

    .line 30
    :cond_0
    invoke-virtual {p3, p1, p0, p2, p4}, Lcom/google/protobuf/y;->h(Lcom/google/protobuf/y0;Ljava/lang/Object;Lcom/google/protobuf/x;Lcom/google/protobuf/D;)V

    .line 31
    .line 32
    .line 33
    throw v1

    .line 34
    :cond_1
    invoke-interface {p1}, Lcom/google/protobuf/y0;->D()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_2
    const/4 v0, 0x0

    .line 40
    move-object v2, v1

    .line 41
    move-object v3, v2

    .line 42
    :cond_3
    :goto_0
    invoke-interface {p1}, Lcom/google/protobuf/y0;->A()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const v5, 0x7fffffff

    .line 47
    .line 48
    .line 49
    if-ne v4, v5, :cond_4

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_4
    invoke-interface {p1}, Lcom/google/protobuf/y0;->getTag()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    const/16 v5, 0x10

    .line 57
    .line 58
    if-ne v4, v5, :cond_5

    .line 59
    .line 60
    invoke-interface {p1}, Lcom/google/protobuf/y0;->g()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {p3, p2, p0, v0}, Lcom/google/protobuf/y;->b(Lcom/google/protobuf/x;Lcom/google/protobuf/g0;I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    goto :goto_0

    .line 69
    :cond_5
    const/16 v5, 0x1a

    .line 70
    .line 71
    if-ne v4, v5, :cond_7

    .line 72
    .line 73
    if-nez v2, :cond_6

    .line 74
    .line 75
    invoke-interface {p1}, Lcom/google/protobuf/y0;->o()Lcom/google/protobuf/h;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    goto :goto_0

    .line 80
    :cond_6
    invoke-virtual {p3, p1, v2, p2, p4}, Lcom/google/protobuf/y;->h(Lcom/google/protobuf/y0;Ljava/lang/Object;Lcom/google/protobuf/x;Lcom/google/protobuf/D;)V

    .line 81
    .line 82
    .line 83
    throw v1

    .line 84
    :cond_7
    invoke-interface {p1}, Lcom/google/protobuf/y0;->D()Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-nez v4, :cond_3

    .line 89
    .line 90
    :goto_1
    invoke-interface {p1}, Lcom/google/protobuf/y0;->getTag()I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    const/16 p1, 0xc

    .line 95
    .line 96
    if-ne p0, p1, :cond_a

    .line 97
    .line 98
    const/4 p0, 0x1

    .line 99
    if-eqz v3, :cond_9

    .line 100
    .line 101
    if-nez v2, :cond_8

    .line 102
    .line 103
    invoke-virtual {p5, p6, v0, v3}, Lcom/google/protobuf/L0;->d(Ljava/lang/Object;ILcom/google/protobuf/h;)V

    .line 104
    .line 105
    .line 106
    return p0

    .line 107
    :cond_8
    invoke-virtual {p3, v2}, Lcom/google/protobuf/y;->i(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    throw v1

    .line 111
    :cond_9
    return p0

    .line 112
    :cond_a
    invoke-static {}, Lcom/google/protobuf/L;->a()Lcom/google/protobuf/L;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    throw p0
.end method
