package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K4.g.b f8686a = null;

    static {
            K4.g$b r0 = new K4.g$b
            java.lang.String r1 = "androidx.media3.session.MediaLibraryService"
            r2 = 0
            r0.<init>(r1, r2)
            J4.k4.f8686a = r0
            return
    }

    public static boolean a(J4.u4 r2, J4.u4 r3) {
            z3.F$d r2 = r2.f9050a
            int r0 = r2.f86470b
            z3.F$d r3 = r3.f9050a
            int r1 = r3.f86470b
            if (r0 != r1) goto L1e
            int r0 = r2.f86473e
            int r1 = r3.f86473e
            if (r0 != r1) goto L1e
            int r0 = r2.f86476h
            int r1 = r3.f86476h
            if (r0 != r1) goto L1e
            int r2 = r2.f86477i
            int r3 = r3.f86477i
            if (r2 != r3) goto L1e
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
    }

    public static int b(long r4, long r6) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r3 = 0
            if (r2 == 0) goto L21
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto Lf
            goto L21
        Lf:
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = 100
            if (r0 != 0) goto L18
            return r1
        L18:
            int r4 = C3.d0.R(r4, r6)
            int r4 = C3.d0.j(r4, r3, r1)
            return r4
        L21:
            return r3
    }

    public static long c(J4.m4 r4, long r5, long r7, long r9) {
            J4.u4 r0 = r4.f8799c
            J4.u4 r1 = J4.u4.l
            boolean r0 = r0.equals(r1)
            J4.u4 r1 = r4.f8799c
            if (r0 != 0) goto L15
            long r2 = r1.f9052c
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 >= 0) goto L13
            goto L15
        L13:
            r7 = 0
            goto L16
        L15:
            r7 = 1
        L16:
            boolean r8 = r4.f8818x
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r8 != 0) goto L2a
            if (r7 != 0) goto L25
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 != 0) goto L30
        L25:
            z3.F$d r4 = r1.f9050a
            long r4 = r4.f86474f
            return r4
        L2a:
            if (r7 != 0) goto L31
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 == 0) goto L31
        L30:
            return r5
        L31:
            int r5 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r5 == 0) goto L36
            goto L3e
        L36:
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r7 = r1.f9052c
            long r9 = r5 - r7
        L3e:
            z3.F$d r5 = r1.f9050a
            long r5 = r5.f86474f
            float r7 = (float) r9
            z3.E r4 = r4.f8803g
            float r4 = r4.f86454a
            float r7 = r7 * r4
            long r7 = (long) r7
            long r5 = r5 + r7
            long r7 = r1.f9053d
            int r4 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r4 == 0) goto L55
            long r4 = java.lang.Math.min(r5, r7)
            return r4
        L55:
            return r5
    }

    public static z3.F.a d(z3.F.a r6, z3.F.a r7) {
            if (r6 == 0) goto L40
            if (r7 != 0) goto L5
            goto L40
        L5:
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            r1 = 0
            r2 = r1
        Lc:
            z3.q r3 = r6.f86459a
            android.util.SparseBooleanArray r4 = r3.f86832a
            int r4 = r4.size()
            r5 = 1
            if (r2 >= r4) goto L30
            int r4 = r3.b(r2)
            boolean r4 = r7.a(r4)
            if (r4 == 0) goto L2d
            int r3 = r3.b(r2)
            r4 = 0
            r4 = r4 ^ r5
            F3.m.y(r4)
            r0.append(r3, r5)
        L2d:
            int r2 = r2 + 1
            goto Lc
        L30:
            z3.F$a r6 = new z3.F$a
            r7 = r1 ^ 1
            F3.m.y(r7)
            z3.q r7 = new z3.q
            r7.<init>(r0)
            r6.<init>(r7)
            return r6
        L40:
            z3.F$a r6 = z3.F.a.f86457b
            return r6
    }

    public static J4.m4 e(J4.m4 r45, J4.m4 r46, J4.m4.a r47, z3.F.a r48, boolean r49, J4.w4 r50) {
            r0 = r45
            r1 = r46
            r2 = r47
            r3 = r48
            r4 = r50
            boolean r5 = r2.f8824a
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L84
            r5 = 17
            boolean r5 = r3.a(r5)
            if (r5 == 0) goto L84
            z3.M r5 = r0.f8806j
            boolean r5 = r5.p()
            z3.M r8 = r0.f8806j
            if (r5 != 0) goto L31
            J4.u4 r5 = r1.f8799c
            z3.F$d r5 = r5.f9050a
            int r5 = r5.f86470b
            int r9 = r8.o()
            if (r5 >= r9) goto L2f
            goto L31
        L2f:
            r5 = r7
            goto L32
        L31:
            r5 = r6
        L32:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Invalid PlayerInfo update, old index: "
            r9.<init>(r10)
            J4.u4 r10 = r0.f8799c
            z3.F$d r10 = r10.f9050a
            int r10 = r10.f86470b
            r9.append(r10)
            java.lang.String r10 = " (count="
            r9.append(r10)
            int r10 = r8.o()
            r9.append(r10)
            java.lang.String r10 = "), new index = "
            r9.append(r10)
            J4.u4 r10 = r1.f8799c
            z3.F$d r10 = r10.f9050a
            int r10 = r10.f86470b
            r9.append(r10)
            java.lang.String r10 = ", sent from "
            r9.append(r10)
            J4.w4$a r10 = r4.f9097a
            java.lang.String r10 = r10.v()
            r9.append(r10)
            java.lang.String r10 = ", interface version="
            r9.append(r10)
            J4.w4$a r4 = r4.f9097a
            int r4 = r4.y()
            r9.append(r4)
            java.lang.String r4 = r9.toString()
            p133g1.c.g(r4, r5)
            J4.m4 r4 = r1.l(r8)
            goto L85
        L84:
            r4 = r1
        L85:
            boolean r2 = r2.f8825b
            if (r2 == 0) goto L97
            r2 = 30
            boolean r2 = r3.a(r2)
            if (r2 == 0) goto L97
            z3.Q r2 = r0.f8795F
            J4.m4 r4 = r4.b(r2)
        L97:
            if (r49 == 0) goto L131
            float r1 = r1.f8809n
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L131
            float r0 = r0.f8810o
            z3.M r1 = r4.f8806j
            boolean r2 = r1.p()
            J4.u4 r11 = r4.f8799c
            if (r2 != 0) goto Lb8
            z3.F$d r2 = r11.f9050a
            int r2 = r2.f86470b
            int r3 = r1.o()
            if (r2 >= r3) goto Lb7
            goto Lb8
        Lb7:
            r6 = r7
        Lb8:
            F3.m.y(r6)
            J4.m4 r8 = new J4.m4
            long r2 = r4.f8793D
            long r5 = r4.f8794E
            z3.D r9 = r4.f8797a
            int r10 = r4.f8798b
            z3.F$d r12 = r4.f8800d
            z3.F$d r13 = r4.f8801e
            int r14 = r4.f8802f
            z3.E r15 = r4.f8803g
            int r7 = r4.f8804h
            r23 = r0
            boolean r0 = r4.f8805i
            r17 = r0
            z3.W r0 = r4.l
            r18 = r0
            int r0 = r4.f8807k
            r20 = r0
            z3.y r0 = r4.f8808m
            r21 = r0
            float r0 = r4.f8809n
            r22 = r0
            z3.f r0 = r4.f8812q
            r24 = r0
            int r0 = r4.f8811p
            r25 = r0
            B3.c r0 = r4.f8813r
            r26 = r0
            z3.o r0 = r4.f8814s
            r27 = r0
            int r0 = r4.f8815t
            r28 = r0
            boolean r0 = r4.f8816u
            r29 = r0
            boolean r0 = r4.f8817v
            r30 = r0
            int r0 = r4.w
            r31 = r0
            int r0 = r4.f8820z
            r32 = r0
            int r0 = r4.f8790A
            r33 = r0
            boolean r0 = r4.f8818x
            r34 = r0
            boolean r0 = r4.f8819y
            r35 = r0
            z3.y r0 = r4.f8791B
            r36 = r0
            r19 = r1
            long r0 = r4.f8792C
            r37 = r0
            z3.Q r0 = r4.f8795F
            z3.P r1 = r4.f8796G
            r43 = r0
            r44 = r1
            r39 = r2
            r41 = r5
            r16 = r7
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r39, r41, r43, r44)
            return r8
        L131:
            return r4
    }

    public static void f(p509z3.F r7, J4.C1452q2.f r8) {
            int r0 = r8.f8963b
            r1 = -1
            r2 = 0
            r3 = 20
            Uf.E<z3.w> r4 = r8.f8962a
            if (r0 != r1) goto L24
            boolean r8 = r7.h(r3)
            if (r8 == 0) goto L14
            r7.j0(r4)
            return
        L14:
            boolean r8 = r4.isEmpty()
            if (r8 != 0) goto L41
            java.lang.Object r8 = r4.get(r2)
            z3.w r8 = (p509z3.C7059w) r8
            r7.S(r8)
            return
        L24:
            boolean r0 = r7.h(r3)
            long r5 = r8.f8964c
            if (r0 == 0) goto L32
            int r8 = r8.f8963b
            r7.T(r4, r8, r5)
            return
        L32:
            boolean r8 = r4.isEmpty()
            if (r8 != 0) goto L41
            java.lang.Object r8 = r4.get(r2)
            z3.w r8 = (p509z3.C7059w) r8
            r7.W(r8, r5)
        L41:
            return
    }

    public static java.util.ArrayList g(java.util.List r7) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.os.Parcel r1 = android.os.Parcel.obtain()
            r2 = 0
            r3 = r2
        Lb:
            int r4 = r7.size()     // Catch: java.lang.Throwable -> L28
            if (r3 >= r4) goto L2a
            java.lang.Object r4 = r7.get(r3)     // Catch: java.lang.Throwable -> L28
            android.os.Parcelable r4 = (android.os.Parcelable) r4     // Catch: java.lang.Throwable -> L28
            r1.writeParcelable(r4, r2)     // Catch: java.lang.Throwable -> L28
            int r5 = r1.dataSize()     // Catch: java.lang.Throwable -> L28
            r6 = 262144(0x40000, float:3.67342E-40)
            if (r5 >= r6) goto L2a
            r0.add(r4)     // Catch: java.lang.Throwable -> L28
            int r3 = r3 + 1
            goto Lb
        L28:
            r7 = move-exception
            goto L2e
        L2a:
            r1.recycle()
            return r0
        L2e:
            r1.recycle()
            throw r7
    }
}
