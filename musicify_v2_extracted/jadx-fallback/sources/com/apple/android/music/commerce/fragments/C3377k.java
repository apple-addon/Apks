package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$unidaysReverificationFlow$1", f = "GoogleWelcomeUpsellFragment.kt", l = {202}, m = "invokeSuspend")
public final class C3377k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment f40253b;

    public C3377k(com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.C3377k> r2) {
            r0 = this;
            r0.f40253b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.commerce.fragments.k r1 = new com.apple.android.music.commerce.fragments.k
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r0 = r0.f40253b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.fragments.k r0 = (com.apple.android.music.commerce.fragments.C3377k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f40252a
            r2 = 3
            r3 = 1
            if (r1 == 0) goto L16
            if (r1 != r3) goto Le
            p020ai.r.b(r5)
            goto L25
        Le:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L16:
            p020ai.r.b(r5)
            Qb.a r5 = Qb.a.f15781a
            r4.f40252a = r3
            r1 = 0
            java.lang.Object r5 = Qb.a.d(r5, r1, r4, r2)
            if (r5 != r0) goto L25
            return r0
        L25:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r5 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r5
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r4 = r4.f40253b
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r4.n1()
            java.lang.String r0 = r0.getStudentVerificationUrl()
            if (r0 == 0) goto L72
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r0 = r0.buildUpon()
            java.lang.String r1 = "urlset"
            java.lang.String r3 = "studentReverification"
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r1, r3)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r5 = r5.getAccount()
            if (r5 == 0) goto L4e
            java.lang.String r5 = r5.getStudentId()
            goto L4f
        L4e:
            r5 = 0
        L4f:
            java.lang.String r1 = "memberId"
            android.net.Uri$Builder r5 = r0.appendQueryParameter(r1, r5)
            android.net.Uri r5 = r5.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r5.toString()
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r0.<init>(r1, r5)
            androidx.fragment.app.t r5 = r4.requireActivity()
            r5.startActivity(r0)
            com.apple.android.music.commerce.fragments.AbstractC3382p.d1(r4, r2)
        L72:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
