package p378s7;

/* JADX INFO: renamed from: s7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6287f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f75361a = null;

    /* JADX INFO: renamed from: s7.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p378s7.C6287f.a f75362a = null;

        static {
                s7.f$a r0 = new s7.f$a
                r0.<init>()
                p378s7.C6287f.a.f75362a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(java.lang.String r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                java.lang.String r9 = (java.lang.String) r9
                r5 = r10
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r11 = (java.lang.Number) r11
                int r8 = r11.intValue()
                java.lang.String r10 = "it"
                kotlin.jvm.internal.l.g(r9, r10)
                r8 = r8 & 17
                r9 = 16
                if (r8 != r9) goto L21
                boolean r8 = r5.j()
                if (r8 != 0) goto L1d
                goto L21
            L1d:
                r5.I()
                goto L3c
            L21:
                r8 = 2131232770(0x7f080802, float:1.8081659E38)
                r9 = 6
                Z0.c r0 = p411u1.c.a(r8, r5, r9)
                z0.E1 r8 = Rb.n.f17009d
                java.lang.Object r8 = r5.y(r8)
                bc.a r8 = (p036bc.a) r8
                long r3 = r8.l
                r6 = 56
                r7 = 4
                java.lang.String r1 = ""
                r2 = 0
                p446w0.R1.b(r0, r1, r2, r3, r5, r6, r7)
            L3c:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            s7.f$a r0 = p378s7.C6287f.a.f75362a
            H0.h r1 = new H0.h
            r2 = 1873220227(0x6fa71283, float:1.0341275E29)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p378s7.C6287f.f75361a = r1
            return
    }
}
