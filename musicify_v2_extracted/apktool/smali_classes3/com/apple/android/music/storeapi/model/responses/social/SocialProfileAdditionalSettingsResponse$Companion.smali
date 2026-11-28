.class public final Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse$Companion;",
        "",
        "<init>",
        "()V",
        "Ltb/f;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse;",
        "toSocialProfileAdditionalSettingsResponse",
        "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse;",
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
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final toSocialProfileAdditionalSettingsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse;"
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
    const-class v0, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse;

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
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse;

    .line 18
    .line 19
    return-object p0
.end method
