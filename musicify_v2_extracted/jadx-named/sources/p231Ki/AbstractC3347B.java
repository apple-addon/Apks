package p231Ki;

import bi.C10083v;
import bi.C10085x;
import dj.C18164c;
import dj.C18167f;
import dj.C18169h;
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
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p106Ei.AbstractC1163q0;
import p106Ei.C1161p0;
import p189Ii.C2426a;
import p189Ii.C2427b;
import p189Ii.C2428c;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6843d;
import p435Ui.InterfaceC6855p;
import p435Ui.InterfaceC6857r;

/* JADX INFO: renamed from: Ki.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3347B extends AbstractC3379x implements InterfaceC6843d, InterfaceC6857r, InterfaceC6855p {
    @Override // p435Ui.InterfaceC6857r
    /* JADX INFO: renamed from: G */
    public final boolean mo5220G() {
        return Modifier.isStatic(mo5221H().getModifiers());
    }

    /* JADX INFO: renamed from: H */
    public abstract Member mo5221H();

    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    /* JADX INFO: renamed from: I */
    public final ArrayList m5222I(Type[] typeArr, Annotation[][] annotationArr, boolean z10) throws IllegalAccessException, InvocationTargetException {
        Method method;
        ArrayList arrayList;
        AbstractC3352G c3366k;
        AbstractC3352G c3350e;
        String str;
        boolean z11;
        C3358c.a aVar;
        ArrayList arrayList2 = new ArrayList(typeArr.length);
        C3358c c3358c = C3358c.f11360a;
        Member member = mo5221H();
        C19981l.m26525g(member, "member");
        C3358c.a aVar2 = C3358c.f11361b;
        if (aVar2 == null) {
            synchronized (c3358c) {
                aVar2 = C3358c.f11361b;
                if (aVar2 == null) {
                    Class<?> cls = member.getClass();
                    try {
                        aVar = new C3358c.a(cls.getMethod("getParameters", new Class[0]), C3361f.m5238d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", new Class[0]));
                    } catch (NoSuchMethodException unused) {
                        aVar = new C3358c.a(null, null);
                    }
                    C3358c.f11361b = aVar;
                    aVar2 = aVar;
                }
            }
        }
        Method method2 = aVar2.f11362a;
        if (method2 == null || (method = aVar2.f11363b) == null) {
            arrayList = null;
        } else {
            Object objInvoke = method2.invoke(member, new Object[0]);
            C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) objInvoke;
            arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                Object objInvoke2 = method.invoke(obj, new Object[0]);
                C19981l.m26523e(objInvoke2, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) objInvoke2);
            }
        }
        int size = arrayList != null ? arrayList.size() - typeArr.length : 0;
        int length = typeArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Type type = typeArr[i10];
            C19981l.m26525g(type, "type");
            boolean z12 = type instanceof Class;
            if (z12) {
                Class cls2 = (Class) type;
                if (cls2.isPrimitive()) {
                    c3350e = new C3350E(cls2);
                } else {
                    if (!(type instanceof GenericArrayType) || (z12 && ((Class) type).isArray())) {
                        c3366k = new C3366k(type);
                    } else {
                        c3366k = type instanceof WildcardType ? new C3355J((WildcardType) type) : new C3377v(type);
                    }
                    c3350e = c3366k;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    c3366k = new C3366k(type);
                } else {
                    c3366k = new C3366k(type);
                }
                c3350e = c3366k;
            }
            if (arrayList != null) {
                str = (String) C10083v.m14449e0(i10 + size, arrayList);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i10 + '+' + size + " (name=" + getName() + " type=" + c3350e + ") in " + this).toString());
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
            arrayList2.add(new C3354I(c3350e, annotationArr[i10], str, z11));
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC3347B) && C19981l.m26521c(mo5221H(), ((AbstractC3347B) obj).mo5221H());
    }

    @Override // p435Ui.InterfaceC6843d
    public final Collection getAnnotations() {
        Member memberMo5221H = mo5221H();
        C19981l.m26523e(memberMo5221H, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberMo5221H).getDeclaredAnnotations();
        return declaredAnnotations != null ? C0236h.m490k(declaredAnnotations) : C10085x.f36819a;
    }

    @Override // p435Ui.InterfaceC6858s
    public final C18167f getName() {
        String name = mo5221H().getName();
        return name != null ? C18167f.m24182o(name) : C18169h.f58418a;
    }

    @Override // p435Ui.InterfaceC6857r
    public final AbstractC1163q0 getVisibility() {
        int modifiers = mo5221H().getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return C1161p0.h.f3458d;
        }
        if (Modifier.isPrivate(modifiers)) {
            return C1161p0.e.f3455d;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? C2428c.f7917d : C2427b.f7916d;
        }
        return C2426a.f7915d;
    }

    public final int hashCode() {
        return mo5221H().hashCode();
    }

    @Override // p435Ui.InterfaceC6855p
    /* JADX INFO: renamed from: i */
    public final C3375t mo5223i() {
        Class<?> declaringClass = mo5221H().getDeclaringClass();
        C19981l.m26524f(declaringClass, "getDeclaringClass(...)");
        return new C3375t(declaringClass);
    }

    @Override // p435Ui.InterfaceC6857r
    public final boolean isAbstract() {
        return Modifier.isAbstract(mo5221H().getModifiers());
    }

    @Override // p435Ui.InterfaceC6857r
    public final boolean isFinal() {
        return Modifier.isFinal(mo5221H().getModifiers());
    }

    public final String toString() {
        return getClass().getName() + ": " + mo5221H();
    }

    @Override // p435Ui.InterfaceC6843d
    /* JADX INFO: renamed from: x */
    public final InterfaceC6840a mo5224x(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        Member memberMo5221H = mo5221H();
        C19981l.m26523e(memberMo5221H, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberMo5221H).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return C0236h.m489j(declaredAnnotations, fqName);
        }
        return null;
    }
}
