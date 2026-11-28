.class public final synthetic LJ4/Y2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/a3;

.field public final synthetic b:I

.field public final synthetic c:LK4/B$b;

.field public final synthetic d:LJ4/a3$g;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(LJ4/a3;ILK4/B$b;LJ4/a3$g;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/Y2;->a:LJ4/a3;

    .line 5
    .line 6
    iput p2, p0, LJ4/Y2;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LJ4/Y2;->c:LK4/B$b;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/Y2;->d:LJ4/a3$g;

    .line 11
    .line 12
    iput-boolean p5, p0, LJ4/Y2;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/Y2;->a:LJ4/a3;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/a3;->f:LJ4/G2;

    .line 4
    .line 5
    invoke-virtual {v1}, LJ4/G2;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_1

    .line 12
    .line 13
    :cond_0
    iget-object v2, v0, LJ4/a3;->l:LK4/A;

    .line 14
    .line 15
    iget-object v2, v2, LK4/A;->a:LK4/A$f;

    .line 16
    .line 17
    iget-object v2, v2, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/media/session/MediaSession;->isActive()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget v3, p0, LJ4/Y2;->b:I

    .line 24
    .line 25
    iget-object v4, p0, LJ4/Y2;->c:LK4/B$b;

    .line 26
    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    const-string p0, "Ignore incoming player command before initialization. command="

    .line 30
    .line 31
    const-string v0, ", pid="

    .line 32
    .line 33
    invoke-static {v3, p0, v0}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-object v0, v4, LK4/B$b;->a:LK4/B$c;

    .line 38
    .line 39
    iget v0, v0, LK4/B$d;->b:I

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    invoke-virtual {v0, v4}, LJ4/a3;->K(LK4/B$b;)LJ4/q2$e;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iget-object v0, v0, LJ4/a3;->e:LJ4/k;

    .line 57
    .line 58
    invoke-virtual {v0, v2, v3}, LJ4/k;->l(LJ4/q2$e;I)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    const/4 v4, 0x1

    .line 63
    if-nez v0, :cond_2

    .line 64
    .line 65
    if-ne v3, v4, :cond_3

    .line 66
    .line 67
    iget-object p0, v1, LJ4/G2;->t:LJ4/n4;

    .line 68
    .line 69
    invoke-virtual {p0}, LJ4/n4;->getPlayWhenReady()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-nez p0, :cond_3

    .line 74
    .line 75
    const-string p0, "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground."

    .line 76
    .line 77
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    invoke-virtual {v1, v2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 82
    .line 83
    .line 84
    iget-object v0, v1, LJ4/G2;->e:LJ4/q2$b;

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, LJ4/Y2;->d:LJ4/a3$g;

    .line 90
    .line 91
    :try_start_0
    invoke-interface {v0, v2}, LJ4/a3$g;->f(LJ4/q2$e;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :catch_0
    move-exception v0

    .line 96
    new-instance v5, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    const-string v6, "Exception in "

    .line 99
    .line 100
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    invoke-static {v5, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 111
    .line 112
    .line 113
    :goto_0
    iget-boolean p0, p0, LJ4/Y2;->e:Z

    .line 114
    .line 115
    if-eqz p0, :cond_3

    .line 116
    .line 117
    new-instance p0, Landroid/util/SparseBooleanArray;

    .line 118
    .line 119
    invoke-direct {p0}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v3, v4}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 123
    .line 124
    .line 125
    new-instance v0, Lz3/F$a;

    .line 126
    .line 127
    new-instance v3, Lz3/q;

    .line 128
    .line 129
    invoke-direct {v3, p0}, Lz3/q;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 130
    .line 131
    .line 132
    invoke-direct {v0, v3}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1, v2, v0}, LJ4/G2;->w(LJ4/q2$e;Lz3/F$a;)V

    .line 136
    .line 137
    .line 138
    :cond_3
    :goto_1
    return-void
.end method
