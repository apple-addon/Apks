package p1001zi;

import ai.C8535l;
import ai.C8543t;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: zi.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25937f {
    /* JADX INFO: renamed from: a */
    public static final <T> T m32300a(Class<T> annotationClass, Map<String, ? extends Object> map, List<Method> methods) {
        C19981l.m26525g(annotationClass, "annotationClass");
        C19981l.m26525g(methods, "methods");
        C8543t c8543tM11031b = C8535l.m11031b(new C25933b(map));
        T t9 = (T) Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new C25935d(annotationClass, map, C8535l.m11031b(new C25934c(annotationClass, map)), c8543tM11031b, methods));
        C19981l.m26523e(t9, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return t9;
    }
}
