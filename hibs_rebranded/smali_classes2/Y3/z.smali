.class public LY3/z;
.super LY3/a;
.source "SourceFile"

# interfaces
.implements LW3/j;


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/a<",
        "[",
        "Ljava/lang/Object;",
        ">;",
        "LW3/j;"
    }
.end annotation


# instance fields
.field public final e:Z

.field public final f:LG3/j;

.field public final g:LS3/h;

.field public h:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public i:LX3/k;


# direct methods
.method public constructor <init>(LG3/j;ZLS3/h;LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Z",
            "LS3/h;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-class v0, [Ljava/lang/Object;

    invoke-direct {p0, v0}, LY3/a;-><init>(Ljava/lang/Class;)V

    .line 2
    iput-object p1, p0, LY3/z;->f:LG3/j;

    .line 3
    iput-boolean p2, p0, LY3/z;->e:Z

    .line 4
    iput-object p3, p0, LY3/z;->g:LS3/h;

    .line 5
    invoke-static {}, LX3/k;->c()LX3/k;

    move-result-object p1

    iput-object p1, p0, LY3/z;->i:LX3/k;

    .line 6
    iput-object p4, p0, LY3/z;->h:LG3/o;

    return-void
.end method

.method public constructor <init>(LY3/z;LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/z;",
            "LG3/d;",
            "LS3/h;",
            "LG3/o<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 13
    invoke-direct {p0, p1, p2, p5}, LY3/a;-><init>(LY3/a;LG3/d;Ljava/lang/Boolean;)V

    .line 14
    iget-object p2, p1, LY3/z;->f:LG3/j;

    iput-object p2, p0, LY3/z;->f:LG3/j;

    .line 15
    iput-object p3, p0, LY3/z;->g:LS3/h;

    .line 16
    iget-boolean p1, p1, LY3/z;->e:Z

    iput-boolean p1, p0, LY3/z;->e:Z

    .line 17
    invoke-static {}, LX3/k;->c()LX3/k;

    move-result-object p1

    iput-object p1, p0, LY3/z;->i:LX3/k;

    .line 18
    iput-object p4, p0, LY3/z;->h:LG3/o;

    return-void
.end method

.method public constructor <init>(LY3/z;LS3/h;)V
    .locals 1

    .line 7
    invoke-direct {p0, p1}, LY3/a;-><init>(LY3/a;)V

    .line 8
    iget-object v0, p1, LY3/z;->f:LG3/j;

    iput-object v0, p0, LY3/z;->f:LG3/j;

    .line 9
    iput-object p2, p0, LY3/z;->g:LS3/h;

    .line 10
    iget-boolean p2, p1, LY3/z;->e:Z

    iput-boolean p2, p0, LY3/z;->e:Z

    .line 11
    iget-object p2, p1, LY3/z;->i:LX3/k;

    iput-object p2, p0, LY3/z;->i:LX3/k;

    .line 12
    iget-object p1, p1, LY3/z;->h:LG3/o;

    iput-object p1, p0, LY3/z;->h:LG3/o;

    return-void
.end method


# virtual methods
.method public A()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/z;->h:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public B()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/z;->f:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic D(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY3/z;->L([Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public G(LG3/d;Ljava/lang/Boolean;)LG3/o;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/d;",
            "Ljava/lang/Boolean;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v6, LY3/z;

    .line 2
    .line 3
    iget-object v3, p0, LY3/z;->g:LS3/h;

    .line 4
    .line 5
    iget-object v4, p0, LY3/z;->h:LG3/o;

    .line 6
    .line 7
    move-object v0, v6

    .line 8
    move-object v1, p0

    .line 9
    move-object v2, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-direct/range {v0 .. v5}, LY3/z;-><init>(LY3/z;LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public bridge synthetic H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LY3/z;->O([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final I(LX3/k;LG3/j;LG3/E;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/k;",
            "LG3/j;",
            "LG3/E;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/a;->c:LG3/d;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, v0}, LX3/k;->k(LG3/j;LG3/E;LG3/d;)LX3/k$d;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object p3, p2, LX3/k$d;->b:LX3/k;

    .line 8
    .line 9
    if-eq p1, p3, :cond_0

    .line 10
    .line 11
    iput-object p3, p0, LY3/z;->i:LX3/k;

    .line 12
    .line 13
    :cond_0
    iget-object p1, p2, LX3/k$d;->a:LG3/o;

    .line 14
    .line 15
    return-object p1
.end method

.method public final K(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/k;",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/E;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/a;->c:LG3/d;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, v0}, LX3/k;->l(Ljava/lang/Class;LG3/E;LG3/d;)LX3/k$d;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object p3, p2, LX3/k$d;->b:LX3/k;

    .line 8
    .line 9
    if-eq p1, p3, :cond_0

    .line 10
    .line 11
    iput-object p3, p0, LY3/z;->i:LX3/k;

    .line 12
    .line 13
    :cond_0
    iget-object p1, p2, LX3/k$d;->a:LG3/o;

    .line 14
    .line 15
    return-object p1
.end method

.method public L([Ljava/lang/Object;)Z
    .locals 1

    .line 1
    array-length p1, p1

    .line 2
    const/4 v0, 0x1

    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    return v0
.end method

.method public M(LG3/E;[Ljava/lang/Object;)Z
    .locals 0

    .line 1
    array-length p1, p2

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    return p1
.end method

.method public final N([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne v0, v1, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, LY3/a;->d:Ljava/lang/Boolean;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget-object v1, LG3/D;->u:LG3/D;

    .line 10
    .line 11
    invoke-virtual {p3, v1}, LG3/E;->y0(LG3/D;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, LY3/a;->d:Ljava/lang/Boolean;

    .line 18
    .line 19
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    .line 21
    if-ne v1, v2, :cond_2

    .line 22
    .line 23
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, LY3/z;->O([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    invoke-virtual {p2, p1, v0}, Lcom/fasterxml/jackson/core/i;->V3(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1, p2, p3}, LY3/z;->O([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public O([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    iget-object v1, p0, LY3/z;->h:LG3/o;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2, p3, v1}, LY3/z;->P([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    iget-object v1, p0, LY3/z;->g:LS3/h;

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p3}, LY3/z;->Q([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_2
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    :try_start_0
    iget-object v3, p0, LY3/z;->i:LX3/k;

    .line 24
    .line 25
    :goto_0
    if-ge v1, v0, :cond_6

    .line 26
    .line 27
    aget-object v2, p1, v1

    .line 28
    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_3

    .line 37
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v3, v4}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    if-nez v5, :cond_5

    .line 46
    .line 47
    iget-object v5, p0, LY3/z;->f:LG3/j;

    .line 48
    .line 49
    invoke-virtual {v5}, LG3/j;->i()Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_4

    .line 54
    .line 55
    iget-object v5, p0, LY3/z;->f:LG3/j;

    .line 56
    .line 57
    invoke-virtual {p3, v5, v4}, LG3/e;->k(LG3/j;Ljava/lang/Class;)LG3/j;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {p0, v3, v4, p3}, LY3/z;->I(LX3/k;LG3/j;LG3/E;)LG3/o;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    goto :goto_1

    .line 66
    :cond_4
    invoke-virtual {p0, v3, v4, p3}, LY3/z;->K(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    :cond_5
    :goto_1
    invoke-virtual {v5, v2, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :goto_3
    invoke-virtual {p0, p3, p1, v2, v1}, LY3/M;->x(LG3/E;Ljava/lang/Throwable;Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    :cond_6
    return-void
.end method

.method public P([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            "Lcom/fasterxml/jackson/core/i;",
            "LG3/E;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    iget-object v1, p0, LY3/z;->g:LS3/h;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    if-ge v2, v0, :cond_2

    .line 7
    .line 8
    :try_start_0
    aget-object v3, p1, v2

    .line 9
    .line 10
    if-nez v3, :cond_0

    .line 11
    .line 12
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :catch_0
    move-exception p1

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p4, v3, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    invoke-virtual {p4, v3, p2, p3, v1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :goto_2
    invoke-virtual {p0, p3, p1, v3, v2}, LY3/M;->x(LG3/E;Ljava/lang/Throwable;Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method public Q([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    iget-object v1, p0, LY3/z;->g:LS3/h;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :try_start_0
    iget-object v4, p0, LY3/z;->i:LX3/k;

    .line 7
    .line 8
    :goto_0
    if-ge v2, v0, :cond_2

    .line 9
    .line 10
    aget-object v3, p1, v2

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_2

    .line 20
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {v4, v5}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    if-nez v6, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v4, v5, p3}, LY3/z;->K(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    :cond_1
    invoke-virtual {v6, v3, p2, p3, v1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :goto_2
    invoke-virtual {p0, p3, p1, v3, v2}, LY3/M;->x(LG3/E;Ljava/lang/Throwable;Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public R(LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)LY3/z;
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
            "LY3/z;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/a;->c:LG3/d;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LY3/z;->h:LG3/o;

    .line 6
    .line 7
    if-ne p3, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LY3/z;->g:LS3/h;

    .line 10
    .line 11
    if-ne v0, p2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LY3/a;->d:Ljava/lang/Boolean;

    .line 14
    .line 15
    if-ne v0, p4, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance v0, LY3/z;

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    move-object v2, p0

    .line 22
    move-object v3, p1

    .line 23
    move-object v4, p2

    .line 24
    move-object v5, p3

    .line 25
    move-object v6, p4

    .line 26
    invoke-direct/range {v1 .. v6}, LY3/z;-><init>(LY3/z;LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 2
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
    move-result-object p2

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LY3/z;->f:LG3/j;

    .line 8
    .line 9
    iget-object v1, p0, LY3/z;->h:LG3/o;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, LQ3/f;->b()LG3/E;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v1, p0, LY3/a;->c:LG3/d;

    .line 18
    .line 19
    invoke-virtual {p1, v0, v1}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :cond_0
    invoke-interface {p2, v1, v0}, LQ3/b;->n(LQ3/e;LG3/j;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 5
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
    iget-object v0, p0, LY3/z;->g:LS3/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2}, LS3/h;->b(LG3/d;)LS3/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    invoke-interface {p2}, LG3/d;->e()LO3/h;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v3, v2}, LG3/b;->j(LO3/a;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, v2, v3}, LG3/E;->J0(LO3/a;Ljava/lang/Object;)LG3/o;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move-object v2, v1

    .line 34
    :goto_0
    invoke-virtual {p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {p0, p1, p2, v3}, LY3/M;->m(LG3/E;LG3/d;Ljava/lang/Class;)Lv3/n$d;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    sget-object v1, Lv3/n$a;->f:Lv3/n$a;

    .line 45
    .line 46
    invoke-virtual {v3, v1}, Lv3/n$d;->h(Lv3/n$a;)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_2
    if-nez v2, :cond_3

    .line 51
    .line 52
    iget-object v2, p0, LY3/z;->h:LG3/o;

    .line 53
    .line 54
    :cond_3
    invoke-virtual {p0, p1, p2, v2}, LY3/M;->j(LG3/E;LG3/d;LG3/o;)LG3/o;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    if-nez v2, :cond_4

    .line 59
    .line 60
    iget-object v3, p0, LY3/z;->f:LG3/j;

    .line 61
    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    iget-boolean v4, p0, LY3/z;->e:Z

    .line 65
    .line 66
    if-eqz v4, :cond_4

    .line 67
    .line 68
    invoke-virtual {v3}, LG3/j;->X()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-nez v3, :cond_4

    .line 73
    .line 74
    iget-object v2, p0, LY3/z;->f:LG3/j;

    .line 75
    .line 76
    invoke-virtual {p1, v2, p2}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    :cond_4
    invoke-virtual {p0, p2, v0, v2, v1}, LY3/z;->R(LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)LY3/z;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1
.end method

.method public bridge synthetic isEmpty(LG3/E;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p2, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LY3/z;->M(LG3/E;[Ljava/lang/Object;)Z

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
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LY3/z;->N([Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(LS3/h;)LW3/i;
    .locals 4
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
    new-instance v0, LY3/z;

    .line 2
    .line 3
    iget-object v1, p0, LY3/z;->f:LG3/j;

    .line 4
    .line 5
    iget-boolean v2, p0, LY3/z;->e:Z

    .line 6
    .line 7
    iget-object v3, p0, LY3/z;->h:LG3/o;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p1, v3}, LY3/z;-><init>(LG3/j;ZLS3/h;LG3/o;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
