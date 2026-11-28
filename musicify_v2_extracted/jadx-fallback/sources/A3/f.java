package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements C3.C1004w.a, p326pg.d, p389t.a, Tf.e, v5.p.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f174a;

    public /* synthetic */ f(int r1) {
            r0 = this;
            r0.f174a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ f(J3.InterfaceC1328b.a r1, I3.C1284e r2) {
            r0 = this;
            r1 = 1
            r0.f174a = r1
            r0.<init>()
            return
    }

    public static int a(int r0, int r1, int r2) {
            int r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r0)
            int r0 = r0 + r1
            int r0 = r0 + r2
            return r0
    }

    public static java.lang.Object b(com.apple.android.music.storeapi.model.BagConfig r1, java.lang.String r2, java.lang.Object r3) {
            com.apple.android.music.storeapi.model.BagConfig$BagValueReader r0 = new com.apple.android.music.storeapi.model.BagConfig$BagValueReader
            r0.<init>(r1, r2, r3)
            java.lang.Object r1 = r0.value()
            return r1
    }

    public static java.lang.String d(java.lang.String r1, java.lang.StringBuilder r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static void f(int r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            C3.C1005x.g(r1)
            return
    }

    @Override // p389t.a, Tf.e
    public java.lang.Object apply(java.lang.Object r31) {
            r30 = this;
            r0 = 0
            r1 = 1
            r2 = r30
            int r2 = r2.f174a
            switch(r2) {
                case 3: goto L66;
                default: goto L9;
            }
        L9:
            r2 = r31
            java.lang.String r2 = (java.lang.String) r2
            Tf.c$a r3 = Xf.a.f26375g
            r3.getClass()
            int r4 = r2.length()
            int r4 = r4 - r1
        L17:
            if (r4 < 0) goto L28
            char r5 = r2.charAt(r4)
            boolean r5 = r3.c(r5)
            if (r5 != 0) goto L25
            r3 = r0
            goto L29
        L25:
            int r4 = r4 + (-1)
            goto L17
        L28:
            r3 = r1
        L29:
            if (r3 == 0) goto L32
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L32
            goto L65
        L32:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r4 = r2.length()
            int r4 = r4 + 16
            r3.<init>(r4)
            r4 = 34
            r3.append(r4)
        L42:
            int r5 = r2.length()
            if (r0 >= r5) goto L5e
            char r5 = r2.charAt(r0)
            r6 = 13
            r7 = 92
            if (r5 == r6) goto L56
            if (r5 == r7) goto L56
            if (r5 != r4) goto L59
        L56:
            r3.append(r7)
        L59:
            r3.append(r5)
            int r0 = r0 + r1
            goto L42
        L5e:
            r3.append(r4)
            java.lang.String r2 = r3.toString()
        L65:
            return r2
        L66:
            r2 = r31
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L12d
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r2, r5)
            r4.<init>(r5)
            java.util.Iterator r2 = r2.iterator()
        L7d:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L12a
            java.lang.Object r5 = r2.next()
            U5.z$c r5 = (U5.z.c) r5
            java.util.List<androidx.work.b> r6 = r5.f22209q
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L9c
            java.lang.Object r6 = r6.get(r0)
            androidx.work.b r6 = (androidx.work.b) r6
        L9a:
            r12 = r6
            goto L9f
        L9c:
            androidx.work.b r6 = androidx.work.b.f34062b
            goto L9a
        L9f:
            M5.C r7 = new M5.C
            java.lang.String r6 = r5.f22194a
            java.util.UUID r8 = java.util.UUID.fromString(r6)
            java.lang.String r6 = "fromString(...)"
            kotlin.jvm.internal.l.f(r8, r6)
            java.util.HashSet r10 = new java.util.HashSet
            java.util.List<java.lang.String> r6 = r5.f22208p
            java.util.Collection r6 = (java.util.Collection) r6
            r10.<init>(r6)
            long r13 = r5.f22198e
            r15 = 0
            int r6 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r6 == 0) goto Lc5
            M5.C$a r9 = new M5.C$a
            long r0 = r5.f22199f
            r9.<init>(r13, r0)
            goto Lc6
        Lc5:
            r9 = 0
        Lc6:
            M5.C$b r0 = M5.C.b.ENQUEUED
            r26 = r13
            int r14 = r5.f22201h
            r31 = r4
            long r3 = r5.f22197d
            M5.C$b r1 = r5.f22195b
            if (r1 != r0) goto L105
            A3.f r11 = U5.z.f22168z
            if (r1 != r0) goto Ldc
            if (r14 <= 0) goto Ldc
            r13 = 1
            goto Ldd
        Ldc:
            r13 = 0
        Ldd:
            if (r6 == 0) goto Le2
            r21 = 1
            goto Le4
        Le2:
            r21 = 0
        Le4:
            M5.a r15 = r5.f22202i
            long r0 = r5.f22203j
            r16 = r0
            long r0 = r5.f22204k
            int r6 = r5.l
            r18 = r0
            long r0 = r5.f22199f
            r24 = r0
            long r0 = r5.f22206n
            r28 = r0
            r22 = r3
            r20 = r6
            long r0 = U5.z.a.a(r13, r14, r15, r16, r18, r20, r21, r22, r24, r26, r28)
            r16 = r22
        L102:
            r19 = r0
            goto L10d
        L105:
            r16 = r3
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L102
        L10d:
            M5.e r15 = r5.f22200g
            androidx.work.b r11 = r5.f22196c
            int r0 = r5.f22207o
            r18 = r9
            M5.C$b r9 = r5.f22195b
            int r1 = r5.f22205m
            r21 = r0
            r13 = r14
            r14 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19, r21)
            r0 = r31
            r0.add(r7)
            r4 = r0
            r0 = 0
            r1 = 1
            goto L7d
        L12a:
            r0 = r4
            r3 = r0
            goto L12e
        L12d:
            r3 = 0
        L12e:
            return r3
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            Qg.g r0 = com.google.firebase.installations.FirebaseInstallationsRegistrar.a(r1)
            return r0
    }

    @Override // v5.p.e
    public void e(v5.p.d r1, p433v5.p r2) {
            r0 = this;
            r1.a()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
