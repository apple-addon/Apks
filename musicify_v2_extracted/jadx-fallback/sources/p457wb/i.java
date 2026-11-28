package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Map<?, ?> f82259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Double f82260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f82261c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r5) {
                r4 = this;
                java.util.Map r4 = p476xb.e.a(r5)
                r5 = 0
                if (r4 == 0) goto Le
                java.lang.String r0 = "DelayedGoto"
                java.lang.Object r4 = r4.get(r0)
                goto Lf
            Le:
                r4 = r5
            Lf:
                boolean r0 = r4 instanceof java.util.Map
                if (r0 == 0) goto L16
                java.util.Map r4 = (java.util.Map) r4
                goto L17
            L16:
                r4 = r5
            L17:
                if (r4 == 0) goto L20
                java.lang.String r0 = "body"
                java.lang.Object r0 = r4.get(r0)
                goto L21
            L20:
                r0 = r5
            L21:
                boolean r1 = r0 instanceof java.util.Map
                if (r1 == 0) goto L28
                java.util.Map r0 = (java.util.Map) r0
                goto L29
            L28:
                r0 = r5
            L29:
                if (r4 == 0) goto L32
                java.lang.String r1 = "delay"
                java.lang.Object r1 = r4.get(r1)
                goto L33
            L32:
                r1 = r5
            L33:
                boolean r2 = r1 instanceof java.lang.Double
                if (r2 == 0) goto L3a
                java.lang.Double r1 = (java.lang.Double) r1
                goto L3b
            L3a:
                r1 = r5
            L3b:
                if (r4 == 0) goto L44
                java.lang.String r2 = "apnsToken"
                java.lang.Object r2 = r4.get(r2)
                goto L45
            L44:
                r2 = r5
            L45:
                boolean r3 = r2 instanceof java.lang.String
                if (r3 == 0) goto L4c
                java.lang.String r2 = (java.lang.String) r2
                goto L4d
            L4c:
                r2 = r5
            L4d:
                if (r4 == 0) goto L55
                java.lang.String r5 = "url"
                java.lang.Object r5 = r4.get(r5)
            L55:
                boolean r5 = r5 instanceof java.lang.String
                if (r4 == 0) goto L69
                wb.i r4 = new wb.i
                r4.<init>()
                r4.f82259a = r0
                r4.f82260b = r1
                r4.f82261c = r2
                java.util.List r4 = Bd.c.l(r4)
                return r4
            L69:
                bi.x r4 = p042bi.x.f36258a
                return r4
        }
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r1, p150gi.c r2) {
            r0 = this;
            java.lang.String r1 = r0.f82261c
            if (r1 == 0) goto L13
            java.lang.Double r0 = r0.f82260b
            if (r0 == 0) goto Le
            double r0 = r0.doubleValue()
            long r0 = (long) r0
            goto L10
        Le:
            r0 = 30
        L10:
            java.lang.Thread.sleep(r0)
        L13:
            xb.d$a r0 = xb.d.a.Success
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.DelayedGoto
            return r0
    }
}
