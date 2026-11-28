.class final Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/drm/PlayerDrmManager;->provisionKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1"
    f = "PlayerDrmManager.kt"
    l = {
        0xdf
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "<anonymous>",
        "(LNj/G;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $assetId:Ljava/lang/String;

.field final synthetic $certificateUrl:Ljava/lang/String;

.field final synthetic $keyServerProtocol:Ljava/lang/String;

.field final synthetic $keyVersion:Ljava/lang/String;

.field final synthetic $licenseKeyDir:Ljava/lang/String;

.field final synthetic $licenseKeyUri:Ljava/lang/String;

.field final synthetic $licenseServerUrl:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/drm/PlayerDrmManager;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$assetId:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$licenseServerUrl:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$licenseKeyUri:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$keyServerProtocol:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$keyVersion:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$certificateUrl:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$licenseKeyDir:Ljava/lang/String;

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1, p9}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$assetId:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$licenseServerUrl:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$licenseKeyUri:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$keyServerProtocol:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$keyVersion:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$certificateUrl:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$licenseKeyDir:Ljava/lang/String;

    .line 18
    .line 19
    move-object v9, p2

    .line 20
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;-><init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getDrmSession$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$assetId:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v5, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$licenseServerUrl:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v6, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$licenseKeyUri:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v7, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$keyServerProtocol:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v8, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$keyVersion:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v9, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$certificateUrl:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v10, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->$licenseKeyDir:Ljava/lang/String;

    .line 44
    .line 45
    iput v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;->label:I

    .line 46
    .line 47
    move-object v11, p0

    .line 48
    invoke-interface/range {v3 .. v11}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->provisionLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-ne p0, v0, :cond_2

    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_2
    return-object p0
.end method
