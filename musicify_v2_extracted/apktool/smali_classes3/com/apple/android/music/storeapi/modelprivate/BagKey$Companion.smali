.class public final Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/modelprivate/BagKey;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0008\u001a\u00020\u0005\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;",
        "",
        "<init>",
        "()V",
        "fromBag",
        "Lcom/apple/android/music/storeapi/modelprivate/BagKey;",
        "bag",
        "Lcom/apple/android/music/storeapi/model/Bag;",
        "fromCurrent",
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
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromBag(Lcom/apple/android/music/storeapi/model/Bag;)Lcom/apple/android/music/storeapi/modelprivate/BagKey;
    .locals 2

    .line 1
    const-string p0, "bag"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Bag;->getAccountIdentifier()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setAccountId(J)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object v0, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;->Prod:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setType(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setCustomBag(Z)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Bag;->getStoreFrontIdentifier()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setStoreIdentifier(Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Bag;->getVaryHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setVaryHeaders(Lcom/apple/android/music/storeapi/modelprivate/Headers;)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final fromCurrent()Lcom/apple/android/music/storeapi/modelprivate/BagKey;
    .locals 4

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Llb/b;->k()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    goto :goto_0

    .line 15
    :catch_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const-string v1, "X-Apple-Store-Front"

    .line 19
    .line 20
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 24
    .line 25
    .line 26
    invoke-static {}, Llb/a;->j()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "User-Agent"

    .line 31
    .line 32
    invoke-virtual {p0, v2, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 36
    .line 37
    invoke-direct {v1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-wide/16 v2, 0x0

    .line 41
    .line 42
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setAccountId(J)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    sget-object v2, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;->Prod:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setType(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setCustomBag(Z)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    invoke-virtual {v1, v0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setStoreIdentifier(Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 60
    .line 61
    .line 62
    :cond_1
    invoke-virtual {v1, p0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->setVaryHeaders(Lcom/apple/android/music/storeapi/modelprivate/Headers;)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0
.end method
