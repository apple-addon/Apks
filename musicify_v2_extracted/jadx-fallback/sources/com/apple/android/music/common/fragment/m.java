package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$PlayerListener$handleStateChange$2", f = "MusicContentFragment.kt", l = {1785, 1924}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment.C3462c f41573c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment.C3462c f41574a;

        public a(com.apple.android.music.common.fragment.MusicContentFragment.C3462c r1) {
                r0 = this;
                r0.<init>()
                r0.f41574a = r1
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment$c r0 = r0.f41574a
                com.apple.android.music.common.fragment.MusicContentFragment.C3462c.i(r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public m(com.apple.android.music.common.fragment.MusicContentFragment r1, com.apple.android.music.common.fragment.MusicContentFragment.C3462c r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.m> r3) {
            r0 = this;
            r0.f41572b = r1
            r0.f41573c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.common.fragment.m r2 = new com.apple.android.music.common.fragment.m
            com.apple.android.music.common.fragment.MusicContentFragment r0 = r1.f41572b
            com.apple.android.music.common.fragment.MusicContentFragment$c r1 = r1.f41573c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.fragment.m r0 = (com.apple.android.music.common.fragment.m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f41571a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r10)
            goto L74
        L10:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L18:
            p020ai.r.b(r10)
            goto L2a
        L1c:
            p020ai.r.b(r10)
            r9.f41571a = r3
            com.apple.android.music.common.fragment.MusicContentFragment r10 = r9.f41572b
            java.lang.Object r10 = com.apple.android.music.common.views.G.i(r10, r9)
            if (r10 != r0) goto L2a
            goto L73
        L2a:
            androidx.lifecycle.C r10 = (androidx.lifecycle.C) r10
            androidx.lifecycle.u r3 = r10.getLifecycle()
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.CREATED
            Xj.c r10 = Nj.Y.f13596a
            Oj.e r10 = Uj.q.f22955a
            Oj.e r6 = r10.z0()
            ei.e r10 = r9.getContext()
            boolean r5 = r6.o0(r10)
            com.apple.android.music.common.fragment.MusicContentFragment$c r10 = r9.f41573c
            if (r5 != 0) goto L65
            androidx.lifecycle.u$b r1 = r3.b()
            androidx.lifecycle.u$b r7 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r1 == r7) goto L5e
            androidx.lifecycle.u$b r1 = r3.b()
            int r1 = r1.compareTo(r4)
            if (r1 < 0) goto L65
            com.apple.android.music.common.fragment.MusicContentFragment.C3462c.i(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            goto L74
        L5e:
            androidx.lifecycle.y r9 = new androidx.lifecycle.y
            r10 = 0
            r9.<init>(r10)
            throw r9
        L65:
            com.apple.android.music.common.fragment.m$a r7 = new com.apple.android.music.common.fragment.m$a
            r7.<init>(r10)
            r9.f41571a = r2
            r8 = r9
            java.lang.Object r9 = androidx.lifecycle.k0.a(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L74
        L73:
            return r0
        L74:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
