.class public final LI6/e;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lcom/apple/android/medialibrary/results/c;",
        ">;"
    }
.end annotation


# instance fields
.field public f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public g:Ljava/util/ArrayList;

.field public h:Z

.field public i:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;


# virtual methods
.method public final u(Lzh/o;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI6/e;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    new-array v2, v1, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v3, 0x0

    .line 14
    move v4, v3

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-eqz v5, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    check-cast v5, Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    invoke-static {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/a;->a(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    aput-object v5, v2, v4

    .line 32
    .line 33
    add-int/lit8 v4, v4, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;

    .line 37
    .line 38
    invoke-direct {v0, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;-><init>([Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V

    .line 39
    .line 40
    .line 41
    new-instance v4, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;

    .line 42
    .line 43
    iget-object v5, p0, LI6/V;->d:LAh/b;

    .line 44
    .line 45
    iget-object v6, p0, LI6/V;->c:LG6/g;

    .line 46
    .line 47
    invoke-direct {v4, p1, v5, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;-><init>(Lzh/o;LAh/b;LG6/g;)V

    .line 48
    .line 49
    .line 50
    iput-object v4, p0, LI6/e;->i:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;

    .line 51
    .line 52
    iget-object p1, p0, LI6/e;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-boolean v4, p0, LI6/e;->h:Z

    .line 59
    .line 60
    iget-object v5, p0, LI6/e;->i:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;

    .line 61
    .line 62
    invoke-virtual {p1, v0, v4, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->addItemsToLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;ZLcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 66
    .line 67
    .line 68
    :goto_1
    if-ge v3, v1, :cond_1

    .line 69
    .line 70
    aget-object p1, v2, v3

    .line 71
    .line 72
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 73
    .line 74
    .line 75
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    iget-object p1, p0, LI6/e;->i:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;

    .line 79
    .line 80
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 81
    .line 82
    .line 83
    const/4 p1, 0x0

    .line 84
    iput-object p1, p0, LI6/e;->i:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;

    .line 85
    .line 86
    return-void
.end method
