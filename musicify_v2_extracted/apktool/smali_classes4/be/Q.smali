.class public final Lbe/Q;
.super Lke/f;
.source "MusicApp"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "UseSparseArrays"
    }
.end annotation


# static fields
.field public static final H:Lge/b;

.field public static final I:Lke/a;


# instance fields
.field public A:Lbe/y;

.field public final B:Lcom/google/android/gms/cast/CastDevice;

.field public final C:Ljava/util/HashMap;

.field public final D:Ljava/util/HashMap;

.field public final E:Lce/W;

.field public final F:Ljava/util/List;

.field public G:I

.field public final l:Lbe/P;

.field public m:Lcom/google/android/gms/internal/cast/s0;

.field public n:Z

.field public o:Z

.field public p:LVe/l;

.field public q:LVe/l;

.field public final r:Ljava/util/concurrent/atomic/AtomicLong;

.field public final s:Ljava/lang/Object;

.field public final t:Ljava/lang/Object;

.field public u:Lbe/d;

.field public v:Ljava/lang/String;

.field public w:D

.field public x:Z

.field public y:I

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "CastClient"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lbe/Q;->H:Lge/b;

    .line 10
    .line 11
    new-instance v0, Lbe/B;

    .line 12
    .line 13
    invoke-direct {v0}, Lke/a$a;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lke/a;

    .line 17
    .line 18
    sget-object v2, Lge/n;->a:Lke/a$g;

    .line 19
    .line 20
    const-string v3, "Cast.API_CXLESS"

    .line 21
    .line 22
    invoke-direct {v1, v3, v0, v2}, Lke/a;-><init>(Ljava/lang/String;Lke/a$a;Lke/a$g;)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Lbe/Q;->I:Lke/a;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lbe/e$b;)V
    .locals 6

    .line 1
    sget-object v5, Lke/f$a;->c:Lke/f$a;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    sget-object v3, Lbe/Q;->I:Lke/a;

    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 10
    .line 11
    .line 12
    new-instance p0, Lbe/P;

    .line 13
    .line 14
    invoke-direct {p0, v0}, Lbe/P;-><init>(Lbe/Q;)V

    .line 15
    .line 16
    .line 17
    iput-object p0, v0, Lbe/Q;->l:Lbe/P;

    .line 18
    .line 19
    new-instance p0, Ljava/lang/Object;

    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p0, v0, Lbe/Q;->s:Ljava/lang/Object;

    .line 25
    .line 26
    new-instance p0, Ljava/lang/Object;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p0, v0, Lbe/Q;->t:Ljava/lang/Object;

    .line 32
    .line 33
    new-instance p0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-static {p0}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    iput-object p0, v0, Lbe/Q;->F:Ljava/util/List;

    .line 43
    .line 44
    iget-object p0, v4, Lbe/e$b;->b:Lce/W;

    .line 45
    .line 46
    iput-object p0, v0, Lbe/Q;->E:Lce/W;

    .line 47
    .line 48
    iget-object p0, v4, Lbe/e$b;->a:Lcom/google/android/gms/cast/CastDevice;

    .line 49
    .line 50
    iput-object p0, v0, Lbe/Q;->B:Lcom/google/android/gms/cast/CastDevice;

    .line 51
    .line 52
    new-instance p0, Ljava/util/HashMap;

    .line 53
    .line 54
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p0, v0, Lbe/Q;->C:Ljava/util/HashMap;

    .line 58
    .line 59
    new-instance p0, Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object p0, v0, Lbe/Q;->D:Ljava/util/HashMap;

    .line 65
    .line 66
    new-instance p0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 67
    .line 68
    const-wide/16 p1, 0x0

    .line 69
    .line 70
    invoke-direct {p0, p1, p2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 71
    .line 72
    .line 73
    iput-object p0, v0, Lbe/Q;->r:Ljava/util/concurrent/atomic/AtomicLong;

    .line 74
    .line 75
    const/4 p0, 0x1

    .line 76
    iput p0, v0, Lbe/Q;->G:I

    .line 77
    .line 78
    invoke-virtual {v0}, Lbe/Q;->n()V

    .line 79
    .line 80
    .line 81
    return-void
.end method


# virtual methods
.method public final e(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lbe/Q;->t:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lbe/Q;->q:LVe/l;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/4 v2, 0x0

    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    new-instance p1, Lcom/google/android/gms/common/api/Status;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {p1, v3, v2, v2, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, LVe/l;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v3, Lcom/google/android/gms/common/api/Status;

    .line 26
    .line 27
    invoke-direct {v3, p1, v2, v2, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v3}, LO2/j;->g(Lcom/google/android/gms/common/api/Status;)Lke/b;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v1, p1}, LVe/l;->a(Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    iput-object v2, p0, Lbe/Q;->q:LVe/l;

    .line 38
    .line 39
    monitor-exit v0

    .line 40
    return-void

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p0
.end method

.method public final f(IJ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbe/Q;->C:Ljava/util/HashMap;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    check-cast p3, LVe/l;

    .line 13
    .line 14
    invoke-virtual {p0, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    if-eqz p3, :cond_1

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p3, p0}, LVe/l;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p2, Lcom/google/android/gms/common/api/Status;

    .line 28
    .line 29
    invoke-direct {p2, p1, p0, p0, p0}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p2}, LO2/j;->g(Lcom/google/android/gms/common/api/Status;)Lke/b;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p3, p0}, LVe/l;->a(Ljava/lang/Exception;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1
.end method

.method public final g()Landroid/os/Handler;
    .locals 2

    .line 1
    iget-object v0, p0, Lbe/Q;->m:Lcom/google/android/gms/internal/cast/s0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/android/gms/internal/cast/s0;

    .line 6
    .line 7
    iget-object v1, p0, Lke/f;->g:Landroid/os/Looper;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lbe/Q;->m:Lcom/google/android/gms/internal/cast/s0;

    .line 13
    .line 14
    :cond_0
    iget-object p0, p0, Lbe/Q;->m:Lcom/google/android/gms/internal/cast/s0;

    .line 15
    .line 16
    return-object p0
.end method

.method public final h()V
    .locals 3

    .line 1
    sget-object v0, Lbe/Q;->H:Lge/b;

    .line 2
    .line 3
    const-string v1, "removing all MessageReceivedCallbacks"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    invoke-virtual {v0, v1, v2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lbe/Q;->D:Ljava/util/HashMap;

    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    invoke-virtual {p0}, Ljava/util/HashMap;->clear()V

    .line 15
    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v0
.end method

.method public final i()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbe/Q;->j()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const-string v0, "Not connected to device"

    .line 6
    .line 7
    invoke-static {v0, p0}, Lne/m;->j(Ljava/lang/String;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget p0, p0, Lbe/Q;->G:I

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final k(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lbe/Q;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lbe/Q;->p:LVe/l;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v3, Lcom/google/android/gms/common/api/Status;

    .line 10
    .line 11
    invoke-direct {v3, p1, v2, v2, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v3}, LO2/j;->g(Lcom/google/android/gms/common/api/Status;)Lke/b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v1, p1}, LVe/l;->a(Ljava/lang/Exception;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    iput-object v2, p0, Lbe/Q;->p:LVe/l;

    .line 25
    .line 26
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p0
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;)LVe/F;
    .locals 2

    .line 1
    invoke-static {p1}, Lge/a;->c(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/high16 v1, 0x80000

    .line 15
    .line 16
    if-gt v0, v1, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lbe/C;

    .line 23
    .line 24
    invoke-direct {v1, p0, p1, p2}, Lbe/C;-><init>(Lbe/Q;Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, v0, Lle/p$a;->a:Lle/n;

    .line 28
    .line 29
    const/16 p1, 0x20d5

    .line 30
    .line 31
    iput p1, v0, Lle/p$a;->d:I

    .line 32
    .line 33
    invoke-virtual {v0}, Lle/p$a;->a()Lle/P;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 p2, 0x1

    .line 38
    invoke-virtual {p0, p2, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_0
    const/4 p0, 0x0

    .line 44
    new-array p0, p0, [Ljava/lang/Object;

    .line 45
    .line 46
    sget-object p1, Lbe/Q;->H:Lge/b;

    .line 47
    .line 48
    const-string p2, "Message send failed. Message exceeds maximum size"

    .line 49
    .line 50
    invoke-virtual {p1, p2, p0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    const-string p1, "Message exceeds maximum size524288"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 62
    .line 63
    const-string p1, "The message payload cannot be null or empty"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0
.end method

.method public final m(Ljava/lang/String;Lbe/e$d;)LVe/F;
    .locals 2

    .line 1
    invoke-static {p1}, Lge/a;->c(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lbe/Q;->D:Ljava/util/HashMap;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lbe/J;

    .line 16
    .line 17
    invoke-direct {v1, p0, p1, p2}, Lbe/J;-><init>(Lbe/Q;Ljava/lang/String;Lbe/e$d;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, v0, Lle/p$a;->a:Lle/n;

    .line 21
    .line 22
    const/16 p1, 0x20dd

    .line 23
    .line 24
    iput p1, v0, Lle/p$a;->d:I

    .line 25
    .line 26
    invoke-virtual {v0}, Lle/p$a;->a()Lle/P;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 p2, 0x1

    .line 31
    invoke-virtual {p0, p2, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw p0
.end method

.method public final n()V
    .locals 2

    .line 1
    iget-object p0, p0, Lbe/Q;->B:Lcom/google/android/gms/cast/CastDevice;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/cast/CastDevice;->j:Lge/D;

    .line 4
    .line 5
    const/16 v1, 0x800

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lge/D;->a(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x4

    .line 15
    iget-object v1, p0, Lcom/google/android/gms/cast/CastDevice;->j:Lge/D;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lge/D;->a(I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-virtual {v1, v0}, Lge/D;->a(I)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    const-string v0, "Chromecast Audio"

    .line 31
    .line 32
    iget-object p0, p0, Lcom/google/android/gms/cast/CastDevice;->e:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void
.end method
