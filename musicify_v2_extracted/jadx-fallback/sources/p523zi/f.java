package p523zi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final <T> T a(java.lang.Class<T> r8, java.util.Map<java.lang.String, ? extends java.lang.Object> r9, java.util.List<java.lang.reflect.Method> r10) {
            java.lang.String r0 = "annotationClass"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "methods"
            kotlin.jvm.internal.l.g(r10, r0)
            zi.b r0 = new zi.b
            r0.<init>(r9)
            ai.t r5 = p020ai.l.b(r0)
            zi.c r0 = new zi.c
            r0.<init>(r8, r9)
            ai.t r4 = p020ai.l.b(r0)
            java.lang.ClassLoader r0 = r8.getClassLoader()
            java.lang.Class[] r7 = new java.lang.Class[]{r8}
            zi.d r1 = new zi.d
            r2 = r8
            r3 = r9
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r8 = java.lang.reflect.Proxy.newProxyInstance(r0, r7, r1)
            java.lang.String r9 = "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance"
            kotlin.jvm.internal.l.e(r8, r9)
            return r8
    }
}
