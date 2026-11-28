.class public Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;


# static fields
.field private static final TAG:Ljava/lang/String; = "DecoderInputBuffer"


# instance fields
.field protected appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

.field protected decryptorProxyWrapper:Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;

.field private final drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;


# direct methods
.method public constructor <init>(Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->decryptorProxyWrapper:Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;

    .line 11
    .line 12
    iput-object p2, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 13
    .line 14
    invoke-interface {p2, p0}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;->addLicenseKeyListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private enqueueDecryptData(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/drm/DrmSession$DrmSessionException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->decryptorProxyWrapper:Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;->destroyDecryptoProxy()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object p0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->decryptorProxyWrapper:Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;->createDecryptoProxy(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_0
    move-exception p0

    .line 13
    new-instance p1, Lcom/google/android/exoplayer2/drm/DrmSession$DrmSessionException;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lcom/google/android/exoplayer2/drm/DrmSession$DrmSessionException;-><init>(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method


# virtual methods
.method public onKeyRefreshed(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getPreviousLicenseKeyData()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, v1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v1, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget-object v4, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 33
    .line 34
    iget-object v4, v4, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 35
    .line 36
    invoke-static {v4}, Ljava/util/Arrays;->hashCode([B)I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    filled-new-array {p0, v2, v4, v0, p1}, [Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v2, "onKeyRefreshed() for RendererId: %s, isKeyEqual: %b, with matchingHashCodes: oldKey=%d currentRendererKeyToBeReplaced=%d, keyData: %s"

    .line 65
    .line 66
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    if-eqz v1, :cond_1

    .line 70
    .line 71
    iget-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 72
    .line 73
    iget-object v1, v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iput-object p1, v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 84
    .line 85
    :try_start_0
    iget-object p1, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 86
    .line 87
    invoke-direct {p0, p1}, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->enqueueDecryptData(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V
    :try_end_0
    .catch Lcom/google/android/exoplayer2/drm/DrmSession$DrmSessionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :catch_0
    move-exception p1

    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    iget-object p0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 96
    .line 97
    iput-object v1, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 98
    .line 99
    :cond_1
    :goto_0
    return-void
.end method

.method public process(Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/RuntimeException;,
            Lcom/google/android/exoplayer2/drm/DrmSession$DrmSessionException;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->hasValidKeys()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/String;

    .line 17
    .line 18
    iget-object v2, p1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 19
    .line 20
    iget-object v2, v2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 21
    .line 22
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 23
    .line 24
    invoke-direct {v1, v2, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v1}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;->obtainNewLicense(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v1, p1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iput-object v2, v1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 46
    .line 47
    iget-object v1, p1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput-boolean v0, v1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    iget-object v1, p1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_4

    .line 66
    .line 67
    :cond_3
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->releaseCryptoInfo()V

    .line 68
    .line 69
    .line 70
    new-instance v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 71
    .line 72
    iget-object v1, p1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 73
    .line 74
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;-><init>(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->hasValidKeys()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_4

    .line 84
    .line 85
    iget-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 86
    .line 87
    iget v1, v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 88
    .line 89
    invoke-direct {p0, v0}, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->enqueueDecryptData(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    iget-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->decryptorProxyWrapper:Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;

    .line 93
    .line 94
    invoke-interface {v0}, Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;->isDecryptoProxyValid()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    :try_start_0
    iget-object p0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->decryptorProxyWrapper:Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;

    .line 101
    .line 102
    iget-object p1, p1, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->data:Ljava/nio/ByteBuffer;

    .line 103
    .line 104
    invoke-interface {p0, p1}, Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;->decryptSample(Ljava/nio/ByteBuffer;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :catch_0
    move-exception p0

    .line 109
    new-instance p1, Lcom/google/android/exoplayer2/drm/DrmSession$DrmSessionException;

    .line 110
    .line 111
    invoke-direct {p1, p0}, Lcom/google/android/exoplayer2/drm/DrmSession$DrmSessionException;-><init>(Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    throw p1

    .line 115
    :cond_5
    :goto_1
    return-void
.end method

.method public release()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->releaseCryptoInfo()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->releaseDcryptor()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public releaseCryptoInfo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->reset()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public releaseDcryptor()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/appleextersion/DecoderInputBufferProcessor;->decryptorProxyWrapper:Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;->destroyDecryptoProxy()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
