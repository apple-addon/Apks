.class public LK3/n;
.super LJ3/v$a;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final p:LO3/h;


# direct methods
.method public constructor <init>(LJ3/v;LO3/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJ3/v$a;-><init>(LJ3/v;)V

    .line 2
    iput-object p2, p0, LK3/n;->p:LO3/h;

    return-void
.end method

.method public constructor <init>(LK3/n;LJ3/v;)V
    .locals 0

    .line 3
    invoke-direct {p0, p2}, LJ3/v$a;-><init>(LJ3/v;)V

    .line 4
    iget-object p1, p1, LK3/n;->p:LO3/h;

    iput-object p1, p0, LK3/n;->p:LO3/h;

    return-void
.end method

.method public static W(LJ3/v;LO3/h;)LK3/n;
    .locals 1

    .line 1
    new-instance v0, LK3/n;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LK3/n;-><init>(LJ3/v;LO3/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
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
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, LJ3/v;->I(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    :cond_0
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
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, LJ3/v;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    return-object p1
.end method

.method public V(LJ3/v;)LJ3/v;
    .locals 2

    .line 1
    new-instance v0, LK3/n;

    .line 2
    .line 3
    iget-object v1, p0, LK3/n;->p:LO3/h;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LK3/n;-><init>(LJ3/v;LO3/h;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/n;->p:LO3/h;

    .line 2
    .line 3
    invoke-virtual {v0, p3}, LO3/h;->s(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LJ3/v$a;->o:LJ3/v;

    .line 10
    .line 11
    invoke-virtual {v1, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, p0, LJ3/v$a;->o:LJ3/v;

    .line 17
    .line 18
    invoke-virtual {v1, p1, p2, v0}, LJ3/v;->s(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :goto_0
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    iget-object p2, p0, LJ3/v$a;->o:LJ3/v;

    .line 25
    .line 26
    invoke-virtual {p2, p3, p1}, LJ3/v;->I(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_1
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
    iget-object v0, p0, LK3/n;->p:LO3/h;

    .line 2
    .line 3
    invoke-virtual {v0, p3}, LO3/h;->s(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LJ3/v$a;->o:LJ3/v;

    .line 10
    .line 11
    invoke-virtual {v1, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, p0, LJ3/v$a;->o:LJ3/v;

    .line 17
    .line 18
    invoke-virtual {v1, p1, p2, v0}, LJ3/v;->s(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :goto_0
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p2, p0, LJ3/v$a;->o:LJ3/v;

    .line 27
    .line 28
    invoke-virtual {p2, p3, p1}, LJ3/v;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    return-object p3
.end method
