package p496yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f85187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p476xb.d f85188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p496yb.b.EnumC0893b f85190d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p496yb.b a(java.lang.String r4, java.util.Map r5) {
                yb.b r0 = new yb.b
                r0.<init>()
                r0.f85187a = r4
                r4 = 0
                if (r5 == 0) goto L19
                java.lang.String r1 = "kind"
                java.lang.Object r1 = r5.get(r1)
                boolean r2 = r1 instanceof java.lang.String
                if (r2 != 0) goto L15
                r1 = r4
            L15:
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto L2a
            L19:
                if (r5 == 0) goto L29
                java.lang.String r1 = "action"
                java.lang.Object r1 = r5.get(r1)
                boolean r2 = r1 instanceof java.lang.String
                if (r2 != 0) goto L26
                r1 = r4
            L26:
                java.lang.String r1 = (java.lang.String) r1
                goto L2a
            L29:
                r1 = r4
            L2a:
                if (r1 == 0) goto Ld8
                if (r5 == 0) goto L36
                java.lang.String r2 = "subtarget"
                java.lang.Object r2 = r5.get(r2)
                boolean r2 = r2 instanceof java.lang.String
            L36:
                if (r5 == 0) goto L46
                java.lang.String r2 = "url"
                java.lang.Object r2 = r5.get(r2)
                boolean r3 = r2 instanceof java.lang.String
                if (r3 != 0) goto L43
                r2 = r4
            L43:
                java.lang.String r2 = (java.lang.String) r2
                goto L47
            L46:
                r2 = r4
            L47:
                if (r5 == 0) goto L51
                java.lang.String r3 = "actionType"
                java.lang.Object r3 = r5.get(r3)
                boolean r3 = r3 instanceof java.lang.String
            L51:
                java.lang.String r3 = "buy"
                boolean r3 = r1.equalsIgnoreCase(r3)
                if (r3 == 0) goto L87
                if (r5 == 0) goto L6d
                java.lang.String r1 = "buyParams"
                java.lang.Object r1 = r5.get(r1)
                boolean r2 = r1 instanceof java.lang.String
                if (r2 != 0) goto L66
                r1 = r4
            L66:
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto L6b
                goto L6d
            L6b:
                r4 = r1
                goto L7d
            L6d:
                if (r5 == 0) goto L7d
                java.lang.String r1 = "buy-params"
                java.lang.Object r5 = r5.get(r1)
                boolean r1 = r5 instanceof java.lang.String
                if (r1 != 0) goto L7a
                goto L7b
            L7a:
                r4 = r5
            L7b:
                java.lang.String r4 = (java.lang.String) r4
            L7d:
                if (r4 == 0) goto Ld8
                wb.u r5 = new wb.u
                r5.<init>(r4)
                r0.f85188b = r5
                return r0
            L87:
                java.lang.String r3 = "goto"
                boolean r3 = r1.equalsIgnoreCase(r3)
                if (r3 == 0) goto La8
                if (r2 == 0) goto La5
                java.lang.String r4 = "DirectAction"
                r5 = 1
                boolean r4 = Gj.A.F(r2, r4, r5)
                if (r4 == 0) goto La0
                wb.r r4 = new wb.r
                r4.<init>(r2)
                goto La5
            La0:
                wb.n r4 = new wb.n
                r4.<init>(r2)
            La5:
                r0.f85188b = r4
                return r0
            La8:
                java.lang.String r3 = "familypermissionaction"
                boolean r3 = r1.equalsIgnoreCase(r3)
                if (r3 != 0) goto Ld8
                java.lang.String r3 = "openurl"
                boolean r3 = r1.equalsIgnoreCase(r3)
                if (r3 == 0) goto Lc2
                if (r2 == 0) goto Lbf
                wb.s r4 = new wb.s
                r4.<init>(r2)
            Lbf:
                r0.f85188b = r4
                return r0
            Lc2:
                java.lang.String r4 = "redeem"
                boolean r2 = r1.equalsIgnoreCase(r4)
                if (r2 == 0) goto Ld5
                if (r5 == 0) goto Ld8
                java.lang.String r4 = "code"
                java.lang.Object r4 = r5.get(r4)
                boolean r4 = r4 instanceof java.lang.String
                return r0
            Ld5:
                r1.equalsIgnoreCase(r4)
            Ld8:
                return r0
        }
    }

    /* JADX INFO: renamed from: yb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0893b extends java.lang.Enum<p496yb.b.EnumC0893b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p496yb.b.EnumC0893b[] $VALUES = null;
        public static final p496yb.b.EnumC0893b Action = null;
        public static final p496yb.b.EnumC0893b Cancel = null;

        static {
                yb.b$b r0 = new yb.b$b
                java.lang.String r1 = "Cancel"
                r2 = 0
                r0.<init>(r1, r2)
                p496yb.b.EnumC0893b.Cancel = r0
                yb.b$b r1 = new yb.b$b
                java.lang.String r2 = "Action"
                r3 = 1
                r1.<init>(r2, r3)
                p496yb.b.EnumC0893b.Action = r1
                yb.b$b[] r0 = new p496yb.b.EnumC0893b[]{r0, r1}
                p496yb.b.EnumC0893b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p496yb.b.EnumC0893b.$ENTRIES = r0
                return
        }

        public EnumC0893b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p496yb.b.EnumC0893b valueOf(java.lang.String r1) {
                java.lang.Class<yb.b$b> r0 = p496yb.b.EnumC0893b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                yb.b$b r1 = (p496yb.b.EnumC0893b) r1
                return r1
        }

        public static p496yb.b.EnumC0893b[] values() {
                yb.b$b[] r0 = p496yb.b.EnumC0893b.$VALUES
                java.lang.Object r0 = r0.clone()
                yb.b$b[] r0 = (p496yb.b.EnumC0893b[]) r0
                return r0
        }
    }

    public b() {
            r1 = this;
            r1.<init>()
            yb.b$b r0 = p496yb.b.EnumC0893b.Cancel
            r1.f85190d = r0
            return
    }

    public b(java.lang.String r2, p496yb.b.EnumC0893b r3, int r4) {
            r1 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            yb.b$b r0 = p496yb.b.EnumC0893b.Cancel
            r1.f85187a = r2
            r1.f85189c = r4
            r1.f85190d = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            if (r5 == 0) goto Lb
            java.lang.Class r1 = r5.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<yb.b> r2 = p496yb.b.class
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.presentation.ProtocolButton"
            kotlin.jvm.internal.l.e(r5, r1)
            yb.b r5 = (p496yb.b) r5
            java.lang.String r1 = r4.f85187a
            java.lang.String r3 = r5.f85187a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L3e
            xb.d r1 = r4.f85188b
            xb.d r3 = r5.f85188b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L3e
            int r1 = r4.f85189c
            int r3 = r5.f85189c
            if (r1 != r3) goto L3e
            yb.b$b r4 = r4.f85190d
            yb.b$b r5 = r5.f85190d
            if (r4 != r5) goto L3e
            return r0
        L3e:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f85187a
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.hashCode()
            goto Lb
        La:
            r0 = r1
        Lb:
            int r0 = r0 * 31
            xb.d r2 = r3.f85188b
            if (r2 == 0) goto L15
            int r1 = r2.hashCode()
        L15:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.f85189c
            int r0 = r0 + r1
            int r0 = r0 * 31
            yb.b$b r3 = r3.f85190d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }
}
