package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.UserTokenRequestKt$getUserToken$2", f = "UserTokenRequest.kt", l = {29}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.UserToken>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.storeapi.model.responses.UserToken.Companion f87342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f87343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f87344c;

    public r(java.lang.String r1, kotlin.coroutines.Continuation<? super p516zb.r> r2) {
            r0 = this;
            r0.f87344c = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            zb.r r0 = new zb.r
            java.lang.String r1 = r1.f87344c
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.UserToken> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            zb.r r0 = (p516zb.r) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f87343b
            r2 = 1
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            com.apple.android.music.storeapi.model.responses.UserToken$Companion r7 = r7.f87342a
            p020ai.r.b(r8)
            goto Lae
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L18:
            p020ai.r.b(r8)
            com.apple.android.music.storeapi.model.responses.UserToken$Companion r8 = com.apple.android.music.storeapi.model.responses.UserToken.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r3 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r1.e(r3)
            java.lang.String r3 = "createMusicToken"
            r1.f76189a = r3
            java.lang.String r3 = "Content-Type"
            java.lang.String r4 = "application/json; charset=UTF-8"
            r1.c(r3, r4)
            lb.a r3 = Oc.c.h()
            Ck.b0 r3 = r3.a()
            java.lang.Object r3 = r3.f2301a
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r3 = r3.getPackageName()
            java.lang.String r4 = "getPackageName(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r4 = "X-Apple-Requesting-Bundle-Id"
            r1.c(r4, r3)
            Oc.c.h()
            java.lang.String r3 = p243lb.a.j()
            java.lang.String r4 = "X-Apple-Requesting-Bundle-Version"
            r1.c(r4, r3)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            P8.a r4 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r4 = r4.a()
            java.lang.String r4 = r4.a()
            java.lang.String r5 = "guid"
            r3.put(r5, r4)
            java.lang.String r4 = r7.f87344c
            int r5 = r4.length()
            if (r5 != 0) goto L78
            java.lang.String r4 = "eyJraWQiOiIxMzIyMjIyMjI5IiwiYWxnIjoiRVMyNTYifQ.eyJpc3MiOiIxMjIyMjIyMjI5IiwiZXhwIjoxNTIxNDA5ODk5LCJpYXQiOjE1MDU4NTc4OTl9.ryCX_aZeHEC216zSDnJ-WKmQ_D-uZzLFfyrw-X18f0xS7ki_yJVegQE9QDmEBQyj4zbWcbDYTe5-jdwJUfX4FA"
        L78:
            java.lang.String r5 = "assertion"
            r3.put(r5, r4)
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "tcc-acceptance-date"
            r3.put(r5, r4)
            com.google.gson.Gson r4 = new com.google.gson.Gson
            r4.<init>()
            java.lang.String r3 = r4.toJson(r3)
            java.lang.String r4 = "toJson(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            java.lang.String r5 = "getBytes(...)"
            tb.b r1 = G4.C1135c.d(r3, r4, r5, r1)
            r7.f87342a = r8
            r7.f87343b = r2
            java.lang.Object r7 = p400tb.c.a(r1, r7)
            if (r7 != r0) goto Lab
            return r0
        Lab:
            r6 = r8
            r8 = r7
            r7 = r6
        Lae:
            tb.f r8 = (p400tb.f) r8
            H1.n.i(r8)
            com.apple.android.music.storeapi.model.responses.UserToken r7 = r7.toUserToken(r8)
            return r7
    }
}
