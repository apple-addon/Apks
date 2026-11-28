package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends M5.E {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends M5.E.a<M5.B.a, M5.B> {
        public a(java.lang.Class<? extends androidx.work.c> r10, long r11, java.util.concurrent.TimeUnit r13) {
                r9 = this;
                java.lang.String r0 = "repeatIntervalTimeUnit"
                kotlin.jvm.internal.l.g(r13, r0)
                r9.<init>(r10)
                U5.z r9 = r9.f12244b
                long r10 = r13.toMillis(r11)
                r9.getClass()
                r12 = 900000(0xdbba0, double:4.44659E-318)
                int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r0 >= 0) goto L1f
                M5.r r1 = M5.r.a()
                r1.getClass()
            L1f:
                if (r0 >= 0) goto L23
                r1 = r12
                goto L24
            L23:
                r1 = r10
            L24:
                if (r0 >= 0) goto L28
                r3 = r12
                goto L29
            L28:
                r3 = r10
            L29:
                int r10 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
                if (r10 >= 0) goto L34
                M5.r r11 = M5.r.a()
                r11.getClass()
            L34:
                if (r10 >= 0) goto L37
                goto L38
            L37:
                r12 = r1
            L38:
                r9.f22176h = r12
                r10 = 300000(0x493e0, double:1.482197E-318)
                int r10 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
                if (r10 >= 0) goto L48
                M5.r r10 = M5.r.a()
                r10.getClass()
            L48:
                long r10 = r9.f22176h
                int r10 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
                if (r10 <= 0) goto L55
                M5.r r10 = M5.r.a()
                r10.getClass()
            L55:
                r5 = 300000(0x493e0, double:1.482197E-318)
                long r7 = r9.f22176h
                long r10 = p425ui.j.j(r3, r5, r7)
                r9.f22177i = r10
                return
        }

        @Override // M5.E.a
        public final M5.E b() {
                r3 = this;
                U5.z r0 = r3.f12244b
                boolean r1 = r0.f22184q
                if (r1 != 0) goto L10
                M5.B r1 = new M5.B
                java.util.UUID r2 = r3.f12243a
                java.util.Set<java.lang.String> r3 = r3.f12245c
                r1.<init>(r2, r0, r3)
                return r1
            L10:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "PeriodicWorkRequests cannot be expedited"
                r3.<init>(r0)
                throw r3
        }

        @Override // M5.E.a
        public final M5.E.a c() {
                r0 = this;
                return r0
        }
    }
}
