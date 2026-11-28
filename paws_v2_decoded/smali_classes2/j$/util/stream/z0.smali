.class public abstract Lj$/util/stream/z0;
.super Lj$/util/stream/a;
.source "SourceFile"

# interfaces
.implements Lj$/util/stream/IntStream;


# direct methods
.method public static Q0(Lj$/util/Spliterator;)Lj$/util/x0;
    .locals 1

    .line 118
    instance-of v0, p0, Lj$/util/x0;

    if-eqz v0, :cond_0

    .line 119
    check-cast p0, Lj$/util/x0;

    return-object p0

    .line 122
    :cond_0
    sget-boolean p0, Lj$/util/stream/y7;->a:Z

    if-eqz p0, :cond_1

    .line 123
    const-class p0, Lj$/util/stream/a;

    const-string v0, "using IntStream.adapt(Spliterator<Integer> s)"

    invoke-static {p0, v0}, Lj$/util/stream/y7;->a(Ljava/lang/Class;Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0

    .line 125
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string v0, "IntStream.adapt(Spliterator<Integer> s)"

    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final G0(Lj$/util/stream/a;Lj$/util/Spliterator;ZLjava/util/function/IntFunction;)Lj$/util/stream/z1;
    .locals 0

    .line 142
    invoke-static {p1, p2, p3}, Lj$/util/stream/p3;->d0(Lj$/util/stream/p3;Lj$/util/Spliterator;Z)Lj$/util/stream/v1;

    move-result-object p1

    return-object p1
.end method

.method public final H0(Lj$/util/Spliterator;Lj$/util/stream/e5;)Z
    .locals 3

    .line 160
    invoke-static {p1}, Lj$/util/stream/z0;->Q0(Lj$/util/Spliterator;)Lj$/util/x0;

    move-result-object p1

    .line 99
    instance-of v0, p2, Ljava/util/function/IntConsumer;

    if-eqz v0, :cond_0

    .line 100
    move-object v0, p2

    check-cast v0, Ljava/util/function/IntConsumer;

    goto :goto_0

    .line 103
    :cond_0
    sget-boolean v0, Lj$/util/stream/y7;->a:Z

    if-nez v0, :cond_3

    .line 219
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    new-instance v0, Lj$/util/i0;

    const/4 v1, 0x1

    invoke-direct {v0, p2, v1}, Lj$/util/i0;-><init>(Ljava/util/function/Consumer;I)V

    .line 163
    :cond_1
    :goto_0
    invoke-interface {p2}, Lj$/util/stream/e5;->e()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-interface {p1, v0}, Lj$/util/x0;->tryAdvance(Ljava/util/function/IntConsumer;)Z

    move-result v2

    if-nez v2, :cond_1

    :cond_2
    return v1

    .line 104
    :cond_3
    const-class p1, Lj$/util/stream/a;

    const-string p2, "using IntStream.adapt(Sink<Integer> s)"

    invoke-static {p1, p2}, Lj$/util/stream/y7;->a(Ljava/lang/Class;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final I0()Lj$/util/stream/s6;
    .locals 1

    .line 134
    sget-object v0, Lj$/util/stream/s6;->INT_VALUE:Lj$/util/stream/s6;

    return-object v0
.end method

.method public final P0(Lj$/util/stream/a;Ljava/util/function/Supplier;Z)Lj$/util/Spliterator;
    .locals 1

    .line 149
    new-instance v0, Lj$/util/stream/e7;

    .line 328
    invoke-direct {v0, p1, p2, p3}, Lj$/util/stream/t6;-><init>(Lj$/util/stream/a;Ljava/util/function/Supplier;Z)V

    return-object v0
.end method

.method public final a()Lj$/util/stream/IntStream;
    .locals 1

    .line 415
    sget v0, Lj$/util/stream/f8;->a:I

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final asDoubleStream()Lj$/util/stream/z;
    .locals 3

    .line 218
    new-instance v0, Lj$/util/stream/s;

    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 90
    invoke-direct {v0, p0, v1, v2}, Lj$/util/stream/s;-><init>(Lj$/util/stream/a;II)V

    return-object v0
.end method

.method public final asLongStream()Lj$/util/stream/k1;
    .locals 3

    .line 203
    new-instance v0, Lj$/util/stream/t0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 91
    invoke-direct {v0, p0, v1, v2}, Lj$/util/stream/t0;-><init>(Lj$/util/stream/a;II)V

    return-object v0
.end method

.method public final average()Lj$/util/b0;
    .locals 6

    .line 469
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0xf

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 469
    new-instance v1, Lj$/util/stream/c0;

    const/16 v2, 0x10

    .line 0
    invoke-direct {v1, v2}, Lj$/util/stream/c0;-><init>(I)V

    .line 469
    new-instance v2, Lj$/util/stream/c0;

    const/16 v3, 0x11

    .line 0
    invoke-direct {v2, v3}, Lj$/util/stream/c0;-><init>(I)V

    .line 469
    invoke-virtual {p0, v0, v1, v2}, Lj$/util/stream/z0;->collect(Ljava/util/function/Supplier;Ljava/util/function/ObjIntConsumer;Ljava/util/function/BiConsumer;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [J

    const/4 v1, 0x0

    .line 478
    aget-wide v1, v0, v1

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-lez v5, :cond_0

    const/4 v3, 0x1

    .line 479
    aget-wide v3, v0, v3

    long-to-double v3, v3

    long-to-double v0, v1

    div-double/2addr v3, v0

    .line 113
    new-instance v0, Lj$/util/b0;

    invoke-direct {v0, v3, v4}, Lj$/util/b0;-><init>(D)V

    return-object v0

    .line 480
    :cond_0
    sget-object v0, Lj$/util/b0;->c:Lj$/util/b0;

    return-object v0
.end method

.method public final b()Lj$/util/stream/IntStream;
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final boxed()Lj$/util/stream/Stream;
    .locals 4

    .line 233
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0x9

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 174
    new-instance v1, Lj$/util/stream/p;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3, v0, v2}, Lj$/util/stream/p;-><init>(Lj$/util/stream/a;ILjava/lang/Object;I)V

    return-object v1
.end method

.method public final c()Lj$/util/stream/IntStream;
    .locals 1

    .line 420
    sget v0, Lj$/util/stream/f8;->a:I

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final collect(Ljava/util/function/Supplier;Ljava/util/function/ObjIntConsumer;Ljava/util/function/BiConsumer;)Ljava/lang/Object;
    .locals 6

    .line 219
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 504
    new-instance v2, Lj$/util/stream/n;

    const/4 v0, 0x1

    invoke-direct {v2, p3, v0}, Lj$/util/stream/n;-><init>(Ljava/util/function/BiConsumer;I)V

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 403
    new-instance v0, Lj$/util/stream/u3;

    sget-object v1, Lj$/util/stream/s6;->INT_VALUE:Lj$/util/stream/s6;

    const/4 v5, 0x4

    move-object v4, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, Lj$/util/stream/u3;-><init>(Lj$/util/stream/s6;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 508
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final count()J
    .locals 2

    .line 422
    new-instance v0, Lj$/util/stream/w3;

    const/4 v1, 0x3

    .line 899
    invoke-direct {v0, v1}, Lj$/util/stream/w3;-><init>(I)V

    .line 464
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0
.end method

.method public final distinct()Lj$/util/stream/IntStream;
    .locals 3

    .line 432
    invoke-virtual {p0}, Lj$/util/stream/z0;->boxed()Lj$/util/stream/Stream;

    move-result-object v0

    check-cast v0, Lj$/util/stream/x4;

    invoke-virtual {v0}, Lj$/util/stream/x4;->distinct()Lj$/util/stream/Stream;

    move-result-object v0

    new-instance v1, Lj$/util/stream/c0;

    const/16 v2, 0x8

    .line 0
    invoke-direct {v1, v2}, Lj$/util/stream/c0;-><init>(I)V

    .line 432
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->mapToInt(Ljava/util/function/ToIntFunction;)Lj$/util/stream/IntStream;

    move-result-object v0

    return-object v0
.end method

.method public final findAny()Lj$/util/c0;
    .locals 1

    .line 71
    sget-object v0, Lj$/util/stream/d0;->d:Lj$/util/stream/a0;

    .line 533
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj$/util/c0;

    return-object v0
.end method

.method public final findFirst()Lj$/util/c0;
    .locals 1

    .line 71
    sget-object v0, Lj$/util/stream/d0;->c:Lj$/util/stream/a0;

    .line 528
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj$/util/c0;

    return-object v0
.end method

.method public forEach(Ljava/util/function/IntConsumer;)V
    .locals 2

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    new-instance v0, Lj$/util/stream/k0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lj$/util/stream/k0;-><init>(Ljava/util/function/IntConsumer;Z)V

    .line 439
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    return-void
.end method

.method public forEachOrdered(Ljava/util/function/IntConsumer;)V
    .locals 2

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    new-instance v0, Lj$/util/stream/k0;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lj$/util/stream/k0;-><init>(Ljava/util/function/IntConsumer;Z)V

    .line 444
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    return-void
.end method

.method public final g()Lj$/util/stream/z;
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final iterator()Lj$/util/l0;
    .locals 2

    .line 191
    invoke-virtual {p0}, Lj$/util/stream/z0;->spliterator()Lj$/util/x0;

    move-result-object v0

    .line 741
    new-instance v1, Lj$/util/g1;

    invoke-direct {v1, v0}, Lj$/util/g1;-><init>(Lj$/util/x0;)V

    return-object v1
.end method

.method public bridge synthetic iterator()Ljava/util/Iterator;
    .locals 1

    .line 550
    invoke-virtual {p0}, Lj$/util/stream/z0;->iterator()Lj$/util/l0;

    move-result-object v0

    return-object v0
.end method

.method public final l()Lj$/util/stream/k1;
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final limit(J)Lj$/util/stream/IntStream;
    .locals 3

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    .line 400
    invoke-static {p0, v0, v1, p1, p2}, Lj$/util/stream/p3;->v0(Lj$/util/stream/z0;JJ)Lj$/util/stream/i5;

    move-result-object p1

    return-object p1

    .line 399
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final map(Ljava/util/function/IntUnaryOperator;)Lj$/util/stream/IntStream;
    .locals 3

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 239
    new-instance v0, Lj$/util/stream/r0;

    sget v1, Lj$/util/stream/r6;->p:I

    sget v2, Lj$/util/stream/r6;->n:I

    or-int/2addr v1, v2

    const/4 v2, 0x1

    invoke-direct {v0, p0, v1, p1, v2}, Lj$/util/stream/r0;-><init>(Lj$/util/stream/a;ILjava/lang/Object;I)V

    return-object v0
.end method

.method public final mapToObj(Ljava/util/function/IntFunction;)Lj$/util/stream/Stream;
    .locals 3

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    sget v0, Lj$/util/stream/r6;->p:I

    sget v1, Lj$/util/stream/r6;->n:I

    or-int/2addr v0, v1

    .line 174
    new-instance v1, Lj$/util/stream/p;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v0, p1, v2}, Lj$/util/stream/p;-><init>(Lj$/util/stream/a;ILjava/lang/Object;I)V

    return-object v1
.end method

.method public final max()Lj$/util/c0;
    .locals 2

    .line 459
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0xe

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 459
    invoke-virtual {p0, v0}, Lj$/util/stream/z0;->reduce(Ljava/util/function/IntBinaryOperator;)Lj$/util/c0;

    move-result-object v0

    return-object v0
.end method

.method public final min()Lj$/util/c0;
    .locals 2

    .line 454
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0xa

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 454
    invoke-virtual {p0, v0}, Lj$/util/stream/z0;->reduce(Ljava/util/function/IntBinaryOperator;)Lj$/util/c0;

    move-result-object v0

    return-object v0
.end method

.method public final o()Z
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final peek(Ljava/util/function/IntConsumer;)Lj$/util/stream/IntStream;
    .locals 1

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 379
    new-instance v0, Lj$/util/stream/r0;

    invoke-direct {v0, p0, p1}, Lj$/util/stream/r0;-><init>(Lj$/util/stream/z0;Ljava/util/function/IntConsumer;)V

    return-object v0
.end method

.method public final q(Lj$/util/stream/i0;)Lj$/util/stream/IntStream;
    .locals 3

    .line 296
    new-instance v0, Lj$/util/stream/r0;

    sget v1, Lj$/util/stream/r6;->p:I

    sget v2, Lj$/util/stream/r6;->n:I

    or-int/2addr v1, v2

    sget v2, Lj$/util/stream/r6;->t:I

    or-int/2addr v1, v2

    const/4 v2, 0x2

    invoke-direct {v0, p0, v1, p1, v2}, Lj$/util/stream/r0;-><init>(Lj$/util/stream/a;ILjava/lang/Object;I)V

    return-object v0
.end method

.method public final reduce(ILjava/util/function/IntBinaryOperator;)I
    .locals 2

    .line 219
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 310
    new-instance v0, Lj$/util/stream/f4;

    sget-object v1, Lj$/util/stream/s6;->INT_VALUE:Lj$/util/stream/s6;

    invoke-direct {v0, v1, p2, p1}, Lj$/util/stream/f4;-><init>(Lj$/util/stream/s6;Ljava/util/function/IntBinaryOperator;I)V

    .line 491
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1
.end method

.method public final reduce(Ljava/util/function/IntBinaryOperator;)Lj$/util/c0;
    .locals 3

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 360
    new-instance v0, Lj$/util/stream/s3;

    sget-object v1, Lj$/util/stream/s6;->INT_VALUE:Lj$/util/stream/s6;

    const/4 v2, 0x3

    invoke-direct {v0, v1, p1, v2}, Lj$/util/stream/s3;-><init>(Lj$/util/stream/s6;Ljava/lang/Object;I)V

    .line 496
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lj$/util/c0;

    return-object p1
.end method

.method public final s()Z
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final skip(J)Lj$/util/stream/IntStream;
    .locals 3

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_1

    if-nez v2, :cond_0

    return-object p0

    :cond_0
    const-wide/16 v0, -0x1

    .line 410
    invoke-static {p0, p1, p2, v0, v1}, Lj$/util/stream/p3;->v0(Lj$/util/stream/z0;JJ)Lj$/util/stream/i5;

    move-result-object p1

    return-object p1

    .line 406
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final sorted()Lj$/util/stream/IntStream;
    .locals 3

    .line 73
    new-instance v0, Lj$/util/stream/x5;

    .line 171
    sget v1, Lj$/util/stream/r6;->q:I

    sget v2, Lj$/util/stream/r6;->o:I

    or-int/2addr v1, v2

    .line 91
    invoke-direct {v0, p0, v1}, Lj$/util/stream/a;-><init>(Lj$/util/stream/a;I)V

    return-object v0
.end method

.method public final spliterator()Lj$/util/x0;
    .locals 1

    .line 196
    invoke-super {p0}, Lj$/util/stream/a;->spliterator()Lj$/util/Spliterator;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/z0;->Q0(Lj$/util/Spliterator;)Lj$/util/x0;

    move-result-object v0

    return-object v0
.end method

.method public final sum()I
    .locals 2

    .line 449
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0xd

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    const/4 v1, 0x0

    .line 449
    invoke-virtual {p0, v1, v0}, Lj$/util/stream/z0;->reduce(ILjava/util/function/IntBinaryOperator;)I

    move-result v0

    return v0
.end method

.method public final summaryStatistics()Lj$/util/x;
    .locals 4

    .line 485
    new-instance v0, Lj$/time/format/b;

    const/16 v1, 0xa

    .line 0
    invoke-direct {v0, v1}, Lj$/time/format/b;-><init>(I)V

    .line 485
    new-instance v1, Lj$/util/stream/c0;

    const/16 v2, 0xb

    .line 0
    invoke-direct {v1, v2}, Lj$/util/stream/c0;-><init>(I)V

    .line 485
    new-instance v2, Lj$/util/stream/c0;

    const/16 v3, 0xc

    .line 0
    invoke-direct {v2, v3}, Lj$/util/stream/c0;-><init>(I)V

    .line 485
    invoke-virtual {p0, v0, v1, v2}, Lj$/util/stream/z0;->collect(Ljava/util/function/Supplier;Ljava/util/function/ObjIntConsumer;Ljava/util/function/BiConsumer;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj$/util/x;

    return-object v0
.end method

.method public final toArray()[I
    .locals 2

    .line 538
    new-instance v0, Lj$/util/stream/c0;

    const/4 v1, 0x7

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 538
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->F0(Ljava/util/function/IntFunction;)Lj$/util/stream/z1;

    move-result-object v0

    check-cast v0, Lj$/util/stream/v1;

    invoke-static {v0}, Lj$/util/stream/p3;->p0(Lj$/util/stream/v1;)Lj$/util/stream/v1;

    move-result-object v0

    .line 539
    invoke-interface {v0}, Lj$/util/stream/y1;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [I

    return-object v0
.end method

.method public final x()Z
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final x0(JLjava/util/function/IntFunction;)Lj$/util/stream/r1;
    .locals 0

    .line 170
    invoke-static {p1, p2}, Lj$/util/stream/p3;->s0(J)Lj$/util/stream/p1;

    move-result-object p1

    return-object p1
.end method
