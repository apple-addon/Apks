package p189ii;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: ii.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0710a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.lang.reflect.Method f59899a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.lang.reflect.Method f59900b = null;

        static {
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                kotlin.jvm.internal.l.d(r1)
                int r2 = r1.length
                r3 = 0
                r4 = r3
            Lc:
                r5 = 0
                if (r4 >= r2) goto L38
                r6 = r1[r4]
                java.lang.String r7 = r6.getName()
                java.lang.String r8 = "addSuppressed"
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                if (r7 == 0) goto L35
                java.lang.Class[] r7 = r6.getParameterTypes()
                java.lang.String r8 = "getParameterTypes(...)"
                kotlin.jvm.internal.l.f(r7, r8)
                int r8 = r7.length
                r9 = 1
                if (r8 != r9) goto L2d
                r7 = r7[r3]
                goto L2e
            L2d:
                r7 = r5
            L2e:
                boolean r7 = kotlin.jvm.internal.l.c(r7, r0)
                if (r7 == 0) goto L35
                goto L39
            L35:
                int r4 = r4 + 1
                goto Lc
            L38:
                r6 = r5
            L39:
                p189ii.a.C0710a.f59899a = r6
                int r0 = r1.length
            L3c:
                if (r3 >= r0) goto L51
                r2 = r1[r3]
                java.lang.String r4 = r2.getName()
                java.lang.String r6 = "getSuppressed"
                boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
                if (r4 == 0) goto L4e
                r5 = r2
                goto L51
            L4e:
                int r3 = r3 + 1
                goto L3c
            L51:
                p189ii.a.C0710a.f59900b = r5
                return
        }
    }

    public void a(java.lang.Throwable r1, java.lang.Throwable r2) {
            r0 = this;
            java.lang.String r0 = "cause"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.reflect.Method r0 = p189ii.a.C0710a.f59899a
            if (r0 == 0) goto L15
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r0.invoke(r1, r2)
        L15:
            return
    }

    public java.util.List<java.lang.Throwable> b(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r1 = "exception"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.reflect.Method r1 = p189ii.a.C0710a.f59900b
            if (r1 == 0) goto L19
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object r1 = r1.invoke(r2, r0)
            if (r1 == 0) goto L19
            java.lang.Throwable[] r1 = (java.lang.Throwable[]) r1
            java.util.List r1 = p242la.C5335f0.d(r1)
            return r1
        L19:
            bi.x r1 = p042bi.x.f36258a
            return r1
    }
}
