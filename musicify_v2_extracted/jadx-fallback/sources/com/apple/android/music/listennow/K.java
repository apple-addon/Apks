package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$observeListenNowContent$1$8", f = "ListenNowFragment.kt", l = {702}, m = "invokeSuspend")
public final class K extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f44859b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$observeListenNowContent$1$8$1", f = "ListenNowFragment.kt", l = {703}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f44861b;

        public a(com.apple.android.music.listennow.ListenNowFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.K.a> r2) {
                r0 = this;
                r0.f44861b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.listennow.K$a r1 = new com.apple.android.music.listennow.K$a
                com.apple.android.music.listennow.ListenNowFragment r0 = r0.f44861b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.listennow.K$a r0 = (com.apple.android.music.listennow.K.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f44860a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L36
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                ja.u0 r4 = p202ja.C5143u0.f60961a
                r4.getClass()
                Qj.b0 r4 = p202ja.C5143u0.l()
                com.apple.android.music.model.notifications.BannerTargetLocation r1 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
                com.apple.android.music.listennow.ListenNowFragment r1 = r3.f44861b
                ai.t r1 = r1.f45081Z
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.listennow.ListenNowFragment$d r1 = (com.apple.android.music.listennow.ListenNowFragment.d) r1
                r3.f44860a = r2
                java.lang.Object r3 = r4.collect(r1, r3)
                if (r3 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public K(com.apple.android.music.listennow.ListenNowFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.K> r2) {
            r0 = this;
            r0.f44859b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.listennow.K r1 = new com.apple.android.music.listennow.K
            com.apple.android.music.listennow.ListenNowFragment r0 = r0.f44859b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.listennow.K r0 = (com.apple.android.music.listennow.K) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f44858a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L34
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            com.apple.android.music.listennow.ListenNowFragment r7 = r6.f44859b
            androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
            com.apple.android.music.listennow.K$a r4 = new com.apple.android.music.listennow.K$a
            r5 = 0
            r4.<init>(r7, r5)
            r6.f44858a = r2
            java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
            if (r6 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
