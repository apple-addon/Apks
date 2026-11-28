.class final Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;
.super Lcom/apple/android/music/playback/drm/model/DrmRequest;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/drm/PlayerDrmManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "LicenseKeyRequest"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u0082\u0004\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000e\u0010\u0016\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u000eR\u0011\u0010\u0008\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;",
        "Lcom/apple/android/music/playback/drm/model/DrmRequest;",
        "licenseServerUrl",
        "",
        "licenseKeyUri",
        "assetId",
        "keyServerProtocol",
        "certificateUrl",
        "keyVersion",
        "previousLicenseKeyData",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "<init>",
        "(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V",
        "getLicenseServerUrl",
        "()Ljava/lang/String;",
        "getLicenseKeyUri",
        "getAssetId",
        "getKeyServerProtocol",
        "getCertificateUrl",
        "getKeyVersion",
        "getPreviousLicenseKeyData",
        "()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "run",
        "",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "SV_MediaPlayback_fuseRelease"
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
.field private final assetId:Ljava/lang/String;

.field private final certificateUrl:Ljava/lang/String;

.field private final keyServerProtocol:Ljava/lang/String;

.field private final keyVersion:Ljava/lang/String;

.field private final licenseKeyUri:Ljava/lang/String;

.field private final licenseServerUrl:Ljava/lang/String;

.field private final previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

.field final synthetic this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ")V"
        }
    .end annotation

    const-string v0, "licenseServerUrl"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "licenseKeyUri"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assetId"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "keyServerProtocol"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "certificateUrl"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "keyVersion"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 2
    invoke-direct {p0, p4}, Lcom/apple/android/music/playback/drm/model/DrmRequest;-><init>(Ljava/lang/String;)V

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseServerUrl:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseKeyUri:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->assetId:Ljava/lang/String;

    .line 6
    iput-object p5, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyServerProtocol:Ljava/lang/String;

    .line 7
    iput-object p6, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->certificateUrl:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyVersion:Ljava/lang/String;

    .line 9
    iput-object p8, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;ILkotlin/jvm/internal/g;)V
    .locals 10

    and-int/lit8 v0, p9, 0x40

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v9, v0

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    goto :goto_1

    :cond_0
    move-object/from16 v9, p8

    goto :goto_0

    .line 10
    :goto_1
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;-><init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    return-void
.end method


# virtual methods
.method public final getAssetId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->assetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCertificateUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->certificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeyServerProtocol()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyServerProtocol:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeyVersion()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLicenseKeyUri()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseKeyUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLicenseServerUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreviousLicenseKeyData()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 2
    .line 3
    return-object p0
.end method

.method public run(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-string v0, ", "

    .line 2
    .line 3
    const-string v1, "Invalid license key provisioning parameters: "

    .line 4
    .line 5
    instance-of v2, p1, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;->label:I

    .line 22
    .line 23
    :goto_0
    move-object v12, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;

    .line 26
    .line 27
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;-><init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object p1, v12, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v3, v12, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;->label:I

    .line 36
    .line 37
    const/4 v13, 0x1

    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    if-ne v3, v13, :cond_1

    .line 41
    .line 42
    iget-object p0, v12, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;->L$0:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception v0

    .line 51
    move-object p1, v0

    .line 52
    goto/16 :goto_3

    .line 53
    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    sget-object p1, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->RUNNING:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setRequestStatus(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V

    .line 73
    .line 74
    .line 75
    :try_start_1
    iget-object v3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 76
    .line 77
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseServerUrl:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v5, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseKeyUri:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v6, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->assetId:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v7, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyServerProtocol:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v8, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyVersion:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v9, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->certificateUrl:Ljava/lang/String;

    .line 88
    .line 89
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$isInvalidKeyProvisioningParams(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_5

    .line 94
    .line 95
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseKeyUri:Ljava/lang/String;

    .line 96
    .line 97
    const-string v0, "skd://itunes.apple.com/P000000000/s1/e1"

    .line 98
    .line 99
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v11

    .line 103
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 104
    .line 105
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 109
    .line 110
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getDrmSession$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->assetId:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v5, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseServerUrl:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v6, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseKeyUri:Ljava/lang/String;

    .line 119
    .line 120
    iget-object v7, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyServerProtocol:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v8, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyVersion:Ljava/lang/String;

    .line 123
    .line 124
    iget-object v9, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->certificateUrl:Ljava/lang/String;

    .line 125
    .line 126
    iput-object p0, v12, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;->L$0:Ljava/lang/Object;

    .line 127
    .line 128
    iput v13, v12, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest$run$1;->label:I

    .line 129
    .line 130
    const/4 v10, 0x0

    .line 131
    invoke-interface/range {v3 .. v12}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->provisionLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    if-ne p1, v2, :cond_3

    .line 136
    .line 137
    return-object v2

    .line 138
    :cond_3
    :goto_2
    check-cast p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 139
    .line 140
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 141
    .line 142
    invoke-static {v0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getCoroutineScope$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)LNj/G;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-static {v0}, LNj/H;->f(LNj/G;)V

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 150
    .line 151
    invoke-static {v0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 155
    .line 156
    invoke-static {v0, p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$updateLicenseKeyListeners(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    .line 157
    .line 158
    .line 159
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 160
    .line 161
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getDrmManagerStatus$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    sget-object v0, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;->READY:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 166
    .line 167
    if-eq p1, v0, :cond_4

    .line 168
    .line 169
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 170
    .line 171
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getDrmHandler$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Landroid/os/Handler;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 176
    .line 177
    invoke-static {v0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getMESSAGE_INITIALIZATION_COMPLETE$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 182
    .line 183
    .line 184
    :cond_4
    sget-object p1, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->COMPLETE:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 185
    .line 186
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setRequestStatus(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V

    .line 187
    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_5
    new-instance p1, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;

    .line 191
    .line 192
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseServerUrl:Ljava/lang/String;

    .line 193
    .line 194
    iget-object v3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->licenseKeyUri:Ljava/lang/String;

    .line 195
    .line 196
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->assetId:Ljava/lang/String;

    .line 197
    .line 198
    iget-object v5, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyServerProtocol:Ljava/lang/String;

    .line 199
    .line 200
    iget-object v6, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->keyVersion:Ljava/lang/String;

    .line 201
    .line 202
    iget-object v7, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->certificateUrl:Ljava/lang/String;

    .line 203
    .line 204
    new-instance v8, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v8, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string v1, " "

    .line 231
    .line 232
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    const/4 v1, 0x2

    .line 249
    const/4 v2, 0x0

    .line 250
    invoke-direct {p1, v0, v2, v1, v2}, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 251
    .line 252
    .line 253
    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 254
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 255
    .line 256
    invoke-static {v0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    invoke-virtual {p0}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getErrorCount()I

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    add-int/2addr v0, v13

    .line 267
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setErrorCount(I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setErrorCause(Ljava/lang/Throwable;)V

    .line 271
    .line 272
    .line 273
    sget-object v0, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->ERROR:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 274
    .line 275
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setRequestStatus(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V

    .line 276
    .line 277
    .line 278
    instance-of p0, p1, Ljava/util/concurrent/CancellationException;

    .line 279
    .line 280
    if-nez p0, :cond_6

    .line 281
    .line 282
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 283
    .line 284
    return-object p0

    .line 285
    :cond_6
    throw p1
.end method
