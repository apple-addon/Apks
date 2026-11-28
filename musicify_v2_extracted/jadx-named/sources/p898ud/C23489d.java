package p898ud;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import p035Bd.C0358g;
import p238L4.C3466h;
import p798od.AbstractC21183a;

/* JADX INFO: renamed from: ud.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23489d extends C23502q {

    /* JADX INFO: renamed from: d */
    public final C23486a f78511d;

    /* JADX INFO: renamed from: e */
    public C23488c f78512e;

    public C23489d(AbstractC21183a abstractC21183a, C23486a c23486a) {
        super(abstractC21183a);
        this.f78511d = c23486a;
    }

    /* JADX INFO: renamed from: e */
    public final C3466h m29763e(C0358g.a aVar, C0358g.a aVar2) {
        AbstractC23498m abstractC23498mM29792b = m29792b(aVar.f1230a.getDeclaredAnnotations());
        if (aVar2 != null) {
            abstractC23498mM29792b = m29791a(abstractC23498mM29792b, aVar2.f1230a.getDeclaredAnnotations());
        }
        return abstractC23498mM29792b.mo29777b();
    }

    /* JADX INFO: renamed from: f */
    public final C3466h[] m29764f(Annotation[][] annotationArr, Annotation[][] annotationArr2) {
        int length = annotationArr.length;
        C3466h[] c3466hArr = new C3466h[length];
        for (int i10 = 0; i10 < length; i10++) {
            AbstractC23498m abstractC23498mM29791a = m29791a(AbstractC23498m.a.f78540b, annotationArr[i10]);
            if (annotationArr2 != null) {
                abstractC23498mM29791a = m29791a(abstractC23498mM29791a, annotationArr2[i10]);
            }
            c3466hArr[i10] = abstractC23498mM29791a.mo29777b();
        }
        return c3466hArr;
    }

    /* JADX INFO: renamed from: g */
    public final C23488c m29765g(C0358g.a aVar, C0358g.a aVar2) {
        C23486a c23486a = this.f78511d;
        Constructor<?> constructor = aVar.f1230a;
        if (this.f78567a == null) {
            return new C23488c(c23486a, constructor, new C3466h(), C23502q.f78565b);
        }
        return new C23488c(c23486a, constructor, m29763e(aVar, aVar2), m29764f(constructor.getParameterAnnotations(), aVar2 == null ? null : aVar2.f1230a.getParameterAnnotations()));
    }

    /* JADX INFO: renamed from: h */
    public final C23493h m29766h(Method method, Method method2) {
        int length = method.getParameterTypes().length;
        C23486a c23486a = this.f78511d;
        C3466h[] c3466hArr = C23502q.f78565b;
        if (this.f78567a == null) {
            C3466h c3466h = new C3466h();
            if (length != 0) {
                c3466hArr = new C3466h[length];
                for (int i10 = 0; i10 < length; i10++) {
                    c3466hArr[i10] = new C3466h();
                }
            }
            return new C23493h(c23486a, method, c3466h, c3466hArr);
        }
        if (length == 0) {
            AbstractC23498m abstractC23498mM29792b = m29792b(method.getDeclaredAnnotations());
            if (method2 != null) {
                abstractC23498mM29792b = m29791a(abstractC23498mM29792b, method2.getDeclaredAnnotations());
            }
            return new C23493h(c23486a, method, abstractC23498mM29792b.mo29777b(), c3466hArr);
        }
        AbstractC23498m abstractC23498mM29792b2 = m29792b(method.getDeclaredAnnotations());
        if (method2 != null) {
            abstractC23498mM29792b2 = m29791a(abstractC23498mM29792b2, method2.getDeclaredAnnotations());
        }
        return new C23493h(c23486a, method, abstractC23498mM29792b2.mo29777b(), m29764f(method.getParameterAnnotations(), method2 == null ? null : method2.getParameterAnnotations()));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX INFO: renamed from: i */
    public final C23488c m29767i(C0358g.a aVar, C0358g.a aVar2) {
        Annotation[][] annotationArr;
        int length = aVar.f1232c;
        Constructor<?> constructor = aVar.f1230a;
        if (length < 0) {
            length = constructor.getParameterTypes().length;
            aVar.f1232c = length;
        }
        C23486a c23486a = this.f78511d;
        C3466h[] c3466hArr = C23502q.f78565b;
        if (this.f78567a == null) {
            C3466h c3466h = new C3466h();
            if (length != 0) {
                c3466hArr = new C3466h[length];
                for (int i10 = 0; i10 < length; i10++) {
                    c3466hArr[i10] = new C3466h();
                }
            }
            return new C23488c(c23486a, constructor, c3466h, c3466hArr);
        }
        if (length == 0) {
            return new C23488c(c23486a, constructor, m29763e(aVar, aVar2), c3466hArr);
        }
        Annotation[][] parameterAnnotations = aVar.f1231b;
        if (parameterAnnotations == null) {
            parameterAnnotations = constructor.getParameterAnnotations();
            aVar.f1231b = parameterAnnotations;
        }
        Annotation[][] annotationArr2 = null;
        c3466hArrM29764f = null;
        C3466h[] c3466hArrM29764f = null;
        if (length != parameterAnnotations.length) {
            Class<?> declaringClass = constructor.getDeclaringClass();
            if (declaringClass.isEnum() && length == parameterAnnotations.length + 2) {
                annotationArr = new Annotation[parameterAnnotations.length + 2][];
                System.arraycopy(parameterAnnotations, 0, annotationArr, 2, parameterAnnotations.length);
                c3466hArrM29764f = m29764f(annotationArr, null);
            } else {
                if (declaringClass.isMemberClass() && length == parameterAnnotations.length + 1) {
                    annotationArr = new Annotation[parameterAnnotations.length + 1][];
                    System.arraycopy(parameterAnnotations, 0, annotationArr, 1, parameterAnnotations.length);
                    annotationArr[0] = C23502q.f78566c;
                    c3466hArrM29764f = m29764f(annotationArr, null);
                }
                if (c3466hArrM29764f == null) {
                    throw new IllegalStateException(String.format("Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations", constructor.getDeclaringClass().getName(), Integer.valueOf(length), Integer.valueOf(parameterAnnotations.length)));
                }
            }
            parameterAnnotations = annotationArr;
            if (c3466hArrM29764f == null) {
                throw new IllegalStateException(String.format("Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations", constructor.getDeclaringClass().getName(), Integer.valueOf(length), Integer.valueOf(parameterAnnotations.length)));
            }
        } else {
            if (aVar2 != null) {
                Annotation[][] parameterAnnotations2 = aVar2.f1231b;
                if (parameterAnnotations2 == null) {
                    parameterAnnotations2 = aVar2.f1230a.getParameterAnnotations();
                    aVar2.f1231b = parameterAnnotations2;
                }
                annotationArr2 = parameterAnnotations2;
            }
            c3466hArrM29764f = m29764f(parameterAnnotations, annotationArr2);
        }
        return new C23488c(c23486a, constructor, m29763e(aVar, aVar2), c3466hArrM29764f);
    }
}
