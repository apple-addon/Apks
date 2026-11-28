.class public abstract Lxd/n;
.super Lxd/c;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lxd/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final i(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3}, Lxd/n;->l(Lod/w;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lxd/c;->x:Lod/l;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-virtual {p0, p1, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->p()V

    .line 17
    .line 18
    .line 19
    return-void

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
    invoke-virtual {p0, v2, v1, p3}, Lxd/c;->d(Lyd/l;Ljava/lang/Class;Lod/w;)Lod/l;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    move-object v1, v3

    .line 42
    :cond_3
    :goto_0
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
    invoke-virtual {p0, p2, p3}, Lxd/c;->k(Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_4
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0, p2, p3}, Lxd/c;->k(Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_5
    if-ne v0, p1, :cond_6

    .line 71
    .line 72
    invoke-virtual {p0, p3, v1}, Lxd/c;->e(Lod/w;Lod/l;)V

    .line 73
    .line 74
    .line 75
    :cond_6
    iget-object p0, p0, Lxd/c;->y:Lvd/d;

    .line 76
    .line 77
    if-nez p0, :cond_7

    .line 78
    .line 79
    invoke-virtual {v1, v0, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_7
    invoke-virtual {v1, v0, p2, p3, p0}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final j(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3}, Lxd/n;->l(Lod/w;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lxd/c;->c:Ljd/e;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lxd/c;->x:Lod/l;

    .line 10
    .line 11
    if-eqz p1, :cond_4

    .line 12
    .line 13
    invoke-virtual {p2, v1}, Lcom/fasterxml/jackson/core/f;->o(Ljd/e;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lxd/c;->x:Lod/l;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-virtual {p0, p1, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v2, p0, Lxd/c;->l:Lod/l;

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, Lxd/c;->H:Lyd/l;

    .line 32
    .line 33
    invoke-virtual {v3, v2}, Lyd/l;->c(Ljava/lang/Class;)Lod/l;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    if-nez v4, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0, v3, v2, p3}, Lxd/c;->d(Lyd/l;Ljava/lang/Class;Lod/w;)Lod/l;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-object v2, v4

    .line 45
    :cond_2
    :goto_0
    iget-object v3, p0, Lxd/c;->M:Ljava/lang/Object;

    .line 46
    .line 47
    if-eqz v3, :cond_5

    .line 48
    .line 49
    sget-object v4, Lxd/c;->U:Lhd/p$a;

    .line 50
    .line 51
    if-ne v4, v3, :cond_3

    .line 52
    .line 53
    invoke-virtual {v2, v0, p3}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_5

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_5

    .line 65
    .line 66
    :cond_4
    :goto_1
    return-void

    .line 67
    :cond_5
    if-ne v0, p1, :cond_6

    .line 68
    .line 69
    invoke-virtual {p0, p3, v2}, Lxd/c;->e(Lod/w;Lod/l;)V

    .line 70
    .line 71
    .line 72
    :cond_6
    invoke-virtual {p2, v1}, Lcom/fasterxml/jackson/core/f;->o(Ljd/e;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, p0, Lxd/c;->y:Lvd/d;

    .line 76
    .line 77
    if-nez p0, :cond_7

    .line 78
    .line 79
    invoke-virtual {v2, v0, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_7
    invoke-virtual {v2, v0, p2, p3, p0}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public abstract l(Lod/w;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract m()Lxd/n;
.end method
