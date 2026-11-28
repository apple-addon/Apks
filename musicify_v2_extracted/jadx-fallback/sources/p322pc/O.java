package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<p135g3.z, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.Intent f68401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p263mc.InterfaceC5482a f68402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f68403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f68404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f68405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f68406f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f68407g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f68408h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f68409j;

        public a(android.content.Intent r1, p263mc.InterfaceC5482a r2, float r3, float r4, java.lang.String r5, java.lang.String r6, p506z0.InterfaceC7000t0 r7, p506z0.InterfaceC7000t0 r8, android.content.Context r9) {
                r0 = this;
                r0.<init>()
                r0.f68401a = r1
                r0.f68402b = r2
                r0.f68403c = r3
                r0.f68404d = r4
                r0.f68405e = r5
                r0.f68406f = r6
                r0.f68407g = r7
                r0.f68408h = r8
                r0.f68409j = r9
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p135g3.z r17, p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
                r16 = this;
                r0 = r16
                r1 = r17
                g3.z r1 = (p135g3.z) r1
                r6 = r18
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                r2 = r19
                java.lang.Number r2 = (java.lang.Number) r2
                r2.intValue()
                java.lang.String r2 = "$this$Row"
                kotlin.jvm.internal.l.g(r1, r2)
                X2.s$a r1 = X2.s.a.f25535a
                X2.s r1 = p135g3.B.c(r1)
                X2.s r1 = p135g3.B.g(r1)
                float r2 = p302oc.b.f67342k
                X2.s r1 = Z2.H.a(r1, r2)
                android.content.Intent r2 = r0.f68401a
                a3.m r2 = p005a3.n.a(r2)
                X2.s r7 = G4.L.b(r1, r2)
                float r8 = p302oc.b.f67344n
                r9 = 0
                r12 = 14
                r10 = 0
                r11 = 0
                X2.s r2 = p135g3.t.d(r7, r8, r9, r10, r11, r12)
                pc.N r7 = new pc.N
                z0.t0 r14 = r0.f68408h
                android.content.Context r15 = r0.f68409j
                mc.a r8 = r0.f68402b
                float r9 = r0.f68403c
                float r10 = r0.f68404d
                java.lang.String r11 = r0.f68405e
                java.lang.String r12 = r0.f68406f
                z0.t0 r13 = r0.f68407g
                r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
                r0 = 1060667263(0x3f387f7f, float:0.72069544)
                r1 = 1
                H0.h r5 = H0.i.c(r0, r1, r7, r6)
                r7 = 3072(0xc00, float:4.305E-42)
                r8 = 2
                r3 = 0
                r4 = 1
                p135g3.y.a(r2, r3, r4, r5, r6, r7, r8)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(p263mc.InterfaceC5482a r19, float r20, boolean r21, p506z0.InterfaceC6988n r22, int r23, int r24) {
            r1 = r19
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 70231623(0x42fa647, float:2.0647502E-36)
            r2 = r22
            z0.q r10 = r2.i(r0)
            r0 = r23 & 6
            r2 = 2
            if (r0 != 0) goto L2a
            r0 = r23 & 8
            if (r0 != 0) goto L1e
            boolean r0 = r10.O(r1)
            goto L22
        L1e:
            boolean r0 = r10.C(r1)
        L22:
            if (r0 == 0) goto L26
            r0 = 4
            goto L27
        L26:
            r0 = r2
        L27:
            r0 = r23 | r0
            goto L2c
        L2a:
            r0 = r23
        L2c:
            r3 = r24 & 2
            if (r3 == 0) goto L35
            r0 = r0 | 48
        L32:
            r4 = r20
            goto L47
        L35:
            r4 = r23 & 48
            if (r4 != 0) goto L32
            r4 = r20
            boolean r5 = r10.d(r4)
            if (r5 == 0) goto L44
            r5 = 32
            goto L46
        L44:
            r5 = 16
        L46:
            r0 = r0 | r5
        L47:
            r0 = r0 | 384(0x180, float:5.38E-43)
            r0 = r0 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r0 != r5) goto L5f
            boolean r0 = r10.j()
            if (r0 != 0) goto L56
            goto L5f
        L56:
            r10.I()
            r3 = r21
            r2 = r4
            r5 = r10
            goto L132
        L5f:
            if (r3 == 0) goto L65
            float r0 = p302oc.b.f67353x
            r11 = r0
            goto L66
        L65:
            r11 = r4
        L66:
            z0.E1 r0 = X2.j.f25517b
            java.lang.Object r3 = r10.y(r0)
            r9 = r3
            android.content.Context r9 = (android.content.Context) r9
            java.lang.Object r0 = r10.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r3 = r0.fontScale
            z0.E1 r0 = X2.j.f25516a
            java.lang.Object r0 = r10.y(r0)
            O1.h r0 = (O1.h) r0
            long r4 = r0.f14399a
            float r0 = O1.h.c(r4)
            float r4 = p302oc.b.f67340i
            int r0 = O1.f.a(r0, r4)
            r12 = 1
            if (r0 > 0) goto L98
            r0 = r12
            goto L99
        L98:
            r0 = 0
        L99:
            double r4 = (double) r3
            r6 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 < 0) goto La6
            if (r0 == 0) goto La6
            float r0 = p302oc.b.f67355z
        La4:
            r4 = r0
            goto Lba
        La6:
            r6 = 4607857958744122982(0x3ff2666666666666, double:1.15)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto Lb4
            if (r0 == 0) goto Lb4
            float r0 = p302oc.b.f67353x
            goto La4
        Lb4:
            if (r4 <= 0) goto Lb9
            float r0 = p302oc.b.f67354y
            goto La4
        Lb9:
            r4 = r11
        Lba:
            mc.O r0 = p263mc.O.f65263a
            r0.getClass()
            Qj.l0 r5 = p263mc.O.f65273k
            z0.t0 r8 = C4.f.c(r5, r10)
            Qj.l0 r5 = p263mc.O.f65274m
            z0.t0 r7 = C4.f.c(r5, r10)
            boolean r5 = r1 instanceof p263mc.x
            r6 = 0
            if (r5 == 0) goto Ld4
            r5 = r1
            mc.x r5 = (p263mc.x) r5
            goto Ld5
        Ld4:
            r5 = r6
        Ld5:
            if (r5 == 0) goto Ldc
            java.lang.String r5 = r5.getSubtitle()
            goto Ldd
        Ldc:
            r5 = r6
        Ldd:
            boolean r13 = r1 instanceof p263mc.InterfaceC5503w
            if (r13 == 0) goto Le5
            r13 = r1
            mc.w r13 = (p263mc.InterfaceC5503w) r13
            goto Le6
        Le5:
            r13 = r6
        Le6:
            if (r13 == 0) goto Lec
            java.lang.String r6 = r13.getCaption()
        Lec:
            boolean r13 = r1 instanceof p263mc.E
            if (r13 == 0) goto Lf5
            android.content.Intent r0 = p263mc.O.g(r9)
            goto Lfd
        Lf5:
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r1.a()
            android.content.Intent r0 = p263mc.O.f(r0, r13, r2)
        Lfd:
            X2.s$a r2 = X2.s.a.f25535a
            X2.s r2 = p135g3.B.c(r2)
            X2.s r13 = p135g3.B.g(r2)
            float r14 = p302oc.b.f67343m
            r15 = 0
            r17 = 0
            r18 = 10
            r16 = r14
            X2.s r13 = p135g3.t.d(r13, r14, r15, r16, r17, r18)
            r1 = r0
            pc.O$a r0 = new pc.O$a
            r2 = r6
            r6 = r5
            r5 = r2
            r2 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = 209738595(0xc805b63, float:1.9776524E-31)
            H0.h r4 = H0.i.c(r1, r12, r0, r10)
            r2 = 0
            r3 = 0
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 6
            r5 = r10
            r1 = r13
            p135g3.y.a(r1, r2, r3, r4, r5, r6, r7)
            r2 = r11
            r3 = r12
        L132:
            z0.S0 r6 = r5.a0()
            if (r6 == 0) goto L145
            pc.J r0 = new pc.J
            r1 = r19
            r4 = r23
            r5 = r24
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L145:
            return
    }
}
