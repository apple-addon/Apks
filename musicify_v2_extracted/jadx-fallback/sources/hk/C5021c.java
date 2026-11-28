package hk;

/* JADX INFO: renamed from: hk.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5021c extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hk.AbstractC5023e f59337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f59338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p088dk.e f59339d;

    public C5021c(hk.AbstractC5023e r2, java.lang.String r3, p088dk.e r4) {
            r1 = this;
            r0 = 16
            r1.<init>(r0)
            r1.f59337b = r2
            r1.f59338c = r3
            r1.f59339d = r4
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void D0(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            gk.t r0 = new gk.t
            r1 = 0
            dk.e r2 = r3.f59339d
            r0.<init>(r4, r1, r2)
            hk.e r4 = r3.f59337b
            java.lang.String r3 = r3.f59338c
            r4.F(r0, r3)
            return
    }

    @Override // ek.c, ek.a, ek.d
    public final p082de.AbstractC4927f a() {
            r0 = this;
            hk.e r0 = r0.f59337b
            gk.c r0 = r0.f59343b
            ik.c r0 = r0.f58901b
            return r0
    }
}
