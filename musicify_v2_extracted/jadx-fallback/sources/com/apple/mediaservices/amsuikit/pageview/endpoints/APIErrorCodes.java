package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/APIErrorCodes;", "", "<init>", "()V", "SMS_API_ERROR_CODES_SEND_MAX_ATTEMPT_EXCEEDS_LIMIT", "", "SMS_API_ERROR_CODES_VERIFY_MAX_ATTEMPT_EXCEEDS_LIMIT", "SMS_API_ERROR_CODES_SENDING_TOO_FREQUENT", "SMS_API_ERROR_CODES_VERIFICATION_FAILED", "SMS_API_ERROR_CODES_VERIFY_INVALID_SESSION", "SMS_API_ERROR_CODES_SEND_INVALID_SESSION", "SMS_API_ERROR_CODES_SESSION_EXPIRED", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class APIErrorCodes {
    public static final com.apple.mediaservices.amsuikit.pageview.endpoints.APIErrorCodes INSTANCE = null;
    public static final java.lang.String SMS_API_ERROR_CODES_SENDING_TOO_FREQUENT = "SmsSendingTooFrequentKey";
    public static final java.lang.String SMS_API_ERROR_CODES_SEND_INVALID_SESSION = "SendSmsInvalidSessionKey";
    public static final java.lang.String SMS_API_ERROR_CODES_SEND_MAX_ATTEMPT_EXCEEDS_LIMIT = "SmsSendingAttemptExceedsLimitKey";
    public static final java.lang.String SMS_API_ERROR_CODES_SESSION_EXPIRED = "SmsVerificationInvalidSessionKey";
    public static final java.lang.String SMS_API_ERROR_CODES_VERIFICATION_FAILED = "SmsVerificationFailedKey";
    public static final java.lang.String SMS_API_ERROR_CODES_VERIFY_INVALID_SESSION = "SmsVerificationSessionExpiredKey";
    public static final java.lang.String SMS_API_ERROR_CODES_VERIFY_MAX_ATTEMPT_EXCEEDS_LIMIT = "SmsVerifyAttemptExceedsLimitKey";

    static {
            com.apple.mediaservices.amsuikit.pageview.endpoints.APIErrorCodes r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.APIErrorCodes
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.endpoints.APIErrorCodes.INSTANCE = r0
            return
    }

    private APIErrorCodes() {
            r0 = this;
            r0.<init>()
            return
    }
}
