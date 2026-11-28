.class public abstract LJ3/v$a;
.super LJ3/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ3/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# instance fields
.field public final o:LJ3/v;


# direct methods
.method public constructor <init>(LJ3/v;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJ3/v;-><init>(LJ3/v;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ3/v$a;->o:LJ3/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public A()I
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->A()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public B()LG3/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->B()LG3/k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public C()LS3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->C()LS3/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->D()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public E()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->E()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public F()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->F()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public I(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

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
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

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

.method public O(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public P(LG3/y;)LJ3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ3/v;->P(LG3/y;)LJ3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LJ3/v$a;->T(LJ3/v;)LJ3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public Q(LJ3/s;)LJ3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ3/v;->Q(LJ3/s;)LJ3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LJ3/v$a;->T(LJ3/v;)LJ3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public S(LG3/k;)LJ3/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;)",
            "LJ3/v;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ3/v;->S(LG3/k;)LJ3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LJ3/v$a;->T(LJ3/v;)LJ3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public T(LJ3/v;)LJ3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, LJ3/v$a;->V(LJ3/v;)LJ3/v;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public U()LJ3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract V(LJ3/v;)LJ3/v;
.end method

.method public e()LO3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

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
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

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

.method public o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ3/v;->o(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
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
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public t(LG3/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ3/v;->t(LG3/f;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public u()I
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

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

.method public v()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->v()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->w()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public x()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->x()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public z()LO3/z;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ3/v;->z()LO3/z;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
