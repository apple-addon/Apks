package p291Ni;

import dj.C18167f;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p1002zj.C25946c;
import p106Ei.InterfaceC1123T;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p122Fd.C1417d;
import p190Ij.C2430b;
import p333Pi.InterfaceC4670c;
import p476Wi.C7511y;
import p659gj.C18789h;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23566a0;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p918vj.C23855s;
import p918vj.C23859w;

/* JADX INFO: renamed from: Ni.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4011J {
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static final String m6087a(InterfaceC1168v interfaceC1168v) {
        C18167f c18167f;
        InterfaceC1132b interfaceC1132bM6088b = AbstractC0422m.m754A(interfaceC1168v) ? m6088b(interfaceC1168v) : null;
        if (interfaceC1132bM6088b != null) {
            InterfaceC1132b interfaceC1132bM26457k = C19955d.m26457k(interfaceC1132bM6088b);
            if (interfaceC1132bM26457k instanceof InterfaceC1124U) {
                AbstractC0422m.m754A(interfaceC1132bM26457k);
                InterfaceC1132b interfaceC1132bM26448b = C19955d.m26448b(C19955d.m26457k(interfaceC1132bM26457k), C4022i.f13692a);
                if (interfaceC1132bM26448b != null && (c18167f = (C18167f) C4021h.f13688a.get(C19955d.m26453g(interfaceC1132bM26448b))) != null) {
                    return c18167f.m24185e();
                }
            } else if (interfaceC1132bM26457k instanceof InterfaceC1131a0) {
                int i10 = C4017d.f13684l;
                LinkedHashMap linkedHashMap = C4012K.f13673i;
                String strM9962b = C7511y.m9962b((InterfaceC1131a0) interfaceC1132bM26457k);
                C18167f c18167f2 = strM9962b == null ? null : (C18167f) linkedHashMap.get(strM9962b);
                if (c18167f2 != null) {
                    return c18167f2.m24185e();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final <T extends InterfaceC1132b> T m6088b(T t9) {
        C19981l.m26525g(t9, "<this>");
        if (!C4012K.f13674j.contains(t9.getName()) && !C4021h.f13691d.contains(C19955d.m26457k(t9).getName())) {
            return null;
        }
        if ((t9 instanceof InterfaceC1124U) || (t9 instanceof InterfaceC1123T)) {
            return (T) C19955d.m26448b(t9, C4008G.f13662a);
        }
        if (t9 instanceof InterfaceC1131a0) {
            return (T) C19955d.m26448b(t9, C4009H.f13663a);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final <T extends InterfaceC1132b> T m6089c(T t9) {
        C19981l.m26525g(t9, "<this>");
        T t10 = (T) m6088b(t9);
        if (t10 != null) {
            return t10;
        }
        int i10 = C4020g.f13687l;
        C18167f name = t9.getName();
        C19981l.m26524f(name, "getName(...)");
        if (C4020g.m6106b(name)) {
            return (T) C19955d.m26448b(t9, C4010I.f13664a);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m6090d(InterfaceC1138e interfaceC1138e, InterfaceC1132b specialCallableDescriptor) {
        C19981l.m26525g(interfaceC1138e, "<this>");
        C19981l.m26525g(specialCallableDescriptor, "specialCallableDescriptor");
        InterfaceC1150k interfaceC1150kMo1223d = specialCallableDescriptor.mo1223d();
        C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        AbstractC23547H abstractC23547HMo1865m = ((InterfaceC1138e) interfaceC1150kMo1223d).mo1865m();
        C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
        for (InterfaceC1138e interfaceC1138eM24934j = C18789h.m24934j(interfaceC1138e); interfaceC1138eM24934j != null; interfaceC1138eM24934j = C18789h.m24934j(interfaceC1138eM24934j)) {
            if (!(interfaceC1138eM24934j instanceof InterfaceC4670c)) {
                AbstractC23547H abstractC23547HMo1865m2 = interfaceC1138eM24934j.mo1865m();
                if (abstractC23547HMo1865m2 == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "subtype", "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure", "findCorrespondingSupertype"));
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                AbstractC23594o0 abstractC23594o0M29949g = null;
                arrayDeque.add(new C23855s(abstractC23547HMo1865m2, null));
                InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23547HMo1865m.mo25157n0();
                while (!arrayDeque.isEmpty()) {
                    C23855s c23855s = (C23855s) arrayDeque.poll();
                    AbstractC23607z abstractC23607zM29940h = c23855s.f79694a;
                    InterfaceC23563Y interfaceC23563YMo25157n1 = abstractC23607zM29940h.mo25157n0();
                    if (interfaceC23563YMo25157n1 == null) {
                        C1417d.m2437b(3);
                        throw null;
                    }
                    if (interfaceC23563YMo25157n0 == null) {
                        C1417d.m2437b(4);
                        throw null;
                    }
                    if (interfaceC23563YMo25157n1.equals(interfaceC23563YMo25157n0)) {
                        boolean zMo9719I0 = abstractC23607zM29940h.mo9719I0();
                        for (C23855s c23855s2 = c23855s.f79695b; c23855s2 != null; c23855s2 = c23855s2.f79695b) {
                            AbstractC23607z abstractC23607z = c23855s2.f79694a;
                            List<InterfaceC23572d0> listMo25158y = abstractC23607z.mo25158y();
                            if (!(listMo25158y instanceof Collection) || !listMo25158y.isEmpty()) {
                                Iterator<T> it = listMo25158y.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        abstractC23607zM29940h = C23586k0.m29936e(AbstractC23566a0.f78791b.m29905a(abstractC23607z.mo25157n0(), abstractC23607z.mo25158y())).m29940h(abstractC23607zM29940h, EnumC23596p0.INVARIANT);
                                        break;
                                    }
                                    EnumC23596p0 enumC23596p0Mo29883c = ((InterfaceC23572d0) it.next()).mo29883c();
                                    EnumC23596p0 enumC23596p0 = EnumC23596p0.INVARIANT;
                                    if (enumC23596p0Mo29883c != enumC23596p0) {
                                        abstractC23607zM29940h = C25946c.m32306a(C23586k0.m29936e(C2430b.m3836j(AbstractC23566a0.f78791b.m29905a(abstractC23607z.mo25157n0(), abstractC23607z.mo25158y()))).m29940h(abstractC23607zM29940h, enumC23596p0)).f89533b;
                                        break;
                                    }
                                }
                            } else {
                                abstractC23607zM29940h = C23586k0.m29936e(AbstractC23566a0.f78791b.m29905a(abstractC23607z.mo25157n0(), abstractC23607z.mo25158y())).m29940h(abstractC23607zM29940h, EnumC23596p0.INVARIANT);
                                break;
                            }
                            zMo9719I0 = zMo9719I0 || abstractC23607z.mo9719I0();
                        }
                        InterfaceC23563Y interfaceC23563YMo25157n2 = abstractC23607zM29940h.mo25157n0();
                        if (interfaceC23563YMo25157n2 == null) {
                            C1417d.m2437b(3);
                            throw null;
                        }
                        if (interfaceC23563YMo25157n2.equals(interfaceC23563YMo25157n0)) {
                            abstractC23594o0M29949g = C23590m0.m29949g(abstractC23607zM29940h, zMo9719I0);
                            break;
                        }
                        throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + C23859w.m30254a(interfaceC23563YMo25157n2) + ", \n\nsupertype: " + C23859w.m30254a(interfaceC23563YMo25157n0) + " \n" + interfaceC23563YMo25157n2.equals(interfaceC23563YMo25157n0));
                    }
                    for (AbstractC23607z abstractC23607z2 : interfaceC23563YMo25157n1.mo3337b()) {
                        C19981l.m26522d(abstractC23607z2);
                        arrayDeque.add(new C23855s(abstractC23607z2, c23855s));
                    }
                }
                if (abstractC23594o0M29949g != null) {
                    return !AbstractC0422m.m754A(interfaceC1138eM24934j);
                }
            }
        }
        return false;
    }
}
