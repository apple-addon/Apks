package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum y extends java.lang.Enum<com.apple.android.music.navigation.deeplink.y> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.navigation.deeplink.y[] $VALUES = null;
    public static final com.apple.android.music.navigation.deeplink.y APP = null;
    public static final com.apple.android.music.navigation.deeplink.y APP_ACTIVITY_LEVEL = null;
    public static final com.apple.android.music.navigation.deeplink.y BROWSER = null;
    public static final com.apple.android.music.navigation.deeplink.y COMMERCE = null;
    public static final com.apple.android.music.navigation.deeplink.y NONE = null;

    static {
            com.apple.android.music.navigation.deeplink.y r0 = new com.apple.android.music.navigation.deeplink.y
            java.lang.String r1 = "APP"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.navigation.deeplink.y.APP = r0
            com.apple.android.music.navigation.deeplink.y r1 = new com.apple.android.music.navigation.deeplink.y
            java.lang.String r2 = "APP_ACTIVITY_LEVEL"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.navigation.deeplink.y.APP_ACTIVITY_LEVEL = r1
            com.apple.android.music.navigation.deeplink.y r2 = new com.apple.android.music.navigation.deeplink.y
            java.lang.String r3 = "COMMERCE"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.navigation.deeplink.y.COMMERCE = r2
            com.apple.android.music.navigation.deeplink.y r3 = new com.apple.android.music.navigation.deeplink.y
            java.lang.String r4 = "BROWSER"
            r5 = 3
            r3.<init>(r4, r5)
            com.apple.android.music.navigation.deeplink.y.BROWSER = r3
            com.apple.android.music.navigation.deeplink.y r4 = new com.apple.android.music.navigation.deeplink.y
            java.lang.String r5 = "NONE"
            r6 = 4
            r4.<init>(r5, r6)
            com.apple.android.music.navigation.deeplink.y.NONE = r4
            com.apple.android.music.navigation.deeplink.y[] r0 = new com.apple.android.music.navigation.deeplink.y[]{r0, r1, r2, r3, r4}
            com.apple.android.music.navigation.deeplink.y.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.navigation.deeplink.y.$ENTRIES = r0
            return
    }

    public y() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.navigation.deeplink.y valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.navigation.deeplink.y> r0 = com.apple.android.music.navigation.deeplink.y.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.navigation.deeplink.y r1 = (com.apple.android.music.navigation.deeplink.y) r1
            return r1
    }

    public static com.apple.android.music.navigation.deeplink.y[] values() {
            com.apple.android.music.navigation.deeplink.y[] r0 = com.apple.android.music.navigation.deeplink.y.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.navigation.deeplink.y[] r0 = (com.apple.android.music.navigation.deeplink.y[]) r0
            return r0
    }
}
