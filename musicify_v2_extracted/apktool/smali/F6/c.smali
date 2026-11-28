.class public final LF6/c;
.super LF6/n;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LF6/n<",
        "Lcom/apple/android/medialibrary/results/l;",
        ">;"
    }
.end annotation


# instance fields
.field public f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "LN6/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/util/Map;LE6/a;Lcom/apple/android/medialibrary/library/a;LE5/b;)LMh/g;
    .locals 2

    .line 1
    new-instance v0, LF6/c;

    .line 2
    .line 3
    iget-object p4, p4, LE5/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p4, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-virtual {p4}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    const-string v1, "c"

    .line 12
    .line 13
    invoke-direct {v0, p4, v1, p3}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 14
    .line 15
    .line 16
    iput-object p0, v0, LF6/c;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 17
    .line 18
    iput-object p1, v0, LF6/c;->g:Ljava/util/Map;

    .line 19
    .line 20
    sget-object p0, LWh/a;->a:LOh/o;

    .line 21
    .line 22
    new-instance p0, LOh/d;

    .line 23
    .line 24
    sget-object p1, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 25
    .line 26
    invoke-direct {p0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    new-instance p1, LG6/i;

    .line 34
    .line 35
    invoke-direct {p1, v0, p2}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 36
    .line 37
    .line 38
    new-instance p3, LMh/f;

    .line 39
    .line 40
    invoke-direct {p3, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 41
    .line 42
    .line 43
    new-instance p0, LG6/h;

    .line 44
    .line 45
    invoke-direct {p0, v0, p2}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 46
    .line 47
    .line 48
    new-instance p1, LMh/d;

    .line 49
    .line 50
    invoke-direct {p1, p3, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, LG6/j;

    .line 54
    .line 55
    invoke-direct {p0, v0, p2}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 56
    .line 57
    .line 58
    new-instance p2, LMh/g;

    .line 59
    .line 60
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 61
    .line 62
    .line 63
    return-object p2
.end method


# virtual methods
.method public final t(Lzh/o;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVEntitiesQueryParams;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVEntitiesQueryParams;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, LF6/c;->g:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/4 v4, 0x0

    .line 22
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_1

    .line 27
    .line 28
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    check-cast v5, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 33
    .line 34
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    check-cast v6, LN6/g;

    .line 39
    .line 40
    invoke-interface {v6}, LN6/g;->a()Z

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-eqz v7, :cond_0

    .line 45
    .line 46
    if-nez v4, :cond_0

    .line 47
    .line 48
    const/4 v4, 0x1

    .line 49
    :cond_0
    invoke-interface {v6}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v1, v6}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->e()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    invoke-virtual {v1}, Ljava/util/LinkedList;->getLast()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    check-cast v6, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 65
    .line 66
    invoke-virtual {v0, v5, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVEntitiesQueryParams;->add(ILcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iget-object v2, p0, LF6/c;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v2, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryEntitiesFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVEntitiesQueryParams;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->numOfItems()I

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 88
    .line 89
    .line 90
    :goto_1
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_2

    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/util/LinkedList;->removeLast()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 101
    .line 102
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-static {v2, v4, v0}, Lcom/apple/android/medialibrary/results/f;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/f;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const/4 v1, 0x0

    .line 119
    invoke-virtual {p0, p1, v0, v1}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 120
    .line 121
    .line 122
    return-void
.end method
