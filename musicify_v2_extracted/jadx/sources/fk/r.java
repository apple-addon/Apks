package fk;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends d0<double[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f58346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58347b;

    @Override // fk.d0
    public final double[] a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f58346a, this.f58347b);
        kotlin.jvm.internal.l.f(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @Override // fk.d0
    public final void b(int i10) {
        double[] dArr = this.f58346a;
        if (dArr.length < i10) {
            int length = dArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            double[] dArrCopyOf = Arrays.copyOf(dArr, i10);
            kotlin.jvm.internal.l.f(dArrCopyOf, "copyOf(...)");
            this.f58346a = dArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58347b;
    }
}
