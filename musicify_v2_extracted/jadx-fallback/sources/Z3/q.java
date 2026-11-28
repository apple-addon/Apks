package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static void a(java.lang.String r0, boolean r1) throws p509z3.B {
            if (r1 == 0) goto L3
            return
        L3:
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
    }

    public static int b(int r1) {
            r0 = 20
            if (r1 == r0) goto L3f
            r0 = 30
            if (r1 == r0) goto L3b
            switch(r1) {
                case 5: goto L37;
                case 6: goto L33;
                case 7: goto L2f;
                case 8: goto L3b;
                case 9: goto L2b;
                case 10: goto L27;
                case 11: goto L24;
                case 12: goto L21;
                default: goto Lb;
            }
        Lb:
            switch(r1) {
                case 14: goto L1d;
                case 15: goto L1a;
                case 16: goto L16;
                case 17: goto L12;
                case 18: goto L33;
                default: goto Le;
            }
        Le:
            r1 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            return r1
        L12:
            r1 = 336000(0x52080, float:4.70836E-40)
            return r1
        L16:
            r1 = 256000(0x3e800, float:3.58732E-40)
            return r1
        L1a:
            r1 = 8000(0x1f40, float:1.121E-41)
            return r1
        L1d:
            r1 = 3062500(0x2ebae4, float:4.291477E-39)
            return r1
        L21:
            r1 = 7000(0x1b58, float:9.809E-42)
            return r1
        L24:
            r1 = 16000(0x3e80, float:2.2421E-41)
            return r1
        L27:
            r1 = 100000(0x186a0, float:1.4013E-40)
            return r1
        L2b:
            r1 = 40000(0x9c40, float:5.6052E-41)
            return r1
        L2f:
            r1 = 192000(0x2ee00, float:2.6905E-40)
            return r1
        L33:
            r1 = 768000(0xbb800, float:1.076197E-39)
            return r1
        L37:
            r1 = 80000(0x13880, float:1.12104E-40)
            return r1
        L3b:
            r1 = 2250000(0x225510, float:3.152922E-39)
            return r1
        L3f:
            r1 = 63750(0xf906, float:8.9333E-41)
            return r1
    }
}
