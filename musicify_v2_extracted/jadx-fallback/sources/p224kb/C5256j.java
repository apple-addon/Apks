package p224kb;

/* JADX INFO: renamed from: kb.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.adapters.LookupRxBridge$lookupItemUrlsById$1$1", f = "LookupRxBridge.kt", l = {78}, m = "invokeSuspend")
public final class C5256j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.model.UrlVariants f62736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f62737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Mh.a.C0120a f62739d;

    public C5256j(Mh.a.C0120a r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f62738c = r2
            r0.f62739d = r1
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            kb.j r2 = new kb.j
            java.lang.String r0 = r1.f62738c
            Mh.a$a r1 = r1.f62739d
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            kb.j r0 = (p224kb.C5256j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f62737b
            java.lang.String r2 = r12.f62738c
            Mh.a$a r3 = r12.f62739d
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 != r4) goto L17
            com.apple.android.music.model.UrlVariants r12 = r12.f62736a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L13
            goto L45
        L13:
            r0 = move-exception
            r12 = r0
            goto L8c
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1f:
            p020ai.r.b(r13)
            com.apple.android.music.model.UrlVariants r5 = new com.apple.android.music.model.UrlVariants
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r10 = 15
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            D1.v.e()     // Catch: java.lang.Exception -> L13
            java.util.List r13 = Bd.c.l(r2)     // Catch: java.lang.Exception -> L13
            java.lang.String r1 = "url"
            r12.f62736a = r5     // Catch: java.lang.Exception -> L13
            r12.f62737b = r4     // Catch: java.lang.Exception -> L13
            r4 = 8
            java.lang.Object r13 = p516zb.j.b(r13, r1, r12, r4)     // Catch: java.lang.Exception -> L13
            if (r13 != r0) goto L44
            return r0
        L44:
            r12 = r5
        L45:
            com.apple.android.music.storeapi.modelprivate.Response r13 = (com.apple.android.music.storeapi.modelprivate.Response) r13     // Catch: java.lang.Exception -> L13
            if (r13 == 0) goto L4e
            java.io.InputStream r13 = r13.bodyAsInputStream()     // Catch: java.lang.Exception -> L13
            goto L4f
        L4e:
            r13 = 0
        L4f:
            if (r13 != 0) goto L5d
            boolean r13 = r3.e()     // Catch: java.lang.Exception -> L13
            if (r13 != 0) goto L5a
            r3.a(r12)     // Catch: java.lang.Exception -> L13
        L5a:
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L13
            return r12
        L5d:
            Bc.b r0 = new Bc.b     // Catch: java.lang.Exception -> L13
            r1 = 8
            r0.<init>(r1)     // Catch: java.lang.Exception -> L13
            gk.r r0 = gk.s.a(r0)     // Catch: java.lang.Exception -> L13
            com.apple.android.music.model.LookupUrlsResponse$Companion r1 = com.apple.android.music.model.LookupUrlsResponse.Companion     // Catch: java.lang.Exception -> L13
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L13
            java.lang.Object r13 = Fd.d.e(r0, r1, r13)     // Catch: java.lang.Exception -> L13
            com.apple.android.music.model.LookupUrlsResponse r13 = (com.apple.android.music.model.LookupUrlsResponse) r13     // Catch: java.lang.Exception -> L13
            java.util.Map r13 = r13.getResults()     // Catch: java.lang.Exception -> L13
            java.lang.Object r13 = r13.get(r2)     // Catch: java.lang.Exception -> L13
            com.apple.android.music.model.UrlVariants r13 = (com.apple.android.music.model.UrlVariants) r13     // Catch: java.lang.Exception -> L13
            if (r13 != 0) goto L81
            goto L82
        L81:
            r12 = r13
        L82:
            boolean r13 = r3.e()     // Catch: java.lang.Exception -> L13
            if (r13 != 0) goto L9b
            r3.a(r12)     // Catch: java.lang.Exception -> L13
            goto L9b
        L8c:
            boolean r13 = r3.e()
            if (r13 != 0) goto L9b
            boolean r13 = r3.c(r12)
            if (r13 != 0) goto L9b
            Vh.a.a(r12)
        L9b:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
