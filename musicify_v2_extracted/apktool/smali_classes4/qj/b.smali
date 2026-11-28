.class public abstract Lqj/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEi/O;


# instance fields
.field public final a:Ltj/c;

.field public final b:LJi/g;

.field public final c:LHi/N;

.field public d:Lqj/l;

.field public final e:Ltj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/h<",
            "Ldj/c;",
            "LEi/I;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ltj/c;LJi/g;LHi/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqj/b;->a:Ltj/c;

    .line 5
    .line 6
    iput-object p2, p0, Lqj/b;->b:LJi/g;

    .line 7
    .line 8
    iput-object p3, p0, Lqj/b;->c:LHi/N;

    .line 9
    .line 10
    new-instance p2, LVi/p;

    .line 11
    .line 12
    const/4 p3, 0x1

    .line 13
    invoke-direct {p2, p0, p3}, LVi/p;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lqj/b;->e:Ltj/h;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(Ldj/c;)Z
    .locals 3

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lqj/b;->e:Ltj/h;

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Ltj/c$j;

    .line 10
    .line 11
    iget-object v1, v1, Ltj/c$j;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    sget-object v2, Ltj/c$l;->COMPUTING:Ltj/c$l;

    .line 20
    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, LEi/I;

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    check-cast p0, LDi/x;

    .line 31
    .line 32
    iget-object v0, p0, Lqj/b;->b:LJi/g;

    .line 33
    .line 34
    sget-object v1, LBi/s;->k:Ldj/f;

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Ldj/c;->c(Ldj/f;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    move-object v0, v2

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    sget-object v1, Lrj/a;->m:Lrj/a;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-static {p1}, Lrj/a;->a(Ldj/c;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iget-object v0, v0, LJi/g;->b:Lrj/d;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    invoke-static {v1}, Lrj/d;->a(Ljava/lang/String;)Ljava/io/InputStream;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :goto_0
    if-eqz v0, :cond_2

    .line 64
    .line 65
    iget-object v1, p0, Lqj/b;->a:Ltj/c;

    .line 66
    .line 67
    iget-object p0, p0, Lqj/b;->c:LHi/N;

    .line 68
    .line 69
    invoke-static {p1, v1, p0, v0}, Lrj/c$a;->a(Ldj/c;Ltj/c;LEi/D;Ljava/io/InputStream;)Lrj/c;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    move-object p0, v2

    .line 75
    :goto_1
    if-nez p0, :cond_3

    .line 76
    .line 77
    const/4 p0, 0x1

    .line 78
    return p0

    .line 79
    :cond_3
    const/4 p0, 0x0

    .line 80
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
            "LEi/I;",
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
    iget-object p0, p0, Lqj/b;->e:Ltj/h;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, Lbi/o;->u(Ljava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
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
    iget-object p0, p0, Lqj/b;->e:Ltj/h;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p2, p0}, LB3/h;->e(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final s(Ldj/c;Loi/l;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/c;",
            "Loi/l<",
            "-",
            "Ldj/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Collection<",
            "Ldj/c;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "fqName"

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
