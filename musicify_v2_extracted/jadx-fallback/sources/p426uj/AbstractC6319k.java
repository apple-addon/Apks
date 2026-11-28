package p426uj;

/* JADX INFO: renamed from: uj.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6319k implements p426uj.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77060a;

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r3 = 1
            return r3
        L4:
            boolean r0 = r4 instanceof p426uj.Y
            r1 = 0
            if (r0 != 0) goto La
            goto L34
        La:
            int r0 = r4.hashCode()
            int r2 = r3.hashCode()
            if (r0 == r2) goto L15
            goto L34
        L15:
            uj.Y r4 = (p426uj.Y) r4
            java.util.List r0 = r4.getParameters()
            int r0 = r0.size()
            java.util.List r2 = r3.getParameters()
            int r2 = r2.size()
            if (r0 == r2) goto L2a
            goto L34
        L2a:
            Ei.h r0 = r3.d()
            Ei.h r4 = r4.d()
            if (r4 != 0) goto L35
        L34:
            return r1
        L35:
            boolean r2 = wj.l.f(r0)
            if (r2 != 0) goto L52
            boolean r0 = p151gj.h.o(r0)
            if (r0 != 0) goto L52
            boolean r0 = wj.l.f(r4)
            if (r0 != 0) goto L52
            boolean r0 = p151gj.h.o(r4)
            if (r0 != 0) goto L52
            boolean r3 = r3.f(r4)
            return r3
        L52:
            return r1
    }

    public abstract boolean f(Ei.InterfaceC1075h r1);

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f77060a
            if (r0 == 0) goto L5
            return r0
        L5:
            Ei.h r0 = r2.d()
            boolean r1 = wj.l.f(r0)
            if (r1 != 0) goto L20
            boolean r1 = p151gj.h.o(r0)
            if (r1 != 0) goto L20
            dj.d r0 = p151gj.h.g(r0)
            java.lang.String r0 = r0.f56900a
            int r0 = r0.hashCode()
            goto L24
        L20:
            int r0 = java.lang.System.identityHashCode(r2)
        L24:
            r2.f77060a = r0
            return r0
    }
}
