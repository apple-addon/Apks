package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends p422ud.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p422ud.E f1267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.q f1268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.r f1269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hd.p.b f1270e;

    public q(p303od.a r1, p422ud.E r2, p303od.r r3, p303od.q r4, hd.p.b r5) {
            r0 = this;
            r0.<init>()
            r0.f1267b = r2
            r0.f1269d = r3
            if (r4 != 0) goto Lb
            od.q r4 = p303od.q.f67389j
        Lb:
            r0.f1268c = r4
            r0.f1270e = r5
            return
    }

    public static Bd.q z(p342qd.f r7, p422ud.E r8, p303od.r r9, p303od.q r10, hd.p.a r11) {
            if (r11 == 0) goto L16
            hd.p$a r0 = hd.p.a.USE_DEFAULTS
            if (r11 != r0) goto L7
            goto L16
        L7:
            hd.p$b r1 = hd.p.b.f59216e
            if (r11 == r0) goto L12
            hd.p$b r0 = new hd.p$b
            r1 = 0
            r0.<init>(r11, r1, r1, r1)
            goto L14
        L12:
            hd.p$b r0 = hd.p.b.f59216e
        L14:
            r6 = r0
            goto L19
        L16:
            hd.p$b r0 = p422ud.p.f76812a
            goto L14
        L19:
            Bd.q r1 = new Bd.q
            od.a r2 = r7.c()
            r3 = r8
            r4 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    @Override // p422ud.p
    public final hd.p.b e() {
            r0 = this;
            hd.p$b r0 = r0.f1270e
            return r0
    }

    @Override // p422ud.p
    public final p422ud.k p() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p422ud.p
    public final p422ud.C6307e q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p422ud.p
    public final p422ud.h r() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p422ud.p
    public final p303od.q s() {
            r0 = this;
            od.q r0 = r0.f1268c
            return r0
    }

    @Override // p422ud.p
    public final java.lang.String t() {
            r0 = this;
            od.r r0 = r0.f1269d
            java.lang.String r0 = r0.f67400a
            return r0
    }

    @Override // p422ud.p
    public final java.lang.Class<?> u() {
            r0 = this;
            ud.E r0 = r0.f1267b
            if (r0 != 0) goto L7
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            return r0
        L7:
            od.g r0 = r0.f76726e
            java.lang.Class<?> r0 = r0.f67370b
            return r0
    }

    @Override // p422ud.p
    public final p422ud.h v() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p422ud.p
    public final void w() {
            r0 = this;
            return
    }

    @Override // p422ud.p
    public final boolean x() {
            r0 = this;
            r0 = 0
            return r0
    }
}
