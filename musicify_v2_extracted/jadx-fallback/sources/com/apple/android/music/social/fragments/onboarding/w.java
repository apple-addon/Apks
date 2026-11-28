package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$SheetContent$1$1", f = "SharePlaylistStepFragment.kt", l = {}, m = "invokeSuspend")
public final class w extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment f50259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f50260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.util.List<p013ab.b>> f50262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50263e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50264a = null;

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
                com.apple.android.music.social.fragments.onboarding.w.a.f50264a = r0
                return
        }
    }

    public w(com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment r1, androidx.lifecycle.C r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r3, p506z0.InterfaceC7000t0<java.util.List<p013ab.b>> r4, p506z0.InterfaceC7000t0<java.lang.Boolean> r5, kotlin.coroutines.Continuation<? super com.apple.android.music.social.fragments.onboarding.w> r6) {
            r0 = this;
            r0.f50259a = r1
            r0.f50260b = r2
            r0.f50261c = r3
            r0.f50262d = r4
            r0.f50263e = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.social.fragments.onboarding.w r0 = new com.apple.android.music.social.fragments.onboarding.w
            z0.t0<java.util.List<ab.b>> r4 = r7.f50262d
            z0.t0<java.lang.Boolean> r5 = r7.f50263e
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment r1 = r7.f50259a
            androidx.lifecycle.C r2 = r7.f50260b
            z0.t0<java.lang.Boolean> r3 = r7.f50261c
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
            com.apple.android.music.social.fragments.onboarding.w r0 = (com.apple.android.music.social.fragments.onboarding.w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r7)
            z0.t0<java.lang.Boolean> r7 = r6.f50261c
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment.g1(r7, r0)
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment r1 = r6.f50259a
            ai.t r2 = r1.f26926c
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = (com.apple.android.music.figarometrics.events.PageRenderEvent) r2
            long r3 = java.lang.System.currentTimeMillis()
            r2.setPrimaryDataRequestStartTime(r3)
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r1.i1()
            r2.loadPlaylists()
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r1.i1()
            androidx.lifecycle.H r2 = r2.getPlaylistsResult()
            com.apple.android.music.social.fragments.onboarding.u r3 = new com.apple.android.music.social.fragments.onboarding.u
            z0.t0<java.util.List<ab.b>> r4 = r6.f50262d
            z0.t0<java.lang.Boolean> r5 = r6.f50263e
            r3.<init>(r1, r7, r4, r5)
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0
            r4.<init>(r3)
            androidx.lifecycle.C r6 = r6.f50260b
            r2.observe(r6, r4)
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r1.i1()
            androidx.lifecycle.H r2 = r2.getPostPlaylistsResult()
            com.apple.android.music.social.fragments.onboarding.v r3 = new com.apple.android.music.social.fragments.onboarding.v
            r4 = 0
            r3.<init>(r1, r7, r5, r4)
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0
            r4.<init>(r3)
            r2.observe(r6, r4)
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r1.i1()
            androidx.lifecycle.H r2 = r2.getProfileIdResult()
            a9.c r3 = new a9.c
            r3.<init>(r1, r0, r7)
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0 r7 = new com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0
            r7.<init>(r3)
            r2.observe(r6, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
