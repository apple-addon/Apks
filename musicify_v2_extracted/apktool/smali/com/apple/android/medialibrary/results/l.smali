.class public abstract Lcom/apple/android/medialibrary/results/l;
.super LZ6/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/medialibrary/results/l$a;
    }
.end annotation


# instance fields
.field public final a:Lcom/apple/android/medialibrary/results/l$a;

.field public b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

.field public final c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "LZ6/f$a;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lcom/apple/android/medialibrary/results/m;

.field public volatile e:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/results/l$a;Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/results/l;->a:Lcom/apple/android/medialibrary/results/l$a;

    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p2, :cond_3

    .line 11
    .line 12
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 13
    .line 14
    .line 15
    move-result-object p4

    .line 16
    if-eqz p4, :cond_3

    .line 17
    .line 18
    if-eqz p1, :cond_3

    .line 19
    .line 20
    iput-object p2, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 21
    .line 22
    new-instance p2, Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p2, p0, Lcom/apple/android/medialibrary/results/l;->c:Ljava/util/HashMap;

    .line 28
    .line 29
    if-lez p3, :cond_0

    .line 30
    .line 31
    new-instance p2, Lcom/apple/android/medialibrary/results/m;

    .line 32
    .line 33
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance p4, Landroid/util/LruCache;

    .line 37
    .line 38
    invoke-direct {p4, p3}, Landroid/util/LruCache;-><init>(I)V

    .line 39
    .line 40
    .line 41
    iput-object p4, p2, Lcom/apple/android/medialibrary/results/m;->a:Landroid/util/LruCache;

    .line 42
    .line 43
    iput-object p2, p0, Lcom/apple/android/medialibrary/results/l;->d:Lcom/apple/android/medialibrary/results/m;

    .line 44
    .line 45
    :cond_0
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 46
    .line 47
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->j:LO6/a;

    .line 48
    .line 49
    monitor-enter p1

    .line 50
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    iget-object p3, p1, LO6/a;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p3, Ljava/util/concurrent/ConcurrentHashMap;

    .line 57
    .line 58
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p3, p2}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-nez p2, :cond_1

    .line 67
    .line 68
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 69
    .line 70
    .line 71
    iget-object p2, p1, LO6/a;->a:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 76
    .line 77
    .line 78
    move-result p3

    .line 79
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    new-instance p4, LO6/b;

    .line 84
    .line 85
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 86
    .line 87
    .line 88
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 89
    .line 90
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iput-object v0, p4, LO6/b;->a:Ljava/lang/ref/WeakReference;

    .line 94
    .line 95
    invoke-virtual {p2, p3, p4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    iget-object p2, p1, LO6/a;->a:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast p2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 101
    .line 102
    invoke-virtual {p2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catchall_0
    move-exception p0

    .line 107
    goto :goto_1

    .line 108
    :cond_1
    :goto_0
    iget-object p2, p1, LO6/a;->a:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast p2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    const/4 p3, 0x7

    .line 117
    if-le p2, p3, :cond_2

    .line 118
    .line 119
    invoke-virtual {p1}, LO6/a;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 120
    .line 121
    .line 122
    :cond_2
    monitor-exit p1

    .line 123
    const/4 p1, 0x0

    .line 124
    iput-boolean p1, p0, Lcom/apple/android/medialibrary/results/l;->e:Z

    .line 125
    .line 126
    return-void

    .line 127
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    throw p0

    .line 129
    :cond_3
    const/4 p1, 0x0

    .line 130
    iput-object p1, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 131
    .line 132
    const/4 p1, 0x1

    .line 133
    iput-boolean p1, p0, Lcom/apple/android/medialibrary/results/l;->e:Z

    .line 134
    .line 135
    return-void
.end method


# virtual methods
.method public abstract a(I)LB6/f;
.end method

.method public final declared-synchronized addObserver(LZ6/f$a;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Lcom/apple/android/medialibrary/results/l;->c:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/medialibrary/results/l;->c:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p1
.end method

.method public final declared-synchronized b()[J
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemsSubscriptionStoreIDs()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemsPersistentIDs()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 41
    .line 42
    .line 43
    move-result-wide v2

    .line 44
    long-to-int v2, v2

    .line 45
    new-array v3, v2, [J

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    :goto_0
    if-ge v4, v2, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    int-to-long v6, v4

    .line 55
    invoke-virtual {v5, v6, v7}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 56
    .line 57
    .line 58
    move-result-wide v8

    .line 59
    const-wide/16 v10, 0x0

    .line 60
    .line 61
    cmp-long v5, v8, v10

    .line 62
    .line 63
    if-lez v5, :cond_0

    .line 64
    .line 65
    aput-wide v8, v3, v4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto :goto_3

    .line 70
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v5, v6, v7}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 75
    .line 76
    .line 77
    move-result-wide v5

    .line 78
    cmp-long v7, v5, v10

    .line 79
    .line 80
    if-ltz v7, :cond_1

    .line 81
    .line 82
    aput-wide v5, v3, v4

    .line 83
    .line 84
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 88
    .line 89
    const-string v1, "some items do not have store id use persistent Id instead "

    .line 90
    .line 91
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v0

    .line 95
    :cond_2
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    const/4 v3, 0x0

    .line 100
    :goto_2
    monitor-exit p0

    .line 101
    return-object v3

    .line 102
    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 103
    throw v0
.end method

.method public declared-synchronized c(J)I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->indexAtPersistentID(J)I

    .line 15
    .line 16
    .line 17
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 p1, -0x1

    .line 22
    :goto_0
    monitor-exit p0

    .line 23
    return p1

    .line 24
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw p1
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/results/l;->d:Lcom/apple/android/medialibrary/results/m;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public abstract getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
.end method

.method public final declared-synchronized getItemCount()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->numOfItems()I

    .line 15
    .line 16
    .line 17
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    monitor-exit p0

    .line 23
    return v0

    .line 24
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw v0
.end method

.method public final declared-synchronized h()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/apple/android/medialibrary/results/l;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public final declared-synchronized i()[J
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemsPersistentIDs()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    long-to-int v1, v1

    .line 35
    new-array v2, v1, [J

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    :goto_0
    if-ge v3, v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    int-to-long v5, v3

    .line 45
    invoke-virtual {v4, v5, v6}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 46
    .line 47
    .line 48
    move-result-wide v4

    .line 49
    aput-wide v4, v2, v3

    .line 50
    .line 51
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto :goto_2

    .line 56
    :cond_0
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const/4 v2, 0x0

    .line 61
    :goto_1
    monitor-exit p0

    .line 62
    return-object v2

    .line 63
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    throw v0
.end method

.method public final declared-synchronized j()[J
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemsSubscriptionStoreIDs()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    long-to-int v1, v1

    .line 35
    new-array v2, v1, [J

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    :goto_0
    if-ge v3, v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    int-to-long v5, v3

    .line 45
    invoke-virtual {v4, v5, v6}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 46
    .line 47
    .line 48
    move-result-wide v4

    .line 49
    aput-wide v4, v2, v3

    .line 50
    .line 51
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto :goto_2

    .line 56
    :cond_0
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const/4 v2, 0x0

    .line 61
    :goto_1
    monitor-exit p0

    .line 62
    return-object v2

    .line 63
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    throw v0
.end method

.method public final k()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->downloadRevision()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final l()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->cloudRevision()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final declared-synchronized m()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public declared-synchronized n()Ljava/util/Vector;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Vector<",
            "LN6/k;",
            ">;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getSections()Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;->size()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    new-instance v3, Ljava/util/Vector;

    .line 23
    .line 24
    long-to-int v4, v1

    .line 25
    invoke-direct {v3, v4}, Ljava/util/Vector;-><init>(I)V

    .line 26
    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    :goto_0
    int-to-long v5, v4

    .line 30
    cmp-long v7, v5, v1

    .line 31
    .line 32
    if-gez v7, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0, v5, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;->get(J)Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    new-instance v6, LN6/k;

    .line 39
    .line 40
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;->localizedTitle()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    iput-object v7, v6, LN6/k;->a:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;->range()Lcom/apple/android/medialibrary/javanative/medialibrary/query/Range$RangeNative;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/Range$RangeNative;->location()I

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    int-to-long v7, v7

    .line 58
    iput-wide v7, v6, LN6/k;->b:J

    .line 59
    .line 60
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;->range()Lcom/apple/android/medialibrary/javanative/medialibrary/query/Range$RangeNative;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/Range$RangeNative;->offset()I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    int-to-long v7, v7

    .line 69
    iput-wide v7, v6, LN6/k;->c:J

    .line 70
    .line 71
    invoke-virtual {v3, v4, v6}, Ljava/util/Vector;->add(ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    .line 77
    add-int/lit8 v4, v4, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    goto :goto_1

    .line 82
    :cond_0
    const/4 v3, 0x0

    .line 83
    :cond_1
    monitor-exit p0

    .line 84
    return-object v3

    .line 85
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    throw v0
.end method

.method public declared-synchronized release()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/apple/android/medialibrary/results/l;->e:Z

    .line 3
    .line 4
    if-nez v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/medialibrary/results/l;->e:Z

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->j:LO6/a;

    .line 18
    .line 19
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget-object v2, v0, LO6/a;->a:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 27
    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    iget-object v2, v0, LO6/a;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 41
    .line 42
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    iget-object v1, v0, LO6/a;->a:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentHashMap;->size()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v1

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    :goto_0
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 60
    goto :goto_2

    .line 61
    :goto_1
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 62
    :try_start_4
    throw v1

    .line 63
    :catchall_1
    move-exception v0

    .line 64
    goto :goto_3

    .line 65
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 66
    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 70
    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    iput-object v0, p0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 74
    .line 75
    iget-object v1, p0, Lcom/apple/android/medialibrary/results/l;->d:Lcom/apple/android/medialibrary/results/m;

    .line 76
    .line 77
    if-eqz v1, :cond_2

    .line 78
    .line 79
    iget-object v1, v1, Lcom/apple/android/medialibrary/results/m;->a:Landroid/util/LruCache;

    .line 80
    .line 81
    invoke-virtual {v1}, Landroid/util/LruCache;->evictAll()V

    .line 82
    .line 83
    .line 84
    iput-object v0, p0, Lcom/apple/android/medialibrary/results/l;->d:Lcom/apple/android/medialibrary/results/m;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 85
    .line 86
    :cond_2
    monitor-exit p0

    .line 87
    return-void

    .line 88
    :goto_3
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 89
    throw v0
.end method

.method public final declared-synchronized removeObserver(LZ6/f$a;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->c:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->c:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p1
.end method
