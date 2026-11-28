.class public final Landroidx/media3/exoplayer/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;
.implements LR3/u$a;
.implements Landroidx/media3/exoplayer/i$a;
.implements LX3/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/d$e;,
        Landroidx/media3/exoplayer/d$g;,
        Landroidx/media3/exoplayer/d$b;,
        Landroidx/media3/exoplayer/d$c;,
        Landroidx/media3/exoplayer/d$d;,
        Landroidx/media3/exoplayer/d$f;
    }
.end annotation


# static fields
.field public static final J0:J


# instance fields
.field public A0:J

.field public B0:I

.field public C0:Z

.field public D0:LI3/k;

.field public E0:J

.field public F0:Landroidx/media3/exoplayer/ExoPlayer$c;

.field public G0:J

.field public final H:Z

.field public H0:Z

.field public I0:F

.field public final L:LI3/h;

.field public final M:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/d$d;",
            ">;"
        }
    .end annotation
.end field

.field public final Q:LC3/Q;

.field public final T:LI3/v;

.field public final U:Landroidx/media3/exoplayer/g;

.field public final V:Landroidx/media3/exoplayer/h;

.field public final W:LI3/g;

.field public final X:J

.field public final Y:LJ3/R0;

.field public final Z:LJ3/a;

.field public final a:[LI3/x0;

.field public final a0:LC3/t;

.field public final b:[Landroidx/media3/exoplayer/k;

.field public final b0:Z

.field public final c:[Z

.field public final c0:LA3/g;

.field public final d:LU3/v;

.field public final d0:Z

.field public final e:LU3/w;

.field public e0:LI3/A0;

.field public final f:Landroidx/media3/exoplayer/e;

.field public f0:LI3/z0;

.field public final g:LV3/d;

.field public g0:Z

.field public final h:LC3/t;

.field public h0:Z

.field public i0:Landroidx/media3/exoplayer/d$g;

.field public final j:LI3/t0;

.field public j0:I

.field public final k:Landroid/os/Looper;

.field public k0:LI3/s0;

.field public final l:Lz3/M$d;

.field public l0:Landroidx/media3/exoplayer/d$e;

.field public m0:Z

.field public n0:Z

.field public o0:Z

.field public p0:Z

.field public q0:J

.field public r0:Z

.field public s0:I

.field public t0:Z

.field public u0:Z

.field public v0:Z

.field public w0:Z

.field public final x:Lz3/M$b;

.field public x0:I

.field public final y:J

.field public y0:Landroidx/media3/exoplayer/d$g;

.field public z0:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x2710

    .line 2
    .line 3
    invoke-static {v0, v1}, LC3/d0;->e0(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sput-wide v0, Landroidx/media3/exoplayer/d;->J0:J

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;[Landroidx/media3/exoplayer/j;[Landroidx/media3/exoplayer/j;LU3/v;LU3/w;Landroidx/media3/exoplayer/e;LV3/d;IZLJ3/a;LI3/A0;LI3/g;JLandroid/os/Looper;LC3/Q;LI3/v;LJ3/R0;LX3/n;Z)V
    .locals 14

    move-object/from16 v0, p2

    move-object/from16 v1, p4

    move-object/from16 v2, p7

    move-object/from16 v3, p10

    move-object/from16 v4, p16

    move-object/from16 v5, p18

    sget-object v6, Landroidx/media3/exoplayer/ExoPlayer$c;->a:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    iput-wide v7, p0, Landroidx/media3/exoplayer/d;->G0:J

    move-object/from16 v9, p17

    .line 3
    iput-object v9, p0, Landroidx/media3/exoplayer/d;->T:LI3/v;

    .line 4
    iput-object v1, p0, Landroidx/media3/exoplayer/d;->d:LU3/v;

    move-object/from16 v9, p5

    .line 5
    iput-object v9, p0, Landroidx/media3/exoplayer/d;->e:LU3/w;

    move-object/from16 v10, p6

    .line 6
    iput-object v10, p0, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 7
    iput-object v2, p0, Landroidx/media3/exoplayer/d;->g:LV3/d;

    move/from16 v11, p8

    .line 8
    iput v11, p0, Landroidx/media3/exoplayer/d;->s0:I

    move/from16 v11, p9

    .line 9
    iput-boolean v11, p0, Landroidx/media3/exoplayer/d;->t0:Z

    move-object/from16 v11, p11

    .line 10
    iput-object v11, p0, Landroidx/media3/exoplayer/d;->e0:LI3/A0;

    move-object/from16 v11, p12

    .line 11
    iput-object v11, p0, Landroidx/media3/exoplayer/d;->W:LI3/g;

    move-wide/from16 v11, p13

    .line 12
    iput-wide v11, p0, Landroidx/media3/exoplayer/d;->X:J

    const/4 v11, 0x0

    .line 13
    iput-boolean v11, p0, Landroidx/media3/exoplayer/d;->n0:Z

    .line 14
    iput-object v4, p0, Landroidx/media3/exoplayer/d;->Q:LC3/Q;

    .line 15
    iput-object v5, p0, Landroidx/media3/exoplayer/d;->Y:LJ3/R0;

    .line 16
    iput-object v6, p0, Landroidx/media3/exoplayer/d;->F0:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 17
    iput-object v3, p0, Landroidx/media3/exoplayer/d;->Z:LJ3/a;

    const/high16 v6, 0x3f800000    # 1.0f

    .line 18
    iput v6, p0, Landroidx/media3/exoplayer/d;->I0:F

    .line 19
    sget-object v6, LI3/z0;->b:LI3/z0;

    iput-object v6, p0, Landroidx/media3/exoplayer/d;->f0:LI3/z0;

    move/from16 v6, p20

    .line 20
    iput-boolean v6, p0, Landroidx/media3/exoplayer/d;->d0:Z

    .line 21
    iput-wide v7, p0, Landroidx/media3/exoplayer/d;->E0:J

    .line 22
    iput-wide v7, p0, Landroidx/media3/exoplayer/d;->q0:J

    .line 23
    invoke-interface {v10}, Landroidx/media3/exoplayer/e;->getBackBufferDurationUs()J

    move-result-wide v6

    iput-wide v6, p0, Landroidx/media3/exoplayer/d;->y:J

    .line 24
    invoke-interface {v10}, Landroidx/media3/exoplayer/e;->retainBackBufferFromKeyframe()Z

    move-result v6

    iput-boolean v6, p0, Landroidx/media3/exoplayer/d;->H:Z

    .line 25
    sget-object v6, Lz3/M;->a:Lz3/M$a;

    .line 26
    invoke-static {v9}, LI3/s0;->k(LU3/w;)LI3/s0;

    move-result-object v6

    iput-object v6, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 27
    new-instance v7, Landroidx/media3/exoplayer/d$e;

    invoke-direct {v7, v6}, Landroidx/media3/exoplayer/d$e;-><init>(LI3/s0;)V

    iput-object v7, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 28
    array-length v6, v0

    new-array v6, v6, [Landroidx/media3/exoplayer/k;

    iput-object v6, p0, Landroidx/media3/exoplayer/d;->b:[Landroidx/media3/exoplayer/k;

    .line 29
    array-length v6, v0

    new-array v6, v6, [Z

    iput-object v6, p0, Landroidx/media3/exoplayer/d;->c:[Z

    .line 30
    invoke-virtual {v1}, LU3/v;->b()Landroidx/media3/exoplayer/k$a;

    move-result-object v6

    .line 31
    array-length v7, v0

    new-array v7, v7, [LI3/x0;

    iput-object v7, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    move v7, v11

    move v8, v7

    .line 32
    :goto_0
    array-length v9, v0

    const/4 v10, 0x1

    if-ge v7, v9, :cond_2

    .line 33
    aget-object v9, v0, v7

    invoke-interface {v9, v7, v5, v4}, Landroidx/media3/exoplayer/j;->m(ILJ3/R0;LC3/Q;)V

    .line 34
    iget-object v9, p0, Landroidx/media3/exoplayer/d;->b:[Landroidx/media3/exoplayer/k;

    aget-object v12, v0, v7

    invoke-interface {v12}, Landroidx/media3/exoplayer/j;->getCapabilities()Landroidx/media3/exoplayer/a;

    move-result-object v12

    aput-object v12, v9, v7

    if-eqz v6, :cond_0

    .line 35
    iget-object v9, p0, Landroidx/media3/exoplayer/d;->b:[Landroidx/media3/exoplayer/k;

    aget-object v9, v9, v7

    check-cast v9, Landroidx/media3/exoplayer/a;

    .line 36
    iget-object v12, v9, Landroidx/media3/exoplayer/a;->a:Ljava/lang/Object;

    .line 37
    monitor-enter v12

    .line 38
    :try_start_0
    iput-object v6, v9, Landroidx/media3/exoplayer/a;->T:Landroidx/media3/exoplayer/k$a;

    .line 39
    monitor-exit v12

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object p0, v0

    monitor-exit v12
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    .line 40
    :cond_0
    :goto_1
    aget-object v9, p3, v7

    if-eqz v9, :cond_1

    .line 41
    invoke-interface {v9, v7, v5, v4}, Landroidx/media3/exoplayer/j;->m(ILJ3/R0;LC3/Q;)V

    move v8, v10

    .line 42
    :cond_1
    iget-object v9, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    new-instance v10, LI3/x0;

    aget-object v12, v0, v7

    aget-object v13, p3, v7

    invoke-direct {v10, v12, v13, v7}, LI3/x0;-><init>(Landroidx/media3/exoplayer/j;Landroidx/media3/exoplayer/j;I)V

    aput-object v10, v9, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    .line 43
    :cond_2
    iput-boolean v8, p0, Landroidx/media3/exoplayer/d;->b0:Z

    .line 44
    new-instance v0, LI3/h;

    invoke-direct {v0, p0, v4}, LI3/h;-><init>(Landroidx/media3/exoplayer/d;LC3/Q;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 45
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/d;->M:Ljava/util/ArrayList;

    .line 46
    new-instance v0, Lz3/M$d;

    invoke-direct {v0}, Lz3/M$d;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/d;->l:Lz3/M$d;

    .line 47
    new-instance v0, Lz3/M$b;

    invoke-direct {v0}, Lz3/M$b;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 48
    iget-object v0, v1, LU3/v;->a:Landroidx/media3/exoplayer/d;

    if-nez v0, :cond_3

    move v0, v10

    goto :goto_2

    :cond_3
    move v0, v11

    :goto_2
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 49
    iput-object p0, v1, LU3/v;->a:Landroidx/media3/exoplayer/d;

    .line 50
    iput-object v2, v1, LU3/v;->b:LV3/d;

    .line 51
    iput-boolean v10, p0, Landroidx/media3/exoplayer/d;->C0:Z

    const/4 v0, 0x0

    move-object/from16 v1, p15

    .line 52
    invoke-virtual {v4, v1, v0}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/d;->a0:LC3/t;

    .line 53
    new-instance v1, Landroidx/media3/exoplayer/g;

    new-instance v2, LI3/W;

    const/4 v6, 0x0

    invoke-direct {v2, p0, v6}, LI3/W;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v1, v3, v0, v2}, Landroidx/media3/exoplayer/g;-><init>(LJ3/a;LC3/t;LI3/W;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 54
    new-instance v1, Landroidx/media3/exoplayer/h;

    invoke-direct {v1, p0, v3, v0, v5}, Landroidx/media3/exoplayer/h;-><init>(Landroidx/media3/exoplayer/d;LJ3/a;LC3/t;LJ3/R0;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 55
    new-instance v0, LI3/t0;

    invoke-direct {v0}, LI3/t0;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/d;->j:LI3/t0;

    .line 56
    iget-object v1, v0, LI3/t0;->a:Ljava/lang/Object;

    .line 57
    monitor-enter v1

    .line 58
    :try_start_1
    iget-object v2, v0, LI3/t0;->b:Landroid/os/Looper;

    if-nez v2, :cond_5

    .line 59
    iget v2, v0, LI3/t0;->d:I

    if-nez v2, :cond_4

    iget-object v2, v0, LI3/t0;->c:Landroid/os/HandlerThread;

    if-nez v2, :cond_4

    move v11, v10

    goto :goto_3

    :catchall_1
    move-exception v0

    move-object p0, v0

    goto :goto_4

    :cond_4
    :goto_3
    invoke-static {v11}, LF3/m;->y(Z)V

    .line 60
    new-instance v2, Landroid/os/HandlerThread;

    const-string v3, "ExoPlayer:Playback"

    const/16 v5, -0x10

    invoke-direct {v2, v3, v5}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    iput-object v2, v0, LI3/t0;->c:Landroid/os/HandlerThread;

    .line 61
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 62
    iget-object v2, v0, LI3/t0;->c:Landroid/os/HandlerThread;

    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v2

    iput-object v2, v0, LI3/t0;->b:Landroid/os/Looper;

    .line 63
    :cond_5
    iget v2, v0, LI3/t0;->d:I

    add-int/2addr v2, v10

    iput v2, v0, LI3/t0;->d:I

    .line 64
    iget-object v0, v0, LI3/t0;->b:Landroid/os/Looper;

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    iput-object v0, p0, Landroidx/media3/exoplayer/d;->k:Landroid/os/Looper;

    .line 66
    invoke-virtual {v4, v0, p0}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 67
    new-instance v2, LA3/g;

    invoke-direct {v2, p1, v0, p0}, LA3/g;-><init>(Landroid/content/Context;Landroid/os/Looper;Landroidx/media3/exoplayer/d;)V

    iput-object v2, p0, Landroidx/media3/exoplayer/d;->c0:LA3/g;

    .line 68
    new-instance v0, LI3/X;

    move-object/from16 v2, p19

    invoke-direct {v0, p0, v2}, LI3/X;-><init>(Landroidx/media3/exoplayer/d;LX3/n;)V

    const/16 v2, 0x23

    .line 69
    invoke-virtual {v1, v2, v0}, LC3/S;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    move-result-object v0

    .line 70
    invoke-virtual {v0}, LC3/S$a;->b()V

    .line 71
    new-instance v0, LI3/Y;

    invoke-direct {v0, p0}, LI3/Y;-><init>(Landroidx/media3/exoplayer/d;)V

    const/16 p0, 0x27

    .line 72
    invoke-virtual {v1, p0, v0}, LC3/S;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    move-result-object p0

    .line 73
    invoke-virtual {p0}, LC3/S$a;->b()V

    return-void

    .line 74
    :goto_4
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p0
.end method

.method public static S(Lz3/M;Landroidx/media3/exoplayer/d$g;ZIZLz3/M$d;Lz3/M$b;)Landroid/util/Pair;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/M;",
            "Landroidx/media3/exoplayer/d$g;",
            "ZIZ",
            "Lz3/M$d;",
            "Lz3/M$b;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Object;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/d$g;->a:Lz3/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz3/M;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_2

    .line 10
    .line 11
    :cond_0
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move-object v2, p0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move-object v2, v0

    .line 20
    :goto_0
    :try_start_0
    iget v5, p1, Landroidx/media3/exoplayer/d$g;->b:I

    .line 21
    .line 22
    iget-wide v6, p1, Landroidx/media3/exoplayer/d$g;->c:J

    .line 23
    .line 24
    move-object v3, p5

    .line 25
    move-object v4, p6

    .line 26
    invoke-virtual/range {v2 .. v7}, Lz3/M;->i(Lz3/M$d;Lz3/M$b;IJ)Landroid/util/Pair;

    .line 27
    .line 28
    .line 29
    move-result-object p5
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    move-object v5, v4

    .line 31
    move-object v4, v3

    .line 32
    invoke-virtual {p0, v2}, Lz3/M;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p6

    .line 36
    if-eqz p6, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object p6, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {p0, p6}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 42
    .line 43
    .line 44
    move-result p6

    .line 45
    const/4 v0, -0x1

    .line 46
    if-eq p6, v0, :cond_4

    .line 47
    .line 48
    iget-object p2, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-virtual {v2, p2, v5}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iget-boolean p2, p2, Lz3/M$b;->f:Z

    .line 55
    .line 56
    if-eqz p2, :cond_3

    .line 57
    .line 58
    iget p2, v5, Lz3/M$b;->c:I

    .line 59
    .line 60
    const-wide/16 p3, 0x0

    .line 61
    .line 62
    invoke-virtual {v2, p2, v4, p3, p4}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    iget p2, p2, Lz3/M$d;->o:I

    .line 67
    .line 68
    iget-object p3, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-virtual {v2, p3}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    if-ne p2, p3, :cond_3

    .line 75
    .line 76
    iget-object p2, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-virtual {p0, p2, v5}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    iget v6, p2, Lz3/M$b;->c:I

    .line 83
    .line 84
    iget-wide v7, p1, Landroidx/media3/exoplayer/d$g;->c:J

    .line 85
    .line 86
    move-object v3, p0

    .line 87
    invoke-virtual/range {v3 .. v8}, Lz3/M;->i(Lz3/M$d;Lz3/M$b;IJ)Landroid/util/Pair;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_3
    :goto_1
    return-object p5

    .line 93
    :cond_4
    move-object v3, p0

    .line 94
    if-eqz p2, :cond_5

    .line 95
    .line 96
    iget-object p0, p5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 97
    .line 98
    move p2, p3

    .line 99
    move p3, p4

    .line 100
    move-object p5, v2

    .line 101
    move-object p6, v3

    .line 102
    move-object p1, v5

    .line 103
    move-object p4, p0

    .line 104
    move-object p0, v4

    .line 105
    invoke-static/range {p0 .. p6}, Landroidx/media3/exoplayer/d;->T(Lz3/M$d;Lz3/M$b;IZLjava/lang/Object;Lz3/M;Lz3/M;)I

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    if-eq v6, v0, :cond_5

    .line 110
    .line 111
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    invoke-virtual/range {v3 .. v8}, Lz3/M;->i(Lz3/M$d;Lz3/M$b;IJ)Landroid/util/Pair;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :catch_0
    :cond_5
    :goto_2
    const/4 p0, 0x0

    .line 122
    return-object p0
.end method

.method public static T(Lz3/M$d;Lz3/M$b;IZLjava/lang/Object;Lz3/M;Lz3/M;)I
    .locals 12

    .line 1
    move-object v3, p0

    .line 2
    move-object v2, p1

    .line 3
    move-object/from16 v0, p4

    .line 4
    .line 5
    move-object/from16 v1, p5

    .line 6
    .line 7
    move-object/from16 v6, p6

    .line 8
    .line 9
    invoke-virtual {v1, v0, p1}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    iget v4, v4, Lz3/M$b;->c:I

    .line 14
    .line 15
    const-wide/16 v7, 0x0

    .line 16
    .line 17
    invoke-virtual {v1, v4, p0, v7, v8}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    iget-object v4, v4, Lz3/M$d;->a:Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    move v5, v9

    .line 25
    :goto_0
    invoke-virtual {v6}, Lz3/M;->o()I

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    if-ge v5, v10, :cond_1

    .line 30
    .line 31
    invoke-virtual {v6, v5, p0, v7, v8}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 32
    .line 33
    .line 34
    move-result-object v10

    .line 35
    iget-object v10, v10, Lz3/M$d;->a:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-virtual {v10, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v10

    .line 41
    if-eqz v10, :cond_0

    .line 42
    .line 43
    return v5

    .line 44
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {v1, v0}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {v1}, Lz3/M;->h()I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    const/4 v8, -0x1

    .line 56
    move v11, v8

    .line 57
    move v10, v9

    .line 58
    :goto_1
    if-ge v10, v7, :cond_3

    .line 59
    .line 60
    if-ne v11, v8, :cond_3

    .line 61
    .line 62
    move-object v4, v1

    .line 63
    move v1, v0

    .line 64
    move-object v0, v4

    .line 65
    move v4, p2

    .line 66
    move v5, p3

    .line 67
    invoke-virtual/range {v0 .. v5}, Lz3/M;->d(ILz3/M$b;Lz3/M$d;IZ)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-ne v1, v8, :cond_2

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_2
    invoke-virtual {v0, v1}, Lz3/M;->l(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v6, v3}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    add-int/lit8 v10, v10, 0x1

    .line 83
    .line 84
    move v3, v1

    .line 85
    move-object v1, v0

    .line 86
    move v0, v3

    .line 87
    move-object v3, p0

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    :goto_2
    if-ne v11, v8, :cond_4

    .line 90
    .line 91
    return v8

    .line 92
    :cond_4
    invoke-virtual {v6, v11, p1, v9}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget v0, v0, Lz3/M$b;->c:I

    .line 97
    .line 98
    return v0
.end method

.method public static z(LI3/d0;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_4

    .line 3
    .line 4
    :try_start_0
    iget-object v1, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iget-boolean v2, p0, LI3/d0;->e:Z

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    invoke-interface {v1}, LR3/u;->maybeThrowPrepareError()V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v2, p0, LI3/d0;->c:[LR3/J;

    .line 15
    .line 16
    array-length v3, v2

    .line 17
    move v4, v0

    .line 18
    :goto_0
    if-ge v4, v3, :cond_2

    .line 19
    .line 20
    aget-object v5, v2, v4

    .line 21
    .line 22
    if-eqz v5, :cond_1

    .line 23
    .line 24
    invoke-interface {v5}, LR3/J;->maybeThrowError()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    :goto_1
    iget-boolean p0, p0, LI3/d0;->e:Z

    .line 31
    .line 32
    if-nez p0, :cond_3

    .line 33
    .line 34
    const-wide/16 v1, 0x0

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_3
    invoke-interface {v1}, LR3/K;->getNextLoadPositionUs()J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    :goto_2
    const-wide/high16 v3, -0x8000000000000000L

    .line 42
    .line 43
    cmp-long p0, v1, v3

    .line 44
    .line 45
    if-eqz p0, :cond_4

    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :catch_0
    :cond_4
    return v0
.end method


# virtual methods
.method public final A(ILR3/v$b;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_6

    .line 7
    .line 8
    iget-object v1, v1, LI3/d0;->g:LI3/e0;

    .line 9
    .line 10
    iget-object v1, v1, LI3/e0;->a:LR3/v$b;

    .line 11
    .line 12
    invoke-virtual {v1, p2}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-nez p2, :cond_0

    .line 17
    .line 18
    goto :goto_4

    .line 19
    :cond_0
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 20
    .line 21
    aget-object p0, p0, p1

    .line 22
    .line 23
    iget-object p1, v0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 24
    .line 25
    iget p2, p0, LI3/x0;->d:I

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    const/4 v1, 0x1

    .line 29
    if-eq p2, v0, :cond_2

    .line 30
    .line 31
    const/4 v0, 0x4

    .line 32
    if-ne p2, v0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move p2, v2

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    :goto_0
    move p2, v1

    .line 38
    :goto_1
    if-eqz p2, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0, p1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iget-object v0, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 45
    .line 46
    if-ne p2, v0, :cond_3

    .line 47
    .line 48
    move p2, v1

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    move p2, v2

    .line 51
    :goto_2
    iget v0, p0, LI3/x0;->d:I

    .line 52
    .line 53
    const/4 v3, 0x3

    .line 54
    if-ne v0, v3, :cond_4

    .line 55
    .line 56
    invoke-virtual {p0, p1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object p0, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 61
    .line 62
    if-ne p1, p0, :cond_4

    .line 63
    .line 64
    move p0, v1

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    move p0, v2

    .line 67
    :goto_3
    if-nez p2, :cond_5

    .line 68
    .line 69
    if-eqz p0, :cond_6

    .line 70
    .line 71
    :cond_5
    return v1

    .line 72
    :cond_6
    :goto_4
    return v2
.end method

.method public final A0(IIIZ)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    move p4, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p4, v2

    .line 11
    :goto_0
    const/4 v3, 0x2

    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    move p3, v3

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    if-ne p3, v3, :cond_2

    .line 17
    .line 18
    move p3, v1

    .line 19
    :cond_2
    :goto_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/d;->g0:Z

    .line 20
    .line 21
    if-nez p1, :cond_3

    .line 22
    .line 23
    move p2, v1

    .line 24
    goto :goto_2

    .line 25
    :cond_3
    if-ne p2, v1, :cond_5

    .line 26
    .line 27
    if-eqz v0, :cond_4

    .line 28
    .line 29
    const/4 p2, 0x4

    .line 30
    goto :goto_2

    .line 31
    :cond_4
    move p2, v2

    .line 32
    :cond_5
    :goto_2
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 33
    .line 34
    iget-boolean v0, p1, LI3/s0;->l:Z

    .line 35
    .line 36
    if-ne v0, p4, :cond_6

    .line 37
    .line 38
    iget v0, p1, LI3/s0;->n:I

    .line 39
    .line 40
    if-ne v0, p2, :cond_6

    .line 41
    .line 42
    iget v0, p1, LI3/s0;->m:I

    .line 43
    .line 44
    if-ne v0, p3, :cond_6

    .line 45
    .line 46
    goto :goto_5

    .line 47
    :cond_6
    invoke-virtual {p1, p3, p2, p4}, LI3/s0;->e(IIZ)LI3/s0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 52
    .line 53
    invoke-virtual {p0, v2, v2}, Landroidx/media3/exoplayer/d;->D0(ZZ)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 57
    .line 58
    iget-object p2, p1, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 59
    .line 60
    :goto_3
    if-eqz p2, :cond_9

    .line 61
    .line 62
    iget-object p3, p2, LI3/d0;->o:LU3/w;

    .line 63
    .line 64
    iget-object p3, p3, LU3/w;->c:[LU3/q;

    .line 65
    .line 66
    array-length v0, p3

    .line 67
    move v4, v2

    .line 68
    :goto_4
    if-ge v4, v0, :cond_8

    .line 69
    .line 70
    aget-object v5, p3, v4

    .line 71
    .line 72
    if-eqz v5, :cond_7

    .line 73
    .line 74
    invoke-interface {v5, p4}, LU3/q;->e(Z)V

    .line 75
    .line 76
    .line 77
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_8
    iget-object p2, p2, LI3/d0;->m:LI3/d0;

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->r0()Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-nez p2, :cond_b

    .line 88
    .line 89
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->v0()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->B0()V

    .line 93
    .line 94
    .line 95
    iget-object p2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 96
    .line 97
    iget-boolean p3, p2, LI3/s0;->p:Z

    .line 98
    .line 99
    if-eqz p3, :cond_a

    .line 100
    .line 101
    invoke-virtual {p2, v2}, LI3/s0;->i(Z)LI3/s0;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    iput-object p2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 106
    .line 107
    :cond_a
    iget-wide p2, p0, Landroidx/media3/exoplayer/d;->z0:J

    .line 108
    .line 109
    invoke-virtual {p1, p2, p3}, Landroidx/media3/exoplayer/g;->n(J)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_b
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 114
    .line 115
    iget p1, p1, LI3/s0;->e:I

    .line 116
    .line 117
    const/4 p2, 0x3

    .line 118
    iget-object p3, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 119
    .line 120
    if-ne p1, p2, :cond_d

    .line 121
    .line 122
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 123
    .line 124
    iput-boolean v1, p1, LI3/h;->f:Z

    .line 125
    .line 126
    iget-object p1, p1, LI3/h;->a:LI3/B0;

    .line 127
    .line 128
    iget-boolean p2, p1, LI3/B0;->b:Z

    .line 129
    .line 130
    if-nez p2, :cond_c

    .line 131
    .line 132
    iget-object p2, p1, LI3/B0;->a:LC3/Q;

    .line 133
    .line 134
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 138
    .line 139
    .line 140
    move-result-wide v4

    .line 141
    iput-wide v4, p1, LI3/B0;->d:J

    .line 142
    .line 143
    iput-boolean v1, p1, LI3/B0;->b:Z

    .line 144
    .line 145
    :cond_c
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->t0()V

    .line 146
    .line 147
    .line 148
    invoke-interface {p3, v3}, LC3/t;->sendEmptyMessage(I)Z

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_d
    if-ne p1, v3, :cond_e

    .line 153
    .line 154
    invoke-interface {p3, v3}, LC3/t;->sendEmptyMessage(I)Z

    .line 155
    .line 156
    .line 157
    :cond_e
    :goto_5
    return-void
.end method

.method public final B()Z
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 4
    .line 5
    iget-object v1, v0, LI3/d0;->g:LI3/e0;

    .line 6
    .line 7
    iget-wide v1, v1, LI3/e0;->f:J

    .line 8
    .line 9
    iget-boolean v0, v0, LI3/d0;->e:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    cmp-long v0, v1, v3

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 23
    .line 24
    iget-wide v3, v0, LI3/s0;->s:J

    .line 25
    .line 26
    cmp-long v0, v3, v1

    .line 27
    .line 28
    if-ltz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->r0()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    :cond_0
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_1
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method public final B0()V
    .locals 27
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v10, 0x3

    .line 4
    const/4 v13, 0x2

    .line 5
    const/4 v14, 0x0

    .line 6
    const/4 v15, 0x1

    .line 7
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 8
    .line 9
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_d

    .line 14
    .line 15
    :cond_0
    iget-boolean v2, v1, LI3/d0;->e:Z

    .line 16
    .line 17
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    iget-object v2, v1, LI3/d0;->a:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-interface {v2}, LR3/u;->readDiscontinuity()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move-wide/from16 v2, v16

    .line 32
    .line 33
    :goto_0
    cmp-long v4, v2, v16

    .line 34
    .line 35
    const/16 v5, 0x10

    .line 36
    .line 37
    if-eqz v4, :cond_4

    .line 38
    .line 39
    invoke-virtual {v1}, LI3/d0;->g()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-nez v4, :cond_2

    .line 44
    .line 45
    iget-object v4, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 46
    .line 47
    invoke-virtual {v4, v1}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v14}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->C()V

    .line 54
    .line 55
    .line 56
    :cond_2
    invoke-virtual {v0, v2, v3, v15}, Landroidx/media3/exoplayer/d;->Q(JZ)V

    .line 57
    .line 58
    .line 59
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 60
    .line 61
    iget-wide v6, v1, LI3/s0;->s:J

    .line 62
    .line 63
    cmp-long v1, v2, v6

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 68
    .line 69
    iget-object v4, v1, LI3/s0;->b:LR3/v$b;

    .line 70
    .line 71
    iget-wide v6, v1, LI3/s0;->c:J

    .line 72
    .line 73
    const/4 v8, 0x1

    .line 74
    const/4 v9, 0x5

    .line 75
    move-object/from16 v18, v4

    .line 76
    .line 77
    move v1, v5

    .line 78
    move-wide v4, v6

    .line 79
    move-wide v6, v2

    .line 80
    move v11, v1

    .line 81
    move-object/from16 v1, v18

    .line 82
    .line 83
    const-wide/16 v19, 0x0

    .line 84
    .line 85
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iput-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 90
    .line 91
    goto/16 :goto_7

    .line 92
    .line 93
    :cond_3
    move v11, v5

    .line 94
    const-wide/16 v19, 0x0

    .line 95
    .line 96
    goto/16 :goto_7

    .line 97
    .line 98
    :cond_4
    move v11, v5

    .line 99
    const-wide/16 v19, 0x0

    .line 100
    .line 101
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 102
    .line 103
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 104
    .line 105
    iget-object v3, v3, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 106
    .line 107
    if-eq v1, v3, :cond_5

    .line 108
    .line 109
    move v3, v15

    .line 110
    goto :goto_1

    .line 111
    :cond_5
    move v3, v14

    .line 112
    :goto_1
    iget-object v4, v2, LI3/h;->c:Landroidx/media3/exoplayer/j;

    .line 113
    .line 114
    iget-object v5, v2, LI3/h;->a:LI3/B0;

    .line 115
    .line 116
    if-eqz v4, :cond_a

    .line 117
    .line 118
    invoke-interface {v4}, Landroidx/media3/exoplayer/j;->isEnded()Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-nez v4, :cond_a

    .line 123
    .line 124
    if-eqz v3, :cond_6

    .line 125
    .line 126
    iget-object v4, v2, LI3/h;->c:Landroidx/media3/exoplayer/j;

    .line 127
    .line 128
    invoke-interface {v4}, Landroidx/media3/exoplayer/j;->getState()I

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-ne v4, v13, :cond_a

    .line 133
    .line 134
    :cond_6
    iget-object v4, v2, LI3/h;->c:Landroidx/media3/exoplayer/j;

    .line 135
    .line 136
    invoke-interface {v4}, Landroidx/media3/exoplayer/j;->isReady()Z

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-nez v4, :cond_7

    .line 141
    .line 142
    if-nez v3, :cond_a

    .line 143
    .line 144
    iget-object v3, v2, LI3/h;->c:Landroidx/media3/exoplayer/j;

    .line 145
    .line 146
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->hasReadStreamToEnd()Z

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-eqz v3, :cond_7

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_7
    iget-object v3, v2, LI3/h;->d:LI3/c0;

    .line 154
    .line 155
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    invoke-interface {v3}, LI3/c0;->getPositionUs()J

    .line 159
    .line 160
    .line 161
    move-result-wide v6

    .line 162
    iget-boolean v4, v2, LI3/h;->e:Z

    .line 163
    .line 164
    if-eqz v4, :cond_9

    .line 165
    .line 166
    invoke-virtual {v5}, LI3/B0;->getPositionUs()J

    .line 167
    .line 168
    .line 169
    move-result-wide v8

    .line 170
    cmp-long v4, v6, v8

    .line 171
    .line 172
    if-gez v4, :cond_8

    .line 173
    .line 174
    iget-boolean v3, v5, LI3/B0;->b:Z

    .line 175
    .line 176
    if-eqz v3, :cond_b

    .line 177
    .line 178
    invoke-virtual {v5}, LI3/B0;->getPositionUs()J

    .line 179
    .line 180
    .line 181
    move-result-wide v3

    .line 182
    invoke-virtual {v5, v3, v4}, LI3/B0;->a(J)V

    .line 183
    .line 184
    .line 185
    iput-boolean v14, v5, LI3/B0;->b:Z

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_8
    iput-boolean v14, v2, LI3/h;->e:Z

    .line 189
    .line 190
    iget-boolean v4, v2, LI3/h;->f:Z

    .line 191
    .line 192
    if-eqz v4, :cond_9

    .line 193
    .line 194
    iget-boolean v4, v5, LI3/B0;->b:Z

    .line 195
    .line 196
    if-nez v4, :cond_9

    .line 197
    .line 198
    iget-object v4, v5, LI3/B0;->a:LC3/Q;

    .line 199
    .line 200
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 204
    .line 205
    .line 206
    move-result-wide v8

    .line 207
    iput-wide v8, v5, LI3/B0;->d:J

    .line 208
    .line 209
    iput-boolean v15, v5, LI3/B0;->b:Z

    .line 210
    .line 211
    :cond_9
    invoke-virtual {v5, v6, v7}, LI3/B0;->a(J)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v3}, LI3/c0;->getPlaybackParameters()Lz3/E;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    iget-object v4, v5, LI3/B0;->e:Lz3/E;

    .line 219
    .line 220
    invoke-virtual {v3, v4}, Lz3/E;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v4

    .line 224
    if-nez v4, :cond_b

    .line 225
    .line 226
    invoke-virtual {v5, v3}, LI3/B0;->b(Lz3/E;)V

    .line 227
    .line 228
    .line 229
    iget-object v4, v2, LI3/h;->b:Landroidx/media3/exoplayer/d;

    .line 230
    .line 231
    iget-object v4, v4, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 232
    .line 233
    invoke-interface {v4, v11, v3}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    invoke-virtual {v3}, LC3/S$a;->b()V

    .line 238
    .line 239
    .line 240
    goto :goto_3

    .line 241
    :cond_a
    :goto_2
    iput-boolean v15, v2, LI3/h;->e:Z

    .line 242
    .line 243
    iget-boolean v3, v2, LI3/h;->f:Z

    .line 244
    .line 245
    if-eqz v3, :cond_b

    .line 246
    .line 247
    iget-boolean v3, v5, LI3/B0;->b:Z

    .line 248
    .line 249
    if-nez v3, :cond_b

    .line 250
    .line 251
    iget-object v3, v5, LI3/B0;->a:LC3/Q;

    .line 252
    .line 253
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 257
    .line 258
    .line 259
    move-result-wide v3

    .line 260
    iput-wide v3, v5, LI3/B0;->d:J

    .line 261
    .line 262
    iput-boolean v15, v5, LI3/B0;->b:Z

    .line 263
    .line 264
    :cond_b
    :goto_3
    invoke-virtual {v2}, LI3/h;->getPositionUs()J

    .line 265
    .line 266
    .line 267
    move-result-wide v2

    .line 268
    iput-wide v2, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 269
    .line 270
    iget-wide v4, v1, LI3/d0;->p:J

    .line 271
    .line 272
    sub-long/2addr v2, v4

    .line 273
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 274
    .line 275
    iget-wide v4, v1, LI3/s0;->s:J

    .line 276
    .line 277
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->M:Ljava/util/ArrayList;

    .line 278
    .line 279
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    if-nez v1, :cond_13

    .line 284
    .line 285
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 286
    .line 287
    iget-object v1, v1, LI3/s0;->b:LR3/v$b;

    .line 288
    .line 289
    invoke-virtual {v1}, LR3/v$b;->b()Z

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    if-eqz v1, :cond_c

    .line 294
    .line 295
    goto :goto_6

    .line 296
    :cond_c
    iget-boolean v1, v0, Landroidx/media3/exoplayer/d;->C0:Z

    .line 297
    .line 298
    if-eqz v1, :cond_d

    .line 299
    .line 300
    const-wide/16 v6, 0x1

    .line 301
    .line 302
    sub-long/2addr v4, v6

    .line 303
    iput-boolean v14, v0, Landroidx/media3/exoplayer/d;->C0:Z

    .line 304
    .line 305
    :cond_d
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 306
    .line 307
    iget-object v6, v1, LI3/s0;->a:Lz3/M;

    .line 308
    .line 309
    iget-object v1, v1, LI3/s0;->b:LR3/v$b;

    .line 310
    .line 311
    iget-object v1, v1, LR3/v$b;->a:Ljava/lang/Object;

    .line 312
    .line 313
    invoke-virtual {v6, v1}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    iget v6, v0, Landroidx/media3/exoplayer/d;->B0:I

    .line 318
    .line 319
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->M:Ljava/util/ArrayList;

    .line 320
    .line 321
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 322
    .line 323
    .line 324
    move-result v7

    .line 325
    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    const/4 v7, 0x0

    .line 330
    if-lez v6, :cond_e

    .line 331
    .line 332
    iget-object v8, v0, Landroidx/media3/exoplayer/d;->M:Ljava/util/ArrayList;

    .line 333
    .line 334
    add-int/lit8 v9, v6, -0x1

    .line 335
    .line 336
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v8

    .line 340
    check-cast v8, Landroidx/media3/exoplayer/d$d;

    .line 341
    .line 342
    goto :goto_4

    .line 343
    :cond_e
    move-object v8, v7

    .line 344
    :goto_4
    if-eqz v8, :cond_11

    .line 345
    .line 346
    if-ltz v1, :cond_f

    .line 347
    .line 348
    if-nez v1, :cond_11

    .line 349
    .line 350
    cmp-long v8, v19, v4

    .line 351
    .line 352
    if-lez v8, :cond_11

    .line 353
    .line 354
    :cond_f
    add-int/lit8 v8, v6, -0x1

    .line 355
    .line 356
    if-lez v8, :cond_10

    .line 357
    .line 358
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->M:Ljava/util/ArrayList;

    .line 359
    .line 360
    add-int/lit8 v6, v6, -0x2

    .line 361
    .line 362
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v6

    .line 366
    check-cast v6, Landroidx/media3/exoplayer/d$d;

    .line 367
    .line 368
    goto :goto_5

    .line 369
    :cond_10
    move-object v6, v7

    .line 370
    :goto_5
    move/from16 v26, v8

    .line 371
    .line 372
    move-object v8, v6

    .line 373
    move/from16 v6, v26

    .line 374
    .line 375
    goto :goto_4

    .line 376
    :cond_11
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->M:Ljava/util/ArrayList;

    .line 377
    .line 378
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 379
    .line 380
    .line 381
    move-result v1

    .line 382
    if-ge v6, v1, :cond_12

    .line 383
    .line 384
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->M:Ljava/util/ArrayList;

    .line 385
    .line 386
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    check-cast v1, Landroidx/media3/exoplayer/d$d;

    .line 391
    .line 392
    :cond_12
    iput v6, v0, Landroidx/media3/exoplayer/d;->B0:I

    .line 393
    .line 394
    :cond_13
    :goto_6
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 395
    .line 396
    invoke-virtual {v1}, LI3/h;->g()Z

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    if-eqz v1, :cond_14

    .line 401
    .line 402
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 403
    .line 404
    iget-boolean v1, v1, Landroidx/media3/exoplayer/d$e;->d:Z

    .line 405
    .line 406
    xor-int/lit8 v8, v1, 0x1

    .line 407
    .line 408
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 409
    .line 410
    iget-object v4, v1, LI3/s0;->b:LR3/v$b;

    .line 411
    .line 412
    iget-wide v5, v1, LI3/s0;->c:J

    .line 413
    .line 414
    const/4 v9, 0x6

    .line 415
    move-object v1, v4

    .line 416
    move-wide v4, v5

    .line 417
    move-wide v6, v2

    .line 418
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    iput-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 423
    .line 424
    goto :goto_7

    .line 425
    :cond_14
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 426
    .line 427
    iput-wide v2, v1, LI3/s0;->s:J

    .line 428
    .line 429
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 430
    .line 431
    .line 432
    move-result-wide v2

    .line 433
    iput-wide v2, v1, LI3/s0;->t:J

    .line 434
    .line 435
    :goto_7
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 436
    .line 437
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 438
    .line 439
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 440
    .line 441
    invoke-virtual {v1}, LI3/d0;->d()J

    .line 442
    .line 443
    .line 444
    move-result-wide v3

    .line 445
    iput-wide v3, v2, LI3/s0;->q:J

    .line 446
    .line 447
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 448
    .line 449
    iget-wide v2, v1, LI3/s0;->q:J

    .line 450
    .line 451
    invoke-virtual {v0, v2, v3}, Landroidx/media3/exoplayer/d;->p(J)J

    .line 452
    .line 453
    .line 454
    move-result-wide v2

    .line 455
    iput-wide v2, v1, LI3/s0;->r:J

    .line 456
    .line 457
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 458
    .line 459
    iget-boolean v2, v1, LI3/s0;->l:Z

    .line 460
    .line 461
    if-eqz v2, :cond_1e

    .line 462
    .line 463
    iget v2, v1, LI3/s0;->e:I

    .line 464
    .line 465
    if-ne v2, v10, :cond_1e

    .line 466
    .line 467
    iget-object v2, v1, LI3/s0;->a:Lz3/M;

    .line 468
    .line 469
    iget-object v1, v1, LI3/s0;->b:LR3/v$b;

    .line 470
    .line 471
    invoke-virtual {v0, v2, v1}, Landroidx/media3/exoplayer/d;->s0(Lz3/M;LR3/v$b;)Z

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    if-eqz v1, :cond_1e

    .line 476
    .line 477
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 478
    .line 479
    iget-object v2, v1, LI3/s0;->o:Lz3/E;

    .line 480
    .line 481
    iget v2, v2, Lz3/E;->a:F

    .line 482
    .line 483
    const/high16 v3, 0x3f800000    # 1.0f

    .line 484
    .line 485
    cmpl-float v2, v2, v3

    .line 486
    .line 487
    if-nez v2, :cond_1e

    .line 488
    .line 489
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->W:LI3/g;

    .line 490
    .line 491
    iget-object v4, v1, LI3/s0;->a:Lz3/M;

    .line 492
    .line 493
    iget-object v5, v1, LI3/s0;->b:LR3/v$b;

    .line 494
    .line 495
    iget-object v5, v5, LR3/v$b;->a:Ljava/lang/Object;

    .line 496
    .line 497
    iget-wide v6, v1, LI3/s0;->s:J

    .line 498
    .line 499
    invoke-virtual {v0, v4, v5, v6, v7}, Landroidx/media3/exoplayer/d;->m(Lz3/M;Ljava/lang/Object;J)J

    .line 500
    .line 501
    .line 502
    move-result-wide v4

    .line 503
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 504
    .line 505
    iget-wide v6, v1, LI3/s0;->r:J

    .line 506
    .line 507
    iget-wide v8, v2, LI3/g;->c:J

    .line 508
    .line 509
    cmp-long v1, v8, v16

    .line 510
    .line 511
    if-nez v1, :cond_15

    .line 512
    .line 513
    goto/16 :goto_c

    .line 514
    .line 515
    :cond_15
    sub-long v6, v4, v6

    .line 516
    .line 517
    iget-wide v8, v2, LI3/g;->m:J

    .line 518
    .line 519
    cmp-long v1, v8, v16

    .line 520
    .line 521
    if-nez v1, :cond_16

    .line 522
    .line 523
    iput-wide v6, v2, LI3/g;->m:J

    .line 524
    .line 525
    move-wide/from16 v6, v19

    .line 526
    .line 527
    iput-wide v6, v2, LI3/g;->n:J

    .line 528
    .line 529
    goto :goto_8

    .line 530
    :cond_16
    long-to-float v1, v8

    .line 531
    const v8, 0x3f7fbe77    # 0.999f

    .line 532
    .line 533
    .line 534
    mul-float/2addr v1, v8

    .line 535
    long-to-float v9, v6

    .line 536
    const v12, 0x3a831200    # 9.999871E-4f

    .line 537
    .line 538
    .line 539
    mul-float/2addr v9, v12

    .line 540
    add-float/2addr v9, v1

    .line 541
    move v1, v8

    .line 542
    float-to-long v8, v9

    .line 543
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 544
    .line 545
    .line 546
    move-result-wide v8

    .line 547
    iput-wide v8, v2, LI3/g;->m:J

    .line 548
    .line 549
    sub-long/2addr v6, v8

    .line 550
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(J)J

    .line 551
    .line 552
    .line 553
    move-result-wide v6

    .line 554
    iget-wide v8, v2, LI3/g;->n:J

    .line 555
    .line 556
    long-to-float v8, v8

    .line 557
    mul-float/2addr v8, v1

    .line 558
    long-to-float v1, v6

    .line 559
    mul-float/2addr v12, v1

    .line 560
    add-float/2addr v12, v8

    .line 561
    float-to-long v6, v12

    .line 562
    iput-wide v6, v2, LI3/g;->n:J

    .line 563
    .line 564
    :goto_8
    iget-wide v6, v2, LI3/g;->l:J

    .line 565
    .line 566
    cmp-long v1, v6, v16

    .line 567
    .line 568
    if-eqz v1, :cond_17

    .line 569
    .line 570
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 571
    .line 572
    .line 573
    move-result-wide v8

    .line 574
    const-wide/16 v18, 0x3e8

    .line 575
    .line 576
    iget-wide v6, v2, LI3/g;->l:J

    .line 577
    .line 578
    sub-long/2addr v8, v6

    .line 579
    cmp-long v1, v8, v18

    .line 580
    .line 581
    if-gez v1, :cond_18

    .line 582
    .line 583
    iget v3, v2, LI3/g;->k:F

    .line 584
    .line 585
    goto/16 :goto_c

    .line 586
    .line 587
    :cond_17
    const-wide/16 v18, 0x3e8

    .line 588
    .line 589
    :cond_18
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 590
    .line 591
    .line 592
    move-result-wide v6

    .line 593
    iput-wide v6, v2, LI3/g;->l:J

    .line 594
    .line 595
    iget-wide v6, v2, LI3/g;->m:J

    .line 596
    .line 597
    const-wide/16 v20, 0x3

    .line 598
    .line 599
    iget-wide v8, v2, LI3/g;->n:J

    .line 600
    .line 601
    mul-long v8, v8, v20

    .line 602
    .line 603
    add-long v24, v8, v6

    .line 604
    .line 605
    iget-wide v6, v2, LI3/g;->h:J

    .line 606
    .line 607
    cmp-long v1, v6, v24

    .line 608
    .line 609
    if-lez v1, :cond_1b

    .line 610
    .line 611
    invoke-static/range {v18 .. v19}, LC3/d0;->N(J)J

    .line 612
    .line 613
    .line 614
    move-result-wide v7

    .line 615
    iget v1, v2, LI3/g;->k:F

    .line 616
    .line 617
    sub-float/2addr v1, v3

    .line 618
    long-to-float v7, v7

    .line 619
    mul-float/2addr v1, v7

    .line 620
    float-to-long v8, v1

    .line 621
    iget v1, v2, LI3/g;->i:F

    .line 622
    .line 623
    sub-float/2addr v1, v3

    .line 624
    mul-float/2addr v1, v7

    .line 625
    const v12, 0x33d6bf95    # 1.0E-7f

    .line 626
    .line 627
    .line 628
    float-to-long v6, v1

    .line 629
    add-long/2addr v8, v6

    .line 630
    iget-wide v6, v2, LI3/g;->e:J

    .line 631
    .line 632
    move/from16 v18, v12

    .line 633
    .line 634
    move v1, v13

    .line 635
    iget-wide v12, v2, LI3/g;->h:J

    .line 636
    .line 637
    sub-long/2addr v12, v8

    .line 638
    new-array v8, v10, [J

    .line 639
    .line 640
    aput-wide v24, v8, v14

    .line 641
    .line 642
    aput-wide v6, v8, v15

    .line 643
    .line 644
    aput-wide v12, v8, v1

    .line 645
    .line 646
    aget-wide v6, v8, v14

    .line 647
    .line 648
    move v1, v15

    .line 649
    :goto_9
    if-ge v1, v10, :cond_1a

    .line 650
    .line 651
    aget-wide v12, v8, v1

    .line 652
    .line 653
    cmp-long v9, v12, v6

    .line 654
    .line 655
    if-lez v9, :cond_19

    .line 656
    .line 657
    move-wide v6, v12

    .line 658
    :cond_19
    add-int/2addr v1, v15

    .line 659
    goto :goto_9

    .line 660
    :cond_1a
    iput-wide v6, v2, LI3/g;->h:J

    .line 661
    .line 662
    goto :goto_a

    .line 663
    :cond_1b
    const v18, 0x33d6bf95    # 1.0E-7f

    .line 664
    .line 665
    .line 666
    iget v1, v2, LI3/g;->k:F

    .line 667
    .line 668
    sub-float/2addr v1, v3

    .line 669
    const/4 v6, 0x0

    .line 670
    invoke-static {v6, v1}, Ljava/lang/Math;->max(FF)F

    .line 671
    .line 672
    .line 673
    move-result v1

    .line 674
    div-float v1, v1, v18

    .line 675
    .line 676
    float-to-long v6, v1

    .line 677
    sub-long v20, v4, v6

    .line 678
    .line 679
    iget-wide v6, v2, LI3/g;->h:J

    .line 680
    .line 681
    move-wide/from16 v22, v6

    .line 682
    .line 683
    invoke-static/range {v20 .. v25}, LC3/d0;->k(JJJ)J

    .line 684
    .line 685
    .line 686
    move-result-wide v6

    .line 687
    iput-wide v6, v2, LI3/g;->h:J

    .line 688
    .line 689
    iget-wide v8, v2, LI3/g;->g:J

    .line 690
    .line 691
    cmp-long v1, v8, v16

    .line 692
    .line 693
    if-eqz v1, :cond_1c

    .line 694
    .line 695
    cmp-long v1, v6, v8

    .line 696
    .line 697
    if-lez v1, :cond_1c

    .line 698
    .line 699
    iput-wide v8, v2, LI3/g;->h:J

    .line 700
    .line 701
    :cond_1c
    :goto_a
    iget-wide v6, v2, LI3/g;->h:J

    .line 702
    .line 703
    sub-long/2addr v4, v6

    .line 704
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    .line 705
    .line 706
    .line 707
    move-result-wide v6

    .line 708
    iget-wide v8, v2, LI3/g;->a:J

    .line 709
    .line 710
    cmp-long v1, v6, v8

    .line 711
    .line 712
    if-gez v1, :cond_1d

    .line 713
    .line 714
    iput v3, v2, LI3/g;->k:F

    .line 715
    .line 716
    goto :goto_b

    .line 717
    :cond_1d
    long-to-float v1, v4

    .line 718
    mul-float v6, v18, v1

    .line 719
    .line 720
    add-float/2addr v6, v3

    .line 721
    iget v1, v2, LI3/g;->j:F

    .line 722
    .line 723
    iget v3, v2, LI3/g;->i:F

    .line 724
    .line 725
    invoke-static {v6, v1, v3}, LC3/d0;->i(FFF)F

    .line 726
    .line 727
    .line 728
    move-result v1

    .line 729
    iput v1, v2, LI3/g;->k:F

    .line 730
    .line 731
    :goto_b
    iget v3, v2, LI3/g;->k:F

    .line 732
    .line 733
    :goto_c
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 734
    .line 735
    invoke-virtual {v1}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 736
    .line 737
    .line 738
    move-result-object v1

    .line 739
    iget v1, v1, Lz3/E;->a:F

    .line 740
    .line 741
    cmpl-float v1, v1, v3

    .line 742
    .line 743
    if-eqz v1, :cond_1e

    .line 744
    .line 745
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 746
    .line 747
    iget-object v1, v1, LI3/s0;->o:Lz3/E;

    .line 748
    .line 749
    new-instance v2, Lz3/E;

    .line 750
    .line 751
    iget v1, v1, Lz3/E;->b:F

    .line 752
    .line 753
    invoke-direct {v2, v3, v1}, Lz3/E;-><init>(FF)V

    .line 754
    .line 755
    .line 756
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 757
    .line 758
    invoke-interface {v1, v11}, LC3/t;->removeMessages(I)V

    .line 759
    .line 760
    .line 761
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 762
    .line 763
    invoke-virtual {v1, v2}, LI3/h;->b(Lz3/E;)V

    .line 764
    .line 765
    .line 766
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 767
    .line 768
    iget-object v1, v1, LI3/s0;->o:Lz3/E;

    .line 769
    .line 770
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 771
    .line 772
    invoke-virtual {v2}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 773
    .line 774
    .line 775
    move-result-object v2

    .line 776
    iget v2, v2, Lz3/E;->a:F

    .line 777
    .line 778
    invoke-virtual {v0, v1, v2, v14, v14}, Landroidx/media3/exoplayer/d;->x(Lz3/E;FZZ)V

    .line 779
    .line 780
    .line 781
    :cond_1e
    :goto_d
    return-void
.end method

.method public final C()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 4
    .line 5
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 6
    .line 7
    invoke-static {v1}, Landroidx/media3/exoplayer/d;->z(LI3/d0;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    const-wide/16 v4, 0x0

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    move v1, v6

    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_0
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 25
    .line 26
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 27
    .line 28
    iget-boolean v7, v1, LI3/d0;->e:Z

    .line 29
    .line 30
    if-nez v7, :cond_1

    .line 31
    .line 32
    move-wide v7, v4

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v7, v1, LI3/d0;->a:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-interface {v7}, LR3/K;->getNextLoadPositionUs()J

    .line 37
    .line 38
    .line 39
    move-result-wide v7

    .line 40
    :goto_0
    invoke-virtual {v0, v7, v8}, Landroidx/media3/exoplayer/d;->p(J)J

    .line 41
    .line 42
    .line 43
    move-result-wide v15

    .line 44
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 45
    .line 46
    iget-object v7, v7, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 47
    .line 48
    if-ne v1, v7, :cond_2

    .line 49
    .line 50
    iget-wide v7, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 51
    .line 52
    iget-wide v9, v1, LI3/d0;->p:J

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :goto_1
    move-wide v13, v7

    .line 56
    goto :goto_3

    .line 57
    :cond_2
    iget-wide v7, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 58
    .line 59
    iget-wide v9, v1, LI3/d0;->p:J

    .line 60
    .line 61
    sub-long/2addr v7, v9

    .line 62
    iget-object v9, v1, LI3/d0;->g:LI3/e0;

    .line 63
    .line 64
    iget-wide v9, v9, LI3/e0;->b:J

    .line 65
    .line 66
    :goto_2
    sub-long/2addr v7, v9

    .line 67
    goto :goto_1

    .line 68
    :goto_3
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 69
    .line 70
    iget-object v7, v7, LI3/s0;->a:Lz3/M;

    .line 71
    .line 72
    iget-object v8, v1, LI3/d0;->g:LI3/e0;

    .line 73
    .line 74
    iget-object v8, v8, LI3/e0;->a:LR3/v$b;

    .line 75
    .line 76
    invoke-virtual {v0, v7, v8}, Landroidx/media3/exoplayer/d;->s0(Lz3/M;LR3/v$b;)Z

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    if-eqz v7, :cond_3

    .line 81
    .line 82
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->W:LI3/g;

    .line 83
    .line 84
    iget-wide v7, v7, LI3/g;->h:J

    .line 85
    .line 86
    move-wide/from16 v19, v7

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_3
    move-wide/from16 v19, v2

    .line 90
    .line 91
    :goto_4
    new-instance v9, Landroidx/media3/exoplayer/e$a;

    .line 92
    .line 93
    iget-object v10, v0, Landroidx/media3/exoplayer/d;->Y:LJ3/R0;

    .line 94
    .line 95
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 96
    .line 97
    iget-object v11, v7, LI3/s0;->a:Lz3/M;

    .line 98
    .line 99
    iget-object v1, v1, LI3/d0;->g:LI3/e0;

    .line 100
    .line 101
    iget-object v12, v1, LI3/e0;->a:LR3/v$b;

    .line 102
    .line 103
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 104
    .line 105
    invoke-virtual {v1}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    iget v1, v1, Lz3/E;->a:F

    .line 110
    .line 111
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 112
    .line 113
    iget-boolean v7, v7, LI3/s0;->l:Z

    .line 114
    .line 115
    iget-boolean v7, v0, Landroidx/media3/exoplayer/d;->p0:Z

    .line 116
    .line 117
    move/from16 v17, v1

    .line 118
    .line 119
    move/from16 v18, v7

    .line 120
    .line 121
    invoke-direct/range {v9 .. v20}, Landroidx/media3/exoplayer/e$a;-><init>(LJ3/R0;Lz3/M;LR3/v$b;JJFZJ)V

    .line 122
    .line 123
    .line 124
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 125
    .line 126
    invoke-interface {v1, v9}, Landroidx/media3/exoplayer/e;->e(Landroidx/media3/exoplayer/e$a;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 131
    .line 132
    iget-object v7, v7, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 133
    .line 134
    if-nez v1, :cond_5

    .line 135
    .line 136
    iget-boolean v8, v7, LI3/d0;->e:Z

    .line 137
    .line 138
    if-eqz v8, :cond_5

    .line 139
    .line 140
    const-wide/32 v10, 0x7a120

    .line 141
    .line 142
    .line 143
    cmp-long v8, v15, v10

    .line 144
    .line 145
    if-gez v8, :cond_5

    .line 146
    .line 147
    iget-wide v10, v0, Landroidx/media3/exoplayer/d;->y:J

    .line 148
    .line 149
    cmp-long v8, v10, v4

    .line 150
    .line 151
    if-gtz v8, :cond_4

    .line 152
    .line 153
    iget-boolean v8, v0, Landroidx/media3/exoplayer/d;->H:Z

    .line 154
    .line 155
    if-eqz v8, :cond_5

    .line 156
    .line 157
    :cond_4
    iget-object v1, v7, LI3/d0;->a:Ljava/lang/Object;

    .line 158
    .line 159
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 160
    .line 161
    iget-wide v7, v7, LI3/s0;->s:J

    .line 162
    .line 163
    invoke-interface {v1, v7, v8, v6}, LR3/u;->discardBuffer(JZ)V

    .line 164
    .line 165
    .line 166
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 167
    .line 168
    invoke-interface {v1, v9}, Landroidx/media3/exoplayer/e;->e(Landroidx/media3/exoplayer/e$a;)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    :cond_5
    :goto_5
    iput-boolean v1, v0, Landroidx/media3/exoplayer/d;->r0:Z

    .line 173
    .line 174
    if-eqz v1, :cond_b

    .line 175
    .line 176
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 177
    .line 178
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    new-instance v7, Landroidx/media3/exoplayer/f$a;

    .line 184
    .line 185
    invoke-direct {v7}, Landroidx/media3/exoplayer/f$a;-><init>()V

    .line 186
    .line 187
    .line 188
    iget-wide v8, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 189
    .line 190
    iget-wide v10, v1, LI3/d0;->p:J

    .line 191
    .line 192
    sub-long/2addr v8, v10

    .line 193
    iput-wide v8, v7, Landroidx/media3/exoplayer/f$a;->a:J

    .line 194
    .line 195
    iget-object v8, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 196
    .line 197
    invoke-virtual {v8}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 198
    .line 199
    .line 200
    move-result-object v8

    .line 201
    iget v8, v8, Lz3/E;->a:F

    .line 202
    .line 203
    const/4 v9, 0x0

    .line 204
    cmpl-float v9, v8, v9

    .line 205
    .line 206
    const/4 v10, 0x1

    .line 207
    if-gtz v9, :cond_7

    .line 208
    .line 209
    const v9, -0x800001

    .line 210
    .line 211
    .line 212
    cmpl-float v9, v8, v9

    .line 213
    .line 214
    if-nez v9, :cond_6

    .line 215
    .line 216
    goto :goto_6

    .line 217
    :cond_6
    move v9, v6

    .line 218
    goto :goto_7

    .line 219
    :cond_7
    :goto_6
    move v9, v10

    .line 220
    :goto_7
    invoke-static {v9}, LF3/m;->n(Z)V

    .line 221
    .line 222
    .line 223
    iput v8, v7, Landroidx/media3/exoplayer/f$a;->b:F

    .line 224
    .line 225
    iget-wide v8, v0, Landroidx/media3/exoplayer/d;->q0:J

    .line 226
    .line 227
    cmp-long v4, v8, v4

    .line 228
    .line 229
    if-gez v4, :cond_9

    .line 230
    .line 231
    cmp-long v2, v8, v2

    .line 232
    .line 233
    if-nez v2, :cond_8

    .line 234
    .line 235
    goto :goto_8

    .line 236
    :cond_8
    move v2, v6

    .line 237
    goto :goto_9

    .line 238
    :cond_9
    :goto_8
    move v2, v10

    .line 239
    :goto_9
    invoke-static {v2}, LF3/m;->n(Z)V

    .line 240
    .line 241
    .line 242
    iput-wide v8, v7, Landroidx/media3/exoplayer/f$a;->c:J

    .line 243
    .line 244
    new-instance v2, Landroidx/media3/exoplayer/f;

    .line 245
    .line 246
    invoke-direct {v2, v7}, Landroidx/media3/exoplayer/f;-><init>(Landroidx/media3/exoplayer/f$a;)V

    .line 247
    .line 248
    .line 249
    iget-object v3, v1, LI3/d0;->m:LI3/d0;

    .line 250
    .line 251
    if-nez v3, :cond_a

    .line 252
    .line 253
    move v6, v10

    .line 254
    :cond_a
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 255
    .line 256
    .line 257
    iget-object v1, v1, LI3/d0;->a:Ljava/lang/Object;

    .line 258
    .line 259
    invoke-interface {v1, v2}, LR3/K;->a(Landroidx/media3/exoplayer/f;)Z

    .line 260
    .line 261
    .line 262
    :cond_b
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->w0()V

    .line 263
    .line 264
    .line 265
    return-void
.end method

.method public final C0(Lz3/M;LR3/v$b;Lz3/M;LR3/v$b;JZ)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/d;->s0(Lz3/M;LR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p2}, LR3/v$b;->b()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lz3/E;->d:Lz3/E;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 17
    .line 18
    iget-object p1, p1, LI3/s0;->o:Lz3/E;

    .line 19
    .line 20
    :goto_0
    iget-object p2, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 21
    .line 22
    invoke-virtual {p2}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    invoke-virtual {p3, p1}, Lz3/E;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    if-nez p3, :cond_7

    .line 31
    .line 32
    iget-object p3, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 33
    .line 34
    const/16 p4, 0x10

    .line 35
    .line 36
    invoke-interface {p3, p4}, LC3/t;->removeMessages(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, p1}, LI3/h;->b(Lz3/E;)V

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 43
    .line 44
    iget-object p2, p2, LI3/s0;->o:Lz3/E;

    .line 45
    .line 46
    iget p1, p1, Lz3/E;->a:F

    .line 47
    .line 48
    const/4 p3, 0x0

    .line 49
    invoke-virtual {p0, p2, p1, p3, p3}, Landroidx/media3/exoplayer/d;->x(Lz3/E;FZZ)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    iget-object p2, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 54
    .line 55
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 56
    .line 57
    invoke-virtual {p1, p2, v0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iget v1, v1, Lz3/M$b;->c:I

    .line 62
    .line 63
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->l:Lz3/M$d;

    .line 64
    .line 65
    invoke-virtual {p1, v1, v2}, Lz3/M;->n(ILz3/M$d;)V

    .line 66
    .line 67
    .line 68
    iget-object v1, v2, Lz3/M$d;->k:Lz3/w$f;

    .line 69
    .line 70
    iget-object v3, p0, Landroidx/media3/exoplayer/d;->W:LI3/g;

    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    iget-wide v4, v1, Lz3/w$f;->a:J

    .line 76
    .line 77
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    iput-wide v4, v3, LI3/g;->c:J

    .line 82
    .line 83
    iget-wide v4, v1, Lz3/w$f;->b:J

    .line 84
    .line 85
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 86
    .line 87
    .line 88
    move-result-wide v4

    .line 89
    iput-wide v4, v3, LI3/g;->f:J

    .line 90
    .line 91
    iget-wide v4, v1, Lz3/w$f;->c:J

    .line 92
    .line 93
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v4

    .line 97
    iput-wide v4, v3, LI3/g;->g:J

    .line 98
    .line 99
    iget v4, v1, Lz3/w$f;->d:F

    .line 100
    .line 101
    const v5, -0x800001

    .line 102
    .line 103
    .line 104
    cmpl-float v6, v4, v5

    .line 105
    .line 106
    if-eqz v6, :cond_2

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    const v4, 0x3f7851ec    # 0.97f

    .line 110
    .line 111
    .line 112
    :goto_1
    iput v4, v3, LI3/g;->j:F

    .line 113
    .line 114
    iget v1, v1, Lz3/w$f;->e:F

    .line 115
    .line 116
    cmpl-float v5, v1, v5

    .line 117
    .line 118
    if-eqz v5, :cond_3

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_3
    const v1, 0x3f83d70a    # 1.03f

    .line 122
    .line 123
    .line 124
    :goto_2
    iput v1, v3, LI3/g;->i:F

    .line 125
    .line 126
    const/high16 v5, 0x3f800000    # 1.0f

    .line 127
    .line 128
    cmpl-float v4, v4, v5

    .line 129
    .line 130
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    if-nez v4, :cond_4

    .line 136
    .line 137
    cmpl-float v1, v1, v5

    .line 138
    .line 139
    if-nez v1, :cond_4

    .line 140
    .line 141
    iput-wide v6, v3, LI3/g;->c:J

    .line 142
    .line 143
    :cond_4
    invoke-virtual {v3}, LI3/g;->a()V

    .line 144
    .line 145
    .line 146
    cmp-long v1, p5, v6

    .line 147
    .line 148
    if-eqz v1, :cond_5

    .line 149
    .line 150
    invoke-virtual {p0, p1, p2, p5, p6}, Landroidx/media3/exoplayer/d;->m(Lz3/M;Ljava/lang/Object;J)J

    .line 151
    .line 152
    .line 153
    move-result-wide p0

    .line 154
    iput-wide p0, v3, LI3/g;->d:J

    .line 155
    .line 156
    invoke-virtual {v3}, LI3/g;->a()V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_5
    iget-object p0, v2, Lz3/M$d;->a:Ljava/lang/Object;

    .line 161
    .line 162
    invoke-virtual {p3}, Lz3/M;->p()Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-nez p1, :cond_6

    .line 167
    .line 168
    iget-object p1, p4, LR3/v$b;->a:Ljava/lang/Object;

    .line 169
    .line 170
    invoke-virtual {p3, p1, v0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    iget p1, p1, Lz3/M$b;->c:I

    .line 175
    .line 176
    const-wide/16 p4, 0x0

    .line 177
    .line 178
    invoke-virtual {p3, p1, v2, p4, p5}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    iget-object p1, p1, Lz3/M$d;->a:Ljava/lang/Object;

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_6
    const/4 p1, 0x0

    .line 186
    :goto_3
    invoke-static {p1, p0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    if-eqz p0, :cond_8

    .line 191
    .line 192
    if-eqz p7, :cond_7

    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_7
    return-void

    .line 196
    :cond_8
    :goto_4
    iput-wide v6, v3, LI3/g;->d:J

    .line 197
    .line 198
    invoke-virtual {v3}, LI3/g;->a()V

    .line 199
    .line 200
    .line 201
    return-void
.end method

.method public final D()V
    .locals 9

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/g;->l()V

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->n:LI3/d0;

    .line 7
    .line 8
    if-eqz v0, :cond_9

    .line 9
    .line 10
    iget-boolean v1, v0, LI3/d0;->d:Z

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-boolean v1, v0, LI3/d0;->e:Z

    .line 15
    .line 16
    if-eqz v1, :cond_9

    .line 17
    .line 18
    :cond_0
    iget-object v1, v0, LI3/d0;->a:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-interface {v1}, LR3/K;->isLoading()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_9

    .line 25
    .line 26
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 27
    .line 28
    iget-object v2, v2, LI3/s0;->a:Lz3/M;

    .line 29
    .line 30
    iget-boolean v2, v0, LI3/d0;->e:Z

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    invoke-interface {v1}, LR3/K;->getBufferedPositionUs()J

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 38
    .line 39
    invoke-interface {v2}, Landroidx/media3/exoplayer/e;->g()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_2

    .line 44
    .line 45
    goto/16 :goto_5

    .line 46
    .line 47
    :cond_2
    iget-boolean v2, v0, LI3/d0;->d:Z

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    if-nez v2, :cond_3

    .line 51
    .line 52
    iget-object v2, v0, LI3/d0;->g:LI3/e0;

    .line 53
    .line 54
    iput-boolean v3, v0, LI3/d0;->d:Z

    .line 55
    .line 56
    iget-wide v2, v2, LI3/e0;->b:J

    .line 57
    .line 58
    invoke-interface {v1, p0, v2, v3}, LR3/u;->d(LR3/u$a;J)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_3
    new-instance v2, Landroidx/media3/exoplayer/f$a;

    .line 63
    .line 64
    invoke-direct {v2}, Landroidx/media3/exoplayer/f$a;-><init>()V

    .line 65
    .line 66
    .line 67
    iget-wide v4, p0, Landroidx/media3/exoplayer/d;->z0:J

    .line 68
    .line 69
    iget-wide v6, v0, LI3/d0;->p:J

    .line 70
    .line 71
    sub-long/2addr v4, v6

    .line 72
    iput-wide v4, v2, Landroidx/media3/exoplayer/f$a;->a:J

    .line 73
    .line 74
    iget-object v4, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 75
    .line 76
    invoke-virtual {v4}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    iget v4, v4, Lz3/E;->a:F

    .line 81
    .line 82
    const/4 v5, 0x0

    .line 83
    cmpl-float v5, v4, v5

    .line 84
    .line 85
    const/4 v6, 0x0

    .line 86
    if-gtz v5, :cond_5

    .line 87
    .line 88
    const v5, -0x800001

    .line 89
    .line 90
    .line 91
    cmpl-float v5, v4, v5

    .line 92
    .line 93
    if-nez v5, :cond_4

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_4
    move v5, v6

    .line 97
    goto :goto_1

    .line 98
    :cond_5
    :goto_0
    move v5, v3

    .line 99
    :goto_1
    invoke-static {v5}, LF3/m;->n(Z)V

    .line 100
    .line 101
    .line 102
    iput v4, v2, Landroidx/media3/exoplayer/f$a;->b:F

    .line 103
    .line 104
    iget-wide v4, p0, Landroidx/media3/exoplayer/d;->q0:J

    .line 105
    .line 106
    const-wide/16 v7, 0x0

    .line 107
    .line 108
    cmp-long p0, v4, v7

    .line 109
    .line 110
    if-gez p0, :cond_7

    .line 111
    .line 112
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    cmp-long p0, v4, v7

    .line 118
    .line 119
    if-nez p0, :cond_6

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_6
    move p0, v6

    .line 123
    goto :goto_3

    .line 124
    :cond_7
    :goto_2
    move p0, v3

    .line 125
    :goto_3
    invoke-static {p0}, LF3/m;->n(Z)V

    .line 126
    .line 127
    .line 128
    iput-wide v4, v2, Landroidx/media3/exoplayer/f$a;->c:J

    .line 129
    .line 130
    new-instance p0, Landroidx/media3/exoplayer/f;

    .line 131
    .line 132
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/f;-><init>(Landroidx/media3/exoplayer/f$a;)V

    .line 133
    .line 134
    .line 135
    iget-object v0, v0, LI3/d0;->m:LI3/d0;

    .line 136
    .line 137
    if-nez v0, :cond_8

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_8
    move v3, v6

    .line 141
    :goto_4
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 142
    .line 143
    .line 144
    invoke-interface {v1, p0}, LR3/K;->a(Landroidx/media3/exoplayer/f;)Z

    .line 145
    .line 146
    .line 147
    :cond_9
    :goto_5
    return-void
.end method

.method public final D0(ZZ)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/d;->p0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->Q:LC3/Q;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/d;->q0:J

    .line 23
    .line 24
    return-void
.end method

.method public final E()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 4
    .line 5
    iget-boolean v2, v0, Landroidx/media3/exoplayer/d$e;->a:Z

    .line 6
    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/d$e;->b:LI3/s0;

    .line 8
    .line 9
    if-eq v3, v1, :cond_0

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v3, 0x0

    .line 14
    :goto_0
    or-int/2addr v2, v3

    .line 15
    iput-boolean v2, v0, Landroidx/media3/exoplayer/d$e;->a:Z

    .line 16
    .line 17
    iput-object v1, v0, Landroidx/media3/exoplayer/d$e;->b:LI3/s0;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->T:LI3/v;

    .line 22
    .line 23
    iget-object v1, v1, LI3/v;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, Landroidx/media3/exoplayer/c;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    new-instance v2, LI3/A;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-direct {v2, v1, v3, v0}, LI3/A;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, v1, Landroidx/media3/exoplayer/c;->j:LC3/t;

    .line 37
    .line 38
    invoke-interface {v0, v2}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 39
    .line 40
    .line 41
    new-instance v0, Landroidx/media3/exoplayer/d$e;

    .line 42
    .line 43
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 44
    .line 45
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/d$e;-><init>(LI3/s0;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 49
    .line 50
    :cond_1
    return-void
.end method

.method public final F(I)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 6
    .line 7
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-interface {v0}, Landroidx/media3/exoplayer/j;->maybeThrowStreamError()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catch_0
    move-exception v0

    .line 24
    iget-object v1, v1, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 25
    .line 26
    invoke-interface {v1}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x3

    .line 31
    if-eq v1, v2, :cond_1

    .line 32
    .line 33
    const/4 v2, 0x5

    .line 34
    if-ne v1, v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    throw v0

    .line 38
    :cond_1
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 39
    .line 40
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 41
    .line 42
    iget-object v1, v1, LI3/d0;->o:LU3/w;

    .line 43
    .line 44
    new-instance v2, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v3, "Disabling track due to error: "

    .line 47
    .line 48
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v3, v1, LU3/w;->c:[LU3/q;

    .line 52
    .line 53
    aget-object v3, v3, p1

    .line 54
    .line 55
    invoke-interface {v3}, LU3/q;->getSelectedFormat()Lz3/r;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-static {v3}, Lz3/r;->c(Lz3/r;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-static {v2, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    new-instance v4, LU3/w;

    .line 74
    .line 75
    iget-object v0, v1, LU3/w;->b:[LI3/w0;

    .line 76
    .line 77
    invoke-virtual {v0}, [LI3/w0;->clone()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, [LI3/w0;

    .line 82
    .line 83
    iget-object v2, v1, LU3/w;->c:[LU3/q;

    .line 84
    .line 85
    invoke-virtual {v2}, [LU3/q;->clone()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, [LU3/q;

    .line 90
    .line 91
    iget-object v3, v1, LU3/w;->d:Lz3/Q;

    .line 92
    .line 93
    iget-object v1, v1, LU3/w;->e:LU3/t$a;

    .line 94
    .line 95
    invoke-direct {v4, v0, v2, v3, v1}, LU3/w;-><init>([LI3/w0;[LU3/q;Lz3/Q;LU3/t$a;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, v4, LU3/w;->b:[LI3/w0;

    .line 99
    .line 100
    const/4 v1, 0x0

    .line 101
    aput-object v1, v0, p1

    .line 102
    .line 103
    iget-object v0, v4, LU3/w;->c:[LU3/q;

    .line 104
    .line 105
    aput-object v1, v0, p1

    .line 106
    .line 107
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/d;->i(I)V

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 111
    .line 112
    iget-object v3, p1, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 113
    .line 114
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 115
    .line 116
    iget-wide v5, p0, LI3/s0;->s:J

    .line 117
    .line 118
    iget-object p0, v3, LI3/d0;->j:[Landroidx/media3/exoplayer/k;

    .line 119
    .line 120
    array-length p0, p0

    .line 121
    new-array v8, p0, [Z

    .line 122
    .line 123
    const/4 v7, 0x0

    .line 124
    invoke-virtual/range {v3 .. v8}, LI3/d0;->a(LU3/w;JZ[Z)J

    .line 125
    .line 126
    .line 127
    return-void
.end method

.method public final G(IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->c:[Z

    .line 2
    .line 3
    aget-boolean v1, v0, p1

    .line 4
    .line 5
    if-eq v1, p2, :cond_0

    .line 6
    .line 7
    aput-boolean p2, v0, p1

    .line 8
    .line 9
    new-instance v0, LI3/V;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1, p2}, LI3/V;-><init>(Landroidx/media3/exoplayer/d;IZ)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->a0:LC3/t;

    .line 15
    .line 16
    invoke-interface {p0, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final H()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/h;->b()Lz3/M;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/d;->v(Lz3/M;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final I(Landroidx/media3/exoplayer/d$c;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 5
    .line 6
    .line 7
    iget v0, p1, Landroidx/media3/exoplayer/d$c;->a:I

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v3, v2, Landroidx/media3/exoplayer/h;->b:Ljava/util/ArrayList;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    iget v5, p1, Landroidx/media3/exoplayer/d$c;->b:I

    .line 18
    .line 19
    iget v6, p1, Landroidx/media3/exoplayer/d$c;->c:I

    .line 20
    .line 21
    if-ltz v0, :cond_0

    .line 22
    .line 23
    if-gt v0, v5, :cond_0

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    if-gt v5, v7, :cond_0

    .line 30
    .line 31
    if-ltz v6, :cond_0

    .line 32
    .line 33
    move v7, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v7, v4

    .line 36
    :goto_0
    invoke-static {v7}, LF3/m;->n(Z)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p1, Landroidx/media3/exoplayer/d$c;->d:LR3/L;

    .line 40
    .line 41
    iput-object p1, v2, Landroidx/media3/exoplayer/h;->j:LR3/L;

    .line 42
    .line 43
    if-eq v0, v5, :cond_3

    .line 44
    .line 45
    if-ne v0, v6, :cond_1

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_1
    invoke-static {v0, v6}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    sub-int v7, v5, v0

    .line 53
    .line 54
    add-int/2addr v7, v6

    .line 55
    sub-int/2addr v7, v1

    .line 56
    add-int/lit8 v1, v5, -0x1

    .line 57
    .line 58
    invoke-static {v7, v1}, Ljava/lang/Math;->max(II)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    check-cast v7, Landroidx/media3/exoplayer/h$c;

    .line 67
    .line 68
    iget v7, v7, Landroidx/media3/exoplayer/h$c;->d:I

    .line 69
    .line 70
    invoke-static {v0, v5, v6, v3}, LC3/d0;->M(IIILjava/util/ArrayList;)V

    .line 71
    .line 72
    .line 73
    :goto_1
    if-gt p1, v1, :cond_2

    .line 74
    .line 75
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Landroidx/media3/exoplayer/h$c;

    .line 80
    .line 81
    iput v7, v0, Landroidx/media3/exoplayer/h$c;->d:I

    .line 82
    .line 83
    iget-object v0, v0, Landroidx/media3/exoplayer/h$c;->a:LR3/s;

    .line 84
    .line 85
    iget-object v0, v0, LR3/s;->o:LR3/s$a;

    .line 86
    .line 87
    iget-object v0, v0, LR3/o;->e:Lz3/M;

    .line 88
    .line 89
    invoke-virtual {v0}, Lz3/M;->o()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    add-int/2addr v7, v0

    .line 94
    add-int/lit8 p1, p1, 0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-virtual {v2}, Landroidx/media3/exoplayer/h;->b()Lz3/M;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    goto :goto_3

    .line 102
    :cond_3
    :goto_2
    invoke-virtual {v2}, Landroidx/media3/exoplayer/h;->b()Lz3/M;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    :goto_3
    invoke-virtual {p0, p1, v4}, Landroidx/media3/exoplayer/d;->v(Lz3/M;Z)V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public final J()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0, v0, v0, v1}, Landroidx/media3/exoplayer/d;->O(ZZZZ)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->Y:LJ3/R0;

    .line 12
    .line 13
    iget-object v3, p0, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 14
    .line 15
    invoke-interface {v3, v2}, Landroidx/media3/exoplayer/e;->b(LJ3/R0;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 19
    .line 20
    iget-object v2, v2, LI3/s0;->a:Lz3/M;

    .line 21
    .line 22
    invoke-virtual {v2}, Lz3/M;->p()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v2, v3

    .line 32
    :goto_0
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/d;->n0(I)V

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 36
    .line 37
    iget-boolean v4, v2, LI3/s0;->l:Z

    .line 38
    .line 39
    iget v5, v2, LI3/s0;->e:I

    .line 40
    .line 41
    iget-object v6, p0, Landroidx/media3/exoplayer/d;->c0:LA3/g;

    .line 42
    .line 43
    invoke-virtual {v6, v5, v4}, LA3/g;->d(IZ)I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    iget v6, v2, LI3/s0;->n:I

    .line 48
    .line 49
    iget v2, v2, LI3/s0;->m:I

    .line 50
    .line 51
    invoke-virtual {p0, v5, v6, v2, v4}, Landroidx/media3/exoplayer/d;->A0(IIIZ)V

    .line 52
    .line 53
    .line 54
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->g:LV3/d;

    .line 55
    .line 56
    invoke-interface {v2}, LV3/d;->getTransferListener()LV3/g;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iget-object v4, p0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 61
    .line 62
    iget-boolean v5, v4, Landroidx/media3/exoplayer/h;->k:Z

    .line 63
    .line 64
    xor-int/2addr v5, v1

    .line 65
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 66
    .line 67
    .line 68
    iput-object v2, v4, Landroidx/media3/exoplayer/h;->l:LF3/C;

    .line 69
    .line 70
    :goto_1
    iget-object v2, v4, Landroidx/media3/exoplayer/h;->b:Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-ge v0, v5, :cond_1

    .line 77
    .line 78
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Landroidx/media3/exoplayer/h$c;

    .line 83
    .line 84
    invoke-virtual {v4, v2}, Landroidx/media3/exoplayer/h;->e(Landroidx/media3/exoplayer/h$c;)V

    .line 85
    .line 86
    .line 87
    iget-object v5, v4, Landroidx/media3/exoplayer/h;->g:Ljava/util/HashSet;

    .line 88
    .line 89
    invoke-virtual {v5, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    add-int/lit8 v0, v0, 0x1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_1
    iput-boolean v1, v4, Landroidx/media3/exoplayer/h;->k:Z

    .line 96
    .line 97
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 98
    .line 99
    invoke-interface {p0, v3}, LC3/t;->sendEmptyMessage(I)Z

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public final K(LC3/n;)V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->j:LI3/t0;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    :try_start_0
    invoke-virtual {p0, v3, v2, v3, v2}, Landroidx/media3/exoplayer/d;->O(ZZZZ)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->L()V

    .line 11
    .line 12
    .line 13
    iget-object v4, p0, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 14
    .line 15
    iget-object v5, p0, Landroidx/media3/exoplayer/d;->Y:LJ3/R0;

    .line 16
    .line 17
    invoke-interface {v4, v5}, Landroidx/media3/exoplayer/e;->d(LJ3/R0;)V

    .line 18
    .line 19
    .line 20
    iget-object v4, p0, Landroidx/media3/exoplayer/d;->c0:LA3/g;

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    iput-object v5, v4, LA3/g;->c:Landroidx/media3/exoplayer/d;

    .line 24
    .line 25
    invoke-virtual {v4}, LA3/g;->a()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v4, v2}, LA3/g;->c(I)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->d:LU3/v;

    .line 32
    .line 33
    invoke-virtual {v2}, LU3/v;->d()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v3}, Landroidx/media3/exoplayer/d;->n0(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    invoke-interface {v1}, LC3/t;->b()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, LI3/t0;->a()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, LC3/n;->d()Z

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    invoke-interface {v1}, LC3/t;->b()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, LI3/t0;->a()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, LC3/n;->d()Z

    .line 57
    .line 58
    .line 59
    throw p0
.end method

.method public final L()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 4
    .line 5
    array-length v2, v2

    .line 6
    if-ge v1, v2, :cond_1

    .line 7
    .line 8
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->b:[Landroidx/media3/exoplayer/k;

    .line 9
    .line 10
    aget-object v2, v2, v1

    .line 11
    .line 12
    check-cast v2, Landroidx/media3/exoplayer/a;

    .line 13
    .line 14
    iget-object v3, v2, Landroidx/media3/exoplayer/a;->a:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter v3

    .line 17
    const/4 v4, 0x0

    .line 18
    :try_start_0
    iput-object v4, v2, Landroidx/media3/exoplayer/a;->T:Landroidx/media3/exoplayer/k$a;

    .line 19
    .line 20
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 22
    .line 23
    aget-object v2, v2, v1

    .line 24
    .line 25
    iget-object v3, v2, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 26
    .line 27
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->release()V

    .line 28
    .line 29
    .line 30
    iput-boolean v0, v2, LI3/x0;->e:Z

    .line 31
    .line 32
    iget-object v3, v2, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 33
    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->release()V

    .line 37
    .line 38
    .line 39
    iput-boolean v0, v2, LI3/x0;->f:Z

    .line 40
    .line 41
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw p0

    .line 47
    :cond_1
    return-void
.end method

.method public final M(IILR3/L;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    if-gt p1, p2, :cond_0

    .line 16
    .line 17
    iget-object v3, v0, Landroidx/media3/exoplayer/h;->b:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-gt p2, v3, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v1, v2

    .line 27
    :goto_0
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 28
    .line 29
    .line 30
    iput-object p3, v0, Landroidx/media3/exoplayer/h;->j:LR3/L;

    .line 31
    .line 32
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/h;->g(II)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Landroidx/media3/exoplayer/h;->b()Lz3/M;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0, p1, v2}, Landroidx/media3/exoplayer/d;->v(Lz3/M;Z)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final N()V
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 4
    .line 5
    invoke-virtual {v1}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v1, v1, Lz3/E;->a:F

    .line 10
    .line 11
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 12
    .line 13
    iget-object v3, v2, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 14
    .line 15
    iget-object v2, v2, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 16
    .line 17
    const/4 v10, 0x1

    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v11, v3

    .line 20
    move v3, v10

    .line 21
    :goto_0
    if-eqz v11, :cond_13

    .line 22
    .line 23
    iget-boolean v5, v11, LI3/d0;->e:Z

    .line 24
    .line 25
    if-nez v5, :cond_0

    .line 26
    .line 27
    goto/16 :goto_a

    .line 28
    .line 29
    :cond_0
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 30
    .line 31
    iget-object v6, v5, LI3/s0;->a:Lz3/M;

    .line 32
    .line 33
    iget-boolean v5, v5, LI3/s0;->l:Z

    .line 34
    .line 35
    invoke-virtual {v11, v1, v6, v5}, LI3/d0;->j(FLz3/M;Z)LU3/w;

    .line 36
    .line 37
    .line 38
    move-result-object v12

    .line 39
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 40
    .line 41
    iget-object v5, v5, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 42
    .line 43
    if-ne v11, v5, :cond_1

    .line 44
    .line 45
    move-object v14, v12

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move-object v14, v4

    .line 48
    :goto_1
    iget-object v4, v11, LI3/d0;->o:LU3/w;

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    if-eqz v4, :cond_6

    .line 52
    .line 53
    iget-object v6, v4, LU3/w;->c:[LU3/q;

    .line 54
    .line 55
    array-length v6, v6

    .line 56
    iget-object v7, v12, LU3/w;->c:[LU3/q;

    .line 57
    .line 58
    array-length v8, v7

    .line 59
    if-eq v6, v8, :cond_2

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    move v6, v5

    .line 63
    :goto_2
    array-length v8, v7

    .line 64
    if-ge v6, v8, :cond_4

    .line 65
    .line 66
    invoke-virtual {v12, v4, v6}, LU3/w;->a(LU3/w;I)Z

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    if-nez v8, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    if-ne v11, v2, :cond_5

    .line 77
    .line 78
    move v3, v5

    .line 79
    :cond_5
    iget-object v11, v11, LI3/d0;->m:LI3/d0;

    .line 80
    .line 81
    move-object v4, v14

    .line 82
    goto :goto_0

    .line 83
    :cond_6
    :goto_3
    const/4 v1, 0x4

    .line 84
    if-eqz v3, :cond_11

    .line 85
    .line 86
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 87
    .line 88
    iget-object v13, v2, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 89
    .line 90
    invoke-virtual {v2, v13}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    and-int/2addr v2, v10

    .line 95
    if-eqz v2, :cond_7

    .line 96
    .line 97
    move/from16 v17, v10

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_7
    move/from16 v17, v5

    .line 101
    .line 102
    :goto_4
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 103
    .line 104
    array-length v2, v2

    .line 105
    new-array v2, v2, [Z

    .line 106
    .line 107
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 111
    .line 112
    iget-wide v3, v3, LI3/s0;->s:J

    .line 113
    .line 114
    move-object/from16 v18, v2

    .line 115
    .line 116
    move-wide v15, v3

    .line 117
    invoke-virtual/range {v13 .. v18}, LI3/d0;->a(LU3/w;JZ[Z)J

    .line 118
    .line 119
    .line 120
    move-result-wide v2

    .line 121
    iget-object v4, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 122
    .line 123
    iget v6, v4, LI3/s0;->e:I

    .line 124
    .line 125
    if-eq v6, v1, :cond_8

    .line 126
    .line 127
    iget-wide v6, v4, LI3/s0;->s:J

    .line 128
    .line 129
    cmp-long v4, v2, v6

    .line 130
    .line 131
    if-eqz v4, :cond_8

    .line 132
    .line 133
    move v8, v10

    .line 134
    goto :goto_5

    .line 135
    :cond_8
    move v8, v5

    .line 136
    :goto_5
    iget-object v4, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 137
    .line 138
    move v6, v1

    .line 139
    iget-object v1, v4, LI3/s0;->b:LR3/v$b;

    .line 140
    .line 141
    iget-wide v11, v4, LI3/s0;->c:J

    .line 142
    .line 143
    iget-wide v14, v4, LI3/s0;->d:J

    .line 144
    .line 145
    const/4 v9, 0x5

    .line 146
    move-wide/from16 v19, v11

    .line 147
    .line 148
    move v11, v5

    .line 149
    move-wide/from16 v4, v19

    .line 150
    .line 151
    move-wide/from16 v19, v14

    .line 152
    .line 153
    move v14, v6

    .line 154
    move-wide/from16 v6, v19

    .line 155
    .line 156
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    iput-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 161
    .line 162
    if-eqz v8, :cond_9

    .line 163
    .line 164
    invoke-virtual {v0, v2, v3, v10}, Landroidx/media3/exoplayer/d;->Q(JZ)V

    .line 165
    .line 166
    .line 167
    :cond_9
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->h()V

    .line 168
    .line 169
    .line 170
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 171
    .line 172
    array-length v1, v1

    .line 173
    new-array v1, v1, [Z

    .line 174
    .line 175
    move v5, v11

    .line 176
    :goto_6
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 177
    .line 178
    array-length v3, v2

    .line 179
    if-ge v5, v3, :cond_f

    .line 180
    .line 181
    aget-object v2, v2, v5

    .line 182
    .line 183
    invoke-virtual {v2}, LI3/x0;->b()I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 188
    .line 189
    aget-object v3, v3, v5

    .line 190
    .line 191
    invoke-virtual {v3}, LI3/x0;->f()Z

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    aput-boolean v3, v1, v5

    .line 196
    .line 197
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 198
    .line 199
    aget-object v3, v3, v5

    .line 200
    .line 201
    iget-object v4, v13, LI3/d0;->c:[LR3/J;

    .line 202
    .line 203
    aget-object v4, v4, v5

    .line 204
    .line 205
    iget-object v6, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 206
    .line 207
    iget-wide v7, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 208
    .line 209
    aget-boolean v9, v18, v5

    .line 210
    .line 211
    iget-object v12, v3, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 212
    .line 213
    invoke-static {v12}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 214
    .line 215
    .line 216
    move-result v15

    .line 217
    if-eqz v15, :cond_b

    .line 218
    .line 219
    invoke-interface {v12}, Landroidx/media3/exoplayer/j;->getStream()LR3/J;

    .line 220
    .line 221
    .line 222
    move-result-object v15

    .line 223
    if-eq v4, v15, :cond_a

    .line 224
    .line 225
    invoke-virtual {v3, v12, v6}, LI3/x0;->a(Landroidx/media3/exoplayer/j;LI3/h;)V

    .line 226
    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_a
    if-eqz v9, :cond_b

    .line 230
    .line 231
    invoke-interface {v12, v7, v8, v10}, Landroidx/media3/exoplayer/j;->k(JZ)V

    .line 232
    .line 233
    .line 234
    :cond_b
    :goto_7
    iget-object v12, v3, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 235
    .line 236
    if-eqz v12, :cond_d

    .line 237
    .line 238
    invoke-static {v12}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 239
    .line 240
    .line 241
    move-result v15

    .line 242
    if-eqz v15, :cond_d

    .line 243
    .line 244
    invoke-interface {v12}, Landroidx/media3/exoplayer/j;->getStream()LR3/J;

    .line 245
    .line 246
    .line 247
    move-result-object v15

    .line 248
    if-eq v4, v15, :cond_c

    .line 249
    .line 250
    invoke-virtual {v3, v12, v6}, LI3/x0;->a(Landroidx/media3/exoplayer/j;LI3/h;)V

    .line 251
    .line 252
    .line 253
    goto :goto_8

    .line 254
    :cond_c
    if-eqz v9, :cond_d

    .line 255
    .line 256
    invoke-interface {v12, v7, v8, v10}, Landroidx/media3/exoplayer/j;->k(JZ)V

    .line 257
    .line 258
    .line 259
    :cond_d
    :goto_8
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 260
    .line 261
    aget-object v3, v3, v5

    .line 262
    .line 263
    invoke-virtual {v3}, LI3/x0;->b()I

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    sub-int v3, v2, v3

    .line 268
    .line 269
    if-lez v3, :cond_e

    .line 270
    .line 271
    invoke-virtual {v0, v5, v11}, Landroidx/media3/exoplayer/d;->G(IZ)V

    .line 272
    .line 273
    .line 274
    :cond_e
    iget v3, v0, Landroidx/media3/exoplayer/d;->x0:I

    .line 275
    .line 276
    iget-object v4, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 277
    .line 278
    aget-object v4, v4, v5

    .line 279
    .line 280
    invoke-virtual {v4}, LI3/x0;->b()I

    .line 281
    .line 282
    .line 283
    move-result v4

    .line 284
    sub-int/2addr v2, v4

    .line 285
    sub-int/2addr v3, v2

    .line 286
    iput v3, v0, Landroidx/media3/exoplayer/d;->x0:I

    .line 287
    .line 288
    add-int/lit8 v5, v5, 0x1

    .line 289
    .line 290
    goto :goto_6

    .line 291
    :cond_f
    iget-wide v2, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 292
    .line 293
    invoke-virtual {v0, v1, v2, v3}, Landroidx/media3/exoplayer/d;->l([ZJ)V

    .line 294
    .line 295
    .line 296
    iput-boolean v10, v13, LI3/d0;->h:Z

    .line 297
    .line 298
    :cond_10
    move v6, v14

    .line 299
    goto :goto_9

    .line 300
    :cond_11
    move v14, v1

    .line 301
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 302
    .line 303
    invoke-virtual {v1, v11}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 304
    .line 305
    .line 306
    iget-boolean v1, v11, LI3/d0;->e:Z

    .line 307
    .line 308
    if-eqz v1, :cond_10

    .line 309
    .line 310
    iget-object v1, v11, LI3/d0;->g:LI3/e0;

    .line 311
    .line 312
    iget-wide v1, v1, LI3/e0;->b:J

    .line 313
    .line 314
    iget-wide v3, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 315
    .line 316
    iget-wide v5, v11, LI3/d0;->p:J

    .line 317
    .line 318
    sub-long/2addr v3, v5

    .line 319
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 320
    .line 321
    .line 322
    move-result-wide v1

    .line 323
    iget-boolean v3, v0, Landroidx/media3/exoplayer/d;->b0:Z

    .line 324
    .line 325
    if-eqz v3, :cond_12

    .line 326
    .line 327
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->f()Z

    .line 328
    .line 329
    .line 330
    move-result v3

    .line 331
    if-eqz v3, :cond_12

    .line 332
    .line 333
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 334
    .line 335
    iget-object v3, v3, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 336
    .line 337
    if-ne v3, v11, :cond_12

    .line 338
    .line 339
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->h()V

    .line 340
    .line 341
    .line 342
    :cond_12
    iget-object v3, v11, LI3/d0;->j:[Landroidx/media3/exoplayer/k;

    .line 343
    .line 344
    array-length v3, v3

    .line 345
    new-array v3, v3, [Z

    .line 346
    .line 347
    const/4 v15, 0x0

    .line 348
    move-object/from16 v16, v3

    .line 349
    .line 350
    move v6, v14

    .line 351
    move-wide v13, v1

    .line 352
    invoke-virtual/range {v11 .. v16}, LI3/d0;->a(LU3/w;JZ[Z)J

    .line 353
    .line 354
    .line 355
    :goto_9
    invoke-virtual {v0, v10}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 356
    .line 357
    .line 358
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 359
    .line 360
    iget v1, v1, LI3/s0;->e:I

    .line 361
    .line 362
    if-eq v1, v6, :cond_13

    .line 363
    .line 364
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->C()V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->B0()V

    .line 368
    .line 369
    .line 370
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 371
    .line 372
    const/4 v1, 0x2

    .line 373
    invoke-interface {v0, v1}, LC3/t;->sendEmptyMessage(I)Z

    .line 374
    .line 375
    .line 376
    :cond_13
    :goto_a
    return-void
.end method

.method public final O(ZZZZ)V
    .locals 37

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-interface {v0, v2}, LC3/t;->removeMessages(I)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iput-boolean v2, v1, Landroidx/media3/exoplayer/d;->h0:Z

    .line 11
    .line 12
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->i0:Landroidx/media3/exoplayer/d$g;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 19
    .line 20
    invoke-virtual {v0, v4}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 21
    .line 22
    .line 23
    iput-object v3, v1, Landroidx/media3/exoplayer/d;->i0:Landroidx/media3/exoplayer/d$g;

    .line 24
    .line 25
    :cond_0
    iput-object v3, v1, Landroidx/media3/exoplayer/d;->D0:LI3/k;

    .line 26
    .line 27
    invoke-virtual {v1, v2, v4}, Landroidx/media3/exoplayer/d;->D0(ZZ)V

    .line 28
    .line 29
    .line 30
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 31
    .line 32
    iput-boolean v2, v0, LI3/h;->f:Z

    .line 33
    .line 34
    iget-object v0, v0, LI3/h;->a:LI3/B0;

    .line 35
    .line 36
    iget-boolean v5, v0, LI3/B0;->b:Z

    .line 37
    .line 38
    if-eqz v5, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, LI3/B0;->getPositionUs()J

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    invoke-virtual {v0, v5, v6}, LI3/B0;->a(J)V

    .line 45
    .line 46
    .line 47
    iput-boolean v2, v0, LI3/B0;->b:Z

    .line 48
    .line 49
    :cond_1
    const-wide v5, 0xe8d4a51000L

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    iput-wide v5, v1, Landroidx/media3/exoplayer/d;->z0:J

    .line 55
    .line 56
    move v0, v2

    .line 57
    :goto_0
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    :try_start_0
    iget-object v7, v1, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 63
    .line 64
    array-length v7, v7

    .line 65
    if-ge v0, v7, :cond_2

    .line 66
    .line 67
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/d;->i(I)V

    .line 68
    .line 69
    .line 70
    add-int/2addr v0, v4

    .line 71
    goto :goto_0

    .line 72
    :cond_2
    iput-wide v5, v1, Landroidx/media3/exoplayer/d;->G0:J
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch LI3/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catch_0
    move-exception v0

    .line 76
    const-string v7, "Disable failed."

    .line 77
    .line 78
    invoke-static {v7, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    :goto_1
    if-eqz p1, :cond_3

    .line 82
    .line 83
    iget-object v7, v1, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 84
    .line 85
    array-length v8, v7

    .line 86
    move v9, v2

    .line 87
    :goto_2
    if-ge v9, v8, :cond_3

    .line 88
    .line 89
    aget-object v0, v7, v9

    .line 90
    .line 91
    :try_start_1
    invoke-virtual {v0}, LI3/x0;->j()V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 92
    .line 93
    .line 94
    goto :goto_3

    .line 95
    :catch_1
    move-exception v0

    .line 96
    const-string v10, "Reset failed."

    .line 97
    .line 98
    invoke-static {v10, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    :goto_3
    add-int/2addr v9, v4

    .line 102
    goto :goto_2

    .line 103
    :cond_3
    iput v2, v1, Landroidx/media3/exoplayer/d;->x0:I

    .line 104
    .line 105
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 106
    .line 107
    iget-object v7, v0, LI3/s0;->b:LR3/v$b;

    .line 108
    .line 109
    iget-wide v8, v0, LI3/s0;->s:J

    .line 110
    .line 111
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 112
    .line 113
    iget-object v0, v0, LI3/s0;->b:LR3/v$b;

    .line 114
    .line 115
    invoke-virtual {v0}, LR3/v$b;->b()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_5

    .line 120
    .line 121
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 122
    .line 123
    iget-object v10, v1, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 124
    .line 125
    iget-object v11, v0, LI3/s0;->b:LR3/v$b;

    .line 126
    .line 127
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 128
    .line 129
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    if-nez v12, :cond_5

    .line 134
    .line 135
    iget-object v11, v11, LR3/v$b;->a:Ljava/lang/Object;

    .line 136
    .line 137
    invoke-virtual {v0, v11, v10}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    iget-boolean v0, v0, Lz3/M$b;->f:Z

    .line 142
    .line 143
    if-eqz v0, :cond_4

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_4
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 147
    .line 148
    iget-wide v10, v0, LI3/s0;->s:J

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_5
    :goto_4
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 152
    .line 153
    iget-wide v10, v0, LI3/s0;->c:J

    .line 154
    .line 155
    :goto_5
    if-eqz p2, :cond_7

    .line 156
    .line 157
    iput-object v3, v1, Landroidx/media3/exoplayer/d;->y0:Landroidx/media3/exoplayer/d$g;

    .line 158
    .line 159
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 160
    .line 161
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 162
    .line 163
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/d;->o(Lz3/M;)Landroid/util/Pair;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    iget-object v7, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v7, LR3/v$b;

    .line 170
    .line 171
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v0, Ljava/lang/Long;

    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 176
    .line 177
    .line 178
    move-result-wide v8

    .line 179
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 180
    .line 181
    iget-object v0, v0, LI3/s0;->b:LR3/v$b;

    .line 182
    .line 183
    invoke-virtual {v7, v0}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-nez v0, :cond_6

    .line 188
    .line 189
    move v0, v4

    .line 190
    :goto_6
    move-wide v13, v5

    .line 191
    move-wide v15, v8

    .line 192
    goto :goto_7

    .line 193
    :cond_6
    move v0, v2

    .line 194
    goto :goto_6

    .line 195
    :cond_7
    move v0, v2

    .line 196
    move-wide v15, v8

    .line 197
    move-wide v13, v10

    .line 198
    :goto_7
    iget-object v5, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 199
    .line 200
    invoke-virtual {v5}, Landroidx/media3/exoplayer/g;->b()V

    .line 201
    .line 202
    .line 203
    iput-boolean v2, v1, Landroidx/media3/exoplayer/d;->r0:Z

    .line 204
    .line 205
    iget-object v5, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 206
    .line 207
    iget-object v5, v5, LI3/s0;->a:Lz3/M;

    .line 208
    .line 209
    if-eqz p3, :cond_a

    .line 210
    .line 211
    instance-of v6, v5, LI3/v0;

    .line 212
    .line 213
    if-eqz v6, :cond_a

    .line 214
    .line 215
    check-cast v5, LI3/v0;

    .line 216
    .line 217
    iget-object v6, v1, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 218
    .line 219
    iget-object v6, v6, Landroidx/media3/exoplayer/h;->j:LR3/L;

    .line 220
    .line 221
    iget-object v8, v5, LI3/v0;->l:[Lz3/M;

    .line 222
    .line 223
    array-length v9, v8

    .line 224
    new-array v9, v9, [Lz3/M;

    .line 225
    .line 226
    move v10, v2

    .line 227
    :goto_8
    array-length v11, v8

    .line 228
    if-ge v10, v11, :cond_8

    .line 229
    .line 230
    new-instance v11, LI3/u0;

    .line 231
    .line 232
    aget-object v12, v8, v10

    .line 233
    .line 234
    invoke-direct {v11, v12}, LI3/u0;-><init>(Lz3/M;)V

    .line 235
    .line 236
    .line 237
    aput-object v11, v9, v10

    .line 238
    .line 239
    add-int/2addr v10, v4

    .line 240
    goto :goto_8

    .line 241
    :cond_8
    new-instance v4, LI3/v0;

    .line 242
    .line 243
    iget-object v5, v5, LI3/v0;->m:[Ljava/lang/Object;

    .line 244
    .line 245
    invoke-direct {v4, v9, v5, v6}, LI3/v0;-><init>([Lz3/M;[Ljava/lang/Object;LR3/L;)V

    .line 246
    .line 247
    .line 248
    iget v5, v7, LR3/v$b;->b:I

    .line 249
    .line 250
    const/4 v6, -0x1

    .line 251
    if-eq v5, v6, :cond_9

    .line 252
    .line 253
    iget-object v5, v7, LR3/v$b;->a:Ljava/lang/Object;

    .line 254
    .line 255
    iget-object v6, v1, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 256
    .line 257
    invoke-virtual {v4, v5, v6}, LI3/a;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 258
    .line 259
    .line 260
    iget-object v5, v1, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 261
    .line 262
    iget v5, v5, Lz3/M$b;->c:I

    .line 263
    .line 264
    iget-object v6, v1, Landroidx/media3/exoplayer/d;->l:Lz3/M$d;

    .line 265
    .line 266
    const-wide/16 v8, 0x0

    .line 267
    .line 268
    invoke-virtual {v4, v5, v6, v8, v9}, LI3/a;->m(ILz3/M$d;J)Lz3/M$d;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v6}, Lz3/M$d;->a()Z

    .line 272
    .line 273
    .line 274
    move-result v5

    .line 275
    if-eqz v5, :cond_9

    .line 276
    .line 277
    new-instance v5, LR3/v$b;

    .line 278
    .line 279
    iget-object v6, v7, LR3/v$b;->a:Ljava/lang/Object;

    .line 280
    .line 281
    iget-wide v7, v7, LR3/v$b;->d:J

    .line 282
    .line 283
    invoke-direct {v5, v6, v7, v8}, LR3/v$b;-><init>(Ljava/lang/Object;J)V

    .line 284
    .line 285
    .line 286
    move-object v11, v4

    .line 287
    move-object v12, v5

    .line 288
    goto :goto_a

    .line 289
    :cond_9
    move-object v11, v4

    .line 290
    :goto_9
    move-object v12, v7

    .line 291
    goto :goto_a

    .line 292
    :cond_a
    move-object v11, v5

    .line 293
    goto :goto_9

    .line 294
    :goto_a
    new-instance v10, LI3/s0;

    .line 295
    .line 296
    iget-object v4, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 297
    .line 298
    iget v5, v4, LI3/s0;->e:I

    .line 299
    .line 300
    if-eqz p4, :cond_b

    .line 301
    .line 302
    :goto_b
    move-object/from16 v18, v3

    .line 303
    .line 304
    goto :goto_c

    .line 305
    :cond_b
    iget-object v3, v4, LI3/s0;->f:LI3/k;

    .line 306
    .line 307
    goto :goto_b

    .line 308
    :goto_c
    if-eqz v0, :cond_c

    .line 309
    .line 310
    sget-object v3, LR3/T;->d:LR3/T;

    .line 311
    .line 312
    :goto_d
    move-object/from16 v20, v3

    .line 313
    .line 314
    goto :goto_e

    .line 315
    :cond_c
    iget-object v3, v4, LI3/s0;->h:LR3/T;

    .line 316
    .line 317
    goto :goto_d

    .line 318
    :goto_e
    if-eqz v0, :cond_d

    .line 319
    .line 320
    iget-object v3, v1, Landroidx/media3/exoplayer/d;->e:LU3/w;

    .line 321
    .line 322
    :goto_f
    move-object/from16 v21, v3

    .line 323
    .line 324
    goto :goto_10

    .line 325
    :cond_d
    iget-object v3, v4, LI3/s0;->i:LU3/w;

    .line 326
    .line 327
    goto :goto_f

    .line 328
    :goto_10
    if-eqz v0, :cond_e

    .line 329
    .line 330
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 331
    .line 332
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 333
    .line 334
    :goto_11
    move-object/from16 v22, v0

    .line 335
    .line 336
    goto :goto_12

    .line 337
    :cond_e
    iget-object v0, v4, LI3/s0;->j:Ljava/util/List;

    .line 338
    .line 339
    goto :goto_11

    .line 340
    :goto_12
    iget-boolean v0, v4, LI3/s0;->l:Z

    .line 341
    .line 342
    iget v3, v4, LI3/s0;->m:I

    .line 343
    .line 344
    iget v6, v4, LI3/s0;->n:I

    .line 345
    .line 346
    iget-object v4, v4, LI3/s0;->o:Lz3/E;

    .line 347
    .line 348
    const/16 v19, 0x0

    .line 349
    .line 350
    const-wide/16 v30, 0x0

    .line 351
    .line 352
    const-wide/16 v34, 0x0

    .line 353
    .line 354
    const/16 v36, 0x0

    .line 355
    .line 356
    move-object/from16 v23, v12

    .line 357
    .line 358
    move-wide/from16 v28, v15

    .line 359
    .line 360
    move-wide/from16 v32, v15

    .line 361
    .line 362
    move/from16 v24, v0

    .line 363
    .line 364
    move/from16 v25, v3

    .line 365
    .line 366
    move-object/from16 v27, v4

    .line 367
    .line 368
    move/from16 v17, v5

    .line 369
    .line 370
    move/from16 v26, v6

    .line 371
    .line 372
    invoke-direct/range {v10 .. v36}, LI3/s0;-><init>(Lz3/M;LR3/v$b;JJILI3/k;ZLR3/T;LU3/w;Ljava/util/List;LR3/v$b;ZIILz3/E;JJJJZ)V

    .line 373
    .line 374
    .line 375
    iput-object v10, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 376
    .line 377
    if-eqz p3, :cond_11

    .line 378
    .line 379
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 380
    .line 381
    iget-object v3, v0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 382
    .line 383
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 384
    .line 385
    .line 386
    move-result v3

    .line 387
    if-nez v3, :cond_f

    .line 388
    .line 389
    new-instance v3, Ljava/util/ArrayList;

    .line 390
    .line 391
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/g;->o(Ljava/util/ArrayList;)V

    .line 395
    .line 396
    .line 397
    :cond_f
    iget-object v1, v1, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 398
    .line 399
    iget-object v3, v1, Landroidx/media3/exoplayer/h;->f:Ljava/util/HashMap;

    .line 400
    .line 401
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 406
    .line 407
    .line 408
    move-result-object v4

    .line 409
    :goto_13
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    if-eqz v0, :cond_10

    .line 414
    .line 415
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    move-object v5, v0

    .line 420
    check-cast v5, Landroidx/media3/exoplayer/h$b;

    .line 421
    .line 422
    :try_start_2
    iget-object v0, v5, Landroidx/media3/exoplayer/h$b;->a:LR3/v;

    .line 423
    .line 424
    iget-object v6, v5, Landroidx/media3/exoplayer/h$b;->b:LI3/h0;

    .line 425
    .line 426
    invoke-interface {v0, v6}, LR3/v;->d(LR3/v$c;)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    .line 427
    .line 428
    .line 429
    goto :goto_14

    .line 430
    :catch_2
    move-exception v0

    .line 431
    const-string v6, "Failed to release child source."

    .line 432
    .line 433
    invoke-static {v6, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 434
    .line 435
    .line 436
    :goto_14
    iget-object v0, v5, Landroidx/media3/exoplayer/h$b;->a:LR3/v;

    .line 437
    .line 438
    iget-object v6, v5, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h$a;

    .line 439
    .line 440
    invoke-interface {v0, v6}, LR3/v;->n(LR3/z;)V

    .line 441
    .line 442
    .line 443
    iget-object v0, v5, Landroidx/media3/exoplayer/h$b;->a:LR3/v;

    .line 444
    .line 445
    invoke-interface {v0, v6}, LR3/v;->f(Landroidx/media3/exoplayer/drm/j;)V

    .line 446
    .line 447
    .line 448
    goto :goto_13

    .line 449
    :cond_10
    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    .line 450
    .line 451
    .line 452
    iget-object v0, v1, Landroidx/media3/exoplayer/h;->g:Ljava/util/HashSet;

    .line 453
    .line 454
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 455
    .line 456
    .line 457
    iput-boolean v2, v1, Landroidx/media3/exoplayer/h;->k:Z

    .line 458
    .line 459
    :cond_11
    return-void
.end method

.method public final P()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, LI3/d0;->g:LI3/e0;

    .line 8
    .line 9
    iget-boolean v0, v0, LI3/e0;->j:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Landroidx/media3/exoplayer/d;->n0:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iput-boolean v0, p0, Landroidx/media3/exoplayer/d;->o0:Z

    .line 21
    .line 22
    return-void
.end method

.method public final Q(JZ)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const-wide v2, 0xe8d4a51000L

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    :goto_0
    add-long/2addr p1, v2

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-wide v2, v1, LI3/d0;->p:J

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :goto_1
    iput-wide p1, p0, Landroidx/media3/exoplayer/d;->z0:J

    .line 18
    .line 19
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 20
    .line 21
    iget-object v2, v2, LI3/h;->a:LI3/B0;

    .line 22
    .line 23
    invoke-virtual {v2, p1, p2}, LI3/B0;->a(J)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 27
    .line 28
    array-length p2, p1

    .line 29
    const/4 v2, 0x0

    .line 30
    move v3, v2

    .line 31
    :goto_2
    if-ge v3, p2, :cond_2

    .line 32
    .line 33
    aget-object v4, p1, v3

    .line 34
    .line 35
    iget-wide v5, p0, Landroidx/media3/exoplayer/d;->z0:J

    .line 36
    .line 37
    invoke-virtual {v4, v1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    if-eqz v4, :cond_1

    .line 42
    .line 43
    invoke-interface {v4, v5, v6, p3}, Landroidx/media3/exoplayer/j;->k(JZ)V

    .line 44
    .line 45
    .line 46
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    iget-object p0, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 50
    .line 51
    :goto_3
    if-eqz p0, :cond_5

    .line 52
    .line 53
    iget-object p1, p0, LI3/d0;->o:LU3/w;

    .line 54
    .line 55
    iget-object p1, p1, LU3/w;->c:[LU3/q;

    .line 56
    .line 57
    array-length p2, p1

    .line 58
    move p3, v2

    .line 59
    :goto_4
    if-ge p3, p2, :cond_4

    .line 60
    .line 61
    aget-object v0, p1, p3

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    invoke-interface {v0}, LU3/q;->onDiscontinuity()V

    .line 66
    .line 67
    .line 68
    :cond_3
    add-int/lit8 p3, p3, 0x1

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_4
    iget-object p0, p0, LI3/d0;->m:LI3/d0;

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_5
    return-void
.end method

.method public final R(Lz3/M;Lz3/M;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lz3/M;->p()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Lz3/M;->p()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->M:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    add-int/lit8 p1, p1, -0x1

    .line 21
    .line 22
    if-gez p1, :cond_1

    .line 23
    .line 24
    invoke-static {p0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Landroidx/media3/exoplayer/d$d;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    const/4 p0, 0x0

    .line 38
    throw p0
.end method

.method public final U(J)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/media3/exoplayer/d;->g0:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->f0:LI3/z0;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v2

    .line 16
    :goto_0
    const-wide/16 v3, 0x3e8

    .line 17
    .line 18
    sget-wide v5, Landroidx/media3/exoplayer/d;->J0:J

    .line 19
    .line 20
    const/4 v7, 0x3

    .line 21
    if-eqz v1, :cond_6

    .line 22
    .line 23
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 24
    .line 25
    iget v1, v1, LI3/s0;->e:I

    .line 26
    .line 27
    if-ne v1, v7, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-wide v3, v5

    .line 31
    :goto_1
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 32
    .line 33
    array-length v7, v1

    .line 34
    :goto_2
    if-ge v2, v7, :cond_4

    .line 35
    .line 36
    aget-object v8, v1, v2

    .line 37
    .line 38
    iget-wide v9, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 39
    .line 40
    iget-wide v11, v0, Landroidx/media3/exoplayer/d;->A0:J

    .line 41
    .line 42
    iget-object v13, v8, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 43
    .line 44
    invoke-static {v13}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 45
    .line 46
    .line 47
    move-result v14

    .line 48
    if-eqz v14, :cond_2

    .line 49
    .line 50
    invoke-interface {v13, v9, v10, v11, v12}, Landroidx/media3/exoplayer/j;->j(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v13

    .line 54
    goto :goto_3

    .line 55
    :cond_2
    const-wide v13, 0x7fffffffffffffffL

    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    :goto_3
    iget-object v8, v8, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 61
    .line 62
    if-eqz v8, :cond_3

    .line 63
    .line 64
    invoke-interface {v8}, Landroidx/media3/exoplayer/j;->getState()I

    .line 65
    .line 66
    .line 67
    move-result v15

    .line 68
    if-eqz v15, :cond_3

    .line 69
    .line 70
    invoke-interface {v8, v9, v10, v11, v12}, Landroidx/media3/exoplayer/j;->j(JJ)J

    .line 71
    .line 72
    .line 73
    move-result-wide v8

    .line 74
    invoke-static {v13, v14, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 75
    .line 76
    .line 77
    move-result-wide v13

    .line 78
    :cond_3
    invoke-static {v13, v14}, LC3/d0;->e0(J)J

    .line 79
    .line 80
    .line 81
    move-result-wide v8

    .line 82
    invoke-static {v3, v4, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 83
    .line 84
    .line 85
    move-result-wide v3

    .line 86
    add-int/lit8 v2, v2, 0x1

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 90
    .line 91
    invoke-virtual {v1}, LI3/s0;->m()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_8

    .line 96
    .line 97
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 98
    .line 99
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 100
    .line 101
    if-eqz v1, :cond_5

    .line 102
    .line 103
    iget-object v1, v1, LI3/d0;->m:LI3/d0;

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_5
    const/4 v1, 0x0

    .line 107
    :goto_4
    if-eqz v1, :cond_8

    .line 108
    .line 109
    iget-wide v7, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 110
    .line 111
    long-to-float v2, v7

    .line 112
    invoke-static {v3, v4}, LC3/d0;->N(J)J

    .line 113
    .line 114
    .line 115
    move-result-wide v7

    .line 116
    long-to-float v7, v7

    .line 117
    iget-object v8, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 118
    .line 119
    iget-object v8, v8, LI3/s0;->o:Lz3/E;

    .line 120
    .line 121
    iget v8, v8, Lz3/E;->a:F

    .line 122
    .line 123
    mul-float/2addr v7, v8

    .line 124
    add-float/2addr v7, v2

    .line 125
    invoke-virtual {v1}, LI3/d0;->e()J

    .line 126
    .line 127
    .line 128
    move-result-wide v1

    .line 129
    long-to-float v1, v1

    .line 130
    cmpl-float v1, v7, v1

    .line 131
    .line 132
    if-ltz v1, :cond_8

    .line 133
    .line 134
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 135
    .line 136
    .line 137
    move-result-wide v3

    .line 138
    goto :goto_5

    .line 139
    :cond_6
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 140
    .line 141
    iget v1, v1, LI3/s0;->e:I

    .line 142
    .line 143
    if-ne v1, v7, :cond_7

    .line 144
    .line 145
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->r0()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-nez v1, :cond_7

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_7
    move-wide v3, v5

    .line 153
    :cond_8
    :goto_5
    add-long v1, p1, v3

    .line 154
    .line 155
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 156
    .line 157
    invoke-interface {v0, v1, v2}, LC3/t;->f(J)Z

    .line 158
    .line 159
    .line 160
    return-void
.end method

.method public final V(Z)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 4
    .line 5
    iget-object v0, v0, LI3/d0;->g:LI3/e0;

    .line 6
    .line 7
    iget-object v2, v0, LI3/e0;->a:LR3/v$b;

    .line 8
    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 10
    .line 11
    iget-wide v3, v0, LI3/s0;->s:J

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v1, p0

    .line 16
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/d;->X(LR3/v$b;JZZ)J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    iget-object p0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 21
    .line 22
    iget-wide v5, p0, LI3/s0;->s:J

    .line 23
    .line 24
    cmp-long p0, v3, v5

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    iget-object p0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 29
    .line 30
    iget-wide v5, p0, LI3/s0;->c:J

    .line 31
    .line 32
    iget-wide v7, p0, LI3/s0;->d:J

    .line 33
    .line 34
    const/4 v10, 0x5

    .line 35
    move v9, p1

    .line 36
    invoke-virtual/range {v1 .. v10}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    iput-object p0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final W(Landroidx/media3/exoplayer/d$g;)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    iget-boolean v0, v1, Landroidx/media3/exoplayer/d;->h0:Z

    .line 6
    .line 7
    const/4 v9, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->i0:Landroidx/media3/exoplayer/d$g;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v0, v1, Landroidx/media3/exoplayer/d;->j0:I

    .line 15
    .line 16
    add-int/2addr v0, v9

    .line 17
    iput v0, v1, Landroidx/media3/exoplayer/d;->j0:I

    .line 18
    .line 19
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 20
    .line 21
    invoke-virtual {v0, v9}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iput-object v3, v1, Landroidx/media3/exoplayer/d;->i0:Landroidx/media3/exoplayer/d$g;

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 28
    .line 29
    invoke-virtual {v0, v9}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 33
    .line 34
    iget-object v2, v0, LI3/s0;->a:Lz3/M;

    .line 35
    .line 36
    iget v5, v1, Landroidx/media3/exoplayer/d;->s0:I

    .line 37
    .line 38
    iget-boolean v6, v1, Landroidx/media3/exoplayer/d;->t0:Z

    .line 39
    .line 40
    iget-object v7, v1, Landroidx/media3/exoplayer/d;->l:Lz3/M$d;

    .line 41
    .line 42
    iget-object v8, v1, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 43
    .line 44
    const/4 v4, 0x1

    .line 45
    invoke-static/range {v2 .. v8}, Landroidx/media3/exoplayer/d;->S(Lz3/M;Landroidx/media3/exoplayer/d$g;ZIZLz3/M$d;Lz3/M$b;)Landroid/util/Pair;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const/4 v7, 0x0

    .line 50
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 58
    .line 59
    iget-object v2, v2, LI3/s0;->a:Lz3/M;

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/d;->o(Lz3/M;)Landroid/util/Pair;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    iget-object v6, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v6, LR3/v$b;

    .line 68
    .line 69
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v2, Ljava/lang/Long;

    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 74
    .line 75
    .line 76
    move-result-wide v12

    .line 77
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 78
    .line 79
    iget-object v2, v2, LI3/s0;->a:Lz3/M;

    .line 80
    .line 81
    invoke-virtual {v2}, Lz3/M;->p()Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    xor-int/2addr v2, v9

    .line 86
    move-wide v14, v10

    .line 87
    move-wide/from16 v18, v14

    .line 88
    .line 89
    const-wide/16 v16, 0x0

    .line 90
    .line 91
    goto/16 :goto_3

    .line 92
    .line 93
    :cond_2
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 94
    .line 95
    iget-object v6, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v6, Ljava/lang/Long;

    .line 98
    .line 99
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 100
    .line 101
    .line 102
    move-result-wide v12

    .line 103
    iget-wide v14, v3, Landroidx/media3/exoplayer/d$g;->c:J

    .line 104
    .line 105
    cmp-long v6, v14, v10

    .line 106
    .line 107
    if-nez v6, :cond_3

    .line 108
    .line 109
    move-wide v14, v10

    .line 110
    goto :goto_0

    .line 111
    :cond_3
    move-wide v14, v12

    .line 112
    :goto_0
    iget-object v6, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 113
    .line 114
    iget-object v8, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 115
    .line 116
    iget-object v8, v8, LI3/s0;->a:Lz3/M;

    .line 117
    .line 118
    invoke-virtual {v6, v8, v2, v12, v13}, Landroidx/media3/exoplayer/g;->r(Lz3/M;Ljava/lang/Object;J)LR3/v$b;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-virtual {v6}, LR3/v$b;->b()Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-eqz v2, :cond_5

    .line 127
    .line 128
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 129
    .line 130
    iget-object v2, v2, LI3/s0;->a:Lz3/M;

    .line 131
    .line 132
    iget-object v8, v6, LR3/v$b;->a:Ljava/lang/Object;

    .line 133
    .line 134
    iget-object v12, v1, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 135
    .line 136
    invoke-virtual {v2, v8, v12}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 137
    .line 138
    .line 139
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 140
    .line 141
    iget v8, v6, LR3/v$b;->b:I

    .line 142
    .line 143
    invoke-virtual {v2, v8}, Lz3/M$b;->f(I)I

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    iget v8, v6, LR3/v$b;->c:I

    .line 148
    .line 149
    if-ne v2, v8, :cond_4

    .line 150
    .line 151
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 152
    .line 153
    iget-object v2, v2, Lz3/M$b;->g:Lz3/a;

    .line 154
    .line 155
    iget-wide v12, v2, Lz3/a;->b:J

    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_4
    const-wide/16 v12, 0x0

    .line 159
    .line 160
    :goto_1
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 161
    .line 162
    iget-object v2, v2, Lz3/M$b;->g:Lz3/a;

    .line 163
    .line 164
    iget v8, v6, LR3/v$b;->b:I

    .line 165
    .line 166
    invoke-virtual {v2, v8}, Lz3/a;->a(I)Lz3/a$a;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    const-wide/16 v16, 0x0

    .line 171
    .line 172
    iget-wide v4, v2, Lz3/a$a;->a:J

    .line 173
    .line 174
    move-wide/from16 v18, v10

    .line 175
    .line 176
    iget-wide v10, v2, Lz3/a$a;->j:J

    .line 177
    .line 178
    add-long/2addr v4, v10

    .line 179
    invoke-static {v14, v15, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 180
    .line 181
    .line 182
    move-result-wide v14

    .line 183
    :goto_2
    move v2, v9

    .line 184
    goto :goto_3

    .line 185
    :cond_5
    move-wide/from16 v18, v10

    .line 186
    .line 187
    const-wide/16 v16, 0x0

    .line 188
    .line 189
    iget-wide v4, v3, Landroidx/media3/exoplayer/d$g;->c:J

    .line 190
    .line 191
    cmp-long v2, v4, v18

    .line 192
    .line 193
    if-nez v2, :cond_6

    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_6
    move v2, v7

    .line 197
    :goto_3
    :try_start_0
    iget-object v4, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 198
    .line 199
    iget-object v4, v4, LI3/s0;->a:Lz3/M;

    .line 200
    .line 201
    invoke-virtual {v4}, Lz3/M;->p()Z

    .line 202
    .line 203
    .line 204
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 205
    if-eqz v4, :cond_7

    .line 206
    .line 207
    :try_start_1
    iput-object v3, v1, Landroidx/media3/exoplayer/d;->y0:Landroidx/media3/exoplayer/d$g;

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :catchall_0
    move-exception v0

    .line 211
    move v9, v2

    .line 212
    move-object v2, v6

    .line 213
    :goto_4
    move-wide v3, v12

    .line 214
    move-wide v5, v14

    .line 215
    goto/16 :goto_12

    .line 216
    .line 217
    :cond_7
    const/4 v3, 0x4

    .line 218
    if-nez v0, :cond_9

    .line 219
    .line 220
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 221
    .line 222
    iget v0, v0, LI3/s0;->e:I

    .line 223
    .line 224
    if-eq v0, v9, :cond_8

    .line 225
    .line 226
    invoke-virtual {v1, v3}, Landroidx/media3/exoplayer/d;->n0(I)V

    .line 227
    .line 228
    .line 229
    :cond_8
    invoke-virtual {v1, v7, v9, v7, v9}, Landroidx/media3/exoplayer/d;->O(ZZZZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 230
    .line 231
    .line 232
    :goto_5
    move v9, v2

    .line 233
    move-object v2, v6

    .line 234
    move-wide v3, v12

    .line 235
    move-wide v5, v14

    .line 236
    goto/16 :goto_d

    .line 237
    .line 238
    :cond_9
    :try_start_2
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 239
    .line 240
    iget-object v0, v0, LI3/s0;->b:LR3/v$b;

    .line 241
    .line 242
    invoke-virtual {v6, v0}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_7

    .line 246
    if-eqz v0, :cond_e

    .line 247
    .line 248
    :try_start_3
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 249
    .line 250
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 251
    .line 252
    if-eqz v0, :cond_b

    .line 253
    .line 254
    :try_start_4
    iget-boolean v4, v0, LI3/d0;->e:Z

    .line 255
    .line 256
    if-eqz v4, :cond_b

    .line 257
    .line 258
    cmp-long v4, v12, v16

    .line 259
    .line 260
    if-eqz v4, :cond_b

    .line 261
    .line 262
    iget-object v0, v0, LI3/d0;->a:Ljava/lang/Object;

    .line 263
    .line 264
    iget-object v4, v1, Landroidx/media3/exoplayer/d;->l:Lz3/M$d;

    .line 265
    .line 266
    iget-wide v4, v4, Lz3/M$d;->n:J

    .line 267
    .line 268
    iget-boolean v8, v1, Landroidx/media3/exoplayer/d;->g0:Z

    .line 269
    .line 270
    if-eqz v8, :cond_a

    .line 271
    .line 272
    cmp-long v4, v4, v18

    .line 273
    .line 274
    if-eqz v4, :cond_a

    .line 275
    .line 276
    iget-object v4, v1, Landroidx/media3/exoplayer/d;->f0:LI3/z0;

    .line 277
    .line 278
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 279
    .line 280
    .line 281
    :cond_a
    iget-object v4, v1, Landroidx/media3/exoplayer/d;->e0:LI3/A0;

    .line 282
    .line 283
    invoke-interface {v0, v12, v13, v4}, LR3/u;->i(JLI3/A0;)J

    .line 284
    .line 285
    .line 286
    move-result-wide v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 287
    goto :goto_6

    .line 288
    :cond_b
    move-wide v4, v12

    .line 289
    :goto_6
    :try_start_5
    invoke-static {v4, v5}, LC3/d0;->e0(J)J

    .line 290
    .line 291
    .line 292
    move-result-wide v10

    .line 293
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 294
    .line 295
    iget-wide v7, v0, LI3/s0;->s:J

    .line 296
    .line 297
    invoke-static {v7, v8}, LC3/d0;->e0(J)J

    .line 298
    .line 299
    .line 300
    move-result-wide v7

    .line 301
    cmp-long v0, v10, v7

    .line 302
    .line 303
    if-nez v0, :cond_c

    .line 304
    .line 305
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 306
    .line 307
    iget v7, v0, LI3/s0;->e:I

    .line 308
    .line 309
    const/4 v8, 0x2

    .line 310
    if-eq v7, v8, :cond_d

    .line 311
    .line 312
    const/4 v8, 0x3

    .line 313
    if-ne v7, v8, :cond_c

    .line 314
    .line 315
    goto :goto_7

    .line 316
    :cond_c
    move v7, v2

    .line 317
    move-object v2, v6

    .line 318
    goto :goto_9

    .line 319
    :cond_d
    :goto_7
    iget-wide v3, v0, LI3/s0;->s:J
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 320
    .line 321
    const/4 v10, 0x2

    .line 322
    move-wide v7, v3

    .line 323
    move v9, v2

    .line 324
    move-object v2, v6

    .line 325
    move-wide v5, v14

    .line 326
    :goto_8
    invoke-virtual/range {v1 .. v10}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    iput-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 331
    .line 332
    return-void

    .line 333
    :catchall_1
    move-exception v0

    .line 334
    move v7, v2

    .line 335
    move-object v2, v6

    .line 336
    move v9, v7

    .line 337
    goto :goto_4

    .line 338
    :cond_e
    move v7, v2

    .line 339
    move-object v2, v6

    .line 340
    move-wide v4, v12

    .line 341
    :goto_9
    :try_start_6
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 342
    .line 343
    iget v0, v0, LI3/s0;->e:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 344
    .line 345
    if-ne v0, v3, :cond_f

    .line 346
    .line 347
    move v6, v9

    .line 348
    goto :goto_a

    .line 349
    :cond_f
    const/4 v6, 0x0

    .line 350
    :goto_a
    :try_start_7
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 351
    .line 352
    iget-object v3, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 353
    .line 354
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 355
    .line 356
    if-eq v3, v0, :cond_10

    .line 357
    .line 358
    move-wide v3, v4

    .line 359
    move v5, v9

    .line 360
    goto :goto_b

    .line 361
    :cond_10
    move-wide v3, v4

    .line 362
    const/4 v5, 0x0

    .line 363
    :goto_b
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/d;->X(LR3/v$b;JZZ)J

    .line 364
    .line 365
    .line 366
    move-result-wide v10
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 367
    cmp-long v0, v12, v10

    .line 368
    .line 369
    if-eqz v0, :cond_11

    .line 370
    .line 371
    goto :goto_c

    .line 372
    :cond_11
    const/4 v9, 0x0

    .line 373
    :goto_c
    or-int/2addr v9, v7

    .line 374
    :try_start_8
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 375
    .line 376
    move-object v3, v2

    .line 377
    :try_start_9
    iget-object v2, v0, LI3/s0;->a:Lz3/M;

    .line 378
    .line 379
    iget-object v5, v0, LI3/s0;->b:LR3/v$b;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 380
    .line 381
    const/4 v8, 0x1

    .line 382
    move-object v4, v2

    .line 383
    move-wide v6, v14

    .line 384
    :try_start_a
    invoke-virtual/range {v1 .. v8}, Landroidx/media3/exoplayer/d;->C0(Lz3/M;LR3/v$b;Lz3/M;LR3/v$b;JZ)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 385
    .line 386
    .line 387
    move-object v2, v3

    .line 388
    move-wide v5, v6

    .line 389
    move-wide v3, v10

    .line 390
    :goto_d
    const/4 v10, 0x2

    .line 391
    move-wide v7, v3

    .line 392
    move-object/from16 v1, p0

    .line 393
    .line 394
    goto :goto_8

    .line 395
    :catchall_2
    move-exception v0

    .line 396
    move-object v2, v3

    .line 397
    move-wide v5, v6

    .line 398
    :goto_e
    move-wide v3, v10

    .line 399
    goto :goto_12

    .line 400
    :catchall_3
    move-exception v0

    .line 401
    move-object v2, v3

    .line 402
    :goto_f
    move-wide v5, v14

    .line 403
    goto :goto_e

    .line 404
    :catchall_4
    move-exception v0

    .line 405
    goto :goto_f

    .line 406
    :catchall_5
    move-exception v0

    .line 407
    goto :goto_11

    .line 408
    :goto_10
    move v9, v7

    .line 409
    move-wide v3, v12

    .line 410
    goto :goto_12

    .line 411
    :catchall_6
    move-exception v0

    .line 412
    :goto_11
    move-wide v5, v14

    .line 413
    goto :goto_10

    .line 414
    :catchall_7
    move-exception v0

    .line 415
    move v7, v2

    .line 416
    move-object v2, v6

    .line 417
    goto :goto_11

    .line 418
    :goto_12
    const/4 v10, 0x2

    .line 419
    move-wide v7, v3

    .line 420
    invoke-virtual/range {v1 .. v10}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 421
    .line 422
    .line 423
    move-result-object v2

    .line 424
    iput-object v2, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 425
    .line 426
    throw v0
.end method

.method public final X(LR3/v$b;JZZ)J
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->v0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/d;->D0(ZZ)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    if-nez p5, :cond_0

    .line 11
    .line 12
    iget-object p5, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 13
    .line 14
    iget p5, p5, LI3/s0;->e:I

    .line 15
    .line 16
    const/4 v3, 0x3

    .line 17
    if-ne p5, v3, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/d;->n0(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object p5, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 23
    .line 24
    iget-object p5, p5, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 25
    .line 26
    move-object v3, p5

    .line 27
    :goto_0
    if-eqz v3, :cond_3

    .line 28
    .line 29
    iget-object v4, v3, LI3/d0;->g:LI3/e0;

    .line 30
    .line 31
    iget-object v4, v4, LI3/e0;->a:LR3/v$b;

    .line 32
    .line 33
    invoke-virtual {p1, v4}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    iget-object v3, v3, LI3/d0;->m:LI3/d0;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    :goto_1
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    if-nez p4, :cond_4

    .line 49
    .line 50
    if-ne p5, v3, :cond_4

    .line 51
    .line 52
    if-eqz v3, :cond_7

    .line 53
    .line 54
    iget-wide p4, v3, LI3/d0;->p:J

    .line 55
    .line 56
    add-long/2addr p4, p2

    .line 57
    const-wide/16 v6, 0x0

    .line 58
    .line 59
    cmp-long p1, p4, v6

    .line 60
    .line 61
    if-gez p1, :cond_7

    .line 62
    .line 63
    :cond_4
    move p1, v0

    .line 64
    :goto_2
    iget-object p4, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 65
    .line 66
    array-length p4, p4

    .line 67
    if-ge p1, p4, :cond_5

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/d;->i(I)V

    .line 70
    .line 71
    .line 72
    add-int/lit8 p1, p1, 0x1

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_5
    iput-wide v4, p0, Landroidx/media3/exoplayer/d;->G0:J

    .line 76
    .line 77
    if-eqz v3, :cond_7

    .line 78
    .line 79
    :goto_3
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 80
    .line 81
    iget-object p4, p1, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 82
    .line 83
    if-eq p4, v3, :cond_6

    .line 84
    .line 85
    invoke-virtual {p1}, Landroidx/media3/exoplayer/g;->a()LI3/d0;

    .line 86
    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    invoke-virtual {p1, v3}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 90
    .line 91
    .line 92
    const-wide p4, 0xe8d4a51000L

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    iput-wide p4, v3, LI3/d0;->p:J

    .line 98
    .line 99
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 100
    .line 101
    array-length p1, p1

    .line 102
    new-array p1, p1, [Z

    .line 103
    .line 104
    iget-object p4, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 105
    .line 106
    iget-object p4, p4, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 107
    .line 108
    invoke-virtual {p4}, LI3/d0;->e()J

    .line 109
    .line 110
    .line 111
    move-result-wide p4

    .line 112
    invoke-virtual {p0, p1, p4, p5}, Landroidx/media3/exoplayer/d;->l([ZJ)V

    .line 113
    .line 114
    .line 115
    iput-boolean v1, v3, LI3/d0;->h:Z

    .line 116
    .line 117
    :cond_7
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->h()V

    .line 118
    .line 119
    .line 120
    iget-boolean p1, p0, Landroidx/media3/exoplayer/d;->g0:Z

    .line 121
    .line 122
    if-eqz p1, :cond_a

    .line 123
    .line 124
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 125
    .line 126
    array-length p4, p1

    .line 127
    move p5, v0

    .line 128
    :goto_4
    if-ge p5, p4, :cond_a

    .line 129
    .line 130
    aget-object v6, p1, p5

    .line 131
    .line 132
    invoke-virtual {v6}, LI3/x0;->f()Z

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    if-eqz v7, :cond_9

    .line 137
    .line 138
    iget-object v7, v6, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 139
    .line 140
    invoke-interface {v7}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-eq v7, v2, :cond_8

    .line 145
    .line 146
    iget-object v6, v6, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 147
    .line 148
    invoke-interface {v6}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    const/4 v7, 0x4

    .line 153
    if-ne v6, v7, :cond_9

    .line 154
    .line 155
    :cond_8
    iput-boolean v1, p0, Landroidx/media3/exoplayer/d;->h0:Z

    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_9
    add-int/lit8 p5, p5, 0x1

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_a
    :goto_5
    if-eqz v3, :cond_13

    .line 162
    .line 163
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 164
    .line 165
    invoke-virtual {p1, v3}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 166
    .line 167
    .line 168
    iget-boolean p1, v3, LI3/d0;->e:Z

    .line 169
    .line 170
    if-nez p1, :cond_b

    .line 171
    .line 172
    iget-object p1, v3, LI3/d0;->g:LI3/e0;

    .line 173
    .line 174
    invoke-virtual {p1, p2, p3, v4, v5}, LI3/e0;->b(JJ)LI3/e0;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    iput-object p1, v3, LI3/d0;->g:LI3/e0;

    .line 179
    .line 180
    goto/16 :goto_9

    .line 181
    .line 182
    :cond_b
    iget-boolean p1, v3, LI3/d0;->f:Z

    .line 183
    .line 184
    if-eqz p1, :cond_12

    .line 185
    .line 186
    iget-boolean p1, p0, Landroidx/media3/exoplayer/d;->g0:Z

    .line 187
    .line 188
    if-eqz p1, :cond_11

    .line 189
    .line 190
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->f0:LI3/z0;

    .line 191
    .line 192
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 196
    .line 197
    iget-object p1, p1, LI3/s0;->a:Lz3/M;

    .line 198
    .line 199
    invoke-virtual {p1}, Lz3/M;->p()Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-nez p1, :cond_11

    .line 204
    .line 205
    iget-object p1, v3, LI3/d0;->g:LI3/e0;

    .line 206
    .line 207
    iget-object p1, p1, LI3/e0;->a:LR3/v$b;

    .line 208
    .line 209
    iget-object p4, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 210
    .line 211
    iget-object p4, p4, LI3/s0;->b:LR3/v$b;

    .line 212
    .line 213
    invoke-virtual {p1, p4}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    if-nez p1, :cond_c

    .line 218
    .line 219
    goto :goto_8

    .line 220
    :cond_c
    iget-wide p4, v3, LI3/d0;->p:J

    .line 221
    .line 222
    add-long/2addr p4, p2

    .line 223
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 224
    .line 225
    array-length v4, p1

    .line 226
    move v5, v0

    .line 227
    move v6, v1

    .line 228
    :goto_6
    if-ge v5, v4, :cond_f

    .line 229
    .line 230
    aget-object v7, p1, v5

    .line 231
    .line 232
    invoke-virtual {v7}, LI3/x0;->f()Z

    .line 233
    .line 234
    .line 235
    move-result v8

    .line 236
    if-eqz v8, :cond_e

    .line 237
    .line 238
    invoke-virtual {v7, v3}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    if-eqz v7, :cond_d

    .line 243
    .line 244
    invoke-interface {v7, p4, p5}, Landroidx/media3/exoplayer/j;->i(J)Z

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    if-eqz v7, :cond_d

    .line 249
    .line 250
    move v7, v1

    .line 251
    goto :goto_7

    .line 252
    :cond_d
    move v7, v0

    .line 253
    :goto_7
    and-int/2addr v6, v7

    .line 254
    :cond_e
    add-int/lit8 v5, v5, 0x1

    .line 255
    .line 256
    goto :goto_6

    .line 257
    :cond_f
    if-nez v6, :cond_10

    .line 258
    .line 259
    goto :goto_8

    .line 260
    :cond_10
    iget-object p1, v3, LI3/d0;->a:Ljava/lang/Object;

    .line 261
    .line 262
    iget-object p4, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 263
    .line 264
    iget-wide p4, p4, LI3/s0;->s:J

    .line 265
    .line 266
    sget-object v4, LI3/A0;->c:LI3/A0;

    .line 267
    .line 268
    invoke-interface {p1, p4, p5, v4}, LR3/u;->i(JLI3/A0;)J

    .line 269
    .line 270
    .line 271
    move-result-wide p4

    .line 272
    iget-object p1, v3, LI3/d0;->a:Ljava/lang/Object;

    .line 273
    .line 274
    invoke-interface {p1, p2, p3, v4}, LR3/u;->i(JLI3/A0;)J

    .line 275
    .line 276
    .line 277
    move-result-wide v4

    .line 278
    cmp-long p1, p4, v4

    .line 279
    .line 280
    if-nez p1, :cond_11

    .line 281
    .line 282
    move v1, v0

    .line 283
    goto :goto_9

    .line 284
    :cond_11
    :goto_8
    iget-object p1, v3, LI3/d0;->a:Ljava/lang/Object;

    .line 285
    .line 286
    invoke-interface {p1, p2, p3}, LR3/u;->seekToUs(J)J

    .line 287
    .line 288
    .line 289
    move-result-wide p2

    .line 290
    iget-object p1, v3, LI3/d0;->a:Ljava/lang/Object;

    .line 291
    .line 292
    iget-wide p4, p0, Landroidx/media3/exoplayer/d;->y:J

    .line 293
    .line 294
    sub-long p4, p2, p4

    .line 295
    .line 296
    iget-boolean v3, p0, Landroidx/media3/exoplayer/d;->H:Z

    .line 297
    .line 298
    invoke-interface {p1, p4, p5, v3}, LR3/u;->discardBuffer(JZ)V

    .line 299
    .line 300
    .line 301
    :cond_12
    :goto_9
    invoke-virtual {p0, p2, p3, v1}, Landroidx/media3/exoplayer/d;->Q(JZ)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->C()V

    .line 305
    .line 306
    .line 307
    const-string p1, "Seek done"

    .line 308
    .line 309
    invoke-static {p1}, LC3/x;->f(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    goto :goto_a

    .line 313
    :cond_13
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 314
    .line 315
    invoke-virtual {p1}, Landroidx/media3/exoplayer/g;->b()V

    .line 316
    .line 317
    .line 318
    invoke-virtual {p0, p2, p3, v1}, Landroidx/media3/exoplayer/d;->Q(JZ)V

    .line 319
    .line 320
    .line 321
    :goto_a
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 322
    .line 323
    .line 324
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 325
    .line 326
    invoke-interface {p0, v2}, LC3/t;->sendEmptyMessage(I)Z

    .line 327
    .line 328
    .line 329
    return-wide p2
.end method

.method public final Y(Landroidx/media3/exoplayer/i;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Landroidx/media3/exoplayer/i;->e:Landroid/os/Looper;

    .line 5
    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->k:Landroid/os/Looper;

    .line 7
    .line 8
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 9
    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    monitor-enter p1

    .line 13
    monitor-exit p1

    .line 14
    const/4 v0, 0x1

    .line 15
    :try_start_0
    iget-object v1, p1, Landroidx/media3/exoplayer/i;->a:Landroidx/media3/exoplayer/i$b;

    .line 16
    .line 17
    iget v3, p1, Landroidx/media3/exoplayer/i;->c:I

    .line 18
    .line 19
    iget-object v4, p1, Landroidx/media3/exoplayer/i;->d:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-interface {v1, v3, v4}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/i;->a(Z)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 28
    .line 29
    iget p0, p0, LI3/s0;->e:I

    .line 30
    .line 31
    const/4 p1, 0x3

    .line 32
    const/4 v0, 0x2

    .line 33
    if-eq p0, p1, :cond_0

    .line 34
    .line 35
    if-ne p0, v0, :cond_2

    .line 36
    .line 37
    :cond_0
    invoke-interface {v2, v0}, LC3/t;->sendEmptyMessage(I)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/i;->a(Z)V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :cond_1
    const/16 p0, 0xf

    .line 47
    .line 48
    invoke-interface {v2, p0, p1}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0}, LC3/S$a;->b()V

    .line 53
    .line 54
    .line 55
    :cond_2
    :goto_0
    return-void
.end method

.method public final Z(Landroidx/media3/exoplayer/i;)V
    .locals 3

    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/i;->e:Landroid/os/Looper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const-string p0, "Trying to send message on a dead thread."

    .line 14
    .line 15
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/i;->a(Z)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->Q:LC3/Q;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {v1, v0, v2}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LI3/Z;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {v1, p0, v2, p1}, LI3/Z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, LC3/S;->post(Ljava/lang/Runnable;)Z

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final a(JJLz3/r;Landroid/media/MediaFormat;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/d;->h0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 6
    .line 7
    const/16 p1, 0x25

    .line 8
    .line 9
    invoke-interface {p0, p1}, LC3/t;->obtainMessage(I)LC3/S$a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, LC3/S$a;->b()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final a0(Lz3/f;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->d:LU3/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LU3/v;->f(Lz3/f;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    iget-object p2, p0, Landroidx/media3/exoplayer/d;->c0:LA3/g;

    .line 11
    .line 12
    iget-object v0, p2, LA3/g;->d:Lz3/f;

    .line 13
    .line 14
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_5

    .line 19
    .line 20
    iput-object p1, p2, LA3/g;->d:Lz3/f;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    const/4 v1, 0x1

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    :goto_1
    :pswitch_0
    move v2, v0

    .line 27
    goto :goto_3

    .line 28
    :cond_1
    const/4 v2, 0x3

    .line 29
    const/4 v3, 0x2

    .line 30
    iget v4, p1, Lz3/f;->c:I

    .line 31
    .line 32
    packed-switch v4, :pswitch_data_0

    .line 33
    .line 34
    .line 35
    :pswitch_1
    const-string p1, "Unidentified audio usage: "

    .line 36
    .line 37
    invoke-static {v4, p1}, LA3/f;->f(ILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :pswitch_2
    const/4 v2, 0x4

    .line 42
    goto :goto_3

    .line 43
    :pswitch_3
    iget p1, p1, Lz3/f;->a:I

    .line 44
    .line 45
    if-ne p1, v1, :cond_2

    .line 46
    .line 47
    :pswitch_4
    move v2, v3

    .line 48
    goto :goto_3

    .line 49
    :goto_2
    :pswitch_5
    move v2, v1

    .line 50
    goto :goto_3

    .line 51
    :pswitch_6
    const-string p1, "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default."

    .line 52
    .line 53
    invoke-static {p1}, LC3/x;->g(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    :goto_3
    :pswitch_7
    iput v2, p2, LA3/g;->f:I

    .line 58
    .line 59
    if-eq v2, v1, :cond_3

    .line 60
    .line 61
    if-nez v2, :cond_4

    .line 62
    .line 63
    :cond_3
    move v0, v1

    .line 64
    :cond_4
    const-string p1, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME."

    .line 65
    .line 66
    invoke-static {p1, v0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 67
    .line 68
    .line 69
    :cond_5
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 70
    .line 71
    iget-boolean v0, p1, LI3/s0;->l:Z

    .line 72
    .line 73
    iget v1, p1, LI3/s0;->e:I

    .line 74
    .line 75
    invoke-virtual {p2, v1, v0}, LA3/g;->d(IZ)I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    iget v1, p1, LI3/s0;->n:I

    .line 80
    .line 81
    iget p1, p1, LI3/s0;->m:I

    .line 82
    .line 83
    invoke-virtual {p0, p2, v1, p1, v0}, Landroidx/media3/exoplayer/d;->A0(IIIZ)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_4
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_3
        :pswitch_7
        :pswitch_7
        :pswitch_5
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method public final b(LR3/u;)V
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    invoke-interface {p0, v0, p1}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, LC3/S$a;->b()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final b0(ZLC3/n;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/d;->u0:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Landroidx/media3/exoplayer/d;->u0:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 10
    .line 11
    array-length p1, p0

    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-ge v0, p1, :cond_0

    .line 14
    .line 15
    aget-object v1, p0, v0

    .line 16
    .line 17
    invoke-virtual {v1}, LI3/x0;->j()V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-eqz p2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p2}, LC3/n;->d()Z

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final c(LR3/K;)V
    .locals 1

    .line 1
    check-cast p1, LR3/u;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 4
    .line 5
    const/16 v0, 0x9

    .line 6
    .line 7
    invoke-interface {p0, v0, p1}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, LC3/S$a;->b()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final c0(LN3/d;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_2

    .line 6
    .line 7
    aget-object v2, p0, v1

    .line 8
    .line 9
    iget-object v3, v2, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 10
    .line 11
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/4 v5, 0x4

    .line 16
    if-eq v4, v5, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/16 v4, 0x17

    .line 20
    .line 21
    invoke-interface {v3, v4, p1}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, v2, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v2, v4, p1}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return-void
.end method

.method public final d(Landroidx/media3/exoplayer/d$b;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 9
    .line 10
    if-ne p2, v0, :cond_0

    .line 11
    .line 12
    iget-object p2, v1, Landroidx/media3/exoplayer/h;->b:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    :cond_0
    iget-object v0, p1, Landroidx/media3/exoplayer/d$b;->a:Ljava/util/ArrayList;

    .line 19
    .line 20
    iget-object p1, p1, Landroidx/media3/exoplayer/d$b;->b:LR3/L;

    .line 21
    .line 22
    invoke-virtual {v1, p2, v0, p1}, Landroidx/media3/exoplayer/h;->a(ILjava/util/ArrayList;LR3/L;)Lz3/M;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 p2, 0x0

    .line 27
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/d;->v(Lz3/M;Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final d0(Landroidx/media3/exoplayer/d$b;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 5
    .line 6
    .line 7
    iget v0, p1, Landroidx/media3/exoplayer/d$b;->c:I

    .line 8
    .line 9
    iget-object v1, p1, Landroidx/media3/exoplayer/d$b;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    iget-object v3, p1, Landroidx/media3/exoplayer/d$b;->b:LR3/L;

    .line 13
    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    new-instance v0, Landroidx/media3/exoplayer/d$g;

    .line 17
    .line 18
    new-instance v2, LI3/v0;

    .line 19
    .line 20
    invoke-direct {v2, v1, v3}, LI3/v0;-><init>(Ljava/util/ArrayList;LR3/L;)V

    .line 21
    .line 22
    .line 23
    iget v4, p1, Landroidx/media3/exoplayer/d$b;->c:I

    .line 24
    .line 25
    iget-wide v5, p1, Landroidx/media3/exoplayer/d$b;->d:J

    .line 26
    .line 27
    invoke-direct {v0, v2, v4, v5, v6}, Landroidx/media3/exoplayer/d$g;-><init>(Lz3/M;IJ)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Landroidx/media3/exoplayer/d;->y0:Landroidx/media3/exoplayer/d$g;

    .line 31
    .line 32
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 33
    .line 34
    iget-object v0, p1, Landroidx/media3/exoplayer/h;->b:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-virtual {p1, v4, v2}, Landroidx/media3/exoplayer/h;->g(II)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {p1, v0, v1, v3}, Landroidx/media3/exoplayer/h;->a(ILjava/util/ArrayList;LR3/L;)Lz3/M;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0, p1, v4}, Landroidx/media3/exoplayer/d;->v(Lz3/M;Z)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final e()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_2

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    iget-boolean v4, p0, Landroidx/media3/exoplayer/d;->g0:Z

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    iget-object v4, p0, Landroidx/media3/exoplayer/d;->f0:LI3/z0;

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v4, 0x0

    .line 17
    :goto_1
    iget-object v5, v3, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 18
    .line 19
    const/16 v6, 0x12

    .line 20
    .line 21
    invoke-interface {v5, v6, v4}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v3, v3, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    invoke-interface {v3, v6, v4}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return-void
.end method

.method public final e0(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/d;->n0:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->P()V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Landroidx/media3/exoplayer/d;->o0:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 11
    .line 12
    iget-object v0, p1, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 13
    .line 14
    iget-object p1, p1, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 15
    .line 16
    if-eq v0, p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/d;->V(Z)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final f()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/d;->b0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 8
    .line 9
    array-length v0, p0

    .line 10
    move v2, v1

    .line 11
    :goto_0
    if-ge v2, v0, :cond_2

    .line 12
    .line 13
    aget-object v3, p0, v2

    .line 14
    .line 15
    invoke-virtual {v3}, LI3/x0;->e()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    return v1
.end method

.method public final f0(Lz3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    invoke-interface {v0, v1}, LC3/t;->removeMessages(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LI3/h;->b(Lz3/E;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget v0, p1, Lz3/E;->a:F

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {p0, p1, v0, v1, v1}, Landroidx/media3/exoplayer/d;->x(Lz3/E;FZZ)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final g()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->N()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->V(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final g0(Landroidx/media3/exoplayer/ExoPlayer$c;)V
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/d;->F0:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 4
    .line 5
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 8
    .line 9
    iput-object p1, p0, Landroidx/media3/exoplayer/g;->i:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 10
    .line 11
    iget-object p1, p0, Landroidx/media3/exoplayer/g;->i:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    new-instance p1, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/g;->o(Ljava/util/ArrayList;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final h()V
    .locals 11

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/d;->b0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->f()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_9

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 13
    .line 14
    array-length v1, v0

    .line 15
    const/4 v2, 0x0

    .line 16
    move v3, v2

    .line 17
    :goto_0
    if-ge v3, v1, :cond_6

    .line 18
    .line 19
    aget-object v4, v0, v3

    .line 20
    .line 21
    invoke-virtual {v4}, LI3/x0;->b()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    iget-object v6, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 26
    .line 27
    invoke-virtual {v4}, LI3/x0;->e()Z

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    if-nez v7, :cond_1

    .line 32
    .line 33
    goto :goto_8

    .line 34
    :cond_1
    iget v7, v4, LI3/x0;->d:I

    .line 35
    .line 36
    const/4 v8, 0x1

    .line 37
    const/4 v9, 0x4

    .line 38
    if-eq v7, v9, :cond_3

    .line 39
    .line 40
    const/4 v10, 0x2

    .line 41
    if-ne v7, v10, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move v10, v2

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    :goto_1
    move v10, v8

    .line 47
    :goto_2
    if-ne v7, v9, :cond_4

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    move v8, v2

    .line 51
    :goto_3
    if-eqz v10, :cond_5

    .line 52
    .line 53
    :try_start_0
    iget-object v7, v4, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 54
    .line 55
    goto :goto_4

    .line 56
    :catch_0
    move-exception v6

    .line 57
    goto :goto_5

    .line 58
    :cond_5
    iget-object v7, v4, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 59
    .line 60
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    :goto_4
    invoke-virtual {v4, v7, v6}, LI3/x0;->a(Landroidx/media3/exoplayer/j;LI3/h;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    .line 66
    goto :goto_6

    .line 67
    :goto_5
    const-string v7, "Disable prewarming failed."

    .line 68
    .line 69
    invoke-static {v7, v6}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    :goto_6
    :try_start_1
    invoke-virtual {v4, v10}, LI3/x0;->h(Z)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 73
    .line 74
    .line 75
    goto :goto_7

    .line 76
    :catch_1
    move-exception v6

    .line 77
    const-string v7, "Reset prewarming failed."

    .line 78
    .line 79
    invoke-static {v7, v6}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :goto_7
    iput v8, v4, LI3/x0;->d:I

    .line 83
    .line 84
    :goto_8
    iget v6, p0, Landroidx/media3/exoplayer/d;->x0:I

    .line 85
    .line 86
    invoke-virtual {v4}, LI3/x0;->b()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    sub-int/2addr v5, v4

    .line 91
    sub-int/2addr v6, v5

    .line 92
    iput v6, p0, Landroidx/media3/exoplayer/d;->x0:I

    .line 93
    .line 94
    add-int/lit8 v3, v3, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    iput-wide v0, p0, Landroidx/media3/exoplayer/d;->G0:J

    .line 103
    .line 104
    :cond_7
    :goto_9
    return-void
.end method

.method public final h0(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/d;->s0:I

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 4
    .line 5
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 8
    .line 9
    iput p1, v1, Landroidx/media3/exoplayer/g;->g:I

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/g;->t(Lz3/M;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    and-int/lit8 v0, p1, 0x1

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/d;->V(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    and-int/lit8 p1, p1, 0x2

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->h()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 32
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 15

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v11, "Playback error"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v12, 0x1

    .line 8
    const/16 v4, 0x3e8

    .line 9
    .line 10
    const/4 v13, 0x0

    .line 11
    :try_start_0
    iget v5, v0, Landroid/os/Message;->what:I

    .line 12
    .line 13
    packed-switch v5, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    :pswitch_0
    return v13

    .line 17
    :pswitch_1
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, LN3/d;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->c0(LN3/d;)V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_10

    .line 25
    .line 26
    :catch_0
    move-exception v0

    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :catch_1
    move-exception v0

    .line 30
    goto/16 :goto_6

    .line 31
    .line 32
    :catch_2
    move-exception v0

    .line 33
    goto/16 :goto_7

    .line 34
    .line 35
    :catch_3
    move-exception v0

    .line 36
    goto/16 :goto_8

    .line 37
    .line 38
    :catch_4
    move-exception v0

    .line 39
    goto/16 :goto_9

    .line 40
    .line 41
    :catch_5
    move-exception v0

    .line 42
    goto/16 :goto_c

    .line 43
    .line 44
    :catch_6
    move-exception v0

    .line 45
    goto/16 :goto_d

    .line 46
    .line 47
    :pswitch_2
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, LI3/z0;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->j0(LI3/z0;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_10

    .line 55
    .line 56
    :pswitch_3
    iput-boolean v13, p0, Landroidx/media3/exoplayer/d;->h0:Z

    .line 57
    .line 58
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->i0:Landroidx/media3/exoplayer/d$g;

    .line 59
    .line 60
    if-eqz v0, :cond_14

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->W(Landroidx/media3/exoplayer/d$g;)V

    .line 63
    .line 64
    .line 65
    const/4 v0, 0x0

    .line 66
    iput-object v0, p0, Landroidx/media3/exoplayer/d;->i0:Landroidx/media3/exoplayer/d$g;

    .line 67
    .line 68
    goto/16 :goto_10

    .line 69
    .line 70
    :pswitch_4
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v0, Ljava/lang/Boolean;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->i0(Z)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_10

    .line 82
    .line 83
    :pswitch_5
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v0, LX3/n;

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->o0(LX3/n;)V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_10

    .line 91
    .line 92
    :pswitch_6
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->r()V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_10

    .line 96
    .line 97
    :pswitch_7
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 98
    .line 99
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->q(I)V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_10

    .line 103
    .line 104
    :pswitch_8
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v0, Ljava/lang/Float;

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->q0(F)V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_10

    .line 116
    .line 117
    :pswitch_9
    iget-object v5, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v5, Lz3/f;

    .line 120
    .line 121
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 122
    .line 123
    if-eqz v0, :cond_0

    .line 124
    .line 125
    move v0, v12

    .line 126
    goto :goto_0

    .line 127
    :cond_0
    move v0, v13

    .line 128
    :goto_0
    invoke-virtual {p0, v5, v0}, Landroidx/media3/exoplayer/d;->a0(Lz3/f;Z)V

    .line 129
    .line 130
    .line 131
    goto/16 :goto_10

    .line 132
    .line 133
    :pswitch_a
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Landroid/util/Pair;

    .line 136
    .line 137
    iget-object v5, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 138
    .line 139
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v0, LC3/n;

    .line 142
    .line 143
    invoke-virtual {p0, v5, v0}, Landroidx/media3/exoplayer/d;->p0(Ljava/lang/Object;LC3/n;)V

    .line 144
    .line 145
    .line 146
    goto/16 :goto_10

    .line 147
    .line 148
    :pswitch_b
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->J()V

    .line 149
    .line 150
    .line 151
    goto/16 :goto_10

    .line 152
    .line 153
    :pswitch_c
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 156
    .line 157
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->g0(Landroidx/media3/exoplayer/ExoPlayer$c;)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_10

    .line 161
    .line 162
    :pswitch_d
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 163
    .line 164
    iget v6, v0, Landroid/os/Message;->arg2:I

    .line 165
    .line 166
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v0, Ljava/util/List;

    .line 169
    .line 170
    invoke-virtual {p0, v5, v6, v0}, Landroidx/media3/exoplayer/d;->y0(IILjava/util/List;)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_10

    .line 174
    .line 175
    :pswitch_e
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->N()V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0, v12}, Landroidx/media3/exoplayer/d;->V(Z)V

    .line 179
    .line 180
    .line 181
    goto/16 :goto_10

    .line 182
    .line 183
    :pswitch_f
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->g()V

    .line 184
    .line 185
    .line 186
    goto/16 :goto_10

    .line 187
    .line 188
    :pswitch_10
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 189
    .line 190
    if-eqz v0, :cond_1

    .line 191
    .line 192
    move v0, v12

    .line 193
    goto :goto_1

    .line 194
    :cond_1
    move v0, v13

    .line 195
    :goto_1
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->e0(Z)V

    .line 196
    .line 197
    .line 198
    goto/16 :goto_10

    .line 199
    .line 200
    :pswitch_11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->H()V

    .line 201
    .line 202
    .line 203
    goto/16 :goto_10

    .line 204
    .line 205
    :pswitch_12
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, LR3/L;

    .line 208
    .line 209
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->m0(LR3/L;)V

    .line 210
    .line 211
    .line 212
    goto/16 :goto_10

    .line 213
    .line 214
    :pswitch_13
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 215
    .line 216
    iget v6, v0, Landroid/os/Message;->arg2:I

    .line 217
    .line 218
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v0, LR3/L;

    .line 221
    .line 222
    invoke-virtual {p0, v5, v6, v0}, Landroidx/media3/exoplayer/d;->M(IILR3/L;)V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_10

    .line 226
    .line 227
    :pswitch_14
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 228
    .line 229
    check-cast v0, Landroidx/media3/exoplayer/d$c;

    .line 230
    .line 231
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->I(Landroidx/media3/exoplayer/d$c;)V

    .line 232
    .line 233
    .line 234
    goto/16 :goto_10

    .line 235
    .line 236
    :pswitch_15
    iget-object v5, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast v5, Landroidx/media3/exoplayer/d$b;

    .line 239
    .line 240
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 241
    .line 242
    invoke-virtual {p0, v5, v0}, Landroidx/media3/exoplayer/d;->d(Landroidx/media3/exoplayer/d$b;I)V

    .line 243
    .line 244
    .line 245
    goto/16 :goto_10

    .line 246
    .line 247
    :pswitch_16
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 248
    .line 249
    check-cast v0, Landroidx/media3/exoplayer/d$b;

    .line 250
    .line 251
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->d0(Landroidx/media3/exoplayer/d$b;)V

    .line 252
    .line 253
    .line 254
    goto/16 :goto_10

    .line 255
    .line 256
    :pswitch_17
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast v0, Lz3/E;

    .line 259
    .line 260
    iget v5, v0, Lz3/E;->a:F

    .line 261
    .line 262
    invoke-virtual {p0, v0, v5, v12, v13}, Landroidx/media3/exoplayer/d;->x(Lz3/E;FZZ)V

    .line 263
    .line 264
    .line 265
    goto/16 :goto_10

    .line 266
    .line 267
    :pswitch_18
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast v0, Landroidx/media3/exoplayer/i;

    .line 270
    .line 271
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->Z(Landroidx/media3/exoplayer/i;)V

    .line 272
    .line 273
    .line 274
    goto/16 :goto_10

    .line 275
    .line 276
    :pswitch_19
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v0, Landroidx/media3/exoplayer/i;

    .line 279
    .line 280
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->Y(Landroidx/media3/exoplayer/i;)V

    .line 281
    .line 282
    .line 283
    goto/16 :goto_10

    .line 284
    .line 285
    :pswitch_1a
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 286
    .line 287
    if-eqz v5, :cond_2

    .line 288
    .line 289
    move v5, v12

    .line 290
    goto :goto_2

    .line 291
    :cond_2
    move v5, v13

    .line 292
    :goto_2
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 293
    .line 294
    check-cast v0, LC3/n;

    .line 295
    .line 296
    invoke-virtual {p0, v5, v0}, Landroidx/media3/exoplayer/d;->b0(ZLC3/n;)V

    .line 297
    .line 298
    .line 299
    goto/16 :goto_10

    .line 300
    .line 301
    :pswitch_1b
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 302
    .line 303
    if-eqz v0, :cond_3

    .line 304
    .line 305
    move v0, v12

    .line 306
    goto :goto_3

    .line 307
    :cond_3
    move v0, v13

    .line 308
    :goto_3
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->l0(Z)V

    .line 309
    .line 310
    .line 311
    goto/16 :goto_10

    .line 312
    .line 313
    :pswitch_1c
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 314
    .line 315
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->h0(I)V

    .line 316
    .line 317
    .line 318
    goto/16 :goto_10

    .line 319
    .line 320
    :pswitch_1d
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->N()V

    .line 321
    .line 322
    .line 323
    goto/16 :goto_10

    .line 324
    .line 325
    :pswitch_1e
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 326
    .line 327
    check-cast v0, LR3/u;

    .line 328
    .line 329
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->s(LR3/u;)V

    .line 330
    .line 331
    .line 332
    goto/16 :goto_10

    .line 333
    .line 334
    :pswitch_1f
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 335
    .line 336
    check-cast v0, LR3/u;

    .line 337
    .line 338
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->w(LR3/u;)V

    .line 339
    .line 340
    .line 341
    goto/16 :goto_10

    .line 342
    .line 343
    :pswitch_20
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 344
    .line 345
    check-cast v0, LC3/n;

    .line 346
    .line 347
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->K(LC3/n;)V

    .line 348
    .line 349
    .line 350
    return v12

    .line 351
    :pswitch_21
    invoke-virtual {p0, v13, v12}, Landroidx/media3/exoplayer/d;->u0(ZZ)V

    .line 352
    .line 353
    .line 354
    goto/16 :goto_10

    .line 355
    .line 356
    :pswitch_22
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 357
    .line 358
    check-cast v0, LI3/A0;

    .line 359
    .line 360
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->k0(LI3/A0;)V

    .line 361
    .line 362
    .line 363
    goto/16 :goto_10

    .line 364
    .line 365
    :pswitch_23
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 366
    .line 367
    check-cast v0, Lz3/E;

    .line 368
    .line 369
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->f0(Lz3/E;)V

    .line 370
    .line 371
    .line 372
    goto/16 :goto_10

    .line 373
    .line 374
    :pswitch_24
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 375
    .line 376
    check-cast v0, Landroidx/media3/exoplayer/d$g;

    .line 377
    .line 378
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->W(Landroidx/media3/exoplayer/d$g;)V

    .line 379
    .line 380
    .line 381
    goto/16 :goto_10

    .line 382
    .line 383
    :pswitch_25
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->j()V

    .line 384
    .line 385
    .line 386
    goto/16 :goto_10

    .line 387
    .line 388
    :pswitch_26
    iget v5, v0, Landroid/os/Message;->arg1:I

    .line 389
    .line 390
    if-eqz v5, :cond_4

    .line 391
    .line 392
    move v5, v12

    .line 393
    goto :goto_4

    .line 394
    :cond_4
    move v5, v13

    .line 395
    :goto_4
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 396
    .line 397
    shr-int/lit8 v6, v0, 0x4

    .line 398
    .line 399
    and-int/lit8 v0, v0, 0xf

    .line 400
    .line 401
    iget-object v7, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 402
    .line 403
    invoke-virtual {v7, v12}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 404
    .line 405
    .line 406
    iget-object v7, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 407
    .line 408
    iget v7, v7, LI3/s0;->e:I

    .line 409
    .line 410
    iget-object v8, p0, Landroidx/media3/exoplayer/d;->c0:LA3/g;

    .line 411
    .line 412
    invoke-virtual {v8, v7, v5}, LA3/g;->d(IZ)I

    .line 413
    .line 414
    .line 415
    move-result v7

    .line 416
    invoke-virtual {p0, v7, v6, v0, v5}, Landroidx/media3/exoplayer/d;->A0(IIIZ)V
    :try_end_0
    .catch LI3/k; {:try_start_0 .. :try_end_0} :catch_6
    .catch Landroidx/media3/exoplayer/drm/f$a; {:try_start_0 .. :try_end_0} :catch_5
    .catch Lz3/B; {:try_start_0 .. :try_end_0} :catch_4
    .catch LF3/k; {:try_start_0 .. :try_end_0} :catch_3
    .catch LR3/b; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 417
    .line 418
    .line 419
    goto/16 :goto_10

    .line 420
    .line 421
    :goto_5
    instance-of v3, v0, Ljava/lang/IllegalStateException;

    .line 422
    .line 423
    if-nez v3, :cond_5

    .line 424
    .line 425
    instance-of v3, v0, Ljava/lang/IllegalArgumentException;

    .line 426
    .line 427
    if-eqz v3, :cond_6

    .line 428
    .line 429
    :cond_5
    const/16 v4, 0x3ec

    .line 430
    .line 431
    :cond_6
    new-instance v3, LI3/k;

    .line 432
    .line 433
    invoke-direct {v3, v2, v0, v4}, LI3/k;-><init>(ILjava/lang/Exception;I)V

    .line 434
    .line 435
    .line 436
    invoke-static {v11, v3}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {p0, v12, v13}, Landroidx/media3/exoplayer/d;->u0(ZZ)V

    .line 440
    .line 441
    .line 442
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 443
    .line 444
    invoke-virtual {v0, v3}, LI3/s0;->f(LI3/k;)LI3/s0;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    iput-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 449
    .line 450
    goto/16 :goto_10

    .line 451
    .line 452
    :goto_6
    const/16 v2, 0x7d0

    .line 453
    .line 454
    invoke-virtual {p0, v2, v0}, Landroidx/media3/exoplayer/d;->t(ILjava/io/IOException;)V

    .line 455
    .line 456
    .line 457
    goto/16 :goto_10

    .line 458
    .line 459
    :goto_7
    const/16 v2, 0x3ea

    .line 460
    .line 461
    invoke-virtual {p0, v2, v0}, Landroidx/media3/exoplayer/d;->t(ILjava/io/IOException;)V

    .line 462
    .line 463
    .line 464
    goto/16 :goto_10

    .line 465
    .line 466
    :goto_8
    iget v2, v0, LF3/k;->a:I

    .line 467
    .line 468
    invoke-virtual {p0, v2, v0}, Landroidx/media3/exoplayer/d;->t(ILjava/io/IOException;)V

    .line 469
    .line 470
    .line 471
    goto/16 :goto_10

    .line 472
    .line 473
    :goto_9
    iget-boolean v2, v0, Lz3/B;->a:Z

    .line 474
    .line 475
    iget v5, v0, Lz3/B;->b:I

    .line 476
    .line 477
    if-ne v5, v12, :cond_8

    .line 478
    .line 479
    if-eqz v2, :cond_7

    .line 480
    .line 481
    const/16 v2, 0xbb9

    .line 482
    .line 483
    :goto_a
    move v4, v2

    .line 484
    goto :goto_b

    .line 485
    :cond_7
    const/16 v2, 0xbbb

    .line 486
    .line 487
    goto :goto_a

    .line 488
    :cond_8
    if-ne v5, v3, :cond_a

    .line 489
    .line 490
    if-eqz v2, :cond_9

    .line 491
    .line 492
    const/16 v2, 0xbba

    .line 493
    .line 494
    goto :goto_a

    .line 495
    :cond_9
    const/16 v2, 0xbbc

    .line 496
    .line 497
    goto :goto_a

    .line 498
    :cond_a
    :goto_b
    invoke-virtual {p0, v4, v0}, Landroidx/media3/exoplayer/d;->t(ILjava/io/IOException;)V

    .line 499
    .line 500
    .line 501
    goto/16 :goto_10

    .line 502
    .line 503
    :goto_c
    iget v2, v0, Landroidx/media3/exoplayer/drm/f$a;->a:I

    .line 504
    .line 505
    invoke-virtual {p0, v2, v0}, Landroidx/media3/exoplayer/d;->t(ILjava/io/IOException;)V

    .line 506
    .line 507
    .line 508
    goto/16 :goto_10

    .line 509
    .line 510
    :goto_d
    iget v4, v0, LI3/k;->k:I

    .line 511
    .line 512
    iget-object v5, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 513
    .line 514
    if-ne v4, v12, :cond_b

    .line 515
    .line 516
    iget-object v4, v5, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 517
    .line 518
    if-eqz v4, :cond_b

    .line 519
    .line 520
    iget-object v6, v0, LI3/k;->L:LR3/v$b;

    .line 521
    .line 522
    if-nez v6, :cond_b

    .line 523
    .line 524
    iget-object v4, v4, LI3/d0;->g:LI3/e0;

    .line 525
    .line 526
    iget-object v4, v4, LI3/e0;->a:LR3/v$b;

    .line 527
    .line 528
    invoke-virtual {v0, v4}, LI3/k;->b(LR3/v$b;)LI3/k;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    :cond_b
    iget v4, v0, LI3/k;->k:I

    .line 533
    .line 534
    iget-object v14, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 535
    .line 536
    if-ne v4, v12, :cond_d

    .line 537
    .line 538
    iget-object v4, v0, LI3/k;->L:LR3/v$b;

    .line 539
    .line 540
    if-eqz v4, :cond_d

    .line 541
    .line 542
    iget v6, v0, LI3/k;->x:I

    .line 543
    .line 544
    invoke-virtual {p0, v6, v4}, Landroidx/media3/exoplayer/d;->A(ILR3/v$b;)Z

    .line 545
    .line 546
    .line 547
    move-result v4

    .line 548
    if-eqz v4, :cond_d

    .line 549
    .line 550
    iput-boolean v12, p0, Landroidx/media3/exoplayer/d;->H0:Z

    .line 551
    .line 552
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->h()V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v5}, Landroidx/media3/exoplayer/g;->h()LI3/d0;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    iget-object v4, v5, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 560
    .line 561
    if-eq v4, v0, :cond_c

    .line 562
    .line 563
    :goto_e
    if-eqz v4, :cond_c

    .line 564
    .line 565
    iget-object v6, v4, LI3/d0;->m:LI3/d0;

    .line 566
    .line 567
    if-eq v6, v0, :cond_c

    .line 568
    .line 569
    move-object v4, v6

    .line 570
    goto :goto_e

    .line 571
    :cond_c
    invoke-virtual {v5, v4}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 572
    .line 573
    .line 574
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 575
    .line 576
    iget v0, v0, LI3/s0;->e:I

    .line 577
    .line 578
    if-eq v0, v3, :cond_14

    .line 579
    .line 580
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->C()V

    .line 581
    .line 582
    .line 583
    invoke-interface {v14, v2}, LC3/t;->sendEmptyMessage(I)Z

    .line 584
    .line 585
    .line 586
    goto/16 :goto_10

    .line 587
    .line 588
    :cond_d
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->D0:LI3/k;

    .line 589
    .line 590
    if-eqz v2, :cond_e

    .line 591
    .line 592
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 593
    .line 594
    .line 595
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->D0:LI3/k;

    .line 596
    .line 597
    :cond_e
    iget v2, v0, LI3/k;->k:I

    .line 598
    .line 599
    if-ne v2, v12, :cond_10

    .line 600
    .line 601
    iget-object v2, v5, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 602
    .line 603
    iget-object v3, v5, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 604
    .line 605
    if-eq v2, v3, :cond_10

    .line 606
    .line 607
    :goto_f
    iget-object v2, v5, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 608
    .line 609
    iget-object v3, v5, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 610
    .line 611
    if-eq v2, v3, :cond_f

    .line 612
    .line 613
    invoke-virtual {v5}, Landroidx/media3/exoplayer/g;->a()LI3/d0;

    .line 614
    .line 615
    .line 616
    goto :goto_f

    .line 617
    :cond_f
    invoke-static {v2}, LF3/m;->t(LI3/d0;)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->E()V

    .line 621
    .line 622
    .line 623
    iget-object v2, v2, LI3/d0;->g:LI3/e0;

    .line 624
    .line 625
    const/4 v9, 0x1

    .line 626
    const/4 v10, 0x0

    .line 627
    iget-object v3, v2, LI3/e0;->a:LR3/v$b;

    .line 628
    .line 629
    move-object v5, v3

    .line 630
    iget-wide v3, v2, LI3/e0;->b:J

    .line 631
    .line 632
    iget-wide v6, v2, LI3/e0;->d:J

    .line 633
    .line 634
    move-object v2, v5

    .line 635
    move-wide v5, v6

    .line 636
    move-wide v7, v3

    .line 637
    move-object v1, p0

    .line 638
    invoke-virtual/range {v1 .. v10}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    iput-object v2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 643
    .line 644
    :cond_10
    iget-boolean v2, v0, LI3/k;->M:Z

    .line 645
    .line 646
    if-eqz v2, :cond_13

    .line 647
    .line 648
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->D0:LI3/k;

    .line 649
    .line 650
    if-eqz v2, :cond_11

    .line 651
    .line 652
    const/16 v2, 0x138c

    .line 653
    .line 654
    iget v3, v0, Lz3/D;->a:I

    .line 655
    .line 656
    if-eq v3, v2, :cond_11

    .line 657
    .line 658
    const/16 v2, 0x138b

    .line 659
    .line 660
    if-ne v3, v2, :cond_13

    .line 661
    .line 662
    :cond_11
    const-string v2, "Recoverable renderer error"

    .line 663
    .line 664
    invoke-static {v2, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 665
    .line 666
    .line 667
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->D0:LI3/k;

    .line 668
    .line 669
    if-nez v2, :cond_12

    .line 670
    .line 671
    iput-object v0, p0, Landroidx/media3/exoplayer/d;->D0:LI3/k;

    .line 672
    .line 673
    :cond_12
    const/16 v2, 0x19

    .line 674
    .line 675
    invoke-interface {v14, v2, v0}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    invoke-interface {v14, v0}, LC3/t;->d(LC3/t$a;)Z

    .line 680
    .line 681
    .line 682
    goto :goto_10

    .line 683
    :cond_13
    invoke-static {v11, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 684
    .line 685
    .line 686
    invoke-virtual {p0, v12, v13}, Landroidx/media3/exoplayer/d;->u0(ZZ)V

    .line 687
    .line 688
    .line 689
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 690
    .line 691
    invoke-virtual {v2, v0}, LI3/s0;->f(LI3/k;)LI3/s0;

    .line 692
    .line 693
    .line 694
    move-result-object v0

    .line 695
    iput-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 696
    .line 697
    :cond_14
    :goto_10
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->E()V

    .line 698
    .line 699
    .line 700
    return v12

    .line 701
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final i(I)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    invoke-virtual {v1}, LI3/x0;->b()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget-object v0, v0, p1

    .line 10
    .line 11
    iget-object v2, v0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 12
    .line 13
    iget-object v3, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 14
    .line 15
    invoke-virtual {v0, v2, v3}, LI3/x0;->a(Landroidx/media3/exoplayer/j;LI3/h;)V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    iget-object v4, v0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 20
    .line 21
    if-eqz v4, :cond_2

    .line 22
    .line 23
    invoke-interface {v4}, Landroidx/media3/exoplayer/j;->getState()I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    const/4 v6, 0x1

    .line 28
    if-eqz v5, :cond_0

    .line 29
    .line 30
    move v5, v6

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v5, v2

    .line 33
    :goto_0
    if-eqz v5, :cond_1

    .line 34
    .line 35
    iget v5, v0, LI3/x0;->d:I

    .line 36
    .line 37
    const/4 v7, 0x3

    .line 38
    if-eq v5, v7, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v6, v2

    .line 42
    :goto_1
    invoke-virtual {v0, v4, v3}, LI3/x0;->a(Landroidx/media3/exoplayer/j;LI3/h;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, LI3/x0;->h(Z)V

    .line 46
    .line 47
    .line 48
    if-eqz v6, :cond_2

    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    const/16 v3, 0x11

    .line 54
    .line 55
    iget-object v5, v0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 56
    .line 57
    invoke-interface {v4, v3, v5}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iput v2, v0, LI3/x0;->d:I

    .line 61
    .line 62
    invoke-virtual {p0, p1, v2}, Landroidx/media3/exoplayer/d;->G(IZ)V

    .line 63
    .line 64
    .line 65
    iget p1, p0, Landroidx/media3/exoplayer/d;->x0:I

    .line 66
    .line 67
    sub-int/2addr p1, v1

    .line 68
    iput p1, p0, Landroidx/media3/exoplayer/d;->x0:I

    .line 69
    .line 70
    return-void
.end method

.method public final i0(Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->i0:Landroidx/media3/exoplayer/d$g;

    .line 4
    .line 5
    const/16 v1, 0x25

    .line 6
    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Landroidx/media3/exoplayer/d;->h0:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v2, v1}, LC3/t;->c(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget v0, p0, Landroidx/media3/exoplayer/d;->j0:I

    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    iput v0, p0, Landroidx/media3/exoplayer/d;->j0:I

    .line 26
    .line 27
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/d;->j0:I

    .line 28
    .line 29
    if-lez v0, :cond_1

    .line 30
    .line 31
    new-instance v3, LI3/U;

    .line 32
    .line 33
    invoke-direct {v3, p0, v0}, LI3/U;-><init>(Landroidx/media3/exoplayer/d;I)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->a0:LC3/t;

    .line 37
    .line 38
    invoke-interface {v0, v3}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    const/4 v0, 0x0

    .line 42
    iput v0, p0, Landroidx/media3/exoplayer/d;->j0:I

    .line 43
    .line 44
    iput-boolean v0, p0, Landroidx/media3/exoplayer/d;->h0:Z

    .line 45
    .line 46
    invoke-interface {v2, v1}, LC3/t;->removeMessages(I)V

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->i0:Landroidx/media3/exoplayer/d$g;

    .line 50
    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/d;->W(Landroidx/media3/exoplayer/d$g;)V

    .line 54
    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    iput-object v1, p0, Landroidx/media3/exoplayer/d;->i0:Landroidx/media3/exoplayer/d$g;

    .line 58
    .line 59
    iput-boolean v0, p0, Landroidx/media3/exoplayer/d;->h0:Z

    .line 60
    .line 61
    :cond_2
    iput-boolean p1, p0, Landroidx/media3/exoplayer/d;->g0:Z

    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->e()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final j()V
    .locals 30
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->Q:LC3/Q;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 13
    .line 14
    const/4 v4, 0x2

    .line 15
    invoke-interface {v3, v4}, LC3/t;->removeMessages(I)V

    .line 16
    .line 17
    .line 18
    iget-boolean v3, v0, Landroidx/media3/exoplayer/d;->d0:Z

    .line 19
    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->z0()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 26
    .line 27
    iget v3, v3, LI3/s0;->e:I

    .line 28
    .line 29
    const/4 v5, 0x1

    .line 30
    if-eq v3, v5, :cond_36

    .line 31
    .line 32
    const/4 v6, 0x4

    .line 33
    if-ne v3, v6, :cond_1

    .line 34
    .line 35
    goto/16 :goto_19

    .line 36
    .line 37
    :cond_1
    iget-boolean v3, v0, Landroidx/media3/exoplayer/d;->d0:Z

    .line 38
    .line 39
    if-eqz v3, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->z0()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 45
    .line 46
    iget-object v3, v3, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 47
    .line 48
    if-nez v3, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/d;->U(J)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    const-string v7, "doSomeWork"

    .line 55
    .line 56
    invoke-static {v7}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->B0()V

    .line 60
    .line 61
    .line 62
    iget-boolean v7, v3, LI3/d0;->e:Z

    .line 63
    .line 64
    const/4 v8, 0x0

    .line 65
    if-eqz v7, :cond_e

    .line 66
    .line 67
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->Q:LC3/Q;

    .line 68
    .line 69
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 73
    .line 74
    .line 75
    move-result-wide v9

    .line 76
    invoke-static {v9, v10}, LC3/d0;->N(J)J

    .line 77
    .line 78
    .line 79
    move-result-wide v9

    .line 80
    iput-wide v9, v0, Landroidx/media3/exoplayer/d;->A0:J

    .line 81
    .line 82
    iget-object v7, v3, LI3/d0;->a:Ljava/lang/Object;

    .line 83
    .line 84
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 85
    .line 86
    iget-wide v9, v9, LI3/s0;->s:J

    .line 87
    .line 88
    iget-wide v11, v0, Landroidx/media3/exoplayer/d;->y:J

    .line 89
    .line 90
    sub-long/2addr v9, v11

    .line 91
    iget-boolean v11, v0, Landroidx/media3/exoplayer/d;->H:Z

    .line 92
    .line 93
    invoke-interface {v7, v9, v10, v11}, LR3/u;->discardBuffer(JZ)V

    .line 94
    .line 95
    .line 96
    move v9, v5

    .line 97
    move v10, v9

    .line 98
    move v7, v8

    .line 99
    :goto_0
    iget-object v11, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 100
    .line 101
    array-length v12, v11

    .line 102
    if-ge v7, v12, :cond_f

    .line 103
    .line 104
    aget-object v11, v11, v7

    .line 105
    .line 106
    invoke-virtual {v11}, LI3/x0;->b()I

    .line 107
    .line 108
    .line 109
    move-result v12

    .line 110
    if-nez v12, :cond_4

    .line 111
    .line 112
    invoke-virtual {v0, v7, v8}, Landroidx/media3/exoplayer/d;->G(IZ)V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_6

    .line 116
    .line 117
    :cond_4
    iget-wide v12, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 118
    .line 119
    iget-wide v14, v0, Landroidx/media3/exoplayer/d;->A0:J

    .line 120
    .line 121
    iget-object v5, v11, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 122
    .line 123
    invoke-static {v5}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 124
    .line 125
    .line 126
    move-result v16

    .line 127
    if-eqz v16, :cond_5

    .line 128
    .line 129
    invoke-interface {v5, v12, v13, v14, v15}, Landroidx/media3/exoplayer/j;->render(JJ)V

    .line 130
    .line 131
    .line 132
    :cond_5
    iget-object v5, v11, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 133
    .line 134
    if-eqz v5, :cond_6

    .line 135
    .line 136
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->getState()I

    .line 137
    .line 138
    .line 139
    move-result v16

    .line 140
    if-eqz v16, :cond_6

    .line 141
    .line 142
    invoke-interface {v5, v12, v13, v14, v15}, Landroidx/media3/exoplayer/j;->render(JJ)V

    .line 143
    .line 144
    .line 145
    :cond_6
    if-eqz v9, :cond_9

    .line 146
    .line 147
    iget-object v5, v11, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 148
    .line 149
    invoke-static {v5}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 150
    .line 151
    .line 152
    move-result v9

    .line 153
    if-eqz v9, :cond_7

    .line 154
    .line 155
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->isEnded()Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    goto :goto_1

    .line 160
    :cond_7
    const/4 v5, 0x1

    .line 161
    :goto_1
    iget-object v9, v11, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 162
    .line 163
    if-eqz v9, :cond_8

    .line 164
    .line 165
    invoke-interface {v9}, Landroidx/media3/exoplayer/j;->getState()I

    .line 166
    .line 167
    .line 168
    move-result v12

    .line 169
    if-eqz v12, :cond_8

    .line 170
    .line 171
    invoke-interface {v9}, Landroidx/media3/exoplayer/j;->isEnded()Z

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    and-int/2addr v5, v9

    .line 176
    :cond_8
    if-eqz v5, :cond_9

    .line 177
    .line 178
    const/4 v9, 0x1

    .line 179
    goto :goto_2

    .line 180
    :cond_9
    move v9, v8

    .line 181
    :goto_2
    invoke-virtual {v11, v3}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    if-eqz v5, :cond_b

    .line 186
    .line 187
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->hasReadStreamToEnd()Z

    .line 188
    .line 189
    .line 190
    move-result v11

    .line 191
    if-nez v11, :cond_b

    .line 192
    .line 193
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->isReady()Z

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    if-nez v11, :cond_b

    .line 198
    .line 199
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->isEnded()Z

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    if-eqz v5, :cond_a

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_a
    move v5, v8

    .line 207
    goto :goto_4

    .line 208
    :cond_b
    :goto_3
    const/4 v5, 0x1

    .line 209
    :goto_4
    invoke-virtual {v0, v7, v5}, Landroidx/media3/exoplayer/d;->G(IZ)V

    .line 210
    .line 211
    .line 212
    if-eqz v10, :cond_c

    .line 213
    .line 214
    if-eqz v5, :cond_c

    .line 215
    .line 216
    const/4 v10, 0x1

    .line 217
    goto :goto_5

    .line 218
    :cond_c
    move v10, v8

    .line 219
    :goto_5
    if-nez v5, :cond_d

    .line 220
    .line 221
    invoke-virtual {v0, v7}, Landroidx/media3/exoplayer/d;->F(I)V

    .line 222
    .line 223
    .line 224
    :cond_d
    :goto_6
    add-int/lit8 v7, v7, 0x1

    .line 225
    .line 226
    const/4 v5, 0x1

    .line 227
    goto/16 :goto_0

    .line 228
    .line 229
    :cond_e
    iget-object v5, v3, LI3/d0;->a:Ljava/lang/Object;

    .line 230
    .line 231
    invoke-interface {v5}, LR3/u;->maybeThrowPrepareError()V

    .line 232
    .line 233
    .line 234
    const/4 v9, 0x1

    .line 235
    const/4 v10, 0x1

    .line 236
    :cond_f
    iget-object v5, v3, LI3/d0;->g:LI3/e0;

    .line 237
    .line 238
    iget-wide v11, v5, LI3/e0;->f:J

    .line 239
    .line 240
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    if-eqz v9, :cond_11

    .line 246
    .line 247
    iget-boolean v5, v3, LI3/d0;->e:Z

    .line 248
    .line 249
    if-eqz v5, :cond_11

    .line 250
    .line 251
    cmp-long v5, v11, v13

    .line 252
    .line 253
    if-eqz v5, :cond_10

    .line 254
    .line 255
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 256
    .line 257
    move-wide/from16 v16, v13

    .line 258
    .line 259
    iget-wide v13, v5, LI3/s0;->s:J

    .line 260
    .line 261
    cmp-long v5, v11, v13

    .line 262
    .line 263
    if-gtz v5, :cond_12

    .line 264
    .line 265
    goto :goto_7

    .line 266
    :cond_10
    move-wide/from16 v16, v13

    .line 267
    .line 268
    :goto_7
    const/4 v5, 0x1

    .line 269
    goto :goto_8

    .line 270
    :cond_11
    move-wide/from16 v16, v13

    .line 271
    .line 272
    :cond_12
    move v5, v8

    .line 273
    :goto_8
    if-eqz v5, :cond_13

    .line 274
    .line 275
    iget-boolean v7, v0, Landroidx/media3/exoplayer/d;->o0:Z

    .line 276
    .line 277
    if-eqz v7, :cond_13

    .line 278
    .line 279
    iput-boolean v8, v0, Landroidx/media3/exoplayer/d;->o0:Z

    .line 280
    .line 281
    iget-object v7, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 282
    .line 283
    iget v7, v7, LI3/s0;->n:I

    .line 284
    .line 285
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 286
    .line 287
    invoke-virtual {v9, v8}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 288
    .line 289
    .line 290
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 291
    .line 292
    iget v9, v9, LI3/s0;->e:I

    .line 293
    .line 294
    iget-object v11, v0, Landroidx/media3/exoplayer/d;->c0:LA3/g;

    .line 295
    .line 296
    invoke-virtual {v11, v9, v8}, LA3/g;->d(IZ)I

    .line 297
    .line 298
    .line 299
    move-result v9

    .line 300
    const/4 v11, 0x5

    .line 301
    invoke-virtual {v0, v9, v7, v11, v8}, Landroidx/media3/exoplayer/d;->A0(IIIZ)V

    .line 302
    .line 303
    .line 304
    :cond_13
    const/4 v7, 0x3

    .line 305
    if-eqz v5, :cond_15

    .line 306
    .line 307
    iget-object v5, v3, LI3/d0;->g:LI3/e0;

    .line 308
    .line 309
    iget-boolean v5, v5, LI3/e0;->k:Z

    .line 310
    .line 311
    if-eqz v5, :cond_15

    .line 312
    .line 313
    invoke-virtual {v0, v6}, Landroidx/media3/exoplayer/d;->n0(I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->v0()V

    .line 317
    .line 318
    .line 319
    :cond_14
    const/4 v9, 0x1

    .line 320
    goto/16 :goto_11

    .line 321
    .line 322
    :cond_15
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 323
    .line 324
    iget v9, v5, LI3/s0;->e:I

    .line 325
    .line 326
    if-ne v9, v4, :cond_1f

    .line 327
    .line 328
    iget v9, v0, Landroidx/media3/exoplayer/d;->x0:I

    .line 329
    .line 330
    if-nez v9, :cond_16

    .line 331
    .line 332
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->B()Z

    .line 333
    .line 334
    .line 335
    move-result v5

    .line 336
    goto/16 :goto_d

    .line 337
    .line 338
    :cond_16
    if-nez v10, :cond_17

    .line 339
    .line 340
    move v5, v8

    .line 341
    goto/16 :goto_d

    .line 342
    .line 343
    :cond_17
    iget-boolean v9, v5, LI3/s0;->g:Z

    .line 344
    .line 345
    if-nez v9, :cond_19

    .line 346
    .line 347
    :cond_18
    :goto_9
    const/4 v5, 0x1

    .line 348
    goto/16 :goto_d

    .line 349
    .line 350
    :cond_19
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 351
    .line 352
    iget-object v11, v9, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 353
    .line 354
    iget-object v5, v5, LI3/s0;->a:Lz3/M;

    .line 355
    .line 356
    iget-object v12, v11, LI3/d0;->g:LI3/e0;

    .line 357
    .line 358
    iget-object v12, v12, LI3/e0;->a:LR3/v$b;

    .line 359
    .line 360
    invoke-virtual {v0, v5, v12}, Landroidx/media3/exoplayer/d;->s0(Lz3/M;LR3/v$b;)Z

    .line 361
    .line 362
    .line 363
    move-result v5

    .line 364
    if-eqz v5, :cond_1a

    .line 365
    .line 366
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->W:LI3/g;

    .line 367
    .line 368
    iget-wide v12, v5, LI3/g;->h:J

    .line 369
    .line 370
    move-wide/from16 v28, v12

    .line 371
    .line 372
    goto :goto_a

    .line 373
    :cond_1a
    move-wide/from16 v28, v16

    .line 374
    .line 375
    :goto_a
    iget-object v5, v9, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 376
    .line 377
    invoke-virtual {v5}, LI3/d0;->g()Z

    .line 378
    .line 379
    .line 380
    move-result v9

    .line 381
    if-eqz v9, :cond_1b

    .line 382
    .line 383
    iget-object v9, v5, LI3/d0;->g:LI3/e0;

    .line 384
    .line 385
    iget-boolean v9, v9, LI3/e0;->k:Z

    .line 386
    .line 387
    if-eqz v9, :cond_1b

    .line 388
    .line 389
    const/4 v9, 0x1

    .line 390
    goto :goto_b

    .line 391
    :cond_1b
    move v9, v8

    .line 392
    :goto_b
    iget-object v12, v5, LI3/d0;->g:LI3/e0;

    .line 393
    .line 394
    iget-object v12, v12, LI3/e0;->a:LR3/v$b;

    .line 395
    .line 396
    invoke-virtual {v12}, LR3/v$b;->b()Z

    .line 397
    .line 398
    .line 399
    move-result v12

    .line 400
    if-eqz v12, :cond_1c

    .line 401
    .line 402
    iget-boolean v12, v5, LI3/d0;->e:Z

    .line 403
    .line 404
    if-nez v12, :cond_1c

    .line 405
    .line 406
    const/4 v12, 0x1

    .line 407
    goto :goto_c

    .line 408
    :cond_1c
    move v12, v8

    .line 409
    :goto_c
    if-nez v9, :cond_18

    .line 410
    .line 411
    if-eqz v12, :cond_1d

    .line 412
    .line 413
    goto :goto_9

    .line 414
    :cond_1d
    invoke-virtual {v5}, LI3/d0;->d()J

    .line 415
    .line 416
    .line 417
    move-result-wide v12

    .line 418
    invoke-virtual {v0, v12, v13}, Landroidx/media3/exoplayer/d;->p(J)J

    .line 419
    .line 420
    .line 421
    move-result-wide v24

    .line 422
    new-instance v18, Landroidx/media3/exoplayer/e$a;

    .line 423
    .line 424
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 425
    .line 426
    iget-object v5, v5, LI3/s0;->a:Lz3/M;

    .line 427
    .line 428
    iget-object v9, v11, LI3/d0;->g:LI3/e0;

    .line 429
    .line 430
    iget-object v9, v9, LI3/e0;->a:LR3/v$b;

    .line 431
    .line 432
    iget-wide v12, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 433
    .line 434
    iget-wide v14, v11, LI3/d0;->p:J

    .line 435
    .line 436
    sub-long v22, v12, v14

    .line 437
    .line 438
    iget-object v11, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 439
    .line 440
    invoke-virtual {v11}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 441
    .line 442
    .line 443
    move-result-object v11

    .line 444
    iget v11, v11, Lz3/E;->a:F

    .line 445
    .line 446
    iget-object v12, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 447
    .line 448
    iget-boolean v12, v12, LI3/s0;->l:Z

    .line 449
    .line 450
    iget-boolean v12, v0, Landroidx/media3/exoplayer/d;->p0:Z

    .line 451
    .line 452
    iget-object v13, v0, Landroidx/media3/exoplayer/d;->Y:LJ3/R0;

    .line 453
    .line 454
    move-object/from16 v20, v5

    .line 455
    .line 456
    move-object/from16 v21, v9

    .line 457
    .line 458
    move/from16 v26, v11

    .line 459
    .line 460
    move/from16 v27, v12

    .line 461
    .line 462
    move-object/from16 v19, v13

    .line 463
    .line 464
    invoke-direct/range {v18 .. v29}, Landroidx/media3/exoplayer/e$a;-><init>(LJ3/R0;Lz3/M;LR3/v$b;JJFZJ)V

    .line 465
    .line 466
    .line 467
    move-object/from16 v5, v18

    .line 468
    .line 469
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 470
    .line 471
    invoke-interface {v9, v5}, Landroidx/media3/exoplayer/e;->a(Landroidx/media3/exoplayer/e$a;)Z

    .line 472
    .line 473
    .line 474
    move-result v5

    .line 475
    :goto_d
    if-eqz v5, :cond_1f

    .line 476
    .line 477
    invoke-virtual {v0, v7}, Landroidx/media3/exoplayer/d;->n0(I)V

    .line 478
    .line 479
    .line 480
    const/4 v5, 0x0

    .line 481
    iput-object v5, v0, Landroidx/media3/exoplayer/d;->D0:LI3/k;

    .line 482
    .line 483
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->r0()Z

    .line 484
    .line 485
    .line 486
    move-result v5

    .line 487
    if-eqz v5, :cond_14

    .line 488
    .line 489
    invoke-virtual {v0, v8, v8}, Landroidx/media3/exoplayer/d;->D0(ZZ)V

    .line 490
    .line 491
    .line 492
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 493
    .line 494
    const/4 v9, 0x1

    .line 495
    iput-boolean v9, v5, LI3/h;->f:Z

    .line 496
    .line 497
    iget-object v5, v5, LI3/h;->a:LI3/B0;

    .line 498
    .line 499
    iget-boolean v10, v5, LI3/B0;->b:Z

    .line 500
    .line 501
    if-nez v10, :cond_1e

    .line 502
    .line 503
    iget-object v10, v5, LI3/B0;->a:LC3/Q;

    .line 504
    .line 505
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 506
    .line 507
    .line 508
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 509
    .line 510
    .line 511
    move-result-wide v10

    .line 512
    iput-wide v10, v5, LI3/B0;->d:J

    .line 513
    .line 514
    iput-boolean v9, v5, LI3/B0;->b:Z

    .line 515
    .line 516
    :cond_1e
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->t0()V

    .line 517
    .line 518
    .line 519
    goto :goto_11

    .line 520
    :cond_1f
    const/4 v9, 0x1

    .line 521
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 522
    .line 523
    iget v5, v5, LI3/s0;->e:I

    .line 524
    .line 525
    if-ne v5, v7, :cond_28

    .line 526
    .line 527
    iget v5, v0, Landroidx/media3/exoplayer/d;->x0:I

    .line 528
    .line 529
    if-nez v5, :cond_20

    .line 530
    .line 531
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->B()Z

    .line 532
    .line 533
    .line 534
    move-result v5

    .line 535
    if-eqz v5, :cond_21

    .line 536
    .line 537
    goto :goto_11

    .line 538
    :cond_20
    if-nez v10, :cond_28

    .line 539
    .line 540
    :cond_21
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->r0()Z

    .line 541
    .line 542
    .line 543
    move-result v5

    .line 544
    invoke-virtual {v0, v5, v8}, Landroidx/media3/exoplayer/d;->D0(ZZ)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0, v4}, Landroidx/media3/exoplayer/d;->n0(I)V

    .line 548
    .line 549
    .line 550
    iget-boolean v5, v0, Landroidx/media3/exoplayer/d;->p0:Z

    .line 551
    .line 552
    if-eqz v5, :cond_27

    .line 553
    .line 554
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 555
    .line 556
    iget-object v5, v5, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 557
    .line 558
    :goto_e
    if-eqz v5, :cond_24

    .line 559
    .line 560
    iget-object v10, v5, LI3/d0;->o:LU3/w;

    .line 561
    .line 562
    iget-object v10, v10, LU3/w;->c:[LU3/q;

    .line 563
    .line 564
    array-length v11, v10

    .line 565
    move v12, v8

    .line 566
    :goto_f
    if-ge v12, v11, :cond_23

    .line 567
    .line 568
    aget-object v13, v10, v12

    .line 569
    .line 570
    if-eqz v13, :cond_22

    .line 571
    .line 572
    invoke-interface {v13}, LU3/q;->f()V

    .line 573
    .line 574
    .line 575
    :cond_22
    add-int/lit8 v12, v12, 0x1

    .line 576
    .line 577
    goto :goto_f

    .line 578
    :cond_23
    iget-object v5, v5, LI3/d0;->m:LI3/d0;

    .line 579
    .line 580
    goto :goto_e

    .line 581
    :cond_24
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->W:LI3/g;

    .line 582
    .line 583
    iget-wide v10, v5, LI3/g;->h:J

    .line 584
    .line 585
    cmp-long v12, v10, v16

    .line 586
    .line 587
    if-nez v12, :cond_25

    .line 588
    .line 589
    goto :goto_10

    .line 590
    :cond_25
    iget-wide v12, v5, LI3/g;->b:J

    .line 591
    .line 592
    add-long/2addr v10, v12

    .line 593
    iput-wide v10, v5, LI3/g;->h:J

    .line 594
    .line 595
    iget-wide v12, v5, LI3/g;->g:J

    .line 596
    .line 597
    cmp-long v14, v12, v16

    .line 598
    .line 599
    if-eqz v14, :cond_26

    .line 600
    .line 601
    cmp-long v10, v10, v12

    .line 602
    .line 603
    if-lez v10, :cond_26

    .line 604
    .line 605
    iput-wide v12, v5, LI3/g;->h:J

    .line 606
    .line 607
    :cond_26
    move-wide/from16 v10, v16

    .line 608
    .line 609
    iput-wide v10, v5, LI3/g;->l:J

    .line 610
    .line 611
    :cond_27
    :goto_10
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->v0()V

    .line 612
    .line 613
    .line 614
    :cond_28
    :goto_11
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 615
    .line 616
    iget v5, v5, LI3/s0;->e:I

    .line 617
    .line 618
    if-ne v5, v4, :cond_2c

    .line 619
    .line 620
    move v5, v8

    .line 621
    :goto_12
    iget-object v10, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 622
    .line 623
    array-length v11, v10

    .line 624
    if-ge v5, v11, :cond_2b

    .line 625
    .line 626
    aget-object v10, v10, v5

    .line 627
    .line 628
    invoke-virtual {v10, v3}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 629
    .line 630
    .line 631
    move-result-object v10

    .line 632
    if-eqz v10, :cond_29

    .line 633
    .line 634
    move v10, v9

    .line 635
    goto :goto_13

    .line 636
    :cond_29
    move v10, v8

    .line 637
    :goto_13
    if-eqz v10, :cond_2a

    .line 638
    .line 639
    invoke-virtual {v0, v5}, Landroidx/media3/exoplayer/d;->F(I)V

    .line 640
    .line 641
    .line 642
    :cond_2a
    add-int/lit8 v5, v5, 0x1

    .line 643
    .line 644
    goto :goto_12

    .line 645
    :cond_2b
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 646
    .line 647
    iget-boolean v5, v3, LI3/s0;->g:Z

    .line 648
    .line 649
    if-nez v5, :cond_2c

    .line 650
    .line 651
    iget-wide v10, v3, LI3/s0;->r:J

    .line 652
    .line 653
    const-wide/32 v12, 0x7a120

    .line 654
    .line 655
    .line 656
    cmp-long v3, v10, v12

    .line 657
    .line 658
    if-gez v3, :cond_2c

    .line 659
    .line 660
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 661
    .line 662
    iget-object v3, v3, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 663
    .line 664
    invoke-static {v3}, Landroidx/media3/exoplayer/d;->z(LI3/d0;)Z

    .line 665
    .line 666
    .line 667
    move-result v3

    .line 668
    if-eqz v3, :cond_2c

    .line 669
    .line 670
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->r0()Z

    .line 671
    .line 672
    .line 673
    move-result v3

    .line 674
    if-eqz v3, :cond_2c

    .line 675
    .line 676
    move v3, v9

    .line 677
    goto :goto_14

    .line 678
    :cond_2c
    move v3, v8

    .line 679
    :goto_14
    if-nez v3, :cond_2d

    .line 680
    .line 681
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    iput-wide v10, v0, Landroidx/media3/exoplayer/d;->E0:J

    .line 687
    .line 688
    goto :goto_15

    .line 689
    :cond_2d
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    iget-wide v12, v0, Landroidx/media3/exoplayer/d;->E0:J

    .line 695
    .line 696
    cmp-long v3, v12, v10

    .line 697
    .line 698
    if-nez v3, :cond_2e

    .line 699
    .line 700
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->Q:LC3/Q;

    .line 701
    .line 702
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 703
    .line 704
    .line 705
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 706
    .line 707
    .line 708
    move-result-wide v10

    .line 709
    iput-wide v10, v0, Landroidx/media3/exoplayer/d;->E0:J

    .line 710
    .line 711
    goto :goto_15

    .line 712
    :cond_2e
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->Q:LC3/Q;

    .line 713
    .line 714
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 715
    .line 716
    .line 717
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 718
    .line 719
    .line 720
    move-result-wide v10

    .line 721
    iget-wide v12, v0, Landroidx/media3/exoplayer/d;->E0:J

    .line 722
    .line 723
    sub-long/2addr v10, v12

    .line 724
    const-wide/16 v12, 0xfa0

    .line 725
    .line 726
    cmp-long v3, v10, v12

    .line 727
    .line 728
    if-gez v3, :cond_35

    .line 729
    .line 730
    :goto_15
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->r0()Z

    .line 731
    .line 732
    .line 733
    move-result v3

    .line 734
    if-eqz v3, :cond_2f

    .line 735
    .line 736
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 737
    .line 738
    iget v3, v3, LI3/s0;->e:I

    .line 739
    .line 740
    if-ne v3, v7, :cond_2f

    .line 741
    .line 742
    move v3, v9

    .line 743
    goto :goto_16

    .line 744
    :cond_2f
    move v3, v8

    .line 745
    :goto_16
    iget-boolean v5, v0, Landroidx/media3/exoplayer/d;->w0:Z

    .line 746
    .line 747
    if-eqz v5, :cond_30

    .line 748
    .line 749
    iget-boolean v5, v0, Landroidx/media3/exoplayer/d;->v0:Z

    .line 750
    .line 751
    if-eqz v5, :cond_30

    .line 752
    .line 753
    if-eqz v3, :cond_30

    .line 754
    .line 755
    move v5, v9

    .line 756
    goto :goto_17

    .line 757
    :cond_30
    move v5, v8

    .line 758
    :goto_17
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 759
    .line 760
    iget-boolean v10, v9, LI3/s0;->p:Z

    .line 761
    .line 762
    if-eq v10, v5, :cond_31

    .line 763
    .line 764
    invoke-virtual {v9, v5}, LI3/s0;->i(Z)LI3/s0;

    .line 765
    .line 766
    .line 767
    move-result-object v9

    .line 768
    iput-object v9, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 769
    .line 770
    :cond_31
    iput-boolean v8, v0, Landroidx/media3/exoplayer/d;->v0:Z

    .line 771
    .line 772
    if-nez v5, :cond_34

    .line 773
    .line 774
    iget-object v5, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 775
    .line 776
    iget v5, v5, LI3/s0;->e:I

    .line 777
    .line 778
    if-ne v5, v6, :cond_32

    .line 779
    .line 780
    goto :goto_18

    .line 781
    :cond_32
    if-nez v3, :cond_33

    .line 782
    .line 783
    if-eq v5, v4, :cond_33

    .line 784
    .line 785
    if-ne v5, v7, :cond_34

    .line 786
    .line 787
    iget v3, v0, Landroidx/media3/exoplayer/d;->x0:I

    .line 788
    .line 789
    if-eqz v3, :cond_34

    .line 790
    .line 791
    :cond_33
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/d;->U(J)V

    .line 792
    .line 793
    .line 794
    :cond_34
    :goto_18
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 795
    .line 796
    .line 797
    return-void

    .line 798
    :cond_35
    new-instance v0, LC3/P;

    .line 799
    .line 800
    const/16 v1, 0xfa0

    .line 801
    .line 802
    invoke-direct {v0, v8, v1}, LC3/P;-><init>(II)V

    .line 803
    .line 804
    .line 805
    throw v0

    .line 806
    :cond_36
    :goto_19
    return-void
.end method

.method public final j0(LI3/z0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/d;->f0:LI3/z0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->e()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final k(LI3/d0;IZJ)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 6
    .line 7
    aget-object v2, v2, p2

    .line 8
    .line 9
    invoke-virtual {v2}, LI3/x0;->f()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    goto/16 :goto_7

    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 18
    .line 19
    iget-object v3, v3, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    const/4 v5, 0x0

    .line 23
    if-ne v1, v3, :cond_1

    .line 24
    .line 25
    move v11, v4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move v11, v5

    .line 28
    :goto_0
    iget-object v3, v1, LI3/d0;->o:LU3/w;

    .line 29
    .line 30
    iget-object v6, v3, LU3/w;->b:[LI3/w0;

    .line 31
    .line 32
    aget-object v7, v6, p2

    .line 33
    .line 34
    iget-object v3, v3, LU3/w;->c:[LU3/q;

    .line 35
    .line 36
    aget-object v3, v3, p2

    .line 37
    .line 38
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->r0()Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-eqz v6, :cond_2

    .line 43
    .line 44
    iget-object v6, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 45
    .line 46
    iget v6, v6, LI3/s0;->e:I

    .line 47
    .line 48
    const/4 v8, 0x3

    .line 49
    if-ne v6, v8, :cond_2

    .line 50
    .line 51
    move/from16 v17, v4

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    move/from16 v17, v5

    .line 55
    .line 56
    :goto_1
    if-nez p3, :cond_3

    .line 57
    .line 58
    if-eqz v17, :cond_3

    .line 59
    .line 60
    move v10, v4

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move v10, v5

    .line 63
    :goto_2
    iget v6, v0, Landroidx/media3/exoplayer/d;->x0:I

    .line 64
    .line 65
    add-int/2addr v6, v4

    .line 66
    iput v6, v0, Landroidx/media3/exoplayer/d;->x0:I

    .line 67
    .line 68
    iget-object v6, v1, LI3/d0;->c:[LR3/J;

    .line 69
    .line 70
    aget-object v9, v6, p2

    .line 71
    .line 72
    iget-wide v14, v1, LI3/d0;->p:J

    .line 73
    .line 74
    iget-object v6, v1, LI3/d0;->g:LI3/e0;

    .line 75
    .line 76
    if-eqz v3, :cond_4

    .line 77
    .line 78
    invoke-interface {v3}, LU3/u;->length()I

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    goto :goto_3

    .line 83
    :cond_4
    move v8, v5

    .line 84
    :goto_3
    new-array v12, v8, [Lz3/r;

    .line 85
    .line 86
    :goto_4
    if-ge v5, v8, :cond_5

    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    invoke-interface {v3, v5}, LU3/u;->getFormat(I)Lz3/r;

    .line 92
    .line 93
    .line 94
    move-result-object v13

    .line 95
    aput-object v13, v12, v5

    .line 96
    .line 97
    add-int/lit8 v5, v5, 0x1

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_5
    iget v3, v2, LI3/x0;->d:I

    .line 101
    .line 102
    iget-object v5, v6, LI3/e0;->a:LR3/v$b;

    .line 103
    .line 104
    iget-object v6, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 105
    .line 106
    if-eqz v3, :cond_6

    .line 107
    .line 108
    const/4 v8, 0x2

    .line 109
    if-eq v3, v8, :cond_6

    .line 110
    .line 111
    const/4 v8, 0x4

    .line 112
    if-ne v3, v8, :cond_7

    .line 113
    .line 114
    :cond_6
    move-object/from16 v16, v5

    .line 115
    .line 116
    move-object v3, v6

    .line 117
    move-object v8, v12

    .line 118
    goto :goto_5

    .line 119
    :cond_7
    iput-boolean v4, v2, LI3/x0;->f:Z

    .line 120
    .line 121
    move-object v3, v6

    .line 122
    iget-object v6, v2, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 123
    .line 124
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    move-object/from16 v16, v5

    .line 128
    .line 129
    move-object v8, v12

    .line 130
    move-wide/from16 v12, p4

    .line 131
    .line 132
    invoke-interface/range {v6 .. v16}, Landroidx/media3/exoplayer/j;->h(LI3/w0;[Lz3/r;LR3/J;ZZJJLR3/v$b;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3, v6}, LI3/h;->a(Landroidx/media3/exoplayer/j;)V

    .line 136
    .line 137
    .line 138
    goto :goto_6

    .line 139
    :goto_5
    iput-boolean v4, v2, LI3/x0;->e:Z

    .line 140
    .line 141
    iget-object v6, v2, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 142
    .line 143
    move-wide/from16 v12, p4

    .line 144
    .line 145
    invoke-interface/range {v6 .. v16}, Landroidx/media3/exoplayer/j;->h(LI3/w0;[Lz3/r;LR3/J;ZZJJLR3/v$b;)V

    .line 146
    .line 147
    .line 148
    iget-object v4, v2, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 149
    .line 150
    invoke-virtual {v3, v4}, LI3/h;->a(Landroidx/media3/exoplayer/j;)V

    .line 151
    .line 152
    .line 153
    :goto_6
    new-instance v3, Landroidx/media3/exoplayer/d$a;

    .line 154
    .line 155
    invoke-direct {v3, v0}, Landroidx/media3/exoplayer/d$a;-><init>(Landroidx/media3/exoplayer/d;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2, v1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    const/16 v1, 0xb

    .line 166
    .line 167
    invoke-interface {v0, v1, v3}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    if-eqz v17, :cond_8

    .line 171
    .line 172
    if-eqz v11, :cond_8

    .line 173
    .line 174
    invoke-virtual {v2}, LI3/x0;->l()V

    .line 175
    .line 176
    .line 177
    :cond_8
    :goto_7
    return-void
.end method

.method public final k0(LI3/A0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/d;->e0:LI3/A0;

    .line 2
    .line 3
    return-void
.end method

.method public final l([ZJ)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v2, v0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 4
    .line 5
    iget-object v0, v2, LI3/d0;->o:LU3/w;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    move v3, v1

    .line 9
    :goto_0
    iget-object v7, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 10
    .line 11
    array-length v4, v7

    .line 12
    if-ge v3, v4, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v3}, LU3/w;->b(I)Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    aget-object v4, v7, v3

    .line 21
    .line 22
    invoke-virtual {v4}, LI3/x0;->j()V

    .line 23
    .line 24
    .line 25
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v3, v1

    .line 29
    :goto_1
    array-length v1, v7

    .line 30
    if-ge v3, v1, :cond_4

    .line 31
    .line 32
    invoke-virtual {v0, v3}, LU3/w;->b(I)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    aget-object v1, v7, v3

    .line 39
    .line 40
    invoke-virtual {v1, v2}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    :cond_2
    move-object v1, p0

    .line 47
    move-wide v5, p2

    .line 48
    goto :goto_2

    .line 49
    :cond_3
    aget-boolean v4, p1, v3

    .line 50
    .line 51
    move-object v1, p0

    .line 52
    move-wide v5, p2

    .line 53
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/d;->k(LI3/d0;IZJ)V

    .line 54
    .line 55
    .line 56
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    move-object p0, v1

    .line 59
    move-wide p2, v5

    .line 60
    goto :goto_1

    .line 61
    :cond_4
    return-void
.end method

.method public final l0(Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/d;->t0:Z

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 4
    .line 5
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 8
    .line 9
    iput-boolean p1, v1, Landroidx/media3/exoplayer/g;->h:Z

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/g;->t(Lz3/M;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    and-int/lit8 v0, p1, 0x1

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/d;->V(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    and-int/lit8 p1, p1, 0x2

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->h()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 32
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final m(Lz3/M;Ljava/lang/Object;J)J
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget p2, p2, Lz3/M$b;->c:I

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->l:Lz3/M$d;

    .line 10
    .line 11
    invoke-virtual {p1, p2, p0}, Lz3/M;->n(ILz3/M$d;)V

    .line 12
    .line 13
    .line 14
    iget-wide p1, p0, Lz3/M$d;->g:J

    .line 15
    .line 16
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    cmp-long p1, p1, v1

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lz3/M$d;->a()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    iget-boolean p1, p0, Lz3/M$d;->j:Z

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-wide p1, p0, Lz3/M$d;->h:J

    .line 37
    .line 38
    invoke-static {p1, p2}, LC3/d0;->z(J)J

    .line 39
    .line 40
    .line 41
    move-result-wide p1

    .line 42
    iget-wide v1, p0, Lz3/M$d;->g:J

    .line 43
    .line 44
    sub-long/2addr p1, v1

    .line 45
    invoke-static {p1, p2}, LC3/d0;->N(J)J

    .line 46
    .line 47
    .line 48
    move-result-wide p0

    .line 49
    iget-wide v0, v0, Lz3/M$b;->e:J

    .line 50
    .line 51
    add-long/2addr p3, v0

    .line 52
    sub-long/2addr p0, p3

    .line 53
    return-wide p0

    .line 54
    :cond_1
    :goto_0
    return-wide v1
.end method

.method public final m0(LR3/L;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object v1, v0, Landroidx/media3/exoplayer/h;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {p1}, LR3/L;->getLength()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    if-eq v2, v1, :cond_0

    .line 21
    .line 22
    invoke-interface {p1}, LR3/L;->cloneAndClear()LR3/L$a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, v3, v1}, LR3/L$a;->cloneAndInsert(II)LR3/L$a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :cond_0
    iput-object p1, v0, Landroidx/media3/exoplayer/h;->j:LR3/L;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroidx/media3/exoplayer/h;->b()Lz3/M;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p1, v3}, Landroidx/media3/exoplayer/d;->v(Lz3/M;Z)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final n(LI3/d0;)J
    .locals 8

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-wide/16 p0, 0x0

    .line 4
    .line 5
    return-wide p0

    .line 6
    :cond_0
    iget-wide v0, p1, LI3/d0;->p:J

    .line 7
    .line 8
    iget-boolean v2, p1, LI3/d0;->e:Z

    .line 9
    .line 10
    if-nez v2, :cond_1

    .line 11
    .line 12
    return-wide v0

    .line 13
    :cond_1
    const/4 v2, 0x0

    .line 14
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 15
    .line 16
    array-length v4, v3

    .line 17
    if-ge v2, v4, :cond_4

    .line 18
    .line 19
    aget-object v4, v3, v2

    .line 20
    .line 21
    invoke-virtual {v4, p1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-eqz v4, :cond_3

    .line 26
    .line 27
    aget-object v3, v3, v2

    .line 28
    .line 29
    invoke-virtual {v3, p1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->getReadingPositionUs()J

    .line 37
    .line 38
    .line 39
    move-result-wide v3

    .line 40
    const-wide/high16 v5, -0x8000000000000000L

    .line 41
    .line 42
    cmp-long v7, v3, v5

    .line 43
    .line 44
    if-nez v7, :cond_2

    .line 45
    .line 46
    return-wide v5

    .line 47
    :cond_2
    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    return-wide v0
.end method

.method public final n0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 2
    .line 3
    iget v1, v0, LI3/s0;->e:I

    .line 4
    .line 5
    if-eq v1, p1, :cond_2

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq p1, v1, :cond_0

    .line 9
    .line 10
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    iput-wide v1, p0, Landroidx/media3/exoplayer/d;->E0:J

    .line 16
    .line 17
    :cond_0
    const/4 v1, 0x3

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    iget-boolean v1, v0, LI3/s0;->p:Z

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, LI3/s0;->i(Z)LI3/s0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, LI3/s0;->h(I)LI3/s0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final o(Lz3/M;)Landroid/util/Pair;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/M;",
            ")",
            "Landroid/util/Pair<",
            "LR3/v$b;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lz3/M;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, LI3/s0;->u:LR3/v$b;

    .line 10
    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p0, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/d;->t0:Z

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lz3/M;->a(Z)I

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    iget-object v5, p0, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 27
    .line 28
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    iget-object v4, p0, Landroidx/media3/exoplayer/d;->l:Lz3/M$d;

    .line 34
    .line 35
    move-object v3, p1

    .line 36
    invoke-virtual/range {v3 .. v8}, Lz3/M;->i(Lz3/M$d;Lz3/M$b;IJ)Landroid/util/Pair;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 41
    .line 42
    iget-object v4, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v0, v3, v4, v1, v2}, Landroidx/media3/exoplayer/g;->r(Lz3/M;Ljava/lang/Object;J)LR3/v$b;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Ljava/lang/Long;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    invoke-virtual {v0}, LR3/v$b;->b()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    iget-object p1, v0, LR3/v$b;->a:Ljava/lang/Object;

    .line 63
    .line 64
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 65
    .line 66
    invoke-virtual {v3, p1, p0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 67
    .line 68
    .line 69
    iget p1, v0, LR3/v$b;->b:I

    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lz3/M$b;->f(I)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    iget v3, v0, LR3/v$b;->c:I

    .line 76
    .line 77
    if-ne v3, p1, :cond_1

    .line 78
    .line 79
    iget-object p0, p0, Lz3/M$b;->g:Lz3/a;

    .line 80
    .line 81
    iget-wide v1, p0, Lz3/a;->b:J

    .line 82
    .line 83
    :cond_1
    move-wide v4, v1

    .line 84
    :cond_2
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {v0, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0
.end method

.method public final o0(LX3/n;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_2

    .line 6
    .line 7
    aget-object v2, p0, v1

    .line 8
    .line 9
    iget-object v3, v2, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 10
    .line 11
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/4 v5, 0x2

    .line 16
    if-eq v4, v5, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v4, 0x7

    .line 20
    invoke-interface {v3, v4, p1}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v2, v2, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-interface {v2, v4, p1}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return-void
.end method

.method public final p(J)J
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-wide v1

    .line 10
    :cond_0
    iget-wide v3, p0, Landroidx/media3/exoplayer/d;->z0:J

    .line 11
    .line 12
    iget-wide v5, v0, LI3/d0;->p:J

    .line 13
    .line 14
    sub-long/2addr v3, v5

    .line 15
    sub-long/2addr p1, v3

    .line 16
    invoke-static {v1, v2, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 17
    .line 18
    .line 19
    move-result-wide p0

    .line 20
    return-wide p0
.end method

.method public final p0(Ljava/lang/Object;LC3/n;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    const/4 v3, 0x2

    .line 6
    if-ge v2, v1, :cond_3

    .line 7
    .line 8
    aget-object v4, v0, v2

    .line 9
    .line 10
    iget-object v5, v4, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 11
    .line 12
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 13
    .line 14
    .line 15
    move-result v6

    .line 16
    if-eq v6, v3, :cond_0

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    iget v3, v4, LI3/x0;->d:I

    .line 20
    .line 21
    const/4 v6, 0x4

    .line 22
    const/4 v7, 0x1

    .line 23
    if-eq v3, v6, :cond_2

    .line 24
    .line 25
    if-ne v3, v7, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-interface {v5, v7, p1}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    :goto_1
    iget-object v3, v4, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-interface {v3, v7, p1}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 44
    .line 45
    iget p1, p1, LI3/s0;->e:I

    .line 46
    .line 47
    const/4 v0, 0x3

    .line 48
    if-eq p1, v0, :cond_4

    .line 49
    .line 50
    if-ne p1, v3, :cond_5

    .line 51
    .line 52
    :cond_4
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 53
    .line 54
    invoke-interface {p0, v3}, LC3/t;->sendEmptyMessage(I)Z

    .line 55
    .line 56
    .line 57
    :cond_5
    if-eqz p2, :cond_6

    .line 58
    .line 59
    invoke-virtual {p2}, LC3/n;->d()Z

    .line 60
    .line 61
    .line 62
    :cond_6
    return-void
.end method

.method public final q(I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 2
    .line 3
    iget-boolean v1, v0, LI3/s0;->l:Z

    .line 4
    .line 5
    iget v2, v0, LI3/s0;->n:I

    .line 6
    .line 7
    iget v0, v0, LI3/s0;->m:I

    .line 8
    .line 9
    invoke-virtual {p0, p1, v2, v0, v1}, Landroidx/media3/exoplayer/d;->A0(IIIZ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final q0(F)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/d;->I0:F

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->c0:LA3/g;

    .line 4
    .line 5
    iget v0, v0, LA3/g;->g:F

    .line 6
    .line 7
    mul-float/2addr p1, v0

    .line 8
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 9
    .line 10
    array-length v0, p0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_2

    .line 13
    .line 14
    aget-object v2, p0, v1

    .line 15
    .line 16
    iget-object v3, v2, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 17
    .line 18
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/4 v5, 0x1

    .line 23
    if-eq v4, v5, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    const/4 v5, 0x2

    .line 31
    invoke-interface {v3, v5, v4}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v2, v2, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-interface {v2, v5, v3}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    return-void
.end method

.method public final r()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/d;->I0:F

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/d;->q0(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final r0()Z
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 2
    .line 3
    iget-boolean v0, p0, LI3/s0;->l:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget p0, p0, LI3/s0;->n:I

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final s(LR3/u;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v1, LI3/d0;->a:Ljava/lang/Object;

    .line 8
    .line 9
    if-ne v1, p1, :cond_0

    .line 10
    .line 11
    iget-wide v1, p0, Landroidx/media3/exoplayer/d;->z0:J

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/g;->n(J)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->C()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->n:LI3/d0;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, v0, LI3/d0;->a:Ljava/lang/Object;

    .line 25
    .line 26
    if-ne v0, p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d;->D()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final s0(Lz3/M;LR3/v$b;)Z
    .locals 2

    .line 1
    invoke-virtual {p2}, LR3/v$b;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Lz3/M;->p()Z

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
    iget-object p2, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 17
    .line 18
    invoke-virtual {p1, p2, v0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget p2, p2, Lz3/M$b;->c:I

    .line 23
    .line 24
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->l:Lz3/M$d;

    .line 25
    .line 26
    invoke-virtual {p1, p2, p0}, Lz3/M;->n(ILz3/M$d;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lz3/M$d;->a()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-boolean p1, p0, Lz3/M$d;->j:Z

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-wide p0, p0, Lz3/M$d;->g:J

    .line 40
    .line 41
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    cmp-long p0, p0, v0

    .line 47
    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    const/4 p0, 0x1

    .line 51
    return p0

    .line 52
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public final t(ILjava/io/IOException;)V
    .locals 2

    .line 1
    new-instance v0, LI3/k;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p2, p1}, LI3/k;-><init>(ILjava/lang/Exception;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 8
    .line 9
    iget-object p1, p1, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p1, LI3/d0;->g:LI3/e0;

    .line 14
    .line 15
    iget-object p1, p1, LI3/e0;->a:LR3/v$b;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LI3/k;->b(LR3/v$b;)LI3/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    const-string p1, "Playback error"

    .line 22
    .line 23
    invoke-static {p1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v1, v1}, Landroidx/media3/exoplayer/d;->u0(ZZ)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, LI3/s0;->f(LI3/k;)LI3/s0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 36
    .line 37
    return-void
.end method

.method public final t0()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget-object v0, v0, LI3/d0;->o:LU3/w;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 12
    .line 13
    array-length v3, v2

    .line 14
    if-ge v1, v3, :cond_2

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LU3/w;->b(I)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    aget-object v2, v2, v1

    .line 24
    .line 25
    invoke-virtual {v2}, LI3/x0;->l()V

    .line 26
    .line 27
    .line 28
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    :goto_2
    return-void
.end method

.method public final u(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 8
    .line 9
    iget-object v1, v1, LI3/s0;->b:LR3/v$b;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, v0, LI3/d0;->g:LI3/e0;

    .line 13
    .line 14
    iget-object v1, v1, LI3/e0;->a:LR3/v$b;

    .line 15
    .line 16
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 17
    .line 18
    iget-object v2, v2, LI3/s0;->k:LR3/v$b;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v3, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 27
    .line 28
    invoke-virtual {v3, v1}, LI3/s0;->c(LR3/v$b;)LI3/s0;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 33
    .line 34
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    iget-wide v3, v1, LI3/s0;->s:J

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {v0}, LI3/d0;->d()J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    :goto_1
    iput-wide v3, v1, LI3/s0;->q:J

    .line 46
    .line 47
    iget-object v1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 48
    .line 49
    iget-wide v3, v1, LI3/s0;->q:J

    .line 50
    .line 51
    invoke-virtual {p0, v3, v4}, Landroidx/media3/exoplayer/d;->p(J)J

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    iput-wide v3, v1, LI3/s0;->r:J

    .line 56
    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    :cond_3
    if-eqz v0, :cond_4

    .line 62
    .line 63
    iget-boolean p1, v0, LI3/d0;->e:Z

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    iget-object p1, v0, LI3/d0;->g:LI3/e0;

    .line 68
    .line 69
    iget-object p1, p1, LI3/e0;->a:LR3/v$b;

    .line 70
    .line 71
    iget-object v1, v0, LI3/d0;->n:LR3/T;

    .line 72
    .line 73
    iget-object v0, v0, LI3/d0;->o:LU3/w;

    .line 74
    .line 75
    invoke-virtual {p0, p1, v1, v0}, Landroidx/media3/exoplayer/d;->x0(LR3/v$b;LR3/T;LU3/w;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    return-void
.end method

.method public final u0(ZZ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-boolean p1, p0, Landroidx/media3/exoplayer/d;->u0:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p1, v0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    move p1, v1

    .line 13
    :goto_1
    invoke-virtual {p0, p1, v0, v1, v0}, Landroidx/media3/exoplayer/d;->O(ZZZZ)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->Y:LJ3/R0;

    .line 22
    .line 23
    iget-object p2, p0, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 24
    .line 25
    invoke-interface {p2, p1}, Landroidx/media3/exoplayer/e;->c(LJ3/R0;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 29
    .line 30
    iget-boolean p1, p1, LI3/s0;->l:Z

    .line 31
    .line 32
    iget-object p2, p0, Landroidx/media3/exoplayer/d;->c0:LA3/g;

    .line 33
    .line 34
    invoke-virtual {p2, v1, p1}, LA3/g;->d(IZ)I

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/d;->n0(I)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final v(Lz3/M;Z)V
    .locals 45
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 4
    .line 5
    iget-object v3, v1, Landroidx/media3/exoplayer/d;->y0:Landroidx/media3/exoplayer/d$g;

    .line 6
    .line 7
    iget-object v9, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 8
    .line 9
    iget v4, v1, Landroidx/media3/exoplayer/d;->s0:I

    .line 10
    .line 11
    iget-boolean v5, v1, Landroidx/media3/exoplayer/d;->t0:Z

    .line 12
    .line 13
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->l:Lz3/M$d;

    .line 14
    .line 15
    iget-object v8, v1, Landroidx/media3/exoplayer/d;->x:Lz3/M$b;

    .line 16
    .line 17
    invoke-virtual/range {p1 .. p1}, Lz3/M;->p()Z

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    const/4 v12, 0x4

    .line 22
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    const-wide/16 v13, 0x0

    .line 28
    .line 29
    if-eqz v6, :cond_3

    .line 30
    .line 31
    sget-object v2, LI3/s0;->u:LR3/v$b;

    .line 32
    .line 33
    iget-object v3, v0, LI3/s0;->b:LR3/v$b;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    iget-wide v3, v0, LI3/s0;->s:J

    .line 42
    .line 43
    cmp-long v3, v3, v13

    .line 44
    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/16 v26, 0x0

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    :goto_0
    const/16 v26, 0x1

    .line 52
    .line 53
    :goto_1
    if-eqz v26, :cond_2

    .line 54
    .line 55
    if-eqz p2, :cond_2

    .line 56
    .line 57
    iget-object v3, v0, LI3/s0;->a:Lz3/M;

    .line 58
    .line 59
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-nez v3, :cond_2

    .line 64
    .line 65
    iget-object v3, v0, LI3/s0;->a:Lz3/M;

    .line 66
    .line 67
    iget-object v0, v0, LI3/s0;->b:LR3/v$b;

    .line 68
    .line 69
    iget-object v0, v0, LR3/v$b;->a:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-virtual {v3, v0, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-boolean v0, v0, Lz3/M$b;->f:Z

    .line 76
    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    const/16 v27, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    const/16 v27, 0x0

    .line 83
    .line 84
    :goto_2
    new-instance v17, Landroidx/media3/exoplayer/d$f;

    .line 85
    .line 86
    const/16 v25, 0x0

    .line 87
    .line 88
    const/16 v28, 0x4

    .line 89
    .line 90
    const-wide/16 v19, 0x0

    .line 91
    .line 92
    const-wide v21, -0x7fffffffffffffffL    # -4.9E-324

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    const/16 v23, 0x0

    .line 98
    .line 99
    const/16 v24, 0x1

    .line 100
    .line 101
    move-object/from16 v18, v2

    .line 102
    .line 103
    invoke-direct/range {v17 .. v28}, Landroidx/media3/exoplayer/d$f;-><init>(LR3/v$b;JJZZZZZI)V

    .line 104
    .line 105
    .line 106
    move-object/from16 v2, p1

    .line 107
    .line 108
    move-object/from16 v10, v17

    .line 109
    .line 110
    move-wide/from16 v17, v15

    .line 111
    .line 112
    goto/16 :goto_20

    .line 113
    .line 114
    :cond_3
    iget-object v6, v0, LI3/s0;->b:LR3/v$b;

    .line 115
    .line 116
    move-wide/from16 v17, v15

    .line 117
    .line 118
    iget-object v15, v6, LR3/v$b;->a:Ljava/lang/Object;

    .line 119
    .line 120
    iget-object v7, v0, LI3/s0;->a:Lz3/M;

    .line 121
    .line 122
    invoke-virtual {v7}, Lz3/M;->p()Z

    .line 123
    .line 124
    .line 125
    move-result v19

    .line 126
    if-nez v19, :cond_5

    .line 127
    .line 128
    iget-object v11, v6, LR3/v$b;->a:Ljava/lang/Object;

    .line 129
    .line 130
    invoke-virtual {v7, v11, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    iget-boolean v7, v7, Lz3/M$b;->f:Z

    .line 135
    .line 136
    if-eqz v7, :cond_4

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_4
    const/4 v11, 0x0

    .line 140
    goto :goto_4

    .line 141
    :cond_5
    :goto_3
    const/4 v11, 0x1

    .line 142
    :goto_4
    iget-object v7, v0, LI3/s0;->b:LR3/v$b;

    .line 143
    .line 144
    invoke-virtual {v7}, LR3/v$b;->b()Z

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    if-nez v7, :cond_6

    .line 149
    .line 150
    if-eqz v11, :cond_7

    .line 151
    .line 152
    :cond_6
    move/from16 v21, v11

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_7
    move/from16 v21, v11

    .line 156
    .line 157
    iget-wide v10, v0, LI3/s0;->s:J

    .line 158
    .line 159
    :goto_5
    move-wide/from16 v22, v10

    .line 160
    .line 161
    goto :goto_7

    .line 162
    :goto_6
    iget-wide v10, v0, LI3/s0;->c:J

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :goto_7
    const/4 v7, -0x1

    .line 166
    if-eqz v3, :cond_b

    .line 167
    .line 168
    move-object/from16 v24, v6

    .line 169
    .line 170
    move v6, v5

    .line 171
    move v5, v4

    .line 172
    const/4 v4, 0x1

    .line 173
    move v11, v7

    .line 174
    move-object/from16 v10, v24

    .line 175
    .line 176
    const-wide/16 v28, 0x1

    .line 177
    .line 178
    move-object v7, v2

    .line 179
    move-object/from16 v2, p1

    .line 180
    .line 181
    invoke-static/range {v2 .. v8}, Landroidx/media3/exoplayer/d;->S(Lz3/M;Landroidx/media3/exoplayer/d$g;ZIZLz3/M$d;Lz3/M$b;)Landroid/util/Pair;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    if-nez v4, :cond_8

    .line 186
    .line 187
    invoke-virtual {v2, v6}, Lz3/M;->a(Z)I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    move v5, v3

    .line 192
    move-wide/from16 v3, v22

    .line 193
    .line 194
    const/4 v6, 0x1

    .line 195
    const/4 v13, 0x0

    .line 196
    const/4 v14, 0x0

    .line 197
    goto :goto_a

    .line 198
    :cond_8
    iget-wide v5, v3, Landroidx/media3/exoplayer/d$g;->c:J

    .line 199
    .line 200
    cmp-long v3, v5, v17

    .line 201
    .line 202
    if-nez v3, :cond_9

    .line 203
    .line 204
    iget-object v3, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 205
    .line 206
    invoke-virtual {v2, v3, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    iget v3, v3, Lz3/M$b;->c:I

    .line 211
    .line 212
    move v5, v3

    .line 213
    move-wide/from16 v3, v22

    .line 214
    .line 215
    const/4 v6, 0x0

    .line 216
    goto :goto_8

    .line 217
    :cond_9
    iget-object v15, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 218
    .line 219
    iget-object v3, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 220
    .line 221
    check-cast v3, Ljava/lang/Long;

    .line 222
    .line 223
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 224
    .line 225
    .line 226
    move-result-wide v3

    .line 227
    move v5, v11

    .line 228
    const/4 v6, 0x1

    .line 229
    :goto_8
    iget v13, v0, LI3/s0;->e:I

    .line 230
    .line 231
    if-ne v13, v12, :cond_a

    .line 232
    .line 233
    const/4 v13, 0x1

    .line 234
    goto :goto_9

    .line 235
    :cond_a
    const/4 v13, 0x0

    .line 236
    :goto_9
    move v14, v6

    .line 237
    const/4 v6, 0x0

    .line 238
    :goto_a
    move/from16 v38, v6

    .line 239
    .line 240
    move/from16 v37, v13

    .line 241
    .line 242
    move/from16 v39, v14

    .line 243
    .line 244
    const-wide/16 v13, 0x0

    .line 245
    .line 246
    move-wide/from16 v43, v3

    .line 247
    .line 248
    move-object v3, v7

    .line 249
    move-wide/from16 v6, v43

    .line 250
    .line 251
    goto/16 :goto_10

    .line 252
    .line 253
    :cond_b
    move-object v10, v6

    .line 254
    move v11, v7

    .line 255
    const-wide/16 v28, 0x1

    .line 256
    .line 257
    move-object v7, v2

    .line 258
    move v6, v5

    .line 259
    move-object/from16 v2, p1

    .line 260
    .line 261
    move v5, v4

    .line 262
    iget-object v3, v0, LI3/s0;->a:Lz3/M;

    .line 263
    .line 264
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    if-eqz v3, :cond_c

    .line 269
    .line 270
    invoke-virtual {v2, v6}, Lz3/M;->a(Z)I

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    move v5, v3

    .line 275
    move-object v3, v7

    .line 276
    :goto_b
    move-wide/from16 v6, v22

    .line 277
    .line 278
    const-wide/16 v13, 0x0

    .line 279
    .line 280
    :goto_c
    const/16 v37, 0x0

    .line 281
    .line 282
    const/16 v38, 0x0

    .line 283
    .line 284
    :goto_d
    const/16 v39, 0x0

    .line 285
    .line 286
    goto/16 :goto_10

    .line 287
    .line 288
    :cond_c
    invoke-virtual {v2, v15}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    if-ne v3, v11, :cond_e

    .line 293
    .line 294
    move-object v3, v7

    .line 295
    iget-object v7, v0, LI3/s0;->a:Lz3/M;

    .line 296
    .line 297
    move-object v4, v8

    .line 298
    move-object v8, v2

    .line 299
    move-object v2, v3

    .line 300
    move-object v3, v4

    .line 301
    move v4, v5

    .line 302
    move v5, v6

    .line 303
    move-object v6, v15

    .line 304
    invoke-static/range {v2 .. v8}, Landroidx/media3/exoplayer/d;->T(Lz3/M$d;Lz3/M$b;IZLjava/lang/Object;Lz3/M;Lz3/M;)I

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    move-object/from16 v43, v3

    .line 309
    .line 310
    move-object v3, v2

    .line 311
    move-object v2, v8

    .line 312
    move-object/from16 v8, v43

    .line 313
    .line 314
    if-ne v4, v11, :cond_d

    .line 315
    .line 316
    invoke-virtual {v2, v5}, Lz3/M;->a(Z)I

    .line 317
    .line 318
    .line 319
    move-result v4

    .line 320
    move v7, v4

    .line 321
    const/4 v4, 0x1

    .line 322
    goto :goto_e

    .line 323
    :cond_d
    move v7, v4

    .line 324
    const/4 v4, 0x0

    .line 325
    :goto_e
    move/from16 v38, v4

    .line 326
    .line 327
    move-object v15, v6

    .line 328
    move v5, v7

    .line 329
    move-wide/from16 v6, v22

    .line 330
    .line 331
    const-wide/16 v13, 0x0

    .line 332
    .line 333
    const/16 v37, 0x0

    .line 334
    .line 335
    goto :goto_d

    .line 336
    :cond_e
    move-object v3, v7

    .line 337
    move-object v6, v15

    .line 338
    cmp-long v4, v22, v17

    .line 339
    .line 340
    if-nez v4, :cond_f

    .line 341
    .line 342
    invoke-virtual {v2, v6, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    iget v7, v4, Lz3/M$b;->c:I

    .line 347
    .line 348
    move-object v15, v6

    .line 349
    move v5, v7

    .line 350
    goto :goto_b

    .line 351
    :cond_f
    if-eqz v21, :cond_12

    .line 352
    .line 353
    iget-object v4, v0, LI3/s0;->a:Lz3/M;

    .line 354
    .line 355
    iget-object v5, v10, LR3/v$b;->a:Ljava/lang/Object;

    .line 356
    .line 357
    invoke-virtual {v4, v5, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 358
    .line 359
    .line 360
    iget-object v4, v0, LI3/s0;->a:Lz3/M;

    .line 361
    .line 362
    iget v5, v8, Lz3/M$b;->c:I

    .line 363
    .line 364
    const-wide/16 v13, 0x0

    .line 365
    .line 366
    invoke-virtual {v4, v5, v3, v13, v14}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    iget v4, v4, Lz3/M$d;->o:I

    .line 371
    .line 372
    iget-object v5, v0, LI3/s0;->a:Lz3/M;

    .line 373
    .line 374
    iget-object v7, v10, LR3/v$b;->a:Ljava/lang/Object;

    .line 375
    .line 376
    invoke-virtual {v5, v7}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 377
    .line 378
    .line 379
    move-result v5

    .line 380
    if-ne v4, v5, :cond_10

    .line 381
    .line 382
    iget-wide v4, v8, Lz3/M$b;->e:J

    .line 383
    .line 384
    add-long v4, v22, v4

    .line 385
    .line 386
    invoke-virtual {v2, v6, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 387
    .line 388
    .line 389
    move-result-object v6

    .line 390
    iget v6, v6, Lz3/M$b;->c:I

    .line 391
    .line 392
    move-wide/from16 v43, v4

    .line 393
    .line 394
    move v5, v6

    .line 395
    move-wide/from16 v6, v43

    .line 396
    .line 397
    move-object v4, v8

    .line 398
    invoke-virtual/range {v2 .. v7}, Lz3/M;->i(Lz3/M$d;Lz3/M$b;IJ)Landroid/util/Pair;

    .line 399
    .line 400
    .line 401
    move-result-object v5

    .line 402
    iget-object v15, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 403
    .line 404
    iget-object v4, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 405
    .line 406
    check-cast v4, Ljava/lang/Long;

    .line 407
    .line 408
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 409
    .line 410
    .line 411
    move-result-wide v4

    .line 412
    goto :goto_f

    .line 413
    :cond_10
    invoke-virtual {v2, v6, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 414
    .line 415
    .line 416
    move-result-object v4

    .line 417
    iget-wide v4, v4, Lz3/M$b;->d:J

    .line 418
    .line 419
    cmp-long v4, v4, v17

    .line 420
    .line 421
    if-eqz v4, :cond_11

    .line 422
    .line 423
    iget-wide v4, v8, Lz3/M$b;->d:J

    .line 424
    .line 425
    sub-long v26, v4, v28

    .line 426
    .line 427
    const-wide/16 v24, 0x0

    .line 428
    .line 429
    invoke-static/range {v22 .. v27}, LC3/d0;->k(JJJ)J

    .line 430
    .line 431
    .line 432
    move-result-wide v4

    .line 433
    move-object v15, v6

    .line 434
    goto :goto_f

    .line 435
    :cond_11
    move-object v15, v6

    .line 436
    move-wide/from16 v4, v22

    .line 437
    .line 438
    :goto_f
    move-wide v6, v4

    .line 439
    move v5, v11

    .line 440
    const/16 v37, 0x0

    .line 441
    .line 442
    const/16 v38, 0x0

    .line 443
    .line 444
    const/16 v39, 0x1

    .line 445
    .line 446
    goto :goto_10

    .line 447
    :cond_12
    const-wide/16 v13, 0x0

    .line 448
    .line 449
    move-object v15, v6

    .line 450
    move v5, v11

    .line 451
    move-wide/from16 v6, v22

    .line 452
    .line 453
    goto/16 :goto_c

    .line 454
    .line 455
    :goto_10
    if-eq v5, v11, :cond_13

    .line 456
    .line 457
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    move-object v4, v8

    .line 463
    invoke-virtual/range {v2 .. v7}, Lz3/M;->i(Lz3/M$d;Lz3/M$b;IJ)Landroid/util/Pair;

    .line 464
    .line 465
    .line 466
    move-result-object v3

    .line 467
    iget-object v15, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 468
    .line 469
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 470
    .line 471
    check-cast v3, Ljava/lang/Long;

    .line 472
    .line 473
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 474
    .line 475
    .line 476
    move-result-wide v6

    .line 477
    move-wide/from16 v3, v17

    .line 478
    .line 479
    goto :goto_11

    .line 480
    :cond_13
    move-wide v3, v6

    .line 481
    :goto_11
    invoke-virtual {v9, v2, v15, v6, v7}, Landroidx/media3/exoplayer/g;->r(Lz3/M;Ljava/lang/Object;J)LR3/v$b;

    .line 482
    .line 483
    .line 484
    move-result-object v5

    .line 485
    iget v9, v5, LR3/v$b;->e:I

    .line 486
    .line 487
    if-eq v9, v11, :cond_15

    .line 488
    .line 489
    iget v13, v10, LR3/v$b;->e:I

    .line 490
    .line 491
    if-eq v13, v11, :cond_14

    .line 492
    .line 493
    if-lt v9, v13, :cond_14

    .line 494
    .line 495
    goto :goto_12

    .line 496
    :cond_14
    const/4 v9, 0x0

    .line 497
    goto :goto_13

    .line 498
    :cond_15
    :goto_12
    const/4 v9, 0x1

    .line 499
    :goto_13
    iget-object v13, v10, LR3/v$b;->a:Ljava/lang/Object;

    .line 500
    .line 501
    invoke-virtual {v13, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result v13

    .line 505
    if-eqz v13, :cond_16

    .line 506
    .line 507
    invoke-virtual {v10}, LR3/v$b;->b()Z

    .line 508
    .line 509
    .line 510
    move-result v14

    .line 511
    if-nez v14, :cond_16

    .line 512
    .line 513
    invoke-virtual {v5}, LR3/v$b;->b()Z

    .line 514
    .line 515
    .line 516
    move-result v14

    .line 517
    if-nez v14, :cond_16

    .line 518
    .line 519
    if-eqz v9, :cond_16

    .line 520
    .line 521
    const/4 v9, 0x1

    .line 522
    goto :goto_14

    .line 523
    :cond_16
    const/4 v9, 0x0

    .line 524
    :goto_14
    invoke-virtual {v2, v15, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 525
    .line 526
    .line 527
    move-result-object v14

    .line 528
    if-nez v21, :cond_17

    .line 529
    .line 530
    cmp-long v16, v22, v3

    .line 531
    .line 532
    if-nez v16, :cond_17

    .line 533
    .line 534
    iget-object v11, v10, LR3/v$b;->a:Ljava/lang/Object;

    .line 535
    .line 536
    iget-object v12, v5, LR3/v$b;->a:Ljava/lang/Object;

    .line 537
    .line 538
    invoke-virtual {v11, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    move-result v11

    .line 542
    if-nez v11, :cond_18

    .line 543
    .line 544
    :cond_17
    move-wide/from16 v22, v3

    .line 545
    .line 546
    goto :goto_16

    .line 547
    :cond_18
    invoke-virtual {v10}, LR3/v$b;->b()Z

    .line 548
    .line 549
    .line 550
    move-result v11

    .line 551
    if-eqz v11, :cond_1b

    .line 552
    .line 553
    iget v11, v10, LR3/v$b;->b:I

    .line 554
    .line 555
    invoke-virtual {v14, v11}, Lz3/M$b;->h(I)Z

    .line 556
    .line 557
    .line 558
    move-result v12

    .line 559
    if-eqz v12, :cond_1b

    .line 560
    .line 561
    iget v12, v10, LR3/v$b;->c:I

    .line 562
    .line 563
    move-wide/from16 v22, v3

    .line 564
    .line 565
    invoke-virtual {v14, v11, v12}, Lz3/M$b;->e(II)I

    .line 566
    .line 567
    .line 568
    move-result v3

    .line 569
    const/4 v4, 0x4

    .line 570
    if-eq v3, v4, :cond_19

    .line 571
    .line 572
    invoke-virtual {v14, v11, v12}, Lz3/M$b;->e(II)I

    .line 573
    .line 574
    .line 575
    move-result v3

    .line 576
    const/4 v11, 0x2

    .line 577
    if-eq v3, v11, :cond_1a

    .line 578
    .line 579
    :goto_15
    const/4 v3, 0x1

    .line 580
    goto :goto_17

    .line 581
    :cond_19
    :goto_16
    const/4 v11, 0x2

    .line 582
    :cond_1a
    const/4 v3, 0x0

    .line 583
    goto :goto_17

    .line 584
    :cond_1b
    move-wide/from16 v22, v3

    .line 585
    .line 586
    const/4 v11, 0x2

    .line 587
    invoke-virtual {v5}, LR3/v$b;->b()Z

    .line 588
    .line 589
    .line 590
    move-result v3

    .line 591
    if-eqz v3, :cond_1a

    .line 592
    .line 593
    iget v3, v5, LR3/v$b;->b:I

    .line 594
    .line 595
    invoke-virtual {v14, v3}, Lz3/M$b;->h(I)Z

    .line 596
    .line 597
    .line 598
    move-result v3

    .line 599
    if-eqz v3, :cond_1a

    .line 600
    .line 601
    goto :goto_15

    .line 602
    :goto_17
    if-nez v9, :cond_1c

    .line 603
    .line 604
    if-eqz v3, :cond_1d

    .line 605
    .line 606
    :cond_1c
    move-object v5, v10

    .line 607
    :cond_1d
    invoke-virtual {v5}, LR3/v$b;->b()Z

    .line 608
    .line 609
    .line 610
    move-result v3

    .line 611
    if-eqz v3, :cond_21

    .line 612
    .line 613
    invoke-virtual {v5, v10}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    move-result v3

    .line 617
    if-eqz v3, :cond_1f

    .line 618
    .line 619
    iget-wide v6, v0, LI3/s0;->s:J

    .line 620
    .line 621
    :cond_1e
    :goto_18
    move-wide/from16 v33, v6

    .line 622
    .line 623
    move-wide/from16 v35, v22

    .line 624
    .line 625
    goto/16 :goto_1a

    .line 626
    .line 627
    :cond_1f
    iget-object v3, v5, LR3/v$b;->a:Ljava/lang/Object;

    .line 628
    .line 629
    invoke-virtual {v2, v3, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 630
    .line 631
    .line 632
    iget v3, v5, LR3/v$b;->c:I

    .line 633
    .line 634
    iget v4, v5, LR3/v$b;->b:I

    .line 635
    .line 636
    invoke-virtual {v8, v4}, Lz3/M$b;->f(I)I

    .line 637
    .line 638
    .line 639
    move-result v4

    .line 640
    if-ne v3, v4, :cond_20

    .line 641
    .line 642
    iget-object v3, v8, Lz3/M$b;->g:Lz3/a;

    .line 643
    .line 644
    iget-wide v3, v3, Lz3/a;->b:J

    .line 645
    .line 646
    move-wide v6, v3

    .line 647
    goto :goto_18

    .line 648
    :cond_20
    const-wide/16 v6, 0x0

    .line 649
    .line 650
    goto :goto_18

    .line 651
    :cond_21
    if-eqz v13, :cond_1e

    .line 652
    .line 653
    invoke-virtual {v10}, LR3/v$b;->b()Z

    .line 654
    .line 655
    .line 656
    move-result v3

    .line 657
    if-eqz v3, :cond_1e

    .line 658
    .line 659
    invoke-virtual {v2, v15, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 660
    .line 661
    .line 662
    move-result-object v3

    .line 663
    iget-object v3, v3, Lz3/M$b;->g:Lz3/a;

    .line 664
    .line 665
    iget v4, v10, LR3/v$b;->b:I

    .line 666
    .line 667
    invoke-virtual {v3, v4}, Lz3/a;->a(I)Lz3/a$a;

    .line 668
    .line 669
    .line 670
    move-result-object v3

    .line 671
    iget-wide v12, v3, Lz3/a$a;->j:J

    .line 672
    .line 673
    move-wide/from16 v26, v12

    .line 674
    .line 675
    iget-wide v11, v0, LI3/s0;->c:J

    .line 676
    .line 677
    cmp-long v4, v11, v17

    .line 678
    .line 679
    if-eqz v4, :cond_22

    .line 680
    .line 681
    iget-wide v13, v3, Lz3/a$a;->a:J

    .line 682
    .line 683
    const-wide/high16 v31, -0x8000000000000000L

    .line 684
    .line 685
    cmp-long v4, v13, v31

    .line 686
    .line 687
    if-eqz v4, :cond_22

    .line 688
    .line 689
    add-long v13, v13, v26

    .line 690
    .line 691
    cmp-long v4, v13, v11

    .line 692
    .line 693
    if-gtz v4, :cond_22

    .line 694
    .line 695
    goto :goto_18

    .line 696
    :cond_22
    iget v4, v3, Lz3/a$a;->b:I

    .line 697
    .line 698
    iget v9, v10, LR3/v$b;->c:I

    .line 699
    .line 700
    if-le v4, v9, :cond_1e

    .line 701
    .line 702
    iget-object v3, v3, Lz3/a$a;->f:[I

    .line 703
    .line 704
    aget v3, v3, v9

    .line 705
    .line 706
    const/4 v11, 0x2

    .line 707
    if-ne v3, v11, :cond_1e

    .line 708
    .line 709
    invoke-virtual {v2, v15, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 710
    .line 711
    .line 712
    move-result-object v3

    .line 713
    iget-wide v3, v3, Lz3/M$b;->d:J

    .line 714
    .line 715
    cmp-long v9, v3, v17

    .line 716
    .line 717
    if-eqz v9, :cond_23

    .line 718
    .line 719
    sub-long v3, v3, v28

    .line 720
    .line 721
    add-long v6, v6, v26

    .line 722
    .line 723
    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 724
    .line 725
    .line 726
    move-result-wide v3

    .line 727
    move-wide v6, v3

    .line 728
    goto :goto_19

    .line 729
    :cond_23
    add-long v6, v6, v26

    .line 730
    .line 731
    :goto_19
    move-wide/from16 v33, v6

    .line 732
    .line 733
    move-wide/from16 v35, v33

    .line 734
    .line 735
    :goto_1a
    iget-object v3, v0, LI3/s0;->b:LR3/v$b;

    .line 736
    .line 737
    invoke-virtual {v5, v3}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 738
    .line 739
    .line 740
    move-result v3

    .line 741
    if-eqz v3, :cond_25

    .line 742
    .line 743
    iget-wide v3, v0, LI3/s0;->s:J

    .line 744
    .line 745
    cmp-long v3, v33, v3

    .line 746
    .line 747
    if-eqz v3, :cond_24

    .line 748
    .line 749
    goto :goto_1b

    .line 750
    :cond_24
    const/16 v40, 0x0

    .line 751
    .line 752
    goto :goto_1c

    .line 753
    :cond_25
    :goto_1b
    const/16 v40, 0x1

    .line 754
    .line 755
    :goto_1c
    iget-object v3, v0, LI3/s0;->b:LR3/v$b;

    .line 756
    .line 757
    iget-object v3, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 758
    .line 759
    invoke-virtual {v2, v3}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 760
    .line 761
    .line 762
    move-result v3

    .line 763
    const/4 v11, -0x1

    .line 764
    if-ne v3, v11, :cond_26

    .line 765
    .line 766
    const/4 v3, 0x4

    .line 767
    goto :goto_1d

    .line 768
    :cond_26
    const/4 v3, 0x3

    .line 769
    :goto_1d
    iget-object v4, v5, LR3/v$b;->a:Ljava/lang/Object;

    .line 770
    .line 771
    iget-object v6, v0, LI3/s0;->b:LR3/v$b;

    .line 772
    .line 773
    iget-object v6, v6, LR3/v$b;->a:Ljava/lang/Object;

    .line 774
    .line 775
    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 776
    .line 777
    .line 778
    move-result v4

    .line 779
    if-eqz v4, :cond_28

    .line 780
    .line 781
    iget v4, v5, LR3/v$b;->b:I

    .line 782
    .line 783
    if-eq v4, v11, :cond_28

    .line 784
    .line 785
    iget-object v4, v5, LR3/v$b;->a:Ljava/lang/Object;

    .line 786
    .line 787
    invoke-virtual {v2, v4, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 788
    .line 789
    .line 790
    move-result-object v4

    .line 791
    iget-object v4, v4, Lz3/M$b;->g:Lz3/a;

    .line 792
    .line 793
    iget v6, v5, LR3/v$b;->b:I

    .line 794
    .line 795
    invoke-virtual {v4, v6}, Lz3/a;->a(I)Lz3/a$a;

    .line 796
    .line 797
    .line 798
    move-result-object v4

    .line 799
    iget v6, v5, LR3/v$b;->c:I

    .line 800
    .line 801
    iget-object v4, v4, Lz3/a$a;->f:[I

    .line 802
    .line 803
    array-length v7, v4

    .line 804
    if-ge v6, v7, :cond_27

    .line 805
    .line 806
    aget v4, v4, v6

    .line 807
    .line 808
    const/4 v11, 0x2

    .line 809
    if-eq v4, v11, :cond_28

    .line 810
    .line 811
    :cond_27
    const/16 v42, 0x0

    .line 812
    .line 813
    goto :goto_1e

    .line 814
    :cond_28
    move/from16 v42, v3

    .line 815
    .line 816
    :goto_1e
    if-eqz v40, :cond_29

    .line 817
    .line 818
    if-eqz p2, :cond_29

    .line 819
    .line 820
    iget-object v3, v0, LI3/s0;->a:Lz3/M;

    .line 821
    .line 822
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 823
    .line 824
    .line 825
    move-result v3

    .line 826
    if-nez v3, :cond_29

    .line 827
    .line 828
    iget-object v3, v0, LI3/s0;->a:Lz3/M;

    .line 829
    .line 830
    iget-object v0, v0, LI3/s0;->b:LR3/v$b;

    .line 831
    .line 832
    iget-object v0, v0, LR3/v$b;->a:Ljava/lang/Object;

    .line 833
    .line 834
    invoke-virtual {v3, v0, v8}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    iget-boolean v0, v0, Lz3/M$b;->f:Z

    .line 839
    .line 840
    if-nez v0, :cond_29

    .line 841
    .line 842
    const/16 v41, 0x1

    .line 843
    .line 844
    goto :goto_1f

    .line 845
    :cond_29
    const/16 v41, 0x0

    .line 846
    .line 847
    :goto_1f
    new-instance v31, Landroidx/media3/exoplayer/d$f;

    .line 848
    .line 849
    move-object/from16 v32, v5

    .line 850
    .line 851
    invoke-direct/range {v31 .. v42}, Landroidx/media3/exoplayer/d$f;-><init>(LR3/v$b;JJZZZZZI)V

    .line 852
    .line 853
    .line 854
    move-object/from16 v10, v31

    .line 855
    .line 856
    :goto_20
    iget-object v11, v10, Landroidx/media3/exoplayer/d$f;->a:LR3/v$b;

    .line 857
    .line 858
    iget-wide v12, v10, Landroidx/media3/exoplayer/d$f;->b:J

    .line 859
    .line 860
    const/4 v14, 0x0

    .line 861
    :try_start_0
    iget-boolean v0, v10, Landroidx/media3/exoplayer/d$f;->e:Z

    .line 862
    .line 863
    if-eqz v0, :cond_2b

    .line 864
    .line 865
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 866
    .line 867
    iget v0, v0, LI3/s0;->e:I

    .line 868
    .line 869
    const/4 v3, 0x1

    .line 870
    if-eq v0, v3, :cond_2a

    .line 871
    .line 872
    const/4 v4, 0x4

    .line 873
    invoke-virtual {v1, v4}, Landroidx/media3/exoplayer/d;->n0(I)V

    .line 874
    .line 875
    .line 876
    :cond_2a
    const/4 v4, 0x0

    .line 877
    goto :goto_21

    .line 878
    :catchall_0
    move-exception v0

    .line 879
    move-object/from16 v43, v11

    .line 880
    .line 881
    move-object v11, v2

    .line 882
    move-object/from16 v2, v43

    .line 883
    .line 884
    goto/16 :goto_30

    .line 885
    .line 886
    :goto_21
    invoke-virtual {v1, v4, v4, v4, v3}, Landroidx/media3/exoplayer/d;->O(ZZZZ)V

    .line 887
    .line 888
    .line 889
    goto :goto_22

    .line 890
    :cond_2b
    const/4 v3, 0x1

    .line 891
    :goto_22
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 892
    .line 893
    array-length v4, v0

    .line 894
    const/4 v5, 0x0

    .line 895
    :goto_23
    if-ge v5, v4, :cond_2d

    .line 896
    .line 897
    aget-object v6, v0, v5

    .line 898
    .line 899
    iget-object v7, v6, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 900
    .line 901
    invoke-interface {v7, v2}, Landroidx/media3/exoplayer/j;->n(Lz3/M;)V

    .line 902
    .line 903
    .line 904
    iget-object v6, v6, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 905
    .line 906
    if-eqz v6, :cond_2c

    .line 907
    .line 908
    invoke-interface {v6, v2}, Landroidx/media3/exoplayer/j;->n(Lz3/M;)V

    .line 909
    .line 910
    .line 911
    :cond_2c
    add-int/lit8 v5, v5, 0x1

    .line 912
    .line 913
    goto :goto_23

    .line 914
    :cond_2d
    iget-boolean v0, v10, Landroidx/media3/exoplayer/d$f;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 915
    .line 916
    if-nez v0, :cond_33

    .line 917
    .line 918
    :try_start_1
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 919
    .line 920
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 921
    .line 922
    if-nez v0, :cond_2e

    .line 923
    .line 924
    const-wide/16 v6, 0x0

    .line 925
    .line 926
    goto :goto_24

    .line 927
    :cond_2e
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/d;->n(LI3/d0;)J

    .line 928
    .line 929
    .line 930
    move-result-wide v3

    .line 931
    move-wide v6, v3

    .line 932
    :goto_24
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d;->f()Z

    .line 933
    .line 934
    .line 935
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 936
    if-eqz v0, :cond_30

    .line 937
    .line 938
    :try_start_2
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 939
    .line 940
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 941
    .line 942
    if-nez v0, :cond_2f

    .line 943
    .line 944
    goto :goto_25

    .line 945
    :cond_2f
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/d;->n(LI3/d0;)J

    .line 946
    .line 947
    .line 948
    move-result-wide v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 949
    move-wide v8, v3

    .line 950
    goto :goto_26

    .line 951
    :cond_30
    :goto_25
    const-wide/16 v8, 0x0

    .line 952
    .line 953
    :goto_26
    :try_start_3
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 954
    .line 955
    iget-wide v4, v1, Landroidx/media3/exoplayer/d;->z0:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 956
    .line 957
    move-object/from16 v3, p1

    .line 958
    .line 959
    :try_start_4
    invoke-virtual/range {v2 .. v9}, Landroidx/media3/exoplayer/g;->u(Lz3/M;JJJ)I

    .line 960
    .line 961
    .line 962
    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 963
    move-object v8, v3

    .line 964
    and-int/lit8 v2, v0, 0x1

    .line 965
    .line 966
    if-eqz v2, :cond_31

    .line 967
    .line 968
    const/4 v4, 0x0

    .line 969
    :try_start_5
    invoke-virtual {v1, v4}, Landroidx/media3/exoplayer/d;->V(Z)V

    .line 970
    .line 971
    .line 972
    goto :goto_29

    .line 973
    :catchall_1
    move-exception v0

    .line 974
    :goto_27
    move-object v2, v11

    .line 975
    :goto_28
    move-object v11, v8

    .line 976
    goto/16 :goto_30

    .line 977
    .line 978
    :cond_31
    const/16 v30, 0x2

    .line 979
    .line 980
    and-int/lit8 v0, v0, 0x2

    .line 981
    .line 982
    if-eqz v0, :cond_32

    .line 983
    .line 984
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d;->h()V

    .line 985
    .line 986
    .line 987
    :cond_32
    :goto_29
    move-object v2, v11

    .line 988
    goto :goto_2d

    .line 989
    :catchall_2
    move-exception v0

    .line 990
    move-object v8, v3

    .line 991
    goto :goto_27

    .line 992
    :catchall_3
    move-exception v0

    .line 993
    move-object/from16 v8, p1

    .line 994
    .line 995
    goto :goto_27

    .line 996
    :catchall_4
    move-exception v0

    .line 997
    move-object v8, v2

    .line 998
    goto :goto_27

    .line 999
    :cond_33
    move-object v8, v2

    .line 1000
    invoke-virtual {v8}, Lz3/M;->p()Z

    .line 1001
    .line 1002
    .line 1003
    move-result v0

    .line 1004
    if-nez v0, :cond_32

    .line 1005
    .line 1006
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 1007
    .line 1008
    :try_start_6
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 1009
    .line 1010
    :goto_2a
    if-eqz v0, :cond_35

    .line 1011
    .line 1012
    :try_start_7
    iget-object v2, v0, LI3/d0;->g:LI3/e0;

    .line 1013
    .line 1014
    iget-object v2, v2, LI3/e0;->a:LR3/v$b;

    .line 1015
    .line 1016
    invoke-virtual {v2, v11}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 1017
    .line 1018
    .line 1019
    move-result v2

    .line 1020
    if-eqz v2, :cond_34

    .line 1021
    .line 1022
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 1023
    .line 1024
    iget-object v4, v0, LI3/d0;->g:LI3/e0;

    .line 1025
    .line 1026
    invoke-virtual {v2, v8, v4}, Landroidx/media3/exoplayer/g;->i(Lz3/M;LI3/e0;)LI3/e0;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v2

    .line 1030
    iput-object v2, v0, LI3/d0;->g:LI3/e0;

    .line 1031
    .line 1032
    invoke-virtual {v0}, LI3/d0;->k()V

    .line 1033
    .line 1034
    .line 1035
    :cond_34
    iget-object v0, v0, LI3/d0;->m:LI3/d0;

    .line 1036
    .line 1037
    goto :goto_2a

    .line 1038
    :cond_35
    iget-boolean v6, v10, Landroidx/media3/exoplayer/d$f;->d:Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 1039
    .line 1040
    :try_start_8
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 1041
    .line 1042
    iget-object v2, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 1043
    .line 1044
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->k:LI3/d0;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 1045
    .line 1046
    if-eq v2, v0, :cond_36

    .line 1047
    .line 1048
    move v5, v3

    .line 1049
    :goto_2b
    move-object v2, v11

    .line 1050
    move-wide v3, v12

    .line 1051
    goto :goto_2c

    .line 1052
    :cond_36
    const/4 v5, 0x0

    .line 1053
    goto :goto_2b

    .line 1054
    :goto_2c
    :try_start_9
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/d;->X(LR3/v$b;JZZ)J

    .line 1055
    .line 1056
    .line 1057
    move-result-wide v12
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 1058
    goto :goto_2d

    .line 1059
    :catchall_5
    move-exception v0

    .line 1060
    move-wide v12, v3

    .line 1061
    goto :goto_28

    .line 1062
    :catchall_6
    move-exception v0

    .line 1063
    goto :goto_27

    .line 1064
    :goto_2d
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1065
    .line 1066
    iget-object v4, v0, LI3/s0;->a:Lz3/M;

    .line 1067
    .line 1068
    iget-object v5, v0, LI3/s0;->b:LR3/v$b;

    .line 1069
    .line 1070
    iget-boolean v0, v10, Landroidx/media3/exoplayer/d$f;->f:Z

    .line 1071
    .line 1072
    if-eqz v0, :cond_37

    .line 1073
    .line 1074
    move-wide v6, v12

    .line 1075
    goto :goto_2e

    .line 1076
    :cond_37
    move-wide/from16 v6, v17

    .line 1077
    .line 1078
    :goto_2e
    const/4 v8, 0x0

    .line 1079
    move-object v3, v2

    .line 1080
    move-object/from16 v2, p1

    .line 1081
    .line 1082
    invoke-virtual/range {v1 .. v8}, Landroidx/media3/exoplayer/d;->C0(Lz3/M;LR3/v$b;Lz3/M;LR3/v$b;JZ)V

    .line 1083
    .line 1084
    .line 1085
    move-object v11, v2

    .line 1086
    move-object v2, v3

    .line 1087
    iget-boolean v0, v10, Landroidx/media3/exoplayer/d$f;->g:Z

    .line 1088
    .line 1089
    if-nez v0, :cond_38

    .line 1090
    .line 1091
    iget-wide v3, v10, Landroidx/media3/exoplayer/d$f;->c:J

    .line 1092
    .line 1093
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1094
    .line 1095
    iget-wide v5, v0, LI3/s0;->c:J

    .line 1096
    .line 1097
    cmp-long v0, v3, v5

    .line 1098
    .line 1099
    if-eqz v0, :cond_3a

    .line 1100
    .line 1101
    :cond_38
    iget-wide v5, v10, Landroidx/media3/exoplayer/d$f;->c:J

    .line 1102
    .line 1103
    iget-boolean v9, v10, Landroidx/media3/exoplayer/d$f;->h:Z

    .line 1104
    .line 1105
    if-eqz v9, :cond_39

    .line 1106
    .line 1107
    move-wide v7, v12

    .line 1108
    goto :goto_2f

    .line 1109
    :cond_39
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1110
    .line 1111
    iget-wide v3, v0, LI3/s0;->d:J

    .line 1112
    .line 1113
    move-wide v7, v3

    .line 1114
    :goto_2f
    iget v10, v10, Landroidx/media3/exoplayer/d$f;->i:I

    .line 1115
    .line 1116
    move-wide v3, v12

    .line 1117
    invoke-virtual/range {v1 .. v10}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v0

    .line 1121
    iput-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1122
    .line 1123
    :cond_3a
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d;->P()V

    .line 1124
    .line 1125
    .line 1126
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1127
    .line 1128
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 1129
    .line 1130
    invoke-virtual {v1, v11, v0}, Landroidx/media3/exoplayer/d;->R(Lz3/M;Lz3/M;)V

    .line 1131
    .line 1132
    .line 1133
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1134
    .line 1135
    invoke-virtual {v0, v11}, LI3/s0;->j(Lz3/M;)LI3/s0;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v0

    .line 1139
    iput-object v0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1140
    .line 1141
    invoke-virtual {v11}, Lz3/M;->p()Z

    .line 1142
    .line 1143
    .line 1144
    move-result v0

    .line 1145
    if-nez v0, :cond_3b

    .line 1146
    .line 1147
    iput-object v14, v1, Landroidx/media3/exoplayer/d;->y0:Landroidx/media3/exoplayer/d$g;

    .line 1148
    .line 1149
    :cond_3b
    const/4 v4, 0x0

    .line 1150
    invoke-virtual {v1, v4}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 1151
    .line 1152
    .line 1153
    iget-object v0, v1, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 1154
    .line 1155
    const/4 v11, 0x2

    .line 1156
    invoke-interface {v0, v11}, LC3/t;->sendEmptyMessage(I)Z

    .line 1157
    .line 1158
    .line 1159
    return-void

    .line 1160
    :goto_30
    iget-object v3, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1161
    .line 1162
    iget-object v4, v3, LI3/s0;->a:Lz3/M;

    .line 1163
    .line 1164
    iget-object v5, v3, LI3/s0;->b:LR3/v$b;

    .line 1165
    .line 1166
    iget-boolean v3, v10, Landroidx/media3/exoplayer/d$f;->f:Z

    .line 1167
    .line 1168
    if-eqz v3, :cond_3c

    .line 1169
    .line 1170
    move-wide v6, v12

    .line 1171
    goto :goto_31

    .line 1172
    :cond_3c
    move-wide/from16 v6, v17

    .line 1173
    .line 1174
    :goto_31
    const/4 v8, 0x0

    .line 1175
    move-object v3, v2

    .line 1176
    move-object v2, v11

    .line 1177
    invoke-virtual/range {v1 .. v8}, Landroidx/media3/exoplayer/d;->C0(Lz3/M;LR3/v$b;Lz3/M;LR3/v$b;JZ)V

    .line 1178
    .line 1179
    .line 1180
    move-object v2, v3

    .line 1181
    iget-boolean v3, v10, Landroidx/media3/exoplayer/d$f;->g:Z

    .line 1182
    .line 1183
    if-nez v3, :cond_3d

    .line 1184
    .line 1185
    iget-wide v3, v10, Landroidx/media3/exoplayer/d$f;->c:J

    .line 1186
    .line 1187
    iget-object v5, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1188
    .line 1189
    iget-wide v5, v5, LI3/s0;->c:J

    .line 1190
    .line 1191
    cmp-long v3, v3, v5

    .line 1192
    .line 1193
    if-eqz v3, :cond_3f

    .line 1194
    .line 1195
    :cond_3d
    iget-wide v5, v10, Landroidx/media3/exoplayer/d$f;->c:J

    .line 1196
    .line 1197
    iget-boolean v9, v10, Landroidx/media3/exoplayer/d$f;->h:Z

    .line 1198
    .line 1199
    if-eqz v9, :cond_3e

    .line 1200
    .line 1201
    move-wide v7, v12

    .line 1202
    goto :goto_32

    .line 1203
    :cond_3e
    iget-object v3, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1204
    .line 1205
    iget-wide v3, v3, LI3/s0;->d:J

    .line 1206
    .line 1207
    move-wide v7, v3

    .line 1208
    :goto_32
    iget v10, v10, Landroidx/media3/exoplayer/d$f;->i:I

    .line 1209
    .line 1210
    move-wide v3, v12

    .line 1211
    invoke-virtual/range {v1 .. v10}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v2

    .line 1215
    iput-object v2, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1216
    .line 1217
    :cond_3f
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d;->P()V

    .line 1218
    .line 1219
    .line 1220
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1221
    .line 1222
    iget-object v2, v2, LI3/s0;->a:Lz3/M;

    .line 1223
    .line 1224
    invoke-virtual {v1, v11, v2}, Landroidx/media3/exoplayer/d;->R(Lz3/M;Lz3/M;)V

    .line 1225
    .line 1226
    .line 1227
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1228
    .line 1229
    invoke-virtual {v2, v11}, LI3/s0;->j(Lz3/M;)LI3/s0;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v2

    .line 1233
    iput-object v2, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1234
    .line 1235
    invoke-virtual {v11}, Lz3/M;->p()Z

    .line 1236
    .line 1237
    .line 1238
    move-result v2

    .line 1239
    if-nez v2, :cond_40

    .line 1240
    .line 1241
    iput-object v14, v1, Landroidx/media3/exoplayer/d;->y0:Landroidx/media3/exoplayer/d$g;

    .line 1242
    .line 1243
    :cond_40
    const/4 v4, 0x0

    .line 1244
    invoke-virtual {v1, v4}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 1245
    .line 1246
    .line 1247
    iget-object v1, v1, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 1248
    .line 1249
    const/4 v11, 0x2

    .line 1250
    invoke-interface {v1, v11}, LC3/t;->sendEmptyMessage(I)Z

    .line 1251
    .line 1252
    .line 1253
    throw v0
.end method

.method public final v0()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, LI3/h;->f:Z

    .line 5
    .line 6
    iget-object v0, v0, LI3/h;->a:LI3/B0;

    .line 7
    .line 8
    iget-boolean v2, v0, LI3/B0;->b:Z

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LI3/B0;->getPositionUs()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {v0, v2, v3}, LI3/B0;->a(J)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, v0, LI3/B0;->b:Z

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 22
    .line 23
    array-length v0, p0

    .line 24
    :goto_0
    if-ge v1, v0, :cond_3

    .line 25
    .line 26
    aget-object v2, p0, v1

    .line 27
    .line 28
    iget-object v3, v2, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 29
    .line 30
    invoke-static {v3}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    const/4 v5, 0x2

    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->getState()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-ne v4, v5, :cond_1

    .line 42
    .line 43
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->stop()V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v2, v2, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 47
    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    invoke-interface {v2}, Landroidx/media3/exoplayer/j;->getState()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    invoke-interface {v2}, Landroidx/media3/exoplayer/j;->getState()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-ne v3, v5, :cond_2

    .line 61
    .line 62
    invoke-interface {v2}, Landroidx/media3/exoplayer/j;->stop()V

    .line 63
    .line 64
    .line 65
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    return-void
.end method

.method public final w(LR3/u;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v4, v1, LI3/d0;->a:Ljava/lang/Object;

    .line 10
    .line 11
    if-ne v4, p1, :cond_0

    .line 12
    .line 13
    move v4, v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v4, v2

    .line 16
    :goto_0
    iget-object v5, p0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 17
    .line 18
    if-eqz v4, :cond_3

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    iget-boolean p1, v1, LI3/d0;->e:Z

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v5}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget p1, p1, Lz3/E;->a:F

    .line 32
    .line 33
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 34
    .line 35
    iget-object v4, v2, LI3/s0;->a:Lz3/M;

    .line 36
    .line 37
    iget-boolean v2, v2, LI3/s0;->l:Z

    .line 38
    .line 39
    invoke-virtual {v1, p1, v4, v2}, LI3/d0;->f(FLz3/M;Z)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object p1, v1, LI3/d0;->g:LI3/e0;

    .line 43
    .line 44
    iget-object v2, v1, LI3/d0;->n:LR3/T;

    .line 45
    .line 46
    iget-object v4, v1, LI3/d0;->o:LU3/w;

    .line 47
    .line 48
    iget-object p1, p1, LI3/e0;->a:LR3/v$b;

    .line 49
    .line 50
    invoke-virtual {p0, p1, v2, v4}, Landroidx/media3/exoplayer/d;->x0(LR3/v$b;LR3/T;LU3/w;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 54
    .line 55
    if-ne v1, p1, :cond_2

    .line 56
    .line 57
    iget-object p1, v1, LI3/d0;->g:LI3/e0;

    .line 58
    .line 59
    iget-wide v4, p1, LI3/e0;->b:J

    .line 60
    .line 61
    invoke-virtual {p0, v4, v5, v3}, Landroidx/media3/exoplayer/d;->Q(JZ)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 65
    .line 66
    array-length p1, p1

    .line 67
    new-array p1, p1, [Z

    .line 68
    .line 69
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 70
    .line 71
    invoke-virtual {v0}, LI3/d0;->e()J

    .line 72
    .line 73
    .line 74
    move-result-wide v4

    .line 75
    invoke-virtual {p0, p1, v4, v5}, Landroidx/media3/exoplayer/d;->l([ZJ)V

    .line 76
    .line 77
    .line 78
    iput-boolean v3, v1, LI3/d0;->h:Z

    .line 79
    .line 80
    iget-object p1, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 81
    .line 82
    iget-object v3, p1, LI3/s0;->b:LR3/v$b;

    .line 83
    .line 84
    iget-object v0, v1, LI3/d0;->g:LI3/e0;

    .line 85
    .line 86
    const/4 v11, 0x5

    .line 87
    iget-wide v6, p1, LI3/s0;->c:J

    .line 88
    .line 89
    iget-wide v4, v0, LI3/e0;->b:J

    .line 90
    .line 91
    const/4 v10, 0x0

    .line 92
    move-wide v8, v4

    .line 93
    move-object v2, p0

    .line 94
    invoke-virtual/range {v2 .. v11}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    move-object v1, v2

    .line 99
    iput-object p0, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_2
    move-object v1, p0

    .line 103
    :goto_1
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d;->C()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_3
    move-object v1, p0

    .line 108
    :goto_2
    iget-object p0, v0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    if-ge v2, p0, :cond_5

    .line 115
    .line 116
    iget-object p0, v0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 117
    .line 118
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    check-cast p0, LI3/d0;

    .line 123
    .line 124
    iget-object v4, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 125
    .line 126
    if-ne v4, p1, :cond_4

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_5
    const/4 p0, 0x0

    .line 133
    :goto_3
    if-eqz p0, :cond_6

    .line 134
    .line 135
    iget-boolean v2, p0, LI3/d0;->e:Z

    .line 136
    .line 137
    xor-int/2addr v2, v3

    .line 138
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v5}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    iget v2, v2, Lz3/E;->a:F

    .line 146
    .line 147
    iget-object v3, v1, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 148
    .line 149
    iget-object v4, v3, LI3/s0;->a:Lz3/M;

    .line 150
    .line 151
    iget-boolean v3, v3, LI3/s0;->l:Z

    .line 152
    .line 153
    invoke-virtual {p0, v2, v4, v3}, LI3/d0;->f(FLz3/M;Z)V

    .line 154
    .line 155
    .line 156
    iget-object p0, v0, Landroidx/media3/exoplayer/g;->n:LI3/d0;

    .line 157
    .line 158
    if-eqz p0, :cond_6

    .line 159
    .line 160
    iget-object p0, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 161
    .line 162
    if-ne p0, p1, :cond_6

    .line 163
    .line 164
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d;->D()V

    .line 165
    .line 166
    .line 167
    :cond_6
    return-void
.end method

.method public final w0()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 4
    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/d;->r0:Z

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, v0, LI3/d0;->a:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {v1}, LR3/K;->isLoading()Z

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
    const/4 v1, 0x0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 23
    :goto_1
    iget-object v2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 24
    .line 25
    iget-boolean v3, v2, LI3/s0;->g:Z

    .line 26
    .line 27
    if-eq v1, v3, :cond_2

    .line 28
    .line 29
    invoke-virtual {v2, v1}, LI3/s0;->b(Z)LI3/s0;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iput-object v2, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 34
    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object p0, v0, LI3/d0;->a:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-interface {p0}, LR3/u;->h()V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void
.end method

.method public final x(Lz3/E;FZZ)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget-object p3, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 6
    .line 7
    const/4 p4, 0x1

    .line 8
    invoke-virtual {p3, p4}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p3, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 12
    .line 13
    invoke-virtual {p3, p1}, LI3/s0;->g(Lz3/E;)LI3/s0;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    iput-object p3, p0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 18
    .line 19
    :cond_1
    iget p3, p1, Lz3/E;->a:F

    .line 20
    .line 21
    iget-object p4, p0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 22
    .line 23
    iget-object p4, p4, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 24
    .line 25
    :goto_0
    const/4 v0, 0x0

    .line 26
    if-eqz p4, :cond_4

    .line 27
    .line 28
    iget-object v1, p4, LI3/d0;->o:LU3/w;

    .line 29
    .line 30
    iget-object v1, v1, LU3/w;->c:[LU3/q;

    .line 31
    .line 32
    array-length v2, v1

    .line 33
    :goto_1
    if-ge v0, v2, :cond_3

    .line 34
    .line 35
    aget-object v3, v1, v0

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {v3, p3}, LU3/q;->onPlaybackSpeed(F)V

    .line 40
    .line 41
    .line 42
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    iget-object p4, p4, LI3/d0;->m:LI3/d0;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 49
    .line 50
    array-length p3, p0

    .line 51
    :goto_2
    if-ge v0, p3, :cond_6

    .line 52
    .line 53
    aget-object p4, p0, v0

    .line 54
    .line 55
    iget-object v1, p4, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 56
    .line 57
    iget v2, p1, Lz3/E;->a:F

    .line 58
    .line 59
    invoke-interface {v1, p2, v2}, Landroidx/media3/exoplayer/j;->l(FF)V

    .line 60
    .line 61
    .line 62
    iget-object p4, p4, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 63
    .line 64
    if-eqz p4, :cond_5

    .line 65
    .line 66
    invoke-interface {p4, p2, v2}, Landroidx/media3/exoplayer/j;->l(FF)V

    .line 67
    .line 68
    .line 69
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_6
    return-void
.end method

.method public final x0(LR3/v$b;LR3/T;LU3/w;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 4
    .line 5
    iget-object v2, v1, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 11
    .line 12
    if-ne v2, v1, :cond_0

    .line 13
    .line 14
    iget-wide v3, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 15
    .line 16
    iget-wide v5, v2, LI3/d0;->p:J

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :goto_0
    move-wide v9, v3

    .line 20
    goto :goto_2

    .line 21
    :cond_0
    iget-wide v3, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 22
    .line 23
    iget-wide v5, v2, LI3/d0;->p:J

    .line 24
    .line 25
    sub-long/2addr v3, v5

    .line 26
    iget-object v1, v2, LI3/d0;->g:LI3/e0;

    .line 27
    .line 28
    iget-wide v5, v1, LI3/e0;->b:J

    .line 29
    .line 30
    :goto_1
    sub-long/2addr v3, v5

    .line 31
    goto :goto_0

    .line 32
    :goto_2
    invoke-virtual {v2}, LI3/d0;->d()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    invoke-virtual {v0, v3, v4}, Landroidx/media3/exoplayer/d;->p(J)J

    .line 37
    .line 38
    .line 39
    move-result-wide v11

    .line 40
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 41
    .line 42
    iget-object v1, v1, LI3/s0;->a:Lz3/M;

    .line 43
    .line 44
    iget-object v2, v2, LI3/d0;->g:LI3/e0;

    .line 45
    .line 46
    iget-object v2, v2, LI3/e0;->a:LR3/v$b;

    .line 47
    .line 48
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/d;->s0(Lz3/M;LR3/v$b;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->W:LI3/g;

    .line 55
    .line 56
    iget-wide v1, v1, LI3/g;->h:J

    .line 57
    .line 58
    :goto_3
    move-wide v15, v1

    .line 59
    goto :goto_4

    .line 60
    :cond_1
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    goto :goto_3

    .line 66
    :goto_4
    new-instance v5, Landroidx/media3/exoplayer/e$a;

    .line 67
    .line 68
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 69
    .line 70
    iget-object v7, v1, LI3/s0;->a:Lz3/M;

    .line 71
    .line 72
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 73
    .line 74
    invoke-virtual {v1}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iget v13, v1, Lz3/E;->a:F

    .line 79
    .line 80
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 81
    .line 82
    iget-boolean v1, v1, LI3/s0;->l:Z

    .line 83
    .line 84
    iget-boolean v14, v0, Landroidx/media3/exoplayer/d;->p0:Z

    .line 85
    .line 86
    iget-object v6, v0, Landroidx/media3/exoplayer/d;->Y:LJ3/R0;

    .line 87
    .line 88
    move-object/from16 v8, p1

    .line 89
    .line 90
    invoke-direct/range {v5 .. v16}, Landroidx/media3/exoplayer/e$a;-><init>(LJ3/R0;Lz3/M;LR3/v$b;JJFZJ)V

    .line 91
    .line 92
    .line 93
    move-object/from16 v1, p3

    .line 94
    .line 95
    iget-object v1, v1, LU3/w;->c:[LU3/q;

    .line 96
    .line 97
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 98
    .line 99
    invoke-interface {v0, v5, v1}, Landroidx/media3/exoplayer/e;->h(Landroidx/media3/exoplayer/e$a;[LU3/q;)V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public final y(LR3/v$b;JJJZI)LI3/s0;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v4, p4

    .line 6
    .line 7
    move/from16 v2, p9

    .line 8
    .line 9
    iget-boolean v3, v0, Landroidx/media3/exoplayer/d;->C0:Z

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    if-nez v3, :cond_1

    .line 13
    .line 14
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 15
    .line 16
    iget-wide v8, v3, LI3/s0;->s:J

    .line 17
    .line 18
    cmp-long v3, p2, v8

    .line 19
    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 23
    .line 24
    iget-object v3, v3, LI3/s0;->b:LR3/v$b;

    .line 25
    .line 26
    invoke-virtual {v1, v3}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v3, v6

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    const/4 v3, 0x1

    .line 36
    :goto_1
    iput-boolean v3, v0, Landroidx/media3/exoplayer/d;->C0:Z

    .line 37
    .line 38
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->P()V

    .line 39
    .line 40
    .line 41
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 42
    .line 43
    iget-object v8, v3, LI3/s0;->h:LR3/T;

    .line 44
    .line 45
    iget-object v9, v3, LI3/s0;->i:LU3/w;

    .line 46
    .line 47
    iget-object v10, v3, LI3/s0;->j:Ljava/util/List;

    .line 48
    .line 49
    iget-object v11, v0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 50
    .line 51
    iget-boolean v11, v11, Landroidx/media3/exoplayer/h;->k:Z

    .line 52
    .line 53
    if-eqz v11, :cond_11

    .line 54
    .line 55
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 56
    .line 57
    iget-object v3, v3, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 58
    .line 59
    if-nez v3, :cond_2

    .line 60
    .line 61
    sget-object v8, LR3/T;->d:LR3/T;

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    iget-object v8, v3, LI3/d0;->n:LR3/T;

    .line 65
    .line 66
    :goto_2
    if-nez v3, :cond_3

    .line 67
    .line 68
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->e:LU3/w;

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    iget-object v9, v3, LI3/d0;->o:LU3/w;

    .line 72
    .line 73
    :goto_3
    iget-object v10, v9, LU3/w;->c:[LU3/q;

    .line 74
    .line 75
    new-instance v11, LUf/E$a;

    .line 76
    .line 77
    invoke-direct {v11}, LUf/E$a;-><init>()V

    .line 78
    .line 79
    .line 80
    array-length v12, v10

    .line 81
    move v13, v6

    .line 82
    move v14, v13

    .line 83
    :goto_4
    if-ge v13, v12, :cond_6

    .line 84
    .line 85
    aget-object v15, v10, v13

    .line 86
    .line 87
    if-eqz v15, :cond_5

    .line 88
    .line 89
    invoke-interface {v15, v6}, LU3/u;->getFormat(I)Lz3/r;

    .line 90
    .line 91
    .line 92
    move-result-object v15

    .line 93
    iget-object v15, v15, Lz3/r;->l:Lz3/z;

    .line 94
    .line 95
    if-nez v15, :cond_4

    .line 96
    .line 97
    new-instance v15, Lz3/z;

    .line 98
    .line 99
    const/16 v16, 0x1

    .line 100
    .line 101
    new-array v7, v6, [Lz3/z$a;

    .line 102
    .line 103
    invoke-direct {v15, v7}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v11, v15}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_4
    const/16 v16, 0x1

    .line 111
    .line 112
    invoke-virtual {v11, v15}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    move/from16 v14, v16

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :cond_5
    const/16 v16, 0x1

    .line 119
    .line 120
    :goto_5
    add-int/lit8 v13, v13, 0x1

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_6
    const/16 v16, 0x1

    .line 124
    .line 125
    if-eqz v14, :cond_7

    .line 126
    .line 127
    invoke-virtual {v11}, LUf/E$a;->g()LUf/l0;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    :goto_6
    move-object v10, v7

    .line 132
    goto :goto_7

    .line 133
    :cond_7
    sget-object v7, LUf/E;->b:LUf/E$b;

    .line 134
    .line 135
    sget-object v7, LUf/l0;->e:LUf/l0;

    .line 136
    .line 137
    goto :goto_6

    .line 138
    :goto_7
    if-eqz v3, :cond_8

    .line 139
    .line 140
    iget-object v7, v3, LI3/d0;->g:LI3/e0;

    .line 141
    .line 142
    iget-wide v11, v7, LI3/e0;->d:J

    .line 143
    .line 144
    cmp-long v11, v11, v4

    .line 145
    .line 146
    if-eqz v11, :cond_8

    .line 147
    .line 148
    invoke-virtual {v7, v4, v5}, LI3/e0;->a(J)LI3/e0;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    iput-object v7, v3, LI3/d0;->g:LI3/e0;

    .line 153
    .line 154
    :cond_8
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 155
    .line 156
    iget-object v7, v3, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 157
    .line 158
    iget-object v3, v3, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 159
    .line 160
    if-eq v7, v3, :cond_9

    .line 161
    .line 162
    goto :goto_c

    .line 163
    :cond_9
    if-eqz v7, :cond_10

    .line 164
    .line 165
    iget-object v3, v7, LI3/d0;->o:LU3/w;

    .line 166
    .line 167
    move v7, v6

    .line 168
    move v11, v7

    .line 169
    :goto_8
    iget-object v12, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 170
    .line 171
    array-length v13, v12

    .line 172
    if-ge v7, v13, :cond_d

    .line 173
    .line 174
    invoke-virtual {v3, v7}, LU3/w;->b(I)Z

    .line 175
    .line 176
    .line 177
    move-result v13

    .line 178
    if-eqz v13, :cond_b

    .line 179
    .line 180
    aget-object v12, v12, v7

    .line 181
    .line 182
    iget-object v12, v12, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 183
    .line 184
    invoke-interface {v12}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    move/from16 v13, v16

    .line 189
    .line 190
    if-eq v12, v13, :cond_a

    .line 191
    .line 192
    move v13, v6

    .line 193
    goto :goto_a

    .line 194
    :cond_a
    iget-object v12, v3, LU3/w;->b:[LI3/w0;

    .line 195
    .line 196
    aget-object v12, v12, v7

    .line 197
    .line 198
    iget v12, v12, LI3/w0;->a:I

    .line 199
    .line 200
    if-eqz v12, :cond_c

    .line 201
    .line 202
    move v11, v13

    .line 203
    goto :goto_9

    .line 204
    :cond_b
    move/from16 v13, v16

    .line 205
    .line 206
    :cond_c
    :goto_9
    add-int/2addr v7, v13

    .line 207
    move/from16 v16, v13

    .line 208
    .line 209
    goto :goto_8

    .line 210
    :cond_d
    const/4 v13, 0x1

    .line 211
    :goto_a
    if-eqz v11, :cond_e

    .line 212
    .line 213
    if-eqz v13, :cond_e

    .line 214
    .line 215
    const/4 v13, 0x1

    .line 216
    goto :goto_b

    .line 217
    :cond_e
    move v13, v6

    .line 218
    :goto_b
    iget-boolean v3, v0, Landroidx/media3/exoplayer/d;->w0:Z

    .line 219
    .line 220
    if-ne v13, v3, :cond_f

    .line 221
    .line 222
    goto :goto_c

    .line 223
    :cond_f
    iput-boolean v13, v0, Landroidx/media3/exoplayer/d;->w0:Z

    .line 224
    .line 225
    if-nez v13, :cond_10

    .line 226
    .line 227
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 228
    .line 229
    iget-boolean v3, v3, LI3/s0;->p:Z

    .line 230
    .line 231
    if-eqz v3, :cond_10

    .line 232
    .line 233
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 234
    .line 235
    const/4 v7, 0x2

    .line 236
    invoke-interface {v3, v7}, LC3/t;->sendEmptyMessage(I)Z

    .line 237
    .line 238
    .line 239
    :cond_10
    :goto_c
    move-object v11, v9

    .line 240
    move-object v12, v10

    .line 241
    move-object v10, v8

    .line 242
    goto :goto_d

    .line 243
    :cond_11
    iget-object v3, v3, LI3/s0;->b:LR3/v$b;

    .line 244
    .line 245
    invoke-virtual {v1, v3}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    if-nez v3, :cond_10

    .line 250
    .line 251
    sget-object v8, LR3/T;->d:LR3/T;

    .line 252
    .line 253
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->e:LU3/w;

    .line 254
    .line 255
    sget-object v10, LUf/l0;->e:LUf/l0;

    .line 256
    .line 257
    goto :goto_c

    .line 258
    :goto_d
    if-eqz p8, :cond_14

    .line 259
    .line 260
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 261
    .line 262
    iget-boolean v7, v3, Landroidx/media3/exoplayer/d$e;->d:Z

    .line 263
    .line 264
    if-eqz v7, :cond_13

    .line 265
    .line 266
    iget v7, v3, Landroidx/media3/exoplayer/d$e;->e:I

    .line 267
    .line 268
    const/4 v8, 0x5

    .line 269
    if-eq v7, v8, :cond_13

    .line 270
    .line 271
    if-ne v2, v8, :cond_12

    .line 272
    .line 273
    const/4 v6, 0x1

    .line 274
    :cond_12
    invoke-static {v6}, LF3/m;->n(Z)V

    .line 275
    .line 276
    .line 277
    goto :goto_e

    .line 278
    :cond_13
    const/4 v13, 0x1

    .line 279
    iput-boolean v13, v3, Landroidx/media3/exoplayer/d$e;->a:Z

    .line 280
    .line 281
    iput-boolean v13, v3, Landroidx/media3/exoplayer/d$e;->d:Z

    .line 282
    .line 283
    iput v2, v3, Landroidx/media3/exoplayer/d$e;->e:I

    .line 284
    .line 285
    :cond_14
    :goto_e
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 286
    .line 287
    iget-wide v6, v2, LI3/s0;->q:J

    .line 288
    .line 289
    invoke-virtual {v0, v6, v7}, Landroidx/media3/exoplayer/d;->p(J)J

    .line 290
    .line 291
    .line 292
    move-result-wide v8

    .line 293
    move-wide/from16 v6, p6

    .line 294
    .line 295
    move-object v0, v2

    .line 296
    move-wide/from16 v2, p2

    .line 297
    .line 298
    invoke-virtual/range {v0 .. v12}, LI3/s0;->d(LR3/v$b;JJJJLR3/T;LU3/w;Ljava/util/List;)LI3/s0;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    return-object v0
.end method

.method public final y0(IILjava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->l0:Landroidx/media3/exoplayer/d$e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v2, v0, Landroidx/media3/exoplayer/h;->b:Ljava/util/ArrayList;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-ltz p1, :cond_0

    .line 16
    .line 17
    if-gt p1, p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-gt p2, v4, :cond_0

    .line 24
    .line 25
    move v4, v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v4, v3

    .line 28
    :goto_0
    invoke-static {v4}, LF3/m;->n(Z)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    sub-int v5, p2, p1

    .line 36
    .line 37
    if-ne v4, v5, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v1, v3

    .line 41
    :goto_1
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 42
    .line 43
    .line 44
    move v1, p1

    .line 45
    :goto_2
    if-ge v1, p2, :cond_2

    .line 46
    .line 47
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Landroidx/media3/exoplayer/h$c;

    .line 52
    .line 53
    iget-object v4, v4, Landroidx/media3/exoplayer/h$c;->a:LR3/s;

    .line 54
    .line 55
    sub-int v5, v1, p1

    .line 56
    .line 57
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Lz3/w;

    .line 62
    .line 63
    invoke-virtual {v4, v5}, LR3/s;->i(Lz3/w;)V

    .line 64
    .line 65
    .line 66
    add-int/lit8 v1, v1, 0x1

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    invoke-virtual {v0}, Landroidx/media3/exoplayer/h;->b()Lz3/M;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0, p1, v3}, Landroidx/media3/exoplayer/d;->v(Lz3/M;Z)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final z0()V
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 4
    .line 5
    iget-object v1, v1, LI3/s0;->a:Lz3/M;

    .line 6
    .line 7
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_58

    .line 12
    .line 13
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 14
    .line 15
    iget-boolean v1, v1, Landroidx/media3/exoplayer/h;->k:Z

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto/16 :goto_32

    .line 20
    .line 21
    :cond_0
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 22
    .line 23
    iget-wide v2, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 24
    .line 25
    invoke-virtual {v1, v2, v3}, Landroidx/media3/exoplayer/g;->n(J)V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 29
    .line 30
    iget-object v2, v1, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 31
    .line 32
    const/4 v10, 0x0

    .line 33
    const/4 v11, 0x1

    .line 34
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    iget-object v3, v2, LI3/d0;->g:LI3/e0;

    .line 42
    .line 43
    iget-boolean v3, v3, LI3/e0;->k:Z

    .line 44
    .line 45
    if-nez v3, :cond_d

    .line 46
    .line 47
    invoke-virtual {v2}, LI3/d0;->g()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_d

    .line 52
    .line 53
    iget-object v2, v1, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 54
    .line 55
    iget-object v2, v2, LI3/d0;->g:LI3/e0;

    .line 56
    .line 57
    iget-wide v2, v2, LI3/e0;->f:J

    .line 58
    .line 59
    cmp-long v2, v2, v8

    .line 60
    .line 61
    if-eqz v2, :cond_d

    .line 62
    .line 63
    iget v1, v1, Landroidx/media3/exoplayer/g;->o:I

    .line 64
    .line 65
    const/16 v2, 0x64

    .line 66
    .line 67
    if-ge v1, v2, :cond_d

    .line 68
    .line 69
    :cond_1
    iget-object v12, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 70
    .line 71
    iget-wide v1, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 72
    .line 73
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 74
    .line 75
    iget-object v4, v12, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 76
    .line 77
    if-nez v4, :cond_2

    .line 78
    .line 79
    iget-object v13, v3, LI3/s0;->a:Lz3/M;

    .line 80
    .line 81
    iget-object v14, v3, LI3/s0;->b:LR3/v$b;

    .line 82
    .line 83
    iget-wide v1, v3, LI3/s0;->c:J

    .line 84
    .line 85
    iget-wide v3, v3, LI3/s0;->s:J

    .line 86
    .line 87
    const-wide v19, -0x7fffffffffffffffL    # -4.9E-324

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    move-wide v15, v1

    .line 93
    move-wide/from16 v17, v3

    .line 94
    .line 95
    invoke-virtual/range {v12 .. v20}, Landroidx/media3/exoplayer/g;->e(Lz3/M;LR3/v$b;JJJ)LI3/e0;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    goto :goto_0

    .line 100
    :cond_2
    iget-object v3, v3, LI3/s0;->a:Lz3/M;

    .line 101
    .line 102
    invoke-virtual {v12, v3, v4, v1, v2}, Landroidx/media3/exoplayer/g;->d(Lz3/M;LI3/d0;J)LI3/e0;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    :goto_0
    if-eqz v1, :cond_d

    .line 107
    .line 108
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 109
    .line 110
    iget-object v3, v2, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 111
    .line 112
    if-nez v3, :cond_3

    .line 113
    .line 114
    const-wide v3, 0xe8d4a51000L

    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    :goto_1
    move-wide v14, v3

    .line 120
    goto :goto_2

    .line 121
    :cond_3
    iget-wide v4, v3, LI3/d0;->p:J

    .line 122
    .line 123
    iget-object v3, v3, LI3/d0;->g:LI3/e0;

    .line 124
    .line 125
    iget-wide v6, v3, LI3/e0;->f:J

    .line 126
    .line 127
    add-long/2addr v4, v6

    .line 128
    iget-wide v6, v1, LI3/e0;->b:J

    .line 129
    .line 130
    sub-long v3, v4, v6

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :goto_2
    const/4 v3, 0x0

    .line 134
    :goto_3
    iget-object v4, v2, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-ge v3, v4, :cond_6

    .line 141
    .line 142
    iget-object v4, v2, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    check-cast v4, LI3/d0;

    .line 149
    .line 150
    iget-object v4, v4, LI3/d0;->g:LI3/e0;

    .line 151
    .line 152
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    iget-wide v12, v4, LI3/e0;->f:J

    .line 158
    .line 159
    cmp-long v5, v12, v5

    .line 160
    .line 161
    if-eqz v5, :cond_4

    .line 162
    .line 163
    iget-wide v5, v1, LI3/e0;->f:J

    .line 164
    .line 165
    cmp-long v5, v12, v5

    .line 166
    .line 167
    if-nez v5, :cond_5

    .line 168
    .line 169
    :cond_4
    iget-wide v5, v4, LI3/e0;->b:J

    .line 170
    .line 171
    iget-wide v12, v1, LI3/e0;->b:J

    .line 172
    .line 173
    cmp-long v5, v5, v12

    .line 174
    .line 175
    if-nez v5, :cond_5

    .line 176
    .line 177
    iget-object v4, v4, LI3/e0;->a:LR3/v$b;

    .line 178
    .line 179
    iget-object v5, v1, LI3/e0;->a:LR3/v$b;

    .line 180
    .line 181
    invoke-virtual {v4, v5}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    if-eqz v4, :cond_5

    .line 186
    .line 187
    iget-object v4, v2, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    check-cast v3, LI3/d0;

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_6
    const/4 v3, 0x0

    .line 200
    :goto_4
    if-nez v3, :cond_7

    .line 201
    .line 202
    iget-object v3, v2, Landroidx/media3/exoplayer/g;->e:LI3/W;

    .line 203
    .line 204
    new-instance v12, LI3/d0;

    .line 205
    .line 206
    iget-object v3, v3, LI3/W;->b:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast v3, Landroidx/media3/exoplayer/d;

    .line 209
    .line 210
    iget-object v4, v3, Landroidx/media3/exoplayer/d;->f:Landroidx/media3/exoplayer/e;

    .line 211
    .line 212
    iget-object v5, v3, Landroidx/media3/exoplayer/d;->Y:LJ3/R0;

    .line 213
    .line 214
    invoke-interface {v4, v5}, Landroidx/media3/exoplayer/e;->f(LJ3/R0;)Landroidx/media3/exoplayer/b$a;

    .line 215
    .line 216
    .line 217
    move-result-object v17

    .line 218
    iget-object v4, v3, Landroidx/media3/exoplayer/d;->F0:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 219
    .line 220
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    iget-object v4, v3, Landroidx/media3/exoplayer/d;->e:LU3/w;

    .line 224
    .line 225
    iget-object v13, v3, Landroidx/media3/exoplayer/d;->b:[Landroidx/media3/exoplayer/k;

    .line 226
    .line 227
    iget-object v5, v3, Landroidx/media3/exoplayer/d;->d:LU3/v;

    .line 228
    .line 229
    iget-object v3, v3, Landroidx/media3/exoplayer/d;->V:Landroidx/media3/exoplayer/h;

    .line 230
    .line 231
    move-object/from16 v19, v1

    .line 232
    .line 233
    move-object/from16 v18, v3

    .line 234
    .line 235
    move-object/from16 v20, v4

    .line 236
    .line 237
    move-object/from16 v16, v5

    .line 238
    .line 239
    invoke-direct/range {v12 .. v20}, LI3/d0;-><init>([Landroidx/media3/exoplayer/k;JLU3/v;LV3/b;Landroidx/media3/exoplayer/h;LI3/e0;LU3/w;)V

    .line 240
    .line 241
    .line 242
    move-object v3, v12

    .line 243
    goto :goto_5

    .line 244
    :cond_7
    iput-object v1, v3, LI3/d0;->g:LI3/e0;

    .line 245
    .line 246
    iput-wide v14, v3, LI3/d0;->p:J

    .line 247
    .line 248
    :goto_5
    iget-object v4, v2, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 249
    .line 250
    if-eqz v4, :cond_9

    .line 251
    .line 252
    iget-object v5, v4, LI3/d0;->m:LI3/d0;

    .line 253
    .line 254
    if-ne v3, v5, :cond_8

    .line 255
    .line 256
    goto :goto_6

    .line 257
    :cond_8
    invoke-virtual {v4}, LI3/d0;->b()V

    .line 258
    .line 259
    .line 260
    iput-object v3, v4, LI3/d0;->m:LI3/d0;

    .line 261
    .line 262
    invoke-virtual {v4}, LI3/d0;->c()V

    .line 263
    .line 264
    .line 265
    goto :goto_6

    .line 266
    :cond_9
    iput-object v3, v2, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 267
    .line 268
    iput-object v3, v2, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 269
    .line 270
    iput-object v3, v2, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 271
    .line 272
    :goto_6
    const/4 v4, 0x0

    .line 273
    iput-object v4, v2, Landroidx/media3/exoplayer/g;->p:Ljava/lang/Object;

    .line 274
    .line 275
    iput-object v3, v2, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 276
    .line 277
    iget v4, v2, Landroidx/media3/exoplayer/g;->o:I

    .line 278
    .line 279
    add-int/2addr v4, v11

    .line 280
    iput v4, v2, Landroidx/media3/exoplayer/g;->o:I

    .line 281
    .line 282
    invoke-virtual {v2}, Landroidx/media3/exoplayer/g;->m()V

    .line 283
    .line 284
    .line 285
    iget-boolean v2, v3, LI3/d0;->d:Z

    .line 286
    .line 287
    if-nez v2, :cond_a

    .line 288
    .line 289
    iget-wide v4, v1, LI3/e0;->b:J

    .line 290
    .line 291
    iput-boolean v11, v3, LI3/d0;->d:Z

    .line 292
    .line 293
    iget-object v2, v3, LI3/d0;->a:Ljava/lang/Object;

    .line 294
    .line 295
    invoke-interface {v2, v0, v4, v5}, LR3/u;->d(LR3/u$a;J)V

    .line 296
    .line 297
    .line 298
    goto :goto_7

    .line 299
    :cond_a
    iget-boolean v2, v3, LI3/d0;->e:Z

    .line 300
    .line 301
    if-eqz v2, :cond_b

    .line 302
    .line 303
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 304
    .line 305
    iget-object v4, v3, LI3/d0;->a:Ljava/lang/Object;

    .line 306
    .line 307
    const/16 v5, 0x8

    .line 308
    .line 309
    invoke-interface {v2, v5, v4}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    invoke-virtual {v2}, LC3/S$a;->b()V

    .line 314
    .line 315
    .line 316
    :cond_b
    :goto_7
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 317
    .line 318
    iget-object v2, v2, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 319
    .line 320
    if-ne v2, v3, :cond_c

    .line 321
    .line 322
    iget-wide v1, v1, LI3/e0;->b:J

    .line 323
    .line 324
    invoke-virtual {v0, v1, v2, v11}, Landroidx/media3/exoplayer/d;->Q(JZ)V

    .line 325
    .line 326
    .line 327
    :cond_c
    invoke-virtual {v0, v10}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 328
    .line 329
    .line 330
    :cond_d
    iget-boolean v1, v0, Landroidx/media3/exoplayer/d;->r0:Z

    .line 331
    .line 332
    if-eqz v1, :cond_e

    .line 333
    .line 334
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 335
    .line 336
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 337
    .line 338
    invoke-static {v1}, Landroidx/media3/exoplayer/d;->z(LI3/d0;)Z

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    iput-boolean v1, v0, Landroidx/media3/exoplayer/d;->r0:Z

    .line 343
    .line 344
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->w0()V

    .line 345
    .line 346
    .line 347
    goto :goto_8

    .line 348
    :cond_e
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->C()V

    .line 349
    .line 350
    .line 351
    :goto_8
    iget-boolean v1, v0, Landroidx/media3/exoplayer/d;->o0:Z

    .line 352
    .line 353
    const/4 v12, 0x2

    .line 354
    const-wide/32 v6, 0x989680

    .line 355
    .line 356
    .line 357
    const/4 v13, 0x4

    .line 358
    if-nez v1, :cond_f

    .line 359
    .line 360
    iget-boolean v1, v0, Landroidx/media3/exoplayer/d;->b0:Z

    .line 361
    .line 362
    if-eqz v1, :cond_f

    .line 363
    .line 364
    iget-boolean v1, v0, Landroidx/media3/exoplayer/d;->H0:Z

    .line 365
    .line 366
    if-nez v1, :cond_f

    .line 367
    .line 368
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->f()Z

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    if-eqz v1, :cond_10

    .line 373
    .line 374
    :cond_f
    :goto_9
    move-wide/from16 v16, v6

    .line 375
    .line 376
    goto/16 :goto_e

    .line 377
    .line 378
    :cond_10
    iget-object v15, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 379
    .line 380
    iget-object v1, v15, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 381
    .line 382
    if-eqz v1, :cond_f

    .line 383
    .line 384
    iget-object v2, v15, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 385
    .line 386
    if-ne v1, v2, :cond_f

    .line 387
    .line 388
    iget-object v1, v1, LI3/d0;->m:LI3/d0;

    .line 389
    .line 390
    if-eqz v1, :cond_f

    .line 391
    .line 392
    iget-boolean v2, v1, LI3/d0;->e:Z

    .line 393
    .line 394
    if-nez v2, :cond_11

    .line 395
    .line 396
    goto :goto_9

    .line 397
    :cond_11
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v1}, LI3/d0;->e()J

    .line 401
    .line 402
    .line 403
    move-result-wide v1

    .line 404
    iget-wide v3, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 405
    .line 406
    sub-long/2addr v1, v3

    .line 407
    long-to-float v1, v1

    .line 408
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 409
    .line 410
    invoke-virtual {v2}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    iget v2, v2, Lz3/E;->a:F

    .line 415
    .line 416
    div-float/2addr v1, v2

    .line 417
    float-to-long v1, v1

    .line 418
    cmp-long v1, v1, v6

    .line 419
    .line 420
    if-lez v1, :cond_12

    .line 421
    .line 422
    goto :goto_9

    .line 423
    :cond_12
    iget-object v1, v15, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 424
    .line 425
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 426
    .line 427
    .line 428
    iget-object v1, v1, LI3/d0;->m:LI3/d0;

    .line 429
    .line 430
    iput-object v1, v15, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 431
    .line 432
    invoke-virtual {v15}, Landroidx/media3/exoplayer/g;->m()V

    .line 433
    .line 434
    .line 435
    iget-object v1, v15, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 436
    .line 437
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 438
    .line 439
    .line 440
    iget-object v1, v15, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 441
    .line 442
    if-nez v1, :cond_13

    .line 443
    .line 444
    goto :goto_9

    .line 445
    :cond_13
    iget-object v2, v1, LI3/d0;->o:LU3/w;

    .line 446
    .line 447
    move v3, v10

    .line 448
    :goto_a
    iget-object v4, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 449
    .line 450
    array-length v5, v4

    .line 451
    if-ge v3, v5, :cond_18

    .line 452
    .line 453
    invoke-virtual {v2, v3}, LU3/w;->b(I)Z

    .line 454
    .line 455
    .line 456
    move-result v5

    .line 457
    if-eqz v5, :cond_17

    .line 458
    .line 459
    aget-object v5, v4, v3

    .line 460
    .line 461
    move-wide/from16 v16, v6

    .line 462
    .line 463
    iget-object v6, v5, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 464
    .line 465
    if-eqz v6, :cond_16

    .line 466
    .line 467
    invoke-virtual {v5}, LI3/x0;->e()Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-nez v5, :cond_16

    .line 472
    .line 473
    aget-object v4, v4, v3

    .line 474
    .line 475
    invoke-virtual {v4}, LI3/x0;->e()Z

    .line 476
    .line 477
    .line 478
    move-result v5

    .line 479
    xor-int/2addr v5, v11

    .line 480
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 481
    .line 482
    .line 483
    iget-object v5, v4, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 484
    .line 485
    invoke-static {v5}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 486
    .line 487
    .line 488
    move-result v5

    .line 489
    if-eqz v5, :cond_14

    .line 490
    .line 491
    const/4 v5, 0x3

    .line 492
    goto :goto_b

    .line 493
    :cond_14
    iget-object v5, v4, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 494
    .line 495
    if-eqz v5, :cond_15

    .line 496
    .line 497
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->getState()I

    .line 498
    .line 499
    .line 500
    move-result v5

    .line 501
    if-eqz v5, :cond_15

    .line 502
    .line 503
    move v5, v13

    .line 504
    goto :goto_b

    .line 505
    :cond_15
    move v5, v12

    .line 506
    :goto_b
    iput v5, v4, LI3/x0;->d:I

    .line 507
    .line 508
    move-object v4, v2

    .line 509
    move v2, v3

    .line 510
    const/4 v3, 0x0

    .line 511
    move-object v6, v4

    .line 512
    invoke-virtual {v1}, LI3/d0;->e()J

    .line 513
    .line 514
    .line 515
    move-result-wide v4

    .line 516
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/d;->k(LI3/d0;IZJ)V

    .line 517
    .line 518
    .line 519
    goto :goto_d

    .line 520
    :cond_16
    :goto_c
    move-object v6, v2

    .line 521
    move v2, v3

    .line 522
    goto :goto_d

    .line 523
    :cond_17
    move-wide/from16 v16, v6

    .line 524
    .line 525
    goto :goto_c

    .line 526
    :goto_d
    add-int/lit8 v3, v2, 0x1

    .line 527
    .line 528
    move-object v2, v6

    .line 529
    move-wide/from16 v6, v16

    .line 530
    .line 531
    goto :goto_a

    .line 532
    :cond_18
    move-wide/from16 v16, v6

    .line 533
    .line 534
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->f()Z

    .line 535
    .line 536
    .line 537
    move-result v2

    .line 538
    if-eqz v2, :cond_19

    .line 539
    .line 540
    iget-object v2, v1, LI3/d0;->a:Ljava/lang/Object;

    .line 541
    .line 542
    invoke-interface {v2}, LR3/u;->readDiscontinuity()J

    .line 543
    .line 544
    .line 545
    move-result-wide v2

    .line 546
    iput-wide v2, v0, Landroidx/media3/exoplayer/d;->G0:J

    .line 547
    .line 548
    invoke-virtual {v1}, LI3/d0;->g()Z

    .line 549
    .line 550
    .line 551
    move-result v2

    .line 552
    if-nez v2, :cond_19

    .line 553
    .line 554
    invoke-virtual {v15, v1}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 555
    .line 556
    .line 557
    invoke-virtual {v0, v10}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->C()V

    .line 561
    .line 562
    .line 563
    :cond_19
    :goto_e
    iget-object v15, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 564
    .line 565
    iget-object v1, v15, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 566
    .line 567
    if-nez v1, :cond_1a

    .line 568
    .line 569
    goto/16 :goto_1f

    .line 570
    .line 571
    :cond_1a
    iget-object v2, v1, LI3/d0;->m:LI3/d0;

    .line 572
    .line 573
    iget-object v3, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 574
    .line 575
    if-eqz v2, :cond_1b

    .line 576
    .line 577
    iget-boolean v2, v0, Landroidx/media3/exoplayer/d;->o0:Z

    .line 578
    .line 579
    if-eqz v2, :cond_1c

    .line 580
    .line 581
    :cond_1b
    move-object v11, v3

    .line 582
    goto/16 :goto_1a

    .line 583
    .line 584
    :cond_1c
    iget-boolean v2, v1, LI3/d0;->e:Z

    .line 585
    .line 586
    if-nez v2, :cond_1d

    .line 587
    .line 588
    goto/16 :goto_1f

    .line 589
    .line 590
    :cond_1d
    move v2, v10

    .line 591
    :goto_f
    array-length v4, v3

    .line 592
    if-ge v2, v4, :cond_1e

    .line 593
    .line 594
    aget-object v4, v3, v2

    .line 595
    .line 596
    iget-object v5, v4, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 597
    .line 598
    invoke-virtual {v4, v1, v5}, LI3/x0;->d(LI3/d0;Landroidx/media3/exoplayer/j;)Z

    .line 599
    .line 600
    .line 601
    move-result v5

    .line 602
    if-eqz v5, :cond_3a

    .line 603
    .line 604
    iget-object v5, v4, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 605
    .line 606
    invoke-virtual {v4, v1, v5}, LI3/x0;->d(LI3/d0;Landroidx/media3/exoplayer/j;)Z

    .line 607
    .line 608
    .line 609
    move-result v4

    .line 610
    if-eqz v4, :cond_3a

    .line 611
    .line 612
    add-int/lit8 v2, v2, 0x1

    .line 613
    .line 614
    goto :goto_f

    .line 615
    :cond_1e
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->f()Z

    .line 616
    .line 617
    .line 618
    move-result v2

    .line 619
    if-eqz v2, :cond_1f

    .line 620
    .line 621
    iget-object v2, v15, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 622
    .line 623
    iget-object v4, v15, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 624
    .line 625
    if-ne v2, v4, :cond_1f

    .line 626
    .line 627
    goto/16 :goto_1f

    .line 628
    .line 629
    :cond_1f
    iget-object v2, v1, LI3/d0;->m:LI3/d0;

    .line 630
    .line 631
    iget-boolean v4, v2, LI3/d0;->e:Z

    .line 632
    .line 633
    if-nez v4, :cond_20

    .line 634
    .line 635
    iget-wide v4, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 636
    .line 637
    invoke-virtual {v2}, LI3/d0;->e()J

    .line 638
    .line 639
    .line 640
    move-result-wide v6

    .line 641
    cmp-long v2, v4, v6

    .line 642
    .line 643
    if-gez v2, :cond_20

    .line 644
    .line 645
    goto/16 :goto_1f

    .line 646
    .line 647
    :cond_20
    iget-object v2, v1, LI3/d0;->m:LI3/d0;

    .line 648
    .line 649
    iget-boolean v4, v2, LI3/d0;->e:Z

    .line 650
    .line 651
    if-eqz v4, :cond_21

    .line 652
    .line 653
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v2}, LI3/d0;->e()J

    .line 657
    .line 658
    .line 659
    move-result-wide v4

    .line 660
    iget-wide v6, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 661
    .line 662
    sub-long/2addr v4, v6

    .line 663
    long-to-float v2, v4

    .line 664
    iget-object v4, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 665
    .line 666
    invoke-virtual {v4}, LI3/h;->getPlaybackParameters()Lz3/E;

    .line 667
    .line 668
    .line 669
    move-result-object v4

    .line 670
    iget v4, v4, Lz3/E;->a:F

    .line 671
    .line 672
    div-float/2addr v2, v4

    .line 673
    float-to-long v4, v2

    .line 674
    cmp-long v2, v4, v16

    .line 675
    .line 676
    if-lez v2, :cond_21

    .line 677
    .line 678
    goto/16 :goto_1f

    .line 679
    .line 680
    :cond_21
    iget-object v2, v1, LI3/d0;->o:LU3/w;

    .line 681
    .line 682
    iget-object v4, v15, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 683
    .line 684
    iget-object v5, v15, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 685
    .line 686
    if-ne v4, v5, :cond_22

    .line 687
    .line 688
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 689
    .line 690
    .line 691
    iget-object v4, v5, LI3/d0;->m:LI3/d0;

    .line 692
    .line 693
    iput-object v4, v15, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 694
    .line 695
    :cond_22
    iget-object v4, v15, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 696
    .line 697
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 698
    .line 699
    .line 700
    iget-object v4, v4, LI3/d0;->m:LI3/d0;

    .line 701
    .line 702
    iput-object v4, v15, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 703
    .line 704
    invoke-virtual {v15}, Landroidx/media3/exoplayer/g;->m()V

    .line 705
    .line 706
    .line 707
    iget-object v4, v15, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 708
    .line 709
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 710
    .line 711
    .line 712
    iget-object v5, v4, LI3/d0;->o:LU3/w;

    .line 713
    .line 714
    iget-object v6, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 715
    .line 716
    iget-object v6, v6, LI3/s0;->a:Lz3/M;

    .line 717
    .line 718
    iget-object v7, v4, LI3/d0;->g:LI3/e0;

    .line 719
    .line 720
    iget-object v7, v7, LI3/e0;->a:LR3/v$b;

    .line 721
    .line 722
    iget-object v1, v1, LI3/d0;->g:LI3/e0;

    .line 723
    .line 724
    iget-object v1, v1, LI3/e0;->a:LR3/v$b;

    .line 725
    .line 726
    move-object/from16 v17, v4

    .line 727
    .line 728
    move-object/from16 v16, v5

    .line 729
    .line 730
    move-object v4, v1

    .line 731
    move-object v1, v6

    .line 732
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    move-object/from16 v18, v2

    .line 738
    .line 739
    move-object v2, v7

    .line 740
    const/4 v7, 0x0

    .line 741
    move-object/from16 v19, v3

    .line 742
    .line 743
    move-object v3, v1

    .line 744
    move-object/from16 v14, v16

    .line 745
    .line 746
    move-object/from16 v10, v17

    .line 747
    .line 748
    move-object/from16 v21, v18

    .line 749
    .line 750
    move-object/from16 v11, v19

    .line 751
    .line 752
    invoke-virtual/range {v0 .. v7}, Landroidx/media3/exoplayer/d;->C0(Lz3/M;LR3/v$b;Lz3/M;LR3/v$b;JZ)V

    .line 753
    .line 754
    .line 755
    iget-boolean v1, v10, LI3/d0;->e:Z

    .line 756
    .line 757
    const/4 v2, -0x2

    .line 758
    if-eqz v1, :cond_2d

    .line 759
    .line 760
    iget-boolean v1, v0, Landroidx/media3/exoplayer/d;->b0:Z

    .line 761
    .line 762
    if-eqz v1, :cond_23

    .line 763
    .line 764
    iget-wide v3, v0, Landroidx/media3/exoplayer/d;->G0:J

    .line 765
    .line 766
    cmp-long v3, v3, v8

    .line 767
    .line 768
    if-nez v3, :cond_24

    .line 769
    .line 770
    :cond_23
    iget-object v3, v10, LI3/d0;->a:Ljava/lang/Object;

    .line 771
    .line 772
    invoke-interface {v3}, LR3/u;->readDiscontinuity()J

    .line 773
    .line 774
    .line 775
    move-result-wide v3

    .line 776
    cmp-long v3, v3, v8

    .line 777
    .line 778
    if-eqz v3, :cond_2d

    .line 779
    .line 780
    :cond_24
    iput-wide v8, v0, Landroidx/media3/exoplayer/d;->G0:J

    .line 781
    .line 782
    if-eqz v1, :cond_25

    .line 783
    .line 784
    iget-boolean v1, v0, Landroidx/media3/exoplayer/d;->H0:Z

    .line 785
    .line 786
    if-nez v1, :cond_25

    .line 787
    .line 788
    const/4 v1, 0x1

    .line 789
    goto :goto_10

    .line 790
    :cond_25
    const/4 v1, 0x0

    .line 791
    :goto_10
    if-eqz v1, :cond_28

    .line 792
    .line 793
    const/4 v3, 0x0

    .line 794
    :goto_11
    array-length v4, v11

    .line 795
    if-ge v3, v4, :cond_28

    .line 796
    .line 797
    invoke-virtual {v14, v3}, LU3/w;->b(I)Z

    .line 798
    .line 799
    .line 800
    move-result v4

    .line 801
    if-eqz v4, :cond_27

    .line 802
    .line 803
    aget-object v4, v11, v3

    .line 804
    .line 805
    iget-object v4, v4, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 806
    .line 807
    invoke-interface {v4}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 808
    .line 809
    .line 810
    move-result v4

    .line 811
    if-ne v4, v2, :cond_26

    .line 812
    .line 813
    goto :goto_12

    .line 814
    :cond_26
    iget-object v4, v14, LU3/w;->c:[LU3/q;

    .line 815
    .line 816
    aget-object v5, v4, v3

    .line 817
    .line 818
    invoke-interface {v5}, LU3/q;->getSelectedFormat()Lz3/r;

    .line 819
    .line 820
    .line 821
    move-result-object v5

    .line 822
    iget-object v5, v5, Lz3/r;->o:Ljava/lang/String;

    .line 823
    .line 824
    aget-object v4, v4, v3

    .line 825
    .line 826
    invoke-interface {v4}, LU3/q;->getSelectedFormat()Lz3/r;

    .line 827
    .line 828
    .line 829
    move-result-object v4

    .line 830
    iget-object v4, v4, Lz3/r;->k:Ljava/lang/String;

    .line 831
    .line 832
    invoke-static {v5, v4}, Lz3/A;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 833
    .line 834
    .line 835
    move-result v4

    .line 836
    if-nez v4, :cond_27

    .line 837
    .line 838
    aget-object v4, v11, v3

    .line 839
    .line 840
    invoke-virtual {v4}, LI3/x0;->e()Z

    .line 841
    .line 842
    .line 843
    move-result v4

    .line 844
    if-nez v4, :cond_27

    .line 845
    .line 846
    const/4 v1, 0x0

    .line 847
    goto :goto_13

    .line 848
    :cond_27
    :goto_12
    add-int/lit8 v3, v3, 0x1

    .line 849
    .line 850
    goto :goto_11

    .line 851
    :cond_28
    :goto_13
    if-nez v1, :cond_2d

    .line 852
    .line 853
    invoke-virtual {v10}, LI3/d0;->e()J

    .line 854
    .line 855
    .line 856
    move-result-wide v1

    .line 857
    array-length v3, v11

    .line 858
    const/4 v4, 0x0

    .line 859
    :goto_14
    if-ge v4, v3, :cond_2c

    .line 860
    .line 861
    aget-object v5, v11, v4

    .line 862
    .line 863
    iget-object v6, v5, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 864
    .line 865
    invoke-static {v6}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 866
    .line 867
    .line 868
    move-result v7

    .line 869
    if-eqz v7, :cond_29

    .line 870
    .line 871
    iget v7, v5, LI3/x0;->d:I

    .line 872
    .line 873
    if-eq v7, v13, :cond_29

    .line 874
    .line 875
    if-eq v7, v12, :cond_29

    .line 876
    .line 877
    invoke-static {v6, v1, v2}, LI3/x0;->k(Landroidx/media3/exoplayer/j;J)V

    .line 878
    .line 879
    .line 880
    :cond_29
    iget-object v6, v5, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 881
    .line 882
    if-eqz v6, :cond_2b

    .line 883
    .line 884
    invoke-interface {v6}, Landroidx/media3/exoplayer/j;->getState()I

    .line 885
    .line 886
    .line 887
    move-result v7

    .line 888
    if-eqz v7, :cond_2a

    .line 889
    .line 890
    const/4 v7, 0x1

    .line 891
    goto :goto_15

    .line 892
    :cond_2a
    const/4 v7, 0x0

    .line 893
    :goto_15
    if-eqz v7, :cond_2b

    .line 894
    .line 895
    iget v5, v5, LI3/x0;->d:I

    .line 896
    .line 897
    const/4 v7, 0x3

    .line 898
    if-eq v5, v7, :cond_2b

    .line 899
    .line 900
    invoke-static {v6, v1, v2}, LI3/x0;->k(Landroidx/media3/exoplayer/j;J)V

    .line 901
    .line 902
    .line 903
    :cond_2b
    add-int/lit8 v4, v4, 0x1

    .line 904
    .line 905
    goto :goto_14

    .line 906
    :cond_2c
    invoke-virtual {v10}, LI3/d0;->g()Z

    .line 907
    .line 908
    .line 909
    move-result v1

    .line 910
    if-nez v1, :cond_3a

    .line 911
    .line 912
    invoke-virtual {v15, v10}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 913
    .line 914
    .line 915
    const/4 v1, 0x0

    .line 916
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/d;->u(Z)V

    .line 917
    .line 918
    .line 919
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->C()V

    .line 920
    .line 921
    .line 922
    goto/16 :goto_1f

    .line 923
    .line 924
    :cond_2d
    array-length v1, v11

    .line 925
    const/4 v3, 0x0

    .line 926
    :goto_16
    if-ge v3, v1, :cond_3a

    .line 927
    .line 928
    aget-object v4, v11, v3

    .line 929
    .line 930
    invoke-virtual {v10}, LI3/d0;->e()J

    .line 931
    .line 932
    .line 933
    move-result-wide v5

    .line 934
    iget v7, v4, LI3/x0;->b:I

    .line 935
    .line 936
    move-object/from16 v8, v21

    .line 937
    .line 938
    invoke-virtual {v8, v7}, LU3/w;->b(I)Z

    .line 939
    .line 940
    .line 941
    move-result v9

    .line 942
    invoke-virtual {v14, v7}, LU3/w;->b(I)Z

    .line 943
    .line 944
    .line 945
    move-result v15

    .line 946
    iget-object v13, v4, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 947
    .line 948
    iget-object v12, v4, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 949
    .line 950
    if-eqz v12, :cond_2e

    .line 951
    .line 952
    iget v2, v4, LI3/x0;->d:I

    .line 953
    .line 954
    move/from16 v22, v1

    .line 955
    .line 956
    const/4 v1, 0x3

    .line 957
    if-eq v2, v1, :cond_2f

    .line 958
    .line 959
    if-nez v2, :cond_30

    .line 960
    .line 961
    invoke-static {v13}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 962
    .line 963
    .line 964
    move-result v1

    .line 965
    if-eqz v1, :cond_30

    .line 966
    .line 967
    goto :goto_17

    .line 968
    :cond_2e
    move/from16 v22, v1

    .line 969
    .line 970
    :cond_2f
    :goto_17
    move-object v12, v13

    .line 971
    :cond_30
    if-eqz v9, :cond_33

    .line 972
    .line 973
    invoke-interface {v12}, Landroidx/media3/exoplayer/j;->isCurrentStreamFinal()Z

    .line 974
    .line 975
    .line 976
    move-result v1

    .line 977
    if-nez v1, :cond_33

    .line 978
    .line 979
    invoke-interface {v13}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 980
    .line 981
    .line 982
    move-result v1

    .line 983
    const/4 v2, -0x2

    .line 984
    if-ne v1, v2, :cond_31

    .line 985
    .line 986
    const/4 v1, 0x1

    .line 987
    goto :goto_18

    .line 988
    :cond_31
    const/4 v1, 0x0

    .line 989
    :goto_18
    iget-object v9, v8, LU3/w;->b:[LI3/w0;

    .line 990
    .line 991
    aget-object v9, v9, v7

    .line 992
    .line 993
    iget-object v13, v14, LU3/w;->b:[LI3/w0;

    .line 994
    .line 995
    aget-object v7, v13, v7

    .line 996
    .line 997
    if-eqz v15, :cond_32

    .line 998
    .line 999
    invoke-static {v7, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1000
    .line 1001
    .line 1002
    move-result v7

    .line 1003
    if-eqz v7, :cond_32

    .line 1004
    .line 1005
    if-nez v1, :cond_32

    .line 1006
    .line 1007
    invoke-virtual {v4}, LI3/x0;->e()Z

    .line 1008
    .line 1009
    .line 1010
    move-result v1

    .line 1011
    if-eqz v1, :cond_34

    .line 1012
    .line 1013
    :cond_32
    invoke-static {v12, v5, v6}, LI3/x0;->k(Landroidx/media3/exoplayer/j;J)V

    .line 1014
    .line 1015
    .line 1016
    goto :goto_19

    .line 1017
    :cond_33
    const/4 v2, -0x2

    .line 1018
    :cond_34
    :goto_19
    add-int/lit8 v3, v3, 0x1

    .line 1019
    .line 1020
    move-object/from16 v21, v8

    .line 1021
    .line 1022
    move/from16 v1, v22

    .line 1023
    .line 1024
    const/4 v12, 0x2

    .line 1025
    const/4 v13, 0x4

    .line 1026
    goto :goto_16

    .line 1027
    :goto_1a
    iget-object v2, v1, LI3/d0;->g:LI3/e0;

    .line 1028
    .line 1029
    iget-boolean v2, v2, LI3/e0;->k:Z

    .line 1030
    .line 1031
    if-nez v2, :cond_35

    .line 1032
    .line 1033
    iget-boolean v2, v0, Landroidx/media3/exoplayer/d;->o0:Z

    .line 1034
    .line 1035
    if-eqz v2, :cond_3a

    .line 1036
    .line 1037
    :cond_35
    array-length v2, v11

    .line 1038
    const/4 v3, 0x0

    .line 1039
    :goto_1b
    if-ge v3, v2, :cond_3a

    .line 1040
    .line 1041
    aget-object v4, v11, v3

    .line 1042
    .line 1043
    invoke-virtual {v4, v1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v5

    .line 1047
    if-eqz v5, :cond_36

    .line 1048
    .line 1049
    const/4 v5, 0x1

    .line 1050
    goto :goto_1c

    .line 1051
    :cond_36
    const/4 v5, 0x0

    .line 1052
    :goto_1c
    if-nez v5, :cond_37

    .line 1053
    .line 1054
    goto :goto_1e

    .line 1055
    :cond_37
    invoke-virtual {v4, v1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v5

    .line 1059
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1060
    .line 1061
    .line 1062
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->hasReadStreamToEnd()Z

    .line 1063
    .line 1064
    .line 1065
    move-result v5

    .line 1066
    if-eqz v5, :cond_39

    .line 1067
    .line 1068
    iget-object v5, v1, LI3/d0;->g:LI3/e0;

    .line 1069
    .line 1070
    iget-wide v5, v5, LI3/e0;->f:J

    .line 1071
    .line 1072
    cmp-long v7, v5, v8

    .line 1073
    .line 1074
    if-eqz v7, :cond_38

    .line 1075
    .line 1076
    const-wide/high16 v12, -0x8000000000000000L

    .line 1077
    .line 1078
    cmp-long v7, v5, v12

    .line 1079
    .line 1080
    if-eqz v7, :cond_38

    .line 1081
    .line 1082
    iget-wide v12, v1, LI3/d0;->p:J

    .line 1083
    .line 1084
    add-long/2addr v12, v5

    .line 1085
    goto :goto_1d

    .line 1086
    :cond_38
    move-wide v12, v8

    .line 1087
    :goto_1d
    invoke-virtual {v4, v1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v4

    .line 1091
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1092
    .line 1093
    .line 1094
    invoke-static {v4, v12, v13}, LI3/x0;->k(Landroidx/media3/exoplayer/j;J)V

    .line 1095
    .line 1096
    .line 1097
    :cond_39
    :goto_1e
    add-int/lit8 v3, v3, 0x1

    .line 1098
    .line 1099
    goto :goto_1b

    .line 1100
    :cond_3a
    :goto_1f
    iget-object v6, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 1101
    .line 1102
    iget-object v1, v6, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 1103
    .line 1104
    if-eqz v1, :cond_44

    .line 1105
    .line 1106
    iget-object v2, v6, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 1107
    .line 1108
    if-eq v2, v1, :cond_44

    .line 1109
    .line 1110
    iget-boolean v2, v1, LI3/d0;->h:Z

    .line 1111
    .line 1112
    if-eqz v2, :cond_3b

    .line 1113
    .line 1114
    goto/16 :goto_25

    .line 1115
    .line 1116
    :cond_3b
    iget-object v7, v1, LI3/d0;->o:LU3/w;

    .line 1117
    .line 1118
    const/4 v2, 0x0

    .line 1119
    const/4 v8, 0x1

    .line 1120
    :goto_20
    iget-object v9, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 1121
    .line 1122
    array-length v3, v9

    .line 1123
    if-ge v2, v3, :cond_40

    .line 1124
    .line 1125
    aget-object v3, v9, v2

    .line 1126
    .line 1127
    invoke-virtual {v3}, LI3/x0;->b()I

    .line 1128
    .line 1129
    .line 1130
    move-result v3

    .line 1131
    aget-object v4, v9, v2

    .line 1132
    .line 1133
    iget-object v5, v4, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 1134
    .line 1135
    iget-object v10, v0, Landroidx/media3/exoplayer/d;->L:LI3/h;

    .line 1136
    .line 1137
    invoke-virtual {v4, v5, v1, v7, v10}, LI3/x0;->i(Landroidx/media3/exoplayer/j;LI3/d0;LU3/w;LI3/h;)I

    .line 1138
    .line 1139
    .line 1140
    move-result v5

    .line 1141
    iget-object v11, v4, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 1142
    .line 1143
    invoke-virtual {v4, v11, v1, v7, v10}, LI3/x0;->i(Landroidx/media3/exoplayer/j;LI3/d0;LU3/w;LI3/h;)I

    .line 1144
    .line 1145
    .line 1146
    move-result v4

    .line 1147
    const/4 v10, 0x1

    .line 1148
    if-ne v5, v10, :cond_3c

    .line 1149
    .line 1150
    move v5, v4

    .line 1151
    :cond_3c
    and-int/lit8 v4, v5, 0x2

    .line 1152
    .line 1153
    if-eqz v4, :cond_3e

    .line 1154
    .line 1155
    iget-boolean v4, v0, Landroidx/media3/exoplayer/d;->w0:Z

    .line 1156
    .line 1157
    if-eqz v4, :cond_3e

    .line 1158
    .line 1159
    if-nez v4, :cond_3d

    .line 1160
    .line 1161
    goto :goto_21

    .line 1162
    :cond_3d
    const/4 v4, 0x0

    .line 1163
    iput-boolean v4, v0, Landroidx/media3/exoplayer/d;->w0:Z

    .line 1164
    .line 1165
    iget-object v4, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1166
    .line 1167
    iget-boolean v4, v4, LI3/s0;->p:Z

    .line 1168
    .line 1169
    if-eqz v4, :cond_3e

    .line 1170
    .line 1171
    iget-object v4, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 1172
    .line 1173
    const/4 v10, 0x2

    .line 1174
    invoke-interface {v4, v10}, LC3/t;->sendEmptyMessage(I)Z

    .line 1175
    .line 1176
    .line 1177
    :cond_3e
    :goto_21
    iget v4, v0, Landroidx/media3/exoplayer/d;->x0:I

    .line 1178
    .line 1179
    aget-object v9, v9, v2

    .line 1180
    .line 1181
    invoke-virtual {v9}, LI3/x0;->b()I

    .line 1182
    .line 1183
    .line 1184
    move-result v9

    .line 1185
    sub-int/2addr v3, v9

    .line 1186
    sub-int/2addr v4, v3

    .line 1187
    iput v4, v0, Landroidx/media3/exoplayer/d;->x0:I

    .line 1188
    .line 1189
    and-int/lit8 v3, v5, 0x1

    .line 1190
    .line 1191
    if-eqz v3, :cond_3f

    .line 1192
    .line 1193
    const/4 v3, 0x1

    .line 1194
    goto :goto_22

    .line 1195
    :cond_3f
    const/4 v3, 0x0

    .line 1196
    :goto_22
    and-int/2addr v8, v3

    .line 1197
    add-int/lit8 v2, v2, 0x1

    .line 1198
    .line 1199
    goto :goto_20

    .line 1200
    :cond_40
    if-eqz v8, :cond_43

    .line 1201
    .line 1202
    const/4 v2, 0x0

    .line 1203
    :goto_23
    array-length v3, v9

    .line 1204
    if-ge v2, v3, :cond_43

    .line 1205
    .line 1206
    invoke-virtual {v7, v2}, LU3/w;->b(I)Z

    .line 1207
    .line 1208
    .line 1209
    move-result v3

    .line 1210
    if-eqz v3, :cond_42

    .line 1211
    .line 1212
    aget-object v3, v9, v2

    .line 1213
    .line 1214
    invoke-virtual {v3, v1}, LI3/x0;->c(LI3/d0;)Landroidx/media3/exoplayer/j;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v3

    .line 1218
    if-eqz v3, :cond_41

    .line 1219
    .line 1220
    const/4 v3, 0x1

    .line 1221
    goto :goto_24

    .line 1222
    :cond_41
    const/4 v3, 0x0

    .line 1223
    :goto_24
    if-nez v3, :cond_42

    .line 1224
    .line 1225
    const/4 v3, 0x0

    .line 1226
    invoke-virtual {v1}, LI3/d0;->e()J

    .line 1227
    .line 1228
    .line 1229
    move-result-wide v4

    .line 1230
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/d;->k(LI3/d0;IZJ)V

    .line 1231
    .line 1232
    .line 1233
    :cond_42
    add-int/lit8 v2, v2, 0x1

    .line 1234
    .line 1235
    goto :goto_23

    .line 1236
    :cond_43
    if-eqz v8, :cond_44

    .line 1237
    .line 1238
    iget-object v1, v6, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 1239
    .line 1240
    const/4 v10, 0x1

    .line 1241
    iput-boolean v10, v1, LI3/d0;->h:Z

    .line 1242
    .line 1243
    :cond_44
    :goto_25
    const/4 v1, 0x0

    .line 1244
    :goto_26
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->r0()Z

    .line 1245
    .line 1246
    .line 1247
    move-result v2

    .line 1248
    if-nez v2, :cond_45

    .line 1249
    .line 1250
    goto/16 :goto_31

    .line 1251
    .line 1252
    :cond_45
    iget-boolean v2, v0, Landroidx/media3/exoplayer/d;->o0:Z

    .line 1253
    .line 1254
    if-eqz v2, :cond_46

    .line 1255
    .line 1256
    goto/16 :goto_31

    .line 1257
    .line 1258
    :cond_46
    iget-object v10, v0, Landroidx/media3/exoplayer/d;->U:Landroidx/media3/exoplayer/g;

    .line 1259
    .line 1260
    iget-object v2, v10, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 1261
    .line 1262
    if-nez v2, :cond_47

    .line 1263
    .line 1264
    goto/16 :goto_31

    .line 1265
    .line 1266
    :cond_47
    iget-object v2, v2, LI3/d0;->m:LI3/d0;

    .line 1267
    .line 1268
    if-eqz v2, :cond_57

    .line 1269
    .line 1270
    iget-wide v3, v0, Landroidx/media3/exoplayer/d;->z0:J

    .line 1271
    .line 1272
    invoke-virtual {v2}, LI3/d0;->e()J

    .line 1273
    .line 1274
    .line 1275
    move-result-wide v5

    .line 1276
    cmp-long v3, v3, v5

    .line 1277
    .line 1278
    if-ltz v3, :cond_57

    .line 1279
    .line 1280
    iget-boolean v2, v2, LI3/d0;->h:Z

    .line 1281
    .line 1282
    if-eqz v2, :cond_57

    .line 1283
    .line 1284
    if-eqz v1, :cond_48

    .line 1285
    .line 1286
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->E()V

    .line 1287
    .line 1288
    .line 1289
    :cond_48
    const/4 v1, 0x0

    .line 1290
    iput-boolean v1, v0, Landroidx/media3/exoplayer/d;->H0:Z

    .line 1291
    .line 1292
    invoke-virtual {v10}, Landroidx/media3/exoplayer/g;->a()LI3/d0;

    .line 1293
    .line 1294
    .line 1295
    move-result-object v11

    .line 1296
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1297
    .line 1298
    .line 1299
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1300
    .line 1301
    iget-object v1, v1, LI3/s0;->b:LR3/v$b;

    .line 1302
    .line 1303
    iget-object v1, v1, LR3/v$b;->a:Ljava/lang/Object;

    .line 1304
    .line 1305
    iget-object v2, v11, LI3/d0;->g:LI3/e0;

    .line 1306
    .line 1307
    iget-object v2, v2, LI3/e0;->a:LR3/v$b;

    .line 1308
    .line 1309
    iget-object v2, v2, LR3/v$b;->a:Ljava/lang/Object;

    .line 1310
    .line 1311
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1312
    .line 1313
    .line 1314
    move-result v1

    .line 1315
    if-eqz v1, :cond_49

    .line 1316
    .line 1317
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1318
    .line 1319
    iget-object v1, v1, LI3/s0;->b:LR3/v$b;

    .line 1320
    .line 1321
    iget v2, v1, LR3/v$b;->b:I

    .line 1322
    .line 1323
    const/4 v3, -0x1

    .line 1324
    if-ne v2, v3, :cond_49

    .line 1325
    .line 1326
    iget-object v2, v11, LI3/d0;->g:LI3/e0;

    .line 1327
    .line 1328
    iget-object v2, v2, LI3/e0;->a:LR3/v$b;

    .line 1329
    .line 1330
    iget v4, v2, LR3/v$b;->b:I

    .line 1331
    .line 1332
    if-ne v4, v3, :cond_49

    .line 1333
    .line 1334
    iget v1, v1, LR3/v$b;->e:I

    .line 1335
    .line 1336
    iget v2, v2, LR3/v$b;->e:I

    .line 1337
    .line 1338
    if-eq v1, v2, :cond_49

    .line 1339
    .line 1340
    const/4 v1, 0x1

    .line 1341
    goto :goto_27

    .line 1342
    :cond_49
    const/4 v1, 0x0

    .line 1343
    :goto_27
    iget-object v2, v11, LI3/d0;->g:LI3/e0;

    .line 1344
    .line 1345
    move v3, v1

    .line 1346
    iget-object v1, v2, LI3/e0;->a:LR3/v$b;

    .line 1347
    .line 1348
    iget-wide v4, v2, LI3/e0;->b:J

    .line 1349
    .line 1350
    iget-wide v6, v2, LI3/e0;->d:J

    .line 1351
    .line 1352
    const/16 v20, 0x1

    .line 1353
    .line 1354
    xor-int/lit8 v8, v3, 0x1

    .line 1355
    .line 1356
    const/4 v9, 0x0

    .line 1357
    move-wide v2, v4

    .line 1358
    move-wide v4, v6

    .line 1359
    move-wide v6, v2

    .line 1360
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/exoplayer/d;->y(LR3/v$b;JJJZI)LI3/s0;

    .line 1361
    .line 1362
    .line 1363
    move-result-object v1

    .line 1364
    iput-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1365
    .line 1366
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->P()V

    .line 1367
    .line 1368
    .line 1369
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->B0()V

    .line 1370
    .line 1371
    .line 1372
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->f()Z

    .line 1373
    .line 1374
    .line 1375
    move-result v1

    .line 1376
    iget-object v2, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 1377
    .line 1378
    if-eqz v1, :cond_50

    .line 1379
    .line 1380
    iget-object v1, v10, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 1381
    .line 1382
    if-ne v11, v1, :cond_50

    .line 1383
    .line 1384
    array-length v1, v2

    .line 1385
    const/4 v3, 0x0

    .line 1386
    :goto_28
    if-ge v3, v1, :cond_50

    .line 1387
    .line 1388
    aget-object v4, v2, v3

    .line 1389
    .line 1390
    iget v5, v4, LI3/x0;->d:I

    .line 1391
    .line 1392
    const/4 v7, 0x3

    .line 1393
    const/4 v6, 0x4

    .line 1394
    if-eq v5, v7, :cond_4a

    .line 1395
    .line 1396
    if-ne v5, v6, :cond_4b

    .line 1397
    .line 1398
    :cond_4a
    const/4 v7, 0x2

    .line 1399
    const/4 v8, 0x0

    .line 1400
    goto :goto_29

    .line 1401
    :cond_4b
    const/4 v7, 0x2

    .line 1402
    if-ne v5, v7, :cond_4c

    .line 1403
    .line 1404
    const/4 v8, 0x0

    .line 1405
    iput v8, v4, LI3/x0;->d:I

    .line 1406
    .line 1407
    goto :goto_2d

    .line 1408
    :cond_4c
    const/4 v8, 0x0

    .line 1409
    goto :goto_2d

    .line 1410
    :goto_29
    if-ne v5, v6, :cond_4d

    .line 1411
    .line 1412
    move/from16 v5, v20

    .line 1413
    .line 1414
    goto :goto_2a

    .line 1415
    :cond_4d
    move v5, v8

    .line 1416
    :goto_2a
    iget-object v6, v4, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 1417
    .line 1418
    iget-object v9, v4, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 1419
    .line 1420
    const/16 v11, 0x11

    .line 1421
    .line 1422
    if-eqz v5, :cond_4e

    .line 1423
    .line 1424
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1425
    .line 1426
    .line 1427
    invoke-interface {v9, v11, v6}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 1428
    .line 1429
    .line 1430
    goto :goto_2b

    .line 1431
    :cond_4e
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1432
    .line 1433
    .line 1434
    invoke-interface {v6, v11, v9}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V

    .line 1435
    .line 1436
    .line 1437
    :goto_2b
    iget v5, v4, LI3/x0;->d:I

    .line 1438
    .line 1439
    const/4 v6, 0x4

    .line 1440
    if-ne v5, v6, :cond_4f

    .line 1441
    .line 1442
    move v5, v8

    .line 1443
    goto :goto_2c

    .line 1444
    :cond_4f
    move/from16 v5, v20

    .line 1445
    .line 1446
    :goto_2c
    iput v5, v4, LI3/x0;->d:I

    .line 1447
    .line 1448
    :goto_2d
    add-int/lit8 v3, v3, 0x1

    .line 1449
    .line 1450
    goto :goto_28

    .line 1451
    :cond_50
    const/4 v6, 0x4

    .line 1452
    const/4 v7, 0x2

    .line 1453
    const/4 v8, 0x0

    .line 1454
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->k0:LI3/s0;

    .line 1455
    .line 1456
    iget v1, v1, LI3/s0;->e:I

    .line 1457
    .line 1458
    const/4 v3, 0x3

    .line 1459
    if-ne v1, v3, :cond_51

    .line 1460
    .line 1461
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d;->t0()V

    .line 1462
    .line 1463
    .line 1464
    :cond_51
    iget-object v1, v10, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 1465
    .line 1466
    iget-object v1, v1, LI3/d0;->o:LU3/w;

    .line 1467
    .line 1468
    move v4, v8

    .line 1469
    :goto_2e
    array-length v5, v2

    .line 1470
    if-ge v4, v5, :cond_56

    .line 1471
    .line 1472
    invoke-virtual {v1, v4}, LU3/w;->b(I)Z

    .line 1473
    .line 1474
    .line 1475
    move-result v5

    .line 1476
    if-nez v5, :cond_52

    .line 1477
    .line 1478
    goto :goto_30

    .line 1479
    :cond_52
    aget-object v5, v2, v4

    .line 1480
    .line 1481
    iget-object v9, v5, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 1482
    .line 1483
    invoke-static {v9}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 1484
    .line 1485
    .line 1486
    move-result v10

    .line 1487
    if-eqz v10, :cond_53

    .line 1488
    .line 1489
    invoke-interface {v9}, Landroidx/media3/exoplayer/j;->d()V

    .line 1490
    .line 1491
    .line 1492
    goto :goto_30

    .line 1493
    :cond_53
    iget-object v5, v5, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 1494
    .line 1495
    if-eqz v5, :cond_55

    .line 1496
    .line 1497
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->getState()I

    .line 1498
    .line 1499
    .line 1500
    move-result v9

    .line 1501
    if-eqz v9, :cond_54

    .line 1502
    .line 1503
    move/from16 v9, v20

    .line 1504
    .line 1505
    goto :goto_2f

    .line 1506
    :cond_54
    move v9, v8

    .line 1507
    :goto_2f
    if-eqz v9, :cond_55

    .line 1508
    .line 1509
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->d()V

    .line 1510
    .line 1511
    .line 1512
    :cond_55
    :goto_30
    add-int/lit8 v4, v4, 0x1

    .line 1513
    .line 1514
    goto :goto_2e

    .line 1515
    :cond_56
    move/from16 v1, v20

    .line 1516
    .line 1517
    goto/16 :goto_26

    .line 1518
    .line 1519
    :cond_57
    :goto_31
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->F0:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 1520
    .line 1521
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1522
    .line 1523
    .line 1524
    :cond_58
    :goto_32
    return-void
.end method
