.class public abstract LY3/a;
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
.field public final c:LG3/d;

.field public final d:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(LY3/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/a<",
            "*>;)V"
        }
    .end annotation

    .line 7
    iget-object v0, p1, LY3/M;->a:Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, LW3/i;-><init>(Ljava/lang/Class;Z)V

    .line 8
    iget-object v0, p1, LY3/a;->c:LG3/d;

    iput-object v0, p0, LY3/a;->c:LG3/d;

    .line 9
    iget-object p1, p1, LY3/a;->d:Ljava/lang/Boolean;

    iput-object p1, p0, LY3/a;->d:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(LY3/a;LG3/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/a<",
            "*>;",
            "LG3/d;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 13
    iget-object v0, p1, LY3/M;->a:Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, LW3/i;-><init>(Ljava/lang/Class;Z)V

    .line 14
    iput-object p2, p0, LY3/a;->c:LG3/d;

    .line 15
    iget-object p1, p1, LY3/a;->d:Ljava/lang/Boolean;

    iput-object p1, p0, LY3/a;->d:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(LY3/a;LG3/d;Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/a<",
            "*>;",
            "LG3/d;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 10
    iget-object p1, p1, LY3/M;->a:Ljava/lang/Class;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LW3/i;-><init>(Ljava/lang/Class;Z)V

    .line 11
    iput-object p2, p0, LY3/a;->c:LG3/d;

    .line 12
    iput-object p3, p0, LY3/a;->d:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LW3/i;-><init>(Ljava/lang/Class;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LY3/a;->c:LG3/d;

    .line 3
    iput-object p1, p0, LY3/a;->d:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LG3/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "LG3/d;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 4
    invoke-direct {p0, p1}, LW3/i;-><init>(Ljava/lang/Class;)V

    .line 5
    iput-object p2, p0, LY3/a;->c:LG3/d;

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, LY3/a;->d:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public final F(LG3/E;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LY3/a;->d:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LG3/D;->u:LG3/D;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LG3/E;->y0(LG3/D;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public abstract G(LG3/d;Ljava/lang/Boolean;)LG3/o;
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

.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 1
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
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, p1, p2, v0}, LY3/M;->m(LG3/E;LG3/d;Ljava/lang/Class;)Lv3/n$d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget-object v0, Lv3/n$a;->f:Lv3/n$a;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lv3/n$d;->h(Lv3/n$a;)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, LY3/a;->d:Ljava/lang/Boolean;

    .line 20
    .line 21
    if-eq p1, v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, p2, p1}, LY3/a;->G(LG3/d;Ljava/lang/Boolean;)LG3/o;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    return-object p0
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
    invoke-virtual {p0, p3}, LY3/a;->F(LG3/E;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LW3/i;->D(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2, p3}, LY3/a;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->U3(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1, p2, p3}, LY3/a;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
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
    invoke-virtual {p0, p1, p2, p3}, LY3/a;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p4, p2, v0}, LS3/h;->v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 18
    .line 19
    .line 20
    return-void
.end method
