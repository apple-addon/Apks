package p503yi;

import Di.o;
import Ei.InterfaceC1069b;
import Ei.T;
import Ei.U;
import Ei.V;
import Ei.W;
import H.C1151a;
import J3.C;
import Ni.y;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC5259c;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.x;
import p020ai.m;
import p130fj.q;
import p288nj.r;
import p388sj.d;
import p388sj.e;
import p388sj.f;
import p445vi.g;
import p445vi.l;
import p523zi.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a0<V> extends AbstractC6943p<V> implements l<V> {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Object f85704y = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E f85705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f85706h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f85707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f85708k;
    public final Object l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final j0.a<U> f85709x;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<PropertyType, ReturnType> extends AbstractC6943p<ReturnType> implements g<ReturnType>, l.a<PropertyType> {
        @Override // p445vi.g
        public final boolean isExternal() {
            return v().isExternal();
        }

        @Override // p445vi.g
        public final boolean isInfix() {
            return v().isInfix();
        }

        @Override // p445vi.g
        public final boolean isInline() {
            return v().isInline();
        }

        @Override // p445vi.g
        public final boolean isOperator() {
            return v().isOperator();
        }

        @Override // p445vi.c
        public final boolean isSuspend() {
            return v().isSuspend();
        }

        @Override // p503yi.AbstractC6943p
        public final E o() {
            return w().f85705g;
        }

        @Override // p503yi.AbstractC6943p
        public final h<?> p() {
            return null;
        }

        @Override // p503yi.AbstractC6943p
        public final boolean u() {
            return w().u();
        }

        public abstract T v();

        public abstract a0<PropertyType> w();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<V> extends a<V, V> implements l.b<V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ l<Object>[] f85710j = {G.f62970a.g(new x(b.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final j0.a f85711g = j0.a(null, new d(this, 1));

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f85712h = p020ai.l.a(m.PUBLICATION, new y(this, 2));

        public final boolean equals(Object obj) {
            return (obj instanceof b) && kotlin.jvm.internal.l.c(w(), ((b) obj).w());
        }

        @Override // p445vi.c
        public final String getName() {
            return C1151a.f(new StringBuilder("<get-"), w().f85706h, '>');
        }

        public final int hashCode() {
            return w().hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p503yi.AbstractC6943p
        public final h<?> n() {
            return (h) this.f85712h.getValue();
        }

        @Override // p503yi.AbstractC6943p
        public final InterfaceC1069b r() {
            l<Object> lVar = f85710j[0];
            Object objInvoke = this.f85711g.invoke();
            kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
            return (V) objInvoke;
        }

        public final String toString() {
            return "getter of " + w();
        }

        @Override // yi.a0.a
        public final T v() {
            l<Object> lVar = f85710j[0];
            Object objInvoke = this.f85711g.invoke();
            kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
            return (V) objInvoke;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<V> extends a<V, Unit> implements vi.h.a<V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ l<Object>[] f85713j = {G.f62970a.g(new x(c.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final j0.a f85714g = j0.a(null, new e(this, 1));

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f85715h = p020ai.l.a(m.PUBLICATION, new f(this, 1));

        public final boolean equals(Object obj) {
            return (obj instanceof c) && kotlin.jvm.internal.l.c(w(), ((c) obj).w());
        }

        @Override // p445vi.c
        public final String getName() {
            return C1151a.f(new StringBuilder("<set-"), w().f85706h, '>');
        }

        public final int hashCode() {
            return w().hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p503yi.AbstractC6943p
        public final h<?> n() {
            return (h) this.f85715h.getValue();
        }

        @Override // p503yi.AbstractC6943p
        public final InterfaceC1069b r() {
            l<Object> lVar = f85713j[0];
            Object objInvoke = this.f85714g.invoke();
            kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
            return (W) objInvoke;
        }

        public final String toString() {
            return "setter of " + w();
        }

        @Override // yi.a0.a
        public final T v() {
            l<Object> lVar = f85713j[0];
            Object objInvoke = this.f85714g.invoke();
            kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
            return (W) objInvoke;
        }
    }

    public a0(E e10, String str, String str2, Hi.T t9, Object obj) {
        this.f85705g = e10;
        this.f85706h = str;
        this.f85707j = str2;
        this.f85708k = obj;
        this.l = p020ai.l.a(m.PUBLICATION, new r(this, 2));
        this.f85709x = j0.a(t9, new o(this, 2));
    }

    public final boolean equals(Object obj) {
        a0<?> a0VarC = p0.c(obj);
        return a0VarC != null && kotlin.jvm.internal.l.c(this.f85705g, a0VarC.f85705g) && kotlin.jvm.internal.l.c(this.f85706h, a0VarC.f85706h) && kotlin.jvm.internal.l.c(this.f85707j, a0VarC.f85707j) && kotlin.jvm.internal.l.c(this.f85708k, a0VarC.f85708k);
    }

    @Override // p445vi.c
    public final String getName() {
        return this.f85706h;
    }

    public final int hashCode() {
        return this.f85707j.hashCode() + C.a(this.f85705g.hashCode() * 31, 31, this.f85706h);
    }

    @Override // p445vi.l
    public final boolean isConst() {
        return r().isConst();
    }

    @Override // p445vi.l
    public final boolean isLateinit() {
        return r().x0();
    }

    @Override // p445vi.c
    public final boolean isSuspend() {
        return false;
    }

    @Override // p503yi.AbstractC6943p
    public final h<?> n() {
        return y().n();
    }

    @Override // p503yi.AbstractC6943p
    public final E o() {
        return this.f85705g;
    }

    @Override // p503yi.AbstractC6943p
    public final h<?> p() {
        y().getClass();
        return null;
    }

    public final String toString() {
        q qVar = m0.f85768a;
        return m0.c(r());
    }

    @Override // p503yi.AbstractC6943p
    public final boolean u() {
        return this.f85708k != AbstractC5259c.NO_RECEIVER;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [ai.k, java.lang.Object] */
    public final Member v() {
        if (!r().C()) {
            return null;
        }
        p087dj.b bVar = n0.f85771a;
        AbstractC6939l abstractC6939lB = n0.b(r());
        if (abstractC6939lB instanceof AbstractC6939l.c) {
            AbstractC6939l.c cVar = (AbstractC6939l.c) abstractC6939lB;
            bj.a.c cVar2 = cVar.f85760c;
            if ((cVar2.f36298b & 16) == 16) {
                bj.a.b bVar2 = cVar2.f36303g;
                int i10 = bVar2.f36288b;
                if ((i10 & 1) != 1 || (i10 & 2) != 2) {
                    return null;
                }
                int i11 = bVar2.f36289c;
                p021aj.c cVar3 = cVar.f85761d;
                return this.f85705g.m(cVar3.c(i11), cVar3.c(bVar2.f36290d));
            }
        }
        return (Field) this.l.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object w(Member member, Object obj) throws p464wi.b {
        Object objE;
        try {
            Object obj2 = f85704y;
            if (obj == obj2 && r().O() == null) {
                throw new RuntimeException("'" + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            if (u()) {
                objE = Fd.d.c(this.f85708k, r());
            } else {
                objE = obj;
            }
            if (objE == obj2) {
                objE = null;
            }
            if (!u()) {
                obj = null;
            }
            if (obj == obj2) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(p483xi.a.a(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objE);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, new Object[0]);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objE == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    kotlin.jvm.internal.l.f(cls, "get(...)");
                    objE = p0.e(cls);
                }
                return method.invoke(null, objE);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                kotlin.jvm.internal.l.f(cls2, "get(...)");
                obj = p0.e(cls2);
            }
            return method2.invoke(null, objE, obj);
        } catch (IllegalAccessException e10) {
            throw new p464wi.b("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e10);
        }
    }

    @Override // p503yi.AbstractC6943p
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final U r() {
        U uInvoke = this.f85709x.invoke();
        kotlin.jvm.internal.l.f(uInvoke, "invoke(...)");
        return uInvoke;
    }

    public abstract b<V> y();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a0(E container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a0(E container, Hi.T descriptor) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        String strE = descriptor.getName().e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        this(container, strE, n0.b(descriptor).a(), descriptor, AbstractC5259c.NO_RECEIVER);
    }
}
