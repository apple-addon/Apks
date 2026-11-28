.class public abstract Lio/objectbox/Cursor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation build LV9/a;
.end annotation

.annotation build LV9/c;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/io/Closeable;"
    }
.end annotation

.annotation build Ljavax/annotation/concurrent/NotThreadSafe;
.end annotation


# static fields
.field public static h:Z = false
    .annotation build LV9/c;
    .end annotation
.end field

.field public static i:Z = false
    .annotation build LV9/c;
    .end annotation
.end field

.field public static final j:I = 0x1

.field public static final k:I = 0x2


# instance fields
.field public final a:Lio/objectbox/Transaction;

.field public final b:J

.field public final c:LS9/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/h<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final d:Lio/objectbox/BoxStore;

.field public final e:Z

.field public f:Z

.field public final g:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Lio/objectbox/Transaction;JLS9/h;Lio/objectbox/BoxStore;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/Transaction;",
            "J",
            "LS9/h<",
            "TT;>;",
            "Lio/objectbox/BoxStore;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_3

    .line 5
    .line 6
    iput-object p1, p0, Lio/objectbox/Cursor;->a:Lio/objectbox/Transaction;

    .line 7
    .line 8
    invoke-virtual {p1}, Lio/objectbox/Transaction;->isReadOnly()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput-boolean p1, p0, Lio/objectbox/Cursor;->e:Z

    .line 13
    .line 14
    iput-wide p2, p0, Lio/objectbox/Cursor;->b:J

    .line 15
    .line 16
    iput-object p4, p0, Lio/objectbox/Cursor;->c:LS9/h;

    .line 17
    .line 18
    iput-object p5, p0, Lio/objectbox/Cursor;->d:Lio/objectbox/BoxStore;

    .line 19
    .line 20
    invoke-interface {p4}, LS9/h;->p0()[LS9/m;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    array-length p4, p1

    .line 25
    const/4 v0, 0x0

    .line 26
    :goto_0
    if-ge v0, p4, :cond_1

    .line 27
    .line 28
    aget-object v1, p1, v0

    .line 29
    .line 30
    invoke-virtual {v1}, LS9/m;->c0()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    iget-object v2, v1, LS9/m;->h:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p0, v2}, Lio/objectbox/Cursor;->C(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {v1, v2}, LS9/m;->Z0(I)V

    .line 43
    .line 44
    .line 45
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-boolean p1, Lio/objectbox/Cursor;->h:Z

    .line 49
    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    new-instance p1, Ljava/lang/Throwable;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const/4 p1, 0x0

    .line 59
    :goto_1
    iput-object p1, p0, Lio/objectbox/Cursor;->g:Ljava/lang/Throwable;

    .line 60
    .line 61
    invoke-virtual {p0, p2, p3, p5}, Lio/objectbox/Cursor;->nativeSetBoxStoreForEntities(JLjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 66
    .line 67
    const-string p2, "Transaction is null"

    .line 68
    .line 69
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p1
.end method

.method public static native collect002033(JJIIJIJIFIFIFIDIDID)J
.end method

.method public static native collect004000(JJIIJIJIJIJ)J
.end method

.method public static native collect313311(JJIILjava/lang/String;ILjava/lang/String;ILjava/lang/String;I[BIJIJIJIIIIIIIFID)J
    .param p6    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p12    # [B
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collect400000(JJIILjava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)J
    .param p6    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collect430000(JJIILjava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;I[BI[BI[B)J
    .param p6    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p14    # [B
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p16    # [B
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p18    # [B
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collectBooleanArray(JJII[Z)J
    .param p6    # [Z
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collectCharArray(JJII[C)J
    .param p6    # [C
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collectDoubleArray(JJII[D)J
    .param p6    # [D
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collectFloatArray(JJII[F)J
    .param p6    # [F
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collectIntArray(JJII[I)J
    .param p6    # [I
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collectLongArray(JJII[J)J
    .param p6    # [J
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collectShortArray(JJII[S)J
    .param p6    # [S
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collectStringArray(JJII[Ljava/lang/String;)J
    .param p6    # [Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static native collectStringList(JJIILjava/util/List;)J
    .param p6    # Ljava/util/List;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJII",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)J"
        }
    .end annotation
.end method

.method public static native nativeDeleteEntity(JJ)Z
.end method

.method public static native nativeFirstEntity(J)Ljava/lang/Object;
.end method

.method public static native nativeGetEntity(JJ)Ljava/lang/Object;
.end method

.method public static native nativeLookupKeyUsingIndex(JILjava/lang/String;)J
.end method

.method public static native nativeNextEntity(J)Ljava/lang/Object;
.end method

.method public static native nativeSeek(JJ)Z
.end method


# virtual methods
.method public abstract B0(Ljava/lang/Object;)J
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)J"
        }
    .end annotation
.end method

.method public C(Ljava/lang/String;)I
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1}, Lio/objectbox/Cursor;->nativePropertyId(JLjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public D(IIJZ)Ljava/util/List;
    .locals 8
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIJZ)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-wide v1, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move v3, p1

    .line 5
    move v4, p2

    .line 6
    move-wide v5, p3

    .line 7
    move v7, p5

    .line 8
    invoke-virtual/range {v0 .. v7}, Lio/objectbox/Cursor;->nativeGetRelationEntities(JIIJZ)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public H(IIJZ)[J
    .locals 8
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-wide v1, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move v3, p1

    .line 5
    move v4, p2

    .line 6
    move-wide v5, p3

    .line 7
    move v7, p5

    .line 8
    invoke-virtual/range {v0 .. v7}, Lio/objectbox/Cursor;->nativeGetRelationIds(JIIJZ)[J

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public I0()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lio/objectbox/Cursor;->nativeRenew(J)J

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public J(Ljava/lang/Class;)Lio/objectbox/Cursor;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TARGET:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TTARGET;>;)",
            "Lio/objectbox/Cursor<",
            "TTARGET;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/Cursor;->d:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/objectbox/BoxStore;->q1(Ljava/lang/Class;)LS9/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 8
    .line 9
    invoke-interface {p1}, LS9/h;->Y0()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0, v0, v1, v2}, Lio/objectbox/Cursor;->nativeGetCursorFor(JI)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    invoke-interface {p1}, LS9/h;->B0()LZ9/b;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v2, p0, Lio/objectbox/Cursor;->a:Lio/objectbox/Transaction;

    .line 22
    .line 23
    iget-object v3, p0, Lio/objectbox/Cursor;->d:Lio/objectbox/BoxStore;

    .line 24
    .line 25
    invoke-interface {p1, v2, v0, v1, v3}, LZ9/b;->a(Lio/objectbox/Transaction;JLio/objectbox/BoxStore;)Lio/objectbox/Cursor;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public N0(J)Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, Lio/objectbox/Cursor;->nativeSeek(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public X()Lio/objectbox/Transaction;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/Cursor;->a:Lio/objectbox/Transaction;

    .line 2
    .line 3
    return-object v0
.end method

.method public a0()J
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public c(Ljava/util/List;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TARGET:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TTARGET;>;",
            "Ljava/lang/Class<",
            "TTARGET;>;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lio/objectbox/relation/ToMany;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Lio/objectbox/relation/ToMany;

    .line 6
    .line 7
    invoke-virtual {p1}, Lio/objectbox/relation/ToMany;->r()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lio/objectbox/Cursor;->J(Ljava/lang/Class;)Lio/objectbox/Cursor;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    :try_start_0
    invoke-virtual {p1, p0, p2}, Lio/objectbox/relation/ToMany;->q(Lio/objectbox/Cursor;Lio/objectbox/Cursor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p2}, Lio/objectbox/Cursor;->close()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    :try_start_1
    invoke-virtual {p2}, Lio/objectbox/Cursor;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_1
    move-exception p2

    .line 34
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    :goto_0
    throw p1

    .line 38
    :cond_1
    :goto_1
    return-void
.end method

.method public declared-synchronized close()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lio/objectbox/Cursor;->f:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/objectbox/Cursor;->f:Z

    .line 8
    .line 9
    iget-object v0, p0, Lio/objectbox/Cursor;->a:Lio/objectbox/Transaction;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lio/objectbox/Transaction;->k()Lio/objectbox/BoxStore;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lio/objectbox/BoxStore;->isClosed()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 24
    .line 25
    invoke-virtual {p0, v0, v1}, Lio/objectbox/Cursor;->nativeDestroy(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :goto_1
    monitor-exit p0

    .line 34
    throw v0
.end method

.method public d0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/Cursor;->a:Lio/objectbox/Transaction;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/objectbox/Transaction;->s()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e(J)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1, p2}, Lio/objectbox/Cursor;->nativeCount(JJ)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public f()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lio/objectbox/Cursor;->nativeDeleteAll(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public finalize()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lio/objectbox/Cursor;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-boolean v0, p0, Lio/objectbox/Cursor;->e:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-boolean v0, Lio/objectbox/Cursor;->i:Z

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    :cond_0
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 14
    .line 15
    const-string v1, "Cursor was not closed."

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lio/objectbox/Cursor;->g:Ljava/lang/Throwable;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const-string v1, "Cursor was initially created here:"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lio/objectbox/Cursor;->g:Ljava/lang/Throwable;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {v0}, Ljava/io/PrintStream;->flush()V

    .line 35
    .line 36
    .line 37
    :cond_2
    invoke-virtual {p0}, Lio/objectbox/Cursor;->close()V

    .line 38
    .line 39
    .line 40
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 41
    .line 42
    .line 43
    :cond_3
    return-void
.end method

.method public g(J)Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, Lio/objectbox/Cursor;->nativeDeleteEntity(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public i()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/Cursor;->nativeFirstEntity(J)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i0(ILjava/lang/String;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, Lio/objectbox/Cursor;->nativeLookupKeyUsingIndex(JILjava/lang/String;)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public isClosed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lio/objectbox/Cursor;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public j(J)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TT;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, Lio/objectbox/Cursor;->nativeGetEntity(JJ)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public k()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lio/objectbox/Cursor;->nativeGetAllEntities(J)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m(ILS9/m;J)Ljava/util/List;
    .locals 7
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LS9/m<",
            "*>;J)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-wide v1, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-virtual {p2}, LS9/m;->B()I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move v3, p1

    .line 9
    move-wide v5, p3

    .line 10
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/Cursor;->nativeGetBacklinkEntities(JIIJ)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object p1

    .line 15
    :catch_0
    move-exception p1

    .line 16
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance p4, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v0, "Please check if the given property belongs to a valid @Relation: "

    .line 24
    .line 25
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-direct {p3, p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    throw p3
.end method

.method public native nativeCount(JJ)J
.end method

.method public native nativeDeleteAll(J)V
.end method

.method public native nativeDestroy(J)V
.end method

.method public native nativeGetAllEntities(J)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end method

.method public native nativeGetBacklinkEntities(JIIJ)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JIIJ)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end method

.method public native nativeGetBacklinkIds(JIIJ)[J
.end method

.method public native nativeGetCursorFor(JI)J
.end method

.method public native nativeGetRelationEntities(JIIJZ)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JIIJZ)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end method

.method public native nativeGetRelationIds(JIIJZ)[J
.end method

.method public native nativeModifyRelations(JIJ[JZ)V
.end method

.method public native nativeModifyRelationsSingle(JIJJZ)V
.end method

.method public native nativePropertyId(JLjava/lang/String;)I
.end method

.method public native nativeRenew(J)J
.end method

.method public native nativeSetBoxStoreForEntities(JLjava/lang/Object;)V
.end method

.method public p(ILS9/m;J)[J
    .locals 7
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LS9/m<",
            "*>;J)[J"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-wide v1, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-virtual {p2}, LS9/m;->B()I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move v3, p1

    .line 9
    move-wide v5, p3

    .line 10
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/Cursor;->nativeGetBacklinkIds(JIIJ)[J

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object p1

    .line 15
    :catch_0
    move-exception p1

    .line 16
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance p4, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v0, "Please check if the given property belongs to a valid @Relation: "

    .line 24
    .line 25
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-direct {p3, p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    throw p3
.end method

.method public p0(IJ[JZ)V
    .locals 8
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-wide v1, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move v3, p1

    .line 5
    move-wide v4, p2

    .line 6
    move-object v6, p4

    .line 7
    move v7, p5

    .line 8
    invoke-virtual/range {v0 .. v7}, Lio/objectbox/Cursor;->nativeModifyRelations(JIJ[JZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public s()LS9/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LS9/h<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/Cursor;->c:LS9/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public t0(IJJZ)V
    .locals 9
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-wide v1, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move v3, p1

    .line 5
    move-wide v4, p2

    .line 6
    move-wide v6, p4

    .line 7
    move v8, p6

    .line 8
    invoke-virtual/range {v0 .. v8}, Lio/objectbox/Cursor;->nativeModifyRelationsSingle(JIJJZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Cursor "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-wide v1, p0, Lio/objectbox/Cursor;->b:J

    .line 12
    .line 13
    const/16 v3, 0x10

    .line 14
    .line 15
    invoke-static {v1, v2, v3}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lio/objectbox/Cursor;->isClosed()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    const-string v1, "(closed)"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string v1, ""

    .line 32
    .line 33
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public abstract u(Ljava/lang/Object;)J
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)J"
        }
    .end annotation
.end method

.method public y0()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/Cursor;->b:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/Cursor;->nativeNextEntity(J)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
