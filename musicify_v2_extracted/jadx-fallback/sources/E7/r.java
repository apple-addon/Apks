package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p413u3.a f3245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F7.y f3246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F7.r f3247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Qj.o0 f3248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Qj.k0 f3249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Nj.J0 f3250f;

    public r(p413u3.a r1, F7.y r2, F7.r r3) {
            r0 = this;
            r0.<init>()
            r0.f3245a = r1
            r0.f3246b = r2
            r0.f3247c = r3
            r1 = 4
            r2 = 1
            r3 = 0
            Qj.o0 r1 = Qj.q0.b(r2, r2, r3, r1)
            r0.f3248d = r1
            Qj.k0 r1 = com.apple.android.music.library3.Q0.e(r1)
            r0.f3249e = r1
            return
    }

    public final Nj.J0 a() {
            r4 = this;
            Nj.J0 r0 = r4.f3250f
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            E7.p r0 = new E7.p
            r0.<init>(r4, r1)
            u3.a r2 = r4.f3245a
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r2, r1, r1, r0, r3)
            r4.f3250f = r0
            return r0
    }
}
