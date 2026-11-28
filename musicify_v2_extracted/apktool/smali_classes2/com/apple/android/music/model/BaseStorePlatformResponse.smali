.class public Lcom/apple/android/music/model/BaseStorePlatformResponse;
.super LZ6/c;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PageModuleResponse;


# static fields
.field public static final PAGE_SHELF_ITEM_SIZE:I = 0x8

.field public static final PRODUCT_KEY:Ljava/lang/String; = "productItem"


# instance fields
.field private additionalBadgingMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private storePlatformData:Ljava/util/Map;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/StorePlatformDataTypeAdapterFactory;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "results"
        }
        value = "storePlatformData"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    iput-object v0, p0, Lcom/apple/android/music/model/BaseStorePlatformResponse;->storePlatformData:Ljava/util/Map;

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/apple/android/music/model/BaseStorePlatformResponse;->additionalBadgingMap:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/BaseStorePlatformResponse;->additionalBadgingMap:Ljava/util/Map;

    .line 7
    iput-object p1, p0, Lcom/apple/android/music/model/BaseStorePlatformResponse;->storePlatformData:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public getAdditionalBadgingMap()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseStorePlatformResponse;->additionalBadgingMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentItems()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseStorePlatformResponse;->storePlatformData:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFeaturedContentItemId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getFeaturedContentType()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getItemIds()Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getPageContentItemId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getPageContentType()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getStorePlatformData()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseStorePlatformResponse;->storePlatformData:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public queryForEpisodeInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public queryForLibraryAlbumInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public queryForLibraryPlaylistInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public queryForLibrarySongInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public queryForLibraryVideoInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public queryForMatchedAlbumInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public queryForMoviesInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public setAdditionalBadgingMap(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseStorePlatformResponse;->additionalBadgingMap:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method
