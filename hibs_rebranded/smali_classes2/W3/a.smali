.class public LW3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LG3/d;

.field public final b:LO3/h;

.field public c:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public d:LY3/u;


# direct methods
.method public constructor <init>(LG3/d;LO3/h;LG3/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/d;",
            "LO3/h;",
            "LG3/o<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LW3/a;->b:LO3/h;

    .line 5
    .line 6
    iput-object p1, p0, LW3/a;->a:LG3/d;

    .line 7
    .line 8
    iput-object p3, p0, LW3/a;->c:LG3/o;

    .line 9
    .line 10
    instance-of p1, p3, LY3/u;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    check-cast p3, LY3/u;

    .line 15
    .line 16
    iput-object p3, p0, LW3/a;->d:LY3/u;

    .line 17
    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public a(LG3/C;)V
    .locals 2

    .line 1
    iget-object v0, p0, LW3/a;->b:LO3/h;

    .line 2
    .line 3
    sget-object v1, LG3/q;->p:LG3/q;

    .line 4
    .line 5
    invoke-virtual {p1, v1}, LI3/i;->T(LG3/q;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, LO3/h;->m(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LW3/n;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/a;->b:LO3/h;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LO3/h;->s(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    instance-of v1, v0, Ljava/util/Map;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, LW3/a;->a:LG3/d;

    .line 15
    .line 16
    invoke-interface {v1}, LG3/d;->getType()LG3/j;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v2, p0, LW3/a;->b:LO3/h;

    .line 21
    .line 22
    invoke-virtual {v2}, LO3/a;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v4, 0x2

    .line 35
    new-array v4, v4, [Ljava/lang/Object;

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    aput-object v2, v4, v5

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    aput-object v3, v4, v2

    .line 42
    .line 43
    const-string v2, "Value returned by \'any-getter\' (%s()) not java.util.Map but %s"

    .line 44
    .line 45
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {p3, v1, v2}, LG3/E;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object v3, p0, LW3/a;->d:LY3/u;

    .line 53
    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    move-object v7, v0

    .line 57
    check-cast v7, Ljava/util/Map;

    .line 58
    .line 59
    const/4 v9, 0x0

    .line 60
    move-object v4, p3

    .line 61
    move-object v5, p2

    .line 62
    move-object v6, p1

    .line 63
    move-object v8, p4

    .line 64
    invoke-virtual/range {v3 .. v9}, LY3/u;->X(LG3/E;Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;Ljava/util/Map;LW3/n;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    iget-object p1, p0, LW3/a;->c:LG3/o;

    .line 69
    .line 70
    invoke-virtual {p1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public c(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/a;->b:LO3/h;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LO3/h;->s(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    instance-of v0, p1, Ljava/util/Map;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, LW3/a;->a:LG3/d;

    .line 15
    .line 16
    invoke-interface {v0}, LG3/d;->getType()LG3/j;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LW3/a;->b:LO3/h;

    .line 21
    .line 22
    invoke-virtual {v1}, LO3/a;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const/4 v3, 0x2

    .line 35
    new-array v3, v3, [Ljava/lang/Object;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    aput-object v1, v3, v4

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    aput-object v2, v3, v1

    .line 42
    .line 43
    const-string v1, "Value returned by \'any-getter\' %s() not java.util.Map but %s"

    .line 44
    .line 45
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p3, v0, v1}, LG3/E;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object v0, p0, LW3/a;->d:LY3/u;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    check-cast p1, Ljava/util/Map;

    .line 57
    .line 58
    invoke-virtual {v0, p1, p2, p3}, LY3/u;->V(Ljava/util/Map;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    iget-object v0, p0, LW3/a;->c:LG3/o;

    .line 63
    .line 64
    invoke-virtual {v0, p1, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public d(LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/a;->c:LG3/o;

    .line 2
    .line 3
    instance-of v1, v0, LW3/j;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, LW3/a;->a:LG3/d;

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1}, LG3/E;->s0(LG3/o;LG3/d;)LG3/o;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LW3/a;->c:LG3/o;

    .line 14
    .line 15
    instance-of v0, p1, LY3/u;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    check-cast p1, LY3/u;

    .line 20
    .line 21
    iput-object p1, p0, LW3/a;->d:LY3/u;

    .line 22
    .line 23
    :cond_0
    return-void
.end method
