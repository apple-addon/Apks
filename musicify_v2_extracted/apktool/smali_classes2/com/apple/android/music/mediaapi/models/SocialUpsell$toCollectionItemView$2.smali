.class public final Lcom/apple/android/music/mediaapi/models/SocialUpsell$toCollectionItemView$2;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/models/SocialUpsell;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0008\u0010\u0005\u001a\u00020\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016\u00a8\u0006\u0008"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/SocialUpsell$toCollectionItemView$2",
        "Lcom/apple/android/music/model/BaseCollectionItemView;",
        "getId",
        "",
        "getTitle",
        "getContentType",
        "",
        "getRecommendationId",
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
.field final synthetic $entity:Lcom/apple/android/music/mediaapi/models/SocialUpsell;

.field final synthetic $extras:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/SocialUpsell;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/SocialUpsell$toCollectionItemView$2;->$entity:Lcom/apple/android/music/mediaapi/models/SocialUpsell;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/SocialUpsell$toCollectionItemView$2;->$extras:Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getContentType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/SocialUpsell$toCollectionItemView$2;->$entity:Lcom/apple/android/music/mediaapi/models/SocialUpsell;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/SocialUpsell;->getContentType()I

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
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/SocialUpsell$toCollectionItemView$2;->$entity:Lcom/apple/android/music/mediaapi/models/SocialUpsell;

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
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/SocialUpsell$toCollectionItemView$2;->$extras:Landroid/os/Bundle;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "KEY_RECOMMENDATION_ID"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/SocialUpsell$toCollectionItemView$2;->$entity:Lcom/apple/android/music/mediaapi/models/SocialUpsell;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/SocialUpsell;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
