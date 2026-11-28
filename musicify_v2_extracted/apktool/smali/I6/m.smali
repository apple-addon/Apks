.class public final LI6/m;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        ">;"
    }
.end annotation


# instance fields
.field public f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public g:Ljava/util/ArrayList;


# direct methods
.method public static v(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/a;LE6/a;LE5/b;)LMh/g;
    .locals 2

    .line 1
    new-instance v0, LI6/m;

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
    const-string v1, "m"

    .line 12
    .line 13
    invoke-direct {v0, p4, v1, p2}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 14
    .line 15
    .line 16
    iput-object p0, v0, LI6/m;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 17
    .line 18
    iput-object p1, v0, LI6/m;->g:Ljava/util/ArrayList;

    .line 19
    .line 20
    sget-object p0, LWh/a;->a:LOh/o;

    .line 21
    .line 22
    new-instance p0, LOh/d;

    .line 23
    .line 24
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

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
    invoke-direct {p1, v0, p3}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 36
    .line 37
    .line 38
    new-instance p2, LMh/f;

    .line 39
    .line 40
    invoke-direct {p2, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 41
    .line 42
    .line 43
    new-instance p0, LG6/h;

    .line 44
    .line 45
    invoke-direct {p0, v0, p3}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 46
    .line 47
    .line 48
    new-instance p1, LMh/d;

    .line 49
    .line 50
    invoke-direct {p1, p2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, LG6/j;

    .line 54
    .line 55
    invoke-direct {p0, v0, p3}, LG6/j;-><init>(LD6/a;LE6/a;)V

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
.method public final u(Lzh/o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI6/m;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, LI6/m;->g:Ljava/util/ArrayList;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 33
    .line 34
    invoke-static {v3}, LM6/d;->a(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iget-object v3, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 39
    .line 40
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;->pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->clearDownloadedItems(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 53
    .line 54
    .line 55
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 65
    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    invoke-virtual {p0, p1, v1, v0}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method
