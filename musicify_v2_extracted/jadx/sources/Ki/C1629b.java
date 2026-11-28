package Ki;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: Ki.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1629b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f11229a;

    /* JADX INFO: renamed from: Ki.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f11230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f11231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f11232c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Method f11233d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f11230a = method;
            this.f11231b = method2;
            this.f11232c = method3;
            this.f11233d = method4;
        }
    }

    public static a a() {
        a aVar;
        a aVar2 = f11229a;
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            aVar = new a(Class.class.getMethod("isSealed", new Class[0]), Class.class.getMethod("getPermittedSubclasses", new Class[0]), Class.class.getMethod("isRecord", new Class[0]), Class.class.getMethod("getRecordComponents", new Class[0]));
        } catch (NoSuchMethodException unused) {
            aVar = new a(null, null, null, null);
        }
        f11229a = aVar;
        return aVar;
    }
}
