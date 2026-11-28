.class public final Lcom/apple/android/music/mediaapi/models/MarketingItems$toCollectionItemView$1;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/models/MarketingItems;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J\u0008\u0010\u0007\u001a\u00020\u0008H\u0016\u00a8\u0006\t"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/MarketingItems$toCollectionItemView$1",
        "Lcom/apple/android/music/model/BaseCollectionItemView;",
        "getId",
        "",
        "getTitle",
        "getUrl",
        "getRecommendationId",
        "getContentType",
        "",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $entity:Lcom/apple/android/music/mediaapi/models/MarketingItems;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MarketingItems;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MarketingItems$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/MarketingItems;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getContentType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MarketingItems$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/MarketingItems;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MarketingItems;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MarketingItems$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/MarketingItems;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getRecommendationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MarketingItems$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/MarketingItems;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MarketingItems$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/MarketingItems;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MarketingItems;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MarketingItems$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/MarketingItems;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getHref()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
