package E8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3261b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3260a = r2
            r0.f3261b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f3260a
            switch(r0) {
                case 0: goto Lc5;
                case 1: goto Lb0;
                case 2: goto La2;
                case 3: goto L97;
                case 4: goto L7e;
                case 5: goto L79;
                case 6: goto L23;
                default: goto L5;
            }
        L5:
            r1 = r13
            X0.e r1 = (X0.e) r1
            java.lang.String r13 = "$this$drawBehind"
            kotlin.jvm.internal.l.g(r1, r13)
            r9 = 0
            r10 = 17
            java.lang.Object r12 = r12.f3261b
            r2 = r12
            V0.v r2 = (V0.AbstractC2555v) r2
            r3 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r11 = 62
            X0.e.J1(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L23:
            r0 = r13
            X0.e r0 = (X0.e) r0
            java.lang.String r13 = "$this$Canvas"
            kotlin.jvm.internal.l.g(r0, r13)
            long r1 = V0.C2558y.f23307e
            r13 = 1053609165(0x3ecccccd, float:0.4)
            long r1 = V0.C2558y.b(r1, r13)
            java.lang.Object r12 = r12.f3261b
            z0.q0 r12 = (p506z0.InterfaceC6995q0) r12
            float r13 = r12.a()
            r6 = 1126170624(0x43200000, float:160.0)
            float r13 = r13 - r6
            r3 = 2
            float r3 = (float) r3
            float r13 = r13 / r3
            float r4 = r12.a()
            float r4 = r4 / r3
            float r12 = r12.a()
            float r12 = r12 / r3
            int r3 = java.lang.Float.floatToRawIntBits(r4)
            long r3 = (long) r3
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r7 = (long) r12
            r12 = 32
            long r3 = r3 << r12
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            long r9 = r3 | r7
            X0.j r3 = new X0.j
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 30
            r3.<init>(r4, r5, r6, r7, r8)
            r7 = 0
            r8 = 15
            r4 = r9
            r9 = 40
            r6 = r3
            r3 = r13
            X0.e.k1(r0, r1, r3, r4, r6, r7, r8, r9)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L79:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L7e:
            android.net.Uri r13 = (android.net.Uri) r13
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r12 = r12.f3261b
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r12 = (com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment) r12
            com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel r12 = r12.h1()
            androidx.lifecycle.MutableLiveData r12 = r12.getPickedImageUri()
            r12.setValue(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L97:
            java.lang.Object r12 = r12.f3261b
            com.apple.android.music.common.views.VocalAttenuationControl r12 = (com.apple.android.music.common.views.VocalAttenuationControl) r12
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            kotlin.Unit r12 = com.apple.android.music.common.views.VocalAttenuationControl.c(r12, r13)
            return r12
        La2:
            java.lang.Object r12 = r12.f3261b
            bi.a r12 = (p042bi.AbstractC3137a) r12
            if (r13 != r12) goto Lab
            java.lang.String r12 = "(this Collection)"
            goto Laf
        Lab:
            java.lang.String r12 = java.lang.String.valueOf(r13)
        Laf:
            return r12
        Lb0:
            T0.G r13 = (T0.G) r13
            boolean r13 = r13.a()
            if (r13 != 0) goto Lc2
            java.lang.Object r12 = r12.f3261b
            b0.f1 r12 = (p024b0.C3003f1) r12
            b0.b1 r12 = r12.f34504b
            r13 = -1
            r12.b(r13)
        Lc2:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lc5:
            C8.c r13 = (C8.c) r13
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r12 = r12.f3261b
            E8.e r12 = (E8.e) r12
            Xh.b r0 = r12.l
            boolean r0 = r0.p()
            if (r0 == 0) goto Ldd
            Xh.b r12 = r12.l
            r12.c(r13)
        Ldd:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
