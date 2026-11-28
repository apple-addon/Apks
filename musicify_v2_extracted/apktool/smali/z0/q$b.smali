.class public final Lz0/q$b;
.super Lz0/x;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz0/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:J

.field public final b:Z

.field public final c:Z

.field public d:Ljava/util/HashSet;

.field public final e:Ljava/util/LinkedHashSet;

.field public final f:Lz0/C0;

.field public final synthetic g:Lz0/q;


# direct methods
.method public constructor <init>(Lz0/q;JZZLcom/google/android/gms/internal/measurement/t2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZZ",
            "Lcom/google/android/gms/internal/measurement/t2;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    invoke-direct {p0}, Lz0/x;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p2, p0, Lz0/q$b;->a:J

    .line 7
    .line 8
    iput-boolean p4, p0, Lz0/q$b;->b:Z

    .line 9
    .line 10
    iput-boolean p5, p0, Lz0/q$b;->c:Z

    .line 11
    .line 12
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lz0/q$b;->e:Ljava/util/LinkedHashSet;

    .line 18
    .line 19
    sget-object p1, LH0/l;->d:LH0/l;

    .line 20
    .line 21
    sget-object p2, Lz0/a1;->a:Lz0/a1;

    .line 22
    .line 23
    new-instance p3, Lz0/C0;

    .line 24
    .line 25
    invoke-direct {p3, p1, p2}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 26
    .line 27
    .line 28
    iput-object p3, p0, Lz0/q$b;->f:Lz0/C0;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a(Lz0/L;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/L;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lz0/x;->a(Lz0/L;Loi/p;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final b(Lz0/L;Lz0/i1;Loi/p;)LF/X;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/L;",
            "Lz0/i1;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "LF/X<",
            "Lz0/S0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lz0/x;->b(Lz0/L;Lz0/i1;Loi/p;)LF/X;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final c(Lz0/p0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz0/x;->c(Lz0/p0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget v0, p0, Lz0/q;->A:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    iput v0, p0, Lz0/q;->A:I

    .line 8
    .line 9
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/x;->e()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lz0/q$b;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method public final g()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lz0/q$b;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public final h()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lz0/q$b;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final i()Lz0/w;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->h:Lz0/A;

    .line 4
    .line 5
    return-object p0
.end method

.method public final j()Lz0/J0;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->f:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lz0/J0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final k()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/x;->k()Lei/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final l()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/x;->l()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final m(Lz0/L;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object v0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    iget-object v1, p0, Lz0/q;->h:Lz0/A;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lz0/x;->m(Lz0/L;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lz0/x;->m(Lz0/L;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final n(Lz0/p0;Lz0/o0;Lz0/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/p0;",
            "Lz0/o0;",
            "Lz0/c<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lz0/x;->n(Lz0/p0;Lz0/o0;Lz0/c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final o(Lz0/p0;)Lz0/o0;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz0/x;->o(Lz0/p0;)Lz0/o0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final p(Lz0/L;Lz0/i1;LF/X;)LF/X;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/L;",
            "Lz0/i1;",
            "LF/X<",
            "Lz0/S0;",
            ">;)",
            "LF/X<",
            "Lz0/S0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lz0/x;->p(Lz0/L;Lz0/i1;LF/X;)LF/X;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final q(Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "LN0/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz0/q$b;->d:Ljava/util/HashSet;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lz0/q$b;->d:Ljava/util/HashSet;

    .line 11
    .line 12
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final r(Lz0/q;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->e:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(Lz0/S0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz0/x;->s(Lz0/S0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final t(Lz0/A;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz0/x;->t(Lz0/A;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final u(Landroidx/compose/ui/platform/c;)Lz0/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz0/x;->u(Landroidx/compose/ui/platform/c;)Lz0/f;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final v()V
    .locals 1

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget v0, p0, Lz0/q;->A:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    iput v0, p0, Lz0/q;->A:I

    .line 8
    .line 9
    return-void
.end method

.method public final w(Lz0/n;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/q$b;->d:Ljava/util/HashSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/util/Set;

    .line 20
    .line 21
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl"

    .line 22
    .line 23
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    move-object v2, p1

    .line 27
    check-cast v2, Lz0/q;

    .line 28
    .line 29
    invoke-virtual {v2}, Lz0/q;->B()LN0/e;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p0, p0, Lz0/q$b;->e:Ljava/util/LinkedHashSet;

    .line 38
    .line 39
    invoke-static {p0}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final x(Lz0/A;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q$b;->g:Lz0/q;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz0/x;->x(Lz0/A;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final y()V
    .locals 6

    .line 1
    iget-object v0, p0, Lz0/q$b;->e:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_2

    .line 8
    .line 9
    iget-object p0, p0, Lz0/q$b;->d:Ljava/util/HashSet;

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lz0/q;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Ljava/util/Set;

    .line 44
    .line 45
    invoke-virtual {v2}, Lz0/q;->B()LN0/e;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-interface {v4, v5}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
.end method
