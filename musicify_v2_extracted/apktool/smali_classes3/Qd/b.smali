.class public final LQd/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQd/a;
.implements LRe/Q;


# static fields
.field public static b:Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;


# instance fields
.field public final synthetic a:I


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x1

    iput v0, p0, LQd/b;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p0, 0x7

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 3
    invoke-static {v0, v0, v1, p0}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LQd/b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static c(LV0/g;)Landroid/graphics/BitmapShader;
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/BitmapShader;

    .line 2
    .line 3
    invoke-static {p0}, LV0/h;->a(LV0/O;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v1}, LV0/p;->a(I)Landroid/graphics/Shader$TileMode;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {v1}, LV0/p;->a(I)Landroid/graphics/Shader$TileMode;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, p0, v2, v1}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public static final d(JLz1/X;Loi/p;Lz0/n;I)V
    .locals 6

    .line 1
    const v0, -0x28d355e8

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    and-int/lit8 v0, p5, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p4, p0, p1}, Lz0/q;->f(J)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p5

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p5

    .line 24
    :goto_1
    and-int/lit8 v1, p5, 0x30

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p4, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr v0, v1

    .line 40
    :cond_3
    and-int/lit16 v1, p5, 0x180

    .line 41
    .line 42
    if-nez v1, :cond_5

    .line 43
    .line 44
    invoke-virtual {p4, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    const/16 v1, 0x100

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v1, 0x80

    .line 54
    .line 55
    :goto_3
    or-int/2addr v0, v1

    .line 56
    :cond_5
    and-int/lit16 v1, v0, 0x93

    .line 57
    .line 58
    const/16 v2, 0x92

    .line 59
    .line 60
    if-eq v1, v2, :cond_6

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    goto :goto_4

    .line 64
    :cond_6
    const/4 v1, 0x0

    .line 65
    :goto_4
    and-int/lit8 v2, v0, 0x1

    .line 66
    .line 67
    invoke-virtual {p4, v2, v1}, Lz0/q;->s(IZ)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_7

    .line 72
    .line 73
    sget-object v1, Lw0/S5;->a:Lz0/T;

    .line 74
    .line 75
    invoke-virtual {p4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Lz1/X;

    .line 80
    .line 81
    invoke-virtual {v2, p2}, Lz1/X;->d(Lz1/X;)Lz1/X;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    sget-object v3, Lw0/w0;->a:Lz0/T;

    .line 86
    .line 87
    new-instance v4, LV0/y;

    .line 88
    .line 89
    invoke-direct {v4, p0, p1}, LV0/y;-><init>(J)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v4}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v1, v2}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    filled-new-array {v3, v1}, [Lz0/P0;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    shr-int/lit8 v0, v0, 0x3

    .line 105
    .line 106
    and-int/lit8 v0, v0, 0x70

    .line 107
    .line 108
    const/16 v2, 0x8

    .line 109
    .line 110
    or-int/2addr v0, v2

    .line 111
    invoke-static {v1, p3, p4, v0}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 112
    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_7
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 116
    .line 117
    .line 118
    :goto_5
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 119
    .line 120
    .line 121
    move-result-object p4

    .line 122
    if-eqz p4, :cond_8

    .line 123
    .line 124
    new-instance v0, Lx0/n0;

    .line 125
    .line 126
    move-wide v1, p0

    .line 127
    move-object v3, p2

    .line 128
    move-object v4, p3

    .line 129
    move v5, p5

    .line 130
    invoke-direct/range {v0 .. v5}, Lx0/n0;-><init>(JLz1/X;Loi/p;I)V

    .line 131
    .line 132
    .line 133
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    .line 134
    .line 135
    :cond_8
    return-void
.end method

.method public static final e(FJLjava/util/ArrayList;Ljava/util/List;)Landroid/graphics/RadialGradient;
    .locals 7

    .line 1
    invoke-static {p3, p4}, LV0/o;->c(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/RadialGradient;

    .line 5
    .line 6
    const/16 v1, 0x20

    .line 7
    .line 8
    shr-long v1, p1, v1

    .line 9
    .line 10
    long-to-int v1, v1

    .line 11
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const-wide v2, 0xffffffffL

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    and-long/2addr p1, v2

    .line 21
    long-to-int p1, p1

    .line 22
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-static {p4}, LV0/o;->a(Ljava/util/List;)[I

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-static {p3, p4}, LV0/o;->b(Ljava/util/ArrayList;Ljava/util/List;)[F

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    const/4 p1, 0x0

    .line 35
    invoke-static {p1}, LV0/p;->a(I)Landroid/graphics/Shader$TileMode;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    move v3, p0

    .line 40
    invoke-direct/range {v0 .. v6}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public static f(LNh/a;LYh/a;LAh/b;LPh/d;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    move v1, v0

    .line 3
    :cond_0
    :goto_0
    iget-boolean v2, p3, LPh/d;->g:Z

    .line 4
    .line 5
    invoke-virtual {p0}, LNh/a;->poll()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    if-nez v3, :cond_1

    .line 10
    .line 11
    move v4, v0

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    const/4 v4, 0x0

    .line 14
    :goto_1
    iget-boolean v5, p3, LPh/d;->f:Z

    .line 15
    .line 16
    if-eqz v5, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, LNh/a;->clear()V

    .line 19
    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_2
    if-eqz v2, :cond_3

    .line 23
    .line 24
    if-eqz v4, :cond_3

    .line 25
    .line 26
    invoke-virtual {p1}, LYh/a;->b()V

    .line 27
    .line 28
    .line 29
    :goto_2
    if-eqz p2, :cond_4

    .line 30
    .line 31
    invoke-interface {p2}, LAh/b;->dispose()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_3
    if-eqz v4, :cond_5

    .line 36
    .line 37
    neg-int v1, v1

    .line 38
    iget-object v2, p3, LPh/d;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_0

    .line 45
    .line 46
    :cond_4
    return-void

    .line 47
    :cond_5
    iget-object v2, p3, LPh/d;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 50
    .line 51
    .line 52
    move-result-wide v4

    .line 53
    const-wide/16 v6, 0x0

    .line 54
    .line 55
    cmp-long v2, v4, v6

    .line 56
    .line 57
    if-eqz v2, :cond_6

    .line 58
    .line 59
    invoke-virtual {p3, p1, v3}, LPh/d;->r(LYh/a;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const-wide v2, 0x7fffffffffffffffL

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    cmp-long v2, v4, v2

    .line 68
    .line 69
    if-eqz v2, :cond_0

    .line 70
    .line 71
    iget-object v2, p3, LPh/d;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 72
    .line 73
    const-wide/16 v3, -0x1

    .line 74
    .line 75
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_6
    invoke-virtual {p0}, LNh/a;->clear()V

    .line 80
    .line 81
    .line 82
    if-eqz p2, :cond_7

    .line 83
    .line 84
    invoke-interface {p2}, LAh/b;->dispose()V

    .line 85
    .line 86
    .line 87
    :cond_7
    new-instance p0, LBh/c;

    .line 88
    .line 89
    const-string p2, "Could not emit value due to lack of requests"

    .line 90
    .line 91
    invoke-direct {p0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p0}, LYh/a;->onError(Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public static final g()Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;
    .locals 2

    .line 1
    const-class v0, Llb/b;

    .line 2
    .line 3
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    sget-object v1, LQd/b;->b:Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;

    .line 15
    .line 16
    invoke-direct {v1}, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v1, LQd/b;->b:Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    monitor-exit v0

    .line 27
    sget-object v0, LQd/b;->b:Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    const-string v0, "sModelDiscoveryInstance"

    .line 33
    .line 34
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    throw v0

    .line 39
    :goto_1
    monitor-exit v0

    .line 40
    throw v1
.end method

.method public static h(LO0/i;Li1/b;)LO0/i;
    .locals 1

    .line 1
    new-instance v0, Li1/r;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Li1/r;-><init>(Li1/b;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 0

    .line 1
    iget p0, p0, LQd/b;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->a0()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/g5;->b:Lcom/google/android/gms/internal/measurement/g5;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/g5;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lcom/google/android/gms/internal/measurement/j5;

    .line 26
    .line 27
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/j5;->a()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public b()J
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
