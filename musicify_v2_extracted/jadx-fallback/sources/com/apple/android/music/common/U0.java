package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum U0 extends java.lang.Enum<com.apple.android.music.common.U0> {
    private static final /* synthetic */ com.apple.android.music.common.U0[] $VALUES = null;
    public static final com.apple.android.music.common.U0 CACHED = null;
    public static final com.apple.android.music.common.U0 CONFIRMATION_REQUIRED = null;
    public static final com.apple.android.music.common.U0 FAIL = null;
    public static final com.apple.android.music.common.U0 FAIL_RETRY_SUGGESTED = null;
    public static final com.apple.android.music.common.U0 LOADING = null;
    public static final com.apple.android.music.common.U0 NETWORK_FAIL = null;
    public static final com.apple.android.music.common.U0 NONE = null;
    public static final com.apple.android.music.common.U0 SUCCESS = null;

    static {
            com.apple.android.music.common.U0 r0 = new com.apple.android.music.common.U0
            java.lang.String r1 = "NONE"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.common.U0.NONE = r0
            com.apple.android.music.common.U0 r1 = new com.apple.android.music.common.U0
            java.lang.String r2 = "LOADING"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.common.U0.LOADING = r1
            com.apple.android.music.common.U0 r2 = new com.apple.android.music.common.U0
            java.lang.String r3 = "CACHED"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.common.U0.CACHED = r2
            com.apple.android.music.common.U0 r3 = new com.apple.android.music.common.U0
            java.lang.String r4 = "SUCCESS"
            r5 = 3
            r3.<init>(r4, r5)
            com.apple.android.music.common.U0.SUCCESS = r3
            com.apple.android.music.common.U0 r4 = new com.apple.android.music.common.U0
            java.lang.String r5 = "FAIL"
            r6 = 4
            r4.<init>(r5, r6)
            com.apple.android.music.common.U0.FAIL = r4
            com.apple.android.music.common.U0 r5 = new com.apple.android.music.common.U0
            java.lang.String r6 = "NETWORK_FAIL"
            r7 = 5
            r5.<init>(r6, r7)
            com.apple.android.music.common.U0.NETWORK_FAIL = r5
            com.apple.android.music.common.U0 r6 = new com.apple.android.music.common.U0
            java.lang.String r7 = "FAIL_RETRY_SUGGESTED"
            r8 = 6
            r6.<init>(r7, r8)
            com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED = r6
            com.apple.android.music.common.U0 r7 = new com.apple.android.music.common.U0
            java.lang.String r8 = "CONFIRMATION_REQUIRED"
            r9 = 7
            r7.<init>(r8, r9)
            com.apple.android.music.common.U0.CONFIRMATION_REQUIRED = r7
            com.apple.android.music.common.U0[] r0 = new com.apple.android.music.common.U0[]{r0, r1, r2, r3, r4, r5, r6, r7}
            com.apple.android.music.common.U0.$VALUES = r0
            return
    }

    public U0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.common.U0 valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.common.U0> r0 = com.apple.android.music.common.U0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.common.U0 r1 = (com.apple.android.music.common.U0) r1
            return r1
    }

    public static com.apple.android.music.common.U0[] values() {
            com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.common.U0[] r0 = (com.apple.android.music.common.U0[]) r0
            return r0
    }
}
