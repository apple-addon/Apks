.class public final LQi/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LFi/g;


# instance fields
.field public final a:LQi/i;

.field public final b:LUi/d;

.field public final c:Z

.field public final d:Ltj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/h<",
            "LUi/a;",
            "LFi/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQi/i;LUi/d;Z)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "annotationOwner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LQi/f;->a:LQi/i;

    .line 15
    .line 16
    iput-object p2, p0, LQi/f;->b:LUi/d;

    .line 17
    .line 18
    iput-boolean p3, p0, LQi/f;->c:Z

    .line 19
    .line 20
    iget-object p1, p1, LQi/i;->a:LQi/c;

    .line 21
    .line 22
    iget-object p1, p1, LQi/c;->a:Ltj/c;

    .line 23
    .line 24
    new-instance p2, LQi/e;

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-direct {p2, p0, p3}, LQi/e;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LQi/f;->d:Ltj/h;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final c0(Ldj/c;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LFi/g$b;->b(LFi/g;Ldj/c;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final isEmpty()Z
    .locals 0

    .line 1
    iget-object p0, p0, LQi/f;->b:LUi/d;

    .line 2
    .line 3
    invoke-interface {p0}, LUi/d;->getAnnotations()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LFi/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LQi/f;->b:LUi/d;

    .line 2
    .line 3
    invoke-interface {v0}, LUi/d;->getAnnotations()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Iterable;

    .line 8
    .line 9
    invoke-static {v1}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, LQi/f;->d:Ltj/h;

    .line 14
    .line 15
    invoke-static {v1, v2}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, LOi/d;->a:Ldj/f;

    .line 20
    .line 21
    sget-object v2, LBi/s$a;->m:Ldj/c;

    .line 22
    .line 23
    iget-object p0, p0, LQi/f;->a:LQi/i;

    .line 24
    .line 25
    invoke-static {v2, v0, p0}, LOi/d;->a(Ldj/c;LUi/d;LQi/i;)LPi/g;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {v1, p0}, LFj/t;->K(LFj/i;Ljava/lang/Object;)LFj/f;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    new-instance v0, LFj/q;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-direct {v0, v1}, LFj/q;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0, v0}, LFj/t;->C(LFj/i;Loi/l;)LFj/e;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    new-instance v0, LFj/e$a;

    .line 44
    .line 45
    invoke-direct {v0, p0}, LFj/e$a;-><init>(LFj/e;)V

    .line 46
    .line 47
    .line 48
    return-object v0
.end method

.method public final x(Ldj/c;)LFi/b;
    .locals 3

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LQi/f;->b:LUi/d;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LUi/d;->x(Ldj/c;)LUi/a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-object v2, p0, LQi/f;->d:Ltj/h;

    .line 15
    .line 16
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LFi/b;

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-object v1

    .line 26
    :cond_1
    :goto_0
    sget-object v1, LOi/d;->a:Ldj/f;

    .line 27
    .line 28
    iget-object p0, p0, LQi/f;->a:LQi/i;

    .line 29
    .line 30
    invoke-static {p1, v0, p0}, LOi/d;->a(Ldj/c;LUi/d;LQi/i;)LPi/g;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
