.class public abstract LL3/i;
.super LL3/A;
.source "SourceFile"

# interfaces
.implements LJ3/i;
.implements LJ3/t;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LL3/A<",
        "Ljava/lang/Object;",
        ">;",
        "LJ3/i;",
        "LJ3/t;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final e:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LG3/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/k;->handledType()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, LL3/A;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, LL3/i;->e:LG3/k;

    .line 9
    .line 10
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
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/k;->handledType()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LL3/i;->e:LG3/k;

    .line 12
    .line 13
    invoke-virtual {p1, v1, p2, v0}, LG3/g;->h0(LG3/k;LG3/d;LG3/j;)LG3/k;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p2, p0, LL3/i;->e:LG3/k;

    .line 18
    .line 19
    if-ne p1, p2, :cond_0

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p0, p1}, LL3/i;->m0(LG3/k;)LG3/k;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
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
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    instance-of v1, v0, LJ3/t;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LJ3/t;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LJ3/t;->c(LG3/g;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, LL3/i;->e:LG3/k;

    invoke-virtual {v0, p1, p2, p3}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/k;->deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public findBackReference(Ljava/lang/String;)LJ3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/k;->findBackReference(Ljava/lang/String;)LJ3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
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
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEmptyValue(LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/k;->getEmptyValue(LG3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getKnownPropertyNames()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/k;->getKnownPropertyNames()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getNullAccessPattern()La4/a;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/k;->getNullAccessPattern()La4/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getNullValue(LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/k;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getObjectIdReader()LK3/s;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/k;->getObjectIdReader()LK3/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public isCachable()Z
    .locals 1

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/k;->isCachable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public abstract m0(LG3/k;)LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;)",
            "LG3/k<",
            "*>;"
        }
    .end annotation
.end method

.method public replaceDelegatee(LG3/k;)LG3/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;)",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, LL3/i;->m0(LG3/k;)LG3/k;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public supportsUpdate(LG3/f;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/i;->e:LG3/k;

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
