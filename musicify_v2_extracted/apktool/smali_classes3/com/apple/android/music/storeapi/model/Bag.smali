.class public final Lcom/apple/android/music/storeapi/model/Bag;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/Bag$Source;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0011\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0001?B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u0002JA\u0010!\u001a\u0004\u0018\u0001H\"\"\u0004\u0008\u0000\u0010\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\u0008\u0010$\u001a\u0004\u0018\u0001H\"2\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00030&H\u0002\u00a2\u0006\u0002\u0010\'J!\u0010!\u001a\u0002H\"\"\u0004\u0008\u0000\u0010\"2\u0006\u0010$\u001a\u0002H\"2\u0006\u0010(\u001a\u00020\u0003\u00a2\u0006\u0002\u0010)J\'\u0010!\u001a\u0002H\"\"\u0004\u0008\u0000\u0010\"2\u0006\u0010$\u001a\u0002H\"2\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00030&\u00a2\u0006\u0002\u0010*J\u0010\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u0003J\'\u0010.\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010$\u001a\u00020\u00032\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00030&H\u0007\u00a2\u0006\u0002\u0010/J!\u00100\u001a\u0002012\u0006\u0010$\u001a\u0002012\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00030&\u00a2\u0006\u0002\u00102J\u0010\u00103\u001a\u0004\u0018\u00010\u00032\u0006\u0010-\u001a\u00020\u0003J\u0016\u00104\u001a\u0002012\u0006\u0010-\u001a\u00020\u00032\u0006\u0010$\u001a\u000201J\u000e\u00105\u001a\u0002062\u0006\u0010-\u001a\u00020\u0003J&\u00107\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H80\u0007\"\u0004\u0008\u0000\u0010\"\"\u0004\u0008\u0001\u001082\u0006\u0010-\u001a\u00020\u0003J\u0006\u00109\u001a\u000206J\u000e\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020<J\u0006\u0010=\u001a\u00020\u0000J\u0008\u0010>\u001a\u00020\u0003H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0008\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0015\u0010\u0011\"\u0004\u0008\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u0005R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001d\u0010\u001e\"\u0004\u0008\u001f\u0010 \u00a8\u0006@"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/Bag;",
        "",
        "json",
        "",
        "<init>",
        "(Ljava/lang/String;)V",
        "rawModel",
        "",
        "source",
        "Lcom/apple/android/music/storeapi/model/Bag$Source;",
        "getSource",
        "()Lcom/apple/android/music/storeapi/model/Bag$Source;",
        "setSource",
        "(Lcom/apple/android/music/storeapi/model/Bag$Source;)V",
        "maxAge",
        "",
        "getMaxAge",
        "()J",
        "setMaxAge",
        "(J)V",
        "accountIdentifier",
        "getAccountIdentifier",
        "setAccountIdentifier",
        "storeFrontIdentifier",
        "getStoreFrontIdentifier",
        "()Ljava/lang/String;",
        "setStoreFrontIdentifier",
        "varyHeaders",
        "Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "getVaryHeaders",
        "()Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "setVaryHeaders",
        "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V",
        "valueFromPath",
        "T",
        "model",
        "defaultValue",
        "keys",
        "",
        "(Ljava/util/Map;Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;",
        "path",
        "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;",
        "(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;",
        "uriFromPath",
        "Landroid/net/Uri;",
        "key",
        "urlFromPath",
        "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;",
        "intFromPath",
        "",
        "(I[Ljava/lang/String;)I",
        "urlFromKey",
        "intFromKey",
        "containsKey",
        "",
        "dictionaryValueForKey",
        "U",
        "expired",
        "equals",
        "other",
        "Lcom/apple/android/music/storeapi/modelprivate/BagKey;",
        "clone",
        "toString",
        "Source",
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


# instance fields
.field private accountIdentifier:J

.field private json:Ljava/lang/String;

.field private maxAge:J

.field private rawModel:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private source:Lcom/apple/android/music/storeapi/model/Bag$Source;

.field private storeFrontIdentifier:Ljava/lang/String;

