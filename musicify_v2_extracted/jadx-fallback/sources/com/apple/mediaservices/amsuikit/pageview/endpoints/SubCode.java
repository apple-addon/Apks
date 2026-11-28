package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;", "", "code", "", "<init>", "(Ljava/lang/String;II)V", "getCode", "()I", "NotEligible", "Success", "CancelledSubscription", "AlreadyActivated", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final enum SubCode extends java.lang.Enum<com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[] $VALUES = null;
    public static final com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode AlreadyActivated = null;
    public static final com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode CancelledSubscription = null;
    public static final com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode NotEligible = null;
    public static final com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode Success = null;
    private final int code;

    private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[] $values() {
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.NotEligible
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.Success
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.CancelledSubscription
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r3 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.AlreadyActivated
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[] r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode
            java.lang.String r1 = "NotEligible"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.NotEligible = r0
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode
            java.lang.String r1 = "Success"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.Success = r0
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode
            r1 = 4
            java.lang.String r2 = "CancelledSubscription"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.CancelledSubscription = r0
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode
            r1 = 5
            java.lang.String r2 = "AlreadyActivated"
            r3 = 3
            r0.<init>(r2, r3, r1)
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.AlreadyActivated = r0
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[] r0 = $values()
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.$ENTRIES = r0
            return
    }

    private SubCode(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.code = r3
            return
    }

    public static p169hi.a<com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode> getEntries() {
            hi.a r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode> r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r1 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode) r1
            return r1
    }

    public static com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[] values() {
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[] r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[] r0 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[]) r0
            return r0
    }

    public final int getCode() {
            r0 = this;
            int r0 = r0.code
            return r0
    }
}
