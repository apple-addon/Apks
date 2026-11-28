.class public final Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00060\t\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;",
        "",
        "<init>",
        "()V",
        "Ltb/f;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
        "toRedeemCodeDetailsResponse",
        "(Ltb/f;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
        "Lbk/c;",
        "serializer",
        "()Lbk/c;",
        "Lgk/c;",
        "json",
        "Lgk/c;",
        "StoreApi_musicRelease"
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
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final serializer()Lbk/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbk/c<",
            "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;->INSTANCE:Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toRedeemCodeDetailsResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;"
        }
    .end annotation

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->access$getJson$cp()Lgk/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iget-object p1, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->Companion:Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;->serializer()Lbk/c;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v0, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;

    .line 30
    .line 31
    return-object p0
.end method
