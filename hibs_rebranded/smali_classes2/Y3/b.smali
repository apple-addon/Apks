.class public abstract LY3/b;
.super LW3/i;
.source "SourceFile"

# interfaces
.implements LW3/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LW3/i<",
        "TT;>;",
        "LW3/j;"
    }
.end annotation


# instance fields
.field public final c:LG3/j;

.field public final d:LG3/d;

.field public final e:Z

.field public final f:Ljava/lang/Boolean;

.field public final g:LS3/h;

.field public final h:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public i:LX3/k;


# direct methods
.method public constructor <init>(LY3/b;LG3/d;LS3/h;LG3/o;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/b<",
            "*>;",
            "LG3/d;",
            "LS3/h;",
            "LG3/o<",
            "*>;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 27
    iget-object v5, p1, LY3/b;->f:Ljava/lang/Boolean;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, LY3/b;-><init>(LY3/b;LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)V

    return-void
.end method

.method public constructor <init>(LY3/b;LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/b<",
            "*>;",
            "LG3/d;",
            "LS3/h;",
            "LG3/o<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 19
    invoke-direct {p0, p1}, LW3/i;-><init>(LW3/i;)V

    .line 20
    iget-object v0, p1, LY3/b;->c:LG3/j;

    iput-object v0, p0, LY3/b;->c:LG3/j;

    .line 21
    iget-boolean p1, p1, LY3/b;->e:Z

    iput-boolean p1, p0, LY3/b;->e:Z

    .line 22
    iput-object p3, p0, LY3/b;->g:LS3/h;

    .line 23
    iput-object p2, p0, LY3/b;->d:LG3/d;

    .line 24
    iput-object p4, p0, LY3/b;->h:LG3/o;

    .line 25
    invoke-static {}, LX3/k;->c()LX3/k;

    move-result-object p1

    iput-object p1, p0, LY3/b;->i:LX3/k;

    .line 26
    iput-object p5, p0, LY3/b;->f:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LG3/j;ZLS3/h;LG3/d;LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/j;",
            "Z",
            "LS3/h;",
            "LG3/d;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LW3/i;-><init>(Ljava/lang/Class;Z)V

    .line 3
    iput-object p2, p0, LY3/b;->c:LG3/j;

    if-nez p3, :cond_0

    if-eqz p2, :cond_1

    .line 4
    invoke-virtual {p2}, LG3/j;->s()Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    const/4 v0, 0x1

    :cond_1
    iput-boolean v0, p0, LY3/b;->e:Z

    .line 5
    iput-object p4, p0, LY3/b;->g:LS3/h;

    .line 6
    iput-object p5, p0, LY3/b;->d:LG3/d;

    .line 7
    iput-object p6, p0, LY3/b;->h:LG3/o;

    .line 8
    invoke-static {}, LX3/k;->c()LX3/k;

    move-result-object p1

    iput-object p1, p0, LY3/b;->i:LX3/k;

    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, LY3/b;->f:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LG3/j;ZLS3/h;LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/j;",
            "Z",
            "LS3/h;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-direct {p0, p1, v0}, LW3/i;-><init>(Ljava/lang/Class;Z)V

    .line 12
    iput-object p2, p0, LY3/b;->c:LG3/j;

    if-nez p3, :cond_0

    if-eqz p2, :cond_1

    .line 13
    invoke-virtual {p2}, LG3/j;->s()Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    const/4 v0, 0x1

    :cond_1
    iput-boolean v0, p0, LY3/b;->e:Z

    .line 14
    iput-object p4, p0, LY3/b;->g:LS3/h;

    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, LY3/b;->d:LG3/d;

    .line 16
    iput-object p5, p0, LY3/b;->h:LG3/o;

    .line 17
    invoke-static {}, LX3/k;->c()LX3/k;

    move-result-object p2

    iput-object p2, p0, LY3/b;->i:LX3/k;

    .line 18
    iput-object p1, p0, LY3/b;->f:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public A()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/b;->h:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public B()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/b;->c:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final F(LX3/k;LG3/j;LG3/E;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/k;",
            "LG3/j;",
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
    iget-object v0, p0, LY3/b;->d:LG3/d;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, v0}, LX3/k;->k(LG3/j;LG3/E;LG3/d;)LX3/k$d;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object p3, p2, LX3/k$d;->b:LX3/k;

    .line 8
    .line 9
    if-eq p1, p3, :cond_0

    .line 10
    .line 11
    iput-object p3, p0, LY3/b;->i:LX3/k;

    .line 12
    .line 13
    :cond_0
    iget-object p1, p2, LX3/k$d;->a:LG3/o;

    .line 14
    .line 15
    return-object p1
.end method

.method public final G(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;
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
    iget-object v0, p0, LY3/b;->d:LG3/d;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, v0}, LX3/k;->l(Ljava/lang/Class;LG3/E;LG3/d;)LX3/k$d;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object p3, p2, LX3/k$d;->b:LX3/k;

    .line 8
    .line 9
    if-eq p1, p3, :cond_0

    .line 10
    .line 11
    iput-object p3, p0, LY3/b;->i:LX3/k;

    .line 12
    .line 13
    :cond_0
    iget-object p1, p2, LX3/k$d;->a:LG3/o;

    .line 14
    .line 15
    return-object p1
.end method

.method public abstract H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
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
.end method

.method public final I(LG3/d;LS3/h;LG3/o;)LY3/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/d;",
            "LS3/h;",
            "LG3/o<",
            "*>;)",
            "LY3/b<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LY3/b;->f:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, LY3/b;->K(LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)LY3/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public abstract K(LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)LY3/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/d;",
            "LS3/h;",
            "LG3/o<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")",
            "LY3/b<",
            "TT;>;"
        }
    .end annotation
