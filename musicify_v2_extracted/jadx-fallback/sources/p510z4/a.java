package p510z4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p450w4.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f87229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f87230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p510z4.a.C0919a f87231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.zip.Inflater f87232d;

    /* JADX INFO: renamed from: z4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0919a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3.K f87233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f87234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f87235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f87236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f87237e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f87238f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f87239g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f87240h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f87241i;

        public C0919a() {
                r1 = this;
                r1.<init>()
                C3.K r0 = new C3.K
                r0.<init>()
                r1.f87233a = r0
                r0 = 256(0x100, float:3.59E-43)
                int[] r0 = new int[r0]
                r1.f87234b = r0
                return
        }
    }

    public a() {
            r1 = this;
            r1.<init>()
            C3.K r0 = new C3.K
            r0.<init>()
            r1.f87229a = r0
            C3.K r0 = new C3.K
            r0.<init>()
            r1.f87230b = r0
            z4.a$a r0 = new z4.a$a
            r0.<init>()
            r1.f87231c = r0
            return
    }

    @Override // p450w4.n
    public final void b(byte[] r26, int r27, int r28, w4.n.b r29, C3.InterfaceC0997o<p450w4.c> r30) {
            r25 = this;
            r0 = r25
            r1 = r27
            r2 = 4
            r3 = 128(0x80, float:1.8E-43)
            int r5 = r1 + r28
            C3.K r6 = r0.f87229a
            r7 = r26
            r6.L(r7, r5)
            r6.N(r1)
            java.util.zip.Inflater r1 = r0.f87232d
            if (r1 != 0) goto L1e
            java.util.zip.Inflater r1 = new java.util.zip.Inflater
            r1.<init>()
            r0.f87232d = r1
        L1e:
            java.util.zip.Inflater r1 = r0.f87232d
            int r5 = C3.d0.f1720a
            int r5 = r6.a()
            if (r5 <= 0) goto L3f
            int r5 = r6.j()
            r7 = 120(0x78, float:1.68E-43)
            if (r5 != r7) goto L3f
            C3.K r5 = r0.f87230b
            boolean r1 = C3.d0.G(r6, r5, r1)
            if (r1 == 0) goto L3f
            byte[] r1 = r5.f1638a
            int r5 = r5.f1640c
            r6.L(r1, r5)
        L3f:
            z4.a$a r0 = r0.f87231c
            r1 = 0
            r0.f87236d = r1
            r0.f87237e = r1
            r0.f87238f = r1
            r0.f87239g = r1
            r0.f87240h = r1
            r0.f87241i = r1
            C3.K r5 = r0.f87233a
            r5.K(r1)
            r0.f87235c = r1
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L5a:
            int r7 = r6.a()
            r9 = 3
            if (r7 < r9) goto L25b
            int r7 = r6.f1640c
            int r10 = r6.A()
            int r11 = r6.H()
            int r12 = r6.f1639b
            int r12 = r12 + r11
            if (r12 <= r7) goto L7a
            r6.N(r7)
            r2 = r1
            r10 = r3
            r1 = r5
            r13 = 0
            r15 = 1
            goto L250
        L7a:
            int[] r7 = r0.f87234b
            if (r10 == r3) goto L17e
            switch(r10) {
                case 20: goto Lf2;
                case 21: goto Laa;
                case 22: goto L87;
                default: goto L81;
            }
        L81:
            r18 = r3
            r26 = r5
            goto L175
        L87:
            r7 = 19
            if (r11 >= r7) goto L8c
            goto L81
        L8c:
            int r7 = r6.H()
            r0.f87236d = r7
            int r7 = r6.H()
            r0.f87237e = r7
            r7 = 11
            r6.O(r7)
            int r7 = r6.H()
            r0.f87238f = r7
            int r7 = r6.H()
            r0.f87239g = r7
            goto L81
        Laa:
            if (r11 >= r2) goto Lad
            goto L81
        Lad:
            r6.O(r9)
            int r7 = r6.A()
            r7 = r7 & r3
            if (r7 == 0) goto Lb9
            r7 = 1
            goto Lba
        Lb9:
            r7 = r1
        Lba:
            int r9 = r11 + (-4)
            if (r7 == 0) goto Ldb
            r7 = 7
            if (r9 >= r7) goto Lc2
            goto L81
        Lc2:
            int r7 = r6.D()
            if (r7 >= r2) goto Lc9
            goto L81
        Lc9:
            int r9 = r6.H()
            r0.f87240h = r9
            int r9 = r6.H()
            r0.f87241i = r9
            int r7 = r7 - r2
            r5.K(r7)
            int r9 = r11 + (-11)
        Ldb:
            int r7 = r5.f1639b
            int r10 = r5.f1640c
            if (r7 >= r10) goto L81
            if (r9 <= 0) goto L81
            int r10 = r10 - r7
            int r9 = java.lang.Math.min(r9, r10)
            byte[] r10 = r5.f1638a
            r6.k(r10, r7, r9)
            int r7 = r7 + r9
            r5.N(r7)
            goto L81
        Lf2:
            int r9 = r11 % 5
            r10 = 2
            if (r9 == r10) goto Lf8
            goto L81
        Lf8:
            r6.O(r10)
            java.util.Arrays.fill(r7, r1)
            int r11 = r11 / 5
            r9 = r1
        L101:
            if (r9 >= r11) goto L16e
            int r10 = r6.A()
            int r14 = r6.A()
            int r15 = r6.A()
            int r16 = r6.A()
            int r17 = r6.A()
            double r13 = (double) r14
            int r15 = r15 - r3
            r18 = r3
            double r2 = (double) r15
            r19 = 4608992865850220347(0x3ff66e978d4fdf3b, double:1.402)
            double r19 = r19 * r2
            r26 = r5
            r15 = 1
            double r4 = r19 + r13
            int r4 = (int) r4
            int r5 = r16 + (-128)
            r19 = r2
            double r1 = (double) r5
            r21 = 4599871095020959050(0x3fd60663c74fb54a, double:0.34414)
            double r21 = r21 * r1
            double r21 = r13 - r21
            r23 = 4604607620821057148(0x3fe6da3c21187e7c, double:0.71414)
            double r19 = r19 * r23
            r23 = r1
            double r1 = r21 - r19
            int r1 = (int) r1
            r2 = 4610659197712347431(0x3ffc5a1cac083127, double:1.772)
            double r2 = r2 * r23
            double r2 = r2 + r13
            int r2 = (int) r2
            int r3 = r17 << 24
            r5 = 255(0xff, float:3.57E-43)
            r13 = 0
            int r4 = C3.d0.j(r4, r13, r5)
            int r4 = r4 << 16
            r3 = r3 | r4
            int r1 = C3.d0.j(r1, r13, r5)
            int r1 = r1 << 8
            r1 = r1 | r3
            int r2 = C3.d0.j(r2, r13, r5)
            r1 = r1 | r2
            r7[r10] = r1
            int r9 = r9 + r15
            r5 = r26
            r3 = r18
            r1 = 0
            r2 = 4
            goto L101
        L16e:
            r18 = r3
            r26 = r5
            r15 = 1
            r0.f87235c = r15
        L175:
            r1 = r26
            r10 = r18
            r2 = 0
            r13 = 0
            r15 = 1
            goto L24d
        L17e:
            r18 = r3
            r26 = r5
            int r1 = r0.f87236d
            if (r1 == 0) goto L236
            int r1 = r0.f87237e
            if (r1 == 0) goto L236
            int r1 = r0.f87240h
            if (r1 == 0) goto L236
            int r1 = r0.f87241i
            if (r1 == 0) goto L236
            r1 = r26
            int r2 = r1.f1640c
            if (r2 == 0) goto L1a0
            int r3 = r1.f1639b
            if (r3 != r2) goto L1a0
            boolean r2 = r0.f87235c
            if (r2 != 0) goto L1a6
        L1a0:
            r10 = r18
            r2 = 0
            r15 = 1
            goto L23a
        L1a6:
            r13 = 0
            r1.N(r13)
            int r2 = r0.f87240h
            int r3 = r0.f87241i
            int r2 = r2 * r3
            int[] r3 = new int[r2]
            r4 = 0
        L1b2:
            if (r4 >= r2) goto L1f4
            int r5 = r1.A()
            if (r5 == 0) goto L1c5
            r15 = 1
            int r9 = r4 + 1
            r5 = r7[r5]
            r3[r4] = r5
            r4 = r9
        L1c2:
            r10 = r18
            goto L1f1
        L1c5:
            r15 = 1
            int r5 = r1.A()
            if (r5 == 0) goto L1c2
            r9 = r5 & 64
            if (r9 != 0) goto L1d5
            r9 = r5 & 63
        L1d2:
            r10 = r18
            goto L1df
        L1d5:
            r9 = r5 & 63
            int r9 = r9 << 8
            int r10 = r1.A()
            r9 = r9 | r10
            goto L1d2
        L1df:
            r5 = r5 & r10
            if (r5 != 0) goto L1e6
            r13 = 0
            r5 = r7[r13]
            goto L1ec
        L1e6:
            int r5 = r1.A()
            r5 = r7[r5]
        L1ec:
            int r9 = r9 + r4
            java.util.Arrays.fill(r3, r4, r9, r5)
            r4 = r9
        L1f1:
            r18 = r10
            goto L1b2
        L1f4:
            r10 = r18
            r15 = 1
            int r2 = r0.f87240h
            int r4 = r0.f87241i
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r3, r2, r4, r5)
            B3.a$a r3 = new B3.a$a
            r3.<init>()
            r3.f852b = r2
            r2 = 0
            r3.f851a = r2
            int r2 = r0.f87238f
            float r2 = (float) r2
            int r4 = r0.f87236d
            float r4 = (float) r4
            float r2 = r2 / r4
            r3.f858h = r2
            r13 = 0
            r3.f859i = r13
            int r2 = r0.f87239g
            float r2 = (float) r2
            int r5 = r0.f87237e
            float r5 = (float) r5
            float r2 = r2 / r5
            r3.f855e = r2
            r3.f856f = r13
            r3.f857g = r13
            int r2 = r0.f87240h
            float r2 = (float) r2
            float r2 = r2 / r4
            r3.l = r2
            int r2 = r0.f87241i
            float r2 = (float) r2
            float r2 = r2 / r5
            r3.f862m = r2
            B3.a r13 = r3.a()
        L234:
            r2 = 0
            goto L23c
        L236:
            r1 = r26
            goto L1a0
        L23a:
            r13 = r2
            goto L234
        L23c:
            r0.f87236d = r2
            r0.f87237e = r2
            r0.f87238f = r2
            r0.f87239g = r2
            r0.f87240h = r2
            r0.f87241i = r2
            r1.K(r2)
            r0.f87235c = r2
        L24d:
            r6.N(r12)
        L250:
            if (r13 == 0) goto L255
            r8.add(r13)
        L255:
            r5 = r1
            r1 = r2
            r3 = r10
            r2 = 4
            goto L5a
        L25b:
            w4.c r7 = new w4.c
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7.<init>(r8, r9, r11)
            r0 = r30
            r0.accept(r7)
            return
    }
}
