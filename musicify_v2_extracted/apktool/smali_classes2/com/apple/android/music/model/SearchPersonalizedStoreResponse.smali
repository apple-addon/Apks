.class public Lcom/apple/android/music/model/SearchPersonalizedStoreResponse;
.super Lcom/apple/android/music/model/SearchStorePageResponse;
.source "MusicApp"


# instance fields
.field private storeResultsList:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "bubbles"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/search/StoreResults;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/SearchStorePageResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/SearchPersonalizedStoreResponse;->storeResultsList:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getMaxResults()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchPersonalizedStoreResponse;->storeResultsList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getStoreResults()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/search/StoreResults;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchPersonalizedStoreResponse;->storeResultsList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
