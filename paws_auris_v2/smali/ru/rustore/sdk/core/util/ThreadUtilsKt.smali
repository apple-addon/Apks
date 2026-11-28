.class public final Lru/rustore/sdk/core/util/ThreadUtilsKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final asCoroutineDispatcherOrMain(Ljava/util/concurrent/Executor;)Lׅ/cp;
    .locals 1

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    instance-of v0, p0, Lׅ/xu;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p0

    .line 8
    check-cast v0, Lׅ/xu;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object p0, v0, Lׅ/xu;->B:Lׅ/cp;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    new-instance v0, Lׅ/c10;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lׅ/c10;-><init>(Ljava/util/concurrent/Executor;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_2
    sget-object p0, Lׅ/zu;->В:Lׅ/ds;

    .line 24
    .line 25
    sget-object p0, Lׅ/gp0;->В:Lׅ/s90;

    .line 26
    .line 27
    return-object p0
.end method
