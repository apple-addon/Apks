.class public abstract LS3/h;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lcom/fasterxml/jackson/core/i;LE3/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->C()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    iput-boolean v0, p2, LE3/c;->g:Z

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, LS3/h;->v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public abstract b(LG3/d;)LS3/h;
.end method

.method public abstract c()Ljava/lang/String;
.end method

.method public abstract d()LS3/f;
.end method

.method public abstract e()Lv3/F$a;
.end method

.method public f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;
    .locals 1

    .line 1
    new-instance v0, LE3/c;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LE3/c;-><init>(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LS3/h$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p0}, LS3/h;->e()Lv3/F$a;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    aget p1, p1, p2

    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    if-eq p1, p2, :cond_4

    .line 20
    .line 21
    const/4 p2, 0x2

    .line 22
    if-eq p1, p2, :cond_3

    .line 23
    .line 24
    const/4 p2, 0x3

    .line 25
    if-eq p1, p2, :cond_2

    .line 26
    .line 27
    const/4 p2, 0x4

    .line 28
    if-eq p1, p2, :cond_1

    .line 29
    .line 30
    const/4 p2, 0x5

    .line 31
    if-eq p1, p2, :cond_0

    .line 32
    .line 33
    invoke-static {}, LF3/p;->f()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object p1, LE3/c$a;->b:LE3/c$a;

    .line 38
    .line 39
    iput-object p1, v0, LE3/c;->e:LE3/c$a;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    sget-object p1, LE3/c$a;->a:LE3/c$a;

    .line 43
    .line 44
    iput-object p1, v0, LE3/c;->e:LE3/c$a;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    sget-object p1, LE3/c$a;->c:LE3/c$a;

    .line 48
    .line 49
    iput-object p1, v0, LE3/c;->e:LE3/c$a;

    .line 50
    .line 51
    invoke-virtual {p0}, LS3/h;->c()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, v0, LE3/c;->d:Ljava/lang/String;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    sget-object p1, LE3/c$a;->e:LE3/c$a;

    .line 59
    .line 60
    iput-object p1, v0, LE3/c;->e:LE3/c$a;

    .line 61
    .line 62
    invoke-virtual {p0}, LS3/h;->c()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, v0, LE3/c;->d:Ljava/lang/String;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    sget-object p1, LE3/c$a;->d:LE3/c$a;

    .line 70
    .line 71
    iput-object p1, v0, LE3/c;->e:LE3/c$a;

    .line 72
    .line 73
    invoke-virtual {p0}, LS3/h;->c()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iput-object p1, v0, LE3/c;->d:Ljava/lang/String;

    .line 78
    .line 79
    :goto_0
    return-object v0
.end method

.method public g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;Ljava/lang/Object;)LE3/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p3, p1, LE3/c;->c:Ljava/lang/Object;

    .line 6
    .line 7
    return-object p1
.end method

.method public h(Ljava/lang/Object;Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;)LE3/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/fasterxml/jackson/core/p;",
            ")",
            "LE3/c;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p3}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p2, p1, LE3/c;->b:Ljava/lang/Class;

    .line 6
    .line 7
    return-object p1
.end method

.method public i(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p3}, LS3/h;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;Ljava/lang/Object;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public j(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p3}, LS3/h;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;Ljava/lang/Object;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public k(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p3}, LS3/h;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;Ljava/lang/Object;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public l(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p3}, LS3/h;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;Ljava/lang/Object;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->a(Lcom/fasterxml/jackson/core/i;LE3/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public m(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p3}, LS3/h;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;Ljava/lang/Object;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->a(Lcom/fasterxml/jackson/core/i;LE3/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p3}, LS3/h;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;Ljava/lang/Object;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->a(Lcom/fasterxml/jackson/core/i;LE3/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public abstract o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public q(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/fasterxml/jackson/core/i;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p3, v0}, LS3/h;->h(Ljava/lang/Object;Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public r(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public s(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/fasterxml/jackson/core/i;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p3, v0}, LS3/h;->h(Ljava/lang/Object;Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public t(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public u(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/fasterxml/jackson/core/i;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p3, v0}, LS3/h;->h(Ljava/lang/Object;Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public abstract v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public w(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->a(Lcom/fasterxml/jackson/core/i;LE3/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public x(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->a(Lcom/fasterxml/jackson/core/i;LE3/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public y(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, p1}, LS3/h;->a(Lcom/fasterxml/jackson/core/i;LE3/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
