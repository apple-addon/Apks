.class public final Lsj/w;
.super LHi/j;
.source "MusicApp"

# interfaces
.implements Lsj/p;


# instance fields
.field public final H:LWi/p;

.field public L:Luj/H;

.field public M:Luj/H;

.field public Q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "LEi/g0;",
            ">;"
        }
    .end annotation
.end field

.field public T:Luj/H;

.field public final k:LYi/q;

.field public final l:Laj/c;

.field public final x:Laj/g;

.field public final y:Laj/h;


# direct methods
.method public constructor <init>(Ltj/c;LEi/k;LFi/g;Ldj/f;LEi/p;LYi/q;Laj/c;Laj/g;Laj/h;LWi/p;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingDeclaration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "visibility"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "proto"

    .line 17
    .line 18
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "nameResolver"

    .line 22
    .line 23
    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "typeTable"

    .line 27
    .line 28
    invoke-static {p8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "versionRequirementTable"

    .line 32
    .line 33
    invoke-static {p9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct/range {p0 .. p5}, LHi/j;-><init>(Ltj/c;LEi/k;LFi/g;Ldj/f;LEi/p;)V

    .line 37
    .line 38
    .line 39
    iput-object p6, p0, Lsj/w;->k:LYi/q;

    .line 40
    .line 41
    iput-object p7, p0, Lsj/w;->l:Laj/c;

    .line 42
    .line 43
    iput-object p8, p0, Lsj/w;->x:Laj/g;

    .line 44
    .line 45
    iput-object p9, p0, Lsj/w;->y:Laj/h;

    .line 46
    .line 47
    iput-object p10, p0, Lsj/w;->H:LWi/p;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final G()Laj/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/w;->x:Laj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final H()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/w;->M:Luj/H;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "expandedType"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final I()Laj/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/w;->l:Laj/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final J()Lsj/o;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/w;->H:LWi/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public final M0()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lsj/w;->Q:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "typeConstructorParameters"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final N0(Ljava/util/List;Luj/H;Luj/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LEi/g0;",
            ">;",
            "Luj/H;",
            "Luj/H;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "underlyingType"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "expandedType"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LHi/j;->g:Ljava/util/List;

    .line 12
    .line 13
    iput-object p2, p0, Lsj/w;->L:Luj/H;

    .line 14
    .line 15
    iput-object p3, p0, Lsj/w;->M:Luj/H;

    .line 16
    .line 17
    invoke-static {p0}, LEi/k0;->g(LEi/i;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lsj/w;->Q:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {p0}, Lsj/w;->r()LEi/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, LEi/e;->W()Lnj/l;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    :cond_0
    sget-object p1, Lnj/l$b;->b:Lnj/l$b;

    .line 36
    .line 37
    :cond_1
    new-instance p2, LHi/h;

    .line 38
    .line 39
    const/4 p3, 0x0

    .line 40
    invoke-direct {p2, p0, p3}, LHi/h;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    sget-object p3, Luj/m0;->a:Lwj/i;

    .line 44
    .line 45
    invoke-static {p0}, Lwj/l;->f(LEi/k;)Z

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    if-eqz p3, :cond_2

    .line 50
    .line 51
    sget-object p1, Lwj/k;->UNABLE_TO_SUBSTITUTE_TYPE:Lwj/k;

    .line 52
    .line 53
    invoke-virtual {p0}, LHi/j;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    filled-new-array {p2}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-static {p1, p2}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-virtual {p0}, LHi/j;->i()Luj/Y;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-static {p3, p1, p2}, Luj/m0;->l(Luj/Y;Lnj/l;Loi/l;)Luj/H;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    :goto_0
    iput-object p1, p0, Lsj/w;->T:Luj/H;

    .line 75
    .line 76
    return-void
.end method

.method public final b(Luj/k0;)LEi/l;
    .locals 12

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Luj/k0;->a:Luj/g0;

    .line 7
    .line 8
    invoke-virtual {v0}, Luj/g0;->e()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance v1, Lsj/w;

    .line 16
    .line 17
    invoke-virtual {p0}, LHi/t;->d()LEi/k;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const-string v0, "getContainingDeclaration(...)"

    .line 22
    .line 23
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LCk/b0;->getAnnotations()LFi/g;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    const-string v0, "<get-annotations>(...)"

    .line 31
    .line 32
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LHi/s;->getName()Ldj/f;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const-string v0, "getName(...)"

    .line 40
    .line 41
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, LHi/j;->e:Ltj/c;

    .line 45
    .line 46
    iget-object v8, p0, Lsj/w;->l:Laj/c;

    .line 47
    .line 48
    iget-object v9, p0, Lsj/w;->x:Laj/g;

    .line 49
    .line 50
    iget-object v6, p0, LHi/j;->f:LEi/p;

    .line 51
    .line 52
    iget-object v7, p0, Lsj/w;->k:LYi/q;

    .line 53
    .line 54
    iget-object v10, p0, Lsj/w;->y:Laj/h;

    .line 55
    .line 56
    iget-object v11, p0, Lsj/w;->H:LWi/p;

    .line 57
    .line 58
    invoke-direct/range {v1 .. v11}, Lsj/w;-><init>(Ltj/c;LEi/k;LFi/g;Ldj/f;LEi/p;LYi/q;Laj/c;Laj/g;Laj/h;LWi/p;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, LHi/j;->n()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p0}, Lsj/w;->s0()Luj/H;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    sget-object v3, Luj/p0;->INVARIANT:Luj/p0;

    .line 70
    .line 71
    invoke-virtual {p1, v2, v3}, Luj/k0;->h(Luj/z;Luj/p0;)Luj/z;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-static {v2}, Luj/i0;->a(Luj/z;)Luj/H;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {p0}, Lsj/w;->H()Luj/H;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p1, p0, v3}, Luj/k0;->h(Luj/z;Luj/p0;)Luj/z;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-static {p0}, Luj/i0;->a(Luj/z;)Luj/H;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {v1, v0, v2, p0}, Lsj/w;->N0(Ljava/util/List;Luj/H;Luj/H;)V

    .line 92
    .line 93
    .line 94
    return-object v1
.end method

.method public final d0()Lej/p;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/w;->k:LYi/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public final m()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/w;->T:Luj/H;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "defaultTypeImpl"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final r()LEi/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lsj/w;->H()Luj/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lg1/c;->l(Luj/z;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lsj/w;->H()Luj/H;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Luj/z;->n0()Luj/Y;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Luj/Y;->d()LEi/h;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    instance-of v0, p0, LEi/e;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    check-cast p0, LEi/e;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 32
    return-object p0
.end method

.method public final s0()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/w;->L:Luj/H;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "underlyingType"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method
