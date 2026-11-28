.class public La4/y;
.super LO3/s;
.source "SourceFile"


# instance fields
.field public final b:LG3/b;

.field public final c:LO3/h;

.field public final d:LG3/x;

.field public final e:LG3/y;

.field public final f:Lv3/u$b;


# direct methods
.method public constructor <init>(LG3/b;LO3/h;LG3/y;LG3/x;Lv3/u$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO3/s;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La4/y;->b:LG3/b;

    .line 5
    .line 6
    iput-object p2, p0, La4/y;->c:LO3/h;

    .line 7
    .line 8
    iput-object p3, p0, La4/y;->e:LG3/y;

    .line 9
    .line 10
    if-nez p4, :cond_0

    .line 11
    .line 12
    sget-object p4, LG3/x;->i:LG3/x;

    .line 13
    .line 14
    :cond_0
    iput-object p4, p0, La4/y;->d:LG3/x;

    .line 15
    .line 16
    iput-object p5, p0, La4/y;->f:Lv3/u$b;

    .line 17
    .line 18
    return-void
.end method

.method public static P(LI3/i;LO3/h;)La4/y;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/h;",
            ")",
            "La4/y;"
        }
    .end annotation

    .line 1
    new-instance v6, La4/y;

    .line 2
    .line 3
    invoke-virtual {p0}, LI3/i;->l()LG3/b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, LO3/a;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, LG3/y;->a(Ljava/lang/String;)LG3/y;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/4 v4, 0x0

    .line 16
    sget-object v5, LO3/s;->a:Lv3/u$b;

    .line 17
    .line 18
    move-object v0, v6

    .line 19
    move-object v2, p1

    .line 20
    invoke-direct/range {v0 .. v5}, La4/y;-><init>(LG3/b;LO3/h;LG3/y;LG3/x;Lv3/u$b;)V

    .line 21
    .line 22
    .line 23
    return-object v6
.end method

.method public static Q(LI3/i;LO3/h;LG3/y;)La4/y;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/h;",
            "LG3/y;",
            ")",
            "La4/y;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, LO3/s;->a:Lv3/u$b;

    .line 3
    .line 4
    invoke-static {p0, p1, p2, v0, v1}, La4/y;->S(LI3/i;LO3/h;LG3/y;LG3/x;Lv3/u$b;)La4/y;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static R(LI3/i;LO3/h;LG3/y;LG3/x;Lv3/u$a;)La4/y;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/h;",
            "LG3/y;",
            "LG3/x;",
            "Lv3/u$a;",
            ")",
            "La4/y;"
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_1

    .line 2
    .line 3
    sget-object v0, Lv3/u$a;->g:Lv3/u$a;

    .line 4
    .line 5
    if-ne p4, v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    invoke-static {p4, v0}, Lv3/u$b;->b(Lv3/u$a;Lv3/u$a;)Lv3/u$b;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    :goto_0
    move-object v5, p4

    .line 14
    goto :goto_2

    .line 15
    :cond_1
    :goto_1
    sget-object p4, LO3/s;->a:Lv3/u$b;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :goto_2
    new-instance p4, La4/y;

    .line 19
    .line 20
    invoke-virtual {p0}, LI3/i;->l()LG3/b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    move-object v0, p4

    .line 25
    move-object v2, p1

    .line 26
    move-object v3, p2

    .line 27
    move-object v4, p3

    .line 28
    invoke-direct/range {v0 .. v5}, La4/y;-><init>(LG3/b;LO3/h;LG3/y;LG3/x;Lv3/u$b;)V

    .line 29
    .line 30
    .line 31
    return-object p4
.end method

.method public static S(LI3/i;LO3/h;LG3/y;LG3/x;Lv3/u$b;)La4/y;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/h;",
            "LG3/y;",
            "LG3/x;",
            "Lv3/u$b;",
            ")",
            "La4/y;"
        }
    .end annotation

    .line 1
    new-instance v6, La4/y;

    .line 2
    .line 3
    invoke-virtual {p0}, LI3/i;->l()LG3/b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v0, v6

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    invoke-direct/range {v0 .. v5}, La4/y;-><init>(LG3/b;LO3/h;LG3/y;LG3/x;Lv3/u$b;)V

    .line 13
    .line 14
    .line 15
    return-object v6
.end method


# virtual methods
.method public B()LO3/h;
    .locals 1

    .line 1
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public C()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {v0}, LO3/a;->h()LG3/j;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public D()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-class v0, Ljava/lang/Object;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-virtual {v0}, LO3/a;->g()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public E()LO3/i;
    .locals 2

    .line 1
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 2
    .line 3
    instance-of v1, v0, LO3/i;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LO3/i;

    .line 8
    .line 9
    invoke-virtual {v0}, LO3/i;->D()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 17
    .line 18
    check-cast v0, LO3/i;

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return-object v0
.end method

.method public F()Z
    .locals 1

    .line 1
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 2
    .line 3
    instance-of v0, v0, LO3/l;

    .line 4
    .line 5
    return v0
.end method

