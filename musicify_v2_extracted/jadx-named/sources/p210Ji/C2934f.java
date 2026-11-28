package p210Ji;

import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import dj.C18169h;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p067D1.C0748c;
import p149Gj.C1732w;
import p195J3.C2460I;
import p231Ki.C3361f;
import p291Ni.C4003B;
import p476Wi.C7490d;
import p476Wi.C7497k;
import p476Wi.C7510x;
import p476Wi.InterfaceC7507u;
import p495Xi.C7849a;
import p495Xi.C7850b;
import p495Xi.C7850b.b;
import p495Xi.C7850b.c;
import p495Xi.C7850b.d;
import p583cj.C10367a;
import p583cj.C10371e;

/* JADX INFO: renamed from: Ji.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2934f implements InterfaceC7507u {

    /* JADX INFO: renamed from: a */
    public final Class<?> f9524a;

    /* JADX INFO: renamed from: b */
    public final C7849a f9525b;

    /* JADX INFO: renamed from: Ji.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
        /* JADX INFO: renamed from: a */
        public static C2934f m4769a(Class klass) throws InvocationTargetException {
            C7849a c7849a;
            InterfaceC7507u.a dVar;
            C7849a.a aVar;
            C19981l.m26525g(klass, "klass");
            C7850b c7850b = new C7850b();
            c7850b.f26796a = null;
            c7850b.f26797b = null;
            c7850b.f26798c = 0;
            c7850b.f26799d = null;
            c7850b.f26800e = null;
            c7850b.f26801f = null;
            c7850b.f26802g = null;
            c7850b.f26803h = null;
            C19971b c19971bM1378s = C0748c.m1378s(klass.getDeclaredAnnotations());
            while (c19971bM1378s.hasNext()) {
                Annotation annotation = (Annotation) c19971bM1378s.next();
                C19981l.m26522d(annotation);
                Class clsM27451h = C20883a.m27451h(C20883a.m27449f(annotation));
                C18163b c18163bM5235a = C3361f.m5235a(clsM27451h);
                C18164c c18164cM24160a = c18163bM5235a.m24160a();
                if (c18164cM24160a.equals(C4003B.f13623a)) {
                    dVar = c7850b.new b();
                } else if (c18164cM24160a.equals(C4003B.f13637o)) {
                    dVar = c7850b.new c();
                } else if (C7850b.f26794i || c7850b.f26802g != null || (aVar = (C7849a.a) C7850b.f26795j.get(c18163bM5235a)) == null) {
                    dVar = null;
                } else {
                    c7850b.f26802g = aVar;
                    dVar = c7850b.new d();
                }
                if (dVar != null) {
                    C2931c.m4751c(dVar, annotation, clsM27451h);
                }
            }
            C10371e c10371e = C10371e.f37936g;
            if (c7850b.f26802g == null || c7850b.f26796a == null) {
                c7849a = null;
            } else {
                C10371e c10371e2 = new C10371e(c7850b.f26796a, (c7850b.f26798c & 8) != 0);
                if (c10371e2.m14860b(c10371e)) {
                    C7849a.a aVar2 = c7850b.f26802g;
                    if ((aVar2 == C7849a.a.CLASS || aVar2 == C7849a.a.FILE_FACADE || aVar2 == C7849a.a.MULTIFILE_CLASS_PART) && c7850b.f26799d == null) {
                        c7849a = null;
                    }
                } else {
                    c7850b.f26801f = c7850b.f26799d;
                    c7850b.f26799d = null;
                }
                String[] strArr = c7850b.f26803h;
                if (strArr != null) {
                    C10367a.m14856a(strArr);
                }
                c7849a = new C7849a(c7850b.f26802g, c10371e2, c7850b.f26799d, c7850b.f26801f, c7850b.f26800e, c7850b.f26797b, c7850b.f26798c);
            }
            if (c7849a == null) {
                return null;
            }
            return new C2934f(klass, c7849a);
        }
    }

    public C2934f() {
        throw null;
    }

    public C2934f(Class cls, C7849a c7849a) {
        this.f9524a = cls;
        this.f9525b = c7849a;
    }

    @Override // p476Wi.InterfaceC7507u
    /* JADX INFO: renamed from: a */
    public final void mo4765a(InterfaceC7507u.c cVar) {
        Class<?> klass = this.f9524a;
        C19981l.m26525g(klass, "klass");
        C19971b c19971bM1378s = C0748c.m1378s(klass.getDeclaredAnnotations());
        while (c19971bM1378s.hasNext()) {
            Annotation annotation = (Annotation) c19971bM1378s.next();
            C19981l.m26522d(annotation);
            C2931c.m4750b(cVar, annotation);
        }
        cVar.mo320a();
    }

    @Override // p476Wi.InterfaceC7507u
    /* JADX INFO: renamed from: b */
    public final C7849a mo4766b() {
        return this.f9525b;
    }

    @Override // p476Wi.InterfaceC7507u
    /* JADX INFO: renamed from: c */
    public final void mo4767c(C7490d c7490d) throws InvocationTargetException {
        Class<?> klass = this.f9524a;
        C19981l.m26525g(klass, "klass");
        C19971b c19971bM1378s = C0748c.m1378s(klass.getDeclaredMethods());
        while (c19971bM1378s.hasNext()) {
            Method method = (Method) c19971bM1378s.next();
            C18167f c18167fM24182o = C18167f.m24182o(method.getName());
            StringBuilder sb2 = new StringBuilder("(");
            C19971b c19971bM1378s2 = C0748c.m1378s(method.getParameterTypes());
            while (c19971bM1378s2.hasNext()) {
                Class cls = (Class) c19971bM1378s2.next();
                C19981l.m26522d(cls);
                sb2.append(C3361f.m5236b(cls));
            }
            sb2.append(")");
            Class<?> returnType = method.getReturnType();
            C19981l.m26524f(returnType, "getReturnType(...)");
            sb2.append(C3361f.m5236b(returnType));
            String string = sb2.toString();
            C19981l.m26524f(string, "toString(...)");
            C7490d.a aVarM9910a = c7490d.m9910a(c18167fM24182o, string);
            C19971b c19971bM1378s3 = C0748c.m1378s(method.getDeclaredAnnotations());
            while (c19971bM1378s3.hasNext()) {
                Annotation annotation = (Annotation) c19971bM1378s3.next();
                C19981l.m26522d(annotation);
                C2931c.m4750b(aVarM9910a, annotation);
            }
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            C19981l.m26524f(parameterAnnotations, "getParameterAnnotations(...)");
            Annotation[][] annotationArr = parameterAnnotations;
            int length = annotationArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                C19971b c19971bM1378s4 = C0748c.m1378s(annotationArr[i10]);
                while (c19971bM1378s4.hasNext()) {
                    Annotation annotation2 = (Annotation) c19971bM1378s4.next();
                    Class clsM27451h = C20883a.m27451h(C20883a.m27449f(annotation2));
                    C7497k c7497kM9911c = aVarM9910a.m9911c(i10, C3361f.m5235a(clsM27451h), new C2930b(annotation2));
                    if (c7497kM9911c != null) {
                        C2931c.m4751c(c7497kM9911c, annotation2, clsM27451h);
                    }
                }
            }
            aVarM9910a.mo320a();
        }
        C19971b c19971bM1378s5 = C0748c.m1378s(klass.getDeclaredConstructors());
        while (c19971bM1378s5.hasNext()) {
            Constructor constructor = (Constructor) c19971bM1378s5.next();
            C18167f c18167f = C18169h.f58422e;
            C19981l.m26522d(constructor);
            StringBuilder sb3 = new StringBuilder("(");
            C19971b c19971bM1378s6 = C0748c.m1378s(constructor.getParameterTypes());
            while (c19971bM1378s6.hasNext()) {
                Class cls2 = (Class) c19971bM1378s6.next();
                C19981l.m26522d(cls2);
                sb3.append(C3361f.m5236b(cls2));
            }
            sb3.append(")V");
            String string2 = sb3.toString();
            C19981l.m26524f(string2, "toString(...)");
            C7490d.a aVarM9910a2 = c7490d.m9910a(c18167f, string2);
            C19971b c19971bM1378s7 = C0748c.m1378s(constructor.getDeclaredAnnotations());
            while (c19971bM1378s7.hasNext()) {
                Annotation annotation3 = (Annotation) c19971bM1378s7.next();
                C19981l.m26522d(annotation3);
                C2931c.m4750b(aVarM9910a2, annotation3);
            }
            Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
            C19981l.m26522d(parameterAnnotations2);
            if (parameterAnnotations2.length != 0) {
                int length2 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                int length3 = parameterAnnotations2.length;
                for (int i11 = 0; i11 < length3; i11++) {
                    C19971b c19971bM1378s8 = C0748c.m1378s(parameterAnnotations2[i11]);
                    while (c19971bM1378s8.hasNext()) {
                        Annotation annotation4 = (Annotation) c19971bM1378s8.next();
                        Class clsM27451h2 = C20883a.m27451h(C20883a.m27449f(annotation4));
                        C7497k c7497kM9911c2 = aVarM9910a2.m9911c(i11 + length2, C3361f.m5235a(clsM27451h2), new C2930b(annotation4));
                        if (c7497kM9911c2 != null) {
                            C2931c.m4751c(c7497kM9911c2, annotation4, clsM27451h2);
                        }
                    }
                }
            }
            aVarM9910a2.mo320a();
        }
        C19971b c19971bM1378s9 = C0748c.m1378s(klass.getDeclaredFields());
        while (c19971bM1378s9.hasNext()) {
            Field field = (Field) c19971bM1378s9.next();
            C18167f c18167fM24182o2 = C18167f.m24182o(field.getName());
            Class<?> type = field.getType();
            C19981l.m26524f(type, "getType(...)");
            String desc = C3361f.m5236b(type);
            C19981l.m26525g(desc, "desc");
            String strM24185e = c18167fM24182o2.m24185e();
            C19981l.m26524f(strM24185e, "asString(...)");
            C7510x c7510x = new C7510x(strM24185e + '#' + desc);
            ArrayList arrayList = new ArrayList();
            C19971b c19971bM1378s10 = C0748c.m1378s(field.getDeclaredAnnotations());
            while (c19971bM1378s10.hasNext()) {
                Annotation annotation5 = (Annotation) c19971bM1378s10.next();
                C19981l.m26522d(annotation5);
                Class clsM27451h3 = C20883a.m27451h(C20883a.m27449f(annotation5));
                C7497k c7497kM9929q = c7490d.f25422a.m9929q(C3361f.m5235a(clsM27451h3), new C2930b(annotation5), arrayList);
                if (c7497kM9929q != null) {
                    C2931c.m4751c(c7497kM9929q, annotation5, clsM27451h3);
                }
            }
            if (!arrayList.isEmpty()) {
                c7490d.f25423b.put(c7510x, arrayList);
            }
        }
    }

    @Override // p476Wi.InterfaceC7507u
    /* JADX INFO: renamed from: e */
    public final C18163b mo4768e() {
        return C3361f.m5235a(this.f9524a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2934f) {
            return C19981l.m26521c(this.f9524a, ((C2934f) obj).f9524a);
        }
        return false;
    }

    @Override // p476Wi.InterfaceC7507u
    public final String getLocation() {
        return C1732w.m2971C(this.f9524a.getName(), '.', '/').concat(".class");
    }

    public final int hashCode() {
        return this.f9524a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        C2460I.m3874b(C2934f.class, sb2, ": ");
        sb2.append(this.f9524a);
        return sb2.toString();
    }
}
