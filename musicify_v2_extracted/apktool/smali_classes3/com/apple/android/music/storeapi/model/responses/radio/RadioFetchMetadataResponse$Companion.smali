.class public final Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t*\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;",
        "",
        "<init>",
        "()V",
        "Ltb/f;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;",
        "toRadioFetchMetadataResponse",
        "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;",
        "",
        "",
        "getFirstTrackMetadata",
        "(Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;)Ljava/util/Map;",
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
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getFirstTrackMetadata(Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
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
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;->getContent()Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;->getResults()Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    check-cast p0, Ljava/lang/Iterable;

    .line 25
    .line 26
    invoke-static {p0}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Ljava/util/Map;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public final toRadioFetchMetadataResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;"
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
    iget-object p0, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string p1, "bytes"

    .line 13
    .line 14
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, Ljava/io/ByteArrayInputStream;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, LPb/e;->c(Ljava/io/InputStream;)Ljava/util/Map;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance p1, Lcom/google/gson/Gson;

    .line 27
    .line 28
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p0}, Lcom/google/gson/Gson;->toJsonTree(Ljava/lang/Object;)Lcom/google/gson/JsonElement;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance p1, Lcom/google/gson/Gson;

    .line 36
    .line 37
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 38
    .line 39
    .line 40
    const-class v0, Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;

    .line 41
    .line 42
    invoke-virtual {p1, p0, v0}, Lcom/google/gson/Gson;->fromJson(Lcom/google/gson/JsonElement;Ljava/lang/Class;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const-string p1, "fromJson(...)"

    .line 47
    .line 48
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;

    .line 52
    .line 53
    return-object p0
.end method
