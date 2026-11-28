.class public final LI6/K;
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
.field public static final synthetic h:I


# instance fields
.field public final f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public final g:LM6/d;


# direct methods
.method public constructor <init>(ILM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;)V
    .locals 1

    .line 1
    const-string v0, "K"

    .line 2
    .line 3
    invoke-direct {p0, p1, v0, p4}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, LI6/K;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 7
    .line 8
    iput-object p2, p0, LI6/K;->g:LM6/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final u(Lzh/o;)V
    .locals 2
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
    iget-object v0, p0, LI6/K;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LI6/K;->g:LM6/d;

    .line 8
    .line 9
    iget-object v1, v1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->updateAlbumItemsAvailability(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 31
    .line 32
    invoke-direct {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>()V

    .line 33
    .line 34
    .line 35
    :goto_0
    const/4 v1, 0x0

    .line 36
    invoke-virtual {p0, p1, v0, v1}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
