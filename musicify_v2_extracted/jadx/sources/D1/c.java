package D1;

import Ei.EnumC1073f;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1074g;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1076i;
import Ei.g0;
import I.E;
import O.I0;
import O.K0;
import O.L0;
import O.M0;
import O.O0;
import O.e1;
import Re.Q;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.C5258b;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.O;
import p426uj.Y;
import p426uj.d0;
import p426uj.f0;
import p426uj.i0;
import p426uj.m0;
import p426uj.o0;
import p426uj.p0;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.C7017e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Eg.c, Q {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(e1 e1Var, float f10, E e10, p150gi.c cVar) {
        I0 i10;
        C c10;
        if (cVar instanceof I0) {
            i10 = (I0) cVar;
            int i11 = i10.f13763c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                i10.f13763c = i11 - Integer.MIN_VALUE;
            } else {
                i10 = new I0(cVar);
            }
        } else {
            i10 = new I0(cVar);
        }
        Object obj = i10.f13762b;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = i10.f13763c;
        if (i12 == 0) {
            p020ai.r.b(obj);
            C c11 = new C();
            p308oi.p<? super O0, ? super Continuation<? super Unit>, ? extends Object> k10 = new K0(f10, e10, c11, null);
            i10.f13761a = c11;
            i10.f13763c = 1;
            if (e1Var.a(K.O0.Default, k10, i10) == obj2) {
                return obj2;
            }
            c10 = c11;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c10 = i10.f13761a;
            p020ai.r.b(obj);
        }
        return new Float(c10.f62966a);
    }

    public static final f0 d(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        return new f0(abstractC6333z);
    }

    public static Qi.i e(Qi.i iVar, InterfaceC1074g interfaceC1074g, Ui.g gVar, int i10) {
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return new Qi.i(iVar.f15907a, gVar != null ? new Qi.j(iVar, interfaceC1074g, gVar, 0) : iVar.f15908b, p020ai.l.a(p020ai.m.NONE, new Qi.a(iVar, interfaceC1074g)));
    }

    public static final boolean f(AbstractC6333z abstractC6333z, Y y10, Set set) {
        boolean zF;
        if (kotlin.jvm.internal.l.c(abstractC6333z.n0(), y10)) {
            return true;
        }
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        InterfaceC1076i interfaceC1076i = interfaceC1075hD instanceof InterfaceC1076i ? (InterfaceC1076i) interfaceC1075hD : null;
        List<g0> listN = interfaceC1076i != null ? interfaceC1076i.n() : null;
        Iterable iterableT0 = p042bi.v.T0(abstractC6333z.y());
        if (!(iterableT0 instanceof Collection) || !((Collection) iterableT0).isEmpty()) {
            Iterator it = iterableT0.iterator();
            do {
                p042bi.C c10 = (p042bi.C) it;
                if (c10.f36212a.hasNext()) {
                    p042bi.A a10 = (p042bi.A) c10.next();
                    int i10 = a10.f36208a;
                    d0 d0Var = (d0) a10.f36209b;
                    g0 g0Var = listN != null ? (g0) p042bi.v.e0(i10, listN) : null;
                    if ((g0Var == null || set == null || !set.contains(g0Var)) && !d0Var.b()) {
                        AbstractC6333z type = d0Var.getType();
                        kotlin.jvm.internal.l.f(type, "getType(...)");
                        zF = f(type, y10, set);
                    } else {
                        zF = false;
                    }
                }
            } while (!zF);
            return true;
        }
        return false;
    }

    public static final Qi.i g(Qi.i iVar, Fi.g additionalAnnotations) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(additionalAnnotations, "additionalAnnotations");
        if (additionalAnnotations.isEmpty()) {
            return iVar;
        }
        return new Qi.i(iVar.f15907a, iVar.f15908b, p020ai.l.a(p020ai.m.NONE, new Qi.b(iVar, additionalAnnotations)));
    }

    public static final f0 h(AbstractC6333z type, p0 projectionKind, g0 g0Var) {
        kotlin.jvm.internal.l.g(type, "type");
        kotlin.jvm.internal.l.g(projectionKind, "projectionKind");
        if ((g0Var != null ? g0Var.B() : null) == projectionKind) {
            projectionKind = p0.INVARIANT;
        }
        return new f0(type, projectionKind);
    }

    public static final void i(wk.l lVar, wk.z zVar) throws IOException {
        try {
            IOException iOException = null;
            for (wk.z zVar2 : lVar.d(zVar)) {
                try {
                    if (lVar.e(zVar2).f82427b) {
                        i(lVar, zVar2);
                    }
                    lVar.a(zVar2);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static boolean j(Class clazz, Method method) {
        kotlin.jvm.internal.l.g(clazz, "clazz");
        return method.getReturnType().equals(clazz);
    }

    public static boolean k(Method method, p445vi.d clazz) {
        kotlin.jvm.internal.l.g(clazz, "clazz");
        return j(p287ni.a.h(clazz), method);
    }

    public static final void l(AbstractC6333z abstractC6333z, H h3, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        if (interfaceC1075hD instanceof g0) {
            if (!kotlin.jvm.internal.l.c(abstractC6333z.n0(), h3.n0())) {
                linkedHashSet.add(interfaceC1075hD);
                return;
            }
            for (AbstractC6333z abstractC6333z2 : ((g0) interfaceC1075hD).getUpperBounds()) {
                kotlin.jvm.internal.l.d(abstractC6333z2);
                l(abstractC6333z2, h3, linkedHashSet, set);
            }
            return;
        }
        InterfaceC1075h interfaceC1075hD2 = abstractC6333z.n0().d();
        InterfaceC1076i interfaceC1076i = interfaceC1075hD2 instanceof InterfaceC1076i ? (InterfaceC1076i) interfaceC1075hD2 : null;
        List<g0> listN = interfaceC1076i != null ? interfaceC1076i.n() : null;
        int i10 = 0;
        for (d0 d0Var : abstractC6333z.y()) {
            int i11 = i10 + 1;
            g0 g0Var = listN != null ? (g0) p042bi.v.e0(i10, listN) : null;
            if ((g0Var == null || set == null || !set.contains(g0Var)) && !d0Var.b() && !p042bi.v.T(linkedHashSet, d0Var.getType().n0().d()) && !kotlin.jvm.internal.l.c(d0Var.getType().n0(), h3.n0())) {
                AbstractC6333z type = d0Var.getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                l(type, h3, linkedHashSet, set);
            }
            i10 = i11;
        }
    }

    public static final Bi.m m(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        Bi.m mVarJ = abstractC6333z.n0().j();
        kotlin.jvm.internal.l.f(mVarJ, "getBuiltIns(...)");
        return mVarJ;
    }

    public static final AbstractC6333z n(g0 g0Var) {
        Object obj;
        List<AbstractC6333z> upperBounds = g0Var.getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List<AbstractC6333z> upperBounds2 = g0Var.getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds2, "getUpperBounds(...)");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC1075h interfaceC1075hD = ((AbstractC6333z) next).n0().d();
            InterfaceC1072e interfaceC1072e = interfaceC1075hD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD : null;
            if (interfaceC1072e != null && interfaceC1072e.getKind() != EnumC1073f.INTERFACE && interfaceC1072e.getKind() != EnumC1073f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        AbstractC6333z abstractC6333z = (AbstractC6333z) obj;
        if (abstractC6333z != null) {
            return abstractC6333z;
        }
        List<AbstractC6333z> upperBounds3 = g0Var.getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds3, "getUpperBounds(...)");
        Object objB0 = p042bi.v.b0(upperBounds3);
        kotlin.jvm.internal.l.f(objB0, "first(...)");
        return (AbstractC6333z) objB0;
    }

    public static final boolean o(C7015c c7015c) {
        int length = c7015c.f86347b.length();
        List<C7015c.d<? extends C7015c.a>> list = c7015c.f86346a;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                C7015c.d<? extends C7015c.a> dVar = list.get(i10);
                if ((dVar.f86357a instanceof AbstractC7027o) && C7017e.b(0, length, dVar.f86358b, dVar.f86359c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean p(g0 typeParameter, Y y10, Set set) {
        kotlin.jvm.internal.l.g(typeParameter, "typeParameter");
        List<AbstractC6333z> upperBounds = typeParameter.getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
        List<AbstractC6333z> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AbstractC6333z abstractC6333z : list) {
            kotlin.jvm.internal.l.d(abstractC6333z);
            if (f(abstractC6333z, typeParameter.m().n0(), set) && (y10 == null || kotlin.jvm.internal.l.c(abstractC6333z.n0(), y10))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean q(g0 g0Var, Y y10, int i10) {
        if ((i10 & 2) != 0) {
            y10 = null;
        }
        return p(g0Var, y10, null);
    }

    public static final boolean r(AbstractC6333z abstractC6333z, AbstractC6333z superType) {
        kotlin.jvm.internal.l.g(superType, "superType");
        return vj.d.f77903a.d(abstractC6333z, superType);
    }

    public static final C5258b s(Object[] array) {
        kotlin.jvm.internal.l.g(array, "array");
        return new C5258b(array);
    }

    public static final o0 t(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        o0 o0VarG = m0.g(abstractC6333z, true);
        kotlin.jvm.internal.l.f(o0VarG, "makeNullable(...)");
        return o0VarG;
    }

    public static final AbstractC6333z u(AbstractC6333z abstractC6333z, Fi.g gVar) {
        return (abstractC6333z.getAnnotations().isEmpty() && gVar.isEmpty()) ? abstractC6333z : abstractC6333z.K0().N0(Gj.p.h(abstractC6333z.U(), gVar));
    }

    public static final o0 v(AbstractC6333z abstractC6333z) {
        o0 o0VarD;
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        o0 o0VarK0 = abstractC6333z.K0();
        if (o0VarK0 instanceof AbstractC6327t) {
            AbstractC6327t abstractC6327t = (AbstractC6327t) o0VarK0;
            H hD = abstractC6327t.f77077b;
            if (!hD.n0().getParameters().isEmpty() && hD.n0().d() != null) {
                List<g0> parameters = hD.n0().getParameters();
                kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
                List<g0> list = parameters;
                ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new O((g0) it.next()));
                }
                hD = i0.d(hD, arrayList, null, 2);
            }
            H hD2 = abstractC6327t.f77078c;
            if (!hD2.n0().getParameters().isEmpty() && hD2.n0().d() != null) {
                List<g0> parameters2 = hD2.n0().getParameters();
                kotlin.jvm.internal.l.f(parameters2, "getParameters(...)");
                List<g0> list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(p042bi.p.A(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new O((g0) it2.next()));
                }
                hD2 = i0.d(hD2, arrayList2, null, 2);
            }
            o0VarD = p426uj.C.a(hD, hD2);
        } else {
            if (!(o0VarK0 instanceof H)) {
                throw new p020ai.n();
            }
            H h3 = (H) o0VarK0;
            boolean zIsEmpty = h3.n0().getParameters().isEmpty();
            o0VarD = h3;
            if (!zIsEmpty) {
                InterfaceC1075h interfaceC1075hD = h3.n0().d();
                o0VarD = h3;
                if (interfaceC1075hD != null) {
                    List<g0> parameters3 = h3.n0().getParameters();
                    kotlin.jvm.internal.l.f(parameters3, "getParameters(...)");
                    List<g0> list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(p042bi.p.A(list3, 10));
                    Iterator<T> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new O((g0) it3.next()));
                    }
                    o0VarD = i0.d(h3, arrayList3, null, 2);
                }
            }
        }
        return P0.o.m(o0VarD, o0VarK0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object w(e1 e1Var, float f10, p150gi.c cVar) {
        L0 l10;
        C c10;
        if (cVar instanceof L0) {
            l10 = (L0) cVar;
            int i10 = l10.f13793c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                l10.f13793c = i10 - Integer.MIN_VALUE;
            } else {
                l10 = new L0(cVar);
            }
        } else {
            l10 = new L0(cVar);
        }
        Object obj = l10.f13792b;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = l10.f13793c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            C c11 = new C();
            p308oi.p<? super O0, ? super Continuation<? super Unit>, ? extends Object> m10 = new M0(c11, f10, null);
            l10.f13791a = c11;
            l10.f13793c = 1;
            if (e1Var.a(K.O0.Default, m10, l10) == obj2) {
                return obj2;
            }
            c10 = c11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c10 = l10.f13791a;
            p020ai.r.b(obj);
        }
        return new Float(c10.f62966a);
    }

    public static final boolean x(String errorMessage, p308oi.a aVar) {
        kotlin.jvm.internal.l.g(errorMessage, "errorMessage");
        try {
            return ((Boolean) aVar.invoke()).booleanValue();
        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
            return false;
        }
    }

    public static int y(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * (-862048943)), 15)) * 461845907);
    }

    public static int z(int i10) {
        int[] iArr = {1, 2, 3};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 1;
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).A());
    }

    @Override // Eg.c
    public StackTraceElement[] b(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }
}
