package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$sendUpdateExplicitPreferences$1", f = "AppleMusicApplication.kt", l = {878}, m = "invokeSuspend")
public final class F extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37973b;

    public F(java.util.Map<java.lang.String, java.lang.String> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.F> r2) {
            r0 = this;
            r0.f37973b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.F r1 = new com.apple.android.music.F
            java.lang.Object r0 = r0.f37973b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.F r0 = (com.apple.android.music.F) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f37972a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L5a
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            tb.c$a r10 = G4.C1138f.b(r10)
            java.lang.String r1 = "setParentalControl"
            r10.f76189a = r1
            java.lang.String r1 = "format"
            java.lang.String r3 = "json"
            r10.g(r1, r3)
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r10.e(r1)
            java.lang.Object r1 = r9.f37973b
            java.lang.String r3 = "Content-Type"
            java.lang.String r4 = "application/x-www-form-urlencoded; charset=UTF-8"
            r10.c(r3, r4)
            java.util.Set r1 = r1.entrySet()
            r3 = r1
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            Pb.c r7 = new Pb.c
            r1 = 6
            r7.<init>(r1)
            r6 = 0
            r8 = 30
            java.lang.String r4 = "&"
            r5 = 0
            java.lang.String r1 = p042bi.v.j0(r3, r4, r5, r6, r7, r8)
            java.nio.charset.Charset r3 = Gj.C1150b.f5517b
            java.lang.String r4 = "getBytes(...)"
            tb.b r10 = G4.C1135c.d(r1, r3, r4, r10)
            r9.f37972a = r2
            java.lang.Object r10 = p400tb.c.a(r10, r9)
            if (r10 != r0) goto L5a
            return r0
        L5a:
            tb.f r10 = (p400tb.f) r10
            H1.n.i(r10)
            B extends com.apple.android.music.storeapi.modelprivate.Response r9 = r10.f76211b
            r9.bodyAsString()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
