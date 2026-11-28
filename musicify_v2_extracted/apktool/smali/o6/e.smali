.class public final Lo6/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;

.field public final b:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;

.field public final c:Landroid/os/Handler;

.field public final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;"
        }
    .end annotation
.end field

.field public e:Ljava/lang/Integer;

.field public f:Z

.field public final g:Lo6/c;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;Landroidx/recyclerview/widget/m$e;Landroid/os/Handler;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo6/e;->a:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;

    .line 5
    .line 6
    iput-object p2, p0, Lo6/e;->b:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;

    .line 7
    .line 8
    iput-object p4, p0, Lo6/e;->c:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 16
    .line 17
    new-instance p1, Lo6/d;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Lo6/d;-><init>(Lo6/e;)V

    .line 20
    .line 21
    .line 22
    new-instance p2, Lo6/a;

    .line 23
    .line 24
    invoke-direct {p2, p0}, Lo6/a;-><init>(Lo6/e;)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Landroidx/recyclerview/widget/c$a;->a:Ljava/lang/Object;

    .line 28
    .line 29
    monitor-enter v0

    .line 30
    :try_start_0
    sget-object v1, Landroidx/recyclerview/widget/c$a;->b:Ljava/util/concurrent/ExecutorService;

    .line 31
    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    invoke-static {v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sput-object v1, Landroidx/recyclerview/widget/c$a;->b:Ljava/util/concurrent/ExecutorService;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    goto :goto_2

    .line 44
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    sget-object v0, Landroidx/recyclerview/widget/c$a;->b:Ljava/util/concurrent/ExecutorService;

    .line 46
    .line 47
    new-instance v1, Landroidx/recyclerview/widget/c;

    .line 48
    .line 49
    invoke-direct {v1, p2, v0, p3}, Landroidx/recyclerview/widget/c;-><init>(Lo6/a;Ljava/util/concurrent/Executor;Landroidx/recyclerview/widget/m$e;)V

    .line 50
    .line 51
    .line 52
    new-instance p2, Lo6/c;

    .line 53
    .line 54
    invoke-direct {p2, p1, v1}, Landroidx/paging/a;-><init>(Lo6/d;Landroidx/recyclerview/widget/c;)V

    .line 55
    .line 56
    .line 57
    sget-object p1, Lcom/airbnb/epoxy/r;->defaultModelBuildingHandler:Landroid/os/Handler;

    .line 58
    .line 59
    invoke-virtual {p4, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-nez p1, :cond_1

    .line 64
    .line 65
    :try_start_1
    const-class p1, Landroidx/paging/a;

    .line 66
    .line 67
    const-string p3, "mMainThreadExecutor"

    .line 68
    .line 69
    invoke-virtual {p1, p3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const/4 p3, 0x1

    .line 74
    invoke-virtual {p1, p3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 75
    .line 76
    .line 77
    new-instance p3, Lo6/b;

    .line 78
    .line 79
    invoke-direct {p3, p0}, Lo6/b;-><init>(Lo6/e;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, p2, p3}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catchall_1
    move-exception p0

    .line 87
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 88
    .line 89
    const-string p2, "Failed to hijack update handler in AsyncPagedListDiffer.You can only build models on the main thread"

    .line 90
    .line 91
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    throw p1

    .line 95
    :cond_1
    :goto_1
    iput-object p2, p0, Lo6/e;->g:Lo6/c;

    .line 96
    .line 97
    return-void

    .line 98
    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 99
    throw p0
.end method

.method public static final a(Lo6/e;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo6/e;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, Lo6/e;->c:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    const-string v0, "The notify executor for your PagedList must use the same thread as the model building handler set in PagedListEpoxyController.modelBuildingHandler"

    .line 25
    .line 26
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    :goto_0
    return-void
.end method
