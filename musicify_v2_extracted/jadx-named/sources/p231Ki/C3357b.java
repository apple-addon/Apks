package p231Ki;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: Ki.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3357b {

    /* JADX INFO: renamed from: a */
    public static a f11355a;

    /* JADX INFO: renamed from: Ki.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f11356a;

        /* JADX INFO: renamed from: b */
        public final Method f11357b;

        /* JADX INFO: renamed from: c */
        public final Method f11358c;

        /* JADX INFO: renamed from: d */
        public final Method f11359d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f11356a = method;
            this.f11357b = method2;
            this.f11358c = method3;
            this.f11359d = method4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m5234a() {
        a aVar;
        a aVar2 = f11355a;
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            aVar = new a(Class.class.getMethod("isSealed", new Class[0]), Class.class.getMethod("getPermittedSubclasses", new Class[0]), Class.class.getMethod("isRecord", new Class[0]), Class.class.getMethod("getRecordComponents", new Class[0]));
        } catch (NoSuchMethodException unused) {
            aVar = new a(null, null, null, null);
        }
        f11355a = aVar;
        return aVar;
    }
}
