package p231Ki;

import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import dj.C18164c;
import dj.C18167f;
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
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p106Ei.AbstractC1163q0;
import p106Ei.C1161p0;
import p128Fj.C1455d;
import p128Fj.C1456e;
import p128Fj.C1471t;
import p128Fj.InterfaceC1460i;
import p149Gj.C1708A;
import p189Ii.C2426a;
import p189Ii.C2427b;
import p189Ii.C2428c;
import p195J3.C2460I;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6843d;
import p435Ui.InterfaceC6846g;
import p435Ui.InterfaceC6849j;
import p435Ui.InterfaceC6857r;
import p688i6.C19112q;

/* JADX INFO: renamed from: Ki.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3375t extends AbstractC3379x implements InterfaceC6843d, InterfaceC6857r, InterfaceC6846g {

    /* JADX INFO: renamed from: a */
    public final Class<?> f11386a;

    public C3375t(Class<?> klass) {
        C19981l.m26525g(klass, "klass");
        this.f11386a = klass;
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: D */
    public final boolean mo5243D() {
        return this.f11386a.isInterface();
    }

    @Override // p435Ui.InterfaceC6857r
    /* JADX INFO: renamed from: G */
    public final boolean mo5220G() {
        return Modifier.isStatic(this.f11386a.getModifiers());
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: b */
    public final Collection<InterfaceC6849j> mo5244b() {
        Class<?> cls = this.f11386a;
        if (C19981l.m26521c(cls, Object.class)) {
            return C10085x.f36819a;
        }
        C19112q c19112q = new C19112q(2);
        Type genericSuperclass = cls.getGenericSuperclass();
        c19112q.m25320a(genericSuperclass != null ? genericSuperclass : Object.class);
        c19112q.m25321b(cls.getGenericInterfaces());
        ArrayList arrayList = (ArrayList) c19112q.f61234a;
        List listM14390t = C10076o.m14390t(arrayList.toArray(new Type[arrayList.size()]));
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(listM14390t, 10));
        Iterator it = listM14390t.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C3377v((Type) it.next()));
        }
        return arrayList2;
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: c */
    public final C18164c mo5245c() {
        return C3361f.m5235a(this.f11386a).m24160a();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3375t) {
            return C19981l.m26521c(this.f11386a, ((C3375t) obj).f11386a);
        }
        return false;
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: f */
    public final Collection mo5246f() {
        Constructor<?>[] declaredConstructors = this.f11386a.getDeclaredConstructors();
        C19981l.m26524f(declaredConstructors, "getDeclaredConstructors(...)");
        return C1471t.m2521M(C1471t.m2516H(C1471t.m2511C(C10075n.m14352L(declaredConstructors), C3370o.f11381a), C3371p.f11382a));
    }

    @Override // p435Ui.InterfaceC6843d
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class<?> cls = this.f11386a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? C10085x.f36819a : C0236h.m490k(declaredAnnotations);
    }

    @Override // p435Ui.InterfaceC6858s
    public final C18167f getName() {
        Class<?> cls = this.f11386a;
        return cls.isAnonymousClass() ? C18167f.m24182o(C1708A.m2876g0(cls.getName(), ".")) : C18167f.m24182o(cls.getSimpleName());
    }

    @Override // p435Ui.InterfaceC6864y
    public final ArrayList getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f11386a.getTypeParameters();
        C19981l.m26524f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new C3353H(typeVariable));
        }
        return arrayList;
    }

    @Override // p435Ui.InterfaceC6857r
    public final AbstractC1163q0 getVisibility() {
        int modifiers = this.f11386a.getModifiers();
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

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: h */
    public final ArrayList mo5247h() {
        Class<?> clazz = this.f11386a;
        C19981l.m26525g(clazz, "clazz");
        Method method = C3357b.m5234a().f11359d;
        Object[] objArr = method == null ? null : (Object[]) method.invoke(clazz, new Object[0]);
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new C3351F(obj));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.f11386a.hashCode();
    }

    @Override // p435Ui.InterfaceC6857r
    public final boolean isAbstract() {
        return Modifier.isAbstract(this.f11386a.getModifiers());
    }

    @Override // p435Ui.InterfaceC6857r
    public final boolean isFinal() {
        return Modifier.isFinal(this.f11386a.getModifiers());
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: j */
    public final boolean mo5248j() {
        return this.f11386a.isAnnotation();
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: k */
    public final C3375t mo5249k() {
        Class<?> declaringClass = this.f11386a.getDeclaringClass();
        if (declaringClass != null) {
            return new C3375t(declaringClass);
        }
        return null;
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: l */
    public final boolean mo5250l() throws IllegalAccessException, InvocationTargetException {
        Boolean bool;
        Class<?> clazz = this.f11386a;
        C19981l.m26525g(clazz, "clazz");
        Method method = C3357b.m5234a().f11358c;
        if (method == null) {
            bool = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: o */
    public final boolean mo5251o() {
        return this.f11386a.isEnum();
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: q */
    public final Collection mo5252q() {
        Field[] declaredFields = this.f11386a.getDeclaredFields();
        C19981l.m26524f(declaredFields, "getDeclaredFields(...)");
        return C1471t.m2521M(C1471t.m2516H(C1471t.m2511C(C10075n.m14352L(declaredFields), C3372q.f11383a), C3373r.f11384a));
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: r */
    public final boolean mo5253r() throws IllegalAccessException, InvocationTargetException {
        Boolean bool;
        Class<?> clazz = this.f11386a;
        C19981l.m26525g(clazz, "clazz");
        Method method = C3357b.m5234a().f11356a;
        if (method == null) {
            bool = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: t */
    public final Collection mo5254t() {
        Class<?>[] declaredClasses = this.f11386a.getDeclaredClasses();
        C19981l.m26524f(declaredClasses, "getDeclaredClasses(...)");
        return C1471t.m2521M(C1471t.m2517I(C1471t.m2511C(C10075n.m14352L(declaredClasses), C3367l.f11377a), C3368m.f11378a));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        C2460I.m3874b(C3375t.class, sb2, ": ");
        sb2.append(this.f11386a);
        return sb2.toString();
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: v */
    public final Collection mo5255v() {
        Method[] declaredMethods = this.f11386a.getDeclaredMethods();
        C19981l.m26524f(declaredMethods, "getDeclaredMethods(...)");
        return C1471t.m2521M(C1471t.m2516H(new C1456e(C10075n.m14352L(declaredMethods), true, new C3369n(this, 0)), C3374s.f11385a));
    }

    @Override // p435Ui.InterfaceC6846g
    /* JADX INFO: renamed from: w */
    public final InterfaceC1460i<InterfaceC6849j> mo5256w() throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        Class<?> clazz = this.f11386a;
        C19981l.m26525g(clazz, "clazz");
        Method method = C3357b.m5234a().f11357b;
        if (method == null) {
            clsArr = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
            clsArr = (Class[]) objInvoke;
        }
        if (clsArr == null) {
            return C1455d.f4488a;
        }
        ArrayList arrayList = new ArrayList(clsArr.length);
        for (Class cls : clsArr) {
            arrayList.add(new C3377v(cls));
        }
        return C10083v.m14430Q(arrayList);
    }

    @Override // p435Ui.InterfaceC6843d
    /* JADX INFO: renamed from: x */
    public final InterfaceC6840a mo5224x(C18164c fqName) {
        Annotation[] declaredAnnotations;
        C19981l.m26525g(fqName, "fqName");
        Class<?> cls = this.f11386a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return C0236h.m489j(declaredAnnotations, fqName);
    }
}
