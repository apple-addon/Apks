package p020Ak;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p008A8.InterfaceC0091b;

/* JADX INFO: renamed from: Ak.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0195m {

    /* JADX INFO: renamed from: a */
    public static Constructor<MethodHandles.Lookup> f644a;

    @IgnoreJRERequirement
    /* JADX INFO: renamed from: a */
    public static Object m383a(Method method, Object obj, Object[] objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> declaredConstructor = f644a;
        if (declaredConstructor == null) {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            f644a = declaredConstructor;
        }
        return declaredConstructor.newInstance(InterfaceC0091b.class, -1).unreflectSpecial(method, InterfaceC0091b.class).bindTo(obj).invokeWithArguments(objArr);
    }
}
