package K3;

/* JADX INFO: renamed from: K3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1598a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uf.l0 f10312e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final K3.C1598a f10313f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @android.annotation.SuppressLint({"InlinedApi"})
    public static final Uf.l0 f10314g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Uf.G<java.lang.Integer, java.lang.Integer> f10315h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.util.SparseArray<K3.C1598a.C0085a> f10316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uf.E<java.lang.Integer> f10318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uf.E<java.lang.Integer> f10319d;

    /* JADX INFO: renamed from: K3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0085a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final K3.C1598a.C0085a f10320d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uf.L<java.lang.Integer> f10323c;

        static {
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 33
                r2 = 10
                r3 = 2
                if (r0 < r1) goto L2a
                K3.a$a r0 = new K3.a$a
                Uf.L$a r1 = new Uf.L$a
                r4 = 4
                r1.<init>(r4)
                r4 = 1
            L12:
                if (r4 > r2) goto L22
                int r5 = C3.d0.r(r4)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r1.c(r5)
                int r4 = r4 + 1
                goto L12
            L22:
                Uf.L r1 = r1.h()
                r0.<init>(r3, r1)
                goto L2f
            L2a:
                K3.a$a r0 = new K3.a$a
                r0.<init>(r3, r2)
            L2f:
                K3.C1598a.C0085a.f10320d = r0
                return
        }

        public C0085a(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f10321a = r1
                r0.f10322b = r2
                r1 = 0
                r0.f10323c = r1
                return
        }

        public C0085a(int r2, java.util.Set<java.lang.Integer> r3) {
                r1 = this;
                r1.<init>()
                r1.f10321a = r2
                Uf.L r2 = Uf.L.y(r3)
                r1.f10323c = r2
                Uf.z0 r2 = r2.r()
                r3 = 0
            L10:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L29
                java.lang.Object r0 = r2.next()
                java.lang.Integer r0 = (java.lang.Integer) r0
                int r0 = r0.intValue()
                int r0 = java.lang.Integer.bitCount(r0)
                int r3 = java.lang.Math.max(r3, r0)
                goto L10
            L29:
                r1.f10322b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof K3.C1598a.C0085a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                K3.a$a r5 = (K3.C1598a.C0085a) r5
                int r1 = r5.f10321a
                int r3 = r4.f10321a
                if (r3 != r1) goto L23
                int r1 = r4.f10322b
                int r3 = r5.f10322b
                if (r1 != r3) goto L23
                Uf.L<java.lang.Integer> r4 = r4.f10323c
                Uf.L<java.lang.Integer> r5 = r5.f10323c
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L23
                return r0
            L23:
                return r2
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f10321a
                int r0 = r0 * 31
                int r1 = r2.f10322b
                int r0 = r0 + r1
                int r0 = r0 * 31
                Uf.L<java.lang.Integer> r2 = r2.f10323c
                if (r2 != 0) goto Lf
                r2 = 0
                goto L13
            Lf:
                int r2 = r2.hashCode()
            L13:
                int r0 = r0 + r2
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AudioProfile[format="
                r0.<init>(r1)
                int r1 = r2.f10321a
                r0.append(r1)
                java.lang.String r1 = ", maxChannelCount="
                r0.append(r1)
                int r1 = r2.f10322b
                r0.append(r1)
                java.lang.String r1 = ", channelMasks="
                r0.append(r1)
                Uf.L<java.lang.Integer> r2 = r2.f10323c
                r0.append(r2)
                java.lang.String r2 = "]"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            r0 = 12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Uf.l0 r0 = Uf.E.E(r0)
            K3.C1598a.f10312e = r0
            Uf.l0 r1 = Uf.l0.f22820e
            K3.a r2 = new K3.a
            K3.a$a r3 = K3.C1598a.C0085a.f10320d
            Uf.l0 r3 = Uf.E.E(r3)
            r2.<init>(r3, r0, r1)
            K3.C1598a.f10313f = r2
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r3 = 6
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2, r4}
            r2 = 3
            com.apple.android.music.library3.librarypin.q.g(r2, r0)
            Uf.l0 r0 = Uf.E.s(r2, r0)
            K3.C1598a.f10314g = r0
            Uf.G$a r0 = new Uf.G$a
            r2 = 4
            r0.<init>(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r0.d(r1, r2)
            r1 = 17
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r0.d(r1, r2)
            r1 = 7
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r0.d(r1, r2)
            r1 = 30
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 10
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.d(r1, r2)
            r1 = 18
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r0.d(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r2 = 8
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.d(r1, r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.d(r1, r3)
            r1 = 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.d(r1, r2)
            r1 = 1
            Uf.m0 r0 = r0.a(r1)
            K3.C1598a.f10315h = r0
            return
    }

    public C1598a(Uf.l0 r6, Uf.E r7, Uf.E r8) {
            r5 = this;
            r5.<init>()
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r5.f10316a = r0
            r0 = 0
            r1 = r0
        Lc:
            int r2 = r6.f22822d
            if (r1 >= r2) goto L20
            java.lang.Object r2 = r6.get(r1)
            K3.a$a r2 = (K3.C1598a.C0085a) r2
            android.util.SparseArray<K3.a$a> r3 = r5.f10316a
            int r4 = r2.f10321a
            r3.put(r4, r2)
            int r1 = r1 + 1
            goto Lc
        L20:
            r6 = r0
        L21:
            android.util.SparseArray<K3.a$a> r1 = r5.f10316a
            int r1 = r1.size()
            if (r0 >= r1) goto L3a
            android.util.SparseArray<K3.a$a> r1 = r5.f10316a
            java.lang.Object r1 = r1.valueAt(r0)
            K3.a$a r1 = (K3.C1598a.C0085a) r1
            int r1 = r1.f10322b
            int r6 = java.lang.Math.max(r6, r1)
            int r0 = r0 + 1
            goto L21
        L3a:
            r5.f10317b = r6
            Uf.E r6 = Uf.E.y(r7)
            r5.f10318c = r6
            Uf.E r6 = Uf.E.y(r8)
            r5.f10319d = r6
            return
    }

    public static Uf.l0 a(int r4, int[] r5) {
            Uf.E$b r0 = Uf.E.f22670b
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            r1 = 0
            if (r5 != 0) goto Lc
            int[] r5 = new int[r1]
        Lc:
            int r2 = r5.length
            if (r1 >= r2) goto L1c
            r2 = r5[r1]
            K3.a$a r3 = new K3.a$a
            r3.<init>(r2, r4)
            r0.c(r3)
            int r1 = r1 + 1
            goto Lc
        L1c:
            Uf.l0 r4 = r0.g()
            return r4
    }

    @android.annotation.SuppressLint({"InlinedApi"})
    public static K3.C1598a b(android.content.Context r19, android.content.Intent r20, p509z3.C7043f r21, android.media.AudioDeviceInfo r22, Uf.l0 r23) {
            r0 = r20
            r1 = r23
            r2 = 4
            r3 = 2
            r4 = 1
            android.media.AudioManager r5 = A3.j.a(r19)
            r6 = 33
            r7 = 0
            if (r22 == 0) goto L13
            r8 = r22
            goto L2f
        L13:
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 0
            if (r8 < r6) goto L2e
            android.media.AudioAttributes r8 = r21.c()
            java.util.List r8 = A1.C0942f.b(r5, r8)
            boolean r10 = r8.isEmpty()
            if (r10 == 0) goto L27
            goto L2e
        L27:
            java.lang.Object r8 = r8.get(r7)
            android.media.AudioDeviceInfo r8 = (android.media.AudioDeviceInfo) r8
            goto L2f
        L2e:
            r8 = r9
        L2f:
            r9 = 12
            r10 = 10
            if (r8 == 0) goto L1ef
            Uf.l0 r11 = K3.V.f10304a
            int r11 = r8.getType()
            boolean r11 = K3.O.a(r11)
            Uf.l0 r12 = K3.V.f10304a
            if (r11 == 0) goto L49
        L43:
            r17 = r2
            r16 = r7
            goto L1f5
        L49:
            int r11 = r8.getType()
            if (r11 != r4) goto L58
            java.lang.Integer r11 = java.lang.Integer.valueOf(r2)
            Uf.l0 r12 = Uf.E.E(r11)
            goto L43
        L58:
            int r11 = r8.getType()
            if (r11 != r3) goto L64
            java.lang.String r11 = "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo."
            C3.C1005x.g(r11)
            goto L43
        L64:
            int r11 = android.os.Build.VERSION.SDK_INT
            r13 = 31
            if (r11 < r13) goto L90
            int r14 = r8.getType()
            if (r14 != r10) goto L90
            Uf.E r11 = K3.V.a(r8)
            boolean r13 = r11.isEmpty()
            if (r13 != 0) goto L81
        L7a:
            r17 = r2
            r16 = r7
            r12 = r11
            goto L1f5
        L81:
            java.util.List r11 = J3.N.d(r8)
            Uf.E r11 = K3.C1603f.a(r11)
            boolean r13 = r11.isEmpty()
            if (r13 != 0) goto L43
            goto L7a
        L90:
            if (r11 < r13) goto L1cd
            int r14 = r8.getType()
            if (r11 < r13) goto L1cd
            r15 = 29
            if (r14 != r15) goto L1cd
            Uf.E r13 = K3.V.a(r8)
            boolean r14 = r13.isEmpty()
            if (r14 != 0) goto Lad
            r17 = r2
            r16 = r7
            r12 = r13
            goto L1f5
        Lad:
            java.util.List r13 = J3.N.d(r8)
            r14 = 34
            if (r11 < r14) goto L1be
            if (r11 < r14) goto Lb9
            if (r13 != 0) goto Lbf
        Lb9:
            r17 = r2
            r16 = r7
            goto L1b2
        Lbf:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r15 = r13.iterator()
        Lc8:
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L1a1
            java.lang.Object r16 = r15.next()
            android.media.AudioDescriptor r16 = A1.i.b(r16)
            int r10 = A1.j.a(r16)
            if (r10 != r3) goto L19b
            byte[] r10 = A1.k.f(r16)
            r16 = r7
            int r7 = r10.length
            r17 = r2
            r2 = 3
            if (r7 == r2) goto L101
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r7 = "Invalid SADB length: "
            r2.<init>(r7)
            int r7 = r10.length
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            C3.C1005x.g(r2)
        Lfa:
            r7 = r16
            r2 = r17
            r10 = 10
            goto Lc8
        L101:
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r14) goto L190
            int r7 = r10.length
            if (r7 == r2) goto L10a
            goto L190
        L10a:
            r2 = r10[r16]
            r7 = r2 & 1
            if (r7 == 0) goto L112
            r7 = r9
            goto L114
        L112:
            r7 = r16
        L114:
            r18 = r2 & 2
            if (r18 == 0) goto L11a
            r7 = r7 | 32
        L11a:
            r18 = r2 & 4
            if (r18 == 0) goto L120
            r7 = r7 | 16
        L120:
            r18 = r2 & 8
            if (r18 == 0) goto L126
            r7 = r7 | 192(0xc0, float:2.69E-43)
        L126:
            r18 = r2 & 16
            if (r18 == 0) goto L12c
            r7 = r7 | 1024(0x400, float:1.435E-42)
        L12c:
            r18 = r2 & 32
            if (r18 == 0) goto L132
            r7 = r7 | 768(0x300, float:1.076E-42)
        L132:
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L139
            r2 = 201326592(0xc000000, float:9.8607613E-32)
            r7 = r7 | r2
        L139:
            r2 = r10[r4]
            r18 = r2 & 1
            if (r18 == 0) goto L144
            r18 = 81920(0x14000, float:1.14794E-40)
            r7 = r7 | r18
        L144:
            r18 = r2 & 2
            if (r18 == 0) goto L14a
            r7 = r7 | 8192(0x2000, float:1.148E-41)
        L14a:
            r18 = r2 & 4
            if (r18 == 0) goto L153
            r18 = 32768(0x8000, float:4.5918E-41)
            r7 = r7 | r18
        L153:
            r18 = r2 & 8
            if (r18 == 0) goto L159
            r7 = r7 | 6144(0x1800, float:8.61E-42)
        L159:
            r18 = r2 & 16
            if (r18 == 0) goto L161
            r18 = 33554432(0x2000000, float:9.403955E-38)
            r7 = r7 | r18
        L161:
            r18 = r2 & 32
            if (r18 == 0) goto L169
            r18 = 262144(0x40000, float:3.67342E-40)
            r7 = r7 | r18
        L169:
            r18 = r2 & 64
            if (r18 == 0) goto L16f
            r7 = r7 | 6144(0x1800, float:8.61E-42)
        L16f:
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L176
            r2 = 3145728(0x300000, float:4.408104E-39)
            r7 = r7 | r2
        L176:
            r2 = r10[r3]
            r10 = r2 & 1
            if (r10 == 0) goto L17f
            r10 = 655360(0xa0000, float:9.18355E-40)
            r7 = r7 | r10
        L17f:
            r10 = r2 & 2
            if (r10 == 0) goto L186
            r10 = 8388608(0x800000, float:1.1754944E-38)
            r7 = r7 | r10
        L186:
            r2 = r2 & 4
            if (r2 == 0) goto L18e
            r2 = 20971520(0x1400000, float:3.526483E-38)
            r2 = r2 | r7
            goto L192
        L18e:
            r2 = r7
            goto L192
        L190:
            r2 = r16
        L192:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r11.add(r2)
            goto Lfa
        L19b:
            r17 = r2
            r16 = r7
            goto Lfa
        L1a1:
            r17 = r2
            r16 = r7
            K3.d r2 = new K3.d
            r2.<init>()
            r11.sort(r2)
            Uf.E r2 = Uf.E.y(r11)
            goto L1b6
        L1b2:
            Uf.E$b r2 = Uf.E.f22670b
            Uf.l0 r2 = Uf.l0.f22820e
        L1b6:
            boolean r7 = r2.isEmpty()
            if (r7 != 0) goto L1c2
        L1bc:
            r12 = r2
            goto L1f5
        L1be:
            r17 = r2
            r16 = r7
        L1c2:
            Uf.E r2 = K3.C1603f.a(r13)
            boolean r7 = r2.isEmpty()
            if (r7 != 0) goto L1f5
            goto L1bc
        L1cd:
            r17 = r2
            r16 = r7
            if (r11 < r13) goto L1f5
            int r2 = r8.getType()
            r7 = 11
            if (r2 == r7) goto L1e4
            if (r2 != r9) goto L1de
            goto L1e4
        L1de:
            if (r11 < r13) goto L1f5
            r7 = 22
            if (r2 != r7) goto L1f5
        L1e4:
            Uf.E r2 = K3.V.a(r8)
            boolean r7 = r2.isEmpty()
            if (r7 != 0) goto L1f5
            goto L1bc
        L1ef:
            r17 = r2
            r16 = r7
            Uf.l0 r12 = K3.C1598a.f10312e
        L1f5:
            int r2 = android.os.Build.VERSION.SDK_INT
            Uf.G<java.lang.Integer, java.lang.Integer> r7 = K3.C1598a.f10315h
            java.lang.String r10 = "android.hardware.type.automotive"
            if (r2 < r6) goto L2d3
            boolean r2 = C3.d0.L(r19)
            if (r2 != 0) goto L20d
            android.content.pm.PackageManager r2 = r19.getPackageManager()
            boolean r2 = r2.hasSystemFeature(r10)
            if (r2 == 0) goto L2d3
        L20d:
            android.media.AudioAttributes r0 = r21.c()
            java.util.List r0 = A1.g.a(r5, r0)
            K3.a r2 = new K3.a
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.util.HashSet r6 = new java.util.HashSet
            int[] r8 = new int[]{r9}
            java.util.List r8 = Yf.b.h1(r8)
            r6.<init>(r8)
            r5.put(r3, r6)
            r3 = r16
        L232:
            int r6 = r0.size()
            if (r3 >= r6) goto L297
            java.lang.Object r6 = r0.get(r3)
            android.media.AudioProfile r6 = J3.C1337f0.a(r6)
            int r8 = C3.C.a(r6)
            if (r8 != r4) goto L247
            goto L295
        L247:
            int r8 = C3.D.a(r6)
            boolean r9 = C3.d0.I(r8)
            if (r9 != 0) goto L25c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            boolean r9 = r7.containsKey(r9)
            if (r9 != 0) goto L25c
            goto L295
        L25c:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            boolean r9 = r5.containsKey(r9)
            if (r9 == 0) goto L281
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r5.get(r8)
            java.util.Set r8 = (java.util.Set) r8
            r8.getClass()
            java.util.Set r8 = (java.util.Set) r8
            int[] r6 = J3.C1339g0.c(r6)
            java.util.List r6 = Yf.b.h1(r6)
            r8.addAll(r6)
            goto L295
        L281:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.util.HashSet r9 = new java.util.HashSet
            int[] r6 = J3.C1339g0.c(r6)
            java.util.List r6 = Yf.b.h1(r6)
            r9.<init>(r6)
            r5.put(r8, r9)
        L295:
            int r3 = r3 + r4
            goto L232
        L297:
            Uf.E$b r0 = Uf.E.f22670b
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            java.util.Set r3 = r5.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L2a6:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2cb
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            K3.a$a r5 = new K3.a$a
            java.lang.Object r6 = r4.getKey()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            java.lang.Object r4 = r4.getValue()
            java.util.Set r4 = (java.util.Set) r4
            r5.<init>(r6, r4)
            r0.c(r5)
            goto L2a6
        L2cb:
            Uf.l0 r0 = r0.g()
            r2.<init>(r0, r12, r1)
            return r2
        L2d3:
            if (r8 != 0) goto L2da
            android.media.AudioDeviceInfo[] r2 = r5.getDevices(r3)
            goto L2de
        L2da:
            android.media.AudioDeviceInfo[] r2 = new android.media.AudioDeviceInfo[r4]
            r2[r16] = r8
        L2de:
            int r5 = r2.length
            r6 = r16
        L2e1:
            if (r6 >= r5) goto L2fd
            r8 = r2[r6]
            int r8 = r8.getType()
            boolean r8 = K3.O.a(r8)
            if (r8 == 0) goto L2fb
            K3.a r0 = new K3.a
            K3.a$a r2 = K3.C1598a.C0085a.f10320d
            Uf.l0 r2 = Uf.E.E(r2)
            r0.<init>(r2, r12, r1)
            return r0
        L2fb:
            int r6 = r6 + r4
            goto L2e1
        L2fd:
            Uf.L$a r2 = new Uf.L$a
            r5 = r17
            r2.<init>(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r2.c(r5)
            boolean r5 = C3.d0.L(r19)
            if (r5 != 0) goto L3a0
            android.content.pm.PackageManager r5 = r19.getPackageManager()
            boolean r5 = r5.hasSystemFeature(r10)
            if (r5 == 0) goto L31d
            goto L3a0
        L31d:
            android.content.ContentResolver r3 = r19.getContentResolver()
            java.lang.String r5 = "use_external_surround_sound_flag"
            r6 = r16
            int r5 = android.provider.Settings.Global.getInt(r3, r5, r6)
            if (r5 != r4) goto L32d
            r6 = r4
            goto L32e
        L32d:
            r6 = 0
        L32e:
            if (r6 != 0) goto L342
            java.lang.String r5 = android.os.Build.MANUFACTURER
            java.lang.String r7 = "Amazon"
            boolean r7 = r5.equals(r7)
            if (r7 != 0) goto L342
            java.lang.String r7 = "Xiaomi"
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L353
        L342:
            java.lang.String r5 = "external_surround_sound_enabled"
            r7 = 0
            int r3 = android.provider.Settings.Global.getInt(r3, r5, r7)
            if (r3 != r4) goto L353
            Uf.l0 r3 = K3.C1598a.f10314g
            r3.getClass()
            r2.e(r3)
        L353:
            if (r0 == 0) goto L38c
            if (r6 != 0) goto L38c
            java.lang.String r3 = "android.media.extra.AUDIO_PLUG_STATE"
            r6 = 0
            int r3 = r0.getIntExtra(r3, r6)
            if (r3 != r4) goto L38c
            java.lang.String r3 = "android.media.extra.ENCODINGS"
            int[] r3 = r0.getIntArrayExtra(r3)
            if (r3 == 0) goto L372
            java.util.List r3 = Yf.b.h1(r3)
            r3.getClass()
            r2.e(r3)
        L372:
            K3.a r3 = new K3.a
            Uf.L r2 = r2.h()
            int[] r2 = Yf.b.n1(r2)
            java.lang.String r4 = "android.media.extra.MAX_CHANNEL_COUNT"
            r5 = 10
            int r0 = r0.getIntExtra(r4, r5)
            Uf.l0 r0 = a(r0, r2)
            r3.<init>(r0, r12, r1)
            return r3
        L38c:
            r5 = 10
            K3.a r0 = new K3.a
            Uf.L r2 = r2.h()
            int[] r2 = Yf.b.n1(r2)
            Uf.l0 r2 = a(r5, r2)
            r0.<init>(r2, r12, r1)
            return r0
        L3a0:
            Uf.E$b r0 = Uf.E.f22670b
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            Uf.L r4 = r7.h()
            Uf.z0 r4 = r4.r()
        L3af:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L3ee
            java.lang.Object r5 = r4.next()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r6 = r5.intValue()
            int r7 = android.os.Build.VERSION.SDK_INT
            int r8 = C3.d0.q(r6)
            if (r7 >= r8) goto L3c8
            goto L3af
        L3c8:
            android.media.AudioFormat$Builder r7 = new android.media.AudioFormat$Builder
            r7.<init>()
            android.media.AudioFormat$Builder r7 = r7.setChannelMask(r9)
            android.media.AudioFormat$Builder r6 = r7.setEncoding(r6)
            r7 = 48000(0xbb80, float:6.7262E-41)
            android.media.AudioFormat$Builder r6 = r6.setSampleRate(r7)
            android.media.AudioFormat r6 = r6.build()
            android.media.AudioAttributes r7 = r21.c()
            boolean r6 = android.media.AudioTrack.isDirectPlaybackSupported(r6, r7)
            if (r6 == 0) goto L3af
            r0.c(r5)
            goto L3af
        L3ee:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.c(r3)
            Uf.l0 r0 = r0.g()
            r0.getClass()
            r2.e(r0)
            K3.a r0 = new K3.a
            Uf.L r2 = r2.h()
            int[] r2 = Yf.b.n1(r2)
            r5 = 10
            Uf.l0 r2 = a(r5, r2)
            r0.<init>(r2, r12, r1)
            return r0
    }

    public final android.util.Pair<java.lang.Integer, java.lang.Integer> c(p509z3.r r10, p509z3.C7043f r11) {
            r9 = this;
            java.lang.String r0 = r10.f86915o
            r0.getClass()
            java.lang.String r1 = r10.f86912k
            int r0 = p509z3.A.c(r0, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            Uf.G<java.lang.Integer, java.lang.Integer> r2 = K3.C1598a.f10315h
            boolean r1 = r2.containsKey(r1)
            r2 = 0
            if (r1 != 0) goto L19
            return r2
        L19:
            r1 = 18
            android.util.SparseArray<K3.a$a> r9 = r9.f10316a
            if (r0 != r1) goto L27
            boolean r3 = C3.d0.l(r9, r1)
            if (r3 != 0) goto L27
            r0 = 6
            goto L3c
        L27:
            r3 = 8
            if (r0 != r3) goto L31
            boolean r3 = C3.d0.l(r9, r3)
            if (r3 == 0) goto L3b
        L31:
            r3 = 30
            if (r0 != r3) goto L3c
            boolean r3 = C3.d0.l(r9, r3)
            if (r3 != 0) goto L3c
        L3b:
            r0 = 7
        L3c:
            boolean r3 = C3.d0.l(r9, r0)
            if (r3 != 0) goto L43
            return r2
        L43:
            java.lang.Object r9 = r9.get(r0)
            K3.a$a r9 = (K3.C1598a.C0085a) r9
            r9.getClass()
            r3 = 0
            r4 = 10
            r5 = -1
            int r6 = r9.f10322b
            Uf.L<java.lang.Integer> r7 = r9.f10323c
            int r8 = r10.f86885G
            if (r8 == r5) goto L86
            if (r0 != r1) goto L5b
            goto L86
        L5b:
            java.lang.String r9 = r10.f86915o
            java.lang.String r10 = "audio/vnd.dts.uhd;profile=p2"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L6e
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 33
            if (r9 >= r10) goto L6e
            if (r8 <= r4) goto Lc2
            return r2
        L6e:
            if (r7 != 0) goto L74
            if (r8 > r6) goto L83
            r3 = 1
            goto L83
        L74:
            int r9 = C3.d0.r(r8)
            if (r9 != 0) goto L7b
            goto L83
        L7b:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            boolean r3 = r7.contains(r9)
        L83:
            if (r3 != 0) goto Lc2
            return r2
        L86:
            int r10 = r10.f86886H
            if (r10 == r5) goto L8b
            goto L8e
        L8b:
            r10 = 48000(0xbb80, float:6.7262E-41)
        L8e:
            if (r7 == 0) goto L92
            r3 = r6
            goto Lc1
        L92:
            if (r4 <= 0) goto Lc1
            int r1 = C3.d0.r(r4)
            if (r1 != 0) goto L9b
            goto Lbe
        L9b:
            android.media.AudioFormat$Builder r5 = new android.media.AudioFormat$Builder
            r5.<init>()
            int r6 = r9.f10321a
            android.media.AudioFormat$Builder r5 = r5.setEncoding(r6)
            android.media.AudioFormat$Builder r5 = r5.setSampleRate(r10)
            android.media.AudioFormat$Builder r1 = r5.setChannelMask(r1)
            android.media.AudioFormat r1 = r1.build()
            android.media.AudioAttributes r5 = r11.c()
            boolean r1 = android.media.AudioTrack.isDirectPlaybackSupported(r1, r5)
            if (r1 == 0) goto Lbe
            r3 = r4
            goto Lc1
        Lbe:
            int r4 = r4 + (-1)
            goto L92
        Lc1:
            r8 = r3
        Lc2:
            int r9 = C3.d0.r(r8)
            if (r9 != 0) goto Lc9
            return r2
        Lc9:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            android.util.Pair r9 = android.util.Pair.create(r10, r9)
            return r9
    }

    public final boolean equals(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L5
            goto L69
        L5:
            boolean r1 = r9 instanceof K3.C1598a
            r2 = 0
            if (r1 != 0) goto Lc
            goto L6a
        Lc:
            K3.a r9 = (K3.C1598a) r9
            android.util.SparseArray<K3.a$a> r1 = r8.f10316a
            android.util.SparseArray<K3.a$a> r3 = r9.f10316a
            int r4 = C3.d0.f1720a
            if (r1 != 0) goto L1c
            if (r3 != 0) goto L1a
        L18:
            r1 = r0
            goto L4d
        L1a:
            r1 = r2
            goto L4d
        L1c:
            if (r3 != 0) goto L1f
            goto L1a
        L1f:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 31
            if (r4 < r5) goto L2a
            boolean r1 = C3.W.c(r1, r3)
            goto L4d
        L2a:
            int r4 = r1.size()
            int r5 = r3.size()
            if (r4 == r5) goto L35
            goto L1a
        L35:
            r5 = r2
        L36:
            if (r5 >= r4) goto L18
            int r6 = r1.keyAt(r5)
            java.lang.Object r7 = r1.valueAt(r5)
            java.lang.Object r6 = r3.get(r6)
            boolean r6 = java.util.Objects.equals(r7, r6)
            if (r6 != 0) goto L4b
            goto L1a
        L4b:
            int r5 = r5 + r0
            goto L36
        L4d:
            if (r1 == 0) goto L6a
            int r1 = r8.f10317b
            int r3 = r9.f10317b
            if (r1 != r3) goto L6a
            Uf.E<java.lang.Integer> r1 = r8.f10318c
            Uf.E<java.lang.Integer> r3 = r9.f10318c
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L6a
            Uf.E<java.lang.Integer> r8 = r8.f10319d
            Uf.E<java.lang.Integer> r9 = r9.f10319d
            boolean r8 = java.util.Objects.equals(r8, r9)
            if (r8 == 0) goto L6a
        L69:
            return r0
        L6a:
            return r2
    }

    public final int hashCode() {
            r6 = this;
            int r0 = r6.f10317b
            r1 = 31
            int r0 = r0 * r1
            android.util.SparseArray<K3.a$a> r2 = r6.f10316a
            int r3 = C3.d0.f1720a
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r1) goto L12
            int r2 = A1.k.a(r2)
            goto L2f
        L12:
            r3 = 17
            r4 = 0
        L15:
            int r5 = r2.size()
            if (r4 >= r5) goto L2e
            int r3 = r3 * r1
            int r5 = r2.keyAt(r4)
            int r5 = r5 + r3
            int r5 = r5 * r1
            java.lang.Object r3 = r2.valueAt(r4)
            int r3 = java.util.Objects.hashCode(r3)
            int r3 = r3 + r5
            int r4 = r4 + 1
            goto L15
        L2e:
            r2 = r3
        L2f:
            int r0 = r0 + r2
            int r0 = r0 * r1
            Uf.E<java.lang.Integer> r2 = r6.f10318c
            int r2 = java.util.Objects.hashCode(r2)
            int r2 = r2 + r0
            int r2 = r2 * r1
            Uf.E<java.lang.Integer> r6 = r6.f10319d
            int r6 = java.util.Objects.hashCode(r6)
            int r6 = r6 + r2
            return r6
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AudioCapabilities[maxChannelCount="
            r0.<init>(r1)
            int r1 = r2.f10317b
            r0.append(r1)
            java.lang.String r1 = ", audioProfiles="
            r0.append(r1)
            android.util.SparseArray<K3.a$a> r1 = r2.f10316a
            r0.append(r1)
            java.lang.String r1 = ", speakerLayoutChannelMasks="
            r0.append(r1)
            Uf.E<java.lang.Integer> r1 = r2.f10318c
            r0.append(r1)
            java.lang.String r1 = ", spatializerChannelMasks="
            r0.append(r1)
            Uf.E<java.lang.Integer> r2 = r2.f10319d
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
