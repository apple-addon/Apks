package fk;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends d0<p020ai.y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f58351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58352b;

    @Override // fk.d0
    public final p020ai.y a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f58351a, this.f58352b);
        kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
        return new p020ai.y(iArrCopyOf);
    }

    @Override // fk.d0
    public final void b(int i10) {
        int[] iArr = this.f58351a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            this.f58351a = iArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58352b;
    }
}
