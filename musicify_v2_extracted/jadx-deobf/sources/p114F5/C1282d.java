package p114F5;

import android.annotation.SuppressLint;
import android.app.Activity;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p176I5.C2260b;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: F5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanUncheckedReflection"})
public final class C1282d {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f3895a;

    /* JADX INFO: renamed from: F5.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        public final InterfaceC23815d<T> f3896a;

        /* JADX INFO: renamed from: b */
        public final C2260b f3897b;

        public a(InterfaceC23815d clazz, C2260b c2260b) {
            C19981l.m26525g(clazz, "clazz");
            this.f3896a = clazz;
            this.f3897b = c2260b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            C19981l.m26525g(obj, "obj");
            C19981l.m26525g(method, "method");
            boolean zM26521c = C19981l.m26521c(method.getName(), "accept");
            C2260b c2260b = this.f3897b;
            if (zM26521c && objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                InterfaceC23815d<T> interfaceC23815d = this.f3896a;
                C19981l.m26525g(interfaceC23815d, "<this>");
                if (interfaceC23815d.mo26512c(obj2)) {
                    C19981l.m26523e(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
                    c2260b.invoke(obj2);
                    return Unit.f64582a;
                }
                throw new ClassCastException("Value cannot be cast to " + interfaceC23815d.mo26514h());
            }
            if (C19981l.m26521c(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                return Boolean.valueOf(obj == objArr[0]);
            }
            if (C19981l.m26521c(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(c2260b.hashCode());
            }
            if (C19981l.m26521c(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return c2260b.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    /* JADX INFO: renamed from: F5.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void dispose();
    }

    public C1282d(ClassLoader loader) {
        C19981l.m26525g(loader, "loader");
        this.f3895a = loader;
    }

    /* JADX INFO: renamed from: a */
    public final C1283e m2241a(Object obj, InterfaceC23815d clazz, Activity activity, C2260b c2260b) throws IllegalAccessException, InvocationTargetException {
        C19981l.m26525g(clazz, "clazz");
        a aVar = new a(clazz, c2260b);
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f3895a, new Class[]{m2242b()}, aVar);
        C19981l.m26524f(objNewProxyInstance, "newProxyInstance(...)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, m2242b()).invoke(obj, activity, objNewProxyInstance);
        return new C1283e(obj.getClass().getMethod("removeWindowLayoutInfoListener", m2242b()), obj, objNewProxyInstance);
    }

    /* JADX INFO: renamed from: b */
    public final Class<?> m2242b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f3895a.loadClass("java.util.function.Consumer");
        C19981l.m26524f(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }
}
