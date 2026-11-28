.class public final Lcom/apple/android/music/library/fragments/d;
.super LSh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LSh/a<",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/d;->b:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 2
    .line 3
    invoke-direct {p0}, LSh/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    sget p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->j:I

    .line 2
    .line 3
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/d;->b:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 17
    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 21
    .line 22
    if-eq v0, v1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 26
    .line 27
    const/16 v0, 0x1e

    .line 28
    .line 29
    if-eq p1, v0, :cond_2

    .line 30
    .line 31
    :goto_0
    return-void

    .line 32
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->s1()V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->g:Lcom/apple/android/music/library/fragments/d;

    .line 36
    .line 37
    invoke-virtual {p0}, LSh/a;->dispose()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    sget p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->j:I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method
