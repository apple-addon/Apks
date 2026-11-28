package L3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements R3.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L3.m f11478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11479c;

    public j(L3.m r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f11478b = r1
            r0.f11477a = r2
            r1 = -1
            r0.f11479c = r1
            return
    }

    @Override // R3.J
    public final int a(I3.C1281b0 r21, H3.f r22, int r23) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = 1
            int r4 = r0.f11479c
            r5 = -3
            if (r4 != r5) goto L12
            r0 = 4
            r2.a(r0)
            r0 = -4
            return r0
        L12:
            boolean r4 = r0.c()
            if (r4 == 0) goto L11a
            int r4 = r0.f11479c
            L3.m r0 = r0.f11478b
            boolean r6 = r0.t()
            if (r6 == 0) goto L24
            goto L11a
        L24:
            java.util.ArrayList<L3.g> r6 = r0.f11486L
            boolean r7 = r6.isEmpty()
            r8 = 0
            if (r7 != 0) goto Lb4
            r7 = r8
        L2e:
            int r9 = r6.size()
            int r9 = r9 - r3
            if (r7 >= r9) goto L5b
            java.lang.Object r9 = r6.get(r7)
            L3.g r9 = (L3.g) r9
            int r9 = r9.f11436k
            L3.m$b[] r10 = r0.f11494Y
            int r10 = r10.length
            r11 = r8
        L41:
            if (r11 >= r10) goto L59
            boolean[] r12 = r0.f11522q0
            boolean r12 = r12[r11]
            if (r12 == 0) goto L57
            L3.m$b[] r12 = r0.f11494Y
            r12 = r12[r11]
            long r12 = r12.w()
            long r14 = (long) r9
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 != 0) goto L57
            goto L5b
        L57:
            int r11 = r11 + r3
            goto L41
        L59:
            int r7 = r7 + r3
            goto L2e
        L5b:
            int r9 = C3.d0.f1720a
            int r9 = r6.size()
            if (r7 > r9) goto Lae
            if (r7 < 0) goto Lae
            if (r7 == 0) goto L6e
            java.util.List r7 = r6.subList(r8, r7)
            r7.clear()
        L6e:
            java.lang.Object r7 = r6.get(r8)
            L3.g r7 = (L3.g) r7
            z3.r r12 = r7.f19107d
            z3.r r9 = r0.f11514j0
            boolean r9 = r12.equals(r9)
            if (r9 != 0) goto Lab
            R3.z$a r9 = r0.f11529x
            r9.getClass()
            r10 = r9
            R3.t r9 = new R3.t
            long r13 = r7.f19110g
            long r15 = C3.d0.e0(r13)
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r11 = r10
            r10 = 1
            r13 = r11
            int r11 = r0.f11498b
            r14 = r13
            int r13 = r7.f19108e
            java.lang.Object r7 = r7.f19109f
            r19 = r14
            r14 = r7
            r7 = r19
            r9.<init>(r10, r11, r12, r13, r14, r15, r17)
            J4.X0 r10 = new J4.X0
            r10.<init>(r7, r3, r9)
            r7.a(r10)
        Lab:
            r0.f11514j0 = r12
            goto Lb4
        Lae:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        Lb4:
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto Lc7
            java.lang.Object r7 = r6.get(r8)
            L3.g r7 = (L3.g) r7
            boolean r7 = r7.c()
            if (r7 != 0) goto Lc7
            goto L11a
        Lc7:
            L3.m$b[] r5 = r0.f11494Y
            r5 = r5[r4]
            boolean r7 = r0.f11528w0
            r9 = r23
            int r2 = r5.x(r1, r2, r9, r7)
            r5 = -5
            if (r2 != r5) goto L119
            java.lang.Object r5 = r1.f7018b
            z3.r r5 = (p509z3.r) r5
            r5.getClass()
            int r7 = r0.f11505e0
            if (r4 != r7) goto L117
            L3.m$b[] r7 = r0.f11494Y
            r4 = r7[r4]
            long r9 = r4.w()
            int r4 = Yf.b.i1(r9)
        Led:
            int r7 = r6.size()
            if (r8 >= r7) goto Lff
            java.lang.Object r7 = r6.get(r8)
            L3.g r7 = (L3.g) r7
            int r7 = r7.f11436k
            if (r7 == r4) goto Lff
            int r8 = r8 + r3
            goto Led
        Lff:
            int r3 = r6.size()
            if (r8 >= r3) goto L10e
            java.lang.Object r0 = r6.get(r8)
            L3.g r0 = (L3.g) r0
            z3.r r0 = r0.f19107d
            goto L113
        L10e:
            z3.r r0 = r0.f11512i0
            r0.getClass()
        L113:
            z3.r r5 = r5.d(r0)
        L117:
            r1.f7018b = r5
        L119:
            return r2
        L11a:
            return r5
    }

    public final void b() {
            r6 = this;
            int r0 = r6.f11479c
            r1 = 1
            r2 = -1
            if (r0 != r2) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = 0
        L9:
            F3.m.n(r0)
            L3.m r0 = r6.f11478b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "bindSampleQueueToSampleStream() trackGroupIndex: "
            r3.<init>(r4)
            int r4 = r6.f11477a
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            C3.C1005x.b(r3)
            r0.l()
            int[] r3 = r0.f11519n0
            r3.getClass()
            int[] r3 = r0.f11519n0
            r3 = r3[r4]
            r5 = -2
            if (r3 != r2) goto L42
            java.util.Set<z3.N> r1 = r0.f11518m0
            R3.T r0 = r0.f11517l0
            z3.N r0 = r0.a(r4)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L40
            r3 = -3
            goto L4b
        L40:
            r3 = r5
            goto L4b
        L42:
            boolean[] r0 = r0.f11522q0
            boolean r2 = r0[r3]
            if (r2 == 0) goto L49
            goto L40
        L49:
            r0[r3] = r1
        L4b:
            r6.f11479c = r3
            return
    }

    public final boolean c() {
            r1 = this;
            int r1 = r1.f11479c
            r0 = -1
            if (r1 == r0) goto Ld
            r0 = -3
            if (r1 == r0) goto Ld
            r0 = -2
            if (r1 == r0) goto Ld
            r1 = 1
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // R3.J
    public final boolean isReady() {
            r2 = this;
            int r0 = r2.f11479c
            r1 = -3
            if (r0 == r1) goto L24
            boolean r0 = r2.c()
            if (r0 == 0) goto L22
            int r0 = r2.f11479c
            L3.m r2 = r2.f11478b
            boolean r1 = r2.t()
            if (r1 != 0) goto L22
            L3.m$b[] r1 = r2.f11494Y
            r0 = r1[r0]
            boolean r2 = r2.f11528w0
            boolean r2 = r0.t(r2)
            if (r2 == 0) goto L22
            goto L24
        L22:
            r2 = 0
            return r2
        L24:
            r2 = 1
            return r2
    }

    @Override // R3.J
    public final void maybeThrowError() throws java.io.IOException {
            r3 = this;
            int r0 = r3.f11479c
            L3.m r1 = r3.f11478b
            r2 = -2
            if (r0 == r2) goto L2f
            r3 = -1
            if (r0 != r3) goto Le
            r1.v()
            return
        Le:
            r3 = -3
            if (r0 == r3) goto L2e
            r1.v()
            L3.m$b[] r3 = r1.f11494Y
            r3 = r3[r0]
            androidx.media3.exoplayer.drm.f r0 = r3.f16618h
            if (r0 == 0) goto L2e
            int r0 = r0.getState()
            r1 = 1
            if (r0 == r1) goto L24
            goto L2e
        L24:
            androidx.media3.exoplayer.drm.f r3 = r3.f16618h
            androidx.media3.exoplayer.drm.f$a r3 = r3.getError()
            r3.getClass()
            throw r3
        L2e:
            return
        L2f:
            L3.o r0 = new L3.o
            r1.l()
            R3.T r1 = r1.f11517l0
            int r3 = r3.f11477a
            z3.N r3 = r1.a(r3)
            z3.r[] r3 = r3.f86553d
            r1 = 0
            r3 = r3[r1]
            java.lang.String r3 = r3.f86915o
            java.lang.String r1 = "Unable to bind a sample queue to TrackGroup with MIME type "
            java.lang.String r2 = "."
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    @Override // R3.J
    public final int skipData(long r4) {
            r3 = this;
            boolean r0 = r3.c()
            if (r0 == 0) goto L5e
            int r0 = r3.f11479c
            L3.m r3 = r3.f11478b
            boolean r1 = r3.t()
            if (r1 == 0) goto L11
            goto L5e
        L11:
            L3.m$b[] r1 = r3.f11494Y
            r1 = r1[r0]
            boolean r2 = r3.f11528w0
            int r4 = r1.r(r4, r2)
            java.util.ArrayList<L3.g> r3 = r3.f11486L
            if (r3 == 0) goto L2c
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L26
            goto L42
        L26:
            r5 = 1
            java.lang.Object r3 = J3.C1330c.b(r5, r3)
            goto L43
        L2c:
            java.util.Iterator r3 = r3.iterator()
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L42
        L36:
            java.lang.Object r5 = r3.next()
            boolean r2 = r3.hasNext()
            if (r2 != 0) goto L36
            r3 = r5
            goto L43
        L42:
            r3 = 0
        L43:
            L3.g r3 = (L3.g) r3
            if (r3 == 0) goto L5a
            boolean r5 = r3.c()
            if (r5 != 0) goto L5a
            int r5 = r1.p()
            int r3 = r3.b(r0)
            int r3 = r3 - r5
            int r4 = java.lang.Math.min(r4, r3)
        L5a:
            r1.C(r4)
            return r4
        L5e:
            r3 = 0
            return r3
    }
}
