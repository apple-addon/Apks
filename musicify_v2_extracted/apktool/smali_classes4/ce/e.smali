.class public final Lce/e;
.super Lce/i;
.source "MusicApp"


# static fields
.field public static final n:Lge/b;


# instance fields
.field public final c:Landroid/content/Context;

.field public final d:Ljava/util/HashSet;

.field public final e:Lce/v;

.field public final f:Lce/c;

.field public final g:Lcom/google/android/gms/internal/cast/Z;

.field public final h:Lee/r;

.field public i:Lbe/Q;

.field public j:Lde/h;

.field public k:Lcom/google/android/gms/cast/CastDevice;

.field public l:Lbe/e$a;

.field public m:Lcom/google/android/gms/internal/cast/n5;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "CastSession"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lce/e;->n:Lge/b;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lce/c;Lcom/google/android/gms/internal/cast/Z;Lee/r;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lce/i;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lce/e;->d:Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, Lce/e;->c:Landroid/content/Context;

    .line 16
    .line 17
    iput-object p4, p0, Lce/e;->f:Lce/c;

    .line 18
    .line 19
    iput-object p5, p0, Lce/e;->g:Lcom/google/android/gms/internal/cast/Z;

    .line 20
    .line 21
    iput-object p6, p0, Lce/e;->h:Lee/r;

    .line 22
    .line 23
    iget-object p2, p0, Lce/i;->a:Lce/D;

    .line 24
    .line 25
    const-string p3, "Unable to call %s on %s."

    .line 26
    .line 27
    const/4 p5, 0x0

    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    :try_start_0
    invoke-interface {p2}, Lce/D;->e()Lve/a;

    .line 31
    .line 32
    .line 33
    move-result-object p2
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    goto :goto_0

    .line 35
    :catch_0
    const-class p2, Lce/D;

    .line 36
    .line 37
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    const-string p6, "getWrappedObject"

    .line 42
    .line 43
    filled-new-array {p6, p2}, [Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    sget-object p6, Lce/i;->b:Lge/b;

    .line 48
    .line 49
    invoke-virtual {p6, p3, p2}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    move-object p2, p5

    .line 53
    :goto_0
    new-instance p6, Lce/V;

    .line 54
    .line 55
    invoke-direct {p6, p0}, Lce/V;-><init>(Lce/e;)V

    .line 56
    .line 57
    .line 58
    sget-object v0, Lcom/google/android/gms/internal/cast/G;->a:Lge/b;

    .line 59
    .line 60
    if-nez p2, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    :try_start_1
    invoke-static {p1}, Lcom/google/android/gms/internal/cast/G;->a(Landroid/content/Context;)Lcom/google/android/gms/internal/cast/L;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {p1, p4, p2, p6}, Lcom/google/android/gms/internal/cast/L;->Z1(Lce/c;Lve/a;Lce/V;)Lce/v;

    .line 68
    .line 69
    .line 70
    move-result-object p5
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lce/f; {:try_start_1 .. :try_end_1} :catch_1

    .line 71
    goto :goto_1

    .line 72
    :catch_1
    const-class p1, Lcom/google/android/gms/internal/cast/L;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-string p2, "newCastSessionImpl"

    .line 79
    .line 80
    filled-new-array {p2, p1}, [Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    sget-object p2, Lcom/google/android/gms/internal/cast/G;->a:Lge/b;

    .line 85
    .line 86
    invoke-virtual {p2, p3, p1}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    iput-object p5, p0, Lce/e;->e:Lce/v;

    .line 90
    .line 91
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 2

    .line 1
    const-string v0, "Unable to call %s on %s."

    .line 2
    .line 3
    iget-object v1, p0, Lce/e;->e:Lce/v;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    :try_start_0
    invoke-interface {v1, p1}, Lce/v;->s2(Z)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    const-class p1, Lce/v;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v1, "disconnectFromDevice"

    .line 18
    .line 19
    filled-new-array {v1, p1}, [Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v1, Lce/e;->n:Lge/b;

    .line 24
    .line 25
    invoke-virtual {v1, v0, p1}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p0, p0, Lce/i;->a:Lce/D;

    .line 29
    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :try_start_1
    invoke-interface {p0, p1}, Lce/D;->i3(I)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :catch_1
    const-class p0, Lce/D;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string p1, "notifySessionEnded"

    .line 45
    .line 46
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object p1, Lce/i;->b:Lge/b;

    .line 51
    .line 52
    invoke-virtual {p1, v0, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    :goto_1
    return-void
.end method

.method public final b()J
    .locals 4

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lce/e;->j:Lde/h;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    return-wide v0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lde/h;->i()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iget-object p0, p0, Lce/e;->j:Lde/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lde/h;->b()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    sub-long/2addr v0, v2

    .line 24
    return-wide v0
.end method

.method public final d(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/cast/CastDevice;->a0(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 6
    .line 7
    return-void
.end method

.method public final e(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/cast/CastDevice;->a0(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 6
    .line 7
    return-void
.end method

.method public final f(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lce/e;->q(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final g(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lce/e;->q(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final h(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/cast/CastDevice;->a0(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_5

    .line 6
    .line 7
    iget-object v0, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/google/android/gms/cast/CastDevice;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_5

    .line 14
    .line 15
    iget-object v0, p1, Lcom/google/android/gms/cast/CastDevice;->d:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    iget-object v1, v1, Lcom/google/android/gms/cast/CastDevice;->d:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    :cond_0
    move v2, v3

    .line 38
    :cond_1
    iput-object p1, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 39
    .line 40
    if-eq v3, v2, :cond_2

    .line 41
    .line 42
    const-string v0, "unchanged"

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const-string v0, "changed"

    .line 46
    .line 47
    :goto_0
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-string v0, "update to device (%s) with name %s"

    .line 52
    .line 53
    sget-object v1, Lce/e;->n:Lge/b;

    .line 54
    .line 55
    invoke-virtual {v1, v0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    if-eqz v2, :cond_5

    .line 59
    .line 60
    iget-object p1, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 61
    .line 62
    if-eqz p1, :cond_5

    .line 63
    .line 64
    iget-object v0, p0, Lce/e;->h:Lee/r;

    .line 65
    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    sget-object v2, Lee/r;->v:Lge/b;

    .line 73
    .line 74
    const-string v4, "update Cast device to %s"

    .line 75
    .line 76
    invoke-virtual {v2, v4, v1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iput-object p1, v0, Lee/r;->o:Lcom/google/android/gms/cast/CastDevice;

    .line 80
    .line 81
    invoke-virtual {v0}, Lee/r;->b()V

    .line 82
    .line 83
    .line 84
    :cond_3
    iget-object p1, p0, Lce/e;->d:Ljava/util/HashSet;

    .line 85
    .line 86
    new-instance v0, Ljava/util/HashSet;

    .line 87
    .line 88
    invoke-direct {v0, p1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_4

    .line 100
    .line 101
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Lbe/e$c;

    .line 106
    .line 107
    invoke-virtual {v0}, Lbe/e$c;->onDeviceNameChanged()V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_4
    iget-object p0, p0, Lce/e;->m:Lcom/google/android/gms/internal/cast/n5;

    .line 112
    .line 113
    if-eqz p0, :cond_5

    .line 114
    .line 115
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/n5;->a:Lcom/google/android/gms/internal/cast/G6;

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/G6;->b()Lcom/google/android/gms/internal/cast/b;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    iget p1, p0, Lcom/google/android/gms/internal/cast/b;->u:I

    .line 122
    .line 123
    add-int/2addr p1, v3

    .line 124
    iput p1, p0, Lcom/google/android/gms/internal/cast/b;->u:I

    .line 125
    .line 126
    :cond_5
    return-void
.end method

.method public final j()Lcom/google/android/gms/cast/CastDevice;
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 7
    .line 8
    return-object p0
.end method

.method public final k()Lde/h;
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lce/e;->j:Lde/h;

    .line 7
    .line 8
    return-object p0
.end method

.method public final l()D
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lce/e;->i:Lbe/Q;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lbe/Q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lbe/Q;->i()V

    .line 17
    .line 18
    .line 19
    iget-wide v0, p0, Lbe/Q;->w:D

    .line 20
    .line 21
    return-wide v0

    .line 22
    :cond_0
    const-wide/16 v0, 0x0

    .line 23
    .line 24
    return-wide v0
.end method

.method public final m(Lbe/e$c;)V
    .locals 1

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lce/e;->d:Ljava/util/HashSet;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final n(D)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lce/e;->i:Lbe/Q;

    .line 7
    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lbe/Q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lbe/H;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1, p2}, Lbe/H;-><init>(Lbe/Q;D)V

    .line 35
    .line 36
    .line 37
    iput-object v1, v0, Lle/p$a;->a:Lle/n;

    .line 38
    .line 39
    const/16 p1, 0x20db

    .line 40
    .line 41
    iput p1, v0, Lle/p$a;->d:I

    .line 42
    .line 43
    invoke-virtual {v0}, Lle/p$a;->a()Lle/P;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const/4 p2, 0x1

    .line 48
    invoke-virtual {p0, p2, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 53
    .line 54
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    new-instance v1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    add-int/lit8 v0, v0, 0x11

    .line 65
    .line 66
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 67
    .line 68
    .line 69
    const-string v0, "Volume cannot be "

    .line 70
    .line 71
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_1
    return-void
.end method

.method public final o(Ljava/lang/String;LVe/k;)V
    .locals 3

    .line 1
    sget-object v0, Lce/e;->n:Lge/b;

    .line 2
    .line 3
    iget-object v1, p0, Lce/e;->e:Lce/v;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    invoke-virtual {p2}, LVe/k;->o()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_2

    .line 13
    .line 14
    invoke-virtual {p2}, LVe/k;->k()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Lbe/e$a;

    .line 19
    .line 20
    iput-object p2, p0, Lce/e;->l:Lbe/e$a;

    .line 21
    .line 22
    invoke-interface {p2}, Lke/k;->d()Lcom/google/android/gms/common/api/Status;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {p2}, Lke/k;->d()Lcom/google/android/gms/common/api/Status;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Lcom/google/android/gms/common/api/Status;->a0()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    const-string v2, "%s() -> success result"

    .line 39
    .line 40
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v0, v2, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    new-instance p1, Lde/h;

    .line 48
    .line 49
    new-instance v2, Lge/q;

    .line 50
    .line 51
    invoke-direct {v2}, Lge/q;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-direct {p1, v2}, Lde/h;-><init>(Lge/q;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lce/e;->j:Lde/h;

    .line 58
    .line 59
    iget-object v2, p0, Lce/e;->i:Lbe/Q;

    .line 60
    .line 61
    invoke-virtual {p1, v2}, Lde/h;->w(Lbe/Q;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lce/e;->j:Lde/h;

    .line 65
    .line 66
    new-instance v2, Lce/U;

    .line 67
    .line 68
    invoke-direct {v2, p0}, Lce/U;-><init>(Lce/e;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v2}, Lde/h;->t(Lde/h$a;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lce/e;->j:Lde/h;

    .line 75
    .line 76
    invoke-virtual {p1}, Lde/h;->x()V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lce/e;->h:Lee/r;

    .line 80
    .line 81
    iget-object v2, p0, Lce/e;->j:Lde/h;

    .line 82
    .line 83
    invoke-virtual {p0}, Lce/e;->j()Lcom/google/android/gms/cast/CastDevice;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {p1, v2, p0}, Lee/r;->a(Lde/h;Lcom/google/android/gms/cast/CastDevice;)V

    .line 88
    .line 89
    .line 90
    invoke-interface {p2}, Lbe/e$a;->L()Lbe/d;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {p2}, Lbe/e$a;->r()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-interface {p2}, Lbe/e$a;->f()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {p2}, Lbe/e$a;->n()Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    invoke-interface {v1, p0, p1, v2, p2}, Lce/v;->h1(Lbe/d;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_1
    invoke-interface {p2}, Lke/k;->d()Lcom/google/android/gms/common/api/Status;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    if-eqz p0, :cond_3

    .line 121
    .line 122
    const-string p0, "%s() -> failure result"

    .line 123
    .line 124
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {v0, p0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-interface {p2}, Lke/k;->d()Lcom/google/android/gms/common/api/Status;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    iget p0, p0, Lcom/google/android/gms/common/api/Status;->a:I

    .line 136
    .line 137
    invoke-interface {v1, p0}, Lce/v;->q(I)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_2
    invoke-virtual {p2}, LVe/k;->j()Ljava/lang/Exception;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    instance-of p1, p0, Lke/b;

    .line 146
    .line 147
    if-eqz p1, :cond_3

    .line 148
    .line 149
    check-cast p0, Lke/b;

    .line 150
    .line 151
    iget-object p0, p0, Lke/b;->a:Lcom/google/android/gms/common/api/Status;

    .line 152
    .line 153
    iget p0, p0, Lcom/google/android/gms/common/api/Status;->a:I

    .line 154
    .line 155
    invoke-interface {v1, p0}, Lce/v;->q(I)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_3
    const/16 p0, 0x9ac

    .line 160
    .line 161
    invoke-interface {v1, p0}, Lce/v;->q(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :catch_0
    const-class p0, Lce/v;

    .line 166
    .line 167
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    const-string p1, "methods"

    .line 172
    .line 173
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    const-string p1, "Unable to call %s on %s."

    .line 178
    .line 179
    invoke-virtual {v0, p1, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    return-void
.end method

.method public final p(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lce/e;->h:Lee/r;

    .line 2
    .line 3
    iget-boolean v1, v0, Lee/r;->q:Z

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, v0, Lee/r;->q:Z

    .line 13
    .line 14
    iget-object v4, v0, Lee/r;->n:Lde/h;

    .line 15
    .line 16
    if-eqz v4, :cond_1

    .line 17
    .line 18
    iget-object v5, v0, Lee/r;->m:Lee/q;

    .line 19
    .line 20
    const-string v6, "Must be called from the main thread."

    .line 21
    .line 22
    invoke-static {v6}, Lne/m;->d(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    if-eqz v5, :cond_1

    .line 26
    .line 27
    iget-object v4, v4, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 28
    .line 29
    invoke-virtual {v4, v5}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v4, v0, Lee/r;->a:Landroid/content/Context;

    .line 33
    .line 34
    const-string v5, "audio"

    .line 35
    .line 36
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Landroid/media/AudioManager;

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    invoke-virtual {v4, v3}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object v4, v0, Lee/r;->c:Lcom/google/android/gms/internal/cast/Z;

    .line 48
    .line 49
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/cast/Z;->j1(Landroid/support/v4/media/session/MediaSessionCompat;)V

    .line 50
    .line 51
    .line 52
    iget-object v4, v0, Lee/r;->h:Lee/b;

    .line 53
    .line 54
    if-eqz v4, :cond_3

    .line 55
    .line 56
    invoke-virtual {v4}, Lee/b;->b()V

    .line 57
    .line 58
    .line 59
    iput-object v3, v4, Lee/b;->e:Lee/a;

    .line 60
    .line 61
    :cond_3
    iget-object v4, v0, Lee/r;->i:Lee/b;

    .line 62
    .line 63
    if-eqz v4, :cond_4

    .line 64
    .line 65
    invoke-virtual {v4}, Lee/b;->b()V

    .line 66
    .line 67
    .line 68
    iput-object v3, v4, Lee/b;->e:Lee/a;

    .line 69
    .line 70
    :cond_4
    iget-object v4, v0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 71
    .line 72
    if-eqz v4, :cond_5

    .line 73
    .line 74
    invoke-virtual {v4, v3, v3}, Landroid/support/v4/media/session/MediaSessionCompat;->c(Landroid/support/v4/media/session/MediaSessionCompat$a;Landroid/os/Handler;)V

    .line 75
    .line 76
    .line 77
    iget-object v4, v0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 78
    .line 79
    new-instance v5, Landroid/os/Bundle;

    .line 80
    .line 81
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 82
    .line 83
    .line 84
    new-instance v6, Landroid/support/v4/media/MediaMetadataCompat;

    .line 85
    .line 86
    invoke-direct {v6, v5}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4, v6}, Landroid/support/v4/media/session/MediaSessionCompat;->d(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v1, v3}, Lee/r;->d(ILcom/google/android/gms/cast/MediaInfo;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    iget-object v4, v0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 96
    .line 97
    if-eqz v4, :cond_6

    .line 98
    .line 99
    invoke-virtual {v4, v1}, Landroid/support/v4/media/session/MediaSessionCompat;->b(Z)V

    .line 100
    .line 101
    .line 102
    iget-object v1, v0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 103
    .line 104
    iget-object v1, v1, Landroid/support/v4/media/session/MediaSessionCompat;->a:Landroid/support/v4/media/session/MediaSessionCompat$f;

    .line 105
    .line 106
    iput-boolean v2, v1, Landroid/support/v4/media/session/MediaSessionCompat$c;->d:Z

    .line 107
    .line 108
    iget-object v4, v1, Landroid/support/v4/media/session/MediaSessionCompat$c;->e:Landroid/os/RemoteCallbackList;

    .line 109
    .line 110
    invoke-virtual {v4}, Landroid/os/RemoteCallbackList;->kill()V

    .line 111
    .line 112
    .line 113
    iget-object v1, v1, Landroid/support/v4/media/session/MediaSessionCompat$c;->a:Landroid/media/session/MediaSession;

    .line 114
    .line 115
    invoke-virtual {v1, v3}, Landroid/media/session/MediaSession;->setCallback(Landroid/media/session/MediaSession$Callback;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1}, Landroid/media/session/MediaSession;->release()V

    .line 119
    .line 120
    .line 121
    iput-object v3, v0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 122
    .line 123
    :cond_6
    iput-object v3, v0, Lee/r;->n:Lde/h;

    .line 124
    .line 125
    iput-object v3, v0, Lee/r;->o:Lcom/google/android/gms/cast/CastDevice;

    .line 126
    .line 127
    invoke-virtual {v0}, Lee/r;->h()V

    .line 128
    .line 129
    .line 130
    if-nez p1, :cond_7

    .line 131
    .line 132
    invoke-virtual {v0}, Lee/r;->j()V

    .line 133
    .line 134
    .line 135
    :cond_7
    :goto_0
    iget-object p1, p0, Lce/e;->i:Lbe/Q;

    .line 136
    .line 137
    if-eqz p1, :cond_8

    .line 138
    .line 139
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    sget-object v1, Lcom/google/android/gms/internal/measurement/j2;->c:Lcom/google/android/gms/internal/measurement/j2;

    .line 144
    .line 145
    iput-object v1, v0, Lle/p$a;->a:Lle/n;

    .line 146
    .line 147
    const/16 v1, 0x20d3

    .line 148
    .line 149
    iput v1, v0, Lle/p$a;->d:I

    .line 150
    .line 151
    invoke-virtual {v0}, Lle/p$a;->a()Lle/P;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p1, v2, v0}, Lke/f;->d(ILle/P;)LVe/F;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Lbe/Q;->h()V

    .line 159
    .line 160
    .line 161
    iget-object v0, p1, Lbe/Q;->l:Lbe/P;

    .line 162
    .line 163
    iget-object v1, p1, Lke/f;->g:Landroid/os/Looper;

    .line 164
    .line 165
    const-string v2, "castDeviceControllerListenerKey"

    .line 166
    .line 167
    invoke-static {v1, v0, v2}, Lle/i;->a(Landroid/os/Looper;Ljava/lang/Object;Ljava/lang/String;)Lle/h;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    iget-object v0, v0, Lle/h;->c:Lle/h$a;

    .line 172
    .line 173
    const-string v1, "Key must not be null"

    .line 174
    .line 175
    invoke-static {v0, v1}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    const/16 v1, 0x20df

    .line 179
    .line 180
    invoke-virtual {p1, v0, v1}, Lke/f;->c(Lle/h$a;I)LVe/F;

    .line 181
    .line 182
    .line 183
    iput-object v3, p0, Lce/e;->i:Lbe/Q;

    .line 184
    .line 185
    :cond_8
    iput-object v3, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 186
    .line 187
    iget-object p1, p0, Lce/e;->j:Lde/h;

    .line 188
    .line 189
    if-eqz p1, :cond_9

    .line 190
    .line 191
    invoke-virtual {p1, v3}, Lde/h;->w(Lbe/Q;)V

    .line 192
    .line 193
    .line 194
    iput-object v3, p0, Lce/e;->j:Lde/h;

    .line 195
    .line 196
    :cond_9
    return-void
.end method

.method public final q(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/cast/CastDevice;->a0(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_4

    .line 9
    .line 10
    const-string p1, "Must be called from the main thread."

    .line 11
    .line 12
    invoke-static {p1}, Lne/m;->d(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lce/i;->b:Lge/b;

    .line 16
    .line 17
    iget-object p0, p0, Lce/i;->a:Lce/D;

    .line 18
    .line 19
    const-string v1, "Unable to call %s on %s."

    .line 20
    .line 21
    const-class v2, Lce/D;

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    :try_start_0
    invoke-interface {p0}, Lce/D;->l()Z

    .line 26
    .line 27
    .line 28
    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    goto :goto_0

    .line 30
    :catch_0
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "isResuming"

    .line 35
    .line 36
    filled-new-array {v4, v3}, [Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {p1, v1, v3}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    :goto_0
    if-eqz v0, :cond_2

    .line 44
    .line 45
    if-nez p0, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    :try_start_1
    invoke-interface {p0}, Lce/D;->E()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catch_1
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    const-string v0, "notifyFailedToResumeSession"

    .line 57
    .line 58
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p1, v1, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    if-nez p0, :cond_3

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    :try_start_2
    invoke-interface {p0}, Lce/D;->x()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :catch_2
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    const-string v0, "notifyFailedToStartSession"

    .line 78
    .line 79
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p1, v1, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :goto_1
    return-void

    .line 87
    :cond_4
    iget-object p1, p0, Lce/e;->i:Lbe/Q;

    .line 88
    .line 89
    const-string v1, "castDeviceControllerListenerKey"

    .line 90
    .line 91
    const/4 v2, 0x1

    .line 92
    const/4 v3, 0x0

    .line 93
    if-eqz p1, :cond_5

    .line 94
    .line 95
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    sget-object v5, Lcom/google/android/gms/internal/measurement/j2;->c:Lcom/google/android/gms/internal/measurement/j2;

    .line 100
    .line 101
    iput-object v5, v4, Lle/p$a;->a:Lle/n;

    .line 102
    .line 103
    const/16 v5, 0x20d3

    .line 104
    .line 105
    iput v5, v4, Lle/p$a;->d:I

    .line 106
    .line 107
    invoke-virtual {v4}, Lle/p$a;->a()Lle/P;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-virtual {p1, v2, v4}, Lke/f;->d(ILle/P;)LVe/F;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Lbe/Q;->h()V

    .line 115
    .line 116
    .line 117
    iget-object v4, p1, Lbe/Q;->l:Lbe/P;

    .line 118
    .line 119
    iget-object v5, p1, Lke/f;->g:Landroid/os/Looper;

    .line 120
    .line 121
    invoke-static {v5, v4, v1}, Lle/i;->a(Landroid/os/Looper;Ljava/lang/Object;Ljava/lang/String;)Lle/h;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    iget-object v4, v4, Lle/h;->c:Lle/h$a;

    .line 126
    .line 127
    const-string v5, "Key must not be null"

    .line 128
    .line 129
    invoke-static {v4, v5}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    const/16 v5, 0x20df

    .line 133
    .line 134
    invoke-virtual {p1, v4, v5}, Lke/f;->c(Lle/h$a;I)LVe/F;

    .line 135
    .line 136
    .line 137
    iput-object v3, p0, Lce/e;->i:Lbe/Q;

    .line 138
    .line 139
    :cond_5
    iget-object p1, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 140
    .line 141
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    const-string v4, "Acquiring a connection to Google Play Services for %s"

    .line 146
    .line 147
    sget-object v5, Lce/e;->n:Lge/b;

    .line 148
    .line 149
    invoke-virtual {v5, v4, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, Lce/e;->k:Lcom/google/android/gms/cast/CastDevice;

    .line 153
    .line 154
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    new-instance v4, Landroid/os/Bundle;

    .line 158
    .line 159
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 160
    .line 161
    .line 162
    iget-object v5, p0, Lce/e;->f:Lce/c;

    .line 163
    .line 164
    if-nez v5, :cond_6

    .line 165
    .line 166
    move-object v5, v3

    .line 167
    goto :goto_2

    .line 168
    :cond_6
    iget-object v5, v5, Lce/c;->f:Lde/a;

    .line 169
    .line 170
    :goto_2
    if-nez v5, :cond_7

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_7
    iget-object v3, v5, Lde/a;->d:Lde/g;

    .line 174
    .line 175
    :goto_3
    if-eqz v5, :cond_8

    .line 176
    .line 177
    iget-boolean v5, v5, Lde/a;->e:Z

    .line 178
    .line 179
    if-eqz v5, :cond_8

    .line 180
    .line 181
    move v5, v2

    .line 182
    goto :goto_4

    .line 183
    :cond_8
    move v5, v0

    .line 184
    :goto_4
    if-eqz v3, :cond_9

    .line 185
    .line 186
    move v0, v2

    .line 187
    :cond_9
    const-string v2, "com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED"

    .line 188
    .line 189
    invoke-virtual {v4, v2, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 190
    .line 191
    .line 192
    const-string v0, "com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED"

    .line 193
    .line 194
    invoke-virtual {v4, v0, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 195
    .line 196
    .line 197
    iget-object v0, p0, Lce/e;->g:Lcom/google/android/gms/internal/cast/Z;

    .line 198
    .line 199
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/Z;->A()Z

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    const-string v3, "com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED"

    .line 204
    .line 205
    invoke-virtual {v4, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 206
    .line 207
    .line 208
    iget-boolean v0, v0, Lcom/google/android/gms/internal/cast/Z;->l:Z

    .line 209
    .line 210
    const-string v2, "com.google.android.gms.cast.EXTRA_USE_ROUTE_CONNECTION"

    .line 211
    .line 212
    invoke-virtual {v4, v2, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 213
    .line 214
    .line 215
    new-instance v0, Lbe/e$b$a;

    .line 216
    .line 217
    new-instance v2, Lce/W;

    .line 218
    .line 219
    invoke-direct {v2, p0}, Lce/W;-><init>(Lce/e;)V

    .line 220
    .line 221
    .line 222
    invoke-direct {v0, p1, v2}, Lbe/e$b$a;-><init>(Lcom/google/android/gms/cast/CastDevice;Lce/W;)V

    .line 223
    .line 224
    .line 225
    iput-object v4, v0, Lbe/e$b$a;->c:Landroid/os/Bundle;

    .line 226
    .line 227
    new-instance p1, Lbe/e$b;

    .line 228
    .line 229
    invoke-direct {p1, v0}, Lbe/e$b;-><init>(Lbe/e$b$a;)V

    .line 230
    .line 231
    .line 232
    sget v0, Lbe/e;->a:I

    .line 233
    .line 234
    new-instance v0, Lbe/Q;

    .line 235
    .line 236
    iget-object v2, p0, Lce/e;->c:Landroid/content/Context;

    .line 237
    .line 238
    invoke-direct {v0, v2, p1}, Lbe/Q;-><init>(Landroid/content/Context;Lbe/e$b;)V

    .line 239
    .line 240
    .line 241
    new-instance p1, Lce/X;

    .line 242
    .line 243
    invoke-direct {p1, p0}, Lce/X;-><init>(Lce/e;)V

    .line 244
    .line 245
    .line 246
    iget-object v2, v0, Lbe/Q;->F:Ljava/util/List;

    .line 247
    .line 248
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    iput-object v0, p0, Lce/e;->i:Lbe/Q;

    .line 252
    .line 253
    iget-object p0, v0, Lbe/Q;->l:Lbe/P;

    .line 254
    .line 255
    iget-object p1, v0, Lke/f;->g:Landroid/os/Looper;

    .line 256
    .line 257
    invoke-static {p1, p0, v1}, Lle/i;->a(Landroid/os/Looper;Ljava/lang/Object;Ljava/lang/String;)Lle/h;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    new-instance p1, Lle/m$a;

    .line 262
    .line 263
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 264
    .line 265
    .line 266
    new-instance v1, LE1/S;

    .line 267
    .line 268
    invoke-direct {v1, v0}, LE1/S;-><init>(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    sget-object v2, LEi/N;->a:LEi/N;

    .line 272
    .line 273
    const/4 v3, 0x2

    .line 274
    iput v3, v0, Lbe/Q;->G:I

    .line 275
    .line 276
    iput-object p0, p1, Lle/m$a;->c:Lle/h;

    .line 277
    .line 278
    iput-object v1, p1, Lle/m$a;->a:Lle/n;

    .line 279
    .line 280
    iput-object v2, p1, Lle/m$a;->b:Lle/n;

    .line 281
    .line 282
    sget-object p0, Lbe/A;->a:Lje/d;

    .line 283
    .line 284
    filled-new-array {p0}, [Lje/d;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    iput-object p0, p1, Lle/m$a;->d:[Lje/d;

    .line 289
    .line 290
    const/16 p0, 0x20ec

    .line 291
    .line 292
    iput p0, p1, Lle/m$a;->e:I

    .line 293
    .line 294
    invoke-virtual {p1}, Lle/m$a;->a()Lle/m;

    .line 295
    .line 296
    .line 297
    move-result-object p0

    .line 298
    invoke-virtual {v0, p0}, Lke/f;->b(Lle/m;)LVe/F;

    .line 299
    .line 300
    .line 301
    return-void
.end method
