package fk;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18519H extends AbstractC18544d0<int[]> {

    /* JADX INFO: renamed from: a */
    public int[] f59819a;

    /* JADX INFO: renamed from: b */
    public int f59820b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final int[] mo24713a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f59819a, this.f59820b);
        C19981l.m26524f(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        int[] iArr = this.f59819a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f59819a = iArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59820b;
    }
}
