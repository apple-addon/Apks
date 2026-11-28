package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$PlayerListener$handleStateChange$1", f = "MusicContentFragment.kt", l = {1774, 1924}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f41568c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f41570b;

        public a(com.apple.android.music.common.fragment.MusicContentFragment r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f41569a = r1
                r0.f41570b = r2
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                boolean r0 = A.b.g()
                if (r0 == 0) goto Lc
                boolean r0 = r1.f41570b
                if (r0 == 0) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                com.apple.android.music.common.fragment.MusicContentFragment r1 = r1.f41569a
                com.apple.android.music.common.fragment.MusicContentFragment.j1(r1, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public l(com.apple.android.music.common.fragment.MusicContentFragment r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.l> r3) {
            r0 = this;
            r0.f41567b = r1
            r0.f41568c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.common.fragment.l r2 = new com.apple.android.music.common.fragment.l
            com.apple.android.music.common.fragment.MusicContentFragment r0 = r1.f41567b
            boolean r1 = r1.f41568c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.fragment.l r0 = (com.apple.android.music.common.fragment.l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f41566a
            com.apple.android.music.common.fragment.MusicContentFragment r2 = r11.f41567b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            p020ai.r.b(r12)
            goto L7f
        L13:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1b:
            p020ai.r.b(r12)
            goto L2b
        L1f:
            p020ai.r.b(r12)
            r11.f41566a = r4
            java.lang.Object r12 = com.apple.android.music.common.views.G.i(r2, r11)
            if (r12 != r0) goto L2b
            goto L7e
        L2b:
            androidx.lifecycle.C r12 = (androidx.lifecycle.C) r12
            androidx.lifecycle.u r5 = r12.getLifecycle()
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.CREATED
            Xj.c r12 = Nj.Y.f13596a
            Oj.e r12 = Uj.q.f22955a
            Oj.e r8 = r12.z0()
            ei.e r12 = r11.getContext()
            boolean r7 = r8.o0(r12)
            boolean r12 = r11.f41568c
            if (r7 != 0) goto L70
            androidx.lifecycle.u$b r1 = r5.b()
            androidx.lifecycle.u$b r9 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r1 == r9) goto L69
            androidx.lifecycle.u$b r1 = r5.b()
            int r1 = r1.compareTo(r6)
            if (r1 < 0) goto L70
            boolean r11 = A.b.g()
            if (r11 == 0) goto L62
            if (r12 == 0) goto L62
            goto L63
        L62:
            r4 = 0
        L63:
            com.apple.android.music.common.fragment.MusicContentFragment.j1(r2, r4)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            goto L7f
        L69:
            androidx.lifecycle.y r11 = new androidx.lifecycle.y
            r12 = 0
            r11.<init>(r12)
            throw r11
        L70:
            com.apple.android.music.common.fragment.l$a r9 = new com.apple.android.music.common.fragment.l$a
            r9.<init>(r2, r12)
            r11.f41566a = r3
            r10 = r11
            java.lang.Object r11 = androidx.lifecycle.k0.a(r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
