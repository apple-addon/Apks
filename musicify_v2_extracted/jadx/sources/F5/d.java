package F5;

import android.annotation.SuppressLint;
import android.app.Activity;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanUncheckedReflection"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f3882a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p445vi.d<T> f3883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final I5.b f3884b;

        public a(p445vi.d clazz, I5.b bVar) {
            kotlin.jvm.internal.l.g(clazz, "clazz");
            this.f3883a = clazz;
            this.f3884b = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            kotlin.jvm.internal.l.g(obj, "obj");
            kotlin.jvm.internal.l.g(method, "method");
            boolean zC = kotlin.jvm.internal.l.c(method.getName(), "accept");
            I5.b bVar = this.f3884b;
            if (zC && objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                p445vi.d<T> dVar = this.f3883a;
                kotlin.jvm.internal.l.g(dVar, "<this>");
                if (dVar.c(obj2)) {
                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
                    bVar.invoke(obj2);
                    return Unit.f62964a;
                }
                throw new ClassCastException("Value cannot be cast to " + dVar.h());
            }
            if (kotlin.jvm.internal.l.c(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                return Boolean.valueOf(obj == objArr[0]);
            }
            if (kotlin.jvm.internal.l.c(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(bVar.hashCode());
            }
            if (kotlin.jvm.internal.l.c(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return bVar.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void dispose();
    }

    public d(ClassLoader loader) {
        kotlin.jvm.internal.l.g(loader, "loader");
        this.f3882a = loader;
    }

    public final e a(Object obj, p445vi.d clazz, Activity activity, I5.b bVar) throws IllegalAccessException, InvocationTargetException {
        kotlin.jvm.internal.l.g(clazz, "clazz");
        a aVar = new a(clazz, bVar);
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f3882a, new Class[]{b()}, aVar);
        kotlin.jvm.internal.l.f(objNewProxyInstance, "newProxyInstance(...)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, b()).invoke(obj, activity, objNewProxyInstance);
        return new e(obj.getClass().getMethod("removeWindowLayoutInfoListener", b()), obj, objNewProxyInstance);
    }

    public final Class<?> b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f3882a.loadClass("java.util.function.Consumer");
        kotlin.jvm.internal.l.f(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }
}
