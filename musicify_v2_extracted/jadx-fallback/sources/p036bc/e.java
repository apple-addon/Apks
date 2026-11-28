package p036bc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35675a = null;

        static {
                W8.a[] r0 = W8.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                W8.a r1 = W8.a.CLASS_1     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                W8.a r1 = W8.a.CLASS_2     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                W8.a r1 = W8.a.CLASS_3     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                W8.a r1 = W8.a.CLASS_4     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                W8.a r1 = W8.a.CLASS_5     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                W8.a r1 = W8.a.CLASS_6     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                bc.e.a.f35675a = r0
                return
        }
    }

    public static final void a(H0.h r20, p506z0.InterfaceC6988n r21, int r22) {
            r3 = r20
            r7 = r22
            r0 = -2052792352(0xffffffff85a4dfe0, float:-1.5504725E-35)
            r1 = r21
            z0.q r4 = r1.i(r0)
            boolean r0 = r4.C(r3)
            r1 = 2
            if (r0 == 0) goto L16
            r0 = 4
            goto L17
        L16:
            r0 = r1
        L17:
            r0 = r0 | r7
            r2 = r0 & 3
            if (r2 != r1) goto L28
            boolean r1 = r4.j()
            if (r1 != 0) goto L23
            goto L28
        L23:
            r4.I()
            goto La1
        L28:
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r8 = new com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r2 = r4.y(r1)
            bc.a r2 = (p036bc.a) r2
            long r9 = r2.f35623J
            java.lang.Object r2 = r4.y(r1)
            bc.a r2 = (p036bc.a) r2
            long r11 = r2.f35642b
            java.lang.Object r2 = r4.y(r1)
            bc.a r2 = (p036bc.a) r2
            long r13 = r2.f35662t
            java.lang.Object r2 = r4.y(r1)
            bc.a r2 = (p036bc.a) r2
            long r5 = r2.f35663u
            java.lang.Object r1 = r4.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r1 = r1.f35667z
            r19 = 0
            r17 = r1
            r15 = r5
            r8.<init>(r9, r11, r13, r15, r17, r19)
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r2 = r4.y(r1)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35689B
            z1.X r2 = r2.d(r4)
            java.lang.Object r5 = r4.y(r1)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35701d
            z1.X r5 = r5.d(r4)
            java.lang.Object r6 = r4.y(r1)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.w
            z1.X r6 = r6.d(r4)
            java.lang.Object r1 = r4.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.l
            z1.X r1 = r1.d(r4)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r9 = new com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography
            r9.<init>(r2, r1, r6, r5)
            boolean r2 = Rb.I.a(r4)
            int r0 = r0 << 9
            r5 = r0 & 7168(0x1c00, float:1.0045E-41)
            r6 = 0
            r0 = r8
            r1 = r9
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt.OnBoardingKitTheme(r0, r1, r2, r3, r4, r5, r6)
        La1:
            z0.S0 r0 = r4.a0()
            if (r0 == 0) goto Laf
            b0.n0 r1 = new b0.n0
            r2 = 1
            r1.<init>(r7, r2, r3)
            r0.f85921d = r1
        Laf:
            return
    }

    public static final void b(boolean r7, H0.h r8, p506z0.InterfaceC6988n r9, int r10, int r11) {
            r0 = -618444347(0xffffffffdb2349c5, float:-4.596153E16)
            z0.q r9 = r9.i(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L1a
            r0 = r11 & 1
            if (r0 != 0) goto L17
            boolean r0 = r9.c(r7)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r0 | r10
            goto L1b
        L1a:
            r0 = r10
        L1b:
            r1 = r10 & 48
            if (r1 != 0) goto L2b
            boolean r1 = r9.C(r8)
            if (r1 == 0) goto L28
            r1 = 32
            goto L2a
        L28:
            r1 = 16
        L2a:
            r0 = r0 | r1
        L2b:
            r0 = r0 & 19
            r1 = 18
            if (r0 != r1) goto L3d
            boolean r0 = r9.j()
            if (r0 != 0) goto L38
            goto L3d
        L38:
            r9.I()
            goto L11c
        L3d:
            r9.z0()
            r0 = r10 & 1
            if (r0 == 0) goto L51
            boolean r0 = r9.g0()
            if (r0 == 0) goto L4b
            goto L51
        L4b:
            r9.I()
            r0 = r11 & 1
            goto L59
        L51:
            r0 = r11 & 1
            if (r0 == 0) goto L59
            boolean r7 = B3.h.m(r9)
        L59:
            r9.Z()
            W8.e r0 = W8.e.f24820a
            r0.getClass()
            W8.a r0 = W8.e.a(r9)
            int[] r1 = bc.e.a.f35675a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L85;
                case 2: goto L82;
                case 3: goto L7f;
                case 4: goto L7c;
                case 5: goto L79;
                case 6: goto L76;
                default: goto L70;
            }
        L70:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L76:
            bc.l r0 = p036bc.r.f35855a
            goto L87
        L79:
            bc.l r0 = p036bc.q.f35852a
            goto L87
        L7c:
            bc.l r0 = p036bc.p.f35849a
            goto L87
        L7f:
            bc.l r0 = p036bc.o.f35846a
            goto L87
        L82:
            bc.l r0 = p036bc.n.f35843a
            goto L87
        L85:
            bc.l r0 = p036bc.m.f35840a
        L87:
            z0.J r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r1 = r9.y(r1)
            android.content.res.Resources r1 = (android.content.res.Resources) r1
            r2 = 2131034130(0x7f050012, float:1.7678769E38)
            boolean r1 = r1.getBoolean(r2)
            if (r7 != 0) goto La7
            kotlin.Pair r2 = new kotlin.Pair
            if (r1 == 0) goto L9f
            bc.a r1 = p036bc.u.f35861a
            goto La1
        L9f:
            bc.a r1 = p036bc.t.f35860a
        La1:
            w0.o0 r3 = p036bc.v.f35862a
            r2.<init>(r1, r3)
            goto Lb5
        La7:
            kotlin.Pair r2 = new kotlin.Pair
            if (r1 == 0) goto Lae
            bc.a r1 = p036bc.j.f35806a
            goto Lb0
        Lae:
            bc.a r1 = p036bc.i.f35805a
        Lb0:
            w0.o0 r3 = p036bc.k.f35807a
            r2.<init>(r1, r3)
        Lb5:
            java.lang.Object r1 = r2.component1()
            bc.a r1 = (p036bc.a) r1
            java.lang.Object r2 = r2.component2()
            w0.o0 r2 = (p446w0.C6464o0) r2
            r3 = 935668378(0x37c52a9a, float:2.3504068E-5)
            r9.P(r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            r5 = 0
            r6 = 1
            if (r3 < r4) goto Ldf
            z0.T r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r3 = r9.y(r3)
            android.content.res.Configuration r3 = (android.content.res.Configuration) r3
            int r3 = p312p1.C5666k.a(r3)
            if (r3 <= 0) goto Ldf
            r3 = r6
            goto Le0
        Ldf:
            r3 = r5
        Le0:
            r9.Y(r5)
            z0.E1 r4 = Rb.n.f17008c
            z0.P0 r0 = r4.b(r0)
            z0.E1 r4 = Rb.n.f17009d
            z0.P0 r1 = r4.b(r1)
            z0.E1 r4 = Rb.n.f17010e
            Ba.q r5 = p036bc.x.f35864a
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object r3 = r5.invoke(r3)
            z0.P0 r3 = r4.b(r3)
            z0.E1 r4 = Rb.n.f17011f
            bc.f r5 = p036bc.w.f35863a
            z0.P0 r4 = r4.b(r5)
            z0.P0[] r0 = new p506z0.P0[]{r0, r1, r3, r4}
            bc.d r1 = new bc.d
            r1.<init>(r2, r8)
            r2 = 133496453(0x7f4fe85, float:3.6862633E-34)
            H0.h r1 = H0.i.c(r2, r6, r1, r9)
            r2 = 56
            p506z0.F.b(r0, r1, r9, r2)
        L11c:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto L129
            bc.b r0 = new bc.b
            r0.<init>(r7, r8, r10, r11)
            r9.f85921d = r0
        L129:
            return
    }
}
