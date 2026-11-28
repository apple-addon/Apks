package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82284a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r4) {
                r3 = this;
                java.util.Map r3 = p476xb.e.a(r4)
                bi.x r4 = p042bi.x.f36258a
                if (r3 != 0) goto L9
                goto L30
            L9:
                java.lang.String r0 = "kind"
                java.lang.Object r0 = r3.get(r0)
                boolean r1 = r0 instanceof java.lang.String
                r2 = 0
                if (r1 != 0) goto L15
                r0 = r2
            L15:
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r1 = "purchase"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L20
                goto L30
            L20:
                java.lang.String r0 = "buyParams"
                java.lang.Object r3 = r3.get(r0)
                boolean r0 = r3 instanceof java.lang.String
                if (r0 != 0) goto L2b
                goto L2c
            L2b:
                r2 = r3
            L2c:
                java.lang.String r2 = (java.lang.String) r2
                if (r2 != 0) goto L31
            L30:
                return r4
            L31:
                wb.u r3 = new wb.u
                r3.<init>(r2)
                java.util.List r3 = Bd.c.l(r3)
                return r3
        }
    }

    public u(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f82284a = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r1, p150gi.c r2) {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Request r1 = r1.f83729a
            java.lang.String r0 = r0.f82284a
            byte[] r0 = Hb.v.a(r0)
            r1.setBody(r0)
            xb.d$a r0 = xb.d.a.ReExecute
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto Lb
            java.lang.Class r0 = r3.getClass()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.Class<wb.u> r1 = p457wb.u.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L16
            r2 = 0
            return r2
        L16:
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.PurchaseAction"
            kotlin.jvm.internal.l.e(r3, r0)
            wb.u r3 = (p457wb.u) r3
            java.lang.String r2 = r2.f82284a
            java.lang.String r3 = r3.f82284a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f82284a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.Purchase
            return r0
    }
}