.field private varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/storeapi/model/Bag$Source;->Empty:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Bag;->source:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 12
    .line 13
    const-string v0, ""

    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Bag;->storeFrontIdentifier:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Bag;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Bag;->json:Ljava/lang/String;

    .line 25
    .line 26
    return-void
.end method

.method private final rawModel()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/Bag;->rawModel:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/gson/Gson;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/Bag;->json:Ljava/lang/String;

    .line 11
    .line 12
    const-class v2, Ljava/util/Map;

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/util/Map;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Bag;->rawModel:Ljava/util/Map;

    .line 21
    .line 22
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Bag;->rawModel:Ljava/util/Map;

    .line 23
    .line 24
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public static synthetic urlFromPath$default(Lcom/apple/android/music/storeapi/model/Bag;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const-string p1, ""

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/model/Bag;->urlFromPath(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private final valueFromPath(Ljava/util/Map;Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;TT;[",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-static {p3}, Lbi/n;->Q([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 2
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    return-object p2

    .line 3
    :cond_0
    array-length v1, p3

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    .line 4
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 5
    :cond_1
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v1, v1, Ljava/util/ArrayList;

    if-eqz v1, :cond_2

    .line 6
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    const-string p1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/util/List;

    invoke-static {p0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 7
    :cond_2
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/util/Map;

    .line 8
    array-length v0, p3

    invoke-static {p3, v2, v0}, Lla/f0;->n([Ljava/lang/Object;II)[Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [Ljava/lang/String;

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/util/Map;Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final clone()Lcom/apple/android/music/storeapi/model/Bag;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/Bag;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/Bag;->json:Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const-string v1, ""

    .line 8
    .line 9
    :cond_0
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/Bag;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-wide v1, p0, Lcom/apple/android/music/storeapi/model/Bag;->maxAge:J

    .line 13
    .line 14
    iput-wide v1, v0, Lcom/apple/android/music/storeapi/model/Bag;->maxAge:J

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/Bag;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 17
    .line 18
    iput-object v1, v0, Lcom/apple/android/music/storeapi/model/Bag;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/Bag;->source:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 21
    .line 22
    iput-object v1, v0, Lcom/apple/android/music/storeapi/model/Bag;->source:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/Bag;->json:Ljava/lang/String;

    .line 25
    .line 26
    iput-object v1, v0, Lcom/apple/android/music/storeapi/model/Bag;->json:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/Bag;->storeFrontIdentifier:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v1, v0, Lcom/apple/android/music/storeapi/model/Bag;->storeFrontIdentifier:Ljava/lang/String;

    .line 31
    .line 32
    iget-wide v1, p0, Lcom/apple/android/music/storeapi/model/Bag;->accountIdentifier:J

    .line 33
    .line 34
    iput-wide v1, v0, Lcom/apple/android/music/storeapi/model/Bag;->accountIdentifier:J

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Bag;->rawModel:Ljava/util/Map;

    .line 37
    .line 38
    iput-object p0, v0, Lcom/apple/android/music/storeapi/model/Bag;->rawModel:Ljava/util/Map;

    .line 39
    .line 40
    return-object v0
.end method

.method public final containsKey(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/Bag;->rawModel()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public final dictionaryValueForKey(Ljava/lang/String;)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "TT;TU;>;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/Bag;->rawModel()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    instance-of p1, p0, Ljava/util/Map;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    check-cast p0, Ljava/util/Map;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    :goto_0
    if-nez p0, :cond_1

    .line 23
    .line 24
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 25
    .line 26
    :cond_1
    return-object p0
.end method

.method public final equals(Lcom/apple/android/music/storeapi/modelprivate/BagKey;)Z
    .locals 1

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->Companion:Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;->fromBag(Lcom/apple/android/music/storeapi/model/Bag;)Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public final expired()Z
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/storeapi/model/Bag;->maxAge:J

    .line 6
    .line 7
    cmp-long p0, v0, v2

    .line 8
    .line 9
    if-lez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final getAccountIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/Bag;->accountIdentifier:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getMaxAge()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/Bag;->maxAge:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getSource()Lcom/apple/android/music/storeapi/model/Bag$Source;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Bag;->source:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStoreFrontIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Bag;->storeFrontIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVaryHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Bag;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    return-object p0
.end method

.method public final intFromKey(Ljava/lang/String;I)I
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    filled-new-array {p1}, [Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/storeapi/model/Bag;->intFromPath(I[Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public final intFromPath(I[Ljava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "keys"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public final setAccountIdentifier(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/storeapi/model/Bag;->accountIdentifier:J

    .line 2
    .line 3
    return-void
.end method

.method public final setMaxAge(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/storeapi/model/Bag;->maxAge:J

    .line 2
    .line 3
    return-void
.end method

.method public final setSource(Lcom/apple/android/music/storeapi/model/Bag$Source;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Bag;->source:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 7
    .line 8
    return-void
.end method

.method public final setStoreFrontIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Bag;->storeFrontIdentifier:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setVaryHeaders(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Bag;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 7
    .line 8
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "@"

    .line 6
    .line 7
    filled-new-array {v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-static {v0, v1, v2}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/Bag;->source:Lcom/apple/android/music/storeapi/model/Bag$Source;

    .line 21
    .line 22
    iget-wide v2, p0, Lcom/apple/android/music/storeapi/model/Bag;->accountIdentifier:J

    .line 23
    .line 24
    iget-object v4, p0, Lcom/apple/android/music/storeapi/model/Bag;->storeFrontIdentifier:Ljava/lang/String;

    .line 25
    .line 26
    iget-wide v5, p0, Lcom/apple/android/music/storeapi/model/Bag;->maxAge:J

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Bag;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 29
    .line 30
    new-instance v7, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, " source="

    .line 39
    .line 40
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v0, " dsid="

    .line 47
    .line 48
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v7, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v0, " sf="

    .line 55
    .line 56
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v0, " maxAge="

    .line 63
    .line 64
    const-string v1, " varryHeaders="

    .line 65
    .line 66
    invoke-static {v7, v0, v5, v6, v1}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v7, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method

.method public final uriFromPath(Ljava/lang/String;)Landroid/net/Uri;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-static {p0}, Lcom/apple/android/music/storeapi/model/BagConfigKt;->replaceCookie(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p0, v0

    .line 21
    :goto_0
    :try_start_0
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    goto :goto_1

    .line 26
    :catch_0
    move-object p0, v0

    .line 27
    :goto_1
    if-nez p0, :cond_1

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    return-object p0
.end method

.method public final urlFromKey(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/Bag;->rawModel()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    filled-new-array {p1}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {p0, v0, v1, p1}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/util/Map;Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/String;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-static {p0}, Lcom/apple/android/music/storeapi/model/BagConfigKt;->replaceCookie(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    return-object v1
.end method

.method public final urlFromPath(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "defaultValue"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "keys"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    invoke-static {p0}, Lcom/apple/android/music/storeapi/model/BagConfigKt;->replaceCookie(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public final urlFromPath([Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "keys"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {p0, v0, p1, v1, v0}, Lcom/apple/android/music/storeapi/model/Bag;->urlFromPath$default(Lcom/apple/android/music/storeapi/model/Bag;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public final valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    const-string v0, "path"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/Bag;->rawModel()Ljava/util/Map;

    move-result-object v0

    const-string v1, "/"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x6

    invoke-static {p2, v1, v2}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/util/Collection;

    const/4 v1, 0x0

    .line 10
    new-array v1, v1, [Ljava/lang/String;

    invoke-interface {p2, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    .line 11
    check-cast p2, [Ljava/lang/String;

    invoke-direct {p0, v0, p1, p2}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/util/Map;Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_0

    return-object p1

    :cond_0
    return-object p0
.end method

.method public final valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;[",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    const-string v0, "keys"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/Bag;->rawModel()Ljava/util/Map;

    move-result-object v0

    invoke-direct {p0, v0, p1, p2}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/util/Map;Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_0

    return-object p1

    :cond_0
    return-object p0
.end method
