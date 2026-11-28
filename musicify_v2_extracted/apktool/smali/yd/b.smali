.class public final Lyd/b;
.super Lzd/d;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final x:Lzd/d;


# direct methods
.method public constructor <init>(Lxd/d;)V
    .locals 2

    .line 5
    iget-object v0, p1, Lzd/d;->g:Ljava/lang/Object;

    const/4 v1, 0x0

    invoke-direct {p0, p1, v1, v0}, Lzd/d;-><init>(Lzd/d;Lyd/j;Ljava/lang/Object;)V

    .line 6
    iput-object p1, p0, Lyd/b;->x:Lzd/d;

    return-void
.end method

.method public constructor <init>(Lyd/b;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lzd/d;-><init>(Lzd/d;Ljava/util/Set;)V

    .line 2
    iput-object p1, p0, Lyd/b;->x:Lzd/d;

    return-void
.end method

.method public constructor <init>(Lyd/b;Lyd/j;Ljava/lang/Object;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lzd/d;-><init>(Lzd/d;Lyd/j;Ljava/lang/Object;)V

    .line 4
    iput-object p1, p0, Lyd/b;->x:Lzd/d;

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lod/v;->WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lod/v;

    .line 2
    .line 3
    iget-object v1, p3, Lod/w;->a:Lod/u;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lod/u;->j(Lod/v;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lzd/d;->d:[Lxd/c;

    .line 12
    .line 13
    array-length v0, v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lyd/b;->y(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->e0()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1, p2, p3}, Lyd/b;->y(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->l()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/d;->j:Lyd/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lzd/d;->o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/fasterxml/jackson/core/k;->START_ARRAY:Lcom/fasterxml/jackson/core/k;

    .line 13
    .line 14
    invoke-virtual {p0, p4, p1, v0}, Lzd/d;->q(Lvd/d;Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p4, p2, v0}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1, p2, p3}, Lyd/b;->y(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p4, p2, v0}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final h(LBd/n;)Lod/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LBd/n;",
            ")",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyd/b;->x:Lzd/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lod/l;->h(LBd/n;)Lod/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final r()Lzd/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "BeanAsArraySerializer for "

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final v(Ljava/lang/Object;)Lzd/d;
    .locals 2

    .line 1
    new-instance v0, Lyd/b;

    .line 2
    .line 3
    iget-object v1, p0, Lzd/d;->j:Lyd/j;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lyd/b;-><init>(Lyd/b;Lyd/j;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final w(Ljava/util/Set;)Lzd/d;
    .locals 1

    .line 1
    new-instance v0, Lyd/b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lyd/b;-><init>(Lyd/b;Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final x(Lyd/j;)Lzd/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lyd/b;->x:Lzd/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lzd/d;->x(Lyd/j;)Lzd/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final y(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "[anySetter]"

    .line 2
    .line 3
    iget-object v1, p0, Lzd/d;->e:[Lxd/c;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p0, p0, Lzd/d;->d:[Lxd/c;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    :try_start_0
    array-length v2, p0

    .line 14
    :goto_0
    if-ge v1, v2, :cond_2

    .line 15
    .line 16
    aget-object v3, p0, v1

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->p()V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :catch_0
    move-exception p3

    .line 25
    goto :goto_2

    .line 26
    :catch_1
    move-exception p2

    .line 27
    goto :goto_4

    .line 28
    :cond_1
    invoke-virtual {v3, p1, p2, p3}, Lxd/c;->i(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return-void

    .line 35
    :goto_2
    new-instance v2, Lod/i;

    .line 36
    .line 37
    const-string v3, "Infinite recursion (StackOverflowError)"

    .line 38
    .line 39
    invoke-direct {v2, p2, v3, p3}, Lod/i;-><init>(Ljava/io/Closeable;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    array-length p2, p0

    .line 43
    if-ne v1, p2, :cond_3

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_3
    aget-object p0, p0, v1

    .line 47
    .line 48
    iget-object p0, p0, Lxd/c;->c:Ljd/e;

    .line 49
    .line 50
    iget-object v0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 51
    .line 52
    :goto_3
    new-instance p0, Lod/i$a;

    .line 53
    .line 54
    invoke-direct {p0, p1, v0}, Lod/i$a;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, p0}, Lod/i;->d(Lod/i$a;)V

    .line 58
    .line 59
    .line 60
    throw v2

    .line 61
    :goto_4
    array-length v2, p0

    .line 62
    if-ne v1, v2, :cond_4

    .line 63
    .line 64
    goto :goto_5

    .line 65
    :cond_4
    aget-object p0, p0, v1

    .line 66
    .line 67
    iget-object p0, p0, Lxd/c;->c:Ljd/e;

    .line 68
    .line 69
    iget-object v0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 70
    .line 71
    :goto_5
    invoke-static {p3, p2, p1, v0}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/4 p0, 0x0

    .line 75
    throw p0
.end method
