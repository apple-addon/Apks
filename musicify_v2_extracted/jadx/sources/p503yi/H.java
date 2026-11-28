package p503yi;

import Ei.C1084q;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1088v;
import Ei.X;
import Ei.n0;
import M5.C1643c;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC5259c;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.InterfaceC5265i;
import kotlin.jvm.internal.x;
import p242la.C5335f0;
import p308oi.a;
import p308oi.b;
import p308oi.c;
import p308oi.d;
import p308oi.e;
import p308oi.f;
import p308oi.h;
import p308oi.i;
import p308oi.j;
import p308oi.k;
import p308oi.l;
import p308oi.m;
import p308oi.n;
import p308oi.o;
import p308oi.p;
import p308oi.q;
import p308oi.r;
import p308oi.s;
import p308oi.t;
import p308oi.u;
import p308oi.v;
import p308oi.w;
import p426uj.AbstractC6333z;
import p426uj.b0;
import p445vi.g;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends AbstractC6943p<Object> implements InterfaceC5265i<Object>, g<Object>, a, l, b, c, d, e, f, p308oi.g, h, i, j, k, p, m, n, o, q, r, s, t, u, v, w {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f85655y = {G.f62970a.g(new x(H.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E f85656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f85657h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f85658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0.a f85659k;
    public final Object l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Object f85660x;

    public H(E e10, String str, String str2, InterfaceC1088v interfaceC1088v, Object obj) {
        this.f85656g = e10;
        this.f85657h = str2;
        this.f85658j = obj;
        this.f85659k = j0.a(interfaceC1088v, new F(this, str));
        p020ai.m mVar = p020ai.m.PUBLICATION;
        this.l = p020ai.l.a(mVar, new G(this));
        this.f85660x = p020ai.l.a(mVar, new b0(this, 1));
    }

    public final boolean equals(Object obj) {
        H hB = p0.b(obj);
        return hB != null && kotlin.jvm.internal.l.c(this.f85656g, hB.f85656g) && getName().equals(hB.getName()) && kotlin.jvm.internal.l.c(this.f85657h, hB.f85657h) && kotlin.jvm.internal.l.c(this.f85658j, hB.f85658j);
    }

    @Override // kotlin.jvm.internal.InterfaceC5265i
    public final int getArity() {
        return Gj.r.f(n());
    }

    @Override // p445vi.c
    public final String getName() {
        String strE = r().getName().e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        return strE;
    }

    public final int hashCode() {
        return this.f85657h.hashCode() + ((getName().hashCode() + (this.f85656g.hashCode() * 31)) * 31);
    }

    @Override // p308oi.a
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // p445vi.g
    public final boolean isExternal() {
        return r().isExternal();
    }

    @Override // p445vi.g
    public final boolean isInfix() {
        return r().isInfix();
    }

    @Override // p445vi.g
    public final boolean isInline() {
        return r().isInline();
    }

    @Override // p445vi.g
    public final boolean isOperator() {
        return r().isOperator();
    }

    @Override // p445vi.c
    public final boolean isSuspend() {
        return r().isSuspend();
    }

    @Override // p308oi.v
    public final Object j(String str, Boolean bool, N.d dVar, Object obj, Object obj2, InterfaceC6988n interfaceC6988n, Integer num) {
        return call(O0.i.a.f14365a, str, bool, dVar, obj, obj2, interfaceC6988n, num);
    }

    @Override // p308oi.s
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return call(obj, obj2, obj3, obj4, obj5);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p503yi.AbstractC6943p
    public final p523zi.h<?> n() {
        return (p523zi.h) this.l.getValue();
    }

    @Override // p503yi.AbstractC6943p
    public final E o() {
        return this.f85656g;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p503yi.AbstractC6943p
    public final p523zi.h<?> p() {
        return (p523zi.h) this.f85660x.getValue();
    }

    public final String toString() {
        p130fj.q qVar = m0.f85768a;
        return m0.b(r());
    }

    @Override // p503yi.AbstractC6943p
    public final boolean u() {
        return this.f85658j != AbstractC5259c.NO_RECEIVER;
    }

    public final p523zi.i<Constructor<?>> v(Constructor<?> constructor, InterfaceC1088v interfaceC1088v, boolean z10) {
        Object obj = this.f85658j;
        Class<?> cls = null;
        if (!z10) {
            InterfaceC1071d interfaceC1071d = interfaceC1088v instanceof InterfaceC1071d ? (InterfaceC1071d) interfaceC1088v : null;
            if (interfaceC1071d != null && !C1084q.e(interfaceC1071d.getVisibility())) {
                InterfaceC1072e interfaceC1072eB0 = interfaceC1071d.b0();
                kotlin.jvm.internal.l.f(interfaceC1072eB0, "getConstructedClass(...)");
                if (!p151gj.j.f(interfaceC1072eB0) && !p151gj.h.q(interfaceC1071d.b0())) {
                    List<n0> listG = interfaceC1071d.g();
                    kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                    List<n0> list = listG;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            AbstractC6333z type = ((n0) it.next()).getType();
                            kotlin.jvm.internal.l.f(type, "getType(...)");
                            if (C1643c.f(type)) {
                                if (u()) {
                                    return new zi.i.a(constructor, Fd.d.c(obj, r()));
                                }
                                kotlin.jvm.internal.l.g(constructor, "constructor");
                                Class<?> declaringClass = constructor.getDeclaringClass();
                                kotlin.jvm.internal.l.f(declaringClass, "getDeclaringClass(...)");
                                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                kotlin.jvm.internal.l.f(genericParameterTypes, "getGenericParameterTypes(...)");
                                return new zi.i.b(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : C5335f0.n(genericParameterTypes, 0, genericParameterTypes.length - 1)));
                            }
                        }
                    }
                }
            }
        }
        if (u()) {
            return new zi.i.c(constructor, Fd.d.c(obj, r()));
        }
        kotlin.jvm.internal.l.g(constructor, "constructor");
        Class<?> declaringClass2 = constructor.getDeclaringClass();
        kotlin.jvm.internal.l.f(declaringClass2, "getDeclaringClass(...)");
        Class<?> declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        if (declaringClass4 != null && !Modifier.isStatic(declaringClass3.getModifiers())) {
            cls = declaringClass4;
        }
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        kotlin.jvm.internal.l.f(genericParameterTypes2, "getGenericParameterTypes(...)");
        return new zi.i.d(constructor, declaringClass2, cls, genericParameterTypes2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public final zi.i.g w(Method method, boolean z10) {
        AbstractC6333z type;
        if (!u()) {
            return new zi.i.g.C0927g(method);
        }
        X xL = r().L();
        Object objC = this.f85658j;
        if (xL == null || (type = xL.getType()) == null || !p151gj.j.c(type)) {
            objC = Fd.d.c(objC, r());
        } else {
            Class<?>[] parameterTypes = method.getParameterTypes();
            kotlin.jvm.internal.l.f(parameterTypes, "getParameterTypes(...)");
            Class cls = (Class) p042bi.n.S(parameterTypes);
            if (cls == null || !cls.isInterface()) {
                objC = Fd.d.c(objC, r());
            }
        }
        return new zi.i.g.c(method, z10, objC);
    }

    @Override // p503yi.AbstractC6943p
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1088v r() {
        p445vi.l<Object> lVar = f85655y[0];
        Object objInvoke = this.f85659k.invoke();
        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
        return (InterfaceC1088v) objInvoke;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public H(E container, InterfaceC1088v descriptor) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        String strE = descriptor.getName().e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        this(container, strE, n0.c(descriptor).a(), descriptor, AbstractC5259c.NO_RECEIVER);
    }
}
