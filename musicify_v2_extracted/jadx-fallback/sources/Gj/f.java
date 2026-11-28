package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f implements Re.Q, Ic.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5547a;

    public /* synthetic */ f(int r1) {
            r0 = this;
            r0.f5547a = r1
            r0.<init>()
            return
    }

    public static final boolean d(java.lang.String r4) {
            r0 = 0
            r1 = r0
        L2:
            int r2 = r4.length()
            if (r1 >= r2) goto L20
            char r2 = r4.charAt(r1)
            r3 = 128(0x80, float:1.8E-43)
            int r3 = kotlin.jvm.internal.l.h(r2, r3)
            if (r3 >= 0) goto L1e
            boolean r2 = java.lang.Character.isLetter(r2)
            if (r2 == 0) goto L1b
            goto L1e
        L1b:
            int r1 = r1 + 1
            goto L2
        L1e:
            r4 = 1
            return r4
        L20:
            return r0
    }

    public static final com.apple.android.music.remoteclient.generated.CommandInfoProtobuf e(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r4, com.apple.android.music.remoteclient.generated.CommandProtobuf r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "forCommand"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r4.getSupportedCommandCount()
            r1 = 0
        Lf:
            r2 = 0
            if (r1 >= r0) goto L2c
            java.util.List r3 = r4.getSupportedCommandList()
            if (r3 == 0) goto L1f
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r3
            goto L20
        L1f:
            r3 = r2
        L20:
            if (r3 == 0) goto L26
            com.apple.android.music.remoteclient.generated.CommandProtobuf r2 = r3.getCommand()
        L26:
            if (r2 != r5) goto L29
            return r3
        L29:
            int r1 = r1 + 1
            goto Lf
        L2c:
            return r2
    }

    public static final double f(double r6, Hj.c r8, Hj.c r9) {
            java.lang.String r0 = "targetUnit"
            kotlin.jvm.internal.l.g(r9, r0)
            java.util.concurrent.TimeUnit r0 = r9.a()
            java.util.concurrent.TimeUnit r1 = r8.a()
            r2 = 1
            long r0 = r0.convert(r2, r1)
            r4 = 0
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L1c
            double r8 = (double) r0
            double r6 = r6 * r8
            return r6
        L1c:
            java.util.concurrent.TimeUnit r8 = r8.a()
            java.util.concurrent.TimeUnit r9 = r9.a()
            long r8 = r8.convert(r2, r9)
            double r8 = (double) r8
            double r6 = r6 / r8
            return r6
    }

    public static final long g(long r1, Hj.c r3, Hj.c r4) {
            java.lang.String r0 = "sourceUnit"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "targetUnit"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.concurrent.TimeUnit r4 = r4.a()
            java.util.concurrent.TimeUnit r3 = r3.a()
            long r1 = r4.convert(r1, r3)
            return r1
    }

    public static final long h(long r1, Hj.c r3, Hj.c r4) {
            java.lang.String r0 = "sourceUnit"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "targetUnit"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.concurrent.TimeUnit r4 = r4.a()
            java.util.concurrent.TimeUnit r3 = r3.a()
            long r1 = r4.convert(r1, r3)
            return r1
    }

    public static final float i(X.C2677d r4) {
            X.B r0 = r4.n()
            O.D0 r0 = r0.a()
            O.D0 r1 = O.D0.Horizontal
            if (r0 != r1) goto L19
            long r0 = r4.r()
            r4 = 32
            long r0 = r0 >> r4
            int r4 = (int) r0
            float r4 = java.lang.Float.intBitsToFloat(r4)
            return r4
        L19:
            long r0 = r4.r()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r4 = (int) r0
            float r4 = java.lang.Float.intBitsToFloat(r4)
            return r4
    }

    public static final U5.r j(U5.z r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            U5.r r0 = new U5.r
            java.lang.String r1 = r2.f22169a
            int r2 = r2.f22187t
            r0.<init>(r1, r2)
            return r0
    }

    public static O0.i k(O0.i r0, p268mh.C5525w r1, float r2, int r3) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "state"
            kotlin.jvm.internal.l.g(r1, r3)
            mh.s r3 = new mh.s
            r3.<init>(r1, r2)
            O0.i r0 = r0.d1(r3)
            return r0
    }

    public static final boolean l(X.C2677d r2, float r3) {
            X.B r0 = r2.n()
            boolean r0 = r0.b()
            boolean r1 = r2.s()
            if (r1 == 0) goto L10
            float r2 = -r3
            goto L14
        L10:
            float r2 = i(r2)
        L14:
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r3 = 0
            r1 = 1
            if (r2 <= 0) goto L1d
            r2 = r1
            goto L1e
        L1d:
            r2 = r3
        L1e:
            if (r2 == 0) goto L22
            if (r0 != 0) goto L26
        L22:
            if (r2 != 0) goto L27
            if (r0 != 0) goto L27
        L26:
            return r1
        L27:
            return r3
    }

    public static final p268mh.C5525w m(p506z0.InterfaceC6988n r3) {
            r0 = -1050971784(0xffffffffc15b7178, float:-13.715202)
            r3.P(r0)
            float r0 = p268mh.C5512i.f65561a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            r1 = 1226086627(0x491498e3, float:608654.2)
            r3.P(r1)
            java.lang.Object r1 = r3.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L27
            mh.w r1 = new mh.w
            r1.<init>(r0)
            r3.t(r1)
        L27:
            mh.w r1 = (p268mh.C5525w) r1
            r3.J()
            z0.C0 r2 = r1.f65611b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.setValue(r0)
            r3.J()
            return r1
    }

    public static final java.lang.Object n(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r4, p381sa.f r5, p150gi.c r6) {
            boolean r0 = r6 instanceof p340qa.a
            if (r0 == 0) goto L13
            r0 = r6
            qa.a r0 = (p340qa.a) r0
            int r1 = r0.f74159b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f74159b = r1
            goto L18
        L13:
            qa.a r0 = new qa.a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f74158a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f74159b
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 == r3) goto L3a
            r4 = 2
            if (r2 != r4) goto L32
            p020ai.r.b(r6)
            Nj.s r4 = new Nj.s
            r4.<init>()
            r4.m0(r6)
            return r4
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            p020ai.r.b(r6)
            return r6
        L3e:
            p020ai.r.b(r6)
            r0.f74159b = r3
            java.lang.Object r4 = r5.e(r4, r0)
            if (r4 != r1) goto L4a
            return r1
        L4a:
            return r4
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f5547a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.h()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.L5 r2 = com.google.android.gms.internal.measurement.L5.f53551b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.P5 r2 = (com.google.android.gms.internal.measurement.P5) r2
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // Ic.l
    public Ic.c b(Ic.i r1) {
            r0 = this;
            Ic.c r0 = Ic.c.SOURCE
            return r0
    }

    @Override // Ic.d
    public boolean c(java.lang.Object r1, java.io.File r2, Ic.i r3) {
            r0 = this;
            Kc.v r1 = (Kc.v) r1
            java.lang.Object r0 = r1.get()
            Vc.c r0 = (Vc.c) r0
            Vc.c$a r0 = r0.f24119a     // Catch: java.io.IOException -> L19
            Vc.f r0 = r0.f24129a     // Catch: java.io.IOException -> L19
            Gc.e r0 = r0.f24131a     // Catch: java.io.IOException -> L19
            java.nio.ByteBuffer r0 = r0.f5283d     // Catch: java.io.IOException -> L19
            java.nio.ByteBuffer r0 = r0.asReadOnlyBuffer()     // Catch: java.io.IOException -> L19
            p103ed.a.d(r0, r2)     // Catch: java.io.IOException -> L19
            r0 = 1
            return r0
        L19:
            java.lang.String r0 = "GifEncoder"
            r1 = 5
            android.util.Log.isLoggable(r0, r1)
            r0 = 0
            return r0
    }
}
