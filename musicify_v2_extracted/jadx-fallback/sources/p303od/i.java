package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i extends com.fasterxml.jackson.core.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f67375d = 0;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.LinkedList<od.i.a> f67376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient java.io.Closeable f67377c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.io.Serializable {
        private static final long serialVersionUID = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public transient java.lang.Object f67378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f67379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f67380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f67381d;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f67380c = r0
                return
        }

        public a(java.lang.Object r2, java.lang.String r3) {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f67380c = r0
                r1.f67378a = r2
                if (r3 == 0) goto Ld
                r1.f67379b = r3
                return
            Ld:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r2 = "Cannot pass null fieldName"
                r1.<init>(r2)
                throw r1
        }

        public final java.lang.String getDescription() {
                r4 = this;
                java.lang.String r0 = r4.f67381d
                if (r0 != 0) goto L6a
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Object r1 = r4.f67378a
                if (r1 != 0) goto L13
                java.lang.String r1 = "UNKNOWN"
                r0.append(r1)
                goto L3d
            L13:
                boolean r2 = r1 instanceof java.lang.Class
                if (r2 == 0) goto L1a
                java.lang.Class r1 = (java.lang.Class) r1
                goto L1e
            L1a:
                java.lang.Class r1 = r1.getClass()
            L1e:
                r2 = 0
            L1f:
                boolean r3 = r1.isArray()
                if (r3 == 0) goto L2c
                java.lang.Class r1 = r1.getComponentType()
                int r2 = r2 + 1
                goto L1f
            L2c:
                java.lang.String r1 = r1.getName()
                r0.append(r1)
            L33:
                int r2 = r2 + (-1)
                if (r2 < 0) goto L3d
                java.lang.String r1 = "[]"
                r0.append(r1)
                goto L33
            L3d:
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r4.f67379b
                if (r1 == 0) goto L52
                r2 = 34
                r0.append(r2)
                r0.append(r1)
                r0.append(r2)
                goto L5f
            L52:
                int r1 = r4.f67380c
                if (r1 < 0) goto L5a
                r0.append(r1)
                goto L5f
            L5a:
                r1 = 63
                r0.append(r1)
            L5f:
                r1 = 93
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r4.f67381d = r0
            L6a:
                java.lang.String r4 = r4.f67381d
                return r4
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.getDescription()
                return r0
        }

        public java.lang.Object writeReplace() {
                r0 = this;
                r0.getDescription()
                return r0
        }
    }

    public i(com.fasterxml.jackson.core.f r1, java.lang.String r2) {
            r0 = this;
            r0.<init>(r2)
            r0.f67377c = r1
            return
    }

    public i(java.io.Closeable r1, java.lang.String r2, java.lang.Throwable r3) {
            r0 = this;
            r0.<init>(r2, r3)
            r0.f67377c = r1
            boolean r2 = r1 instanceof com.fasterxml.jackson.core.h
            if (r2 == 0) goto L12
            com.fasterxml.jackson.core.h r1 = (com.fasterxml.jackson.core.h) r1
            r1.getClass()
            com.fasterxml.jackson.core.g r1 = com.fasterxml.jackson.core.g.f52473a
            r0.f52474a = r1
        L12:
            return
    }

    public static p303od.i e(java.lang.Throwable r3, od.i.a r4) {
            boolean r0 = r3 instanceof p303od.i
            if (r0 == 0) goto L7
            od.i r3 = (p303od.i) r3
            goto L45
        L7:
            java.lang.String r0 = Bd.g.f(r3)
            if (r0 == 0) goto L13
            int r1 = r0.length()
            if (r1 != 0) goto L2e
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "(was "
            r0.<init>(r1)
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L2e:
            boolean r1 = r3 instanceof com.fasterxml.jackson.core.i
            if (r1 == 0) goto L3e
            r1 = r3
            com.fasterxml.jackson.core.i r1 = (com.fasterxml.jackson.core.i) r1
            java.lang.Object r1 = r1.b()
            if (r1 == 0) goto L3e
            java.io.Closeable r1 = (java.io.Closeable) r1
            goto L3f
        L3e:
            r1 = 0
        L3f:
            od.i r2 = new od.i
            r2.<init>(r1, r0, r3)
            r3 = r2
        L45:
            r3.d(r4)
            return r3
    }

    @Override // com.fasterxml.jackson.core.i
    @p164hd.m
    public final java.lang.Object b() {
            r0 = this;
            java.io.Closeable r0 = r0.f67377c
            return r0
    }

    public final java.lang.String c() {
            r2 = this;
            java.lang.String r0 = super.getMessage()
            java.util.LinkedList<od.i$a> r1 = r2.f67376b
            if (r1 != 0) goto L9
            return r0
        L9:
            if (r0 != 0) goto L11
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            goto L17
        L11:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = r1
        L17:
            java.lang.String r1 = " (through reference chain: "
            r0.append(r1)
            java.util.LinkedList<od.i$a> r2 = r2.f67376b
            if (r2 != 0) goto L21
            goto L44
        L21:
            java.util.Iterator r2 = r2.iterator()
        L25:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r2.next()
            od.i$a r1 = (od.i.a) r1
            java.lang.String r1 = r1.getDescription()
            r0.append(r1)
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L25
            java.lang.String r1 = "->"
            r0.append(r1)
            goto L25
        L44:
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final void d(od.i.a r3) {
            r2 = this;
            java.util.LinkedList<od.i$a> r0 = r2.f67376b
            if (r0 != 0) goto Lb
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r2.f67376b = r0
        Lb:
            java.util.LinkedList<od.i$a> r0 = r2.f67376b
            int r0 = r0.size()
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= r1) goto L1a
            java.util.LinkedList<od.i$a> r2 = r2.f67376b
            r2.addFirst(r3)
        L1a:
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.String getLocalizedMessage() {
            r0 = this;
            java.lang.String r0 = r0.c()
            return r0
    }

    @Override // com.fasterxml.jackson.core.i, java.lang.Throwable
    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.c()
            return r0
    }

    @Override // com.fasterxml.jackson.core.i, java.lang.Throwable
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            java.lang.String r2 = r2.c()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
