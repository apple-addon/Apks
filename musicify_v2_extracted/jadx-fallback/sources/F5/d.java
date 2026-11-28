package F5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanUncheckedReflection"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ClassLoader f3882a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements java.lang.reflect.InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p445vi.d<T> f3883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final I5.b f3884b;

        public a(p445vi.d r2, I5.b r3) {
                r1 = this;
                java.lang.String r0 = "clazz"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f3883a = r2
                r1.f3884b = r3
                return
        }

        @Override // java.lang.reflect.InvocationHandler
        public final java.lang.Object invoke(java.lang.Object r5, java.lang.reflect.Method r6, java.lang.Object[] r7) {
                r4 = this;
                java.lang.String r0 = "obj"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "method"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = r6.getName()
                java.lang.String r1 = "accept"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                I5.b r1 = r4.f3884b
                r2 = 0
                r3 = 1
                if (r0 == 0) goto L51
                if (r7 == 0) goto L51
                int r0 = r7.length
                if (r0 != r3) goto L51
                r5 = r7[r2]
                vi.d<T> r4 = r4.f3883a
                java.lang.String r6 = "<this>"
                kotlin.jvm.internal.l.g(r4, r6)
                boolean r6 = r4.c(r5)
                if (r6 == 0) goto L39
                java.lang.String r4 = "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast"
                kotlin.jvm.internal.l.e(r5, r4)
                r1.invoke(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L39:
                java.lang.ClassCastException r5 = new java.lang.ClassCastException
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r7 = "Value cannot be cast to "
                r6.<init>(r7)
                java.lang.String r4 = r4.h()
                r6.append(r4)
                java.lang.String r4 = r6.toString()
                r5.<init>(r4)
                throw r5
            L51:
                java.lang.String r4 = r6.getName()
                java.lang.String r0 = "equals"
                boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
                if (r4 == 0) goto L78
                java.lang.Class r4 = r6.getReturnType()
                java.lang.Class r0 = java.lang.Boolean.TYPE
                boolean r4 = r4.equals(r0)
                if (r4 == 0) goto L78
                if (r7 == 0) goto L78
                int r4 = r7.length
                if (r4 != r3) goto L78
                r4 = r7[r2]
                if (r5 != r4) goto L73
                r2 = r3
            L73:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
                return r4
            L78:
                java.lang.String r4 = r6.getName()
                java.lang.String r0 = "hashCode"
                boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
                if (r4 == 0) goto L9b
                java.lang.Class r4 = r6.getReturnType()
                java.lang.Class r0 = java.lang.Integer.TYPE
                boolean r4 = r4.equals(r0)
                if (r4 == 0) goto L9b
                if (r7 != 0) goto L9b
                int r4 = r1.hashCode()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                return r4
            L9b:
                java.lang.String r4 = r6.getName()
                java.lang.String r0 = "toString"
                boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
                if (r4 == 0) goto Lba
                java.lang.Class r4 = r6.getReturnType()
                java.lang.Class<java.lang.String> r0 = java.lang.String.class
                boolean r4 = r4.equals(r0)
                if (r4 == 0) goto Lba
                if (r7 != 0) goto Lba
                java.lang.String r4 = r1.toString()
                return r4
            Lba:
                java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unexpected method call object:"
                r0.<init>(r1)
                r0.append(r5)
                java.lang.String r5 = ", method: "
                r0.append(r5)
                r0.append(r6)
                java.lang.String r5 = ", args: "
                r0.append(r5)
                r0.append(r7)
                java.lang.String r5 = r0.toString()
                r4.<init>(r5)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void dispose();
    }

    public d(java.lang.ClassLoader r2) {
            r1 = this;
            java.lang.String r0 = "loader"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f3882a = r2
            return
    }

    public final F5.e a(java.lang.Object r3, p445vi.d r4, android.app.Activity r5, I5.b r6) {
            r2 = this;
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.l.g(r4, r0)
            F5.d$a r0 = new F5.d$a
            r0.<init>(r4, r6)
            java.lang.Class r4 = r2.b()
            java.lang.Class[] r4 = new java.lang.Class[]{r4}
            java.lang.ClassLoader r6 = r2.f3882a
            java.lang.Object r4 = java.lang.reflect.Proxy.newProxyInstance(r6, r4, r0)
            java.lang.String r6 = "newProxyInstance(...)"
            kotlin.jvm.internal.l.f(r4, r6)
            java.lang.Class r6 = r3.getClass()
            java.lang.Class r0 = r2.b()
            java.lang.Class<android.app.Activity> r1 = android.app.Activity.class
            java.lang.Class[] r0 = new java.lang.Class[]{r1, r0}
            java.lang.String r1 = "addWindowLayoutInfoListener"
            java.lang.reflect.Method r6 = r6.getMethod(r1, r0)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r4}
            r6.invoke(r3, r5)
            java.lang.Class r5 = r3.getClass()
            java.lang.Class r2 = r2.b()
            java.lang.Class[] r2 = new java.lang.Class[]{r2}
            java.lang.String r6 = "removeWindowLayoutInfoListener"
            java.lang.reflect.Method r2 = r5.getMethod(r6, r2)
            F5.e r5 = new F5.e
            r5.<init>(r2, r3, r4)
            return r5
    }

    public final java.lang.Class<?> b() {
            r1 = this;
            java.lang.ClassLoader r1 = r1.f3882a
            java.lang.String r0 = "java.util.function.Consumer"
            java.lang.Class r1 = r1.loadClass(r0)
            java.lang.String r0 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
