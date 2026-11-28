.class public final Lue/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;


# static fields
.field public static b:Landroid/content/Context;

.field public static c:Ljava/lang/Boolean;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lue/a;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final b(LN8/d;Lz0/n;I)V
    .locals 10

    .line 1
    const v0, 0x7f43a84

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p1, v0

    .line 18
    :goto_0
    or-int/2addr p1, p2

    .line 19
    and-int/lit8 v1, p1, 0x3

    .line 20
    .line 21
    if-ne v1, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 31
    .line 32
    .line 33
    move-object v1, p0

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    :goto_1
    const v0, 0x184b15ae

    .line 36
    .line 37
    .line 38
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 46
    .line 47
    if-ne v0, v1, :cond_3

    .line 48
    .line 49
    new-instance v0, LVb/O;

    .line 50
    .line 51
    const/4 v2, 0x6

    .line 52
    invoke-direct {v0, v2}, LVb/O;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v7, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_3
    move-object v4, v0

    .line 59
    check-cast v4, Loi/a;

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 63
    .line 64
    .line 65
    const v2, 0x184b1cf5

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    if-nez v2, :cond_4

    .line 80
    .line 81
    if-ne v3, v1, :cond_5

    .line 82
    .line 83
    :cond_4
    new-instance v3, LI/A0;

    .line 84
    .line 85
    const/16 v1, 0xf

    .line 86
    .line 87
    invoke-direct {v3, p0, v1}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v7, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_5
    move-object v5, v3

    .line 94
    check-cast v5, Loi/a;

    .line 95
    .line 96
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 97
    .line 98
    .line 99
    and-int/lit8 p1, p1, 0xe

    .line 100
    .line 101
    or-int/lit16 v8, p1, 0xdb0

    .line 102
    .line 103
    const/4 v3, 0x0

    .line 104
    const/4 v6, 0x0

    .line 105
    const-string v2, "OpenInAppleClassical"

    .line 106
    .line 107
    const/16 v9, 0x20

    .line 108
    .line 109
    move-object v1, p0

    .line 110
    invoke-static/range {v1 .. v9}, LG/b;->b(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;Lz0/n;II)V

    .line 111
    .line 112
    .line 113
    :goto_2
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-eqz p0, :cond_6

    .line 118
    .line 119
    new-instance p1, Lcom/apple/android/music/commerce/fragments/Z;

    .line 120
    .line 121
    const/4 v0, 0x3

    .line 122
    invoke-direct {p1, p2, v0, v1}, Lcom/apple/android/music/commerce/fragments/Z;-><init>(IILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 126
    .line 127
    :cond_6
    return-void
.end method

.method public static final c(II)V
    .locals 3

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    if-ge p0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 7
    .line 8
    const-string v1, "index: "

    .line 9
    .line 10
    const-string v2, ", size: "

    .line 11
    .line 12
    invoke-static {p0, p1, v1, v2}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static d(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 5
    .line 6
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static final e(II)V
    .locals 3

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    if-gt p0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 7
    .line 8
    const-string v1, "index: "

    .line 9
    .line 10
    const-string v2, ", size: "

    .line 11
    .line 12
    invoke-static {p0, p1, v1, v2}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static final f(III)V
    .locals 4

    .line 1
    const-string v0, "fromIndex: "

    .line 2
    .line 3
    if-ltz p0, :cond_1

    .line 4
    .line 5
    if-gt p1, p2, :cond_1

    .line 6
    .line 7
    if-gt p0, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v1, " > toIndex: "

    .line 13
    .line 14
    invoke-static {p0, p1, v0, v1}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p2

    .line 22
    :cond_1
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    .line 23
    .line 24
    const-string v2, ", toIndex: "

    .line 25
    .line 26
    const-string v3, ", size: "

    .line 27
    .line 28
    invoke-static {v0, p0, v2, p1, v3}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v1, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v1
.end method

.method public static final g(Lo5/a;)V
    .locals 4

    .line 1
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "SELECT name FROM sqlite_master WHERE type = \'trigger\'"

    .line 6
    .line 7
    invoke-interface {p0, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :goto_0
    :try_start_0
    invoke-interface {v1}, Lo5/c;->H0()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1, v3}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0, v2}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p0

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, LBd/c;->d(Lci/b;)Lci/b;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, v3}, Lci/b;->listIterator(I)Ljava/util/ListIterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :cond_1
    :goto_1
    move-object v1, v0

    .line 42
    check-cast v1, Lci/b$b;

    .line 43
    .line 44
    invoke-virtual {v1}, Lci/b$b;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    invoke-virtual {v1}, Lci/b$b;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Ljava/lang/String;

    .line 55
    .line 56
    const-string v2, "room_fts_content_sync_"

    .line 57
    .line 58
    invoke-static {v1, v2, v3}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_1

    .line 63
    .line 64
    const-string v2, "DROP TRIGGER IF EXISTS "

    .line 65
    .line 66
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    return-void

    .line 75
    :goto_2
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 76
    :catchall_1
    move-exception v0

    .line 77
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    throw v0
.end method

