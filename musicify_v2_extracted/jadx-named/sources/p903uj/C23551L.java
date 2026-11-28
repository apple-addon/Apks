package p903uj;

import bi.C10077p;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p649g1.C18623c;

/* JADX INFO: renamed from: uj.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23551L {
    /* JADX INFO: renamed from: a */
    public static final AbstractC23594o0 m29878a(AbstractC23594o0 abstractC23594o0, boolean z10) {
        C19981l.m26525g(abstractC23594o0, "<this>");
        C23591n c23591nM29957a = C23591n.a.m29957a(abstractC23594o0, z10);
        if (c23591nM29957a != null) {
            return c23591nM29957a;
        }
        AbstractC23547H abstractC23547HM29879b = m29879b(abstractC23594o0);
        return abstractC23547HM29879b != null ? abstractC23547HM29879b : abstractC23594o0.mo8493L0(false);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC23547H m29879b(AbstractC23594o0 abstractC23594o0) {
        C23606y c23606y;
        InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23594o0.mo25157n0();
        C23606y c23606y2 = interfaceC23563YMo25157n0 instanceof C23606y ? (C23606y) interfaceC23563YMo25157n0 : null;
        if (c23606y2 != null) {
            LinkedHashSet<AbstractC23607z> linkedHashSet = c23606y2.f78842b;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(linkedHashSet, 10));
            boolean z10 = false;
            for (AbstractC23607z abstractC23607zM29878a : linkedHashSet) {
                if (C23590m0.m29947e(abstractC23607zM29878a)) {
                    abstractC23607zM29878a = m29878a(abstractC23607zM29878a.mo29958K0(), false);
                    z10 = true;
                }
                arrayList.add(abstractC23607zM29878a);
            }
            if (z10) {
                AbstractC23607z abstractC23607zM29878a2 = c23606y2.f78841a;
                if (abstractC23607zM29878a2 == null) {
                    abstractC23607zM29878a2 = null;
                } else if (C23590m0.m29947e(abstractC23607zM29878a2)) {
                    abstractC23607zM29878a2 = m29878a(abstractC23607zM29878a2.mo29958K0(), false);
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                c23606y = new C23606y(linkedHashSet2);
                c23606y.f78841a = abstractC23607zM29878a2;
            } else {
                c23606y = null;
            }
            if (c23606y != null) {
                return c23606y.m29962f();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC23547H m29880c(AbstractC23547H abstractC23547H, AbstractC23547H abbreviatedType) {
        C19981l.m26525g(abstractC23547H, "<this>");
        C19981l.m26525g(abbreviatedType, "abbreviatedType");
        return C18623c.m24757l(abstractC23547H) ? abstractC23547H : new C23565a(abstractC23547H, abbreviatedType);
    }
}
