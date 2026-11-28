.class public abstract Lmc/h;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LUj/d;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v1, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lmc/h$a;

    .line 17
    .line 18
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 19
    .line 20
    invoke-direct {v1, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lmc/h;->a:LUj/d;

    .line 32
    .line 33
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lmc/h;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 39
    .line 40
    return-void
.end method

.method public static g(Lmc/h;[I)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    array-length v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 9
    .line 10
    array-length v1, p1

    .line 11
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 12
    .line 13
    .line 14
    array-length v1, p1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_2

    .line 17
    .line 18
    aget v3, p1, v2

    .line 19
    .line 20
    new-instance v4, LSb/w1;

    .line 21
    .line 22
    const/16 v5, 0xb

    .line 23
    .line 24
    invoke-direct {v4, v0, v5}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    iget-object v5, p0, Lmc/h;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 28
    .line 29
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-virtual {v5, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    check-cast v6, LNj/r0;

    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    if-eqz v6, :cond_1

    .line 41
    .line 42
    invoke-interface {v6, v7}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    new-instance v6, Lmc/d;

    .line 46
    .line 47
    invoke-direct {v6, v3, p0, v4, v7}, Lmc/d;-><init>(ILmc/h;LSb/w1;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    const/4 v4, 0x3

    .line 51
    iget-object v8, p0, Lmc/h;->a:LUj/d;

    .line 52
    .line 53
    invoke-static {v8, v7, v7, v6, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v5, v6, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    new-instance v5, LU5/o;

    .line 65
    .line 66
    const/4 v6, 0x1

    .line 67
    invoke-direct {v5, v3, v6, p0}, LU5/o;-><init>(IILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4, v5}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 71
    .line 72
    .line 73
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    :goto_1
    return-void
.end method


# virtual methods
.method public final a(ILgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p2, Lmc/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lmc/b;

    .line 7
    .line 8
    iget v1, v0, Lmc/b;->d:I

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
    iput v1, v0, Lmc/b;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lmc/b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lmc/b;-><init>(Lmc/h;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lmc/b;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lmc/b;->d:I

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
    iget-object p0, v0, Lmc/b;->a:Lmc/h;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :try_start_1
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 56
    .line 57
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    new-instance v2, LZ2/j0;

    .line 62
    .line 63
    invoke-direct {v2, p2}, LZ2/j0;-><init>(Landroid/content/Context;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, p1}, LZ2/j0;->c(I)LZ2/i;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p0, v0, Lmc/b;->a:Lmc/h;

    .line 71
    .line 72
    iput v3, v0, Lmc/b;->d:I

    .line 73
    .line 74
    invoke-static {p2, p1, v0}, Lni/a;->g(Landroid/content/Context;LX2/r;Lgi/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-ne p2, v1, :cond_3

    .line 79
    .line 80
    return-object v1

    .line 81
    :cond_3
    :goto_1
    check-cast p2, LO2/e;

    .line 82
    .line 83
    invoke-virtual {p0}, Lmc/h;->c()LO2/e$a;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p2, p1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {p1}, Lx9/a2;->a(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    .line 96
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 97
    return-object p0

    .line 98
    :goto_2
    instance-of p2, p1, Ljava/util/concurrent/CancellationException;

    .line 99
    .line 100
    if-nez p2, :cond_4

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    const/4 p0, 0x0

    .line 106
    return-object p0

    .line 107
    :cond_4
    throw p1
.end method

.method public final b(ILgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lmc/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lmc/c;

    .line 7
    .line 8
    iget v1, v0, Lmc/c;->d:I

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
    iput v1, v0, Lmc/c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lmc/c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lmc/c;-><init>(Lmc/h;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lmc/c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lmc/c;->d:I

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
    iget-object p0, v0, Lmc/c;->a:Lmc/h;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :try_start_1
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 56
    .line 57
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    new-instance v2, LZ2/j0;

    .line 62
    .line 63
    invoke-direct {v2, p2}, LZ2/j0;-><init>(Landroid/content/Context;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, p1}, LZ2/j0;->c(I)LZ2/i;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p0, v0, Lmc/c;->a:Lmc/h;

    .line 71
    .line 72
    iput v3, v0, Lmc/c;->d:I

    .line 73
    .line 74
    invoke-static {p2, p1, v0}, Lni/a;->g(Landroid/content/Context;LX2/r;Lgi/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-ne p2, v1, :cond_3

    .line 79
    .line 80
    return-object v1

    .line 81
    :cond_3
    :goto_1
    check-cast p2, LO2/e;

    .line 82
    .line 83
    invoke-virtual {p0}, Lmc/h;->d()LO2/e$a;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p2, p1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Ljava/lang/String;

    .line 92
    .line 93
    if-eqz p1, :cond_4

    .line 94
    .line 95
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 99
    if-nez p0, :cond_4

    .line 100
    .line 101
    return-object p1

    .line 102
    :goto_2
    instance-of p2, p1, Ljava/util/concurrent/CancellationException;

    .line 103
    .line 104
    if-nez p2, :cond_5

    .line 105
    .line 106
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    :cond_4
    const/4 p0, 0x0

    .line 110
    return-object p0

    .line 111
    :cond_5
    throw p1
.end method

.method public abstract c()LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract d()LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract e()LZ2/f0;
.end method

.method public abstract f(Ljava/lang/String;Lmc/d;)Ljava/lang/Object;
.end method

.method public abstract h(I)Ljava/lang/String;
.end method

.method public final i(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p4, Lmc/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lmc/e;

    .line 7
    .line 8
    iget v1, v0, Lmc/e;->g:I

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
    iput v1, v0, Lmc/e;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lmc/e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lmc/e;-><init>(Lmc/h;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lmc/e;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lmc/e;->g:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lmc/e;->a:Lmc/h;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_4

    .line 46
    :catch_0
    move-exception p1

    .line 47
    goto :goto_3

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
    iget p1, v0, Lmc/e;->d:I

    .line 57
    .line 58
    iget-object p0, v0, Lmc/e;->c:LZ2/i;

    .line 59
    .line 60
    iget-object p2, v0, Lmc/e;->b:Landroid/content/Context;

    .line 61
    .line 62
    iget-object p3, v0, Lmc/e;->a:Lmc/h;

    .line 63
    .line 64
    :try_start_1
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 65
    .line 66
    .line 67
    move-object v2, p0

    .line 68
    move-object p0, p3

    .line 69
    goto :goto_1

    .line 70
    :catch_1
    move-exception p1

    .line 71
    move-object p0, p3

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :try_start_2
    sget-object p4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 77
    .line 78
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object p4

    .line 82
    new-instance v2, LZ2/j0;

    .line 83
    .line 84
    invoke-direct {v2, p4}, LZ2/j0;-><init>(Landroid/content/Context;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, p1}, LZ2/j0;->c(I)LZ2/i;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    new-instance v6, Lmc/f;

    .line 92
    .line 93
    invoke-direct {v6, p2, p3, p0, v5}, Lmc/f;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lmc/h;Lkotlin/coroutines/Continuation;)V

    .line 94
    .line 95
    .line 96
    iput-object p0, v0, Lmc/e;->a:Lmc/h;

    .line 97
    .line 98
    iput-object p4, v0, Lmc/e;->b:Landroid/content/Context;

    .line 99
    .line 100
    iput-object v2, v0, Lmc/e;->c:LZ2/i;

    .line 101
    .line 102
    iput p1, v0, Lmc/e;->d:I

    .line 103
    .line 104
    iput v4, v0, Lmc/e;->g:I

    .line 105
    .line 106
    invoke-static {p4, v2, v6, v0}, Lni/a;->l(Landroid/content/Context;LX2/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    if-ne p2, v1, :cond_4

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    move-object p2, p4

    .line 114
    :goto_1
    sget-object p3, LNj/Y;->a:LXj/c;

    .line 115
    .line 116
    new-instance p4, Lmc/g;

    .line 117
    .line 118
    invoke-direct {p4, p0, p2, v2, v5}, Lmc/g;-><init>(Lmc/h;Landroid/content/Context;LX2/r;Lkotlin/coroutines/Continuation;)V

    .line 119
    .line 120
    .line 121
    iput-object p0, v0, Lmc/e;->a:Lmc/h;

    .line 122
    .line 123
    iput-object v5, v0, Lmc/e;->b:Landroid/content/Context;

    .line 124
    .line 125
    iput-object v5, v0, Lmc/e;->c:LZ2/i;

    .line 126
    .line 127
    iput p1, v0, Lmc/e;->d:I

    .line 128
    .line 129
    iput v3, v0, Lmc/e;->g:I

    .line 130
    .line 131
    invoke-static {p3, p4, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 135
    if-ne p0, v1, :cond_5

    .line 136
    .line 137
    :goto_2
    return-object v1

    .line 138
    :goto_3
    instance-of p2, p1, Ljava/util/concurrent/CancellationException;

    .line 139
    .line 140
    if-nez p2, :cond_6

    .line 141
    .line 142
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    .line 144
    .line 145
    :cond_5
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    return-object p0

    .line 148
    :cond_6
    throw p1
.end method
