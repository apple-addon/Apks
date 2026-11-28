package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum EnumC3347a extends java.lang.Enum<com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a[] $VALUES = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a ADD = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a DOWNLOAD = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a DOWNLOADED = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a DOWNLOADING = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a LOADING = null;

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.a
            java.lang.String r1 = "ADD"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD = r0
            com.apple.android.music.collection.mediaapi.viewmodel.a r1 = new com.apple.android.music.collection.mediaapi.viewmodel.a
            java.lang.String r2 = "DOWNLOAD"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOAD = r1
            com.apple.android.music.collection.mediaapi.viewmodel.a r2 = new com.apple.android.music.collection.mediaapi.viewmodel.a
            java.lang.String r3 = "DOWNLOADED"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADED = r2
            com.apple.android.music.collection.mediaapi.viewmodel.a r3 = new com.apple.android.music.collection.mediaapi.viewmodel.a
            java.lang.String r4 = "DOWNLOADING"
            r5 = 3
            r3.<init>(r4, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADING = r3
            com.apple.android.music.collection.mediaapi.viewmodel.a r4 = new com.apple.android.music.collection.mediaapi.viewmodel.a
            java.lang.String r5 = "LOADING"
            r6 = 4
            r4.<init>(r5, r6)
            com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.LOADING = r4
            com.apple.android.music.collection.mediaapi.viewmodel.a[] r0 = new com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a[]{r0, r1, r2, r3, r4}
            com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.$ENTRIES = r0
            return
    }

    public EnumC3347a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.a> r0 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.collection.mediaapi.viewmodel.a r1 = (com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a) r1
            return r1
    }

    public static com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a[] values() {
            com.apple.android.music.collection.mediaapi.viewmodel.a[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.collection.mediaapi.viewmodel.a[] r0 = (com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a[]) r0
            return r0
    }
}
