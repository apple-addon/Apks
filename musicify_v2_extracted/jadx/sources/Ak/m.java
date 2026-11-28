package Ak;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Constructor<MethodHandles.Lookup> f667a;

    @IgnoreJRERequirement
    public static Object a(Method method, Object obj, Object[] objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> declaredConstructor = f667a;
        if (declaredConstructor == null) {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            f667a = declaredConstructor;
        }
        return declaredConstructor.newInstance(A8.b.class, -1).unreflectSpecial(method, A8.b.class).bindTo(obj).invokeWithArguments(objArr);
    }
}
