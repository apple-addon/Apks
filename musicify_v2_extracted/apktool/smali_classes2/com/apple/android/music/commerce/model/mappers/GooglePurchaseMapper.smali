.class public final Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/model/mappers/DataMapper;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/apple/android/music/commerce/model/mappers/DataMapper<",
        "Ls6/k;",
        "Lcom/apple/android/music/commerce/model/AMPurchase;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;",
        "Lcom/apple/android/music/commerce/model/mappers/DataMapper;",
        "Ls6/k;",
        "Lcom/apple/android/music/commerce/model/AMPurchase;",
        "<init>",
        "()V",
        "input",
        "map",
        "(Ls6/k;)Lcom/apple/android/music/commerce/model/AMPurchase;",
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public map(Ls6/k;)Lcom/apple/android/music/commerce/model/AMPurchase;
    .locals 7

    const-string p0, "input"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance p0, Lcom/apple/android/music/commerce/model/AMPurchase;

    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/AMPurchase;-><init>()V

    .line 3
    iget-object v0, p1, Ls6/k;->c:Lorg/json/JSONObject;

    const-string v1, "obfuscatedAccountId"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 4
    const-string v3, "obfuscatedProfileId"

    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    if-nez v2, :cond_0

    if-nez v4, :cond_0

    move-object v6, v5

    goto :goto_0

    :cond_0
    new-instance v6, Ls6/a;

    invoke-direct {v6, v2, v4}, Ls6/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    if-eqz v6, :cond_1

    .line 5
    iget-object v2, v6, Ls6/a;->a:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object v2, v5

    :goto_1
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/model/AMPurchase;->setAccountId(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v1, :cond_2

    if-nez v2, :cond_2

    move-object v3, v5

    goto :goto_2

    :cond_2
    new-instance v3, Ls6/a;

    invoke-direct {v3, v1, v2}, Ls6/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    if-eqz v3, :cond_3

    .line 8
    iget-object v1, v3, Ls6/a;->b:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object v1, v5

    :goto_3
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setProfileId(Ljava/lang/String;)V

    .line 9
    const-string v1, "acknowledged"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 10
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setAcknowledged(Z)V

    .line 11
    iget-object v1, p1, Ls6/k;->a:Ljava/lang/String;

    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setOriginalJson(Ljava/lang/String;)V

    .line 12
    const-string v1, "autoRenewing"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v1

    .line 13
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setAutoRenewing(Z)V

    .line 14
    const-string v1, "developerPayload"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 15
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setDeveloperPayload(Ljava/lang/String;)V

    .line 16
    const-string v1, "purchaseState"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    const/4 v3, 0x4

    if-eq v1, v3, :cond_4

    goto :goto_4

    :cond_4
    const/4 v2, 0x2

    .line 17
    :goto_4
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setPurchaseState(Ljava/lang/Integer;)V

    .line 18
    invoke-virtual {p1}, Ls6/k;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setPurchaseToken(Ljava/lang/String;)V

    .line 19
    const-string v1, "purchaseTime"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    move-result-wide v1

    .line 20
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setPurchaseTime(Ljava/lang/Long;)V

    .line 21
    const-string v1, "orderId"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 22
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_5

    :cond_5
    move-object v5, v1

    .line 23
    :goto_5
    invoke-virtual {p0, v5}, Lcom/apple/android/music/commerce/model/AMPurchase;->setOrderId(Ljava/lang/String;)V

    .line 24
    invoke-virtual {p1}, Ls6/k;->b()Ljava/util/ArrayList;

    move-result-object v1

    .line 25
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setSkuList(Ljava/util/List;)V

    .line 26
    invoke-virtual {p1}, Ls6/k;->b()Ljava/util/ArrayList;

    move-result-object v1

    const/4 v2, 0x0

    .line 27
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setSku(Ljava/lang/String;)V

    .line 28
    iget-object p1, p1, Ls6/k;->b:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setSignature(Ljava/lang/String;)V

    .line 29
    const-string p1, "packageName"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/AMPurchase;->setPackageName(Ljava/lang/String;)V

    return-object p0
.end method

.method public bridge synthetic map(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ls6/k;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;->map(Ls6/k;)Lcom/apple/android/music/commerce/model/AMPurchase;

    move-result-object p0

    return-object p0
.end method
