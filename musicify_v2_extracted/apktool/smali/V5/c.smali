.class public final LV5/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV5/b;


# instance fields
.field public final a:Landroidx/work/impl/utils/m;

.field public final b:LNj/C;

.field public final c:Landroid/os/Handler;

.field public final d:LV5/c$a;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/ExecutorService;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LV5/c;->c:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v0, LV5/c$a;

    .line 16
    .line 17
    invoke-direct {v0, p0}, LV5/c$a;-><init>(LV5/c;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LV5/c;->d:LV5/c$a;

    .line 21
    .line 22
    new-instance v0, Landroidx/work/impl/utils/m;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Landroidx/work/impl/utils/m;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LV5/c;->a:Landroidx/work/impl/utils/m;

    .line 28
    .line 29
    invoke-static {v0}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, LV5/c;->b:LNj/C;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final a()LNj/C;
    .locals 0

    .line 1
    iget-object p0, p0, LV5/c;->b:LNj/C;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Landroidx/work/impl/utils/m;
    .locals 0

    .line 1
    iget-object p0, p0, LV5/c;->a:Landroidx/work/impl/utils/m;

    .line 2
    .line 3
    return-object p0
.end method
