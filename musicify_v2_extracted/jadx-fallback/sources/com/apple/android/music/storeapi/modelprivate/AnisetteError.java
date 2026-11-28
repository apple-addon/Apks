package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/AnisetteError;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "NoUrl", "Timeout", "EmptyResponseBody", "UnableToConvertResponseBodyToMap", "MissingSettingsInfoOrTransportKeyFromResponse", "ADIProvisioningEndFailure", "MissingAccount", "FairPlayError", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AnisetteError extends java.lang.Enum<com.apple.android.music.storeapi.modelprivate.AnisetteError> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.storeapi.modelprivate.AnisetteError[] $VALUES = null;
    public static final com.apple.android.music.storeapi.modelprivate.AnisetteError ADIProvisioningEndFailure = null;
    public static final com.apple.android.music.storeapi.modelprivate.AnisetteError EmptyResponseBody = null;
    public static final com.apple.android.music.storeapi.modelprivate.AnisetteError FairPlayError = null;
    public static final com.apple.android.music.storeapi.modelprivate.AnisetteError MissingAccount = null;
    public static final com.apple.android.music.storeapi.modelprivate.AnisetteError MissingSettingsInfoOrTransportKeyFromResponse = null;
    public static final com.apple.android.music.storeapi.modelprivate.AnisetteError NoUrl = null;
    public static final com.apple.android.music.storeapi.modelprivate.AnisetteError Success = null;
    public static final com.apple.android.music.storeapi.modelprivate.AnisetteError Timeout = null;
    public static final com.apple.android.music.storeapi.modelprivate.AnisetteError UnableToConvertResponseBodyToMap = null;

    private static final /* synthetic */ com.apple.android.music.storeapi.modelprivate.AnisetteError[] $values() {
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = com.apple.android.music.storeapi.modelprivate.AnisetteError.Success
            com.apple.android.music.storeapi.modelprivate.AnisetteError r1 = com.apple.android.music.storeapi.modelprivate.AnisetteError.NoUrl
            com.apple.android.music.storeapi.modelprivate.AnisetteError r2 = com.apple.android.music.storeapi.modelprivate.AnisetteError.Timeout
            com.apple.android.music.storeapi.modelprivate.AnisetteError r3 = com.apple.android.music.storeapi.modelprivate.AnisetteError.EmptyResponseBody
            com.apple.android.music.storeapi.modelprivate.AnisetteError r4 = com.apple.android.music.storeapi.modelprivate.AnisetteError.UnableToConvertResponseBodyToMap
            com.apple.android.music.storeapi.modelprivate.AnisetteError r5 = com.apple.android.music.storeapi.modelprivate.AnisetteError.MissingSettingsInfoOrTransportKeyFromResponse
            com.apple.android.music.storeapi.modelprivate.AnisetteError r6 = com.apple.android.music.storeapi.modelprivate.AnisetteError.ADIProvisioningEndFailure
            com.apple.android.music.storeapi.modelprivate.AnisetteError r7 = com.apple.android.music.storeapi.modelprivate.AnisetteError.MissingAccount
            com.apple.android.music.storeapi.modelprivate.AnisetteError r8 = com.apple.android.music.storeapi.modelprivate.AnisetteError.FairPlayError
            com.apple.android.music.storeapi.modelprivate.AnisetteError[] r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            return r0
    }

    static {
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError
            java.lang.String r1 = "Success"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.Success = r0
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError
            java.lang.String r1 = "NoUrl"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.NoUrl = r0
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError
            java.lang.String r1 = "Timeout"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.Timeout = r0
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError
            java.lang.String r1 = "EmptyResponseBody"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.EmptyResponseBody = r0
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError
            java.lang.String r1 = "UnableToConvertResponseBodyToMap"
            r2 = 4
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.UnableToConvertResponseBodyToMap = r0
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError
            java.lang.String r1 = "MissingSettingsInfoOrTransportKeyFromResponse"
            r2 = 5
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.MissingSettingsInfoOrTransportKeyFromResponse = r0
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError
            java.lang.String r1 = "ADIProvisioningEndFailure"
            r2 = 6
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.ADIProvisioningEndFailure = r0
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError
            java.lang.String r1 = "MissingAccount"
            r2 = 7
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.MissingAccount = r0
            com.apple.android.music.storeapi.modelprivate.AnisetteError r0 = new com.apple.android.music.storeapi.modelprivate.AnisetteError
            java.lang.String r1 = "FairPlayError"
            r2 = 8
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.FairPlayError = r0
            com.apple.android.music.storeapi.modelprivate.AnisetteError[] r0 = $values()
            com.apple.android.music.storeapi.modelprivate.AnisetteError.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.storeapi.modelprivate.AnisetteError.$ENTRIES = r0
            return
    }

    private AnisetteError(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.storeapi.modelprivate.AnisetteError> getEntries() {
            hi.a r0 = com.apple.android.music.storeapi.modelprivate.AnisetteError.$ENTRIES
            return r0
    }

    public static com.apple.android.music.storeapi.modelprivate.AnisetteError valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.storeapi.modelprivate.AnisetteError> r0 = com.apple.android.music.storeapi.modelprivate.AnisetteError.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.storeapi.modelprivate.AnisetteError r1 = (com.apple.android.music.storeapi.modelprivate.AnisetteError) r1
            return r1
    }

    public static com.apple.android.music.storeapi.modelprivate.AnisetteError[] values() {
            com.apple.android.music.storeapi.modelprivate.AnisetteError[] r0 = com.apple.android.music.storeapi.modelprivate.AnisetteError.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.storeapi.modelprivate.AnisetteError[] r0 = (com.apple.android.music.storeapi.modelprivate.AnisetteError[]) r0
            return r0
    }
}
