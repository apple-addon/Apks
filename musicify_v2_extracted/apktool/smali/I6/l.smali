.class public final LI6/l;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lv6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public g:[B

.field public h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;


# virtual methods
.method public final u(Lzh/o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lv6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;

    .line 2
    .line 3
    iget-object v1, p0, LI6/V;->d:LAh/b;

    .line 4
    .line 5
    iget-object v2, p0, LI6/V;->c:LG6/g;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;-><init>(Lzh/o;LAh/b;LG6/g;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LI6/l;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;

    .line 11
    .line 12
    iget-object p1, p0, LI6/l;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance v0, Lorg/bytedeco/javacpp/BytePointer;

    .line 19
    .line 20
    iget-object v1, p0, LI6/l;->g:[B

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lorg/bytedeco/javacpp/BytePointer;-><init>([B)V

    .line 23
    .line 24
    .line 25
    array-length v1, v1

    .line 26
    iget-object v2, p0, LI6/l;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-virtual {p1, v3, v0, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->checkContext(ILorg/bytedeco/javacpp/BytePointer;ILcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LI6/l;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;

    .line 33
    .line 34
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    iput-object p1, p0, LI6/l;->h:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;

    .line 39
    .line 40
    return-void
.end method
