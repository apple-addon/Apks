package p445vi;

import Fj.i;
import Fj.p;
import Fj.t;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.v;
import p503yi.e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77896a;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77896a = iArr;
        }
    }

    public static final String a(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        i iVarX = p.x(x.f77897a, type);
        return ((Class) t.G(iVarX)).getName() + Gj.w.A(t.z(iVarX), "[]");
    }

    public static final Type b(p pVar, boolean z10) {
        e eVarA = pVar.a();
        if (eVarA instanceof q) {
            return new v((q) eVarA);
        }
        if (!(eVarA instanceof d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + pVar);
        }
        d dVar = (d) eVarA;
        Class clsI = z10 ? p287ni.a.i(dVar) : p287ni.a.h(dVar);
        List<r> arguments = pVar.getArguments();
        if (arguments.isEmpty()) {
            return clsI;
        }
        if (!clsI.isArray()) {
            return c(arguments, clsI);
        }
        if (clsI.getComponentType().isPrimitive()) {
            return clsI;
        }
        r rVar = (r) v.B0(arguments);
        if (rVar == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + pVar);
        }
        s sVar = rVar.f77888a;
        int i10 = sVar == null ? -1 : a.f77896a[sVar.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsI;
        }
        if (i10 != 2 && i10 != 3) {
            throw new n();
        }
        e0 e0Var = rVar.f77889b;
        l.d(e0Var);
        Type typeB = b(e0Var, false);
        return typeB instanceof Class ? clsI : new p445vi.a(typeB);
    }

    public static final u c(List list, Class cls) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(d((r) it.next()));
            }
            return new u(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(d((r) it2.next()));
            }
            return new u(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        u uVarC = c(list.subList(length, list.size()), declaringClass);
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(d((r) it3.next()));
        }
        return new u(cls, uVarC, arrayList3);
    }

    public static final Type d(r rVar) {
        s sVar = rVar.f77888a;
        if (sVar == null) {
            return y.f77898c;
        }
        e0 e0Var = rVar.f77889b;
        l.d(e0Var);
        int i10 = a.f77896a[sVar.ordinal()];
        if (i10 == 1) {
            return new y(null, b(e0Var, true));
        }
        if (i10 == 2) {
            return b(e0Var, true);
        }
        if (i10 == 3) {
            return new y(b(e0Var, true), null);
        }
        throw new n();
    }
}
