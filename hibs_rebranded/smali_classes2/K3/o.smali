.class public final LK3/o;
.super LJ3/v;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final o:LO3/i;

.field public final transient p:Ljava/lang/reflect/Method;

.field public final q:Z


# direct methods
.method public constructor <init>(LK3/o;LG3/k;LJ3/s;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK3/o;",
            "LG3/k<",
            "*>;",
            "LJ3/s;",
            ")V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p1, p2, p3}, LJ3/v;-><init>(LJ3/v;LG3/k;LJ3/s;)V

    .line 6
    iget-object p2, p1, LK3/o;->o:LO3/i;

    iput-object p2, p0, LK3/o;->o:LO3/i;

    .line 7
    iget-object p1, p1, LK3/o;->p:Ljava/lang/reflect/Method;

    iput-object p1, p0, LK3/o;->p:Ljava/lang/reflect/Method;

    .line 8
    invoke-static {p3}, LK3/q;->c(LJ3/s;)Z

    move-result p1

    iput-boolean p1, p0, LK3/o;->q:Z

    return-void
.end method

.method public constructor <init>(LK3/o;LG3/y;)V
    .locals 0

    .line 9
    invoke-direct {p0, p1, p2}, LJ3/v;-><init>(LJ3/v;LG3/y;)V

    .line 10
    iget-object p2, p1, LK3/o;->o:LO3/i;

    iput-object p2, p0, LK3/o;->o:LO3/i;

    .line 11
    iget-object p2, p1, LK3/o;->p:Ljava/lang/reflect/Method;

    iput-object p2, p0, LK3/o;->p:Ljava/lang/reflect/Method;

    .line 12
    iget-boolean p1, p1, LK3/o;->q:Z

    iput-boolean p1, p0, LK3/o;->q:Z

    return-void
.end method

.method public constructor <init>(LK3/o;Ljava/lang/reflect/Method;)V
    .locals 1

    .line 13
    invoke-direct {p0, p1}, LJ3/v;-><init>(LJ3/v;)V

    .line 14
    iget-object v0, p1, LK3/o;->o:LO3/i;

    iput-object v0, p0, LK3/o;->o:LO3/i;

    .line 15
    iput-object p2, p0, LK3/o;->p:Ljava/lang/reflect/Method;

    .line 16
    iget-boolean p1, p1, LK3/o;->q:Z

    iput-boolean p1, p0, LK3/o;->q:Z

    return-void
.end method

.method public constructor <init>(LO3/s;LG3/j;LS3/e;La4/b;LO3/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LJ3/v;-><init>(LO3/s;LG3/j;LS3/e;La4/b;)V

    .line 2
    iput-object p5, p0, LK3/o;->o:LO3/i;

    .line 3
    invoke-virtual {p5}, LO3/i;->K()Ljava/lang/reflect/Method;

    move-result-object p1

    iput-object p1, p0, LK3/o;->p:Ljava/lang/reflect/Method;

    .line 4
    iget-object p1, p0, LJ3/v;->i:LJ3/s;

    invoke-static {p1}, LK3/q;->c(LJ3/s;)Z

    move-result p1

    iput-boolean p1, p0, LK3/o;->q:Z

    return-void
.end method


# virtual methods
.method public final I(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LK3/o;->p:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object p2, v1, v2

    .line 8
    .line 9
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception p1

    .line 14
    invoke-virtual {p0, p1, p2}, LJ3/v;->n(Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LK3/o;->p:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object p2, v1, v2

    .line 8
    .line 9
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object p1, p2

    .line 17
    :goto_0
    return-object p1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    invoke-virtual {p0, p1, p2}, LJ3/v;->n(Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    return-object p1
.end method

.method public P(LG3/y;)LJ3/v;
    .locals 1

    .line 1
    new-instance v0, LK3/o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LK3/o;-><init>(LK3/o;LG3/y;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public Q(LJ3/s;)LJ3/v;
    .locals 2

    .line 1
    new-instance v0, LK3/o;

    .line 2
    .line 3
    iget-object v1, p0, LJ3/v;->g:LG3/k;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, LK3/o;-><init>(LK3/o;LG3/k;LJ3/s;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public S(LG3/k;)LJ3/v;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;)",
            "LJ3/v;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    iget-object v1, p0, LJ3/v;->i:LJ3/s;

    .line 7
    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    move-object v1, p1

    .line 11
    :cond_1
    new-instance v0, LK3/o;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, v1}, LK3/o;-><init>(LK3/o;LG3/k;LJ3/s;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public e()LO3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LK3/o;->o:LO3/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/o;->o:LO3/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0, p1}, LO3/h;->d(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    return-object p1
.end method

.method public q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->u3(Lcom/fasterxml/jackson/core/p;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, LK3/o;->q:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LJ3/v;->i:LJ3/s;

    .line 15
    .line 16
    invoke-interface {v0, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, LJ3/v;->h:LS3/e;

    .line 22
    .line 23
    if-nez v0, :cond_4

    .line 24
    .line 25
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 26
    .line 27
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    iget-boolean v0, p0, LK3/o;->q:Z

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    iget-object v0, p0, LJ3/v;->i:LJ3/s;

    .line 39
    .line 40
    invoke-interface {v0, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    move-object p2, v0

    .line 46
    goto :goto_0

    .line 47
    :cond_4
    iget-object v1, p0, LJ3/v;->g:LG3/k;

    .line 48
    .line 49
    invoke-virtual {v1, p1, p2, v0}, LG3/k;->deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    :goto_0
    :try_start_0
    iget-object v0, p0, LK3/o;->p:Ljava/lang/reflect/Method;

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    new-array v1, v1, [Ljava/lang/Object;

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    aput-object p2, v1, v2

    .line 60
    .line 61
    invoke-virtual {v0, p3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :catch_0
    move-exception p3

    .line 66
    invoke-virtual {p0, p1, p3, p2}, LJ3/v;->m(Lcom/fasterxml/jackson/core/l;Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :goto_1
    return-void
.end method

.method public r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->u3(Lcom/fasterxml/jackson/core/p;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, LK3/o;->q:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object p3

    .line 14
    :cond_0
    iget-object v0, p0, LJ3/v;->i:LJ3/s;

    .line 15
    .line 16
    invoke-interface {v0, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, LJ3/v;->h:LS3/e;

    .line 22
    .line 23
    if-nez v0, :cond_4

    .line 24
    .line 25
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 26
    .line 27
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    iget-boolean v0, p0, LK3/o;->q:Z

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    return-object p3

    .line 38
    :cond_2
    iget-object v0, p0, LJ3/v;->i:LJ3/s;

    .line 39
    .line 40
    invoke-interface {v0, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    move-object p2, v0

    .line 46
    goto :goto_0

    .line 47
    :cond_4
    iget-object v1, p0, LJ3/v;->g:LG3/k;

    .line 48
    .line 49
    invoke-virtual {v1, p1, p2, v0}, LG3/k;->deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    :goto_0
    :try_start_0
    iget-object v0, p0, LK3/o;->p:Ljava/lang/reflect/Method;

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    new-array v1, v1, [Ljava/lang/Object;

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    aput-object p2, v1, v2

    .line 60
    .line 61
    invoke-virtual {v0, p3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    if-nez p1, :cond_5

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_5
    move-object p3, p1

    .line 69
    :goto_1
    return-object p3

    .line 70
    :catch_0
    move-exception p3

    .line 71
    invoke-virtual {p0, p1, p3, p2}, LJ3/v;->m(Lcom/fasterxml/jackson/core/l;Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    return-object p1
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LK3/o;

    .line 2
    .line 3
    iget-object v1, p0, LK3/o;->o:LO3/i;

    .line 4
    .line 5
    invoke-virtual {v1}, LO3/i;->K()Ljava/lang/reflect/Method;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, p0, v1}, LK3/o;-><init>(LK3/o;Ljava/lang/reflect/Method;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public t(LG3/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, LK3/o;->o:LO3/i;

    .line 2
    .line 3
    sget-object v1, LG3/q;->p:LG3/q;

    .line 4
    .line 5
    invoke-virtual {p1, v1}, LI3/i;->T(LG3/q;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, LO3/h;->m(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
