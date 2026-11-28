package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements p476xb.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p020ai.t f82285b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82286a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r4) {
                r3 = this;
                int r3 = r4.getStatusCode()
                r0 = 403(0x193, float:5.65E-43)
                r1 = 401(0x191, float:5.62E-43)
                if (r3 == r0) goto L10
                int r3 = r4.getStatusCode()
                if (r3 != r1) goto L31
            L10:
                com.apple.android.music.storeapi.modelprivate.Headers r3 = r4.getHeaders()
                java.lang.String r0 = "x-apple-fpdiaction"
                java.lang.String r3 = r3.get(r0)
                com.apple.android.music.storeapi.modelprivate.Headers r0 = r4.getHeaders()
                java.lang.String r2 = "X-Apple-Allow-Auth-Types"
                java.lang.String r0 = r0.get(r2)
                if (r0 != 0) goto L28
                java.lang.String r0 = ""
            L28:
                if (r3 == 0) goto L34
                int r3 = r4.getStatusCode()
                if (r3 != r1) goto L31
                goto L34
            L31:
                bi.x r3 = p042bi.x.f36258a
                return r3
            L34:
                wb.v r3 = new wb.v
                r3.<init>(r0)
                java.util.List r3 = Bd.c.l(r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicBoolean f82287a;

        public b() {
                r2 = this;
                r2.<init>()
                java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
                r1 = 0
                r0.<init>(r1)
                r2.f82287a = r0
                return
        }
    }

    static {
            Sb.B1 r0 = new Sb.B1
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            p457wb.v.f82285b = r0
            return
    }

    public v(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f82286a = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p457wb.x
            if (r0 == 0) goto L13
            r0 = r6
            wb.x r0 = (p457wb.x) r0
            int r1 = r0.f82294d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f82294d = r1
            goto L18
        L13:
            wb.x r0 = new wb.x
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f82292b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f82294d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            xb.a r5 = r0.f82291a
            p020ai.r.b(r6)
            goto L7c
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r6)
            ai.t r6 = p457wb.v.f82285b
            java.lang.Object r6 = r6.getValue()
            wb.v$b r6 = (wb.v.b) r6
            java.lang.String r4 = r4.f82286a
            r0.f82291a = r5
            r0.f82294d = r3
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.f82287a
            r2 = 0
            boolean r0 = r0.compareAndSet(r2, r3)
            if (r0 == 0) goto L77
            Xj.c r0 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L66
            Xj.b r0 = Xj.b.f26480b     // Catch: java.lang.Exception -> L66
            Nj.L0 r2 = Gj.p.c()     // Catch: java.lang.Exception -> L66
            ei.e r0 = r0.plus(r2)     // Catch: java.lang.Exception -> L66
            Uj.d r0 = Nj.H.a(r0)     // Catch: java.lang.Exception -> L66
            wb.w r2 = new wb.w     // Catch: java.lang.Exception -> L66
            r3 = 0
            r2.<init>(r4, r6, r3)     // Catch: java.lang.Exception -> L66
            r4 = 3
            Nj.C1699g.c(r0, r3, r3, r2, r4)     // Catch: java.lang.Exception -> L66
            goto L77
        L66:
            r4 = move-exception
            r4.getMessage()
            lb.a r4 = Oc.c.h()
            nb.a r4 = r4.e()
            nb.a$a r6 = p280nb.a.EnumC0778a.Completed
            r4.b(r6)
        L77:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            if (r4 != r1) goto L7c
            return r1
        L7c:
            tb.g r4 = r5.f83732d
            if (r4 != 0) goto L83
            xb.d$a r4 = xb.d.a.ReExecute
            return r4
        L83:
            throw r4
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.OpenURL
            return r0
    }
}
