package androidx.fragment.app;

import p108F.C1202b0;
import p118F9.C1364j;

/* JADX INFO: renamed from: androidx.fragment.app.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9037x {

    /* JADX INFO: renamed from: a */
    public static final C1202b0<ClassLoader, C1202b0<String, Class<?>>> f31621a = new C1202b0<>();

    /* JADX INFO: renamed from: b */
    public static Class<?> m12355b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        C1202b0<ClassLoader, C1202b0<String, Class<?>>> c1202b0 = f31621a;
        C1202b0<String, Class<?>> c1202b1 = c1202b0.get(classLoader);
        if (c1202b1 == null) {
            c1202b1 = new C1202b0<>();
            c1202b0.put(classLoader, c1202b1);
        }
        Class<?> cls = c1202b1.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c1202b1.put(str, cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: c */
    public static Class<? extends ComponentCallbacksC9028o> m12356c(ClassLoader classLoader, String str) {
        try {
            return m12355b(classLoader, str);
        } catch (ClassCastException e10) {
            throw new ComponentCallbacksC9028o.l(C1364j.m2297c("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e10);
        } catch (ClassNotFoundException e11) {
            throw new ComponentCallbacksC9028o.l(C1364j.m2297c("Unable to instantiate fragment ", str, ": make sure class name exists"), e11);
        }
    }

    /* JADX INFO: renamed from: a */
    public ComponentCallbacksC9028o mo12219a(String str) {
        throw null;
    }
}
