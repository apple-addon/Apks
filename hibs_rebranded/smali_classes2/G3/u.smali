.class public LG3/u;
.super Lcom/fasterxml/jackson/core/s;
.source "SourceFile"

# interfaces
.implements Lcom/fasterxml/jackson/core/C;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG3/u$d;,
        LG3/u$e;
    }
.end annotation


# static fields
.field public static final n:LG3/b;

.field public static final o:LI3/a;

.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final a:Lcom/fasterxml/jackson/core/f;

.field public b:LZ3/n;

.field public c:LG3/i;

.field public d:LS3/d;

.field public final e:LI3/d;

.field public f:LO3/C;

.field public g:LG3/C;

.field public h:LW3/k;

.field public i:LW3/r;

.field public j:LG3/f;

.field public k:LJ3/m;

.field public l:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final m:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "LG3/j;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v2, LO3/w;

    .line 2
    .line 3
    invoke-direct {v2}, LO3/w;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v2, LG3/u;->n:LG3/b;

    .line 7
    .line 8
    new-instance v12, LI3/a;

    .line 9
    .line 10
    invoke-static {}, LZ3/n;->d0()LZ3/n;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    sget-object v6, La4/A;->r:La4/A;

    .line 15
    .line 16
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 17
    .line 18
    .line 19
    move-result-object v8

    .line 20
    invoke-static {}, Lcom/fasterxml/jackson/core/b;->a()Lcom/fasterxml/jackson/core/a;

    .line 21
    .line 22
    .line 23
    move-result-object v10

    .line 24
    sget-object v11, LT3/k;->a:LT3/k;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    move-object v0, v12

    .line 32
    invoke-direct/range {v0 .. v11}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 33
    .line 34
    .line 35
    sput-object v12, LG3/u;->o:LI3/a;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, v0, v0}, LG3/u;-><init>(Lcom/fasterxml/jackson/core/f;LW3/k;LJ3/m;)V

    return-void
.end method

