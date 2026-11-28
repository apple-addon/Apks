.class public final Lde/O;
.super Ljava/util/TimerTask;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lde/d;


# direct methods
.method public constructor <init>(Lde/d;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lde/O;->a:Lde/d;

    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object p0, p0, Lde/O;->a:Lde/d;

    .line 2
    .line 3
    iget-object v0, p0, Lde/d;->h:Ljava/util/ArrayDeque;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v1, p0, Lde/d;->l:Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 13
    .line 14
    if-nez v1, :cond_2

    .line 15
    .line 16
    iget-wide v1, p0, Lde/d;->b:J

    .line 17
    .line 18
    const-wide/16 v3, 0x0

    .line 19
    .line 20
    cmp-long v1, v1, v3

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-static {v0}, Lge/a;->e(Ljava/util/Collection;)[I

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lde/d;->c:Lde/h;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const-string v3, "Must be called from the main thread."

    .line 34
    .line 35
    invoke-static {v3}, Lne/m;->d(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Lde/h;->B()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_1

    .line 43
    .line 44
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    new-instance v3, Lde/q;

    .line 50
    .line 51
    invoke-direct {v3, v2, v1}, Lde/q;-><init>(Lde/h;[I)V

    .line 52
    .line 53
    .line 54
    invoke-static {v3}, Lde/h;->D(Lde/D;)V

    .line 55
    .line 56
    .line 57
    move-object v1, v3

    .line 58
    :goto_0
    iput-object v1, p0, Lde/d;->l:Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 59
    .line 60
    new-instance v2, Lde/Q;

    .line 61
    .line 62
    invoke-direct {v2, p0}, Lde/Q;-><init>(Lde/d;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->h(Lke/l;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 69
    .line 70
    .line 71
    :cond_2
    :goto_1
    return-void
.end method
