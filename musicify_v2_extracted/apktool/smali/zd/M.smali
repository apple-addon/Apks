.class public final Lzd/M;
.super Lzd/U;
.source "MusicApp"

# interfaces
.implements Lxd/h;
.implements Lxd/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/U<",
        "Ljava/lang/Object;",
        ">;",
        "Lxd/h;",
        "Lxd/l;"
    }
.end annotation


# instance fields
.field public final c:LBd/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LBd/h<",
            "Ljava/lang/Object;",
            "*>;"
        }
    .end annotation
.end field

.field public final d:Lod/g;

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
.method public constructor <init>(LBd/h;Lod/g;Lod/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LBd/h<",
            "Ljava/lang/Object;",
            "*>;",
            "Lod/g;",
            "Lod/l<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, Lzd/U;-><init>(Lod/g;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lzd/M;->c:LBd/h;

    .line 5
    .line 6
    iput-object p2, p0, Lzd/M;->d:Lod/g;

    .line 7
    .line 8
    iput-object p3, p0, Lzd/M;->e:Lod/l;

    .line 9
    .line 10
    return-void
.end method

.method public static o(Ljava/lang/Object;Lod/w;)Lod/l;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object v0, p1, Lod/w;->h:Lyd/m;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lyd/m;->a(Ljava/lang/Class;)Lod/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p1, Lod/w;->c:Lge/A;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Lge/A;->a(Ljava/lang/Class;)Lod/l;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    iget-object v1, p1, Lod/w;->a:Lod/u;

    .line 22
    .line 23
    invoke-virtual {v1, p0}, Lqd/f;->b(Ljava/lang/Class;)Lod/g;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lge/A;->b(Lod/g;)Lod/l;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1, p0}, Lod/w;->d(Ljava/lang/Class;)Lod/l;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Lod/w;->p(Ljava/lang/Class;)Lod/l;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_0
    return-object v0

    .line 45
    :cond_1
    return-object v1

    .line 46
    :cond_2
    return-object v0
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 6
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
    iget-object v0, p0, Lzd/M;->c:LBd/h;

    .line 2
    .line 3
    iget-object v1, p0, Lzd/M;->e:Lod/l;

    .line 4
    .line 5
    iget-object v2, p0, Lzd/M;->d:Lod/g;

    .line 6
    .line 7
    if-nez v1, :cond_2

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lod/w;->o()LAd/n;

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, LBd/h;->a()Lod/g;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v3, v2

    .line 20
    :goto_0
    invoke-virtual {v3}, Lod/g;->y1()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-nez v4, :cond_1

    .line 25
    .line 26
    iget-object v4, p1, Lod/w;->h:Lyd/m;

    .line 27
    .line 28
    invoke-virtual {v4, v3}, Lyd/m;->b(Lod/g;)Lod/l;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    if-nez v4, :cond_3

    .line 33
    .line 34
    iget-object v4, p1, Lod/w;->c:Lge/A;

    .line 35
    .line 36
    invoke-virtual {v4, v3}, Lge/A;->b(Lod/g;)Lod/l;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-nez v4, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1, v3}, Lod/w;->e(Lod/g;)Lod/l;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    if-nez v4, :cond_3

    .line 47
    .line 48
    iget-object v4, v3, Lod/g;->b:Ljava/lang/Class;

    .line 49
    .line 50
    invoke-virtual {p1, v4}, Lod/w;->p(Ljava/lang/Class;)Lod/l;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move-object v4, v1

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move-object v4, v1

    .line 58
    move-object v3, v2

    .line 59
    :cond_3
    :goto_1
    instance-of v5, v4, Lxd/h;

    .line 60
    .line 61
    if-eqz v5, :cond_4

    .line 62
    .line 63
    invoke-virtual {p1, v4, p2}, Lod/w;->r(Lod/l;Lod/c;)Lod/l;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    :cond_4
    if-ne v4, v1, :cond_5

    .line 68
    .line 69
    if-ne v3, v2, :cond_5

    .line 70
    .line 71
    return-object p0

    .line 72
    :cond_5
    const-class p1, Lzd/M;

    .line 73
    .line 74
    const-string p2, "withDelegate"

    .line 75
    .line 76
    invoke-static {p1, p0, p2}, LBd/g;->r(Ljava/lang/Class;Lzd/U;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    new-instance p0, Lzd/M;

    .line 80
    .line 81
    invoke-direct {p0, v0, v3, v4}, Lzd/M;-><init>(LBd/h;Lod/g;Lod/l;)V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method

.method public final b(Lod/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lzd/M;->e:Lod/l;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    instance-of v0, p0, Lxd/l;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lxd/l;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Lxd/l;->b(Lod/w;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lzd/M;->c:LBd/h;

    .line 2
    .line 3
    invoke-interface {p1}, LBd/h;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    iget-object p0, p0, Lzd/M;->e:Lod/l;

    .line 12
    .line 13
    if-nez p0, :cond_1

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_1
    invoke-virtual {p0, p1, p2}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lzd/M;->c:LBd/h;

    .line 2
    .line 3
    invoke-interface {p1}, LBd/h;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p3, p2}, Lod/w;->h(Lcom/fasterxml/jackson/core/f;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lzd/M;->e:Lod/l;

    .line 14
    .line 15
    if-nez p0, :cond_1

    .line 16
    .line 17
    invoke-static {p1, p3}, Lzd/M;->o(Ljava/lang/Object;Lod/w;)Lod/l;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 22
    .line 23
    .line 24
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
    iget-object v0, p0, Lzd/M;->c:LBd/h;

    .line 2
    .line 3
    invoke-interface {v0}, LBd/h;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lzd/M;->e:Lod/l;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    invoke-static {p1, p3}, Lzd/M;->o(Ljava/lang/Object;Lod/w;)Lod/l;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :cond_0
    invoke-virtual {p0, v0, p2, p3, p4}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
