package yk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static <T> T a(java.lang.Class<T> r2, java.lang.reflect.InvocationHandler r3) {
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.Class<yk.a> r0 = yk.a.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Class[] r1 = new java.lang.Class[]{r2}
            java.lang.Object r3 = java.lang.reflect.Proxy.newProxyInstance(r0, r1, r3)
            java.lang.Object r2 = r2.cast(r3)
            return r2
    }
}
