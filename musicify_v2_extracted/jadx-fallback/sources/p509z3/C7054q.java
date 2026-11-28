package p509z3;

/* JADX INFO: renamed from: z3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7054q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.util.SparseBooleanArray f86832a;

    /* JADX INFO: renamed from: z3.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.util.SparseBooleanArray f86833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f86834b;

        public a() {
                r1 = this;
                r1.<init>()
                android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
                r0.<init>()
                r1.f86833a = r0
                return
        }

        public final void a(int r3) {
                r2 = this;
                boolean r0 = r2.f86834b
                r1 = 1
                r0 = r0 ^ r1
                F3.m.y(r0)
                android.util.SparseBooleanArray r2 = r2.f86833a
                r2.append(r3, r1)
                return
        }

        public final void b(p509z3.C7054q r3) {
                r2 = this;
                r0 = 0
            L1:
                android.util.SparseBooleanArray r1 = r3.f86832a
                int r1 = r1.size()
                if (r0 >= r1) goto L13
                int r1 = r3.b(r0)
                r2.a(r1)
                int r0 = r0 + 1
                goto L1
            L13:
                return
        }

        public final void c(int... r4) {
                r3 = this;
                int r0 = r4.length
                r1 = 0
            L2:
                if (r1 >= r0) goto Lc
                r2 = r4[r1]
                r3.a(r2)
                int r1 = r1 + 1
                goto L2
            Lc:
                return
        }

        public final p509z3.C7054q d() {
                r2 = this;
                boolean r0 = r2.f86834b
                r1 = 1
                r0 = r0 ^ r1
                F3.m.y(r0)
                r2.f86834b = r1
                z3.q r0 = new z3.q
                android.util.SparseBooleanArray r2 = r2.f86833a
                r0.<init>(r2)
                return r0
        }
    }

    public C7054q(android.util.SparseBooleanArray r1) {
            r0 = this;
            r0.<init>()
            r0.f86832a = r1
            return
    }

    public final boolean a(int... r6) {
            r5 = this;
            int r0 = r6.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L14
            r3 = r6[r2]
            android.util.SparseBooleanArray r4 = r5.f86832a
            boolean r3 = r4.get(r3)
            if (r3 == 0) goto L11
            r5 = 1
            return r5
        L11:
            int r2 = r2 + 1
            goto L3
        L14:
            return r1
    }

    public final int b(int r2) {
            r1 = this;
            android.util.SparseBooleanArray r1 = r1.f86832a
            int r0 = r1.size()
            F3.m.s(r2, r0)
            int r1 = r1.keyAt(r2)
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof p509z3.C7054q
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            z3.q r2 = (p509z3.C7054q) r2
            android.util.SparseBooleanArray r1 = r1.f86832a
            android.util.SparseBooleanArray r2 = r2.f86832a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            android.util.SparseBooleanArray r0 = r0.f86832a
            int r0 = r0.hashCode()
            return r0
    }
}
