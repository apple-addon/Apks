package p496yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yb.c.b f85191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f85192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f85193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f85194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f85195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f85196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public yb.c.a f85197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.Map<java.lang.String, ? extends java.lang.Object> f85198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p496yb.c.EnumC0895c f85199i;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<yb.c.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ yb.c.a[] $VALUES = null;
        public static final yb.c.a AccountMissing = null;
        public static final yb.c.a BagSyncDataMissing = null;
        public static final yb.c.a.C0894a Companion = null;
        public static final yb.c.a UnknownErrorHasOccurred = null;
        public static final yb.c.a Unset = null;
        public static final yb.c.a WeakTokenExpired = null;
        public static final yb.c.a WeakTokenMissing = null;
        public static final yb.c.a XTokenMissing = null;
        private final long value;

        /* JADX INFO: renamed from: yb.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0894a {
        }

        static {
                yb.c$a r0 = new yb.c$a
                r1 = 0
                java.lang.String r3 = "Unset"
                r4 = 0
                r0.<init>(r4, r1, r3)
                yb.c.a.Unset = r0
                yb.c$a r1 = new yb.c$a
                r2 = 1001(0x3e9, double:4.946E-321)
                java.lang.String r4 = "AccountMissing"
                r5 = 1
                r1.<init>(r5, r2, r4)
                yb.c.a.AccountMissing = r1
                yb.c$a r2 = new yb.c$a
                r3 = 1003(0x3eb, double:4.955E-321)
                java.lang.String r5 = "XTokenMissing"
                r6 = 2
                r2.<init>(r6, r3, r5)
                yb.c.a.XTokenMissing = r2
                yb.c$a r3 = new yb.c$a
                r4 = 1004(0x3ec, double:4.96E-321)
                java.lang.String r6 = "WeakTokenMissing"
                r7 = 3
                r3.<init>(r7, r4, r6)
                yb.c.a.WeakTokenMissing = r3
                yb.c$a r4 = new yb.c$a
                r5 = 2034(0x7f2, double:1.005E-320)
                java.lang.String r7 = "WeakTokenExpired"
                r8 = 4
                r4.<init>(r8, r5, r7)
                yb.c.a.WeakTokenExpired = r4
                yb.c$a r5 = new yb.c$a
                r6 = 5105(0x13f1, double:2.522E-320)
                java.lang.String r8 = "BagSyncDataMissing"
                r9 = 5
                r5.<init>(r9, r6, r8)
                yb.c.a.BagSyncDataMissing = r5
                yb.c$a r6 = new yb.c$a
                r7 = 5002(0x138a, double:2.4713E-320)
                java.lang.String r9 = "UnknownErrorHasOccurred"
                r10 = 6
                r6.<init>(r10, r7, r9)
                yb.c.a.UnknownErrorHasOccurred = r6
                yb.c$a[] r0 = new yb.c.a[]{r0, r1, r2, r3, r4, r5, r6}
                yb.c.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                yb.c.a.$ENTRIES = r0
                yb.c$a$a r0 = new yb.c$a$a
                r0.<init>()
                yb.c.a.Companion = r0
                return
        }

        public a(int r1, long r2, java.lang.String r4) {
                r0 = this;
                r0.<init>(r4, r1)
                r0.value = r2
                return
        }

        public static yb.c.a valueOf(java.lang.String r1) {
                java.lang.Class<yb.c$a> r0 = yb.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                yb.c$a r1 = (yb.c.a) r1
                return r1
        }

        public static yb.c.a[] values() {
                yb.c$a[] r0 = yb.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                yb.c$a[] r0 = (yb.c.a[]) r0
                return r0
        }

        public final long a() {
                r2 = this;
                long r0 = r2.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<yb.c.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ yb.c.b[] $VALUES = null;
        public static final yb.c.b Authentication = null;
        public static final yb.c.b.a Companion = null;
        public static final yb.c.b Default = null;
        public static final yb.c.b DuplicatesInPlaylist = null;
        public static final yb.c.b HSA2Code = null;
        public static final yb.c.b MissingAccount = null;
        public static final yb.c.b Unknown = null;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
        }

        static {
                yb.c$b r0 = new yb.c$b
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2)
                yb.c.b.Unknown = r0
                yb.c$b r1 = new yb.c$b
                java.lang.String r2 = "Default"
                r3 = 1
                r1.<init>(r2, r3)
                yb.c.b.Default = r1
                yb.c$b r2 = new yb.c$b
                java.lang.String r3 = "Authentication"
                r4 = 2
                r2.<init>(r3, r4)
                yb.c.b.Authentication = r2
                yb.c$b r3 = new yb.c$b
                java.lang.String r4 = "MissingAccount"
                r5 = 3
                r3.<init>(r4, r5)
                yb.c.b.MissingAccount = r3
                yb.c$b r4 = new yb.c$b
                java.lang.String r5 = "DuplicatesInPlaylist"
                r6 = 4
                r4.<init>(r5, r6)
                yb.c.b.DuplicatesInPlaylist = r4
                yb.c$b r5 = new yb.c$b
                java.lang.String r6 = "HSA2Code"
                r7 = 5
                r5.<init>(r6, r7)
                yb.c.b.HSA2Code = r5
                yb.c$b[] r0 = new yb.c.b[]{r0, r1, r2, r3, r4, r5}
                yb.c.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                yb.c.b.$ENTRIES = r0
                yb.c$b$a r0 = new yb.c$b$a
                r0.<init>()
                yb.c.b.Companion = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static yb.c.b valueOf(java.lang.String r1) {
                java.lang.Class<yb.c$b> r0 = yb.c.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                yb.c$b r1 = (yb.c.b) r1
                return r1
        }

        public static yb.c.b[] values() {
                yb.c$b[] r0 = yb.c.b.$VALUES
                java.lang.Object r0 = r0.clone()
                yb.c$b[] r0 = (yb.c.b[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: yb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0895c extends java.lang.Enum<p496yb.c.EnumC0895c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p496yb.c.EnumC0895c[] $VALUES = null;
        public static final p496yb.c.EnumC0895c Horizontal = null;
        public static final p496yb.c.EnumC0895c Vertical = null;

        static {
                yb.c$c r0 = new yb.c$c
                java.lang.String r1 = "Horizontal"
                r2 = 0
                r0.<init>(r1, r2)
                p496yb.c.EnumC0895c.Horizontal = r0
                yb.c$c r1 = new yb.c$c
                java.lang.String r2 = "Vertical"
                r3 = 1
                r1.<init>(r2, r3)
                p496yb.c.EnumC0895c.Vertical = r1
                yb.c$c[] r0 = new p496yb.c.EnumC0895c[]{r0, r1}
                p496yb.c.EnumC0895c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p496yb.c.EnumC0895c.$ENTRIES = r0
                return
        }

        public EnumC0895c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p496yb.c.EnumC0895c valueOf(java.lang.String r1) {
                java.lang.Class<yb.c$c> r0 = p496yb.c.EnumC0895c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                yb.c$c r1 = (p496yb.c.EnumC0895c) r1
                return r1
        }

        public static p496yb.c.EnumC0895c[] values() {
                yb.c$c[] r0 = p496yb.c.EnumC0895c.$VALUES
                java.lang.Object r0 = r0.clone()
                yb.c$c[] r0 = (p496yb.c.EnumC0895c[]) r0
                return r0
        }
    }

    public c() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f85192b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f85193c = r0
            yb.c$a r0 = yb.c.a.Unset
            r1.f85197g = r0
            bi.y r0 = p042bi.y.f36259a
            r1.f85198h = r0
            yb.c$c r0 = p496yb.c.EnumC0895c.Horizontal
            r1.f85199i = r0
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L67
        L3:
            java.lang.Class r0 = r2.getClass()
            if (r3 == 0) goto Le
            java.lang.Class r1 = r3.getClass()
            goto Lf
        Le:
            r1 = 0
        Lf:
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L16
            goto L69
        L16:
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.presentation.ProtocolDialog"
            kotlin.jvm.internal.l.e(r3, r0)
            yb.c r3 = (p496yb.c) r3
            yb.c$b r0 = r2.f85191a
            yb.c$b r1 = r3.f85191a
            if (r0 != r1) goto L69
            java.util.ArrayList r0 = r2.f85192b
            java.util.ArrayList r1 = r3.f85192b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L69
            java.util.ArrayList r0 = r2.f85193c
            java.util.ArrayList r1 = r3.f85193c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L69
            boolean r0 = r2.f85194d
            boolean r1 = r3.f85194d
            if (r0 != r1) goto L69
            java.lang.String r0 = r2.f85195e
            java.lang.String r1 = r3.f85195e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L69
            java.lang.String r0 = r2.f85196f
            java.lang.String r1 = r3.f85196f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L69
            yb.c$a r0 = r2.f85197g
            yb.c$a r1 = r3.f85197g
            if (r0 != r1) goto L69
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r2.f85198h
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r3.f85198h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L69
            yb.c$c r2 = r2.f85199i
            yb.c$c r3 = r3.f85199i
            if (r2 != r3) goto L69
        L67:
            r2 = 1
            return r2
        L69:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            yb.c$b r0 = r4.f85191a
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.hashCode()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 31
            int r0 = r0 * r2
            java.util.ArrayList r3 = r4.f85192b
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            int r3 = r3 * r2
            java.util.ArrayList r0 = r4.f85193c
            int r0 = r0.hashCode()
            int r0 = r0 + r3
            int r0 = r0 * r2
            boolean r3 = r4.f85194d
            int r0 = F9.j.b(r0, r2, r3)
            java.lang.String r3 = r4.f85195e
            if (r3 == 0) goto L2d
            int r3 = r3.hashCode()
            goto L2e
        L2d:
            r3 = r1
        L2e:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.f85196f
            if (r3 == 0) goto L38
            int r1 = r3.hashCode()
        L38:
            int r0 = r0 + r1
            int r0 = r0 * r2
            yb.c$a r1 = r4.f85197g
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * r2
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r4.f85198h
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * r2
            yb.c$c r4 = r4.f85199i
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }
}
