.class public final Lcom/google/protobuf/A;
.super Lcom/google/protobuf/y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/y<",
        "Lcom/google/protobuf/H$c;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Ljava/util/Map$Entry;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "**>;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/H$c;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final b(Lcom/google/protobuf/x;Lcom/google/protobuf/g0;I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/google/protobuf/x$a;

    .line 5
    .line 6
    invoke-direct {p0, p3, p2}, Lcom/google/protobuf/x$a;-><init>(ILcom/google/protobuf/g0;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p1, Lcom/google/protobuf/x;->a:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/google/protobuf/H$d;

    .line 16
    .line 17
    return-object p0
.end method

.method public final c(Ljava/lang/Object;)Lcom/google/protobuf/D;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/H$c;",
            ">;"
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/protobuf/H$b;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/protobuf/H$b;->d:Lcom/google/protobuf/D;

    .line 4
    .line 5
    return-object p0
.end method

.method public final d(Ljava/lang/Object;)Lcom/google/protobuf/D;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/H$c;",
            ">;"
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/protobuf/H$b;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/protobuf/H$b;->d:Lcom/google/protobuf/D;

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/google/protobuf/D;->b:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/D;->a()Lcom/google/protobuf/D;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iput-object p0, p1, Lcom/google/protobuf/H$b;->d:Lcom/google/protobuf/D;

    .line 14
    .line 15
    :cond_0
    iget-object p0, p1, Lcom/google/protobuf/H$b;->d:Lcom/google/protobuf/D;

    .line 16
    .line 17
    return-object p0
.end method

.method public final e(Lcom/google/protobuf/g0;)Z
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/google/protobuf/H$b;

    .line 2
    .line 3
    return p0
.end method

.method public final f(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/H$b;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/protobuf/H$b;->d:Lcom/google/protobuf/D;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/D;->q()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/protobuf/H$d;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final h(Lcom/google/protobuf/y0;Ljava/lang/Object;Lcom/google/protobuf/x;Lcom/google/protobuf/D;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/y0;",
            "Ljava/lang/Object;",
            "Lcom/google/protobuf/x;",
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/H$c;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Lcom/google/protobuf/H$d;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/protobuf/H$d;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final j(Lcom/google/protobuf/U0;Ljava/util/Map$Entry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/U0;",
            "Ljava/util/Map$Entry<",
            "**>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/H$c;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-object p0, Lcom/google/protobuf/A$a;->a:[I

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    throw p0
.end method
