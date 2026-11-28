package p476xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.protocolactions.engine.ProcessExternalResponseApiKt$processExternalResponse$1", f = "ProcessExternalResponseApi.kt", l = {50}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.ArrayList f83734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f83735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f83736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f83737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.J f83738e;

    public b(java.util.Map r1, java.lang.String r2, com.apple.android.music.commerce.fragments.J r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f83736c = r1
            r0.f83737d = r2
            r0.f83738e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            xb.b r3 = new xb.b
            java.lang.Object r0 = r2.f83736c
            java.lang.String r1 = r2.f83737d
            com.apple.android.music.commerce.fragments.J r2 = r2.f83738e
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            xb.b r0 = (p476xb.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f83735b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            java.util.ArrayList r11 = r11.f83734a
            p020ai.r.b(r12)
            goto L68
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L17:
            p020ai.r.b(r12)
            com.apple.android.music.storeapi.modelprivate.Response r12 = new com.apple.android.music.storeapi.modelprivate.Response
            r12.<init>()
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r12.getHeaders()
            java.lang.Object r3 = r11.f83736c
            r1.putAll(r3)
            java.lang.String r1 = r11.f83737d
            java.nio.charset.Charset r3 = Gj.C1150b.f5517b
            byte[] r1 = r1.getBytes(r3)
            java.lang.String r3 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r12.setBody(r1)
            xb.a r4 = new xb.a
            com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
            r1.<init>()
            com.apple.android.music.storeapi.modelprivate.Request r5 = r1.build()
            com.apple.android.music.storeapi.modelprivate.Response r6 = new com.apple.android.music.storeapi.modelprivate.Response
            r6.<init>()
            com.apple.android.music.commerce.fragments.J r9 = r11.f83738e
            r7 = 0
            r8 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            java.util.List<xb.d$b> r1 = p476xb.h.f83749a
            java.util.ArrayList r12 = p476xb.h.a(r1, r12)
            xb.g r1 = new xb.g
            r1.<init>()
            r11.f83734a = r12
            r11.f83735b = r2
            java.lang.Enum r11 = r1.a(r12, r4, r11)
            if (r11 != r0) goto L65
            return r0
        L65:
            r10 = r12
            r12 = r11
            r11 = r10
        L68:
            xb.d$a r12 = (xb.d.a) r12
            r11.size()
            java.util.Objects.toString(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
