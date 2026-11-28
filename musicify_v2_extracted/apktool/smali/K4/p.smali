.class public final LK4/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LK4/g$j;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/IBinder;

.field public final synthetic d:Landroid/os/Bundle;

.field public final synthetic e:LK4/g$i;


# direct methods
.method public constructor <init>(LK4/g$i;LK4/g$j;Ljava/lang/String;Landroid/os/IBinder;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/p;->e:LK4/g$i;

    .line 5
    .line 6
    iput-object p2, p0, LK4/p;->a:LK4/g$j;

    .line 7
    .line 8
    iput-object p3, p0, LK4/p;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LK4/p;->c:Landroid/os/IBinder;

    .line 11
    .line 12
    iput-object p5, p0, LK4/p;->d:Landroid/os/Bundle;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, LK4/p;->a:LK4/g$j;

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
    iget-object v1, p0, LK4/p;->e:LK4/g$i;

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
    iget-object v2, p0, LK4/p;->b:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const-string p0, "addSubscription for callback that isn\'t registered id="

    .line 26
    .line 27
    invoke-static {p0, v2}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object v1, v1, LK4/g$i;->a:LK4/g;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget-object v3, v0, LK4/g$c;->f:Ljava/util/HashMap;

    .line 37
    .line 38
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, Ljava/util/List;

    .line 43
    .line 44
    if-nez v4, :cond_1

    .line 45
    .line 46
    new-instance v4, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    iget-object v7, p0, LK4/p;->c:Landroid/os/IBinder;

    .line 60
    .line 61
    iget-object v8, p0, LK4/p;->d:Landroid/os/Bundle;

    .line 62
    .line 63
    if-eqz v6, :cond_3

    .line 64
    .line 65
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    check-cast v6, Lw2/b;

    .line 70
    .line 71
    iget-object v9, v6, Lw2/b;->a:Ljava/lang/Object;

    .line 72
    .line 73
    if-ne v7, v9, :cond_2

    .line 74
    .line 75
    iget-object v6, v6, Lw2/b;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v6, Landroid/os/Bundle;

    .line 78
    .line 79
    invoke-static {v8, v6}, LEi/k0;->e(Landroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-eqz v6, :cond_2

    .line 84
    .line 85
    return-void

    .line 86
    :cond_3
    new-instance p0, Lw2/b;

    .line 87
    .line 88
    invoke-direct {p0, v7, v8}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {v4, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    const/4 p0, 0x0

    .line 98
    invoke-virtual {v1, v2, v0, v8, p0}, LK4/g;->j(Ljava/lang/String;LK4/g$c;Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 99
    .line 100
    .line 101
    iput-object v0, v1, LK4/g;->f:LK4/g$c;

    .line 102
    .line 103
    invoke-virtual {v1, v2, v8}, LK4/g;->h(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 104
    .line 105
    .line 106
    iput-object p0, v1, LK4/g;->f:LK4/g$c;

    .line 107
    .line 108
    return-void
.end method
