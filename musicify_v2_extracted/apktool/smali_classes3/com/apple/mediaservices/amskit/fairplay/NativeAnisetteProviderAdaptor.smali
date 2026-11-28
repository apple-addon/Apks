.class public final Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;
.super Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0008\u001a\u00020\tH\u0016J \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;",
        "Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;",
        "anisetteProvider",
        "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)V",
        "request",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;",
        "dsid",
        "",
        "synchronize",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;",
        "sim",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
        "dispose",
        "",
        "sessionId",
        "startProvisioning",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;",
        "spim",
        "eraseProvisioning",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;",
        "finishProvisioning",
        "ptm",
        "tk",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "INativeAnisetteProvider"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation


# instance fields
.field private final anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)V
    .locals 1

    .line 1
    const-string v0, "anisetteProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic L(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->request$lambda$3$lambda$2(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d0(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->synchronize$lambda$8$lambda$7(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final request$lambda$3$lambda$2(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;
    .locals 3

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;->getMid()[B

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;->mid(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;->getOtp()[B

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-direct {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;->otp(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method private static final startProvisioning$lambda$13$lambda$12(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;
    .locals 3

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;->getSessionId-s-VKNKU()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;->sessionId(J)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;

    .line 16
    .line 17
    .line 18
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;->getCpim()[B

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-direct {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;->cpim(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method private static final synchronize$lambda$8$lambda$7(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;
    .locals 3

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;->getMid()[B

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;->mid(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;->getSrm()[B

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-direct {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;->srm(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public static synthetic u(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->startProvisioning$lambda$13$lambda$12(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public dispose(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;->dispose-VKZWuLQ(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public eraseProvisioning(J)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 2
    .line 3
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;->eraseProvisioning-VKZWuLQ(J)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 14
    .line 15
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 26
    .line 27
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lkotlin/Unit;

    .line 42
    .line 43
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 44
    .line 45
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lkotlin/Unit;)V

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_1
    new-instance p0, Lai/n;

    .line 50
    .line 51
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 52
    .line 53
    .line 54
    throw p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 57
    .line 58
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 63
    .line 64
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 65
    .line 66
    .line 67
    return-object p1
.end method

.method public finishProvisioning(JLcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/DataBufferView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;
    .locals 1

    .line 1
    const-string v0, "ptm"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "tk"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 12
    .line 13
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    .line 14
    .line 15
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->getData()[B

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->getData()[B

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;->finishProvisioning-E0BElUM(J[B[B)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 32
    .line 33
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 44
    .line 45
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 50
    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Lkotlin/Unit;

    .line 60
    .line 61
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 62
    .line 63
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lkotlin/Unit;)V

    .line 64
    .line 65
    .line 66
    return-object p1

    .line 67
    :cond_1
    new-instance p0, Lai/n;

    .line 68
    .line 69
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 70
    .line 71
    .line 72
    throw p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    :catchall_0
    move-exception p0

    .line 74
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 75
    .line 76
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 81
    .line 82
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 83
    .line 84
    .line 85
    return-object p1
.end method

.method public request(J)Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 2
    .line 3
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;->request-VKZWuLQ(J)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance p1, LK/f1;

    .line 10
    .line 11
    const/4 p2, 0x3

    .line 12
    invoke-direct {p1, p2}, LK/f1;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 24
    .line 25
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;

    .line 36
    .line 37
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 38
    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;

    .line 52
    .line 53
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;

    .line 54
    .line 55
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;)V

    .line 56
    .line 57
    .line 58
    return-object p1

    .line 59
    :cond_1
    new-instance p0, Lai/n;

    .line 60
    .line 61
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 62
    .line 63
    .line 64
    throw p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    :catchall_0
    move-exception p0

    .line 66
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 67
    .line 68
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;

    .line 73
    .line 74
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 75
    .line 76
    .line 77
    return-object p1
.end method

.method public startProvisioning(JLcom/apple/mediaservices/amskit/bindings/DataBufferView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;
    .locals 1

    .line 1
    const-string v0, "spim"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 7
    .line 8
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    .line 9
    .line 10
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->getData()[B

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    invoke-interface {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;->startProvisioning-4PLdz1A(J[B)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance p1, LI/U0;

    .line 19
    .line 20
    const/4 p2, 0x5

    .line 21
    invoke-direct {p1, p2}, LI/U0;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 33
    .line 34
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;

    .line 45
    .line 46
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 47
    .line 48
    .line 49
    return-object p1

    .line 50
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;

    .line 61
    .line 62
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;

    .line 63
    .line 64
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;)V

    .line 65
    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_1
    new-instance p0, Lai/n;

    .line 69
    .line 70
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 71
    .line 72
    .line 73
    throw p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 76
    .line 77
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;

    .line 82
    .line 83
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 84
    .line 85
    .line 86
    return-object p1
.end method

.method public synchronize(JLcom/apple/mediaservices/amskit/bindings/DataBufferView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;
    .locals 1

    .line 1
    const-string v0, "sim"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->getData()[B

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    .line 13
    .line 14
    invoke-interface {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;->synchronize-4PLdz1A(J[B)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance p1, LBa/q;

    .line 19
    .line 20
    const/4 p2, 0x5

    .line 21
    invoke-direct {p1, p2}, LBa/q;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 33
    .line 34
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;

    .line 45
    .line 46
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 47
    .line 48
    .line 49
    return-object p1

    .line 50
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;

    .line 61
    .line 62
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;

    .line 63
    .line 64
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;)V

    .line 65
    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_1
    new-instance p0, Lai/n;

    .line 69
    .line 70
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 71
    .line 72
    .line 73
    throw p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 76
    .line 77
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;

    .line 82
    .line 83
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 84
    .line 85
    .line 86
    return-object p1
.end method
