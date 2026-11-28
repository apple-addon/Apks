.class public final Lwj/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEi/U;


# instance fields
.field public final synthetic a:LHi/T;


# direct methods
.method public constructor <init>()V
    .locals 14

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lwj/l;->a:Lwj/l;

    .line 5
    .line 6
    sget-object v1, Lwj/l;->c:Lwj/a;

    .line 7
    .line 8
    sget-object v2, LEi/B;->OPEN:LEi/B;

    .line 9
    .line 10
    sget-object v3, LEi/q;->e:LEi/q$h;

    .line 11
    .line 12
    sget-object v0, Lwj/b;->ERROR_PROPERTY:Lwj/b;

    .line 13
    .line 14
    invoke-virtual {v0}, Lwj/b;->a()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Ldj/f;->q(Ljava/lang/String;)Ldj/f;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    sget-object v6, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 23
    .line 24
    sget-object v7, LEi/b0;->a:LEi/b0$a;

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-static/range {v1 .. v7}, LHi/T;->O0(LEi/e;LEi/B;LEi/q$h;ZLdj/f;LEi/b$a;LEi/b0;)LHi/T;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    sget-object v9, Lwj/l;->e:Lwj/i;

    .line 32
    .line 33
    sget-object v10, Lbi/x;->a:Lbi/x;

    .line 34
    .line 35
    const/4 v12, 0x0

    .line 36
    const/4 v11, 0x0

    .line 37
    move-object v13, v10

    .line 38
    invoke-virtual/range {v8 .. v13}, LHi/T;->S0(Luj/z;Ljava/util/List;LEi/X;LHi/W;Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    iput-object v8, p0, Lwj/f;->a:LHi/T;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final C()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-boolean p0, p0, LHi/T;->T:Z

    .line 4
    .line 5
    return p0
.end method

.method public final C0(Ljava/util/Collection;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "LEi/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iput-object p1, p0, LHi/T;->l:Ljava/util/Collection;

    .line 4
    .line 5
    return-void
.end method

.method public final D0(LEi/m;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LEi/m<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0, p2}, LEi/m;->i(LHi/T;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final E(LEi/e;LEi/B;LEi/p;LEi/b$a;)LEi/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LHi/T;->N0(LEi/e;LEi/B;LEi/p;LEi/b$a;)LHi/T;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final L()LEi/X;
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-object p0, p0, LHi/T;->V:LEi/X;

    .line 4
    .line 5
    return-object p0
.end method

.method public final N()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-boolean p0, p0, LHi/g0;->f:Z

    .line 4
    .line 5
    return p0
.end method

.method public final O()LEi/X;
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-object p0, p0, LHi/T;->W:LHi/W;

    .line 4
    .line 5
    return-object p0
.end method

.method public final P()LHi/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-object p0, p0, LHi/T;->b0:LHi/A;

    .line 4
    .line 5
    return-object p0
.end method

.method public final X()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public final a()LEi/U;
    .locals 1

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    invoke-virtual {p0}, LHi/T;->a()LEi/U;

    move-result-object p0

    const-string v0, "getOriginal(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final bridge synthetic a()LEi/a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lwj/f;->a()LEi/U;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic a()LEi/b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lwj/f;->a()LEi/U;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic a()LEi/k;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lwj/f;->a()LEi/U;

    move-result-object p0

    return-object p0
.end method

.method public final b(Luj/k0;)LEi/U;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lwj/f;->a:LHi/T;

    invoke-virtual {p0, p1}, LHi/T;->b(Luj/k0;)LEi/U;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic b(Luj/k0;)LEi/l;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lwj/f;->b(Luj/k0;)LEi/U;

    move-result-object p0

    return-object p0
.end method

.method public final d()LEi/k;
    .locals 1

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/t;->d()LEi/k;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getContainingDeclaration(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final e()LEi/W;
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-object p0, p0, LHi/T;->Z:LHi/V;

    .line 4
    .line 5
    return-object p0
.end method

.method public final e0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public final g()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/n0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/f0;->g()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 7
    .line 8
    const-string v0, "getValueParameters(...)"

    .line 9
    .line 10
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public final g0(LEi/a$a;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "LEi/a$a<",
            "TV;>;)TV;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public final getAnnotations()LFi/g;
    .locals 1

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LCk/b0;->getAnnotations()LFi/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "<get-annotations>(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getGetter()LHi/U;
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-object p0, p0, LHi/T;->Y:LHi/U;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getKind()LEi/b$a;
    .locals 1

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/T;->getKind()LEi/b$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getKind(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getName()Ldj/f;
    .locals 1

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/s;->getName()Ldj/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getName(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getReturnType()Luj/z;
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/T;->getReturnType()Luj/z;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getType()Luj/z;
    .locals 1

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/f0;->getType()Luj/z;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getType(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getTypeParameters()Ljava/util/List;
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
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/T;->getTypeParameters()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getVisibility()LEi/r;
    .locals 1

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/T;->getVisibility()LEi/r;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getVisibility(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final h()LEi/b0;
    .locals 1

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/t;->h()LEi/b0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSource(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final h0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-boolean p0, p0, LHi/T;->M:Z

    .line 4
    .line 5
    return p0
.end method

.method public final isConst()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-boolean p0, p0, LHi/T;->L:Z

    .line 4
    .line 5
    return p0
.end method

.method public final isExternal()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/T;->isExternal()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final k()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "+",
            "LEi/U;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/T;->k()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getOverriddenDescriptors(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final l0()Lij/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lij/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/g0;->l0()Lij/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final p()LEi/B;
    .locals 1

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/T;->p()LEi/B;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getModality(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final v()Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/T;->v()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final v0()LHi/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-object p0, p0, LHi/T;->a0:LHi/A;

    .line 4
    .line 5
    return-object p0
.end method

.method public final w0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/X;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    invoke-virtual {p0}, LHi/T;->w0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getContextReceiverParameters(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final x0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lwj/f;->a:LHi/T;

    .line 2
    .line 3
    iget-boolean p0, p0, LHi/T;->H:Z

    .line 4
    .line 5
    return p0
.end method
