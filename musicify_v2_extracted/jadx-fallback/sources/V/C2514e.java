package V;

/* JADX INFO: renamed from: V.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2514e implements W.InterfaceC2657p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.Z f23122a;

    public C2514e(V.Z r1) {
            r0 = this;
            r0.<init>()
            r0.f23122a = r1
            return
    }

    @Override // W.InterfaceC2657p
    public final int a() {
            r4 = this;
            V.Z r4 = r4.f23122a
            V.E r0 = r4.i()
            java.util.List r0 = r0.h()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            r4 = 0
            return r4
        L12:
            V.E r0 = r4.i()
            O.D0 r1 = r0.a()
            O.D0 r2 = O.D0.Vertical
            if (r1 != r2) goto L2a
            long r0 = r0.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
        L28:
            int r0 = (int) r0
            goto L32
        L2a:
            long r0 = r0.c()
            r2 = 32
            long r0 = r0 >> r2
            goto L28
        L32:
            V.E r4 = r4.i()
            int r4 = com.apple.android.music.library3.X0.i(r4)
            r1 = 1
            if (r4 != 0) goto L3e
            goto L41
        L3e:
            int r0 = r0 / r4
            if (r0 >= r1) goto L42
        L41:
            return r1
        L42:
            return r0
    }

    @Override // W.InterfaceC2657p
    public final boolean b() {
            r0 = this;
            V.Z r0 = r0.f23122a
            V.E r0 = r0.i()
            java.util.List r0 = r0.h()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    @Override // W.InterfaceC2657p
    public final int c() {
            r0 = this;
            V.Z r0 = r0.f23122a
            int r0 = r0.g()
            return r0
    }

    @Override // W.InterfaceC2657p
    public final int d() {
            r0 = this;
            V.Z r0 = r0.f23122a
            V.E r0 = r0.i()
            java.util.List r0 = r0.h()
            java.lang.Object r0 = p042bi.v.l0(r0)
            V.n r0 = (V.InterfaceC2523n) r0
            int r0 = r0.getIndex()
            return r0
    }

    @Override // W.InterfaceC2657p
    public final int getItemCount() {
            r0 = this;
            V.Z r0 = r0.f23122a
            V.E r0 = r0.i()
            int r0 = r0.k()
            return r0
    }
}
