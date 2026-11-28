package F5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g<T> extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f3889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f3890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f3891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F5.a f3892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F5.i f3893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F5.l f3894g;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3895a = null;

        static {
                F5.i[] r0 = F5.i.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                F5.i r1 = F5.i.STRICT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                F5.i r1 = F5.i.LOG     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                F5.i r1 = F5.i.QUIET     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                F5.g.a.f3895a = r0
                return
        }
    }

    public g(T r2, java.lang.String r3, java.lang.String r4, F5.a r5, F5.i r6) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "logger"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "verificationMode"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 2
            r1.<init>(r0)
            r1.f3889b = r2
            r1.f3890c = r3
            r1.f3891d = r4
            r1.f3892e = r5
            r1.f3893f = r6
            F5.l r3 = new F5.l
            java.lang.String r2 = p082de.AbstractC4927f.I0(r2, r4)
            java.lang.String r4 = "message"
            kotlin.jvm.internal.l.g(r2, r4)
            r3.<init>(r2)
            java.lang.StackTraceElement[] r2 = r3.getStackTrace()
            java.lang.String r4 = "getStackTrace(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            r4 = 2
            java.util.List r2 = p042bi.n.O(r4, r2)
            java.util.Collection r2 = (java.util.Collection) r2
            r4 = 0
            java.lang.StackTraceElement[] r4 = new java.lang.StackTraceElement[r4]
            java.lang.Object[] r2 = r2.toArray(r4)
            java.lang.StackTraceElement[] r2 = (java.lang.StackTraceElement[]) r2
            r3.setStackTrace(r2)
            r1.f3894g = r3
            return
    }

    @Override // p082de.AbstractC4927f
    public final T F0() {
            r3 = this;
            int[] r0 = F5.g.a.f3895a
            F5.i r1 = r3.f3893f
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L35
            r1 = 2
            r2 = 0
            if (r0 == r1) goto L1b
            r3 = 3
            if (r0 != r3) goto L15
            return r2
        L15:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L1b:
            T r0 = r3.f3889b
            java.lang.String r1 = r3.f3891d
            java.lang.String r0 = p082de.AbstractC4927f.I0(r0, r1)
            F5.a r1 = r3.f3892e
            java.lang.String r3 = r3.f3890c
            r1.getClass()
            java.lang.String r1 = "tag"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r3 = "message"
            kotlin.jvm.internal.l.g(r0, r3)
            return r2
        L35:
            F5.l r3 = r3.f3894g
            throw r3
    }

    @Override // p082de.AbstractC4927f
    public final p082de.AbstractC4927f b1(java.lang.String r1, p308oi.l<? super T, java.lang.Boolean> r2) {
            r0 = this;
            return r0
    }
}
