.class public final synthetic LJ4/l1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/o1;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Ljava/util/ArrayList;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LJ4/o1;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;Ljava/util/ArrayList;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/l1;->a:LJ4/o1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/l1;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/l1;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/l1;->d:Ljava/util/ArrayList;

    .line 11
    .line 12
    iput p5, p0, LJ4/l1;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/l1;->a:LJ4/o1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/l1;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, p0, LJ4/l1;->c:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ne v1, v3, :cond_2

    .line 19
    .line 20
    iget-boolean v1, v0, LJ4/o1;->k:Z

    .line 21
    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    iget-object v1, v0, LJ4/o1;->i:LK4/x;

    .line 25
    .line 26
    iget-object v1, v1, LK4/x;->a:LK4/x$c;

    .line 27
    .line 28
    iget-object v1, v1, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/media/session/MediaController;->getFlags()J

    .line 31
    .line 32
    .line 33
    move-result-wide v3

    .line 34
    const-wide/16 v5, 0x4

    .line 35
    .line 36
    and-long/2addr v3, v5

    .line 37
    const-wide/16 v5, 0x0

    .line 38
    .line 39
    cmp-long v1, v3, v5

    .line 40
    .line 41
    if-nez v1, :cond_0

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_0
    const/4 v1, 0x0

    .line 45
    :goto_0
    iget-object v3, p0, LJ4/l1;->d:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-ge v1, v4, :cond_2

    .line 52
    .line 53
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, LZf/q;

    .line 58
    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    :try_start_0
    invoke-static {v3}, LZf/m;->i1(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catch_0
    move-exception v3

    .line 69
    const-string v4, "Failed to get bitmap"

    .line 70
    .line 71
    invoke-static {v4, v3}, LC3/x;->c(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    const/4 v3, 0x0

    .line 75
    :goto_1
    iget-object v4, v0, LJ4/o1;->i:LK4/x;

    .line 76
    .line 77
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    check-cast v5, Lz3/w;

    .line 82
    .line 83
    invoke-static {v5, v3}, LJ4/t;->i(Lz3/w;Landroid/graphics/Bitmap;)LK4/y;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    iget v5, p0, LJ4/l1;->e:I

    .line 88
    .line 89
    add-int/2addr v5, v1

    .line 90
    invoke-virtual {v4, v3, v5}, LK4/x;->a(LK4/y;I)V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v1, v1, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    :goto_2
    return-void
.end method
