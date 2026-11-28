package R5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends R5.c<Q5.f> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16941b;

    static {
            java.lang.String r0 = "NetworkNotRoamingCtrlr"
            java.lang.String r0 = M5.r.b(r0)
            java.lang.String r1 = "tagWithPrefix(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return
    }

    public i(S5.i<Q5.f> r2) {
            r1 = this;
            java.lang.String r0 = "tracker"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            r2 = 7
            r1.f16941b = r2
            return
    }

    @Override // R5.f
    public final boolean a(U5.z r1) {
            r0 = this;
            java.lang.String r0 = "workSpec"
            kotlin.jvm.internal.l.g(r1, r0)
            M5.e r0 = r1.f22178j
            M5.s r0 = r0.f12255a
            M5.s r1 = M5.s.NOT_ROAMING
            if (r0 != r1) goto Lf
            r0 = 1
            return r0
        Lf:
            r0 = 0
            return r0
    }

    @Override // R5.c
    public final int c() {
            r0 = this;
            int r0 = r0.f16941b
            return r0
    }

    @Override // R5.c
    public final boolean d(Q5.f r1) {
            r0 = this;
            Q5.f r1 = (Q5.f) r1
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.f15671a
            if (r0 == 0) goto L16
            boolean r0 = r1.f15674d
            if (r0 == 0) goto L16
            boolean r0 = r1.f15675e
            if (r0 == 0) goto L14
            goto L16
        L14:
            r0 = 0
            return r0
        L16:
            r0 = 1
            return r0
    }
}
