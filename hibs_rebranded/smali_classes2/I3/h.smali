.class public abstract LI3/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<M:",
        "LG3/u;",
        "B:",
        "LI3/h<",
        "TM;TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LG3/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TM;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LG3/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TM;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/h;->a:LG3/u;

    .line 5
    .line 6
    return-void
.end method

.method public static T()Ljava/util/List;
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
    invoke-static {v0}, LI3/h;->U(Ljava/lang/ClassLoader;)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public static U(Ljava/lang/ClassLoader;)Ljava/util/List;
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
    invoke-static {v1, p0}, LI3/h;->i0(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/ServiceLoader;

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

.method public static i0(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/ServiceLoader;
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
    new-instance v0, LI3/h$a;

    .line 20
    .line 21
    invoke-direct {v0, p1, p0}, LI3/h$a;-><init>(Ljava/lang/ClassLoader;Ljava/lang/Class;)V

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


# virtual methods
.method public A(Lcom/fasterxml/jackson/core/t;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/t;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->Q2(Lcom/fasterxml/jackson/core/t;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public B(Lv3/C$a;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv3/C$a;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->U2(Lv3/C$a;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public C(Ljava/util/TimeZone;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/TimeZone;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->o3(Ljava/util/TimeZone;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs D([LG3/h;)LI3/h;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/h;",
            ")TB;"
        }
    .end annotation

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
    iget-object v3, p0, LI3/h;->a:LG3/u;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, LG3/u;->v0(LG3/h;)LG3/u;

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public varargs E([LG3/q;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/q;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->z0([LG3/q;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs F([LG3/D;)LI3/h;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/D;",
            ")TB;"
        }
    .end annotation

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
    iget-object v3, p0, LI3/h;->a:LG3/u;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, LG3/u;->x0(LG3/D;)LG3/u;

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public varargs G([Lcom/fasterxml/jackson/core/i$b;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/fasterxml/jackson/core/i$b;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->A0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs H([Lcom/fasterxml/jackson/core/l$a;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/fasterxml/jackson/core/l$a;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->C0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs I([Lcom/fasterxml/jackson/core/v;)LI3/h;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/fasterxml/jackson/core/v;",
            ")TB;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v3, v1, :cond_0

    .line 6
    .line 7
    aget-object v4, p1, v3

    .line 8
    .line 9
    iget-object v5, p0, LI3/h;->a:LG3/u;

    .line 10
    .line 11
    invoke-virtual {v4}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    new-array v6, v0, [Lcom/fasterxml/jackson/core/l$a;

    .line 16
    .line 17
    aput-object v4, v6, v2

    .line 18
    .line 19
    invoke-virtual {v5, v6}, LG3/u;->C0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;

    .line 20
    .line 21
    .line 22
    add-int/2addr v3, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public varargs J([Lcom/fasterxml/jackson/core/w;)LI3/h;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/fasterxml/jackson/core/w;",
            ")TB;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v3, v1, :cond_0

    .line 6
    .line 7
    aget-object v4, p1, v3

    .line 8
    .line 9
    iget-object v5, p0, LI3/h;->a:LG3/u;

    .line 10
    .line 11
    invoke-virtual {v4}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    new-array v6, v0, [Lcom/fasterxml/jackson/core/i$b;

    .line 16
    .line 17
    aput-object v4, v6, v2

    .line 18
    .line 19
    invoke-virtual {v5, v6}, LG3/u;->A0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;

    .line 20
    .line 21
    .line 22
    add-int/2addr v3, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public varargs K([LG3/h;)LI3/h;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/h;",
            ")TB;"
        }
    .end annotation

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
    iget-object v3, p0, LI3/h;->a:LG3/u;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, LG3/u;->E0(LG3/h;)LG3/u;

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public varargs L([LG3/q;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/q;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->I0([LG3/q;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs M([LG3/D;)LI3/h;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/D;",
            ")TB;"
        }
    .end annotation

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
    iget-object v3, p0, LI3/h;->a:LG3/u;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, LG3/u;->G0(LG3/D;)LG3/u;

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public varargs N([Lcom/fasterxml/jackson/core/i$b;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/fasterxml/jackson/core/i$b;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->J0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs O([Lcom/fasterxml/jackson/core/l$a;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/fasterxml/jackson/core/l$a;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->K0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs P([Lcom/fasterxml/jackson/core/v;)LI3/h;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/fasterxml/jackson/core/v;",
            ")TB;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v3, v1, :cond_0

    .line 6
    .line 7
    aget-object v4, p1, v3

    .line 8
    .line 9
    iget-object v5, p0, LI3/h;->a:LG3/u;

    .line 10
    .line 11
    invoke-virtual {v4}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    new-array v6, v0, [Lcom/fasterxml/jackson/core/l$a;

    .line 16
    .line 17
    aput-object v4, v6, v2

    .line 18
    .line 19
    invoke-virtual {v5, v6}, LG3/u;->K0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;

    .line 20
    .line 21
    .line 22
    add-int/2addr v3, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public varargs Q([Lcom/fasterxml/jackson/core/w;)LI3/h;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/fasterxml/jackson/core/w;",
            ")TB;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v3, v1, :cond_0

    .line 6
    .line 7
    aget-object v4, p1, v3

    .line 8
    .line 9
    iget-object v5, p0, LI3/h;->a:LG3/u;

    .line 10
    .line 11
    invoke-virtual {v4}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    new-array v6, v0, [Lcom/fasterxml/jackson/core/i$b;

    .line 16
    .line 17
    aput-object v4, v6, v2

    .line 18
    .line 19
    invoke-virtual {v5, v6}, LG3/u;->J0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;

    .line 20
    .line 21
    .line 22
    add-int/2addr v3, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public R(LW3/l;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW3/l;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->X2(LW3/l;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public S()LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .line 1
    invoke-static {}, LI3/h;->T()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LI3/h;->i(Ljava/lang/Iterable;)LI3/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public V(LI3/g;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/g;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->Z2(LI3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public W(LG3/i;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/i;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->b3(LG3/i;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public X(LG3/h;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->k1(LG3/h;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Y(LG3/q;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->l1(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Z(LG3/D;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->m1(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final a()LI3/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public a0(Lcom/fasterxml/jackson/core/i$b;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->o1(Lcom/fasterxml/jackson/core/i$b;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(LS3/c;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/c;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->Q(LS3/c;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public b0(Lcom/fasterxml/jackson/core/l$a;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->p1(Lcom/fasterxml/jackson/core/l$a;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public c(LS3/c;LG3/u$e;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/c;",
            "LG3/u$e;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/u;->R(LS3/c;LG3/u$e;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public c0(LV3/n;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV3/n;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->g3(LV3/n;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public d(LS3/c;LG3/u$e;Lv3/F$a;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/c;",
            "LG3/u$e;",
            "Lv3/F$a;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/u;->S(LS3/c;LG3/u$e;Lv3/F$a;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public d0(LS3/c;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/c;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->h3(LS3/c;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public e(LS3/c;LG3/u$e;Ljava/lang/String;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/c;",
            "LG3/u$e;",
            "Ljava/lang/String;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/u;->T(LS3/c;LG3/u$e;Ljava/lang/String;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public e0(LG3/z;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/z;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->j3(LG3/z;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public f(LJ3/n;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/n;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->U(LJ3/n;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public f0(Ljava/util/Collection;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/Class<",
            "*>;>;)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->D2(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public g(Ljava/lang/Class;Ljava/lang/Class;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/u;->V(Ljava/lang/Class;Ljava/lang/Class;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs g0([LS3/b;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LS3/b;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->E2([LS3/b;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public h(LG3/t;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/t;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->A2(LG3/t;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs h0([Ljava/lang/Class;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "*>;)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->G2([Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public i(Ljava/lang/Iterable;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "LG3/t;",
            ">;)TB;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LG3/t;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, LI3/h;->h(LG3/t;)LI3/h;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public varargs j([LG3/t;)LI3/h;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/t;",
            ")TB;"
        }
    .end annotation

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
    invoke-virtual {p0, v2}, LI3/h;->h(LG3/t;)LI3/h;

    .line 8
    .line 9
    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public j0(Lv3/u$a;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv3/u$a;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->k3(Lv3/u$a;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public k(LG3/b;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/b;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->I2(LG3/b;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public k0(LW3/r;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW3/r;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->l3(LW3/r;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public l()LG3/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TM;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public l0()Lcom/fasterxml/jackson/core/y;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/u;->t3()Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m()LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/u;->c0()LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public m0(LS3/d;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/d;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->n3(LS3/d;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public n(LG3/h;Z)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/h;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/u;->e0(LG3/h;Z)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public n0(LZ3/n;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/n;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->p3(LZ3/n;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public o(LG3/q;Z)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/q;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/u;->f0(LG3/q;Z)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public o0(LO3/F;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/F<",
            "*>;)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->q3(LO3/F;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public p(LG3/D;Z)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/D;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/u;->g0(LG3/D;Z)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public p0(Lv3/P;Lv3/h$c;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv3/P;",
            "Lv3/h$c;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/u;->r3(Lv3/P;Lv3/h$c;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public q(Lcom/fasterxml/jackson/core/i$b;Z)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/i$b;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/u;->h0(Lcom/fasterxml/jackson/core/i$b;Z)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public r(Lcom/fasterxml/jackson/core/l$a;Z)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l$a;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/u;->i0(Lcom/fasterxml/jackson/core/l$a;Z)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public s(Lcom/fasterxml/jackson/core/v;Z)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/v;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1, p2}, LG3/u;->i0(Lcom/fasterxml/jackson/core/l$a;Z)LG3/u;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public t(Lcom/fasterxml/jackson/core/w;Z)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/w;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1, p2}, LG3/u;->h0(Lcom/fasterxml/jackson/core/i$b;Z)LG3/u;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public u()LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/u;->s0()LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public v(Lcom/fasterxml/jackson/core/a;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/a;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->K2(Lcom/fasterxml/jackson/core/a;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public w(Ljava/text/DateFormat;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/text/DateFormat;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->N2(Ljava/text/DateFormat;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public x(Ljava/lang/Boolean;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->O2(Ljava/lang/Boolean;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public y(Ljava/util/Locale;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Locale;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->c3(Ljava/util/Locale;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public z(Ljava/lang/Boolean;)LI3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/h;->a:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->P2(Ljava/lang/Boolean;)LG3/u;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI3/h;->a()LI3/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
