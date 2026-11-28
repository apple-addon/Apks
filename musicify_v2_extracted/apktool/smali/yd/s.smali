.class public final Lyd/s;
.super Lzd/d;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final x:LBd/n;


# direct methods
.method public constructor <init>(Lyd/s;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyd/s;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p1, p2}, Lzd/d;-><init>(Lzd/d;Ljava/util/Set;)V

    .line 6
    iget-object p1, p1, Lyd/s;->x:LBd/n;

    iput-object p1, p0, Lyd/s;->x:LBd/n;

    return-void
.end method

.method public constructor <init>(Lyd/s;Lyd/j;)V
    .locals 1

    .line 7
    iget-object v0, p1, Lzd/d;->g:Ljava/lang/Object;

    invoke-direct {p0, p1, p2, v0}, Lzd/d;-><init>(Lzd/d;Lyd/j;Ljava/lang/Object;)V

    .line 8
    iget-object p1, p1, Lyd/s;->x:LBd/n;

    iput-object p1, p0, Lyd/s;->x:LBd/n;

    return-void
.end method

.method public constructor <init>(Lyd/s;Lyd/j;Ljava/lang/Object;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lzd/d;-><init>(Lzd/d;Lyd/j;Ljava/lang/Object;)V

    .line 4
    iget-object p1, p1, Lyd/s;->x:LBd/n;

    iput-object p1, p0, Lyd/s;->x:LBd/n;

    return-void
.end method

.method public constructor <init>(Lzd/d;LBd/n;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lzd/d;-><init>(Lzd/d;LBd/n;)V

    .line 2
    iput-object p2, p0, Lyd/s;->x:LBd/n;

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lzd/d;->j:Lyd/j;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, p1, p2, p3, v0}, Lzd/d;->p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lzd/d;->t(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-virtual {p0, p3}, Lzd/d;->u(Lod/w;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    throw p0
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lod/v;->FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS:Lod/v;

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
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p3}, Lod/w;->o()LAd/n;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object p2, LAd/n;->d:LAd/m;

    .line 22
    .line 23
    invoke-virtual {p1, v1, p0, p2}, LAd/n;->b(LAd/c;Ljava/lang/reflect/Type;LAd/m;)Lod/g;

    .line 24
    .line 25
    .line 26
    :goto_0
    const-string p0, "Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`"

    .line 27
    .line 28
    invoke-virtual {p3, p0}, Lod/w;->u(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    throw v1

    .line 32
    :cond_1
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lzd/d;->j:Lyd/j;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0, p1, p2, p3, p4}, Lzd/d;->o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    iget-object p4, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 44
    .line 45
    if-nez p4, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0, p1, p2, p3}, Lzd/d;->t(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    invoke-virtual {p0, p3}, Lzd/d;->u(Lod/w;)V

    .line 52
    .line 53
    .line 54
    throw v1
.end method

.method public final h(LBd/n;)Lod/l;
    .locals 1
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
    new-instance v0, Lyd/s;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lyd/s;-><init>(Lzd/d;LBd/n;)V

    .line 4
    .line 5
    .line 6
    return-object v0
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
    const-string v0, "UnwrappingBeanSerializer for "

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
    new-instance v0, Lyd/s;

    .line 2
    .line 3
    iget-object v1, p0, Lzd/d;->j:Lyd/j;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lyd/s;-><init>(Lyd/s;Lyd/j;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final w(Ljava/util/Set;)Lzd/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Lzd/d;"
        }
    .end annotation

    .line 1
    new-instance v0, Lyd/s;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lyd/s;-><init>(Lyd/s;Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final x(Lyd/j;)Lzd/d;
    .locals 1

    .line 1
    new-instance v0, Lyd/s;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lyd/s;-><init>(Lyd/s;Lyd/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
