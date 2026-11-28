.class public LY3/K$b;
.super LY3/M;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY3/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/M<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public transient c:LX3/k;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, LY3/M;-><init>(Ljava/lang/Class;Z)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, LX3/k;->c()LX3/k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, LY3/K$b;->c:LX3/k;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LY3/M;->v(LQ3/g;LG3/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, LX3/k;->c()LX3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, LY3/K$b;->c:LX3/k;

    .line 6
    .line 7
    return-object p0
.end method

.method public serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LY3/K$b;->c:LX3/k;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v1, v0, p3}, LY3/K$b;->z(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    :cond_0
    invoke-virtual {v2, p1, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public z(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/k;",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/E;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    new-instance p3, LY3/K$a;

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-direct {p3, v0, p2}, LY3/K$a;-><init>(ILjava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2, p3}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LY3/K$b;->c:LX3/k;

    .line 17
    .line 18
    return-object p3

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, p2, p3, v0}, LX3/k;->f(Ljava/lang/Class;LG3/E;LG3/d;)LX3/k$d;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iget-object p3, p2, LX3/k$d;->b:LX3/k;

    .line 25
    .line 26
    if-eq p1, p3, :cond_1

    .line 27
    .line 28
    iput-object p3, p0, LY3/K$b;->c:LX3/k;

    .line 29
    .line 30
    :cond_1
    iget-object p1, p2, LX3/k$d;->a:LG3/o;

    .line 31
    .line 32
    return-object p1
.end method
