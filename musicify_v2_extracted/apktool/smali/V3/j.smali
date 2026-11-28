.class public final LV3/j;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV3/j$c;,
        LV3/j$b;,
        LV3/j$d;,
        LV3/j$a;,
        LV3/j$e;,
        LV3/j$f;,
        LV3/j$g;
    }
.end annotation


# static fields
.field public static final d:LV3/j$b;

.field public static final e:LV3/j$b;

.field public static final f:LV3/j$b;


# instance fields
.field public final a:LW3/a;

.field public b:LV3/j$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV3/j$c<",
            "+",
            "LV3/j$d;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/io/IOException;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LV3/j$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, LV3/j$b;-><init>(IJ)V

    .line 10
    .line 11
    .line 12
    sput-object v0, LV3/j;->d:LV3/j$b;

    .line 13
    .line 14
    new-instance v0, LV3/j$b;

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    invoke-direct {v0, v1, v2, v3}, LV3/j$b;-><init>(IJ)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LV3/j;->e:LV3/j$b;

    .line 21
    .line 22
    new-instance v0, LV3/j$b;

    .line 23
    .line 24
    const/4 v1, 0x3

    .line 25
    invoke-direct {v0, v1, v2, v3}, LV3/j$b;-><init>(IJ)V

    .line 26
    .line 27
    .line 28
    sput-object v0, LV3/j;->f:LV3/j$b;

    .line 29
    .line 30
    return-void
.end method

.method public constructor <init>(LW3/a;)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LV3/j;->a:LW3/a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "ExoPlayer:Loader:"

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 2
    sget v0, LC3/d0;->a:I

    .line 3
    new-instance v0, LC3/Z;

    invoke-direct {v0, p1}, LC3/Z;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    .line 4
    new-instance v0, LHd/b;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LHd/b;-><init>(I)V

    .line 5
    new-instance v1, LW3/a;

    invoke-direct {v1, p1, v0}, LW3/a;-><init>(Ljava/util/concurrent/ExecutorService;LHd/b;)V

    .line 6
    invoke-direct {p0, v1}, LV3/j;-><init>(LW3/a;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, LV3/j;->b:LV3/j$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, LV3/j$c;->a(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LV3/j;->b:LV3/j$c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final c(LV3/j$e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LV3/j;->b:LV3/j$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, LV3/j$c;->a(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object p0, p0, LV3/j;->a:LW3/a;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    new-instance v0, LV3/j$f;

    .line 14
    .line 15
    invoke-direct {v0, p1}, LV3/j$f;-><init>(LV3/j$e;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object p0, p0, LW3/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final d(LV3/j$d;LV3/j$a;I)V
    .locals 8

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LV3/j;->c:Ljava/io/IOException;

    .line 10
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v6

    .line 15
    new-instance v0, LV3/j$c;

    .line 16
    .line 17
    move-object v1, p0

    .line 18
    move-object v3, p1

    .line 19
    move-object v4, p2

    .line 20
    move v5, p3

    .line 21
    invoke-direct/range {v0 .. v7}, LV3/j$c;-><init>(LV3/j;Landroid/os/Looper;LV3/j$d;LV3/j$a;IJ)V

    .line 22
    .line 23
    .line 24
    iget-object p0, v1, LV3/j;->b:LV3/j$c;

    .line 25
    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    :goto_0
    invoke-static {p0}, LF3/m;->y(Z)V

    .line 32
    .line 33
    .line 34
    iput-object v0, v1, LV3/j;->b:LV3/j$c;

    .line 35
    .line 36
    invoke-virtual {v0}, LV3/j$c;->b()V

    .line 37
    .line 38
    .line 39
    return-void
.end method
