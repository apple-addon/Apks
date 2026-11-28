.class public final synthetic LJ4/S2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/a3;

.field public final synthetic b:LJ4/r4;

.field public final synthetic c:I

.field public final synthetic d:LK4/B$b;

.field public final synthetic e:LJ4/a3$g;


# direct methods
.method public synthetic constructor <init>(LJ4/a3;LJ4/r4;ILK4/B$b;LJ4/a3$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/S2;->a:LJ4/a3;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/S2;->b:LJ4/r4;

    .line 7
    .line 8
    iput p3, p0, LJ4/S2;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LJ4/S2;->d:LK4/B$b;

    .line 11
    .line 12
    iput-object p5, p0, LJ4/S2;->e:LJ4/a3$g;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/S2;->e:LJ4/a3$g;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/S2;->a:LJ4/a3;

    .line 4
    .line 5
    iget-object v2, v1, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    invoke-virtual {v2}, LJ4/G2;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v2, v1, LJ4/a3;->l:LK4/A;

    .line 15
    .line 16
    iget-object v2, v2, LK4/A;->a:LK4/A$f;

    .line 17
    .line 18
    iget-object v2, v2, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 19
    .line 20
    invoke-virtual {v2}, Landroid/media/session/MediaSession;->isActive()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    iget-object v3, p0, LJ4/S2;->b:LJ4/r4;

    .line 25
    .line 26
    iget v4, p0, LJ4/S2;->c:I

    .line 27
    .line 28
    iget-object p0, p0, LJ4/S2;->d:LK4/B$b;

    .line 29
    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v1, "Ignore incoming session command before initialization. command="

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    if-nez v3, :cond_1

    .line 40
    .line 41
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v1, v3, LJ4/r4;->b:Ljava/lang/String;

    .line 47
    .line 48
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v1, ", pid="

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, LK4/B$b;->a:LK4/B$c;

    .line 57
    .line 58
    iget p0, p0, LK4/B$d;->b:I

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_2
    invoke-virtual {v1, p0}, LJ4/a3;->K(LK4/B$b;)LJ4/q2$e;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    iget-object v1, v1, LJ4/a3;->e:LJ4/k;

    .line 76
    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    invoke-virtual {v1, p0, v3}, LJ4/k;->n(LJ4/q2$e;LJ4/r4;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_4

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    invoke-virtual {v1, p0, v4}, LJ4/k;->m(LJ4/q2$e;I)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_4

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    :try_start_0
    invoke-interface {v0, p0}, LJ4/a3$g;->f(LJ4/q2$e;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :catch_0
    move-exception v0

    .line 98
    new-instance v1, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v2, "Exception in "

    .line 101
    .line 102
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-static {p0, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    :goto_1
    return-void
.end method
