.class public final Lcom/apple/android/medialibrary/results/a;
.super Lcom/apple/android/medialibrary/results/l;
.source "MusicApp"


# instance fields
.field public f:Z


# direct methods
.method public static o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/results/a;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ALBUMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x80

    .line 10
    .line 11
    :goto_0
    invoke-direct {v0, v1, p0, p1, p2}, Lcom/apple/android/medialibrary/results/l;-><init>(Lcom/apple/android/medialibrary/results/l$a;Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/16 p1, 0x190

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getBooleanProperty(I)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    iput-boolean p0, v0, Lcom/apple/android/medialibrary/results/a;->f:Z

    .line 25
    .line 26
    return-object v0
.end method


# virtual methods
.method public final declared-synchronized a(I)LB6/f;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    :try_start_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->m()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemAtIdx(I)Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;

    .line 18
    .line 19
    .line 20
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 21
    :try_start_2
    invoke-static {p1}, LB6/b;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/b;

    .line 22
    .line 23
    .line 24
    move-result-object v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    :goto_0
    :try_start_3
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 26
    .line 27
    .line 28
    goto :goto_3

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_4

    .line 31
    :catchall_1
    move-exception v0

    .line 32
    move-object v1, p1

    .line 33
    goto :goto_2

    .line 34
    :catch_0
    move-exception v0

    .line 35
    goto :goto_1

    .line 36
    :catchall_2
    move-exception v0

    .line 37
    goto :goto_2

    .line 38
    :catch_1
    move-exception v0

    .line 39
    move-object p1, v1

    .line 40
    :goto_1
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 41
    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :goto_2
    if-eqz v1, :cond_0

    .line 47
    .line 48
    :try_start_5
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 49
    .line 50
    .line 51
    :cond_0
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 52
    :cond_1
    :goto_3
    monitor-exit p0

    .line 53
    return-object v1

    .line 54
    :goto_4
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 55
    throw p1
.end method

.method public final declared-synchronized getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 4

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
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_6

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->f()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->d:Lcom/apple/android/medialibrary/results/m;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/apple/android/medialibrary/results/m;->b(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    .line 20
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_7

    .line 24
    :cond_0
    move-object v0, v1

    .line 25
    :goto_0
    if-nez v0, :cond_4

    .line 26
    .line 27
    :try_start_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->m()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemAtIdx(I)Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-boolean v2, p0, Lcom/apple/android/medialibrary/results/a;->f:Z

    .line 40
    .line 41
    if-nez v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const/16 v3, 0xca

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const/16 v3, 0x200

    .line 54
    .line 55
    if-ne v2, v3, :cond_1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    invoke-static {v1}, LC6/a;->b(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Album;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    goto :goto_2

    .line 63
    :catchall_1
    move-exception p1

    .line 64
    goto :goto_5

    .line 65
    :catch_0
    move-exception p1

    .line 66
    goto :goto_4

    .line 67
    :cond_2
    :goto_1
    invoke-static {v1}, LC6/a;->k(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/TvSeason;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->f()Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_3

    .line 76
    .line 77
    iget-object v2, p0, Lcom/apple/android/medialibrary/results/l;->d:Lcom/apple/android/medialibrary/results/m;

    .line 78
    .line 79
    invoke-virtual {v2, p1, v0}, Lcom/apple/android/medialibrary/results/m;->a(ILcom/apple/android/music/model/CollectionItemView;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 80
    .line 81
    .line 82
    :cond_3
    if-eqz v1, :cond_4

    .line 83
    .line 84
    :goto_3
    :try_start_2
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 85
    .line 86
    .line 87
    :cond_4
    move-object v1, v0

    .line 88
    goto :goto_6

    .line 89
    :goto_4
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 90
    .line 91
    .line 92
    if-eqz v1, :cond_4

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :goto_5
    if-eqz v1, :cond_5

    .line 96
    .line 97
    :try_start_4
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 98
    .line 99
    .line 100
    :cond_5
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 101
    :cond_6
    :goto_6
    monitor-exit p0

    .line 102
    return-object v1

    .line 103
    :goto_7
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 104
    throw p1
.end method
