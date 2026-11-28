package fk;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18571r extends AbstractC18544d0<double[]> {

    /* JADX INFO: renamed from: a */
    public double[] f59897a;

    /* JADX INFO: renamed from: b */
    public int f59898b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final double[] mo24713a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f59897a, this.f59898b);
        C19981l.m26524f(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        double[] dArr = this.f59897a;
        if (dArr.length < i10) {
            int length = dArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            double[] dArrCopyOf = Arrays.copyOf(dArr, i10);
            C19981l.m26524f(dArrCopyOf, "copyOf(...)");
            this.f59897a = dArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59898b;
    }
}
