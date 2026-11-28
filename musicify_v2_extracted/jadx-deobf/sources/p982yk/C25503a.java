package p982yk;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* JADX INFO: renamed from: yk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25503a {
    /* JADX INFO: renamed from: a */
    public static <T> T m31639a(Class<T> cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(C25503a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }
}
