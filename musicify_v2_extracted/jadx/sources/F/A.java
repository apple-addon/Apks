package F;

import java.util.Arrays;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC1101i {
    public A(int i10) {
        this.f3636a = i10 == 0 ? C1106n.f3649a : new int[i10];
    }

    public final void d() {
        int i10 = this.f3637b;
        if (i10 < 0) {
            E.a.m("Index must be between 0 and size");
            throw null;
        }
        f(i10 + 1);
        int[] iArr = this.f3636a;
        int i11 = this.f3637b;
        if (i11 != 0) {
            C5335f0.f(1, 0, i11, iArr, iArr);
        }
        iArr[0] = 0;
        this.f3637b++;
    }

    public final void e(int i10) {
        f(this.f3637b + 1);
        int[] iArr = this.f3636a;
        int i11 = this.f3637b;
        iArr[i11] = i10;
        this.f3637b = i11 + 1;
    }

    public final void f(int i10) {
        int[] iArr = this.f3636a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i10, (iArr.length * 3) / 2));
            kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            this.f3636a = iArrCopyOf;
        }
    }

    public final void g(int i10) {
        int[] iArr = this.f3636a;
        int i11 = this.f3637b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                i12 = -1;
                break;
            } else if (i10 == iArr[i12]) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            h(i12);
        }
    }

    public final void h(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f3637b)) {
            E.a.m("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f3636a;
        int i12 = iArr[i10];
        if (i10 != i11 - 1) {
            C5335f0.f(i10, i10 + 1, i11, iArr, iArr);
        }
        this.f3637b--;
    }

    public final void i(int i10, int i11) {
        if (i10 < 0 || i10 >= this.f3637b) {
            E.a.m("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f3636a;
        int i12 = iArr[i10];
        iArr[i10] = i11;
    }

    public /* synthetic */ A() {
        this(16);
    }
}
