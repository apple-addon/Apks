.class public LJ3/k;
.super LJ3/v;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final o:LO3/l;

.field public final p:Ljava/lang/Object;

.field public q:LJ3/v;

.field public final r:I

.field public s:Z


# direct methods
.method public constructor <init>(LG3/y;LG3/j;LG3/y;LS3/e;La4/b;LO3/l;ILjava/lang/Object;LG3/x;)V
    .locals 8

    .line 1
    move-object v7, p0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p9

    .line 2
    invoke-direct/range {v0 .. v6}, LJ3/v;-><init>(LG3/y;LG3/j;LG3/y;LS3/e;La4/b;LG3/x;)V

    move-object v0, p6

    .line 3
    iput-object v0, v7, LJ3/k;->o:LO3/l;

    move v0, p7

    .line 4
    iput v0, v7, LJ3/k;->r:I

    move-object/from16 v0, p8

    .line 5
    iput-object v0, v7, LJ3/k;->p:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 6
    iput-object v0, v7, LJ3/k;->q:LJ3/v;

    return-void
.end method

.method public constructor <init>(LJ3/k;LG3/k;LJ3/s;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/k;",
            "LG3/k<",
            "*>;",
            "LJ3/s;",
            ")V"
        }
    .end annotation

    .line 13
    invoke-direct {p0, p1, p2, p3}, LJ3/v;-><init>(LJ3/v;LG3/k;LJ3/s;)V

    .line 14
    iget-object p2, p1, LJ3/k;->o:LO3/l;

    iput-object p2, p0, LJ3/k;->o:LO3/l;

    .line 15
    iget-object p2, p1, LJ3/k;->p:Ljava/lang/Object;

    iput-object p2, p0, LJ3/k;->p:Ljava/lang/Object;

    .line 16
    iget-object p2, p1, LJ3/k;->q:LJ3/v;

    iput-object p2, p0, LJ3/k;->q:LJ3/v;

    .line 17
    iget p2, p1, LJ3/k;->r:I

    iput p2, p0, LJ3/k;->r:I

    .line 18
    iget-boolean p1, p1, LJ3/k;->s:Z

    iput-boolean p1, p0, LJ3/k;->s:Z

    return-void
.end method

.method public constructor <init>(LJ3/k;LG3/y;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2}, LJ3/v;-><init>(LJ3/v;LG3/y;)V

    .line 8
    iget-object p2, p1, LJ3/k;->o:LO3/l;

    iput-object p2, p0, LJ3/k;->o:LO3/l;

    .line 9
    iget-object p2, p1, LJ3/k;->p:Ljava/lang/Object;

    iput-object p2, p0, LJ3/k;->p:Ljava/lang/Object;

    .line 10
    iget-object p2, p1, LJ3/k;->q:LJ3/v;

    iput-object p2, p0, LJ3/k;->q:LJ3/v;

    .line 11
    iget p2, p1, LJ3/k;->r:I

    iput p2, p0, LJ3/k;->r:I

    .line 12
    iget-boolean p1, p1, LJ3/k;->s:Z

    iput-boolean p1, p0, LJ3/k;->s:Z

    return-void
.end method


# virtual methods
.method public G()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LJ3/k;->s:Z

    .line 2
    .line 3
    return v0
.end method

.method public H()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LJ3/k;->s:Z

    .line 3
    .line 4
    return-void
.end method

.method public I(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ3/k;->U()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LJ3/k;->q:LJ3/v;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, LJ3/v;->I(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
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
    invoke-virtual {p0}, LJ3/k;->U()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LJ3/k;->q:LJ3/v;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, LJ3/v;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public P(LG3/y;)LJ3/v;
    .locals 1

    .line 1
    new-instance v0, LJ3/k;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/k;-><init>(LJ3/k;LG3/y;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public Q(LJ3/s;)LJ3/v;
    .locals 2

    .line 1
    new-instance v0, LJ3/k;

    .line 2
    .line 3
    iget-object v1, p0, LJ3/v;->g:LG3/k;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, LJ3/k;-><init>(LJ3/k;LG3/k;LJ3/s;)V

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
    new-instance v0, LJ3/k;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, v1}, LJ3/k;-><init>(LJ3/k;LG3/k;LJ3/s;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final T(Lcom/fasterxml/jackson/core/l;LG3/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "No fallback setter/field defined for creator property \'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LJ3/v;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, "\'"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, LJ3/v;->getType()LG3/j;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p2, p1, v0}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-virtual {p0}, LJ3/v;->getType()LG3/j;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-static {p1, v0, p2}, LM3/b;->C(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)LM3/b;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    throw p1
.end method

.method public final U()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/k;->q:LJ3/v;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0, v0}, LJ3/k;->T(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public V(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/k;->p:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p2}, La4/h;->i(Ljava/lang/Object;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, LJ3/v;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/4 v3, 0x2

    .line 22
    new-array v3, v3, [Ljava/lang/Object;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    aput-object v1, v3, v4

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    aput-object v2, v3, v1

    .line 29
    .line 30
    const-string v1, "Property \'%s\' (type %s) has no injectable value id configured"

    .line 31
    .line 32
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p1, v0, v1}, LG3/e;->A(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, LJ3/k;->p:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {p1, v0, p0, p2}, LG3/g;->N(Ljava/lang/Object;LG3/d;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public W(LG3/g;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/k;->V(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p2, p1}, LJ3/k;->I(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public X(LJ3/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/k;->q:LJ3/v;

    .line 2
    .line 3
    return-void
.end method

.method public e()LO3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/k;->o:LO3/l;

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
    iget-object v0, p0, LJ3/k;->o:LO3/l;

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
    invoke-virtual {v0, p1}, LO3/h;->d(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getMetadata()LG3/x;
    .locals 2

    .line 1
    invoke-super {p0}, LO3/v;->getMetadata()LG3/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LJ3/k;->q:LJ3/v;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, LO3/v;->getMetadata()LG3/x;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, LG3/x;->g()LG3/x$a;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LG3/x;->p(LG3/x$a;)LG3/x;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    return-object v0
.end method

.method public q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ3/k;->U()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LJ3/k;->q:LJ3/v;

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p3, p1}, LJ3/v;->I(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ3/k;->U()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LJ3/k;->q:LJ3/v;

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p3, p1}, LJ3/v;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public t(LG3/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/k;->q:LJ3/v;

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

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[creator property, name \'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LJ3/v;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, "\'; inject id \'"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LJ3/k;->p:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, "\']"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public u()I
    .locals 1

    .line 1
    iget v0, p0, LJ3/k;->r:I

    .line 2
    .line 3
    return v0
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/k;->p:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
