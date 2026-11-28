package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Uf.AbstractC2475a<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Uf.Q.a f22714d = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T[] f22715c;

        static {
                Uf.Q$a r0 = new Uf.Q$a
                r1 = 0
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r0.<init>(r1)
                Uf.Q.a.f22714d = r0
                return
        }

        public a(java.lang.Object[] r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0, r0)
                r1.f22715c = r2
                return
        }

        @Override // Uf.AbstractC2475a
        public final T a(int r1) {
                r0 = this;
                T[] r0 = r0.f22715c
                r0 = r0[r1]
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<Uf.Q.b> implements java.util.Iterator<java.lang.Object> {
        private static final /* synthetic */ Uf.Q.b[] $VALUES = null;
        public static final Uf.Q.b INSTANCE = null;

        static {
                Uf.Q$b r0 = new Uf.Q$b
                java.lang.String r1 = "INSTANCE"
                r2 = 0
                r0.<init>(r1, r2)
                Uf.Q.b.INSTANCE = r0
                Uf.Q$b[] r0 = new Uf.Q.b[]{r0}
                Uf.Q.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Uf.Q.b valueOf(java.lang.String r1) {
                java.lang.Class<Uf.Q$b> r0 = Uf.Q.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Uf.Q$b r1 = (Uf.Q.b) r1
                return r1
        }

        public static Uf.Q.b[] values() {
                Uf.Q$b[] r0 = Uf.Q.b.$VALUES
                java.lang.Object r0 = r0.clone()
                Uf.Q$b[] r0 = (Uf.Q.b[]) r0
                return r0
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r0 = this;
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                r0.<init>()
                throw r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r1 = this;
                java.lang.String r1 = "no calls to next() since the last call to remove()"
                r0 = 0
                F3.m.x(r1, r0)
                return
        }
    }

    public static <T> boolean a(java.util.Collection<T> r2, java.util.Iterator<? extends T> r3) {
            r2.getClass()
            r3.getClass()
            r0 = 0
        L7:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L17
            java.lang.Object r1 = r3.next()
            boolean r1 = r2.add(r1)
            r0 = r0 | r1
            goto L7
        L17:
            return r0
    }
}
