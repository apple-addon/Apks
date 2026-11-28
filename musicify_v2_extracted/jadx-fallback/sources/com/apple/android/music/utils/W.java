package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pj.c f51194a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Qj.C1825c f51195b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Uj.C2505d f51196c = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.DialogEventDispatcher$sendUiEvent$1", f = "DialogEventDispatcher.kt", l = {62}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.V f51198b;

        public a(com.apple.android.music.utils.V r1, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.W.a> r2) {
                r0 = this;
                r0.f51198b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.utils.W$a r1 = new com.apple.android.music.utils.W$a
                com.apple.android.music.utils.V r0 = r0.f51198b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.utils.W$a r0 = (com.apple.android.music.utils.W.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f51197a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Pj.c r4 = com.apple.android.music.utils.W.f51194a
                r3.f51197a = r2
                com.apple.android.music.utils.V r1 = r3.f51198b
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            Pj.a r0 = Pj.a.DROP_OLDEST
            r1 = 4
            r2 = 5
            Pj.c r0 = Pj.k.a(r2, r1, r0)
            com.apple.android.music.utils.W.f51194a = r0
            Qj.c r0 = com.apple.android.music.library3.Q0.D(r0)
            com.apple.android.music.utils.W.f51195b = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            Oj.e r1 = r1.z0()
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Uj.d r0 = Nj.H.a(r0)
            com.apple.android.music.utils.W.f51196c = r0
            return
    }

    public static void a(com.apple.android.music.utils.V r3) {
            java.lang.String r0 = "dialogEvent"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof com.apple.android.music.utils.O
            r1 = 0
            if (r0 != 0) goto L16
            boolean r0 = r3 instanceof com.apple.android.music.utils.M
            if (r0 != 0) goto L16
            boolean r0 = r3 instanceof com.apple.android.music.utils.Q
            if (r0 != 0) goto L16
            boolean r0 = r3 instanceof com.apple.android.music.utils.T
            if (r0 == 0) goto L20
        L16:
            P9.a r0 = new P9.a
            com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.MODAL_DISMISSED
            r0.<init>(r2, r1)
            P9.f.a(r0)
        L20:
            com.apple.android.music.utils.W$a r0 = new com.apple.android.music.utils.W$a
            r0.<init>(r3, r1)
            r3 = 3
            Uj.d r2 = com.apple.android.music.utils.W.f51196c
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }
}
