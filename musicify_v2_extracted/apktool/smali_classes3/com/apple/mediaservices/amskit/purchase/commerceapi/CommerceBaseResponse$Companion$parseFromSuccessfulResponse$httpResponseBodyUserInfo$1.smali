.class public final Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;->parseFromSuccessfulResponse$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/a;)Lcom/apple/mediaservices/amskit/bindings/Expected;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0xb0
.end annotation


# instance fields
.field final synthetic $response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;->$response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 2

    .line 2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;->$response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 4
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getBody()[B

    move-result-object p0

    const-string v1, "httpBody"

    invoke-virtual {v0, v1, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;[B)V

    .line 5
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;->invoke()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    move-result-object p0

    return-object p0
.end method
