.class public final Lch/a;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public final a(Lcom/google/firebase/components/ComponentRegistrar;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/components/ComponentRegistrar;",
            ")",
            "Ljava/util/List<",
            "Lpg/a<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/google/firebase/components/ComponentRegistrar;->getComponents()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lpg/a;

    .line 25
    .line 26
    iget-object v2, v0, Lpg/a;->a:Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    new-instance v7, LD9/l;

    .line 31
    .line 32
    invoke-direct {v7, v2, v0}, LD9/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lpg/a;

    .line 36
    .line 37
    iget v6, v0, Lpg/a;->e:I

    .line 38
    .line 39
    iget-object v8, v0, Lpg/a;->g:Ljava/util/Set;

    .line 40
    .line 41
    iget-object v3, v0, Lpg/a;->b:Ljava/util/Set;

    .line 42
    .line 43
    iget-object v4, v0, Lpg/a;->c:Ljava/util/Set;

    .line 44
    .line 45
    iget v5, v0, Lpg/a;->d:I

    .line 46
    .line 47
    invoke-direct/range {v1 .. v8}, Lpg/a;-><init>(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;IILpg/d;Ljava/util/Set;)V

    .line 48
    .line 49
    .line 50
    move-object v0, v1

    .line 51
    :cond_0
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    return-object p0
.end method
