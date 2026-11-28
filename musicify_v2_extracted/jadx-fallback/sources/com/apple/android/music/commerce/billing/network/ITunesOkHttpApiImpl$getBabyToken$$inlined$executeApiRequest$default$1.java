package com.apple.android.music.commerce.billing.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n"}, d2 = {"T", "LNj/G;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse>, java.lang.Object> {
    final /* synthetic */ java.lang.String $identifier;
    final /* synthetic */ jk.D $response;
    final /* synthetic */ java.lang.Integer $statusCode;
    int label;

    public ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1(jk.D r1, java.lang.String r2, java.lang.Integer r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.$response = r1
            r0.$identifier = r2
            r0.$statusCode = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1 r3 = new com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1
            jk.D r0 = r2.$response
            java.lang.String r1 = r2.$identifier
            java.lang.Integer r2 = r2.$statusCode
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1 r0 = (com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r6.label
            if (r0 != 0) goto L93
            p020ai.r.b(r7)
            jk.D r7 = r6.$response
            if (r7 == 0) goto L16
            jk.F r7 = r7.f61299g
            if (r7 == 0) goto L16
            java.io.InputStream r7 = r7.a()
            goto L17
        L16:
            r7 = 0
        L17:
            x9.d1 r0 = p474x9.C6790d1.f83404a
            r0.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r1 = com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.class
            vi.d r0 = r0.b(r1)
            jk.D r2 = r6.$response
            if (r2 == 0) goto L35
            jk.F r2 = r2.f61299g
            if (r2 == 0) goto L35
            long r2 = r2.b()
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r2)
        L35:
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r7)
            if (r7 == 0) goto L6e
            jk.D r0 = r6.$response
            jk.F r0 = r0.f61299g
            if (r0 == 0) goto L4e
            long r2 = r0.b()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L4e
            goto L6e
        L4e:
            gk.r r6 = p474x9.C6790d1.a.f83405a     // Catch: java.lang.Throwable -> L67
            gk.b r0 = gk.EnumC5004b.AUTO_DETECT     // Catch: java.lang.Throwable -> L67
            r6.getClass()     // Catch: java.lang.Throwable -> L67
            com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse$Companion r1 = com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.Companion     // Catch: java.lang.Throwable -> L67
            bk.c r1 = r1.serializer()     // Catch: java.lang.Throwable -> L67
            Fj.i r6 = Fd.d.f(r6, r7, r1, r0)     // Catch: java.lang.Throwable -> L67
            java.lang.Object r6 = Fj.t.D(r6)     // Catch: java.lang.Throwable -> L67
            r7.close()
            return r6
        L67:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L69
        L69:
            r0 = move-exception
            Bd.c.g(r7, r6)
            throw r0
        L6e:
            r7 = 0
            java.lang.Class[] r0 = new java.lang.Class[r7]
            java.lang.reflect.Constructor r0 = r1.getConstructor(r0)
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.Object r0 = r0.newInstance(r1)
            java.lang.Integer r6 = r6.$statusCode
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse
            if (r1 == 0) goto L8f
            r1 = r0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            if (r6 != 0) goto L8b
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r7)
        L8b:
            r1.setHttpStatusCode(r6)
            return r0
        L8f:
            java.util.Objects.toString(r0)
            return r0
        L93:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
    }
}
