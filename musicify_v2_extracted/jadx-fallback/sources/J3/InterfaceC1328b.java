package J3;

/* JADX INFO: renamed from: J3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1328b {

    /* JADX INFO: renamed from: J3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f7949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.M f7950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final R3.InterfaceC1871v.b f7952d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f7953e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p509z3.M f7954f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f7955g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final R3.InterfaceC1871v.b f7956h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f7957i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f7958j;

        public a(long r1, p509z3.M r3, int r4, R3.InterfaceC1871v.b r5, long r6, p509z3.M r8, int r9, R3.InterfaceC1871v.b r10, long r11, long r13) {
                r0 = this;
                r0.<init>()
                r0.f7949a = r1
                r0.f7950b = r3
                r0.f7951c = r4
                r0.f7952d = r5
                r0.f7953e = r6
                r0.f7954f = r8
                r0.f7955g = r9
                r0.f7956h = r10
                r0.f7957i = r11
                r0.f7958j = r13
                return
        }

        public final boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r6 != r7) goto L4
                return r0
            L4:
                r1 = 0
                if (r7 == 0) goto L67
                java.lang.Class r2 = r7.getClass()
                java.lang.Class<J3.b$a> r3 = J3.InterfaceC1328b.a.class
                if (r3 == r2) goto L10
                goto L67
            L10:
                J3.b$a r7 = (J3.InterfaceC1328b.a) r7
                long r2 = r6.f7949a
                long r4 = r7.f7949a
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L67
                int r2 = r6.f7951c
                int r3 = r7.f7951c
                if (r2 != r3) goto L67
                long r2 = r6.f7953e
                long r4 = r7.f7953e
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L67
                int r2 = r6.f7955g
                int r3 = r7.f7955g
                if (r2 != r3) goto L67
                long r2 = r6.f7957i
                long r4 = r7.f7957i
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L67
                long r2 = r6.f7958j
                long r4 = r7.f7958j
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L67
                z3.M r2 = r6.f7950b
                z3.M r3 = r7.f7950b
                boolean r2 = java.util.Objects.equals(r2, r3)
                if (r2 == 0) goto L67
                R3.v$b r2 = r6.f7952d
                R3.v$b r3 = r7.f7952d
                boolean r2 = java.util.Objects.equals(r2, r3)
                if (r2 == 0) goto L67
                z3.M r2 = r6.f7954f
                z3.M r3 = r7.f7954f
                boolean r2 = java.util.Objects.equals(r2, r3)
                if (r2 == 0) goto L67
                R3.v$b r6 = r6.f7956h
                R3.v$b r7 = r7.f7956h
                boolean r6 = java.util.Objects.equals(r6, r7)
                if (r6 == 0) goto L67
                return r0
            L67:
                return r1
        }

        public final int hashCode() {
                r12 = this;
                long r0 = r12.f7949a
                java.lang.Long r2 = java.lang.Long.valueOf(r0)
                int r0 = r12.f7951c
                java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                long r0 = r12.f7953e
                java.lang.Long r6 = java.lang.Long.valueOf(r0)
                int r0 = r12.f7955g
                java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
                long r0 = r12.f7957i
                java.lang.Long r10 = java.lang.Long.valueOf(r0)
                long r0 = r12.f7958j
                java.lang.Long r11 = java.lang.Long.valueOf(r0)
                z3.M r3 = r12.f7950b
                R3.v$b r5 = r12.f7952d
                z3.M r7 = r12.f7954f
                R3.v$b r9 = r12.f7956h
                java.lang.Object[] r12 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
                int r12 = java.util.Objects.hash(r12)
                return r12
        }
    }

    /* JADX INFO: renamed from: J3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0071b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.C7054q f7959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.util.SparseArray<J3.InterfaceC1328b.a> f7960b;

        public C0071b(p509z3.C7054q r6, android.util.SparseArray<J3.InterfaceC1328b.a> r7) {
                r5 = this;
                r5.<init>()
                r5.f7959a = r6
                android.util.SparseArray r0 = new android.util.SparseArray
                android.util.SparseBooleanArray r1 = r6.f86832a
                int r2 = r1.size()
                r0.<init>(r2)
                r2 = 0
            L11:
                int r3 = r1.size()
                if (r2 >= r3) goto L2a
                int r3 = r6.b(r2)
                java.lang.Object r4 = r7.get(r3)
                J3.b$a r4 = (J3.InterfaceC1328b.a) r4
                r4.getClass()
                r0.append(r3, r4)
                int r2 = r2 + 1
                goto L11
            L2a:
                r5.f7960b = r0
                return
        }

        public final boolean a(int r1) {
                r0 = this;
                z3.q r0 = r0.f7959a
                android.util.SparseBooleanArray r0 = r0.f86832a
                boolean r0 = r0.get(r1)
                return r0
        }
    }

    default void a(I3.C1284e r1) {
            r0 = this;
            return
    }

    default void b(J3.InterfaceC1328b.a r1, R3.C1869t r2) {
            r0 = this;
            return
    }

    default void c(J3.InterfaceC1328b.a r1, int r2, long r3) {
            r0 = this;
            return
    }

    default void d(R3.C1869t r1) {
            r0 = this;
            return
    }

    default void e(androidx.media3.exoplayer.c r1, J3.InterfaceC1328b.C0071b r2) {
            r0 = this;
            return
    }

    default void onPlayerError(p509z3.D r1) {
            r0 = this;
            return
    }

    default void onPositionDiscontinuity(int r1) {
            r0 = this;
            return
    }

    default void onVideoSizeChanged(p509z3.W r1) {
            r0 = this;
            return
    }
}
