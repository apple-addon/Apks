.class public LG3/u$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG3/t$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG3/u;->A2(LG3/t;)LG3/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LG3/u;


# direct methods
.method public constructor <init>(LG3/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public A()LZ3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v0, v0, LG3/u;->b:LZ3/n;

    .line 4
    .line 5
    return-object v0
.end method

.method public B(Lcom/fasterxml/jackson/core/l$a;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->p1(Lcom/fasterxml/jackson/core/l$a;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public a(LG3/h;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->k1(LG3/h;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(LW3/h;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v1, v0, LG3/u;->i:LW3/r;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LW3/r;->f(LW3/h;)LW3/r;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, v0, LG3/u;->i:LW3/r;

    .line 10
    .line 11
    return-void
.end method

.method public c(LJ3/g;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v0, v0, LG3/u;->k:LJ3/m;

    .line 4
    .line 5
    iget-object v0, v0, LG3/g;->c:LJ3/p;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LJ3/p;->r(LJ3/g;)LJ3/p;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 12
    .line 13
    iget-object v1, v0, LG3/u;->k:LJ3/m;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, LJ3/m;->v1(LJ3/p;)LJ3/m;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, v0, LG3/u;->k:LJ3/m;

    .line 20
    .line 21
    return-void
.end method

.method public d()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/u;->version()Lcom/fasterxml/jackson/core/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e(LG3/z;)V
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->j3(LG3/z;)LG3/u;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(LW3/s;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v1, v0, LG3/u;->i:LW3/r;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LW3/r;->e(LW3/s;)LW3/r;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, v0, LG3/u;->i:LW3/r;

    .line 10
    .line 11
    return-void
.end method

.method public g(LJ3/r;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v0, v0, LG3/u;->k:LJ3/m;

    .line 4
    .line 5
    iget-object v0, v0, LG3/g;->c:LJ3/p;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LJ3/p;->q(LJ3/r;)LJ3/p;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 12
    .line 13
    iget-object v1, v0, LG3/u;->k:LJ3/m;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, LJ3/m;->v1(LJ3/p;)LJ3/m;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, v0, LG3/u;->k:LJ3/m;

    .line 20
    .line 21
    return-void
.end method

.method public h()Lcom/fasterxml/jackson/core/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<C:",
            "Lcom/fasterxml/jackson/core/s;",
            ">()TC;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public i(LG3/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v0, v0, LG3/u;->k:LJ3/m;

    .line 4
    .line 5
    iget-object v0, v0, LG3/g;->c:LJ3/p;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LJ3/p;->o(LG3/a;)LJ3/p;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 12
    .line 13
    iget-object v1, v0, LG3/u;->k:LJ3/m;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, LJ3/m;->v1(LJ3/p;)LJ3/m;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, v0, LG3/u;->k:LJ3/m;

    .line 20
    .line 21
    return-void
.end method

.method public j(LW3/s;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v1, v0, LG3/u;->i:LW3/r;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LW3/r;->d(LW3/s;)LW3/r;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, v0, LG3/u;->i:LW3/r;

    .line 10
    .line 11
    return-void
.end method

.method public varargs k([Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->G2([Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l(Lcom/fasterxml/jackson/core/f$a;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->n1(Lcom/fasterxml/jackson/core/f$a;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public m(Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/u;->V(Ljava/lang/Class;Ljava/lang/Class;)LG3/u;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LG3/D;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->m1(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public o(LJ3/z;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v0, v0, LG3/u;->k:LJ3/m;

    .line 4
    .line 5
    iget-object v0, v0, LG3/g;->c:LJ3/p;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LJ3/p;->s(LJ3/z;)LJ3/p;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 12
    .line 13
    iget-object v1, v0, LG3/u;->k:LJ3/m;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, LJ3/m;->v1(LJ3/p;)LJ3/m;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, v0, LG3/u;->k:LJ3/m;

    .line 20
    .line 21
    return-void
.end method

.method public p(LG3/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v1, v0, LG3/u;->j:LG3/f;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LI3/j;->A0(LG3/b;)LI3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, LG3/f;

    .line 10
    .line 11
    iput-object v1, v0, LG3/u;->j:LG3/f;

    .line 12
    .line 13
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 14
    .line 15
    iget-object v1, v0, LG3/u;->g:LG3/C;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, LI3/j;->A0(LG3/b;)LI3/j;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LG3/C;

    .line 22
    .line 23
    iput-object p1, v0, LG3/u;->g:LG3/C;

    .line 24
    .line 25
    return-void
.end method

.method public q(LJ3/q;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v0, v0, LG3/u;->k:LJ3/m;

    .line 4
    .line 5
    iget-object v0, v0, LG3/g;->c:LJ3/p;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LJ3/p;->p(LJ3/q;)LJ3/p;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 12
    .line 13
    iget-object v1, v0, LG3/u;->k:LJ3/m;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, LJ3/m;->v1(LJ3/p;)LJ3/m;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, v0, LG3/u;->k:LJ3/m;

    .line 20
    .line 21
    return-void
.end method

.method public r(Ljava/lang/Class;)LI3/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LI3/k;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->d0(Ljava/lang/Class;)LI3/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public s(LZ3/o;)V
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v0, v0, LG3/u;->b:LZ3/n;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LZ3/n;->q0(LZ3/o;)LZ3/n;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/u;->p3(LZ3/n;)LG3/u;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public t(LJ3/n;)V
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->U(LJ3/n;)LG3/u;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public u(Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/Class<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->D2(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v(LO3/t;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v1, v0, LG3/u;->j:LG3/f;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LI3/j;->m0(LO3/t;)LI3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, LG3/f;

    .line 10
    .line 11
    iput-object v1, v0, LG3/u;->j:LG3/f;

    .line 12
    .line 13
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 14
    .line 15
    iget-object v1, v0, LG3/u;->g:LG3/C;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, LI3/j;->m0(LO3/t;)LI3/j;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LG3/C;

    .line 22
    .line 23
    iput-object p1, v0, LG3/u;->g:LG3/C;

    .line 24
    .line 25
    return-void
.end method

.method public w(Lcom/fasterxml/jackson/core/i$b;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->o1(Lcom/fasterxml/jackson/core/i$b;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public x(LG3/q;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->l1(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public varargs y([LS3/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->E2([LS3/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(LG3/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 2
    .line 3
    iget-object v1, v0, LG3/u;->j:LG3/f;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LI3/j;->x0(LG3/b;)LI3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, LG3/f;

    .line 10
    .line 11
    iput-object v1, v0, LG3/u;->j:LG3/f;

    .line 12
    .line 13
    iget-object v0, p0, LG3/u$a;->a:LG3/u;

    .line 14
    .line 15
    iget-object v1, v0, LG3/u;->g:LG3/C;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, LI3/j;->x0(LG3/b;)LI3/j;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LG3/C;

    .line 22
    .line 23
    iput-object p1, v0, LG3/u;->g:LG3/C;

    .line 24
    .line 25
    return-void
.end method
