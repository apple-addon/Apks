package Uf;

/* JADX INFO: renamed from: Uf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2476b<T> extends Uf.z0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Uf.AbstractC2476b.EnumC0237b f22738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f22739b;

    /* JADX INFO: renamed from: Uf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22740a = null;

        static {
                Uf.b$b[] r0 = Uf.AbstractC2476b.EnumC0237b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Uf.AbstractC2476b.a.f22740a = r0
                Uf.b$b r1 = Uf.AbstractC2476b.EnumC0237b.DONE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = Uf.AbstractC2476b.a.f22740a     // Catch: java.lang.NoSuchFieldError -> L1d
                Uf.b$b r1 = Uf.AbstractC2476b.EnumC0237b.READY     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                return
        }
    }

    /* JADX INFO: renamed from: Uf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0237b extends java.lang.Enum<Uf.AbstractC2476b.EnumC0237b> {
        private static final /* synthetic */ Uf.AbstractC2476b.EnumC0237b[] $VALUES = null;
        public static final Uf.AbstractC2476b.EnumC0237b DONE = null;
        public static final Uf.AbstractC2476b.EnumC0237b FAILED = null;
        public static final Uf.AbstractC2476b.EnumC0237b NOT_READY = null;
        public static final Uf.AbstractC2476b.EnumC0237b READY = null;

        static {
                Uf.b$b r0 = new Uf.b$b
                java.lang.String r1 = "READY"
                r2 = 0
                r0.<init>(r1, r2)
                Uf.AbstractC2476b.EnumC0237b.READY = r0
                Uf.b$b r1 = new Uf.b$b
                java.lang.String r2 = "NOT_READY"
                r3 = 1
                r1.<init>(r2, r3)
                Uf.AbstractC2476b.EnumC0237b.NOT_READY = r1
                Uf.b$b r2 = new Uf.b$b
                java.lang.String r3 = "DONE"
                r4 = 2
                r2.<init>(r3, r4)
                Uf.AbstractC2476b.EnumC0237b.DONE = r2
                Uf.b$b r3 = new Uf.b$b
                java.lang.String r4 = "FAILED"
                r5 = 3
                r3.<init>(r4, r5)
                Uf.AbstractC2476b.EnumC0237b.FAILED = r3
                Uf.b$b[] r0 = new Uf.AbstractC2476b.EnumC0237b[]{r0, r1, r2, r3}
                Uf.AbstractC2476b.EnumC0237b.$VALUES = r0
                return
        }

        public EnumC0237b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Uf.AbstractC2476b.EnumC0237b valueOf(java.lang.String r1) {
                java.lang.Class<Uf.b$b> r0 = Uf.AbstractC2476b.EnumC0237b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Uf.b$b r1 = (Uf.AbstractC2476b.EnumC0237b) r1
                return r1
        }

        public static Uf.AbstractC2476b.EnumC0237b[] values() {
                Uf.b$b[] r0 = Uf.AbstractC2476b.EnumC0237b.$VALUES
                java.lang.Object r0 = r0.clone()
                Uf.b$b[] r0 = (Uf.AbstractC2476b.EnumC0237b[]) r0
                return r0
        }
    }

    public AbstractC2476b() {
            r1 = this;
            r1.<init>()
            Uf.b$b r0 = Uf.AbstractC2476b.EnumC0237b.NOT_READY
            r1.f22738a = r0
            return
    }

    public abstract T a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r5 = this;
            Uf.b$b r0 = r5.f22738a
            Uf.b$b r1 = Uf.AbstractC2476b.EnumC0237b.FAILED
            r2 = 0
            r3 = 1
            if (r0 == r1) goto La
            r0 = r3
            goto Lb
        La:
            r0 = r2
        Lb:
            F3.m.y(r0)
            int[] r0 = Uf.AbstractC2476b.a.f22740a
            Uf.b$b r4 = r5.f22738a
            int r4 = r4.ordinal()
            r0 = r0[r4]
            if (r0 == r3) goto L30
            r4 = 2
            if (r0 == r4) goto L2f
            r5.f22738a = r1
            java.lang.Object r0 = r5.a()
            r5.f22739b = r0
            Uf.b$b r0 = r5.f22738a
            Uf.b$b r1 = Uf.AbstractC2476b.EnumC0237b.DONE
            if (r0 == r1) goto L30
            Uf.b$b r0 = Uf.AbstractC2476b.EnumC0237b.READY
            r5.f22738a = r0
        L2f:
            return r3
        L30:
            return r2
    }

    @Override // java.util.Iterator
    public final T next() {
            r2 = this;
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L10
            Uf.b$b r0 = Uf.AbstractC2476b.EnumC0237b.NOT_READY
            r2.f22738a = r0
            T r0 = r2.f22739b
            r1 = 0
            r2.f22739b = r1
            return r0
        L10:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }
}
