package p698ii;

import bi.C10085x;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;

/* JADX INFO: renamed from: ii.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19216a {

    /* JADX INFO: renamed from: ii.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final Method f61467a;

        /* JADX INFO: renamed from: b */
        public static final Method f61468b;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            C19981l.m26522d(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (C19981l.m26521c(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    C19981l.m26524f(parameterTypes, "getParameterTypes(...)");
                    if (C19981l.m26521c(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f61467a = method2;
            for (Method method3 : methods) {
                if (C19981l.m26521c(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f61468b = method;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo25597a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        C19981l.m26525g(cause, "cause");
        C19981l.m26525g(exception, "exception");
        Method method = a.f61467a;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    /* JADX INFO: renamed from: b */
    public List<Throwable> mo25598b(Throwable exception) {
        Object objInvoke;
        C19981l.m26525g(exception, "exception");
        Method method = a.f61468b;
        return (method == null || (objInvoke = method.invoke(exception, new Object[0])) == null) ? C10085x.f36819a : C20236f0.m26722d((Throwable[]) objInvoke);
    }
}
