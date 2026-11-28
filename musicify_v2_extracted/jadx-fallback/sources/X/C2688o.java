package X;

/* JADX INFO: renamed from: X.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2688o implements W.InterfaceC2657p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X.C2677d f25327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25328b;

    public C2688o(X.C2677d r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f25327a = r1
            r0.f25328b = r2
            return
    }

    @Override // W.InterfaceC2657p
    public final int a() {
            r2 = this;
            X.d r2 = r2.f25327a
            X.B r0 = r2.n()
            java.util.List r0 = r0.i()
            int r0 = r0.size()
            if (r0 != 0) goto L12
            r2 = 0
            return r2
        L12:
            X.B r0 = r2.n()
            int r0 = com.apple.android.music.library3.N0.g(r0)
            X.B r1 = r2.n()
            int r1 = r1.h()
            X.B r2 = r2.n()
            int r2 = r2.k()
            int r2 = r2 + r1
            r1 = 1
            if (r2 != 0) goto L2f
            goto L32
        L2f:
            int r0 = r0 / r2
            if (r0 >= r1) goto L33
        L32:
            return r1
        L33:
            return r0
    }

    @Override // W.InterfaceC2657p
    public final boolean b() {
            r0 = this;
            X.d r0 = r0.f25327a
            X.B r0 = r0.n()
            java.util.List r0 = r0.i()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    @Override // W.InterfaceC2657p
    public final int c() {
            r1 = this;
            X.d r0 = r1.f25327a
            int r0 = r0.f25236e
            int r1 = r1.f25328b
            int r0 = r0 - r1
            r1 = 0
            int r1 = java.lang.Math.max(r1, r0)
            return r1
    }

    @Override // W.InterfaceC2657p
    public final int d() {
            r2 = this;
            X.d r0 = r2.f25327a
            int r1 = r0.o()
            int r1 = r1 + (-1)
            X.B r0 = r0.n()
            java.util.List r0 = r0.i()
            java.lang.Object r0 = p042bi.v.l0(r0)
            X.m r0 = (X.InterfaceC2686m) r0
            int r0 = r0.getIndex()
            int r2 = r2.f25328b
            int r0 = r0 + r2
            int r2 = java.lang.Math.min(r1, r0)
            return r2
    }

    @Override // W.InterfaceC2657p
    public final int getItemCount() {
            r0 = this;
            X.d r0 = r0.f25327a
            int r0 = r0.o()
            return r0
    }
}
