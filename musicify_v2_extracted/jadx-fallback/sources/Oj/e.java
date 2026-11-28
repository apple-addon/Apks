package Oj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends Nj.C implements Nj.P {
    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    public Nj.InterfaceC1688a0 h(long r1, java.lang.Runnable r3, p108ei.e r4) {
            r0 = this;
            Nj.P r0 = Nj.M.f13573a
            Nj.a0 r0 = r0.h(r1, r3, r4)
            return r0
    }

    @Override // Nj.C
    public java.lang.String toString() {
            r2 = this;
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            if (r2 != r0) goto L9
            java.lang.String r0 = "Dispatchers.Main"
            goto L16
        L9:
            r1 = 0
            Oj.e r0 = r0.z0()     // Catch: java.lang.UnsupportedOperationException -> Lf
            goto L10
        Lf:
            r0 = r1
        L10:
            if (r2 != r0) goto L15
            java.lang.String r0 = "Dispatchers.Main.immediate"
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 != 0) goto L39
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            java.lang.String r2 = Nj.K.e(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L39:
            return r0
    }

    @Override // Nj.C
    public Nj.C v0(int r1, java.lang.String r2) {
            r0 = this;
            G.b.f(r1)
            return r0
    }

    public abstract Oj.e z0();
}
