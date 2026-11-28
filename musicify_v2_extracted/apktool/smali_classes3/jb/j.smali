.class public final Ljb/j;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljb/j$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;

.field public c:Lei/e;

.field public final d:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Ljb/j;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Ljb/j;->a:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;

    .line 13
    .line 14
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Ljb/j;->b:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;

    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Ljb/j;->d:Ljava/util/ArrayList;

    .line 25
    .line 26
    sget-object v0, Ljb/i;->a:Ljb/i;

    .line 27
    .line 28
    new-instance v1, LA3/a;

    .line 29
    .line 30
    const/4 v2, 0x5

    .line 31
    invoke-direct {v1, p0, v2}, LA3/a;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget-object p0, Ljb/i;->b:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a(Llb/b$a;Ljb/j$a;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->Companion:Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;->fromCurrent()Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v0, p0, Ljb/j;->b:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;

    .line 9
    .line 10
    invoke-virtual {v0, v3}, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;->bagForKey(Lcom/apple/android/music/storeapi/modelprivate/BagKey;)LNj/r;

    .line 11
    .line 12
    .line 13
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    :try_start_1
    invoke-interface {v0}, LNj/r0;->z()Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-ne v4, v2, :cond_0

    .line 23
    .line 24
    invoke-interface {v0}, LNj/N;->c()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/apple/android/music/storeapi/model/Bag;

    .line 29
    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Bag;->expired()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-ne v4, v2, :cond_0

    .line 37
    .line 38
    sget-object v4, Llb/b$a;->AllowsExpiredBag:Llb/b$a;

    .line 39
    .line 40
    if-eq p1, v4, :cond_0

    .line 41
    .line 42
    move-object v0, v1

    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    move-object p1, v0

    .line 46
    move-object v1, p0

    .line 47
    goto :goto_4

    .line 48
    :cond_0
    :goto_0
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-interface {v0}, LNj/r0;->z()Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-ne v4, v2, :cond_1

    .line 55
    .line 56
    invoke-interface {v0}, LNj/N;->c()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Lcom/apple/android/music/storeapi/model/Bag;

    .line 61
    .line 62
    if-eqz v4, :cond_1

    .line 63
    .line 64
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Bag;->expired()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-ne v4, v2, :cond_1

    .line 69
    .line 70
    sget-object v4, Llb/b$a;->None:Llb/b$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    .line 72
    :cond_1
    :try_start_2
    sget-object v4, Llb/b$a;->IgnoresCache:Llb/b$a;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 73
    .line 74
    if-ne p1, v4, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    move-object v1, v0

    .line 78
    :goto_1
    if-nez v1, :cond_3

    .line 79
    .line 80
    :try_start_3
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    invoke-interface {p3}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iput-object v0, p0, Ljb/j;->c:Lei/e;

    .line 88
    .line 89
    new-instance v1, LNj/s;

    .line 90
    .line 91
    invoke-direct {v1}, LNj/s;-><init>()V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Ljb/j;->b:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;

    .line 95
    .line 96
    invoke-virtual {v0, v1, v3}, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;->cacheBag(LNj/r;Lcom/apple/android/music/storeapi/modelprivate/BagKey;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 97
    .line 98
    .line 99
    :goto_2
    move v0, v2

    .line 100
    move-object v2, v1

    .line 101
    goto :goto_3

    .line 102
    :cond_3
    const/4 v2, 0x0

    .line 103
    goto :goto_2

    .line 104
    :goto_3
    :try_start_4
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 105
    .line 106
    monitor-exit p0

    .line 107
    if-eqz v0, :cond_4

    .line 108
    .line 109
    move-object v1, p0

    .line 110
    move-object v4, p1

    .line 111
    move-object v5, p2

    .line 112
    move-object v6, p3

    .line 113
    invoke-virtual/range {v1 .. v6}, Ljb/j;->c(LNj/r;Lcom/apple/android/music/storeapi/modelprivate/BagKey;Llb/b$a;Ljb/j$a;Lgi/c;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :cond_4
    move-object v1, p0

    .line 119
    move-object v6, p3

    .line 120
    invoke-virtual {v1, v2, v6}, Ljb/j;->b(LNj/r;Lgi/c;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0

    .line 125
    :catchall_1
    move-exception v0

    .line 126
    move-object v1, p0

    .line 127
    move-object p1, v0

    .line 128
    :goto_4
    monitor-exit v1

    .line 129
    throw p1
.end method

.method public final b(LNj/r;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, Ljb/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Ljb/l;

    .line 7
    .line 8
    iget v1, v0, Ljb/l;->e:I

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
    iput v1, v0, Ljb/l;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Ljb/l;-><init>(Ljb/j;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Ljb/l;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ljb/l;->e:I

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
    iget-boolean p0, v0, Ljb/l;->b:Z

    .line 37
    .line 38
    iget-object p1, v0, Ljb/l;->a:Ljb/j;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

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
    invoke-interface {p1}, LNj/r0;->z()Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    iput-object p0, v0, Ljb/l;->a:Ljb/j;

    .line 60
    .line 61
    iput-boolean p2, v0, Ljb/l;->b:Z

    .line 62
    .line 63
    iput v3, v0, Ljb/l;->e:I

    .line 64
    .line 65
    invoke-interface {p1, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v1, :cond_3

    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_3
    move-object v4, p1

    .line 73
    move-object p1, p0

    .line 74
    move p0, p2

    .line 75
    move-object p2, v4

    .line 76
    :goto_1
    check-cast p2, Lcom/apple/android/music/storeapi/model/Bag;

    .line 77
    .line 78
    if-eqz p0, :cond_4

    .line 79
    .line 80
    sget-object v0, Lcom/apple/android/music/storeapi/model/Bag$Source;->Cache:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    sget-object v0, Lcom/apple/android/music/storeapi/model/Bag$Source;->NetworkInFlight:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 84
    .line 85
    :goto_2
    invoke-virtual {p2, v0}, Lcom/apple/android/music/storeapi/model/Bag;->setSource(Lcom/apple/android/music/storeapi/model/Bag$Source;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p1, Ljb/j;->a:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/Bag;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    if-eqz p0, :cond_5

    .line 94
    .line 95
    :cond_5
    return-object p2
.end method

.method public final c(LNj/r;Lcom/apple/android/music/storeapi/modelprivate/BagKey;Llb/b$a;Ljb/j$a;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p5, Ljb/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Ljb/m;

    .line 7
    .line 8
    iget v1, v0, Ljb/m;->f:I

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
    iput v1, v0, Ljb/m;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, Ljb/m;-><init>(Ljb/j;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, Ljb/m;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ljb/m;->f:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p2, v0, Ljb/m;->c:Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 40
    .line 41
    iget-object p1, v0, Ljb/m;->b:LNj/r;

    .line 42
    .line 43
    iget-object p0, v0, Ljb/m;->a:Ljb/j;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_3

    .line 49
    :catch_0
    move-exception p3

    .line 50
    goto/16 :goto_6

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-object p2, v0, Ljb/m;->c:Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 61
    .line 62
    iget-object p1, v0, Ljb/m;->b:LNj/r;

    .line 63
    .line 64
    iget-object p0, v0, Ljb/m;->a:Ljb/j;

    .line 65
    .line 66
    :try_start_1
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :try_start_2
    sget-object p5, Ljb/j$a;->V1:Ljb/j$a;

    .line 74
    .line 75
    if-ne p4, p5, :cond_5

    .line 76
    .line 77
    sget-object p3, Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi;->Companion:Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi$Companion;

    .line 78
    .line 79
    iput-object p0, v0, Ljb/m;->a:Ljb/j;

    .line 80
    .line 81
    iput-object p1, v0, Ljb/m;->b:LNj/r;

    .line 82
    .line 83
    iput-object p2, v0, Ljb/m;->c:Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 84
    .line 85
    iput v4, v0, Ljb/m;->f:I

    .line 86
    .line 87
    invoke-static {v0}, LHb/e;->b(Lgi/c;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p5

    .line 91
    if-ne p5, v1, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    :goto_1
    check-cast p5, Lcom/apple/android/music/storeapi/model/Bag;

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_5
    sget-object p4, Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi;->Companion:Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi$Companion;

    .line 98
    .line 99
    iput-object p0, v0, Ljb/m;->a:Ljb/j;

    .line 100
    .line 101
    iput-object p1, v0, Ljb/m;->b:LNj/r;

    .line 102
    .line 103
    iput-object p2, v0, Ljb/m;->c:Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 104
    .line 105
    iput v3, v0, Ljb/m;->f:I

    .line 106
    .line 107
    invoke-static {p3, v0}, LHb/h;->a(Llb/b$a;Lgi/c;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p5

    .line 111
    if-ne p5, v1, :cond_6

    .line 112
    .line 113
    :goto_2
    return-object v1

    .line 114
    :cond_6
    :goto_3
    check-cast p5, Lcom/apple/android/music/storeapi/model/Bag;

    .line 115
    .line 116
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    invoke-static {p5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    if-eqz p1, :cond_7

    .line 123
    .line 124
    invoke-interface {p1, p5}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    :cond_7
    sget-object p3, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->Companion:Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;

    .line 128
    .line 129
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;->fromCurrent()Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 130
    .line 131
    .line 132
    move-result-object p3

    .line 133
    iget-object p4, p0, Ljb/j;->b:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;

    .line 134
    .line 135
    invoke-virtual {p4, p3}, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;->bagForKey(Lcom/apple/android/music/storeapi/modelprivate/BagKey;)LNj/r;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    if-nez v0, :cond_8

    .line 140
    .line 141
    if-eqz p1, :cond_8

    .line 142
    .line 143
    invoke-virtual {p4, p1, p3}, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;->cacheBag(LNj/r;Lcom/apple/android/music/storeapi/modelprivate/BagKey;)V

    .line 144
    .line 145
    .line 146
    :cond_8
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 147
    .line 148
    .line 149
    move-result-object p3

    .line 150
    invoke-virtual {p3}, Llb/a;->a()LCk/b0;

    .line 151
    .line 152
    .line 153
    move-result-object p3

    .line 154
    iget-object p3, p3, LCk/b0;->a:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast p3, Landroid/content/Context;

    .line 157
    .line 158
    iget-object p4, p0, Ljb/j;->d:Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-virtual {p4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 161
    .line 162
    .line 163
    move-result-object p4

    .line 164
    :goto_5
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-eqz v0, :cond_9

    .line 169
    .line 170
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    check-cast v0, Loi/p;

    .line 175
    .line 176
    invoke-interface {v0, p5, p3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 177
    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_9
    return-object p5

    .line 181
    :goto_6
    iget-object p4, p0, Ljb/j;->a:Ljava/lang/String;

    .line 182
    .line 183
    instance-of p4, p3, Lrb/a;

    .line 184
    .line 185
    if-eqz p4, :cond_a

    .line 186
    .line 187
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 188
    .line 189
    .line 190
    move-result-object p4

    .line 191
    iget-object p4, p4, Llb/a;->e:Lai/t;

    .line 192
    .line 193
    invoke-virtual {p4}, Lai/t;->getValue()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p4

    .line 197
    check-cast p4, Ljava/lang/Boolean;

    .line 198
    .line 199
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 200
    .line 201
    .line 202
    move-result p4

    .line 203
    if-eqz p4, :cond_a

    .line 204
    .line 205
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 206
    .line 207
    .line 208
    move-result-object p4

    .line 209
    invoke-virtual {p4}, Llb/a;->a()LCk/b0;

    .line 210
    .line 211
    .line 212
    move-result-object p4

    .line 213
    iget-object p4, p4, LCk/b0;->a:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast p4, Landroid/content/Context;

    .line 216
    .line 217
    const-string p5, "connectivity"

    .line 218
    .line 219
    invoke-virtual {p4, p5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p4

    .line 223
    const-string p5, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 224
    .line 225
    invoke-static {p4, p5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    check-cast p4, Landroid/net/ConnectivityManager;

    .line 229
    .line 230
    new-instance p5, Ljb/k;

    .line 231
    .line 232
    invoke-direct {p5, p4, p0}, Ljb/k;-><init>(Landroid/net/ConnectivityManager;Ljb/j;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p4, p5}, Landroid/net/ConnectivityManager;->registerDefaultNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 236
    .line 237
    .line 238
    :cond_a
    if-eqz p1, :cond_b

    .line 239
    .line 240
    invoke-interface {p1, p3}, LNj/r;->t(Ljava/lang/Throwable;)Z

    .line 241
    .line 242
    .line 243
    :cond_b
    monitor-enter p0

    .line 244
    :try_start_3
    iget-object p1, p0, Ljb/j;->b:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;

    .line 245
    .line 246
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;->remove(Lcom/apple/android/music/storeapi/modelprivate/BagKey;)V

    .line 247
    .line 248
    .line 249
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 250
    .line 251
    monitor-exit p0

    .line 252
    throw p3

    .line 253
    :catchall_0
    move-exception p1

    .line 254
    monitor-exit p0

    .line 255
    throw p1
.end method
