.class public LX3/g;
.super LY3/b;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/b<",
        "Ljava/util/Iterator<",
        "*>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(LG3/j;ZLS3/h;)V
    .locals 6

    .line 1
    const-class v1, Ljava/util/Iterator;

    const/4 v5, 0x0

    move-object v0, p0

    move-object v2, p1

    move v3, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, LY3/b;-><init>(Ljava/lang/Class;LG3/j;ZLS3/h;LG3/o;)V

    return-void
.end method

.method public constructor <init>(LX3/g;LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/g;",
            "LG3/d;",
            "LS3/h;",
            "LG3/o<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct/range {p0 .. p5}, LY3/b;-><init>(LY3/b;LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic D(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LX3/g;->M(Ljava/util/Iterator;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX3/g;->P(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic K(LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)LY3/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LX3/g;->Q(LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)LX3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public L(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Iterator<",
            "*>;",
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

    .line 1
    iget-object v0, p0, LY3/b;->g:LS3/h;

    .line 2
    .line 3
    iget-object v1, p0, LY3/b;->i:LX3/k;

    .line 4
    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_1

    .line 10
    .line 11
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 12
    .line 13
    .line 14
    goto :goto_2

    .line 15
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v1, v3}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    if-nez v4, :cond_3

    .line 24
    .line 25
    iget-object v4, p0, LY3/b;->c:LG3/j;

    .line 26
    .line 27
    invoke-virtual {v4}, LG3/j;->i()Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    iget-object v4, p0, LY3/b;->c:LG3/j;

    .line 34
    .line 35
    invoke-virtual {p3, v4, v3}, LG3/e;->k(LG3/j;Ljava/lang/Class;)LG3/j;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {p0, v1, v3, p3}, LY3/b;->F(LX3/k;LG3/j;LG3/E;)LG3/o;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :goto_0
    move-object v4, v1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-virtual {p0, v1, v3, p3}, LY3/b;->G(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto :goto_0

    .line 50
    :goto_1
    iget-object v1, p0, LY3/b;->i:LX3/k;

    .line 51
    .line 52
    :cond_3
    if-nez v0, :cond_4

    .line 53
    .line 54
    invoke-virtual {v4, v2, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    invoke-virtual {v4, v2, p2, p3, v0}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 59
    .line 60
    .line 61
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_0

    .line 66
    .line 67
    return-void
.end method

.method public M(Ljava/util/Iterator;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Iterator<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public N(LG3/E;Ljava/util/Iterator;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "Ljava/util/Iterator<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    xor-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    return p1
.end method

.method public final O(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Iterator<",
            "*>;",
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

    .line 1
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->U3(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2, p3}, LX3/g;->P(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public P(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Iterator<",
            "*>;",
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

    .line 1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LY3/b;->h:LG3/o;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2, p3}, LX3/g;->L(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-object v1, p0, LY3/b;->g:LS3/h;

    .line 17
    .line 18
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-nez v2, :cond_3

    .line 23
    .line 24
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_3
    if-nez v1, :cond_4

    .line 29
    .line 30
    invoke-virtual {v0, v2, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_4
    invoke-virtual {v0, v2, p2, p3, v1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_2

    .line 42
    .line 43
    return-void
.end method

.method public Q(LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)LX3/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/d;",
            "LS3/h;",
            "LG3/o<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")",
            "LX3/g;"
        }
    .end annotation

    .line 1
    new-instance v6, LX3/g;

    .line 2
    .line 3
    move-object v0, v6

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p4

    .line 9
    invoke-direct/range {v0 .. v5}, LX3/g;-><init>(LX3/g;LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public bridge synthetic isEmpty(LG3/E;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p2, Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LX3/g;->N(LG3/E;Ljava/util/Iterator;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX3/g;->O(Ljava/util/Iterator;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(LS3/h;)LW3/i;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/h;",
            ")",
            "LW3/i<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v6, LX3/g;

    .line 2
    .line 3
    iget-object v2, p0, LY3/b;->d:LG3/d;

    .line 4
    .line 5
    iget-object v4, p0, LY3/b;->h:LG3/o;

    .line 6
    .line 7
    iget-object v5, p0, LY3/b;->f:Ljava/lang/Boolean;

    .line 8
    .line 9
    move-object v0, v6

    .line 10
    move-object v1, p0

    .line 11
    move-object v3, p1

    .line 12
    invoke-direct/range {v0 .. v5}, LX3/g;-><init>(LX3/g;LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)V

    .line 13
    .line 14
    .line 15
    return-object v6
.end method
