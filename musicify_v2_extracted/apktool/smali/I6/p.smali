.class public final LI6/p;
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

.field public g:Lcom/apple/android/music/download/b;

.field public h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;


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
    iget-object v0, p0, LI6/p;->g:Lcom/apple/android/music/download/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/download/b;->d()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Lcom/apple/android/music/download/b;->e(Z)Landroid/util/Pair;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string v0, ""

    .line 26
    .line 27
    :goto_0
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 28
    .line 29
    new-instance v2, LEa/m;

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    invoke-direct {v2, p0, v3}, LEa/m;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;-><init>(LG6/k;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, LI6/p;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 39
    .line 40
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 41
    .line 42
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 43
    .line 44
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_1

    .line 52
    .line 53
    iget-object v1, p0, LI6/p;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const/4 v2, 0x1

    .line 60
    iget-object v3, p0, LI6/p;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 61
    .line 62
    invoke-virtual {v1, v0, v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->deorphanLibraryItems(Ljava/lang/String;ZLcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 76
    .line 77
    .line 78
    :cond_1
    const/4 v0, 0x0

    .line 79
    invoke-virtual {p0, p1, v1, v0}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 80
    .line 81
    .line 82
    iget-object p0, p0, LI6/p;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 83
    .line 84
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 85
    .line 86
    .line 87
    return-void
.end method