.end method

.method public a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const-string p2, "array"

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, p2, v0}, LY3/M;->h(Ljava/lang/String;Z)LV3/v;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    iget-object v0, p0, LY3/b;->h:LG3/o;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    instance-of v1, v0, LR3/c;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, LR3/c;

    .line 18
    .line 19
    invoke-interface {v0, p1, v2}, LR3/c;->a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    :cond_0
    if-nez v2, :cond_1

    .line 24
    .line 25
    invoke-static {}, LR3/a;->a()LG3/m;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :cond_1
    const-string p1, "items"

    .line 30
    .line 31
    invoke-virtual {p2, p1, v2}, LV3/v;->q2(Ljava/lang/String;LG3/m;)LG3/m;

    .line 32
    .line 33
    .line 34
    :cond_2
    return-object p2
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/b;->h:LG3/o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LY3/b;->c:LG3/j;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, LQ3/f;->b()LG3/E;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LY3/b;->c:LG3/j;

    .line 14
    .line 15
    iget-object v2, p0, LY3/b;->d:LG3/d;

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    iget-object v1, p0, LY3/b;->c:LG3/j;

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2, v0, v1}, LY3/M;->q(LQ3/g;LG3/j;LG3/o;LG3/j;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 5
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
    iget-object v0, p0, LY3/b;->g:LS3/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2}, LS3/h;->b(LG3/d;)LS3/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {p2}, LG3/d;->e()LO3/h;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2, v3}, LG3/b;->j(LO3/a;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, v3, v2}, LG3/E;->J0(LO3/a;Ljava/lang/Object;)LG3/o;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move-object v2, v1

    .line 34
    :goto_0
    invoke-virtual {p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {p0, p1, p2, v3}, LY3/M;->m(LG3/E;LG3/d;Ljava/lang/Class;)Lv3/n$d;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    sget-object v1, Lv3/n$a;->f:Lv3/n$a;

    .line 45
    .line 46
    invoke-virtual {v3, v1}, Lv3/n$d;->h(Lv3/n$a;)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_2
    if-nez v2, :cond_3

    .line 51
    .line 52
    iget-object v2, p0, LY3/b;->h:LG3/o;

    .line 53
    .line 54
    :cond_3
    invoke-virtual {p0, p1, p2, v2}, LY3/M;->j(LG3/E;LG3/d;LG3/o;)LG3/o;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    if-nez v2, :cond_4

    .line 59
    .line 60
    iget-object v3, p0, LY3/b;->c:LG3/j;

    .line 61
    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    iget-boolean v4, p0, LY3/b;->e:Z

    .line 65
    .line 66
    if-eqz v4, :cond_4

    .line 67
    .line 68
    invoke-virtual {v3}, LG3/j;->X()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-nez v3, :cond_4

    .line 73
    .line 74
    iget-object v2, p0, LY3/b;->c:LG3/j;

    .line 75
    .line 76
    invoke-virtual {p1, v2, p2}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    :cond_4
    iget-object p1, p0, LY3/b;->h:LG3/o;

    .line 81
    .line 82
    if-ne v2, p1, :cond_6

    .line 83
    .line 84
    iget-object p1, p0, LY3/b;->d:LG3/d;

    .line 85
    .line 86
    if-ne p2, p1, :cond_6

    .line 87
    .line 88
    iget-object p1, p0, LY3/b;->g:LS3/h;

    .line 89
    .line 90
    if-ne p1, v0, :cond_6

    .line 91
    .line 92
    iget-object p1, p0, LY3/b;->f:Ljava/lang/Boolean;

    .line 93
    .line 94
    if-eq p1, v1, :cond_5

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_5
    return-object p0

    .line 98
    :cond_6
    :goto_1
    invoke-virtual {p0, p2, v0, v2, v1}, LY3/b;->K(LG3/d;LS3/h;LG3/o;Ljava/lang/Boolean;)LY3/b;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    return-object p1
.end method

.method public serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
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
    sget-object v0, LG3/D;->u:LG3/D;

    .line 2
    .line 3
    invoke-virtual {p3, v0}, LG3/E;->y0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LW3/i;->D(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, p3}, LY3/b;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->U3(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, p2, p3}, LY3/b;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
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
    invoke-virtual {p0, p1, p2, p3}, LY3/b;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p4, p2, v0}, LS3/h;->v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 18
    .line 19
    .line 20
    return-void
.end method
