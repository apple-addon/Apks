.class public LY3/H;
.super LY3/M;
.source "SourceFile"

# interfaces
.implements LW3/j;
.implements LW3/p;
.implements LQ3/e;
.implements LR3/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/M<",
        "Ljava/lang/Object;",
        ">;",
        "LW3/j;",
        "LW3/p;",
        "LQ3/e;",
        "LR3/c;"
    }
.end annotation


# instance fields
.field public final c:La4/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La4/j<",
            "Ljava/lang/Object;",
            "*>;"
        }
    .end annotation
.end field

.field public final d:LG3/j;

.field public final e:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(La4/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/j<",
            "**>;)V"
        }
    .end annotation

    .line 6
    const-class v0, Ljava/lang/Object;

    invoke-direct {p0, v0}, LY3/M;-><init>(Ljava/lang/Class;)V

    .line 7
    iput-object p1, p0, LY3/H;->c:La4/j;

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, LY3/H;->d:LG3/j;

    .line 9
    iput-object p1, p0, LY3/H;->e:LG3/o;

    return-void
.end method

.method public constructor <init>(La4/j;LG3/j;LG3/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/j<",
            "Ljava/lang/Object;",
            "*>;",
            "LG3/j;",
            "LG3/o<",
            "*>;)V"
        }
    .end annotation

    .line 10
    invoke-direct {p0, p2}, LY3/M;-><init>(LG3/j;)V

    .line 11
    iput-object p1, p0, LY3/H;->c:La4/j;

    .line 12
    iput-object p2, p0, LY3/H;->d:LG3/j;

    .line 13
    iput-object p3, p0, LY3/H;->e:LG3/o;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;La4/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "La4/j<",
            "TT;*>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LY3/M;-><init>(Ljava/lang/Class;Z)V

    .line 3
    iput-object p2, p0, LY3/H;->c:La4/j;

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, LY3/H;->d:LG3/j;

    .line 5
    iput-object p1, p0, LY3/H;->e:LG3/o;

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/H;->c:La4/j;

    .line 2
    .line 3
    invoke-interface {v0, p1}, La4/j;->convert(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public B()La4/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "La4/j<",
            "Ljava/lang/Object;",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/H;->c:La4/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public C(La4/j;LG3/j;LG3/o;)LY3/H;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/j<",
            "Ljava/lang/Object;",
            "*>;",
            "LG3/j;",
            "LG3/o<",
            "*>;)",
            "LY3/H;"
        }
    .end annotation

    .line 1
    const-class v0, LY3/H;

    .line 2
    .line 3
    const-string v1, "withDelegate"

    .line 4
    .line 5
    invoke-static {v0, p0, v1}, La4/h;->t0(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LY3/H;

    .line 9
    .line 10
    invoke-direct {v0, p1, p2, p3}, LY3/H;-><init>(La4/j;LG3/j;LG3/o;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/H;->e:LG3/o;

    .line 2
    .line 3
    instance-of v1, v0, LR3/c;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LR3/c;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, LR3/c;->a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-super {p0, p1, p2}, LY3/M;->a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/H;->e:LG3/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, LG3/o;->acceptJsonFormatVisitor(LQ3/g;LG3/j;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public b(LG3/E;Ljava/lang/reflect/Type;Z)LG3/m;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/H;->e:LG3/o;

    .line 2
    .line 3
    instance-of v1, v0, LR3/c;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LR3/c;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2, p3}, LR3/c;->b(LG3/E;Ljava/lang/reflect/Type;Z)LG3/m;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-super {p0, p1, p2}, LY3/M;->a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public c(LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/H;->e:LG3/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, LW3/p;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, LW3/p;

    .line 10
    .line 11
    invoke-interface {v0, p1}, LW3/p;->c(LG3/E;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/H;->e:LG3/o;

    .line 2
    .line 3
    iget-object v1, p0, LY3/H;->d:LG3/j;

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LY3/H;->c:La4/j;

    .line 10
    .line 11
    invoke-virtual {p1}, LG3/E;->u()LZ3/n;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v1, v2}, La4/j;->a(LZ3/n;)LG3/j;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :cond_0
    invoke-virtual {v1}, LG3/j;->X()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1, v1}, LG3/E;->f0(LG3/j;)LG3/o;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_1
    instance-of v2, v0, LW3/j;

    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1, v0, p2}, LG3/E;->u0(LG3/o;LG3/d;)LG3/o;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :cond_2
    iget-object p1, p0, LY3/H;->e:LG3/o;

    .line 38
    .line 39
    if-ne v0, p1, :cond_3

    .line 40
    .line 41
    iget-object p1, p0, LY3/H;->d:LG3/j;

    .line 42
    .line 43
    if-ne v1, p1, :cond_3

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_3
    iget-object p1, p0, LY3/H;->c:La4/j;

    .line 47
    .line 48
    invoke-virtual {p0, p1, v1, v0}, LY3/H;->C(La4/j;LG3/j;LG3/o;)LY3/H;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1
.end method

.method public getDelegatee()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/H;->e:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public isEmpty(LG3/E;Ljava/lang/Object;)Z
    .locals 3

    .line 1
    invoke-virtual {p0, p2}, LY3/H;->A(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v2, p0, LY3/H;->e:LG3/o;

    .line 10
    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v1, 0x0

    .line 17
    :goto_0
    return v1

    .line 18
    :cond_2
    invoke-virtual {v2, p1, v0}, LG3/o;->isEmpty(LG3/E;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LY3/H;->A(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, LY3/H;->e:LG3/o;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, p1, p3}, LY3/H;->z(Ljava/lang/Object;LG3/E;)LG3/o;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_1
    invoke-virtual {v0, p1, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LY3/H;->A(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LY3/H;->e:LG3/o;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1, p3}, LY3/H;->z(Ljava/lang/Object;LG3/E;)LG3/o;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :cond_0
    invoke-virtual {v1, v0, p2, p3, p4}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public z(Ljava/lang/Object;LG3/E;)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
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
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2, p1}, LG3/E;->h0(Ljava/lang/Class;)LG3/o;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
