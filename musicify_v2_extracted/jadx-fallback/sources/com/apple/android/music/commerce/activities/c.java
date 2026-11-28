package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAppleFragment$getSonosToken$1", f = "SonosAppleFragment.kt", l = {218}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.activities.SonosAppleFragment f39987b;

    public c(com.apple.android.music.commerce.activities.SonosAppleFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.activities.c> r2) {
            r0 = this;
            r0.f39987b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.commerce.activities.c r1 = new com.apple.android.music.commerce.activities.c
            com.apple.android.music.commerce.activities.SonosAppleFragment r0 = r0.f39987b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.activities.c r0 = (com.apple.android.music.commerce.activities.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f39986a
            r2 = 1
            com.apple.android.music.commerce.activities.SonosAppleFragment r3 = r4.f39987b
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            p020ai.r.b(r5)
            goto L27
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L17:
            p020ai.r.b(r5)
            com.apple.android.music.commerce.SonosViewModel r5 = r3.e1()
            r4.f39986a = r2
            java.lang.Object r5 = r5.getTpToken(r4)
            if (r5 != r0) goto L27
            return r0
        L27:
            com.apple.android.music.commerce.model.TpTokenResponse r5 = (com.apple.android.music.commerce.model.TpTokenResponse) r5
            if (r5 == 0) goto L2e
            r5.getToken()
        L2e:
            if (r5 == 0) goto L35
            java.lang.String r4 = r5.getToken()
            goto L36
        L35:
            r4 = 0
        L36:
            if (r4 == 0) goto L4c
            com.apple.android.music.commerce.SonosViewModel r4 = r3.e1()
            java.lang.String r5 = r5.getToken()
            kotlin.jvm.internal.l.d(r5)
            android.content.Intent r4 = r4.getSuccessIntent(r5)
            r5 = -1
            r3.d1(r5, r4)
            goto L5a
        L4c:
            com.apple.android.music.commerce.SonosViewModel r4 = r3.e1()
            java.lang.String r5 = "Error getting token"
            android.content.Intent r4 = r4.getErrorIntent(r5)
            r5 = 0
            r3.d1(r5, r4)
        L5a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
