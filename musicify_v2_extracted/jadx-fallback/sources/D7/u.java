package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface u {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements D7.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D7.o f2746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Float f2747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2749d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f2750e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f2751f;

        public a(D7.o r2, java.lang.Float r3, boolean r4, boolean r5, boolean r6, boolean r7) {
                r1 = this;
                java.lang.String r0 = "libraryMembership"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f2746a = r2
                r1.f2747b = r3
                r1.f2748c = r4
                r1.f2749d = r5
                r1.f2750e = r6
                r1.f2751f = r7
                return
        }

        public static D7.u.a a(D7.u.a r7, D7.o r8, java.lang.Float r9, boolean r10, boolean r11, boolean r12, boolean r13, int r14) {
                r0 = r14 & 1
                if (r0 == 0) goto L6
                D7.o r8 = r7.f2746a
            L6:
                r1 = r8
                r8 = r14 & 2
                if (r8 == 0) goto Ld
                java.lang.Float r9 = r7.f2747b
            Ld:
                r2 = r9
                r8 = r14 & 4
                if (r8 == 0) goto L14
                boolean r10 = r7.f2748c
            L14:
                r3 = r10
                r8 = r14 & 8
                if (r8 == 0) goto L1b
                boolean r11 = r7.f2749d
            L1b:
                r4 = r11
                r8 = r14 & 16
                if (r8 == 0) goto L22
                boolean r12 = r7.f2750e
            L22:
                r5 = r12
                r8 = r14 & 32
                if (r8 == 0) goto L29
                boolean r13 = r7.f2751f
            L29:
                r6 = r13
                r7.getClass()
                java.lang.String r7 = "libraryMembership"
                kotlin.jvm.internal.l.g(r1, r7)
                D7.u$a r0 = new D7.u$a
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof D7.u.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                D7.u$a r5 = (D7.u.a) r5
                D7.o r1 = r5.f2746a
                D7.o r3 = r4.f2746a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.Float r1 = r4.f2747b
                java.lang.Float r3 = r5.f2747b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                boolean r1 = r4.f2748c
                boolean r3 = r5.f2748c
                if (r1 == r3) goto L29
                return r2
            L29:
                boolean r1 = r4.f2749d
                boolean r3 = r5.f2749d
                if (r1 == r3) goto L30
                return r2
            L30:
                boolean r1 = r4.f2750e
                boolean r3 = r5.f2750e
                if (r1 == r3) goto L37
                return r2
            L37:
                boolean r4 = r4.f2751f
                boolean r5 = r5.f2751f
                if (r4 == r5) goto L3e
                return r2
            L3e:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                D7.o r0 = r3.f2746a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.Float r2 = r3.f2747b
                if (r2 != 0) goto Lf
                r2 = 0
                goto L13
            Lf:
                int r2 = r2.hashCode()
            L13:
                int r0 = r0 + r2
                int r0 = r0 * r1
                boolean r2 = r3.f2748c
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.f2749d
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.f2750e
                int r0 = F9.j.b(r0, r1, r2)
                boolean r3 = r3.f2751f
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Resolved(libraryMembership="
                r0.<init>(r1)
                D7.o r1 = r2.f2746a
                r0.append(r1)
                java.lang.String r1 = ", liveProgress="
                r0.append(r1)
                java.lang.Float r1 = r2.f2747b
                r0.append(r1)
                java.lang.String r1 = ", isDownloaderStopped="
                r0.append(r1)
                boolean r1 = r2.f2748c
                r0.append(r1)
                java.lang.String r1 = ", isFavorite="
                r0.append(r1)
                boolean r1 = r2.f2749d
                r0.append(r1)
                java.lang.String r1 = ", isAvailable="
                r0.append(r1)
                boolean r1 = r2.f2750e
                r0.append(r1)
                java.lang.String r1 = ", isOffline="
                r0.append(r1)
                boolean r2 = r2.f2751f
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements D7.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final D7.u.b f2752a = null;

        static {
                D7.u$b r0 = new D7.u$b
                r0.<init>()
                D7.u.b.f2752a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof D7.u.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 1490074931(0x58d0bd33, float:1.8360882E15)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Unresolved"
                return r0
        }
    }
}
