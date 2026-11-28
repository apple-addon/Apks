package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f77603a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f77604b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final H0.h f77605c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<p135g3.z, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final vc.c.a f77606a = null;

        static {
                vc.c$a r0 = new vc.c$a
                r0.<init>()
                vc.c.a.f77606a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p135g3.z r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                g3.z r9 = (p135g3.z) r9
                r4 = r10
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r11 = (java.lang.Number) r11
                r11.intValue()
                java.lang.String r8 = "$this$Row"
                kotlin.jvm.internal.l.g(r9, r8)
                X2.s$a r8 = X2.s.a.f25535a
                X2.s r10 = p135g3.B.a(r8)
                X2.s r10 = r9.a(r10)
                X2.s r11 = p135g3.B.c(r8)
                X2.s r11 = p135g3.B.g(r11)
                X2.s r0 = r9.a(r11)
                vc.a r11 = new vc.a
                r11.<init>(r10)
                r1 = -1889527660(0xffffffff8f601894, float:-1.1048786E-29)
                r7 = 1
                H0.h r3 = H0.i.c(r1, r7, r11, r4)
                r5 = 3072(0xc00, float:4.305E-42)
                r6 = 6
                r1 = 0
                r2 = 0
                p135g3.j.a(r0, r1, r2, r3, r4, r5, r6)
                X2.s r8 = p135g3.B.c(r8)
                X2.s r8 = p135g3.B.g(r8)
                X2.s r0 = r9.a(r8)
                vc.b r8 = new vc.b
                r8.<init>(r10)
                r9 = 1140043709(0x43f3afbd, float:487.37296)
                H0.h r3 = H0.i.c(r9, r7, r8, r4)
                p135g3.j.a(r0, r1, r2, r3, r4, r5, r6)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final vc.c.b f77607a = null;

        static {
                vc.c$b r0 = new vc.c$b
                r0.<init>()
                vc.c.b.f77607a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(java.lang.Integer r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                r1.intValue()
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                r0 = r0 & 17
                r1 = 16
                if (r0 != r1) goto L1e
                boolean r0 = r2.j()
                if (r0 != 0) goto L1a
                goto L1e
            L1a:
                r2.I()
                goto L23
            L1e:
                r0 = 0
                r1 = 0
                p322pc.C5711o.a(r0, r2, r1)
            L23:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: vc.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0854c implements p308oi.q<p263mc.InterfaceC5482a, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p439vc.c.C0854c f77608a = null;

        static {
                vc.c$c r0 = new vc.c$c
                r0.<init>()
                p439vc.c.C0854c.f77608a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p263mc.InterfaceC5482a r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                r0 = r7
                mc.a r0 = (p263mc.InterfaceC5482a) r0
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r6 = r9.intValue()
                java.lang.String r7 = "item"
                kotlin.jvm.internal.l.g(r0, r7)
                r7 = r6 & 6
                if (r7 != 0) goto L28
                r7 = r6 & 8
                if (r7 != 0) goto L1e
                boolean r7 = r3.O(r0)
                goto L22
            L1e:
                boolean r7 = r3.C(r0)
            L22:
                if (r7 == 0) goto L26
                r7 = 4
                goto L27
            L26:
                r7 = 2
            L27:
                r6 = r6 | r7
            L28:
                r7 = r6 & 19
                r8 = 18
                if (r7 != r8) goto L39
                boolean r7 = r3.j()
                if (r7 != 0) goto L35
                goto L39
            L35:
                r3.I()
                goto L44
            L39:
                float r1 = p302oc.b.f67354y
                r6 = r6 & 14
                r4 = r6 | 48
                r5 = 4
                r2 = 0
                p322pc.O.a(r0, r1, r2, r3, r4, r5)
            L44:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            vc.c$a r0 = vc.c.a.f77606a
            H0.h r1 = new H0.h
            r2 = 1460369482(0x570b784a, float:1.5334875E14)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p439vc.c.f77603a = r1
            vc.c$b r0 = vc.c.b.f77607a
            H0.h r1 = new H0.h
            r2 = -1272031251(0xffffffffb42e57ed, float:-1.6237E-7)
            r1.<init>(r2, r0, r3)
            p439vc.c.f77604b = r1
            vc.c$c r0 = p439vc.c.C0854c.f77608a
            H0.h r1 = new H0.h
            r2 = -705179633(0xffffffffd5f7d00f, float:-3.4059122E13)
            r1.<init>(r2, r0, r3)
            p439vc.c.f77605c = r1
            return
    }
}
