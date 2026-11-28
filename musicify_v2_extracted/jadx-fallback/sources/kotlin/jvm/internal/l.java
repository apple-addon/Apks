package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public l() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean a(float r0, java.lang.Float r1) {
            if (r1 == 0) goto Lc
            float r1 = r1.floatValue()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public static boolean b(java.lang.Float r0, float r1) {
            if (r0 == 0) goto Lc
            float r0 = r0.floatValue()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public static boolean c(java.lang.Object r0, java.lang.Object r1) {
            if (r0 != 0) goto L8
            if (r1 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
        L8:
            boolean r0 = r0.equals(r1)
            return r0
    }

    public static void d(java.lang.Object r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            r1.<init>()
            java.lang.Class<kotlin.jvm.internal.l> r0 = kotlin.jvm.internal.l.class
            java.lang.String r0 = r0.getName()
            k(r1, r0)
            throw r1
    }

    public static void e(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            java.lang.Class<kotlin.jvm.internal.l> r1 = kotlin.jvm.internal.l.class
            java.lang.String r1 = r1.getName()
            k(r0, r1)
            throw r0
    }

    public static void f(java.lang.Object r1, java.lang.String r2) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = " must not be null"
            java.lang.String r2 = r2.concat(r0)
            r1.<init>(r2)
            java.lang.Class<kotlin.jvm.internal.l> r2 = kotlin.jvm.internal.l.class
            java.lang.String r2 = r2.getName()
            k(r1, r2)
            throw r1
    }

    public static void g(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = j(r1)
            r0.<init>(r1)
            java.lang.Class<kotlin.jvm.internal.l> r1 = kotlin.jvm.internal.l.class
            java.lang.String r1 = r1.getName()
            k(r0, r1)
            throw r0
    }

    public static int h(int r0, int r1) {
            if (r0 >= r1) goto L4
            r0 = -1
            return r0
        L4:
            if (r0 != r1) goto L8
            r0 = 0
            return r0
        L8:
            r0 = 1
            return r0
    }

    public static int i(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L6
            r0 = -1
            return r0
        L6:
            if (r0 != 0) goto La
            r0 = 0
            return r0
        La:
            r0 = 1
            return r0
    }

    public static java.lang.String j(java.lang.String r5) {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            java.lang.Class<kotlin.jvm.internal.l> r1 = kotlin.jvm.internal.l.class
            java.lang.String r1 = r1.getName()
            r2 = 0
        Lf:
            r3 = r0[r2]
            java.lang.String r3 = r3.getClassName()
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L1e
            int r2 = r2 + 1
            goto Lf
        L1e:
            r3 = r0[r2]
            java.lang.String r3 = r3.getClassName()
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L2d
            int r2 = r2 + 1
            goto L1e
        L2d:
            r0 = r0[r2]
            java.lang.String r1 = r0.getClassName()
            java.lang.String r0 = r0.getMethodName()
            java.lang.String r2 = "Parameter specified as non-null is null: method "
            java.lang.String r3 = "."
            java.lang.String r4 = ", parameter "
            java.lang.StringBuilder r0 = A6.m.b(r2, r1, r3, r0, r4)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }

    public static void k(java.lang.RuntimeException r5, java.lang.String r6) {
            java.lang.StackTraceElement[] r0 = r5.getStackTrace()
            int r1 = r0.length
            r2 = -1
            r3 = 0
        L7:
            if (r3 >= r1) goto L19
            r4 = r0[r3]
            java.lang.String r4 = r4.getClassName()
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L16
            r2 = r3
        L16:
            int r3 = r3 + 1
            goto L7
        L19:
            int r2 = r2 + 1
            java.lang.Object[] r6 = java.util.Arrays.copyOfRange(r0, r2, r1)
            java.lang.StackTraceElement[] r6 = (java.lang.StackTraceElement[]) r6
            r5.setStackTrace(r6)
            return
    }

    public static void l() {
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "This function has a reified type parameter and thus can only be inlined at compilation time, not called directly."
            r0.<init>(r1)
            throw r0
    }

    public static void m(java.lang.String r2) {
            java.lang.String r0 = "lateinit property "
            java.lang.String r1 = " has not been initialized"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            ai.E r0 = new ai.E
            r0.<init>(r2)
            java.lang.Class<kotlin.jvm.internal.l> r2 = kotlin.jvm.internal.l.class
            java.lang.String r2 = r2.getName()
            k(r0, r2)
            throw r0
    }
}
