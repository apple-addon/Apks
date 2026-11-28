.class public final synthetic LJ4/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/m0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/m0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LJ4/m0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/m0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lxg/o;

    .line 9
    .line 10
    iget-object v0, p0, Lxg/o;->g:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    iget-object v1, p0, Lxg/o;->g:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->isMarked()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lxg/o;->g:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    iget-object v3, p0, Lxg/o;->g:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 31
    .line 32
    invoke-virtual {v3, v1, v2}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->set(Ljava/lang/Object;Z)V

    .line 33
    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const/4 v1, 0x0

    .line 40
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    iget-object v0, p0, Lxg/o;->a:Lxg/h;

    .line 44
    .line 45
    iget-object p0, p0, Lxg/o;->c:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, p0, v1}, Lxg/h;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void

    .line 51
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    throw p0

    .line 53
    :pswitch_0
    iget-object p0, p0, LJ4/m0;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    const-string v2, "adapter"

    .line 61
    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 65
    .line 66
    if-eqz v3, :cond_2

    .line 67
    .line 68
    iget v3, v3, Lea/a;->n:I

    .line 69
    .line 70
    add-int/lit8 v3, v3, 0x1

    .line 71
    .line 72
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->H0(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw v1

    .line 80
    :cond_3
    :goto_2
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 85
    .line 86
    if-eqz v3, :cond_4

    .line 87
    .line 88
    iget v2, v3, Lea/a;->n:I

    .line 89
    .line 90
    add-int/lit8 v2, v2, 0x1

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    invoke-virtual {v0, v2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw v1

    .line 101
    :cond_5
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 102
    .line 103
    if-eqz v0, :cond_6

    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_6

    .line 110
    .line 111
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 112
    .line 113
    :cond_6
    return-void

    .line 114
    :pswitch_1
    const/4 v0, 0x1

    .line 115
    iget-object p0, p0, LJ4/m0;->b:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p0, LR3/F;

    .line 118
    .line 119
    iput-boolean v0, p0, LR3/F;->n0:Z

    .line 120
    .line 121
    return-void

    .line 122
    :pswitch_2
    iget-object p0, p0, LJ4/m0;->b:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast p0, LJ4/B;

    .line 125
    .line 126
    invoke-virtual {p0}, LJ4/B;->release()V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    nop

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
