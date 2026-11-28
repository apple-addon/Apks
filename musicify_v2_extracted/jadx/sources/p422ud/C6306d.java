package p422ud;

import Bd.g;
import L4.h;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import p303od.a;

/* JADX INFO: renamed from: ud.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6306d extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C6303a f76759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C6305c f76760e;

    public C6306d(a aVar, C6303a c6303a) {
        super(aVar);
        this.f76759d = c6303a;
    }

    public final h e(g.a aVar, g.a aVar2) {
        m mVarB = b(aVar.f1248a.getDeclaredAnnotations());
        if (aVar2 != null) {
            mVarB = a(mVarB, aVar2.f1248a.getDeclaredAnnotations());
        }
        return mVarB.b();
    }

    public final h[] f(Annotation[][] annotationArr, Annotation[][] annotationArr2) {
        int length = annotationArr.length;
        h[] hVarArr = new h[length];
        for (int i10 = 0; i10 < length; i10++) {
            m mVarA = a(m.a.f76788b, annotationArr[i10]);
            if (annotationArr2 != null) {
                mVarA = a(mVarA, annotationArr2[i10]);
            }
            hVarArr[i10] = mVarA.b();
        }
        return hVarArr;
    }

    public final C6305c g(g.a aVar, g.a aVar2) {
        C6303a c6303a = this.f76759d;
        Constructor<?> constructor = aVar.f1248a;
        if (this.f76815a == null) {
            return new C6305c(c6303a, constructor, new h(), q.f76813b);
        }
        return new C6305c(c6303a, constructor, e(aVar, aVar2), f(constructor.getParameterAnnotations(), aVar2 == null ? null : aVar2.f1248a.getParameterAnnotations()));
    }

    public final h h(Method method, Method method2) {
        int length = method.getParameterTypes().length;
        C6303a c6303a = this.f76759d;
        h[] hVarArr = q.f76813b;
        if (this.f76815a == null) {
            h hVar = new h();
            if (length != 0) {
                hVarArr = new h[length];
                for (int i10 = 0; i10 < length; i10++) {
                    hVarArr[i10] = new h();
                }
            }
            return new h(c6303a, method, hVar, hVarArr);
        }
        if (length == 0) {
            m mVarB = b(method.getDeclaredAnnotations());
            if (method2 != null) {
                mVarB = a(mVarB, method2.getDeclaredAnnotations());
            }
            return new h(c6303a, method, mVarB.b(), hVarArr);
        }
        m mVarB2 = b(method.getDeclaredAnnotations());
        if (method2 != null) {
            mVarB2 = a(mVarB2, method2.getDeclaredAnnotations());
        }
        return new h(c6303a, method, mVarB2.b(), f(method.getParameterAnnotations(), method2 == null ? null : method2.getParameterAnnotations()));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    public final C6305c i(g.a aVar, g.a aVar2) {
        Annotation[][] annotationArr;
        int length = aVar.f1250c;
        Constructor<?> constructor = aVar.f1248a;
        if (length < 0) {
            length = constructor.getParameterTypes().length;
            aVar.f1250c = length;
        }
        C6303a c6303a = this.f76759d;
        h[] hVarArr = q.f76813b;
        if (this.f76815a == null) {
            h hVar = new h();
            if (length != 0) {
                hVarArr = new h[length];
                for (int i10 = 0; i10 < length; i10++) {
                    hVarArr[i10] = new h();
                }
            }
            return new C6305c(c6303a, constructor, hVar, hVarArr);
        }
        if (length == 0) {
            return new C6305c(c6303a, constructor, e(aVar, aVar2), hVarArr);
        }
        Annotation[][] parameterAnnotations = aVar.f1249b;
        if (parameterAnnotations == null) {
            parameterAnnotations = constructor.getParameterAnnotations();
            aVar.f1249b = parameterAnnotations;
        }
        Annotation[][] annotationArr2 = null;
        hVarArrF = null;
        h[] hVarArrF = null;
        if (length != parameterAnnotations.length) {
            Class<?> declaringClass = constructor.getDeclaringClass();
            if (declaringClass.isEnum() && length == parameterAnnotations.length + 2) {
                annotationArr = new Annotation[parameterAnnotations.length + 2][];
                System.arraycopy(parameterAnnotations, 0, annotationArr, 2, parameterAnnotations.length);
                hVarArrF = f(annotationArr, null);
            } else {
                if (declaringClass.isMemberClass() && length == parameterAnnotations.length + 1) {
                    annotationArr = new Annotation[parameterAnnotations.length + 1][];
                    System.arraycopy(parameterAnnotations, 0, annotationArr, 1, parameterAnnotations.length);
                    annotationArr[0] = q.f76814c;
                    hVarArrF = f(annotationArr, null);
                }
                if (hVarArrF == null) {
                    throw new IllegalStateException(String.format("Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations", constructor.getDeclaringClass().getName(), Integer.valueOf(length), Integer.valueOf(parameterAnnotations.length)));
                }
            }
            parameterAnnotations = annotationArr;
            if (hVarArrF == null) {
                throw new IllegalStateException(String.format("Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations", constructor.getDeclaringClass().getName(), Integer.valueOf(length), Integer.valueOf(parameterAnnotations.length)));
            }
        } else {
            if (aVar2 != null) {
                Annotation[][] parameterAnnotations2 = aVar2.f1249b;
                if (parameterAnnotations2 == null) {
                    parameterAnnotations2 = aVar2.f1248a.getParameterAnnotations();
                    aVar2.f1249b = parameterAnnotations2;
                }
                annotationArr2 = parameterAnnotations2;
            }
            hVarArrF = f(parameterAnnotations, annotationArr2);
        }
        return new C6305c(c6303a, constructor, e(aVar, aVar2), hVarArrF);
    }
}
