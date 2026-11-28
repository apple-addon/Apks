.class final Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->waitForMediaLibraryInitialization()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/h;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $mediaLibraryInstance:Lcom/apple/android/medialibrary/library/MediaLibrary;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/library/MediaLibrary;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1;->$mediaLibraryInstance:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final test(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1;->$mediaLibraryInstance:Lcom/apple/android/medialibrary/library/MediaLibrary;

    invoke-interface {p1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->r()Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1;->$mediaLibraryInstance:Lcom/apple/android/medialibrary/library/MediaLibrary;

    invoke-interface {p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->isReady()Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public bridge synthetic test(Ljava/lang/Object;)Z
    .locals 0

    .line 2
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1;->test(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    move-result p0

    return p0
.end method
