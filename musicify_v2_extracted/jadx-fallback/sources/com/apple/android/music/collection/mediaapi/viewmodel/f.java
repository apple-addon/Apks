package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum f extends java.lang.Enum<com.apple.android.music.collection.mediaapi.viewmodel.f> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.f[] $VALUES = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.f APPROVE_COLLAB_REQUEST = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.f INVITATION_UPSELL = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.f JOIN_UPSELL_CLOSEINVITATION = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.f JOIN_UPSELL_OPENINVITATION = null;

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.f r0 = new com.apple.android.music.collection.mediaapi.viewmodel.f
            java.lang.String r1 = "INVITATION_UPSELL"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.f.INVITATION_UPSELL = r0
            com.apple.android.music.collection.mediaapi.viewmodel.f r1 = new com.apple.android.music.collection.mediaapi.viewmodel.f
            java.lang.String r2 = "JOIN_UPSELL_OPENINVITATION"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_OPENINVITATION = r1
            com.apple.android.music.collection.mediaapi.viewmodel.f r2 = new com.apple.android.music.collection.mediaapi.viewmodel.f
            java.lang.String r3 = "JOIN_UPSELL_CLOSEINVITATION"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_CLOSEINVITATION = r2
            com.apple.android.music.collection.mediaapi.viewmodel.f r3 = new com.apple.android.music.collection.mediaapi.viewmodel.f
            java.lang.String r4 = "APPROVE_COLLAB_REQUEST"
            r5 = 3
            r3.<init>(r4, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.f.APPROVE_COLLAB_REQUEST = r3
            com.apple.android.music.collection.mediaapi.viewmodel.f[] r0 = new com.apple.android.music.collection.mediaapi.viewmodel.f[]{r0, r1, r2, r3}
            com.apple.android.music.collection.mediaapi.viewmodel.f.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.f.$ENTRIES = r0
            return
    }

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.collection.mediaapi.viewmodel.f valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.f> r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.collection.mediaapi.viewmodel.f r1 = (com.apple.android.music.collection.mediaapi.viewmodel.f) r1
            return r1
    }

    public static com.apple.android.music.collection.mediaapi.viewmodel.f[] values() {
            com.apple.android.music.collection.mediaapi.viewmodel.f[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.collection.mediaapi.viewmodel.f[] r0 = (com.apple.android.music.collection.mediaapi.viewmodel.f[]) r0
            return r0
    }
}
