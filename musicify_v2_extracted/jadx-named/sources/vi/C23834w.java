package vi;

import ai.C8537n;
import bi.C10077p;
import bi.C10083v;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p128Fj.InterfaceC1460i;
import p149Gj.C1732w;
import p980yi.C25467e0;

/* JADX INFO: renamed from: vi.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23834w {

    /* JADX INFO: renamed from: vi.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f79661a;

        static {
            int[] iArr = new int[EnumC23830s.values().length];
            try {
                iArr[EnumC23830s.f79655IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23830s.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23830s.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f79661a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m30180a(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        InterfaceC1460i interfaceC1460iM2508x = C1467p.m2508x(C23835x.f79662a, type);
        return ((Class) C1471t.m2515G(interfaceC1460iM2508x)).getName() + C1732w.m2969A(C1471t.m2524z(interfaceC1460iM2508x), "[]");
    }

    /* JADX INFO: renamed from: b */
    public static final Type m30181b(InterfaceC23827p interfaceC23827p, boolean z10) {
        InterfaceC23816e interfaceC23816eMo30179a = interfaceC23827p.mo30179a();
        if (interfaceC23816eMo30179a instanceof InterfaceC23828q) {
            return new C23833v((InterfaceC23828q) interfaceC23816eMo30179a);
        }
        if (!(interfaceC23816eMo30179a instanceof InterfaceC23815d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + interfaceC23827p);
        }
        InterfaceC23815d interfaceC23815d = (InterfaceC23815d) interfaceC23816eMo30179a;
        Class clsM27452i = z10 ? C20883a.m27452i(interfaceC23815d) : C20883a.m27451h(interfaceC23815d);
        List<C23829r> arguments = interfaceC23827p.getArguments();
        if (arguments.isEmpty()) {
            return clsM27452i;
        }
        if (!clsM27452i.isArray()) {
            return m30182c(arguments, clsM27452i);
        }
        if (clsM27452i.getComponentType().isPrimitive()) {
            return clsM27452i;
        }
        C23829r c23829r = (C23829r) C10083v.m14415B0(arguments);
        if (c23829r == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + interfaceC23827p);
        }
        EnumC23830s enumC23830s = c23829r.f79652a;
        int i10 = enumC23830s == null ? -1 : a.f79661a[enumC23830s.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsM27452i;
        }
        if (i10 != 2 && i10 != 3) {
            throw new C8537n();
        }
        C25467e0 c25467e0 = c23829r.f79653b;
        C19981l.m26522d(c25467e0);
        Type typeM30181b = m30181b(c25467e0, false);
        return typeM30181b instanceof Class ? clsM27452i : new C23812a(typeM30181b);
    }

    /* JADX INFO: renamed from: c */
    public static final C23832u m30182c(List list, Class cls) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m30183d((C23829r) it.next()));
            }
            return new C23832u(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m30183d((C23829r) it2.next()));
            }
            return new C23832u(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        C23832u c23832uM30182c = m30182c(list.subList(length, list.size()), declaringClass);
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m30183d((C23829r) it3.next()));
        }
        return new C23832u(cls, c23832uM30182c, arrayList3);
    }

    /* JADX INFO: renamed from: d */
    public static final Type m30183d(C23829r c23829r) {
        EnumC23830s enumC23830s = c23829r.f79652a;
        if (enumC23830s == null) {
            return C23836y.f79663c;
        }
        C25467e0 c25467e0 = c23829r.f79653b;
        C19981l.m26522d(c25467e0);
        int i10 = a.f79661a[enumC23830s.ordinal()];
        if (i10 == 1) {
            return new C23836y(null, m30181b(c25467e0, true));
        }
        if (i10 == 2) {
            return m30181b(c25467e0, true);
        }
        if (i10 == 3) {
            return new C23836y(m30181b(c25467e0, true), null);
        }
        throw new C8537n();
    }
}
