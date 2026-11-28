package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82267a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r3) {
                r2 = this;
                java.util.Map r2 = p476xb.e.a(r3)
                r3 = 0
                if (r2 == 0) goto Le
                java.lang.String r0 = "action"
                java.lang.Object r2 = r2.get(r0)
                goto Lf
            Le:
                r2 = r3
            Lf:
                boolean r0 = r2 instanceof java.util.Map
                if (r0 == 0) goto L16
                java.util.Map r2 = (java.util.Map) r2
                goto L17
            L16:
                r2 = r3
            L17:
                if (r2 == 0) goto L20
                java.lang.String r0 = "kind"
                java.lang.Object r0 = r2.get(r0)
                goto L21
            L20:
                r0 = r3
            L21:
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto L28
                java.lang.String r0 = (java.lang.String) r0
                goto L29
            L28:
                r0 = r3
            L29:
                if (r2 == 0) goto L32
                java.lang.String r1 = "url"
                java.lang.Object r2 = r2.get(r1)
                goto L33
            L32:
                r2 = r3
            L33:
                boolean r1 = r2 instanceof java.lang.String
                if (r1 == 0) goto L3a
                r3 = r2
                java.lang.String r3 = (java.lang.String) r3
            L3a:
                java.lang.String r2 = "Goto"
                boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
                if (r2 == 0) goto L61
                if (r3 == 0) goto L61
                r2 = 0
                java.lang.String r0 = "finance-app"
                boolean r2 = Gj.A.F(r3, r0, r2)
                if (r2 == 0) goto L57
                wb.r r2 = new wb.r
                r2.<init>(r3)
                java.util.List r2 = Bd.c.l(r2)
                return r2
            L57:
                wb.l r2 = new wb.l
                r2.<init>(r3)
                java.util.List r2 = Bd.c.l(r2)
                return r2
            L61:
                bi.x r2 = p042bi.x.f36258a
                return r2
        }
    }

    public l() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public l(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f82267a = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r1, p150gi.c r2) {
            r0 = this;
            java.lang.String r0 = r0.f82267a
            if (r0 == 0) goto L2a
            android.net.Uri r0 = android.net.Uri.parse(r0)
            if (r0 == 0) goto L2a
            com.apple.android.music.storeapi.modelprivate.Request r2 = r1.f83729a
            android.net.Uri r2 = r2.getUri()
            java.util.Objects.toString(r2)
            r0.toString()
            com.apple.android.music.storeapi.modelprivate.Request r1 = r1.f83729a
            r1.setUri(r0)
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r1.getHeaders()
            java.lang.String r1 = "host"
            r0.remove(r1)
            xb.d$a r0 = xb.d.a.ReExecute
            if (r0 != 0) goto L29
            goto L2a
        L29:
            return r0
        L2a:
            xb.d$a r0 = xb.d.a.Success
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
            java.lang.Class<wb.l> r1 = p457wb.l.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L16
            r2 = 0
            return r2
        L16:
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.GoToAction"
            kotlin.jvm.internal.l.e(r3, r0)
            wb.l r3 = (p457wb.l) r3
            java.lang.String r2 = r2.f82267a
            java.lang.String r3 = r3.f82267a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f82267a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.GoTo
            return r0
    }
}
