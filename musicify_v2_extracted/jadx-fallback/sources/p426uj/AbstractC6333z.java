package p426uj;

/* JADX INFO: renamed from: uj.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6333z implements Fi.a, p484xj.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77089a;

    public AbstractC6333z() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract boolean I0();

    public abstract p426uj.AbstractC6333z J0(vj.g r1);

    public abstract p426uj.o0 K0();

    public abstract p426uj.W U();

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L24
        L3:
            boolean r0 = r3 instanceof p426uj.AbstractC6333z
            if (r0 != 0) goto L8
            goto L26
        L8:
            boolean r0 = r2.I0()
            uj.z r3 = (p426uj.AbstractC6333z) r3
            boolean r1 = r3.I0()
            if (r0 != r1) goto L26
            uj.o0 r2 = r2.K0()
            uj.o0 r3 = r3.K0()
            vj.r r0 = vj.r.f77928a
            boolean r2 = D1.v.m(r0, r2, r3)
            if (r2 == 0) goto L26
        L24:
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
            r0 = this;
            uj.W r0 = r0.U()
            Fi.g r0 = p426uj.C6317i.a(r0)
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f77089a
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = p133g1.c.l(r2)
            if (r0 == 0) goto L10
            int r0 = super.hashCode()
            goto L2a
        L10:
            uj.Y r0 = r2.n0()
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.List r1 = r2.y()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r0 = r2.I0()
            int r0 = r0 + r1
        L2a:
            r2.f77089a = r0
            return r0
    }

    public abstract p288nj.l l();

    public abstract p426uj.Y n0();

    public abstract java.util.List<p426uj.d0> y();
}
