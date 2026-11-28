.class public final Lׅ/m9;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final x:Lׅ/l9;


# instance fields
.field public final A:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final B:Lׅ/g7;

.field public X:I

.field public final А:Lׅ/l9;

.field public final В:Lׅ/z4;

.field public Х:Ljava/util/List;

.field public х:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/l9;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/l9;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/m9;->x:Lׅ/l9;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lׅ/ta1;Lׅ/st;)V
    .locals 3

    .line 1
    new-instance v0, Lׅ/z4;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1, p1}, Lׅ/z4;-><init>(ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    sget-object p1, Lׅ/tt0;->A:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter p1

    .line 10
    :try_start_0
    sget-object v1, Lׅ/tt0;->X:Ljava/util/concurrent/ExecutorService;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-static {v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sput-object v1, Lׅ/tt0;->X:Ljava/util/concurrent/ExecutorService;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p2

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    sget-object p1, Lׅ/tt0;->X:Ljava/util/concurrent/ExecutorService;

    .line 26
    .line 27
    new-instance v1, Lׅ/g7;

    .line 28
    .line 29
    const/16 v2, 0x8

    .line 30
    .line 31
    invoke-direct {v1, p1, v2, p2}, Lׅ/g7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lׅ/m9;->A:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 43
    .line 44
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 45
    .line 46
    iput-object p1, p0, Lׅ/m9;->Х:Ljava/util/List;

    .line 47
    .line 48
    iput-object v0, p0, Lׅ/m9;->В:Lׅ/z4;

    .line 49
    .line 50
    iput-object v1, p0, Lׅ/m9;->B:Lׅ/g7;

    .line 51
    .line 52
    sget-object p1, Lׅ/m9;->x:Lׅ/l9;

    .line 53
    .line 54
    iput-object p1, p0, Lׅ/m9;->А:Lׅ/l9;

    .line 55
    .line 56
    return-void

    .line 57
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    throw p2
.end method


# virtual methods
.method public final B(Ljava/util/List;)V
    .locals 7

    .line 1
    iget v0, p0, Lׅ/m9;->X:I

    .line 2
    .line 3
    add-int/lit8 v2, v0, 0x1

    .line 4
    .line 5
    iput v2, p0, Lׅ/m9;->X:I

    .line 6
    .line 7
    iget-object v5, p0, Lׅ/m9;->х:Ljava/util/List;

    .line 8
    .line 9
    if-ne p1, v5, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    if-nez v5, :cond_1

    .line 13
    .line 14
    iput-object p1, p0, Lׅ/m9;->х:Ljava/util/List;

    .line 15
    .line 16
    invoke-static {p1}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lׅ/m9;->Х:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iget-object v0, p0, Lׅ/m9;->В:Lׅ/z4;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {v0, v1, p1}, Lׅ/z4;->x(II)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lׅ/m9;->В()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v0, p0, Lׅ/m9;->B:Lׅ/g7;

    .line 37
    .line 38
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 41
    .line 42
    new-instance v1, Lׅ/k9;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    move-object v4, p0

    .line 46
    move-object v6, p1

    .line 47
    invoke-direct/range {v1 .. v6}, Lׅ/k9;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/m9;->A:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance v0, Ljava/lang/ClassCastException;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw v0
.end method
