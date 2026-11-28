package p375s4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f75209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s4.e.a f75210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s4.e.a f75211c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f75214c;

        public a(float r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f75212a = r2
                r0.f75213b = r3
                r0.f75214c = r1
                return
        }

        public static s4.e.a a(int r3) {
                int r0 = r3 >> 13
                r0 = r0 & 7
                if (r0 != 0) goto L8
                r3 = 0
                return r3
            L8:
                int r1 = r3 >> 10
                r1 = r1 & 7
                r2 = r3 & 511(0x1ff, float:7.16E-43)
                r3 = r3 & 512(0x200, float:7.17E-43)
                if (r3 == 0) goto L14
                r3 = -1
                goto L15
            L14:
                r3 = 1
            L15:
                int r2 = r2 * r3
                float r3 = (float) r2
                r2 = 1092616192(0x41200000, float:10.0)
                float r3 = r3 / r2
                s4.e$a r2 = new s4.e$a
                r2.<init>(r3, r0, r1)
                return r2
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof s4.e.a
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                s4.e$a r4 = (s4.e.a) r4
                int r0 = r4.f75212a
                int r2 = r3.f75212a
                if (r2 != r0) goto L20
                int r0 = r3.f75213b
                int r2 = r4.f75213b
                if (r0 != r2) goto L20
                float r3 = r3.f75214c
                float r4 = r4.f75214c
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 != 0) goto L20
                r3 = 1
                return r3
            L20:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f75212a
                int r0 = r0 * 31
                int r1 = r2.f75213b
                int r0 = r0 + r1
                int r0 = r0 * 31
                float r2 = r2.f75214c
                int r2 = java.lang.Float.hashCode(r2)
                int r2 = r2 + r0
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "GainField{name="
                r0.<init>(r1)
                int r1 = r2.f75212a
                r0.append(r1)
                java.lang.String r1 = ", originator="
                r0.append(r1)
                int r1 = r2.f75213b
                r0.append(r1)
                java.lang.String r1 = ", gain="
                r0.append(r1)
                float r2 = r2.f75214c
                r1 = 125(0x7d, float:1.75E-43)
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    public e(float r1, s4.e.a r2, s4.e.a r3) {
            r0 = this;
            r0.<init>()
            r0.f75209a = r1
            r0.f75210b = r2
            r0.f75211c = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p375s4.e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            s4.e r4 = (p375s4.e) r4
            float r0 = r4.f75209a
            float r2 = r3.f75209a
            int r0 = java.lang.Float.compare(r2, r0)
            if (r0 != 0) goto L28
            s4.e$a r0 = r3.f75210b
            s4.e$a r2 = r4.f75210b
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 == 0) goto L28
            s4.e$a r3 = r3.f75211c
            s4.e$a r4 = r4.f75211c
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 == 0) goto L28
            r3 = 1
            return r3
        L28:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f75209a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            r1 = 0
            s4.e$a r2 = r3.f75210b
            if (r2 == 0) goto L12
            int r2 = r2.hashCode()
            goto L13
        L12:
            r2 = r1
        L13:
            int r0 = r0 + r2
            int r0 = r0 * 31
            s4.e$a r3 = r3.f75211c
            if (r3 == 0) goto L1e
            int r1 = r3.hashCode()
        L1e:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ReplayGain Xing/Info: peak="
            r0.<init>(r1)
            float r1 = r2.f75209a
            r0.append(r1)
            java.lang.String r1 = ", field 1="
            r0.append(r1)
            s4.e$a r1 = r2.f75210b
            r0.append(r1)
            java.lang.String r1 = ", field 2="
            r0.append(r1)
            s4.e$a r2 = r2.f75211c
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
