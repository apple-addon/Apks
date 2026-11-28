package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$3$1", f = "FollowFriendsStepFragment.kt", l = {}, m = "invokeSuspend")
public final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f50187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f50188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50191e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50192a = null;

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
                com.apple.android.music.social.fragments.onboarding.f.a.f50192a = r0
                return
        }
    }

    public f(android.content.Context r1, p308oi.a r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f50187a = r1
            r0.f50188b = r2
            r0.f50189c = r3
            r0.f50190d = r4
            r0.f50191e = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.social.fragments.onboarding.f r0 = new com.apple.android.music.social.fragments.onboarding.f
            z0.t0 r3 = r7.f50189c
            android.content.Context r1 = r7.f50187a
            oi.a<kotlin.Unit> r2 = r7.f50188b
            z0.t0<java.lang.Boolean> r4 = r7.f50190d
            z0.t0<java.lang.Boolean> r5 = r7.f50191e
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
            com.apple.android.music.social.fragments.onboarding.f r0 = (com.apple.android.music.social.fragments.onboarding.f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r8)
            z0.t0 r8 = r7.f50189c
            java.lang.Object r8 = r8.getValue()
            com.apple.android.music.common.T0 r8 = (com.apple.android.music.common.T0) r8
            if (r8 == 0) goto L12
            com.apple.android.music.common.U0 r8 = r8.f40702a
            goto L13
        L12:
            r8 = 0
        L13:
            r0 = -1
            if (r8 != 0) goto L18
            r8 = r0
            goto L20
        L18:
            int[] r1 = com.apple.android.music.social.fragments.onboarding.f.a.f50192a
            int r8 = r8.ordinal()
            r8 = r1[r8]
        L20:
            if (r8 == r0) goto L60
            z0.t0<java.lang.Boolean> r0 = r7.f50190d
            r1 = 1
            if (r8 == r1) goto L5d
            r1 = 2
            r2 = 0
            if (r8 == r1) goto L36
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.g1(r0, r2)
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            z0.t0<java.lang.Boolean> r7 = r7.f50191e
            r7.setValue(r8)
            goto L60
        L36:
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.g1(r0, r2)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.GridItemButton
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r0 = "action"
            java.lang.String r3 = "Continue"
            r8.<init>(r0, r3)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r8}
            java.util.HashMap r6 = p042bi.H.r(r8)
            android.content.Context r0 = r7.f50187a
            r4 = 0
            java.lang.String r3 = "socialOnboardingFollowFriends"
            r5 = 0
            com.apple.android.music.metrics.b.t(r0, r1, r2, r3, r4, r5, r6)
            oi.a<kotlin.Unit> r7 = r7.f50188b
            r7.invoke()
            goto L60
        L5d:
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.g1(r0, r1)
        L60:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
