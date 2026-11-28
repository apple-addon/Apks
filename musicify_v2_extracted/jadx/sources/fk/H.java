package fk;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends d0<int[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f58269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58270b;

    @Override // fk.d0
    public final int[] a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f58269a, this.f58270b);
        kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @Override // fk.d0
    public final void b(int i10) {
        int[] iArr = this.f58269a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            this.f58269a = iArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58270b;
    }
}
