.class public final Lcom/maxmpz/milk/NativePresetNamesIterator;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/Iterator;
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public B:J


# direct methods
.method public constructor <init>(J)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_verify(J)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-wide p1, p0, Lcom/maxmpz/milk/NativePresetNamesIterator;->B:J

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v2, "bad native_context=0x"

    .line 18
    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1, p2}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public static native native_get_compiled_names_iterator(Z)Lcom/maxmpz/milk/NativePresetNamesIterator;
.end method

.method public static native native_get_dir_names_iterator(Ljava/lang/String;Z)Lcom/maxmpz/milk/NativePresetNamesIterator;
.end method

.method private static native native_get_found_zips(J)[Ljava/lang/String;
.end method

.method public static native native_get_zip_names_iterator(Ljava/lang/String;Ljava/lang/String;Z)Lcom/maxmpz/milk/NativePresetNamesIterator;
.end method

.method private static native native_has_next(J)Z
.end method

.method private static native native_next(J)Ljava/lang/String;
.end method

.method private static native native_release(J)V
.end method

.method private static native native_verify(J)Z
.end method


# virtual methods
.method public final B()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/NativePresetNamesIterator;->B:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_next(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final close()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/NativePresetNamesIterator;->B:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_release(J)V

    .line 10
    .line 11
    .line 12
    iput-wide v2, p0, Lcom/maxmpz/milk/NativePresetNamesIterator;->B:J

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final finalize()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/NativePresetNamesIterator;->B:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "leaked="

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Ljava/lang/Exception;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "NativePresetNameIterator"

    .line 29
    .line 30
    invoke-static {v2, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/maxmpz/milk/NativePresetNamesIterator;->close()V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final hasNext()Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/NativePresetNamesIterator;->B:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_has_next(J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/NativePresetNamesIterator;->B:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_next(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final remove()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final В()[Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/NativePresetNamesIterator;->B:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_get_found_zips(J)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
