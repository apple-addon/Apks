.class public LW3/e;
.super LY3/d;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1dL


# direct methods
.method public constructor <init>(LG3/j;LW3/f;[LW3/d;[LW3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LY3/d;-><init>(LG3/j;LW3/f;[LW3/d;[LW3/d;)V

    return-void
.end method

.method public constructor <init>(LY3/d;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LY3/d;-><init>(LY3/d;)V

    return-void
.end method

.method public constructor <init>(LY3/d;LX3/i;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, LY3/d;-><init>(LY3/d;LX3/i;)V

    return-void
.end method

.method public constructor <init>(LY3/d;LX3/i;Ljava/lang/Object;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3}, LY3/d;-><init>(LY3/d;LX3/i;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(LY3/d;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/d;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p1, p2}, LY3/d;-><init>(LY3/d;Ljava/util/Set;)V

    return-void
.end method

.method public static O(LG3/j;)LW3/e;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, LW3/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, LY3/d;->l:[LW3/d;

    .line 5
    .line 6
    invoke-direct {v0, p0, v1, v2, v1}, LW3/e;-><init>(LG3/j;LW3/f;[LW3/d;[LW3/d;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static P(LG3/j;LW3/f;)LW3/e;
    .locals 3

    .line 1
    new-instance v0, LW3/e;

    .line 2
    .line 3
    sget-object v1, LY3/d;->l:[LW3/d;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, p0, p1, v1, v2}, LW3/e;-><init>(LG3/j;LW3/f;[LW3/d;[LW3/d;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public E()LY3/d;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/d;->i:LX3/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LY3/d;->f:LW3/a;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LY3/d;->g:Ljava/lang/Object;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, LX3/b;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LX3/b;-><init>(LY3/d;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    return-object p0
.end method

.method public K(Ljava/lang/Object;)LY3/d;
    .locals 2

    .line 1
    new-instance v0, LW3/e;

    .line 2
    .line 3
    iget-object v1, p0, LY3/d;->i:LX3/i;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, LW3/e;-><init>(LY3/d;LX3/i;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public L(Ljava/util/Set;)LY3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LY3/d;"
        }
    .end annotation

    .line 1
    new-instance v0, LW3/e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LW3/e;-><init>(LY3/d;Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public N(LX3/i;)LY3/d;
    .locals 2

    .line 1
    new-instance v0, LW3/e;

    .line 2
    .line 3
    iget-object v1, p0, LY3/d;->g:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, LW3/e;-><init>(LY3/d;LX3/i;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/d;->i:LX3/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->H1(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, p1, p2, p3, v0}, LY3/d;->C(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->X3(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LY3/d;->g:Ljava/lang/Object;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->I(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->i3()V

    .line 28
    .line 29
    .line 30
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
    const-string v1, "BeanSerializer for "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method public unwrappingSerializer(La4/s;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/s;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LX3/t;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LX3/t;-><init>(LY3/d;La4/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic withFilterId(Ljava/lang/Object;)LG3/o;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LW3/e;->K(Ljava/lang/Object;)LY3/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
