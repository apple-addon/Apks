.class public abstract Lzd/K;
.super Lzd/U;
.source "MusicApp"

# interfaces
.implements Lxd/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Ljava/util/Collection<",
        "*>;>",
        "Lzd/U<",
        "TT;>;",
        "Lxd/h;"
    }
.end annotation


# instance fields
.field public final c:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, p1}, Lzd/U;-><init>(ILjava/lang/Class;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lzd/K;->c:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(Lzd/K;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzd/K<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Lzd/U;-><init>(Lzd/U;)V

    .line 4
    iput-object p2, p0, Lzd/K;->c:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 5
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
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    iget-object v1, p1, Lod/w;->a:Lod/u;

    .line 5
    .line 6
    invoke-virtual {v1}, Lqd/f;->c()Lod/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {p2}, Lod/c;->a()Lud/g;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Lod/a;->c(Lde/f;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1, v2, v1}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v1, v0

    .line 28
    :goto_0
    iget-object v2, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 29
    .line 30
    invoke-static {p1, p2, v2}, Lzd/U;->k(Lod/w;Lod/c;Ljava/lang/Class;)Lhd/i$d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    sget-object v3, Lhd/i$a;->WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lhd/i$a;

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Lhd/i$d;->b(Lhd/i$a;)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move-object v2, v0

    .line 44
    :goto_1
    invoke-static {p1, p2, v1}, Lzd/U;->j(Lod/w;Lod/c;Lod/l;)Lod/l;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-class v3, Ljava/lang/String;

    .line 49
    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p1, v3, p2}, Lod/w;->m(Ljava/lang/Class;Lod/c;)Lod/l;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    :cond_2
    invoke-static {v1}, LBd/g;->m(Lod/l;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_4

    .line 61
    .line 62
    iget-object p1, p0, Lzd/K;->c:Ljava/lang/Boolean;

    .line 63
    .line 64
    if-ne v2, p1, :cond_3

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_3
    invoke-virtual {p0, p2, v2}, Lzd/K;->o(Lod/c;Ljava/lang/Boolean;)Lod/l;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_4
    new-instance p0, Lzd/j;

    .line 73
    .line 74
    invoke-virtual {p1}, Lod/w;->o()LAd/n;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    sget-object p2, LAd/n;->d:LAd/m;

    .line 79
    .line 80
    invoke-virtual {p1, v0, v3, p2}, LAd/n;->b(LAd/c;Ljava/lang/reflect/Type;LAd/m;)Lod/g;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const/4 p2, 0x1

    .line 85
    invoke-direct {p0, p1, p2, v0, v1}, Lzd/j;-><init>(Lod/g;ZLvd/d;Lod/l;)V

    .line 86
    .line 87
    .line 88
    return-object p0
.end method

.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/util/Collection;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public abstract o(Lod/c;Ljava/lang/Boolean;)Lod/l;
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
