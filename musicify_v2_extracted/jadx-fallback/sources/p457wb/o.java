package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f82274a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r2) {
                r1 = this;
                java.util.Map r1 = p476xb.e.a(r2)
                r2 = 0
                if (r1 == 0) goto Le
                java.lang.String r0 = "invalidate-url-bags"
                java.lang.Object r1 = r1.get(r0)
                goto Lf
            Le:
                r1 = r2
            Lf:
                boolean r0 = r1 instanceof java.lang.Boolean
                if (r0 == 0) goto L16
                r2 = r1
                java.lang.Boolean r2 = (java.lang.Boolean) r2
            L16:
                if (r2 == 0) goto L28
                boolean r1 = r2.booleanValue()
                wb.o r2 = new wb.o
                r2.<init>()
                r2.f82274a = r1
                java.util.List r1 = Bd.c.l(r2)
                return r1
            L28:
                bi.x r1 = p042bi.x.f36258a
                return r1
        }
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r1, p150gi.c r2) {
            r0 = this;
            boolean r0 = r0.f82274a
            if (r0 == 0) goto Lc
            jb.i r0 = p203jb.i.f61050a
            r0.getClass()
            p203jb.i.a()
        Lc:
            xb.d$a r0 = xb.d.a.Success
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.InvalidateURLBags
            return r0
    }
}
