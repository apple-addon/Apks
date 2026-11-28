package p106Ei;

import bi.C10083v;
import dj.C18163b;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p271Mi.EnumC3767c;
import p659gj.C18799r;
import p659gj.InterfaceC18798q;
import p782nj.AbstractC20886a;

/* JADX INFO: renamed from: Ei.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1167u {

    /* JADX INFO: renamed from: Ei.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19993x {

        /* JADX INFO: renamed from: a */
        public static final a f3482a = new a(C18163b.class, "outerClassId", "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;", 0);

        @Override // kotlin.jvm.internal.C19993x, vi.InterfaceC23825n
        public final Object get(Object obj) {
            return ((C18163b) obj).m24163e();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1138e m1964a(InterfaceC1108D interfaceC1108D, C18163b classId) {
        C19981l.m26525g(interfaceC1108D, "<this>");
        C19981l.m26525g(classId, "classId");
        InterfaceC1144h interfaceC1144hM1965b = m1965b(interfaceC1108D, classId);
        if (interfaceC1144hM1965b instanceof InterfaceC1138e) {
            return (InterfaceC1138e) interfaceC1144hM1965b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1144h m1965b(InterfaceC1108D interfaceC1108D, C18163b classId) {
        C19981l.m26525g(interfaceC1108D, "<this>");
        C19981l.m26525g(classId, "classId");
        InterfaceC18798q interfaceC18798q = (InterfaceC18798q) interfaceC1108D.mo1815i0(C18799r.f60450a);
        InterfaceC1108D interfaceC1108DM25047a = interfaceC18798q != null ? interfaceC18798q.m25047a() : null;
        C18164c c18164c = classId.f58403b;
        C18164c c18164c2 = classId.f58402a;
        if (interfaceC1108DM25047a == null) {
            InterfaceC1120P interfaceC1120PMo1817o0 = interfaceC1108D.mo1817o0(c18164c2);
            C18165d c18165d = c18164c.f58406a;
            c18165d.getClass();
            List<C18167f> listM24172e = C18165d.m24172e(c18165d);
            InterfaceC1144h interfaceC1144hMo8065g = ((AbstractC20886a) interfaceC1120PMo1817o0.mo1840l()).mo8065g((C18167f) C10083v.m14446b0(listM24172e), EnumC3767c.FROM_DESERIALIZATION);
            if (interfaceC1144hMo8065g != null) {
                for (C18167f c18167f : listM24172e.subList(1, listM24172e.size())) {
                    if (interfaceC1144hMo8065g instanceof InterfaceC1138e) {
                        InterfaceC1144h interfaceC1144hMo8065g2 = ((InterfaceC1138e) interfaceC1144hMo8065g).mo1869S().mo8065g(c18167f, EnumC3767c.FROM_DESERIALIZATION);
                        interfaceC1144hMo8065g = interfaceC1144hMo8065g2 instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo8065g2 : null;
                        if (interfaceC1144hMo8065g != null) {
                        }
                    }
                }
                return interfaceC1144hMo8065g;
            }
        } else {
            InterfaceC1120P interfaceC1120PMo1817o1 = interfaceC1108DM25047a.mo1817o0(c18164c2);
            C18165d c18165d2 = c18164c.f58406a;
            c18165d2.getClass();
            List<C18167f> listM24172e2 = C18165d.m24172e(c18165d2);
            InterfaceC1144h interfaceC1144hMo8065g3 = ((AbstractC20886a) interfaceC1120PMo1817o1.mo1840l()).mo8065g((C18167f) C10083v.m14446b0(listM24172e2), EnumC3767c.FROM_DESERIALIZATION);
            if (interfaceC1144hMo8065g3 == null) {
                interfaceC1144hMo8065g3 = null;
                break;
            }
            for (C18167f c18167f2 : listM24172e2.subList(1, listM24172e2.size())) {
                if (interfaceC1144hMo8065g3 instanceof InterfaceC1138e) {
                    InterfaceC1144h interfaceC1144hMo8065g4 = ((InterfaceC1138e) interfaceC1144hMo8065g3).mo1869S().mo8065g(c18167f2, EnumC3767c.FROM_DESERIALIZATION);
                    interfaceC1144hMo8065g3 = interfaceC1144hMo8065g4 instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo8065g4 : null;
                    if (interfaceC1144hMo8065g3 != null) {
                    }
                }
                interfaceC1144hMo8065g3 = null;
            }
            if (interfaceC1144hMo8065g3 != null) {
                return interfaceC1144hMo8065g3;
            }
            InterfaceC1120P interfaceC1120PMo1817o2 = interfaceC1108D.mo1817o0(c18164c2);
            C18165d c18165d3 = c18164c.f58406a;
            c18165d3.getClass();
            List<C18167f> listM24172e3 = C18165d.m24172e(c18165d3);
            InterfaceC1144h interfaceC1144hMo8065g5 = ((AbstractC20886a) interfaceC1120PMo1817o2.mo1840l()).mo8065g((C18167f) C10083v.m14446b0(listM24172e3), EnumC3767c.FROM_DESERIALIZATION);
            if (interfaceC1144hMo8065g5 != null) {
                for (C18167f c18167f3 : listM24172e3.subList(1, listM24172e3.size())) {
                    if (interfaceC1144hMo8065g5 instanceof InterfaceC1138e) {
                        InterfaceC1144h interfaceC1144hMo8065g6 = ((InterfaceC1138e) interfaceC1144hMo8065g5).mo1869S().mo8065g(c18167f3, EnumC3767c.FROM_DESERIALIZATION);
                        interfaceC1144hMo8065g5 = interfaceC1144hMo8065g6 instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo8065g6 : null;
                        if (interfaceC1144hMo8065g5 != null) {
                        }
                    }
                }
                return interfaceC1144hMo8065g5;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1138e m1966c(InterfaceC1108D interfaceC1108D, C18163b classId, C1112H notFoundClasses) {
        C19981l.m26525g(interfaceC1108D, "<this>");
        C19981l.m26525g(classId, "classId");
        C19981l.m26525g(notFoundClasses, "notFoundClasses");
        InterfaceC1138e interfaceC1138eM1964a = m1964a(interfaceC1108D, classId);
        return interfaceC1138eM1964a != null ? interfaceC1138eM1964a : notFoundClasses.m1822a(classId, C1471t.m2521M(C1471t.m2516H(C1467p.m2508x(a.f3482a, classId), C1166t.f3481a)));
    }
}
