.class public final Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\n\u001a\u0004\u0018\u00010\u0006*\u0008\u0012\u0004\u0012\u00020\u00040\t\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "response",
        "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;",
        "fromResponse",
        "(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;",
        "Ltb/f;",
        "toDeviceLinkResultResponse",
        "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;",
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
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromResponse(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;
    .locals 1

    .line 1
    const-string p0, "response"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/google/gson/Gson;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-class v0, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;

    .line 16
    .line 17
    invoke-virtual {p0, p1, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;

    .line 22
    .line 23
    return-object p0
.end method

.method public final toDeviceLinkResultResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Companion;->fromResponse(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
