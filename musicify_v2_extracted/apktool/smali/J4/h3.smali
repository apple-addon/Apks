.class public final synthetic LJ4/h3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/a3$d;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(LJ4/a3$d;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/h3;->a:LJ4/a3$d;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/h3;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/h3;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/h3;->d:Ljava/util/ArrayList;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, LJ4/h3;->a:LJ4/a3$d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/h3;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, p0, LJ4/h3;->c:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ne v1, v3, :cond_3

    .line 19
    .line 20
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    iget-object v4, p0, LJ4/h3;->d:Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-ge v3, v5, :cond_2

    .line 33
    .line 34
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    check-cast v4, LZf/q;

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    :try_start_0
    invoke-static {v4}, LZf/m;->i1(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catch_0
    move-exception v4

    .line 51
    const-string v6, "Failed to get bitmap"

    .line 52
    .line 53
    invoke-static {v6, v4}, LC3/x;->c(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    move-object v4, v5

    .line 57
    :goto_1
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    check-cast v6, Lz3/w;

    .line 62
    .line 63
    invoke-static {v6, v4}, LJ4/t;->i(Lz3/w;Landroid/graphics/Bitmap;)LK4/y;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const/4 v6, -0x1

    .line 68
    if-ne v3, v6, :cond_1

    .line 69
    .line 70
    const-wide/16 v6, -0x1

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_1
    int-to-long v6, v3

    .line 74
    :goto_2
    new-instance v8, LK4/A$g;

    .line 75
    .line 76
    invoke-direct {v8, v5, v4, v6, v7}, LK4/A$g;-><init>(Landroid/media/session/MediaSession$QueueItem;LK4/y;J)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    add-int/lit8 v3, v3, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    iget-object p0, v0, LJ4/a3$d;->e:LJ4/a3;

    .line 86
    .line 87
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 88
    .line 89
    invoke-static {p0, v1}, LJ4/a3;->B(LK4/A;Ljava/util/ArrayList;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    return-void
.end method
