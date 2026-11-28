.class public LL3/a;
.super LL3/f;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>(LG3/j;LG3/k;LS3/e;LJ3/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;",
            "LS3/e;",
            "LJ3/y;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LL3/f;-><init>(LG3/j;LG3/k;LS3/e;LJ3/y;)V

    return-void
.end method

.method public constructor <init>(LG3/j;LG3/k;LS3/e;LJ3/y;LG3/k;LJ3/s;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;",
            "LS3/e;",
            "LJ3/y;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;",
            "LJ3/s;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct/range {p0 .. p7}, LL3/f;-><init>(LG3/j;LG3/k;LS3/e;LJ3/y;LG3/k;LJ3/s;Ljava/lang/Boolean;)V

    return-void
.end method

.method public constructor <init>(LL3/a;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LL3/f;-><init>(LL3/f;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p3, Ljava/util/Collection;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LL3/a;->v0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/util/Collection;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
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
    invoke-virtual {p3, p1, p2}, LS3/e;->d(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public s0(LG3/g;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            ")",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public v0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/util/Collection;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/g;",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-super {p0, p1, p2, p3}, LL3/f;->v0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/util/Collection;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->y3()Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    if-nez p3, :cond_1

    .line 13
    .line 14
    new-instance p3, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-direct {p3, v0}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1, p2, p3}, LL3/f;->w0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/util/Collection;)Ljava/util/Collection;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_1
    new-instance p3, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-super {p0, p1, p2, p3}, LL3/f;->v0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/util/Collection;)Ljava/util/Collection;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance p2, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-direct {p2, p3, v0, p1}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(IZLjava/util/Collection;)V

    .line 42
    .line 43
    .line 44
    return-object p2
.end method

.method public bridge synthetic x0(LG3/k;LG3/k;LS3/e;LJ3/s;Ljava/lang/Boolean;)LL3/f;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LL3/a;->y0(LG3/k;LG3/k;LS3/e;LJ3/s;Ljava/lang/Boolean;)LL3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y0(LG3/k;LG3/k;LS3/e;LJ3/s;Ljava/lang/Boolean;)LL3/a;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;",
            "LG3/k<",
            "*>;",
            "LS3/e;",
            "LJ3/s;",
            "Ljava/lang/Boolean;",
            ")",
            "LL3/a;"
        }
    .end annotation

    .line 1
    new-instance v8, LL3/a;

    .line 2
    .line 3
    iget-object v1, p0, LL3/g;->e:LG3/j;

    .line 4
    .line 5
    iget-object v4, p0, LL3/f;->k:LJ3/y;

    .line 6
    .line 7
    move-object v0, v8

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v5, p1

    .line 11
    move-object v6, p4

    .line 12
    move-object v7, p5

    .line 13
    invoke-direct/range {v0 .. v7}, LL3/a;-><init>(LG3/j;LG3/k;LS3/e;LJ3/y;LG3/k;LJ3/s;Ljava/lang/Boolean;)V

    .line 14
    .line 15
    .line 16
    return-object v8
.end method
