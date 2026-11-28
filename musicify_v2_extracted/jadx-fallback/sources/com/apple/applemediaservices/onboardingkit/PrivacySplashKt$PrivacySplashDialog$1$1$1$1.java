package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1", f = "PrivacySplash.kt", l = {33}, m = "invokeSuspend")
public final class PrivacySplashKt$PrivacySplashDialog$1$1$1$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ p308oi.a<kotlin.Unit> $onDismissRequest;
    final /* synthetic */ p446w0.C6461n4 $sheetState;
    int label;

    public PrivacySplashKt$PrivacySplashDialog$1$1$1$1(p446w0.C6461n4 r1, p308oi.a<kotlin.Unit> r2, kotlin.coroutines.Continuation<? super com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1> r3) {
            r0 = this;
            r0.$sheetState = r1
            r0.$onDismissRequest = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1 r2 = new com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1
            w0.n4 r0 = r1.$sheetState
            oi.a<kotlin.Unit> r1 = r1.$onDismissRequest
            r2.<init>(r0, r1, r3)
            return r2
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1 r0 = (com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L23
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            w0.n4 r4 = r3.$sheetState
            r3.label = r2
            java.lang.Object r4 = r4.c(r3)
            if (r4 != r0) goto L23
            return r0
        L23:
            oi.a<kotlin.Unit> r3 = r3.$onDismissRequest
            r3.invoke()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
