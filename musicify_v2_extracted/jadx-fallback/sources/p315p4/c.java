package p315p4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f68085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.I f68086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3.U f68087d;

    public c() {
            r1 = this;
            r0 = 19
            r1.<init>(r0)
            C3.K r0 = new C3.K
            r0.<init>()
            r1.f68085b = r0
            C3.I r0 = new C3.I
            r0.<init>()
            r1.f68086c = r0
            return
    }

    @Override // p082de.AbstractC4927f
    public final p509z3.z K0(p176i4.a r21, java.nio.ByteBuffer r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = 0
            r3 = 32
            r4 = 1
            C3.U r5 = r0.f68087d
            if (r5 == 0) goto L1a
            long r6 = r1.f59560j
            monitor-enter(r5)
            long r8 = r5.f1695b     // Catch: java.lang.Throwable -> L17
            monitor-exit(r5)
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 == 0) goto L2b
            goto L1a
        L17:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L17
            throw r0
        L1a:
            C3.U r5 = new C3.U
            long r6 = r1.f6070f
            r5.<init>(r6)
            r0.f68087d = r5
            long r6 = r1.f6070f
            long r8 = r1.f59560j
            long r6 = r6 - r8
            r5.a(r6)
        L2b:
            byte[] r1 = r22.array()
            int r5 = r22.limit()
            C3.K r6 = r0.f68085b
            r6.L(r1, r5)
            C3.I r7 = r0.f68086c
            r7.l(r1, r5)
            r1 = 39
            r7.o(r1)
            int r1 = r7.g(r4)
            long r8 = (long) r1
            long r8 = r8 << r3
            int r1 = r7.g(r3)
            long r10 = (long) r1
            long r8 = r8 | r10
            r1 = 20
            r7.o(r1)
            r1 = 12
            int r1 = r7.g(r1)
            r5 = 8
            int r5 = r7.g(r5)
            r7 = 14
            r6.O(r7)
            if (r5 == 0) goto L19d
            r7 = 255(0xff, float:3.57E-43)
            r10 = 4
            if (r5 == r7) goto L18d
            if (r5 == r10) goto L116
            r1 = 5
            if (r5 == r1) goto L88
            r1 = 6
            if (r5 == r1) goto L76
            r0 = 0
            goto L1a2
        L76:
            C3.U r0 = r0.f68087d
            long r5 = p315p4.g.b(r8, r6)
            long r0 = r0.b(r5)
            p4.g r3 = new p4.g
            r3.<init>(r5, r0)
            r0 = r3
            goto L1a2
        L88:
            C3.U r0 = r0.f68087d
            r6.C()
            int r1 = r6.A()
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L97
            r1 = r4
            goto L98
        L97:
            r1 = r2
        L98:
            java.util.List r5 = java.util.Collections.EMPTY_LIST
            if (r1 != 0) goto L102
            int r1 = r6.A()
            r7 = r1 & 64
            if (r7 == 0) goto La6
            r7 = r4
            goto La7
        La6:
            r7 = r2
        La7:
            r3 = r3 & r1
            if (r3 == 0) goto Lac
            r3 = r4
            goto Lad
        Lac:
            r3 = r2
        Lad:
            r1 = r1 & 16
            if (r1 == 0) goto Lb3
            r1 = r4
            goto Lb4
        Lb3:
            r1 = r2
        Lb4:
            if (r7 == 0) goto Lbd
            if (r1 != 0) goto Lbd
            long r12 = p315p4.g.b(r8, r6)
            goto Lc2
        Lbd:
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        Lc2:
            if (r7 != 0) goto Lee
            int r5 = r6.A()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r5)
            r14 = r2
        Lce:
            if (r14 >= r5) goto Led
            r6.A()
            if (r1 != 0) goto Ldb
            long r15 = p315p4.g.b(r8, r6)
            r10 = r15
            goto Le0
        Ldb:
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        Le0:
            p4.d$a r15 = new p4.d$a
            r0.b(r10)
            r15.<init>()
            r7.add(r15)
            int r14 = r14 + r4
            goto Lce
        Led:
            r5 = r7
        Lee:
            if (r3 == 0) goto Lf6
            r6.A()
            r6.C()
        Lf6:
            r6.H()
            r6.A()
            r6.A()
            r10 = r12
        L100:
            r15 = r5
            goto L108
        L102:
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L100
        L108:
            p4.d r14 = new p4.d
            long r18 = r0.b(r10)
            r16 = r10
            r14.<init>(r15, r16, r18)
            r0 = r14
            goto L1a2
        L116:
            int r0 = r6.A()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r5 = r2
        L120:
            if (r5 >= r0) goto L187
            r6.C()
            int r7 = r6.A()
            r7 = r7 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L12f
            r7 = r4
            goto L130
        L12f:
            r7 = r2
        L130:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            if (r7 != 0) goto L17d
            int r7 = r6.A()
            r9 = r7 & 64
            if (r9 == 0) goto L141
            r9 = r4
            goto L142
        L141:
            r9 = r2
        L142:
            r7 = r7 & r3
            if (r7 == 0) goto L147
            r7 = r4
            goto L148
        L147:
            r7 = r2
        L148:
            if (r9 == 0) goto L14d
            r6.C()
        L14d:
            if (r9 != 0) goto L16c
            int r8 = r6.A()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>(r8)
            r10 = r2
        L159:
            if (r10 >= r8) goto L16b
            r6.A()
            r6.C()
            p4.f$a r11 = new p4.f$a
            r11.<init>()
            r9.add(r11)
            int r10 = r10 + r4
            goto L159
        L16b:
            r8 = r9
        L16c:
            if (r7 == 0) goto L174
            r6.A()
            r6.C()
        L174:
            r6.H()
            r6.A()
            r6.A()
        L17d:
            p4.f$b r7 = new p4.f$b
            r7.<init>(r8)
            r1.add(r7)
            int r5 = r5 + r4
            goto L120
        L187:
            p4.f r0 = new p4.f
            r0.<init>(r1)
            goto L1a2
        L18d:
            long r11 = r6.C()
            int r1 = r1 - r10
            byte[] r0 = new byte[r1]
            r6.k(r0, r2, r1)
            p4.a r0 = new p4.a
            r0.<init>(r11, r8)
            goto L1a2
        L19d:
            p4.e r0 = new p4.e
            r0.<init>()
        L1a2:
            if (r0 != 0) goto L1ac
            z3.z r0 = new z3.z
            z3.z$a[] r1 = new z3.z.a[r2]
            r0.<init>(r1)
            return r0
        L1ac:
            z3.z r1 = new z3.z
            z3.z$a[] r3 = new z3.z.a[r4]
            r3[r2] = r0
            r1.<init>(r3)
            return r1
    }
}
