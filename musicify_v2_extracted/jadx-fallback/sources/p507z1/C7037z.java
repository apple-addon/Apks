package p507z1;

/* JADX INFO: renamed from: z1.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7037z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f86429a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f86430b = 0;

    static {
            O1.r[] r0 = O1.p.f14408b
            long r0 = O1.p.f14409c
            p507z1.C7037z.f86429a = r0
            return
    }

    public static final p507z1.C7036y a(p507z1.C7036y r17, int r18, int r19, long r20, K1.m r22, p507z1.B r23, K1.f r24, int r25, int r26, K1.n r27) {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r27
            r11 = 0
            r13 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            if (r1 != 0) goto L1e
            goto L22
        L1e:
            int r15 = r0.f86420a
            if (r1 != r15) goto L74
        L22:
            O1.r[] r15 = O1.p.f14408b
            long r15 = r3 & r13
            int r15 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            if (r15 != 0) goto L2c
            r15 = r11
            goto L35
        L2c:
            r15 = r11
            long r11 = r0.f86422c
            boolean r11 = O1.p.a(r3, r11)
            if (r11 == 0) goto L75
        L35:
            if (r5 == 0) goto L3f
            K1.m r11 = r0.f86423d
            boolean r11 = r5.equals(r11)
            if (r11 == 0) goto L75
        L3f:
            if (r2 != 0) goto L42
            goto L46
        L42:
            int r11 = r0.f86421b
            if (r2 != r11) goto L75
        L46:
            if (r6 == 0) goto L50
            z1.B r11 = r0.f86424e
            boolean r11 = r6.equals(r11)
            if (r11 == 0) goto L75
        L50:
            if (r7 == 0) goto L5a
            K1.f r11 = r0.f86425f
            boolean r11 = r7.equals(r11)
            if (r11 == 0) goto L75
        L5a:
            if (r8 != 0) goto L5d
            goto L61
        L5d:
            int r11 = r0.f86426g
            if (r8 != r11) goto L75
        L61:
            if (r9 != 0) goto L64
            goto L68
        L64:
            int r11 = r0.f86427h
            if (r9 != r11) goto L75
        L68:
            if (r10 == 0) goto L73
            K1.n r11 = r0.f86428i
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L73
            goto L75
        L73:
            return r0
        L74:
            r15 = r11
        L75:
            O1.r[] r11 = O1.p.f14408b
            long r11 = r3 & r13
            int r11 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r11 != 0) goto L7f
            long r3 = r0.f86422c
        L7f:
            if (r5 != 0) goto L83
            K1.m r5 = r0.f86423d
        L83:
            if (r1 != 0) goto L87
            int r1 = r0.f86420a
        L87:
            if (r2 != 0) goto L8b
            int r2 = r0.f86421b
        L8b:
            z1.B r11 = r0.f86424e
            if (r11 != 0) goto L90
            goto L93
        L90:
            if (r6 != 0) goto L93
            r6 = r11
        L93:
            if (r7 != 0) goto L97
            K1.f r7 = r0.f86425f
        L97:
            if (r8 != 0) goto L9b
            int r8 = r0.f86426g
        L9b:
            if (r9 != 0) goto L9f
            int r9 = r0.f86427h
        L9f:
            if (r10 != 0) goto La4
            K1.n r0 = r0.f86428i
            r10 = r0
        La4:
            z1.y r0 = new z1.y
            r17 = r0
            r18 = r1
            r19 = r2
            r20 = r3
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r17.<init>(r18, r19, r20, r22, r23, r24, r25, r26, r27)
            return r0
    }
}
