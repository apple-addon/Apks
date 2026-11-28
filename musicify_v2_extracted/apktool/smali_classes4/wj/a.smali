.class public final Lwj/a;
.super LHi/q;
.source "MusicApp"


# direct methods
.method public constructor <init>(Ldj/f;)V
    .locals 14

    .line 1
    sget-object v0, Lwj/l;->a:Lwj/l;

    .line 2
    .line 3
    sget-object v2, Lwj/l;->b:Lwj/e;

    .line 4
    .line 5
    sget-object v4, LEi/B;->OPEN:LEi/B;

    .line 6
    .line 7
    sget-object v5, LEi/f;->CLASS:LEi/f;

    .line 8
    .line 9
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 10
    .line 11
    sget-object v13, LEi/b0;->a:LEi/b0$a;

    .line 12
    .line 13
    sget-object v7, Ltj/c;->e:Ltj/c$a;

    .line 14
    .line 15
    move-object v1, p0

    .line 16
    move-object v3, p1

    .line 17
    invoke-direct/range {v1 .. v7}, LHi/q;-><init>(LEi/k;Ldj/f;LEi/B;LEi/f;Ljava/util/Collection;Ltj/c;)V

    .line 18
    .line 19
    .line 20
    sget-object v10, LFi/g$a;->a:LFi/g$a$a;

    .line 21
    .line 22
    new-instance v7, LHi/o;

    .line 23
    .line 24
    sget-object v12, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 25
    .line 26
    const/4 v11, 0x1

    .line 27
    const/4 v9, 0x0

    .line 28
    move-object v8, v1

    .line 29
    invoke-direct/range {v7 .. v13}, LHi/o;-><init>(LEi/e;LEi/j;LFi/g;ZLEi/b$a;LEi/b0;)V

    .line 30
    .line 31
    .line 32
    move-object p0, v7

    .line 33
    sget-object p1, LEi/q;->d:LEi/q$g;

    .line 34
    .line 35
    invoke-virtual {p0, v6, p1}, LHi/o;->Y0(Ljava/util/List;LEi/r;)V

    .line 36
    .line 37
    .line 38
    sget-object p1, Lwj/h;->SCOPE_FOR_ERROR_CLASS:Lwj/h;

    .line 39
    .line 40
    invoke-virtual {p0}, LHi/s;->getName()Ldj/f;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v0, v0, Ldj/f;->a:Ljava/lang/String;

    .line 45
    .line 46
    const-string v2, ""

    .line 47
    .line 48
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {p1, v0}, Lwj/l;->b(Lwj/h;[Ljava/lang/String;)Lwj/g;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    move-object v10, v6

    .line 57
    new-instance v6, Lwj/i;

    .line 58
    .line 59
    sget-object v9, Lwj/k;->ERROR_CLASS:Lwj/k;

    .line 60
    .line 61
    const/4 p1, 0x0

    .line 62
    new-array v0, p1, [Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {v9, v0}, Lwj/l;->d(Lwj/k;[Ljava/lang/String;)Lwj/j;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    new-array v12, p1, [Ljava/lang/String;

    .line 69
    .line 70
    const/4 v11, 0x0

    .line 71
    invoke-direct/range {v6 .. v12}, Lwj/i;-><init>(Luj/Y;Lwj/g;Lwj/k;Ljava/util/List;Z[Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iput-object v6, p0, LHi/D;->g:Luj/z;

    .line 75
    .line 76
    invoke-static {p0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v1, v8, p1, p0}, LHi/q;->U(Lnj/l;Ljava/util/Set;LHi/o;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method


# virtual methods
.method public final b(Luj/k0;)LEi/l;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final o(Luj/g0;Lvj/g;)Lnj/l;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p2, Lwj/h;->SCOPE_FOR_ERROR_CLASS:Lwj/h;

    .line 7
    .line 8
    invoke-virtual {p0}, LHi/d;->getName()Ldj/f;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    iget-object p0, p0, Ldj/f;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    filled-new-array {p0, p1}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p2, p0}, Lwj/l;->b(Lwj/h;[Ljava/lang/String;)Lwj/g;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LHi/d;->getName()Ldj/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ldj/f;->e()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "asString(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final y(Luj/k0;)LEi/e;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
