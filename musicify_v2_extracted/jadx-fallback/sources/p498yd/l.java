package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p498yd.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<?> f85231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Class<?> f85232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p303od.l<java.lang.Object> f85233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p303od.l<java.lang.Object> f85234d;

        public a(yd.l.e r1, java.lang.Class r2, p303od.l r3, java.lang.Class r4, p303od.l r5) {
                r0 = this;
                r0.<init>()
                r0.f85231a = r2
                r0.f85233c = r3
                r0.f85232b = r4
                r0.f85234d = r5
                return
        }

        @Override // p498yd.l
        public final p498yd.l b(java.lang.Class<?> r5, p303od.l<java.lang.Object> r6) {
                r4 = this;
                yd.l$f r0 = new yd.l$f
                java.lang.Class<?> r1 = r4.f85231a
                od.l<java.lang.Object> r2 = r4.f85233c
                r0.<init>(r1, r2)
                yd.l$f r1 = new yd.l$f
                java.lang.Class<?> r2 = r4.f85232b
                od.l<java.lang.Object> r3 = r4.f85234d
                r1.<init>(r2, r3)
                yd.l$f r2 = new yd.l$f
                r2.<init>(r5, r6)
                yd.l$f[] r5 = new yd.l.f[]{r0, r1, r2}
                yd.l$c r6 = new yd.l$c
                r6.<init>(r4, r5)
                return r6
        }

        @Override // p498yd.l
        public final p303od.l<java.lang.Object> c(java.lang.Class<?> r2) {
                r1 = this;
                java.lang.Class<?> r0 = r1.f85231a
                if (r2 != r0) goto L7
                od.l<java.lang.Object> r1 = r1.f85233c
                return r1
            L7:
                java.lang.Class<?> r0 = r1.f85232b
                if (r2 != r0) goto Le
                od.l<java.lang.Object> r1 = r1.f85234d
                return r1
            Le:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p498yd.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final yd.l.b f85235a = null;

        static {
                yd.l$b r0 = new yd.l$b
                r0.<init>()
                yd.l.b.f85235a = r0
                return
        }

        @Override // p498yd.l
        public final p498yd.l b(java.lang.Class<?> r2, p303od.l<java.lang.Object> r3) {
                r1 = this;
                yd.l$e r0 = new yd.l$e
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p498yd.l
        public final p303od.l<java.lang.Object> c(java.lang.Class<?> r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p498yd.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final yd.l.f[] f85236a;

        public c(p498yd.l r1, yd.l.f[] r2) {
                r0 = this;
                r0.<init>()
                r0.f85236a = r2
                return
        }

        @Override // p498yd.l
        public final p498yd.l b(java.lang.Class<?> r4, p303od.l<java.lang.Object> r5) {
                r3 = this;
                yd.l$f[] r0 = r3.f85236a
                int r1 = r0.length
                r2 = 8
                if (r1 != r2) goto L8
                return r3
            L8:
                int r2 = r1 + 1
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
                yd.l$f[] r0 = (yd.l.f[]) r0
                yd.l$f r2 = new yd.l$f
                r2.<init>(r4, r5)
                r0[r1] = r2
                yd.l$c r4 = new yd.l$c
                r4.<init>(r3, r0)
                return r4
        }

        @Override // p498yd.l
        public final p303od.l<java.lang.Object> c(java.lang.Class<?> r5) {
                r4 = this;
                yd.l$f[] r4 = r4.f85236a
                int r0 = r4.length
                r1 = 0
            L4:
                if (r1 >= r0) goto L12
                r2 = r4[r1]
                java.lang.Class<?> r3 = r2.f85241a
                if (r3 != r5) goto Lf
                od.l<java.lang.Object> r4 = r2.f85242b
                return r4
            Lf:
                int r1 = r1 + 1
                goto L4
            L12:
                r4 = 0
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p303od.l<java.lang.Object> f85237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p498yd.l f85238b;

        public d(p303od.l<java.lang.Object> r1, p498yd.l r2) {
                r0 = this;
                r0.<init>()
                r0.f85237a = r1
                r0.f85238b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p498yd.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<?> f85239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p303od.l<java.lang.Object> f85240b;

        public e(p498yd.l r1, java.lang.Class<?> r2, p303od.l<java.lang.Object> r3) {
                r0 = this;
                r0.<init>()
                r0.f85239a = r2
                r0.f85240b = r3
                return
        }

        @Override // p498yd.l
        public final p498yd.l b(java.lang.Class<?> r7, p303od.l<java.lang.Object> r8) {
                r6 = this;
                yd.l$a r0 = new yd.l$a
                java.lang.Class<?> r2 = r6.f85239a
                od.l<java.lang.Object> r3 = r6.f85240b
                r1 = r6
                r4 = r7
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p498yd.l
        public final p303od.l<java.lang.Object> c(java.lang.Class<?> r2) {
                r1 = this;
                java.lang.Class<?> r0 = r1.f85239a
                if (r2 != r0) goto L7
                od.l<java.lang.Object> r1 = r1.f85240b
                return r1
            L7:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<?> f85241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p303od.l<java.lang.Object> f85242b;

        public f(java.lang.Class<?> r1, p303od.l<java.lang.Object> r2) {
                r0 = this;
                r0.<init>()
                r0.f85241a = r1
                r0.f85242b = r2
                return
        }
    }

    public final yd.l.d a(p303od.g r1, p303od.w r2, p303od.c r3) throws p303od.i {
            r0 = this;
            od.l r2 = r2.n(r1, r3)
            yd.l$d r3 = new yd.l$d
            java.lang.Class<?> r1 = r1.f67370b
            yd.l r0 = r0.b(r1, r2)
            r3.<init>(r2, r0)
            return r3
    }

    public abstract p498yd.l b(java.lang.Class<?> r1, p303od.l<java.lang.Object> r2);

    public abstract p303od.l<java.lang.Object> c(java.lang.Class<?> r1);
}
