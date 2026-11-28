package androidx.room;

/* JADX INFO: renamed from: androidx.room.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2982p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f33793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f33794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f33795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33796d;

    /* JADX INFO: renamed from: androidx.room.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<androidx.room.C2982p.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ androidx.room.C2982p.a[] $VALUES = null;
        public static final androidx.room.C2982p.a ADD = null;
        public static final androidx.room.C2982p.a NO_OP = null;
        public static final androidx.room.C2982p.a REMOVE = null;

        static {
                androidx.room.p$a r0 = new androidx.room.p$a
                java.lang.String r1 = "NO_OP"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.room.C2982p.a.NO_OP = r0
                androidx.room.p$a r1 = new androidx.room.p$a
                java.lang.String r2 = "ADD"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.room.C2982p.a.ADD = r1
                androidx.room.p$a r2 = new androidx.room.p$a
                java.lang.String r3 = "REMOVE"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.room.C2982p.a.REMOVE = r2
                androidx.room.p$a[] r0 = new androidx.room.C2982p.a[]{r0, r1, r2}
                androidx.room.C2982p.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                androidx.room.C2982p.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.room.C2982p.a valueOf(java.lang.String r1) {
                java.lang.Class<androidx.room.p$a> r0 = androidx.room.C2982p.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.room.p$a r1 = (androidx.room.C2982p.a) r1
                return r1
        }

        public static androidx.room.C2982p.a[] values() {
                androidx.room.p$a[] r0 = androidx.room.C2982p.a.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.room.p$a[] r0 = (androidx.room.C2982p.a[]) r0
                return r0
        }
    }

    public C2982p(int r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            r1.f33793a = r0
            long[] r0 = new long[r2]
            r1.f33794b = r0
            boolean[] r2 = new boolean[r2]
            r1.f33795c = r2
            return
    }

    public final boolean a(int[] r11) {
            r10 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r10.f33793a
            r0.lock()
            int r1 = r11.length     // Catch: java.lang.Throwable -> L1f
            r2 = 0
            r3 = r2
        L8:
            if (r2 >= r1) goto L24
            r4 = r11[r2]     // Catch: java.lang.Throwable -> L1f
            long[] r5 = r10.f33794b     // Catch: java.lang.Throwable -> L1f
            r6 = r5[r4]     // Catch: java.lang.Throwable -> L1f
            r8 = 1
            long r8 = r8 + r6
            r5[r4] = r8     // Catch: java.lang.Throwable -> L1f
            r4 = 0
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 != 0) goto L21
            r3 = 1
            r10.f33796d = r3     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r10 = move-exception
            goto L28
        L21:
            int r2 = r2 + 1
            goto L8
        L24:
            r0.unlock()
            return r3
        L28:
            r0.unlock()
            throw r10
    }

    public final boolean b(int[] r13) {
            r12 = this;
            java.lang.String r0 = "tableIds"
            kotlin.jvm.internal.l.g(r13, r0)
            java.util.concurrent.locks.ReentrantLock r0 = r12.f33793a
            r0.lock()
            int r1 = r13.length     // Catch: java.lang.Throwable -> L23
            r2 = 0
            r3 = r2
        Ld:
            if (r2 >= r1) goto L28
            r4 = r13[r2]     // Catch: java.lang.Throwable -> L23
            long[] r5 = r12.f33794b     // Catch: java.lang.Throwable -> L23
            r6 = r5[r4]     // Catch: java.lang.Throwable -> L23
            r8 = 1
            long r10 = r6 - r8
            r5[r4] = r10     // Catch: java.lang.Throwable -> L23
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 != 0) goto L25
            r3 = 1
            r12.f33796d = r3     // Catch: java.lang.Throwable -> L23
            goto L25
        L23:
            r12 = move-exception
            goto L2c
        L25:
            int r2 = r2 + 1
            goto Ld
        L28:
            r0.unlock()
            return r3
        L2c:
            r0.unlock()
            throw r12
    }
}
