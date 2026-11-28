.class public LK3/t;
.super LJ3/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/t$a;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final o:LJ3/v;


# direct methods
.method public constructor <init>(LJ3/v;LO3/z;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJ3/v;-><init>(LJ3/v;)V

    .line 2
    iput-object p1, p0, LK3/t;->o:LJ3/v;

    .line 3
    iput-object p2, p0, LJ3/v;->k:LO3/z;

    return-void
.end method

.method public constructor <init>(LK3/t;LG3/k;LJ3/s;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK3/t;",
            "LG3/k<",
            "*>;",
            "LJ3/s;",
            ")V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2, p3}, LJ3/v;-><init>(LJ3/v;LG3/k;LJ3/s;)V

    .line 5
    iget-object p2, p1, LK3/t;->o:LJ3/v;

    iput-object p2, p0, LK3/t;->o:LJ3/v;

    .line 6
    iget-object p1, p1, LJ3/v;->k:LO3/z;

    iput-object p1, p0, LJ3/v;->k:LO3/z;

    return-void
.end method

.method public constructor <init>(LK3/t;LG3/y;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2}, LJ3/v;-><init>(LJ3/v;LG3/y;)V

    .line 8
    iget-object p2, p1, LK3/t;->o:LJ3/v;

    iput-object p2, p0, LK3/t;->o:LJ3/v;

    .line 9
    iget-object p1, p1, LJ3/v;->k:LO3/z;

    iput-object p1, p0, LJ3/v;->k:LO3/z;

    return-void
.end method


# virtual methods
.method public I(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/t;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LJ3/v;->I(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/t;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LJ3/v;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public P(LG3/y;)LJ3/v;
    .locals 1

    .line 1
    new-instance v0, LK3/t;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LK3/t;-><init>(LK3/t;LG3/y;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public Q(LJ3/s;)LJ3/v;
    .locals 2

    .line 1
    new-instance v0, LK3/t;

    .line 2
    .line 3
    iget-object v1, p0, LJ3/v;->g:LG3/k;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, LK3/t;-><init>(LK3/t;LG3/k;LJ3/s;)V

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
    new-instance v0, LK3/t;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, v1}, LK3/t;-><init>(LK3/t;LG3/k;LJ3/s;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public e()LO3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LK3/t;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->e()LO3/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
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
    iget-object v0, p0, LK3/t;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ3/v;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LK3/t;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p3, p2}, LK3/t;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1
    :try_end_0
    .catch LJ3/w; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p1

    .line 10
    :catch_0
    move-exception p2

    .line 11
    iget-object v0, p0, LJ3/v;->k:LO3/z;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 16
    .line 17
    invoke-virtual {v0}, LG3/k;->getObjectIdReader()LK3/s;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string p3, "Unresolved forward reference but no identity info"

    .line 25
    .line 26
    invoke-static {p1, p3, p2}, LG3/l;->o(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Throwable;)LG3/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    throw p1

    .line 31
    :cond_1
    :goto_0
    invoke-virtual {p2}, LJ3/w;->A()LK3/z;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v0, LK3/t$a;

    .line 36
    .line 37
    iget-object v1, p0, LJ3/v;->d:LG3/j;

    .line 38
    .line 39
    invoke-virtual {v1}, LG3/j;->g()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-direct {v0, p0, p2, v1, p3}, LK3/t$a;-><init>(LK3/t;LJ3/w;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, LK3/z;->a(LK3/z$a;)V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    return-object p1
.end method

.method public t(LG3/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, LK3/t;->o:LJ3/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LJ3/v;->t(LG3/f;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public u()I
    .locals 1

    .line 1
    iget-object v0, p0, LK3/t;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->u()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
