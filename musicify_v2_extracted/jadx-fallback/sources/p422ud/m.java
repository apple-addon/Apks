package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ud.m.c f76787a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p422ud.m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ud.m.a f76788b = null;

        static {
                ud.m$a r0 = new ud.m$a
                r0.<init>()
                ud.m.a.f76788b = r0
                return
        }

        @Override // p422ud.m
        public final p422ud.m a(java.lang.annotation.Annotation r2) {
                r1 = this;
                ud.m$e r1 = new ud.m$e
                java.lang.Class r0 = r2.annotationType()
                r1.<init>()
                r1.f76792b = r0
                r1.f76793c = r2
                return r1
        }

        @Override // p422ud.m
        public final L4.h b() {
                r0 = this;
                L4.h r0 = new L4.h
                r0.<init>()
                return r0
        }

        @Override // p422ud.m
        public final Bd.a c() {
                r0 = this;
                ud.m$c r0 = p422ud.m.f76787a
                return r0
        }

        @Override // p422ud.m
        public final boolean d(java.lang.annotation.Annotation r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p422ud.m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.HashMap<java.lang.Class<?>, java.lang.annotation.Annotation> f76789b;

        public b(java.lang.Class r2, java.lang.annotation.Annotation r3, java.lang.Class r4, java.lang.annotation.Annotation r5) {
                r1 = this;
                r1.<init>()
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.f76789b = r0
                r0.put(r2, r3)
                r0.put(r4, r5)
                return
        }

        @Override // p422ud.m
        public final p422ud.m a(java.lang.annotation.Annotation r3) {
                r2 = this;
                java.util.HashMap<java.lang.Class<?>, java.lang.annotation.Annotation> r0 = r2.f76789b
                java.lang.Class r1 = r3.annotationType()
                r0.put(r1, r3)
                return r2
        }

        @Override // p422ud.m
        public final L4.h b() {
                r4 = this;
                L4.h r0 = new L4.h
                r0.<init>()
                java.util.HashMap<java.lang.Class<?>, java.lang.annotation.Annotation> r4 = r4.f76789b
                java.util.Collection r4 = r4.values()
                java.util.Iterator r4 = r4.iterator()
            Lf:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L3d
                java.lang.Object r1 = r4.next()
                java.lang.annotation.Annotation r1 = (java.lang.annotation.Annotation) r1
                java.lang.Object r2 = r0.f11578b
                java.util.HashMap r2 = (java.util.HashMap) r2
                if (r2 != 0) goto L28
                java.util.HashMap r2 = new java.util.HashMap
                r2.<init>()
                r0.f11578b = r2
            L28:
                java.lang.Object r2 = r0.f11578b
                java.util.HashMap r2 = (java.util.HashMap) r2
                java.lang.Class r3 = r1.annotationType()
                java.lang.Object r2 = r2.put(r3, r1)
                java.lang.annotation.Annotation r2 = (java.lang.annotation.Annotation) r2
                if (r2 == 0) goto Lf
                boolean r1 = r2.equals(r1)
                goto Lf
            L3d:
                return r0
        }

        @Override // p422ud.m
        public final Bd.a c() {
                r4 = this;
                java.util.HashMap<java.lang.Class<?>, java.lang.annotation.Annotation> r4 = r4.f76789b
                int r0 = r4.size()
                r1 = 2
                if (r0 != r1) goto L3b
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r4 = r4.next()
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                ud.m$f r1 = new ud.m$f
                java.lang.Object r2 = r0.getKey()
                java.lang.Class r2 = (java.lang.Class) r2
                java.lang.Object r0 = r0.getValue()
                java.lang.annotation.Annotation r0 = (java.lang.annotation.Annotation) r0
                java.lang.Object r3 = r4.getKey()
                java.lang.Class r3 = (java.lang.Class) r3
                java.lang.Object r4 = r4.getValue()
                java.lang.annotation.Annotation r4 = (java.lang.annotation.Annotation) r4
                r1.<init>(r2, r0, r3, r4)
                return r1
            L3b:
                L4.h r0 = new L4.h
                r0.<init>(r4)
                return r0
        }

        @Override // p422ud.m
        public final boolean d(java.lang.annotation.Annotation r1) {
                r0 = this;
                java.util.HashMap<java.lang.Class<?>, java.lang.annotation.Annotation> r0 = r0.f76789b
                java.lang.Class r1 = r1.annotationType()
                boolean r0 = r0.containsKey(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Bd.a, java.io.Serializable {
        private static final long serialVersionUID = 1;

        @Override // Bd.a
        public final <A extends java.lang.annotation.Annotation> A a(java.lang.Class<A> r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Bd.a
        public final int size() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Bd.a, java.io.Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<?> f76790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.annotation.Annotation f76791b;

        public d(java.lang.Class<?> r1, java.lang.annotation.Annotation r2) {
                r0 = this;
                r0.<init>()
                r0.f76790a = r1
                r0.f76791b = r2
                return
        }

        @Override // Bd.a
        public final <A extends java.lang.annotation.Annotation> A a(java.lang.Class<A> r2) {
                r1 = this;
                java.lang.Class<?> r0 = r1.f76790a
                if (r0 != r2) goto L7
                java.lang.annotation.Annotation r1 = r1.f76791b
                return r1
            L7:
                r1 = 0
                return r1
        }

        @Override // Bd.a
        public final int size() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends p422ud.m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Class<?> f76792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.annotation.Annotation f76793c;

        @Override // p422ud.m
        public final p422ud.m a(java.lang.annotation.Annotation r4) {
                r3 = this;
                java.lang.Class r0 = r4.annotationType()
                java.lang.Class<?> r1 = r3.f76792b
                if (r1 != r0) goto Lb
                r3.f76793c = r4
                return r3
            Lb:
                ud.m$b r2 = new ud.m$b
                java.lang.annotation.Annotation r3 = r3.f76793c
                r2.<init>(r1, r3, r0, r4)
                return r2
        }

        @Override // p422ud.m
        public final L4.h b() {
                r3 = this;
                java.lang.annotation.Annotation r0 = r3.f76793c
                java.util.HashMap r1 = new java.util.HashMap
                r2 = 4
                r1.<init>(r2)
                java.lang.Class<?> r3 = r3.f76792b
                r1.put(r3, r0)
                L4.h r3 = new L4.h
                r3.<init>(r1)
                return r3
        }

        @Override // p422ud.m
        public final Bd.a c() {
                r2 = this;
                ud.m$d r0 = new ud.m$d
                java.lang.Class<?> r1 = r2.f76792b
                java.lang.annotation.Annotation r2 = r2.f76793c
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p422ud.m
        public final boolean d(java.lang.annotation.Annotation r1) {
                r0 = this;
                java.lang.Class r1 = r1.annotationType()
                java.lang.Class<?> r0 = r0.f76792b
                if (r1 != r0) goto La
                r0 = 1
                return r0
            La:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f implements Bd.a, java.io.Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<?> f76794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Class<?> f76795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.annotation.Annotation f76796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.annotation.Annotation f76797d;

        public f(java.lang.Class<?> r1, java.lang.annotation.Annotation r2, java.lang.Class<?> r3, java.lang.annotation.Annotation r4) {
                r0 = this;
                r0.<init>()
                r0.f76794a = r1
                r0.f76796c = r2
                r0.f76795b = r3
                r0.f76797d = r4
                return
        }

        @Override // Bd.a
        public final <A extends java.lang.annotation.Annotation> A a(java.lang.Class<A> r2) {
                r1 = this;
                java.lang.Class<?> r0 = r1.f76794a
                if (r0 != r2) goto L7
                java.lang.annotation.Annotation r1 = r1.f76796c
                return r1
            L7:
                java.lang.Class<?> r0 = r1.f76795b
                if (r0 != r2) goto Le
                java.lang.annotation.Annotation r1 = r1.f76797d
                return r1
            Le:
                r1 = 0
                return r1
        }

        @Override // Bd.a
        public final int size() {
                r0 = this;
                r0 = 2
                return r0
        }
    }

    static {
            ud.m$c r0 = new ud.m$c
            r0.<init>()
            p422ud.m.f76787a = r0
            return
    }

    public abstract p422ud.m a(java.lang.annotation.Annotation r1);

    public abstract L4.h b();

    public abstract Bd.a c();

    public abstract boolean d(java.lang.annotation.Annotation r1);
}
