.class public final Lcom/google/android/gms/internal/cast/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lce/k;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/d0;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/cast/d0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/b0;->a:Lcom/google/android/gms/internal/cast/d0;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final synthetic onSessionEnded(Lce/i;I)V
    .locals 2

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    sget-object p1, Lcom/google/android/gms/internal/cast/d0;->j:Lge/b;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object p2, Lcom/google/android/gms/internal/cast/d0;->j:Lge/b;

    .line 14
    .line 15
    const-string v0, "onSessionEnded with error = %d"

    .line 16
    .line 17
    invoke-virtual {p2, v0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/b0;->a:Lcom/google/android/gms/internal/cast/d0;

    .line 21
    .line 22
    iget p1, p0, Lcom/google/android/gms/internal/cast/d0;->e:I

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    new-array p1, v0, [Ljava/lang/Object;

    .line 28
    .line 29
    const-string v0, "No need to notify transferred if the transfer type is unknown"

    .line 30
    .line 31
    invoke-virtual {p2, v0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/d0;->i:Lbe/q;

    .line 36
    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    new-array p1, v0, [Ljava/lang/Object;

    .line 40
    .line 41
    const-string v0, "No need to notify with null sessionState"

    .line 42
    .line 43
    invoke-virtual {p2, v0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/d0;->i:Lbe/q;

    .line 52
    .line 53
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-string v0, "notify transferred with type = %d, sessionState = %s"

    .line 58
    .line 59
    invoke-virtual {p2, v0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    new-instance p1, Ljava/util/HashSet;

    .line 63
    .line 64
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/d0;->b:Ljava/util/Set;

    .line 65
    .line 66
    invoke-direct {p1, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-eqz p2, :cond_2

    .line 78
    .line 79
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, Lce/m;

    .line 84
    .line 85
    iget v0, p0, Lcom/google/android/gms/internal/cast/d0;->e:I

    .line 86
    .line 87
    invoke-virtual {p2, v0, v1}, Lce/m;->onTransferred(ILbe/q;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    :goto_1
    iget p1, p0, Lcom/google/android/gms/internal/cast/d0;->e:I

    .line 92
    .line 93
    const/4 p2, 0x2

    .line 94
    if-ne p1, p2, :cond_3

    .line 95
    .line 96
    return-void

    .line 97
    :cond_3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/d0;->b()V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public final bridge synthetic onSessionEnding(Lce/i;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic onSessionResumeFailed(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic onSessionResumed(Lce/i;Z)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic onSessionResuming(Lce/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic onSessionStartFailed(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    return-void
.end method

.method public final onSessionStarted(Lce/i;Ljava/lang/String;)V
    .locals 3

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/b0;->a:Lcom/google/android/gms/internal/cast/d0;

    .line 4
    .line 5
    iget p1, p0, Lcom/google/android/gms/internal/cast/d0;->e:I

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object p2, Lcom/google/android/gms/internal/cast/d0;->j:Lge/b;

    .line 16
    .line 17
    const-string v0, "onSessionStarted with transferType = %d"

    .line 18
    .line 19
    invoke-virtual {p2, v0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-boolean p1, p0, Lcom/google/android/gms/internal/cast/d0;->f:Z

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/d0;->a:Lce/c;

    .line 28
    .line 29
    iget-boolean p1, p1, Lce/c;->Q:Z

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move p1, v0

    .line 36
    :goto_0
    if-eqz p1, :cond_4

    .line 37
    .line 38
    iget p1, p0, Lcom/google/android/gms/internal/cast/d0;->e:I

    .line 39
    .line 40
    const/4 v1, 0x2

    .line 41
    if-ne p1, v1, :cond_4

    .line 42
    .line 43
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/d0;->i:Lbe/q;

    .line 44
    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    new-array p1, v0, [Ljava/lang/Object;

    .line 48
    .line 49
    const-string v0, "skip restoring session state due to null SessionState"

    .line 50
    .line 51
    invoke-virtual {p2, v0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/d0;->d()Lde/h;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-nez p1, :cond_2

    .line 60
    .line 61
    new-array p1, v0, [Ljava/lang/Object;

    .line 62
    .line 63
    const-string v0, "skip restoring session state due to null RemoteMediaClient"

    .line 64
    .line 65
    invoke-virtual {p2, v0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    new-array v1, v0, [Ljava/lang/Object;

    .line 70
    .line 71
    const-string v2, "resume SessionState to current session"

    .line 72
    .line 73
    invoke-virtual {p2, v2, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/d0;->i:Lbe/q;

    .line 77
    .line 78
    if-nez p2, :cond_3

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    iget-object p2, p2, Lbe/q;->a:Lbe/j;

    .line 82
    .line 83
    if-eqz p2, :cond_4

    .line 84
    .line 85
    new-array v0, v0, [Ljava/lang/Object;

    .line 86
    .line 87
    sget-object v1, Lde/h;->x:Lge/b;

    .line 88
    .line 89
    const-string v2, "resume SessionState"

    .line 90
    .line 91
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2}, Lde/h;->q(Lbe/j;)Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 95
    .line 96
    .line 97
    :cond_4
    :goto_1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/d0;->b()V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public final bridge synthetic onSessionStarting(Lce/i;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic onSessionSuspended(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    return-void
.end method
