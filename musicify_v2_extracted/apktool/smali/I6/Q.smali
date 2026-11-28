.class public final LI6/Q;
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


# static fields
.field public static final synthetic l:I


# instance fields
.field public f:Landroid/content/Context;

.field public g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public h:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

.field public i:LXh/c;

.field public j:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

.field public k:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;


# virtual methods
.method public final u(Lzh/o;)V
    .locals 3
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
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 2
    .line 3
    new-instance v1, LI6/O;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LI6/O;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;-><init>(LG6/k;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LI6/Q;->j:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 12
    .line 13
    new-instance p1, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;

    .line 14
    .line 15
    new-instance v0, LI6/P;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-direct {p1, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;-><init>(LG6/k;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LI6/Q;->k:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;

    .line 24
    .line 25
    iget-object p1, p0, LI6/Q;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, LI6/Q;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->a()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, LI6/Q;->j:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 38
    .line 39
    iget-object v2, p0, LI6/Q;->k:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;

    .line 40
    .line 41
    invoke-virtual {p1, v0, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->updateLibrary(ILcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, LI6/Q;->j:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 49
    .line 50
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 51
    .line 52
    .line 53
    return-void
.end method
