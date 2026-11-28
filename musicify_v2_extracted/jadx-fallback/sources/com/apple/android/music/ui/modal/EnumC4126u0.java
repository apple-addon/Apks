package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC4126u0 extends java.lang.Enum<com.apple.android.music.ui.modal.EnumC4126u0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.ui.modal.EnumC4126u0[] $VALUES = null;
    public static final com.apple.android.music.ui.modal.EnumC4126u0 COLLAPSED = null;
    public static final com.apple.android.music.ui.modal.EnumC4126u0 EXPANDED = null;
    public static final com.apple.android.music.ui.modal.EnumC4126u0 HALF_EXPANDED = null;

    static {
            com.apple.android.music.ui.modal.u0 r0 = new com.apple.android.music.ui.modal.u0
            java.lang.String r1 = "COLLAPSED"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED = r0
            com.apple.android.music.ui.modal.u0 r1 = new com.apple.android.music.ui.modal.u0
            java.lang.String r2 = "HALF_EXPANDED"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.ui.modal.EnumC4126u0.HALF_EXPANDED = r1
            com.apple.android.music.ui.modal.u0 r2 = new com.apple.android.music.ui.modal.u0
            java.lang.String r3 = "EXPANDED"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.ui.modal.EnumC4126u0.EXPANDED = r2
            com.apple.android.music.ui.modal.u0[] r0 = new com.apple.android.music.ui.modal.EnumC4126u0[]{r0, r1, r2}
            com.apple.android.music.ui.modal.EnumC4126u0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.ui.modal.EnumC4126u0.$ENTRIES = r0
            return
    }

    public EnumC4126u0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.ui.modal.EnumC4126u0 valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.ui.modal.u0> r0 = com.apple.android.music.ui.modal.EnumC4126u0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.ui.modal.u0 r1 = (com.apple.android.music.ui.modal.EnumC4126u0) r1
            return r1
    }

    public static com.apple.android.music.ui.modal.EnumC4126u0[] values() {
            com.apple.android.music.ui.modal.u0[] r0 = com.apple.android.music.ui.modal.EnumC4126u0.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.ui.modal.u0[] r0 = (com.apple.android.music.ui.modal.EnumC4126u0[]) r0
            return r0
    }
}
