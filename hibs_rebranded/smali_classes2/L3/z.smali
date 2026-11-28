.class public LL3/z;
.super LL3/A;
.source "SourceFile"

# interfaces
.implements LJ3/i;
.implements LJ3/t;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LL3/A<",
        "TT;>;",
        "LJ3/i;",
        "LJ3/t;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final e:La4/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La4/j<",
            "Ljava/lang/Object;",
            "TT;>;"
        }
    .end annotation
.end field

.field public final f:LG3/j;

.field public final g:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LL3/z;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL3/z<",
            "TT;>;)V"
        }
    .end annotation

    .line 9
    invoke-direct {p0, p1}, LL3/A;-><init>(LL3/A;)V

    .line 10
    iget-object v0, p1, LL3/z;->e:La4/j;

    iput-object v0, p0, LL3/z;->e:La4/j;

    .line 11
    iget-object v0, p1, LL3/z;->f:LG3/j;

    iput-object v0, p0, LL3/z;->f:LG3/j;

    .line 12
    iget-object p1, p1, LL3/z;->g:LG3/k;

    iput-object p1, p0, LL3/z;->g:LG3/k;

    return-void
.end method

.method public constructor <init>(La4/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/j<",
            "*TT;>;)V"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/lang/Object;

    invoke-direct {p0, v0}, LL3/A;-><init>(Ljava/lang/Class;)V

    .line 2
    iput-object p1, p0, LL3/z;->e:La4/j;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, LL3/z;->f:LG3/j;

    .line 4
    iput-object p1, p0, LL3/z;->g:LG3/k;

    return-void
.end method

.method public constructor <init>(La4/j;LG3/j;LG3/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/j<",
            "Ljava/lang/Object;",
            "TT;>;",
            "LG3/j;",
            "LG3/k<",
            "*>;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p2}, LL3/A;-><init>(LG3/j;)V

    .line 6
    iput-object p1, p0, LL3/z;->e:La4/j;

    .line 7
    iput-object p2, p0, LL3/z;->f:LG3/j;

    .line 8
    iput-object p3, p0, LL3/z;->g:LG3/k;

    return-void
.end method


# virtual methods
.method public a(LG3/g;LG3/d;)LG3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/d;",
            ")",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/z;->g:LG3/k;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, LL3/z;->f:LG3/j;

    .line 6
    .line 7
    invoke-virtual {p1, v0, p2, v1}, LG3/g;->h0(LG3/k;LG3/d;LG3/j;)LG3/k;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, LL3/z;->g:LG3/k;

    .line 12
    .line 13
    if-eq p1, p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, LL3/z;->e:La4/j;

    .line 16
    .line 17
    iget-object v0, p0, LL3/z;->f:LG3/j;

    .line 18
    .line 19
    invoke-virtual {p0, p2, v0, p1}, LL3/z;->o0(La4/j;LG3/j;LG3/k;)LL3/z;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    return-object p0

    .line 25
    :cond_1
    iget-object v0, p0, LL3/z;->e:La4/j;

    .line 26
    .line 27
    invoke-virtual {p1}, LG3/g;->u()LZ3/n;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v0, v1}, La4/j;->b(LZ3/n;)LG3/j;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v1, p0, LL3/z;->e:La4/j;

    .line 36
    .line 37
    invoke-virtual {p1, v0, p2}, LG3/g;->M(LG3/j;LG3/d;)LG3/k;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p0, v1, v0, p1}, LL3/z;->o0(La4/j;LG3/j;LG3/k;)LL3/z;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public c(LG3/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/z;->g:LG3/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, LJ3/t;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, LJ3/t;

    .line 10
    .line 11
    invoke-interface {v0, p1}, LJ3/t;->c(LG3/g;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/g;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/z;->g:LG3/k;

    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :cond_0
    invoke-virtual {p0, p1}, LL3/z;->n0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/g;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    iget-object v0, p0, LL3/z;->f:LG3/j;

    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, LL3/z;->g:LG3/k;

    invoke-virtual {v0, p1, p2, p3}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LL3/z;->m0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p3, p0, LL3/z;->g:LG3/k;

    .line 2
    .line 3
    invoke-virtual {p3, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, LL3/z;->n0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public getDelegatee()LG3/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/z;->g:LG3/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public handledType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/z;->g:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/k;->handledType()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v0, "Cannot update object of type %s (using deserializer for type %s)"

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iget-object p3, p0, LL3/z;->f:LG3/j;

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    new-array v0, v0, [Ljava/lang/Object;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    aput-object p3, v0, v1

    .line 35
    .line 36
    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method public n0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/z;->e:La4/j;

    .line 2
    .line 3
    invoke-interface {v0, p1}, La4/j;->convert(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public o0(La4/j;LG3/j;LG3/k;)LL3/z;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/j<",
            "Ljava/lang/Object;",
            "TT;>;",
            "LG3/j;",
            "LG3/k<",
            "*>;)",
            "LL3/z<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-class v0, LL3/z;

    .line 2
    .line 3
    const-string v1, "withDelegate"

    .line 4
    .line 5
    invoke-static {v0, p0, v1}, La4/h;->t0(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LL3/z;

    .line 9
    .line 10
    invoke-direct {v0, p1, p2, p3}, LL3/z;-><init>(La4/j;LG3/j;LG3/k;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public supportsUpdate(LG3/f;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/z;->g:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/k;->supportsUpdate(LG3/f;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
