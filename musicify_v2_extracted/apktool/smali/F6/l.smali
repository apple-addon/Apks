.class public final LF6/l;
.super LF6/n;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LF6/n<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field public f:LN6/f;

.field public g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;


# virtual methods
.method public final t(Lzh/o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF6/l;->f:LN6/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LN6/f;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, LF6/l;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, LN6/f;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v2, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryTotalDownloadedSpace(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {p0, p1, v0, v1}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
