package p057cb;

/* JADX INFO: renamed from: cb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3154c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f36942a = null;

    /* JADX INFO: renamed from: cb.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p057cb.C3154c.a f36943a = null;

        static {
                cb.c$a r0 = new cb.c$a
                r0.<init>()
                p057cb.C3154c.a.f36943a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
                r26 = this;
                r0 = r27
                U.d r0 = (U.InterfaceC2404d) r0
                r1 = r28
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                r2 = r29
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.String r3 = "$this$item"
                kotlin.jvm.internal.l.g(r0, r3)
                r0 = r2 & 17
                r2 = 16
                if (r0 != r2) goto L26
                boolean r0 = r1.j()
                if (r0 != 0) goto L22
                goto L26
            L22:
                r1.I()
                goto L7f
            L26:
                r0 = 2132019827(0x7f140a73, float:1.9678E38)
                java.lang.String r0 = O1.q.s(r1, r0)
                z0.E1 r2 = Rb.n.f17010e
                java.lang.Object r2 = r1.y(r2)
                bc.g r2 = (p036bc.g) r2
                g8.a r2 = r2.l
                z1.X r21 = r2.d(r1)
                z0.E1 r2 = Rb.n.f17009d
                java.lang.Object r2 = r1.y(r2)
                bc.a r2 = (p036bc.a) r2
                long r3 = r2.f35667z
                O0.i$a r2 = O0.i.a.f14365a
                r5 = 1065353216(0x3f800000, float:1.0)
                O0.i r2 = S.C2062f1.e(r2, r5)
                r5 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r5 = E1.M.f(r1, r5)
                O0.i r2 = S.O0.f(r2, r5)
                K1.h r13 = new K1.h
                r5 = 3
                r13.<init>(r5)
                r24 = 0
                r25 = 130040(0x1fbf8, float:1.82225E-40)
                r5 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r12 = 0
                r14 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r23 = 0
                r22 = r1
                r1 = r0
                p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            L7f:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            cb.c$a r0 = p057cb.C3154c.a.f36943a
            H0.h r1 = new H0.h
            r2 = 1548645183(0x5c4e733f, float:2.3244224E17)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p057cb.C3154c.f36942a = r1
            return
    }
}
