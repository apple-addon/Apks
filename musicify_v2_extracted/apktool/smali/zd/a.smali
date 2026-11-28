.class public abstract Lzd/a;
.super Lxd/g;
.source "MusicApp"

# interfaces
.implements Lxd/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lxd/g<",
        "TT;>;",
        "Lxd/h;"
    }
.end annotation


# instance fields
.field public final c:Lod/c;

.field public final d:Ljava/lang/Boolean;


# direct methods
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
    invoke-direct {p0, p1}, Lzd/U;-><init>(Ljava/lang/Class;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lzd/a;->c:Lod/c;

    .line 3
    iput-object p1, p0, Lzd/a;->d:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(Lzd/a;Lod/c;Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzd/a<",
            "*>;",
            "Lod/c;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 4
    iget-object p1, p1, Lzd/U;->a:Ljava/lang/Class;

    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, v0, p1}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 6
    iput-object p2, p0, Lzd/a;->c:Lod/c;

    .line 7
    iput-object p3, p0, Lzd/a;->d:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public a(Lod/w;Lod/c;)Lod/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Lod/c;",
            ")",
            "Lod/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {p1, p2, v0}, Lzd/U;->k(Lod/w;Lod/c;Ljava/lang/Class;)Lhd/i$d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    sget-object v0, Lhd/i$a;->WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lhd/i$a;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lhd/i$d;->b(Lhd/i$a;)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lzd/a;->d:Ljava/lang/Boolean;

    .line 18
    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, p2, p1}, Lzd/a;->q(Lod/c;Ljava/lang/Boolean;)Lod/l;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    :cond_0
    return-object p0
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/fasterxml/jackson/core/f;",
            "Lod/w;",
            "Lvd/d;",
            ")V"
        }
    .end annotation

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
    sget-object v0, Lcom/fasterxml/jackson/core/k;->START_ARRAY:Lcom/fasterxml/jackson/core/k;

    .line 5
    .line 6
    invoke-virtual {p4, p1, v0}, Lvd/d;->d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p4, p2, v0}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, p1, p2, p3}, Lzd/a;->r(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p4, p2, v0}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final p(Lod/w;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lzd/a;->d:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lod/v;->WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lod/v;

    .line 6
    .line 7
    iget-object p1, p1, Lod/w;->a:Lod/u;

    .line 8
    .line 9
    invoke-virtual {p1, p0}, Lod/u;->j(Lod/v;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public abstract q(Lod/c;Ljava/lang/Boolean;)Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/c;",
            "Ljava/lang/Boolean;",
            ")",
            "Lod/l<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract r(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/fasterxml/jackson/core/f;",
            "Lod/w;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
