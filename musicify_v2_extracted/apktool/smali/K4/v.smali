.class public final LK4/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LK4/g$j;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:Ld/b;

.field public final synthetic e:LK4/g$i;


# direct methods
.method public constructor <init>(LK4/g$i;LK4/g$j;Ljava/lang/String;Landroid/os/Bundle;Ld/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/v;->e:LK4/g$i;

    .line 5
    .line 6
    iput-object p2, p0, LK4/v;->a:LK4/g$j;

    .line 7
    .line 8
    iput-object p3, p0, LK4/v;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LK4/v;->c:Landroid/os/Bundle;

    .line 11
    .line 12
    iput-object p5, p0, LK4/v;->d:Ld/b;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LK4/v;->a:LK4/g$j;

    .line 2
    .line 3
    iget-object v0, v0, LK4/g$j;->a:Landroid/os/Messenger;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LK4/v;->e:LK4/g$i;

    .line 10
    .line 11
    iget-object v2, v1, LK4/g$i;->a:LK4/g;

    .line 12
    .line 13
    iget-object v2, v2, LK4/g;->e:LF/a;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LK4/g$c;

    .line 20
    .line 21
    iget-object v2, p0, LK4/v;->c:Landroid/os/Bundle;

    .line 22
    .line 23
    iget-object v3, p0, LK4/v;->b:Ljava/lang/String;

    .line 24
    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    new-instance p0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v0, "sendCustomAction for callback that isn\'t registered action="

    .line 30
    .line 31
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, ", extras="

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    iget-object v1, v1, LK4/g$i;->a:LK4/g;

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    new-instance v4, LK4/j;

    .line 59
    .line 60
    iget-object p0, p0, LK4/v;->d:Ld/b;

    .line 61
    .line 62
    invoke-direct {v4, v3, p0}, LK4/j;-><init>(Ljava/lang/Object;Ld/b;)V

    .line 63
    .line 64
    .line 65
    iput-object v0, v1, LK4/g;->f:LK4/g$c;

    .line 66
    .line 67
    if-nez v2, :cond_1

    .line 68
    .line 69
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    move-object p0, v2

    .line 73
    :goto_0
    invoke-virtual {v1, v3, p0, v4}, LK4/g;->b(Ljava/lang/String;Landroid/os/Bundle;LK4/j;)V

    .line 74
    .line 75
    .line 76
    const/4 p0, 0x0

    .line 77
    iput-object p0, v1, LK4/g;->f:LK4/g$c;

    .line 78
    .line 79
    invoke-virtual {v4}, LK4/g$g;->b()Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_2

    .line 84
    .line 85
    return-void

    .line 86
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 87
    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const-string v1, "onCustomAction must call detach() or sendResult() or sendError() before returning for action="

    .line 91
    .line 92
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v1, " extras="

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p0
.end method
