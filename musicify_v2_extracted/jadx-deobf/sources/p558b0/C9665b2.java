package p558b0;

import p000A.C0004e;
import p089E1.C0964Y;
import p089E1.InterfaceC0942B;
import p089E1.InterfaceC0965Z;
import p356R.C4907d;
import p985z1.C25672c;

/* JADX INFO: renamed from: b0.b2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9665b2 {

    /* JADX INFO: renamed from: a */
    public static final C9661a2 f35003a = new C9661a2(InterfaceC0942B.a.f3052a, 0, 0);

    /* JADX INFO: renamed from: a */
    public static final C0964Y m14015a(InterfaceC0965Z interfaceC0965Z, C25672c c25672c) {
        InterfaceC0942B interfaceC0942B;
        C0964Y c0964yMo12a = interfaceC0965Z.mo12a(c25672c);
        int length = c25672c.f88265b.length();
        C25672c c25672c2 = c0964yMo12a.f3108a;
        int length2 = c25672c2.f88265b.length();
        int iMin = Math.min(length, 100);
        int i10 = 0;
        while (true) {
            interfaceC0942B = c0964yMo12a.f3109b;
            if (i10 >= iMin) {
                break;
            }
            m14016b(interfaceC0942B.mo1645b(i10), length2, i10);
            i10++;
        }
        m14016b(interfaceC0942B.mo1645b(length), length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i11 = 0; i11 < iMin2; i11++) {
            m14017c(interfaceC0942B.mo1644a(i11), length, i11);
        }
        m14017c(interfaceC0942B.mo1644a(length2), length, length2);
        return new C0964Y(c25672c2, new C9661a2(interfaceC0942B, c25672c.f88265b.length(), c25672c2.f88265b.length()));
    }

    /* JADX INFO: renamed from: b */
    public static final void m14016b(int i10, int i11, int i12) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbM31d = C0004e.m31d("OffsetMapping.originalToTransformed returned invalid mapping: ", i12, " -> ", i10, " is not in range of transformed text [0, ");
        sbM31d.append(i11);
        sbM31d.append(']');
        C4907d.m7141c(sbM31d.toString());
    }

    /* JADX INFO: renamed from: c */
    public static final void m14017c(int i10, int i11, int i12) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbM31d = C0004e.m31d("OffsetMapping.transformedToOriginal returned invalid mapping: ", i12, " -> ", i10, " is not in range of original text [0, ");
        sbM31d.append(i11);
        sbM31d.append(']');
        C4907d.m7141c(sbM31d.toString());
    }
}
