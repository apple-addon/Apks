.class public final LI6/T;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lcom/apple/android/medialibrary/results/j;",
        ">;"
    }
.end annotation


# instance fields
.field public f:Landroid/content/Context;

.field public g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM6/d;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lcom/apple/android/medialibrary/library/MediaLibrary$g;


# virtual methods
.method public final u(Lzh/o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/j;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LI6/T;->h:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, LM6/d;

    .line 23
    .line 24
    iget-object v2, v2, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;->pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v1, p0, LI6/T;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v2, p0, LI6/T;->i:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->a()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {v1, v0, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->updateSubscribedPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;I)Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistUpdateResult;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Lcom/apple/android/medialibrary/results/j;

    .line 47
    .line 48
    new-instance v2, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistUpdateResult;->error()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    invoke-direct {v2, v3}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistUpdateResult;->wasPlaylistUpdated()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-direct {v1, v2, v3}, Lcom/apple/android/medialibrary/results/j;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError;Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, LI6/T;->f:Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {v0}, LQ6/c$a;->a(Landroid/content/Context;)V

    .line 74
    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    invoke-virtual {p0, p1, v1, v0}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
