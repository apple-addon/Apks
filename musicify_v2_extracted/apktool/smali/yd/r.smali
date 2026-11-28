.class public final Lyd/r;
.super Lxd/c;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final V:LBd/n;


# direct methods
.method public constructor <init>(Lxd/c;LBd/n;)V
    .locals 1

    .line 3
    iget-object v0, p1, Lxd/c;->c:Ljd/e;

    invoke-direct {p0, p1, v0}, Lxd/c;-><init>(Lxd/c;Ljd/e;)V

    .line 4
    iput-object p2, p0, Lyd/r;->V:LBd/n;

    return-void
.end method

.method public constructor <init>(Lyd/r;LBd/n$a;Ljd/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3}, Lxd/c;-><init>(Lxd/c;Ljd/e;)V

    .line 2
    iput-object p2, p0, Lyd/r;->V:LBd/n;

    return-void
.end method


# virtual methods
.method public final d(Lyd/l;Ljava/lang/Class;Lod/w;)Lod/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyd/l;",
            "Ljava/lang/Class<",
            "*>;",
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
    iget-object p1, p0, Lxd/c;->g:Lod/g;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p3, p2, p1}, Lod/d;->a(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p3, p1, p0}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p3, p2, p0}, Lod/w;->m(Ljava/lang/Class;Lod/c;)Lod/l;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-virtual {p1}, Lod/l;->e()Z

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    iget-object v0, p0, Lyd/r;->V:LBd/n;

    .line 23
    .line 24
    if-eqz p3, :cond_1

    .line 25
    .line 26
    instance-of p3, p1, Lyd/s;

    .line 27
    .line 28
    if-eqz p3, :cond_1

    .line 29
    .line 30
    move-object p3, p1

    .line 31
    check-cast p3, Lyd/s;

    .line 32
    .line 33
    new-instance v1, LBd/n$a;

    .line 34
    .line 35
    iget-object p3, p3, Lyd/s;->x:LBd/n;

    .line 36
    .line 37
    invoke-direct {v1, v0, p3}, LBd/n$a;-><init>(LBd/n;LBd/n;)V

    .line 38
    .line 39
    .line 40
    move-object v0, v1

    .line 41
    :cond_1
    invoke-virtual {p1, v0}, Lod/l;->h(LBd/n;)Lod/l;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object p3, p0, Lxd/c;->H:Lyd/l;

    .line 46
    .line 47
    invoke-virtual {p3, p2, p1}, Lyd/l;->b(Ljava/lang/Class;Lod/l;)Lyd/l;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    iput-object p2, p0, Lxd/c;->H:Lyd/l;

    .line 52
    .line 53
    return-object p1
.end method

.method public final g(Lod/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Lod/l;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lyd/r;->V:LBd/n;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    instance-of v0, p1, Lyd/s;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    move-object v0, p1

    .line 16
    check-cast v0, Lyd/s;

    .line 17
    .line 18
    new-instance v2, LBd/n$a;

    .line 19
    .line 20
    iget-object v0, v0, Lyd/s;->x:LBd/n;

    .line 21
    .line 22
    invoke-direct {v2, v1, v0}, LBd/n$a;-><init>(LBd/n;LBd/n;)V

    .line 23
    .line 24
    .line 25
    move-object v1, v2

    .line 26
    :cond_0
    invoke-virtual {p1, v1}, Lod/l;->h(LBd/n;)Lod/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :cond_1
    invoke-super {p0, p1}, Lxd/c;->g(Lod/l;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final h(LBd/n;)Lxd/c;
    .locals 3

    .line 1
    iget-object v0, p0, Lxd/c;->c:Ljd/e;

    .line 2
    .line 3
    iget-object v0, v0, Ljd/e;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, LBd/n;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LBd/n$a;

    .line 10
    .line 11
    iget-object v2, p0, Lyd/r;->V:LBd/n;

    .line 12
    .line 13
    invoke-direct {v1, p1, v2}, LBd/n$a;-><init>(LBd/n;LBd/n;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Ljd/e;

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljd/e;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lyd/r;

    .line 22
    .line 23
    invoke-direct {v0, p0, v1, p1}, Lyd/r;-><init>(Lyd/r;LBd/n$a;Ljd/e;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final j(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    if-nez v0, :cond_1

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_1
    iget-object v1, p0, Lxd/c;->l:Lod/l;

    .line 21
    .line 22
    if-nez v1, :cond_3

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lxd/c;->H:Lyd/l;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Lyd/l;->c(Ljava/lang/Class;)Lod/l;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, v2, v1, p3}, Lyd/r;->d(Lyd/l;Ljava/lang/Class;Lod/w;)Lod/l;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object v1, v3

    .line 42
    :cond_3
    :goto_1
    iget-object v2, p0, Lxd/c;->M:Ljava/lang/Object;

    .line 43
    .line 44
    if-eqz v2, :cond_5

    .line 45
    .line 46
    sget-object v3, Lxd/c;->U:Lhd/p$a;

    .line 47
    .line 48
    if-ne v3, v2, :cond_4

    .line 49
    .line 50
    invoke-virtual {v1, v0, p3}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_5

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_4
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    :goto_2
    return-void

    .line 64
    :cond_5
    if-ne v0, p1, :cond_6

    .line 65
    .line 66
    invoke-virtual {p0, p3, v1}, Lxd/c;->e(Lod/w;Lod/l;)V

    .line 67
    .line 68
    .line 69
    :cond_6
    invoke-virtual {v1}, Lod/l;->e()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_7

    .line 74
    .line 75
    iget-object p1, p0, Lxd/c;->c:Ljd/e;

    .line 76
    .line 77
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->o(Ljd/e;)V

    .line 78
    .line 79
    .line 80
    :cond_7
    iget-object p0, p0, Lxd/c;->y:Lvd/d;

    .line 81
    .line 82
    if-nez p0, :cond_8

    .line 83
    .line 84
    invoke-virtual {v1, v0, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_8
    invoke-virtual {v1, v0, p2, p3, p0}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method
