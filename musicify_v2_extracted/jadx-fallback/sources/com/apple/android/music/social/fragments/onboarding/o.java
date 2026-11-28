package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$3$1", f = "ProfileSetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment f50223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f50226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f50227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f50228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f50229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f50230h;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50231a = null;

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
                com.apple.android.music.social.fragments.onboarding.o.a.f50231a = r0
                return
        }
    }

    public o(com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5, p506z0.InterfaceC7000t0 r6, p506z0.InterfaceC7000t0 r7, p506z0.InterfaceC7000t0 r8, kotlin.coroutines.Continuation r9) {
            r0 = this;
            r0.f50223a = r1
            r0.f50224b = r2
            r0.f50225c = r3
            r0.f50226d = r4
            r0.f50227e = r5
            r0.f50228f = r6
            r0.f50229g = r7
            r0.f50230h = r8
            r1 = 2
            r0.<init>(r1, r9)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r11, kotlin.coroutines.Continuation<?> r12) {
            r10 = this;
            com.apple.android.music.social.fragments.onboarding.o r0 = new com.apple.android.music.social.fragments.onboarding.o
            z0.t0 r2 = r10.f50224b
            z0.t0<java.lang.String> r4 = r10.f50226d
            z0.t0<java.lang.String> r5 = r10.f50227e
            z0.t0<java.lang.String> r6 = r10.f50228f
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r1 = r10.f50223a
            z0.t0<java.lang.Boolean> r3 = r10.f50225c
            z0.t0<java.lang.String> r7 = r10.f50229g
            z0.t0<java.lang.String> r8 = r10.f50230h
            r9 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.onboarding.o r0 = (com.apple.android.music.social.fragments.onboarding.o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r7)
            z0.t0 r7 = r6.f50224b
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
            int[] r3 = com.apple.android.music.social.fragments.onboarding.o.a.f50231a
            int r0 = r0.ordinal()
            r0 = r3[r0]
        L21:
            if (r0 == r2) goto Ldf
            r2 = 1
            z0.t0<java.lang.Boolean> r3 = r6.f50225c
            if (r0 == r2) goto Ldc
            r2 = 2
            r4 = 0
            if (r0 == r2) goto L31
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment.g1(r3, r4)
            goto Ldf
        L31:
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment.g1(r3, r4)
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r0 = r6.f50223a
            r0.e1()
            java.lang.Object r2 = r7.getValue()
            com.apple.android.music.common.T0 r2 = (com.apple.android.music.common.T0) r2
            if (r2 == 0) goto Ld9
            T r2 = r2.f40704c
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$b r2 = (com.apple.android.music.social.viewmodel.ProfileEditViewModel.b) r2
            if (r2 == 0) goto Ld9
            com.apple.android.music.storeapi.model.UserProfile r2 = r2.f50310a
            if (r2 != 0) goto L4d
            goto Ld9
        L4d:
            z0.t0<java.lang.String> r3 = r6.f50226d
            java.lang.Object r4 = r3.getValue()
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.length()
            java.lang.String r5 = ""
            if (r4 != 0) goto L70
            java.lang.String r4 = r2.getName()
            if (r4 != 0) goto L64
            r4 = r5
        L64:
            r3.setValue(r4)
            java.lang.String r3 = r2.getName()
            z0.t0<java.lang.String> r4 = r6.f50227e
            r4.setValue(r3)
        L70:
            z0.t0<java.lang.String> r3 = r6.f50228f
            java.lang.Object r4 = r3.getValue()
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.length()
            if (r4 != 0) goto L92
            java.lang.String r4 = r2.getHandle()
            if (r4 != 0) goto L85
            goto L86
        L85:
            r5 = r4
        L86:
            r3.setValue(r5)
            java.lang.String r4 = r2.getHandle()
            z0.t0<java.lang.String> r5 = r6.f50229g
            r5.setValue(r4)
        L92:
            com.apple.android.music.storeapi.model.UserProfileImage r2 = r2.getProfileImage()
            if (r2 == 0) goto La5
            java.lang.String r2 = r2.getUrl()
            if (r2 == 0) goto La5
            int r4 = r2.length()
            if (r4 <= 0) goto La5
            r1 = r2
        La5:
            z0.t0<java.lang.String> r6 = r6.f50230h
            r6.setValue(r1)
            com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel r0 = r0.h1()
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            r0.setImageUrl(r6)
            java.lang.Object r6 = r7.getValue()
            com.apple.android.music.common.T0 r6 = (com.apple.android.music.common.T0) r6
            if (r6 == 0) goto Ldf
            T r6 = r6.f40704c
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$b r6 = (com.apple.android.music.social.viewmodel.ProfileEditViewModel.b) r6
            if (r6 == 0) goto Ldf
            java.lang.String r6 = r6.f50311b
            if (r6 == 0) goto Ldf
            java.lang.Object r7 = r3.getValue()
            java.lang.String r7 = (java.lang.String) r7
            int r7 = r7.length()
            if (r7 != 0) goto Ldf
            r3.setValue(r6)
            goto Ldf
        Ld9:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Ldc:
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment.g1(r3, r2)
        Ldf:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
