package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$persistLastSeenBottomTab$1", f = "MusicContentFragment.kt", l = {802}, m = "invokeSuspend")
public final class u extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f41598c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$persistLastSeenBottomTab$1$1", f = "MusicContentFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41600b;

        public a(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.u.a> r2) {
                r0 = this;
                r0.f41600b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.fragment.u$a r0 = new com.apple.android.music.common.fragment.u$a
                java.lang.String r1 = r1.f41600b
                r0.<init>(r1, r3)
                r0.f41599a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.fragment.u$a r0 = (com.apple.android.music.common.fragment.u.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f41599a
                O2.a r2 = (O2.a) r2
                O2.e$a<java.lang.String> r0 = p202ja.B0.f60400a
                O2.e$a<java.lang.String> r0 = p202ja.B0.f60400a
                java.lang.String r1 = r1.f41600b
                r2.h(r0, r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public u(com.apple.android.music.common.fragment.MusicContentFragment r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.u> r3) {
            r0 = this;
            r0.f41597b = r1
            r0.f41598c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.common.fragment.u r2 = new com.apple.android.music.common.fragment.u
            com.apple.android.music.common.fragment.MusicContentFragment r0 = r1.f41597b
            java.lang.String r1 = r1.f41598c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.fragment.u r0 = (com.apple.android.music.common.fragment.u) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f41596a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L35
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            com.apple.android.music.common.fragment.MusicContentFragment r6 = r5.f41597b
            android.content.Context r6 = r6.getContext()
            if (r6 == 0) goto L37
            K2.i r6 = p202ja.C0.a(r6)
            com.apple.android.music.common.fragment.u$a r1 = new com.apple.android.music.common.fragment.u$a
            java.lang.String r3 = r5.f41598c
            r4 = 0
            r1.<init>(r3, r4)
            r5.f41596a = r2
            java.lang.Object r6 = O2.j.f(r6, r1, r5)
            if (r6 != r0) goto L35
            return r0
        L35:
            O2.e r6 = (O2.e) r6
        L37:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
