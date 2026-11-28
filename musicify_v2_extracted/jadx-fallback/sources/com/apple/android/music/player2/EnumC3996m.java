package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum EnumC3996m extends java.lang.Enum<com.apple.android.music.player2.EnumC3996m> implements com.apple.android.music.player2.l0 {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.player2.EnumC3996m[] $VALUES = null;
    public static final com.apple.android.music.player2.EnumC3996m LANGUAGES = null;
    public static final com.apple.android.music.player2.EnumC3996m OVERFLOW = null;
    public static final com.apple.android.music.player2.EnumC3996m SUBTITLES = null;
    private final int icon;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f47437id;
    private final int title;

    static {
            com.apple.android.music.player2.m r0 = new com.apple.android.music.player2.m
            r2 = 0
            r3 = 2131364034(0x7f0a08c2, float:1.8347894E38)
            java.lang.String r1 = "OVERFLOW"
            r4 = 2132020175(0x7f140bcf, float:1.9678706E38)
            r5 = 2131232333(0x7f08064d, float:1.8080772E38)
            r0.<init>(r1, r2, r3, r4, r5)
            com.apple.android.music.player2.EnumC3996m.OVERFLOW = r0
            com.apple.android.music.player2.m r1 = new com.apple.android.music.player2.m
            r3 = 1
            r4 = 2131364032(0x7f0a08c0, float:1.834789E38)
            java.lang.String r2 = "LANGUAGES"
            r5 = 2132020174(0x7f140bce, float:1.9678704E38)
            r6 = 2131232336(0x7f080650, float:1.8080778E38)
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.android.music.player2.EnumC3996m.LANGUAGES = r1
            com.apple.android.music.player2.m r2 = new com.apple.android.music.player2.m
            r4 = 2
            r5 = 2131364041(0x7f0a08c9, float:1.8347908E38)
            java.lang.String r3 = "SUBTITLES"
            r6 = 2132020185(0x7f140bd9, float:1.9678726E38)
            r7 = 2131232341(0x7f080655, float:1.8080789E38)
            r2.<init>(r3, r4, r5, r6, r7)
            com.apple.android.music.player2.EnumC3996m.SUBTITLES = r2
            com.apple.android.music.player2.m[] r0 = new com.apple.android.music.player2.EnumC3996m[]{r0, r1, r2}
            com.apple.android.music.player2.EnumC3996m.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.player2.EnumC3996m.$ENTRIES = r0
            return
    }

    public EnumC3996m(java.lang.String r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f47437id = r3
            r0.title = r4
            r0.icon = r5
            return
    }

    public static p169hi.a<com.apple.android.music.player2.EnumC3996m> a() {
            hi.a r0 = com.apple.android.music.player2.EnumC3996m.$ENTRIES
            return r0
    }

    public static com.apple.android.music.player2.EnumC3996m valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.player2.m> r0 = com.apple.android.music.player2.EnumC3996m.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.player2.m r1 = (com.apple.android.music.player2.EnumC3996m) r1
            return r1
    }

    public static com.apple.android.music.player2.EnumC3996m[] values() {
            com.apple.android.music.player2.m[] r0 = com.apple.android.music.player2.EnumC3996m.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.player2.m[] r0 = (com.apple.android.music.player2.EnumC3996m[]) r0
            return r0
    }

    public final int e() {
            r0 = this;
            int r0 = r0.icon
            return r0
    }

    @Override // com.apple.android.music.player2.l0
    public final int getId() {
            r0 = this;
            int r0 = r0.f47437id
            return r0
    }

    @Override // com.apple.android.music.player2.l0
    public final int getTitle() {
            r0 = this;
            int r0 = r0.title
            return r0
    }
}
