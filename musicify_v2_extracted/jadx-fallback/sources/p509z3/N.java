package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f86548f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f86549g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f86551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p509z3.r[] f86553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86554e;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.N.f86548f = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.N.f86549g = r0
            return
    }

    public N(java.lang.String r7, p509z3.r... r8) {
            r6 = this;
            r6.<init>()
            int r0 = r8.length
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto La
            r0 = r1
            goto Lb
        La:
            r0 = r2
        Lb:
            F3.m.n(r0)
            r6.f86551b = r7
            r6.f86553d = r8
            int r7 = r8.length
            r6.f86550a = r7
            r7 = r8[r2]
            java.lang.String r7 = r7.f86915o
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L28
            r7 = r8[r2]
            java.lang.String r7 = r7.f86914n
            int r7 = p509z3.A.h(r7)
            goto L2c
        L28:
            int r7 = p509z3.A.h(r7)
        L2c:
            r6.f86552c = r7
            r6 = r8[r2]
            java.lang.String r6 = r6.f86905d
            java.lang.String r7 = ""
            java.lang.String r0 = "und"
            if (r6 == 0) goto L3e
            boolean r3 = r6.equals(r0)
            if (r3 == 0) goto L3f
        L3e:
            r6 = r7
        L3f:
            r3 = r8[r2]
            int r3 = r3.f86907f
            r3 = r3 | 16384(0x4000, float:2.2959E-41)
        L45:
            int r4 = r8.length
            if (r1 >= r4) goto L8a
            r4 = r8[r1]
            java.lang.String r4 = r4.f86905d
            if (r4 == 0) goto L54
            boolean r5 = r4.equals(r0)
            if (r5 == 0) goto L55
        L54:
            r4 = r7
        L55:
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L69
            r6 = r8[r2]
            java.lang.String r6 = r6.f86905d
            r7 = r8[r1]
            java.lang.String r7 = r7.f86905d
            java.lang.String r8 = "languages"
            c(r8, r1, r6, r7)
            return
        L69:
            r4 = r8[r1]
            int r4 = r4.f86907f
            r4 = r4 | 16384(0x4000, float:2.2959E-41)
            if (r3 == r4) goto L87
            r6 = r8[r2]
            int r6 = r6.f86907f
            java.lang.String r6 = java.lang.Integer.toBinaryString(r6)
            r7 = r8[r1]
            int r7 = r7.f86907f
            java.lang.String r7 = java.lang.Integer.toBinaryString(r7)
            java.lang.String r8 = "role flags"
            c(r8, r1, r6, r7)
            return
        L87:
            int r1 = r1 + 1
            goto L45
        L8a:
            return
    }

    public static p509z3.N a(android.os.Bundle r3) {
            java.lang.String r0 = p509z3.N.f86548f
            java.util.ArrayList r0 = r3.getParcelableArrayList(r0)
            if (r0 != 0) goto Ld
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
            goto L16
        Ld:
            T1.a r1 = new T1.a
            r1.<init>()
            Uf.l0 r0 = C3.C0990h.a(r1, r0)
        L16:
            java.lang.String r1 = p509z3.N.f86549g
            java.lang.String r2 = ""
            java.lang.String r3 = r3.getString(r1, r2)
            z3.N r1 = new z3.N
            r2 = 0
            z3.r[] r2 = new p509z3.r[r2]
            java.lang.Object[] r0 = r0.toArray(r2)
            z3.r[] r0 = (p509z3.r[]) r0
            r1.<init>(r3, r0)
            return r1
    }

    public static void c(java.lang.String r4, int r5, java.lang.String r6, java.lang.String r7) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Different "
            java.lang.String r2 = " combined in one TrackGroup: '"
            java.lang.String r3 = "' (track 0) and '"
            java.lang.StringBuilder r4 = A6.m.b(r1, r4, r2, r6, r3)
            r4.append(r7)
            java.lang.String r6 = "' (track "
            r4.append(r6)
            r4.append(r5)
            java.lang.String r5 = ")"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            java.lang.String r4 = ""
            C3.C1005x.e(r4, r0)
            return
    }

    public final int b(p509z3.r r4) {
            r3 = this;
            r0 = 0
        L1:
            z3.r[] r1 = r3.f86553d
            int r2 = r1.length
            if (r0 >= r2) goto Le
            r1 = r1[r0]
            if (r4 != r1) goto Lb
            return r0
        Lb:
            int r0 = r0 + 1
            goto L1
        Le:
            r3 = -1
            return r3
    }

    public final android.os.Bundle d() {
            r14 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            z3.r[] r2 = r14.f86553d
            int r3 = r2.length
            r1.<init>(r3)
            int r3 = r2.length
            r4 = 0
            r5 = r4
        L10:
            if (r5 >= r3) goto L1e8
            r6 = r2[r5]
            r6.getClass()
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r8 = p509z3.r.f86851Y
            java.lang.String r9 = r6.f86902a
            r7.putString(r8, r9)
            java.lang.String r8 = p509z3.r.f86852Z
            java.lang.String r9 = r6.f86903b
            r7.putString(r8, r9)
            java.util.ArrayList r8 = new java.util.ArrayList
            Uf.E r9 = r6.f86904c
            int r10 = r9.size()
            r8.<init>(r10)
            java.util.Iterator r9 = r9.iterator()
        L39:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L61
            java.lang.Object r10 = r9.next()
            z3.v r10 = (p509z3.C7058v) r10
            r10.getClass()
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.lang.String r12 = r10.f86981a
            if (r12 == 0) goto L56
            java.lang.String r13 = p509z3.C7058v.f86979c
            r11.putString(r13, r12)
        L56:
            java.lang.String r12 = p509z3.C7058v.f86980d
            java.lang.String r10 = r10.f86982b
            r11.putString(r12, r10)
            r8.add(r11)
            goto L39
        L61:
            java.lang.String r9 = p509z3.r.f86838D0
            r7.putParcelableArrayList(r9, r8)
            java.lang.String r8 = p509z3.r.f86853a0
            java.lang.String r9 = r6.f86905d
            r7.putString(r8, r9)
            java.lang.String r8 = p509z3.r.f86854b0
            int r9 = r6.f86906e
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86855c0
            int r9 = r6.f86907f
            r7.putInt(r8, r9)
            z3.r r8 = p509z3.r.f86850X
            int r8 = r8.f86908g
            int r9 = r6.f86908g
            if (r9 == r8) goto L88
            java.lang.String r8 = p509z3.r.f86839E0
            r7.putInt(r8, r9)
        L88:
            java.lang.String r8 = p509z3.r.f86856d0
            int r9 = r6.f86909h
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86857e0
            int r9 = r6.f86910i
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86858f0
            java.lang.String r9 = r6.f86912k
            r7.putString(r8, r9)
            java.lang.String r8 = r6.f86913m
            if (r8 == 0) goto La6
            java.lang.String r9 = p509z3.r.f86843I0
            r7.putString(r9, r8)
        La6:
            java.lang.String r8 = p509z3.r.f86859g0
            java.lang.String r9 = r6.f86914n
            r7.putString(r8, r9)
            java.lang.String r8 = p509z3.r.f86860h0
            java.lang.String r9 = r6.f86915o
            r7.putString(r8, r9)
            java.lang.String r8 = p509z3.r.f86861i0
            int r9 = r6.f86916p
            r7.putInt(r8, r9)
            r8 = r4
        Lbc:
            java.util.List<byte[]> r9 = r6.f86918r
            int r10 = r9.size()
            if (r8 >= r10) goto Lec
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = p509z3.r.f86862j0
            r10.append(r11)
            java.lang.String r11 = "_"
            r10.append(r11)
            r11 = 36
            java.lang.String r11 = java.lang.Integer.toString(r8, r11)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            java.lang.Object r9 = r9.get(r8)
            byte[] r9 = (byte[]) r9
            r7.putByteArray(r10, r9)
            int r8 = r8 + 1
            goto Lbc
        Lec:
            java.lang.String r8 = p509z3.r.f86863k0
            z3.p r9 = r6.f86919s
            r7.putParcelable(r8, r9)
            java.lang.String r8 = p509z3.r.f86864l0
            long r9 = r6.f86920t
            r7.putLong(r8, r9)
            java.lang.String r8 = p509z3.r.f86865m0
            int r9 = r6.f86922v
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86866n0
            int r9 = r6.w
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86841G0
            int r9 = r6.f86923x
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86842H0
            int r9 = r6.f86924y
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86867o0
            float r9 = r6.f86925z
            r7.putFloat(r8, r9)
            java.lang.String r8 = p509z3.r.f86868p0
            int r9 = r6.f86879A
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86869q0
            float r9 = r6.f86880B
            r7.putFloat(r8, r9)
            java.lang.String r8 = p509z3.r.f86870r0
            byte[] r9 = r6.f86881C
            r7.putByteArray(r8, r9)
            java.lang.String r8 = p509z3.r.f86871s0
            int r9 = r6.f86882D
            r7.putInt(r8, r9)
            z3.l r8 = r6.f86883E
            if (r8 == 0) goto L171
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r10 = p509z3.C7049l.f86772i
            int r11 = r8.f86777a
            r9.putInt(r10, r11)
            java.lang.String r10 = p509z3.C7049l.f86773j
            int r11 = r8.f86778b
            r9.putInt(r10, r11)
            java.lang.String r10 = p509z3.C7049l.f86774k
            int r11 = r8.f86779c
            r9.putInt(r10, r11)
            java.lang.String r10 = p509z3.C7049l.l
            byte[] r11 = r8.f86780d
            r9.putByteArray(r10, r11)
            java.lang.String r10 = p509z3.C7049l.f86775m
            int r11 = r8.f86781e
            r9.putInt(r10, r11)
            java.lang.String r10 = p509z3.C7049l.f86776n
            int r8 = r8.f86782f
            r9.putInt(r10, r8)
            java.lang.String r8 = p509z3.r.f86872t0
            r7.putBundle(r8, r9)
        L171:
            java.lang.String r8 = p509z3.r.f86840F0
            int r9 = r6.f86884F
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86873u0
            int r9 = r6.f86885G
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86874v0
            int r9 = r6.f86886H
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86875w0
            int r9 = r6.f86887I
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86876x0
            int r9 = r6.f86888J
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86877y0
            int r9 = r6.f86889K
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86878z0
            int r9 = r6.f86890L
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86836B0
            int r9 = r6.f86892N
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86837C0
            int r9 = r6.f86893O
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86835A0
            int r9 = r6.f86894P
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86845K0
            java.lang.String r9 = r6.f86896R
            r7.putString(r8, r9)
            java.lang.String r8 = p509z3.r.f86844J0
            java.lang.String r9 = r6.f86897S
            r7.putString(r8, r9)
            java.lang.String r8 = p509z3.r.f86846L0
            java.lang.String r9 = r6.f86895Q
            r7.putString(r8, r9)
            java.lang.String r8 = p509z3.r.f86847M0
            int r9 = r6.f86898T
            r7.putInt(r8, r9)
            java.lang.String r8 = p509z3.r.f86848N0
            java.lang.String r9 = r6.f86899U
            r7.putString(r8, r9)
            java.lang.String r8 = p509z3.r.f86849O0
            boolean r6 = r6.f86900V
            r7.putBoolean(r8, r6)
            r1.add(r7)
            int r5 = r5 + 1
            goto L10
        L1e8:
            java.lang.String r2 = p509z3.N.f86548f
            r0.putParcelableArrayList(r2, r1)
            java.lang.String r1 = p509z3.N.f86549g
            java.lang.String r14 = r14.f86551b
            r0.putString(r1, r14)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L27
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<z3.N> r3 = p509z3.N.class
            if (r3 == r2) goto L10
            goto L27
        L10:
            z3.N r5 = (p509z3.N) r5
            java.lang.String r2 = r4.f86551b
            java.lang.String r3 = r5.f86551b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L27
            z3.r[] r4 = r4.f86553d
            z3.r[] r5 = r5.f86553d
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f86554e
            if (r0 != 0) goto L17
            java.lang.String r0 = r3.f86551b
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            z3.r[] r1 = r3.f86553d
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            r3.f86554e = r1
        L17:
            int r3 = r3.f86554e
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f86551b
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            z3.r[] r2 = r2.f86553d
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
