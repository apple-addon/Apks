.class public interface abstract Lm1/a0;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public g(Lm1/v;Ljava/util/List;I)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    move-object v1, p2

    .line 11
    check-cast v1, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    :goto_0
    if-ge v3, v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Lm1/u;

    .line 26
    .line 27
    new-instance v5, Lm1/l;

    .line 28
    .line 29
    sget-object v6, Lm1/w;->Min:Lm1/w;

    .line 30
    .line 31
    sget-object v7, Lm1/x;->Width:Lm1/x;

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    invoke-direct {v5, v4, v6, v7, v8}, Lm1/l;-><init>(Lm1/u;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 p2, 0x7

    .line 44
    invoke-static {v2, p3, p2}, LO1/b;->b(III)J

    .line 45
    .line 46
    .line 47
    move-result-wide p2

    .line 48
    new-instance v1, Lm1/z;

    .line 49
    .line 50
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p0, v1, v0, p2, p3}, Lm1/a0;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0
.end method

.method public abstract h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation
.end method

.method public j(Lm1/v;Ljava/util/List;I)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    move-object v1, p2

    .line 11
    check-cast v1, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    :goto_0
    if-ge v3, v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Lm1/u;

    .line 26
    .line 27
    new-instance v5, Lm1/l;

    .line 28
    .line 29
    sget-object v6, Lm1/w;->Min:Lm1/w;

    .line 30
    .line 31
    sget-object v7, Lm1/x;->Height:Lm1/x;

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    invoke-direct {v5, v4, v6, v7, v8}, Lm1/l;-><init>(Lm1/u;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/16 p2, 0xd

    .line 44
    .line 45
    invoke-static {p3, v2, p2}, LO1/b;->b(III)J

    .line 46
    .line 47
    .line 48
    move-result-wide p2

    .line 49
    new-instance v1, Lm1/z;

    .line 50
    .line 51
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p0, v1, v0, p2, p3}, Lm1/a0;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0
.end method

.method public k(Lm1/v;Ljava/util/List;I)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    move-object v1, p2

    .line 11
    check-cast v1, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    :goto_0
    if-ge v3, v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Lm1/u;

    .line 26
    .line 27
    new-instance v5, Lm1/l;

    .line 28
    .line 29
    sget-object v6, Lm1/w;->Max:Lm1/w;

    .line 30
    .line 31
    sget-object v7, Lm1/x;->Height:Lm1/x;

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    invoke-direct {v5, v4, v6, v7, v8}, Lm1/l;-><init>(Lm1/u;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/16 p2, 0xd

    .line 44
    .line 45
    invoke-static {p3, v2, p2}, LO1/b;->b(III)J

    .line 46
    .line 47
    .line 48
    move-result-wide p2

    .line 49
    new-instance v1, Lm1/z;

    .line 50
    .line 51
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p0, v1, v0, p2, p3}, Lm1/a0;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0
.end method

.method public l(Lm1/v;Ljava/util/List;I)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    move-object v1, p2

    .line 11
    check-cast v1, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    :goto_0
    if-ge v3, v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Lm1/u;

    .line 26
    .line 27
    new-instance v5, Lm1/l;

    .line 28
    .line 29
    sget-object v6, Lm1/w;->Max:Lm1/w;

    .line 30
    .line 31
    sget-object v7, Lm1/x;->Width:Lm1/x;

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    invoke-direct {v5, v4, v6, v7, v8}, Lm1/l;-><init>(Lm1/u;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 p2, 0x7

    .line 44
    invoke-static {v2, p3, p2}, LO1/b;->b(III)J

    .line 45
    .line 46
    .line 47
    move-result-wide p2

    .line 48
    new-instance v1, Lm1/z;

    .line 49
    .line 50
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p0, v1, v0, p2, p3}, Lm1/a0;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0
.end method