.method public G()Z
    .locals 1

    .line 1
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 2
    .line 3
    instance-of v0, v0, LO3/f;

    .line 4
    .line 5
    return v0
.end method

.method public H()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, La4/y;->x()LO3/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public I(LG3/y;)Z
    .locals 1

    .line 1
    iget-object v0, p0, La4/y;->e:LG3/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/y;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public J()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, La4/y;->E()LO3/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public K()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public L()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public N(LG3/y;)LO3/s;
    .locals 7

    .line 1
    iget-object v0, p0, La4/y;->e:LG3/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/y;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, La4/y;

    .line 11
    .line 12
    iget-object v2, p0, La4/y;->b:LG3/b;

    .line 13
    .line 14
    iget-object v3, p0, La4/y;->c:LO3/h;

    .line 15
    .line 16
    iget-object v5, p0, La4/y;->d:LG3/x;

    .line 17
    .line 18
    iget-object v6, p0, La4/y;->f:Lv3/u$b;

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    move-object v4, p1

    .line 22
    invoke-direct/range {v1 .. v6}, La4/y;-><init>(LG3/b;LO3/h;LG3/y;LG3/x;Lv3/u$b;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public O(Ljava/lang/String;)LO3/s;
    .locals 7

    .line 1
    iget-object v0, p0, La4/y;->e:LG3/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/y;->g(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, La4/y;->e:LG3/y;

    .line 10
    .line 11
    invoke-virtual {v0}, LG3/y;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance v0, La4/y;

    .line 19
    .line 20
    iget-object v2, p0, La4/y;->b:LG3/b;

    .line 21
    .line 22
    iget-object v3, p0, La4/y;->c:LO3/h;

    .line 23
    .line 24
    new-instance v4, LG3/y;

    .line 25
    .line 26
    invoke-direct {v4, p1}, LG3/y;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v5, p0, La4/y;->d:LG3/x;

    .line 30
    .line 31
    iget-object v6, p0, La4/y;->f:Lv3/u$b;

    .line 32
    .line 33
    move-object v1, v0

    .line 34
    invoke-direct/range {v1 .. v6}, La4/y;-><init>(LG3/b;LO3/h;LG3/y;LG3/x;Lv3/u$b;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public T(Lv3/u$b;)LO3/s;
    .locals 7

    .line 1
    iget-object v0, p0, La4/y;->f:Lv3/u$b;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, La4/y;

    .line 7
    .line 8
    iget-object v2, p0, La4/y;->b:LG3/b;

    .line 9
    .line 10
    iget-object v3, p0, La4/y;->c:LO3/h;

    .line 11
    .line 12
    iget-object v4, p0, La4/y;->e:LG3/y;

    .line 13
    .line 14
    iget-object v5, p0, La4/y;->d:LG3/x;

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    move-object v6, p1

    .line 18
    invoke-direct/range {v1 .. v6}, La4/y;-><init>(LG3/b;LO3/h;LG3/y;LG3/x;Lv3/u$b;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public U(LG3/x;)LO3/s;
    .locals 7

    .line 1
    iget-object v0, p0, La4/y;->d:LG3/x;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, La4/y;

    .line 11
    .line 12
    iget-object v2, p0, La4/y;->b:LG3/b;

    .line 13
    .line 14
    iget-object v3, p0, La4/y;->c:LO3/h;

    .line 15
    .line 16
    iget-object v4, p0, La4/y;->e:LG3/y;

    .line 17
    .line 18
    iget-object v6, p0, La4/y;->f:Lv3/u$b;

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    move-object v5, p1

    .line 22
    invoke-direct/range {v1 .. v6}, La4/y;-><init>(LG3/b;LO3/h;LG3/y;LG3/x;Lv3/u$b;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public c()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, La4/y;->e:LG3/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMetadata()LG3/x;
    .locals 1

    .line 1
    iget-object v0, p0, La4/y;->d:LG3/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La4/y;->e:LG3/y;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/y;->d()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i()LG3/y;
    .locals 2

    .line 1
    iget-object v0, p0, La4/y;->b:LG3/b;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, La4/y;->c:LO3/h;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0, v1}, LG3/b;->v0(LO3/a;)LG3/y;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method

.method public m()Lv3/u$b;
    .locals 1

    .line 1
    iget-object v0, p0, La4/y;->f:Lv3/u$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()LO3/l;
    .locals 2

    .line 1
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 2
    .line 3
    instance-of v1, v0, LO3/l;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LO3/l;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public v()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LO3/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, La4/y;->t()LO3/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, La4/h;->n()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public w()LO3/f;
    .locals 2

    .line 1
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 2
    .line 3
    instance-of v1, v0, LO3/f;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LO3/f;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public x()LO3/i;
    .locals 2

    .line 1
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 2
    .line 3
    instance-of v1, v0, LO3/i;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LO3/i;

    .line 8
    .line 9
    invoke-virtual {v0}, LO3/i;->D()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, La4/y;->c:LO3/h;

    .line 16
    .line 17
    check-cast v0, LO3/i;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method

.method public y()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, La4/y;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
