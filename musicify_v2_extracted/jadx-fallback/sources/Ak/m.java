package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.lang.reflect.Constructor<java.lang.invoke.MethodHandles.Lookup> f667a;

    @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
    public static java.lang.Object a(java.lang.reflect.Method r3, java.lang.Object r4, java.lang.Object[] r5) throws java.lang.Throwable {
            java.lang.reflect.Constructor<java.lang.invoke.MethodHandles$Lookup> r0 = Ak.m.f667a
            if (r0 != 0) goto L18
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            java.lang.Class r1 = java.lang.Integer.TYPE
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1}
            java.lang.Class<java.lang.invoke.MethodHandles$Lookup> r1 = java.lang.invoke.MethodHandles.Lookup.class
            java.lang.reflect.Constructor r0 = r1.getDeclaredConstructor(r0)
            r1 = 1
            r0.setAccessible(r1)
            Ak.m.f667a = r0
        L18:
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Class<A8.b> r2 = A8.b.class
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            java.lang.Object r0 = r0.newInstance(r1)
            java.lang.invoke.MethodHandles$Lookup r0 = (java.lang.invoke.MethodHandles.Lookup) r0
            java.lang.invoke.MethodHandle r3 = r0.unreflectSpecial(r3, r2)
            java.lang.invoke.MethodHandle r3 = r3.bindTo(r4)
            java.lang.Object r3 = r3.invokeWithArguments(r5)
            return r3
    }
}
