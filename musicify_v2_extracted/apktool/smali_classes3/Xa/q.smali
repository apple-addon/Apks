.class public final LXa/q;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LXa/q;

.field public static final b:LQj/y0;

.field public static volatile c:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

.field public static final d:LQj/l0;

.field public static final e:LQj/l0;

.field public static final f:LZj/c;

.field public static volatile g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LXa/q;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LXa/q;->a:LXa/q;

    .line 7
    .line 8
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v0, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {v1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sput-object v2, LXa/q;->b:LQj/y0;

    .line 30
    .line 31
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    sput-object v3, LXa/q;->d:LQj/l0;

    .line 36
    .line 37
    new-instance v3, LXa/q$b;

    .line 38
    .line 39
    invoke-direct {v3, v2}, LXa/q$b;-><init>(LQj/y0;)V

    .line 40
    .line 41
    .line 42
    sget-object v2, LQj/u0$a;->a:LE5/c;

    .line 43
    .line 44
    invoke-static {v3, v0, v2, v1}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sput-object v2, LXa/q;->e:LQj/l0;

    .line 49
    .line 50
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    sput-object v2, LXa/q;->f:LZj/c;

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    sput-boolean v2, LXa/q;->g:Z

    .line 58
    .line 59
    new-instance v2, LXa/q$a;

    .line 60
    .line 61
    const/4 v3, 0x2

    .line 62
    invoke-direct {v2, v3, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    const/4 v3, 0x3

    .line 66
    invoke-static {v0, v1, v1, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public static final a(Lcom/apple/android/music/storeapi/model/UserProfile;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->isOnBoarded()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ne v2, v1, :cond_0

    .line 10
    .line 11
    move v2, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v2, v0

    .line 14
    :goto_0
    sget-object v3, LXa/q;->a:LXa/q;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lja/T0;->i()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eq v2, v3, :cond_1

    .line 24
    .line 25
    move v3, v1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v3, v0

    .line 28
    :goto_1
    invoke-static {v2}, Lja/T0;->m(Z)V

    .line 29
    .line 30
    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    new-instance v2, LP9/a;

    .line 34
    .line 35
    sget-object v3, Lcom/apple/android/music/viewmodel/e;->SOCIAL_ONBOARDED_CHANGED:Lcom/apple/android/music/viewmodel/e;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-direct {v2, v3, v4}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v2}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    if-eqz p0, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-lez v2, :cond_3

    .line 57
    .line 58
    move v2, v1

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    move v2, v0

    .line 61
    :goto_2
    invoke-static {v2}, Lja/T0;->l(Z)V

    .line 62
    .line 63
    .line 64
    if-eqz p0, :cond_4

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->isOnboardingBlocked()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-ne v2, v1, :cond_4

    .line 71
    .line 72
    move v0, v1

    .line 73
    :cond_4
    invoke-static {v0}, Lja/T0;->k(Z)V

    .line 74
    .line 75
    .line 76
    sput-boolean v1, LXa/q;->g:Z

    .line 77
    .line 78
    if-eqz p0, :cond_5

    .line 79
    .line 80
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {v0, p0}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->addProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    return-void
.end method

.method public static d(Ljava/util/Map;Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    new-instance v1, LXa/w;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, LXa/w;-><init>(Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public final b(ZLkotlin/coroutines/Continuation;)Ljava/io/Serializable;
    .locals 6

    .line 1
    instance-of v0, p2, LXa/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LXa/s;

    .line 7
    .line 8
    iget v1, v0, LXa/s;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LXa/s;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LXa/s;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LXa/s;-><init>(LXa/q;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LXa/s;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LXa/s;->e:I

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x1

    .line 33
    const/4 v4, 0x0

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v3, :cond_2

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LXa/s;->b:LZj/a;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_3

    .line 46
    :catchall_0
    move-exception p0

    .line 47
    goto :goto_4

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-boolean p1, v0, LXa/s;->a:Z

    .line 57
    .line 58
    iget-object v1, v0, LXa/s;->b:LZj/a;

    .line 59
    .line 60
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    move-object p0, v1

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget-object p0, LXa/q;->f:LZj/c;

    .line 69
    .line 70
    iput-object p0, v0, LXa/s;->b:LZj/a;

    .line 71
    .line 72
    iput-boolean p1, v0, LXa/s;->a:Z

    .line 73
    .line 74
    iput v3, v0, LXa/s;->e:I

    .line 75
    .line 76
    invoke-virtual {p0, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-ne v1, p2, :cond_4

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    :goto_1
    :try_start_1
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 84
    .line 85
    sget-object v1, LXj/b;->b:LXj/b;

    .line 86
    .line 87
    new-instance v3, LXa/u;

    .line 88
    .line 89
    invoke-direct {v3, p1, v4}, LXa/u;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 90
    .line 91
    .line 92
    iput-object p0, v0, LXa/s;->b:LZj/a;

    .line 93
    .line 94
    iput v2, v0, LXa/s;->e:I

    .line 95
    .line 96
    invoke-static {v1, v3, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 100
    if-ne p1, p2, :cond_5

    .line 101
    .line 102
    :goto_2
    return-object p2

    .line 103
    :cond_5
    move-object v5, p1

    .line 104
    move-object p1, p0

    .line 105
    move-object p0, v5

    .line 106
    :goto_3
    :try_start_2
    check-cast p0, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    .line 108
    invoke-interface {p1, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    return-object p0

    .line 112
    :catchall_1
    move-exception p1

    .line 113
    move-object v5, p1

    .line 114
    move-object p1, p0

    .line 115
    move-object p0, v5

    .line 116
    :goto_4
    invoke-interface {p1, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    throw p0
.end method

.method public final c(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LXa/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LXa/v;

    .line 7
    .line 8
    iget v1, v0, LXa/v;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LXa/v;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LXa/v;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LXa/v;-><init>(LXa/q;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LXa/v;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LXa/v;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LXa/v;->a:LXa/q;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :try_start_1
    iput-object p0, v0, LXa/v;->a:LXa/q;

    .line 54
    .line 55
    iput v3, v0, LXa/v;->d:I

    .line 56
    .line 57
    invoke-virtual {p0, v3, v0}, LXa/q;->b(ZLkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 58
    .line 59
    .line 60
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 61
    if-ne p0, v1, :cond_3

    .line 62
    .line 63
    return-object v1

    .line 64
    :catch_0
    move-exception p0

    .line 65
    goto :goto_2

    .line 66
    :catch_1
    new-instance p1, LV/b0;

    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    invoke-direct {p1, v0}, LV/b0;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :goto_2
    throw p0
.end method
