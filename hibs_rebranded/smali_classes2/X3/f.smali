.class public final LX3/f;
.super LY3/F;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/F<",
        "Ljava/util/List<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final d:LX3/f;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LX3/f;

    .line 2
    .line 3
    invoke-direct {v0}, LX3/f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LX3/f;->d:LX3/f;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, Ljava/util/List;

    invoke-direct {p0, v0}, LY3/F;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LX3/f;Ljava/lang/Boolean;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, LY3/F;-><init>(LY3/F;Ljava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public A(LQ3/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    sget-object v0, LQ3/d;->a:LQ3/d;

    .line 2
    .line 3
    invoke-interface {p1, v0}, LQ3/b;->g(LQ3/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public B()LG3/m;
    .locals 2

    .line 1
    const-string v0, "string"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, v0, v1}, LY3/M;->h(Ljava/lang/String;Z)LV3/v;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public bridge synthetic D(Ljava/util/Collection;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LX3/f;->G(Ljava/util/List;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public E(Ljava/util/List;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/fasterxml/jackson/core/i;",
            "LG3/E;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_2

    .line 7
    .line 8
    iget-object v2, p0, LY3/F;->c:Ljava/lang/Boolean;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    sget-object v2, LG3/D;->u:LG3/D;

    .line 13
    .line 14
    invoke-virtual {p3, v2}, LG3/E;->y0(LG3/D;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    :cond_0
    iget-object v2, p0, LY3/F;->c:Ljava/lang/Boolean;

    .line 21
    .line 22
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 23
    .line 24
    if-ne v2, v3, :cond_2

    .line 25
    .line 26
    :cond_1
    invoke-virtual {p0, p1, p2, p3, v1}, LX3/f;->F(Ljava/util/List;Lcom/fasterxml/jackson/core/i;LG3/E;I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    invoke-virtual {p2, p1, v0}, Lcom/fasterxml/jackson/core/i;->V3(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1, p2, p3, v0}, LX3/f;->F(Ljava/util/List;Lcom/fasterxml/jackson/core/i;LG3/E;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final F(Ljava/util/List;Lcom/fasterxml/jackson/core/i;LG3/E;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/fasterxml/jackson/core/i;",
            "LG3/E;",
            "I)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p4, :cond_1

    .line 3
    .line 4
    :try_start_0
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Ljava/lang/String;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :catch_0
    move-exception p2

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    invoke-virtual {p2, v1}, Lcom/fasterxml/jackson/core/i;->b4(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_2
    invoke-virtual {p0, p3, p2, p1, v0}, LY3/M;->x(LG3/E;Ljava/lang/Throwable;Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public G(Ljava/util/List;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/fasterxml/jackson/core/i;",
            "LG3/E;",
            "LS3/h;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p4, p1, v0}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p4, p2, v0}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->H1(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p0, p1, p2, p3, v1}, LX3/f;->F(Ljava/util/List;Lcom/fasterxml/jackson/core/i;LG3/E;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p4, p2, v0}, LS3/h;->v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX3/f;->E(Ljava/util/List;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LX3/f;->G(Ljava/util/List;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(LG3/d;Ljava/lang/Boolean;)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/d;",
            "Ljava/lang/Boolean;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance p1, LX3/f;

    .line 2
    .line 3
    invoke-direct {p1, p0, p2}, LX3/f;-><init>(LX3/f;Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method
