.class public Lorg/apache/log4j/helpers/BoundedFIFO;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field buf:[Lorg/apache/log4j/spi/LoggingEvent;

.field first:I

.field maxSize:I

.field next:I

.field numElements:I


# direct methods
.method public constructor <init>(I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 6
    .line 7
    iput v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->first:I

    .line 8
    .line 9
    iput v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->next:I

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    if-lt p1, v0, :cond_0

    .line 13
    .line 14
    iput p1, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->maxSize:I

    .line 15
    .line 16
    new-array p1, p1, [Lorg/apache/log4j/spi/LoggingEvent;

    .line 17
    .line 18
    iput-object p1, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->buf:[Lorg/apache/log4j/spi/LoggingEvent;

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuffer;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "The maxSize argument ("

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    const-string p1, ") is not a positive integer."

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0
.end method


# virtual methods
.method public get()Lorg/apache/log4j/spi/LoggingEvent;
    .locals 5

    .line 1
    iget v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-object v2, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->buf:[Lorg/apache/log4j/spi/LoggingEvent;

    .line 8
    .line 9
    iget v3, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->first:I

    .line 10
    .line 11
    aget-object v4, v2, v3

    .line 12
    .line 13
    aput-object v1, v2, v3

    .line 14
    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    iput v3, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->first:I

    .line 18
    .line 19
    iget v1, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->maxSize:I

    .line 20
    .line 21
    if-ne v3, v1, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    iput v1, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->first:I

    .line 25
    .line 26
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 27
    .line 28
    iput v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 29
    .line 30
    return-object v4
.end method

.method public getMaxSize()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->maxSize:I

    .line 2
    .line 3
    return v0
.end method

.method public isFull()Z
    .locals 2

    .line 1
    iget v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 2
    .line 3
    iget v1, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->maxSize:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public length()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 2
    .line 3
    return v0
.end method

.method public min(II)I
    .locals 0

    if-ge p1, p2, :cond_0

    goto :goto_0

    :cond_0
    move p1, p2

    :goto_0
    return p1
.end method

.method public put(Lorg/apache/log4j/spi/LoggingEvent;)V
    .locals 4

    .line 1
    iget v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 2
    .line 3
    iget v1, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->maxSize:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v2, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->buf:[Lorg/apache/log4j/spi/LoggingEvent;

    .line 8
    .line 9
    iget v3, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->next:I

    .line 10
    .line 11
    aput-object p1, v2, v3

    .line 12
    .line 13
    add-int/lit8 v3, v3, 0x1

    .line 14
    .line 15
    iput v3, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->next:I

    .line 16
    .line 17
    if-ne v3, v1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    iput p1, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->next:I

    .line 21
    .line 22
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    iput v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public declared-synchronized resize(I)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->maxSize:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    new-array v1, p1, [Lorg/apache/log4j/spi/LoggingEvent;

    .line 9
    .line 10
    iget v2, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->first:I

    .line 11
    .line 12
    sub-int/2addr v0, v2

    .line 13
    invoke-virtual {p0, v0, p1}, Lorg/apache/log4j/helpers/BoundedFIFO;->min(II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget v2, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 18
    .line 19
    invoke-virtual {p0, v0, v2}, Lorg/apache/log4j/helpers/BoundedFIFO;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v2, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->buf:[Lorg/apache/log4j/spi/LoggingEvent;

    .line 24
    .line 25
    iget v3, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->first:I

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-static {v2, v3, v1, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    iget v2, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 32
    .line 33
    if-ge v0, v2, :cond_1

    .line 34
    .line 35
    if-ge v0, p1, :cond_1

    .line 36
    .line 37
    sub-int/2addr v2, v0

    .line 38
    sub-int v3, p1, v0

    .line 39
    .line 40
    invoke-virtual {p0, v2, v3}, Lorg/apache/log4j/helpers/BoundedFIFO;->min(II)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    iget-object v3, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->buf:[Lorg/apache/log4j/spi/LoggingEvent;

    .line 45
    .line 46
    invoke-static {v3, v4, v1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const/4 v2, 0x0

    .line 53
    :goto_0
    iput-object v1, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->buf:[Lorg/apache/log4j/spi/LoggingEvent;

    .line 54
    .line 55
    iput p1, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->maxSize:I

    .line 56
    .line 57
    iput v4, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->first:I

    .line 58
    .line 59
    add-int/2addr v0, v2

    .line 60
    iput v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 61
    .line 62
    iput v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->next:I

    .line 63
    .line 64
    if-ne v0, p1, :cond_2

    .line 65
    .line 66
    iput v4, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->next:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    .line 68
    :cond_2
    monitor-exit p0

    .line 69
    return-void

    .line 70
    :goto_1
    monitor-exit p0

    .line 71
    throw p1
.end method

.method public wasEmpty()Z
    .locals 2

    .line 1
    iget v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    return v1
.end method

.method public wasFull()Z
    .locals 3

    .line 1
    iget v0, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->numElements:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iget v2, p0, Lorg/apache/log4j/helpers/BoundedFIFO;->maxSize:I

    .line 6
    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    return v1
.end method
