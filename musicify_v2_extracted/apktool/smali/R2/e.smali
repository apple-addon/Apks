.class public final synthetic LR2/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LR2/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LR2/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LR2/e;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LR2/e;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LR2/e;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR2/e;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lqg/i;

    .line 9
    .line 10
    new-instance v1, Lqg/h;

    .line 11
    .line 12
    iget-object v2, p0, LR2/e;->d:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lqg/j$a;

    .line 15
    .line 16
    iget-object p0, p0, LR2/e;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Ljava/lang/Runnable;

    .line 19
    .line 20
    invoke-direct {v1, p0, v2}, Lqg/h;-><init>(Ljava/lang/Runnable;Lqg/j$a;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, v0, Lqg/i;->a:Ljava/util/concurrent/ExecutorService;

    .line 24
    .line 25
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    iget-object v0, p0, LR2/e;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Landroidx/emoji2/text/EmojiCompatInitializer$b;

    .line 32
    .line 33
    iget-object v1, p0, LR2/e;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Landroidx/emoji2/text/c$h;

    .line 36
    .line 37
    iget-object p0, p0, LR2/e;->d:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    :try_start_0
    iget-object v0, v0, Landroidx/emoji2/text/EmojiCompatInitializer$b;->a:Landroid/content/Context;

    .line 45
    .line 46
    invoke-static {v0}, Landroidx/emoji2/text/a;->a(Landroid/content/Context;)Landroidx/emoji2/text/e;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    iget-object v2, v0, Landroidx/emoji2/text/c$c;->a:Landroidx/emoji2/text/c$g;

    .line 53
    .line 54
    check-cast v2, Landroidx/emoji2/text/e$b;

    .line 55
    .line 56
    iget-object v3, v2, Landroidx/emoji2/text/e$b;->d:Ljava/lang/Object;

    .line 57
    .line 58
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    :try_start_1
    iput-object p0, v2, Landroidx/emoji2/text/e$b;->f:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 60
    .line 61
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 62
    :try_start_2
    iget-object v0, v0, Landroidx/emoji2/text/c$c;->a:Landroidx/emoji2/text/c$g;

    .line 63
    .line 64
    new-instance v2, Landroidx/emoji2/text/d;

    .line 65
    .line 66
    invoke-direct {v2, v1, p0}, Landroidx/emoji2/text/d;-><init>(Landroidx/emoji2/text/c$h;Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v0, v2}, Landroidx/emoji2/text/c$g;->a(Landroidx/emoji2/text/c$h;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    goto :goto_0

    .line 75
    :catchall_1
    move-exception v0

    .line 76
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 77
    :try_start_4
    throw v0

    .line 78
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 79
    .line 80
    const-string v2, "EmojiCompat font provider not available on this device."

    .line 81
    .line 82
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 86
    :goto_0
    invoke-virtual {v1, v0}, Landroidx/emoji2/text/c$h;->a(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    .line 90
    .line 91
    .line 92
    :goto_1
    return-void

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
