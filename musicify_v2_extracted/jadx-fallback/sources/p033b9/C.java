package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f35404a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b9.C.a f35405a = null;

        static {
                b9.C$a r0 = new b9.C$a
                r0.<init>()
                b9.C.a.f35405a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r26
                z0.n r0 = (p506z0.InterfaceC6988n) r0
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1c
                boolean r1 = r0.j()
                if (r1 != 0) goto L18
                goto L1c
            L18:
                r0.I()
                goto L57
            L1c:
                z0.E1 r1 = Rb.n.f17010e
                java.lang.Object r1 = r0.y(r1)
                bc.g r1 = (p036bc.g) r1
                g8.a r1 = r1.l
                z1.X r20 = r1.d(r0)
                z0.E1 r1 = Rb.n.f17009d
                java.lang.Object r1 = r0.y(r1)
                bc.a r1 = (p036bc.a) r1
                long r2 = r1.f35614A
                r23 = 0
                r24 = 131066(0x1fffa, float:1.83663E-40)
                r21 = r0
                java.lang.String r0 = "@icloud.com"
                r1 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r22 = 6
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            L57:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            b9.C$a r0 = b9.C.a.f35405a
            H0.h r1 = new H0.h
            r2 = -559303913(0xffffffffdea9b317, float:-6.1140714E18)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p033b9.C.f35404a = r1
            return
    }
}
