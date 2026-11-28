package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amsfacade/Error;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "DefaultFailure", "AuthCancelled", "AuthFailed", "NetworkFailure", "UserCancelled", "PrivacyRequired", "ServiceUnavailable", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum Error extends java.lang.Enum<com.apple.mediaservices.amsfacade.Error> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amsfacade.Error[] $VALUES = null;
    public static final com.apple.mediaservices.amsfacade.Error AuthCancelled = null;
    public static final com.apple.mediaservices.amsfacade.Error AuthFailed = null;
    public static final com.apple.mediaservices.amsfacade.Error DefaultFailure = null;
    public static final com.apple.mediaservices.amsfacade.Error NetworkFailure = null;
    public static final com.apple.mediaservices.amsfacade.Error PrivacyRequired = null;
    public static final com.apple.mediaservices.amsfacade.Error ServiceUnavailable = null;
    public static final com.apple.mediaservices.amsfacade.Error Success = null;
    public static final com.apple.mediaservices.amsfacade.Error UserCancelled = null;

    private static final /* synthetic */ com.apple.mediaservices.amsfacade.Error[] $values() {
            com.apple.mediaservices.amsfacade.Error r0 = com.apple.mediaservices.amsfacade.Error.Success
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
            com.apple.mediaservices.amsfacade.Error r2 = com.apple.mediaservices.amsfacade.Error.AuthCancelled
            com.apple.mediaservices.amsfacade.Error r3 = com.apple.mediaservices.amsfacade.Error.AuthFailed
            com.apple.mediaservices.amsfacade.Error r4 = com.apple.mediaservices.amsfacade.Error.NetworkFailure
            com.apple.mediaservices.amsfacade.Error r5 = com.apple.mediaservices.amsfacade.Error.UserCancelled
            com.apple.mediaservices.amsfacade.Error r6 = com.apple.mediaservices.amsfacade.Error.PrivacyRequired
            com.apple.mediaservices.amsfacade.Error r7 = com.apple.mediaservices.amsfacade.Error.ServiceUnavailable
            com.apple.mediaservices.amsfacade.Error[] r0 = new com.apple.mediaservices.amsfacade.Error[]{r0, r1, r2, r3, r4, r5, r6, r7}
            return r0
    }

    static {
            com.apple.mediaservices.amsfacade.Error r0 = new com.apple.mediaservices.amsfacade.Error
            java.lang.String r1 = "Success"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsfacade.Error.Success = r0
            com.apple.mediaservices.amsfacade.Error r0 = new com.apple.mediaservices.amsfacade.Error
            java.lang.String r1 = "DefaultFailure"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsfacade.Error.DefaultFailure = r0
            com.apple.mediaservices.amsfacade.Error r0 = new com.apple.mediaservices.amsfacade.Error
            java.lang.String r1 = "AuthCancelled"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsfacade.Error.AuthCancelled = r0
            com.apple.mediaservices.amsfacade.Error r0 = new com.apple.mediaservices.amsfacade.Error
            java.lang.String r1 = "AuthFailed"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsfacade.Error.AuthFailed = r0
            com.apple.mediaservices.amsfacade.Error r0 = new com.apple.mediaservices.amsfacade.Error
            java.lang.String r1 = "NetworkFailure"
            r2 = 4
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsfacade.Error.NetworkFailure = r0
            com.apple.mediaservices.amsfacade.Error r0 = new com.apple.mediaservices.amsfacade.Error
            java.lang.String r1 = "UserCancelled"
            r2 = 5
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsfacade.Error.UserCancelled = r0
            com.apple.mediaservices.amsfacade.Error r0 = new com.apple.mediaservices.amsfacade.Error
            java.lang.String r1 = "PrivacyRequired"
            r2 = 6
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsfacade.Error.PrivacyRequired = r0
            com.apple.mediaservices.amsfacade.Error r0 = new com.apple.mediaservices.amsfacade.Error
            java.lang.String r1 = "ServiceUnavailable"
            r2 = 7
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsfacade.Error.ServiceUnavailable = r0
            com.apple.mediaservices.amsfacade.Error[] r0 = $values()
            com.apple.mediaservices.amsfacade.Error.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amsfacade.Error.$ENTRIES = r0
            return
    }

    private Error(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.mediaservices.amsfacade.Error> getEntries() {
            hi.a r0 = com.apple.mediaservices.amsfacade.Error.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amsfacade.Error valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amsfacade.Error> r0 = com.apple.mediaservices.amsfacade.Error.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amsfacade.Error r1 = (com.apple.mediaservices.amsfacade.Error) r1
            return r1
    }

    public static com.apple.mediaservices.amsfacade.Error[] values() {
            com.apple.mediaservices.amsfacade.Error[] r0 = com.apple.mediaservices.amsfacade.Error.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amsfacade.Error[] r0 = (com.apple.mediaservices.amsfacade.Error[]) r0
            return r0
    }
}
