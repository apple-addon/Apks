.class public abstract LL3/x;
.super LL3/A;
.source "SourceFile"

# interfaces
.implements LJ3/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LL3/A<",
        "TT;>;",
        "LJ3/i;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final e:LG3/j;

.field public final f:LJ3/y;

.field public final g:LS3/e;

.field public final h:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LG3/j;LJ3/y;LS3/e;LG3/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LJ3/y;",
            "LS3/e;",
            "LG3/k<",
            "*>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, LL3/A;-><init>(LG3/j;)V

    .line 4
    iput-object p2, p0, LL3/x;->f:LJ3/y;

    .line 5
    iput-object p1, p0, LL3/x;->e:LG3/j;

    .line 6
    iput-object p4, p0, LL3/x;->h:LG3/k;

    .line 7
    iput-object p3, p0, LL3/x;->g:LS3/e;

    return-void
.end method

.method public constructor <init>(LG3/j;LS3/e;LG3/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LS3/e;",
            "LG3/k<",
            "*>;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0, p2, p3}, LL3/x;-><init>(LG3/j;LJ3/y;LS3/e;LG3/k;)V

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
    iget-object v0, p0, LL3/x;->h:LG3/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LL3/x;->e:LG3/j;

    .line 6
    .line 7
    invoke-virtual {v0}, LG3/j;->Q()LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0, p2}, LG3/g;->M(LG3/j;LG3/d;)LG3/k;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, p0, LL3/x;->e:LG3/j;

    .line 17
    .line 18
    invoke-virtual {v1}, LG3/j;->Q()LG3/j;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1, v0, p2, v1}, LG3/g;->h0(LG3/k;LG3/d;LG3/j;)LG3/k;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :goto_0
    iget-object v0, p0, LL3/x;->g:LS3/e;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, p2}, LS3/e;->g(LG3/d;)LS3/e;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_1
    iget-object p2, p0, LL3/x;->h:LG3/k;

    .line 35
    .line 36
    if-ne p1, p2, :cond_2

    .line 37
    .line 38
    iget-object p2, p0, LL3/x;->g:LS3/e;

    .line 39
    .line 40
    if-ne v0, p2, :cond_2

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_2
    invoke-virtual {p0, v0, p1}, LL3/x;->q0(LS3/e;LG3/k;)LL3/x;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 2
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
    iget-object v0, p0, LL3/x;->f:LJ3/y;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    move-result-object v0

    .line 3
    invoke-virtual {p0, p1, p2, v0}, LL3/x;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    iget-object v0, p0, LL3/x;->g:LS3/e;

    if-nez v0, :cond_1

    iget-object v0, p0, LL3/x;->h:LG3/k;

    .line 5
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :cond_1
    iget-object v1, p0, LL3/x;->h:LG3/k;

    .line 6
    invoke-virtual {v1, p1, p2, v0}, LG3/k;->deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;

    move-result-object p1

    .line 7
    :goto_0
    invoke-virtual {p0, p1}, LL3/x;->n0(Ljava/lang/Object;)Ljava/lang/Object;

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
            "TT;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 8
    iget-object v0, p0, LL3/x;->h:LG3/k;

    invoke-virtual {p2}, LG3/g;->U()LG3/f;

    move-result-object v1

    invoke-virtual {v0, v1}, LG3/k;->supportsUpdate(LG3/f;)Ljava/lang/Boolean;

    move-result-object v0

    .line 9
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LL3/x;->g:LS3/e;

    if-eqz v0, :cond_0

    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p0, p3}, LL3/x;->m0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    .line 11
    iget-object p3, p0, LL3/x;->g:LS3/e;

    if-nez p3, :cond_1

    iget-object p3, p0, LL3/x;->h:LG3/k;

    .line 12
    invoke-virtual {p3, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :cond_1
    iget-object v0, p0, LL3/x;->h:LG3/k;

    .line 13
    invoke-virtual {v0, p1, p2, p3}, LG3/k;->deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;

    move-result-object p1

    .line 14
    :goto_0
    invoke-virtual {p0, p1}, LL3/x;->n0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 15
    :cond_2
    iget-object v1, p0, LL3/x;->h:LG3/k;

    invoke-virtual {v1, p1, p2, v0}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_2

    .line 16
    :cond_3
    :goto_1
    iget-object v0, p0, LL3/x;->g:LS3/e;

    if-nez v0, :cond_4

    iget-object v0, p0, LL3/x;->h:LG3/k;

    .line 17
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_2

    :cond_4
    iget-object v1, p0, LL3/x;->h:LG3/k;

    .line 18
    invoke-virtual {v1, p1, p2, v0}, LG3/k;->deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;

    move-result-object p1

    .line 19
    :goto_2
    invoke-virtual {p0, p3, p1}, LL3/x;->o0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object p3, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p1, p3}, Lcom/fasterxml/jackson/core/l;->u3(Lcom/fasterxml/jackson/core/p;)Z

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p2}, LL3/x;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object p3, p0, LL3/x;->g:LS3/e;

    .line 15
    .line 16
    if-nez p3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1, p2}, LL3/x;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    invoke-virtual {p3, p1, p2}, LS3/e;->c(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, LL3/x;->n0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public f0()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/x;->e:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEmptyAccessPattern()La4/a;
    .locals 1

    .line 1
    sget-object v0, La4/a;->c:La4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEmptyValue(LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LL3/x;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getNullAccessPattern()La4/a;
    .locals 1

    .line 1
    sget-object v0, La4/a;->c:La4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract getNullValue(LG3/g;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation
.end method

.method public abstract m0(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract n0(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract o0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract q0(LS3/e;LG3/k;)LL3/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/e;",
            "LG3/k<",
            "*>;)",
            "LL3/x<",
            "TT;>;"
        }
    .end annotation
.end method

.method public supportsUpdate(LG3/f;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/x;->h:LG3/k;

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
    invoke-virtual {v0, p1}, LG3/k;->supportsUpdate(LG3/f;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    return-object p1
.end method
