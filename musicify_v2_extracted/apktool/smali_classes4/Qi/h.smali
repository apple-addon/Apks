.class public final LQi/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEi/O;


# instance fields
.field public final a:LQi/i;

.field public final b:Ltj/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/a<",
            "Ldj/c;",
            "LRi/z;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQi/c;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LQi/i;

    .line 5
    .line 6
    sget-object v1, LQi/k$a;->a:LQi/k$a;

    .line 7
    .line 8
    new-instance v2, Lai/g;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v2, v3}, Lai/g;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p1, v1, v2}, LQi/i;-><init>(LQi/c;LQi/k;Lai/k;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LQi/h;->a:LQi/i;

    .line 18
    .line 19
    iget-object p1, p1, LQi/c;->a:Ltj/c;

    .line 20
    .line 21
    invoke-virtual {p1}, Ltj/c;->d()Ltj/c$b;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, LQi/h;->b:Ltj/a;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(Ldj/c;)Z
    .locals 1

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LQi/h;->a:LQi/i;

    .line 7
    .line 8
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 9
    .line 10
    iget-object p0, p0, LQi/c;->b:LJi/d;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    new-instance p0, LKi/D;

    .line 16
    .line 17
    invoke-direct {p0, p1}, LKi/D;-><init>(Ldj/c;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final b(Ldj/c;)Ljava/util/List;
    .locals 1
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/c;",
            ")",
            "Ljava/util/List<",
            "LRi/z;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LQi/h;->d(Ldj/c;)LRi/z;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final c(Ldj/c;Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LQi/h;->d(Ldj/c;)LRi/z;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p2, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final d(Ldj/c;)LRi/z;
    .locals 2

    .line 1
    iget-object v0, p0, LQi/h;->a:LQi/i;

    .line 2
    .line 3
    iget-object v0, v0, LQi/i;->a:LQi/c;

    .line 4
    .line 5
    iget-object v0, v0, LQi/c;->b:LJi/d;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string v0, "fqName"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, LKi/D;

    .line 16
    .line 17
    invoke-direct {v0, p1}, LKi/D;-><init>(Ldj/c;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, LQi/g;

    .line 21
    .line 22
    invoke-direct {v1, p0, v0}, LQi/g;-><init>(LQi/h;LUi/t;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LQi/h;->b:Ltj/a;

    .line 26
    .line 27
    check-cast p0, Ltj/c$b;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    new-instance v0, Ltj/c$e;

    .line 33
    .line 34
    invoke-direct {v0, p1, v1}, Ltj/c$e;-><init>(Ldj/c;Loi/a;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Ltj/c$j;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    check-cast p0, LRi/z;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_0
    const/4 p0, 0x3

    .line 47
    invoke-static {p0}, Ltj/c$b;->a(I)V

    .line 48
    .line 49
    .line 50
    const/4 p0, 0x0

    .line 51
    throw p0
.end method

.method public final s(Ldj/c;Loi/l;)Ljava/util/Collection;
    .locals 0

    .line 1
    const-string p2, "fqName"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LQi/h;->d(Ldj/c;)LRi/z;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iget-object p0, p0, LRi/z;->x:Ltj/i;

    .line 11
    .line 12
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/util/List;

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 21
    .line 22
    :cond_0
    check-cast p0, Ljava/util/Collection;

    .line 23
    .line 24
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "LazyJavaPackageFragmentProvider of module "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LQi/h;->a:LQi/i;

    .line 9
    .line 10
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 11
    .line 12
    iget-object p0, p0, LQi/c;->o:LHi/N;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
