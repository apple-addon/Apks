package p210Ji;

import bi.C10075n;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p040Bi.C0428s;
import p040Bi.EnumC0425p;
import p067D1.C0748c;
import p084Di.C0880c;
import p231Ki.C3361f;
import p476Wi.InterfaceC7507u;
import p699ij.C19226f;
import p754lj.EnumC20409c;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Ji.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2931c {
    /* JADX INFO: renamed from: a */
    public static C19226f m4749a(Class cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            C18163b c18163bM5235a = C3361f.m5235a(cls);
            String str = C0880c.f2903a;
            C18164c fqName = c18163bM5235a.m24160a();
            C19981l.m26525g(fqName, "fqName");
            C18163b c18163b = C0880c.f2910h.get(fqName.f58406a);
            if (c18163b != null) {
                c18163bM5235a = c18163b;
            }
            return new C19226f(c18163bM5235a, i10);
        }
        if (cls.equals(Void.TYPE)) {
            C18164c c18164cM24178g = C0428s.a.f1514d.m24178g();
            return new C19226f(new C18163b(c18164cM24178g.m24169b(), c18164cM24178g.f58406a.m24177f()), i10);
        }
        EnumC0425p enumC0425pM26906p = EnumC20409c.m26903g(cls.getName()).m26906p();
        C19981l.m26524f(enumC0425pM26906p, "getPrimitiveType(...)");
        if (i10 > 0) {
            C18164c topLevelFqName = enumC0425pM26906p.m793g();
            C19981l.m26525g(topLevelFqName, "topLevelFqName");
            return new C19226f(new C18163b(topLevelFqName.m24169b(), topLevelFqName.f58406a.m24177f()), i10 - 1);
        }
        C18164c topLevelFqName2 = enumC0425pM26906p.m795o();
        C19981l.m26525g(topLevelFqName2, "topLevelFqName");
        return new C19226f(new C18163b(topLevelFqName2.m24169b(), topLevelFqName2.f58406a.m24177f()), i10);
    }

    /* JADX INFO: renamed from: b */
    public static void m4750b(InterfaceC7507u.c cVar, Annotation annotation) throws InvocationTargetException {
        Class clsM27451h = C20883a.m27451h(C20883a.m27449f(annotation));
        InterfaceC7507u.a aVarMo321b = cVar.mo321b(C3361f.m5235a(clsM27451h), new C2930b(annotation));
        if (aVarMo321b != null) {
            m4751c(aVarMo321b, annotation, clsM27451h);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m4751c(InterfaceC7507u.a aVar, Annotation annotation, Class cls) throws InvocationTargetException {
        C19971b c19971bM1378s = C0748c.m1378s(cls.getDeclaredMethods());
        while (c19971bM1378s.hasNext()) {
            Method method = (Method) c19971bM1378s.next();
            int i10 = 0;
            try {
                Object objInvoke = method.invoke(annotation, new Object[0]);
                C19981l.m26522d(objInvoke);
                C18167f c18167fM24182o = C18167f.m24182o(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    aVar.mo9935b(c18167fM24182o, m4749a((Class) objInvoke));
                } else if (C2936h.f9528a.contains(enclosingClass)) {
                    aVar.mo9936c(c18167fM24182o, objInvoke);
                } else {
                    List<InterfaceC23815d<? extends Object>> list = C3361f.f11366a;
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        C19981l.m26522d(enclosingClass);
                        aVar.mo9937d(c18167fM24182o, C3361f.m5235a(enclosingClass), C18167f.m24182o(((Enum) objInvoke).name()));
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        C19981l.m26524f(interfaces, "getInterfaces(...)");
                        Class cls2 = (Class) C10075n.m14372f0(interfaces);
                        C19981l.m26522d(cls2);
                        InterfaceC7507u.a aVarMo9938e = aVar.mo9938e(C3361f.m5235a(cls2), c18167fM24182o);
                        if (aVarMo9938e != null) {
                            m4751c(aVarMo9938e, (Annotation) objInvoke, cls2);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        InterfaceC7507u.b bVarMo9939f = aVar.mo9939f(c18167fM24182o);
                        if (bVarMo9939f != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            if (componentType.isEnum()) {
                                C18163b c18163bM5235a = C3361f.m5235a(componentType);
                                Object[] objArr = (Object[]) objInvoke;
                                int length = objArr.length;
                                while (i10 < length) {
                                    Object obj = objArr[i10];
                                    C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                    bVarMo9939f.mo9945e(c18163bM5235a, C18167f.m24182o(((Enum) obj).name()));
                                    i10++;
                                }
                            } else if (componentType.equals(Class.class)) {
                                Object[] objArr2 = (Object[]) objInvoke;
                                int length2 = objArr2.length;
                                while (i10 < length2) {
                                    Object obj2 = objArr2[i10];
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                    bVarMo9939f.mo9942b(m4749a((Class) obj2));
                                    i10++;
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                Object[] objArr3 = (Object[]) objInvoke;
                                int length3 = objArr3.length;
                                while (i10 < length3) {
                                    Object obj3 = objArr3[i10];
                                    InterfaceC7507u.a aVarMo9943c = bVarMo9939f.mo9943c(C3361f.m5235a(componentType));
                                    if (aVarMo9943c != null) {
                                        C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                        m4751c(aVarMo9943c, (Annotation) obj3, componentType);
                                    }
                                    i10++;
                                }
                            } else {
                                Object[] objArr4 = (Object[]) objInvoke;
                                int length4 = objArr4.length;
                                while (i10 < length4) {
                                    bVarMo9939f.mo9944d(objArr4[i10]);
                                    i10++;
                                }
                            }
                            bVarMo9939f.mo9941a();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.mo9940a();
    }
}
