package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86334a = null;

        static {
                O1.n[] r0 = O1.n.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O1.n r1 = O1.n.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O1.n r1 = O1.n.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                z1.Y.a.f86334a = r0
                return
        }
    }

    public static final p507z1.X a(p507z1.X r30, O1.n r31) {
            r0 = r30
            z1.X r1 = new z1.X
            z1.L r2 = r0.f86331a
            K1.k r3 = p507z1.M.f86299d
            K1.k r3 = r2.f86281a
            Sa.e r4 = new Sa.e
            r5 = 6
            r4.<init>(r5)
            K1.k r7 = r3.b(r4)
            O1.r[] r3 = O1.p.f14408b
            long r3 = r2.f86282b
            r26 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r5 = r3 & r26
            r28 = 0
            int r5 = (r5 > r28 ? 1 : (r5 == r28 ? 0 : -1))
            if (r5 != 0) goto L27
            long r3 = p507z1.M.f86296a
        L27:
            r8 = r3
            D1.p r3 = r2.f86283c
            if (r3 != 0) goto L2e
            D1.p r3 = D1.p.f2517d
        L2e:
            r10 = r3
            D1.n r3 = r2.f86284d
            if (r3 == 0) goto L36
            int r3 = r3.f2513a
            goto L37
        L36:
            r3 = 0
        L37:
            D1.n r11 = new D1.n
            r11.<init>(r3)
            D1.o r3 = r2.f86285e
            if (r3 == 0) goto L43
            int r3 = r3.f2514a
            goto L46
        L43:
            r3 = 65535(0xffff, float:9.1834E-41)
        L46:
            D1.o r12 = new D1.o
            r12.<init>(r3)
            D1.f r3 = r2.f86286f
            if (r3 != 0) goto L51
            D1.d r3 = D1.f.f2496a
        L51:
            r13 = r3
            java.lang.String r3 = r2.f86287g
            if (r3 != 0) goto L58
            java.lang.String r3 = ""
        L58:
            r14 = r3
            long r3 = r2.f86288h
            long r5 = r3 & r26
            int r5 = (r5 > r28 ? 1 : (r5 == r28 ? 0 : -1))
            if (r5 != 0) goto L63
            long r3 = p507z1.M.f86297b
        L63:
            r15 = r3
            r3 = 0
            K1.a r4 = r2.f86289i
            if (r4 == 0) goto L6c
            float r4 = r4.f9856a
            goto L6d
        L6c:
            r4 = r3
        L6d:
            boolean r5 = java.lang.Float.isNaN(r4)
            if (r5 == 0) goto L74
            goto L75
        L74:
            r3 = r4
        L75:
            K1.a r4 = new K1.a
            r4.<init>(r3)
            K1.l r3 = r2.f86290j
            if (r3 != 0) goto L80
            K1.l r3 = K1.l.f9881c
        L80:
            r18 = r3
            G1.c r3 = r2.f86291k
            if (r3 != 0) goto L8e
            G1.c r3 = G1.c.f4537c
            G1.a r3 = G1.d.f4540a
            G1.c r3 = r3.a()
        L8e:
            r19 = r3
            r20 = 16
            long r5 = r2.l
            int r3 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r3 == 0) goto L9b
        L98:
            r20 = r5
            goto L9e
        L9b:
            long r5 = p507z1.M.f86298c
            goto L98
        L9e:
            K1.i r3 = r2.f86292m
            if (r3 != 0) goto La4
            K1.i r3 = K1.i.f9875b
        La4:
            r22 = r3
            V0.e0 r3 = r2.f86293n
            if (r3 != 0) goto Lac
            V0.e0 r3 = V0.e0.f23245d
        Lac:
            r23 = r3
            X0.f r3 = r2.f86295p
            if (r3 != 0) goto Lb4
            X0.i r3 = X0.i.f25382a
        Lb4:
            r25 = r3
            z1.L r6 = new z1.L
            z1.C r2 = r2.f86294o
            r24 = r2
            r17 = r4
            r6.<init>(r7, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25)
            int r2 = p507z1.C7037z.f86430b
            z1.y r7 = new z1.y
            z1.y r2 = r0.f86332b
            int r3 = r2.f86420a
            r4 = 5
            if (r3 != 0) goto Lce
            r8 = r4
            goto Lcf
        Lce:
            r8 = r3
        Lcf:
            r3 = 3
            r5 = 1
            int r9 = r2.f86421b
            r10 = 2
            if (r9 != r3) goto Lec
            int[] r3 = z1.Y.a.f86334a
            int r9 = r31.ordinal()
            r3 = r3[r9]
            if (r3 == r5) goto Lea
            if (r3 != r10) goto Le4
        Le2:
            r9 = r4
            goto L103
        Le4:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lea:
            r4 = 4
            goto Le2
        Lec:
            if (r9 != 0) goto L103
            int[] r3 = z1.Y.a.f86334a
            int r4 = r31.ordinal()
            r3 = r3[r4]
            if (r3 == r5) goto L102
            if (r3 != r10) goto Lfc
            r9 = r10
            goto L103
        Lfc:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L102:
            r9 = r5
        L103:
            long r3 = r2.f86422c
            long r10 = r3 & r26
            int r10 = (r10 > r28 ? 1 : (r10 == r28 ? 0 : -1))
            if (r10 != 0) goto L10d
            long r3 = p507z1.C7037z.f86429a
        L10d:
            r10 = r3
            K1.m r3 = r2.f86423d
            if (r3 != 0) goto L114
            K1.m r3 = K1.m.f9884c
        L114:
            r12 = r3
            int r3 = r2.f86426g
            if (r3 != 0) goto L11b
            int r3 = K1.e.f9861b
        L11b:
            r15 = r3
            int r3 = r2.f86427h
            if (r3 != 0) goto L123
            r16 = r5
            goto L125
        L123:
            r16 = r3
        L125:
            K1.n r3 = r2.f86428i
            if (r3 != 0) goto L12b
            K1.n r3 = K1.n.f9887c
        L12b:
            r17 = r3
            z1.B r13 = r2.f86424e
            K1.f r14 = r2.f86425f
            r7.<init>(r8, r9, r10, r12, r13, r14, r15, r16, r17)
            z1.D r0 = r0.f86333c
            r1.<init>(r6, r7, r0)
            return r1
    }
}
