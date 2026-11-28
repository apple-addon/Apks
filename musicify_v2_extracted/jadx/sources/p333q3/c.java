package p333q3;

import Rb.C1880i;
import androidx.lifecycle.C;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p020ai.q;
import p020ai.r;
import p506z0.E1;
import p506z0.O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O0<C> f69365a;

    static {
        Object objA;
        try {
            ClassLoader classLoader = C.class.getClassLoader();
            l.d(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", new Class[0]);
            Annotation[] annotations = method.getAnnotations();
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
        O0<C> e10 = (O0) (objA instanceof q.a ? null : objA);
        if (e10 == null) {
            e10 = new E1(new C1880i(9));
        }
        f69365a = e10;
    }
}
