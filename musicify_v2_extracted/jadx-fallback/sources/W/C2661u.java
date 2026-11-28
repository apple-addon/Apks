package W;

/* JADX INFO: renamed from: W.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2661u implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24621c;

    public /* synthetic */ C2661u(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f24619a = r2
            r0.f24620b = r1
            r0.f24621c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f24620b
            java.lang.Object r1 = r2.f24621c
            int r2 = r2.f24619a
            switch(r2) {
                case 0: goto L9f;
                case 1: goto L65;
                case 2: goto L4c;
                case 3: goto L26;
                default: goto L9;
            }
        L9:
            z0.S r3 = (p506z0.S) r3
            java.lang.String r2 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r3, r2)
            oa.e r2 = new oa.e
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r2.<init>(r1)
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            androidx.lifecycle.u r3 = r0.getLifecycle()
            r3.a(r2)
            oa.f$e r3 = new oa.f$e
            r3.<init>(r0, r2)
            return r3
        L26:
            mh.o r3 = (p268mh.InterfaceC5518o) r3
            java.lang.String r2 = "$this$hazeEffect"
            kotlin.jvm.internal.l.g(r3, r2)
            java.util.List<kotlin.Pair<java.lang.Float, V0.y>> r2 = p242la.C5322b.f63858a
            r3.G1()
            r3.J0()
            mh.p r0 = (p268mh.InterfaceC5519p) r0
            r3.j1(r0)
            V0.d0 r1 = (V0.d0) r1
            java.lang.String r2 = "brush"
            kotlin.jvm.internal.l.g(r1, r2)
            mh.q$a r2 = new mh.q$a
            r2.<init>(r1)
            r3.l0(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L4c:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r3)
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r0 = (com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment) r0
            com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel r2 = r0.h1()
            r3 = 1
            r2.setHasProfileChanged(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L65:
            Y5.b$b$b r3 = (Y5.b.AbstractC0289b.C0290b) r3
            java.lang.String r2 = "error"
            kotlin.jvm.internal.l.g(r3, r2)
            i6.e r2 = r3.f26729b
            java.lang.Throwable r2 = r2.f59582c
            r2.getMessage()
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            com.apple.android.music.common.N r3 = com.apple.android.music.common.N.INSTANCE
            r0.getTitle()
            com.apple.android.music.common.N r3 = com.apple.android.music.common.N.INSTANCE
            r3.getClass()
            java.lang.String r3 = com.apple.android.music.common.N.t(r0)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L9c
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L9c
            i7.j r2 = p179i7.j.INSTANCE
            r2.v(r3)
        L9c:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L9f:
            I.c r3 = (I.C1231c) r3
            java.lang.Object r2 = r3.d()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            Y0.e r0 = (Y0.e) r0
            r0.h(r2)
            W.s r1 = (W.C2659s) r1
            N5.P r2 = r1.f24582c
            r2.invoke()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
