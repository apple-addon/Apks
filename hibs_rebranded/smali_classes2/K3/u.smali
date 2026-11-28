.class public final LK3/u;
.super LJ3/v;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final o:LK3/s;


# direct methods
.method public constructor <init>(LK3/s;LG3/x;)V
    .locals 3

    .line 1
    iget-object v0, p1, LK3/s;->b:LG3/y;

    invoke-virtual {p1}, LK3/s;->c()LG3/j;

    move-result-object v1

    .line 2
    invoke-virtual {p1}, LK3/s;->b()LG3/k;

    move-result-object v2

    .line 3
    invoke-direct {p0, v0, v1, p2, v2}, LJ3/v;-><init>(LG3/y;LG3/j;LG3/x;LG3/k;)V

    .line 4
    iput-object p1, p0, LK3/u;->o:LK3/s;

    return-void
.end method

.method public constructor <init>(LK3/u;LG3/k;LJ3/s;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK3/u;",
            "LG3/k<",
            "*>;",
            "LJ3/s;",
            ")V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p1, p2, p3}, LJ3/v;-><init>(LJ3/v;LG3/k;LJ3/s;)V

    .line 6
    iget-object p1, p1, LK3/u;->o:LK3/s;

    iput-object p1, p0, LK3/u;->o:LK3/s;

    return-void
.end method

.method public constructor <init>(LK3/u;LG3/y;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2}, LJ3/v;-><init>(LJ3/v;LG3/y;)V

    .line 8
    iget-object p1, p1, LK3/u;->o:LK3/s;

    iput-object p1, p0, LK3/u;->o:LK3/s;

    return-void
.end method


# virtual methods
.method public I(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LK3/u;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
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
    iget-object v0, p0, LK3/u;->o:LK3/s;

    .line 2
    .line 3
    iget-object v0, v0, LK3/s;->f:LJ3/v;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, LJ3/v;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p2, "Should not call set() on ObjectIdProperty that has no SettableBeanProperty"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public P(LG3/y;)LJ3/v;
    .locals 1

    .line 1
    new-instance v0, LK3/u;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LK3/u;-><init>(LK3/u;LG3/y;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public Q(LJ3/s;)LJ3/v;
    .locals 2

    .line 1
    new-instance v0, LK3/u;

    .line 2
    .line 3
    iget-object v1, p0, LJ3/v;->g:LG3/k;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, LK3/u;-><init>(LK3/u;LG3/k;LJ3/s;)V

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
    new-instance v0, LK3/u;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, v1}, LK3/u;-><init>(LK3/u;LG3/k;LJ3/s;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public e()LO3/h;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 0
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
    const/4 p1, 0x0

    .line 2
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
    invoke-virtual {p0, p1, p2, p3}, LK3/u;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->u3(Lcom/fasterxml/jackson/core/p;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, LK3/u;->o:LK3/s;

    .line 18
    .line 19
    iget-object v1, v0, LK3/s;->c:Lv3/L;

    .line 20
    .line 21
    iget-object v0, v0, LK3/s;->d:Lv3/N;

    .line 22
    .line 23
    invoke-virtual {p2, p1, v1, v0}, LG3/g;->Q(Ljava/lang/Object;Lv3/L;Lv3/N;)LK3/z;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p2, p3}, LK3/z;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, LK3/u;->o:LK3/s;

    .line 31
    .line 32
    iget-object p2, p2, LK3/s;->f:LJ3/v;

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p2, p3, p1}, LJ3/v;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    return-object p3
.end method
