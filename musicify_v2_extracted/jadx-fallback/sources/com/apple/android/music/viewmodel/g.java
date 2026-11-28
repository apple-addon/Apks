package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum g extends java.lang.Enum<com.apple.android.music.viewmodel.g> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.viewmodel.g[] $VALUES = null;
    public static final com.apple.android.music.viewmodel.g LIBRARY_EDIT_CATEGORIES = null;
    public static final com.apple.android.music.viewmodel.g LIBRARY_EDIT_PINS = null;
    public static final com.apple.android.music.viewmodel.g LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM = null;
    public static final com.apple.android.music.viewmodel.g LIBRARY_PINS_FORCE_NEW_QUERY = null;

    static {
            com.apple.android.music.viewmodel.g r0 = new com.apple.android.music.viewmodel.g
            java.lang.String r1 = "LIBRARY_EDIT_PINS"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.viewmodel.g.LIBRARY_EDIT_PINS = r0
            com.apple.android.music.viewmodel.g r1 = new com.apple.android.music.viewmodel.g
            java.lang.String r2 = "LIBRARY_EDIT_CATEGORIES"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.viewmodel.g.LIBRARY_EDIT_CATEGORIES = r1
            com.apple.android.music.viewmodel.g r2 = new com.apple.android.music.viewmodel.g
            java.lang.String r3 = "LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.viewmodel.g.LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM = r2
            com.apple.android.music.viewmodel.g r3 = new com.apple.android.music.viewmodel.g
            java.lang.String r4 = "LIBRARY_PINS_FORCE_NEW_QUERY"
            r5 = 3
            r3.<init>(r4, r5)
            com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY = r3
            com.apple.android.music.viewmodel.g[] r0 = new com.apple.android.music.viewmodel.g[]{r0, r1, r2, r3}
            com.apple.android.music.viewmodel.g.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.viewmodel.g.$ENTRIES = r0
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.viewmodel.g valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.viewmodel.g> r0 = com.apple.android.music.viewmodel.g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.viewmodel.g r1 = (com.apple.android.music.viewmodel.g) r1
            return r1
    }

    public static com.apple.android.music.viewmodel.g[] values() {
            com.apple.android.music.viewmodel.g[] r0 = com.apple.android.music.viewmodel.g.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.viewmodel.g[] r0 = (com.apple.android.music.viewmodel.g[]) r0
            return r0
    }
}
