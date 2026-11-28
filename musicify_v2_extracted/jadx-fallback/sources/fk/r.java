package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends fk.d0<double[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f58346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58347b;

    @Override // fk.d0
    public final double[] a() {
            r1 = this;
            double[] r0 = r1.f58346a
            int r1 = r1.f58347b
            double[] r1 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // fk.d0
    public final void b(int r3) {
            r2 = this;
            double[] r0 = r2.f58346a
            int r1 = r0.length
            if (r1 >= r3) goto L16
            int r1 = r0.length
            int r1 = r1 * 2
            if (r3 >= r1) goto Lb
            r3 = r1
        Lb:
            double[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            r2.f58346a = r3
        L16:
            return
    }

    @Override // fk.d0
    public final int d() {
            r0 = this;
            int r0 = r0.f58347b
            return r0
    }
}
