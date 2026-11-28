.class public final Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus$Companion;",
        "",
        "<init>",
        "()V",
        "toFpdiSetupStatus",
        "Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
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
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final toFpdiSetupStatus(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;
    .locals 2

    .line 1
    const-string p0, "<this>"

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
    const-class v0, Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;

    .line 12
    .line 13
    const-string v1, "fromJson(...)"

    .line 14
    .line 15
    invoke-static {p1, p0, v0, v1}, LHd/b;->a(Lcom/apple/android/music/storeapi/modelprivate/Response;Lcom/google/gson/Gson;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;

    .line 20
    .line 21
    return-object p0
.end method
