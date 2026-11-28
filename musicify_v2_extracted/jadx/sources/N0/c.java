package N0;

import F.B;
import F.H;
import java.util.ArrayList;
import java.util.List;
import p042bi.x;
import p506z0.AbstractC7007x;
import p506z0.C6953a;
import p506z0.C6964d1;
import p506z0.C6994q;
import p506z0.C7003v;
import p506z0.InterfaceC6961c1;
import p506z0.InterfaceC6988n;
import p506z0.k1;
import p506z0.o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [N0.b] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [z0.a] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List a(o1 o1Var, Integer num, int i10, Integer num2) {
        int iG;
        int iS;
        H<Object> hB;
        if (o1Var.w || o1Var.p() == 0) {
            return x.f36258a;
        }
        ?? qVar = new q();
        if (num2 != null) {
            iG = num2.intValue();
        } else {
            iG = o1Var.f86107v;
            if (iG < 0) {
                iG = o1Var.G(i10, o1Var.f86088b);
            }
        }
        if (num == 0) {
            int iP = o1Var.f86095i - o1Var.P(o1Var.r(i10), o1Var.f86088b);
            B<H<Object>> b10 = o1Var.f86104s;
            num = Integer.valueOf(iP + ((b10 == null || (hB = b10.b(i10)) == null) ? 0 : hB.f3527b));
        }
        int iR = o1Var.r(i10) * 5;
        int[] iArr = o1Var.f86088b;
        if (iR < iArr.length) {
            iS = o1Var.s(i10);
        } else {
            int iG2 = iG >= 0 ? o1Var.G(iG, iArr) : iG;
            iS = o1Var.s(iG);
            int i11 = iG;
            iG = iG2;
            i10 = i11;
        }
        while (i10 >= 0) {
            qVar.c(iS, (o1Var.f86088b[(o1Var.r(i10) * 5) + 1] & 536870912) != 0 ? o1Var.t(i10) : InterfaceC6988n.a.f86081a, o1Var.Q(i10), num);
            num = o1Var.b(i10);
            if (iG >= 0) {
                int iG3 = o1Var.G(iG, o1Var.f86088b);
                iS = o1Var.s(iG);
                int i12 = iG;
                iG = iG3;
                i10 = i12;
            } else {
                i10 = iG;
            }
        }
        return qVar.f12644a;
    }

    public static final Integer b(k1 k1Var, AbstractC7007x abstractC7007x, int i10, int i11) {
        Integer numB;
        while (true) {
            if (i10 >= i11) {
                return null;
            }
            int[] iArr = k1Var.f86050b;
            int i12 = iArr[(i10 * 5) + 3] + i10;
            if (k1Var.j(i10) && k1Var.i(i10) == 206 && kotlin.jvm.internal.l.c(k1Var.p(i10, iArr), C7003v.f86193e)) {
                Object objH = k1Var.h(i10, 0);
                C6964d1 c6964d1 = objH instanceof C6964d1 ? (C6964d1) objH : null;
                InterfaceC6961c1 interfaceC6961c1 = c6964d1 != null ? c6964d1.f86007a : null;
                C6994q.a aVar = interfaceC6961c1 instanceof C6994q.a ? (C6994q.a) interfaceC6961c1 : null;
                if (aVar != null && aVar.f86166a.equals(abstractC7007x)) {
                    return Integer.valueOf(i10);
                }
            }
            if (k1Var.d(i10) && (numB = b(k1Var, abstractC7007x, i10 + 1, i12)) != null) {
                return Integer.valueOf(numB.intValue());
            }
            i10 = i12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [N0.b, N0.p] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList c(k1 k1Var, int i10, Integer num) {
        ?? pVar = new p(k1Var);
        i10 = k1Var.q(i10);
        C6953a c6953aA = k1Var.a(i10);
        while (i10 >= 0) {
            pVar.c(k1Var.i(i10), k1Var.k(i10) ? k1Var.p(i10, k1Var.f86050b) : InterfaceC6988n.a.f86081a, k1Var.f86049a.s(i10), num);
            if (i10 >= 0) {
                C6953a c6953a = c6953aA;
                c6953aA = k1Var.a(i10);
                i10 = k1Var.q(i10);
                num = c6953a;
            } else {
                num = c6953aA;
            }
        }
        return pVar.f12644a;
    }
}
