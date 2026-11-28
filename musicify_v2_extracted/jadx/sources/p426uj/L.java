package p426uj;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;
import p042bi.p;
import p133g1.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L {
    public static final o0 a(o0 o0Var, boolean z10) {
        l.g(o0Var, "<this>");
        C6322n c6322nA = C6322n.a.a(o0Var, z10);
        if (c6322nA != null) {
            return c6322nA;
        }
        H hB = b(o0Var);
        return hB != null ? hB : o0Var.L0(false);
    }

    public static final H b(o0 o0Var) {
        C6332y c6332y;
        Y yN0 = o0Var.n0();
        C6332y c6332y2 = yN0 instanceof C6332y ? (C6332y) yN0 : null;
        if (c6332y2 != null) {
            LinkedHashSet<AbstractC6333z> linkedHashSet = c6332y2.f77086b;
            ArrayList arrayList = new ArrayList(p.A(linkedHashSet, 10));
            boolean z10 = false;
            for (AbstractC6333z abstractC6333zA : linkedHashSet) {
                if (m0.e(abstractC6333zA)) {
                    abstractC6333zA = a(abstractC6333zA.K0(), false);
                    z10 = true;
                }
                arrayList.add(abstractC6333zA);
            }
            if (z10) {
                AbstractC6333z abstractC6333zA2 = c6332y2.f77085a;
                if (abstractC6333zA2 == null) {
                    abstractC6333zA2 = null;
                } else if (m0.e(abstractC6333zA2)) {
                    abstractC6333zA2 = a(abstractC6333zA2.K0(), false);
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                c6332y = new C6332y(linkedHashSet2);
                c6332y.f77085a = abstractC6333zA2;
            } else {
                c6332y = null;
            }
            if (c6332y != null) {
                return c6332y.f();
            }
        }
        return null;
    }

    public static final H c(H h3, H abbreviatedType) {
        l.g(h3, "<this>");
        l.g(abbreviatedType, "abbreviatedType");
        return c.l(h3) ? h3 : new C6309a(h3, abbreviatedType);
    }
}
