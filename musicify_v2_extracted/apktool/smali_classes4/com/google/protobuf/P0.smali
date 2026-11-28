.class public Lcom/google/protobuf/P0;
.super Lcom/google/protobuf/L0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/L0<",
        "Lcom/google/protobuf/M0;",
        "Lcom/google/protobuf/M0$a;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(IILjava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p3, Lcom/google/protobuf/M0$a;

    .line 2
    .line 3
    sget p0, Lcom/google/protobuf/M0$b;->f:I

    .line 4
    .line 5
    new-instance p0, Lcom/google/protobuf/M0$b$a;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/protobuf/M0$b$a;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/protobuf/M0$b$a;->a:Lcom/google/protobuf/M0$b;

    .line 11
    .line 12
    iget-object v1, v0, Lcom/google/protobuf/M0$b;->b:Ljava/util/List;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, v0, Lcom/google/protobuf/M0$b;->b:Ljava/util/List;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/M0$b$a;->a:Lcom/google/protobuf/M0$b;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/google/protobuf/M0$b;->b:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/google/protobuf/M0$b$a;->c()Lcom/google/protobuf/M0$b;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p3, p1, p0}, Lcom/google/protobuf/M0$a;->c(ILcom/google/protobuf/M0$b;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final b(IJLjava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p4, Lcom/google/protobuf/M0$a;

    .line 2
    .line 3
    sget p0, Lcom/google/protobuf/M0$b;->f:I

    .line 4
    .line 5
    new-instance p0, Lcom/google/protobuf/M0$b$a;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/protobuf/M0$b$a;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/protobuf/M0$b$a;->a:Lcom/google/protobuf/M0$b;

    .line 11
    .line 12
    iget-object v1, v0, Lcom/google/protobuf/M0$b;->c:Ljava/util/List;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, v0, Lcom/google/protobuf/M0$b;->c:Ljava/util/List;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/M0$b$a;->a:Lcom/google/protobuf/M0$b;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/google/protobuf/M0$b;->c:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/google/protobuf/M0$b$a;->c()Lcom/google/protobuf/M0$b;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p4, p1, p0}, Lcom/google/protobuf/M0$a;->c(ILcom/google/protobuf/M0$b;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final c(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/google/protobuf/M0$a;

    .line 2
    .line 3
    check-cast p3, Lcom/google/protobuf/M0;

    .line 4
    .line 5
    sget p0, Lcom/google/protobuf/M0$b;->f:I

    .line 6
    .line 7
    new-instance p0, Lcom/google/protobuf/M0$b$a;

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/google/protobuf/M0$b$a;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/google/protobuf/M0$b$a;->a:Lcom/google/protobuf/M0$b;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/google/protobuf/M0$b;->e:Ljava/util/List;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, v0, Lcom/google/protobuf/M0$b;->e:Ljava/util/List;

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/M0$b$a;->a:Lcom/google/protobuf/M0$b;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/google/protobuf/M0$b;->e:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/google/protobuf/M0$b$a;->c()Lcom/google/protobuf/M0$b;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p1, p2, p0}, Lcom/google/protobuf/M0$a;->c(ILcom/google/protobuf/M0$b;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final d(Ljava/lang/Object;ILcom/google/protobuf/h;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/M0$a;

    .line 2
    .line 3
    sget p0, Lcom/google/protobuf/M0$b;->f:I

    .line 4
    .line 5
    new-instance p0, Lcom/google/protobuf/M0$b$a;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/protobuf/M0$b$a;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p3}, Lcom/google/protobuf/M0$b$a;->a(Lcom/google/protobuf/h;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/M0$b$a;->c()Lcom/google/protobuf/M0$b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p1, p2, p0}, Lcom/google/protobuf/M0$a;->c(ILcom/google/protobuf/M0$b;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final e(IJLjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p4, Lcom/google/protobuf/M0$a;

    .line 2
    .line 3
    sget p0, Lcom/google/protobuf/M0$b;->f:I

    .line 4
    .line 5
    new-instance p0, Lcom/google/protobuf/M0$b$a;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/protobuf/M0$b$a;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p2, p3}, Lcom/google/protobuf/M0$b$a;->b(J)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/M0$b$a;->c()Lcom/google/protobuf/M0$b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p4, p1, p0}, Lcom/google/protobuf/M0$a;->c(ILcom/google/protobuf/M0$b;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/I;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance p1, Lcom/google/protobuf/M0$a;

    .line 9
    .line 10
    invoke-direct {p1}, Lcom/google/protobuf/M0$a;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lcom/google/protobuf/M0$a;->g(Lcom/google/protobuf/M0;)V

    .line 14
    .line 15
    .line 16
    return-object p1
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/I;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 4
    .line 5
    return-object p0
.end method

.method public final h(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/M0;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final i(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/M0;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/protobuf/M0;->a()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final j(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final k(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/M0;

    .line 2
    .line 3
    check-cast p2, Lcom/google/protobuf/M0;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance p0, Lcom/google/protobuf/M0$a;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/google/protobuf/M0$a;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0$a;->g(Lcom/google/protobuf/M0;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p2}, Lcom/google/protobuf/M0$a;->g(Lcom/google/protobuf/M0;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public final m()Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    new-instance p0, Lcom/google/protobuf/M0$a;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/google/protobuf/M0$a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final n(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/google/protobuf/M0$a;

    .line 2
    .line 3
    check-cast p1, Lcom/google/protobuf/I;

    .line 4
    .line 5
    invoke-virtual {p2}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iput-object p0, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 10
    .line 11
    return-void
.end method

.method public final o(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/google/protobuf/M0;

    .line 2
    .line 3
    check-cast p1, Lcom/google/protobuf/I;

    .line 4
    .line 5
    iput-object p2, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 6
    .line 7
    return-void
.end method

.method public final p(Lcom/google/protobuf/y0;)Z
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/google/protobuf/y0;->N()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public final q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/M0$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final r(Ljava/lang/Object;Lcom/google/protobuf/U0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/protobuf/M0;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-object p0, p2

    .line 7
    check-cast p0, Lcom/google/protobuf/l;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object p0, Lcom/google/protobuf/U0$a;->ASCENDING:Lcom/google/protobuf/U0$a;

    .line 13
    .line 14
    sget-object v0, Lcom/google/protobuf/U0$a;->DESCENDING:Lcom/google/protobuf/U0$a;

    .line 15
    .line 16
    iget-object p1, p1, Lcom/google/protobuf/M0;->a:Ljava/util/TreeMap;

    .line 17
    .line 18
    if-ne p0, v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/util/TreeMap;->descendingMap()Ljava/util/NavigableMap;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p0}, Ljava/util/SortedMap;->entrySet()Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Ljava/util/Map$Entry;

    .line 43
    .line 44
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lcom/google/protobuf/M0$b;

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Ljava/lang/Integer;

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-static {v0, p1, p2}, Lcom/google/protobuf/M0$b;->a(Lcom/google/protobuf/M0$b;ILcom/google/protobuf/U0;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-virtual {p1}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_1

    .line 77
    .line 78
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Ljava/util/Map$Entry;

    .line 83
    .line 84
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lcom/google/protobuf/M0$b;

    .line 89
    .line 90
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Ljava/lang/Integer;

    .line 95
    .line 96
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-static {v0, p1, p2}, Lcom/google/protobuf/M0$b;->a(Lcom/google/protobuf/M0$b;ILcom/google/protobuf/U0;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_1
    return-void
.end method

.method public final s(Ljava/lang/Object;Lcom/google/protobuf/U0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/protobuf/M0;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/google/protobuf/M0;->c(Lcom/google/protobuf/U0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
