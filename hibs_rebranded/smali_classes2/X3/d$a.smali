.class public final LX3/d$a;
.super LW3/d;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final u:LW3/d;

.field public final v:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LW3/d;[Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW3/d;",
            "[",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LW3/d;-><init>(LW3/d;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX3/d$a;->u:LW3/d;

    .line 5
    .line 6
    iput-object p2, p0, LX3/d$a;->v:[Ljava/lang/Class;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic N(La4/s;)LW3/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LX3/d$a;->U(La4/s;)LX3/d$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final T(Ljava/lang/Class;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, LX3/d$a;->v:[Ljava/lang/Class;

    .line 6
    .line 7
    array-length v1, v1

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v1, :cond_2

    .line 11
    .line 12
    iget-object v4, p0, LX3/d$a;->v:[Ljava/lang/Class;

    .line 13
    .line 14
    aget-object v4, v4, v3

    .line 15
    .line 16
    invoke-virtual {v4, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    return v0

    .line 23
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    return v2
.end method

.method public U(La4/s;)LX3/d$a;
    .locals 2

    .line 1
    new-instance v0, LX3/d$a;

    .line 2
    .line 3
    iget-object v1, p0, LX3/d$a;->u:LW3/d;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LW3/d;->N(La4/s;)LW3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v1, p0, LX3/d$a;->v:[Ljava/lang/Class;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, LX3/d$a;-><init>(LW3/d;[Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public h(LQ3/l;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/E;->n()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LX3/d$a;->T(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-super {p0, p1, p2}, LW3/d;->h(LQ3/l;LG3/E;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public m(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, LG3/E;->n()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LX3/d$a;->T(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LX3/d$a;->u:LW3/d;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2, p3}, LW3/d;->m(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, LX3/d$a;->u:LW3/d;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2, p3}, LW3/d;->p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, LG3/E;->n()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LX3/d$a;->T(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LX3/d$a;->u:LW3/d;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2, p3}, LW3/d;->n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, LX3/d$a;->u:LW3/d;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2, p3}, LW3/d;->o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public u(LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/d$a;->u:LW3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LW3/d;->u(LG3/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v(LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/d$a;->u:LW3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LW3/d;->v(LG3/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
