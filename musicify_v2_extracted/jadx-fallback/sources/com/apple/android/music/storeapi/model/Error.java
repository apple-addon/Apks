package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/storeapi/model/Error;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "DefaultFailure", "NotImplemented", "AuthInProgress", "AuthCancelled", "AuthCreateAccount", "AuthNoMoreRetries", "HttpRequestFailed", "NoHSA2Code", "NotAgreedToTerms", "NoITunesAccount", "NotYetBeenUsedWithAppStore", "ReAuthCancelled", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum Error extends java.lang.Enum<com.apple.android.music.storeapi.model.Error> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.storeapi.model.Error[] $VALUES = null;
    public static final com.apple.android.music.storeapi.model.Error AuthCancelled = null;
    public static final com.apple.android.music.storeapi.model.Error AuthCreateAccount = null;
    public static final com.apple.android.music.storeapi.model.Error AuthInProgress = null;
    public static final com.apple.android.music.storeapi.model.Error AuthNoMoreRetries = null;
    public static final com.apple.android.music.storeapi.model.Error DefaultFailure = null;
    public static final com.apple.android.music.storeapi.model.Error HttpRequestFailed = null;
    public static final com.apple.android.music.storeapi.model.Error NoHSA2Code = null;
    public static final com.apple.android.music.storeapi.model.Error NoITunesAccount = null;
    public static final com.apple.android.music.storeapi.model.Error NotAgreedToTerms = null;
    public static final com.apple.android.music.storeapi.model.Error NotImplemented = null;
    public static final com.apple.android.music.storeapi.model.Error NotYetBeenUsedWithAppStore = null;
    public static final com.apple.android.music.storeapi.model.Error ReAuthCancelled = null;
    public static final com.apple.android.music.storeapi.model.Error Success = null;

    private static final /* synthetic */ com.apple.android.music.storeapi.model.Error[] $values() {
            com.apple.android.music.storeapi.model.Error r0 = com.apple.android.music.storeapi.model.Error.Success
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.DefaultFailure
            com.apple.android.music.storeapi.model.Error r2 = com.apple.android.music.storeapi.model.Error.NotImplemented
            com.apple.android.music.storeapi.model.Error r3 = com.apple.android.music.storeapi.model.Error.AuthInProgress
            com.apple.android.music.storeapi.model.Error r4 = com.apple.android.music.storeapi.model.Error.AuthCancelled
            com.apple.android.music.storeapi.model.Error r5 = com.apple.android.music.storeapi.model.Error.AuthCreateAccount
            com.apple.android.music.storeapi.model.Error r6 = com.apple.android.music.storeapi.model.Error.AuthNoMoreRetries
            com.apple.android.music.storeapi.model.Error r7 = com.apple.android.music.storeapi.model.Error.HttpRequestFailed
            com.apple.android.music.storeapi.model.Error r8 = com.apple.android.music.storeapi.model.Error.NoHSA2Code
            com.apple.android.music.storeapi.model.Error r9 = com.apple.android.music.storeapi.model.Error.NotAgreedToTerms
            com.apple.android.music.storeapi.model.Error r10 = com.apple.android.music.storeapi.model.Error.NoITunesAccount
            com.apple.android.music.storeapi.model.Error r11 = com.apple.android.music.storeapi.model.Error.NotYetBeenUsedWithAppStore
            com.apple.android.music.storeapi.model.Error r12 = com.apple.android.music.storeapi.model.Error.ReAuthCancelled
            com.apple.android.music.storeapi.model.Error[] r0 = new com.apple.android.music.storeapi.model.Error[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            return r0
    }

    static {
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "Success"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.Success = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "DefaultFailure"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.DefaultFailure = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "NotImplemented"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.NotImplemented = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "AuthInProgress"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.AuthInProgress = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "AuthCancelled"
            r2 = 4
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.AuthCancelled = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "AuthCreateAccount"
            r2 = 5
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.AuthCreateAccount = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "AuthNoMoreRetries"
            r2 = 6
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.AuthNoMoreRetries = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "HttpRequestFailed"
            r2 = 7
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.HttpRequestFailed = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "NoHSA2Code"
            r2 = 8
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.NoHSA2Code = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "NotAgreedToTerms"
            r2 = 9
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.NotAgreedToTerms = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "NoITunesAccount"
            r2 = 10
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.NoITunesAccount = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "NotYetBeenUsedWithAppStore"
            r2 = 11
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.NotYetBeenUsedWithAppStore = r0
            com.apple.android.music.storeapi.model.Error r0 = new com.apple.android.music.storeapi.model.Error
            java.lang.String r1 = "ReAuthCancelled"
            r2 = 12
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.Error.ReAuthCancelled = r0
            com.apple.android.music.storeapi.model.Error[] r0 = $values()
            com.apple.android.music.storeapi.model.Error.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.storeapi.model.Error.$ENTRIES = r0
            return
    }

    private Error(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.storeapi.model.Error> getEntries() {
            hi.a r0 = com.apple.android.music.storeapi.model.Error.$ENTRIES
            return r0
    }

    public static com.apple.android.music.storeapi.model.Error valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.storeapi.model.Error> r0 = com.apple.android.music.storeapi.model.Error.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.storeapi.model.Error r1 = (com.apple.android.music.storeapi.model.Error) r1
            return r1
    }

    public static com.apple.android.music.storeapi.model.Error[] values() {
            com.apple.android.music.storeapi.model.Error[] r0 = com.apple.android.music.storeapi.model.Error.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.storeapi.model.Error[] r0 = (com.apple.android.music.storeapi.model.Error[]) r0
            return r0
    }
}
