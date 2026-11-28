.class public final Lcom/airbnb/epoxy/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/e$b;,
        Lcom/airbnb/epoxy/e$a;
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/O;

.field public final b:Lcom/airbnb/epoxy/s;

.field public final c:Lcom/airbnb/epoxy/s$a;

.field public final d:Lcom/airbnb/epoxy/e$b;

.field public volatile e:Ljava/util/ArrayList;

.field public volatile f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Handler;Lcom/airbnb/epoxy/s;Lcom/airbnb/epoxy/s$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/airbnb/epoxy/e$b;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/airbnb/epoxy/e;->d:Lcom/airbnb/epoxy/e$b;

    .line 10
    .line 11
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 14
    .line 15
    new-instance v0, Lcom/airbnb/epoxy/O;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lcom/airbnb/epoxy/O;-><init>(Landroid/os/Handler;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/airbnb/epoxy/e;->a:Lcom/airbnb/epoxy/O;

    .line 21
    .line 22
    iput-object p2, p0, Lcom/airbnb/epoxy/e;->b:Lcom/airbnb/epoxy/s;

    .line 23
    .line 24
    iput-object p3, p0, Lcom/airbnb/epoxy/e;->c:Lcom/airbnb/epoxy/s$a;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Ljava/util/ArrayList;)Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/airbnb/epoxy/e;->d:Lcom/airbnb/epoxy/e$b;

    .line 3
    .line 4
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 6
    :try_start_2
    iget v1, v0, Lcom/airbnb/epoxy/e$b;->a:I

    .line 7
    .line 8
    iget v2, v0, Lcom/airbnb/epoxy/e$b;->b:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-le v1, v2, :cond_0

    .line 12
    .line 13
    move v1, v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    :try_start_3
    monitor-exit v0

    .line 17
    iget v2, v0, Lcom/airbnb/epoxy/e$b;->a:I

    .line 18
    .line 19
    iput v2, v0, Lcom/airbnb/epoxy/e$b;->b:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 20
    .line 21
    :try_start_4
    monitor-exit v0

    .line 22
    iget-object v0, p0, Lcom/airbnb/epoxy/e;->d:Lcom/airbnb/epoxy/e$b;

    .line 23
    .line 24
    monitor-enter v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 25
    :try_start_5
    iget v2, v0, Lcom/airbnb/epoxy/e$b;->a:I

    .line 26
    .line 27
    add-int/2addr v2, v3

    .line 28
    iput v2, v0, Lcom/airbnb/epoxy/e$b;->a:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 29
    .line 30
    :try_start_6
    monitor-exit v0

    .line 31
    invoke-virtual {p0, v2, p1}, Lcom/airbnb/epoxy/e;->b(ILjava/util/ArrayList;)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 32
    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return v1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    :try_start_7
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 38
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    goto :goto_2

    .line 41
    :catchall_2
    move-exception p1

    .line 42
    goto :goto_1

    .line 43
    :catchall_3
    move-exception p1

    .line 44
    :try_start_9
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 45
    :try_start_a
    throw p1

    .line 46
    :goto_1
    monitor-exit v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 47
    :try_start_b
    throw p1

    .line 48
    :goto_2
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 49
    throw p1
.end method

.method public final declared-synchronized b(ILjava/util/ArrayList;)Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/airbnb/epoxy/e;->d:Lcom/airbnb/epoxy/e$b;

    .line 3
    .line 4
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    iget v1, v0, Lcom/airbnb/epoxy/e$b;->a:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne v1, p1, :cond_0

    .line 10
    .line 11
    iget v1, v0, Lcom/airbnb/epoxy/e$b;->b:I

    .line 12
    .line 13
    if-le p1, v1, :cond_0

    .line 14
    .line 15
    move v1, v3

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    move v1, v2

    .line 20
    :goto_0
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iput p1, v0, Lcom/airbnb/epoxy/e$b;->b:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    :cond_1
    :try_start_2
    monitor-exit v0

    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    iput-object p2, p0, Lcom/airbnb/epoxy/e;->e:Ljava/util/ArrayList;

    .line 28
    .line 29
    if-nez p2, :cond_2

    .line 30
    .line 31
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 32
    .line 33
    iput-object p1, p0, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    goto :goto_3

    .line 38
    :cond_2
    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    .line 44
    :goto_1
    monitor-exit p0

    .line 45
    return v3

    .line 46
    :cond_3
    monitor-exit p0

    .line 47
    return v2

    .line 48
    :goto_2
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 49
    :try_start_4
    throw p1

    .line 50
    :goto_3
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 51
    throw p1
.end method
