.class public final LI6/y;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lv6/e;",
        ">;"
    }
.end annotation


# instance fields
.field public f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public g:LM6/d;

.field public h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;


# virtual methods
.method public final u(Lzh/o;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lv6/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;

    .line 2
    .line 3
    iget-object v1, p0, LI6/V;->d:LAh/b;

    .line 4
    .line 5
    iget-object v2, p0, LI6/V;->c:LG6/g;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;-><init>(Lzh/o;LAh/b;LG6/g;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LI6/y;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;

    .line 11
    .line 12
    iget-object p1, p0, LI6/y;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, LI6/y;->g:LM6/d;

    .line 19
    .line 20
    iget-object v0, v0, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 21
    .line 22
    iget-object v1, p0, LI6/y;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;

    .line 23
    .line 24
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->publishPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LI6/y;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;

    .line 28
    .line 29
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    iput-object p1, p0, LI6/y;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;

    .line 34
    .line 35
    return-void
.end method
