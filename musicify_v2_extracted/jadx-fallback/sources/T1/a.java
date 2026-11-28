package T1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Tf.e {
    public static void a(java.lang.StringBuilder r0, java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r11) {
            r10 = this;
            android.os.Bundle r11 = (android.os.Bundle) r11
            z3.r r10 = p509z3.r.f86850X
            z3.r$a r10 = new z3.r$a
            r10.<init>()
            if (r11 == 0) goto L16
            java.lang.Class<C3.h> r0 = C3.C0990h.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            int r1 = C3.d0.f1720a
            r11.setClassLoader(r0)
        L16:
            java.lang.String r0 = p509z3.r.f86851Y
            java.lang.String r0 = r11.getString(r0)
            z3.r r1 = p509z3.r.f86850X
            java.lang.String r2 = r1.f86902a
            if (r0 == 0) goto L23
            goto L24
        L23:
            r0 = r2
        L24:
            r10.f86947a = r0
            java.lang.String r0 = p509z3.r.f86852Z
            java.lang.String r0 = r11.getString(r0)
            if (r0 == 0) goto L2f
            goto L31
        L2f:
            java.lang.String r0 = r1.f86903b
        L31:
            r10.f86948b = r0
            java.lang.String r0 = p509z3.r.f86838D0
            java.util.ArrayList r0 = r11.getParcelableArrayList(r0)
            r2 = 0
            if (r0 != 0) goto L3f
            Uf.l0 r0 = Uf.l0.f22820e
            goto L74
        L3f:
            Uf.E$b r3 = Uf.E.f22670b
            Uf.E$a r3 = new Uf.E$a
            r3.<init>()
            r4 = r2
        L47:
            int r5 = r0.size()
            if (r4 >= r5) goto L70
            java.lang.Object r5 = r0.get(r4)
            android.os.Bundle r5 = (android.os.Bundle) r5
            r5.getClass()
            z3.v r6 = new z3.v
            java.lang.String r7 = p509z3.C7058v.f86979c
            java.lang.String r7 = r5.getString(r7)
            java.lang.String r8 = p509z3.C7058v.f86980d
            java.lang.String r5 = r5.getString(r8)
            r5.getClass()
            r6.<init>(r7, r5)
            r3.c(r6)
            int r4 = r4 + 1
            goto L47
        L70:
            Uf.l0 r0 = r3.g()
        L74:
            Uf.E r0 = Uf.E.y(r0)
            r10.f86949c = r0
            java.lang.String r0 = p509z3.r.f86853a0
            java.lang.String r0 = r11.getString(r0)
            if (r0 == 0) goto L83
            goto L85
        L83:
            java.lang.String r0 = r1.f86905d
        L85:
            r10.f86950d = r0
            java.lang.String r0 = p509z3.r.f86854b0
            int r3 = r1.f86906e
            int r0 = r11.getInt(r0, r3)
            r10.f86951e = r0
            java.lang.String r0 = p509z3.r.f86855c0
            int r3 = r1.f86907f
            int r0 = r11.getInt(r0, r3)
            r10.f86952f = r0
            java.lang.String r0 = p509z3.r.f86839E0
            int r3 = r1.f86908g
            int r0 = r11.getInt(r0, r3)
            r10.f86953g = r0
            java.lang.String r0 = p509z3.r.f86856d0
            int r3 = r1.f86909h
            int r0 = r11.getInt(r0, r3)
            r10.f86954h = r0
            java.lang.String r0 = p509z3.r.f86857e0
            int r3 = r1.f86910i
            int r0 = r11.getInt(r0, r3)
            r10.f86955i = r0
            java.lang.String r0 = p509z3.r.f86858f0
            java.lang.String r0 = r11.getString(r0)
            if (r0 == 0) goto Lc2
            goto Lc4
        Lc2:
            java.lang.String r0 = r1.f86912k
        Lc4:
            r10.f86956j = r0
            java.lang.String r0 = p509z3.r.f86843I0
            java.lang.String r0 = r11.getString(r0)
            if (r0 == 0) goto Lcf
            goto Ld1
        Lcf:
            java.lang.String r0 = r1.f86913m
        Ld1:
            r10.l = r0
            java.lang.String r0 = p509z3.r.f86859g0
            java.lang.String r0 = r11.getString(r0)
            if (r0 == 0) goto Ldc
            goto Lde
        Ldc:
            java.lang.String r0 = r1.f86914n
        Lde:
            java.lang.String r0 = p509z3.A.n(r0)
            r10.f86958m = r0
            java.lang.String r0 = p509z3.r.f86860h0
            java.lang.String r0 = r11.getString(r0)
            if (r0 == 0) goto Led
            goto Lef
        Led:
            java.lang.String r0 = r1.f86915o
        Lef:
            java.lang.String r0 = p509z3.A.n(r0)
            r10.f86959n = r0
            java.lang.String r0 = p509z3.r.f86861i0
            int r3 = r1.f86916p
            int r0 = r11.getInt(r0, r3)
            r10.f86960o = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L104:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = p509z3.r.f86862j0
            r3.append(r4)
            java.lang.String r4 = "_"
            r3.append(r4)
            r4 = 36
            java.lang.String r4 = java.lang.Integer.toString(r2, r4)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            byte[] r3 = r11.getByteArray(r3)
            if (r3 != 0) goto L266
            r10.f86962q = r0
            java.lang.String r0 = p509z3.r.f86863k0
            android.os.Parcelable r0 = r11.getParcelable(r0)
            z3.p r0 = (p509z3.C7053p) r0
            r10.f86963r = r0
            java.lang.String r0 = p509z3.r.f86864l0
            long r2 = r1.f86920t
            long r2 = r11.getLong(r0, r2)
            r10.f86964s = r2
            java.lang.String r0 = p509z3.r.f86865m0
            int r2 = r1.f86922v
            int r0 = r11.getInt(r0, r2)
            r10.f86966u = r0
            java.lang.String r0 = p509z3.r.f86866n0
            int r2 = r1.w
            int r0 = r11.getInt(r0, r2)
            r10.f86967v = r0
            java.lang.String r0 = p509z3.r.f86841G0
            int r2 = r1.f86923x
            int r0 = r11.getInt(r0, r2)
            r10.w = r0
            java.lang.String r0 = p509z3.r.f86842H0
            int r2 = r1.f86924y
            int r0 = r11.getInt(r0, r2)
            r10.f86968x = r0
            java.lang.String r0 = p509z3.r.f86867o0
            float r2 = r1.f86925z
            float r0 = r11.getFloat(r0, r2)
            r10.f86969y = r0
            java.lang.String r0 = p509z3.r.f86868p0
            int r2 = r1.f86879A
            int r0 = r11.getInt(r0, r2)
            r10.f86970z = r0
            java.lang.String r0 = p509z3.r.f86869q0
            float r2 = r1.f86880B
            float r0 = r11.getFloat(r0, r2)
            r10.f86926A = r0
            java.lang.String r0 = p509z3.r.f86870r0
            byte[] r0 = r11.getByteArray(r0)
            r10.f86927B = r0
            java.lang.String r0 = p509z3.r.f86871s0
            int r2 = r1.f86882D
            int r0 = r11.getInt(r0, r2)
            r10.f86928C = r0
            java.lang.String r0 = p509z3.r.f86840F0
            int r2 = r1.f86884F
            int r0 = r11.getInt(r0, r2)
            r10.f86930E = r0
            java.lang.String r0 = p509z3.r.f86872t0
            android.os.Bundle r0 = r11.getBundle(r0)
            if (r0 == 0) goto L1d6
            z3.l r2 = new z3.l
            java.lang.String r3 = p509z3.C7049l.f86772i
            r4 = -1
            int r3 = r0.getInt(r3, r4)
            java.lang.String r5 = p509z3.C7049l.f86773j
            int r5 = r0.getInt(r5, r4)
            java.lang.String r6 = p509z3.C7049l.f86774k
            int r6 = r0.getInt(r6, r4)
            java.lang.String r7 = p509z3.C7049l.l
            byte[] r8 = r0.getByteArray(r7)
            java.lang.String r7 = p509z3.C7049l.f86775m
            int r7 = r0.getInt(r7, r4)
            java.lang.String r9 = p509z3.C7049l.f86776n
            int r0 = r0.getInt(r9, r4)
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r10.f86929D = r2
        L1d6:
            java.lang.String r0 = p509z3.r.f86873u0
            int r2 = r1.f86885G
            int r0 = r11.getInt(r0, r2)
            r10.f86931F = r0
            java.lang.String r0 = p509z3.r.f86874v0
            int r2 = r1.f86886H
            int r0 = r11.getInt(r0, r2)
            r10.f86932G = r0
            java.lang.String r0 = p509z3.r.f86875w0
            int r2 = r1.f86887I
            int r0 = r11.getInt(r0, r2)
            r10.f86933H = r0
            java.lang.String r0 = p509z3.r.f86876x0
            int r2 = r1.f86888J
            int r0 = r11.getInt(r0, r2)
            r10.f86934I = r0
            java.lang.String r0 = p509z3.r.f86877y0
            int r2 = r1.f86889K
            int r0 = r11.getInt(r0, r2)
            r10.f86935J = r0
            java.lang.String r0 = p509z3.r.f86878z0
            int r2 = r1.f86890L
            int r0 = r11.getInt(r0, r2)
            r10.f86936K = r0
            java.lang.String r0 = p509z3.r.f86836B0
            int r2 = r1.f86892N
            int r0 = r11.getInt(r0, r2)
            r10.f86938M = r0
            java.lang.String r0 = p509z3.r.f86837C0
            int r2 = r1.f86893O
            int r0 = r11.getInt(r0, r2)
            r10.f86939N = r0
            java.lang.String r0 = p509z3.r.f86835A0
            int r1 = r1.f86894P
            int r0 = r11.getInt(r0, r1)
            r10.f86940O = r0
            java.lang.String r0 = p509z3.r.f86844J0
            java.lang.String r0 = r11.getString(r0)
            r10.f86943R = r0
            java.lang.String r0 = p509z3.r.f86845K0
            java.lang.String r0 = r11.getString(r0)
            r10.f86942Q = r0
            java.lang.String r0 = p509z3.r.f86846L0
            java.lang.String r0 = r11.getString(r0)
            r10.f86941P = r0
            java.lang.String r0 = p509z3.r.f86847M0
            int r0 = r11.getInt(r0)
            r10.f86944S = r0
            java.lang.String r0 = p509z3.r.f86848N0
            java.lang.String r0 = r11.getString(r0)
            r10.f86945T = r0
            java.lang.String r0 = p509z3.r.f86849O0
            boolean r11 = r11.getBoolean(r0)
            r10.f86946U = r11
            z3.r r11 = new z3.r
            r11.<init>(r10)
            return r11
        L266:
            r0.add(r3)
            int r2 = r2 + 1
            goto L104
    }
}
