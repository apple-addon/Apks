.class public final LK4/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LK4/g$j;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/IBinder;

.field public final synthetic d:LK4/g$i;


# direct methods
.method public constructor <init>(LK4/g$i;LK4/g$j;Ljava/lang/String;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/q;->d:LK4/g$i;

    .line 5
    .line 6
    iput-object p2, p0, LK4/q;->a:LK4/g$j;

    .line 7
    .line 8
    iput-object p3, p0, LK4/q;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LK4/q;->c:Landroid/os/IBinder;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, LK4/q;->a:LK4/g$j;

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
    iget-object v1, p0, LK4/q;->d:LK4/g$i;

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
    iget-object v2, p0, LK4/q;->b:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const-string p0, "removeSubscription for callback that isn\'t registered id="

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
    iget-object p0, p0, LK4/q;->c:Landroid/os/IBinder;

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x1

    .line 42
    const/4 v6, 0x0

    .line 43
    if-nez p0, :cond_2

    .line 44
    .line 45
    :try_start_0
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    if-eqz p0, :cond_1

    .line 50
    .line 51
    move v4, v5

    .line 52
    :cond_1
    :goto_0
    iput-object v0, v1, LK4/g;->f:LK4/g$c;

    .line 53
    .line 54
    invoke-virtual {v1, v2}, LK4/g;->i(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iput-object v6, v1, LK4/g;->f:LK4/g$c;

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :catchall_0
    move-exception p0

    .line 61
    goto :goto_3

    .line 62
    :cond_2
    :try_start_1
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    check-cast v7, Ljava/util/List;

    .line 67
    .line 68
    if-eqz v7, :cond_1

    .line 69
    .line 70
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    :cond_3
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-eqz v9, :cond_4

    .line 79
    .line 80
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    check-cast v9, Lw2/b;

    .line 85
    .line 86
    iget-object v9, v9, Lw2/b;->a:Ljava/lang/Object;

    .line 87
    .line 88
    if-ne p0, v9, :cond_3

    .line 89
    .line 90
    invoke-interface {v8}, Ljava/util/Iterator;->remove()V

    .line 91
    .line 92
    .line 93
    move v4, v5

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    if-eqz p0, :cond_1

    .line 100
    .line 101
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :goto_2
    if-nez v4, :cond_5

    .line 106
    .line 107
    new-instance p0, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    const-string v0, "removeSubscription called for "

    .line 110
    .line 111
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v0, " which is not subscribed"

    .line 118
    .line 119
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    :cond_5
    return-void

    .line 130
    :goto_3
    iput-object v0, v1, LK4/g;->f:LK4/g$c;

    .line 131
    .line 132
    invoke-virtual {v1, v2}, LK4/g;->i(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    iput-object v6, v1, LK4/g;->f:LK4/g$c;

    .line 136
    .line 137
    throw p0
.end method