.method public constructor <init>(LG3/u;)V
    .locals 5

    .line 5
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/s;-><init>()V

    .line 6
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    const v1, 0x3f19999a    # 0.6f

    const/4 v2, 0x2

    const/16 v3, 0x40

    invoke-direct {v0, v3, v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    iput-object v0, p0, LG3/u;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 7
    iget-object v0, p1, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/f;->g0()Lcom/fasterxml/jackson/core/f;

    move-result-object v0

    iput-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 8
    invoke-virtual {v0, p0}, Lcom/fasterxml/jackson/core/f;->N0(Lcom/fasterxml/jackson/core/s;)Lcom/fasterxml/jackson/core/f;

    .line 9
    iget-object v0, p1, LG3/u;->d:LS3/d;

    iput-object v0, p0, LG3/u;->d:LS3/d;

    .line 10
    iget-object v0, p1, LG3/u;->b:LZ3/n;

    iput-object v0, p0, LG3/u;->b:LZ3/n;

    .line 11
    iget-object v0, p1, LG3/u;->c:LG3/i;

    iput-object v0, p0, LG3/u;->c:LG3/i;

    .line 12
    iget-object v0, p1, LG3/u;->e:LI3/d;

    invoke-virtual {v0}, LI3/d;->b()LI3/d;

    move-result-object v0

    iput-object v0, p0, LG3/u;->e:LI3/d;

    .line 13
    iget-object v1, p1, LG3/u;->f:LO3/C;

    invoke-virtual {v1}, LO3/C;->c()LO3/C;

    move-result-object v1

    iput-object v1, p0, LG3/u;->f:LO3/C;

    .line 14
    new-instance v1, La4/x;

    invoke-direct {v1}, La4/x;-><init>()V

    .line 15
    new-instance v2, LG3/C;

    iget-object v3, p1, LG3/u;->g:LG3/C;

    iget-object v4, p0, LG3/u;->f:LO3/C;

    invoke-direct {v2, v3, v4, v1, v0}, LG3/C;-><init>(LG3/C;LO3/C;La4/x;LI3/d;)V

    iput-object v2, p0, LG3/u;->g:LG3/C;

    .line 16
    new-instance v2, LG3/f;

    iget-object v3, p1, LG3/u;->j:LG3/f;

    iget-object v4, p0, LG3/u;->f:LO3/C;

    invoke-direct {v2, v3, v4, v1, v0}, LG3/f;-><init>(LG3/f;LO3/C;La4/x;LI3/d;)V

    iput-object v2, p0, LG3/u;->j:LG3/f;

    .line 17
    iget-object v0, p1, LG3/u;->h:LW3/k;

    invoke-virtual {v0}, LW3/k;->V0()LW3/k;

    move-result-object v0

    iput-object v0, p0, LG3/u;->h:LW3/k;

    .line 18
    iget-object v0, p1, LG3/u;->k:LJ3/m;

    invoke-virtual {v0}, LJ3/m;->r1()LJ3/m;

    move-result-object v0

    iput-object v0, p0, LG3/u;->k:LJ3/m;

    .line 19
    iget-object v0, p1, LG3/u;->i:LW3/r;

    iput-object v0, p0, LG3/u;->i:LW3/r;

    .line 20
    iget-object p1, p1, LG3/u;->l:Ljava/util/Set;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, LG3/u;->l:Ljava/util/Set;

    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0, p1}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LG3/u;->l:Ljava/util/Set;

    :goto_0
    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/f;)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0, v0}, LG3/u;-><init>(Lcom/fasterxml/jackson/core/f;LW3/k;LJ3/m;)V

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/f;LW3/k;LJ3/m;)V
    .locals 10

    .line 23
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/s;-><init>()V

    .line 24
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    const v1, 0x3f19999a    # 0.6f

    const/4 v2, 0x2

    const/16 v3, 0x40

    invoke-direct {v0, v3, v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    iput-object v0, p0, LG3/u;->m:Ljava/util/concurrent/ConcurrentHashMap;

    if-nez p1, :cond_0

    .line 25
    new-instance p1, LG3/s;

    invoke-direct {p1, p0}, LG3/s;-><init>(LG3/u;)V

    iput-object p1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    goto :goto_0

    .line 26
    :cond_0
    iput-object p1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 27
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->A0()Lcom/fasterxml/jackson/core/s;

    move-result-object v0

    if-nez v0, :cond_1

    .line 28
    invoke-virtual {p1, p0}, Lcom/fasterxml/jackson/core/f;->N0(Lcom/fasterxml/jackson/core/s;)Lcom/fasterxml/jackson/core/f;

    .line 29
    :cond_1
    :goto_0
    new-instance p1, LT3/m;

    invoke-direct {p1}, LT3/m;-><init>()V

    iput-object p1, p0, LG3/u;->d:LS3/d;

    .line 30
    new-instance p1, La4/x;

    invoke-direct {p1}, La4/x;-><init>()V

    .line 31
    invoke-static {}, LZ3/n;->d0()LZ3/n;

    move-result-object v0

    iput-object v0, p0, LG3/u;->b:LZ3/n;

    .line 32
    new-instance v6, LO3/C;

    const/4 v0, 0x0

    invoke-direct {v6, v0}, LO3/C;-><init>(LO3/t$a;)V

    .line 33
    iput-object v6, p0, LG3/u;->f:LO3/C;

    .line 34
    sget-object v0, LG3/u;->o:LI3/a;

    invoke-virtual {p0}, LG3/u;->u0()LO3/t;

    move-result-object v1

    invoke-virtual {v0, v1}, LI3/a;->u(LO3/t;)LI3/a;

    move-result-object v7

    .line 35
    new-instance v8, LI3/d;

    invoke-direct {v8}, LI3/d;-><init>()V

    iput-object v8, p0, LG3/u;->e:LI3/d;

    .line 36
    new-instance v9, LG3/C;

    iget-object v2, p0, LG3/u;->d:LS3/d;

    move-object v0, v9

    move-object v1, v7

    move-object v3, v6

    move-object v4, p1

    move-object v5, v8

    invoke-direct/range {v0 .. v5}, LG3/C;-><init>(LI3/a;LS3/d;LO3/C;La4/x;LI3/d;)V

    iput-object v9, p0, LG3/u;->g:LG3/C;

    .line 37
    new-instance v9, LG3/f;

    iget-object v2, p0, LG3/u;->d:LS3/d;

    move-object v0, v9

    invoke-direct/range {v0 .. v5}, LG3/f;-><init>(LI3/a;LS3/d;LO3/C;La4/x;LI3/d;)V

    iput-object v9, p0, LG3/u;->j:LG3/f;

    .line 38
    iget-object p1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->F()Z

    move-result p1

    .line 39
    iget-object v0, p0, LG3/u;->g:LG3/C;

    sget-object v1, LG3/q;->t:LG3/q;

    invoke-virtual {v0, v1}, LI3/i;->T(LG3/q;)Z

    move-result v0

    xor-int/2addr v0, p1

    if-eqz v0, :cond_2

    .line 40
    invoke-virtual {p0, v1, p1}, LG3/u;->f0(LG3/q;Z)LG3/u;

    :cond_2
    if-nez p2, :cond_3

    .line 41
    new-instance p2, LW3/k$a;

    invoke-direct {p2}, LW3/k$a;-><init>()V

    :cond_3
    iput-object p2, p0, LG3/u;->h:LW3/k;

    if-nez p3, :cond_4

    .line 42
    new-instance p3, LJ3/m$a;

    sget-object p1, LJ3/f;->k:LJ3/f;

    invoke-direct {p3, p1}, LJ3/m$a;-><init>(LJ3/p;)V

    :cond_4
    iput-object p3, p0, LG3/u;->k:LJ3/m;

    .line 43
    sget-object p1, LW3/g;->d:LW3/g;

    iput-object p1, p0, LG3/u;->i:LW3/r;

    return-void
.end method

.method public static H2(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/ServiceLoader;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/ClassLoader;",
            ")",
            "Ljava/util/ServiceLoader<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/System;->getSecurityManager()Ljava/lang/SecurityManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, Ljava/util/ServiceLoader;->load(Ljava/lang/Class;)Ljava/util/ServiceLoader;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p0, p1}, Ljava/util/ServiceLoader;->load(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/ServiceLoader;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    return-object p0

    .line 19
    :cond_1
    new-instance v0, LG3/u$b;

    .line 20
    .line 21
    invoke-direct {v0, p1, p0}, LG3/u$b;-><init>(Ljava/lang/ClassLoader;Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, Ljava/security/AccessController;->doPrivileged(Ljava/security/PrivilegedAction;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Ljava/util/ServiceLoader;

    .line 29
    .line 30
    return-object p0
.end method

.method public static R0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LG3/t;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, LG3/u;->S0(Ljava/lang/ClassLoader;)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public static S0(Ljava/lang/ClassLoader;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ClassLoader;",
            ")",
            "Ljava/util/List<",
            "LG3/t;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, LG3/t;

    .line 7
    .line 8
    invoke-static {v1, p0}, LG3/u;->H2(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/ServiceLoader;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/util/ServiceLoader;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, LG3/t;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-object v0
.end method


# virtual methods
.method public A(LG3/f;)LG3/v;
    .locals 1

    .line 1
    new-instance v0, LG3/v;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LG3/v;-><init>(LG3/u;LG3/f;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public varargs A0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, Lcom/fasterxml/jackson/core/f;->u0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/f;

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p0
.end method

.method public A1([B)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->s([B)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, LG3/u;->G(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public A2(LG3/t;)LG3/u;
    .locals 2

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LG3/t;->b()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-virtual {p1}, LG3/t;->version()Lcom/fasterxml/jackson/core/B;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    invoke-virtual {p1}, LG3/t;->a()Ljava/lang/Iterable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, LG3/t;

    .line 37
    .line 38
    invoke-virtual {p0, v1}, LG3/u;->A2(LG3/t;)LG3/u;

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    sget-object v0, LG3/q;->D:LG3/q;

    .line 43
    .line 44
    invoke-virtual {p0, v0}, LG3/u;->l1(LG3/q;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, LG3/t;->c()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    iget-object v1, p0, LG3/u;->l:Ljava/util/Set;

    .line 57
    .line 58
    if-nez v1, :cond_1

    .line 59
    .line 60
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 61
    .line 62
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, LG3/u;->l:Ljava/util/Set;

    .line 66
    .line 67
    :cond_1
    iget-object v1, p0, LG3/u;->l:Ljava/util/Set;

    .line 68
    .line 69
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_2

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_2
    new-instance v0, LG3/u$a;

    .line 77
    .line 78
    invoke-direct {v0, p0}, LG3/u$a;-><init>(LG3/u;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0}, LG3/t;->d(LG3/t$a;)V

    .line 82
    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 86
    .line 87
    const-string v0, "Module without defined version"

    .line 88
    .line 89
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 94
    .line 95
    const-string v0, "Module without defined name"

    .line 96
    .line 97
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1
.end method

.method public A3(Ljava/io/Writer;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/h;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "w"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->k(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/i;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->u(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;
    .locals 8

    .line 1
    new-instance v7, LG3/v;

    .line 2
    .line 3
    move-object v0, v7

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p4

    .line 9
    move-object v6, p5

    .line 10
    invoke-direct/range {v0 .. v6}, LG3/v;-><init>(LG3/u;LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)V

    .line 11
    .line 12
    .line 13
    return-object v7
.end method

.method public B1([BII)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/f;->t([BII)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, LG3/u;->G(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public B2(Ljava/lang/Iterable;)LG3/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "LG3/t;",
            ">;)",
            "LG3/u;"
        }
    .end annotation

    .line 1
    const-string v0, "modules"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, LG3/t;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, LG3/u;->A2(LG3/t;)LG3/u;

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object p0
.end method

.method public B3(Ljava/lang/Object;)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    new-instance v0, LF3/c;

    .line 2
    .line 3
    iget-object v1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/f;->X()LF3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, LF3/c;-><init>(LF3/a;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 13
    .line 14
    sget-object v2, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 15
    .line 16
    invoke-virtual {v1, v0, v2}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0, v1, p1}, LG3/u;->u(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, LF3/c;->J()[B

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0}, LF3/c;->release()V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_0

    .line 33
    :catch_1
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :goto_0
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    throw p1

    .line 40
    :goto_1
    throw p1
.end method

.method public C(LG3/C;)LG3/w;
    .locals 1

    .line 1
    new-instance v0, LG3/w;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LG3/w;-><init>(LG3/u;LG3/C;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public varargs C0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, Lcom/fasterxml/jackson/core/f;->v0(Lcom/fasterxml/jackson/core/l$a;)Lcom/fasterxml/jackson/core/f;

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p0
.end method

.method public C1(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0, p1, p2}, LG3/u;->H(LG3/f;Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public varargs C2([LG3/t;)LG3/u;
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    invoke-virtual {p0, v2}, LG3/u;->A2(LG3/t;)LG3/u;

    .line 8
    .line 9
    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-object p0
.end method

.method public C3(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    new-instance v0, LA3/l;

    .line 2
    .line 3
    iget-object v1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/f;->X()LF3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, LA3/l;-><init>(LF3/a;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lcom/fasterxml/jackson/core/f;->k(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/i;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1, p1}, LG3/u;->u(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, LA3/l;->c()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :catch_1
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :goto_0
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    throw p1

    .line 35
    :goto_1
    throw p1
.end method

.method public D(LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)LG3/w;
    .locals 1

    .line 1
    new-instance v0, LG3/w;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LG3/w;-><init>(LG3/u;LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public D0()LG3/u;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LG3/u;->V2(LS3/g;)LG3/u;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public D1(Ljava/io/DataInput;LG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/DataInput;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->m(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public D2(Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/Class<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->h1()LS3/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LS3/d;->g(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public D3()LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LG3/u;->C(LG3/C;)LG3/w;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public E(LG3/C;Lcom/fasterxml/jackson/core/d;)LG3/w;
    .locals 1

    .line 1
    new-instance v0, LG3/w;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LG3/w;-><init>(LG3/u;LG3/C;Lcom/fasterxml/jackson/core/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public E0(LG3/h;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->a1(LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public E1(Ljava/io/DataInput;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/DataInput;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->m(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public varargs E2([LS3/b;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->h1()LS3/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LS3/d;->h([LS3/b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public E3(LA3/b;)LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LG3/u;->C(LG3/C;)LG3/w;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LG3/w;->A(LA3/b;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p2}, LG3/u;->z(Lcom/fasterxml/jackson/core/l;LG3/j;)Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 6
    .line 7
    .line 8
    move-result-object v7

    .line 9
    invoke-virtual {p0, p1, v7}, LG3/u;->q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;

    .line 10
    .line 11
    .line 12
    move-result-object v8

    .line 13
    sget-object v1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v8, p2}, LG3/u;->x(LG3/g;LG3/j;)LG3/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, v8}, LG3/k;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_2

    .line 26
    :catchall_0
    move-exception p2

    .line 27
    goto :goto_3

    .line 28
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 29
    .line 30
    if-eq v0, v1, :cond_3

    .line 31
    .line 32
    sget-object v1, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 33
    .line 34
    if-ne v0, v1, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {p0, v8, p2}, LG3/u;->x(LG3/g;LG3/j;)LG3/k;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-virtual {v7}, LG3/f;->X()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    move-object v1, p0

    .line 48
    move-object v2, p1

    .line 49
    move-object v3, v8

    .line 50
    move-object v4, v7

    .line 51
    move-object v5, p2

    .line 52
    invoke-virtual/range {v1 .. v6}, LG3/u;->K(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/f;LG3/j;LG3/k;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {v6, p1, v8}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    :goto_0
    invoke-virtual {v8}, LG3/g;->F()V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 66
    :goto_2
    sget-object v1, LG3/h;->q:LG3/h;

    .line 67
    .line 68
    invoke-virtual {v7, v1}, LG3/f;->W0(LG3/h;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_4

    .line 73
    .line 74
    invoke-virtual {p0, p1, v8, p2}, LG3/u;->L(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    .line 77
    :cond_4
    if-eqz p1, :cond_5

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V

    .line 80
    .line 81
    .line 82
    :cond_5
    return-object v0

    .line 83
    :goto_3
    :try_start_1
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 84
    :catchall_1
    move-exception v0

    .line 85
    if-eqz p1, :cond_6

    .line 86
    .line 87
    :try_start_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 88
    .line 89
    .line 90
    goto :goto_4

    .line 91
    :catchall_2
    move-exception p1

    .line 92
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    :cond_6
    :goto_4
    throw v0
.end method

.method public varargs F0(LG3/h;[LG3/h;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/f;->b1(LG3/h;[LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public F1(Ljava/io/File;LE3/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/File;",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->n(Ljava/io/File;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public F3(LG3/D;)LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LG3/C;->V0(LG3/D;)LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->C(LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public G(Lcom/fasterxml/jackson/core/l;)LG3/m;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    const-class v0, LG3/m;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/u;->j0(Ljava/lang/reflect/Type;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    invoke-virtual {v4, p1}, LG3/f;->S0(Lcom/fasterxml/jackson/core/l;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v4}, LG3/f;->O0()LV3/n;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, LV3/n;->l()LG3/m;

    .line 31
    .line 32
    .line 33
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    goto :goto_2

    .line 40
    :cond_0
    :try_start_1
    sget-object v2, LG3/h;->q:LG3/h;

    .line 41
    .line 42
    invoke-virtual {v4, v2}, LG3/f;->W0(LG3/h;)Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    sget-object v2, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 47
    .line 48
    if-ne v1, v2, :cond_2

    .line 49
    .line 50
    invoke-virtual {v4}, LG3/f;->O0()LV3/n;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, LV3/n;->n()LV3/t;

    .line 55
    .line 56
    .line 57
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    if-nez v7, :cond_1

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V

    .line 61
    .line 62
    .line 63
    return-object v1

    .line 64
    :cond_1
    :try_start_2
    invoke-virtual {p0, p1, v4}, LG3/u;->q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-virtual {p0, p1, v4}, LG3/u;->q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    invoke-virtual {p0, v8, v0}, LG3/u;->x(LG3/g;LG3/j;)LG3/k;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-virtual {v4}, LG3/f;->X()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_3

    .line 82
    .line 83
    move-object v1, p0

    .line 84
    move-object v2, p1

    .line 85
    move-object v3, v8

    .line 86
    move-object v5, v0

    .line 87
    invoke-virtual/range {v1 .. v6}, LG3/u;->K(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/f;LG3/j;LG3/k;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, LG3/m;

    .line 92
    .line 93
    :goto_0
    move-object v2, v8

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-virtual {v6, p1, v8}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, LG3/m;

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :goto_1
    if-eqz v7, :cond_4

    .line 103
    .line 104
    invoke-virtual {p0, p1, v2, v0}, LG3/u;->L(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 105
    .line 106
    .line 107
    :cond_4
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V

    .line 108
    .line 109
    .line 110
    return-object v1

    .line 111
    :goto_2
    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 112
    :catchall_1
    move-exception v1

    .line 113
    if-eqz p1, :cond_5

    .line 114
    .line 115
    :try_start_4
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :catchall_2
    move-exception p1

    .line 120
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 121
    .line 122
    .line 123
    :cond_5
    :goto_3
    throw v1
.end method

.method public G0(LG3/D;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->V0(LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 8
    .line 9
    return-object p0
.end method

.method public G1(Ljava/io/File;LG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/File;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->n(Ljava/io/File;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public varargs G2([Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->h1()LS3/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LS3/d;->i([Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public varargs G3(LG3/D;[LG3/D;)LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, LG3/C;->W0(LG3/D;[LG3/D;)LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->C(LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public H(LG3/f;Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, LG3/u;->z(Lcom/fasterxml/jackson/core/l;LG3/j;)Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2, p1}, LG3/u;->q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;

    .line 6
    .line 7
    .line 8
    move-result-object v7

    .line 9
    sget-object v1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v7, p3}, LG3/u;->x(LG3/g;LG3/j;)LG3/k;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v7}, LG3/k;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    if-eq v0, v1, :cond_3

    .line 25
    .line 26
    sget-object v1, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 27
    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0, v7, p3}, LG3/u;->x(LG3/g;LG3/j;)LG3/k;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    invoke-virtual {p1}, LG3/f;->X()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    move-object v1, p0

    .line 42
    move-object v2, p2

    .line 43
    move-object v3, v7

    .line 44
    move-object v4, p1

    .line 45
    move-object v5, p3

    .line 46
    invoke-virtual/range {v1 .. v6}, LG3/u;->K(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/f;LG3/j;LG3/k;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-virtual {v6, p2, v7}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    :goto_0
    const/4 v0, 0x0

    .line 57
    :goto_1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/l;->C()V

    .line 58
    .line 59
    .line 60
    sget-object v1, LG3/h;->q:LG3/h;

    .line 61
    .line 62
    invoke-virtual {p1, v1}, LG3/f;->W0(LG3/h;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0, p2, v7, p3}, LG3/u;->L(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V

    .line 69
    .line 70
    .line 71
    :cond_4
    return-object v0
.end method

.method public varargs H0(LG3/D;[LG3/D;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/C;->W0(LG3/D;[LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 8
    .line 9
    return-object p0
.end method

.method public H3(LI3/e;)LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LG3/C;->X0(LI3/e;)LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->C(LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public I(LG3/C;)LW3/k;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u;->h:LW3/k;

    .line 2
    .line 3
    iget-object v1, p0, LG3/u;->i:LW3/r;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, LW3/k;->W0(LG3/C;LW3/r;)LW3/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public varargs I0([LG3/q;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->w0([LG3/q;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/f;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/j;->w0([LG3/q;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/C;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 20
    .line 21
    return-object p0
.end method

.method public I1(Ljava/io/File;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/File;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->n(Ljava/io/File;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public I2(LG3/b;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->h0(LG3/b;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/C;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->g:LG3/C;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/j;->h0(LG3/b;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/f;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 20
    .line 21
    return-object p0
.end method

.method public I3(LW3/l;)LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LG3/C;->h1(LW3/l;)LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->C(LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public varargs J0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, Lcom/fasterxml/jackson/core/f;->x0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/f;

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p0
.end method

.method public J2(LG3/b;LG3/b;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->h0(LG3/b;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/C;

    .line 8
    .line 9
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 10
    .line 11
    iget-object p1, p0, LG3/u;->j:LG3/f;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LI3/j;->h0(LG3/b;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/f;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 20
    .line 21
    return-object p0
.end method

.method public J3(Lcom/fasterxml/jackson/core/a;)LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI3/j;->r0(Lcom/fasterxml/jackson/core/a;)LI3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LG3/C;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LG3/u;->C(LG3/C;)LG3/w;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public K(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/f;LG3/j;LG3/k;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/g;",
            "LG3/f;",
            "LG3/j;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    invoke-virtual {p3, p4}, LI3/j;->i(LG3/j;)LG3/y;

    .line 5
    .line 6
    .line 7
    move-result-object v3

    .line 8
    invoke-virtual {v3}, LG3/y;->d()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    sget-object v5, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 17
    .line 18
    if-eq v4, v5, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    new-array v6, v2, [Ljava/lang/Object;

    .line 25
    .line 26
    aput-object v3, v6, v1

    .line 27
    .line 28
    aput-object v4, v6, v0

    .line 29
    .line 30
    const-string v4, "Current token not START_OBJECT (needed to unwrap root name \'%s\'), but %s"

    .line 31
    .line 32
    invoke-virtual {p2, p4, v5, v4, v6}, LG3/g;->d1(LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    sget-object v5, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 40
    .line 41
    if-eq v4, v5, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    new-array v6, v2, [Ljava/lang/Object;

    .line 48
    .line 49
    aput-object v3, v6, v1

    .line 50
    .line 51
    aput-object v4, v6, v0

    .line 52
    .line 53
    const-string v4, "Current token not FIELD_NAME (to contain expected root name \'%s\'), but %s"

    .line 54
    .line 55
    invoke-virtual {p2, p4, v5, v4, v6}, LG3/g;->d1(LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-nez v5, :cond_2

    .line 67
    .line 68
    const-string v5, "Root name \'%s\' does not match expected (\'%s\') for type %s"

    .line 69
    .line 70
    const/4 v6, 0x3

    .line 71
    new-array v6, v6, [Ljava/lang/Object;

    .line 72
    .line 73
    aput-object v4, v6, v1

    .line 74
    .line 75
    aput-object v3, v6, v0

    .line 76
    .line 77
    aput-object p4, v6, v2

    .line 78
    .line 79
    invoke-virtual {p2, p4, v4, v5, v6}, LG3/g;->X0(LG3/j;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    :cond_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p5, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p5

    .line 89
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    sget-object v5, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 94
    .line 95
    if-eq v4, v5, :cond_3

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    new-array v2, v2, [Ljava/lang/Object;

    .line 102
    .line 103
    aput-object v3, v2, v1

    .line 104
    .line 105
    aput-object v4, v2, v0

    .line 106
    .line 107
    const-string v0, "Current token not END_OBJECT (to match wrapper object with root name \'%s\'), but %s"

    .line 108
    .line 109
    invoke-virtual {p2, p4, v5, v0, v2}, LG3/g;->d1(LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    sget-object v0, LG3/h;->q:LG3/h;

    .line 113
    .line 114
    invoke-virtual {p3, v0}, LG3/f;->W0(LG3/h;)Z

    .line 115
    .line 116
    .line 117
    move-result p3

    .line 118
    if-eqz p3, :cond_4

    .line 119
    .line 120
    invoke-virtual {p0, p1, p2, p4}, LG3/u;->L(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    return-object p5
.end method

.method public varargs K0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, Lcom/fasterxml/jackson/core/f;->y0(Lcom/fasterxml/jackson/core/l$a;)Lcom/fasterxml/jackson/core/f;

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p0
.end method

.method public K1(Ljava/io/InputStream;LE3/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/InputStream;",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public K2(Lcom/fasterxml/jackson/core/a;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->r0(Lcom/fasterxml/jackson/core/a;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/C;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->g:LG3/C;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/j;->r0(Lcom/fasterxml/jackson/core/a;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/f;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 20
    .line 21
    return-object p0
.end method

.method public K3(Lcom/fasterxml/jackson/core/d;)LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LG3/u;->M(Lcom/fasterxml/jackson/core/d;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0, v0, p1}, LG3/u;->E(LG3/C;Lcom/fasterxml/jackson/core/d;)LG3/w;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final L(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p3}, La4/h;->j0(LG3/j;)Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-virtual {p2, p3, p1, v0}, LG3/g;->a1(Ljava/lang/Class;Lcom/fasterxml/jackson/core/l;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public L0()LG3/u;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->a1()LS3/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LG3/u;->Q(LS3/c;)LG3/u;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public L1(Ljava/io/InputStream;LG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/InputStream;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public L2(LG3/f;)LG3/u;
    .locals 1

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 7
    .line 8
    return-object p0
.end method

.method public L3(Lcom/fasterxml/jackson/core/t;)LG3/w;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LG3/w;->g:Lcom/fasterxml/jackson/core/t;

    .line 4
    .line 5
    :cond_0
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, v1, p1}, LG3/u;->D(LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)LG3/w;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public M(Lcom/fasterxml/jackson/core/d;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->e(Lcom/fasterxml/jackson/core/d;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v2, "Cannot use FormatSchema of type "

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, " for format "

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->x()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0

    .line 57
    :cond_1
    :goto_0
    return-void
.end method

.method public M0(LG3/u$e;)LG3/u;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lv3/F$a;->c:Lv3/F$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LG3/u;->N0(LG3/u$e;Lv3/F$a;)LG3/u;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public M1(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/InputStream;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public M2(LG3/C;)LG3/u;
    .locals 1

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 7
    .line 8
    return-object p0
.end method

.method public M3(Ljava/text/DateFormat;)LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LG3/C;->c1(Ljava/text/DateFormat;)LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->C(LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final N(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LG3/C;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, Ljava/io/Closeable;

    .line 3
    .line 4
    :try_start_0
    invoke-virtual {p0, p3}, LG3/u;->I(LG3/C;)LW3/k;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1, p1, p2}, LW3/k;->c1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sget-object p2, LG3/D;->j:LG3/D;

    .line 12
    .line 13
    invoke-virtual {p3, p2}, LG3/C;->T0(LG3/D;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->flush()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :goto_1
    const/4 p2, 0x0

    .line 30
    invoke-static {p2, v0, p1}, La4/h;->j(Lcom/fasterxml/jackson/core/i;Ljava/io/Closeable;Ljava/lang/Exception;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public N0(LG3/u$e;Lv3/F$a;)LG3/u;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->a1()LS3/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1, p2}, LG3/u;->S(LS3/c;LG3/u$e;Lv3/F$a;)LG3/u;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public N1(Ljava/io/Reader;LE3/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/Reader;",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public N2(Ljava/text/DateFormat;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->s0(Ljava/text/DateFormat;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/f;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LG3/C;->c1(Ljava/text/DateFormat;)LG3/C;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 18
    .line 19
    return-object p0
.end method

.method public N3(LE3/b;)LG3/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    move-object p1, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v2, p0, LG3/u;->b:LZ3/n;

    .line 11
    .line 12
    invoke-virtual {v2, p1}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-virtual {p0, v0, p1, v1}, LG3/u;->D(LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)LG3/w;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public O(LG3/j;LQ3/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, LG3/u;->I(LG3/C;)LW3/k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1, p2}, LW3/k;->T0(LG3/j;LQ3/g;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 16
    .line 17
    const-string p2, "type must be provided"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public O0(LG3/u$e;Ljava/lang/String;)LG3/u;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->a1()LS3/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1, p2}, LG3/u;->T(LS3/c;LG3/u$e;Ljava/lang/String;)LG3/u;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public O1(Ljava/io/Reader;LG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/Reader;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public O2(Ljava/lang/Boolean;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->e:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->l(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public O3(LG3/j;)LG3/w;
    .locals 2

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, p1, v1}, LG3/u;->D(LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)LG3/w;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public P(Ljava/lang/Class;LQ3/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LQ3/g;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, LG3/u;->O(LG3/j;LQ3/g;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public P0()LG3/u;
    .locals 1

    .line 1
    invoke-static {}, LG3/u;->R0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LG3/u;->B2(Ljava/lang/Iterable;)LG3/u;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public P1(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/Reader;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public P2(Ljava/lang/Boolean;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->e:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->m(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public P3(Ljava/lang/Class;)LG3/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    move-object p1, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v2, p0, LG3/u;->b:LZ3/n;

    .line 11
    .line 12
    invoke-virtual {v2, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-virtual {p0, v0, p1, v1}, LG3/u;->D(LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)LG3/w;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public Q(LS3/c;)LG3/u;
    .locals 1

    .line 1
    sget-object v0, LG3/u$e;->b:LG3/u$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LG3/u;->R(LS3/c;LG3/u$e;)LG3/u;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public Q0(Ljava/lang/Class;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->f:LO3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LO3/C;->a(Ljava/lang/Class;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public Q1(Ljava/lang/String;LE3/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 7
    .line 8
    invoke-virtual {v0, p2}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->S1(Ljava/lang/String;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public Q2(Lcom/fasterxml/jackson/core/t;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->d1(Lcom/fasterxml/jackson/core/t;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 8
    .line 9
    return-object p0
.end method

.method public Q3()LG3/w;
    .locals 3

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG3/C;->M0()Lcom/fasterxml/jackson/core/t;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {p0, v0, v2, v1}, LG3/u;->D(LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)LG3/w;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public R(LS3/c;LG3/u$e;)LG3/u;
    .locals 1

    .line 1
    sget-object v0, Lv3/F$a;->c:Lv3/F$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, LG3/u;->S(LS3/c;LG3/u$e;Lv3/F$a;)LG3/u;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public R2(Lv3/u$a;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->e:LI3/d;

    .line 2
    .line 3
    invoke-static {p1, p1}, Lv3/u$b;->b(Lv3/u$a;Lv3/u$a;)Lv3/u$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, LI3/d;->k(Lv3/u$b;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public R3(LE3/b;)LG3/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    move-object p1, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v2, p0, LG3/u;->b:LZ3/n;

    .line 11
    .line 12
    invoke-virtual {v2, p1}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-virtual {p0, v0, p1, v1}, LG3/u;->D(LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)LG3/w;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public S(LS3/c;LG3/u$e;Lv3/F$a;)LG3/u;
    .locals 1

    .line 1
    sget-object v0, Lv3/F$a;->d:Lv3/F$a;

    .line 2
    .line 3
    if-eq p3, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2, p1}, LG3/u;->v(LG3/u$e;LS3/c;)LS3/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object p2, Lv3/F$b;->c:Lv3/F$b;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-interface {p1, p2, v0}, LS3/g;->h(Lv3/F$b;LS3/f;)LS3/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1, p3}, LS3/g;->e(Lv3/F$a;)LS3/g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, LG3/u;->V2(LS3/g;)LG3/u;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    new-instance p2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v0, "Cannot use includeAs of "

    .line 33
    .line 34
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p1
.end method

.method public S1(Ljava/lang/String;LG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->q(Ljava/lang/String;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-object p1

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :catch_1
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :goto_0
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    throw p1

    .line 26
    :goto_1
    throw p1
.end method

.method public S2(Lv3/u$b;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->e:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->k(Lv3/u$b;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public S3(LG3/j;)LG3/w;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, p1, v1}, LG3/u;->D(LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)LG3/w;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public T(LS3/c;LG3/u$e;Ljava/lang/String;)LG3/u;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->a1()LS3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p2, p1}, LG3/u;->v(LG3/u$e;LS3/c;)LS3/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object p2, Lv3/F$b;->c:Lv3/F$b;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-interface {p1, p2, v0}, LS3/g;->h(Lv3/F$b;LS3/f;)LS3/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    sget-object p2, Lv3/F$a;->a:Lv3/F$a;

    .line 17
    .line 18
    invoke-interface {p1, p2}, LS3/g;->e(Lv3/F$a;)LS3/g;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1, p3}, LS3/g;->b(Ljava/lang/String;)LS3/g;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, LG3/u;->V2(LS3/g;)LG3/u;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public T0(Ljava/lang/Class;)LR3/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LR3/a;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LG3/u;->I(LG3/C;)LW3/k;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LW3/k;->Z0(Ljava/lang/Class;)LR3/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public T1(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 7
    .line 8
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->S1(Ljava/lang/String;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public T3(Ljava/lang/Class;)LG3/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    move-object p1, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v2, p0, LG3/u;->b:LZ3/n;

    .line 11
    .line 12
    invoke-virtual {v2, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-virtual {p0, v0, p1, v1}, LG3/u;->D(LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)LG3/w;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public U(LJ3/n;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->k1(LJ3/n;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public U0()Ljava/text/DateFormat;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->q()Ljava/text/DateFormat;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public U1(Ljava/net/URL;LE3/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/net/URL;",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->r(Ljava/net/URL;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public U2(Lv3/C$a;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->e:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->n(Lv3/C$a;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public U3(Ljava/lang/Class;)LG3/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LG3/C;->k1(Ljava/lang/Class;)LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->C(LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public V(Ljava/lang/Class;Ljava/lang/Class;)LG3/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/u;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->f:LO3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LO3/C;->b(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public V0()LG3/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public V1(Ljava/net/URL;LG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/net/URL;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->r(Ljava/net/URL;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public V2(LS3/g;)LG3/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/g<",
            "*>;)",
            "LG3/u;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->o0(LS3/g;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/f;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/j;->o0(LS3/g;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/C;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 20
    .line 21
    return-object p0
.end method

.method public final W(Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LG3/u;->V(Ljava/lang/Class;Ljava/lang/Class;)LG3/u;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public W0()LG3/g;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->k:LJ3/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public W1(Ljava/net/URL;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/net/URL;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->r(Ljava/net/URL;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public W2(Lv3/h$b;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->e:LI3/d;

    .line 2
    .line 3
    invoke-static {p1}, LO3/F$b;->v(Lv3/h$b;)LO3/F$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, LI3/d;->o(LO3/F;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public X(LG3/j;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v1, v0}, LG3/u;->q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1, v1}, LG3/g;->w0(LG3/j;Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public X0()LG3/i;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->c:LG3/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public X1([BIILE3/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([BII",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/f;->t([BII)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {p2, p4}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public X2(LW3/l;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->h1(LW3/l;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 8
    .line 9
    return-object p0
.end method

.method public Y(LG3/j;Ljava/util/concurrent/atomic/AtomicReference;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Throwable;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {p0, v0, v1}, LG3/u;->q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1, p2}, LG3/g;->w0(LG3/j;Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public Y1([BIILG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([BII",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/f;->t([BII)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p4}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public Y2(LW3/l;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->h1(LW3/l;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 8
    .line 9
    return-void
.end method

.method public Z(Ljava/lang/Class;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LG3/u;->I(LG3/C;)LW3/k;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, p1, v1}, LW3/k;->a1(Ljava/lang/Class;Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public Z0()LV3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Z1([BIILjava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([BII",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/f;->t([BII)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {p2, p4}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public Z2(LI3/g;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->l0(LI3/g;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/f;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/j;->l0(LI3/g;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/C;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 20
    .line 21
    return-object p0
.end method

.method public bridge synthetic a()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->o0()LV3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a1()LS3/c;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->M0()LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LI3/a;->i()LS3/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public a2([BLE3/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([B",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->s([B)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public bridge synthetic b()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->r0()LV3/v;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b0(Ljava/lang/Class;Ljava/util/concurrent/atomic/AtomicReference;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Throwable;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LG3/u;->I(LG3/C;)LW3/k;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1, p2}, LW3/k;->a1(Ljava/lang/Class;Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public b1()LG3/z;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->I()LG3/z;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b2([BLG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([B",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->s([B)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public b3(LG3/i;)LG3/u;
    .locals 0

    .line 1
    iput-object p1, p0, LG3/u;->c:LG3/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic c()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->s1()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c0()LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->l1()LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public c1()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->l:Ljava/util/Set;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    return-object v0
.end method

.method public c2([BLjava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([B",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->s([B)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, LG3/u;->F(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public c3(Ljava/util/Locale;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->u0(Ljava/util/Locale;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/f;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/j;->u0(Ljava/util/Locale;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/C;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 20
    .line 21
    return-object p0
.end method

.method public bridge synthetic d()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->u1()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d0(Ljava/lang/Class;)LI3/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LI3/k;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->e:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->d(Ljava/lang/Class;)LI3/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d1()LG3/C;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public d2(Lcom/fasterxml/jackson/core/l;LE3/a;)LG3/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LE3/a;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    check-cast p2, LG3/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LG3/u;->f2(Lcom/fasterxml/jackson/core/l;LG3/j;)LG3/r;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d3(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;>;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/u;->f3(Ljava/util/Map;)LG3/u;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/A;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/fasterxml/jackson/core/A;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    return-object p1

    .line 24
    :cond_0
    const-class v1, LG3/m;

    .line 25
    .line 26
    invoke-virtual {p0, v1}, LG3/u;->j0(Ljava/lang/reflect/Type;)LG3/j;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p0, v0, p1, v1}, LG3/u;->H(LG3/f;Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, LG3/m;

    .line 35
    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, LG3/u;->Z0()LV3/n;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, LV3/n;->n()LV3/t;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_1
    return-object p1
.end method

.method public e0(LG3/h;Z)LG3/u;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, LG3/u;->j:LG3/f;

    .line 4
    .line 5
    invoke-virtual {p2, p1}, LG3/f;->a1(LG3/h;)LG3/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p2, p0, LG3/u;->j:LG3/f;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, LG3/f;->o1(LG3/h;)LG3/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 17
    .line 18
    return-object p0
.end method

.method public e1()LW3/r;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->i:LW3/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public e2(Lcom/fasterxml/jackson/core/l;LE3/b;)LG3/r;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LE3/b<",
            "TT;>;)",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, LG3/u;->f2(Lcom/fasterxml/jackson/core/l;LG3/j;)LG3/r;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public e3(LO3/t$a;)LG3/u;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u;->f:LO3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LO3/C;->g(LO3/t$a;)LO3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LG3/u;->f:LO3/C;

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    iput-object p1, p0, LG3/u;->f:LO3/C;

    .line 12
    .line 13
    new-instance v0, LG3/f;

    .line 14
    .line 15
    iget-object v1, p0, LG3/u;->j:LG3/f;

    .line 16
    .line 17
    invoke-direct {v0, v1, p1}, LG3/f;-><init>(LG3/f;LO3/C;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 21
    .line 22
    new-instance v0, LG3/C;

    .line 23
    .line 24
    iget-object v1, p0, LG3/u;->g:LG3/C;

    .line 25
    .line 26
    invoke-direct {v0, v1, p1}, LG3/C;-><init>(LG3/C;LO3/C;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LG3/u;->g:LG3/C;

    .line 30
    .line 31
    :cond_0
    return-object p0
.end method

.method public f(Lcom/fasterxml/jackson/core/A;)Lcom/fasterxml/jackson/core/l;
    .locals 1

    .line 1
    const-string v0, "n"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LV3/z;

    .line 7
    .line 8
    check-cast p1, LG3/m;

    .line 9
    .line 10
    invoke-direct {v0, p1, p0}, LV3/z;-><init>(LG3/m;Lcom/fasterxml/jackson/core/s;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public f0(LG3/q;Z)LG3/u;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object v2, p0, LG3/u;->g:LG3/C;

    .line 6
    .line 7
    new-array v3, v1, [LG3/q;

    .line 8
    .line 9
    aput-object p1, v3, v0

    .line 10
    .line 11
    invoke-virtual {v2, v3}, LI3/j;->w0([LG3/q;)LI3/j;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    :goto_0
    check-cast v2, LG3/C;

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object v2, p0, LG3/u;->g:LG3/C;

    .line 19
    .line 20
    new-array v3, v1, [LG3/q;

    .line 21
    .line 22
    aput-object p1, v3, v0

    .line 23
    .line 24
    invoke-virtual {v2, v3}, LI3/j;->F0([LG3/q;)LI3/j;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iput-object v2, p0, LG3/u;->g:LG3/C;

    .line 30
    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    iget-object p2, p0, LG3/u;->j:LG3/f;

    .line 34
    .line 35
    new-array v1, v1, [LG3/q;

    .line 36
    .line 37
    aput-object p1, v1, v0

    .line 38
    .line 39
    invoke-virtual {p2, v1}, LI3/j;->w0([LG3/q;)LI3/j;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    :goto_2
    check-cast p1, LG3/f;

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_1
    iget-object p2, p0, LG3/u;->j:LG3/f;

    .line 47
    .line 48
    new-array v1, v1, [LG3/q;

    .line 49
    .line 50
    aput-object p1, v1, v0

    .line 51
    .line 52
    invoke-virtual {p2, v1}, LI3/j;->F0([LG3/q;)LI3/j;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    goto :goto_2

    .line 57
    :goto_3
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 58
    .line 59
    return-object p0
.end method

.method public f1()LG3/E;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->h:LW3/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public f2(Lcom/fasterxml/jackson/core/l;LG3/j;)LG3/r;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/j;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, p1, v0}, LG3/u;->q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    invoke-virtual {p0, v4, p2}, LG3/u;->x(LG3/g;LG3/j;)LG3/k;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    new-instance v0, LG3/r;

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    move-object v1, v0

    .line 23
    move-object v2, p2

    .line 24
    move-object v3, p1

    .line 25
    invoke-direct/range {v1 .. v7}, LG3/r;-><init>(LG3/j;Lcom/fasterxml/jackson/core/l;LG3/g;LG3/k;ZLjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public f3(Ljava/util/Map;)LG3/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;>;)",
            "LG3/u;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->f:LO3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LO3/C;->f(Ljava/util/Map;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public g(Lcom/fasterxml/jackson/core/i;Lcom/fasterxml/jackson/core/A;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    const-string v0, "g"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, LG3/u;->I(LG3/C;)LW3/k;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, p1, p2}, LW3/k;->c1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    sget-object p2, LG3/D;->j:LG3/D;

    .line 18
    .line 19
    invoke-virtual {v0, p2}, LG3/C;->T0(LG3/D;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->flush()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public g0(LG3/D;Z)LG3/u;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, LG3/u;->g:LG3/C;

    .line 4
    .line 5
    invoke-virtual {p2, p1}, LG3/C;->V0(LG3/D;)LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p2, p0, LG3/u;->g:LG3/C;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, LG3/C;->l1(LG3/D;)LG3/C;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 17
    .line 18
    return-object p0
.end method

.method public g1()LG3/E;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/u;->I(LG3/C;)LW3/k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g2(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;)LG3/r;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, LG3/u;->f2(Lcom/fasterxml/jackson/core/l;LG3/j;)LG3/r;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public g3(LV3/n;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->e1(LV3/n;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public h()Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public h0(Lcom/fasterxml/jackson/core/i$b;Z)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/f;->e0(Lcom/fasterxml/jackson/core/i$b;Z)Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public h1()LS3/d;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->d:LS3/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public h2()LG3/v;
    .locals 2

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LG3/u;->A(LG3/f;)LG3/v;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LG3/u;->c:LG3/i;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LG3/v;->W0(LG3/i;)LG3/v;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public h3(LS3/c;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->M0()LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LI3/a;->o(LS3/c;)LI3/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LG3/f;->H0(LI3/a;)LG3/f;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 18
    .line 19
    return-object p0
.end method

.method public i()Lcom/fasterxml/jackson/core/f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->h()Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public i0(Lcom/fasterxml/jackson/core/l$a;Z)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/f;->f0(Lcom/fasterxml/jackson/core/l$a;Z)Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public i1()LZ3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public i2(LE3/b;)LG3/v;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v4, 0x0

    .line 12
    iget-object v5, p0, LG3/u;->c:LG3/i;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, p0

    .line 16
    invoke-virtual/range {v0 .. v5}, LG3/u;->B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public i3(Lv3/u$b;)LG3/u;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/u;->S2(Lv3/u$b;)LG3/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final j(Lcom/fasterxml/jackson/core/l;LE3/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LE3/a;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast p2, LG3/j;

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, p2}, LG3/u;->H(LG3/f;Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public j0(Ljava/lang/reflect/Type;)LG3/j;
    .locals 1

    .line 1
    const-string v0, "t"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public j1()LO3/F;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO3/F<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/j;->D()LO3/F;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j2(LG3/h;)LG3/v;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LG3/f;->a1(LG3/h;)LG3/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->A(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public j3(LG3/z;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->j0(LG3/z;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/C;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->g:LG3/C;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/j;->j0(LG3/z;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/f;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 20
    .line 21
    return-object p0
.end method

.method public k(Lcom/fasterxml/jackson/core/l;LE3/b;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LG3/u;->b:LZ3/n;

    .line 11
    .line 12
    invoke-virtual {v1, p2}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p0, v0, p1, p2}, LG3/u;->H(LG3/f;Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public k0(Ljava/lang/Object;LE3/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, LG3/u;->w(Ljava/lang/Object;LG3/j;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public k1(LG3/h;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->W0(LG3/h;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public varargs k2(LG3/h;[LG3/h;)LG3/v;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, LG3/f;->b1(LG3/h;[LG3/h;)LG3/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->A(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public k3(Lv3/u$a;)LG3/u;
    .locals 0

    .line 1
    invoke-static {p1, p1}, Lv3/u$b;->b(Lv3/u$a;Lv3/u$a;)Lv3/u$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LG3/u;->i3(Lv3/u$b;)LG3/u;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public l(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LG3/u;->b:LZ3/n;

    .line 11
    .line 12
    invoke-virtual {v1, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p0, v0, p1, p2}, LG3/u;->H(LG3/f;Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public l0(Ljava/lang/Object;LG3/j;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LG3/u;->w(Ljava/lang/Object;LG3/j;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l1(LG3/q;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/i;->T(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public l2(LG3/i;)LG3/v;
    .locals 6

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    invoke-virtual/range {v0 .. v5}, LG3/u;->B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public l3(LW3/r;)LG3/u;
    .locals 0

    .line 1
    iput-object p1, p0, LG3/u;->i:LW3/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic m(Lcom/fasterxml/jackson/core/l;LE3/a;)Ljava/util/Iterator;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LG3/u;->d2(Lcom/fasterxml/jackson/core/l;LE3/a;)LG3/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m0(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, LG3/u;->w(Ljava/lang/Object;LG3/j;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public m1(LG3/D;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->T0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public m2(LG3/j;)LG3/v;
    .locals 6
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 v4, 0x0

    .line 6
    iget-object v5, p0, LG3/u;->c:LG3/i;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v2, p1

    .line 11
    invoke-virtual/range {v0 .. v5}, LG3/u;->B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public m3(LW3/k;)LG3/u;
    .locals 0

    .line 1
    iput-object p1, p0, LG3/u;->h:LW3/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic n(Lcom/fasterxml/jackson/core/l;LE3/b;)Ljava/util/Iterator;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LG3/u;->e2(Lcom/fasterxml/jackson/core/l;LE3/b;)LG3/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public n0()LG3/u;
    .locals 1

    .line 1
    const-class v0, LG3/u;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/u;->s(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LG3/u;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LG3/u;-><init>(LG3/u;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public n1(Lcom/fasterxml/jackson/core/f$a;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->H0(Lcom/fasterxml/jackson/core/f$a;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public n2(LI3/e;)LG3/v;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LG3/f;->c1(LI3/e;)LG3/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->A(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public n3(LS3/d;)LG3/u;
    .locals 1

    .line 1
    iput-object p1, p0, LG3/u;->d:LS3/d;

    .line 2
    .line 3
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LG3/f;->d1(LS3/d;)LG3/f;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LG3/C;->Z0(LS3/d;)LG3/C;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 18
    .line 19
    return-object p0
.end method

.method public bridge synthetic o(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;)Ljava/util/Iterator;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LG3/u;->g2(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;)LG3/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0()LV3/a;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LV3/n;->K()LV3/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public o1(Lcom/fasterxml/jackson/core/i$b;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    iget-object v1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, LG3/C;->U0(Lcom/fasterxml/jackson/core/i$b;Lcom/fasterxml/jackson/core/f;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public o2(LV3/n;)LG3/v;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LG3/u;->A(LG3/f;)LG3/v;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LG3/v;->Z0(LV3/n;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public o3(Ljava/util/TimeZone;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->v0(Ljava/util/TimeZone;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/f;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/j;->v0(Ljava/util/TimeZone;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/C;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 20
    .line 21
    return-object p0
.end method

.method public p(Lcom/fasterxml/jackson/core/A;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/A;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    :try_start_0
    const-class v1, Lcom/fasterxml/jackson/core/A;

    .line 6
    .line 7
    invoke-virtual {v1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p2, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    return-object p1

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto :goto_0

    .line 26
    :catch_1
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-interface {p1}, Lcom/fasterxml/jackson/core/A;->l()Lcom/fasterxml/jackson/core/p;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 33
    .line 34
    if-ne v1, v2, :cond_2

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    sget-object v0, Lcom/fasterxml/jackson/core/p;->p:Lcom/fasterxml/jackson/core/p;

    .line 38
    .line 39
    if-ne v1, v0, :cond_4

    .line 40
    .line 41
    instance-of v0, p1, LV3/w;

    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    move-object v0, p1

    .line 46
    check-cast v0, LV3/w;

    .line 47
    .line 48
    invoke-virtual {v0}, LV3/w;->u1()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-virtual {p2, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    :cond_3
    return-object v0

    .line 61
    :cond_4
    invoke-virtual {p0, p1}, LG3/u;->f(Lcom/fasterxml/jackson/core/A;)Lcom/fasterxml/jackson/core/l;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p0, p1, p2}, LG3/u;->l(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    return-object p1

    .line 70
    :goto_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-direct {p2, v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    throw p2

    .line 80
    :goto_1
    throw p1
.end method

.method public p1(Lcom/fasterxml/jackson/core/l$a;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    iget-object v1, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, LG3/f;->X0(Lcom/fasterxml/jackson/core/l$a;Lcom/fasterxml/jackson/core/f;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public p2(Lcom/fasterxml/jackson/core/a;)LG3/v;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI3/j;->r0(Lcom/fasterxml/jackson/core/a;)LI3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LG3/f;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LG3/u;->A(LG3/f;)LG3/v;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public p3(LZ3/n;)LG3/u;
    .locals 1

    .line 1
    iput-object p1, p0, LG3/u;->b:LZ3/n;

    .line 2
    .line 3
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LI3/j;->q0(LZ3/n;)LI3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LG3/f;

    .line 10
    .line 11
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 12
    .line 13
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, LI3/j;->q0(LZ3/n;)LI3/j;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, LG3/C;

    .line 20
    .line 21
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 22
    .line 23
    return-object p0
.end method

.method public q(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/h;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "g"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, LG3/D;->d:LG3/D;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LG3/C;->T0(LG3/D;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->S0()Lcom/fasterxml/jackson/core/t;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, LG3/C;->L0()Lcom/fasterxml/jackson/core/t;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p1, v1}, Lcom/fasterxml/jackson/core/i;->P1(Lcom/fasterxml/jackson/core/t;)Lcom/fasterxml/jackson/core/i;

    .line 29
    .line 30
    .line 31
    :cond_0
    sget-object v1, LG3/D;->i:LG3/D;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, LG3/C;->T0(LG3/D;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    instance-of v1, p2, Ljava/io/Closeable;

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0, p1, p2, v0}, LG3/u;->N(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LG3/C;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p0, v0}, LG3/u;->I(LG3/C;)LW3/k;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1, p1, p2}, LW3/k;->c1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    sget-object p2, LG3/D;->j:LG3/D;

    .line 55
    .line 56
    invoke-virtual {v0, p2}, LG3/C;->T0(LG3/D;)Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_2

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->flush()V

    .line 63
    .line 64
    .line 65
    :cond_2
    :goto_0
    return-void
.end method

.method public q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/u;->k:LJ3/m;

    .line 2
    .line 3
    iget-object v1, p0, LG3/u;->c:LG3/i;

    .line 4
    .line 5
    invoke-virtual {v0, p2, p1, v1}, LJ3/m;->s1(LG3/f;Lcom/fasterxml/jackson/core/l;LG3/i;)LJ3/m;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public q1(Lcom/fasterxml/jackson/core/v;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LG3/u;->p1(Lcom/fasterxml/jackson/core/l$a;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public q2(Lcom/fasterxml/jackson/core/d;)LG3/v;
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, LG3/u;->M(Lcom/fasterxml/jackson/core/d;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const/4 v3, 0x0

    .line 9
    iget-object v5, p0, LG3/u;->c:LG3/i;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    move-object v0, p0

    .line 13
    move-object v4, p1

    .line 14
    invoke-virtual/range {v0 .. v5}, LG3/u;->B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public q3(LO3/F;)LG3/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/F<",
            "*>;)",
            "LG3/u;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->e:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->o(LO3/F;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final r(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    const-string v0, "argument \"%s\" is null"

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    new-array v1, v1, [Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aput-object p1, v1, v2

    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p2
.end method

.method public r0()LV3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LV3/n;->L()LV3/v;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public r1(Lcom/fasterxml/jackson/core/w;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LG3/u;->o1(Lcom/fasterxml/jackson/core/i$b;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public r2(Ljava/lang/Class;)LG3/v;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v4, 0x0

    .line 12
    iget-object v5, p0, LG3/u;->c:LG3/i;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, p0

    .line 16
    invoke-virtual/range {v0 .. v5}, LG3/u;->B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public r3(Lv3/P;Lv3/h$c;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->e:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/d;->j()LO3/F;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2}, LO3/F;->l(Lv3/P;Lv3/h$c;)LO3/F;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, LG3/u;->e:LI3/d;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, LI3/d;->o(LO3/F;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public s(Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "Failed copy(): "

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, " (version: "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, LG3/u;->version()Lcom/fasterxml/jackson/core/B;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ") does not override copy(); it has to"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public s0()LG3/u;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LG3/u;->V2(LS3/g;)LG3/u;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public s1()LG3/m;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LV3/n;->l()LG3/m;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public s3(LO3/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/F<",
            "*>;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/u;->q3(LO3/F;)LG3/u;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final t(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LG3/C;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, Ljava/io/Closeable;

    .line 3
    .line 4
    :try_start_0
    invoke-virtual {p0, p3}, LG3/u;->I(LG3/C;)LW3/k;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    invoke-virtual {p3, p1, p2}, LW3/k;->c1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 9
    .line 10
    .line 11
    :try_start_1
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->close()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception p2

    .line 19
    const/4 v0, 0x0

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception p2

    .line 22
    :goto_0
    invoke-static {p1, v0, p2}, La4/h;->j(Lcom/fasterxml/jackson/core/i;Ljava/io/Closeable;Ljava/lang/Exception;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public t1()I
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->f:LO3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LO3/C;->e()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public t2(LE3/b;)LG3/v;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LZ3/n;->X(LE3/b;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v4, 0x0

    .line 12
    iget-object v5, p0, LG3/u;->c:LG3/i;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, p0

    .line 16
    invoke-virtual/range {v0 .. v5}, LG3/u;->B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public t3()Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final u(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LG3/C;->R0(Lcom/fasterxml/jackson/core/i;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, LG3/D;->i:LG3/D;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, LG3/C;->T0(LG3/D;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    instance-of v1, p2, Ljava/io/Closeable;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, p1, p2, v0}, LG3/u;->t(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LG3/C;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    :try_start_0
    invoke-virtual {p0, v0}, LG3/u;->I(LG3/C;)LW3/k;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p1, p2}, LW3/k;->c1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->close()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catch_0
    move-exception p2

    .line 36
    invoke-static {p1, p2}, La4/h;->k(Lcom/fasterxml/jackson/core/i;Ljava/lang/Exception;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public u0()LO3/t;
    .locals 1

    .line 1
    new-instance v0, LO3/r;

    .line 2
    .line 3
    invoke-direct {v0}, LO3/r;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public u1()LG3/m;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LV3/n;->n()LV3/t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public u2(LG3/j;)LG3/v;
    .locals 6

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 v4, 0x0

    .line 6
    iget-object v5, p0, LG3/u;->c:LG3/i;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v2, p1

    .line 11
    invoke-virtual/range {v0 .. v5}, LG3/u;->B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public u3(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    new-instance v0, La4/B;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, La4/B;-><init>(Lcom/fasterxml/jackson/core/s;Z)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LG3/h;->c:LG3/h;

    .line 12
    .line 13
    invoke-virtual {p0, v1}, LG3/u;->k1(LG3/h;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, La4/B;->A4(Z)La4/B;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    :try_start_0
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    sget-object v2, LG3/D;->c:LG3/D;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, LG3/C;->l1(LG3/D;)LG3/C;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0, v1}, LG3/u;->I(LG3/C;)LW3/k;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, v0, p2}, LW3/k;->c1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, La4/B;->u4()Lcom/fasterxml/jackson/core/l;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p0, p1}, LG3/u;->y2(Ljava/lang/Object;)LG3/v;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1, p2}, LG3/v;->y0(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/l;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catch_0
    move-exception p1

    .line 58
    instance-of p2, p1, LG3/l;

    .line 59
    .line 60
    if-eqz p2, :cond_1

    .line 61
    .line 62
    check-cast p1, LG3/l;

    .line 63
    .line 64
    throw p1

    .line 65
    :cond_1
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    throw p1

    .line 70
    :cond_2
    :goto_0
    return-object p1
.end method

.method public v(LG3/u$e;LS3/c;)LS3/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/u$e;",
            "LS3/c;",
            ")",
            "LS3/g<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LG3/u$d;->v(LG3/u$e;LS3/c;)LG3/u$d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public v0(LG3/h;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->o1(LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public v1(Ljava/io/File;)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    const-string v0, "file"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->n(Ljava/io/File;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, LG3/u;->G(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public v3(Ljava/lang/Object;)LG3/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "LG3/m;",
            ">(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LG3/u;->Z0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LV3/n;->n()LV3/t;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, La4/B;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p0, v1}, La4/B;-><init>(Lcom/fasterxml/jackson/core/s;Z)V

    .line 16
    .line 17
    .line 18
    sget-object v1, LG3/h;->c:LG3/h;

    .line 19
    .line 20
    invoke-virtual {p0, v1}, LG3/u;->k1(LG3/h;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-virtual {v0, v1}, La4/B;->A4(Z)La4/B;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_1
    :try_start_0
    invoke-virtual {p0, v0, p1}, LG3/u;->q(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, La4/B;->u4()Lcom/fasterxml/jackson/core/l;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p1}, LG3/u;->e(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/A;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, LG3/m;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :catch_0
    move-exception p1

    .line 49
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    throw v0
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    sget-object v0, LI3/l;->a:Lcom/fasterxml/jackson/core/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public w(Ljava/lang/Object;LG3/j;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    new-instance v0, La4/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, La4/B;-><init>(Lcom/fasterxml/jackson/core/s;Z)V

    .line 5
    .line 6
    .line 7
    sget-object v1, LG3/h;->c:LG3/h;

    .line 8
    .line 9
    invoke-virtual {p0, v1}, LG3/u;->k1(LG3/h;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, La4/B;->A4(Z)La4/B;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_0
    :try_start_0
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sget-object v2, LG3/D;->c:LG3/D;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, LG3/C;->l1(LG3/D;)LG3/C;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p0, v1}, LG3/u;->I(LG3/C;)LW3/k;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1, v0, p1}, LW3/k;->c1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, La4/B;->u4()Lcom/fasterxml/jackson/core/l;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, p1, p2}, LG3/u;->z(Lcom/fasterxml/jackson/core/l;LG3/j;)Lcom/fasterxml/jackson/core/p;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sget-object v2, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 50
    .line 51
    if-ne v1, v2, :cond_1

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0}, LG3/u;->q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p0, v0, p2}, LG3/u;->x(LG3/g;LG3/j;)LG3/k;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p2, v0}, LG3/k;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    goto :goto_1

    .line 66
    :catch_0
    move-exception p1

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    sget-object v2, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 69
    .line 70
    if-eq v1, v2, :cond_3

    .line 71
    .line 72
    sget-object v2, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 73
    .line 74
    if-ne v1, v2, :cond_2

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    invoke-virtual {p0, p1, v0}, LG3/u;->q0(Lcom/fasterxml/jackson/core/l;LG3/f;)LJ3/m;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p0, v0, p2}, LG3/u;->x(LG3/g;LG3/j;)LG3/k;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {p2, p1, v0}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    :goto_0
    const/4 p2, 0x0

    .line 91
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    .line 94
    return-object p2

    .line 95
    :goto_2
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-direct {p2, v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    throw p2
.end method

.method public varargs w0(LG3/h;[LG3/h;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/f;->p1(LG3/h;[LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->j:LG3/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public w1(Ljava/io/InputStream;)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "in"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, LG3/u;->G(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public w2(Ljava/lang/Class;)LG3/v;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v4, 0x0

    .line 12
    iget-object v5, p0, LG3/u;->c:LG3/i;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, p0

    .line 16
    invoke-virtual/range {v0 .. v5}, LG3/u;->B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public w3(Lcom/fasterxml/jackson/core/i;LG3/m;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    const-string v0, "g"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/u;->d1()LG3/C;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, LG3/u;->I(LG3/C;)LW3/k;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, p1, p2}, LW3/k;->c1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    sget-object p2, LG3/D;->j:LG3/D;

    .line 18
    .line 19
    invoke-virtual {v0, p2}, LG3/C;->T0(LG3/D;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->flush()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public x(LG3/g;LG3/j;)LG3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/j;",
            ")",
            "LG3/k<",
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
    iget-object v0, p0, LG3/u;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/k;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-virtual {p1, p2}, LG3/g;->R(LG3/j;)LG3/k;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v1, "Cannot find a deserializer for type "

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, p2, v0}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, LG3/k;

    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_1
    iget-object p1, p0, LG3/u;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 43
    .line 44
    invoke-virtual {p1, p2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public x0(LG3/D;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->l1(LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 8
    .line 9
    return-object p0
.end method

.method public x1(Ljava/io/Reader;)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "r"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, LG3/u;->G(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public x3(Ljava/io/DataOutput;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/fasterxml/jackson/core/f;->g(Ljava/io/DataOutput;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1, p2}, LG3/u;->u(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public y(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LG3/u;->z(Lcom/fasterxml/jackson/core/l;LG3/j;)Lcom/fasterxml/jackson/core/p;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public varargs y0(LG3/D;[LG3/D;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/C;->m1(LG3/D;[LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 8
    .line 9
    return-object p0
.end method

.method public y1(Ljava/lang/String;)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->q(Ljava/lang/String;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, LG3/u;->G(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-object p1

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :catch_1
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :goto_0
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    throw p1

    .line 26
    :goto_1
    throw p1
.end method

.method public y2(Ljava/lang/Object;)LG3/v;
    .locals 8

    .line 1
    iget-object v0, p0, LG3/u;->b:LZ3/n;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/4 v6, 0x0

    .line 16
    iget-object v7, p0, LG3/u;->c:LG3/i;

    .line 17
    .line 18
    move-object v2, p0

    .line 19
    move-object v5, p1

    .line 20
    invoke-virtual/range {v2 .. v7}, LG3/u;->B(LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)LG3/v;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public y3(Ljava/io/File;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/h;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "resultFile"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/io/File;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1, p2}, LG3/u;->u(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public z(Lcom/fasterxml/jackson/core/l;LG3/j;)Lcom/fasterxml/jackson/core/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->S0(Lcom/fasterxml/jackson/core/l;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-string v0, "No content to map due to end-of-input"

    .line 20
    .line 21
    invoke-static {p1, p2, v0}, LM3/f;->z(Lcom/fasterxml/jackson/core/l;LG3/j;Ljava/lang/String;)LM3/f;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    throw p1

    .line 26
    :cond_1
    :goto_0
    return-object v0
.end method

.method public varargs z0([LG3/q;)LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->j:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->F0([LG3/q;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG3/f;

    .line 8
    .line 9
    iput-object v0, p0, LG3/u;->j:LG3/f;

    .line 10
    .line 11
    iget-object v0, p0, LG3/u;->g:LG3/C;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/j;->F0([LG3/q;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LG3/C;

    .line 18
    .line 19
    iput-object p1, p0, LG3/u;->g:LG3/C;

    .line 20
    .line 21
    return-object p0
.end method

.method public z1(Ljava/net/URL;)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->r(Ljava/net/URL;)Lcom/fasterxml/jackson/core/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, LG3/u;->G(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public z2(Ljava/lang/Class;)LG3/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/u;->V0()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LG3/f;->n1(Ljava/lang/Class;)LG3/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LG3/u;->A(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public z3(Ljava/io/OutputStream;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/h;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/u;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1, p2}, LG3/u;->u(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
