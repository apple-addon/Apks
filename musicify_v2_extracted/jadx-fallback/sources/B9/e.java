package B9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getMusicUserToken$2", f = "MediaApiTokenProviderImpl.kt", l = {48, 48}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B9.h f975c;

    public e(B9.h r1, kotlin.coroutines.Continuation<? super B9.e> r2) {
            r0 = this;
            r0.f975c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            B9.e r1 = new B9.e
            B9.h r0 = r0.f975c
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            B9.e r0 = (B9.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f974b
            B9.h r2 = r6.f975c
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            java.lang.String r6 = r6.f973a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L15
            goto L73
        L15:
            r7 = move-exception
            goto L7d
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L20:
            java.lang.String r1 = r6.f973a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L29
            r5 = r1
            r1 = r7
            r7 = r5
            goto L53
        L29:
            r7 = move-exception
            r6 = r1
            goto L7d
        L2c:
            p020ai.r.b(r7)
            s9.c r7 = r2.f980a
            java.lang.String r7 = r7.getMusicUserToken()
            if (r7 == 0) goto L3e
            int r1 = r7.length()
            if (r1 <= 0) goto L3e
            return r7
        L3e:
            boolean r1 = A.b.g()
            if (r1 != 0) goto L45
            return r7
        L45:
            D1.v.e()     // Catch: java.lang.Exception -> L5a
            r6.f973a = r7     // Catch: java.lang.Exception -> L5a
            r6.f974b = r4     // Catch: java.lang.Exception -> L5a
            java.lang.Object r1 = r2.b(r6)     // Catch: java.lang.Exception -> L5a
            if (r1 != r0) goto L53
            goto L6f
        L53:
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L5a
            if (r1 != 0) goto L5f
            java.lang.String r1 = ""
            goto L5f
        L5a:
            r6 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
            goto L7d
        L5f:
            r6.f973a = r7     // Catch: java.lang.Exception -> L5a
            r4 = 0
            r6.f974b = r3     // Catch: java.lang.Exception -> L5a
            zb.r r3 = new zb.r     // Catch: java.lang.Exception -> L5a
            r3.<init>(r1, r4)     // Catch: java.lang.Exception -> L5a
            java.lang.Object r6 = Pb.e.b(r3, r6)     // Catch: java.lang.Exception -> L5a
            if (r6 != r0) goto L70
        L6f:
            return r0
        L70:
            r5 = r7
            r7 = r6
            r6 = r5
        L73:
            com.apple.android.music.storeapi.model.responses.UserToken r7 = (com.apple.android.music.storeapi.model.responses.UserToken) r7     // Catch: java.lang.Exception -> L15
            if (r7 != 0) goto L78
            return r6
        L78:
            java.lang.String r6 = r7.getMusic_token()     // Catch: java.lang.Exception -> L15
            goto L83
        L7d:
            r7.getMessage()
            r7.printStackTrace()
        L83:
            if (r6 != 0) goto L86
            return r6
        L86:
            s9.c r7 = r2.f980a
            r7.g(r6)
            return r6
    }
}
