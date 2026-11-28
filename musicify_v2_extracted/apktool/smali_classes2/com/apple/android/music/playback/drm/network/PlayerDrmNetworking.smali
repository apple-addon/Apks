.class public final Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/drm/network/DrmNetworking;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0012\n\u0002\u0008\r\u0018\u00002\u00020\u0001:\n\'()*+,-./0B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0016\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u000fJN\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u001aJ>\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010\u001fJ>\u0010 \u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010\u001fJ8\u0010!\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J0\u0010#\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0007H\u0002JH\u0010%\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010&\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \u0008*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u00061"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;",
        "Lcom/apple/android/music/playback/drm/network/DrmNetworking;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "CKC_STATUS_SLOT_ERROR",
        "",
        "getCertificateData",
        "Lcom/apple/android/music/playback/drm/model/CertificateData;",
        "certificateUrl",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getLicenseKeyData",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "licenseKeyServerUrl",
        "keyUri",
        "keyServerProtocol",
        "keyFormatVersion",
        "spc",
        "isOfflineKey",
        "",
        "assetId",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "fetchKeyData",
        "keyServerUrl",
        "params",
        "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "performLicenseRequest",
        "createDrmRequestParameters",
        "protocol",
        "createKeyRequestBody",
        "",
        "createKeyDataFromResponse",
        "responseBody",
        "DrmRequestParameters",
        "SimplifiedProtocolKeyRequest",
        "SimplifiedProtocolKeyResponse",
        "StandardProtocolKeyRequest",
        "FairPlayStreamingRequest",
        "StreamingKeyRequest",
        "StandardProtocolKeyResponse",
        "FairplayStreamingResponse",
        "StreamingKeyResponse",
        "SlotErrorException",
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
.field private final CKC_STATUS_SLOT_ERROR:I

.field private final TAG:Ljava/lang/String;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 1

    .line 1
    const-string v0, "playerContext"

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
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 10
    .line 11
    const-string p1, "PlayerDrmNetworking"

    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->TAG:Ljava/lang/String;

    .line 14
    .line 15
    const/16 p1, -0x3ec

    .line 16
    .line 17
    iput p1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->CKC_STATUS_SLOT_ERROR:I

    .line 18
    .line 19
    return-void
.end method

