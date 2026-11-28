.class public final LK3/j;
.super LJ3/v$a;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final transient p:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "*>;"
        }
    .end annotation
.end field

.field public q:LO3/d;


# direct methods
.method public constructor <init>(LJ3/v;LO3/d;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LJ3/v$a;-><init>(LJ3/v;)V

    .line 4
    iput-object p2, p0, LK3/j;->q:LO3/d;

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p2}, LO3/d;->H()Ljava/lang/reflect/Constructor;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LK3/j;->p:Ljava/lang/reflect/Constructor;

    if-eqz p1, :cond_1

    return-void

    .line 6
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Missing constructor (broken JDK (de)serialization?)"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(LJ3/v;Ljava/lang/reflect/Constructor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/v;",
            "Ljava/lang/reflect/Constructor<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LJ3/v$a;-><init>(LJ3/v;)V

    .line 2
    iput-object p2, p0, LK3/j;->p:Ljava/lang/reflect/Constructor;

    return-void
.end method


# virtual methods
.method public V(LJ3/v;)LJ3/v;
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/v$a;->o:LJ3/v;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LK3/j;

    .line 7
    .line 8
    iget-object v1, p0, LK3/j;->p:Ljava/lang/reflect/Constructor;

    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, LK3/j;-><init>(LJ3/v;Ljava/lang/reflect/Constructor;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->J()Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    sget-object v3, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 8
    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LJ3/v;->g:LG3/k;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LG3/k;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object v2, p0, LJ3/v;->h:LS3/e;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2, v2}, LG3/k;->deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :try_start_0
    iget-object v2, p0, LK3/j;->p:Ljava/lang/reflect/Constructor;

    .line 30
    .line 31
    new-array v3, v1, [Ljava/lang/Object;

    .line 32
    .line 33
    aput-object p3, v3, v0

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    goto :goto_0

    .line 40
    :catch_0
    move-exception v2

    .line 41
    iget-object v3, p0, LK3/j;->p:Ljava/lang/reflect/Constructor;

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    const/4 v5, 0x2

    .line 56
    new-array v5, v5, [Ljava/lang/Object;

    .line 57
    .line 58
    aput-object v3, v5, v0

    .line 59
    .line 60
    aput-object v4, v5, v1

    .line 61
    .line 62
    const-string v0, "Failed to instantiate class %s, problem: %s"

    .line 63
    .line 64
    invoke-static {v0, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v2, v0}, La4/h;->s0(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    :goto_0
    iget-object v1, p0, LJ3/v;->g:LG3/k;

    .line 73
    .line 74
    invoke-virtual {v1, p1, p2, v0}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-object p1, v0

    .line 78
    :goto_1
    invoke-virtual {p0, p3, p1}, LJ3/v$a;->I(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p3, p1}, LJ3/v$a;->K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LK3/j;

    .line 2
    .line 3
    iget-object v1, p0, LK3/j;->q:LO3/d;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, LK3/j;-><init>(LJ3/v;LO3/d;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public writeReplace()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LK3/j;->q:LO3/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LK3/j;

    .line 6
    .line 7
    new-instance v1, LO3/d;

    .line 8
    .line 9
    iget-object v2, p0, LK3/j;->p:Ljava/lang/reflect/Constructor;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v1, v3, v2, v3, v3}, LO3/d;-><init>(LO3/D;Ljava/lang/reflect/Constructor;LO3/p;[LO3/p;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, p0, v1}, LK3/j;-><init>(LJ3/v;LO3/d;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    return-object p0
.end method
