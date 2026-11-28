package p503yi;

import Bi.j;
import Ei.B;
import Ei.C1084q;
import Ei.InterfaceC1069b;
import Ei.r;
import Fd.d;
import Ri.C2031j;
import Ri.C2033l;
import Ri.C2034m;
import com.apple.android.music.library3.C3705p0;
import com.apple.android.music.library3.librarypin.o;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import p020ai.l;
import p020ai.m;
import p426uj.i0;
import p445vi.c;
import p445vi.k;
import p445vi.p;
import p445vi.q;
import p445vi.t;
import p523zi.h;

/* JADX INFO: renamed from: yi.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6943p<R> implements c<R>, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0.a<List<Annotation>> f85775a = j0.a(null, new C2031j(this, 3));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0.a<ArrayList<k>> f85776b = j0.a(null, new C3705p0(this, 2));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0.a<e0> f85777c = j0.a(null, new C2033l(this, 3));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0.a<List<f0>> f85778d = j0.a(null, new C2034m(this, 2));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0.a<Object[]> f85779e = j0.a(null, new C6940m(this));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f85780f = l.a(m.PUBLICATION, new j(this, 2));

    /* JADX INFO: renamed from: yi.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return o.g(((k) t9).getName(), ((k) t10).getName());
        }
    }

    public static Object m(p pVar) {
        Class clsH = p287ni.a.h(Gj.p.g(pVar));
        if (clsH.isArray()) {
            Object objNewInstance = Array.newInstance(clsH.getComponentType(), 0);
            kotlin.jvm.internal.l.f(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new h0("Cannot instantiate the default empty array of type " + clsH.getSimpleName() + ", because it is not an array type");
    }

    @Override // p445vi.c
    public final R call(Object... args) throws p464wi.a {
        kotlin.jvm.internal.l.g(args, "args");
        try {
            return (R) n().call(args);
        } catch (IllegalAccessException e10) {
            throw new p464wi.a(e10);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.c
    public final R callBy(Map<k, ? extends Object> args) throws p464wi.a {
        boolean z10;
        Object objM;
        kotlin.jvm.internal.l.g(args, "args");
        boolean z11 = false;
        if (t()) {
            List<k> parameters = getParameters();
            ArrayList arrayList = new ArrayList(p042bi.p.A(parameters, 10));
            for (k kVar : parameters) {
                if (args.containsKey(kVar)) {
                    objM = args.get(kVar);
                    if (objM == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + kVar + ')');
                    }
                } else if (kVar.l()) {
                    objM = null;
                } else {
                    if (!kVar.d()) {
                        throw new IllegalArgumentException("No argument provided for a required parameter: " + kVar);
                    }
                    objM = m(kVar.getType());
                }
                arrayList.add(objM);
            }
            h<?> hVarP = p();
            if (hVarP != null) {
                try {
                    return (R) hVarP.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e10) {
                    throw new p464wi.a(e10);
                }
            }
            throw new h0("This callable does not support a default call: " + r());
        }
        List<k> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return (R) n().call(isSuspend() ? new Continuation[]{null} : new Continuation[0]);
            } catch (IllegalAccessException e11) {
                throw new p464wi.a(e11);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) this.f85779e.invoke().clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean zBooleanValue = ((Boolean) this.f85780f.getValue()).booleanValue();
        int i10 = 0;
        for (k kVar2 : parameters2) {
            int iS = zBooleanValue ? s(kVar2) : 1;
            if (args.containsKey(kVar2)) {
                objArr[kVar2.getIndex()] = args.get(kVar2);
            } else if (kVar2.l()) {
                if (zBooleanValue) {
                    int i11 = i10 + iS;
                    for (int i12 = i10; i12 < i11; i12++) {
                        int i13 = (i12 / 32) + size;
                        Object obj = objArr[i13];
                        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArr[i13] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i12 % 32)));
                    }
                    z10 = true;
                } else {
                    z10 = true;
                    int i14 = (i10 / 32) + size;
                    Object obj2 = objArr[i14];
                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArr[i14] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i10 % 32)));
                }
                z11 = z10;
            } else if (!kVar2.d()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kVar2);
            }
            if (kVar2.getKind() == k.a.VALUE) {
                i10 += iS;
            }
        }
        if (!z11) {
            try {
                h<?> hVarN = n();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
                kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
                return (R) hVarN.call(objArrCopyOf);
            } catch (IllegalAccessException e12) {
                throw new p464wi.a(e12);
            }
        }
        h<?> hVarP2 = p();
        if (hVarP2 != null) {
            try {
                return (R) hVarP2.call(objArr);
            } catch (IllegalAccessException e13) {
                throw new p464wi.a(e13);
            }
        }
        throw new h0("This callable does not support a default call: " + r());
    }

    @Override // p445vi.b
    public final List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this.f85775a.invoke();
        kotlin.jvm.internal.l.f(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // p445vi.c
    public final List<k> getParameters() {
        ArrayList<k> arrayListInvoke = this.f85776b.invoke();
        kotlin.jvm.internal.l.f(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    @Override // p445vi.c
    public final p getReturnType() {
        e0 e0VarInvoke = this.f85777c.invoke();
        kotlin.jvm.internal.l.f(e0VarInvoke, "invoke(...)");
        return e0VarInvoke;
    }

    @Override // p445vi.c
    public final List<q> getTypeParameters() {
        List<f0> listInvoke = this.f85778d.invoke();
        kotlin.jvm.internal.l.f(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // p445vi.c
    public final t getVisibility() {
        r visibility = r().getVisibility();
        kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
        p087dj.c cVar = p0.f85781a;
        if (visibility.equals(C1084q.f3456e)) {
            return t.PUBLIC;
        }
        if (visibility.equals(C1084q.f3454c)) {
            return t.PROTECTED;
        }
        if (visibility.equals(C1084q.f3455d)) {
            return t.INTERNAL;
        }
        if (visibility.equals(C1084q.f3452a) || visibility.equals(C1084q.f3453b)) {
            return t.PRIVATE;
        }
        return null;
    }

    @Override // p445vi.c
    public final boolean isAbstract() {
        return r().p() == B.ABSTRACT;
    }

    @Override // p445vi.c
    public final boolean isFinal() {
        return r().p() == B.FINAL;
    }

    @Override // p445vi.c
    public final boolean isOpen() {
        return r().p() == B.OPEN;
    }

    public abstract h<?> n();

    public abstract E o();

    public abstract h<?> p();

    public abstract InterfaceC1069b r();

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    public final int s(k kVar) {
        if (!((Boolean) this.f85780f.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!p0.h(kVar.getType())) {
            return 1;
        }
        ArrayList arrayListI = d.i(i0.a(kVar.getType().f85726a));
        kotlin.jvm.internal.l.d(arrayListI);
        return arrayListI.size();
    }

    public final boolean t() {
        return kotlin.jvm.internal.l.c(getName(), "<init>") && o().g().isAnnotation();
    }

    public abstract boolean u();
}
