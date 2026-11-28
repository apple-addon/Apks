package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum EnumC3570z extends java.lang.Enum<com.apple.android.music.common.EnumC3570z> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.common.EnumC3570z[] $VALUES = null;
    public static final com.apple.android.music.common.EnumC3570z.a Companion = null;
    public static final com.apple.android.music.common.EnumC3570z HOME = null;
    public static final com.apple.android.music.common.EnumC3570z LIBRARY = null;
    public static final com.apple.android.music.common.EnumC3570z NEW = null;
    public static final com.apple.android.music.common.EnumC3570z RADIO = null;
    public static final com.apple.android.music.common.EnumC3570z SEARCH = null;
    private final int icon;
    private final int navId;
    private final java.lang.String serverId;
    private final int tabNameRes;

    /* JADX INFO: renamed from: com.apple.android.music.common.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static com.apple.android.music.common.EnumC3570z a(java.lang.Integer r4) {
                hi.a r0 = com.apple.android.music.common.EnumC3570z.a()
                java.util.Iterator r0 = r0.iterator()
            L8:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L20
                java.lang.Object r1 = r0.next()
                r2 = r1
                com.apple.android.music.common.z r2 = (com.apple.android.music.common.EnumC3570z) r2
                int r2 = r2.n()
                int r3 = r4.intValue()
                if (r2 != r3) goto L8
                goto L21
            L20:
                r1 = 0
            L21:
                com.apple.android.music.common.z r1 = (com.apple.android.music.common.EnumC3570z) r1
                return r1
        }
    }

    static {
            com.apple.android.music.common.z r0 = new com.apple.android.music.common.z
            java.lang.String r5 = "my_music"
            r3 = 2132019502(0x7f14092e, float:1.967734E38)
            java.lang.String r1 = "LIBRARY"
            r2 = 0
            r4 = 2131364611(0x7f0a0b03, float:1.8349064E38)
            r6 = 2131232325(0x7f080645, float:1.8080756E38)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.common.EnumC3570z.LIBRARY = r0
            com.apple.android.music.common.z r1 = new com.apple.android.music.common.z
            java.lang.String r6 = "browse"
            r4 = 2132019078(0x7f140786, float:1.967648E38)
            java.lang.String r2 = "NEW"
            r3 = 1
            r5 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r7 = 2131232324(0x7f080644, float:1.8080754E38)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.common.EnumC3570z.NEW = r1
            com.apple.android.music.common.z r2 = new com.apple.android.music.common.z
            java.lang.String r7 = "for_you"
            r5 = 2132018727(0x7f140627, float:1.9675769E38)
            java.lang.String r3 = "HOME"
            r4 = 2
            r6 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r8 = 2131232851(0x7f080853, float:1.8081823E38)
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.common.EnumC3570z.HOME = r2
            com.apple.android.music.common.z r3 = new com.apple.android.music.common.z
            java.lang.String r8 = "radio"
            r6 = 2132019277(0x7f14084d, float:1.9676884E38)
            java.lang.String r4 = "RADIO"
            r5 = 3
            r7 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            r9 = 2131232327(0x7f080647, float:1.808076E38)
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.apple.android.music.common.EnumC3570z.RADIO = r3
            com.apple.android.music.common.z r4 = new com.apple.android.music.common.z
            java.lang.String r9 = "search"
            r7 = 2132019406(0x7f1408ce, float:1.9677146E38)
            java.lang.String r5 = "SEARCH"
            r6 = 4
            r8 = 2131364614(0x7f0a0b06, float:1.834907E38)
            r10 = 2131232328(0x7f080648, float:1.8080762E38)
            r4.<init>(r5, r6, r7, r8, r9, r10)
            com.apple.android.music.common.EnumC3570z.SEARCH = r4
            com.apple.android.music.common.z[] r0 = new com.apple.android.music.common.EnumC3570z[]{r0, r1, r2, r3, r4}
            com.apple.android.music.common.EnumC3570z.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.common.EnumC3570z.$ENTRIES = r0
            com.apple.android.music.common.z$a r0 = new com.apple.android.music.common.z$a
            r0.<init>()
            com.apple.android.music.common.EnumC3570z.Companion = r0
            return
    }

    public EnumC3570z(java.lang.String r1, int r2, int r3, int r4, java.lang.String r5, int r6) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.serverId = r5
            r0.tabNameRes = r3
            r0.navId = r4
            r0.icon = r6
            return
    }

    public static p169hi.a<com.apple.android.music.common.EnumC3570z> a() {
            hi.a r0 = com.apple.android.music.common.EnumC3570z.$ENTRIES
            return r0
    }

    public static final java.lang.String e(int r2) {
            com.apple.android.music.common.z$a r0 = com.apple.android.music.common.EnumC3570z.Companion
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r0.getClass()
            com.apple.android.music.common.z r0 = com.apple.android.music.common.EnumC3570z.a.a(r1)
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.name()
            if (r0 == 0) goto L16
            return r0
        L16:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r2 = r1.getResourceName(r2)
            java.lang.String r1 = "Fragment tag does not exist for id: "
            java.lang.String r2 = A.b.e(r1, r2)
            r0.<init>(r2)
            throw r0
    }

    public static com.apple.android.music.common.EnumC3570z valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.common.z> r0 = com.apple.android.music.common.EnumC3570z.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.common.z r1 = (com.apple.android.music.common.EnumC3570z) r1
            return r1
    }

    public static com.apple.android.music.common.EnumC3570z[] values() {
            com.apple.android.music.common.z[] r0 = com.apple.android.music.common.EnumC3570z.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.common.z[] r0 = (com.apple.android.music.common.EnumC3570z[]) r0
            return r0
    }

    public final int g() {
            r0 = this;
            int r0 = r0.icon
            return r0
    }

    public final int n() {
            r0 = this;
            int r0 = r0.navId
            return r0
    }

    public final java.lang.String o() {
            r0 = this;
            java.lang.String r0 = r0.serverId
            return r0
    }

    public final java.lang.String p() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            int r1 = r1.tabNameRes
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
