.class public final LDi/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LDi/g;

.field public final b:Ltj/c;


# direct methods
.method public constructor <init>(LDi/g;Ltj/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LDi/e;->a:LDi/g;

    .line 5
    .line 6
    iput-object p2, p0, LDi/e;->b:Ltj/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    new-instance v0, LHi/q;

    .line 2
    .line 3
    iget-object v1, p0, LDi/e;->a:LDi/g;

    .line 4
    .line 5
    iget-object v2, v1, LDi/g;->b:Loi/l;

    .line 6
    .line 7
    iget-object v1, v1, LDi/g;->a:LHi/N;

    .line 8
    .line 9
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, LEi/k;

    .line 14
    .line 15
    sget-object v3, LEi/B;->ABSTRACT:LEi/B;

    .line 16
    .line 17
    sget-object v4, LEi/f;->INTERFACE:LEi/f;

    .line 18
    .line 19
    iget-object v1, v1, LHi/N;->d:LBi/m;

    .line 20
    .line 21
    invoke-virtual {v1}, LBi/m;->e()Luj/H;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    move-object v5, v1

    .line 30
    check-cast v5, Ljava/util/Collection;

    .line 31
    .line 32
    move-object v1, v2

    .line 33
    sget-object v2, LDi/g;->g:Ldj/f;

    .line 34
    .line 35
    iget-object v6, p0, LDi/e;->b:Ltj/c;

    .line 36
    .line 37
    invoke-direct/range {v0 .. v6}, LHi/q;-><init>(LEi/k;Ldj/f;LEi/B;LEi/f;Ljava/util/Collection;Ltj/c;)V

    .line 38
    .line 39
    .line 40
    new-instance p0, LDi/a;

    .line 41
    .line 42
    invoke-direct {p0, v6, v0}, Lnj/g;-><init>(Ltj/c;LHi/d;)V

    .line 43
    .line 44
    .line 45
    sget-object v1, Lbi/z;->a:Lbi/z;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-virtual {v0, p0, v1, v2}, LHi/q;->U(Lnj/l;Ljava/util/Set;LHi/o;)V

    .line 49
    .line 50
    .line 51
    return-object v0
.end method
