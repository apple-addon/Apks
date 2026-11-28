package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC4182x extends java.lang.Enum<com.apple.android.music.utils.EnumC4182x> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.utils.EnumC4182x[] $VALUES = null;
    public static final com.apple.android.music.utils.EnumC4182x CIP_CHECK_IN_PROGRESS = null;
    public static final com.apple.android.music.utils.EnumC4182x CIP_ELIGIBLE = null;
    public static final com.apple.android.music.utils.EnumC4182x HAS_CIP_LINKED_INDICATOR = null;
    public static final com.apple.android.music.utils.EnumC4182x NOT_CIP_ELIGIBLE = null;

    static {
            com.apple.android.music.utils.x r0 = new com.apple.android.music.utils.x
            java.lang.String r1 = "CIP_ELIGIBLE"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.utils.EnumC4182x.CIP_ELIGIBLE = r0
            com.apple.android.music.utils.x r1 = new com.apple.android.music.utils.x
            java.lang.String r2 = "NOT_CIP_ELIGIBLE"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.utils.EnumC4182x.NOT_CIP_ELIGIBLE = r1
            com.apple.android.music.utils.x r2 = new com.apple.android.music.utils.x
            java.lang.String r3 = "CIP_CHECK_IN_PROGRESS"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.utils.EnumC4182x.CIP_CHECK_IN_PROGRESS = r2
            com.apple.android.music.utils.x r3 = new com.apple.android.music.utils.x
            java.lang.String r4 = "HAS_CIP_LINKED_INDICATOR"
            r5 = 3
            r3.<init>(r4, r5)
            com.apple.android.music.utils.EnumC4182x.HAS_CIP_LINKED_INDICATOR = r3
            com.apple.android.music.utils.x[] r0 = new com.apple.android.music.utils.EnumC4182x[]{r0, r1, r2, r3}
            com.apple.android.music.utils.EnumC4182x.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.utils.EnumC4182x.$ENTRIES = r0
            return
    }

    public EnumC4182x() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.utils.EnumC4182x valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.utils.x> r0 = com.apple.android.music.utils.EnumC4182x.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.utils.x r1 = (com.apple.android.music.utils.EnumC4182x) r1
            return r1
    }

    public static com.apple.android.music.utils.EnumC4182x[] values() {
            com.apple.android.music.utils.x[] r0 = com.apple.android.music.utils.EnumC4182x.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.utils.x[] r0 = (com.apple.android.music.utils.EnumC4182x[]) r0
            return r0
    }
}
