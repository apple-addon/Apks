.class public abstract Lj$/util/stream/h1;
.super Lj$/util/stream/a;
.source "SourceFile"

# interfaces
.implements Lj$/util/stream/k1;


# direct methods
.method public static Q0(Lj$/util/Spliterator;)Lj$/util/a1;
    .locals 1

    .line 117
    instance-of v0, p0, Lj$/util/a1;

    if-eqz v0, :cond_0

    .line 118
    check-cast p0, Lj$/util/a1;

    return-object p0

    .line 120
    :cond_0
    sget-boolean p0, Lj$/util/stream/y7;->a:Z

    if-eqz p0, :cond_1

    .line 121
    const-class p0, Lj$/util/stream/a;

    const-string v0, "using LongStream.adapt(Spliterator<Long> s)"

    invoke-static {p0, v0}, Lj$/util/stream/y7;->a(Ljava/lang/Class;Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0

    .line 123
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string v0, "LongStream.adapt(Spliterator<Long> s)"

    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final A()Lj$/util/stream/IntStream;
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final G0(Lj$/util/stream/a;Lj$/util/Spliterator;ZLjava/util/function/IntFunction;)Lj$/util/stream/z1;
    .locals 0

    .line 140
    invoke-static {p1, p2, p3}, Lj$/util/stream/p3;->e0(Lj$/util/stream/p3;Lj$/util/Spliterator;Z)Lj$/util/stream/x1;

    move-result-object p1

    return-object p1
.end method

.method public final H0(Lj$/util/Spliterator;Lj$/util/stream/e5;)Z
    .locals 3

    .line 158
    invoke-static {p1}, Lj$/util/stream/h1;->Q0(Lj$/util/Spliterator;)Lj$/util/a1;

    move-result-object p1

    .line 99
    instance-of v0, p2, Ljava/util/function/LongConsumer;

    if-eqz v0, :cond_0

    .line 100
    move-object v0, p2

    check-cast v0, Ljava/util/function/LongConsumer;

    goto :goto_0

    .line 102
    :cond_0
    sget-boolean v0, Lj$/util/stream/y7;->a:Z

    if-nez v0, :cond_3

    .line 219
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    new-instance v0, Lj$/util/m0;

    const/4 v1, 0x1

    invoke-direct {v0, p2, v1}, Lj$/util/m0;-><init>(Ljava/util/function/Consumer;I)V

    .line 161
    :cond_1
    :goto_0
    invoke-interface {p2}, Lj$/util/stream/e5;->e()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-interface {p1, v0}, Lj$/util/a1;->tryAdvance(Ljava/util/function/LongConsumer;)Z

    move-result v2

    if-nez v2, :cond_1

    :cond_2
    return v1

    .line 103
    :cond_3
    const-class p1, Lj$/util/stream/a;

    const-string p2, "using LongStream.adapt(Sink<Long> s)"

    invoke-static {p1, p2}, Lj$/util/stream/y7;->a(Ljava/lang/Class;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final I0()Lj$/util/stream/s6;
    .locals 1

    .line 132
    sget-object v0, Lj$/util/stream/s6;->LONG_VALUE:Lj$/util/stream/s6;

    return-object v0
.end method

.method public final P0(Lj$/util/stream/a;Ljava/util/function/Supplier;Z)Lj$/util/Spliterator;
    .locals 1

    .line 147
    new-instance v0, Lj$/util/stream/g7;

    .line 386
    invoke-direct {v0, p1, p2, p3}, Lj$/util/stream/t6;-><init>(Lj$/util/stream/a;Ljava/util/function/Supplier;Z)V

    return-object v0
.end method

.method public final a()Lj$/util/stream/k1;
    .locals 1

    .line 397
    sget v0, Lj$/util/stream/f8;->a:I

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final asDoubleStream()Lj$/util/stream/z;
    .locals 3

    .line 200
    new-instance v0, Lj$/util/stream/s;

    sget v1, Lj$/util/stream/r6;->n:I

    const/4 v2, 0x2

    .line 90
    invoke-direct {v0, p0, v1, v2}, Lj$/util/stream/s;-><init>(Lj$/util/stream/a;II)V

    return-object v0
.end method

.method public final average()Lj$/util/b0;
    .locals 6

    .line 447
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0x18

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 447
    new-instance v1, Lj$/util/stream/c0;

    const/16 v2, 0x19

    .line 0
    invoke-direct {v1, v2}, Lj$/util/stream/c0;-><init>(I)V

    .line 447
    new-instance v2, Lj$/util/stream/c0;

    const/16 v3, 0x1a

    .line 0
    invoke-direct {v2, v3}, Lj$/util/stream/c0;-><init>(I)V

    .line 447
    invoke-virtual {p0, v0, v1, v2}, Lj$/util/stream/h1;->collect(Ljava/util/function/Supplier;Ljava/util/function/ObjLongConsumer;Ljava/util/function/BiConsumer;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [J

    const/4 v1, 0x0

    .line 456
    aget-wide v1, v0, v1

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-lez v5, :cond_0

    const/4 v3, 0x1

    .line 457
    aget-wide v3, v0, v3

    long-to-double v3, v3

    long-to-double v0, v1

    div-double/2addr v3, v0

    .line 113
    new-instance v0, Lj$/util/b0;

    invoke-direct {v0, v3, v4}, Lj$/util/b0;-><init>(D)V

    return-object v0

    .line 458
    :cond_0
    sget-object v0, Lj$/util/b0;->c:Lj$/util/b0;

    return-object v0
.end method

.method public final b()Lj$/util/stream/k1;
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final boxed()Lj$/util/stream/Stream;
    .locals 4

    .line 215
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0x17

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 171
    new-instance v1, Lj$/util/stream/p;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3, v0, v2}, Lj$/util/stream/p;-><init>(Lj$/util/stream/a;ILjava/lang/Object;I)V

    return-object v1
.end method

.method public final c()Lj$/util/stream/k1;
    .locals 1

    .line 402
    sget v0, Lj$/util/stream/f8;->a:I

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final collect(Ljava/util/function/Supplier;Ljava/util/function/ObjLongConsumer;Ljava/util/function/BiConsumer;)Ljava/lang/Object;
    .locals 6

    .line 219
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 487
    new-instance v2, Lj$/util/stream/n;

    const/4 v0, 0x2

    invoke-direct {v2, p3, v0}, Lj$/util/stream/n;-><init>(Ljava/util/function/BiConsumer;I)V

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 577
    new-instance v0, Lj$/util/stream/u3;

    sget-object v1, Lj$/util/stream/s6;->LONG_VALUE:Lj$/util/stream/s6;

    const/4 v5, 0x0

    move-object v4, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, Lj$/util/stream/u3;-><init>(Lj$/util/stream/s6;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 491
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final count()J
    .locals 2

    .line 596
    new-instance v0, Lj$/util/stream/w3;

    const/4 v1, 0x0

    .line 899
    invoke-direct {v0, v1}, Lj$/util/stream/w3;-><init>(I)V

    .line 463
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0
.end method

.method public final d(Lj$/util/function/h;)Lj$/util/stream/k1;
    .locals 3

    .line 278
    new-instance v0, Lj$/util/stream/d1;

    sget v1, Lj$/util/stream/r6;->p:I

    sget v2, Lj$/util/stream/r6;->n:I

    or-int/2addr v1, v2

    sget v2, Lj$/util/stream/r6;->t:I

    or-int/2addr v1, v2

    const/4 v2, 0x0

    invoke-direct {v0, p0, v1, p1, v2}, Lj$/util/stream/d1;-><init>(Lj$/util/stream/a;ILjava/lang/Object;I)V

    return-object v0
.end method

.method public final distinct()Lj$/util/stream/k1;
    .locals 3

    .line 414
    invoke-virtual {p0}, Lj$/util/stream/h1;->boxed()Lj$/util/stream/Stream;

    move-result-object v0

    check-cast v0, Lj$/util/stream/x4;

    invoke-virtual {v0}, Lj$/util/stream/x4;->distinct()Lj$/util/stream/Stream;

    move-result-object v0

    new-instance v1, Lj$/util/stream/c0;

    const/16 v2, 0x14

    .line 0
    invoke-direct {v1, v2}, Lj$/util/stream/c0;-><init>(I)V

    .line 414
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->mapToLong(Ljava/util/function/ToLongFunction;)Lj$/util/stream/k1;

    move-result-object v0

    return-object v0
.end method

.method public final e()Lj$/util/stream/k1;
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final findAny()Lj$/util/d0;
    .locals 1

    .line 82
    sget-object v0, Lj$/util/stream/e0;->d:Lj$/util/stream/a0;

    .line 516
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj$/util/d0;

    return-object v0
.end method

.method public final findFirst()Lj$/util/d0;
    .locals 1

    .line 82
    sget-object v0, Lj$/util/stream/e0;->c:Lj$/util/stream/a0;

    .line 511
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj$/util/d0;

    return-object v0
.end method

.method public forEach(Ljava/util/function/LongConsumer;)V
    .locals 2

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    new-instance v0, Lj$/util/stream/l0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lj$/util/stream/l0;-><init>(Ljava/util/function/LongConsumer;Z)V

    .line 421
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    return-void
.end method

.method public forEachOrdered(Ljava/util/function/LongConsumer;)V
    .locals 2

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    new-instance v0, Lj$/util/stream/l0;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lj$/util/stream/l0;-><init>(Ljava/util/function/LongConsumer;Z)V

    .line 426
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    return-void
.end method

.method public final iterator()Lj$/util/p0;
    .locals 2

    .line 188
    invoke-virtual {p0}, Lj$/util/stream/h1;->spliterator()Lj$/util/a1;

    move-result-object v0

    .line 786
    new-instance v1, Lj$/util/h1;

    invoke-direct {v1, v0}, Lj$/util/h1;-><init>(Lj$/util/a1;)V

    return-object v1
.end method

.method public bridge synthetic iterator()Ljava/util/Iterator;
    .locals 1

    .line 534
    invoke-virtual {p0}, Lj$/util/stream/h1;->iterator()Lj$/util/p0;

    move-result-object v0

    return-object v0
.end method

.method public final k()Lj$/util/stream/z;
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final limit(J)Lj$/util/stream/k1;
    .locals 3

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    .line 382
    invoke-static {p0, v0, v1, p1, p2}, Lj$/util/stream/p3;->w0(Lj$/util/stream/h1;JJ)Lj$/util/stream/k5;

    move-result-object p1

    return-object p1

    .line 381
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final m()Z
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final mapToObj(Ljava/util/function/LongFunction;)Lj$/util/stream/Stream;
    .locals 3

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 238
    sget v0, Lj$/util/stream/r6;->p:I

    sget v1, Lj$/util/stream/r6;->n:I

    or-int/2addr v0, v1

    .line 171
    new-instance v1, Lj$/util/stream/p;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v0, p1, v2}, Lj$/util/stream/p;-><init>(Lj$/util/stream/a;ILjava/lang/Object;I)V

    return-object v1
.end method

.method public final max()Lj$/util/d0;
    .locals 2

    .line 442
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0x1b

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 442
    invoke-virtual {p0, v0}, Lj$/util/stream/h1;->reduce(Ljava/util/function/LongBinaryOperator;)Lj$/util/d0;

    move-result-object v0

    return-object v0
.end method

.method public final min()Lj$/util/d0;
    .locals 2

    .line 437
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0x13

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 437
    invoke-virtual {p0, v0}, Lj$/util/stream/h1;->reduce(Ljava/util/function/LongBinaryOperator;)Lj$/util/d0;

    move-result-object v0

    return-object v0
.end method

.method public final p()Z
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final peek(Ljava/util/function/LongConsumer;)Lj$/util/stream/k1;
    .locals 1

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 361
    new-instance v0, Lj$/util/stream/d1;

    invoke-direct {v0, p0, p1}, Lj$/util/stream/d1;-><init>(Lj$/util/stream/h1;Ljava/util/function/LongConsumer;)V

    return-object v0
.end method

.method public final reduce(JLjava/util/function/LongBinaryOperator;)J
    .locals 2

    .line 219
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 484
    new-instance v0, Lj$/util/stream/q3;

    sget-object v1, Lj$/util/stream/s6;->LONG_VALUE:Lj$/util/stream/s6;

    invoke-direct {v0, v1, p3, p1, p2}, Lj$/util/stream/q3;-><init>(Lj$/util/stream/s6;Ljava/util/function/LongBinaryOperator;J)V

    .line 474
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide p1

    return-wide p1
.end method

.method public final reduce(Ljava/util/function/LongBinaryOperator;)Lj$/util/d0;
    .locals 3

    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 534
    new-instance v0, Lj$/util/stream/s3;

    sget-object v1, Lj$/util/stream/s6;->LONG_VALUE:Lj$/util/stream/s6;

    const/4 v2, 0x0

    invoke-direct {v0, v1, p1, v2}, Lj$/util/stream/s3;-><init>(Lj$/util/stream/s6;Ljava/lang/Object;I)V

    .line 479
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->E0(Lj$/util/stream/w7;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lj$/util/d0;

    return-object p1
.end method

.method public final skip(J)Lj$/util/stream/k1;
    .locals 3

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_1

    if-nez v2, :cond_0

    return-object p0

    :cond_0
    const-wide/16 v0, -0x1

    .line 392
    invoke-static {p0, p1, p2, v0, v1}, Lj$/util/stream/p3;->w0(Lj$/util/stream/h1;JJ)Lj$/util/stream/k5;

    move-result-object p1

    return-object p1

    .line 388
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final sorted()Lj$/util/stream/k1;
    .locals 3

    .line 83
    new-instance v0, Lj$/util/stream/y5;

    .line 212
    sget v1, Lj$/util/stream/r6;->q:I

    sget v2, Lj$/util/stream/r6;->o:I

    or-int/2addr v1, v2

    .line 91
    invoke-direct {v0, p0, v1}, Lj$/util/stream/a;-><init>(Lj$/util/stream/a;I)V

    return-object v0
.end method

.method public final spliterator()Lj$/util/a1;
    .locals 1

    .line 193
    invoke-super {p0}, Lj$/util/stream/a;->spliterator()Lj$/util/Spliterator;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/h1;->Q0(Lj$/util/Spliterator;)Lj$/util/a1;

    move-result-object v0

    return-object v0
.end method

.method public final sum()J
    .locals 3

    .line 432
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0x1c

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    const-wide/16 v1, 0x0

    .line 432
    invoke-virtual {p0, v1, v2, v0}, Lj$/util/stream/h1;->reduce(JLjava/util/function/LongBinaryOperator;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final summaryStatistics()Lj$/util/z;
    .locals 4

    .line 468
    new-instance v0, Lj$/time/format/b;

    const/16 v1, 0xb

    .line 0
    invoke-direct {v0, v1}, Lj$/time/format/b;-><init>(I)V

    .line 468
    new-instance v1, Lj$/util/stream/c0;

    const/16 v2, 0x12

    .line 0
    invoke-direct {v1, v2}, Lj$/util/stream/c0;-><init>(I)V

    .line 468
    new-instance v2, Lj$/util/stream/c0;

    const/16 v3, 0x15

    .line 0
    invoke-direct {v2, v3}, Lj$/util/stream/c0;-><init>(I)V

    .line 468
    invoke-virtual {p0, v0, v1, v2}, Lj$/util/stream/h1;->collect(Ljava/util/function/Supplier;Ljava/util/function/ObjLongConsumer;Ljava/util/function/BiConsumer;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj$/util/z;

    return-object v0
.end method

.method public final toArray()[J
    .locals 2

    .line 521
    new-instance v0, Lj$/util/stream/c0;

    const/16 v1, 0x16

    .line 0
    invoke-direct {v0, v1}, Lj$/util/stream/c0;-><init>(I)V

    .line 521
    invoke-virtual {p0, v0}, Lj$/util/stream/a;->F0(Ljava/util/function/IntFunction;)Lj$/util/stream/z1;

    move-result-object v0

    check-cast v0, Lj$/util/stream/x1;

    invoke-static {v0}, Lj$/util/stream/p3;->q0(Lj$/util/stream/x1;)Lj$/util/stream/x1;

    move-result-object v0

    .line 522
    invoke-interface {v0}, Lj$/util/stream/y1;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [J

    return-object v0
.end method

.method public final w()Z
    .locals 1

    const/4 v0, 0x0

    .line 219
    throw v0
.end method

.method public final x0(JLjava/util/function/IntFunction;)Lj$/util/stream/r1;
    .locals 0

    .line 167
    invoke-static {p1, p2}, Lj$/util/stream/p3;->t0(J)Lj$/util/stream/q1;

    move-result-object p1

    return-object p1
.end method
