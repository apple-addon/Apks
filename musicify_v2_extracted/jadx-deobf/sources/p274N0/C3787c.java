package p274N0;

import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p108F.C1175B;
import p108F.C1181H;
import p984z0.AbstractC25634x;
import p984z0.C25565a;
import p984z0.C25576d1;
import p984z0.C25597k1;
import p984z0.C25609o1;
import p984z0.C25613q;
import p984z0.C25628v;
import p984z0.InterfaceC25573c1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: N0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3787c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [N0.b] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [z0.a] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    /* JADX INFO: renamed from: a */
    public static final List m5773a(C25609o1 c25609o1, Integer num, int i10, Integer num2) {
        int iM31853G;
        int iM31888s;
        C1181H<Object> c1181hM2118b;
        if (c25609o1.f88020w || c25609o1.m31885p() == 0) {
            return C10085x.f36819a;
        }
        ?? c3801q = new C3801q();
        if (num2 != null) {
            iM31853G = num2.intValue();
        } else {
            iM31853G = c25609o1.f88019v;
            if (iM31853G < 0) {
                iM31853G = c25609o1.m31853G(i10, c25609o1.f87999b);
            }
        }
        if (num == 0) {
            int iM31862P = c25609o1.f88006i - c25609o1.m31862P(c25609o1.m31887r(i10), c25609o1.f87999b);
            C1175B<C1181H<Object>> c1175b = c25609o1.f88016s;
            num = Integer.valueOf(iM31862P + ((c1175b == null || (c1181hM2118b = c1175b.m2118b(i10)) == null) ? 0 : c1181hM2118b.f3537b));
        }
        int iM31887r = c25609o1.m31887r(i10) * 5;
        int[] iArr = c25609o1.f87999b;
        if (iM31887r < iArr.length) {
            iM31888s = c25609o1.m31888s(i10);
        } else {
            int iM31853G2 = iM31853G >= 0 ? c25609o1.m31853G(iM31853G, iArr) : iM31853G;
            iM31888s = c25609o1.m31888s(iM31853G);
            int i11 = iM31853G;
            iM31853G = iM31853G2;
            i10 = i11;
        }
        while (i10 >= 0) {
            c3801q.m5772c(iM31888s, (c25609o1.f87999b[(c25609o1.m31887r(i10) * 5) + 1] & 536870912) != 0 ? c25609o1.m31889t(i10) : InterfaceC25604n.a.f87992a, c25609o1.m31863Q(i10), num);
            num = c25609o1.m31872b(i10);
            if (iM31853G >= 0) {
                int iM31853G3 = c25609o1.m31853G(iM31853G, c25609o1.f87999b);
                iM31888s = c25609o1.m31888s(iM31853G);
                int i12 = iM31853G;
                iM31853G = iM31853G3;
                i10 = i12;
            } else {
                i10 = iM31853G;
            }
        }
        return c3801q.f12798a;
    }

    /* JADX INFO: renamed from: b */
    public static final Integer m5774b(C25597k1 c25597k1, AbstractC25634x abstractC25634x, int i10, int i11) {
        Integer numM5774b;
        while (true) {
            if (i10 >= i11) {
                return null;
            }
            int[] iArr = c25597k1.f87959b;
            int i12 = iArr[(i10 * 5) + 3] + i10;
            if (c25597k1.m31775j(i10) && c25597k1.m31774i(i10) == 206 && C19981l.m26521c(c25597k1.m31781p(i10, iArr), C25628v.f88108e)) {
                Object objM31773h = c25597k1.m31773h(i10, 0);
                C25576d1 c25576d1 = objM31773h instanceof C25576d1 ? (C25576d1) objM31773h : null;
                InterfaceC25573c1 interfaceC25573c1 = c25576d1 != null ? c25576d1.f87916a : null;
                C25613q.a aVar = interfaceC25573c1 instanceof C25613q.a ? (C25613q.a) interfaceC25573c1 : null;
                if (aVar != null && aVar.f88081a.equals(abstractC25634x)) {
                    return Integer.valueOf(i10);
                }
            }
            if (c25597k1.m31769d(i10) && (numM5774b = m5774b(c25597k1, abstractC25634x, i10 + 1, i12)) != null) {
                return Integer.valueOf(numM5774b.intValue());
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
    /* JADX INFO: renamed from: c */
    public static final ArrayList m5775c(C25597k1 c25597k1, int i10, Integer num) {
        ?? c3800p = new C3800p(c25597k1);
        i10 = c25597k1.m31782q(i10);
        C25565a c25565aM31766a = c25597k1.m31766a(i10);
        while (i10 >= 0) {
            c3800p.m5772c(c25597k1.m31774i(i10), c25597k1.m31776k(i10) ? c25597k1.m31781p(i10, c25597k1.f87959b) : InterfaceC25604n.a.f87992a, c25597k1.f87958a.m31792s(i10), num);
            if (i10 >= 0) {
                C25565a c25565a = c25565aM31766a;
                c25565aM31766a = c25597k1.m31766a(i10);
                i10 = c25597k1.m31782q(i10);
                num = c25565a;
            } else {
                num = c25565aM31766a;
            }
        }
        return c3800p.f12798a;
    }
}
