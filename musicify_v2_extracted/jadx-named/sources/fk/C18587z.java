package fk;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18587z extends AbstractC18544d0<float[]> {

    /* JADX INFO: renamed from: a */
    public float[] f59931a;

    /* JADX INFO: renamed from: b */
    public int f59932b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final float[] mo24713a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f59931a, this.f59932b);
        C19981l.m26524f(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        float[] fArr = this.f59931a;
        if (fArr.length < i10) {
            int length = fArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, i10);
            C19981l.m26524f(fArrCopyOf, "copyOf(...)");
            this.f59931a = fArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59932b;
    }
}
