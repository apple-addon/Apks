package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0014B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;", "errorCode", "", "carrierName", "", "e", "message", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "getLocalizedErrorMessage", "(Lz0/n;I)Ljava/lang/String;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;", "getErrorCode", "()Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;", "Ljava/lang/String;", "getCarrierName", "()Ljava/lang/String;", "ErrorCode", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelLinkError extends java.lang.Exception {
    public static final int $stable = 8;
    private final java.lang.String carrierName;
    private final com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode errorCode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\b\u0010j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "GeneralError", "MaxAttemptExceed", "WrongOtp", "SendingTooFrequent", "SessionExpired", "VerificationFailed", "ContactApple", "getLocalizedErrorMessage", "", "context", "Landroid/content/Context;", "carrierName", "getLocalizedErrorMessage$AMSUIKit_release", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum ErrorCode extends java.lang.Enum<com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode ContactApple = null;
        public static final com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode GeneralError = null;
        public static final com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode MaxAttemptExceed = null;
        public static final com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode SendingTooFrequent = null;
        public static final com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode SessionExpired = null;
        public static final com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode VerificationFailed = null;
        public static final com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode WrongOtp = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode[] r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.MaxAttemptExceed     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.WrongOtp     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.SendingTooFrequent     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.SessionExpired     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.VerificationFailed     // Catch: java.lang.NoSuchFieldError -> L3d
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                    r2 = 6
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
                L3d:
                    com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.ContactApple     // Catch: java.lang.NoSuchFieldError -> L46
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                    r2 = 7
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
                L46:
                    com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode[] $values() {
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.MaxAttemptExceed
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.WrongOtp
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r3 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.SendingTooFrequent
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r4 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.SessionExpired
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r5 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.VerificationFailed
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r6 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.ContactApple
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode[] r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode[]{r0, r1, r2, r3, r4, r5, r6}
                return r0
        }

        static {
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode
                java.lang.String r1 = "GeneralError"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError = r0
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode
                java.lang.String r1 = "MaxAttemptExceed"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.MaxAttemptExceed = r0
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode
                java.lang.String r1 = "WrongOtp"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.WrongOtp = r0
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode
                java.lang.String r1 = "SendingTooFrequent"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.SendingTooFrequent = r0
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode
                java.lang.String r1 = "SessionExpired"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.SessionExpired = r0
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode
                java.lang.String r1 = "VerificationFailed"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.VerificationFailed = r0
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode
                java.lang.String r1 = "ContactApple"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.ContactApple = r0
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode[] r0 = $values()
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.$ENTRIES = r0
                return
        }

        private ErrorCode(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode> getEntries() {
                hi.a r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode> r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = (com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode[] values() {
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode[] r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode[] r0 = (com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode[]) r0
                return r0
        }

        public final java.lang.String getLocalizedErrorMessage$AMSUIKit_release(android.content.Context r3, java.lang.String r4) {
                r2 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r3, r0)
                int[] r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.WhenMappings.$EnumSwitchMapping$0
                int r2 = r2.ordinal()
                r2 = r0[r2]
                r0 = 0
                java.lang.String r1 = "getString(...)"
                switch(r2) {
                    case 1: goto L6f;
                    case 2: goto L65;
                    case 3: goto L5b;
                    case 4: goto L51;
                    case 5: goto L47;
                    case 6: goto L30;
                    case 7: goto L19;
                    default: goto L13;
                }
            L13:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
            L19:
                if (r4 == 0) goto L29
                int r2 = com.apple.applemediaservices.amsuikit.R.string.error_contact_apple
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                java.lang.String r2 = r3.getString(r2, r4)
                if (r2 != 0) goto L28
                goto L29
            L28:
                return r2
            L29:
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
                java.lang.String r2 = r2.getLocalizedErrorMessage$AMSUIKit_release(r3, r0)
                return r2
            L30:
                if (r4 == 0) goto L40
                int r2 = com.apple.applemediaservices.amsuikit.R.string.error_verification_failed
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                java.lang.String r2 = r3.getString(r2, r4)
                if (r2 != 0) goto L3f
                goto L40
            L3f:
                return r2
            L40:
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
                java.lang.String r2 = r2.getLocalizedErrorMessage$AMSUIKit_release(r3, r0)
                return r2
            L47:
                int r2 = com.apple.applemediaservices.amsuikit.R.string.error_session_expired
                java.lang.String r2 = r3.getString(r2)
                kotlin.jvm.internal.l.f(r2, r1)
                return r2
            L51:
                int r2 = com.apple.applemediaservices.amsuikit.R.string.error_sending_too_frequent
                java.lang.String r2 = r3.getString(r2)
                kotlin.jvm.internal.l.f(r2, r1)
                return r2
            L5b:
                int r2 = com.apple.applemediaservices.amsuikit.R.string.error_wrong_otp
                java.lang.String r2 = r3.getString(r2)
                kotlin.jvm.internal.l.f(r2, r1)
                return r2
            L65:
                int r2 = com.apple.applemediaservices.amsuikit.R.string.error_max_attempt_exceed
                java.lang.String r2 = r3.getString(r2)
                kotlin.jvm.internal.l.f(r2, r1)
                return r2
            L6f:
                int r2 = com.apple.applemediaservices.amsuikit.R.string.error_general_error
                java.lang.String r2 = r3.getString(r2)
                kotlin.jvm.internal.l.f(r2, r1)
                return r2
        }
    }

    public ChannelLinkError(com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode r2, java.lang.String r3, java.lang.Throwable r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r5, r4)
            r1.errorCode = r2
            r1.carrierName = r3
            return
    }

    public /* synthetic */ ChannelLinkError(com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode r2, java.lang.String r3, java.lang.Throwable r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r7 = r6 & 4
            if (r7 == 0) goto Lb
            r4 = r0
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L13
            java.lang.String r5 = r2.toString()
        L13:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public final java.lang.String getCarrierName() {
            r0 = this;
            java.lang.String r0 = r0.carrierName
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode getErrorCode() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r0 = r0.errorCode
            return r0
    }

    public final java.lang.String getLocalizedErrorMessage(p506z0.InterfaceC6988n r2, int r3) {
            r1 = this;
            r3 = -938464187(0xffffffffc8102c45, float:-147633.08)
            r2.P(r3)
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r3 = r1.errorCode
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r2.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r1 = r1.carrierName
            java.lang.String r1 = r3.getLocalizedErrorMessage$AMSUIKit_release(r0, r1)
            r2.J()
            return r1
    }
}
