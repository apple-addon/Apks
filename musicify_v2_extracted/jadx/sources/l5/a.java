package l5;

import com.apple.mediaservices.amsuikit.modalbottomsheet.c;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p020ai.q;
import p020ai.r;
import p218k5.e;
import p506z0.E1;
import p506z0.O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O0<e> f63429a;

    static {
        Object objA;
        try {
            ClassLoader classLoader = e.class.getClassLoader();
            l.d(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", new Class[0]);
            Annotation[] annotations = method.getAnnotations();
            l.f(annotations, "getAnnotations(...)");
            int length = annotations.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    Object objInvoke = method.invoke(null, new Object[0]);
                    if (objInvoke instanceof O0) {
                        objA = (O0) objInvoke;
                        break;
                    }
                } else if (!(annotations[i10] instanceof InterfaceC2824d)) {
                    i10++;
                }
                objA = null;
                break;
            }
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        O0<e> e10 = (O0) (objA instanceof q.a ? null : objA);
        if (e10 == null) {
            e10 = new E1(new c(1));
        }
        f63429a = e10;
    }
}
