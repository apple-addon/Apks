package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2935h<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.paging.AbstractC2935h.d f32746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T4.A<androidx.paging.AbstractC2935h.c> f32747b;

    /* JADX INFO: renamed from: androidx.paging.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<Value> f32748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Integer f32749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Integer f32750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32751d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32752e;

        public a(java.util.List r2, java.lang.Integer r3, java.lang.Integer r4, int r5, int r6) {
                r1 = this;
                java.lang.String r0 = "data"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f32748a = r2
                r1.f32749b = r3
                r1.f32750c = r4
                r1.f32751d = r5
                r1.f32752e = r6
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r5 >= 0) goto L21
                if (r5 != r1) goto L19
                goto L21
            L19:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Position must be non-negative"
                r1.<init>(r2)
                throw r1
            L21:
                boolean r2 = r2.isEmpty()
                if (r2 == 0) goto L34
                if (r5 > 0) goto L2c
                if (r6 > 0) goto L2c
                goto L34
            L2c:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Initial result cannot be empty if items are present in data set."
                r1.<init>(r2)
                throw r1
            L34:
                if (r6 >= 0) goto L41
                if (r6 != r1) goto L39
                goto L41
            L39:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "List size + position too large, last item in list beyond totalCount."
                r1.<init>(r2)
                throw r1
            L41:
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.paging.AbstractC2935h.a
                if (r0 == 0) goto L32
                androidx.paging.h$a r3 = (androidx.paging.AbstractC2935h.a) r3
                java.util.List<Value> r0 = r3.f32748a
                java.util.List<Value> r1 = r2.f32748a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L32
                java.lang.Integer r0 = r2.f32749b
                java.lang.Integer r1 = r3.f32749b
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L32
                java.lang.Integer r0 = r2.f32750c
                java.lang.Integer r1 = r3.f32750c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L32
                int r0 = r2.f32751d
                int r1 = r3.f32751d
                if (r0 != r1) goto L32
                int r2 = r2.f32752e
                int r3 = r3.f32752e
                if (r2 != r3) goto L32
                r2 = 1
                return r2
            L32:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<Key, Value> {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract androidx.paging.AbstractC2935h<Key, Value> a();
    }

    /* JADX INFO: renamed from: androidx.paging.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a();
    }

    /* JADX INFO: renamed from: androidx.paging.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<androidx.paging.AbstractC2935h.d> {
        private static final /* synthetic */ androidx.paging.AbstractC2935h.d[] $VALUES = null;
        public static final androidx.paging.AbstractC2935h.d ITEM_KEYED = null;
        public static final androidx.paging.AbstractC2935h.d PAGE_KEYED = null;
        public static final androidx.paging.AbstractC2935h.d POSITIONAL = null;

        static {
                androidx.paging.h$d r0 = new androidx.paging.h$d
                java.lang.String r1 = "POSITIONAL"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.paging.AbstractC2935h.d.POSITIONAL = r0
                androidx.paging.h$d r1 = new androidx.paging.h$d
                java.lang.String r2 = "PAGE_KEYED"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.paging.AbstractC2935h.d.PAGE_KEYED = r1
                androidx.paging.h$d r2 = new androidx.paging.h$d
                java.lang.String r3 = "ITEM_KEYED"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.paging.AbstractC2935h.d.ITEM_KEYED = r2
                androidx.paging.h$d[] r0 = new androidx.paging.AbstractC2935h.d[]{r0, r1, r2}
                androidx.paging.AbstractC2935h.d.$VALUES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.paging.AbstractC2935h.d valueOf(java.lang.String r1) {
                java.lang.Class<androidx.paging.h$d> r0 = androidx.paging.AbstractC2935h.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.paging.h$d r1 = (androidx.paging.AbstractC2935h.d) r1
                return r1
        }

        public static androidx.paging.AbstractC2935h.d[] values() {
                androidx.paging.h$d[] r0 = androidx.paging.AbstractC2935h.d.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.paging.h$d[] r0 = (androidx.paging.AbstractC2935h.d[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.D f32753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f32754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f32756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32757e;

        public e(T4.D r2, K r3, int r4, boolean r5, int r6) {
                r1 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f32753a = r2
                r1.f32754b = r3
                r1.f32755c = r4
                r1.f32756d = r5
                r1.f32757e = r6
                T4.D r1 = T4.D.REFRESH
                if (r2 == r1) goto L21
                if (r3 == 0) goto L19
                return
            L19:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Key must be non-null for prepend/append"
                r1.<init>(r2)
                throw r1
            L21:
                return
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.l<androidx.paging.AbstractC2935h.c, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.paging.AbstractC2935h.f f32758a = null;

        static {
                androidx.paging.h$f r0 = new androidx.paging.h$f
                r1 = 1
                r0.<init>(r1)
                androidx.paging.AbstractC2935h.f.f32758a = r0
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(androidx.paging.AbstractC2935h.c r1) {
                r0 = this;
                androidx.paging.h$c r1 = (androidx.paging.AbstractC2935h.c) r1
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                r1.a()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.AbstractC2935h<Key, Value> f32759a;

        public g(androidx.paging.AbstractC2935h<Key, Value> r1) {
                r0 = this;
                r0.f32759a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Boolean invoke() {
                r0 = this;
                androidx.paging.h<Key, Value> r0 = r0.f32759a
                boolean r0 = r0.d()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    public AbstractC2935h(androidx.paging.AbstractC2935h.d r3) {
            r2 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f32746a = r3
            T4.A r3 = new T4.A
            androidx.paging.h$g r0 = new androidx.paging.h$g
            r0.<init>(r2)
            androidx.paging.h$f r1 = androidx.paging.AbstractC2935h.f.f32758a
            r3.<init>(r1, r0)
            r2.f32747b = r3
            return
    }

    public void a(androidx.paging.C2947u.a r1) {
            r0 = this;
            T4.A<androidx.paging.h$c> r0 = r0.f32747b
            r0.b(r1)
            return
    }

    public abstract Key b(Value r1);

    public void c() {
            r0 = this;
            T4.A<androidx.paging.h$c> r0 = r0.f32747b
            r0.a()
            return
    }

    public boolean d() {
            r0 = this;
            T4.A<androidx.paging.h$c> r0 = r0.f32747b
            boolean r0 = r0.f20841e
            return r0
    }

    public abstract java.lang.Object e(androidx.paging.AbstractC2935h.e r1, p150gi.c r2);

    public void f(androidx.paging.C2948v r1) {
            r0 = this;
            T4.A<androidx.paging.h$c> r0 = r0.f32747b
            r0.c(r1)
            return
    }
}
