.class public final LJ4/i4;
.super LJ4/r$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/i4$b;,
        LJ4/i4$f;,
        LJ4/i4$c;,
        LJ4/i4$d;,
        LJ4/i4$a;,
        LJ4/i4$g;,
        LJ4/i4$e;
    }
.end annotation


# instance fields
.field public final g:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LJ4/G2;",
            ">;"
        }
    .end annotation
.end field

.field public final h:LJ4/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ4/k<",
            "Landroid/os/IBinder;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LJ4/q2$e;",
            ">;"
        }
    .end annotation
.end field

.field public j:LUf/k0;

.field public k:LUf/m0;

.field public l:I

.field public m:LJ4/i4$g;


# direct methods
.method public constructor <init>(LJ4/G2;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.media3.session.IMediaSession"

    .line 5
    .line 6
    invoke-virtual {p0, p0, v0}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    new-instance v0, LJ4/k;

    .line 17
    .line 18
    invoke-direct {v0, p1}, LJ4/k;-><init>(LJ4/G2;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 22
    .line 23
    new-instance p1, Ljava/util/HashSet;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, Ljava/util/Collections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, LJ4/i4;->i:Ljava/util/Set;

    .line 33
    .line 34
    sget-object p1, LUf/k0;->j:LUf/k0;

    .line 35
    .line 36
    iput-object p1, p0, LJ4/i4;->j:LUf/k0;

    .line 37
    .line 38
    sget-object p1, LUf/m0;->g:LUf/m0;

    .line 39
    .line 40
    iput-object p1, p0, LJ4/i4;->k:LUf/m0;

    .line 41
    .line 42
    return-void
.end method

.method public static Q3(LJ4/G2;LJ4/q2$e;ILJ4/v4;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p1, LJ4/q2$e;->d:LJ4/q2$d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, p2, p3}, LJ4/q2$d;->c(ILJ4/v4;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LJ4/G2;->c:LJ4/G2$c;

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-virtual {p0, p2, p2}, LJ4/G2$c;->a(ZZ)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catch_0
    move-exception p0

    .line 17
    new-instance p2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string p3, "Failed to send result to controller "

    .line 20
    .line 21
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static R3(LC3/o;)LD9/o;
    .locals 2

    .line 1
    new-instance v0, LJ4/G0;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, p0, v1}, LJ4/G0;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LD9/o;

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    invoke-direct {p0, v0, v1}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public static j1(LJ4/G2;LJ4/q2$e;ILJ4/i4$f;LC3/o;)LZf/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "K:",
            "LJ4/G2;",
            ">(TK;",
            "LJ4/q2$e;",
            "I",
            "LJ4/i4$f<",
            "LZf/q<",
            "TT;>;TK;>;",
            "LC3/o<",
            "LZf/q<",
            "TT;>;>;)",
            "LZf/q<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/G2;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p0, LZf/o;->b:LZf/o;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-interface {p3, p0, p1, p2}, LJ4/i4$f;->g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LZf/q;

    .line 15
    .line 16
    new-instance p2, LZf/v;

    .line 17
    .line 18
    invoke-direct {p2}, LZf/b;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance p3, LJ4/f4;

    .line 22
    .line 23
    invoke-direct {p3, p0, p2, p4, p1}, LJ4/f4;-><init>(LJ4/G2;LZf/v;LC3/o;LZf/q;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 27
    .line 28
    invoke-interface {p1, p3, p0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 29
    .line 30
    .line 31
    return-object p2
.end method


# virtual methods
.method public final A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "LJ4/G2;",
            ">(",
            "LJ4/q;",
            "I",
            "LJ4/r4;",
            "I",
            "LJ4/i4$f<",
            "LZf/q<",
            "Ljava/lang/Void;",
            ">;TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 2
    .line 3
    .line 4
    move-result-wide v1

    .line 5
    :try_start_0
    iget-object v0, p0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    move-object v7, v0

    .line 12
    check-cast v7, LJ4/G2;

    .line 13
    .line 14
    if-eqz v7, :cond_2

    .line 15
    .line 16
    invoke-virtual {v7}, LJ4/G2;->p()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 24
    .line 25
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 30
    .line 31
    .line 32
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    if-nez v5, :cond_1

    .line 34
    .line 35
    invoke-static {v1, v2}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    :try_start_1
    iget-object p1, v7, LJ4/G2;->l:Landroid/os/Handler;

    .line 40
    .line 41
    new-instance v3, LJ4/U3;

    .line 42
    .line 43
    move-object v4, p0

    .line 44
    move v8, p2

    .line 45
    move-object v6, p3

    .line 46
    move v9, p4

    .line 47
    move-object/from16 v10, p5

    .line 48
    .line 49
    invoke-direct/range {v3 .. v10}, LJ4/U3;-><init>(LJ4/i4;LJ4/q2$e;LJ4/r4;LJ4/G2;IILJ4/i4$f;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1, v3}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    .line 55
    invoke-static {v1, v2}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    move-object p0, v0

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    :goto_0
    invoke-static {v1, v2}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :goto_1
    invoke-static {v1, v2}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 67
    .line 68
    .line 69
    throw p0
.end method

.method public final A2(LJ4/q;IZI)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/O3;

    .line 5
    .line 6
    invoke-direct {v0, p3, p4}, LJ4/O3;-><init>(ZI)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/16 p4, 0x22

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final B1(LJ4/q;IILandroid/os/Bundle;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p4, :cond_2

    .line 4
    .line 5
    if-gez p3, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 9
    .line 10
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :try_start_0
    iget v0, p1, LJ4/q2$e;->c:I

    .line 22
    .line 23
    invoke-static {v0, p4}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 24
    .line 25
    .line 26
    move-result-object p4
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    new-instance v0, LG8/g;

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    invoke-direct {v0, p4, v1}, LG8/g;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    new-instance p4, LJ4/x3;

    .line 34
    .line 35
    invoke-direct {p4, p0, p3}, LJ4/x3;-><init>(LJ4/i4;I)V

    .line 36
    .line 37
    .line 38
    new-instance p3, LJ4/X3;

    .line 39
    .line 40
    invoke-direct {p3, v0, p4}, LJ4/X3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    new-instance p4, LFd/b;

    .line 44
    .line 45
    const/4 v0, 0x4

    .line 46
    invoke-direct {p4, p3, v0}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    const/16 p3, 0x14

    .line 50
    .line 51
    invoke-virtual {p0, p1, p2, p3, p4}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :catch_0
    move-exception p0

    .line 56
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 57
    .line 58
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_0
    return-void
.end method

.method public final B2(LJ4/q;ILandroid/os/Bundle;J)V
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 7
    .line 8
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    :try_start_0
    iget v0, p1, LJ4/q2$e;->c:I

    .line 20
    .line 21
    invoke-static {v0, p3}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 22
    .line 23
    .line 24
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    new-instance v0, LJ4/P3;

    .line 26
    .line 27
    invoke-direct {v0, p3, p4, p5}, LJ4/P3;-><init>(Lz3/w;J)V

    .line 28
    .line 29
    .line 30
    new-instance p3, LJ3/r;

    .line 31
    .line 32
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance p4, LJ4/x2;

    .line 36
    .line 37
    invoke-direct {p4, v0, p3}, LJ4/x2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance p3, LFd/b;

    .line 41
    .line 42
    const/4 p5, 0x4

    .line 43
    invoke-direct {p3, p4, p5}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    const/16 p4, 0x1f

    .line 47
    .line 48
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catch_0
    move-exception p0

    .line 53
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 54
    .line 55
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    :goto_0
    return-void
.end method

.method public final B3(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LI/W;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, v1}, LI/W;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/16 v1, 0x1a

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final F(LJ4/q;II)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-gez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, LJ4/T3;

    .line 7
    .line 8
    invoke-direct {v0, p0, p3}, LJ4/T3;-><init>(LJ4/i4;I)V

    .line 9
    .line 10
    .line 11
    new-instance p3, LD9/o;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-direct {p3, v0, v1}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    const/16 v0, 0x14

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public final F1(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 5
    .line 6
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance v0, LH4/a;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/16 v1, 0xb

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method public final G2(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ3/I;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, LJ3/I;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final H(LJ4/q;I)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    :try_start_0
    iget-object p2, p0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, LJ4/G2;

    .line 15
    .line 16
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p2}, LJ4/G2;->p()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object p2, p2, LJ4/G2;->l:Landroid/os/Handler;

    .line 26
    .line 27
    new-instance v2, LI3/Z;

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-direct {v2, p0, v3, p1}, LI3/Z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p2, v2}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    :goto_0
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :goto_1
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 47
    .line 48
    .line 49
    throw p0
.end method

.method public final H0(LJ4/q;IIJ)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-gez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, LJ4/v3;

    .line 7
    .line 8
    invoke-direct {v0, p0, p3, p4, p5}, LJ4/v3;-><init>(LJ4/i4;IJ)V

    .line 9
    .line 10
    .line 11
    new-instance p3, LD9/o;

    .line 12
    .line 13
    const/4 p4, 0x3

    .line 14
    invoke-direct {p3, v0, p4}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    const/16 p4, 0xa

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public final H1(LJ4/q;III)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-ltz p3, :cond_1

    .line 4
    .line 5
    if-ge p4, p3, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, LJ4/D0;

    .line 9
    .line 10
    invoke-direct {v0, p3, p4, p0}, LJ4/D0;-><init>(IILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    new-instance p3, LD9/o;

    .line 14
    .line 15
    const/4 p4, 0x3

    .line 16
    invoke-direct {p3, v0, p4}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    const/16 p4, 0x14

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method

.method public final I1(LJ4/q;ILandroid/os/IBinder;Z)V
    .locals 4

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 7
    .line 8
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :try_start_0
    invoke-static {p3}, Lz3/i;->a(Landroid/os/IBinder;)LUf/E;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 24
    .line 25
    new-instance v0, LUf/E$a;

    .line 26
    .line 27
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ge v1, v2, :cond_2

    .line 36
    .line 37
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    iget v3, p1, LJ4/q2$e;->c:I

    .line 47
    .line 48
    invoke-static {v3, v2}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v1, v1, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 59
    .line 60
    .line 61
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    new-instance v0, LJ4/Y3;

    .line 63
    .line 64
    invoke-direct {v0, p3, p4}, LJ4/Y3;-><init>(LUf/l0;Z)V

    .line 65
    .line 66
    .line 67
    new-instance p3, LJ3/r;

    .line 68
    .line 69
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    new-instance p4, LJ4/x2;

    .line 73
    .line 74
    invoke-direct {p4, v0, p3}, LJ4/x2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    new-instance p3, LFd/b;

    .line 78
    .line 79
    const/4 v0, 0x4

    .line 80
    invoke-direct {p3, p4, v0}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 81
    .line 82
    .line 83
    const/16 p4, 0x14

    .line 84
    .line 85
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :catch_0
    move-exception p0

    .line 90
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 91
    .line 92
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    :cond_3
    :goto_1
    return-void
.end method

.method public final I2(LJ4/q;IZ)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/t3;

    .line 5
    .line 6
    invoke-direct {v0, p3}, LJ4/t3;-><init>(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final J1(LJ4/q;IIILandroid/os/IBinder;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p5, :cond_3

    .line 4
    .line 5
    if-ltz p3, :cond_3

    .line 6
    .line 7
    if-ge p4, p3, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 11
    .line 12
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :try_start_0
    invoke-static {p5}, Lz3/i;->a(Landroid/os/IBinder;)LUf/E;

    .line 24
    .line 25
    .line 26
    move-result-object p5

    .line 27
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 28
    .line 29
    new-instance v0, LUf/E$a;

    .line 30
    .line 31
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 32
    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    :goto_0
    invoke-interface {p5}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-ge v1, v2, :cond_2

    .line 40
    .line 41
    invoke-interface {p5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    iget v3, p1, LJ4/q2$e;->c:I

    .line 51
    .line 52
    invoke-static {v3, v2}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    add-int/lit8 v1, v1, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 63
    .line 64
    .line 65
    move-result-object p5
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    new-instance v0, LFd/b;

    .line 67
    .line 68
    const/4 v1, 0x3

    .line 69
    invoke-direct {v0, p5, v1}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    new-instance p5, LJ4/q3;

    .line 73
    .line 74
    invoke-direct {p5, p0, p3, p4}, LJ4/q3;-><init>(LJ4/i4;II)V

    .line 75
    .line 76
    .line 77
    new-instance p3, LJ4/X3;

    .line 78
    .line 79
    invoke-direct {p3, v0, p5}, LJ4/X3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance p4, LFd/b;

    .line 83
    .line 84
    const/4 p5, 0x4

    .line 85
    invoke-direct {p4, p3, p5}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 86
    .line 87
    .line 88
    const/16 p3, 0x14

    .line 89
    .line 90
    invoke-virtual {p0, p1, p2, p3, p4}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :catch_0
    move-exception p0

    .line 95
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 96
    .line 97
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    :goto_1
    return-void
.end method

.method public final K1(LJ4/q;ILandroid/os/Bundle;Landroid/os/Bundle;Z)V
    .locals 7

    .line 1
    invoke-static {p4}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    if-eqz p1, :cond_5

    .line 6
    .line 7
    if-eqz p3, :cond_5

    .line 8
    .line 9
    if-nez p4, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    :try_start_0
    invoke-static {p3}, LJ4/r4;->a(Landroid/os/Bundle;)LJ4/r4;

    .line 14
    .line 15
    .line 16
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    iget-object p3, v3, LJ4/r4;->b:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p3}, LJ4/f;->n(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-eqz p3, :cond_4

    .line 24
    .line 25
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 26
    .line 27
    .line 28
    move-result-wide p3

    .line 29
    :try_start_1
    iget-object p5, p0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 30
    .line 31
    invoke-virtual {p5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p5

    .line 35
    move-object v4, p5

    .line 36
    check-cast v4, LJ4/G2;

    .line 37
    .line 38
    if-eqz v4, :cond_3

    .line 39
    .line 40
    invoke-virtual {v4}, LJ4/G2;->p()Z

    .line 41
    .line 42
    .line 43
    move-result p5

    .line 44
    if-eqz p5, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iget-object p5, p0, LJ4/i4;->h:LJ4/k;

    .line 48
    .line 49
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p5, v0}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 54
    .line 55
    .line 56
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    if-nez v2, :cond_2

    .line 58
    .line 59
    invoke-static {p3, p4}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    :try_start_2
    iget-object p5, v4, LJ4/G2;->l:Landroid/os/Handler;

    .line 64
    .line 65
    new-instance v0, LJ4/W3;

    .line 66
    .line 67
    move-object v1, p0

    .line 68
    move-object v6, p1

    .line 69
    move v5, p2

    .line 70
    invoke-direct/range {v0 .. v6}, LJ4/W3;-><init>(LJ4/i4;LJ4/q2$e;LJ4/r4;LJ4/G2;ILJ4/q;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p5, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    .line 75
    .line 76
    invoke-static {p3, p4}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    move-object p0, v0

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    :goto_0
    invoke-static {p3, p4}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :goto_1
    invoke-static {p3, p4}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 88
    .line 89
    .line 90
    throw p0

    .line 91
    :cond_4
    move-object v0, p0

    .line 92
    move-object v1, p1

    .line 93
    move v2, p2

    .line 94
    new-instance p0, LJ4/z3;

    .line 95
    .line 96
    invoke-direct {p0, p5, v3, p4}, LJ4/z3;-><init>(ZLJ4/r4;Landroid/os/Bundle;)V

    .line 97
    .line 98
    .line 99
    new-instance v5, LFd/b;

    .line 100
    .line 101
    const/4 p1, 0x4

    .line 102
    invoke-direct {v5, p0, p1}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    const/4 v4, 0x0

    .line 106
    invoke-virtual/range {v0 .. v5}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :catch_0
    move-exception v0

    .line 111
    move-object p0, v0

    .line 112
    const-string p1, "Ignoring malformed Bundle for SessionCommand"

    .line 113
    .line 114
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 115
    .line 116
    .line 117
    :cond_5
    :goto_2
    return-void
.end method

.method public final L(LJ4/q;ILandroid/view/Surface;II)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/w3;

    .line 5
    .line 6
    invoke-direct {v0, p0, p3, p4, p5}, LJ4/w3;-><init>(LJ4/i4;Landroid/view/Surface;II)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/16 p4, 0x1b

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final L3(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 5
    .line 6
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance v0, LHd/b;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-direct {v0, v1}, LHd/b;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/16 v1, 0x9

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public final M(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ3/y;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x6

    .line 14
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final M3(LJ4/q2$e;LJ4/n4;I)I
    .locals 2

    .line 1
    const/16 v0, 0x11

    .line 2
    .line 3
    invoke-virtual {p2, v0}, LJ4/n4;->h(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LJ4/i4;->h:LJ4/k;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, LJ4/k;->l(LJ4/q2$e;I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x10

    .line 18
    .line 19
    invoke-virtual {p0, p1, v0}, LJ4/k;->l(LJ4/q2$e;I)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p2}, LJ4/n4;->Z()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    add-int/2addr p0, p3

    .line 30
    return p0

    .line 31
    :cond_0
    return p3
.end method

.method public final N2(LJ4/q;III)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-ltz p3, :cond_1

    .line 4
    .line 5
    if-gez p4, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, LJ4/Q3;

    .line 9
    .line 10
    invoke-direct {v0, p3, p4}, LJ4/Q3;-><init>(II)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    const/16 p4, 0x14

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public final N3(LJ4/q2$e;I)V
    .locals 2

    .line 1
    new-instance v0, LJ4/Q0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ4/Q0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final O(LJ4/q;ILandroid/os/Bundle;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    sget-object v0, Lz3/E;->e:Ljava/lang/String;

    .line 7
    .line 8
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    .line 10
    invoke-virtual {p3, v0, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;F)F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sget-object v2, Lz3/E;->f:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p3, v2, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;F)F

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    new-instance v1, Lz3/E;

    .line 21
    .line 22
    invoke-direct {v1, v0, p3}, Lz3/E;-><init>(FF)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    new-instance p3, LG8/r;

    .line 26
    .line 27
    const/4 v0, 0x5

    .line 28
    invoke-direct {p3, v1, v0}, LG8/r;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p3}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    const/16 v0, 0xd

    .line 36
    .line 37
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception p0

    .line 42
    const-string p1, "Ignoring malformed Bundle for PlaybackParameters"

    .line 43
    .line 44
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void
.end method

.method public final O0(LJ4/q;II)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-gez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, LJ4/s3;

    .line 7
    .line 8
    invoke-direct {v0, p0, p3}, LJ4/s3;-><init>(LJ4/i4;I)V

    .line 9
    .line 10
    .line 11
    new-instance p3, LD9/o;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-direct {p3, v0, v1}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    const/16 v0, 0xa

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public final O3(LJ4/q;IILD9/o;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 2
    .line 3
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2, p3, p4}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final P0(LJ4/q;ILandroid/os/Bundle;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, LJ4/i4;->K1(LJ4/q;ILandroid/os/Bundle;Landroid/os/Bundle;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final P3(LJ4/q2$e;IILJ4/i4$f;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "LJ4/G2;",
            ">(",
            "LJ4/q2$e;",
            "II",
            "LJ4/i4$f<",
            "LZf/q<",
            "Ljava/lang/Void;",
            ">;TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 2
    .line 3
    .line 4
    move-result-wide v1

    .line 5
    :try_start_0
    iget-object v0, p0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    move-object v7, v0

    .line 12
    check-cast v7, LJ4/G2;

    .line 13
    .line 14
    if-eqz v7, :cond_1

    .line 15
    .line 16
    invoke-virtual {v7}, LJ4/G2;->p()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, v7, LJ4/G2;->l:Landroid/os/Handler;

    .line 24
    .line 25
    new-instance v3, LJ4/V3;

    .line 26
    .line 27
    move-object v4, p0

    .line 28
    move-object v5, p1

    .line 29
    move v8, p2

    .line 30
    move v6, p3

    .line 31
    move-object v9, p4

    .line 32
    invoke-direct/range {v3 .. v9}, LJ4/V3;-><init>(LJ4/i4;LJ4/q2$e;ILJ4/G2;ILJ4/i4$f;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0, v3}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    invoke-static {v1, v2}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    move-object p0, v0

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_0
    invoke-static {v1, v2}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :goto_1
    invoke-static {v1, v2}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 50
    .line 51
    .line 52
    throw p0
.end method

.method public final S(LJ4/q;III)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-gez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, LJ4/J3;

    .line 7
    .line 8
    invoke-direct {v0, p3, p4}, LJ4/J3;-><init>(II)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    const/16 p4, 0x21

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public final S3(LJ4/m4;)LJ4/m4;
    .locals 9

    .line 1
    iget-object v0, p1, LJ4/m4;->F:Lz3/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lz3/Q;->a:LUf/E;

    .line 4
    .line 5
    new-instance v1, LUf/B$a;

    .line 6
    .line 7
    const/4 v2, 0x4

    .line 8
    invoke-direct {v1, v2}, LUf/G$a;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LUf/G;->a()LUf/G$a;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    move v4, v3

    .line 17
    :goto_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    if-ge v4, v5, :cond_1

    .line 22
    .line 23
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    check-cast v5, Lz3/Q$a;

    .line 28
    .line 29
    iget-object v5, v5, Lz3/Q$a;->b:Lz3/N;

    .line 30
    .line 31
    iget-object v6, p0, LJ4/i4;->j:LUf/k0;

    .line 32
    .line 33
    invoke-virtual {v6, v5}, LUf/k0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    check-cast v6, Ljava/lang/String;

    .line 38
    .line 39
    if-nez v6, :cond_0

    .line 40
    .line 41
    new-instance v6, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    iget v7, p0, LJ4/i4;->l:I

    .line 47
    .line 48
    add-int/lit8 v8, v7, 0x1

    .line 49
    .line 50
    iput v8, p0, LJ4/i4;->l:I

    .line 51
    .line 52
    sget v8, LC3/d0;->a:I

    .line 53
    .line 54
    const/16 v8, 0x24

    .line 55
    .line 56
    invoke-static {v7, v8}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v7, "-"

    .line 64
    .line 65
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v7, v5, Lz3/N;->b:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    :cond_0
    invoke-virtual {v1, v5, v6}, LUf/B$a;->h(Lz3/N;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v5, v5, Lz3/N;->b:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v2, v5, v6}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 83
    .line 84
    .line 85
    add-int/lit8 v4, v4, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    invoke-virtual {v1}, LUf/B$a;->g()LUf/k0;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iput-object v1, p0, LJ4/i4;->j:LUf/k0;

    .line 93
    .line 94
    invoke-virtual {v2, v3}, LUf/G$a;->a(Z)LUf/m0;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iput-object v1, p0, LJ4/i4;->k:LUf/m0;

    .line 99
    .line 100
    new-instance v1, LUf/E$a;

    .line 101
    .line 102
    invoke-direct {v1}, LUf/E$a;-><init>()V

    .line 103
    .line 104
    .line 105
    :goto_1
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-ge v3, v2, :cond_2

    .line 110
    .line 111
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Lz3/Q$a;

    .line 116
    .line 117
    iget-object v4, v2, Lz3/Q$a;->b:Lz3/N;

    .line 118
    .line 119
    invoke-virtual {p0, v4}, LJ4/i4;->T3(Lz3/N;)Lz3/N;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    new-instance v5, Lz3/Q$a;

    .line 124
    .line 125
    iget-boolean v6, v2, Lz3/Q$a;->c:Z

    .line 126
    .line 127
    iget-object v7, v2, Lz3/Q$a;->d:[I

    .line 128
    .line 129
    iget-object v2, v2, Lz3/Q$a;->e:[Z

    .line 130
    .line 131
    invoke-direct {v5, v4, v6, v7, v2}, Lz3/Q$a;-><init>(Lz3/N;Z[I[Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1, v5}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    add-int/lit8 v3, v3, 0x1

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_2
    new-instance v0, Lz3/Q;

    .line 141
    .line 142
    invoke-virtual {v1}, LUf/E$a;->g()LUf/l0;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-direct {v0, v1}, Lz3/Q;-><init>(LUf/E;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v0}, LJ4/m4;->b(Lz3/Q;)LJ4/m4;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    iget-object v0, p1, LJ4/m4;->G:Lz3/P;

    .line 154
    .line 155
    iget-object v1, v0, Lz3/P;->H:LUf/G;

    .line 156
    .line 157
    invoke-virtual {v1}, LUf/G;->isEmpty()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_3

    .line 162
    .line 163
    return-object p1

    .line 164
    :cond_3
    invoke-virtual {v0}, Lz3/P;->a()Lz3/P$b;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {v1}, Lz3/P$b;->c()Lz3/P$b;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    iget-object v0, v0, Lz3/P;->H:LUf/G;

    .line 173
    .line 174
    invoke-virtual {v0}, LUf/G;->i()LUf/C;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v0}, LUf/C;->r()LUf/z0;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    if-eqz v2, :cond_4

    .line 187
    .line 188
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    check-cast v2, Lz3/O;

    .line 193
    .line 194
    iget-object v3, v2, Lz3/O;->a:Lz3/N;

    .line 195
    .line 196
    invoke-virtual {p0, v3}, LJ4/i4;->T3(Lz3/N;)Lz3/N;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    new-instance v4, Lz3/O;

    .line 201
    .line 202
    iget-object v2, v2, Lz3/O;->b:LUf/E;

    .line 203
    .line 204
    invoke-direct {v4, v3, v2}, Lz3/O;-><init>(Lz3/N;Ljava/util/List;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1, v4}, Lz3/P$b;->a(Lz3/O;)V

    .line 208
    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_4
    invoke-virtual {v1}, Lz3/P$b;->b()Lz3/P;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    invoke-virtual {p1, p0}, LJ4/m4;->o(Lz3/P;)LJ4/m4;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    return-object p0
.end method

.method public final T2(LJ4/q;IILandroid/os/Bundle;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p4, :cond_2

    .line 4
    .line 5
    if-gez p3, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 9
    .line 10
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :try_start_0
    iget v0, p1, LJ4/q2$e;->c:I

    .line 22
    .line 23
    invoke-static {v0, p4}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 24
    .line 25
    .line 26
    move-result-object p4
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    new-instance v0, LJ4/N0;

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    invoke-direct {v0, p4, v1}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    new-instance p4, LJ4/B3;

    .line 34
    .line 35
    invoke-direct {p4, p0, p3}, LJ4/B3;-><init>(LJ4/i4;I)V

    .line 36
    .line 37
    .line 38
    new-instance p3, LJ4/X3;

    .line 39
    .line 40
    invoke-direct {p3, v0, p4}, LJ4/X3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    new-instance p4, LFd/b;

    .line 44
    .line 45
    const/4 v0, 0x4

    .line 46
    invoke-direct {p4, p3, v0}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    const/16 p3, 0x14

    .line 50
    .line 51
    invoke-virtual {p0, p1, p2, p3, p4}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :catch_0
    move-exception p0

    .line 56
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 57
    .line 58
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_0
    return-void
.end method

.method public final T3(Lz3/N;)Lz3/N;
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/i4;->j:LUf/k0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LUf/k0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p1, Lz3/N;->b:Ljava/lang/String;

    .line 12
    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    move v2, v1

    .line 15
    :goto_0
    iget v3, p1, Lz3/N;->a:I

    .line 16
    .line 17
    iget-object v4, p1, Lz3/N;->d:[Lz3/r;

    .line 18
    .line 19
    if-ge v2, v3, :cond_5

    .line 20
    .line 21
    aget-object v5, v4, v2

    .line 22
    .line 23
    iget-object v5, v5, Lz3/r;->m:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v5, :cond_4

    .line 26
    .line 27
    new-array v2, v3, [Lz3/r;

    .line 28
    .line 29
    :goto_1
    iget v3, p1, Lz3/N;->a:I

    .line 30
    .line 31
    if-ge v1, v3, :cond_3

    .line 32
    .line 33
    aget-object v3, v4, v1

    .line 34
    .line 35
    iget-object v5, v3, Lz3/r;->m:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v5, :cond_1

    .line 38
    .line 39
    iget-object v6, p0, LJ4/i4;->k:LUf/m0;

    .line 40
    .line 41
    invoke-virtual {v6, v5}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Ljava/lang/String;

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_1
    const/4 v5, 0x0

    .line 49
    :goto_2
    if-eqz v5, :cond_2

    .line 50
    .line 51
    invoke-virtual {v3}, Lz3/r;->a()Lz3/r$a;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    iput-object v5, v3, Lz3/r$a;->l:Ljava/lang/String;

    .line 56
    .line 57
    new-instance v5, Lz3/r;

    .line 58
    .line 59
    invoke-direct {v5, v3}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 60
    .line 61
    .line 62
    aput-object v5, v2, v1

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_2
    aput-object v3, v2, v1

    .line 66
    .line 67
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    new-instance p0, Lz3/N;

    .line 71
    .line 72
    invoke-direct {p0, v0, v2}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 73
    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_5
    new-instance p0, Lz3/N;

    .line 80
    .line 81
    invoke-direct {p0, v0, v4}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method

.method public final U(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 5
    .line 6
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance v0, LHd/a;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-direct {v0, v1}, LHd/a;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/16 v1, 0xc

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public final U2(LJ4/q;IIII)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-ltz p3, :cond_1

    .line 4
    .line 5
    if-lt p4, p3, :cond_1

    .line 6
    .line 7
    if-gez p5, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/G3;

    .line 11
    .line 12
    invoke-direct {v0, p3, p4, p5}, LJ4/G3;-><init>(III)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    const/16 p4, 0x14

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method

.method public final V(LJ4/q;ILandroid/view/Surface;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/N3;

    .line 5
    .line 6
    invoke-direct {v0, p0, p3}, LJ4/N3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/16 v0, 0x1b

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final X(LJ4/q;II)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const/4 v0, 0x2

    .line 5
    if-eq p3, v0, :cond_1

    .line 6
    .line 7
    if-eqz p3, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p3, v0, :cond_1

    .line 11
    .line 12
    :goto_0
    return-void

    .line 13
    :cond_1
    new-instance v0, LJ4/K3;

    .line 14
    .line 15
    invoke-direct {v0, p3}, LJ4/K3;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    const/16 v0, 0xf

    .line 23
    .line 24
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final X2(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ3/q;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final Y(LJ4/q;ILandroid/os/IBinder;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 7
    .line 8
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :try_start_0
    invoke-static {p3}, Lz3/i;->a(Landroid/os/IBinder;)LUf/E;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 24
    .line 25
    new-instance v0, LUf/E$a;

    .line 26
    .line 27
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ge v1, v2, :cond_2

    .line 36
    .line 37
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    iget v3, p1, LJ4/q2$e;->c:I

    .line 47
    .line 48
    invoke-static {v3, v2}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v1, v1, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 59
    .line 60
    .line 61
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    new-instance v0, LI3/F;

    .line 63
    .line 64
    const/4 v1, 0x3

    .line 65
    invoke-direct {v0, p3, v1}, LI3/F;-><init>(Ljava/lang/Object;I)V

    .line 66
    .line 67
    .line 68
    new-instance p3, LG4/c;

    .line 69
    .line 70
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 71
    .line 72
    .line 73
    new-instance v1, LJ4/X3;

    .line 74
    .line 75
    invoke-direct {v1, v0, p3}, LJ4/X3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    new-instance p3, LFd/b;

    .line 79
    .line 80
    const/4 v0, 0x4

    .line 81
    invoke-direct {p3, v1, v0}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    const/16 v0, 0x14

    .line 85
    .line 86
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :catch_0
    move-exception p0

    .line 91
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 92
    .line 93
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    :goto_1
    return-void
.end method

.method public final a0(LJ4/q;IZ)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/C3;

    .line 5
    .line 6
    invoke-direct {v0, p3}, LJ4/C3;-><init>(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/16 v0, 0x1a

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final b1(LJ4/q;II)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-gez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, LJ4/R3;

    .line 7
    .line 8
    invoke-direct {v0, p3}, LJ4/R3;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    const/16 v0, 0x19

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public final b3(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LG4/I;

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-direct {v0, v1}, LG4/I;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/16 v1, 0x18

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final c1(LJ4/q;ILandroid/os/Bundle;)V
    .locals 12

    .line 1
    iget-object p2, p0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, LJ4/G2;

    .line 8
    .line 9
    if-eqz p1, :cond_3

    .line 10
    .line 11
    if-eqz p3, :cond_3

    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :try_start_0
    iget-object p2, p2, LJ4/G2;->f:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {p3}, LJ4/l;->a(Landroid/os/Bundle;)LJ4/l;

    .line 19
    .line 20
    .line 21
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iget-object v2, p3, LJ4/l;->c:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {v0, p2, v2}, Lcom/apple/android/music/library3/librarypin/o;->e(ILandroid/content/Context;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x1

    .line 37
    if-ne v3, v4, :cond_1

    .line 38
    .line 39
    new-instance p0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string p2, "Ignoring connection from invalid package name "

    .line 42
    .line 43
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p2, " (uid="

    .line 50
    .line 51
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p2, ")"

    .line 58
    .line 59
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 74
    .line 75
    .line 76
    move-result-wide v3

    .line 77
    if-eqz v1, :cond_2

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    iget v1, p3, LJ4/l;->d:I

    .line 81
    .line 82
    :goto_0
    :try_start_1
    new-instance v6, LK4/B$b;

    .line 83
    .line 84
    invoke-direct {v6, v2, v1, v0}, LK4/B$b;-><init>(Ljava/lang/String;II)V

    .line 85
    .line 86
    .line 87
    invoke-static {p2}, LK4/B;->a(Landroid/content/Context;)LK4/B;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p2, v6}, LK4/B;->b(LK4/B$b;)Z

    .line 92
    .line 93
    .line 94
    move-result v9

    .line 95
    new-instance v5, LJ4/q2$e;

    .line 96
    .line 97
    iget v7, p3, LJ4/l;->a:I

    .line 98
    .line 99
    iget v8, p3, LJ4/l;->b:I

    .line 100
    .line 101
    new-instance v10, LJ4/i4$a;

    .line 102
    .line 103
    invoke-direct {v10, p1, v8}, LJ4/i4$a;-><init>(LJ4/q;I)V

    .line 104
    .line 105
    .line 106
    iget-object v11, p3, LJ4/l;->e:Landroid/os/Bundle;

    .line 107
    .line 108
    invoke-direct/range {v5 .. v11}, LJ4/q2$e;-><init>(LK4/B$b;IIZLJ4/q2$d;Landroid/os/Bundle;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, p1, v5}, LJ4/i4;->s(LJ4/q;LJ4/q2$e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    .line 113
    .line 114
    invoke-static {v3, v4}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :catchall_0
    move-exception v0

    .line 119
    move-object p0, v0

    .line 120
    invoke-static {v3, v4}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 121
    .line 122
    .line 123
    throw p0

    .line 124
    :catch_0
    move-exception v0

    .line 125
    move-object p0, v0

    .line 126
    const-string p1, "Ignoring malformed Bundle for ConnectionRequest"

    .line 127
    .line 128
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_3
    :goto_1
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public final d1(LJ4/q;I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 5
    .line 6
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2}, LJ4/i4;->N3(LJ4/q2$e;I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    :goto_0
    return-void
.end method

.method public final e0(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LF9/g;

    .line 5
    .line 6
    const/4 v1, 0x6

    .line 7
    invoke-direct {v0, v1}, LF9/g;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/16 v1, 0x14

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final e1(LJ4/q;ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, LJ4/i4;->f3(LJ4/q;ILandroid/os/Bundle;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final e3(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 5
    .line 6
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance v0, LJ3/v;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, v1}, LJ3/v;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x7

    .line 27
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method public final f0(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ3/G;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, LJ3/G;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x4

    .line 15
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final f1(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 5
    .line 6
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance v0, LA6/m;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x3

    .line 26
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public final f3(LJ4/q;ILandroid/os/Bundle;Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 7
    .line 8
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    :try_start_0
    iget v0, p1, LJ4/q2$e;->c:I

    .line 20
    .line 21
    invoke-static {v0, p3}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 22
    .line 23
    .line 24
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    new-instance v0, LJ4/r3;

    .line 26
    .line 27
    invoke-direct {v0, p3, p4}, LJ4/r3;-><init>(Lz3/w;Z)V

    .line 28
    .line 29
    .line 30
    new-instance p3, LJ3/r;

    .line 31
    .line 32
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance p4, LJ4/x2;

    .line 36
    .line 37
    invoke-direct {p4, v0, p3}, LJ4/x2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance p3, LFd/b;

    .line 41
    .line 42
    const/4 v0, 0x4

    .line 43
    invoke-direct {p3, p4, v0}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    const/16 p4, 0x1f

    .line 47
    .line 48
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catch_0
    move-exception p0

    .line 53
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 54
    .line 55
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    :goto_0
    return-void
.end method

.method public final g3(LJ4/q;IF)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    cmpl-float v0, p3, v0

    .line 5
    .line 6
    if-gtz v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, LJ4/u3;

    .line 10
    .line 11
    invoke-direct {v0, p3}, LJ4/u3;-><init>(F)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    const/16 v0, 0xd

    .line 19
    .line 20
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public final i0(LJ4/q;ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 7
    .line 8
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    :try_start_0
    iget v0, p1, LJ4/q2$e;->c:I

    .line 20
    .line 21
    invoke-static {v0, p3}, Lz3/y;->b(ILandroid/os/Bundle;)Lz3/y;

    .line 22
    .line 23
    .line 24
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    new-instance v0, LC2/c;

    .line 26
    .line 27
    const/4 v1, 0x5

    .line 28
    invoke-direct {v0, p3, v1}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    const/16 v0, 0x13

    .line 36
    .line 37
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception p0

    .line 42
    const-string p1, "Ignoring malformed Bundle for MediaMetadata"

    .line 43
    .line 44
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

.method public final j0(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 5
    .line 6
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance v0, LJ4/w1;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public final k2(LJ4/q;IZ)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/M3;

    .line 5
    .line 6
    invoke-direct {v0, p3}, LJ4/M3;-><init>(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/16 v0, 0xe

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final l2(LJ4/q;ILandroid/os/IBinder;IJ)V
    .locals 4

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p3, :cond_3

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p4, v0, :cond_0

    .line 7
    .line 8
    if-gez p4, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 12
    .line 13
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :try_start_0
    invoke-static {p3}, Lz3/i;->a(Landroid/os/IBinder;)LUf/E;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 29
    .line 30
    new-instance v0, LUf/E$a;

    .line 31
    .line 32
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    :goto_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-ge v1, v2, :cond_2

    .line 41
    .line 42
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    iget v3, p1, LJ4/q2$e;->c:I

    .line 52
    .line 53
    invoke-static {v3, v2}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v1, v1, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 64
    .line 65
    .line 66
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    new-instance v0, LJ4/H3;

    .line 68
    .line 69
    invoke-direct {v0, p3, p4, p5, p6}, LJ4/H3;-><init>(LUf/l0;IJ)V

    .line 70
    .line 71
    .line 72
    new-instance p3, LJ3/r;

    .line 73
    .line 74
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 75
    .line 76
    .line 77
    new-instance p4, LJ4/x2;

    .line 78
    .line 79
    invoke-direct {p4, v0, p3}, LJ4/x2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance p3, LFd/b;

    .line 83
    .line 84
    const/4 p5, 0x4

    .line 85
    invoke-direct {p3, p4, p5}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 86
    .line 87
    .line 88
    const/16 p4, 0x14

    .line 89
    .line 90
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :catch_0
    move-exception p0

    .line 95
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 96
    .line 97
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    :goto_1
    return-void
.end method

.method public final p0(LJ4/q;ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-static {p3}, Lz3/P;->b(Landroid/os/Bundle;)Lz3/P;

    .line 7
    .line 8
    .line 9
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    new-instance v0, LJ4/N;

    .line 11
    .line 12
    invoke-direct {v0, p0, p3}, LJ4/N;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    const/16 v0, 0x1d

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catch_0
    move-exception p0

    .line 26
    const-string p1, "Ignoring malformed Bundle for TrackSelectionParameters"

    .line 27
    .line 28
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public final p1(LJ4/q;II)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/E3;

    .line 5
    .line 6
    invoke-direct {v0, p3}, LJ4/E3;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/16 v0, 0x22

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final p3(LJ4/q;II)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/A3;

    .line 5
    .line 6
    invoke-direct {v0, p3}, LJ4/A3;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/16 v0, 0x22

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final q1(LJ4/q;IILandroid/os/IBinder;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p4, :cond_3

    .line 4
    .line 5
    if-gez p3, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 9
    .line 10
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :try_start_0
    invoke-static {p4}, Lz3/i;->a(Landroid/os/IBinder;)LUf/E;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 26
    .line 27
    new-instance v0, LUf/E$a;

    .line 28
    .line 29
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    :goto_0
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-ge v1, v2, :cond_2

    .line 38
    .line 39
    invoke-interface {p4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Landroid/os/Bundle;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    iget v3, p1, LJ4/q2$e;->c:I

    .line 49
    .line 50
    invoke-static {v3, v2}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    add-int/lit8 v1, v1, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 61
    .line 62
    .line 63
    move-result-object p4
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    new-instance v0, LG8/s;

    .line 65
    .line 66
    const/4 v1, 0x3

    .line 67
    invoke-direct {v0, p4, v1}, LG8/s;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    new-instance p4, LJ4/D3;

    .line 71
    .line 72
    invoke-direct {p4, p0, p3}, LJ4/D3;-><init>(LJ4/i4;I)V

    .line 73
    .line 74
    .line 75
    new-instance p3, LJ4/X3;

    .line 76
    .line 77
    invoke-direct {p3, v0, p4}, LJ4/X3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance p4, LFd/b;

    .line 81
    .line 82
    const/4 v0, 0x4

    .line 83
    invoke-direct {p4, p3, v0}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 84
    .line 85
    .line 86
    const/16 p3, 0x14

    .line 87
    .line 88
    invoke-virtual {p0, p1, p2, p3, p4}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :catch_0
    move-exception p0

    .line 93
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 94
    .line 95
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    :goto_1
    return-void
.end method

.method public final s(LJ4/q;LJ4/q2$e;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LJ4/G2;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, LJ4/G2;->p()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v1, p0, LJ4/i4;->i:Ljava/util/Set;

    .line 21
    .line 22
    invoke-interface {v1, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    new-instance v1, LJ4/F3;

    .line 26
    .line 27
    invoke-direct {v1, p0, p2, v0, p1}, LJ4/F3;-><init>(LJ4/i4;LJ4/q2$e;LJ4/G2;LJ4/q;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 31
    .line 32
    invoke-static {p0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    :goto_0
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final s3(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LA/e;

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-direct {v0, v1}, LA/e;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/16 v1, 0x18

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final t1(LJ4/q;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LHd/w;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, v1}, LHd/w;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/16 v1, 0x1a

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2, v1, v0}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final t2(LJ4/q;IJ)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/S3;

    .line 5
    .line 6
    invoke-direct {v0, p3, p4}, LJ4/S3;-><init>(J)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/4 p4, 0x5

    .line 14
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final u1(LJ4/q;ILandroid/os/Bundle;Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-static {p3}, Lz3/f;->a(Landroid/os/Bundle;)Lz3/f;

    .line 7
    .line 8
    .line 9
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    new-instance v0, LJ4/L3;

    .line 11
    .line 12
    invoke-direct {v0, p3, p4}, LJ4/L3;-><init>(Lz3/f;Z)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    const/16 p4, 0x23

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catch_0
    move-exception p0

    .line 26
    const-string p1, "Ignoring malformed Bundle for AudioAttributes"

    .line 27
    .line 28
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public final x2(LJ4/q;III)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/y3;

    .line 5
    .line 6
    invoke-direct {v0, p0, p3, p4}, LJ4/y3;-><init>(LJ4/i4;II)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/16 p4, 0x1b

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, p4, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final y0(LJ4/q;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    :try_start_0
    iget-object v2, p0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, LJ4/G2;

    .line 15
    .line 16
    if-eqz v2, :cond_3

    .line 17
    .line 18
    invoke-virtual {v2}, LJ4/G2;->p()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget-object v3, p0, LJ4/i4;->h:LJ4/k;

    .line 26
    .line 27
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v3, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    iget-object v2, v2, LJ4/G2;->l:Landroid/os/Handler;

    .line 38
    .line 39
    new-instance v3, LC3/k0;

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    invoke-direct {v3, p0, v4, p1}, LC3/k0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2, v3}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    :goto_0
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    :goto_1
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :goto_2
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 60
    .line 61
    .line 62
    throw p0
.end method

.method public final y2(LJ4/q;IF)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    cmpl-float v0, p3, v0

    .line 5
    .line 6
    if-ltz v0, :cond_1

    .line 7
    .line 8
    const/high16 v0, 0x3f800000    # 1.0f

    .line 9
    .line 10
    cmpg-float v0, p3, v0

    .line 11
    .line 12
    if-lez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, LJ4/r0;

    .line 16
    .line 17
    invoke-direct {v0, p3}, LJ4/r0;-><init>(F)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    const/16 v0, 0x18

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2, v0, p3}, LJ4/i4;->O3(LJ4/q;IILD9/o;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public final z2(LJ4/q;ILandroid/os/Bundle;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto :goto_3

    .line 6
    :cond_0
    :try_start_0
    invoke-static {p3}, LJ4/v4;->a(Landroid/os/Bundle;)LJ4/v4;

    .line 7
    .line 8
    .line 9
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    :try_start_1
    iget-object p0, p0, LJ4/i4;->h:LJ4/k;

    .line 15
    .line 16
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v2, p0, LJ4/k;->a:Ljava/lang/Object;

    .line 21
    .line 22
    monitor-enter v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    :try_start_2
    invoke-virtual {p0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    iget-object p0, p0, LJ4/k;->c:LF/a;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, LJ4/k$b;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move-object p0, v3

    .line 42
    :goto_0
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    :try_start_3
    iget-object v3, p0, LJ4/k$b;->b:LJ4/q4;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 46
    .line 47
    :cond_2
    if-nez v3, :cond_3

    .line 48
    .line 49
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_3
    :try_start_4
    invoke-virtual {v3, p2, p3}, LJ4/q4;->d(ILjava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 54
    .line 55
    .line 56
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catchall_1
    move-exception p0

    .line 61
    goto :goto_2

    .line 62
    :goto_1
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 63
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 64
    :goto_2
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :catch_0
    move-exception p0

    .line 69
    const-string p1, "Ignoring malformed Bundle for SessionResult"

    .line 70
    .line 71
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    :goto_3
    return-void
.end method
