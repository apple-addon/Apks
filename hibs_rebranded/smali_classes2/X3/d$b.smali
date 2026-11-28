.class public final LX3/d$b;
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
    name = "b"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final u:LW3/d;

.field public final v:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LW3/d;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW3/d;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LW3/d;-><init>(LW3/d;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX3/d$b;->u:LW3/d;

    .line 5
    .line 6
    iput-object p2, p0, LX3/d$b;->v:Ljava/lang/Class;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic N(La4/s;)LW3/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LX3/d$b;->T(La4/s;)LX3/d$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public T(La4/s;)LX3/d$b;
    .locals 2

    .line 1
    new-instance v0, LX3/d$b;

    .line 2
    .line 3
    iget-object v1, p0, LX3/d$b;->u:LW3/d;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LW3/d;->N(La4/s;)LW3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v1, p0, LX3/d$b;->v:Ljava/lang/Class;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, LX3/d$b;-><init>(LW3/d;Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public h(LQ3/l;LG3/E;)V
    .locals 2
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
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, LX3/d$b;->v:Ljava/lang/Class;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :cond_0
    invoke-super {p0, p1, p2}, LW3/d;->h(LQ3/l;LG3/E;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public m(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 2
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
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LX3/d$b;->v:Ljava/lang/Class;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, LX3/d$b;->u:LW3/d;

    .line 17
    .line 18
    invoke-virtual {v0, p1, p2, p3}, LW3/d;->p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 19
    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, LX3/d$b;->u:LW3/d;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2, p3}, LW3/d;->m(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 25
    .line 26
    .line 27
    :goto_1
    return-void
.end method

.method public n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 2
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
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LX3/d$b;->v:Ljava/lang/Class;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, LX3/d$b;->u:LW3/d;

    .line 17
    .line 18
    invoke-virtual {v0, p1, p2, p3}, LW3/d;->o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 19
    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, LX3/d$b;->u:LW3/d;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2, p3}, LW3/d;->n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 25
    .line 26
    .line 27
    :goto_1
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
    iget-object v0, p0, LX3/d$b;->u:LW3/d;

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
    iget-object v0, p0, LX3/d$b;->u:LW3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LW3/d;->v(LG3/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
