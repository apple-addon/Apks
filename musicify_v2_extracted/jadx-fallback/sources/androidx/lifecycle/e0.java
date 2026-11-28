package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.lifecycle.e0.f f31550b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p413u3.d f31551a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.lifecycle.e0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static androidx.lifecycle.e0.a f31552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final androidx.lifecycle.e0.a.C0365a f31553d = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.app.Application f31554b;

        /* JADX INFO: renamed from: androidx.lifecycle.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0365a implements s3.a.b<android.app.Application> {
        }

        static {
                androidx.lifecycle.e0$a$a r0 = new androidx.lifecycle.e0$a$a
                r0.<init>()
                androidx.lifecycle.e0.a.f31553d = r0
                return
        }

        public a() {
                r2 = this;
                r0 = 0
                r1 = 0
                r2.<init>(r0, r1)
                return
        }

        public a(android.app.Application r2) {
                r1 = this;
                java.lang.String r0 = "application"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r2, r0)
                return
        }

        public a(android.app.Application r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f31554b = r1
                return
        }

        @Override // androidx.lifecycle.e0.d, androidx.lifecycle.e0.c
        public <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r2) {
                r1 = this;
                android.app.Application r0 = r1.f31554b
                if (r0 == 0) goto L9
                androidx.lifecycle.b0 r1 = r1.d(r2, r0)
                return r1
            L9:
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r2 = "AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras)."
                r1.<init>(r2)
                throw r1
        }

        @Override // androidx.lifecycle.e0.d, androidx.lifecycle.e0.c
        public final androidx.lifecycle.b0 b(java.lang.Class r2, p374s3.d r3) {
                r1 = this;
                android.app.Application r0 = r1.f31554b
                if (r0 == 0) goto L9
                androidx.lifecycle.b0 r1 = r1.a(r2)
                return r1
            L9:
                androidx.lifecycle.e0$a$a r0 = androidx.lifecycle.e0.a.f31553d
                java.util.LinkedHashMap r3 = r3.f75176a
                java.lang.Object r3 = r3.get(r0)
                android.app.Application r3 = (android.app.Application) r3
                if (r3 == 0) goto L1a
                androidx.lifecycle.b0 r1 = r1.d(r2, r3)
                return r1
            L1a:
                java.lang.Class<androidx.lifecycle.AndroidViewModel> r1 = androidx.lifecycle.AndroidViewModel.class
                boolean r1 = r1.isAssignableFrom(r2)
                if (r1 != 0) goto L27
                androidx.lifecycle.b0 r1 = Mf.e.e(r2)
                return r1
            L27:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "CreationExtras must have an application by `APPLICATION_KEY`"
                r1.<init>(r2)
                throw r1
        }

        public final <T extends androidx.lifecycle.b0> T d(java.lang.Class<T> r2, android.app.Application r3) {
                r1 = this;
                java.lang.String r1 = "Cannot create an instance of "
                java.lang.Class<androidx.lifecycle.AndroidViewModel> r0 = androidx.lifecycle.AndroidViewModel.class
                boolean r0 = r0.isAssignableFrom(r2)
                if (r0 == 0) goto L52
                java.lang.Class<android.app.Application> r0 = android.app.Application.class
                java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.reflect.InvocationTargetException -> L22 java.lang.InstantiationException -> L24 java.lang.IllegalAccessException -> L26 java.lang.NoSuchMethodException -> L28
                java.lang.reflect.Constructor r0 = r2.getConstructor(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L22 java.lang.InstantiationException -> L24 java.lang.IllegalAccessException -> L26 java.lang.NoSuchMethodException -> L28
                java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.reflect.InvocationTargetException -> L22 java.lang.InstantiationException -> L24 java.lang.IllegalAccessException -> L26 java.lang.NoSuchMethodException -> L28
                java.lang.Object r3 = r0.newInstance(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L22 java.lang.InstantiationException -> L24 java.lang.IllegalAccessException -> L26 java.lang.NoSuchMethodException -> L28
                androidx.lifecycle.b0 r3 = (androidx.lifecycle.b0) r3     // Catch: java.lang.reflect.InvocationTargetException -> L22 java.lang.InstantiationException -> L24 java.lang.IllegalAccessException -> L26 java.lang.NoSuchMethodException -> L28
                kotlin.jvm.internal.l.d(r3)
                return r3
            L22:
                r3 = move-exception
                goto L2a
            L24:
                r3 = move-exception
                goto L34
            L26:
                r3 = move-exception
                goto L3e
            L28:
                r3 = move-exception
                goto L48
            L2a:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = Hd.a.c(r2, r1)
                r0.<init>(r1, r3)
                throw r0
            L34:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = Hd.a.c(r2, r1)
                r0.<init>(r1, r3)
                throw r0
            L3e:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = Hd.a.c(r2, r1)
                r0.<init>(r1, r3)
                throw r0
            L48:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = Hd.a.c(r2, r1)
                r0.<init>(r1, r3)
                throw r0
            L52:
                androidx.lifecycle.b0 r1 = Mf.e.e(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static androidx.lifecycle.e0 a(androidx.lifecycle.g0 r1, androidx.lifecycle.e0.c r2, int r3) {
                r3 = r3 & 2
                java.lang.String r0 = "owner"
                if (r3 == 0) goto L17
                kotlin.jvm.internal.l.g(r1, r0)
                boolean r2 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r2 == 0) goto L15
                r2 = r1
                androidx.lifecycle.q r2 = (androidx.lifecycle.InterfaceC2919q) r2
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                goto L17
            L15:
                u3.b r2 = p413u3.b.f76408a
            L17:
                kotlin.jvm.internal.l.g(r1, r0)
                boolean r3 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r3 == 0) goto L26
                r3 = r1
                androidx.lifecycle.q r3 = (androidx.lifecycle.InterfaceC2919q) r3
                s3.a r3 = r3.getDefaultViewModelCreationExtras()
                goto L28
            L26:
                s3.a$a r3 = p374s3.a.C0822a.f75177b
            L28:
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "factory"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "extras"
                kotlin.jvm.internal.l.g(r3, r0)
                androidx.lifecycle.e0 r0 = new androidx.lifecycle.e0
                androidx.lifecycle.f0 r1 = r1.getViewModelStore()
                r0.<init>(r1, r2, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        default <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error."
                r0.<init>(r1)
                throw r0
        }

        default androidx.lifecycle.b0 b(java.lang.Class r1, p374s3.d r2) {
                r0 = this;
                androidx.lifecycle.b0 r0 = r0.a(r1)
                return r0
        }

        default androidx.lifecycle.b0 c(p445vi.d r2, p374s3.d r3) {
                r1 = this;
                java.lang.String r0 = "modelClass"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Class r2 = p287ni.a.h(r2)
                androidx.lifecycle.b0 r1 = r1.b(r2, r3)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static androidx.lifecycle.e0.d f31555a;

        @Override // androidx.lifecycle.e0.c
        public <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r1) {
                r0 = this;
                androidx.lifecycle.b0 r0 = Mf.e.e(r1)
                return r0
        }

        @Override // androidx.lifecycle.e0.c
        public androidx.lifecycle.b0 b(java.lang.Class r1, p374s3.d r2) {
                r0 = this;
                androidx.lifecycle.b0 r0 = r0.a(r1)
                return r0
        }

        @Override // androidx.lifecycle.e0.c
        public final androidx.lifecycle.b0 c(p445vi.d r2, p374s3.d r3) {
                r1 = this;
                java.lang.String r0 = "modelClass"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Class r2 = p287ni.a.h(r2)
                androidx.lifecycle.b0 r1 = r1.b(r2, r3)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {
        public e() {
                r0 = this;
                r0.<init>()
                return
        }

        public void d(androidx.lifecycle.b0 r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements s3.a.b<java.lang.String> {
    }

    static {
            androidx.lifecycle.e0$f r0 = new androidx.lifecycle.e0$f
            r0.<init>()
            androidx.lifecycle.e0.f31550b = r0
            return
    }

    public e0(androidx.lifecycle.f0 r2, androidx.lifecycle.e0.c r3, p374s3.a r4) {
            r1 = this;
            java.lang.String r0 = "store"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.d r0 = new u3.d
            r0.<init>(r2, r3, r4)
            r1.<init>()
            r1.f31551a = r0
            return
    }

    public e0(androidx.lifecycle.g0 r4) {
            r3 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.lifecycle.f0 r0 = r4.getViewModelStore()
            boolean r1 = r4 instanceof androidx.lifecycle.InterfaceC2919q
            if (r1 == 0) goto L15
            r2 = r4
            androidx.lifecycle.q r2 = (androidx.lifecycle.InterfaceC2919q) r2
            androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
            goto L17
        L15:
            u3.b r2 = p413u3.b.f76408a
        L17:
            if (r1 == 0) goto L20
            androidx.lifecycle.q r4 = (androidx.lifecycle.InterfaceC2919q) r4
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            goto L22
        L20:
            s3.a$a r4 = p374s3.a.C0822a.f75177b
        L22:
            r3.<init>(r0, r2, r4)
            return
    }

    public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r1) {
            r0 = this;
            vi.d r1 = p287ni.a.k(r1)
            androidx.lifecycle.b0 r0 = r0.b(r1)
            return r0
    }

    public final <T extends androidx.lifecycle.b0> T b(p445vi.d<T> r3) {
            r2 = this;
            java.lang.String r0 = "modelClass"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r3.h()
            if (r0 == 0) goto L18
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            u3.d r2 = r2.f31551a
            androidx.lifecycle.b0 r2 = r2.a(r0, r3)
            return r2
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Local and anonymous classes can not be ViewModels"
            r2.<init>(r3)
            throw r2
    }
}
