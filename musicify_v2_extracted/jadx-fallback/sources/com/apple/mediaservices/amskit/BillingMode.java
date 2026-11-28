package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/BillingMode;", "", "<init>", "(Ljava/lang/String;I)V", "PlayStore", "Apple", "None", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum BillingMode extends java.lang.Enum<com.apple.mediaservices.amskit.BillingMode> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amskit.BillingMode[] $VALUES = null;
    public static final com.apple.mediaservices.amskit.BillingMode Apple = null;
    public static final com.apple.mediaservices.amskit.BillingMode None = null;
    public static final com.apple.mediaservices.amskit.BillingMode PlayStore = null;

    private static final /* synthetic */ com.apple.mediaservices.amskit.BillingMode[] $values() {
            com.apple.mediaservices.amskit.BillingMode r0 = com.apple.mediaservices.amskit.BillingMode.PlayStore
            com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.Apple
            com.apple.mediaservices.amskit.BillingMode r2 = com.apple.mediaservices.amskit.BillingMode.None
            com.apple.mediaservices.amskit.BillingMode[] r0 = new com.apple.mediaservices.amskit.BillingMode[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.mediaservices.amskit.BillingMode r0 = new com.apple.mediaservices.amskit.BillingMode
            java.lang.String r1 = "PlayStore"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.mediaservices.amskit.BillingMode.PlayStore = r0
            com.apple.mediaservices.amskit.BillingMode r0 = new com.apple.mediaservices.amskit.BillingMode
            java.lang.String r1 = "Apple"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.mediaservices.amskit.BillingMode.Apple = r0
            com.apple.mediaservices.amskit.BillingMode r0 = new com.apple.mediaservices.amskit.BillingMode
            java.lang.String r1 = "None"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.mediaservices.amskit.BillingMode.None = r0
            com.apple.mediaservices.amskit.BillingMode[] r0 = $values()
            com.apple.mediaservices.amskit.BillingMode.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amskit.BillingMode.$ENTRIES = r0
            return
    }

    private BillingMode(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.mediaservices.amskit.BillingMode> getEntries() {
            hi.a r0 = com.apple.mediaservices.amskit.BillingMode.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amskit.BillingMode valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amskit.BillingMode> r0 = com.apple.mediaservices.amskit.BillingMode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amskit.BillingMode r1 = (com.apple.mediaservices.amskit.BillingMode) r1
            return r1
    }

    public static com.apple.mediaservices.amskit.BillingMode[] values() {
            com.apple.mediaservices.amskit.BillingMode[] r0 = com.apple.mediaservices.amskit.BillingMode.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amskit.BillingMode[] r0 = (com.apple.mediaservices.amskit.BillingMode[]) r0
            return r0
    }
}
