.class public final Lee/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lde/b;

.field public c:Landroid/net/Uri;

.field public d:Lee/d;

.field public e:Lee/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, Lde/b;

    const/4 v1, -0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lde/b;-><init>(III)V

    invoke-direct {p0, p1, v0}, Lee/b;-><init>(Landroid/content/Context;Lde/b;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lde/b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lee/b;->a:Landroid/content/Context;

    iput-object p2, p0, Lee/b;->b:Lde/b;

    invoke-virtual {p0}, Lee/b;->b()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/net/Uri;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lee/b;->b()V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object v0, p0, Lee/b;->c:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_3

    .line 14
    .line 15
    invoke-virtual {p0}, Lee/b;->b()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lee/b;->c:Landroid/net/Uri;

    .line 19
    .line 20
    iget-object p1, p0, Lee/b;->b:Lde/b;

    .line 21
    .line 22
    iget v0, p1, Lde/b;->b:I

    .line 23
    .line 24
    iget-object v1, p0, Lee/b;->a:Landroid/content/Context;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget p1, p1, Lde/b;->c:I

    .line 29
    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    new-instance v2, Lee/d;

    .line 34
    .line 35
    invoke-direct {v2, v1, v0, p1, p0}, Lee/d;-><init>(Landroid/content/Context;IILee/b;)V

    .line 36
    .line 37
    .line 38
    iput-object v2, p0, Lee/b;->d:Lee/d;

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    :goto_0
    new-instance p1, Lee/d;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-direct {p1, v1, v0, v0, p0}, Lee/d;-><init>(Landroid/content/Context;IILee/b;)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lee/b;->d:Lee/d;

    .line 48
    .line 49
    :goto_1
    iget-object p1, p0, Lee/b;->d:Lee/d;

    .line 50
    .line 51
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, Lee/b;->c:Landroid/net/Uri;

    .line 55
    .line 56
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sget-object v0, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    .line 60
    .line 61
    filled-new-array {p0}, [Landroid/net/Uri;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p1, v0, p0}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 66
    .line 67
    .line 68
    :cond_3
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lee/b;->d:Lee/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-virtual {v0, v2}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, Lee/b;->d:Lee/d;

    .line 11
    .line 12
    :cond_0
    iput-object v1, p0, Lee/b;->c:Landroid/net/Uri;

    .line 13
    .line 14
    return-void
.end method
