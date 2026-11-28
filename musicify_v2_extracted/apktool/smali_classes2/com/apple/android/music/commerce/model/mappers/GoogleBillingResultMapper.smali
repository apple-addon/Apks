.class public final Lcom/apple/android/music/commerce/model/mappers/GoogleBillingResultMapper;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/model/mappers/DataMapper;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/apple/android/music/commerce/model/mappers/DataMapper<",
        "Lcom/android/billingclient/api/d;",
        "Lcom/apple/android/music/commerce/model/AMBillingResult;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/mappers/GoogleBillingResultMapper;",
        "Lcom/apple/android/music/commerce/model/mappers/DataMapper;",
        "Lcom/android/billingclient/api/d;",
        "Lcom/apple/android/music/commerce/model/AMBillingResult;",
        "<init>",
        "()V",
        "input",
        "map",
        "(Lcom/android/billingclient/api/d;)Lcom/apple/android/music/commerce/model/AMBillingResult;",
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
.method public map(Lcom/android/billingclient/api/d;)Lcom/apple/android/music/commerce/model/AMBillingResult;
    .locals 1

    const-string p0, "input"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance p0, Lcom/apple/android/music/commerce/model/AMBillingResult;

    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/AMBillingResult;-><init>()V

    .line 3
    iget-object v0, p1, Lcom/android/billingclient/api/d;->c:Ljava/lang/String;

    .line 4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/model/AMBillingResult;->setDebugMessage(Ljava/lang/String;)V

    .line 5
    iget p1, p1, Lcom/android/billingclient/api/d;->a:I

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/AMBillingResult;->setResponseCode(Ljava/lang/Integer;)V

    return-object p0
.end method

.method public bridge synthetic map(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/android/billingclient/api/d;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/mappers/GoogleBillingResultMapper;->map(Lcom/android/billingclient/api/d;)Lcom/apple/android/music/commerce/model/AMBillingResult;

    move-result-object p0

    return-object p0
.end method
