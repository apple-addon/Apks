package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d implements java.io.Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f52463e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f52464f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p205jd.e f52465g = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p303od.p f52466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f52467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p205jd.e f52469d;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.fasterxml.jackson.core.d.a> {
        private static final /* synthetic */ com.fasterxml.jackson.core.d.a[] $VALUES = null;
        public static final com.fasterxml.jackson.core.d.a CANONICALIZE_FIELD_NAMES = null;
        public static final com.fasterxml.jackson.core.d.a FAIL_ON_SYMBOL_HASH_OVERFLOW = null;
        public static final com.fasterxml.jackson.core.d.a INTERN_FIELD_NAMES = null;
        public static final com.fasterxml.jackson.core.d.a USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING = null;
        private final boolean _defaultState;

        static {
                com.fasterxml.jackson.core.d$a r0 = new com.fasterxml.jackson.core.d$a
                java.lang.String r1 = "INTERN_FIELD_NAMES"
                r2 = 0
                r0.<init>(r1, r2)
                com.fasterxml.jackson.core.d.a.INTERN_FIELD_NAMES = r0
                com.fasterxml.jackson.core.d$a r1 = new com.fasterxml.jackson.core.d$a
                java.lang.String r2 = "CANONICALIZE_FIELD_NAMES"
                r3 = 1
                r1.<init>(r2, r3)
                com.fasterxml.jackson.core.d.a.CANONICALIZE_FIELD_NAMES = r1
                com.fasterxml.jackson.core.d$a r2 = new com.fasterxml.jackson.core.d$a
                java.lang.String r3 = "FAIL_ON_SYMBOL_HASH_OVERFLOW"
                r4 = 2
                r2.<init>(r3, r4)
                com.fasterxml.jackson.core.d.a.FAIL_ON_SYMBOL_HASH_OVERFLOW = r2
                com.fasterxml.jackson.core.d$a r3 = new com.fasterxml.jackson.core.d$a
                java.lang.String r4 = "USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING"
                r5 = 3
                r3.<init>(r4, r5)
                com.fasterxml.jackson.core.d.a.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING = r3
                com.fasterxml.jackson.core.d$a[] r0 = new com.fasterxml.jackson.core.d.a[]{r0, r1, r2, r3}
                com.fasterxml.jackson.core.d.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 1
                r0._defaultState = r1
                return
        }

        public static int a() {
                com.fasterxml.jackson.core.d$a[] r0 = values()
                int r1 = r0.length
                r2 = 0
                r3 = r2
            L7:
                if (r2 >= r1) goto L1a
                r4 = r0[r2]
                boolean r5 = r4._defaultState
                if (r5 == 0) goto L17
                int r4 = r4.ordinal()
                r5 = 1
                int r4 = r5 << r4
                r3 = r3 | r4
            L17:
                int r2 = r2 + 1
                goto L7
            L1a:
                return r3
        }

        public static com.fasterxml.jackson.core.d.a valueOf(java.lang.String r1) {
                java.lang.Class<com.fasterxml.jackson.core.d$a> r0 = com.fasterxml.jackson.core.d.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.fasterxml.jackson.core.d$a r1 = (com.fasterxml.jackson.core.d.a) r1
                return r1
        }

        public static com.fasterxml.jackson.core.d.a[] values() {
                com.fasterxml.jackson.core.d$a[] r0 = com.fasterxml.jackson.core.d.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.fasterxml.jackson.core.d$a[] r0 = (com.fasterxml.jackson.core.d.a[]) r0
                return r0
        }
    }

    static {
            int r0 = com.fasterxml.jackson.core.d.a.a()
            com.fasterxml.jackson.core.d.f52463e = r0
            com.fasterxml.jackson.core.h.a.a()
            int r0 = com.fasterxml.jackson.core.f.b.a()
            com.fasterxml.jackson.core.d.f52464f = r0
            jd.e r0 = p282nd.e.f65873h
            com.fasterxml.jackson.core.d.f52465g = r0
            return
    }

    public final p282nd.a a() {
            r5 = this;
            com.fasterxml.jackson.core.d$a r0 = com.fasterxml.jackson.core.d.a.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING
            r1 = 1
            int r0 = r0.ordinal()
            int r0 = r1 << r0
            int r5 = r5.f52467b
            r5 = r5 & r0
            if (r5 == 0) goto L4e
            java.lang.ThreadLocal<java.lang.ref.SoftReference<nd.a>> r5 = p282nd.b.f65861b
            java.lang.Object r0 = r5.get()
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0
            if (r0 != 0) goto L1a
            r0 = 0
            goto L20
        L1a:
            java.lang.Object r0 = r0.get()
            nd.a r0 = (p282nd.a) r0
        L20:
            if (r0 != 0) goto L4d
            nd.a r0 = new nd.a
            r0.<init>()
            nd.i r1 = p282nd.b.f65860a
            if (r1 == 0) goto L45
            java.lang.ref.SoftReference r2 = new java.lang.ref.SoftReference
            java.lang.ref.ReferenceQueue<nd.a> r3 = r1.f65894b
            r2.<init>(r0, r3)
            java.util.concurrent.ConcurrentHashMap r1 = r1.f65893a
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r1.put(r2, r4)
        L39:
            java.lang.ref.Reference r4 = r3.poll()
            java.lang.ref.SoftReference r4 = (java.lang.ref.SoftReference) r4
            if (r4 == 0) goto L4a
            r1.remove(r4)
            goto L39
        L45:
            java.lang.ref.SoftReference r2 = new java.lang.ref.SoftReference
            r2.<init>(r0)
        L4a:
            r5.set(r2)
        L4d:
            return r0
        L4e:
            nd.a r5 = new nd.a
            r5.<init>()
            return r5
    }

    public final p226kd.b b(p282nd.c r6, com.fasterxml.jackson.core.c r7) throws java.io.IOException {
            r5 = this;
            i2.a r0 = new i2.a
            nd.a r1 = r5.a()
            r0.<init>(r1, r6)
            com.fasterxml.jackson.core.c r1 = com.fasterxml.jackson.core.c.UTF8
            jd.e r2 = r5.f52469d
            int r3 = r5.f52468c
            jd.e r4 = com.fasterxml.jackson.core.d.f52465g
            if (r7 != r1) goto L1f
            kd.d r7 = new kd.d
            od.p r5 = r5.f52466a
            r7.<init>(r0, r3, r5, r6)
            if (r2 == r4) goto L1e
            r7.f62826j = r2
        L1e:
            return r7
        L1f:
            if (r7 != r1) goto L27
            jd.f r7 = new jd.f
            r7.<init>(r0, r6)
            goto L31
        L27:
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter
            java.lang.String r7 = r7.a()
            r1.<init>(r6, r7)
            r7 = r1
        L31:
            kd.e r6 = new kd.e
            od.p r5 = r5.f52466a
            r6.<init>(r0, r3, r5, r7)
            if (r2 == r4) goto L3c
            r6.f62826j = r2
        L3c:
            return r6
    }

    public java.lang.Object readResolve() {
            r5 = this;
            com.fasterxml.jackson.core.d r0 = new com.fasterxml.jackson.core.d
            od.p r1 = r5.f52466a
            r0.<init>()
            java.lang.System.currentTimeMillis()
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            g1.c r3 = new g1.c
            r4 = 7
            r3.<init>(r4)
            r2.<init>(r3)
            java.lang.System.currentTimeMillis()
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            Nj.u0 r3 = new Nj.u0
            r4 = 7
            r3.<init>(r4)
            r2.<init>(r3)
            int r2 = com.fasterxml.jackson.core.d.f52463e
            r0.f52467b = r2
            int r2 = com.fasterxml.jackson.core.d.f52464f
            r0.f52468c = r2
            jd.e r2 = com.fasterxml.jackson.core.d.f52465g
            r0.f52469d = r2
            r0.f52466a = r1
            int r1 = r5.f52467b
            r0.f52467b = r1
            int r1 = r5.f52468c
            r0.f52468c = r1
            jd.e r5 = r5.f52469d
            r0.f52469d = r5
            return r0
    }
}
