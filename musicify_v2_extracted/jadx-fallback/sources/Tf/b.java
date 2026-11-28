package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> implements java.util.Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Tf.b.EnumC0224b f21470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f21471b;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21472a = null;

        static {
                Tf.b$b[] r0 = Tf.b.EnumC0224b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Tf.b.a.f21472a = r0
                Tf.b$b r1 = Tf.b.EnumC0224b.DONE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = Tf.b.a.f21472a     // Catch: java.lang.NoSuchFieldError -> L1d
                Tf.b$b r1 = Tf.b.EnumC0224b.READY     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                return
        }
    }

    /* JADX INFO: renamed from: Tf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0224b extends java.lang.Enum<Tf.b.EnumC0224b> {
        private static final /* synthetic */ Tf.b.EnumC0224b[] $VALUES = null;
        public static final Tf.b.EnumC0224b DONE = null;
        public static final Tf.b.EnumC0224b FAILED = null;
        public static final Tf.b.EnumC0224b NOT_READY = null;
        public static final Tf.b.EnumC0224b READY = null;

        static {
                Tf.b$b r0 = new Tf.b$b
                java.lang.String r1 = "READY"
                r2 = 0
                r0.<init>(r1, r2)
                Tf.b.EnumC0224b.READY = r0
                Tf.b$b r1 = new Tf.b$b
                java.lang.String r2 = "NOT_READY"
                r3 = 1
                r1.<init>(r2, r3)
                Tf.b.EnumC0224b.NOT_READY = r1
                Tf.b$b r2 = new Tf.b$b
                java.lang.String r3 = "DONE"
                r4 = 2
                r2.<init>(r3, r4)
                Tf.b.EnumC0224b.DONE = r2
                Tf.b$b r3 = new Tf.b$b
                java.lang.String r4 = "FAILED"
                r5 = 3
                r3.<init>(r4, r5)
                Tf.b.EnumC0224b.FAILED = r3
                Tf.b$b[] r0 = new Tf.b.EnumC0224b[]{r0, r1, r2, r3}
                Tf.b.EnumC0224b.$VALUES = r0
                return
        }

        public EnumC0224b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Tf.b.EnumC0224b valueOf(java.lang.String r1) {
                java.lang.Class<Tf.b$b> r0 = Tf.b.EnumC0224b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Tf.b$b r1 = (Tf.b.EnumC0224b) r1
                return r1
        }

        public static Tf.b.EnumC0224b[] values() {
                Tf.b$b[] r0 = Tf.b.EnumC0224b.$VALUES
                java.lang.Object r0 = r0.clone()
                Tf.b$b[] r0 = (Tf.b.EnumC0224b[]) r0
                return r0
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r9 = this;
            Tf.b$b r0 = r9.f21470a
            Tf.b$b r1 = Tf.b.EnumC0224b.FAILED
            r2 = 0
            r3 = 1
            if (r0 == r1) goto La
            r0 = r3
            goto Lb
        La:
            r0 = r2
        Lb:
            F3.m.y(r0)
            int[] r0 = Tf.b.a.f21472a
            Tf.b$b r4 = r9.f21470a
            int r4 = r4.ordinal()
            r0 = r0[r4]
            if (r0 == r3) goto L96
            r4 = 2
            if (r0 == r4) goto L95
            r9.f21470a = r1
            r0 = r9
            Tf.q$b r0 = (Tf.q.b) r0
            int r1 = r0.f21506e
        L24:
            int r4 = r0.f21506e
            r5 = -1
            if (r4 == r5) goto L84
            int r4 = r0.b(r4)
            java.lang.CharSequence r6 = r0.f21504c
            if (r4 != r5) goto L38
            int r4 = r6.length()
            r0.f21506e = r5
            goto L3e
        L38:
            int r7 = r0.a(r4)
            r0.f21506e = r7
        L3e:
            int r7 = r0.f21506e
            if (r7 != r1) goto L4f
            int r7 = r7 + 1
            r0.f21506e = r7
            int r4 = r6.length()
            if (r7 <= r4) goto L24
            r0.f21506e = r5
            goto L24
        L4f:
            Tf.c$m r7 = r0.f21505d
            if (r1 >= r4) goto L59
            r6.charAt(r1)
            r7.getClass()
        L59:
            if (r4 <= r1) goto L63
            int r8 = r4 + (-1)
            r6.charAt(r8)
            r7.getClass()
        L63:
            int r8 = r0.f21507f
            if (r8 != r3) goto L78
            int r4 = r6.length()
            r0.f21506e = r5
            if (r4 <= r1) goto L7b
            int r0 = r4 + (-1)
            r6.charAt(r0)
            r7.getClass()
            goto L7b
        L78:
            int r8 = r8 - r3
            r0.f21507f = r8
        L7b:
            java.lang.CharSequence r0 = r6.subSequence(r1, r4)
            java.lang.String r0 = r0.toString()
            goto L89
        L84:
            Tf.b$b r1 = Tf.b.EnumC0224b.DONE
            r0.f21470a = r1
            r0 = 0
        L89:
            r9.f21471b = r0
            Tf.b$b r0 = r9.f21470a
            Tf.b$b r1 = Tf.b.EnumC0224b.DONE
            if (r0 == r1) goto L96
            Tf.b$b r0 = Tf.b.EnumC0224b.READY
            r9.f21470a = r0
        L95:
            return r3
        L96:
            return r2
    }

    @Override // java.util.Iterator
    public final T next() {
            r2 = this;
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L10
            Tf.b$b r0 = Tf.b.EnumC0224b.NOT_READY
            r2.f21470a = r0
            java.lang.String r0 = r2.f21471b
            r1 = 0
            r2.f21471b = r1
            return r0
        L10:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
