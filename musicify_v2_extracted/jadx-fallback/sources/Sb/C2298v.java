package Sb;

/* JADX INFO: renamed from: Sb.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2298v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Sb.C2298v f20504a = null;

    static {
            Sb.v r0 = new Sb.v
            r0.<init>()
            Sb.C2298v.f20504a = r0
            return
    }

    public static float c(p506z0.InterfaceC6988n r12) {
            r0 = -222726552(0xfffffffff2b97668, float:-7.3469275E30)
            r12.P(r0)
            java.util.WeakHashMap<android.view.View, S.w1> r0 = S.w1.f18866x
            S.w1 r0 = S.w1.a.c(r12)
            S.k1 r0 = r0.l
            S.m0 r0 = S.x1.b(r0, r12)
            float r0 = r0.a()
            z0.J r1 = p110f.g.f57458a
            java.lang.Object r1 = r12.y(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            r2 = 313589911(0x12b10097, float:1.1170416E-27)
            r12.P(r2)
            boolean r2 = r1 instanceof com.apple.android.music.common.MainActivity
            java.lang.String r3 = "Local and anonymous classes can not be ViewModels"
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r5 = "factory"
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r6 = com.apple.android.music.common.MainActivityViewModel.class
            r7 = 0
            if (r2 == 0) goto L78
            r8 = r1
            e.i r8 = (p089e.i) r8
            Sb.p r9 = new Sb.p
            r9.<init>(r8)
            kotlin.jvm.internal.H r9 = kotlin.jvm.internal.G.f62970a
            vi.d r9 = r9.b(r6)
            Sb.q r10 = new Sb.q
            r10.<init>(r8)
            Sb.r r10 = new Sb.r
            r10.<init>(r8)
            androidx.lifecycle.f0 r10 = r8.getViewModelStore()
            androidx.lifecycle.e0$c r11 = r8.getDefaultViewModelProviderFactory()
            s3.a r8 = r8.getDefaultViewModelCreationExtras()
            u3.d r8 = C3.C0993k.c(r11, r5, r10, r11, r8)
            java.lang.String r10 = r9.h()
            if (r10 == 0) goto L72
            java.lang.String r10 = r4.concat(r10)
            androidx.lifecycle.b0 r8 = r8.a(r10, r9)
            com.apple.android.music.common.MainActivityViewModel r8 = (com.apple.android.music.common.MainActivityViewModel) r8
            androidx.lifecycle.MutableLiveData r8 = r8.getLiveNavTabsHeight()
            z0.t0 r8 = com.apple.android.music.library3.librarypin.j.g(r8, r12)
            goto L79
        L72:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            r12.<init>(r3)
            throw r12
        L78:
            r8 = r7
        L79:
            r12.J()
            if (r8 == 0) goto L85
            java.lang.Object r8 = r8.getValue()
            java.lang.Integer r8 = (java.lang.Integer) r8
            goto L86
        L85:
            r8 = r7
        L86:
            r9 = 313598249(0x12b12129, float:1.1178445E-27)
            r12.P(r9)
            if (r8 != 0) goto L90
            r9 = r7
            goto L9d
        L90:
            int r8 = r8.intValue()
            float r8 = com.apple.android.music.utils.ExtensionsKt.v(r12, r8)
            O1.f r9 = new O1.f
            r9.<init>(r8)
        L9d:
            r12.J()
            r8 = 0
            if (r9 == 0) goto La6
            float r9 = r9.f14397a
            goto La7
        La6:
            float r9 = (float) r8
        La7:
            r10 = 313600090(0x12b1285a, float:1.1180218E-27)
            r12.P(r10)
            if (r2 == 0) goto Lf5
            e.i r1 = (p089e.i) r1
            Sb.s r2 = new Sb.s
            r2.<init>(r1)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r2 = r2.b(r6)
            Sb.t r6 = new Sb.t
            r6.<init>(r1)
            Sb.u r6 = new Sb.u
            r6.<init>(r1)
            androidx.lifecycle.f0 r6 = r1.getViewModelStore()
            androidx.lifecycle.e0$c r10 = r1.getDefaultViewModelProviderFactory()
            s3.a r1 = r1.getDefaultViewModelCreationExtras()
            u3.d r1 = C3.C0993k.c(r10, r5, r6, r10, r1)
            java.lang.String r5 = r2.h()
            if (r5 == 0) goto Lef
            java.lang.String r3 = r4.concat(r5)
            androidx.lifecycle.b0 r1 = r1.a(r3, r2)
            com.apple.android.music.common.MainActivityViewModel r1 = (com.apple.android.music.common.MainActivityViewModel) r1
            androidx.lifecycle.MutableLiveData r1 = r1.getLiveMiniPlayerHeight()
            z0.t0 r1 = com.apple.android.music.library3.librarypin.j.g(r1, r12)
            goto Lf6
        Lef:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            r12.<init>(r3)
            throw r12
        Lf5:
            r1 = r7
        Lf6:
            r12.J()
            if (r1 == 0) goto L102
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            goto L103
        L102:
            r1 = r7
        L103:
            if (r1 != 0) goto L106
            goto L113
        L106:
            int r1 = r1.intValue()
            float r1 = com.apple.android.music.utils.ExtensionsKt.v(r12, r1)
            O1.f r7 = new O1.f
            r7.<init>(r1)
        L113:
            if (r7 == 0) goto L118
            float r1 = r7.f14397a
            goto L119
        L118:
            float r1 = (float) r8
        L119:
            O1.f.g(r0)
            O1.f.g(r9)
            O1.f.g(r1)
            float r0 = r0 + r9
            float r0 = r0 + r1
            r12.J()
            return r0
    }

    public static S.T0 d(float r0, p506z0.InterfaceC6988n r1, int r2, int r3) {
            r2 = -1482219382(0xffffffffa7a7208a, float:-4.638709E-15)
            r1.P(r2)
            r2 = r3 & 1
            if (r2 == 0) goto Lc
            r0 = 0
            float r0 = (float) r0
        Lc:
            float r2 = c(r1)
            float r2 = r2 + r0
            r0 = 7
            r3 = 0
            S.T0 r0 = S.O0.b(r3, r3, r3, r2, r0)
            r1.J()
            return r0
    }

    public static S.T0 e(boolean r0, float r1, p506z0.InterfaceC6988n r2, int r3, int r4) {
            r3 = 2138065039(0x7f70488f, float:3.1939146E38)
            r2.P(r3)
            r3 = r4 & 1
            if (r3 == 0) goto Lb
            r0 = 1
        Lb:
            r3 = r4 & 2
            if (r3 == 0) goto L11
            r1 = 0
            float r1 = (float) r1
        L11:
            float r0 = f(r0, r2)
            float r3 = c(r2)
            float r3 = r3 + r1
            r1 = 5
            r4 = 0
            S.T0 r0 = S.O0.b(r4, r0, r4, r3, r1)
            r2.J()
            return r0
    }

    public static float f(boolean r1, p506z0.InterfaceC6988n r2) {
            r0 = -1156410150(0xffffffffbb1294da, float:-0.0022366554)
            r2.P(r0)
            java.util.WeakHashMap<android.view.View, S.w1> r0 = S.w1.f18866x
            S.w1 r0 = S.w1.a.c(r2)
            S.k1 r0 = r0.l
            S.m0 r0 = S.x1.b(r0, r2)
            float r0 = r0.d()
            if (r1 == 0) goto L1b
            float r1 = p446w0.k6.f79333a
            goto L1d
        L1b:
            r1 = 0
            float r1 = (float) r1
        L1d:
            float r0 = r0 + r1
            r2.J()
            return r0
    }

    public static S.T0 g(boolean r0, p506z0.InterfaceC6988n r1, int r2, int r3) {
            r2 = 2006454806(0x77981216, float:6.1687184E33)
            r1.P(r2)
            r2 = 1
            r3 = r3 & r2
            if (r3 == 0) goto Lb
            r0 = r2
        Lb:
            float r0 = f(r0, r1)
            r2 = 13
            r3 = 0
            S.T0 r0 = S.O0.b(r3, r0, r3, r3, r2)
            r1.J()
            return r0
    }

    public final void a(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r0 = 1221929821(0x48d52b5d, float:436570.9)
            z0.q r3 = r3.i(r0)
            r0 = r4 & 3
            r1 = 2
            if (r0 != r1) goto L17
            boolean r0 = r3.j()
            if (r0 != 0) goto L13
            goto L17
        L13:
            r3.I()
            goto L24
        L17:
            O0.i$a r0 = O0.i.a.f14365a
            float r1 = c(r3)
            O0.i r0 = S.C2062f1.f(r0, r1)
            E1.M.c(r0, r3)
        L24:
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto L32
            Sb.o r0 = new Sb.o
            r1 = 0
            r0.<init>(r4, r1, r2)
            r3.f85921d = r0
        L32:
            return
    }

    public final void b(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r0 = -1290869127(0xffffffffb30ee679, float:-3.3271565E-8)
            z0.q r3 = r3.i(r0)
            r0 = r4 & 19
            r1 = 18
            if (r0 != r1) goto L18
            boolean r0 = r3.j()
            if (r0 != 0) goto L14
            goto L18
        L14:
            r3.I()
            goto L26
        L18:
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 1
            float r1 = f(r1, r3)
            O0.i r0 = S.C2062f1.f(r0, r1)
            E1.M.c(r0, r3)
        L26:
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto L34
            Sb.n r0 = new Sb.n
            r1 = 0
            r0.<init>(r4, r1, r2)
            r3.f85921d = r0
        L34:
            return
    }
}
