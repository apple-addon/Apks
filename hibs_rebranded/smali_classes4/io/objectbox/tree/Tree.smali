.class public Lio/objectbox/tree/Tree;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation build LV9/b;
.end annotation


# instance fields
.field public a:J

.field public final b:Lio/objectbox/BoxStore;

.field public c:J

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lio/objectbox/BoxStore;J)V
    .locals 2

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    const-string v0, "\\."

    iput-object v0, p0, Lio/objectbox/tree/Tree;->d:Ljava/lang/String;

    .line 10
    iput-object p1, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    .line 11
    iput-wide p2, p0, Lio/objectbox/tree/Tree;->c:J

    if-eqz p1, :cond_0

    .line 12
    invoke-virtual {p1}, Lio/objectbox/BoxStore;->G1()J

    move-result-wide v0

    invoke-static {v0, v1, p2, p3}, Lio/objectbox/tree/Tree;->nativeCreate(JJ)J

    move-result-wide p1

    iput-wide p1, p0, Lio/objectbox/tree/Tree;->a:J

    return-void

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "store must not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lio/objectbox/BoxStore;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "\\."

    iput-object v0, p0, Lio/objectbox/tree/Tree;->d:Ljava/lang/String;

    .line 3
    iput-object p1, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    .line 4
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1}, Lio/objectbox/BoxStore;->G1()J

    move-result-wide v0

    invoke-static {v0, v1, p2}, Lio/objectbox/tree/Tree;->nativeCreateWithUid(JLjava/lang/String;)J

    move-result-wide p1

    iput-wide p1, p0, Lio/objectbox/tree/Tree;->a:J

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "uid must be 0 or not empty"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 7
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "store must not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static synthetic c(Lio/objectbox/tree/Tree;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Tree;->d0(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic e(Lio/objectbox/tree/Tree;Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Tree;->a0(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static native nativeCreate(JJ)J
.end method

.method public static native nativeCreateWithUid(JLjava/lang/String;)J
.end method

.method public static native nativeDelete(J)V
.end method


