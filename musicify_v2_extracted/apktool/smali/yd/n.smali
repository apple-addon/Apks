.class public final Lyd/n;
.super Lzd/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/a<",
        "[",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lpd/a;
.end annotation


# static fields
.field public static final f:Lyd/n;


# instance fields
.field public final e:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LAd/n;->c:LAd/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-class v0, Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0}, LAd/n;->i(Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lyd/n;

    .line 12
    .line 13
    invoke-direct {v0}, Lyd/n;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lyd/n;->f:Lyd/n;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, [Ljava/lang/String;

    invoke-direct {p0, v0}, Lzd/a;-><init>(Ljava/lang/Class;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lyd/n;->e:Lod/l;

    return-void
.end method

.method public constructor <init>(Lyd/n;Lod/c;Lod/l;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyd/n;",
            "Lod/c;",
            "Lod/l<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2, p4}, Lzd/a;-><init>(Lzd/a;Lod/c;Ljava/lang/Boolean;)V

    .line 4
    iput-object p3, p0, Lyd/n;->e:Lod/l;

    return-void
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 4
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
    sget-object v2, Lhd/i$a;->WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lhd/i$a;

    .line 29
    .line 30
    const-class v3, [Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {p1, p2, v3}, Lzd/U;->k(Lod/w;Lod/c;Ljava/lang/Class;)Lhd/i$d;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    invoke-virtual {v3, v2}, Lhd/i$d;->b(Lhd/i$a;)Ljava/lang/Boolean;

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
    iget-object v3, p0, Lyd/n;->e:Lod/l;

    .line 45
    .line 46
    if-nez v1, :cond_2

    .line 47
    .line 48
    move-object v1, v3

    .line 49
    :cond_2
    invoke-static {p1, p2, v1}, Lzd/U;->j(Lod/w;Lod/c;Lod/l;)Lod/l;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-nez v1, :cond_3

    .line 54
    .line 55
    const-class v1, Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p1, v1, p2}, Lod/w;->m(Ljava/lang/Class;Lod/c;)Lod/l;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    :cond_3
    invoke-static {v1}, LBd/g;->m(Lod/l;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    move-object v0, v1

    .line 69
    :goto_2
    if-ne v0, v3, :cond_5

    .line 70
    .line 71
    iget-object p1, p0, Lzd/a;->d:Ljava/lang/Boolean;

    .line 72
    .line 73
    if-ne v2, p1, :cond_5

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_5
    new-instance p1, Lyd/n;

    .line 77
    .line 78
    invoke-direct {p1, p0, p2, v0, v2}, Lyd/n;-><init>(Lyd/n;Lod/c;Lod/l;Ljava/lang/Boolean;)V

    .line 79
    .line 80
    .line 81
    return-object p1
.end method

.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/String;

    .line 2
    .line 3
    array-length p0, p1

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, [Ljava/lang/String;

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    const/4 v1, 0x1

    .line 5
    if-ne v0, v1, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lzd/a;->d:Ljava/lang/Boolean;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lod/v;->WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lod/v;

    .line 12
    .line 13
    iget-object v2, p3, Lod/w;->a:Lod/u;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Lod/u;->j(Lod/v;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    :cond_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 22
    .line 23
    if-ne v0, v1, :cond_2

    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lyd/n;->s([Ljava/lang/String;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->e0()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1, p2, p3}, Lyd/n;->s([Ljava/lang/String;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->l()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final o(Lvd/d;)Lxd/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvd/d;",
            ")",
            "Lxd/g<",
            "*>;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public final q(Lod/c;Ljava/lang/Boolean;)Lod/l;
    .locals 2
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

    .line 1
    new-instance v0, Lyd/n;

    .line 2
    .line 3
    iget-object v1, p0, Lyd/n;->e:Lod/l;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1, p2}, Lyd/n;-><init>(Lyd/n;Lod/c;Lod/l;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final bridge synthetic r(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, [Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lyd/n;->s([Ljava/lang/String;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s([Ljava/lang/String;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    goto :goto_4

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    iget-object p0, p0, Lyd/n;->e:Lod/l;

    .line 7
    .line 8
    if-eqz p0, :cond_2

    .line 9
    .line 10
    array-length v0, p1

    .line 11
    :goto_0
    if-ge v1, v0, :cond_4

    .line 12
    .line 13
    aget-object v2, p1, v1

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p3, p2}, Lod/w;->h(Lcom/fasterxml/jackson/core/f;)V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {p0, v2, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 22
    .line 23
    .line 24
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    :goto_2
    if-ge v1, v0, :cond_4

    .line 28
    .line 29
    aget-object p0, p1, v1

    .line 30
    .line 31
    if-nez p0, :cond_3

    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->p()V

    .line 34
    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_3
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->o0(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_4
    :goto_4
    return-void
.end method
