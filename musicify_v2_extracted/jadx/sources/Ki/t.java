package Ki;

import Ei.p0;
import Ei.q0;
import Ui.InterfaceC2500a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends x implements Ui.d, Ui.r, Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f11260a;

    public t(Class<?> klass) {
        kotlin.jvm.internal.l.g(klass, "klass");
        this.f11260a = klass;
    }

    @Override // Ui.g
    public final boolean D() {
        return this.f11260a.isInterface();
    }

    @Override // Ui.r
    public final boolean G() {
        return Modifier.isStatic(this.f11260a.getModifiers());
    }

    @Override // Ui.g
    public final Collection<Ui.j> b() {
        Class<?> cls = this.f11260a;
        if (kotlin.jvm.internal.l.c(cls, Object.class)) {
            return p042bi.x.f36258a;
        }
        p178i6.q qVar = new p178i6.q(2);
        Type genericSuperclass = cls.getGenericSuperclass();
        qVar.a(genericSuperclass != null ? genericSuperclass : Object.class);
        qVar.b(cls.getGenericInterfaces());
        ArrayList arrayList = (ArrayList) qVar.f59666a;
        List listT = p042bi.o.t(arrayList.toArray(new Type[arrayList.size()]));
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(listT, 10));
        Iterator it = listT.iterator();
        while (it.hasNext()) {
            arrayList2.add(new v((Type) it.next()));
        }
        return arrayList2;
    }

    @Override // Ui.g
    public final p087dj.c c() {
        return C1633f.a(this.f11260a).a();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            return kotlin.jvm.internal.l.c(this.f11260a, ((t) obj).f11260a);
        }
        return false;
    }

    @Override // Ui.g
    public final Collection f() {
        Constructor<?>[] declaredConstructors = this.f11260a.getDeclaredConstructors();
        kotlin.jvm.internal.l.f(declaredConstructors, "getDeclaredConstructors(...)");
        return Fj.t.M(Fj.t.H(Fj.t.C(p042bi.n.L(declaredConstructors), o.f11255a), p.f11256a));
    }

    @Override // Ui.d
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class<?> cls = this.f11260a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? p042bi.x.f36258a : B3.h.k(declaredAnnotations);
    }

    @Override // Ui.s
    public final p087dj.f getName() {
        Class<?> cls = this.f11260a;
        return cls.isAnonymousClass() ? p087dj.f.o(Gj.A.g0(cls.getName(), ".")) : p087dj.f.o(cls.getSimpleName());
    }

    @Override // Ui.y
    public final ArrayList getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f11260a.getTypeParameters();
        kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new H(typeVariable));
        }
        return arrayList;
    }

    @Override // Ui.r
    public final q0 getVisibility() {
        int modifiers = this.f11260a.getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return p0.h.f3450d;
        }
        if (Modifier.isPrivate(modifiers)) {
            return p0.e.f3447d;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? Ii.c.f7828d : Ii.b.f7827d;
        }
        return Ii.a.f7826d;
    }

    @Override // Ui.g
    public final ArrayList h() {
        Class<?> clazz = this.f11260a;
        kotlin.jvm.internal.l.g(clazz, "clazz");
        Method method = C1629b.a().f11233d;
        Object[] objArr = method == null ? null : (Object[]) method.invoke(clazz, new Object[0]);
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new F(obj));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.f11260a.hashCode();
    }

    @Override // Ui.r
    public final boolean isAbstract() {
        return Modifier.isAbstract(this.f11260a.getModifiers());
    }

    @Override // Ui.r
    public final boolean isFinal() {
        return Modifier.isFinal(this.f11260a.getModifiers());
    }

    @Override // Ui.g
    public final boolean j() {
        return this.f11260a.isAnnotation();
    }

    @Override // Ui.g
    public final t k() {
        Class<?> declaringClass = this.f11260a.getDeclaringClass();
        if (declaringClass != null) {
            return new t(declaringClass);
        }
        return null;
    }

    @Override // Ui.g
    public final boolean l() throws IllegalAccessException, InvocationTargetException {
        Boolean bool;
        Class<?> clazz = this.f11260a;
        kotlin.jvm.internal.l.g(clazz, "clazz");
        Method method = C1629b.a().f11232c;
        if (method == null) {
            bool = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            kotlin.jvm.internal.l.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // Ui.g
    public final boolean o() {
        return this.f11260a.isEnum();
    }

    @Override // Ui.g
    public final Collection q() {
        Field[] declaredFields = this.f11260a.getDeclaredFields();
        kotlin.jvm.internal.l.f(declaredFields, "getDeclaredFields(...)");
        return Fj.t.M(Fj.t.H(Fj.t.C(p042bi.n.L(declaredFields), q.f11257a), r.f11258a));
    }

    @Override // Ui.g
    public final boolean r() throws IllegalAccessException, InvocationTargetException {
        Boolean bool;
        Class<?> clazz = this.f11260a;
        kotlin.jvm.internal.l.g(clazz, "clazz");
        Method method = C1629b.a().f11230a;
        if (method == null) {
            bool = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            kotlin.jvm.internal.l.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // Ui.g
    public final Collection t() {
        Class<?>[] declaredClasses = this.f11260a.getDeclaredClasses();
        kotlin.jvm.internal.l.f(declaredClasses, "getDeclaredClasses(...)");
        return Fj.t.M(Fj.t.I(Fj.t.C(p042bi.n.L(declaredClasses), l.f11251a), m.f11252a));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        J3.I.b(t.class, sb2, ": ");
        sb2.append(this.f11260a);
        return sb2.toString();
    }

    @Override // Ui.g
    public final Collection v() {
        Method[] declaredMethods = this.f11260a.getDeclaredMethods();
        kotlin.jvm.internal.l.f(declaredMethods, "getDeclaredMethods(...)");
        return Fj.t.M(Fj.t.H(new Fj.e(p042bi.n.L(declaredMethods), true, new n(this, 0)), s.f11259a));
    }

    @Override // Ui.g
    public final Fj.i<Ui.j> w() throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        Class<?> clazz = this.f11260a;
        kotlin.jvm.internal.l.g(clazz, "clazz");
        Method method = C1629b.a().f11231b;
        if (method == null) {
            clsArr = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            kotlin.jvm.internal.l.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
            clsArr = (Class[]) objInvoke;
        }
        if (clsArr == null) {
            return Fj.d.f4468a;
        }
        ArrayList arrayList = new ArrayList(clsArr.length);
        for (Class cls : clsArr) {
            arrayList.add(new v(cls));
        }
        return p042bi.v.Q(arrayList);
    }

    @Override // Ui.d
    public final InterfaceC2500a x(p087dj.c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.l.g(fqName, "fqName");
        Class<?> cls = this.f11260a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return B3.h.j(declaredAnnotations, fqName);
    }
}
