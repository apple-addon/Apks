.class public final Lcom/apple/android/music/common/a$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/a;->getLibraryStateObserver()Lzh/k;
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
.field public final synthetic a:Lcom/apple/android/music/common/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/a$b;->a:Lcom/apple/android/music/common/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a$b;->a:Lcom/apple/android/music/common/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/a;->h:LAh/a;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    sget p0, Lcom/apple/android/music/common/a;->k:I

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
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/a$b;->a:Lcom/apple/android/music/common/a;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setEnableButton(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    sget p0, Lcom/apple/android/music/common/a;->k:I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method
