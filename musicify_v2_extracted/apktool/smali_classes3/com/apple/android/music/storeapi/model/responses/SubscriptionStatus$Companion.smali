.class public final Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;",
        "",
        "<init>",
        "()V",
        "Ltb/f;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "toSubscriptionStatus",
        "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "getDefaultDisabledSubscription",
        "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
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
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getDefaultDisabledSubscription()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    .locals 10

    .line 1
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->Companion:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic$Companion;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic$Companion;->getDisabledSubscription()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 8
    .line 9
    const/16 v8, 0x7c

    .line 10
    .line 11
    const/4 v9, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;-><init>(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;ILkotlin/jvm/internal/g;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final toSubscriptionStatus(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;"
        }
    .end annotation

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, LHd/a;->b(Ltb/f;Ljava/lang/String;)Lcom/google/gson/Gson;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p1, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 8
    .line 9
    const-class v0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 10
    .line 11
    const-string v1, "fromJson(...)"

    .line 12
    .line 13
    invoke-static {p1, p0, v0, v1}, LHd/b;->a(Lcom/apple/android/music/storeapi/modelprivate/Response;Lcom/google/gson/Gson;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 18
    .line 19
    return-object p0
.end method
