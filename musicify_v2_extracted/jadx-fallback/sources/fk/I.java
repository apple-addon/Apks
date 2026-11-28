package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends fk.f0<java.lang.Integer, int[], fk.H> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fk.I f58271c = null;

    static {
            fk.I r0 = new fk.I
            fk.J r1 = fk.J.f58272a
            r0.<init>(r1)
            fk.I.f58271c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            int[] r1 = (int[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            return r0
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a r2, int r3, java.lang.Object r4) {
            r1 = this;
            fk.H r4 = (fk.H) r4
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r4, r0)
            fk.e0 r1 = r1.f58313b
            int r1 = r2.C(r1, r3)
            fk.d0.c(r4)
            int[] r2 = r4.f58269a
            int r3 = r4.f58270b
            int r0 = r3 + 1
            r4.f58270b = r0
            r2[r3] = r1
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            int[] r1 = (int[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            fk.H r0 = new fk.H
            r0.<init>()
            r0.f58269a = r1
            int r1 = r1.length
            r0.f58270b = r1
            r1 = 10
            r0.b(r1)
            return r0
    }

    @Override // fk.f0
    public final int[] j() {
            r0 = this;
            r0 = 0
            int[] r0 = new int[r0]
            return r0
    }

    @Override // fk.f0
    public final void k(ek.b r4, int[] r5, int r6) {
            r3 = this;
            int[] r5 = (int[]) r5
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
        Ld:
            if (r0 >= r6) goto L19
            r1 = r5[r0]
            fk.e0 r2 = r3.f58313b
            r4.Y(r0, r1, r2)
            int r0 = r0 + 1
            goto Ld
        L19:
            return
    }
}