.method public static final synthetic access$fetchKeyData(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->fetchKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$performLicenseRequest(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->performLicenseRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final createDrmRequestParameters(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p6}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-object p3, p2

    .line 5
    move-object p2, p1

    .line 6
    move-object p1, p5

    .line 7
    move-object p5, p6

    .line 8
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->createKeyRequestBody(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)[B

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance p2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

    .line 13
    .line 14
    invoke-direct {p2, p1, p4, p5, p0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;-><init>(Ljava/lang/String;ZLjava/lang/String;[B)V

    .line 15
    .line 16
    .line 17
    return-object p2
.end method

.method private final createKeyDataFromResponse(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const-string v1, "createKeyDataFromResponse() KEY_SERVER_PROTOCOL_STANDARD ckc from response is invalid: "

    .line 4
    .line 5
    const-string v2, "createKeyDataFromResponse() KEY_SERVER_PROTOCOL_SIMPLIFIED ckc from response is invalid: "

    .line 6
    .line 7
    :try_start_0
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-virtual {v4, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const-string v4, "toLowerCase(...)"

    .line 16
    .line 17
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v4, "simplified"

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_3

    .line 27
    .line 28
    sget-object v1, Lgk/c;->d:Lgk/c$a;

    .line 29
    .line 30
    new-instance v3, Ljava/lang/String;

    .line 31
    .line 32
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-direct {v3, v0, v4}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    sget-object v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->Companion:Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion;->serializer()Lbk/c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v1, v0, v3}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->getStatus()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    move-object/from16 v3, p0

    .line 57
    .line 58
    iget v3, v3, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->CKC_STATUS_SLOT_ERROR:I

    .line 59
    .line 60
    if-eq v1, v3, :cond_2

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->getCkc()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 73
    .line 74
    .line 75
    move-result-wide v14

    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->getRenewAfter()J

    .line 77
    .line 78
    .line 79
    move-result-wide v1

    .line 80
    const-wide/16 v3, -0x1

    .line 81
    .line 82
    cmp-long v1, v1, v3

    .line 83
    .line 84
    if-nez v1, :cond_0

    .line 85
    .line 86
    const-wide v1, 0x7fffffffffffffffL

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    :goto_0
    move-wide/from16 v16, v1

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->getRenewAfter()J

    .line 95
    .line 96
    .line 97
    move-result-wide v1

    .line 98
    const-wide/16 v3, 0x3e8

    .line 99
    .line 100
    mul-long/2addr v1, v3

    .line 101
    add-long/2addr v1, v14

    .line 102
    goto :goto_0

    .line 103
    :goto_1
    new-instance v3, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->getCkc()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    const-string v8, "simplified"

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->getRenewAfter()J

    .line 112
    .line 113
    .line 114
    move-result-wide v12

    .line 115
    const-wide/16 v18, 0x0

    .line 116
    .line 117
    const/16 v20, 0x0

    .line 118
    .line 119
    const/16 v21, 0x1800

    .line 120
    .line 121
    const/16 v22, 0x0

    .line 122
    .line 123
    move-object/from16 v4, p3

    .line 124
    .line 125
    move-object/from16 v5, p4

    .line 126
    .line 127
    move-object/from16 v9, p5

    .line 128
    .line 129
    move-object/from16 v10, p6

    .line 130
    .line 131
    move/from16 v11, p7

    .line 132
    .line 133
    move-object/from16 v6, p8

    .line 134
    .line 135
    invoke-direct/range {v3 .. v22}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;ILkotlin/jvm/internal/g;)V

    .line 136
    .line 137
    .line 138
    return-object v3

    .line 139
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->getCkc()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    new-instance v1, Ljava/io/IOException;

    .line 143
    .line 144
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->getCkc()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    new-instance v3, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw v1

    .line 164
    :cond_2
    new-instance v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException;

    .line 165
    .line 166
    invoke-direct {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException;-><init>()V

    .line 167
    .line 168
    .line 169
    throw v0

    .line 170
    :cond_3
    const-string v2, "standard"

    .line 171
    .line 172
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-eqz v2, :cond_6

    .line 177
    .line 178
    sget-object v2, Lgk/c;->d:Lgk/c$a;

    .line 179
    .line 180
    new-instance v3, Ljava/lang/String;

    .line 181
    .line 182
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 183
    .line 184
    invoke-direct {v3, v0, v4}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    sget-object v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;->Companion:Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse$Companion;

    .line 191
    .line 192
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse$Companion;->serializer()Lbk/c;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {v2, v0, v3}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;

    .line 201
    .line 202
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;->getStreaming_keys()Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;->getStreaming_keys()Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    const/4 v2, 0x0

    .line 211
    invoke-static {v2, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    check-cast v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;

    .line 216
    .line 217
    if-eqz v0, :cond_5

    .line 218
    .line 219
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->getCkc()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    if-eqz v2, :cond_4

    .line 228
    .line 229
    new-instance v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 230
    .line 231
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->getCkc()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    const-string v6, "standard"

    .line 236
    .line 237
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 238
    .line 239
    .line 240
    move-result-wide v12

    .line 241
    const-wide/16 v16, 0x0

    .line 242
    .line 243
    const/16 v18, 0x0

    .line 244
    .line 245
    const/16 v19, 0x1800

    .line 246
    .line 247
    const/16 v20, 0x0

    .line 248
    .line 249
    const-wide/16 v10, -0x1

    .line 250
    .line 251
    const-wide v14, 0x7fffffffffffffffL

    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    move-object/from16 v2, p3

    .line 257
    .line 258
    move-object/from16 v3, p4

    .line 259
    .line 260
    move-object/from16 v7, p5

    .line 261
    .line 262
    move-object/from16 v8, p6

    .line 263
    .line 264
    move/from16 v9, p7

    .line 265
    .line 266
    move-object/from16 v4, p8

    .line 267
    .line 268
    invoke-direct/range {v1 .. v20}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;ILkotlin/jvm/internal/g;)V

    .line 269
    .line 270
    .line 271
    return-object v1

    .line 272
    :cond_4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->getCkc()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    new-instance v2, Ljava/io/IOException;

    .line 276
    .line 277
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->getCkc()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    new-instance v3, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw v2

    .line 297
    :cond_5
    new-instance v0, Ljava/io/IOException;

    .line 298
    .line 299
    const-string v1, "streamingKey is not available"

    .line 300
    .line 301
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    throw v0

    .line 305
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 306
    .line 307
    const-string v1, "Invalid Key Protocol"

    .line 308
    .line 309
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    throw v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 313
    :catch_0
    move-exception v0

    .line 314
    instance-of v1, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException;

    .line 315
    .line 316
    if-eqz v1, :cond_7

    .line 317
    .line 318
    throw v0

    .line 319
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    new-instance v1, Ljava/io/IOException;

    .line 323
    .line 324
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 325
    .line 326
    .line 327
    throw v1
.end method

.method private final createKeyRequestBody(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)[B
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "toLowerCase(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "simplified"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const-string v1, "getBytes(...)"

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;

    .line 23
    .line 24
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {p4}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    move-object v4, p2

    .line 41
    move-object v6, p3

    .line 42
    move-object v7, p5

    .line 43
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lgk/c;->d:Lgk/c$a;

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sget-object p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;->Companion:Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest$Companion;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest$Companion;->serializer()Lbk/c;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1, v2}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_0
    move-object v6, p3

    .line 72
    move-object v7, p5

    .line 73
    const-string p2, "standard"

    .line 74
    .line 75
    invoke-virtual {p0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    if-eqz p0, :cond_1

    .line 80
    .line 81
    new-instance p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;

    .line 82
    .line 83
    new-instance p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;

    .line 84
    .line 85
    new-instance p2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;

    .line 86
    .line 87
    const-string p3, "0"

    .line 88
    .line 89
    invoke-direct {p2, p3, v6, v7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    filled-new-array {p2}, [Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-static {p2}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-direct {p1, p2}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;-><init>(Ljava/util/List;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;-><init>(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;)V

    .line 104
    .line 105
    .line 106
    sget-object p1, Lgk/c;->d:Lgk/c$a;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    sget-object p2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;->Companion:Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest$Companion;

    .line 112
    .line 113
    invoke-virtual {p2}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest$Companion;->serializer()Lbk/c;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {p1, p2, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 122
    .line 123
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    return-object p0

    .line 131
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 132
    .line 133
    const-string p2, "Invalid Key Protocol "

    .line 134
    .line 135
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw p0
.end method

.method private final fetchKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of v0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p7

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object p7, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;-><init>(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object v0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v2, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->label:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$1:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Ljava/lang/String;

    .line 44
    .line 45
    iget-object p1, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$0:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Ljava/lang/String;

    .line 48
    .line 49
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException; {:try_start_0 .. :try_end_0} :catch_3

    .line 50
    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    iget-object p0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$6:Ljava/lang/Object;

    .line 62
    .line 63
    move-object p6, p0

    .line 64
    check-cast p6, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

    .line 65
    .line 66
    iget-object p0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$5:Ljava/lang/Object;

    .line 67
    .line 68
    move-object p5, p0

    .line 69
    check-cast p5, Ljava/lang/String;

    .line 70
    .line 71
    iget-object p0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$4:Ljava/lang/Object;

    .line 72
    .line 73
    move-object p4, p0

    .line 74
    check-cast p4, Ljava/lang/String;

    .line 75
    .line 76
    iget-object p0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$3:Ljava/lang/Object;

    .line 77
    .line 78
    move-object p3, p0

    .line 79
    check-cast p3, Ljava/lang/String;

    .line 80
    .line 81
    iget-object p0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$2:Ljava/lang/Object;

    .line 82
    .line 83
    move-object p2, p0

    .line 84
    check-cast p2, Ljava/lang/String;

    .line 85
    .line 86
    iget-object p0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$1:Ljava/lang/Object;

    .line 87
    .line 88
    move-object p1, p0

    .line 89
    check-cast p1, Ljava/lang/String;

    .line 90
    .line 91
    iget-object p0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;

    .line 94
    .line 95
    :try_start_1
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException; {:try_start_1 .. :try_end_1} :catch_0

    .line 96
    .line 97
    .line 98
    return-object v0

    .line 99
    :catch_0
    move-object v0, p4

    .line 100
    move-object v2, p5

    .line 101
    move-object v5, p6

    .line 102
    move-object p6, p3

    .line 103
    goto :goto_2

    .line 104
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :try_start_2
    iput-object p0, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$0:Ljava/lang/Object;

    .line 108
    .line 109
    iput-object p1, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$1:Ljava/lang/Object;

    .line 110
    .line 111
    iput-object p2, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$2:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object p3, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$3:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object p4, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$4:Ljava/lang/Object;

    .line 116
    .line 117
    iput-object p5, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$5:Ljava/lang/Object;

    .line 118
    .line 119
    iput-object p6, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$6:Ljava/lang/Object;

    .line 120
    .line 121
    iput v4, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->label:I

    .line 122
    .line 123
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->performLicenseRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0
    :try_end_2
    .catch Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException; {:try_start_2 .. :try_end_2} :catch_0

    .line 127
    if-ne p0, v1, :cond_4

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_4
    return-object p0

    .line 131
    :goto_2
    iget-object p3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->TAG:Ljava/lang/String;

    .line 132
    .line 133
    move-object p3, p2

    .line 134
    move-object p2, p1

    .line 135
    invoke-virtual {v5}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->getProtocol()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {v5}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey()Z

    .line 140
    .line 141
    .line 142
    move-result p4

    .line 143
    xor-int/2addr p4, v4

    .line 144
    invoke-virtual {v5}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->getSpc()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p5

    .line 148
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->createKeyRequestBody(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)[B

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {v5, p1}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->copyWithRequestBody([B)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    :try_start_3
    iput-object p2, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$0:Ljava/lang/Object;

    .line 157
    .line 158
    iput-object p3, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$1:Ljava/lang/Object;

    .line 159
    .line 160
    const/4 p4, 0x0

    .line 161
    iput-object p4, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$2:Ljava/lang/Object;

    .line 162
    .line 163
    iput-object p4, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$3:Ljava/lang/Object;

    .line 164
    .line 165
    iput-object p4, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$4:Ljava/lang/Object;

    .line 166
    .line 167
    iput-object p4, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$5:Ljava/lang/Object;

    .line 168
    .line 169
    iput-object p4, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->L$6:Ljava/lang/Object;

    .line 170
    .line 171
    iput v3, p7, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$fetchKeyData$1;->label:I
    :try_end_3
    .catch Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException; {:try_start_3 .. :try_end_3} :catch_2

    .line 172
    .line 173
    move-object p4, p6

    .line 174
    move-object p6, p1

    .line 175
    move-object p1, p2

    .line 176
    move-object p2, p3

    .line 177
    move-object p3, p4

    .line 178
    move-object p4, v0

    .line 179
    move-object p5, v2

    .line 180
    :try_start_4
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->performLicenseRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p0
    :try_end_4
    .catch Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException; {:try_start_4 .. :try_end_4} :catch_1

    .line 184
    if-ne p0, v1, :cond_5

    .line 185
    .line 186
    :goto_3
    return-object v1

    .line 187
    :cond_5
    return-object p0

    .line 188
    :catch_1
    move-object p3, p2

    .line 189
    move-object p2, p1

    .line 190
    :goto_4
    move-object p0, p3

    .line 191
    goto :goto_5

    .line 192
    :catch_2
    move-object p1, p2

    .line 193
    goto :goto_4

    .line 194
    :catch_3
    :goto_5
    new-instance p2, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 195
    .line 196
    const-string p3, "fetchKeyData() SlotErrorException after retry for assetId: "

    .line 197
    .line 198
    const-string p4, ", keyUri: "

    .line 199
    .line 200
    invoke-static {p3, p1, p4, p0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p4

    .line 204
    const/4 p6, 0x4

    .line 205
    const/4 p7, 0x0

    .line 206
    const/16 p3, -0x54

    .line 207
    .line 208
    const/4 p5, 0x0

    .line 209
    invoke-direct/range {p2 .. p7}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 210
    .line 211
    .line 212
    throw p2
.end method

.method private final performLicenseRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move-object/from16 v1, p7

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->label:I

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
    iput v3, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;

    .line 25
    .line 26
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;-><init>(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    iget-object p0, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$6:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

    .line 43
    .line 44
    iget-object p1, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$5:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Ljava/lang/String;

    .line 47
    .line 48
    iget-object v0, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$4:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Ljava/lang/String;

    .line 51
    .line 52
    iget-object v3, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$3:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v3, Ljava/lang/String;

    .line 55
    .line 56
    iget-object v4, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$2:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v4, Ljava/lang/String;

    .line 59
    .line 60
    iget-object v5, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$1:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v5, Ljava/lang/String;

    .line 63
    .line 64
    iget-object v2, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$0:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;

    .line 67
    .line 68
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    move-object v10, p1

    .line 72
    move-object v9, v0

    .line 73
    move-object v8, v3

    .line 74
    move-object v12, v4

    .line 75
    move-object v7, v5

    .line 76
    move-object v4, v2

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 79
    .line 80
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 81
    .line 82
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p0

    .line 86
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual/range {p6 .. p6}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->getRequestBody()[B

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    iput-object p0, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$0:Ljava/lang/Object;

    .line 98
    .line 99
    iput-object p1, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$1:Ljava/lang/Object;

    .line 100
    .line 101
    iput-object p2, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$2:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object v0, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$3:Ljava/lang/Object;

    .line 104
    .line 105
    move-object/from16 v7, p4

    .line 106
    .line 107
    iput-object v7, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$4:Ljava/lang/Object;

    .line 108
    .line 109
    move-object/from16 v8, p5

    .line 110
    .line 111
    iput-object v8, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$5:Ljava/lang/Object;

    .line 112
    .line 113
    move-object/from16 v9, p6

    .line 114
    .line 115
    iput-object v9, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->L$6:Ljava/lang/Object;

    .line 116
    .line 117
    iput v5, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$performLicenseRequest$1;->label:I

    .line 118
    .line 119
    sget-object v5, Lbi/y;->a:Lbi/y;

    .line 120
    .line 121
    invoke-static {v1, v0, v4, v5, v2}, Lzb/h;->a(Llb/b;Ljava/lang/String;[BLjava/util/Map;Lgi/c;)Ljava/io/Serializable;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-ne v1, v3, :cond_3

    .line 126
    .line 127
    return-object v3

    .line 128
    :cond_3
    move-object v4, p0

    .line 129
    move-object v12, p2

    .line 130
    move-object v10, v8

    .line 131
    move-object p0, v9

    .line 132
    move-object v8, v0

    .line 133
    move-object v9, v7

    .line 134
    move-object v7, p1

    .line 135
    :goto_1
    move-object v6, v1

    .line 136
    check-cast v6, [B

    .line 137
    .line 138
    iget-object p1, v4, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->TAG:Ljava/lang/String;

    .line 139
    .line 140
    array-length p1, v6

    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->getProtocol()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-virtual {p0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey()Z

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    invoke-direct/range {v4 .. v12}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->createKeyDataFromResponse(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    return-object p0
.end method


# virtual methods
.method public getCertificateData(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/drm/model/CertificateData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;,
            Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;-><init>(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    move-object p1, p0

    .line 39
    check-cast p1, Ljava/lang/String;

    .line 40
    .line 41
    iget-object p0, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catch_0
    move-exception v0

    .line 50
    move-object p2, v0

    .line 51
    goto :goto_2

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 64
    .line 65
    invoke-interface {p2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-eqz p2, :cond_6

    .line 70
    .line 71
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 72
    .line 73
    .line 74
    iput-object p0, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;->L$0:Ljava/lang/Object;

    .line 75
    .line 76
    iput-object p1, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;->L$1:Ljava/lang/Object;

    .line 77
    .line 78
    iput v3, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getCertificateData$1;->label:I

    .line 79
    .line 80
    invoke-static {p1, v0}, Lzb/d;->a(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    if-ne p2, v1, :cond_3

    .line 85
    .line 86
    return-object v1

    .line 87
    :cond_3
    :goto_1
    check-cast p2, [B

    .line 88
    .line 89
    new-instance v0, Lcom/apple/android/music/playback/drm/model/CertificateData;

    .line 90
    .line 91
    const/4 v1, 0x2

    .line 92
    invoke-static {p2, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    const-string v1, "encodeToString(...)"

    .line 97
    .line 98
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-direct {v0, p2}, Lcom/apple/android/music/playback/drm/model/CertificateData;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 102
    .line 103
    .line 104
    return-object v0

    .line 105
    :goto_2
    instance-of v0, p2, Ljava/util/concurrent/CancellationException;

    .line 106
    .line 107
    if-nez v0, :cond_5

    .line 108
    .line 109
    instance-of v0, p2, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 110
    .line 111
    if-eqz v0, :cond_4

    .line 112
    .line 113
    throw p2

    .line 114
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->TAG:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 120
    .line 121
    new-instance p0, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string v1, "Unknown exception occurred at getCertificateData for certificateUrl: "

    .line 124
    .line 125
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string p1, ". "

    .line 132
    .line 133
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    const/16 v1, -0x50

    .line 144
    .line 145
    const/4 v3, 0x0

    .line 146
    const/4 v4, 0x4

    .line 147
    const/4 v5, 0x0

    .line 148
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 149
    .line 150
    .line 151
    throw v0

    .line 152
    :cond_5
    throw p2

    .line 153
    :cond_6
    new-instance p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 154
    .line 155
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>()V

    .line 156
    .line 157
    .line 158
    throw p0
.end method

.method public getLicenseKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;,
            Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p9

    .line 2
    .line 3
    instance-of v2, v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    move-object v2, v0

    .line 8
    check-cast v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;

    .line 9
    .line 10
    iget v3, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->label:I

    .line 11
    .line 12
    const/high16 v4, -0x80000000

    .line 13
    .line 14
    and-int v5, v3, v4

    .line 15
    .line 16
    if-eqz v5, :cond_0

    .line 17
    .line 18
    sub-int/2addr v3, v4

    .line 19
    iput v3, v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->label:I

    .line 20
    .line 21
    :goto_0
    move-object v8, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v2, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;

    .line 24
    .line 25
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;-><init>(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v9, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v2, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->label:I

    .line 34
    .line 35
    const/4 v10, 0x1

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-ne v2, v10, :cond_1

    .line 39
    .line 40
    iget-object v1, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->L$3:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Ljava/lang/String;

    .line 43
    .line 44
    iget-object v2, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->L$2:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->L$1:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v3, Ljava/lang/String;

    .line 51
    .line 52
    iget-object v4, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->L$0:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v4, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;

    .line 55
    .line 56
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :catch_0
    move-exception v0

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 74
    .line 75
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_6

    .line 80
    .line 81
    move-object v1, p0

    .line 82
    move-object v3, p2

    .line 83
    move-object v6, p3

    .line 84
    move-object v4, p4

    .line 85
    move-object/from16 v7, p5

    .line 86
    .line 87
    move/from16 v5, p6

    .line 88
    .line 89
    move-object/from16 v2, p7

    .line 90
    .line 91
    :try_start_1
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->createDrmRequestParameters(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    iput-object p0, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->L$0:Ljava/lang/Object;

    .line 96
    .line 97
    iput-object p1, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->L$1:Ljava/lang/Object;

    .line 98
    .line 99
    iput-object p2, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->L$2:Ljava/lang/Object;

    .line 100
    .line 101
    move-object/from16 v2, p7

    .line 102
    .line 103
    iput-object v2, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->L$3:Ljava/lang/Object;

    .line 104
    .line 105
    iput v10, v8, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$getLicenseKeyData$1;->label:I

    .line 106
    .line 107
    move-object v1, p0

    .line 108
    move-object v4, p1

    .line 109
    move-object v3, p2

    .line 110
    move-object v5, p4

    .line 111
    move-object/from16 v6, p8

    .line 112
    .line 113
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->fetchKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 117
    if-ne v0, v9, :cond_3

    .line 118
    .line 119
    return-object v9

    .line 120
    :cond_3
    return-object v0

    .line 121
    :catch_1
    move-exception v0

    .line 122
    move-object v4, p0

    .line 123
    move-object v3, p1

    .line 124
    move-object v2, p2

    .line 125
    move-object/from16 v1, p7

    .line 126
    .line 127
    :goto_2
    instance-of v5, v0, Ljava/util/concurrent/CancellationException;

    .line 128
    .line 129
    if-nez v5, :cond_5

    .line 130
    .line 131
    instance-of v5, v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 132
    .line 133
    if-eqz v5, :cond_4

    .line 134
    .line 135
    throw v0

    .line 136
    :cond_4
    iget-object v4, v4, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;->TAG:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    new-instance v4, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 142
    .line 143
    const-string v5, "Unknown exception occurred at getLicenseKeyData() for assetId: "

    .line 144
    .line 145
    const-string v6, ", keyUri: "

    .line 146
    .line 147
    const-string v7, ", licenseKeyServerUrl: "

    .line 148
    .line 149
    invoke-static {v5, v1, v6, v2, v7}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v2, ". "

    .line 157
    .line 158
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    const/4 v1, 0x4

    .line 169
    const/4 v2, 0x0

    .line 170
    const/16 v3, -0x52

    .line 171
    .line 172
    const/4 v5, 0x0

    .line 173
    move-object p2, v0

    .line 174
    move p4, v1

    .line 175
    move-object/from16 p5, v2

    .line 176
    .line 177
    move p1, v3

    .line 178
    move-object p0, v4

    .line 179
    move-object p3, v5

    .line 180
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 181
    .line 182
    .line 183
    move-object v0, p0

    .line 184
    throw v0

    .line 185
    :cond_5
    throw v0

    .line 186
    :cond_6
    new-instance v0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 187
    .line 188
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>()V

    .line 189
    .line 190
    .line 191
    throw v0
.end method
