package Ib;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.radio.RadioStreamPeekRequestKt$peekRadioStream$2", f = "RadioStreamPeekRequest.kt", l = {43}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult.Companion f7583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f7585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7586d;

    public e(java.lang.String r1, int r2, kotlin.coroutines.Continuation<? super Ib.e> r3) {
            r0 = this;
            r0.f7585c = r1
            r0.f7586d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Ib.e r2 = new Ib.e
            java.lang.String r0 = r1.f7585c
            int r1 = r1.f7586d
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ib.e r0 = (Ib.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f7584b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult$Companion r0 = r5.f7583a
            p020ai.r.b(r6)
            goto L50
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult$Companion r6 = com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            java.lang.String r3 = r5.f7585c
            r1.f(r3)
            com.apple.android.music.storeapi.modelprivate.Request$Method r3 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r1.e(r3)
            r3 = 0
            r1.f76190b = r3
            r1.f76191c = r3
            r1.f76192d = r3
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = r1.f76198j
            r4.includeDefaultCookies(r3)
            r4.streamMode()
            r3 = 5000(0x1388, float:7.006E-42)
            r4.setReadTimeout(r3)
            tb.b r1 = r1.a()
            r5.f7583a = r6
            r5.f7584b = r2
            java.lang.Object r1 = p400tb.c.a(r1, r5)
            if (r1 != r0) goto L4e
            return r0
        L4e:
            r0 = r6
            r6 = r1
        L50:
            tb.f r6 = (p400tb.f) r6
            int r5 = r5.f7586d
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult r5 = r0.toStreamPeekResult(r6, r5)
            java.lang.String r6 = r5.getBody()
            r6.getClass()
            r5.getContentType()
            return r5
    }
}
