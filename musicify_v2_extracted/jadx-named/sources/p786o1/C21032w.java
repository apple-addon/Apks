package p786o1;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: o1.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21032w {

    /* JADX INFO: renamed from: a */
    public int[] f68487a;

    /* JADX INFO: renamed from: b */
    public int f68488b;

    public C21032w(int i10) {
        this.f68487a = new int[i10];
    }

    /* JADX INFO: renamed from: a */
    public final void m27798a(int i10, int i11, int i12) {
        int i13 = this.f68488b;
        int[] iArrCopyOf = this.f68487a;
        int i14 = i13 + 3;
        if (i14 >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f68487a = iArrCopyOf;
        }
        iArrCopyOf[i13] = i10 + i12;
        iArrCopyOf[i13 + 1] = i11 + i12;
        iArrCopyOf[i13 + 2] = i12;
        this.f68488b = i14;
    }

    /* JADX INFO: renamed from: b */
    public final void m27799b(int i10, int i11, int i12, int i13) {
        int i14 = this.f68488b;
        int[] iArrCopyOf = this.f68487a;
        int i15 = i14 + 4;
        if (i15 >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f68487a = iArrCopyOf;
        }
        iArrCopyOf[i14] = i10;
        iArrCopyOf[i14 + 1] = i11;
        iArrCopyOf[i14 + 2] = i12;
        iArrCopyOf[i14 + 3] = i13;
        this.f68488b = i15;
    }

    /* JADX INFO: renamed from: c */
    public final void m27800c(int i10, int i11) {
        if (i10 < i11) {
            int i12 = i10 - 3;
            for (int i13 = i10; i13 < i11; i13 += 3) {
                int[] iArr = this.f68487a;
                int i14 = iArr[i13];
                int i15 = iArr[i11];
                if (i14 < i15 || (i14 == i15 && iArr[i13 + 1] <= iArr[i11 + 1])) {
                    i12 += 3;
                    m27801d(i12, i13);
                }
            }
            m27801d(i12 + 3, i11);
            m27800c(i10, i12);
            m27800c(i12 + 6, i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m27801d(int i10, int i11) {
        int[] iArr = this.f68487a;
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        int i15 = iArr[i13];
        iArr[i13] = iArr[i14];
        iArr[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        int i18 = iArr[i16];
        iArr[i16] = iArr[i17];
        iArr[i17] = i18;
    }
}
