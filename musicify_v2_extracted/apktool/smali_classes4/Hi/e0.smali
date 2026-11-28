.class public LHi/e0;
.super LHi/f0;
.source "MusicApp"

# interfaces
.implements LEi/n0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LHi/e0$a;
    }
.end annotation


# instance fields
.field public final f:I

.field public final g:Z

.field public final h:Z

.field public final j:Z

.field public final k:Luj/z;

.field public final l:LEi/n0;


# direct methods
.method public constructor <init>(LEi/a;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;)V
    .locals 6

    .line 1
    const-string v0, "containingDeclaration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "annotations"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "name"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "outType"

    .line 17
    .line 18
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "source"

    .line 22
    .line 23
    move-object/from16 v5, p11

    .line 24
    .line 25
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    move-object v0, p0

    .line 29
    move-object v1, p1

    .line 30
    move-object v2, p4

    .line 31
    move-object v3, p5

    .line 32
    move-object v4, p6

    .line 33
    invoke-direct/range {v0 .. v5}, LHi/f0;-><init>(LEi/k;LFi/g;Ldj/f;Luj/z;LEi/b0;)V

    .line 34
    .line 35
    .line 36
    iput p3, p0, LHi/e0;->f:I

    .line 37
    .line 38
    iput-boolean p7, p0, LHi/e0;->g:Z

    .line 39
    .line 40
    iput-boolean p8, p0, LHi/e0;->h:Z

    .line 41
    .line 42
    iput-boolean p9, p0, LHi/e0;->j:Z

    .line 43
    .line 44
    move-object/from16 v1, p10

    .line 45
    .line 46
    iput-object v1, p0, LHi/e0;->k:Luj/z;

    .line 47
    .line 48
    if-nez p2, :cond_0

    .line 49
    .line 50
    move-object v1, p0

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move-object v1, p2

    .line 53
    :goto_0
    iput-object v1, p0, LHi/e0;->l:LEi/n0;

    .line 54
    .line 55
    return-void
.end method


# virtual methods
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
    invoke-interface {p1, p0, p2}, LEi/m;->m(LHi/e0;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge synthetic L0()LEi/n;
    .locals 0

    .line 1
    invoke-virtual {p0}, LHi/e0;->a()LEi/n0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final N()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final bridge synthetic a()LEi/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LHi/e0;->a()LEi/n0;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic a()LEi/k;
    .locals 0

    .line 2
    invoke-virtual {p0}, LHi/e0;->a()LEi/n0;

    move-result-object p0

    return-object p0
.end method

.method public final a()LEi/n0;
    .locals 1

    .line 3
    iget-object v0, p0, LHi/e0;->l:LEi/n0;

    if-ne v0, p0, :cond_0

    return-object p0

    :cond_0
    invoke-interface {v0}, LEi/n0;->a()LEi/n0;

    move-result-object p0

    return-object p0
.end method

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
    iget-object p1, p1, Luj/k0;->a:Luj/g0;

    .line 7
    .line 8
    invoke-virtual {p1}, Luj/g0;->e()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    .line 17
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public final d()LEi/a;
    .locals 1

    .line 2
    invoke-super {p0}, LHi/t;->d()LEi/k;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LEi/a;

    return-object p0
.end method

.method public final bridge synthetic d()LEi/k;
    .locals 0

    .line 1
    invoke-virtual {p0}, LHi/e0;->d()LEi/a;

    move-result-object p0

    return-object p0
.end method

.method public final getIndex()I
    .locals 0

    .line 1
    iget p0, p0, LHi/e0;->f:I

    .line 2
    .line 3
    return p0
.end method

.method public final getVisibility()LEi/r;
    .locals 1

    .line 1
    sget-object p0, LEi/q;->f:LEi/q$i;

    .line 2
    .line 3
    const-string v0, "LOCAL"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final k()Ljava/util/Collection;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LEi/n0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LHi/e0;->d()LEi/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LEi/a;->k()Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getOverriddenDescriptors(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Ljava/lang/Iterable;

    .line 15
    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    .line 18
    const/16 v2, 0xa

    .line 19
    .line 20
    invoke-static {v0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, LEi/a;

    .line 42
    .line 43
    invoke-interface {v2}, LEi/a;->g()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iget v3, p0, LHi/e0;->f:I

    .line 48
    .line 49
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, LEi/n0;

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-object v1
.end method

.method public final bridge synthetic l0()Lij/g;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final m0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LHi/e0;->j:Z

    .line 2
    .line 3
    return p0
.end method

.method public final p0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LHi/e0;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public r0(LCi/e;Ldj/f;I)LEi/n0;
    .locals 12

    .line 1
    new-instance v0, LHi/e0;

    .line 2
    .line 3
    invoke-virtual {p0}, LCk/b0;->getAnnotations()LFi/g;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    const-string v1, "<get-annotations>(...)"

    .line 8
    .line 9
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LHi/f0;->getType()Luj/z;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    const-string v1, "getType(...)"

    .line 17
    .line 18
    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LHi/e0;->z0()Z

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    sget-object v11, LEi/b0;->a:LEi/b0$a;

    .line 26
    .line 27
    iget-boolean v9, p0, LHi/e0;->j:Z

    .line 28
    .line 29
    iget-object v10, p0, LHi/e0;->k:Luj/z;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    iget-boolean v8, p0, LHi/e0;->h:Z

    .line 33
    .line 34
    move-object v1, p1

    .line 35
    move-object v5, p2

    .line 36
    move v3, p3

    .line 37
    invoke-direct/range {v0 .. v11}, LHi/e0;-><init>(LEi/a;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public final t0()Luj/z;
    .locals 0

    .line 1
    iget-object p0, p0, LHi/e0;->k:Luj/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LHi/e0;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LHi/e0;->d()LEi/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LEi/b;

    .line 10
    .line 11
    invoke-interface {p0}, LEi/b;->getKind()LEi/b$a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget-object v0, LEi/b$a;->FAKE_OVERRIDE:LEi/b$a;

    .line 19
    .line 20
    if-eq p0, v0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method
