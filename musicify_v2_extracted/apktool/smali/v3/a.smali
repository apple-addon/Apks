.class public abstract Lv3/a;
.super Lv3/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv3/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<D:",
        "Ljava/lang/Object;",
        ">",
        "Lv3/b<",
        "TD;>;"
    }
.end annotation


# instance fields
.field public g:Ljava/util/concurrent/Executor;

.field public volatile h:Lv3/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lv3/a<",
            "TD;>.a;"
        }
    .end annotation
.end field

.field public volatile i:Lv3/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lv3/a<",
            "TD;>.a;"
        }
    .end annotation
.end field


# virtual methods
.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lv3/a;->i:Lv3/a$a;

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, Lv3/a;->h:Lv3/a$a;

    .line 6
    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, Lv3/a;->h:Lv3/a$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lv3/a;->g:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    sget-object v0, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    .line 19
    .line 20
    iput-object v0, p0, Lv3/a;->g:Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lv3/a;->h:Lv3/a$a;

    .line 23
    .line 24
    iget-object p0, p0, Lv3/a;->g:Ljava/util/concurrent/Executor;

    .line 25
    .line 26
    iget-object v1, v0, Lv3/c;->b:Lv3/c$e;

    .line 27
    .line 28
    sget-object v2, Lv3/c$e;->PENDING:Lv3/c$e;

    .line 29
    .line 30
    if-eq v1, v2, :cond_3

    .line 31
    .line 32
    sget-object p0, Lv3/c$d;->a:[I

    .line 33
    .line 34
    iget-object v0, v0, Lv3/c;->b:Lv3/c$e;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    aget p0, p0, v0

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    if-eq p0, v0, :cond_2

    .line 44
    .line 45
    const/4 v0, 0x2

    .line 46
    if-eq p0, v0, :cond_1

    .line 47
    .line 48
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v0, "We should never reach this state"

    .line 51
    .line 52
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v0, "Cannot execute task: the task has already been executed (a task can be executed only once)"

    .line 59
    .line 60
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string v0, "Cannot execute task: the task is already running."

    .line 67
    .line 68
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_3
    sget-object v1, Lv3/c$e;->RUNNING:Lv3/c$e;

    .line 73
    .line 74
    iput-object v1, v0, Lv3/c;->b:Lv3/c$e;

    .line 75
    .line 76
    iget-object v0, v0, Lv3/c;->a:Lv3/c$b;

    .line 77
    .line 78
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 79
    .line 80
    .line 81
    :cond_4
    return-void
.end method
