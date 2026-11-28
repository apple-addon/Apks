package p457wb;

/* JADX INFO: renamed from: wb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6709b implements p476xb.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Zj.c f82231e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f82232f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f82234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p457wb.f f82235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f82236d;

    /* JADX INFO: renamed from: wb.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {

        /* JADX INFO: renamed from: wb.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final /* synthetic */ class C0871a extends kotlin.jvm.internal.x {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final p457wb.C6709b.a.C0871a f82237a = null;

            static {
                    wb.b$a$a r0 = new wb.b$a$a
                    java.lang.String r1 = "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;"
                    r2 = 1
                    java.lang.Class<ni.a> r3 = p287ni.a.class
                    java.lang.String r4 = "javaClass"
                    r0.<init>(r3, r4, r1, r2)
                    p457wb.C6709b.a.C0871a.f82237a = r0
                    return
            }

            @Override // kotlin.jvm.internal.x, p445vi.n
            public final java.lang.Object get(java.lang.Object r1) {
                    r0 = this;
                    java.lang.Class r0 = r1.getClass()
                    return r0
            }
        }

        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r7) {
                r6 = this;
                bi.x r6 = p042bi.x.f36258a
                com.apple.android.music.storeapi.modelprivate.Headers r0 = r7.getHeaders()     // Catch: java.lang.Exception -> L78
                java.lang.String r1 = "X-Apple-AMD-Action"
                java.lang.String r0 = r0.get(r1)     // Catch: java.lang.Exception -> L78
                com.apple.android.music.storeapi.modelprivate.Headers r1 = r7.getHeaders()     // Catch: java.lang.Exception -> L78
                java.lang.String r2 = "X-Apple-MD-Action"
                java.lang.String r1 = r1.get(r2)     // Catch: java.lang.Exception -> L78
                if (r0 != 0) goto L1a
                r2 = r1
                goto L1b
            L1a:
                r2 = r0
            L1b:
                r3 = 0
                if (r0 == 0) goto L2a
                com.apple.android.music.storeapi.modelprivate.Headers r4 = r7.getHeaders()     // Catch: java.lang.Exception -> L78
                java.lang.String r5 = "X-Apple-AMD-Data"
                java.lang.String r4 = r4.get(r5)     // Catch: java.lang.Exception -> L78
                if (r4 != 0) goto L38
            L2a:
                if (r1 == 0) goto L37
                com.apple.android.music.storeapi.modelprivate.Headers r7 = r7.getHeaders()     // Catch: java.lang.Exception -> L78
                java.lang.String r1 = "X-Apple-MD-Data"
                java.lang.String r4 = r7.get(r1)     // Catch: java.lang.Exception -> L78
                goto L38
            L37:
                r4 = r3
            L38:
                if (r4 == 0) goto L45
                java.nio.charset.Charset r7 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L78
                byte[] r3 = r4.getBytes(r7)     // Catch: java.lang.Exception -> L78
                java.lang.String r7 = "getBytes(...)"
                kotlin.jvm.internal.l.f(r3, r7)     // Catch: java.lang.Exception -> L78
            L45:
                byte[] r7 = com.apple.android.music.storeapi.bplist.e.a(r3)     // Catch: java.lang.Exception -> L78
                if (r0 == 0) goto L54
                int r0 = r0.length()     // Catch: java.lang.Exception -> L78
                if (r0 <= 0) goto L54
                wb.f r0 = p457wb.f.V1_5_Allways     // Catch: java.lang.Exception -> L78
                goto L56
            L54:
                wb.f r0 = p457wb.f.f82253V1     // Catch: java.lang.Exception -> L78
            L56:
                if (r7 == 0) goto L67
                if (r2 == 0) goto L67
                java.util.Objects.toString(r0)     // Catch: java.lang.Exception -> L78
                wb.b r1 = new wb.b     // Catch: java.lang.Exception -> L78
                r1.<init>(r2, r7, r0)     // Catch: java.lang.Exception -> L78
                java.util.List r6 = Bd.c.l(r1)     // Catch: java.lang.Exception -> L78
                return r6
            L67:
                if (r2 == 0) goto L78
                java.util.Objects.toString(r0)     // Catch: java.lang.Exception -> L78
                wb.b r7 = new wb.b     // Catch: java.lang.Exception -> L78
                r1 = 0
                byte[] r1 = new byte[r1]     // Catch: java.lang.Exception -> L78
                r7.<init>(r2, r1, r0)     // Catch: java.lang.Exception -> L78
                java.util.List r6 = Bd.c.l(r7)     // Catch: java.lang.Exception -> L78
            L78:
                return r6
        }
    }

    static {
            Zj.c r0 = Zj.d.a()
            p457wb.C6709b.f82231e = r0
            return
    }

    public C6709b(java.lang.String r2, byte[] r3, p457wb.f r4) {
            r1 = this;
            java.lang.String r0 = "anisetteVersion"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f82233a = r2
            r1.f82234b = r3
            r1.f82235c = r4
            java.lang.Class<wb.b> r2 = p457wb.C6709b.class
            java.lang.String r2 = r2.getSimpleName()
            r1.f82236d = r2
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r7, p150gi.c r8) {
            r6 = this;
            boolean r7 = r8 instanceof p457wb.C6710c
            if (r7 == 0) goto L13
            r7 = r8
            wb.c r7 = (p457wb.C6710c) r7
            int r0 = r7.f82242e
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r7.f82242e = r0
            goto L18
        L13:
            wb.c r7 = new wb.c
            r7.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r7.f82240c
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f82242e
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L4f
            if (r1 == r4) goto L45
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L35
            Zj.a r6 = r7.f82239b
            wb.b r7 = r7.f82238a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L32
            goto L7e
        L32:
            r7 = move-exception
            goto Lb6
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            Zj.a r6 = r7.f82239b
            wb.b r7 = r7.f82238a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L32
            goto L7c
        L45:
            Zj.a r6 = r7.f82239b
            wb.b r1 = r7.f82238a
            p020ai.r.b(r8)
            r8 = r6
            r6 = r1
            goto L61
        L4f:
            p020ai.r.b(r8)
            r7.f82238a = r6
            Zj.c r8 = p457wb.C6709b.f82231e
            r7.f82239b = r8
            r7.f82242e = r4
            java.lang.Object r1 = r8.a(r7)
            if (r1 != r0) goto L61
            goto L99
        L61:
            java.lang.String r1 = r6.f82236d     // Catch: java.lang.Throwable -> L83
            java.lang.String r1 = r6.f82233a
            java.lang.String r4 = "SP"
            boolean r4 = r1.equalsIgnoreCase(r4)     // Catch: java.lang.Throwable -> L83
            if (r4 == 0) goto L85
            r7.f82238a = r6     // Catch: java.lang.Throwable -> L83
            r7.f82239b = r8     // Catch: java.lang.Throwable -> L83
            r7.f82242e = r3     // Catch: java.lang.Throwable -> L83
            java.lang.Object r7 = r6.c(r7)     // Catch: java.lang.Throwable -> L83
            if (r7 != r0) goto L7a
            goto L99
        L7a:
            r7 = r6
            r6 = r8
        L7c:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L32
        L7e:
            r8 = r6
            r6 = r7
            goto La8
        L81:
            r6 = r8
            goto Lb6
        L83:
            r7 = move-exception
            goto L81
        L85:
            java.lang.String r3 = "SM"
            boolean r3 = r1.equalsIgnoreCase(r3)     // Catch: java.lang.Throwable -> L83
            if (r3 == 0) goto L9d
            r7.f82238a = r6     // Catch: java.lang.Throwable -> L83
            r7.f82239b = r8     // Catch: java.lang.Throwable -> L83
            r7.f82242e = r2     // Catch: java.lang.Throwable -> L83
            java.lang.Object r7 = r6.d(r7)     // Catch: java.lang.Throwable -> L83
            if (r7 != r0) goto L9a
        L99:
            return r0
        L9a:
            r7 = r6
            r6 = r8
            goto L7e
        L9d:
            java.lang.String r7 = "RP"
            boolean r7 = r1.equalsIgnoreCase(r7)     // Catch: java.lang.Throwable -> L83
            if (r7 == 0) goto Lb0
            r6.b()     // Catch: java.lang.Throwable -> L83
        La8:
            r8.b(r5)
            java.lang.String r6 = r6.f82236d
            xb.d$a r6 = xb.d.a.ReExecute
            return r6
        Lb0:
            xb.d$a r6 = xb.d.a.Success     // Catch: java.lang.Throwable -> L83
            r8.b(r5)
            return r6
        Lb6:
            r6.b(r5)
            throw r7
    }

    public final void b() {
            r2 = this;
            wb.f r2 = r2.f82235c     // Catch: java.lang.Exception -> L54
            wb.f r0 = p457wb.f.V1_5_Allways     // Catch: java.lang.Exception -> L54
            if (r2 == r0) goto L3e
            wb.f r0 = p457wb.f.V1_5_Automatic     // Catch: java.lang.Exception -> L54
            if (r2 != r0) goto Lb
            goto L3e
        Lb:
            wb.f r0 = p457wb.f.f82254V3     // Catch: java.lang.Exception -> L54
            if (r2 != r0) goto L24
            lb.b r2 = D1.v.e()     // Catch: java.lang.Exception -> L54
            lb.b$b r2 = r2.h()     // Catch: java.lang.Exception -> L54
            com.apple.android.music.foothill.impl.a r2 = r2.f64312c     // Catch: java.lang.Exception -> L54
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a     // Catch: java.lang.Exception -> L54
            r0.getClass()     // Catch: java.lang.Exception -> L54
            long r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43119g     // Catch: java.lang.Exception -> L54
            r2.c(r0)     // Catch: java.lang.Exception -> L54
            goto L52
        L24:
            lb.b r2 = D1.v.e()     // Catch: java.lang.Exception -> L54
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()     // Catch: java.lang.Exception -> L54
            long r0 = r2.dsid()     // Catch: java.lang.Exception -> L54
            lb.b r2 = D1.v.e()     // Catch: java.lang.Exception -> L54
            lb.b$b r2 = r2.h()     // Catch: java.lang.Exception -> L54
            com.apple.android.music.foothill.impl.a r2 = r2.f64312c     // Catch: java.lang.Exception -> L54
            r2.c(r0)     // Catch: java.lang.Exception -> L54
            goto L52
        L3e:
            lb.b r2 = D1.v.e()     // Catch: java.lang.Exception -> L54
            lb.b$b r2 = r2.h()     // Catch: java.lang.Exception -> L54
            com.apple.android.music.foothill.impl.a r2 = r2.f64312c     // Catch: java.lang.Exception -> L54
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a     // Catch: java.lang.Exception -> L54
            r0.getClass()     // Catch: java.lang.Exception -> L54
            long r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f     // Catch: java.lang.Exception -> L54
            r2.c(r0)     // Catch: java.lang.Exception -> L54
        L52:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L54
        L54:
            return
    }

    public final java.lang.Object c(p150gi.c r12) {
            r11 = this;
            r0 = 1
            boolean r1 = r12 instanceof p457wb.d
            if (r1 == 0) goto L14
            r1 = r12
            wb.d r1 = (p457wb.d) r1
            int r2 = r1.f82248f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L14
            int r2 = r2 - r3
            r1.f82248f = r2
            goto L19
        L14:
            wb.d r1 = new wb.d
            r1.<init>(r11, r12)
        L19:
            java.lang.Object r12 = r1.f82246d
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f82248f
            r4 = 0
            if (r3 == 0) goto L3b
            if (r3 != r0) goto L33
            int r11 = r1.f82245c
            int r3 = r1.f82244b
            wb.b r5 = r1.f82243a
            p020ai.r.b(r12)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            goto La0
        L2f:
            r12 = r11
            r11 = r5
            goto L114
        L33:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3b:
            p020ai.r.b(r12)
            r12 = 5
            r3 = r4
        L40:
            wb.f r5 = p457wb.f.f82253V1
            wb.f r6 = r11.f82235c
            if (r6 != r5) goto L4b
            long r7 = J3.F.b()
            goto L5e
        L4b:
            wb.f r5 = p457wb.f.f82254V3
            if (r6 != r5) goto L57
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r5 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r5.getClass()
            long r7 = com.apple.android.music.foothill.javanative.ADIInterface.f43119g
            goto L5e
        L57:
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r5 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r5.getClass()
            long r7 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f
        L5e:
            lb.b r5 = D1.v.e()
            lb.b$b r5 = r5.h()
            com.apple.android.music.foothill.impl.a r5 = r5.f64312c
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r5 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            int r9 = r5.ADIIsMachineProvisioned(r7)
            r5.getClass()
            int r5 = com.apple.android.music.foothill.javanative.ADIInterface.f43122j
            if (r9 == r5) goto L7b
            boolean r5 = p457wb.C6709b.f82232f
            if (r5 == 0) goto L7b
            goto L133
        L7b:
            lb.b r5 = D1.v.e()     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            lb.b$b r5 = r5.h()     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            com.apple.android.music.foothill.impl.a r5 = r5.f64312c     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            byte[] r9 = r11.f82234b     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            byte[] r5 = r5.e(r7, r9)     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            com.apple.android.music.storeapi.modelprivate.PrivateStoreApi$Companion r7 = com.apple.android.music.storeapi.modelprivate.PrivateStoreApi.Companion     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            r1.f82243a = r11     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            r1.f82244b = r3     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            r1.f82245c = r12     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            r1.f82248f = r0     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            java.lang.Object r5 = Hb.p.a(r6, r5, r1)     // Catch: p400tb.g -> L112 java.lang.Exception -> L114 java.lang.Throwable -> L136
            if (r5 != r2) goto L9c
            return r2
        L9c:
            r10 = r5
            r5 = r11
            r11 = r12
            r12 = r10
        La0:
            com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus r12 = (com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus) r12     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            byte[] r6 = r12.getKeybag()     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            if (r6 == 0) goto Lc2
            int r6 = r6.length     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            if (r6 != 0) goto Lad
            r6 = r0
            goto Lae
        Lad:
            r6 = r4
        Lae:
            r6 = r6 ^ r0
            if (r6 != r0) goto Lc2
            lb.b r6 = D1.v.e()     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            lb.b$b r6 = r6.h()     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            com.apple.android.music.foothill.impl.e r6 = r6.f64311b     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            byte[] r7 = r12.getKeybag()     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            r6.d(r7)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
        Lc2:
            java.lang.String r6 = r12.getSettingInfo()     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            r7 = 0
            java.lang.String r8 = "getBytes(...)"
            if (r6 == 0) goto Ld5
            java.nio.charset.Charset r9 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            byte[] r6 = r6.getBytes(r9)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            kotlin.jvm.internal.l.f(r6, r8)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            goto Ld6
        Ld5:
            r6 = r7
        Ld6:
            byte[] r6 = com.apple.android.music.storeapi.bplist.e.a(r6)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            java.lang.String r12 = r12.getTransportKey()     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            if (r12 == 0) goto Le9
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            byte[] r7 = r12.getBytes(r7)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            kotlin.jvm.internal.l.f(r7, r8)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
        Le9:
            byte[] r12 = com.apple.android.music.storeapi.bplist.e.a(r7)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            lb.b r7 = D1.v.e()     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            lb.b$b r7 = r7.h()     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            com.apple.android.music.foothill.impl.a r7 = r7.f64312c     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            kotlin.jvm.internal.l.d(r12)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            r7.b(r6, r12)     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            java.lang.String r12 = r5.f82236d     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            p457wb.C6709b.f82232f = r0     // Catch: java.lang.Exception -> L2f p400tb.g -> L128 java.lang.Throwable -> L136
            lb.b r11 = D1.v.e()
            lb.b$b r11 = r11.h()
        L10c:
            com.apple.android.music.foothill.impl.a r11 = r11.f64312c
            r11.d()
            goto L133
        L112:
            r5 = r11
            goto L128
        L114:
            java.lang.String r5 = r11.f82236d     // Catch: java.lang.Throwable -> L136
            lb.b r5 = D1.v.e()
            lb.b$b r5 = r5.h()
            com.apple.android.music.foothill.impl.a r5 = r5.f64312c
            r5.d()
            if (r3 == r12) goto L133
            int r3 = r3 + r0
            goto L40
        L128:
            java.lang.String r11 = r5.f82236d     // Catch: java.lang.Throwable -> L136
            lb.b r11 = D1.v.e()
            lb.b$b r11 = r11.h()
            goto L10c
        L133:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L136:
            r11 = move-exception
            lb.b r12 = D1.v.e()
            lb.b$b r12 = r12.h()
            com.apple.android.music.foothill.impl.a r12 = r12.f64312c
            r12.d()
            throw r11
    }

    public final java.lang.Object d(p150gi.c r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof p457wb.e
            if (r2 == 0) goto L17
            r2 = r1
            wb.e r2 = (p457wb.e) r2
            int r3 = r2.f82252d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f82252d = r3
            goto L1c
        L17:
            wb.e r2 = new wb.e
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f82250b
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f82252d
            r5 = 1
            if (r4 == 0) goto L36
            if (r4 != r5) goto L2e
            wb.b r0 = r2.f82249a
            p020ai.r.b(r1)
            goto La6
        L2e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L36:
            p020ai.r.b(r1)
            wb.f r1 = p457wb.f.f82253V1
            wb.f r4 = r0.f82235c
            if (r4 != r1) goto L45
            long r6 = J3.F.b()
        L43:
            r9 = r6
            goto L59
        L45:
            wb.f r1 = p457wb.f.f82254V3
            if (r4 != r1) goto L51
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r1 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r1.getClass()
            long r6 = com.apple.android.music.foothill.javanative.ADIInterface.f43119g
            goto L43
        L51:
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r1 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r1.getClass()
            long r6 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f
            goto L43
        L59:
            r6 = 0
            int r1 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r1 != 0) goto L61
            r5 = 0
            goto Lad
        L61:
            org.bytedeco.javacpp.BytePointer r13 = new org.bytedeco.javacpp.BytePointer
            r13.<init>()
            org.bytedeco.javacpp.IntPointer r14 = new org.bytedeco.javacpp.IntPointer
            int[] r1 = new int[]{r5}
            r14.<init>(r1)
            org.bytedeco.javacpp.BytePointer r15 = new org.bytedeco.javacpp.BytePointer
            r15.<init>()
            org.bytedeco.javacpp.IntPointer r1 = new org.bytedeco.javacpp.IntPointer
            int[] r6 = new int[]{r5}
            r1.<init>(r6)
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r8 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            byte[] r11 = r0.f82234b
            int r12 = r11.length
            r16 = r1
            r8.ADISynchronize(r9, r11, r12, r13, r14, r15, r16)
            com.apple.android.music.storeapi.modelprivate.PrivateStoreApi$Companion r1 = com.apple.android.music.storeapi.modelprivate.PrivateStoreApi.Companion
            int r1 = r14.get()
            long r6 = (long) r1
            byte[] r1 = Pb.e.f(r13, r6)
            int r6 = r16.get()
            long r6 = (long) r6
            byte[] r6 = Pb.e.f(r15, r6)
            r2.f82249a = r0
            r2.f82252d = r5
            java.lang.Object r1 = Hb.s.a(r4, r1, r6, r2)
            if (r1 != r3) goto La6
            return r3
        La6:
            Hb.t r1 = (Hb.t) r1
            r1.getClass()
            java.lang.String r0 = r0.f82236d
        Lad:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.Anisette
            return r0
    }
}
