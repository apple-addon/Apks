package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                L0.a.w(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.CoroutineUtilsKt$fireAndForgetOnIo$1", f = "CoroutineUtils.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Runnable f51129a;

        public b(java.lang.Runnable r1, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.H.b> r2) {
                r0 = this;
                r0.f51129a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.utils.H$b r1 = new com.apple.android.music.utils.H$b
                java.lang.Runnable r0 = r0.f51129a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.utils.H$b r0 = (com.apple.android.music.utils.H.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Runnable r1 = r1.f51129a
                r1.run()
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public static final void a(java.lang.String r1, Nj.C r2, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3) {
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = "dispatcher"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "fireAndForget launched here"
            r1.<init>(r0)
            com.apple.android.music.utils.H$a r1 = new com.apple.android.music.utils.H$a
            Nj.D$a r0 = Nj.D.a.f13561a
            r1.<init>(r0)
            ei.e r1 = r2.plus(r1)
            Uj.d r1 = Nj.H.a(r1)
            r2 = 3
            r0 = 0
            Nj.C1699g.c(r1, r0, r0, r3, r2)
            return
    }

    public static final void b(java.lang.String r3, java.lang.Runnable r4) {
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r3, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.utils.H$b r1 = new com.apple.android.music.utils.H$b
            r2 = 0
            r1.<init>(r4, r2)
            a(r3, r0, r1)
            return
    }
}
