package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$showLoginDialog$1", f = "StoreBaseActivityKt.kt", l = {277, 278}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g7.b.a f40015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f40016c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$showLoginDialog$1$1", f = "StoreBaseActivityKt.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<com.apple.android.music.storeapi.model.Error, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f40017a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.activities.o$a r1 = new com.apple.android.music.commerce.activities.o$a
                r0 = 2
                r1.<init>(r0, r3)
                r1.f40017a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(com.apple.android.music.storeapi.model.Error r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                com.apple.android.music.storeapi.model.Error r1 = (com.apple.android.music.storeapi.model.Error) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.activities.o$a r0 = (com.apple.android.music.commerce.activities.o.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r1 = r1.f40017a
                com.apple.android.music.storeapi.model.Error r1 = (com.apple.android.music.storeapi.model.Error) r1
                com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r2 = com.apple.android.music.utils.StoreListener.f51171a
                java.util.Objects.toString(r1)
                com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.storeapi.model.Error> r2 = com.apple.android.music.utils.StoreListener.f51173c
                if (r2 == 0) goto L15
                r2.postEvent(r1)
            L15:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public o(g7.b.a r1, android.os.Bundle r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.activities.o> r3) {
            r0 = this;
            r0.f40015b = r1
            r0.f40016c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.commerce.activities.o r2 = new com.apple.android.music.commerce.activities.o
            g7.b$a r0 = r1.f40015b
            android.os.Bundle r1 = r1.f40016c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.activities.o r0 = (com.apple.android.music.commerce.activities.o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f40014a
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L1c
            if (r1 == r2) goto L18
            if (r1 != r3) goto L10
            p020ai.r.b(r5)
            goto L44
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            p020ai.r.b(r5)
            goto L2e
        L1c:
            p020ai.r.b(r5)
            X6.e r5 = X6.e.f25863a
            r4.f40014a = r2
            g7.b$a r1 = r4.f40015b
            android.os.Bundle r2 = r4.f40016c
            java.lang.Object r5 = r5.b(r1, r2, r4)
            if (r5 != r0) goto L2e
            goto L43
        L2e:
            X6.e r5 = X6.e.f25863a
            r5.getClass()
            Qj.y0 r5 = X6.e.f25866d
            com.apple.android.music.commerce.activities.o$a r1 = new com.apple.android.music.commerce.activities.o$a
            r2 = 0
            r1.<init>(r3, r2)
            r4.f40014a = r3
            java.lang.Object r4 = com.apple.android.music.library3.Q0.k(r5, r1, r4)
            if (r4 != r0) goto L44
        L43:
            return r0
        L44:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
