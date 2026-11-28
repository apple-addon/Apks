package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.reflect.Method f677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<?> f678c;

    public p(java.lang.Object r1, java.lang.reflect.Method r2, java.util.ArrayList r3) {
            r0 = this;
            r0.<init>()
            r0.f676a = r1
            r0.f677b = r2
            java.util.List r1 = java.util.Collections.unmodifiableList(r3)
            r0.f678c = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.Class<A8.b> r0 = A8.b.class
            java.lang.String r0 = r0.getName()
            java.lang.reflect.Method r1 = r2.f677b
            java.lang.String r1 = r1.getName()
            java.util.List<?> r2 = r2.f678c
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r0 = "%s.%s() %s"
            java.lang.String r2 = java.lang.String.format(r0, r2)
            return r2
    }
}
