.class public final synthetic Lde/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lke/l;


# instance fields
.field public final synthetic a:Lde/d;


# direct methods
.method public synthetic constructor <init>(Lde/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lde/S;->a:Lde/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lke/k;)V
    .locals 3

    .line 1
    check-cast p1, Lde/h$c;

    .line 2
    .line 3
    iget-object p0, p0, Lde/S;->a:Lde/d;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Lke/k;->d()Lcom/google/android/gms/common/api/Status;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget v0, p1, Lcom/google/android/gms/common/api/Status;->a:I

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const-string v1, "Error fetching queue item ids, statusCode="

    .line 17
    .line 18
    const-string v2, ", statusMessage="

    .line 19
    .line 20
    invoke-static {v0, v1, v2}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object p1, p1, Lcom/google/android/gms/common/api/Status;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/4 v0, 0x0

    .line 34
    new-array v0, v0, [Ljava/lang/Object;

    .line 35
    .line 36
    iget-object v1, p0, Lde/d;->a:Lge/b;

    .line 37
    .line 38
    invoke-virtual {v1, p1, v0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    const/4 p1, 0x0

    .line 42
    iput-object p1, p0, Lde/d;->m:Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 43
    .line 44
    iget-object p1, p0, Lde/d;->h:Ljava/util/ArrayDeque;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    iget-object p1, p0, Lde/d;->j:Lcom/google/android/gms/internal/cast/s0;

    .line 53
    .line 54
    iget-object p0, p0, Lde/d;->k:Lde/O;

    .line 55
    .line 56
    invoke-virtual {p1, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 57
    .line 58
    .line 59
    const-wide/16 v0, 0x1f4

    .line 60
    .line 61
    invoke-virtual {p1, p0, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void
.end method
