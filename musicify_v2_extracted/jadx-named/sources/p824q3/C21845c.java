package p824q3;

import ai.C8540q;
import ai.C8541r;
import ai.InterfaceC8527d;
import androidx.lifecycle.InterfaceC9131C;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5063i;
import p984z0.AbstractC25543O0;
import p984z0.C25519E1;

/* JADX INFO: renamed from: q3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21845c {

    /* JADX INFO: renamed from: a */
    public static final AbstractC25543O0<InterfaceC9131C> f71070a;

    static {
        Object objM11033a;
        try {
            ClassLoader classLoader = InterfaceC9131C.class.getClassLoader();
            C19981l.m26522d(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", new Class[0]);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    Object objInvoke = method.invoke(null, new Object[0]);
                    if (objInvoke instanceof AbstractC25543O0) {
                        objM11033a = (AbstractC25543O0) objInvoke;
                        break;
                    }
                } else if (!(annotations[i10] instanceof InterfaceC8527d)) {
                    i10++;
                }
                objM11033a = null;
                break;
            }
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        AbstractC25543O0<InterfaceC9131C> c25519e1 = (AbstractC25543O0) (objM11033a instanceof C8540q.a ? null : objM11033a);
        if (c25519e1 == null) {
            c25519e1 = new C25519E1(new C5063i(9));
        }
        f71070a = c25519e1;
    }
}
