package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum EnumC3999p extends java.lang.Enum<com.apple.android.music.player2.EnumC3999p> implements com.apple.android.music.player2.l0 {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.player2.EnumC3999p[] $VALUES = null;
    public static final com.apple.android.music.player2.EnumC3999p.a Companion = null;
    public static final com.apple.android.music.player2.EnumC3999p LANGUAGE = null;
    public static final com.apple.android.music.player2.EnumC3999p OFF = null;
    public static final com.apple.android.music.player2.EnumC3999p ON = null;
    public static final com.apple.android.music.player2.EnumC3999p STYLE = null;
    private static final java.lang.String TAG = null;
    private final boolean hasBottomDivider;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f47448id;
    private final boolean isMenu;
    private final int title;

    /* JADX INFO: renamed from: com.apple.android.music.player2.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.player2.p r0 = new com.apple.android.music.player2.p
            r3 = 2131364039(0x7f0a08c7, float:1.8347904E38)
            r4 = 2132019112(0x7f1407a8, float:1.967655E38)
            java.lang.String r1 = "ON"
            r2 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.player2.EnumC3999p.ON = r0
            com.apple.android.music.player2.p r1 = new com.apple.android.music.player2.p
            r4 = 2131364038(0x7f0a08c6, float:1.8347902E38)
            r5 = 2132019104(0x7f1407a0, float:1.9676533E38)
            java.lang.String r2 = "OFF"
            r3 = 1
            r6 = 1
            r7 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.player2.EnumC3999p.OFF = r1
            com.apple.android.music.player2.p r2 = new com.apple.android.music.player2.p
            r5 = 2131364040(0x7f0a08c8, float:1.8347906E38)
            r6 = 2132020176(0x7f140bd0, float:1.9678708E38)
            java.lang.String r3 = "LANGUAGE"
            r4 = 2
            r8 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.player2.EnumC3999p.LANGUAGE = r2
            com.apple.android.music.player2.p r3 = new com.apple.android.music.player2.p
            r6 = 2131364042(0x7f0a08ca, float:1.834791E38)
            r7 = 2132020180(0x7f140bd4, float:1.9678716E38)
            java.lang.String r4 = "STYLE"
            r5 = 3
            r8 = 0
            r9 = 1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.apple.android.music.player2.EnumC3999p.STYLE = r3
            com.apple.android.music.player2.p[] r0 = new com.apple.android.music.player2.EnumC3999p[]{r0, r1, r2, r3}
            com.apple.android.music.player2.EnumC3999p.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.player2.EnumC3999p.$ENTRIES = r0
            com.apple.android.music.player2.p$a r0 = new com.apple.android.music.player2.p$a
            r0.<init>()
            com.apple.android.music.player2.EnumC3999p.Companion = r0
            java.lang.Class<com.apple.android.music.player2.p> r0 = com.apple.android.music.player2.EnumC3999p.class
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.player2.EnumC3999p.TAG = r0
            return
    }

    public EnumC3999p(java.lang.String r1, int r2, int r3, int r4, boolean r5, boolean r6) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f47448id = r3
            r0.title = r4
            r0.hasBottomDivider = r5
            r0.isMenu = r6
            return
    }

    public static com.apple.android.music.player2.EnumC3999p valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.player2.p> r0 = com.apple.android.music.player2.EnumC3999p.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.player2.p r1 = (com.apple.android.music.player2.EnumC3999p) r1
            return r1
    }

    public static com.apple.android.music.player2.EnumC3999p[] values() {
            com.apple.android.music.player2.p[] r0 = com.apple.android.music.player2.EnumC3999p.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.player2.p[] r0 = (com.apple.android.music.player2.EnumC3999p[]) r0
            return r0
    }

    public final boolean a() {
            r0 = this;
            boolean r0 = r0.hasBottomDivider
            return r0
    }

    public final boolean e() {
            r0 = this;
            boolean r0 = r0.isMenu
            return r0
    }

    @Override // com.apple.android.music.player2.l0
    public final int getId() {
            r0 = this;
            int r0 = r0.f47448id
            return r0
    }

    @Override // com.apple.android.music.player2.l0
    public final int getTitle() {
            r0 = this;
            int r0 = r0.title
            return r0
    }
}
