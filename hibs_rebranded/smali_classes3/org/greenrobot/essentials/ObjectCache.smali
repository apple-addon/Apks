.class public Lorg/greenrobot/essentials/ObjectCache;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/greenrobot/essentials/ObjectCache$CacheEntry;,
        Lorg/greenrobot/essentials/ObjectCache$ReferenceType;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<KEY:",
        "Ljava/lang/Object;",
        "VA",
        "LUE:Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private volatile countEvicted:I

.field private volatile countExpired:I

.field private volatile countHit:I

.field private volatile countMiss:I

.field private volatile countPut:I

.field private volatile countPutCountSinceEviction:I

.field private volatile countRefCleared:I

.field private final expirationMillis:J

.field private final isExpiring:Z

.field private final isStrongReference:Z

.field private final maxSize:I

.field private volatile nextCleanUpTimestamp:J

.field private final referenceType:Lorg/greenrobot/essentials/ObjectCache$ReferenceType;

.field private final values:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "TKEY;",
            "Lorg/greenrobot/essentials/ObjectCache$CacheEntry<",
            "TVA",
            "LUE;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lorg/greenrobot/essentials/ObjectCache$ReferenceType;IJ)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lorg/greenrobot/essentials/ObjectCache;->referenceType:Lorg/greenrobot/essentials/ObjectCache$ReferenceType;

    .line 5
    .line 6
    sget-object v0, Lorg/greenrobot/essentials/ObjectCache$ReferenceType;->STRONG:Lorg/greenrobot/essentials/ObjectCache$ReferenceType;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    iput-boolean p1, p0, Lorg/greenrobot/essentials/ObjectCache;->isStrongReference:Z

    .line 16
    .line 17
    iput p2, p0, Lorg/greenrobot/essentials/ObjectCache;->maxSize:I

    .line 18
    .line 19
    iput-wide p3, p0, Lorg/greenrobot/essentials/ObjectCache;->expirationMillis:J

    .line 20
    .line 21
    const-wide/16 p1, 0x0

    .line 22
    .line 23
    cmp-long v0, p3, p1

    .line 24
    .line 25
    if-lez v0, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    :goto_1
    iput-boolean v1, p0, Lorg/greenrobot/essentials/ObjectCache;->isExpiring:Z

    .line 30
    .line 31
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 32
    .line 33
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 37
    .line 38
    return-void
.end method

