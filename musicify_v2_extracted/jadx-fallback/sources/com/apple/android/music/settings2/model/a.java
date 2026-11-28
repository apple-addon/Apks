package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum a extends java.lang.Enum<com.apple.android.music.settings2.model.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.settings2.model.a[] $VALUES = null;
    public static final com.apple.android.music.settings2.model.a CELLULAR = null;
    public static final com.apple.android.music.settings2.model.a.C0600a Companion = null;
    public static final com.apple.android.music.settings2.model.a DOWNLOAD = null;
    public static final java.lang.String KEY_AUDIO_TYPE = "audio_type";
    public static final com.apple.android.music.settings2.model.a WIFI = null;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0600a {
    }

    static {
            com.apple.android.music.settings2.model.a r0 = new com.apple.android.music.settings2.model.a
            java.lang.String r1 = "CELLULAR"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.settings2.model.a.CELLULAR = r0
            com.apple.android.music.settings2.model.a r1 = new com.apple.android.music.settings2.model.a
            java.lang.String r2 = "WIFI"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.settings2.model.a.WIFI = r1
            com.apple.android.music.settings2.model.a r2 = new com.apple.android.music.settings2.model.a
            java.lang.String r3 = "DOWNLOAD"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.settings2.model.a.DOWNLOAD = r2
            com.apple.android.music.settings2.model.a[] r0 = new com.apple.android.music.settings2.model.a[]{r0, r1, r2}
            com.apple.android.music.settings2.model.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.settings2.model.a.$ENTRIES = r0
            com.apple.android.music.settings2.model.a$a r0 = new com.apple.android.music.settings2.model.a$a
            r0.<init>()
            com.apple.android.music.settings2.model.a.Companion = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p169hi.a<com.apple.android.music.settings2.model.a> a() {
            hi.a r0 = com.apple.android.music.settings2.model.a.$ENTRIES
            return r0
    }

    public static com.apple.android.music.settings2.model.a valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.settings2.model.a> r0 = com.apple.android.music.settings2.model.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.settings2.model.a r1 = (com.apple.android.music.settings2.model.a) r1
            return r1
    }

    public static com.apple.android.music.settings2.model.a[] values() {
            com.apple.android.music.settings2.model.a[] r0 = com.apple.android.music.settings2.model.a.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.settings2.model.a[] r0 = (com.apple.android.music.settings2.model.a[]) r0
            return r0
    }
}
