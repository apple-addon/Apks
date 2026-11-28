package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.DeveloperTokenRequestKt$getDeveloperToken$2", f = "DeveloperTokenRequest.kt", l = {24}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.DeveloperToken>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.storeapi.model.responses.DeveloperToken.Companion f87320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f87321b;

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            zb.e r1 = new zb.e
            r0 = 1
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.DeveloperToken> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            zb.e r0 = (p516zb.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f87321b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            com.apple.android.music.storeapi.model.responses.DeveloperToken$Companion r6 = r6.f87320a
            p020ai.r.b(r7)
            goto L55
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.DeveloperToken$Companion r7 = com.apple.android.music.storeapi.model.responses.DeveloperToken.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            java.lang.String r3 = "sf-api-token-service-url"
            r1.f76189a = r3
            lb.a r3 = Oc.c.h()
            Ck.b0 r3 = r3.f64289a
            if (r3 == 0) goto L5f
            java.lang.String r3 = "musicAndroid"
            java.lang.String r4 = "clientId"
            r1.g(r4, r3)
            java.lang.String r3 = "version"
            java.lang.String r4 = "1"
            r1.g(r3, r4)
            java.lang.String r3 = "x-dsid"
            java.util.Set r3 = G.b.m(r3)
            r1.f76197i = r3
            tb.b r1 = r1.a()
            r6.f87320a = r7
            r6.f87321b = r2
            java.lang.Object r6 = p400tb.c.a(r1, r6)
            if (r6 != r0) goto L52
            return r0
        L52:
            r5 = r7
            r7 = r6
            r6 = r5
        L55:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.DeveloperToken r6 = r6.toDeveloperToken(r7)
            return r6
        L5f:
            java.lang.String r6 = "applicationConnector"
            kotlin.jvm.internal.l.m(r6)
            r6 = 0
            throw r6
    }
}
