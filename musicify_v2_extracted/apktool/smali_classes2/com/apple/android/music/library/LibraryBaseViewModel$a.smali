.class public final Lcom/apple/android/music/library/LibraryBaseViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryBaseViewModel;->getLibraryStateObserver()Lzh/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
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
.field public final synthetic a:Lcom/apple/android/music/library/LibraryBaseViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryBaseViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel$a;->a:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel$a;->a:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->l(Lcom/apple/android/music/library/LibraryBaseViewModel;)LAh/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel$a;->a:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onMediaLibraryStateUpdate(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
.end method
