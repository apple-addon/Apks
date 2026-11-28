package Ji;

import Bi.p;
import Bi.s;
import Ki.C1633f;
import Wi.u;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.l;
import p042bi.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static p190ij.f a(Class cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            p087dj.b bVarA = C1633f.a(cls);
            String str = Di.c.f2901a;
            p087dj.c fqName = bVarA.a();
            l.g(fqName, "fqName");
            p087dj.b bVar = Di.c.f2908h.get(fqName.f56897a);
            if (bVar != null) {
                bVarA = bVar;
            }
            return new p190ij.f(bVarA, i10);
        }
        if (cls.equals(Void.TYPE)) {
            p087dj.c cVarG = s.a.f1525d.g();
            return new p190ij.f(new p087dj.b(cVarG.b(), cVarG.f56897a.f()), i10);
        }
        p pVarP = p249lj.c.g(cls.getName()).p();
        l.f(pVarP, "getPrimitiveType(...)");
        if (i10 > 0) {
            p087dj.c topLevelFqName = pVarP.g();
            l.g(topLevelFqName, "topLevelFqName");
            return new p190ij.f(new p087dj.b(topLevelFqName.b(), topLevelFqName.f56897a.f()), i10 - 1);
        }
        p087dj.c topLevelFqName2 = pVarP.o();
        l.g(topLevelFqName2, "topLevelFqName");
        return new p190ij.f(new p087dj.b(topLevelFqName2.b(), topLevelFqName2.f56897a.f()), i10);
    }

    public static void b(u.c cVar, Annotation annotation) throws InvocationTargetException {
        Class clsH = p287ni.a.h(p287ni.a.f(annotation));
        u.a aVarB = cVar.b(C1633f.a(clsH), new b(annotation));
        if (aVarB != null) {
            c(aVarB, annotation, clsH);
        }
    }

    public static void c(u.a aVar, Annotation annotation, Class cls) throws InvocationTargetException {
        C5258b c5258bS = D1.c.s(cls.getDeclaredMethods());
        while (c5258bS.hasNext()) {
            Method method = (Method) c5258bS.next();
            int i10 = 0;
            try {
                Object objInvoke = method.invoke(annotation, new Object[0]);
                l.d(objInvoke);
                p087dj.f fVarO = p087dj.f.o(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    aVar.b(fVarO, a((Class) objInvoke));
                } else if (h.f9416a.contains(enclosingClass)) {
                    aVar.c(fVarO, objInvoke);
                } else {
                    List<p445vi.d<? extends Object>> list = C1633f.f11240a;
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        l.d(enclosingClass);
                        aVar.d(fVarO, C1633f.a(enclosingClass), p087dj.f.o(((Enum) objInvoke).name()));
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        l.f(interfaces, "getInterfaces(...)");
                        Class cls2 = (Class) n.f0(interfaces);
                        l.d(cls2);
                        u.a aVarE = aVar.e(C1633f.a(cls2), fVarO);
                        if (aVarE != null) {
                            c(aVarE, (Annotation) objInvoke, cls2);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        u.b bVarF = aVar.f(fVarO);
                        if (bVarF != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            if (componentType.isEnum()) {
                                p087dj.b bVarA = C1633f.a(componentType);
                                Object[] objArr = (Object[]) objInvoke;
                                int length = objArr.length;
                                while (i10 < length) {
                                    Object obj = objArr[i10];
                                    l.e(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                    bVarF.e(bVarA, p087dj.f.o(((Enum) obj).name()));
                                    i10++;
                                }
                            } else if (componentType.equals(Class.class)) {
                                Object[] objArr2 = (Object[]) objInvoke;
                                int length2 = objArr2.length;
                                while (i10 < length2) {
                                    Object obj2 = objArr2[i10];
                                    l.e(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                    bVarF.b(a((Class) obj2));
                                    i10++;
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                Object[] objArr3 = (Object[]) objInvoke;
                                int length3 = objArr3.length;
                                while (i10 < length3) {
                                    Object obj3 = objArr3[i10];
                                    u.a aVarC = bVarF.c(C1633f.a(componentType));
                                    if (aVarC != null) {
                                        l.e(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                        c(aVarC, (Annotation) obj3, componentType);
                                    }
                                    i10++;
                                }
                            } else {
                                Object[] objArr4 = (Object[]) objInvoke;
                                int length4 = objArr4.length;
                                while (i10 < length4) {
                                    bVarF.d(objArr4[i10]);
                                    i10++;
                                }
                            }
                            bVarF.a();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.a();
    }
}
