.class public LY3/t;
.super LW3/o;
.source "SourceFile"


# static fields
.field public static final i:LG3/d;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final c:LS3/h;

.field public final d:LG3/d;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public h:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG3/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, LG3/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY3/t;->i:LG3/d;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LS3/h;LG3/d;)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    sget-object v0, LG3/x;->j:LG3/x;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {p2}, LG3/d;->getMetadata()LG3/x;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-direct {p0, v0}, LW3/o;-><init>(LG3/x;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LY3/t;->c:LS3/h;

    .line 14
    .line 15
    if-nez p2, :cond_1

    .line 16
    .line 17
    sget-object p2, LY3/t;->i:LG3/d;

    .line 18
    .line 19
    :cond_1
    iput-object p2, p0, LY3/t;->d:LG3/d;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public c()LG3/y;
    .locals 2

    .line 1
    new-instance v0, LG3/y;

    .line 2
    .line 3
    invoke-virtual {p0}, LY3/t;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, LG3/y;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public e()LO3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/t;->d:LG3/d;

    .line 2
    .line 3
    invoke-interface {v0}, LG3/d;->e()LO3/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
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
    iget-object v0, p0, LY3/t;->d:LG3/d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LG3/d;->g(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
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
    iget-object v0, p0, LY3/t;->d:LG3/d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LG3/d;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LY3/t;->e:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public getType()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/t;->d:LG3/d;

    .line 2
    .line 3
    invoke-interface {v0}, LG3/d;->getType()LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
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
    iget-object v0, p0, LY3/t;->d:LG3/d;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LG3/d;->h(LQ3/l;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/t;->d:LG3/d;

    .line 2
    .line 3
    invoke-interface {v0}, LG3/d;->i()LG3/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k(LV3/v;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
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
    iget-object p1, p0, LY3/t;->c:LS3/h;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LY3/t;->h:LG3/o;

    .line 6
    .line 7
    iget-object v0, p0, LY3/t;->f:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, LY3/t;->h:LG3/o;

    .line 14
    .line 15
    iget-object v1, p0, LY3/t;->f:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {v0, v1, p2, p3, p1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LY3/t;->g:LG3/o;

    .line 2
    .line 3
    iget-object v0, p0, LY3/t;->e:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {p1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LY3/t;->c:LS3/h;

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, LY3/t;->h:LG3/o;

    .line 13
    .line 14
    iget-object v0, p0, LY3/t;->f:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {p1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, LY3/t;->h:LG3/o;

    .line 21
    .line 22
    iget-object v1, p0, LY3/t;->f:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {v0, v1, p2, p3, p1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->k()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LY3/t;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->H3(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public q()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/t;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public r(Ljava/lang/Object;LG3/o;LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LY3/t;->f:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2, p3}, LY3/t;->s(Ljava/lang/Object;Ljava/lang/Object;LG3/o;LG3/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public s(Ljava/lang/Object;Ljava/lang/Object;LG3/o;LG3/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LY3/t;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LY3/t;->f:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LY3/t;->g:LG3/o;

    .line 6
    .line 7
    iput-object p4, p0, LY3/t;->h:LG3/o;

    .line 8
    .line 9
    return-void
.end method

.method public t(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY3/t;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
