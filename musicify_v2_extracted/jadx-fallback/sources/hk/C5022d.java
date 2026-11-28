package hk;

/* JADX INFO: renamed from: hk.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5022d extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ik.c f59340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hk.AbstractC5023e f59341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f59342d;

    public C5022d(hk.AbstractC5023e r2, java.lang.String r3) {
            r1 = this;
            r0 = 16
            r1.<init>(r0)
            r1.f59341c = r2
            r1.f59342d = r3
            gk.c r2 = r2.f59343b
            ik.c r2 = r2.f58901b
            r1.f59340b = r2
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void T(long r1) {
            r0 = this;
            java.lang.String r1 = java.lang.Long.toUnsignedString(r1)
            r0.h1(r1)
            return
    }

    @Override // ek.c, ek.a, ek.d
    public final p082de.AbstractC4927f a() {
            r0 = this;
            ik.c r0 = r0.f59340b
            return r0
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void f0(short r2) {
            r1 = this;
            r0 = 65535(0xffff, float:9.1834E-41)
            r2 = r2 & r0
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.h1(r2)
            return
    }

    public final void h1(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "s"
            kotlin.jvm.internal.l.g(r4, r0)
            gk.t r0 = new gk.t
            r1 = 0
            r2 = 0
            r0.<init>(r4, r2, r1)
            hk.e r4 = r3.f59341c
            java.lang.String r3 = r3.f59342d
            r4.F(r0, r3)
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void w(byte r1) {
            r0 = this;
            r1 = r1 & 255(0xff, float:3.57E-43)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.h1(r1)
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void x0(int r1) {
            r0 = this;
            java.lang.String r1 = java.lang.Integer.toUnsignedString(r1)
            r0.h1(r1)
            return
    }
}
