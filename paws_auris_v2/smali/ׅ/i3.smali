.class public final Lׅ/i3;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/bx;

.field public static А:[Lׅ/j3;

.field public static final synthetic В:Lׅ/i3;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/i3;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/i3;->В:Lׅ/i3;

    .line 7
    .line 8
    new-instance v0, Lׅ/bx;

    .line 9
    .line 10
    const-class v1, Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v0, v2, v2, v1}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lׅ/i3;->B:Lׅ/bx;

    .line 17
    .line 18
    new-array v0, v2, [Lׅ/j3;

    .line 19
    .line 20
    sput-object v0, Lׅ/i3;->А:[Lׅ/j3;

    .line 21
    .line 22
    return-void
.end method

.method public static В(Lׅ/j3;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/i3;->B:Lׅ/bx;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, v0, Lׅ/bx;->A:I

    .line 5
    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    :goto_0
    const/4 v2, -0x1

    .line 9
    if-ge v2, v1, :cond_2

    .line 10
    .line 11
    sget-object v2, Lׅ/i3;->B:Lׅ/bx;

    .line 12
    .line 13
    iget-object v3, v2, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 14
    .line 15
    aget-object v3, v3, v1

    .line 16
    .line 17
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lׅ/j3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    if-ne v3, p0, :cond_0

    .line 26
    .line 27
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :cond_0
    if-nez v3, :cond_1

    .line 30
    .line 31
    :try_start_1
    invoke-virtual {v2, v1}, Lׅ/bx;->х(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, -0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object v1, Lׅ/i3;->B:Lׅ/bx;

    .line 41
    .line 42
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 43
    .line 44
    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v2}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget p0, v1, Lׅ/bx;->A:I

    .line 51
    .line 52
    sget-object v2, Lׅ/i3;->А:[Lׅ/j3;

    .line 53
    .line 54
    array-length v2, v2

    .line 55
    if-le p0, v2, :cond_3

    .line 56
    .line 57
    iget-object p0, v1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 58
    .line 59
    array-length p0, p0

    .line 60
    new-array p0, p0, [Lׅ/j3;

    .line 61
    .line 62
    sput-object p0, Lׅ/i3;->А:[Lׅ/j3;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    .line 64
    :cond_3
    monitor-exit v0

    .line 65
    return-void

    .line 66
    :goto_2
    monitor-exit v0

    .line 67
    throw p0
.end method


# virtual methods
.method public final declared-synchronized B()V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lׅ/i3;->B:Lׅ/bx;

    .line 3
    .line 4
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 5
    :try_start_1
    sget-object v1, Lׅ/i3;->А:[Lׅ/j3;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    sget-object v4, Lׅ/i3;->B:Lׅ/bx;

    .line 10
    .line 11
    iget v5, v4, Lׅ/bx;->A:I

    .line 12
    .line 13
    if-ge v3, v5, :cond_1

    .line 14
    .line 15
    iget-object v5, v4, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 16
    .line 17
    aget-object v5, v5, v3

    .line 18
    .line 19
    check-cast v5, Ljava/lang/ref/WeakReference;

    .line 20
    .line 21
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    check-cast v5, Lׅ/j3;

    .line 26
    .line 27
    if-nez v5, :cond_0

    .line 28
    .line 29
    invoke-virtual {v4, v3}, Lׅ/bx;->х(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_4

    .line 35
    :cond_0
    add-int/lit8 v4, v3, 0x1

    .line 36
    .line 37
    aput-object v5, v1, v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    .line 39
    move v3, v4

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 42
    const/4 v0, 0x0

    .line 43
    :goto_1
    const/4 v4, 0x2

    .line 44
    if-ge v0, v3, :cond_3

    .line 45
    .line 46
    :try_start_3
    aget-object v5, v1, v0

    .line 47
    .line 48
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    instance-of v6, v5, Lׅ/m30;

    .line 52
    .line 53
    if-eqz v6, :cond_2

    .line 54
    .line 55
    check-cast v5, Lׅ/m30;

    .line 56
    .line 57
    const/4 v6, 0x1

    .line 58
    invoke-virtual {v5, v2, v6}, Lׅ/m30;->С(ZZ)Z

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :catchall_1
    move-exception v0

    .line 63
    goto :goto_3

    .line 64
    :cond_2
    invoke-interface {v5}, Lׅ/j3;->A()Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 65
    .line 66
    .line 67
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :goto_3
    :try_start_4
    invoke-static {v3, v4, v1}, Lkotlin/collections/ArraysKt;->Н(II[Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    throw v0

    .line 74
    :catchall_2
    move-exception v0

    .line 75
    goto :goto_5

    .line 76
    :cond_3
    invoke-static {v3, v4, v1}, Lkotlin/collections/ArraysKt;->Н(II[Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    .line 78
    .line 79
    monitor-exit p0

    .line 80
    return-void

    .line 81
    :goto_4
    :try_start_5
    monitor-exit v0

    .line 82
    throw v1

    .line 83
    :goto_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 84
    throw v0
.end method
