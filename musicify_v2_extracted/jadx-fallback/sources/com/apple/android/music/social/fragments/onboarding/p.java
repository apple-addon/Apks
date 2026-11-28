package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$4$1", f = "ProfileSetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment f50232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f50233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f50236e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50237a = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.LOADING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.social.fragments.onboarding.p.a.f50237a = r0
                return
        }
    }

    public p(com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r1, android.content.Context r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f50232a = r1
            r0.f50233b = r2
            r0.f50234c = r3
            r0.f50235d = r4
            r0.f50236e = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.social.fragments.onboarding.p r0 = new com.apple.android.music.social.fragments.onboarding.p
            z0.t0 r3 = r7.f50234c
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r1 = r7.f50232a
            android.content.Context r2 = r7.f50233b
            z0.t0<java.lang.Boolean> r4 = r7.f50235d
            z0.t0<java.lang.String> r5 = r7.f50236e
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.onboarding.p r0 = (com.apple.android.music.social.fragments.onboarding.p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r7)
            z0.t0 r7 = r6.f50234c
            java.lang.Object r0 = r7.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = 0
            if (r0 == 0) goto L13
            com.apple.android.music.common.U0 r0 = r0.f40702a
            goto L14
        L13:
            r0 = r1
        L14:
            r2 = -1
            if (r0 != 0) goto L19
            r0 = r2
            goto L21
        L19:
            int[] r3 = com.apple.android.music.social.fragments.onboarding.p.a.f50237a
            int r0 = r0.ordinal()
            r0 = r3[r0]
        L21:
            if (r0 == r2) goto L84
            r2 = 1
            z0.t0<java.lang.Boolean> r3 = r6.f50235d
            if (r0 == r2) goto L81
            r2 = 2
            r4 = 0
            if (r0 == r2) goto L69
            r2 = 3
            if (r0 == r2) goto L36
            r2 = 4
            if (r0 == r2) goto L36
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment.g1(r3, r4)
            goto L84
        L36:
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment.g1(r3, r4)
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.common.T0 r7 = (com.apple.android.music.common.T0) r7
            if (r7 == 0) goto L44
            T r7 = r7.f40704c
            goto L45
        L44:
            r7 = r1
        L45:
            boolean r0 = r7 instanceof p079db.f
            if (r0 == 0) goto L4c
            r1 = r7
            db.f r1 = (p079db.f) r1
        L4c:
            if (r1 == 0) goto L51
            int r7 = r1.f56713a
            goto L54
        L51:
            r7 = 2132020157(0x7f140bbd, float:1.967867E38)
        L54:
            android.content.Context r0 = r6.f50233b
            android.widget.Toast r7 = android.widget.Toast.makeText(r0, r7, r4)
            r7.show()
            if (r1 == 0) goto L84
            java.lang.String r7 = r1.f56714b
            if (r7 == 0) goto L84
            z0.t0<java.lang.String> r6 = r6.f50236e
            r6.setValue(r7)
            goto L84
        L69:
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment.g1(r3, r4)
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r6 = r6.f50232a
            O4.w r0 = E1.M.g(r6)
            android.os.Bundle r2 = Yb.e.f1(r6)
            r3 = 0
            r4 = 0
            r1 = 2131364363(0x7f0a0a0b, float:1.834856E38)
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            goto L84
        L81:
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment.g1(r3, r2)
        L84:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