# virtual methods
.method public A1(JJJJ)J
    .locals 12

    .line 1
    move-object v11, p0

    .line 2
    iget-wide v1, v11, Lio/objectbox/tree/Tree;->a:J

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p3

    .line 7
    move-wide/from16 v7, p5

    .line 8
    .line 9
    move-wide/from16 v9, p7

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v10}, Lio/objectbox/tree/Tree;->nativePutValueInteger(JJJJJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public B0(JJLjava/lang/String;)J
    .locals 9

    .line 1
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    const/4 v8, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p3

    .line 7
    move-object v7, p5

    .line 8
    invoke-virtual/range {v0 .. v8}, Lio/objectbox/tree/Tree;->nativePutMetaBranch(JJJLjava/lang/String;Ljava/lang/String;)J

    .line 9
    .line 10
    .line 11
    move-result-wide p1

    .line 12
    return-wide p1
.end method

.method public C()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/tree/Tree;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public D()Lio/objectbox/tree/Branch;
    .locals 3

    .line 1
    iget-wide v0, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lio/objectbox/tree/Tree;->nativeGetRootId(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    new-instance v2, Lio/objectbox/tree/Branch;

    .line 8
    .line 9
    invoke-direct {v2, p0, v0, v1}, Lio/objectbox/tree/Branch;-><init>(Lio/objectbox/tree/Tree;J)V

    .line 10
    .line 11
    .line 12
    return-object v2
.end method

.method public G1(JJJLjava/lang/String;)J
    .locals 11

    .line 1
    move-object v10, p0

    .line 2
    iget-wide v1, v10, Lio/objectbox/tree/Tree;->a:J

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p3

    .line 7
    move-wide/from16 v7, p5

    .line 8
    .line 9
    move-object/from16 v9, p7

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/tree/Tree;->nativePutValueString(JJJJLjava/lang/String;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public H()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/tree/Tree;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public H1(JJLjava/lang/String;)J
    .locals 10

    .line 1
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    const-wide/16 v3, 0x0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move-wide v5, p1

    .line 7
    move-wide v7, p3

    .line 8
    move-object v9, p5

    .line 9
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/tree/Tree;->nativePutValueString(JJJJLjava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method public I0(JJLjava/lang/String;Ljava/lang/String;)J
    .locals 9
    .param p6    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-wide v3, p1

    .line 5
    move-wide v5, p3

    .line 6
    move-object v7, p5

    .line 7
    move-object v8, p6

    .line 8
    invoke-virtual/range {v0 .. v8}, Lio/objectbox/tree/Tree;->nativePutMetaBranch(JJJLjava/lang/String;Ljava/lang/String;)J

    .line 9
    .line 10
    .line 11
    move-result-wide p1

    .line 12
    return-wide p1
.end method

.method public I1(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Tree;->k(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lio/objectbox/BoxStore;->p3(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public J()Lio/objectbox/BoxStore;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    return-object v0
.end method

.method public J1(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Tree;->k(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lio/objectbox/BoxStore;->q3(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public N0(J[Ljava/lang/String;)[J
    .locals 6

    .line 1
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-wide v3, p1

    .line 5
    move-object v5, p3

    .line 6
    invoke-virtual/range {v0 .. v5}, Lio/objectbox/tree/Tree;->nativePutMetaBranches(JJ[Ljava/lang/String;)[J

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public P0([Ljava/lang/String;)[J
    .locals 6

    .line 1
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    const-wide/16 v3, 0x0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move-object v5, p1

    .line 7
    invoke-virtual/range {v0 .. v5}, Lio/objectbox/tree/Tree;->nativePutMetaBranches(JJ[Ljava/lang/String;)[J

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public P1(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/objectbox/tree/Tree;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public S0(JJLjava/lang/String;S)J
    .locals 12

    .line 1
    move-object v11, p0

    .line 2
    iget-wide v1, v11, Lio/objectbox/tree/Tree;->a:J

    .line 3
    .line 4
    const/4 v9, 0x0

    .line 5
    const/4 v10, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v3, p1

    .line 8
    move-wide v5, p3

    .line 9
    move-object/from16 v7, p5

    .line 10
    .line 11
    move/from16 v8, p6

    .line 12
    .line 13
    invoke-virtual/range {v0 .. v10}, Lio/objectbox/tree/Tree;->nativePutMetaLeaf(JJJLjava/lang/String;SZLjava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    return-wide v0
.end method

.method public X(J)Ljava/lang/String;
    .locals 0
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/tree/Tree;->u(J)Lia/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lia/b;->c()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return-object p1
.end method

.method public Y0(JJLjava/lang/String;SZ)J
    .locals 12

    .line 1
    move-object v11, p0

    .line 2
    iget-wide v1, v11, Lio/objectbox/tree/Tree;->a:J

    .line 3
    .line 4
    const/4 v10, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move-wide v3, p1

    .line 7
    move-wide v5, p3

    .line 8
    move-object/from16 v7, p5

    .line 9
    .line 10
    move/from16 v8, p6

    .line 11
    .line 12
    move/from16 v9, p7

    .line 13
    .line 14
    invoke-virtual/range {v0 .. v10}, Lio/objectbox/tree/Tree;->nativePutMetaLeaf(JJJLjava/lang/String;SZLjava/lang/String;)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    return-wide v0
.end method

.method public final synthetic a0(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    invoke-static {v0}, LS9/j;->d(Lio/objectbox/BoxStore;)Lio/objectbox/Transaction;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 8
    .line 9
    invoke-static {v0}, LS9/j;->g(Lio/objectbox/Transaction;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    invoke-virtual {p0, v1, v2, v3, v4}, Lio/objectbox/tree/Tree;->nativeSetTransaction(JJ)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-wide v0, p0, Lio/objectbox/tree/Tree;->a:J

    .line 24
    .line 25
    invoke-virtual {p0, v0, v1}, Lio/objectbox/tree/Tree;->nativeClearTransaction(J)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-object p1

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-wide v0, p0, Lio/objectbox/tree/Tree;->a:J

    .line 33
    .line 34
    invoke-virtual {p0, v0, v1}, Lio/objectbox/tree/Tree;->nativeClearTransaction(J)V

    .line 35
    .line 36
    .line 37
    :cond_1
    throw p1
.end method

.method public c1(JJLjava/lang/String;SZLjava/lang/String;)J
    .locals 12
    .param p8    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    move-object v11, p0

    .line 2
    iget-wide v1, v11, Lio/objectbox/tree/Tree;->a:J

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p3

    .line 7
    move-object/from16 v7, p5

    .line 8
    .line 9
    move/from16 v8, p6

    .line 10
    .line 11
    move/from16 v9, p7

    .line 12
    .line 13
    move-object/from16 v10, p8

    .line 14
    .line 15
    invoke-virtual/range {v0 .. v10}, Lio/objectbox/tree/Tree;->nativePutMetaLeaf(JJJLjava/lang/String;SZLjava/lang/String;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    return-wide v0
.end method

.method public close()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/tree/Tree;->nativeDelete(J)V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iput-wide v0, p0, Lio/objectbox/tree/Tree;->a:J

    .line 9
    .line 10
    return-void
.end method

.method public final synthetic d0(Ljava/lang/Runnable;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    invoke-static {v0}, LS9/j;->d(Lio/objectbox/BoxStore;)Lio/objectbox/Transaction;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 8
    .line 9
    invoke-static {v0}, LS9/j;->g(Lio/objectbox/Transaction;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    invoke-virtual {p0, v1, v2, v3, v4}, Lio/objectbox/tree/Tree;->nativeSetTransaction(JJ)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-wide v0, p0, Lio/objectbox/tree/Tree;->a:J

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Lio/objectbox/tree/Tree;->nativeClearTransaction(J)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-wide v0, p0, Lio/objectbox/tree/Tree;->a:J

    .line 32
    .line 33
    invoke-virtual {p0, v0, v1}, Lio/objectbox/tree/Tree;->nativeClearTransaction(J)V

    .line 34
    .line 35
    .line 36
    :cond_1
    throw p1
.end method

.method public f(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Tree;->j(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lio/objectbox/BoxStore;->k(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public g(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Tree;->j(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lio/objectbox/BoxStore;->p(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public i(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lio/objectbox/tree/Tree;->b:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Tree;->j(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lio/objectbox/BoxStore;->p(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return-object p1

    .line 12
    :catch_0
    move-exception p1

    .line 13
    new-instance v0, Ljava/lang/RuntimeException;

    .line 14
    .line 15
    const-string v1, "Callable threw exception"

    .line 16
    .line 17
    invoke-direct {v0, v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public i0(Lia/b;)J
    .locals 11

    .line 1
    invoke-virtual {p1}, Lia/b;->f()J

    .line 2
    .line 3
    .line 4
    move-result-wide v3

    .line 5
    invoke-virtual {p1}, Lia/b;->i()J

    .line 6
    .line 7
    .line 8
    move-result-wide v5

    .line 9
    invoke-virtual {p1}, Lia/b;->h()J

    .line 10
    .line 11
    .line 12
    move-result-wide v7

    .line 13
    invoke-virtual {p1}, Lia/b;->l()S

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/16 v1, 0x17

    .line 18
    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, "Unsupported value type: "

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Lia/b;->l()S

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-direct {v0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v0

    .line 51
    :pswitch_0
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 52
    .line 53
    invoke-virtual {p1}, Lia/b;->e()D

    .line 54
    .line 55
    .line 56
    move-result-wide v9

    .line 57
    move-object v0, p0

    .line 58
    invoke-virtual/range {v0 .. v10}, Lio/objectbox/tree/Tree;->nativePutValueFP(JJJJD)J

    .line 59
    .line 60
    .line 61
    move-result-wide v0

    .line 62
    return-wide v0

    .line 63
    :pswitch_1
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 64
    .line 65
    invoke-virtual {p1}, Lia/b;->g()J

    .line 66
    .line 67
    .line 68
    move-result-wide v9

    .line 69
    move-object v0, p0

    .line 70
    invoke-virtual/range {v0 .. v10}, Lio/objectbox/tree/Tree;->nativePutValueInteger(JJJJJ)J

    .line 71
    .line 72
    .line 73
    move-result-wide v0

    .line 74
    return-wide v0

    .line 75
    :cond_0
    :pswitch_2
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 76
    .line 77
    invoke-virtual {p1}, Lia/b;->j()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    move-object v0, p0

    .line 82
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/tree/Tree;->nativePutValueString(JJJJLjava/lang/String;)J

    .line 83
    .line 84
    .line 85
    move-result-wide v0

    .line 86
    return-wide v0

    .line 87
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method

.method public final j(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TT;>;)",
            "Ljava/util/concurrent/Callable<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lia/d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lia/d;-><init>(Lio/objectbox/tree/Tree;Ljava/util/concurrent/Callable;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final k(Ljava/lang/Runnable;)Ljava/lang/Runnable;
    .locals 1

    .line 1
    new-instance v0, Lia/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lia/c;-><init>(Lio/objectbox/tree/Tree;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public l1(JJD)J
    .locals 12

    .line 1
    move-object v11, p0

    .line 2
    iget-wide v1, v11, Lio/objectbox/tree/Tree;->a:J

    .line 3
    .line 4
    const-wide/16 v3, 0x0

    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-wide v5, p1

    .line 8
    move-wide v7, p3

    .line 9
    move-wide/from16 v9, p5

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v10}, Lio/objectbox/tree/Tree;->nativePutValueFP(JJJJD)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public m(J)Ljava/lang/Double;
    .locals 0
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/tree/Tree;->u(J)Lia/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lia/b;->a()Ljava/lang/Double;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return-object p1
.end method

.method public native nativeClearTransaction(J)V
.end method

.method public native nativeGetLeafById(JJ)Lio/objectbox/tree/LeafNode;
.end method

.method public native nativeGetRootId(J)J
.end method

.method public native nativePutBranch(JJJJLjava/lang/String;)J
    .param p9    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativePutMetaBranch(JJJLjava/lang/String;Ljava/lang/String;)J
    .param p8    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativePutMetaBranches(JJ[Ljava/lang/String;)[J
.end method

.method public native nativePutMetaLeaf(JJJLjava/lang/String;SZLjava/lang/String;)J
    .param p10    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativePutValueFP(JJJJD)J
.end method

.method public native nativePutValueInteger(JJJJJ)J
.end method

.method public native nativePutValueString(JJJJLjava/lang/String;)J
    .param p9    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetTransaction(JJ)Z
.end method

.method public p()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public p0(JJ)J
    .locals 10

    .line 1
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    const-wide/16 v3, 0x0

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v5, p1

    .line 8
    move-wide v7, p3

    .line 9
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/tree/Tree;->nativePutBranch(JJJJLjava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method public q1(JJJ)J
    .locals 12

    .line 1
    move-object v11, p0

    .line 2
    iget-wide v1, v11, Lio/objectbox/tree/Tree;->a:J

    .line 3
    .line 4
    const-wide/16 v3, 0x0

    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-wide v5, p1

    .line 8
    move-wide v7, p3

    .line 9
    move-wide/from16 v9, p5

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v10}, Lio/objectbox/tree/Tree;->nativePutValueInteger(JJJJJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public s(J)Ljava/lang/Long;
    .locals 0
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/tree/Tree;->u(J)Lia/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lia/b;->b()Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return-object p1
.end method

.method public t0(JJJLjava/lang/String;)J
    .locals 11
    .param p7    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    move-object v10, p0

    .line 2
    iget-wide v1, v10, Lio/objectbox/tree/Tree;->a:J

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p3

    .line 7
    move-wide/from16 v7, p5

    .line 8
    .line 9
    move-object/from16 v9, p7

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/tree/Tree;->nativePutBranch(JJJJLjava/lang/String;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public u(J)Lia/b;
    .locals 2
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1, p2}, Lio/objectbox/tree/Tree;->nativeGetLeafById(JJ)Lio/objectbox/tree/LeafNode;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    new-instance p2, Lia/b;

    .line 12
    .line 13
    invoke-direct {p2, p1}, Lia/b;-><init>(Lio/objectbox/tree/LeafNode;)V

    .line 14
    .line 15
    .line 16
    return-object p2
.end method

.method public y0(JJLjava/lang/String;)J
    .locals 10
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iget-wide v1, p0, Lio/objectbox/tree/Tree;->a:J

    .line 2
    .line 3
    const-wide/16 v3, 0x0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move-wide v5, p1

    .line 7
    move-wide v7, p3

    .line 8
    move-object v9, p5

    .line 9
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/tree/Tree;->nativePutBranch(JJJJLjava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method public y1(JJJD)J
    .locals 12

    .line 1
    move-object v11, p0

    .line 2
    iget-wide v1, v11, Lio/objectbox/tree/Tree;->a:J

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p3

    .line 7
    move-wide/from16 v7, p5

    .line 8
    .line 9
    move-wide/from16 v9, p7

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v10}, Lio/objectbox/tree/Tree;->nativePutValueFP(JJJJD)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method
