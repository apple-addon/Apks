package hk;

/* JADX INFO: renamed from: hk.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5035q extends hk.C5033o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f59368c;

    public C5035q(hk.H r1, boolean r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f59368c = r2
            return
    }

    @Override // hk.C5033o
    public final void d(byte r2) {
            r1 = this;
            boolean r0 = r1.f59368c
            if (r0 == 0) goto Le
            r2 = r2 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.j(r2)
            return
        Le:
            r2 = r2 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.h(r2)
            return
    }

    @Override // hk.C5033o
    public final void f(int r2) {
            r1 = this;
            boolean r0 = r1.f59368c
            java.lang.String r2 = java.lang.Integer.toUnsignedString(r2)
            if (r0 == 0) goto Lc
            r1.j(r2)
            return
        Lc:
            r1.h(r2)
            return
    }

    @Override // hk.C5033o
    public final void g(long r2) {
            r1 = this;
            boolean r0 = r1.f59368c
            java.lang.String r2 = java.lang.Long.toUnsignedString(r2)
            if (r0 == 0) goto Lc
            r1.j(r2)
            return
        Lc:
            r1.h(r2)
            return
    }

    @Override // hk.C5033o
    public final void i(short r3) {
            r2 = this;
            boolean r0 = r2.f59368c
            r1 = 65535(0xffff, float:9.1834E-41)
            if (r0 == 0) goto L10
            r3 = r3 & r1
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.j(r3)
            return
        L10:
            r3 = r3 & r1
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.h(r3)
            return
    }
}
