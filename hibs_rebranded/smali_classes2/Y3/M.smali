.class public abstract LY3/M;
.super LG3/o;
.source "SourceFile"

# interfaces
.implements LQ3/e;
.implements LR3/c;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LG3/o<",
        "TT;>;",
        "LQ3/e;",
        "LR3/c;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final b:Ljava/lang/Object;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY3/M;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LG3/j;)V
    .locals 0

    .line 3
    invoke-direct {p0}, LG3/o;-><init>()V

    .line 4
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    move-result-object p1

    iput-object p1, p0, LY3/M;->a:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(LY3/M;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/M<",
            "*>;)V"
        }
    .end annotation

    .line 7
    invoke-direct {p0}, LG3/o;-><init>()V

    .line 8
    iget-object p1, p1, LY3/M;->a:Ljava/lang/Class;

    iput-object p1, p0, LY3/M;->a:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LG3/o;-><init>()V

    .line 2
    iput-object p1, p0, LY3/M;->a:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;Z)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0}, LG3/o;-><init>()V

    .line 6
    iput-object p1, p0, LY3/M;->a:Ljava/lang/Class;

    return-void
.end method

.method public static final e(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    :goto_0
    return p0
.end method

.method public static final f(Ljava/util/Collection;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    :goto_0
    return p0
.end method


# virtual methods
.method public a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const-string p1, "string"

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY3/M;->g(Ljava/lang/String;)LV3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->m(LG3/j;)LQ3/a;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b(LG3/E;Ljava/lang/reflect/Type;Z)LG3/m;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LY3/M;->a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LV3/v;

    .line 6
    .line 7
    if-nez p3, :cond_0

    .line 8
    .line 9
    xor-int/lit8 p2, p3, 0x1

    .line 10
    .line 11
    const-string p3, "required"

    .line 12
    .line 13
    invoke-virtual {p1, p3, p2}, LV3/v;->b2(Ljava/lang/String;Z)LV3/v;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-object p1
.end method

.method public g(Ljava/lang/String;)LV3/v;
    .locals 2

    .line 1
    sget-object v0, LV3/n;->d:LV3/n;

    .line 2
    .line 3
    invoke-virtual {v0}, LV3/n;->L()LV3/v;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "type"

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1}, LV3/v;->X1(Ljava/lang/String;Ljava/lang/String;)LV3/v;

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public h(Ljava/lang/String;Z)LV3/v;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LY3/M;->g(Ljava/lang/String;)LV3/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    xor-int/lit8 p2, p2, 0x1

    .line 8
    .line 9
    const-string v0, "required"

    .line 10
    .line 11
    invoke-virtual {p1, v0, p2}, LV3/v;->b2(Ljava/lang/String;Z)LV3/v;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-object p1
.end method

.method public handledType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/M;->a:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public i(LG3/E;LG3/d;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-interface {p2}, LG3/d;->e()LO3/h;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p2}, LG3/b;->j(LO3/a;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, p2, v0}, LG3/E;->J0(LO3/a;Ljava/lang/Object;)LG3/o;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return-object p1
.end method

.method public j(LG3/E;LG3/d;LG3/o;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            "LG3/o<",
            "*>;)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    sget-object v0, LY3/M;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LG3/E;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/util/Map;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    return-object p3

    .line 18
    :cond_0
    new-instance v1, Ljava/util/IdentityHashMap;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, LG3/E;->K0(Ljava/lang/Object;Ljava/lang/Object;)LG3/E;

    .line 24
    .line 25
    .line 26
    :cond_1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-interface {v1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    :try_start_0
    invoke-virtual {p0, p1, p2, p3}, LY3/M;->k(LG3/E;LG3/d;LG3/o;)LG3/o;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1, v0, p2}, LG3/E;->u0(LG3/o;LG3/d;)LG3/o;

    .line 38
    .line 39
    .line 40
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    invoke-interface {v1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    return-object p1

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-interface {v1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    return-object p3

    .line 51
    :goto_0
    invoke-interface {v1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public k(LG3/E;LG3/d;LG3/o;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            "LG3/o<",
            "*>;)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p2}, LY3/M;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-interface {p2}, LG3/d;->e()LO3/h;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LG3/b;->b0(LO3/h;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {p2}, LG3/d;->e()LO3/h;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p1, p2, v0}, LG3/e;->m(LO3/a;Ljava/lang/Object;)La4/j;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p1}, LG3/E;->u()LZ3/n;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {p2, v0}, La4/j;->a(LZ3/n;)LG3/j;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-nez p3, :cond_0

    .line 40
    .line 41
    invoke-virtual {v0}, LG3/j;->X()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_0

    .line 46
    .line 47
    invoke-virtual {p1, v0}, LG3/E;->f0(LG3/j;)LG3/o;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    :cond_0
    new-instance p1, LY3/H;

    .line 52
    .line 53
    invoke-direct {p1, p2, v0, p3}, LY3/H;-><init>(La4/j;LG3/j;LG3/o;)V

    .line 54
    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_1
    return-object p3
.end method

.method public l(LG3/E;LG3/d;Ljava/lang/Class;Lv3/n$a;)Ljava/lang/Boolean;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            "Ljava/lang/Class<",
            "*>;",
            "Lv3/n$a;",
            ")",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LY3/M;->m(LG3/E;LG3/d;Ljava/lang/Class;)Lv3/n$d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p4}, Lv3/n$d;->h(Lv3/n$a;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public m(LG3/E;LG3/d;Ljava/lang/Class;)Lv3/n$d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/n$d;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p2, p1, p3}, LG3/d;->j(LI3/i;Ljava/lang/Class;)Lv3/n$d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p1, p3}, LG3/E;->r(Ljava/lang/Class;)Lv3/n$d;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public n(LG3/E;LG3/d;Ljava/lang/Class;)Lv3/u$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p2, p1, p3}, LG3/d;->d(LI3/i;Ljava/lang/Class;)Lv3/u$b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p1, p3}, LG3/E;->m0(Ljava/lang/Class;)Lv3/u$b;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public o(LG3/E;Ljava/lang/Object;Ljava/lang/Object;)LW3/n;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->n0()LW3/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v3, "Cannot resolve PropertyFilter with id \'"

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v3, "\'; no FilterProvider configured"

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {p1, v1, v2}, LG3/e;->A(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-virtual {v0, p2, p3}, LW3/l;->b(Ljava/lang/Object;Ljava/lang/Object;)LW3/n;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public p(LG3/o;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, La4/h;->X(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public q(LQ3/g;LG3/j;LG3/o;LG3/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ3/g;",
            "LG3/j;",
            "LG3/o<",
            "*>;",
            "LG3/j;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->c(LG3/j;)LQ3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1, p3}, LY3/M;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-interface {p1, p3, p4}, LQ3/b;->n(LQ3/e;LG3/j;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public r(LQ3/g;LG3/j;LQ3/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->c(LG3/j;)LQ3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p3}, LQ3/b;->g(LQ3/d;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public s(LQ3/g;LG3/j;Lcom/fasterxml/jackson/core/l$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->r(LG3/j;)LQ3/k;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p3}, LQ3/k;->a(Lcom/fasterxml/jackson/core/l$b;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public abstract serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/fasterxml/jackson/core/i;",
            "LG3/E;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public t(LQ3/g;LG3/j;Lcom/fasterxml/jackson/core/l$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->i(LG3/j;)LQ3/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1, p3}, LY3/M;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-interface {p1, p3}, LQ3/h;->a(Lcom/fasterxml/jackson/core/l$b;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public u(LQ3/g;LG3/j;Lcom/fasterxml/jackson/core/l$b;LQ3/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->i(LG3/j;)LQ3/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p3}, LQ3/h;->a(Lcom/fasterxml/jackson/core/l$b;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    if-eqz p4, :cond_1

    .line 13
    .line 14
    invoke-interface {p1, p4}, LQ3/o;->b(LQ3/n;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    return-void
.end method

.method public v(LQ3/g;LG3/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->k(LG3/j;)LQ3/m;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public w(LQ3/g;LG3/j;LQ3/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->k(LG3/j;)LQ3/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p3}, LQ3/o;->b(LQ3/n;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public x(LG3/E;Ljava/lang/Throwable;Ljava/lang/Object;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    instance-of v0, p2, Ljava/lang/reflect/InvocationTargetException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {p2}, La4/h;->n0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    sget-object v0, LG3/D;->g:LG3/D;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, LG3/E;->y0(LG3/D;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    :goto_1
    const/4 p1, 0x1

    .line 33
    :goto_2
    instance-of v0, p2, Ljava/io/IOException;

    .line 34
    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    instance-of p1, p2, LG3/l;

    .line 40
    .line 41
    if-nez p1, :cond_5

    .line 42
    .line 43
    :cond_3
    check-cast p2, Ljava/io/IOException;

    .line 44
    .line 45
    throw p2

    .line 46
    :cond_4
    if-nez p1, :cond_5

    .line 47
    .line 48
    invoke-static {p2}, La4/h;->p0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 49
    .line 50
    .line 51
    :cond_5
    invoke-static {p2, p3, p4}, LG3/l;->x(Ljava/lang/Throwable;Ljava/lang/Object;I)LG3/l;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    throw p1
.end method

.method public y(LG3/E;Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    instance-of v0, p2, Ljava/lang/reflect/InvocationTargetException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {p2}, La4/h;->n0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    sget-object v0, LG3/D;->g:LG3/D;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, LG3/E;->y0(LG3/D;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    :goto_1
    const/4 p1, 0x1

    .line 33
    :goto_2
    instance-of v0, p2, Ljava/io/IOException;

    .line 34
    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    instance-of p1, p2, LG3/l;

    .line 40
    .line 41
    if-nez p1, :cond_5

    .line 42
    .line 43
    :cond_3
    check-cast p2, Ljava/io/IOException;

    .line 44
    .line 45
    throw p2

    .line 46
    :cond_4
    if-nez p1, :cond_5

    .line 47
    .line 48
    invoke-static {p2}, La4/h;->p0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 49
    .line 50
    .line 51
    :cond_5
    invoke-static {p2, p3, p4}, LG3/l;->y(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)LG3/l;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    throw p1
.end method