.method public static final h(Landroidx/room/w;ZLgi/c;)Lei/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/room/w;->inCompatibilityMode$room_runtime_release()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    sget-object v0, Landroidx/room/D;->a:Landroidx/room/D$a;

    .line 12
    .line 13
    invoke-interface {p2, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Landroidx/room/D;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/room/w;->getTransactionContext$room_runtime_release()Lei/e;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroidx/room/w;->getQueryContext()Lei/e;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    invoke-virtual {p0}, Landroidx/room/w;->getCoroutineScope()LNj/G;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public static declared-synchronized i(Landroid/content/Context;)Z
    .locals 3

    .line 1
    const-class v0, Lue/a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    sget-object v1, Lue/a;->b:Landroid/content/Context;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    sget-object v2, Lue/a;->c:Ljava/lang/Boolean;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    if-eq v1, p0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    .line 22
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    monitor-exit v0

    .line 24
    return p0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    const/4 v1, 0x0

    .line 28
    :try_start_1
    sput-object v1, Lue/a;->c:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Landroid/content/pm/PackageManager;->isInstantApp()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sput-object v1, Lue/a;->c:Ljava/lang/Boolean;

    .line 43
    .line 44
    sput-object p0, Lue/a;->b:Landroid/content/Context;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 47
    .line 48
    .line 49
    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    monitor-exit v0

    .line 51
    return p0

    .line 52
    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    throw p0
.end method

.method public static final j(Landroidx/room/w;ZZLoi/l;)Ljava/lang/Object;
    .locals 7

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/room/w;->assertNotMainThread()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/room/w;->assertNotSuspendingTransaction()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lj5/a;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v2, p0

    .line 16
    move v5, p1

    .line 17
    move v6, p2

    .line 18
    move-object v4, p3

    .line 19
    invoke-direct/range {v1 .. v6}, Lj5/a;-><init>(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1}, Lf5/o;->a(Loi/p;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;
    .locals 13

    .line 1
    instance-of v0, p1, Lj5/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lj5/c;

    .line 7
    .line 8
    iget v1, v0, Lj5/c;->f:I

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
    iput v1, v0, Lj5/c;->f:I

    .line 18
    .line 19
    :goto_0
    move-object p1, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lj5/c;

    .line 22
    .line 23
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object v0, p1, Lj5/c;->e:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, p1, Lj5/c;->f:I

    .line 32
    .line 33
    const/4 v2, 0x3

    .line 34
    const/4 v3, 0x2

    .line 35
    const/4 v7, 0x1

    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    if-eq v1, v7, :cond_3

    .line 39
    .line 40
    if-eq v1, v3, :cond_2

    .line 41
    .line 42
    if-ne v1, v2, :cond_1

    .line 43
    .line 44
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-object v0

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
    iget-boolean p0, p1, Lj5/c;->d:Z

    .line 57
    .line 58
    iget-boolean v1, p1, Lj5/c;->c:Z

    .line 59
    .line 60
    iget-object v3, p1, Lj5/c;->b:Loi/l;

    .line 61
    .line 62
    iget-object v4, p1, Lj5/c;->a:Landroidx/room/w;

    .line 63
    .line 64
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move v12, p0

    .line 68
    move v11, v1

    .line 69
    move-object v10, v3

    .line 70
    move-object v8, v4

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_4
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Landroidx/room/w;->inCompatibilityMode$room_runtime_release()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_6

    .line 84
    .line 85
    invoke-virtual {p0}, Landroidx/room/w;->isOpenInternal()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_6

    .line 90
    .line 91
    invoke-virtual {p0}, Landroidx/room/w;->inTransaction()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    new-instance v0, Lj5/d;

    .line 98
    .line 99
    const/4 v2, 0x0

    .line 100
    move-object v1, p0

    .line 101
    move-object v3, p2

    .line 102
    move/from16 v5, p3

    .line 103
    .line 104
    move/from16 v4, p4

    .line 105
    .line 106
    invoke-direct/range {v0 .. v5}, Lj5/d;-><init>(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)V

    .line 107
    .line 108
    .line 109
    iput v7, p1, Lj5/c;->f:I

    .line 110
    .line 111
    invoke-virtual {p0, v5, v0, p1}, Landroidx/room/w;->useConnection$room_runtime_release(ZLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-ne p0, v6, :cond_5

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_5
    return-object p0

    .line 119
    :cond_6
    move/from16 v5, p3

    .line 120
    .line 121
    move/from16 v4, p4

    .line 122
    .line 123
    iput-object p0, p1, Lj5/c;->a:Landroidx/room/w;

    .line 124
    .line 125
    iput-object p2, p1, Lj5/c;->b:Loi/l;

    .line 126
    .line 127
    iput-boolean v5, p1, Lj5/c;->c:Z

    .line 128
    .line 129
    iput-boolean v4, p1, Lj5/c;->d:Z

    .line 130
    .line 131
    iput v3, p1, Lj5/c;->f:I

    .line 132
    .line 133
    invoke-static {p0, v4, p1}, Lue/a;->h(Landroidx/room/w;ZLgi/c;)Lei/e;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    if-ne v3, v6, :cond_7

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_7
    move-object v8, p0

    .line 141
    move-object v10, p2

    .line 142
    move-object v0, v3

    .line 143
    move v12, v4

    .line 144
    move v11, v5

    .line 145
    :goto_2
    check-cast v0, Lei/e;

    .line 146
    .line 147
    new-instance v7, Lj5/b;

    .line 148
    .line 149
    const/4 v9, 0x0

    .line 150
    invoke-direct/range {v7 .. v12}, Lj5/b;-><init>(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)V

    .line 151
    .line 152
    .line 153
    const/4 p0, 0x0

    .line 154
    iput-object p0, p1, Lj5/c;->a:Landroidx/room/w;

    .line 155
    .line 156
    iput-object p0, p1, Lj5/c;->b:Loi/l;

    .line 157
    .line 158
    iput v2, p1, Lj5/c;->f:I

    .line 159
    .line 160
    invoke-static {v0, v7, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    if-ne p0, v6, :cond_8

    .line 165
    .line 166
    :goto_3
    return-object v6

    .line 167
    :cond_8
    return-object p0
.end method

.method public static final l(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILz0/n;II)LSb/i5;
    .locals 7

    .line 1
    const v0, 0x24b0252b

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p4, 0x2

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    move v0, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    and-int/lit8 p4, p4, 0x4

    .line 17
    .line 18
    const/16 v3, 0x64

    .line 19
    .line 20
    if-eqz p4, :cond_1

    .line 21
    .line 22
    move p1, v3

    .line 23
    :cond_1
    const p4, -0x207b9036

    .line 24
    .line 25
    .line 26
    invoke-interface {p2, p4}, Lz0/n;->P(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p4

    .line 33
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 34
    .line 35
    if-ne p4, v4, :cond_3

    .line 36
    .line 37
    new-instance p4, LSb/i5;

    .line 38
    .line 39
    invoke-direct {p4}, LSb/i5;-><init>()V

    .line 40
    .line 41
    .line 42
    if-eq p1, v3, :cond_2

    .line 43
    .line 44
    invoke-virtual {p4, p1, v2}, LSb/i5;->l(IZ)V

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-interface {p2, p4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_3
    check-cast p4, LSb/i5;

    .line 51
    .line 52
    invoke-interface {p2}, Lz0/n;->J()V

    .line 53
    .line 54
    .line 55
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    const v3, -0x207b80fe

    .line 58
    .line 59
    .line 60
    invoke-interface {p2, v3}, Lz0/n;->P(I)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-ne v3, v4, :cond_4

    .line 68
    .line 69
    new-instance v3, LSb/p5;

    .line 70
    .line 71
    const/4 v5, 0x0

    .line 72
    invoke-direct {v3, p4, v5}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    check-cast v3, Loi/l;

    .line 79
    .line 80
    invoke-interface {p2}, Lz0/n;->J()V

    .line 81
    .line 82
    .line 83
    invoke-static {p1, v3, p2}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const v3, -0x207b7064

    .line 91
    .line 92
    .line 93
    invoke-interface {p2, v3}, Lz0/n;->P(I)V

    .line 94
    .line 95
    .line 96
    invoke-interface {p2, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    and-int/lit8 v5, p3, 0x70

    .line 101
    .line 102
    xor-int/lit8 v5, v5, 0x30

    .line 103
    .line 104
    const/16 v6, 0x20

    .line 105
    .line 106
    if-le v5, v6, :cond_5

    .line 107
    .line 108
    invoke-interface {p2, v0}, Lz0/n;->c(Z)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-nez v5, :cond_7

    .line 113
    .line 114
    :cond_5
    and-int/lit8 p3, p3, 0x30

    .line 115
    .line 116
    if-ne p3, v6, :cond_6

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_6
    move v1, v2

    .line 120
    :cond_7
    :goto_1
    or-int p3, v3, v1

    .line 121
    .line 122
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-nez p3, :cond_8

    .line 127
    .line 128
    if-ne v1, v4, :cond_9

    .line 129
    .line 130
    :cond_8
    new-instance v1, LSb/q5;

    .line 131
    .line 132
    invoke-direct {v1, p4, p0, v0}, LSb/q5;-><init>(LSb/i5;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 133
    .line 134
    .line 135
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_9
    check-cast v1, Loi/l;

    .line 139
    .line 140
    invoke-interface {p2}, Lz0/n;->J()V

    .line 141
    .line 142
    .line 143
    invoke-static {p0, p1, v1, p2}, Lz0/V;->a(Ljava/lang/Object;Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 144
    .line 145
    .line 146
    invoke-interface {p2}, Lz0/n;->J()V

    .line 147
    .line 148
    .line 149
    return-object p4
.end method

.method public static m(Lcom/google/android/gms/internal/measurement/g;Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/r;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/google/android/gms/internal/measurement/g;
    .locals 7

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/g;->H()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {p0, v2}, Lcom/google/android/gms/internal/measurement/g;->F(I)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0, v2}, Lcom/google/android/gms/internal/measurement/g;->u(I)Lcom/google/android/gms/internal/measurement/q;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    new-instance v4, Lcom/google/android/gms/internal/measurement/j;

    .line 37
    .line 38
    int-to-double v5, v2

    .line 39
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-direct {v4, v5}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 44
    .line 45
    .line 46
    const/4 v5, 0x3

    .line 47
    new-array v5, v5, [Lcom/google/android/gms/internal/measurement/q;

    .line 48
    .line 49
    const/4 v6, 0x0

    .line 50
    aput-object v3, v5, v6

    .line 51
    .line 52
    const/4 v3, 0x1

    .line 53
    aput-object v4, v5, v3

    .line 54
    .line 55
    const/4 v3, 0x2

    .line 56
    aput-object p0, v5, v3

    .line 57
    .line 58
    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {p2, p1, v3}, Lcom/google/android/gms/internal/measurement/r;->a(Lcom/google/android/gms/internal/measurement/m2;Ljava/util/List;)Lcom/google/android/gms/internal/measurement/q;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-interface {v3}, Lcom/google/android/gms/internal/measurement/q;->f()Ljava/lang/Boolean;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v4, p3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-eqz v4, :cond_1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    if-eqz p4, :cond_2

    .line 78
    .line 79
    invoke-interface {v3}, Lcom/google/android/gms/internal/measurement/q;->f()Ljava/lang/Boolean;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v4, p4}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_0

    .line 88
    .line 89
    :cond_2
    invoke-virtual {v0, v2, v3}, Lcom/google/android/gms/internal/measurement/g;->E(ILcom/google/android/gms/internal/measurement/q;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    :goto_1
    return-object v0
.end method

.method public static n(Lcom/google/android/gms/internal/measurement/g;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;Z)Lcom/google/android/gms/internal/measurement/q;
    .locals 10

    .line 1
    const-string v0, "reduce"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1, v0, p2}, Lcom/google/android/gms/internal/measurement/z1;->j(ILjava/lang/String;Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-static {v2, v0, p2}, Lcom/google/android/gms/internal/measurement/z1;->m(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Lcom/google/android/gms/internal/measurement/q;

    .line 17
    .line 18
    iget-object v4, p1, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 19
    .line 20
    invoke-virtual {v4, p1, v3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/m;

    .line 25
    .line 26
    if-eqz v4, :cond_a

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-ne v4, v2, :cond_1

    .line 33
    .line 34
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Lcom/google/android/gms/internal/measurement/q;

    .line 39
    .line 40
    iget-object v4, p1, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 41
    .line 42
    invoke-virtual {v4, p1, p2}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    instance-of v4, p2, Lcom/google/android/gms/internal/measurement/k;

    .line 47
    .line 48
    if-nez v4, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 52
    .line 53
    const-string p1, "Failed to parse initial value"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/g;->A()I

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    if-eqz p2, :cond_9

    .line 64
    .line 65
    const/4 p2, 0x0

    .line 66
    :goto_0
    check-cast v3, Lcom/google/android/gms/internal/measurement/m;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/g;->A()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz p3, :cond_2

    .line 73
    .line 74
    move v5, v0

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    add-int/lit8 v5, v4, -0x1

    .line 77
    .line 78
    :goto_1
    if-eqz p3, :cond_3

    .line 79
    .line 80
    sub-int/2addr v4, v1

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    move v4, v0

    .line 83
    :goto_2
    if-eqz p3, :cond_4

    .line 84
    .line 85
    move p3, v1

    .line 86
    goto :goto_3

    .line 87
    :cond_4
    const/4 p3, -0x1

    .line 88
    :goto_3
    if-nez p2, :cond_5

    .line 89
    .line 90
    invoke-virtual {p0, v5}, Lcom/google/android/gms/internal/measurement/g;->u(I)Lcom/google/android/gms/internal/measurement/q;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    goto :goto_5

    .line 95
    :cond_5
    :goto_4
    sub-int v6, v4, v5

    .line 96
    .line 97
    mul-int/2addr v6, p3

    .line 98
    if-ltz v6, :cond_8

    .line 99
    .line 100
    invoke-virtual {p0, v5}, Lcom/google/android/gms/internal/measurement/g;->F(I)Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_7

    .line 105
    .line 106
    invoke-virtual {p0, v5}, Lcom/google/android/gms/internal/measurement/g;->u(I)Lcom/google/android/gms/internal/measurement/q;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    new-instance v7, Lcom/google/android/gms/internal/measurement/j;

    .line 111
    .line 112
    int-to-double v8, v5

    .line 113
    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    invoke-direct {v7, v8}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 118
    .line 119
    .line 120
    const/4 v8, 0x4

    .line 121
    new-array v8, v8, [Lcom/google/android/gms/internal/measurement/q;

    .line 122
    .line 123
    aput-object p2, v8, v0

    .line 124
    .line 125
    aput-object v6, v8, v1

    .line 126
    .line 127
    aput-object v7, v8, v2

    .line 128
    .line 129
    const/4 p2, 0x3

    .line 130
    aput-object p0, v8, p2

    .line 131
    .line 132
    invoke-static {v8}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    invoke-virtual {v3, p1, p2}, Lcom/google/android/gms/internal/measurement/m;->a(Lcom/google/android/gms/internal/measurement/m2;Ljava/util/List;)Lcom/google/android/gms/internal/measurement/q;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    instance-of v6, p2, Lcom/google/android/gms/internal/measurement/k;

    .line 141
    .line 142
    if-nez v6, :cond_6

    .line 143
    .line 144
    goto :goto_5

    .line 145
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 146
    .line 147
    const-string p1, "Reduce operation failed"

    .line 148
    .line 149
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw p0

    .line 153
    :cond_7
    :goto_5
    add-int/2addr v5, p3

    .line 154
    goto :goto_4

    .line 155
    :cond_8
    return-object p2

    .line 156
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 157
    .line 158
    const-string p1, "Empty array with no initial value error"

    .line 159
    .line 160
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw p0

    .line 164
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 165
    .line 166
    const-string p1, "Callback should be a method"

    .line 167
    .line 168
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, Lue/a;->a:I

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
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->S()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    long-to-int p0, v0

    .line 19
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 31
    .line 32
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->M()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
