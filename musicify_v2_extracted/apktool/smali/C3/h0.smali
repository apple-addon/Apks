.class public final synthetic LC3/h0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LC3/h0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC3/h0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LC3/h0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, LC3/h0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC3/h0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 9
    .line 10
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 11
    .line 12
    if-eqz v1, :cond_4

    .line 13
    .line 14
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const-string v5, "adapter"

    .line 22
    .line 23
    if-eqz v3, :cond_3

    .line 24
    .line 25
    iget v3, v3, Lea/a;->n:I

    .line 26
    .line 27
    if-gt v2, v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 34
    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    iget v3, v3, Lea/a;->n:I

    .line 38
    .line 39
    if-lt v2, v3, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->E(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v4

    .line 55
    :cond_1
    :goto_0
    iget-object p0, p0, LC3/h0;->c:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, Ljava/util/ArrayList;

    .line 58
    .line 59
    new-instance v1, Ljava/util/ArrayList;

    .line 60
    .line 61
    const/16 v2, 0xa

    .line 62
    .line 63
    invoke-static {p0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 85
    .line 86
    new-instance v3, Lfa/d;

    .line 87
    .line 88
    invoke-direct {v3, v2}, Lfa/d;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    xor-int/lit8 v2, v2, 0x1

    .line 102
    .line 103
    iput-boolean v2, p0, Lcom/apple/android/music/player/e1;->h0:Z

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->updateHistory(Ljava/util/List;)V

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw v4

    .line 117
    :cond_4
    :goto_2
    return-void

    .line 118
    :pswitch_0
    iget-object v0, p0, LC3/h0;->b:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, LK3/q;

    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    sget v1, LC3/d0;->a:I

    .line 126
    .line 127
    iget-object v0, v0, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 128
    .line 129
    iget-object p0, p0, LC3/h0;->c:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast p0, LC4/f;

    .line 132
    .line 133
    iget-object v0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 134
    .line 135
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 136
    .line 137
    invoke-interface {v0, p0}, LJ3/a;->p(LC4/f;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :pswitch_1
    iget-object v0, p0, LC3/h0;->b:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v0, LC3/i0$a;

    .line 144
    .line 145
    iget-object p0, p0, LC3/h0;->c:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast p0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 148
    .line 149
    monitor-enter v0

    .line 150
    :try_start_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    if-eqz p0, :cond_5

    .line 155
    .line 156
    iget-object p0, v0, LC3/i0$a;->b:Landroid/os/PowerManager$WakeLock;

    .line 157
    .line 158
    if-eqz p0, :cond_5

    .line 159
    .line 160
    invoke-virtual {p0}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :catchall_0
    move-exception p0

    .line 165
    goto :goto_4

    .line 166
    :cond_5
    :goto_3
    monitor-exit v0

    .line 167
    return-void

    .line 168
    :goto_4
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 169
    throw p0

    .line 170
    nop

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
