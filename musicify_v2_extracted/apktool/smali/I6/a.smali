.class public final LI6/a;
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
.field public static final synthetic i:I


# instance fields
.field public final f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public final g:LM6/d;

.field public final h:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "a"

    .line 2
    .line 3
    invoke-direct {p0, p1, v0, p4}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, LI6/a;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 7
    .line 8
    iput-object p2, p0, LI6/a;->g:LM6/d;

    .line 9
    .line 10
    iput-object p5, p0, LI6/a;->h:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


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
    iget-object v0, p0, LI6/a;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LI6/a;->g:LM6/d;

    .line 8
    .line 9
    iget-object v1, v1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 10
    .line 11
    iget-object v2, p0, LI6/a;->h:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->addArtworkURLToPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Ljava/lang/String;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p0, p1, v1, v0}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
