.class public LI3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "LI3/k;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lv3/u$b;

.field public c:Lv3/C$a;

.field public d:LO3/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO3/F<",
            "*>;"
        }
    .end annotation
.end field

.field public e:Ljava/lang/Boolean;

.field public f:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 3
    invoke-static {}, Lv3/u$b;->d()Lv3/u$b;

    move-result-object v2

    .line 4
    invoke-static {}, Lv3/C$a;->d()Lv3/C$a;

    move-result-object v3

    .line 5
    invoke-static {}, LO3/F$b;->w()LO3/F$b;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v1, 0x0

    move-object v0, p0

    .line 6
    invoke-direct/range {v0 .. v6}, LI3/d;-><init>(Ljava/util/Map;Lv3/u$b;Lv3/C$a;LO3/F;Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;Lv3/u$b;Lv3/C$a;LO3/F;Ljava/lang/Boolean;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "LI3/k;",
            ">;",
            "Lv3/u$b;",
            "Lv3/C$a;",
            "LO3/F<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 2
    invoke-direct/range {v0 .. v6}, LI3/d;-><init>(Ljava/util/Map;Lv3/u$b;Lv3/C$a;LO3/F;Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;Lv3/u$b;Lv3/C$a;LO3/F;Ljava/lang/Boolean;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "LI3/k;",
            ">;",
            "Lv3/u$b;",
            "Lv3/C$a;",
            "LO3/F<",
            "*>;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LI3/d;->a:Ljava/util/Map;

    .line 9
    iput-object p2, p0, LI3/d;->b:Lv3/u$b;

    .line 10
    iput-object p3, p0, LI3/d;->c:Lv3/C$a;

    .line 11
    iput-object p4, p0, LI3/d;->d:LO3/F;

    .line 12
    iput-object p5, p0, LI3/d;->e:Ljava/lang/Boolean;

    .line 13
    iput-object p6, p0, LI3/d;->f:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "LI3/k;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LI3/d;
    .locals 11

    .line 1
    iget-object v0, p0, LI3/d;->a:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    move-object v5, v0

    .line 7
    goto :goto_1

    .line 8
    :cond_1
    invoke-virtual {p0}, LI3/d;->a()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LI3/d;->a:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/util/Map$Entry;

    .line 33
    .line 34
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, LI3/k;

    .line 43
    .line 44
    invoke-virtual {v2}, LI3/k;->j()LI3/k;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :goto_1
    new-instance v0, LI3/d;

    .line 53
    .line 54
    iget-object v6, p0, LI3/d;->b:Lv3/u$b;

    .line 55
    .line 56
    iget-object v7, p0, LI3/d;->c:Lv3/C$a;

    .line 57
    .line 58
    iget-object v8, p0, LI3/d;->d:LO3/F;

    .line 59
    .line 60
    iget-object v9, p0, LI3/d;->e:Ljava/lang/Boolean;

    .line 61
    .line 62
    iget-object v10, p0, LI3/d;->f:Ljava/lang/Boolean;

    .line 63
    .line 64
    move-object v4, v0

    .line 65
    invoke-direct/range {v4 .. v10}, LI3/d;-><init>(Ljava/util/Map;Lv3/u$b;Lv3/C$a;LO3/F;Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    .line 66
    .line 67
    .line 68
    return-object v0
.end method

.method public c(Ljava/lang/Class;)Lv3/n$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/n$d;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/d;->a:Ljava/util/Map;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LI3/c;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, LI3/c;->b()Lv3/n$d;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Lv3/n$d;->o()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, LI3/d;->f:Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lv3/n$d;->y(Ljava/lang/Boolean;)Lv3/n$d;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :cond_0
    return-object p1

    .line 32
    :cond_1
    iget-object p1, p0, LI3/d;->f:Ljava/lang/Boolean;

    .line 33
    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    invoke-static {}, Lv3/n$d;->c()Lv3/n$d;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-static {p1}, Lv3/n$d;->d(Z)Lv3/n$d;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public d(Ljava/lang/Class;)LI3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LI3/k;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/d;->a:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LI3/d;->a()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LI3/d;->a:Ljava/util/Map;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LI3/d;->a:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LI3/k;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    new-instance v0, LI3/k;

    .line 22
    .line 23
    invoke-direct {v0}, LI3/k;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, LI3/d;->a:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    :cond_1
    return-object v0
.end method

.method public e(Ljava/lang/Class;)LI3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LI3/c;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/d;->a:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, LI3/c;

    .line 12
    .line 13
    return-object p1
.end method

.method public f()Lv3/u$b;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/d;->b:Lv3/u$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/d;->f:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/d;->e:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Lv3/C$a;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/d;->c:Lv3/C$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()LO3/F;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO3/F<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/d;->d:LO3/F;

    .line 2
    .line 3
    return-object v0
.end method

.method public k(Lv3/u$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/d;->b:Lv3/u$b;

    .line 2
    .line 3
    return-void
.end method

.method public l(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/d;->f:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public m(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/d;->e:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public n(Lv3/C$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/d;->c:Lv3/C$a;

    .line 2
    .line 3
    return-void
.end method

.method public o(LO3/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/F<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI3/d;->d:LO3/F;

    .line 2
    .line 3
    return-void
.end method
