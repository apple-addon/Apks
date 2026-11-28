package fk;

import java.util.Arrays;

/* JADX INFO: renamed from: fk.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4982z extends d0<float[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f58380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58381b;

    @Override // fk.d0
    public final float[] a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f58380a, this.f58381b);
        kotlin.jvm.internal.l.f(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @Override // fk.d0
    public final void b(int i10) {
        float[] fArr = this.f58380a;
        if (fArr.length < i10) {
            int length = fArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, i10);
            kotlin.jvm.internal.l.f(fArrCopyOf, "copyOf(...)");
            this.f58380a = fArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58381b;
    }
}
