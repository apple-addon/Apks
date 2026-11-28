package com.apple.android.music.download;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum g extends java.lang.Enum<com.apple.android.music.download.g> {
    private static final /* synthetic */ com.apple.android.music.download.g[] $VALUES = null;
    public static final com.apple.android.music.download.g APPSPACE = null;
    public static final com.apple.android.music.download.g SDCARD = null;

    static {
            com.apple.android.music.download.g r0 = new com.apple.android.music.download.g
            java.lang.String r1 = "APPSPACE"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.download.g.APPSPACE = r0
            com.apple.android.music.download.g r1 = new com.apple.android.music.download.g
            java.lang.String r2 = "SDCARD"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.download.g.SDCARD = r1
            com.apple.android.music.download.g[] r0 = new com.apple.android.music.download.g[]{r0, r1}
            com.apple.android.music.download.g.$VALUES = r0
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.download.g valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.download.g> r0 = com.apple.android.music.download.g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.download.g r1 = (com.apple.android.music.download.g) r1
            return r1
    }

    public static com.apple.android.music.download.g[] values() {
            com.apple.android.music.download.g[] r0 = com.apple.android.music.download.g.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.download.g[] r0 = (com.apple.android.music.download.g[]) r0
            return r0
    }
}
