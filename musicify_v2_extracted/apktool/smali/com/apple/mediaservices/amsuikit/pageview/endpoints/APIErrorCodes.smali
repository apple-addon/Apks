.class final Lcom/apple/mediaservices/amsuikit/pageview/endpoints/APIErrorCodes;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/APIErrorCodes;",
        "",
        "<init>",
        "()V",
        "SMS_API_ERROR_CODES_SEND_MAX_ATTEMPT_EXCEEDS_LIMIT",
        "",
        "SMS_API_ERROR_CODES_VERIFY_MAX_ATTEMPT_EXCEEDS_LIMIT",
        "SMS_API_ERROR_CODES_SENDING_TOO_FREQUENT",
        "SMS_API_ERROR_CODES_VERIFICATION_FAILED",
        "SMS_API_ERROR_CODES_VERIFY_INVALID_SESSION",
        "SMS_API_ERROR_CODES_SEND_INVALID_SESSION",
        "SMS_API_ERROR_CODES_SESSION_EXPIRED",
        "AMSUIKit_release"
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/APIErrorCodes;

.field public static final SMS_API_ERROR_CODES_SENDING_TOO_FREQUENT:Ljava/lang/String; = "SmsSendingTooFrequentKey"

.field public static final SMS_API_ERROR_CODES_SEND_INVALID_SESSION:Ljava/lang/String; = "SendSmsInvalidSessionKey"

.field public static final SMS_API_ERROR_CODES_SEND_MAX_ATTEMPT_EXCEEDS_LIMIT:Ljava/lang/String; = "SmsSendingAttemptExceedsLimitKey"

.field public static final SMS_API_ERROR_CODES_SESSION_EXPIRED:Ljava/lang/String; = "SmsVerificationInvalidSessionKey"

.field public static final SMS_API_ERROR_CODES_VERIFICATION_FAILED:Ljava/lang/String; = "SmsVerificationFailedKey"

.field public static final SMS_API_ERROR_CODES_VERIFY_INVALID_SESSION:Ljava/lang/String; = "SmsVerificationSessionExpiredKey"

.field public static final SMS_API_ERROR_CODES_VERIFY_MAX_ATTEMPT_EXCEEDS_LIMIT:Ljava/lang/String; = "SmsVerifyAttemptExceedsLimitKey"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/APIErrorCodes;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/APIErrorCodes;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/APIErrorCodes;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/APIErrorCodes;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
