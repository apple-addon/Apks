.class public final LRi/C;
.super LRi/U;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRi/C$a;,
        LRi/C$b;
    }
.end annotation


# instance fields
.field public final n:LUi/t;

.field public final o:LRi/z;

.field public final p:Ltj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/j<",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final q:Ltj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/h<",
            "LRi/C$a;",
            "LEi/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQi/i;LUi/t;LRi/z;)V
    .locals 1

    .line 1
    const-string v0, "ownerDescriptor"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, LRi/L;-><init>(LQi/i;LRi/v;)V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, LRi/C;->n:LUi/t;

    .line 11
    .line 12
    iput-object p3, p0, LRi/C;->o:LRi/z;

    .line 13
    .line 14
    iget-object p2, p1, LQi/i;->a:LQi/c;

    .line 15
    .line 16
    iget-object p2, p2, LQi/c;->a:Ltj/c;

    .line 17
    .line 18
    new-instance p3, LRi/A;

    .line 19
    .line 20
    invoke-direct {p3, p1, p0}, LRi/A;-><init>(LQi/i;LRi/C;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    new-instance v0, Ltj/c$f;

    .line 27
    .line 28
    invoke-direct {v0, p2, p3}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LRi/C;->p:Ltj/j;

    .line 32
    .line 33
    new-instance p3, LRi/B;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-direct {p3, p0, v0, p1}, LRi/B;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, p3}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, LRi/C;->q:Ltj/h;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final b(Ldj/f;LMi/c;)Ljava/util/Collection;
    .locals 0

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "location"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 12
    .line 13
    return-object p0
.end method

.method public final d(Lnj/d;Loi/l;)Ljava/util/Collection;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnj/d;",
            "Loi/l<",
            "-",
            "Ldj/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Collection<",
            "LEi/k;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lnj/d;->l:I

    .line 7
    .line 8
    sget v1, Lnj/d;->e:I

    .line 9
    .line 10
    or-int/2addr v0, v1

    .line 11
    invoke-virtual {p1, v0}, Lnj/d;->a(I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    iget-object p0, p0, LRi/L;->d:Ltj/i;

    .line 21
    .line 22
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Ljava/lang/Iterable;

    .line 27
    .line 28
    new-instance p1, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    move-object v1, v0

    .line 48
    check-cast v1, LEi/k;

    .line 49
    .line 50
    instance-of v2, v1, LEi/e;

    .line 51
    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    check-cast v1, LEi/e;

    .line 55
    .line 56
    invoke-interface {v1}, LEi/k;->getName()Ldj/f;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const-string v2, "getName(...)"

    .line 61
    .line 62
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    return-object p1
.end method

.method public final g(Ldj/f;LMi/a;)LEi/h;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-virtual {p0, p1, p2}, LRi/C;->v(Ldj/f;LUi/g;)LEi/e;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final h(Lnj/d;Lnj/k;)Ljava/util/Set;
    .locals 1

    .line 1
    const-string v0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lnj/d;->e:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lnj/d;->a(I)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    iget-object p1, p0, LRi/C;->p:Ltj/j;

    .line 18
    .line 19
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/util/Set;

    .line 24
    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    check-cast p1, Ljava/lang/Iterable;

    .line 28
    .line 29
    new-instance p0, Ljava/util/HashSet;

    .line 30
    .line 31
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_1

    .line 43
    .line 44
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {p2}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p0, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    return-object p0

    .line 59
    :cond_2
    if-nez p2, :cond_3

    .line 60
    .line 61
    sget-object p2, LDj/b;->a:LDj/b;

    .line 62
    .line 63
    :cond_3
    iget-object p0, p0, LRi/C;->n:LUi/t;

    .line 64
    .line 65
    invoke-interface {p0, p2}, LUi/t;->B(Loi/l;)V

    .line 66
    .line 67
    .line 68
    new-instance p0, Ljava/util/LinkedHashSet;

    .line 69
    .line 70
    invoke-direct {p0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 71
    .line 72
    .line 73
    sget-object p1, Lbi/w;->a:Lbi/w;

    .line 74
    .line 75
    :cond_4
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    if-eqz p2, :cond_6

    .line 80
    .line 81
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    check-cast p2, LUi/g;

    .line 86
    .line 87
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    sget-object v0, LUi/B;->SOURCE:LUi/B;

    .line 91
    .line 92
    if-nez v0, :cond_5

    .line 93
    .line 94
    const/4 p2, 0x0

    .line 95
    goto :goto_2

    .line 96
    :cond_5
    invoke-interface {p2}, LUi/s;->getName()Ldj/f;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    :goto_2
    if-eqz p2, :cond_4

    .line 101
    .line 102
    invoke-interface {p0, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_6
    return-object p0
.end method

.method public final i(Lnj/d;Lnj/k;)Ljava/util/Set;
    .locals 0

    .line 1
    const-string p0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 7
    .line 8
    return-object p0
.end method

.method public final k()LRi/c;
    .locals 0

    .line 1
    sget-object p0, LRi/c$a;->a:LRi/c$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final m(Ljava/util/LinkedHashSet;Ldj/f;)V
    .locals 0

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o(Lnj/d;)Ljava/util/Set;
    .locals 0

    .line 1
    const-string p0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 7
    .line 8
    return-object p0
.end method

.method public final q()LEi/k;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/C;->o:LRi/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public final v(Ldj/f;LUi/g;)LEi/e;
    .locals 2

    .line 1
    sget-object v0, Ldj/h;->a:Ldj/f;

    .line 2
    .line 3
    const-string v0, "name"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ldj/f;->e()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "asString(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_1

    .line 22
    .line 23
    iget-boolean v0, p1, Ldj/f;->b:Z

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, LRi/C;->p:Ltj/j;

    .line 28
    .line 29
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/util/Set;

    .line 34
    .line 35
    if-nez p2, :cond_0

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p1}, Ldj/f;->e()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance v0, LRi/C$a;

    .line 51
    .line 52
    invoke-direct {v0, p1, p2}, LRi/C$a;-><init>(Ldj/f;LUi/g;)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, LRi/C;->q:Ltj/h;

    .line 56
    .line 57
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, LEi/e;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 65
    return-object p0
.end method

.method public final w()Lcj/e;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/L;->b:LQi/i;

    .line 2
    .line 3
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 4
    .line 5
    iget-object p0, p0, LQi/c;->d:LWi/m;

    .line 6
    .line 7
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget-object p0, p0, Lqj/l;->c:Lqj/m;

    .line 12
    .line 13
    invoke-static {p0}, LBf/d;->d(Lqj/m;)Lcj/e;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
