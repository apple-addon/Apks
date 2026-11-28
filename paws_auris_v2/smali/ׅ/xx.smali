.class public abstract Lׅ/xx;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:[Lׅ/ud;

.field public static В:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/r31;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    new-array v1, v1, [Lׅ/ud;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aput-object v0, v1, v2

    .line 11
    .line 12
    sput-object v1, Lׅ/xx;->B:[Lׅ/ud;

    .line 13
    .line 14
    return-void
.end method

.method public static declared-synchronized B()I
    .locals 3

    .line 1
    const-class v0, Lׅ/xx;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/xx;->B:[Lׅ/ud;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aget-object v1, v1, v2

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    check-cast v1, Lׅ/r31;

    .line 13
    .line 14
    iget-boolean v1, v1, Lׅ/ud;->В:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    monitor-exit v0

    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_0
    monitor-exit v0

    .line 22
    const/4 v0, 0x2

    .line 23
    return v0

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw v1
.end method

.method public static declared-synchronized А(Landroid/content/Context;)V
    .locals 7

    .line 1
    const-class v0, Lׅ/xx;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/xx;->B:[Lׅ/ud;

    .line 5
    .line 6
    array-length v2, v1

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    :goto_0
    if-ge v4, v2, :cond_1

    .line 10
    .line 11
    aget-object v5, v1, v4

    .line 12
    .line 13
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    check-cast v5, Lׅ/r31;

    .line 17
    .line 18
    iget-boolean v6, v5, Lׅ/ud;->В:Z

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    invoke-virtual {v5, p0, v3}, Lׅ/r31;->А(Landroid/content/Context;Z)V

    .line 23
    .line 24
    .line 25
    iput-boolean v3, v5, Lׅ/ud;->В:Z

    .line 26
    .line 27
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    sput v3, Lׅ/xx;->В:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw p0
.end method

.method public static declared-synchronized В(Landroid/content/Context;I)V
    .locals 8

    .line 1
    const-class v0, Lׅ/xx;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget v1, Lׅ/xx;->В:I

    .line 5
    .line 6
    if-eq v1, p1, :cond_1

    .line 7
    .line 8
    sput p1, Lׅ/xx;->В:I

    .line 9
    .line 10
    sget-object v1, Lׅ/xx;->B:[Lׅ/ud;

    .line 11
    .line 12
    array-length v2, v1

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    :goto_0
    if-ge v4, v2, :cond_1

    .line 16
    .line 17
    aget-object v5, v1, v4

    .line 18
    .line 19
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-object v6, v5

    .line 23
    check-cast v6, Lׅ/r31;

    .line 24
    .line 25
    iget-boolean v7, v6, Lׅ/ud;->В:Z

    .line 26
    .line 27
    if-eqz v7, :cond_0

    .line 28
    .line 29
    invoke-virtual {v6, p0, v3}, Lׅ/r31;->А(Landroid/content/Context;Z)V

    .line 30
    .line 31
    .line 32
    iput-boolean v3, v6, Lׅ/ud;->В:Z

    .line 33
    .line 34
    :cond_0
    iput p1, v5, Lׅ/ud;->B:I

    .line 35
    .line 36
    sget-object v6, Lׅ/p20;->N1:Lׅ/mt1;

    .line 37
    .line 38
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 39
    .line 40
    invoke-virtual {v5, p0, v6}, Lׅ/ud;->В(Landroid/content/Context;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    add-int/lit8 v4, v4, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p0

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    monitor-exit v0

    .line 49
    return-void

    .line 50
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw p0
.end method
