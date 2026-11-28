package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment$SheetContent$2$1", f = "PrivacySetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment f50206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50209d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50210a = null;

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
                com.apple.android.music.social.fragments.onboarding.k.a.f50210a = r0
                return
        }
    }

    public k(com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f50206a = r1
            r0.f50207b = r2
            r0.f50208c = r3
            r0.f50209d = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.social.fragments.onboarding.k r0 = new com.apple.android.music.social.fragments.onboarding.k
            z0.t0 r2 = r6.f50207b
            com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment r1 = r6.f50206a
            z0.t0<java.lang.Boolean> r3 = r6.f50208c
            z0.t0<java.lang.Boolean> r4 = r6.f50209d
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.onboarding.k r0 = (com.apple.android.music.social.fragments.onboarding.k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r7)
            z0.t0 r7 = r6.f50207b
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.common.T0 r7 = (com.apple.android.music.common.T0) r7
            if (r7 == 0) goto L12
            com.apple.android.music.common.U0 r7 = r7.f40702a
            goto L13
        L12:
            r7 = 0
        L13:
            r0 = -1
            if (r7 != 0) goto L18
            r7 = r0
            goto L20
        L18:
            int[] r1 = com.apple.android.music.social.fragments.onboarding.k.a.f50210a
            int r7 = r7.ordinal()
            r7 = r1[r7]
        L20:
            if (r7 == r0) goto L51
            z0.t0<java.lang.Boolean> r0 = r6.f50208c
            r1 = 1
            if (r7 == r1) goto L4e
            r1 = 2
            r2 = 0
            if (r7 == r1) goto L36
            com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment.g1(r0, r2)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            z0.t0<java.lang.Boolean> r6 = r6.f50209d
            r6.setValue(r7)
            goto L51
        L36:
            com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment.g1(r0, r2)
            com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment r6 = r6.f50206a
            O4.w r0 = E1.M.g(r6)
            android.os.Bundle r2 = Yb.e.f1(r6)
            r3 = 0
            r4 = 0
            r1 = 2131364367(0x7f0a0a0f, float:1.834857E38)
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            goto L51
        L4e:
            com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment.g1(r0, r1)
        L51:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
