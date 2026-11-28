.class public final LRe/n2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/I1;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRe/n2;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/n2;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/n2;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lie/t;Lie/w;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRe/n2;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRe/n2;->b:Ljava/lang/Object;

    iput-object p2, p0, LRe/n2;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LRe/n2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRe/n2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lie/t;

    .line 9
    .line 10
    iget-object p0, p0, LRe/n2;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lie/w;

    .line 13
    .line 14
    iget p0, p0, Lie/w;->a:I

    .line 15
    .line 16
    monitor-enter v0

    .line 17
    :try_start_0
    iget-object v1, v0, Lie/t;->e:Landroid/util/SparseArray;

    .line 18
    .line 19
    invoke-virtual {v1, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lie/w;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    iget-object v2, v0, Lie/t;->e:Landroid/util/SparseArray;

    .line 28
    .line 29
    invoke-virtual {v2, p0}, Landroid/util/SparseArray;->remove(I)V

    .line 30
    .line 31
    .line 32
    const-string p0, "Timed out waiting for response"

    .line 33
    .line 34
    new-instance v2, Lie/x;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-direct {v2, p0, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lie/w;->c(Lie/x;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Lie/t;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    :cond_0
    monitor-exit v0

    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    goto :goto_1

    .line 50
    :goto_0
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
    iget-object v0, p0, LRe/n2;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 56
    .line 57
    monitor-enter v0

    .line 58
    :try_start_2
    iget-object v1, p0, LRe/n2;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 61
    .line 62
    iget-object v2, p0, LRe/n2;->c:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, LRe/I1;

    .line 65
    .line 66
    iget-object v2, v2, LRe/u1;->a:LRe/R0;

    .line 67
    .line 68
    iget-object v3, v2, LRe/R0;->g:LRe/j;

    .line 69
    .line 70
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2}, LRe/b0;->p()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    sget-object v4, LRe/I;->b0:LRe/S;

    .line 79
    .line 80
    invoke-virtual {v3, v2, v4}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 89
    .line 90
    .line 91
    :try_start_3
    iget-object p0, p0, LRe/n2;->b:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 96
    .line 97
    .line 98
    monitor-exit v0

    .line 99
    return-void

    .line 100
    :catchall_1
    move-exception p0

    .line 101
    goto :goto_2

    .line 102
    :catchall_2
    move-exception v1

    .line 103
    iget-object p0, p0, LRe/n2;->b:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast p0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 108
    .line 109
    .line 110
    throw v1

    .line 111
    :goto_2
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 112
    throw p0

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
