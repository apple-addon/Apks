package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<T> extends yi.j0.b<T> implements p308oi.a<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p308oi.a<T> f85749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile java.lang.ref.SoftReference<java.lang.Object> f85750c;

        public a(Ei.InterfaceC1069b r2, p308oi.a r3) {
                r1 = this;
                if (r3 == 0) goto L14
                r1.<init>()
                r0 = 0
                r1.f85750c = r0
                r1.f85749b = r3
                if (r2 == 0) goto L13
                java.lang.ref.SoftReference r3 = new java.lang.ref.SoftReference
                r3.<init>(r2)
                r1.f85750c = r3
            L13:
                return
            L14:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null"
                r1.<init>(r2)
                throw r1
        }

        @Override // p308oi.a
        public final T invoke() {
                r3 = this;
                java.lang.ref.SoftReference<java.lang.Object> r0 = r3.f85750c
                yi.j0$b$a r1 = yi.j0.b.f85751a
                if (r0 == 0) goto L11
                java.lang.Object r0 = r0.get()
                if (r0 == 0) goto L11
                if (r0 != r1) goto L10
                r3 = 0
                return r3
            L10:
                return r0
            L11:
                oi.a<T> r0 = r3.f85749b
                java.lang.Object r0 = r0.invoke()
                java.lang.ref.SoftReference r2 = new java.lang.ref.SoftReference
                if (r0 != 0) goto L1c
                goto L1d
            L1c:
                r1 = r0
            L1d:
                r2.<init>(r1)
                r3.f85750c = r2
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final yi.j0.b.a f85751a = null;

        /* JADX INFO: compiled from: MusicApp */
        public static class a {
        }

        static {
                yi.j0$b$a r0 = new yi.j0$b$a
                r0.<init>()
                yi.j0.b.f85751a = r0
                return
        }
    }

    public static yi.j0.a a(Ei.InterfaceC1069b r1, p308oi.a r2) {
            if (r2 == 0) goto L8
            yi.j0$a r0 = new yi.j0$a
            r0.<init>(r1, r2)
            return r0
        L8:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null"
            r1.<init>(r2)
            throw r1
    }
}
