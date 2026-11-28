.class public abstract Lcom/apple/android/music/playback/drm/model/DrmRequest;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;,
        Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0003\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008&\u0018\u0000 )2\u00020\u0001:\u0002()B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000e\u0010#\u001a\u00020$H\u00a6@\u00a2\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\'R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0018\u0010\u0008\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\nR\u001a\u0010\u000b\u001a\u00020\u000cX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/model/DrmRequest;",
        "",
        "id",
        "",
        "<init>",
        "(Ljava/lang/String;)V",
        "getId",
        "()Ljava/lang/String;",
        "TAG",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "requestStatus",
        "Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;",
        "getRequestStatus",
        "()Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;",
        "setRequestStatus",
        "(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V",
        "errorCause",
        "",
        "getErrorCause",
        "()Ljava/lang/Throwable;",
        "setErrorCause",
        "(Ljava/lang/Throwable;)V",
        "retryDelayMs",
        "",
        "getRetryDelayMs",
        "()J",
        "setRetryDelayMs",
        "(J)V",
        "errorCount",
        "",
        "getErrorCount",
        "()I",
        "setErrorCount",
        "(I)V",
        "run",
        "",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "canRetry",
        "",
        "Status",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;

.field private static final MAX_RETRY_COUNT:I

.field private static final MAX_RETRY_DELAY_MS:J


# instance fields
.field private final TAG:Ljava/lang/String;

.field private errorCause:Ljava/lang/Throwable;

.field private errorCount:I

.field private final id:Ljava/lang/String;

.field private requestStatus:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

.field private retryDelayMs:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->Companion:Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;

    .line 8
    .line 9
    const-wide/16 v0, 0xbb8

    .line 10
    .line 11
    sput-wide v0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->MAX_RETRY_DELAY_MS:J

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    sput v0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->MAX_RETRY_COUNT:I

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "id"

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
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->id:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->TAG:Ljava/lang/String;

    .line 20
    .line 21
    sget-object p1, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->NOT_STARTED:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 22
    .line 23
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->requestStatus:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic access$getMAX_RETRY_COUNT$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->MAX_RETRY_COUNT:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getMAX_RETRY_DELAY_MS$cp()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->MAX_RETRY_DELAY_MS:J

    .line 2
    .line 3
    return-wide v0
.end method


# virtual methods
.method public final canRetry()Z
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->errorCount:I

    .line 2
    .line 3
    sget v1, Lcom/apple/android/music/playback/drm/model/DrmRequest;->MAX_RETRY_COUNT:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    int-to-long v0, v0

    .line 10
    const-wide/16 v3, 0x3e8

    .line 11
    .line 12
    mul-long/2addr v0, v3

    .line 13
    sget-wide v3, Lcom/apple/android/music/playback/drm/model/DrmRequest;->MAX_RETRY_DELAY_MS:J

    .line 14
    .line 15
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iput-wide v0, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->retryDelayMs:J

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->errorCause:Ljava/lang/Throwable;

    .line 22
    .line 23
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    instance-of v1, v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    check-cast v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;->getErrorCode()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/16 v1, -0x54

    .line 37
    .line 38
    if-eq v0, v1, :cond_1

    .line 39
    .line 40
    sget-object v0, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->NOT_STARTED:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 41
    .line 42
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->requestStatus:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_1
    return v2

    .line 47
    :cond_2
    instance-of p0, v0, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 48
    .line 49
    return v2
.end method

.method public final getErrorCause()Ljava/lang/Throwable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->errorCause:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->errorCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRequestStatus()Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->requestStatus:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRetryDelayMs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->retryDelayMs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public abstract run(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
.end method

.method public final setErrorCause(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->errorCause:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-void
.end method

.method public final setErrorCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->errorCount:I

    .line 2
    .line 3
    return-void
.end method

.method public final setRequestStatus(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->requestStatus:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 7
    .line 8
    return-void
.end method

.method public final setRetryDelayMs(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/drm/model/DrmRequest;->retryDelayMs:J

    .line 2
    .line 3
    return-void
.end method
