package Ki;

import Ei.p0;
import Ei.q0;
import Ui.InterfaceC2500a;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class B extends x implements Ui.d, Ui.r, Ui.p {
    @Override // Ui.r
    public final boolean G() {
        return Modifier.isStatic(H().getModifiers());
    }

    public abstract Member H();

    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    public final ArrayList I(Type[] typeArr, Annotation[][] annotationArr, boolean z10) throws IllegalAccessException, InvocationTargetException {
        Method method;
        ArrayList arrayList;
        G kVar;
        G e10;
        String str;
        boolean z11;
        C1630c.a aVar;
        ArrayList arrayList2 = new ArrayList(typeArr.length);
        C1630c c1630c = C1630c.f11234a;
        Member member = H();
        kotlin.jvm.internal.l.g(member, "member");
        C1630c.a aVar2 = C1630c.f11235b;
        if (aVar2 == null) {
            synchronized (c1630c) {
                aVar2 = C1630c.f11235b;
                if (aVar2 == null) {
                    Class<?> cls = member.getClass();
                    try {
                        aVar = new C1630c.a(cls.getMethod("getParameters", new Class[0]), C1633f.d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", new Class[0]));
                    } catch (NoSuchMethodException unused) {
                        aVar = new C1630c.a(null, null);
                    }
                    C1630c.f11235b = aVar;
                    aVar2 = aVar;
                }
            }
        }
        Method method2 = aVar2.f11236a;
        if (method2 == null || (method = aVar2.f11237b) == null) {
            arrayList = null;
        } else {
            Object objInvoke = method2.invoke(member, new Object[0]);
            kotlin.jvm.internal.l.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) objInvoke;
            arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                Object objInvoke2 = method.invoke(obj, new Object[0]);
                kotlin.jvm.internal.l.e(objInvoke2, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) objInvoke2);
            }
        }
        int size = arrayList != null ? arrayList.size() - typeArr.length : 0;
        int length = typeArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Type type = typeArr[i10];
            kotlin.jvm.internal.l.g(type, "type");
            boolean z12 = type instanceof Class;
            if (z12) {
                Class cls2 = (Class) type;
                if (cls2.isPrimitive()) {
                    e10 = new E(cls2);
                } else {
                    if (!(type instanceof GenericArrayType) || (z12 && ((Class) type).isArray())) {
                        kVar = new k(type);
                    } else {
                        kVar = type instanceof WildcardType ? new J((WildcardType) type) : new v(type);
                    }
                    e10 = kVar;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    kVar = new k(type);
                } else {
                    kVar = new k(type);
                }
                e10 = kVar;
            }
            if (arrayList != null) {
                str = (String) p042bi.v.e0(i10 + size, arrayList);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i10 + '+' + size + " (name=" + getName() + " type=" + e10 + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            if (z10) {
                z11 = true;
                if (i10 != typeArr.length - 1) {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            arrayList2.add(new I(e10, annotationArr[i10], str, z11));
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof B) && kotlin.jvm.internal.l.c(H(), ((B) obj).H());
    }

    @Override // Ui.d
    public final Collection getAnnotations() {
        Member memberH = H();
        kotlin.jvm.internal.l.e(memberH, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberH).getDeclaredAnnotations();
        return declaredAnnotations != null ? B3.h.k(declaredAnnotations) : p042bi.x.f36258a;
    }

    @Override // Ui.s
    public final p087dj.f getName() {
        String name = H().getName();
        return name != null ? p087dj.f.o(name) : p087dj.h.f56909a;
    }

    @Override // Ui.r
    public final q0 getVisibility() {
        int modifiers = H().getModifiers();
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

    public final int hashCode() {
        return H().hashCode();
    }

    @Override // Ui.p
    public final t i() {
        Class<?> declaringClass = H().getDeclaringClass();
        kotlin.jvm.internal.l.f(declaringClass, "getDeclaringClass(...)");
        return new t(declaringClass);
    }

    @Override // Ui.r
    public final boolean isAbstract() {
        return Modifier.isAbstract(H().getModifiers());
    }

    @Override // Ui.r
    public final boolean isFinal() {
        return Modifier.isFinal(H().getModifiers());
    }

    public final String toString() {
        return getClass().getName() + ": " + H();
    }

    @Override // Ui.d
    public final InterfaceC2500a x(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        Member memberH = H();
        kotlin.jvm.internal.l.e(memberH, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberH).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return B3.h.j(declaredAnnotations, fqName);
        }
        return null;
    }
}
