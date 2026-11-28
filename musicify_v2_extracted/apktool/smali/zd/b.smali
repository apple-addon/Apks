.class public abstract Lzd/b;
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
.field public final c:Lod/g;

.field public final d:Lod/c;

.field public final e:Z

.field public final f:Ljava/lang/Boolean;

.field public final g:Lvd/d;

.field public final h:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public j:Lyd/l;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Lod/g;ZLvd/d;Lod/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lod/g;",
            "Z",
            "Lvd/d;",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, p1}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 2
    iput-object p2, p0, Lzd/b;->c:Lod/g;

    if-nez p3, :cond_0

    if-eqz p2, :cond_1

    .line 3
    iget-object p1, p2, Lod/g;->b:Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Class;->getModifiers()I

    move-result p1

    invoke-static {p1}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    const/4 v0, 0x1

    .line 4
    :cond_1
    iput-boolean v0, p0, Lzd/b;->e:Z

    .line 5
    iput-object p4, p0, Lzd/b;->g:Lvd/d;

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lzd/b;->d:Lod/c;

    .line 7
    iput-object p5, p0, Lzd/b;->h:Lod/l;

    .line 8
    sget-object p2, Lyd/l$b;->a:Lyd/l$b;

    iput-object p2, p0, Lzd/b;->j:Lyd/l;

    .line 9
    iput-object p1, p0, Lzd/b;->f:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(Lzd/b;Lod/c;Lvd/d;Lod/l;Ljava/lang/Boolean;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzd/b<",
            "*>;",
            "Lod/c;",
            "Lvd/d;",
            "Lod/l<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 10
    iget-object v0, p1, Lzd/U;->a:Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 11
    iget-object v0, p1, Lzd/b;->c:Lod/g;

    iput-object v0, p0, Lzd/b;->c:Lod/g;

    .line 12
    iget-boolean p1, p1, Lzd/b;->e:Z

    iput-boolean p1, p0, Lzd/b;->e:Z

    .line 13
    iput-object p3, p0, Lzd/b;->g:Lvd/d;

    .line 14
    iput-object p2, p0, Lzd/b;->d:Lod/c;

    .line 15
    iput-object p4, p0, Lzd/b;->h:Lod/l;

    .line 16
    sget-object p1, Lyd/l$b;->a:Lyd/l$b;

    iput-object p1, p0, Lzd/b;->j:Lyd/l;

    .line 17
    iput-object p5, p0, Lzd/b;->f:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 7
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
    iget-object v0, p0, Lzd/b;->g:Lvd/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Lvd/d;->a(Lod/c;)Lvd/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v1, v0

    .line 11
    :goto_0
    const/4 v2, 0x0

    .line 12
    if-eqz p2, :cond_1

    .line 13
    .line 14
    iget-object v3, p1, Lod/w;->a:Lod/u;

    .line 15
    .line 16
    invoke-virtual {v3}, Lqd/f;->c()Lod/a;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-interface {p2}, Lod/c;->a()Lud/g;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-eqz v4, :cond_1

    .line 25
    .line 26
    invoke-virtual {v3, v4}, Lod/a;->c(Lde/f;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1, v4, v3}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object v3, v2

    .line 38
    :goto_1
    iget-object v4, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 39
    .line 40
    invoke-static {p1, p2, v4}, Lzd/U;->k(Lod/w;Lod/c;Ljava/lang/Class;)Lhd/i$d;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    sget-object v2, Lhd/i$a;->WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lhd/i$a;

    .line 47
    .line 48
    invoke-virtual {v4, v2}, Lhd/i$d;->b(Lhd/i$a;)Ljava/lang/Boolean;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    :cond_2
    iget-object v4, p0, Lzd/b;->h:Lod/l;

    .line 53
    .line 54
    if-nez v3, :cond_3

    .line 55
    .line 56
    move-object v3, v4

    .line 57
    :cond_3
    invoke-static {p1, p2, v3}, Lzd/U;->j(Lod/w;Lod/c;Lod/l;)Lod/l;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    if-nez v3, :cond_4

    .line 62
    .line 63
    iget-object v5, p0, Lzd/b;->c:Lod/g;

    .line 64
    .line 65
    if-eqz v5, :cond_4

    .line 66
    .line 67
    iget-boolean v6, p0, Lzd/b;->e:Z

    .line 68
    .line 69
    if-eqz v6, :cond_4

    .line 70
    .line 71
    invoke-virtual {v5}, Lod/g;->y1()Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    if-nez v6, :cond_4

    .line 76
    .line 77
    invoke-virtual {p1, v5, p2}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    :cond_4
    if-ne v3, v4, :cond_6

    .line 82
    .line 83
    iget-object p1, p0, Lzd/b;->d:Lod/c;

    .line 84
    .line 85
    if-ne p2, p1, :cond_6

    .line 86
    .line 87
    if-ne v0, v1, :cond_6

    .line 88
    .line 89
    iget-object p1, p0, Lzd/b;->f:Ljava/lang/Boolean;

    .line 90
    .line 91
    if-eq p1, v2, :cond_5

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    return-object p0

    .line 95
    :cond_6
    :goto_2
    invoke-virtual {p0, p2, v1, v3, v2}, Lzd/b;->r(Lod/c;Lvd/d;Lod/l;Ljava/lang/Boolean;)Lzd/b;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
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
    invoke-virtual {p0, p1, p2, p3}, Lzd/b;->q(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p4, p2, v0}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final p(Lyd/l;Lod/g;Lod/w;)Lod/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyd/l;",
            "Lod/g;",
            "Lod/w;",
            ")",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/b;->d:Lod/c;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, v0}, Lyd/l;->a(Lod/g;Lod/w;Lod/c;)Lyd/l$d;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object p3, p2, Lyd/l$d;->b:Lyd/l;

    .line 8
    .line 9
    if-eq p1, p3, :cond_0

    .line 10
    .line 11
    iput-object p3, p0, Lzd/b;->j:Lyd/l;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p2, Lyd/l$d;->a:Lod/l;

    .line 14
    .line 15
    return-object p0
.end method

.method public abstract q(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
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

.method public abstract r(Lod/c;Lvd/d;Lod/l;Ljava/lang/Boolean;)Lzd/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/c;",
            "Lvd/d;",
            "Lod/l<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")",
            "Lzd/b<",
            "TT;>;"
        }
    .end annotation
.end method