.method private getValue(Ljava/lang/Object;Lorg/greenrobot/essentials/ObjectCache$CacheEntry;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TKEY;",
            "Lorg/greenrobot/essentials/ObjectCache$CacheEntry<",
            "TVA",
            "LUE;",
            ">;)TVA",
            "LUE;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    iget-boolean v0, p0, Lorg/greenrobot/essentials/ObjectCache;->isStrongReference:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p2, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;->referenceStrong:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object p2, p2, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;->reference:Ljava/lang/ref/Reference;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countRefCleared:I

    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    iput v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countRefCleared:I

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_0
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 28
    .line 29
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    monitor-exit p0

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw p1

    .line 37
    :cond_1
    :goto_0
    return-object p2

    .line 38
    :cond_2
    const/4 p1, 0x0

    .line 39
    return-object p1
.end method

.method private getValueForRemoved(Lorg/greenrobot/essentials/ObjectCache$CacheEntry;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/greenrobot/essentials/ObjectCache$CacheEntry<",
            "TVA",
            "LUE;",
            ">;)TVA",
            "LUE;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-boolean v0, p0, Lorg/greenrobot/essentials/ObjectCache;->isStrongReference:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;->referenceStrong:Ljava/lang/Object;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p1, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;->reference:Ljava/lang/ref/Reference;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    return-object p1

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method


# virtual methods
.method public checkCleanUpObsoleteEntries()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lorg/greenrobot/essentials/ObjectCache;->isStrongReference:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lorg/greenrobot/essentials/ObjectCache;->isExpiring:Z

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    :cond_0
    iget-boolean v0, p0, Lorg/greenrobot/essentials/ObjectCache;->isExpiring:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-wide v0, p0, Lorg/greenrobot/essentials/ObjectCache;->nextCleanUpTimestamp:J

    .line 14
    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    cmp-long v4, v0, v2

    .line 18
    .line 19
    if-eqz v4, :cond_1

    .line 20
    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    iget-wide v2, p0, Lorg/greenrobot/essentials/ObjectCache;->nextCleanUpTimestamp:J

    .line 26
    .line 27
    cmp-long v4, v0, v2

    .line 28
    .line 29
    if-gtz v4, :cond_2

    .line 30
    .line 31
    :cond_1
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countPutCountSinceEviction:I

    .line 32
    .line 33
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->maxSize:I

    .line 34
    .line 35
    div-int/lit8 v1, v1, 0x2

    .line 36
    .line 37
    if-le v0, v1, :cond_3

    .line 38
    .line 39
    :cond_2
    invoke-virtual {p0}, Lorg/greenrobot/essentials/ObjectCache;->cleanUpObsoleteEntries()I

    .line 40
    .line 41
    .line 42
    :cond_3
    return-void
.end method

.method public declared-synchronized cleanUpObsoleteEntries()I
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countPutCountSinceEviction:I

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    iput-wide v1, p0, Lorg/greenrobot/essentials/ObjectCache;->nextCleanUpTimestamp:J

    .line 8
    .line 9
    iget-boolean v3, p0, Lorg/greenrobot/essentials/ObjectCache;->isExpiring:Z

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    iget-wide v3, p0, Lorg/greenrobot/essentials/ObjectCache;->expirationMillis:J

    .line 18
    .line 19
    sub-long/2addr v1, v3

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    :goto_0
    iget-object v3, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 24
    .line 25
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    :cond_1
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_3

    .line 38
    .line 39
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;

    .line 44
    .line 45
    iget-boolean v5, p0, Lorg/greenrobot/essentials/ObjectCache;->isStrongReference:Z

    .line 46
    .line 47
    if-nez v5, :cond_2

    .line 48
    .line 49
    iget-object v5, v4, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;->reference:Ljava/lang/ref/Reference;

    .line 50
    .line 51
    if-nez v5, :cond_2

    .line 52
    .line 53
    iget v4, p0, Lorg/greenrobot/essentials/ObjectCache;->countRefCleared:I

    .line 54
    .line 55
    add-int/lit8 v4, v4, 0x1

    .line 56
    .line 57
    iput v4, p0, Lorg/greenrobot/essentials/ObjectCache;->countRefCleared:I

    .line 58
    .line 59
    add-int/lit8 v0, v0, 0x1

    .line 60
    .line 61
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    iget-wide v4, v4, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;->timeCreated:J

    .line 66
    .line 67
    cmp-long v6, v4, v1

    .line 68
    .line 69
    if-gez v6, :cond_1

    .line 70
    .line 71
    iget v4, p0, Lorg/greenrobot/essentials/ObjectCache;->countExpired:I

    .line 72
    .line 73
    add-int/lit8 v4, v4, 0x1

    .line 74
    .line 75
    iput v4, p0, Lorg/greenrobot/essentials/ObjectCache;->countExpired:I

    .line 76
    .line 77
    add-int/lit8 v0, v0, 0x1

    .line 78
    .line 79
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    monitor-exit p0

    .line 84
    return v0

    .line 85
    :goto_2
    monitor-exit p0

    .line 86
    throw v0
.end method

.method public declared-synchronized clear()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/Map;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public declared-synchronized containsKey(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TKEY;)Z"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0

    .line 12
    throw p1
.end method

.method public containsKeyWithValue(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TKEY;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/ObjectCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1
.end method

.method public declared-synchronized evictToTargetSize(I)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-gtz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget-object p1, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 7
    .line 8
    .line 9
    goto :goto_1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_2

    .line 12
    :cond_0
    invoke-virtual {p0}, Lorg/greenrobot/essentials/ObjectCache;->checkCleanUpObsoleteEntries()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-le v1, p1, :cond_1

    .line 38
    .line 39
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->countEvicted:I

    .line 40
    .line 41
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    iput v1, p0, Lorg/greenrobot/essentials/ObjectCache;->countEvicted:I

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    :goto_1
    monitor-exit p0

    .line 53
    return-void

    .line 54
    :goto_2
    monitor-exit p0

    .line 55
    throw p1
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TKEY;)TVA",
            "LUE;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-boolean v2, p0, Lorg/greenrobot/essentials/ObjectCache;->isExpiring:Z

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    iget-wide v4, v0, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;->timeCreated:J

    .line 23
    .line 24
    sub-long/2addr v2, v4

    .line 25
    iget-wide v4, p0, Lorg/greenrobot/essentials/ObjectCache;->expirationMillis:J

    .line 26
    .line 27
    cmp-long v6, v2, v4

    .line 28
    .line 29
    if-gez v6, :cond_0

    .line 30
    .line 31
    invoke-direct {p0, p1, v0}, Lorg/greenrobot/essentials/ObjectCache;->getValue(Ljava/lang/Object;Lorg/greenrobot/essentials/ObjectCache$CacheEntry;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countExpired:I

    .line 37
    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    iput v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countExpired:I

    .line 41
    .line 42
    monitor-enter p0

    .line 43
    :try_start_1
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 44
    .line 45
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    monitor-exit p0

    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    throw p1

    .line 53
    :cond_1
    invoke-direct {p0, p1, v0}, Lorg/greenrobot/essentials/ObjectCache;->getValue(Ljava/lang/Object;Lorg/greenrobot/essentials/ObjectCache$CacheEntry;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :cond_2
    :goto_0
    if-eqz v1, :cond_3

    .line 58
    .line 59
    iget p1, p0, Lorg/greenrobot/essentials/ObjectCache;->countHit:I

    .line 60
    .line 61
    add-int/lit8 p1, p1, 0x1

    .line 62
    .line 63
    iput p1, p0, Lorg/greenrobot/essentials/ObjectCache;->countHit:I

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    iget p1, p0, Lorg/greenrobot/essentials/ObjectCache;->countMiss:I

    .line 67
    .line 68
    add-int/lit8 p1, p1, 0x1

    .line 69
    .line 70
    iput p1, p0, Lorg/greenrobot/essentials/ObjectCache;->countMiss:I

    .line 71
    .line 72
    :goto_1
    return-object v1

    .line 73
    :catchall_1
    move-exception p1

    .line 74
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 75
    throw p1
.end method

.method public getCountEvicted()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countEvicted:I

    .line 2
    .line 3
    return v0
.end method

.method public getCountExpired()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countExpired:I

    .line 2
    .line 3
    return v0
.end method

.method public getCountHit()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countHit:I

    .line 2
    .line 3
    return v0
.end method

.method public getCountMiss()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countMiss:I

    .line 2
    .line 3
    return v0
.end method

.method public getCountPut()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countPut:I

    .line 2
    .line 3
    return v0
.end method

.method public getCountRefCleared()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->countRefCleared:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaxSize()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->maxSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getStatsStringRemoved()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ObjectCache-Removed[expired="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->countExpired:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", refCleared="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->countRefCleared:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", evicted="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->countEvicted:I

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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

.method public declared-synchronized keySet()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TKEY;>;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method

.method public put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TKEY;TVA",
            "LUE;",
            ")TVA",
            "LUE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->referenceType:Lorg/greenrobot/essentials/ObjectCache$ReferenceType;

    .line 2
    .line 3
    sget-object v1, Lorg/greenrobot/essentials/ObjectCache$ReferenceType;->WEAK:Lorg/greenrobot/essentials/ObjectCache$ReferenceType;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;

    .line 9
    .line 10
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    invoke-direct {v1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;-><init>(Ljava/lang/ref/Reference;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v1, Lorg/greenrobot/essentials/ObjectCache$ReferenceType;->SOFT:Lorg/greenrobot/essentials/ObjectCache$ReferenceType;

    .line 20
    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    new-instance v0, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;

    .line 24
    .line 25
    new-instance v1, Ljava/lang/ref/SoftReference;

    .line 26
    .line 27
    invoke-direct {v1, p2}, Ljava/lang/ref/SoftReference;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;-><init>(Ljava/lang/ref/Reference;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-instance v0, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;

    .line 35
    .line 36
    invoke-direct {v0, v2, p2}, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;-><init>(Ljava/lang/ref/Reference;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget p2, p0, Lorg/greenrobot/essentials/ObjectCache;->countPutCountSinceEviction:I

    .line 40
    .line 41
    add-int/lit8 p2, p2, 0x1

    .line 42
    .line 43
    iput p2, p0, Lorg/greenrobot/essentials/ObjectCache;->countPutCountSinceEviction:I

    .line 44
    .line 45
    iget p2, p0, Lorg/greenrobot/essentials/ObjectCache;->countPut:I

    .line 46
    .line 47
    add-int/lit8 p2, p2, 0x1

    .line 48
    .line 49
    iput p2, p0, Lorg/greenrobot/essentials/ObjectCache;->countPut:I

    .line 50
    .line 51
    iget-boolean p2, p0, Lorg/greenrobot/essentials/ObjectCache;->isExpiring:Z

    .line 52
    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    iget-wide v1, p0, Lorg/greenrobot/essentials/ObjectCache;->nextCleanUpTimestamp:J

    .line 56
    .line 57
    const-wide/16 v3, 0x0

    .line 58
    .line 59
    cmp-long p2, v1, v3

    .line 60
    .line 61
    if-nez p2, :cond_2

    .line 62
    .line 63
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 64
    .line 65
    .line 66
    move-result-wide v1

    .line 67
    iget-wide v3, p0, Lorg/greenrobot/essentials/ObjectCache;->expirationMillis:J

    .line 68
    .line 69
    add-long/2addr v1, v3

    .line 70
    const-wide/16 v3, 0x1

    .line 71
    .line 72
    add-long/2addr v1, v3

    .line 73
    iput-wide v1, p0, Lorg/greenrobot/essentials/ObjectCache;->nextCleanUpTimestamp:J

    .line 74
    .line 75
    :cond_2
    monitor-enter p0

    .line 76
    :try_start_0
    iget-object p2, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 77
    .line 78
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->maxSize:I

    .line 83
    .line 84
    if-lt p2, v1, :cond_3

    .line 85
    .line 86
    add-int/lit8 v1, v1, -0x1

    .line 87
    .line 88
    invoke-virtual {p0, v1}, Lorg/greenrobot/essentials/ObjectCache;->evictToTargetSize(I)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :catchall_0
    move-exception p1

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    :goto_1
    iget-object p2, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 95
    .line 96
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;

    .line 101
    .line 102
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    invoke-direct {p0, p1}, Lorg/greenrobot/essentials/ObjectCache;->getValueForRemoved(Lorg/greenrobot/essentials/ObjectCache$CacheEntry;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    return-object p1

    .line 108
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    throw p1
.end method

.method public putAll(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "TKEY;TVA",
            "LUE;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/ObjectCache;->maxSize:I

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sub-int/2addr v0, v1

    .line 8
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->maxSize:I

    .line 9
    .line 10
    if-lez v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-le v1, v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/ObjectCache;->evictToTargetSize(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/util/Map$Entry;

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0, v1, v0}, Lorg/greenrobot/essentials/ObjectCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    return-void
.end method

.method public remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TKEY;)TVA",
            "LUE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lorg/greenrobot/essentials/ObjectCache$CacheEntry;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lorg/greenrobot/essentials/ObjectCache;->getValueForRemoved(Lorg/greenrobot/essentials/ObjectCache$CacheEntry;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public declared-synchronized size()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lorg/greenrobot/essentials/ObjectCache;->values:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ObjectCache[maxSize="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->maxSize:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", hits="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->countHit:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", misses="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget v1, p0, Lorg/greenrobot/essentials/ObjectCache;->countMiss:I

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, "]"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method
