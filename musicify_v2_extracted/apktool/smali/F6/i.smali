.class public final LF6/i;
.super LF6/n;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LF6/n<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic g:I


# instance fields
.field public final f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;I)V
    .locals 1

    .line 1
    const-string v0, "i"

    .line 2
    .line 3
    invoke-direct {p0, p3, v0, p2}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LF6/i;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final t(Lzh/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF6/i;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->getAddToFavoritesBehavior()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, p1, v0, v1}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
