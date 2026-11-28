.class public LX3/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW3/c;
.implements LW3/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX3/m$c;,
        LX3/m$b;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static h(Ljava/util/Set;)LX3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LX3/m;"
        }
    .end annotation

    .line 1
    new-instance v0, LX3/m$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LX3/m$b;-><init>(Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static varargs i([Ljava/lang/String;)LX3/m;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    array-length v1, p0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    new-instance p0, LX3/m$b;

    .line 11
    .line 12
    invoke-direct {p0, v0}, LX3/m$b;-><init>(Ljava/util/Set;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public static j(LW3/c;)LW3/n;
    .locals 1

    .line 1
    new-instance v0, LX3/m$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LX3/m$a;-><init>(LW3/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static n()LX3/m;
    .locals 1

    .line 1
    sget-object v0, LX3/m$c;->b:LX3/m$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static o(Ljava/util/Set;)LX3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LX3/m;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, LX3/m$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LX3/m$b;-><init>(Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static p(Ljava/util/Set;)LX3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LX3/m;"
        }
    .end annotation

    .line 1
    new-instance v0, LX3/m$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LX3/m$c;-><init>(Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static varargs q([Ljava/lang/String;)LX3/m;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    array-length v1, p0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    new-instance p0, LX3/m$c;

    .line 11
    .line 12
    invoke-direct {p0, v0}, LX3/m$c;-><init>(Ljava/util/Set;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LW3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p4}, LX3/m;->l(LW3/o;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p4, p1, p2, p3}, LW3/o;->n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->k()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p4, p1, p2, p3}, LW3/o;->o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public b(LW3/d;LQ3/l;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LX3/m;->k(LW3/d;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2, p3}, LW3/d;->h(LQ3/l;LG3/E;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public c(LW3/d;LV3/v;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LX3/m;->k(LW3/d;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2, p3}, LW3/d;->k(LV3/v;LG3/E;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public d(LW3/o;LV3/v;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LX3/m;->l(LW3/o;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2, p3}, LW3/o;->k(LV3/v;LG3/E;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public e(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LW3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LX3/m;->m(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p4, p1, p2, p3}, LW3/o;->m(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public f(LW3/o;LQ3/l;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LX3/m;->l(LW3/o;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2, p3}, LW3/o;->h(LQ3/l;LG3/E;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LW3/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p4}, LX3/m;->k(LW3/d;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p4, p1, p2, p3}, LW3/d;->n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->k()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p4, p1, p2, p3}, LW3/d;->o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public k(LW3/d;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public l(LW3/o;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public m(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method
