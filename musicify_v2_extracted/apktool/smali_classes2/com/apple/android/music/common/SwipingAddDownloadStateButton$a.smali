.class public final Lcom/apple/android/music/common/SwipingAddDownloadStateButton$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getLibraryStateObserver()Lzh/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzh/k<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/SwipingAddDownloadStateButton;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$a;->a:Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    const-string v0, "d"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$a;->a:Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->g:LAh/a;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    sget p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->L:I

    .line 2
    .line 3
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    const-string v0, "mediaLibraryState"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$a;->a:Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->L:I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    return-void
.end method
