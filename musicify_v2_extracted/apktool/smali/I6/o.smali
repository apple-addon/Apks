.class public final LI6/o;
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

.field public g:LM6/d;

.field public h:Z


# virtual methods
.method public final u(Lzh/o;)V
    .locals 3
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
    iget-object v0, p0, LI6/o;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LI6/o;->g:LM6/d;

    .line 8
    .line 9
    iget-object v1, v1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 10
    .line 11
    iget-boolean v2, p0, LI6/o;->h:Z

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->deleteFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;->getCloudCommandID()J

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;->getMediaError()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    new-instance v1, Lcom/apple/android/medialibrary/results/c;

    .line 28
    .line 29
    invoke-direct {v1, v0}, Lcom/apple/android/medialibrary/results/c;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-virtual {p0, p1, v1, v0}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
