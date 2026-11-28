package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends U3.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final V3.d f21893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f21894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f21895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f21896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f21897k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f21898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f21899n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Uf.E<U3.a.C0230a> f21900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C3.Q f21901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f21902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21903r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f21904s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f21905t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public S3.d f21906u;

    /* JADX INFO: renamed from: U3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0230a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21908b;

        public C0230a(long r1, long r3) {
                r0 = this;
                r0.<init>()
                r0.f21907a = r1
                r0.f21908b = r3
                return
        }

        public final boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof U3.a.C0230a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                U3.a$a r8 = (U3.a.C0230a) r8
                long r3 = r8.f21907a
                long r5 = r7.f21907a
                int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r1 != 0) goto L1d
                long r3 = r7.f21908b
                long r7 = r8.f21908b
                int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                if (r7 != 0) goto L1d
                return r0
            L1d:
                return r2
        }

        public final int hashCode() {
                r3 = this;
                long r0 = r3.f21907a
                int r0 = (int) r0
                int r0 = r0 * 31
                long r1 = r3.f21908b
                int r3 = (int) r1
                int r0 = r0 + r3
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
    }

    public a(p509z3.N r2, int[] r3, V3.d r4, long r5, long r7, long r9, Uf.E r11) {
            r1 = this;
            C3.Q r0 = C3.InterfaceC0992j.f1768a
            r1.<init>(r2, r3)
            int r2 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r2 >= 0) goto Lf
            java.lang.String r2 = "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs"
            C3.C1005x.g(r2)
            r9 = r5
        Lf:
            r1.f21893g = r4
            r2 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r2
            r1.f21894h = r5
            long r7 = r7 * r2
            r1.f21895i = r7
            long r9 = r9 * r2
            r1.f21896j = r9
            r2 = 1279(0x4ff, float:1.792E-42)
            r1.f21897k = r2
            r2 = 719(0x2cf, float:1.008E-42)
            r1.l = r2
            r2 = 1060320051(0x3f333333, float:0.7)
            r1.f21898m = r2
            r2 = 1061158912(0x3f400000, float:0.75)
            r1.f21899n = r2
            Uf.E r2 = Uf.E.y(r11)
            r1.f21900o = r2
            r1.f21901p = r0
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.f21902q = r2
            r2 = 0
            r1.f21904s = r2
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.f21905t = r2
            return
    }

    public static void g(java.util.ArrayList r7, long[] r8) {
            r0 = 0
            r2 = 0
            r3 = r2
        L4:
            int r4 = r8.length
            if (r3 >= r4) goto Ld
            r4 = r8[r3]
            long r0 = r0 + r4
            int r3 = r3 + 1
            goto L4
        Ld:
            int r3 = r7.size()
            if (r2 >= r3) goto L29
            java.lang.Object r3 = r7.get(r2)
            Uf.E$a r3 = (Uf.E.a) r3
            if (r3 != 0) goto L1c
            goto L26
        L1c:
            U3.a$a r4 = new U3.a$a
            r5 = r8[r2]
            r4.<init>(r0, r5)
            r3.c(r4)
        L26:
            int r2 = r2 + 1
            goto Ld
        L29:
            return
    }

    public static long i(java.util.List r7) {
            boolean r0 = r7.isEmpty()
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto Lc
            goto L20
        Lc:
            java.lang.Object r7 = Re.M.d(r7)
            S3.d r7 = (S3.d) r7
            long r3 = r7.f19110g
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L20
            long r5 = r7.f19111h
            int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r7 == 0) goto L20
            long r5 = r5 - r3
            return r5
        L20:
            return r1
    }

    @Override // U3.q
    public final void b(long r18, long r20, long r22, java.util.List<? extends S3.d> r24, S3.e[] r25) {
            r17 = this;
            r0 = r17
            r1 = r20
            r3 = r22
            r5 = r25
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "updateSelectedTrack() "
            r6.<init>(r7)
            z3.N r7 = r0.f21909a
            java.lang.String r7 = r7.f86551b
            r6.append(r7)
            java.lang.String r7 = " reason: "
            r6.append(r7)
            int r7 = r0.f21904s
            r6.append(r7)
            java.lang.String r7 = " playbackPositionUs: "
            r6.append(r7)
            r7 = r18
            r6.append(r7)
            java.lang.String r7 = " bufferedDurationUs: "
            java.lang.String r8 = " availableDurationUs: "
            J3.B.c(r6, r7, r1, r8)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            C3.C1005x.b(r6)
            C3.Q r6 = r0.f21901p
            r6.getClass()
            long r6 = android.os.SystemClock.elapsedRealtime()
            int r8 = r0.f21903r
            int r9 = r5.length
            r10 = 0
            if (r8 >= r9) goto L60
            r8 = r5[r8]
            boolean r8 = r8.next()
            if (r8 == 0) goto L60
            int r8 = r0.f21903r
            r5 = r5[r8]
            long r8 = r5.getChunkEndTimeUs()
            long r11 = r5.getChunkStartTimeUs()
        L5e:
            long r8 = r8 - r11
            goto L7c
        L60:
            int r8 = r5.length
            r9 = r10
        L62:
            if (r9 >= r8) goto L78
            r11 = r5[r9]
            boolean r12 = r11.next()
            if (r12 == 0) goto L75
            long r8 = r11.getChunkEndTimeUs()
            long r11 = r11.getChunkStartTimeUs()
            goto L5e
        L75:
            int r9 = r9 + 1
            goto L62
        L78:
            long r8 = i(r24)
        L7c:
            int r5 = r0.f21904s
            z3.r[] r11 = r0.f21912d
            java.lang.String r12 = " "
            if (r5 != 0) goto Lab
            r1 = 1
            r0.f21904s = r1
            int r1 = r0.h(r6, r8)
            r0.f21903r = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "updateSelectedTrack() selectedIndex: "
            r1.<init>(r2)
            int r2 = r0.f21903r
            r1.append(r2)
            r1.append(r12)
            int r0 = r0.f21903r
            r0 = r11[r0]
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            C3.C1005x.b(r0)
            return
        Lab:
            int r13 = r0.f21903r
            boolean r14 = r24.isEmpty()
            if (r14 == 0) goto Lb6
        Lb3:
            r10 = -1
        Lb4:
            r14 = -1
            goto Lca
        Lb6:
            java.lang.Object r14 = Re.M.d(r24)
            S3.d r14 = (S3.d) r14
            z3.r r14 = r14.f19107d
        Lbe:
            int r15 = r0.f21910b
            if (r10 >= r15) goto Lb3
            r15 = r11[r10]
            if (r15 != r14) goto Lc7
            goto Lb4
        Lc7:
            int r10 = r10 + 1
            goto Lbe
        Lca:
            if (r10 == r14) goto Ld5
            java.lang.Object r5 = Re.M.d(r24)
            S3.d r5 = (S3.d) r5
            int r5 = r5.f19108e
            r13 = r10
        Ld5:
            int r10 = r0.h(r6, r8)
            if (r10 == r13) goto L115
            boolean r6 = r0.a(r13, r6)
            if (r6 != 0) goto L115
            r6 = r11[r13]
            r7 = r11[r10]
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r16 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            r18 = r14
            long r14 = r0.f21894h
            if (r16 != 0) goto Lf3
            goto L101
        Lf3:
            int r16 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r16 == 0) goto Lf8
            long r3 = r3 - r8
        Lf8:
            float r3 = (float) r3
            float r4 = r0.f21899n
            float r3 = r3 * r4
            long r3 = (long) r3
            long r14 = java.lang.Math.min(r3, r14)
        L101:
            int r3 = r7.f86911j
            int r4 = r6.f86911j
            if (r3 <= r4) goto L10c
            int r6 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r6 >= 0) goto L10c
            goto L114
        L10c:
            if (r3 >= r4) goto L115
            long r3 = r0.f21895i
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L115
        L114:
            r10 = r13
        L115:
            r1 = 3
            if (r10 != r13) goto L119
            goto L11a
        L119:
            r5 = r1
        L11a:
            r0.f21904s = r5
            r0.f21903r = r10
            if (r5 != r1) goto L134
            if (r10 == r13) goto L134
            java.lang.String r0 = "updateSelectedTrack() SELECTION_REASON_ADAPTIVE newSelectedIndex: "
            java.lang.StringBuilder r0 = J3.C1334e.c(r10, r0, r12)
            r1 = r11[r10]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
        L134:
            return
    }

    @Override // U3.c, U3.q
    public final void disable() {
            r1 = this;
            java.lang.String r0 = "disable()"
            C3.C1005x.b(r0)
            r0 = 0
            r1.f21906u = r0
            return
    }

    @Override // U3.c, U3.q
    public final void enable() {
            r2 = this;
            java.lang.String r0 = "enable()"
            C3.C1005x.b(r0)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f21905t = r0
            r0 = 0
            r2.f21906u = r0
            return
    }

    @Override // U3.c, U3.q
    public final int evaluateQueueSize(long r11, java.util.List<? extends S3.d> r13) {
            r10 = this;
            C3.Q r0 = r10.f21901p
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r10.f21905t
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L36
            long r2 = r0 - r2
            r4 = 1000(0x3e8, double:4.94E-321)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L36
            boolean r2 = r13.isEmpty()
            if (r2 != 0) goto L31
            java.lang.Object r2 = Re.M.d(r13)
            S3.d r2 = (S3.d) r2
            S3.d r3 = r10.f21906u
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L31
            goto L36
        L31:
            int r10 = r13.size()
            return r10
        L36:
            r10.f21905t = r0
            boolean r2 = r13.isEmpty()
            if (r2 == 0) goto L40
            r2 = 0
            goto L46
        L40:
            java.lang.Object r2 = Re.M.d(r13)
            S3.d r2 = (S3.d) r2
        L46:
            r10.f21906u = r2
            boolean r2 = r13.isEmpty()
            r3 = 0
            if (r2 == 0) goto L50
            return r3
        L50:
            int r2 = r13.size()
            int r4 = r2 + (-1)
            java.lang.Object r4 = r13.get(r4)
            S3.d r4 = (S3.d) r4
            long r4 = r4.f19110g
            long r4 = r4 - r11
            float r6 = r10.f21902q
            long r4 = C3.d0.B(r4, r6)
            long r6 = r10.f21896j
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L6c
            goto Lae
        L6c:
            long r4 = i(r13)
            int r0 = r10.h(r0, r4)
            z3.r[] r1 = r10.f21912d
            r0 = r1[r0]
        L78:
            if (r3 >= r2) goto Lae
            java.lang.Object r1 = r13.get(r3)
            S3.d r1 = (S3.d) r1
            z3.r r4 = r1.f19107d
            long r8 = r1.f19110g
            long r8 = r8 - r11
            float r1 = r10.f21902q
            long r8 = C3.d0.B(r8, r1)
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 < 0) goto Lab
            int r1 = r4.f86911j
            int r5 = r0.f86911j
            if (r1 >= r5) goto Lab
            r1 = -1
            int r5 = r4.w
            if (r5 == r1) goto Lab
            int r8 = r10.l
            if (r5 > r8) goto Lab
            int r4 = r4.f86922v
            if (r4 == r1) goto Lab
            int r1 = r10.f21897k
            if (r4 > r1) goto Lab
            int r1 = r0.w
            if (r5 >= r1) goto Lab
            return r3
        Lab:
            int r3 = r3 + 1
            goto L78
        Lae:
            return r2
    }

    @Override // U3.q
    public final int getSelectedIndex() {
            r0 = this;
            int r0 = r0.f21903r
            return r0
    }

    @Override // U3.q
    public final java.lang.Object getSelectionData() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U3.q
    public final int getSelectionReason() {
            r0 = this;
            int r0 = r0.f21904s
            return r0
    }

    public final int h(long r10, long r12) {
            r9 = this;
            V3.d r12 = r9.f21893g
            long r12 = r12.getBitrateEstimate()
            float r12 = (float) r12
            float r13 = r9.f21898m
            float r12 = r12 * r13
            long r12 = (long) r12
            float r12 = (float) r12
            float r13 = r9.f21902q
            float r12 = r12 / r13
            long r12 = (long) r12
            Uf.E<U3.a$a> r0 = r9.f21900o
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L19
            goto L51
        L19:
            r1 = 1
            r2 = r1
        L1b:
            int r3 = r0.size()
            int r3 = r3 - r1
            if (r2 >= r3) goto L31
            java.lang.Object r3 = r0.get(r2)
            U3.a$a r3 = (U3.a.C0230a) r3
            long r3 = r3.f21907a
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 >= 0) goto L31
            int r2 = r2 + 1
            goto L1b
        L31:
            int r1 = r2 + (-1)
            java.lang.Object r1 = r0.get(r1)
            U3.a$a r1 = (U3.a.C0230a) r1
            java.lang.Object r0 = r0.get(r2)
            U3.a$a r0 = (U3.a.C0230a) r0
            long r2 = r1.f21907a
            long r12 = r12 - r2
            float r12 = (float) r12
            long r4 = r0.f21907a
            long r4 = r4 - r2
            float r13 = (float) r4
            float r12 = r12 / r13
            long r2 = r0.f21908b
            long r0 = r1.f21908b
            long r2 = r2 - r0
            float r13 = (float) r2
            float r12 = r12 * r13
            long r12 = (long) r12
            long r12 = r12 + r0
        L51:
            int r0 = r9.f21903r
            z3.r[] r1 = r9.f21912d
            r0 = r1[r0]
            java.lang.String r0 = r0.f86899U
            r2 = -9223372036854775808
            int r4 = r9.f21910b
            r5 = 0
            if (r0 == 0) goto L88
            boolean r6 = r0.isEmpty()
            if (r6 != 0) goto L88
            r6 = r5
        L67:
            if (r6 >= r4) goto L88
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L73
            boolean r7 = r9.a(r6, r10)
            if (r7 != 0) goto L85
        L73:
            r7 = r1[r6]
            java.lang.String r8 = r7.f86899U
            boolean r8 = r0.equalsIgnoreCase(r8)
            if (r8 == 0) goto L85
            int r7 = r7.f86911j
            long r7 = (long) r7
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r7 > 0) goto L85
            return r6
        L85:
            int r6 = r6 + 1
            goto L67
        L88:
            r0 = r5
        L89:
            if (r5 >= r4) goto La3
            int r6 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r6 == 0) goto L95
            boolean r6 = r9.a(r5, r10)
            if (r6 != 0) goto La0
        L95:
            r0 = r1[r5]
            int r0 = r0.f86911j
            long r6 = (long) r0
            int r0 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r0 > 0) goto L9f
            return r5
        L9f:
            r0 = r5
        La0:
            int r5 = r5 + 1
            goto L89
        La3:
            return r0
    }

    @Override // U3.c, U3.q
    public final void onPlaybackSpeed(float r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onPlaybackSpeed() playbackSpeed: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            r2.f21902q = r3
            return
    }
}
