package p189ii;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: ii.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0710a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Method f59899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f59900b;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            l.d(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (l.c(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    l.f(parameterTypes, "getParameterTypes(...)");
                    if (l.c(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f59899a = method2;
            for (Method method3 : methods) {
                if (l.c(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f59900b = method;
        }
    }

    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        l.g(cause, "cause");
        l.g(exception, "exception");
        Method method = C0710a.f59899a;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    public List<Throwable> b(Throwable exception) {
        Object objInvoke;
        l.g(exception, "exception");
        Method method = C0710a.f59900b;
        return (method == null || (objInvoke = method.invoke(exception, new Object[0])) == null) ? x.f36258a : C5335f0.d((Throwable[]) objInvoke);
    }
}
