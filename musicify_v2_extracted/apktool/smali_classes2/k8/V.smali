.class public final Lk8/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;
.implements LRe/Q;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lk8/V;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LFe/a;)V
    .locals 0

    const/4 p1, 0x2

    iput p1, p0, Lk8/V;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final b(LZf/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-static {p0}, LT1/b;->r(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v1, LNj/l;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v1, v0, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    new-instance p1, LN5/x;

    .line 23
    .line 24
    invoke-direct {p1, p0, v1, v0}, LN5/x;-><init>(LZf/q;LNj/l;I)V

    .line 25
    .line 26
    .line 27
    sget-object v0, LT1/d;->INSTANCE:LT1/d;

    .line 28
    .line 29
    invoke-interface {p0, p1, v0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 30
    .line 31
    .line 32
    new-instance p1, LT1/e;

    .line 33
    .line 34
    invoke-direct {p1, p0}, LT1/e;-><init>(LZf/q;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p1}, LNj/l;->u(Loi/l;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, LNj/l;->r()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 45
    .line 46
    return-object p0

    .line 47
    :catch_0
    move-exception p0

    .line 48
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-eqz p0, :cond_1

    .line 53
    .line 54
    throw p0

    .line 55
    :cond_1
    new-instance p0, Lai/i;

    .line 56
    .line 57
    invoke-direct {p0}, Lai/i;-><init>()V

    .line 58
    .line 59
    .line 60
    const-class p1, Lkotlin/jvm/internal/l;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->k(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0
.end method

.method public static final c(Lz0/o1;Lz0/c;I)V
    .locals 2

    .line 1
    :goto_0
    iget v0, p0, Lz0/o1;->v:I

    .line 2
    .line 3
    if-le p2, v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lz0/o1;->u:I

    .line 6
    .line 7
    if-lt p2, v1, :cond_1

    .line 8
    .line 9
    :cond_0
    if-nez v0, :cond_2

    .line 10
    .line 11
    if-nez p2, :cond_2

    .line 12
    .line 13
    :cond_1
    return-void

    .line 14
    :cond_2
    invoke-virtual {p0}, Lz0/o1;->O()V

    .line 15
    .line 16
    .line 17
    iget v0, p0, Lz0/o1;->v:I

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lz0/o1;->y(I)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    invoke-interface {p1}, Lz0/c;->l()V

    .line 26
    .line 27
    .line 28
    :cond_3
    invoke-virtual {p0}, Lz0/o1;->j()V

    .line 29
    .line 30
    .line 31
    goto :goto_0
.end method

.method public static final d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "requestKey"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p2, p0}, Landroidx/fragment/app/G;->g0(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static final e(Landroidx/fragment/app/o;Ljava/lang/String;Loi/p;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/g;

    .line 6
    .line 7
    const/4 v2, 0x4

    .line 8
    invoke-direct {v1, p2, v2}, LJ3/g;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1, p0, v1}, Landroidx/fragment/app/G;->h0(Ljava/lang/String;Landroidx/lifecycle/C;Landroidx/fragment/app/M;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static final f(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LNj/u0;->i(Lei/e;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    instance-of v1, p0, LUj/g;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    check-cast p0, LUj/g;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    if-nez p0, :cond_1

    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    goto/16 :goto_6

    .line 25
    .line 26
    :cond_1
    iget-object v1, p0, LUj/g;->d:LNj/C;

    .line 27
    .line 28
    invoke-static {v1, v0}, LUj/h;->c(LNj/C;Lei/e;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    iput-object v2, p0, LUj/g;->f:Ljava/lang/Object;

    .line 38
    .line 39
    iput v3, p0, LNj/W;->c:I

    .line 40
    .line 41
    invoke-virtual {v1, v0, p0}, LNj/C;->l0(Lei/e;Ljava/lang/Runnable;)V

    .line 42
    .line 43
    .line 44
    goto :goto_5

    .line 45
    :cond_2
    new-instance v2, LNj/X0;

    .line 46
    .line 47
    invoke-direct {v2}, LNj/X0;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    iput-object v4, p0, LUj/g;->f:Ljava/lang/Object;

    .line 57
    .line 58
    iput v3, p0, LNj/W;->c:I

    .line 59
    .line 60
    invoke-virtual {v1, v0, p0}, LNj/C;->l0(Lei/e;Ljava/lang/Runnable;)V

    .line 61
    .line 62
    .line 63
    iget-boolean v0, v2, LNj/X0;->a:Z

    .line 64
    .line 65
    if-eqz v0, :cond_8

    .line 66
    .line 67
    invoke-static {}, LNj/N0;->a()LNj/e0;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iget-object v1, v0, LNj/e0;->d:Lbi/l;

    .line 72
    .line 73
    if-eqz v1, :cond_3

    .line 74
    .line 75
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    move v1, v3

    .line 81
    :goto_1
    if-eqz v1, :cond_4

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    iget-wide v1, v0, LNj/e0;->b:J

    .line 85
    .line 86
    const-wide v5, 0x100000000L

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    cmp-long v1, v1, v5

    .line 92
    .line 93
    if-ltz v1, :cond_5

    .line 94
    .line 95
    move v1, v3

    .line 96
    goto :goto_2

    .line 97
    :cond_5
    const/4 v1, 0x0

    .line 98
    :goto_2
    if-eqz v1, :cond_6

    .line 99
    .line 100
    iput-object v4, p0, LUj/g;->f:Ljava/lang/Object;

    .line 101
    .line 102
    iput v3, p0, LNj/W;->c:I

    .line 103
    .line 104
    invoke-virtual {v0, p0}, LNj/e0;->A0(LNj/W;)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 108
    .line 109
    goto :goto_6

    .line 110
    :cond_6
    invoke-virtual {v0, v3}, LNj/e0;->D0(Z)V

    .line 111
    .line 112
    .line 113
    :try_start_0
    invoke-virtual {p0}, LNj/W;->run()V

    .line 114
    .line 115
    .line 116
    :cond_7
    invoke-virtual {v0}, LNj/e0;->M0()Z

    .line 117
    .line 118
    .line 119
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 120
    if-nez v1, :cond_7

    .line 121
    .line 122
    :goto_3
    invoke-virtual {v0, v3}, LNj/e0;->z0(Z)V

    .line 123
    .line 124
    .line 125
    goto :goto_4

    .line 126
    :catchall_0
    move-exception v1

    .line 127
    :try_start_1
    invoke-virtual {p0, v1}, LNj/W;->i(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 128
    .line 129
    .line 130
    goto :goto_3

    .line 131
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :catchall_1
    move-exception p0

    .line 135
    invoke-virtual {v0, v3}, LNj/e0;->z0(Z)V

    .line 136
    .line 137
    .line 138
    throw p0

    .line 139
    :cond_8
    :goto_5
    sget-object p0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 140
    .line 141
    :goto_6
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 142
    .line 143
    if-ne p0, v0, :cond_9

    .line 144
    .line 145
    return-object p0

    .line 146
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 0

    .line 1
    iget p0, p0, Lk8/V;->a:I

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
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->g0()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/L5;->b:Lcom/google/android/gms/internal/measurement/L5;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L5;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lcom/google/android/gms/internal/measurement/P5;

    .line 26
    .line 27
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/P5;->e()Z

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
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, LFe/g;

    .line 2
    .line 3
    check-cast p2, LVe/l;

    .line 4
    .line 5
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LFe/e;

    .line 10
    .line 11
    new-instance p1, LFe/h;

    .line 12
    .line 13
    invoke-direct {p1, p2}, LFe/h;-><init>(LVe/l;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const-string v0, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService"

    .line 21
    .line 22
    invoke-virtual {p2, v0}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget v0, LFe/d;->a:I

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :try_start_0
    iget-object p0, p0, LFe/e;->f:Landroid/os/IBinder;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-interface {p0, v1, p2, p1, v0}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/os/Parcel;->readException()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/os/Parcel;->recycle()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    invoke-virtual {p2}, Landroid/os/Parcel;->recycle()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    .line 56
    .line 57
    .line 58
    throw p0
.end method
