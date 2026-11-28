package Ak;

/* JADX INFO: renamed from: Ak.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0948b extends Ak.InterfaceC0954h.a {

    /* JADX INFO: renamed from: Ak.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Ak.InterfaceC0954h<jk.F, jk.F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ak.C0948b.a f642a = null;

        static {
                Ak.b$a r0 = new Ak.b$a
                r0.<init>()
                Ak.C0948b.a.f642a = r0
                return
        }

        @Override // Ak.InterfaceC0954h
        public final jk.F convert(jk.F r5) throws java.io.IOException {
                r4 = this;
                jk.F r5 = (jk.F) r5
                wk.f r4 = new wk.f     // Catch: java.lang.Throwable -> L1f
                r4.<init>()     // Catch: java.lang.Throwable -> L1f
                wk.h r0 = r5.h()     // Catch: java.lang.Throwable -> L1f
                r0.T(r4)     // Catch: java.lang.Throwable -> L1f
                jk.w r0 = r5.c()     // Catch: java.lang.Throwable -> L1f
                long r1 = r5.b()     // Catch: java.lang.Throwable -> L1f
                jk.E r3 = new jk.E     // Catch: java.lang.Throwable -> L1f
                r3.<init>(r0, r1, r4)     // Catch: java.lang.Throwable -> L1f
                r5.close()
                return r3
            L1f:
                r4 = move-exception
                r5.close()
                throw r4
        }
    }

    /* JADX INFO: renamed from: Ak.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0006b implements Ak.InterfaceC0954h<jk.C, jk.C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ak.C0948b.C0006b f643a = null;

        static {
                Ak.b$b r0 = new Ak.b$b
                r0.<init>()
                Ak.C0948b.C0006b.f643a = r0
                return
        }

        @Override // Ak.InterfaceC0954h
        public final jk.C convert(jk.C r1) throws java.io.IOException {
                r0 = this;
                jk.C r1 = (jk.C) r1
                return r1
        }
    }

    /* JADX INFO: renamed from: Ak.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Ak.InterfaceC0954h<jk.F, jk.F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ak.C0948b.c f644a = null;

        static {
                Ak.b$c r0 = new Ak.b$c
                r0.<init>()
                Ak.C0948b.c.f644a = r0
                return
        }

        @Override // Ak.InterfaceC0954h
        public final jk.F convert(jk.F r1) throws java.io.IOException {
                r0 = this;
                jk.F r1 = (jk.F) r1
                return r1
        }
    }

    /* JADX INFO: renamed from: Ak.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Ak.InterfaceC0954h<java.lang.Object, java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ak.C0948b.d f645a = null;

        static {
                Ak.b$d r0 = new Ak.b$d
                r0.<init>()
                Ak.C0948b.d.f645a = r0
                return
        }

        @Override // Ak.InterfaceC0954h
        public final java.lang.String convert(java.lang.Object r1) throws java.io.IOException {
                r0 = this;
                java.lang.String r0 = r1.toString()
                return r0
        }
    }

    /* JADX INFO: renamed from: Ak.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Ak.InterfaceC0954h<jk.F, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ak.C0948b.e f646a = null;

        static {
                Ak.b$e r0 = new Ak.b$e
                r0.<init>()
                Ak.C0948b.e.f646a = r0
                return
        }

        @Override // Ak.InterfaceC0954h
        public final kotlin.Unit convert(jk.F r1) throws java.io.IOException {
                r0 = this;
                jk.F r1 = (jk.F) r1
                r1.close()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: Ak.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements Ak.InterfaceC0954h<jk.F, java.lang.Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ak.C0948b.f f647a = null;

        static {
                Ak.b$f r0 = new Ak.b$f
                r0.<init>()
                Ak.C0948b.f.f647a = r0
                return
        }

        @Override // Ak.InterfaceC0954h
        public final java.lang.Void convert(jk.F r1) throws java.io.IOException {
                r0 = this;
                jk.F r1 = (jk.F) r1
                r1.close()
                r0 = 0
                return r0
        }
    }

    @Override // Ak.InterfaceC0954h.a
    public final Ak.InterfaceC0954h a(java.lang.reflect.Type r1) {
            r0 = this;
            java.lang.Class<jk.C> r0 = jk.C.class
            java.lang.Class r1 = Ak.K.e(r1)
            boolean r0 = r0.isAssignableFrom(r1)
            if (r0 == 0) goto Lf
            Ak.b$b r0 = Ak.C0948b.C0006b.f643a
            return r0
        Lf:
            r0 = 0
            return r0
    }

    @Override // Ak.InterfaceC0954h.a
    public final Ak.InterfaceC0954h<jk.F, ?> b(java.lang.reflect.Type r1, java.lang.annotation.Annotation[] r2, Ak.G r3) {
            r0 = this;
            java.lang.Class<jk.F> r0 = jk.F.class
            if (r1 != r0) goto L12
            java.lang.Class<Bk.w> r0 = Bk.w.class
            boolean r0 = Ak.K.h(r0, r2)
            if (r0 == 0) goto Lf
            Ak.b$c r0 = Ak.C0948b.c.f644a
            return r0
        Lf:
            Ak.b$a r0 = Ak.C0948b.a.f642a
            return r0
        L12:
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            if (r1 != r0) goto L19
            Ak.b$f r0 = Ak.C0948b.f.f647a
            return r0
        L19:
            boolean r0 = Ak.K.i(r1)
            if (r0 == 0) goto L22
            Ak.b$e r0 = Ak.C0948b.e.f646a
            return r0
        L22:
            r0 = 0
            return r0
    }
}
