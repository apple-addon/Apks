package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2875x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.b0<ClassLoader, F.b0<String, Class<?>>> f31158a = new F.b0<>();

    public static Class<?> b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        F.b0<ClassLoader, F.b0<String, Class<?>>> b0Var = f31158a;
        F.b0<String, Class<?>> b0Var2 = b0Var.get(classLoader);
        if (b0Var2 == null) {
            b0Var2 = new F.b0<>();
            b0Var.put(classLoader, b0Var2);
        }
        Class<?> cls = b0Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        b0Var2.put(str, cls2);
        return cls2;
    }

    public static Class<? extends ComponentCallbacksC2867o> c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e10) {
            throw new ComponentCallbacksC2867o.l(F9.j.c("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e10);
        } catch (ClassNotFoundException e11) {
            throw new ComponentCallbacksC2867o.l(F9.j.c("Unable to instantiate fragment ", str, ": make sure class name exists"), e11);
        }
    }

    public ComponentCallbacksC2867o a(String str) {
        throw null;
    }
}
