package Ji;

import Gj.w;
import J3.I;
import Ki.C1633f;
import Ni.B;
import Wi.C2673d;
import Wi.u;
import Wi.x;
import Xi.b.C0283b;
import Xi.b.c;
import Xi.b.d;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f9412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Xi.a f9413b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
        public static f a(Class klass) throws InvocationTargetException {
            Xi.a aVar;
            u.a dVar;
            Xi.a.EnumC0281a enumC0281a;
            l.g(klass, "klass");
            Xi.b bVar = new Xi.b();
            bVar.f26443a = null;
            bVar.f26444b = null;
            bVar.f26445c = 0;
            bVar.f26446d = null;
            bVar.f26447e = null;
            bVar.f26448f = null;
            bVar.f26449g = null;
            bVar.f26450h = null;
            C5258b c5258bS = D1.c.s(klass.getDeclaredAnnotations());
            while (c5258bS.hasNext()) {
                Annotation annotation = (Annotation) c5258bS.next();
                l.d(annotation);
                Class clsH = p287ni.a.h(p287ni.a.f(annotation));
                p087dj.b bVarA = C1633f.a(clsH);
                p087dj.c cVarA = bVarA.a();
                if (cVarA.equals(B.f13453a)) {
                    dVar = bVar.new C0283b();
                } else if (cVarA.equals(B.f13466o)) {
                    dVar = bVar.new c();
                } else if (Xi.b.f26441i || bVar.f26449g != null || (enumC0281a = (Xi.a.EnumC0281a) Xi.b.f26442j.get(bVarA)) == null) {
                    dVar = null;
                } else {
                    bVar.f26449g = enumC0281a;
                    dVar = bVar.new d();
                }
                if (dVar != null) {
                    c.c(dVar, annotation, clsH);
                }
            }
            p065cj.e eVar = p065cj.e.f37353g;
            if (bVar.f26449g == null || bVar.f26443a == null) {
                aVar = null;
            } else {
                p065cj.e eVar2 = new p065cj.e(bVar.f26443a, (bVar.f26445c & 8) != 0);
                if (eVar2.b(eVar)) {
                    Xi.a.EnumC0281a enumC0281a2 = bVar.f26449g;
                    if ((enumC0281a2 == Xi.a.EnumC0281a.CLASS || enumC0281a2 == Xi.a.EnumC0281a.FILE_FACADE || enumC0281a2 == Xi.a.EnumC0281a.MULTIFILE_CLASS_PART) && bVar.f26446d == null) {
                        aVar = null;
                    }
                } else {
                    bVar.f26448f = bVar.f26446d;
                    bVar.f26446d = null;
                }
                String[] strArr = bVar.f26450h;
                if (strArr != null) {
                    p065cj.a.a(strArr);
                }
                aVar = new Xi.a(bVar.f26449g, eVar2, bVar.f26446d, bVar.f26448f, bVar.f26447e, bVar.f26444b, bVar.f26445c);
            }
            if (aVar == null) {
                return null;
            }
            return new f(klass, aVar);
        }
    }

    public f() {
        throw null;
    }

    public f(Class cls, Xi.a aVar) {
        this.f9412a = cls;
        this.f9413b = aVar;
    }

    @Override // Wi.u
    public final void a(u.c cVar) {
        Class<?> klass = this.f9412a;
        l.g(klass, "klass");
        C5258b c5258bS = D1.c.s(klass.getDeclaredAnnotations());
        while (c5258bS.hasNext()) {
            Annotation annotation = (Annotation) c5258bS.next();
            l.d(annotation);
            c.b(cVar, annotation);
        }
        cVar.a();
    }

    @Override // Wi.u
    public final Xi.a b() {
        return this.f9413b;
    }

    @Override // Wi.u
    public final void c(C2673d c2673d) throws InvocationTargetException {
        Class<?> klass = this.f9412a;
        l.g(klass, "klass");
        C5258b c5258bS = D1.c.s(klass.getDeclaredMethods());
        while (c5258bS.hasNext()) {
            Method method = (Method) c5258bS.next();
            p087dj.f fVarO = p087dj.f.o(method.getName());
            StringBuilder sb2 = new StringBuilder("(");
            C5258b c5258bS2 = D1.c.s(method.getParameterTypes());
            while (c5258bS2.hasNext()) {
                Class cls = (Class) c5258bS2.next();
                l.d(cls);
                sb2.append(C1633f.b(cls));
            }
            sb2.append(")");
            Class<?> returnType = method.getReturnType();
            l.f(returnType, "getReturnType(...)");
            sb2.append(C1633f.b(returnType));
            String string = sb2.toString();
            l.f(string, "toString(...)");
            C2673d.a aVarA = c2673d.a(fVarO, string);
            C5258b c5258bS3 = D1.c.s(method.getDeclaredAnnotations());
            while (c5258bS3.hasNext()) {
                Annotation annotation = (Annotation) c5258bS3.next();
                l.d(annotation);
                c.b(aVarA, annotation);
            }
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            l.f(parameterAnnotations, "getParameterAnnotations(...)");
            Annotation[][] annotationArr = parameterAnnotations;
            int length = annotationArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                C5258b c5258bS4 = D1.c.s(annotationArr[i10]);
                while (c5258bS4.hasNext()) {
                    Annotation annotation2 = (Annotation) c5258bS4.next();
                    Class clsH = p287ni.a.h(p287ni.a.f(annotation2));
                    Wi.k kVarC = aVarA.c(i10, C1633f.a(clsH), new b(annotation2));
                    if (kVarC != null) {
                        c.c(kVarC, annotation2, clsH);
                    }
                }
            }
            aVarA.a();
        }
        C5258b c5258bS5 = D1.c.s(klass.getDeclaredConstructors());
        while (c5258bS5.hasNext()) {
            Constructor constructor = (Constructor) c5258bS5.next();
            p087dj.f fVar = p087dj.h.f56913e;
            l.d(constructor);
            StringBuilder sb3 = new StringBuilder("(");
            C5258b c5258bS6 = D1.c.s(constructor.getParameterTypes());
            while (c5258bS6.hasNext()) {
                Class cls2 = (Class) c5258bS6.next();
                l.d(cls2);
                sb3.append(C1633f.b(cls2));
            }
            sb3.append(")V");
            String string2 = sb3.toString();
            l.f(string2, "toString(...)");
            C2673d.a aVarA2 = c2673d.a(fVar, string2);
            C5258b c5258bS7 = D1.c.s(constructor.getDeclaredAnnotations());
            while (c5258bS7.hasNext()) {
                Annotation annotation3 = (Annotation) c5258bS7.next();
                l.d(annotation3);
                c.b(aVarA2, annotation3);
            }
            Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
            l.d(parameterAnnotations2);
            if (parameterAnnotations2.length != 0) {
                int length2 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                int length3 = parameterAnnotations2.length;
                for (int i11 = 0; i11 < length3; i11++) {
                    C5258b c5258bS8 = D1.c.s(parameterAnnotations2[i11]);
                    while (c5258bS8.hasNext()) {
                        Annotation annotation4 = (Annotation) c5258bS8.next();
                        Class clsH2 = p287ni.a.h(p287ni.a.f(annotation4));
                        Wi.k kVarC2 = aVarA2.c(i11 + length2, C1633f.a(clsH2), new b(annotation4));
                        if (kVarC2 != null) {
                            c.c(kVarC2, annotation4, clsH2);
                        }
                    }
                }
            }
            aVarA2.a();
        }
        C5258b c5258bS9 = D1.c.s(klass.getDeclaredFields());
        while (c5258bS9.hasNext()) {
            Field field = (Field) c5258bS9.next();
            p087dj.f fVarO2 = p087dj.f.o(field.getName());
            Class<?> type = field.getType();
            l.f(type, "getType(...)");
            String desc = C1633f.b(type);
            l.g(desc, "desc");
            String strE = fVarO2.e();
            l.f(strE, "asString(...)");
            x xVar = new x(strE + '#' + desc);
            ArrayList arrayList = new ArrayList();
            C5258b c5258bS10 = D1.c.s(field.getDeclaredAnnotations());
            while (c5258bS10.hasNext()) {
                Annotation annotation5 = (Annotation) c5258bS10.next();
                l.d(annotation5);
                Class clsH3 = p287ni.a.h(p287ni.a.f(annotation5));
                Wi.k kVarQ = c2673d.f25085a.q(C1633f.a(clsH3), new b(annotation5), arrayList);
                if (kVarQ != null) {
                    c.c(kVarQ, annotation5, clsH3);
                }
            }
            if (!arrayList.isEmpty()) {
                c2673d.f25086b.put(xVar, arrayList);
            }
        }
    }

    @Override // Wi.u
    public final p087dj.b e() {
        return C1633f.a(this.f9412a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return l.c(this.f9412a, ((f) obj).f9412a);
        }
        return false;
    }

    @Override // Wi.u
    public final String getLocation() {
        return w.C(this.f9412a.getName(), '.', '/').concat(".class");
    }

    public final int hashCode() {
        return this.f9412a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        I.b(f.class, sb2, ": ");
        sb2.append(this.f9412a);
        return sb2.toString();
    }
}
