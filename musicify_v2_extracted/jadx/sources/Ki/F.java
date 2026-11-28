package Ki;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends B implements Ui.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11218a;

    public F(Object recordComponent) {
        kotlin.jvm.internal.l.g(recordComponent, "recordComponent");
        this.f11218a = recordComponent;
    }

    @Override // Ki.B
    public final Member H() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f11218a;
        kotlin.jvm.internal.l.g(recordComponent, "recordComponent");
        C1628a.C0098a c0098a = C1628a.f11226a;
        Method method = null;
        if (c0098a == null) {
            Class<?> cls = recordComponent.getClass();
            try {
                c0098a = new C1628a.C0098a(cls.getMethod("getType", new Class[0]), cls.getMethod("getAccessor", new Class[0]));
            } catch (NoSuchMethodException unused) {
                c0098a = new C1628a.C0098a(null, null);
            }
            C1628a.f11226a = c0098a;
        }
        Method method2 = c0098a.f11228b;
        if (method2 != null) {
            Object objInvoke = method2.invoke(recordComponent, new Object[0]);
            kotlin.jvm.internal.l.e(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // Ui.v
    public final Ui.w getType() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f11218a;
        kotlin.jvm.internal.l.g(recordComponent, "recordComponent");
        C1628a.C0098a c0098a = C1628a.f11226a;
        Class cls = null;
        if (c0098a == null) {
            Class<?> cls2 = recordComponent.getClass();
            try {
                c0098a = new C1628a.C0098a(cls2.getMethod("getType", new Class[0]), cls2.getMethod("getAccessor", new Class[0]));
            } catch (NoSuchMethodException unused) {
                c0098a = new C1628a.C0098a(null, null);
            }
            C1628a.f11226a = c0098a;
        }
        Method method = c0098a.f11227a;
        if (method != null) {
            Object objInvoke = method.invoke(recordComponent, new Object[0]);
            kotlin.jvm.internal.l.e(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new v(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
