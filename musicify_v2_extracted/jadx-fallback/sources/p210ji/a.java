package p210ji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends p189ii.a {

    /* JADX INFO: renamed from: ji.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0730a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.lang.Integer f61276a = null;

        static {
                r0 = 0
                java.lang.String r1 = "android.os.Build$VERSION"
                java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L18
                java.lang.String r2 = "SDK_INT"
                java.lang.reflect.Field r1 = r1.getField(r2)     // Catch: java.lang.Throwable -> L18
                java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L18
                boolean r2 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L18
                if (r2 == 0) goto L18
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L18
                goto L19
            L18:
                r1 = r0
            L19:
                if (r1 == 0) goto L22
                int r2 = r1.intValue()
                if (r2 <= 0) goto L22
                r0 = r1
            L22:
                p210ji.a.C0730a.f61276a = r0
                return
        }
    }

    @Override // p189ii.a
    public final void a(java.lang.Throwable r3, java.lang.Throwable r4) {
            r2 = this;
            java.lang.String r0 = "cause"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Integer r0 = p210ji.a.C0730a.f61276a
            if (r0 == 0) goto L1b
            int r0 = r0.intValue()
            r1 = 19
            if (r0 < r1) goto L17
            goto L1b
        L17:
            super.a(r3, r4)
            return
        L1b:
            r3.addSuppressed(r4)
            return
    }

    @Override // p189ii.a
    public final java.util.List<java.lang.Throwable> b(java.lang.Throwable r3) {
            r2 = this;
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Integer r0 = p210ji.a.C0730a.f61276a
            if (r0 == 0) goto L17
            int r0 = r0.intValue()
            r1 = 19
            if (r0 < r1) goto L12
            goto L17
        L12:
            java.util.List r2 = super.b(r3)
            return r2
        L17:
            java.lang.Throwable[] r2 = r3.getSuppressed()
            java.lang.String r3 = "getSuppressed(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.util.List r2 = p242la.C5335f0.d(r2)
            return r2
    }
}
