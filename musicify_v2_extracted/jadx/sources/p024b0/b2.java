package p024b0;

import A.e;
import E1.B;
import E1.Y;
import E1.Z;
import R.d;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a2 f34474a = new a2(B.a.f3049a, 0, 0);

    public static final Y a(Z z10, C7015c c7015c) {
        B b10;
        Y yA = z10.a(c7015c);
        int length = c7015c.f86347b.length();
        C7015c c7015c2 = yA.f3104a;
        int length2 = c7015c2.f86347b.length();
        int iMin = Math.min(length, 100);
        int i10 = 0;
        while (true) {
            b10 = yA.f3105b;
            if (i10 >= iMin) {
                break;
            }
            b(b10.b(i10), length2, i10);
            i10++;
        }
        b(b10.b(length), length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i11 = 0; i11 < iMin2; i11++) {
            c(b10.a(i11), length, i11);
        }
        c(b10.a(length2), length, length2);
        return new Y(c7015c2, new a2(b10, c7015c.f86347b.length(), c7015c2.f86347b.length()));
    }

    public static final void b(int i10, int i11, int i12) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbD = e.d("OffsetMapping.originalToTransformed returned invalid mapping: ", i12, " -> ", i10, " is not in range of transformed text [0, ");
        sbD.append(i11);
        sbD.append(']');
        d.c(sbD.toString());
    }

    public static final void c(int i10, int i11, int i12) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbD = e.d("OffsetMapping.transformedToOriginal returned invalid mapping: ", i12, " -> ", i10, " is not in range of original text [0, ");
        sbD.append(i11);
        sbD.append(']');
        d.c(sbD.toString());
    }
}
