package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Kf.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kf.p f10983a;

    public i(Kf.p r1) {
            r0 = this;
            r0.<init>()
            r0.f10983a = r1
            return
    }

    @Override // Kf.d
    public final Ve.F a(Kf.q r4) {
            r3 = this;
            Kf.p r3 = r3.f10983a
            Me.n r0 = r3.f11001c
            if (r0 != 0) goto Lc
            r3 = -2
            Ve.F r3 = Kf.p.a(r3)
            return r3
        Lc:
            boolean r1 = r3.b()
            if (r1 != 0) goto L18
            r3 = -6
            Ve.F r3 = Kf.p.a(r3)
            return r3
        L18:
            Ve.l r1 = new Ve.l
            r1.<init>()
            Kf.k r2 = new Kf.k
            r2.<init>(r3, r1, r1, r4)
            Me.h r3 = new Me.h
            r3.<init>(r0, r1, r1, r2)
            android.os.Handler r4 = r0.a()
            r4.post(r3)
            Ve.F r3 = r1.f24187a
            return r3
    }

    @Override // Kf.d
    public final Ve.F b(Kf.f r4) {
            r3 = this;
            Kf.p r3 = r3.f10983a
            Me.n r0 = r3.f11001c
            if (r0 != 0) goto Lc
            r3 = -2
            Ve.F r3 = Kf.p.a(r3)
            return r3
        Lc:
            boolean r1 = r3.b()
            if (r1 != 0) goto L18
            r3 = -6
            Ve.F r3 = Kf.p.a(r3)
            return r3
        L18:
            Ve.l r1 = new Ve.l
            r1.<init>()
            Kf.j r2 = new Kf.j
            r2.<init>(r3, r1, r1, r4)
            Me.h r3 = new Me.h
            r3.<init>(r0, r1, r1, r2)
            android.os.Handler r4 = r0.a()
            r4.post(r3)
            Ve.F r3 = r1.f24187a
            return r3
    }
}
