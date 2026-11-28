package p496yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yb.e.a f85203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85205c;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<yb.e.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ yb.e.a[] $VALUES = null;
        public static final yb.e.a Default = null;
        public static final yb.e.a Email = null;
        public static final yb.e.a Number = null;

        static {
                yb.e$a r0 = new yb.e$a
                java.lang.String r1 = "Default"
                r2 = 0
                r0.<init>(r1, r2)
                yb.e.a.Default = r0
                yb.e$a r1 = new yb.e$a
                java.lang.String r2 = "Email"
                r3 = 1
                r1.<init>(r2, r3)
                yb.e.a.Email = r1
                yb.e$a r2 = new yb.e$a
                java.lang.String r3 = "Number"
                r4 = 2
                r2.<init>(r3, r4)
                yb.e.a.Number = r2
                yb.e$a[] r0 = new yb.e.a[]{r0, r1, r2}
                yb.e.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                yb.e.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static yb.e.a valueOf(java.lang.String r1) {
                java.lang.Class<yb.e$a> r0 = yb.e.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                yb.e$a r1 = (yb.e.a) r1
                return r1
        }

        public static yb.e.a[] values() {
                yb.e$a[] r0 = yb.e.a.$VALUES
                java.lang.Object r0 = r0.clone()
                yb.e$a[] r0 = (yb.e.a[]) r0
                return r0
        }
    }

    public e() {
            r2 = this;
            r0 = 15
            r1 = 0
            r2.<init>(r1, r0)
            return
    }

    public e(yb.e.a r1, int r2) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            yb.e$a r1 = yb.e.a.Default
        L6:
            java.lang.String r2 = "keyboardType"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.<init>()
            r0.f85203a = r1
            java.lang.String r1 = ""
            r0.f85204b = r1
            r0.f85205c = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            if (r4 == 0) goto Lb
            java.lang.Class r1 = r4.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<yb.e> r2 = p496yb.e.class
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L15
            goto L37
        L15:
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.presentation.ProtocolTextField"
            kotlin.jvm.internal.l.e(r4, r1)
            yb.e r4 = (p496yb.e) r4
            yb.e$a r1 = r3.f85203a
            yb.e$a r2 = r4.f85203a
            if (r1 != r2) goto L37
            java.lang.String r1 = r3.f85204b
            java.lang.String r2 = r4.f85204b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L37
            java.lang.String r3 = r3.f85205c
            java.lang.String r4 = r4.f85205c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L37
            return r0
        L37:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r3 = this;
            yb.e$a r0 = r3.f85203a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f85204b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.f85205c
            int r3 = J3.C.a(r0, r1, r3)
            r0 = 0
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r3
            return r0
    }
}
