.class public final Lhk/b0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ldk/e;Lik/c;)Ldk/e;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "module"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Ldk/e;->getKind()Ldk/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Ldk/i$a;->a:Ldk/i$a;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-static {p0}, LM5/c;->e(Ldk/e;)Lvi/d;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 31
    .line 32
    invoke-virtual {p1, v0, v2}, Lik/c;->Q0(Lvi/d;Ljava/util/List;)Lbk/c;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    invoke-interface {v0}, Lbk/j;->getDescriptor()Ldk/e;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    :cond_0
    if-eqz v1, :cond_3

    .line 43
    .line 44
    invoke-static {v1, p1}, Lhk/b0;->a(Ldk/e;Lik/c;)Ldk/e;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-nez p1, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-object p1

    .line 52
    :cond_2
    invoke-interface {p0}, Ldk/e;->isInline()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-interface {p0, v0}, Ldk/e;->g(I)Ldk/e;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0, p1}, Lhk/b0;->a(Ldk/e;Lik/c;)Ldk/e;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    :cond_3
    :goto_0
    return-object p0
.end method

.method public static final b(Ldk/e;Lgk/c;)Lhk/a0;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "desc"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Ldk/e;->getKind()Ldk/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v1, v0, Ldk/c;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    sget-object p0, Lhk/a0;->POLY_OBJ:Lhk/a0;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    sget-object v1, Ldk/j$b;->a:Ldk/j$b;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    sget-object p0, Lhk/a0;->LIST:Lhk/a0;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    sget-object v1, Ldk/j$c;->a:Ldk/j$c;

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-interface {p0, v0}, Ldk/e;->g(I)Ldk/e;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iget-object p1, p1, Lgk/c;->b:Lik/c;

    .line 47
    .line 48
    invoke-static {p0, p1}, Lhk/b0;->a(Ldk/e;Lik/c;)Ldk/e;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-interface {p0}, Ldk/e;->getKind()Ldk/i;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    instance-of v0, p1, Ldk/d;

    .line 57
    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    sget-object v0, Ldk/i$b;->a:Ldk/i$b;

    .line 61
    .line 62
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-static {p0}, LO1/q;->c(Ldk/e;)Lhk/w;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    throw p0

    .line 74
    :cond_3
    :goto_0
    sget-object p0, Lhk/a0;->MAP:Lhk/a0;

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_4
    sget-object p0, Lhk/a0;->OBJ:Lhk/a0;

    .line 78
    .line 79
    return-object p0
.end method
