package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/data/subscription/SubscriptionTypes;", "", "typeString", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTypeString", "()Ljava/lang/String;", "APPLECARE", "BUNDLE", "APPLEONE", "APPLEMUSIC", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum SubscriptionTypes extends java.lang.Enum<com.apple.android.music.data.subscription.SubscriptionTypes> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.data.subscription.SubscriptionTypes[] $VALUES = null;
    public static final com.apple.android.music.data.subscription.SubscriptionTypes APPLECARE = null;
    public static final com.apple.android.music.data.subscription.SubscriptionTypes APPLEMUSIC = null;
    public static final com.apple.android.music.data.subscription.SubscriptionTypes APPLEONE = null;
    public static final com.apple.android.music.data.subscription.SubscriptionTypes BUNDLE = null;
    private final java.lang.String typeString;

    private static final /* synthetic */ com.apple.android.music.data.subscription.SubscriptionTypes[] $values() {
            com.apple.android.music.data.subscription.SubscriptionTypes r0 = com.apple.android.music.data.subscription.SubscriptionTypes.APPLECARE
            com.apple.android.music.data.subscription.SubscriptionTypes r1 = com.apple.android.music.data.subscription.SubscriptionTypes.BUNDLE
            com.apple.android.music.data.subscription.SubscriptionTypes r2 = com.apple.android.music.data.subscription.SubscriptionTypes.APPLEONE
            com.apple.android.music.data.subscription.SubscriptionTypes r3 = com.apple.android.music.data.subscription.SubscriptionTypes.APPLEMUSIC
            com.apple.android.music.data.subscription.SubscriptionTypes[] r0 = new com.apple.android.music.data.subscription.SubscriptionTypes[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.android.music.data.subscription.SubscriptionTypes r0 = new com.apple.android.music.data.subscription.SubscriptionTypes
            java.lang.String r1 = "AppleCare"
            java.lang.String r2 = "APPLECARE"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.data.subscription.SubscriptionTypes.APPLECARE = r0
            com.apple.android.music.data.subscription.SubscriptionTypes r0 = new com.apple.android.music.data.subscription.SubscriptionTypes
            java.lang.String r1 = "Bundle"
            java.lang.String r2 = "BUNDLE"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.android.music.data.subscription.SubscriptionTypes.BUNDLE = r0
            com.apple.android.music.data.subscription.SubscriptionTypes r0 = new com.apple.android.music.data.subscription.SubscriptionTypes
            java.lang.String r1 = "AppleOne"
            java.lang.String r2 = "APPLEONE"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.android.music.data.subscription.SubscriptionTypes.APPLEONE = r0
            com.apple.android.music.data.subscription.SubscriptionTypes r0 = new com.apple.android.music.data.subscription.SubscriptionTypes
            java.lang.String r1 = "AppleMusic"
            java.lang.String r2 = "APPLEMUSIC"
            r3 = 3
            r0.<init>(r2, r3, r1)
            com.apple.android.music.data.subscription.SubscriptionTypes.APPLEMUSIC = r0
            com.apple.android.music.data.subscription.SubscriptionTypes[] r0 = $values()
            com.apple.android.music.data.subscription.SubscriptionTypes.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.data.subscription.SubscriptionTypes.$ENTRIES = r0
            return
    }

    private SubscriptionTypes(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.typeString = r3
            return
    }

    public static p169hi.a<com.apple.android.music.data.subscription.SubscriptionTypes> getEntries() {
            hi.a r0 = com.apple.android.music.data.subscription.SubscriptionTypes.$ENTRIES
            return r0
    }

    public static com.apple.android.music.data.subscription.SubscriptionTypes valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.data.subscription.SubscriptionTypes> r0 = com.apple.android.music.data.subscription.SubscriptionTypes.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.data.subscription.SubscriptionTypes r1 = (com.apple.android.music.data.subscription.SubscriptionTypes) r1
            return r1
    }

    public static com.apple.android.music.data.subscription.SubscriptionTypes[] values() {
            com.apple.android.music.data.subscription.SubscriptionTypes[] r0 = com.apple.android.music.data.subscription.SubscriptionTypes.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.data.subscription.SubscriptionTypes[] r0 = (com.apple.android.music.data.subscription.SubscriptionTypes[]) r0
            return r0
    }

    public final java.lang.String getTypeString() {
            r0 = this;
            java.lang.String r0 = r0.typeString
            return r0
    }
}
