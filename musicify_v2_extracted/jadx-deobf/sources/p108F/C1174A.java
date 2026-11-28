package p108F;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;

/* JADX INFO: renamed from: F.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1174A extends AbstractC1214i {
    public C1174A(int i10) {
        this.f3646a = i10 == 0 ? C1219n.f3659a : new int[i10];
    }

    /* JADX INFO: renamed from: d */
    public final void m1990d() {
        int i10 = this.f3647b;
        if (i10 < 0) {
            C0911a.m1580m("Index must be between 0 and size");
            throw null;
        }
        m1992f(i10 + 1);
        int[] iArr = this.f3646a;
        int i11 = this.f3647b;
        if (i11 != 0) {
            C20236f0.m26724f(1, 0, i11, iArr, iArr);
        }
        iArr[0] = 0;
        this.f3647b++;
    }

    /* JADX INFO: renamed from: e */
    public final void m1991e(int i10) {
        m1992f(this.f3647b + 1);
        int[] iArr = this.f3646a;
        int i11 = this.f3647b;
        iArr[i11] = i10;
        this.f3647b = i11 + 1;
    }

    /* JADX INFO: renamed from: f */
    public final void m1992f(int i10) {
        int[] iArr = this.f3646a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i10, (iArr.length * 3) / 2));
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f3646a = iArrCopyOf;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1993g(int i10) {
        int[] iArr = this.f3646a;
        int i11 = this.f3647b;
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
            m1994h(i12);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1994h(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f3647b)) {
            C0911a.m1580m("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f3646a;
        int i12 = iArr[i10];
        if (i10 != i11 - 1) {
            C20236f0.m26724f(i10, i10 + 1, i11, iArr, iArr);
        }
        this.f3647b--;
    }

    /* JADX INFO: renamed from: i */
    public final void m1995i(int i10, int i11) {
        if (i10 < 0 || i10 >= this.f3647b) {
            C0911a.m1580m("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f3646a;
        int i12 = iArr[i10];
        iArr[i10] = i11;
    }

    public /* synthetic */ C1174A() {
        this(16);
    }
}
